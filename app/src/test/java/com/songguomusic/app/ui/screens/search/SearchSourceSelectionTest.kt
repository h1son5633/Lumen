package com.songguomusic.app.ui.screens.search

import com.songguomusic.app.data.model.MusicSource
import com.songguomusic.app.data.plugins.InstalledMusicPlugin
import com.songguomusic.app.data.plugins.PluginAppSource
import com.songguomusic.app.data.plugins.PluginManifest
import com.songguomusic.app.data.prefs.normalizeSearchSourceSelection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SearchSourceSelectionTest {
    private val plugin = InstalledMusicPlugin(
        manifest = PluginManifest(id = "mygotify", name = "MyGotify", version = "1.0.0"),
        enabled = true,
        capabilities = setOf("search", "signIn"),
        contentHash = "hash-1",
    )
    private val snapshot = PluginAppSource(
        id = "mygotify",
        name = "MyGotify",
        accountId = "u1",
        nickname = "User",
        avatarUrl = "",
        capabilities = setOf("search", "signIn"),
        scope = "scope-1",
        contentHash = "hash-1",
    )
    private val options = buildSearchSourceOptions(
        listOf(
            MusicSource.NETEASE, MusicSource.KUGOU, MusicSource.QQ,
            MusicSource.QISHUI, MusicSource.PLUGIN, MusicSource.LOCAL,
        ),
        listOf(plugin),
    )

    @Test
    fun optionsExpandEachSearchablePlugin() {
        assertEquals(
            listOf(
                "builtin:NETEASE", "builtin:KUGOU", "builtin:QQ",
                "builtin:QISHUI", "plugin:mygotify", "builtin:LOCAL",
            ),
            options.map(SearchSourceOption::selectionKey),
        )
    }

    @Test
    fun explicitPickWinsOverBrowsingSource() {
        val qq = resolveSearchSourceScope(
            selectedSearchSelection = "builtin:QQ",
            browsingSelection = "builtin:NETEASE",
            availableOptions = options,
            installedPlugins = listOf(plugin),
            searchablePlugins = setOf("mygotify"),
            pluginSnapshots = mapOf("mygotify" to snapshot),
        )
        assertEquals(MusicSource.QQ, qq.source)
        assertEquals("builtin:QQ", qq.selectionKey)
        assertNull(qq.unavailableMessage)

        val pickedPlugin = resolveSearchSourceScope(
            selectedSearchSelection = "plugin:mygotify",
            browsingSelection = "builtin:NETEASE",
            availableOptions = options,
            installedPlugins = listOf(plugin),
            searchablePlugins = setOf("mygotify"),
            pluginSnapshots = mapOf("mygotify" to snapshot),
        )
        assertEquals(MusicSource.PLUGIN, pickedPlugin.source)
        assertEquals("mygotify", pickedPlugin.pluginId)
        assertEquals(snapshot, pickedPlugin.plugin)
        assertNull(pickedPlugin.unavailableMessage)
    }

    @Test
    fun browsingSourceIsDefaultAndUnavailableBrowsingStaysUnavailable() {
        val browsing = resolveSearchSourceScope(
            selectedSearchSelection = null,
            browsingSelection = "builtin:KUGOU",
            availableOptions = options,
            installedPlugins = listOf(plugin),
            searchablePlugins = setOf("mygotify"),
            pluginSnapshots = mapOf("mygotify" to snapshot),
        )
        assertEquals(MusicSource.KUGOU, browsing.source)

        // Only-logged-in filtering removed QQ from options: keep the old
        // "please log in" scope instead of silently searching another source.
        val loggedOutOptions = buildSearchSourceOptions(listOf(MusicSource.NETEASE, MusicSource.LOCAL))
        val unavailable = resolveSearchSourceScope(
            selectedSearchSelection = null,
            browsingSelection = "builtin:QQ",
            availableOptions = loggedOutOptions,
            installedPlugins = emptyList(),
            searchablePlugins = emptySet(),
            pluginSnapshots = emptyMap(),
        )
        assertEquals(MusicSource.QQ, unavailable.source)
        assertEquals("请先登录QQ 音乐后再搜索", unavailable.unavailableMessage)
    }

    @Test
    fun stalePickFallsBackToBrowsingSource() {
        val scope = resolveSearchSourceScope(
            selectedSearchSelection = "plugin:gone",
            browsingSelection = "builtin:NETEASE",
            availableOptions = options,
            installedPlugins = listOf(plugin),
            searchablePlugins = setOf("mygotify"),
            pluginSnapshots = mapOf("mygotify" to snapshot),
        )
        assertEquals(MusicSource.NETEASE, scope.source)
    }

    @Test
    fun selectionNormalizationPreservesLegacyBuiltinsAndPlugins() {
        assertEquals("builtin:NETEASE", normalizeSearchSourceSelection("NETEASE"))
        assertEquals("builtin:QQ", normalizeSearchSourceSelection("builtin:QQ"))
        assertEquals("builtin:LOCAL", normalizeSearchSourceSelection("LOCAL"))
        assertEquals("plugin:mygotify", normalizeSearchSourceSelection("plugin:mygotify"))
        assertNull(normalizeSearchSourceSelection(null))
        assertNull(normalizeSearchSourceSelection(""))
        assertNull(normalizeSearchSourceSelection("PLUGIN"))
        assertNull(normalizeSearchSourceSelection("builtin:UNKNOWN"))
    }
}
