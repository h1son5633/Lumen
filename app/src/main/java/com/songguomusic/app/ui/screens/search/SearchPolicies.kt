package com.songguomusic.app.ui.screens.search

import androidx.compose.ui.graphics.Color
import com.songguomusic.app.data.model.MusicSource
import com.songguomusic.app.data.model.Song
import com.songguomusic.app.data.plugins.InstalledMusicPlugin
import com.songguomusic.app.data.plugins.PluginAppSource
import com.songguomusic.app.ui.motion.referenceCardSmoothPhase
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeoutOrNull

internal data class SearchCardPalette(
    val glassColor: Color,
) {
    val secondaryText: Color get() = Color.White.copy(alpha = 0.86f)
}

/** Keep the same cover color as the MiniPlayer; reflection and transparency come from its material. */
internal fun deriveSearchCardPalette(glassColor: Color): SearchCardPalette {
    val source = glassColor.takeIf {
        it != Color.Unspecified && it.alpha > 0.01f &&
            it.red.isFinite() && it.green.isFinite() && it.blue.isFinite()
    }?.copy(alpha = 1f) ?: Color(0xFF33573E)
    return SearchCardPalette(source)
}

internal data class CatalogSearchKey(
    val query: String,
    val source: MusicSource,
    val kind: SearchResultKind,
    val pluginScope: String? = null,
)

/** Reuse only this exact query/source/kind's real results, never another provider's content. */
internal fun retainSearchContent(displayed: CatalogSearchKey?, requested: CatalogSearchKey,
    onlineEnabled: Boolean): Boolean = onlineEnabled && requested.query.isNotBlank() &&
    requested.source != MusicSource.LOCAL && displayed == requested

/** Used on the ViewModel's main dispatcher; an explicit submit releases the typing wait. */
internal class SearchRequestDebouncer<K>(private val waitMs: Long = 350L) {
    private class Pending<K>(val key: K, val signal: CompletableDeferred<Unit>)
    private var pending: Pending<K>? = null
    private var immediateKey: K? = null

    fun clearSubmit() {
        immediateKey = null
    }

    fun restart(key: K) {
        immediateKey = key
    }

    fun submit(key: K) {
        val waiting = pending
        if (waiting != null && waiting.key == key) {
            immediateKey = null
            waiting.signal.complete(Unit)
        } else {
            // setQuery and submit run together before combine consumes the new query.
            immediateKey = key
        }
    }

    suspend fun await(key: K) {
        if (immediateKey == key) {
            immediateKey = null
            return
        }
        // A submit for an obsolete source/query must not affect later typing.
        immediateKey = null
        val waiting = Pending(key, CompletableDeferred<Unit>())
        pending = waiting
        try {
            withTimeoutOrNull(waitMs) { waiting.signal.await() }
        } finally {
            if (pending === waiting) pending = null
        }
    }
}

/**
 * One selectable entry in the in-search source switcher (upstream v1.0.44
 * "free inline search source switcher", adapted to Lumen). Built-in sources
 * are one entry each; every searchable plugin is its own entry instead of a
 * single aggregated PLUGIN placeholder.
 */
internal data class SearchSourceOption(
    val source: MusicSource,
    val pluginId: String? = null,
    val pluginName: String? = null,
) {
    val selectionKey: String
        get() = if (source == MusicSource.PLUGIN && !pluginId.isNullOrBlank()) {
            "plugin:$pluginId"
        } else {
            "builtin:${source.name}"
        }

    val displayName: String
        get() = if (source == MusicSource.PLUGIN) pluginName ?: source.displayName else source.displayName
}

/** Expands [availableSources] into switcher entries, one per searchable plugin. */
internal fun buildSearchSourceOptions(
    availableSources: List<MusicSource>,
    searchablePlugins: List<InstalledMusicPlugin> = emptyList(),
): List<SearchSourceOption> = buildList {
    for (source in availableSources) {
        if (source == MusicSource.PLUGIN) {
            for (plugin in searchablePlugins.distinctBy { it.manifest.id }) {
                add(SearchSourceOption(MusicSource.PLUGIN, plugin.manifest.id, plugin.manifest.name))
            }
        } else {
            add(SearchSourceOption(source))
        }
    }
}

internal data class SearchSourceScope(
    val source: MusicSource,
    /** Effective selection key: "builtin:<SOURCE>" or "plugin:<id>". */
    val selectionKey: String = "builtin:${source.name}",
    val pluginId: String? = null,
    val pluginName: String? = null,
    val plugin: PluginAppSource? = null,
    val unavailableMessage: String? = null,
) {
    val pluginScope: String?
        get() = plugin?.let { "${it.id}\u0000${it.scope}\u0000${it.contentHash}" }

    fun includes(song: Song): Boolean =
        song.source == source && (pluginId == null || song.pluginId == pluginId)
}

private fun pluginSearchScope(
    selectionKey: String,
    pluginId: String,
    fallbackName: String?,
    installedPlugins: List<InstalledMusicPlugin>,
    searchablePlugins: Set<String>,
    pluginSnapshots: Map<String, PluginAppSource>,
): SearchSourceScope {
    val installed = installedPlugins.firstOrNull { it.manifest.id == pluginId }
    val name = installed?.manifest?.name ?: fallbackName ?: "此插件音源"
    val target = pluginSnapshots[pluginId]?.takeIf {
        it.id == pluginId && it.contentHash == installed?.contentHash
    }
    val unavailable = when {
        installed == null -> "${name}暂不可用"
        !installed.enabled -> "${name}已停用，请在音源管理中开启"
        "search" !in installed.capabilities -> "${name}暂不支持搜索"
        pluginId !in searchablePlugins -> "请先登录${name}后再搜索"
        target == null -> "正在准备${name}，请稍候"
        else -> null
    }
    return SearchSourceScope(MusicSource.PLUGIN, selectionKey, pluginId, name, target, unavailable)
}

/**
 * The search source is no longer locked to the browsing source: an explicit
 * in-search pick ([selectedSearchSelection], persisted) wins, then the
 * browsing source as the default, then the first available option. A browsing
 * source that is not currently searchable keeps its old "please log in"
 * unavailable scope instead of silently switching to another source.
 */
internal fun resolveSearchSourceScope(
    selectedSearchSelection: String?,
    browsingSelection: String?,
    availableOptions: List<SearchSourceOption>,
    installedPlugins: List<InstalledMusicPlugin>,
    searchablePlugins: Set<String>,
    pluginSnapshots: Map<String, PluginAppSource>,
): SearchSourceScope {
    val chosen = selectedSearchSelection?.let { key ->
        availableOptions.firstOrNull { it.selectionKey == key }
    } ?: browsingSelection?.let { key ->
        availableOptions.firstOrNull { it.selectionKey == key }
    }
    if (chosen == null) {
        // No explicit pick and the browsing source is not searchable right now:
        // preserve the pre-existing unavailable scope for it.
        if (selectedSearchSelection == null && browsingSelection != null) {
            val pluginId = browsingSelection.takeIf { it.startsWith("plugin:") }?.substringAfter(':')
            if (!pluginId.isNullOrBlank()) {
                return pluginSearchScope(browsingSelection, pluginId, null,
                    installedPlugins, searchablePlugins, pluginSnapshots)
            }
            val builtin = searchSourceOptions.firstOrNull {
                it != MusicSource.PLUGIN && browsingSelection == "builtin:${it.name}"
            }
            if (builtin != null) {
                return SearchSourceScope(
                    source = builtin,
                    selectionKey = browsingSelection,
                    unavailableMessage = "请先登录${builtin.displayName}后再搜索",
                )
            }
        }
        val fallback = availableOptions.firstOrNull()
            ?: return SearchSourceScope(MusicSource.NETEASE)
        return resolveSearchSourceScope(fallback.selectionKey, null, availableOptions,
            installedPlugins, searchablePlugins, pluginSnapshots)
    }
    if (chosen.source == MusicSource.PLUGIN && !chosen.pluginId.isNullOrBlank()) {
        return pluginSearchScope(chosen.selectionKey, chosen.pluginId, chosen.pluginName,
            installedPlugins, searchablePlugins, pluginSnapshots)
    }
    return SearchSourceScope(source = chosen.source, selectionKey = chosen.selectionKey)
}

internal data class SearchSourceIconPose(val scaleX: Float, val scaleY: Float, val offsetYDp: Float)

/** Follow the card's current progress, including when the user reverses it. */
internal fun searchSourceIconPose(progress: Float): SearchSourceIconPose {
    val arrival = referenceCardSmoothPhase(progress, .10f, .53f)
    val rebound = referenceCardSmoothPhase(progress, .32f, .64f) *
        (1f - referenceCardSmoothPhase(progress, .70f, .96f))
    val size = .66f + .34f * arrival
    return SearchSourceIconPose(
        scaleX = size + .19f * rebound,
        scaleY = size + .15f * rebound,
        offsetYDp = 4f * (1f - arrival) - 1.5f * rebound,
    )
}

/**
 * Mutually exclusive surfaces attached to the search field on the home page.
 *
 * Keeping this as one value avoids the old invalid state where tapping the source icon opened
 * both the source picker and the full search surface at the same time.
 */
internal enum class HomeSearchSurface {
    NONE,
    SEARCH,
    SOURCE_PICKER,
}

internal enum class HomeSearchEvent {
    SEARCH_FIELD_TAPPED,
    SOURCE_BUTTON_TAPPED,
    SOURCE_SELECTED,
    DISMISS,
}

internal fun reduceHomeSearchSurface(
    current: HomeSearchSurface,
    event: HomeSearchEvent,
): HomeSearchSurface = when (event) {
    HomeSearchEvent.SEARCH_FIELD_TAPPED -> HomeSearchSurface.SEARCH
    HomeSearchEvent.SOURCE_BUTTON_TAPPED -> {
        if (current == HomeSearchSurface.SOURCE_PICKER) HomeSearchSurface.NONE
        else HomeSearchSurface.SOURCE_PICKER
    }
    HomeSearchEvent.SOURCE_SELECTED,
    HomeSearchEvent.DISMISS,
    -> HomeSearchSurface.NONE
}

/** Action to perform for one system-back press while the home search UI is active. */
internal enum class SearchBackAction {
    HIDE_IME,
    COLLAPSE_SOURCE_PICKER,
    CLOSE_SEARCH,
    PROPAGATE,
}

/** Edge-back and cancelled/dragged taps must never dismiss the popup scrim. */
internal fun isSearchDismissTap(
    startX: Float,
    width: Float,
    edgeInset: Float,
    maxDistance: Float,
    touchSlop: Float,
): Boolean = startX > edgeInset && startX < width - edgeInset && maxDistance <= touchSlop

/**
 * Resolves back in visible-layer order. The IME always gets the first back press; the search
 * surface remains mounted so a second back press can close it without losing the current query.
 */
internal fun searchBackAction(
    searchVisible: Boolean,
    sourcePickerVisible: Boolean,
    imeVisible: Boolean,
): SearchBackAction = when {
    imeVisible -> SearchBackAction.HIDE_IME
    sourcePickerVisible -> SearchBackAction.COLLAPSE_SOURCE_PICKER
    searchVisible -> SearchBackAction.CLOSE_SEARCH
    else -> SearchBackAction.PROPAGATE
}
