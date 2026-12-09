package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import java.nio.file.Files
import java.time.LocalDate
import java.time.YearMonth

class MonthlyWrappedTest {
    private val song = MusicTrack("1", "Sunshine", "Artist", 180, null)
    private val other = MusicTrack("2", "Calm Night", "Other", 180, null)

    @Test fun aggregatesAndRanksMonthlyData() {
        val dir = Files.createTempDirectory("wrapped")
        try {
            val store = MonthlyListeningStore(dir.resolve("stats.json"))
            store.record(song, 40, LocalDate.of(2026, 1, 3), true)
            store.record(song, 20, LocalDate.of(2026, 1, 3), false)
            store.record(other, 60, LocalDate.of(2026, 1, 4), true)
            val report = store.report(YearMonth.of(2026, 1))
            assertEquals(120, report.totalListeningSeconds)
            assertEquals(2, report.qualifiedPlayCount)
            assertEquals("2", report.topSongs.first().track.videoId)
            assertEquals(2, report.topArtists.size)
        } finally { Files.walk(dir).sorted(java.util.Comparator.reverseOrder()).forEach(Files::deleteIfExists) }
    }

    @Test fun survivesRestartAndUsesFallbackMood() {
        val dir = Files.createTempDirectory("wrapped-restart")
        try {
            val path = dir.resolve("stats.json")
            MonthlyListeningStore(path).record(song, 31, LocalDate.of(2026, 2, 1), true)
            val reopened = MonthlyListeningStore(path).report(YearMonth.of(2026, 2))
            assertEquals(WrappedMood.HAPPY, reopened.mood)
            assertTrue(reopened.hasEnoughData)
        } finally { Files.walk(dir).sorted(java.util.Comparator.reverseOrder()).forEach(Files::deleteIfExists) }
    }

    @Test fun moodIsUndefinedWithoutReliableSignals() {
        val stat = ListeningTrackStat(MusicTrack("x", "Track", "Unknown", 100, null), 2, 100)
        assertEquals(WrappedMood.UNDEFINED, WrappedMoodClassifier.classify(listOf(stat)))
    }

    @Test fun trackerIgnoresSeekAndDeduplicatesQualifiedPlay() {
        val dir = Files.createTempDirectory("wrapped-tracker")
        try {
            val store = MonthlyListeningStore(dir.resolve("stats.json"))
            val fixedClock = java.time.Clock.fixed(java.time.Instant.parse("2026-03-10T10:00:00Z"), java.time.ZoneOffset.UTC)
            val tracker = ListeningStatisticsTracker(store, fixedClock)
            val shortSong = MusicTrack("s1", "Short", "Artist", 40, null)
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 0, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 4_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 24_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 28_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 32_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 36_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 40_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.flush()
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 40_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.onState(PlaybackState(queue = listOf(shortSong), currentIndex = 0, isPlaying = true, positionMs = 43_000, durationMs = 40_000, playbackRequestId = 7))
            tracker.flush()
            val report = store.report(java.time.YearMonth.of(2026, 3))
            assertEquals(23, report.totalListeningSeconds)
            assertEquals(1, report.qualifiedPlayCount)
        } finally { Files.walk(dir).sorted(java.util.Comparator.reverseOrder()).forEach(Files::deleteIfExists) }
    }
}

