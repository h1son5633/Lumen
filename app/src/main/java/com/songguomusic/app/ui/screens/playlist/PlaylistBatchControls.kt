package com.songguomusic.app.ui.screens.playlist

import com.songguomusic.app.ui.components.LumenIcons

import com.songguomusic.app.ui.theme.SongText as Text

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavBackStackEntry
import com.songguomusic.app.data.model.MusicSource
import com.songguomusic.app.data.model.Song
import com.songguomusic.app.ui.Routes
import com.songguomusic.app.ui.components.GlassPressKind
import com.songguomusic.app.ui.components.GlassIconButton
import com.songguomusic.app.ui.components.LocalDemoGlassBatchSharedRoleProgram
import com.songguomusic.app.ui.components.LocalGlassBackgroundBackdrop
import com.songguomusic.app.ui.components.LocalGlassDarkInk
import com.songguomusic.app.ui.components.PageCardMetrics
import com.songguomusic.app.ui.components.PageHeaderMetrics
import com.songguomusic.app.ui.components.SoftLiquidGlyph
import com.songguomusic.app.ui.components.SoftLiquidIcon
import com.songguomusic.app.ui.components.clearLiquidGlass
import com.songguomusic.app.ui.components.onboardingAnchor
import com.songguomusic.app.ui.components.chrome.ProvideSongChromePlaybackMaterial
import com.songguomusic.app.ui.components.rememberGlassIconIndication
import com.songguomusic.app.ui.motion.LocalSongMotion
import com.songguomusic.app.ui.motion.referenceCardSmoothPhase
import com.songguomusic.app.ui.screens.home.NeteaseRecommendationCollection

internal enum class PlaylistSortMode(val label: String) {
    DEFAULT("默认顺序"), REVERSED("倒序"), TITLE_INITIAL("按歌曲名字首字母"),
}

/**
 * Display order for a playlist. Title-initial uses the Chinese collator
 * (pinyin order for CJK, alphabetical for Latin); titles starting with a
 * symbol or digit go last. Stable, so equal initials keep playlist order.
 */
internal fun sortedPlaylistSongs(
    visible: List<Pair<Int, Song>>, mode: PlaylistSortMode,
): List<Pair<Int, Song>> = when (mode) {
    PlaylistSortMode.DEFAULT -> visible
    PlaylistSortMode.REVERSED -> visible.reversed()
    PlaylistSortMode.TITLE_INITIAL -> {
        val collator = java.text.Collator.getInstance(java.util.Locale.CHINA)
        visible.sortedWith { a, b ->
            val bucketA = titleInitialBucket(a.second.title)
            val bucketB = titleInitialBucket(b.second.title)
            if (bucketA != bucketB) bucketA - bucketB
            else collator.compare(a.second.title, b.second.title)
        }
    }
}

private fun titleInitialBucket(title: String): Int {
    val first = title.trimStart().firstOrNull() ?: return 1
    return if (first.isLetter()) 0 else 1
}

internal fun playlistSelectionKey(index: Int, song: Song): String = "$index:${song.stableKey}"

@Stable
internal class PlaylistBatchSelection {
    var active by mutableStateOf(false)
        private set
    private var selected by mutableStateOf(emptySet<String>())
    val selectedCount: Int get() = selected.size
    fun start() { active = true }
    fun finish() { active = false; selected = emptySet() }
    fun contains(index: Int, song: Song) = playlistSelectionKey(index, song) in selected
    fun toggle(index: Int, song: Song) {
        val key = playlistSelectionKey(index, song)
        selected = if (key in selected) selected - key else selected + key
    }
    fun allSelected(visible: List<Pair<Int, Song>>): Boolean = visible.isNotEmpty() && visible.all { contains(it.first, it.second) }
    fun toggleAll(visible: List<Pair<Int, Song>>) {
        val keys = visible.map { playlistSelectionKey(it.first, it.second) }.toSet()
        selected = if (allSelected(visible)) selected - keys else selected + keys
    }
    fun retain(songs: List<Song>) {
        if (selected.isEmpty()) return
        selected = selected.intersect(songs.mapIndexed(::playlistSelectionKey).toSet())
    }
    fun selectedEntries(songs: List<Song>): List<Pair<Int, Song>> = songs.mapIndexedNotNull { index, song ->
        if (contains(index, song)) index to song else null
    }
    fun selectedSongs(songs: List<Song>): List<Song> = selectedEntries(songs).map { it.second }
}

@Composable
internal fun rememberPlaylistBatchSelection(songs: List<Song>, resetKey: Any?): PlaylistBatchSelection {
    val state = remember(resetKey) { PlaylistBatchSelection() }
    LaunchedEffect(songs, state) { state.retain(songs) }
    BackHandler(enabled = state.active) { state.finish() }
    return state
}

@Composable
internal fun PlaylistBatchBar(
    selection: PlaylistBatchSelection, visibleSongs: List<Pair<Int, Song>>,
    canPlay: Boolean, onPlayAll: () -> Unit, busy: Boolean = false,
    canRemove: Boolean,
    onPlayNext: () -> Unit, onCollect: () -> Unit, onRemove: () -> Unit = {},
    removeFromFavorites: Boolean = false,
    sortMode: PlaylistSortMode? = null,
    onSortModeChange: (PlaylistSortMode) -> Unit = {},
) {
    val entry = LocalViewModelStoreOwner.current as? NavBackStackEntry
    val shareActionRoleProgram = when (entry?.destination?.route) {
        Routes.NETEASE_PLAYLIST_PATTERN -> true
        Routes.DAILY_COLLECTION_PATTERN -> {
            val arguments = entry?.arguments
            arguments?.getString("source") == MusicSource.NETEASE.name &&
                arguments?.getString("collection") == NeteaseRecommendationCollection.RADAR.name
        }
        else -> false
    }
    val motion = LocalSongMotion.current
    val active = selection.active
    val progress = animateFloatAsState(if (active) 1f else 0f, motion.capsuleSurface(active), label = "batchToolbar")
    val nearOpen by remember { derivedStateOf { progress.value >= .93f } }
    val nearClosed by remember { derivedStateOf { progress.value <= .1f } }
    val showBatchControls by remember { derivedStateOf { progress.value > .12f } }
    val actionInset = PageCardMetrics.HorizontalPadding - PageHeaderMetrics.ButtonSurfaceInset
    val touchSize = PageHeaderMetrics.TouchSize
    val actionCount = if (canRemove) 3 else 2
    val density = LocalDensity.current
    val source = LocalGlassBackgroundBackdrop.current
    val dark = !LocalGlassDarkInk.current
    var lastSelectedCount by remember(selection) { mutableIntStateOf(selection.selectedCount) }
    SideEffect { if (active) lastSelectedCount = selection.selectedCount }
    val displayedCount = if (active) selection.selectedCount else lastSelectedCount
    val allSelected = active && selection.allSelected(visibleSongs)
    CompositionLocalProvider(
        LocalDemoGlassBatchSharedRoleProgram provides shareActionRoleProgram,
        LocalLayoutDirection provides LayoutDirection.Ltr,
    ) {
        BoxWithConstraints(Modifier.fillMaxWidth().padding(start = actionInset, end = actionInset, top = 30.dp, bottom = 10.dp)
            .height(52.dp).testTag("playlist_action_bar")) {
            val capsuleWidth = (touchSize * actionCount)
                .coerceAtMost((maxWidth - touchSize).coerceAtLeast(touchSize))
            val slotWidth = capsuleWidth / actionCount
            val widthPx = with(density) { maxWidth.toPx() }
            val heightPx = with(density) { maxHeight.toPx() }
            val touchPx = with(density) { touchSize.toPx() }
            val insetPx = with(density) { PageHeaderMetrics.ButtonSurfaceInset.toPx() }
            val capsulePx = with(density) { capsuleWidth.toPx() }
            val frame = remember(widthPx, heightPx, touchPx, insetPx, capsulePx, density) {
                derivedStateOf {
                    playlistBatchGlassShape(progress.value, widthPx, heightPx, touchPx, insetPx, capsulePx, density.density)
                }
            }
            Row(Modifier.matchParentSize()
                .graphicsLayer { alpha = 1f - referenceCardSmoothPhase(progress.value, 0f, .35f) }
                .then(if (active || !nearClosed) Modifier.clearAndSetSemantics { } else Modifier),
                verticalAlignment = Alignment.CenterVertically) {
                PlaylistPlayAllControl(canPlay && !active && nearClosed, onPlayAll)
            }
            ProvideSongChromePlaybackMaterial(source = source, dark = dark, reducedMotion = !motion.spatialMotionEnabled) {
                PlaylistBatchGlass(frame, Modifier.matchParentSize())
            }

            if (sortMode != null) {
                var sortMenuOpen by remember { mutableStateOf(false) }
                Box(Modifier.align(Alignment.CenterStart).size(touchSize)
                    .graphicsLayer { alpha = 1f - referenceCardSmoothPhase(progress.value, .03f, .34f) },
                    contentAlignment = Alignment.Center) {
                    if (!active) PlaylistBatchIcon(LumenIcons.Sort, "排序", "playlist_sort_btn",
                        enabled = nearClosed && visibleSongs.isNotEmpty() && !busy,
                        onClick = { sortMenuOpen = true })
                    else Icon(LumenIcons.Sort, null, Modifier.size(PageHeaderMetrics.IconSize))
                    DropdownMenu(expanded = sortMenuOpen, onDismissRequest = { sortMenuOpen = false }) {
                        PlaylistSortMode.entries.forEach { mode ->
                            DropdownMenuItem(
                                text = { Text(mode.label) },
                                trailingIcon = if (mode == sortMode) {
                                    { Icon(LumenIcons.Check, contentDescription = null) }
                                } else null,
                                onClick = { sortMenuOpen = false; onSortModeChange(mode) },
                            )
                        }
                    }
                }
            }
            Box(Modifier.align(Alignment.CenterEnd).size(touchSize)
                .onboardingAnchor("playlist_batch_btn", enabled = !active && visibleSongs.isNotEmpty())
                .graphicsLayer { alpha = 1f - referenceCardSmoothPhase(progress.value, .03f, .34f) },
                contentAlignment = Alignment.Center) {
                if (!active) PlaylistBatchIcon(LumenIcons.Checklist, "批量操作", "playlist_batch_enter",
                    enabled = nearClosed && visibleSongs.isNotEmpty() && !busy, onClick = selection::start)
                else Icon(LumenIcons.Checklist, null, Modifier.size(PageHeaderMetrics.IconSize))
            }
            if (active || showBatchControls) {
                val acceptsInput = active && nearOpen
                Box(Modifier.align(Alignment.CenterStart).size(touchSize).graphicsLayer {
                    translationX = frame.value.sourceCenter.x - touchPx / 2f
                    val radius = touchPx / 2f - insetPx
                    scaleX = (frame.value.sourceRadius / radius).coerceIn(.72f, 1.06f)
                    scaleY = scaleX
                    alpha = referenceCardSmoothPhase(progress.value, .26f, .63f)
                }.then(if (acceptsInput) Modifier else Modifier.clearAndSetSemantics { }),
                    contentAlignment = Alignment.Center) {
                    val label = if (allSelected) "取消全选" else "全选"
                    GlassIconButton(onClick = { selection.toggleAll(visibleSongs) },
                        modifier = Modifier.fillMaxSize().testTag("playlist_batch_select_all"),
                        enabled = acceptsInput && !busy && visibleSongs.isNotEmpty(), trackSource = false,
                        elasticTap = true) {
                        PlaylistSelectAllGlyph(allSelected, label)
                    }
                }
                Box(Modifier.matchParentSize().padding(start = touchSize + 6.dp, end = capsuleWidth + 8.dp)
                    .graphicsLayer {
                        val gap = 6.dp.toPx()
                        alpha = playlistBatchCountAlpha(progress.value, frame.value, touchPx + gap, gap + insetPx)
                        translationX = 7.dp.toPx() * (1f - alpha)
                    }.then(if (acceptsInput) Modifier else Modifier.clearAndSetSemantics { }),
                    contentAlignment = Alignment.CenterStart) {
                    Text("已选 $displayedCount 首",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium, fontFeatureSettings = "tnum"),
                        color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
                        overflow = TextOverflow.Ellipsis)
                }
                Row(Modifier.align(Alignment.CenterEnd).width(capsuleWidth).height(touchSize)
                    .graphicsLayer { alpha = referenceCardSmoothPhase(progress.value, .26f, .84f) }
                    .drawWithContent {
                        val left = (frame.value.body.left - (widthPx - capsulePx)).coerceIn(0f, size.width)
                        clipRect(left = left) { this@drawWithContent.drawContent() }
                    }.then(if (active) Modifier.testTag("playlist_batch_actions") else Modifier)
                    .then(if (acceptsInput) Modifier else Modifier.clearAndSetSemantics { }),
                    verticalAlignment = Alignment.CenterVertically) {
                    val enableActions = acceptsInput && !busy && selection.selectedCount > 0
                    val iconSize = Modifier.width(slotWidth).height(touchSize)
                    PlaylistBatchIcon(LumenIcons.QueueMusic, "下一首播放", "playlist_batch_next",
                        enableActions, onPlayNext, iconSize)
                    PlaylistBatchIcon(LumenIcons.PlaylistAdd, "收藏到歌单", "playlist_batch_collect",
                        enableActions, onCollect, iconSize, trackSource = true)
                    if (canRemove) PlaylistBatchIcon(LumenIcons.DeleteOutline,
                        if (removeFromFavorites) "取消收藏" else "删除", "playlist_batch_remove",
                        enableActions, onRemove, iconSize, trackSource = removeFromFavorites)
                }
            }
        }
    }
}

@Composable
private fun PlaylistSelectAllGlyph(allSelected: Boolean, label: String) {
    val color = LocalContentColor.current
    val rear = remember {
        Path().apply {
            moveTo(8.5f, 3.5f)
            lineTo(17.6f, 3.5f)
            quadraticTo(20.5f, 3.5f, 20.5f, 6.4f)
            lineTo(20.5f, 16.3f)
        }
    }
    Canvas(Modifier.size(PageHeaderMetrics.IconSize).semantics { contentDescription = label }) {
        val unit = size.minDimension / 24f
        val stroke = Stroke(2.1f * unit, cap = StrokeCap.Round)
        withTransform({ scale(unit, unit, pivot = Offset.Zero) }) {
            drawPath(rear, color.copy(alpha = color.alpha * .72f), style = Stroke(2.1f, cap = StrokeCap.Round))
        }
        drawRoundRect(color, Offset(3.5f * unit, 6.5f * unit), Size(13.7f * unit, 14f * unit),
            CornerRadius(2.5f * unit), style = stroke)
        repeat(2) { index ->
            val line = 10.9f + 5.1f * index
            drawCircle(color, 1.25f * unit, Offset(7.4f * unit, line * unit),
                style = if (allSelected) Fill else Stroke(1.20f * unit))
            drawLine(color, Offset(10.4f * unit, line * unit), Offset(14.0f * unit, line * unit),
                strokeWidth = 2.0f * unit, cap = StrokeCap.Round)
        }
    }
}

@Composable
private fun PlaylistBatchIcon(
    icon: ImageVector, label: String, tag: String, enabled: Boolean, onClick: () -> Unit,
    modifier: Modifier = Modifier.size(PageHeaderMetrics.TouchSize),
    trackSource: Boolean = false,
) {
    GlassIconButton(onClick, modifier.testTag(tag),
        enabled = enabled, trackSource = trackSource, elasticTap = true) {
        Icon(icon, label, Modifier.size(PageHeaderMetrics.IconSize))
    }
}

@Composable
internal fun RowScope.PlaylistPlayAllControl(
    canPlay: Boolean,
    onPlayAll: () -> Unit,
    buttonTag: String = "playlist_play_all",
) {
    // 苹果歌单式居中胶囊播放键：玻璃材质与原来一致（clearLiquidGlass 同角色），形状改为胶囊，
    // 胶囊内只有原来的播放三角、居中，不带文字。
    val playInteraction = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
        Box(
            Modifier.width(180.dp).height(PageHeaderMetrics.TouchSize)
                .clickable(
                    interactionSource = playInteraction,
                    indication = rememberGlassIconIndication(GlassPressKind.Action),
                    enabled = canPlay,
                    role = Role.Button,
                    onClick = onPlayAll,
                )
                .testTag(buttonTag)
                .clearLiquidGlass(
                    RoundedCornerShape(percent = 50),
                    role = com.songguomusic.app.ui.glass.UiLayerSpec.FloatingControlRole,
                ),
            contentAlignment = Alignment.Center,
        ) {
            SoftLiquidIcon(SoftLiquidGlyph.PLAY, contentDescription = "播放全部",
                modifier = Modifier.size(PageHeaderMetrics.IconSize),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = if (canPlay) 1f else .4f))
        }
    }
}
