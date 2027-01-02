package com.songguomusic.app.lyrics

// Extracted from upstream LyricTimeline.kt (v1.0.47): only the preparation
// pieces the word-lyric renderer needs, without the rest of the timeline.
internal enum class LyricPreparation(val staggerMs: Long) { FIRST(0L), SECOND(32L) }
internal const val LYRIC_PREPARATION_MIN_MS = 125L

// The cue is in song time but delay() uses wall time. Keep the short-gap
// behaviour and aim for a 160 ms lead at 2x before staggering the pair.
internal fun lyricPreparationDelayMs(remainingMs: Long, slot: LyricPreparation): Long {
    val target = (remainingMs - 470L).coerceIn(38L, 1_400L)
    val latest = ((remainingMs - 160L) / 2L).coerceAtLeast(38L)
    return minOf(target, latest) + slot.staggerMs
}
