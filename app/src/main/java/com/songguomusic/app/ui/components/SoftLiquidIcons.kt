package com.songguomusic.app.ui.components

import android.content.res.Resources
import androidx.compose.foundation.Image
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import com.songguomusic.app.ui.motion.LocalSongMotion
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.songguomusic.app.R
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics

/** 附件原图中的中性珍珠白。 */
val SoftLiquidPearlWhite = Color(0xFFF6F1E6)

internal val SoftLiquidActiveOnLight = Color(0xFFBE102F)
private val SoftLiquidActiveOnDark = Color(0xFFFF7085)

/** Selected navigation foreground colors. */
internal object SoftLiquidNavigationSelection {
    val icon = Color(0xFFFA233B)
    val label = SoftLiquidActiveOnLight
}

/** Active foreground follows the surface's existing ink polarity. */
val SoftLiquidActiveTint: Color
    @Composable get() = if (LocalGlassDarkInk.current ||
        (LocalCoverAmbient.current == null && MaterialTheme.colorScheme.onSurface.luminance() < .4f)
    ) SoftLiquidActiveOnLight else SoftLiquidActiveOnDark

/**
 * 公共图标语义。字形已按苹果 SF Symbols 路数重绘为实心饱满矢量（见 LumenIcons），
 * 语义与原 Soft Liquid 图标一致；旧珍珠质感位图/矢量资源保留在 res 中未删除，
 * 代码不再引用，可随时回滚。
 */
enum class SoftLiquidGlyph {
    PREVIOUS,
    NEXT,
    PLAY,
    PAUSE,
    SHUFFLE,
    REPEAT_ONE,
    SEQUENTIAL,
    LOOP_ALL,
    FAVORITE_OUTLINE,
    FAVORITE_FILLED,
    QUEUE,
    TIMER,
    COMMENT,
    SETTINGS,
    HOME,
    LIBRARY,
    IMMERSIVE,
    USER,
    APPEARANCE,
    PLAYBACK_SEARCH,
    LISTENING_ARCHIVE,
    BACKUP_RESTORE,
    UPDATE_DOWNLOAD,
    STATEMENT,
    ALBUM,
    NETEASE_ROAM,
    NETEASE_HEARTBEAT,
}

/**
 * 显示 LumenIcons 矢量字形，颜色完全由 tint 决定（含 alpha）。
 * 状态字形（播放/暂停、播放模式）之间沿用原来的权重交叉淡入淡出。
 */
@Composable
fun SoftLiquidIcon(
    glyph: SoftLiquidGlyph,
    tint: Color = SoftLiquidPearlWhite,
    contentDescription: String? = null,
    modifier: Modifier = Modifier,
    originalArtwork: Boolean = false,
) {
    if (originalArtwork) {
        val drawable = originalSoftLiquidDrawableFor(glyph)
        if (drawable != null) {
            SoftLiquidOriginalIconImage(drawable, tint, contentDescription, modifier)
            return
        }
    }
    val motion = LocalSongMotion.current
    if (glyph == SoftLiquidGlyph.FAVORITE_OUTLINE || glyph == SoftLiquidGlyph.FAVORITE_FILLED) {
        SoftLiquidFavoriteIcon(glyph, tint, contentDescription, modifier)
        return
    }
    val states = softLiquidStateGlyphs(glyph)
    if (states != null) {
        // A repeated PLAY -> PAUSE -> PLAY retargets the weights already on screen. It must
        // not recreate PLAY at alpha zero or retain a second semantic image during the blend.
        val weights = remember(states) {
            Animatable(softLiquidGlyphTargetWeights(states.indexOf(glyph)), SoftLiquidGlyphWeights.VectorConverter)
        }
        LaunchedEffect(glyph, motion, weights) {
            val target = softLiquidGlyphTargetWeights(states.indexOf(glyph))
            if (!motion.animationsEnabled) weights.snapTo(target)
            else weights.animateTo(target, motion.fade())
        }
        val semantics = if (contentDescription == null) Modifier else Modifier.semantics {
            this.contentDescription = contentDescription
            role = Role.Image
        }
        Box(modifier.then(semantics), contentAlignment = Alignment.Center) {
            // Sizing child keeps the 24dp intrinsic size when the caller sets none;
            // state layers match the box so larger caller sizes scale the glyph.
            SoftLiquidIconImage(glyph, Color.Transparent, null, Modifier.alpha(0f))
            states.forEachIndexed { index, state ->
                val opacity = {
                    if (motion.animationsEnabled) weights.value[index].coerceIn(0f, 1f)
                    else if (state == glyph) 1f else 0f
                }
                SoftLiquidIconImage(state, tint, null, Modifier.matchParentSize()
                    // Zero-weight states retain their bounded slot but submit no pixels.
                    .drawWithContent { if (opacity() > 0f) drawContent() }
                    .graphicsLayer { alpha = opacity() })
            }
        }
    } else SoftLiquidIconImage(glyph, tint, contentDescription, modifier)
}

/**
 * 收藏图标在描边/实心两态之间交叉淡入淡出，tint 同步插值；
 * 只在真实变化时分配动画，与原实现一致。
 */
@Composable
private fun SoftLiquidFavoriteIcon(
    glyph: SoftLiquidGlyph,
    tint: Color,
    contentDescription: String?,
    modifier: Modifier,
) {
    val targetOpacity = tint.alpha.coerceIn(0f, 1f)
    var settledGlyph by remember { mutableStateOf(glyph) }
    var settledTint by remember { mutableStateOf(tint) }
    var settledOpacity by remember { mutableFloatStateOf(targetOpacity) }
    var fromGlyph by remember { mutableStateOf(glyph) }
    var fromTint by remember { mutableStateOf(tint) }
    var fromOpacity by remember { mutableFloatStateOf(targetOpacity) }
    var transition by remember { mutableStateOf<Animatable<Float, *>?>(null) }

    if (settledGlyph != glyph || settledTint != tint || settledOpacity != targetOpacity) {
        val currentProgress = transition?.value ?: 1f
        fromGlyph = settledGlyph
        fromTint = lerp(fromTint, settledTint, currentProgress)
        fromOpacity = fromOpacity + (settledOpacity - fromOpacity) * currentProgress
        settledGlyph = glyph
        settledTint = tint
        settledOpacity = targetOpacity
        transition = Animatable(0f)
    }

    val activeTransition = transition
    if (activeTransition != null) {
        val motion = LocalSongMotion.current
        LaunchedEffect(activeTransition, settledGlyph, settledTint, settledOpacity) {
            activeTransition.animateTo(1f, motion.fade())
            fromGlyph = settledGlyph
            fromTint = settledTint
            fromOpacity = settledOpacity
            if (transition === activeTransition) transition = null
        }
    }

    val progress = activeTransition?.value ?: 1f
    val color = if (activeTransition == null) tint else lerp(fromTint, settledTint, progress)
    val opacity = if (activeTransition == null) targetOpacity
        else fromOpacity + (settledOpacity - fromOpacity) * progress
    val semantics = if (contentDescription == null) Modifier else Modifier.semantics {
        this.contentDescription = contentDescription
        role = Role.Image
    }
    Box(modifier.then(semantics), contentAlignment = Alignment.Center) {
        Image(
            imageVector = lumenVectorFor(settledGlyph),
            contentDescription = null,
            modifier = Modifier.alpha(0f),
            contentScale = ContentScale.Fit,
        )
        if (activeTransition != null && fromGlyph != settledGlyph) {
            Image(
                imageVector = lumenVectorFor(fromGlyph),
                contentDescription = null,
                modifier = Modifier.matchParentSize().alpha(opacity * (1f - progress)),
                contentScale = ContentScale.Fit,
                colorFilter = ColorFilter.tint(color.copy(alpha = 1f)),
            )
        }
        Image(
            imageVector = lumenVectorFor(settledGlyph),
            contentDescription = null,
            modifier = Modifier.matchParentSize().alpha(
                if (activeTransition != null && fromGlyph != settledGlyph) opacity * progress else opacity
            ),
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(color.copy(alpha = 1f)),
        )
    }
}

@Composable
private fun SoftLiquidIconImage(glyph: SoftLiquidGlyph, tint: Color, contentDescription: String?, modifier: Modifier) {
    Image(
        imageVector = lumenVectorFor(glyph),
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = ContentScale.Fit,
        colorFilter = ColorFilter.tint(tint),
    )
}

/**
 * 底部导航四图标恢复原版珍珠 artwork（位图/珍珠渐变矢量，资源仍在 res 中）。
 * 仅底栏调用点传 originalArtwork=true；其余位置继续走 LumenIcons。
 * tint 逻辑与原版一致：近珍珠白时不加滤镜保留原图高光，激活态 Modulate 上色。
 */
private fun originalSoftLiquidDrawableFor(glyph: SoftLiquidGlyph): Int? = when (glyph) {
    SoftLiquidGlyph.HOME -> R.drawable.soft_liquid_home
    SoftLiquidGlyph.LIBRARY -> R.drawable.soft_liquid_library
    SoftLiquidGlyph.LISTENING_ARCHIVE -> R.drawable.soft_liquid_listening_archive
    SoftLiquidGlyph.SETTINGS -> R.drawable.soft_liquid_settings
    SoftLiquidGlyph.FAVORITE_OUTLINE,
    SoftLiquidGlyph.FAVORITE_FILLED -> R.drawable.soft_liquid_favorite
    SoftLiquidGlyph.SHUFFLE -> R.drawable.soft_liquid_shuffle
    SoftLiquidGlyph.REPEAT_ONE -> R.drawable.soft_liquid_repeat_one
    SoftLiquidGlyph.SEQUENTIAL -> R.drawable.soft_liquid_sequential
    SoftLiquidGlyph.LOOP_ALL -> R.drawable.soft_liquid_loop_all
    SoftLiquidGlyph.IMMERSIVE -> R.drawable.soft_liquid_immersive
    else -> null
}

private fun preservesOriginalSoftLiquidPearl(tint: Color): Boolean =
    tint.red >= 0.94f && tint.green >= 0.92f && tint.blue >= 0.88f

@Composable
private fun SoftLiquidOriginalIconImage(drawable: Int, tint: Color, contentDescription: String?, modifier: Modifier) {
    Image(
        painter = painterResource(drawable),
        contentDescription = contentDescription,
        modifier = modifier.alpha(tint.alpha.coerceIn(0f, 1f)),
        contentScale = ContentScale.Fit,
        colorFilter = if (preservesOriginalSoftLiquidPearl(tint)) {
            null
        } else {
            ColorFilter.tint(
                color = tint,
                blendMode = BlendMode.Modulate,
            )
        },
    )
}

/**
 * 矢量字形无需预解码；保留入口兼容 AppRoot 的预热调用。
 */
@Suppress("UNUSED_PARAMETER")
internal suspend fun prepareSoftLiquidPlaybackArtwork(resources: Resources) = Unit

@Composable
fun SoftLiquidSettingsIcon(
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = SoftLiquidPearlWhite,
) {
    SoftLiquidIcon(
        glyph = SoftLiquidGlyph.SETTINGS,
        tint = tint,
        contentDescription = contentDescription,
        modifier = modifier,
    )
}

internal fun lumenVectorFor(glyph: SoftLiquidGlyph): ImageVector = when (glyph) {
    SoftLiquidGlyph.PREVIOUS -> LumenIcons.Previous
    SoftLiquidGlyph.NEXT -> LumenIcons.Next
    SoftLiquidGlyph.PLAY -> LumenIcons.Play
    SoftLiquidGlyph.PAUSE -> LumenIcons.Pause
    SoftLiquidGlyph.SHUFFLE -> LumenIcons.Shuffle
    SoftLiquidGlyph.REPEAT_ONE -> LumenIcons.RepeatOne
    SoftLiquidGlyph.SEQUENTIAL -> LumenIcons.Sequential
    SoftLiquidGlyph.LOOP_ALL -> LumenIcons.LoopAll
    SoftLiquidGlyph.FAVORITE_OUTLINE -> LumenIcons.FavoriteOutline
    SoftLiquidGlyph.FAVORITE_FILLED -> LumenIcons.FavoriteFilled
    SoftLiquidGlyph.QUEUE -> LumenIcons.Queue
    SoftLiquidGlyph.TIMER -> LumenIcons.Timer
    SoftLiquidGlyph.COMMENT -> LumenIcons.Comment
    SoftLiquidGlyph.SETTINGS -> LumenIcons.Settings
    SoftLiquidGlyph.HOME -> LumenIcons.Home
    SoftLiquidGlyph.LIBRARY -> LumenIcons.Library
    SoftLiquidGlyph.IMMERSIVE -> LumenIcons.Immersive
    SoftLiquidGlyph.USER -> LumenIcons.User
    SoftLiquidGlyph.APPEARANCE -> LumenIcons.Appearance
    SoftLiquidGlyph.PLAYBACK_SEARCH -> LumenIcons.PlaybackSearch
    SoftLiquidGlyph.LISTENING_ARCHIVE -> LumenIcons.ListeningArchive
    SoftLiquidGlyph.BACKUP_RESTORE -> LumenIcons.BackupRestore
    SoftLiquidGlyph.UPDATE_DOWNLOAD -> LumenIcons.UpdateDownload
    SoftLiquidGlyph.STATEMENT -> LumenIcons.Statement
    SoftLiquidGlyph.ALBUM -> LumenIcons.Album
    SoftLiquidGlyph.NETEASE_ROAM -> LumenIcons.Roam
    SoftLiquidGlyph.NETEASE_HEARTBEAT -> LumenIcons.Heartbeat
}
