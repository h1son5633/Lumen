package com.songguomusic.app

import com.songguomusic.app.data.model.MusicSource
import com.songguomusic.app.data.model.Song
import com.songguomusic.app.data.prefs.HomeModule
import com.songguomusic.app.data.prefs.restoredHomeModuleLayout
import com.songguomusic.app.data.remote.NETEASE_PERSONAL_FM_PLAYLIST_KEY
import com.songguomusic.app.data.remote.catalog.parseNeteasePlaylistSearch
import com.songguomusic.app.data.remote.parseNeteaseHeartbeatSongs
import com.songguomusic.app.data.remote.parseNeteasePersonalFmSongs
import com.songguomusic.app.player.PlayMode
import com.songguomusic.app.player.filterFreshPersonalFmSongs
import com.songguomusic.app.player.shouldAwaitPersonalFmAtTail
import com.songguomusic.app.player.shouldProactivelyExtendPersonalFm
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NeteaseModesAndPlaylistSearchTest {
    private val json = Json { ignoreUnknownKeys = true }

    private fun song(id: Long) = Song(
        id = id, title = "s$id", artist = "a", album = "", albumId = 0,
        durationMs = 0, path = null, dateAddedSec = 0, track = 0,
        source = MusicSource.NETEASE, remoteId = id.toString(),
    )

    @Test
    fun personalFmExtendsNearTailOnlyForFmQueue() {
        assertTrue(shouldProactivelyExtendPersonalFm(
            NETEASE_PERSONAL_FM_PLAYLIST_KEY, NETEASE_PERSONAL_FM_PLAYLIST_KEY,
            queueSize = 9, currentIndex = 5, playMode = PlayMode.LIST_LOOP, shuffleRemainingCount = 0,
        ))
        assertFalse(shouldProactivelyExtendPersonalFm(
            NETEASE_PERSONAL_FM_PLAYLIST_KEY, NETEASE_PERSONAL_FM_PLAYLIST_KEY,
            queueSize = 9, currentIndex = 0, playMode = PlayMode.LIST_LOOP, shuffleRemainingCount = 0,
        ))
        assertFalse(shouldProactivelyExtendPersonalFm(
            "NETEASE:HEARTBEAT", NETEASE_PERSONAL_FM_PLAYLIST_KEY,
            queueSize = 9, currentIndex = 8, playMode = PlayMode.LIST_LOOP, shuffleRemainingCount = 0,
        ))
        assertTrue(shouldAwaitPersonalFmAtTail(
            NETEASE_PERSONAL_FM_PLAYLIST_KEY, NETEASE_PERSONAL_FM_PLAYLIST_KEY,
            queueSize = 9, currentIndex = 8, playMode = PlayMode.LIST_LOOP, shuffleRemainingCount = 0,
        ))
        assertFalse(shouldAwaitPersonalFmAtTail(
            NETEASE_PERSONAL_FM_PLAYLIST_KEY, NETEASE_PERSONAL_FM_PLAYLIST_KEY,
            queueSize = 9, currentIndex = 7, playMode = PlayMode.LIST_LOOP, shuffleRemainingCount = 0,
        ))
    }

    @Test
    fun freshFmSongsSkipQueueAndFallBackPastRecentWindow() {
        val queue = (1L..15L).map(::song)
        assertEquals(listOf(16L), filterFreshPersonalFmSongs(listOf(song(3), song(16)), queue).map { it.id })
        // Everything already queued: only candidates outside the recent 12 may cycle back.
        assertEquals(listOf(1L), filterFreshPersonalFmSongs(listOf(song(15), song(1)), queue).map { it.id })
    }

    @Test
    fun parsesPersonalFmAndHeartbeatPayloads() {
        val fm = json.parseToJsonElement(
            """{"code":200,"data":[{"id":11,"name":"甲","ar":[{"id":1,"name":"歌手"}],"al":{"id":2,"name":"专辑","picUrl":"http://x/y.jpg"},"dt":1000},{"id":11,"name":"甲"}]}""",
        ) as JsonObject
        assertEquals(listOf(11L), parseNeteasePersonalFmSongs(fm, json).map { it.id })
        val heartbeat = json.parseToJsonElement(
            """{"code":200,"data":[{"songInfo":{"id":22,"name":"乙","ar":[],"al":{},"dt":2000}}]}""",
        ) as JsonObject
        assertEquals(listOf(22L), parseNeteaseHeartbeatSongs(heartbeat, json).map { it.id })
        val failed = json.parseToJsonElement("""{"code":301,"data":[]}""") as JsonObject
        assertTrue(parseNeteasePersonalFmSongs(failed, json).isEmpty())
    }

    @Test
    fun parsesPlaylistSearchPage() {
        val root = json.parseToJsonElement(
            """{"code":200,"result":{"playlistCount":3,"playlists":[
              {"id":99,"name":"歌单甲","coverImgUrl":"http://x/c.jpg","trackCount":12,"playCount":34567,"creator":{"nickname":"作者"}},
              {"id":0,"name":"坏行"}]}}""",
        ) as JsonObject
        val page = parseNeteasePlaylistSearch(root, offset = 0, limit = 20)
        assertEquals(1, page.items.size)
        assertEquals("99", page.items[0].id)
        assertEquals("作者", page.items[0].creatorName)
        assertEquals(12, page.items[0].trackCount)
        assertEquals(2, page.nextOffset)
        assertEquals(3, page.total)
    }

    @Test
    fun modePairModuleInsertsAfterRadarForOldLayouts() {
        val saved = listOf(
            HomeModule.NETEASE_DAILY.id,
            HomeModule.NETEASE_RADAR.id,
            HomeModule.WEEKLY_LISTENING.id,
            HomeModule.LISTENING_CURVE.id,
            HomeModule.NETEASE_LISTEN_STATS.id,
        )
        val layout = restoredHomeModuleLayout(saved, emptySet(), emptyList())
        assertEquals(
            listOf(
                HomeModule.NETEASE_DAILY,
                HomeModule.NETEASE_RADAR,
                HomeModule.NETEASE_MODE_PAIR,
                HomeModule.WEEKLY_LISTENING,
            ),
            layout.visible.filter { it != HomeModule.LISTENING_CURVE && it != HomeModule.NETEASE_LISTEN_STATS }
                .take(4),
        )
        // A layout that already knows the module (e.g. user hid it) is respected as-is.
        val hidden = restoredHomeModuleLayout(saved + HomeModule.NETEASE_MODE_PAIR.id,
            setOf(HomeModule.NETEASE_MODE_PAIR.id), emptyList())
        assertFalse(HomeModule.NETEASE_MODE_PAIR in hidden.visible)
    }
}
