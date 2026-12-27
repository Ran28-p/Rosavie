package com.blueskyran.rosavie

import java.time.YearMonth
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class MonthlyWrappedUiTest {
    private val sampleTrack = MusicTrack("t1", "Sunshine", "Artist One", 180, "https://example.com/art.jpg")
    private val secondTrack = MusicTrack("t2", "Calm Night", "Artist Two", 200, null)

    private fun sampleReport(
        month: YearMonth = YearMonth.of(2026, 12),
        totalSeconds: Long = 3725L,
        qualifiedPlays: Long = 12L,
        topSongs: List<ListeningTrackStat> = listOf(
            ListeningTrackStat(sampleTrack, playCount = 7, listeningSeconds = 1260),
            ListeningTrackStat(secondTrack, playCount = 5, listeningSeconds = 1000),
        ),
        topArtists: List<ListeningArtistStat> = listOf(
            ListeningArtistStat("Artist One", playCount = 7, listeningSeconds = 1260),
            ListeningArtistStat("Artist Two", playCount = 5, listeningSeconds = 1000),
        ),
        dailyActivity: List<ListeningDayStat> = listOf(
            ListeningDayStat("2026-12-01", 600),
            ListeningDayStat("2026-12-12", 1800),
            ListeningDayStat("2026-12-20", 1325),
        ),
        mood: WrappedMood = WrappedMood.HAPPY,
    ) = MonthlyWrappedReport(
        month = month,
        totalListeningSeconds = totalSeconds,
        qualifiedPlayCount = qualifiedPlays,
        topSongs = topSongs,
        topArtists = topArtists,
        dailyActivity = dailyActivity,
        mood = mood,
    )

    @Test fun formatsListeningDurationForSecondsMinutesAndHours() {
        assertEquals("0 detik", formatListeningDuration(0))
        assertEquals("45 detik", formatListeningDuration(45))
        assertEquals("2 menit", formatListeningDuration(120))
        assertEquals("2 menit 5 detik", formatListeningDuration(125))
        assertEquals("1 jam 2 menit", formatListeningDuration(3725))
        assertEquals("2 jam", formatListeningDuration(7200))
    }

    @Test fun guardsMonthNavigationAgainstFutureMonths() {
        val today = YearMonth.of(2026, 12)
        assertEquals(YearMonth.of(2026, 11), moveWrappedMonth(today, -1, today))
        assertEquals(today, moveWrappedMonth(today, 1, today))
        assertEquals(today, moveWrappedMonth(YearMonth.of(2026, 11), 1, today))
        assertEquals(today, moveWrappedMonth(YearMonth.of(2026, 11), 5, today))
    }

    @Test fun buildsEmptyAndPartialModelsWithoutRankingClaims() {
        val empty = MonthlyWrappedUiModel.from(
            sampleReport(totalSeconds = 0, qualifiedPlays = 0, topSongs = emptyList(), topArtists = emptyList(), dailyActivity = emptyList(), mood = WrappedMood.UNDEFINED),
        )
        assertFalse(empty.hasEnoughData)
        assertFalse(empty.isPartialData)
        assertNull(empty.topSong)
        assertNull(empty.topArtist)
        assertNull(empty.mostActiveDay)

        val partial = MonthlyWrappedUiModel.from(
            sampleReport(totalSeconds = 120, qualifiedPlays = 0, topSongs = listOf(ListeningTrackStat(sampleTrack, 0, 120)), topArtists = listOf(ListeningArtistStat("Artist One", 0, 120))),
        )
        assertFalse(partial.hasEnoughData)
        assertTrue(partial.isPartialData)
        assertEquals("2 menit", partial.totalListeningLabel)
        assertNull(partial.topSong)
        assertNull(partial.topArtist)
    }

    @Test fun buildsFullModelWithMostActiveDayAndMood() {
        val model = MonthlyWrappedUiModel.from(sampleReport())
        assertTrue(model.hasEnoughData)
        assertFalse(model.isPartialData)
        assertEquals("1 jam 2 menit", model.totalListeningLabel)
        assertEquals("t1", model.topSong?.track?.videoId)
        assertEquals("Artist One", model.topArtist?.artist)
        assertEquals("2026-12-12", model.mostActiveDay?.date)
        assertEquals("#HAPPY", model.mood.hashtag)
    }

    @Test fun storyStateOpensSevenCardsOnlyWhenReportHasEnoughData() {
        val emptyReport = sampleReport(totalSeconds = 0, qualifiedPlays = 0, topSongs = emptyList())
        val closed = WrappedStoryState().open(emptyReport)
        assertFalse(closed.isOpen)
        assertEquals(0, closed.cardIndex)
        assertEquals(7, closed.cardCount)

        val opened = WrappedStoryState(cardIndex = 4).open(sampleReport())
        assertTrue(opened.isOpen)
        assertEquals(0, opened.cardIndex)
        assertEquals(WrappedStoryCard.INTRO, opened.currentCard)

        val atLast = (0 until 10).fold(opened) { state, _ -> state.next() }
        assertEquals(6, atLast.cardIndex)
        assertEquals(WrappedStoryCard.CLOSING, atLast.currentCard)

        val backOne = atLast.previous()
        assertEquals(5, backOne.cardIndex)
        assertEquals(WrappedStoryCard.ACTIVE_DAY, backOne.currentCard)

        val afterClose = backOne.close()
        assertFalse(afterClose.isOpen)
        assertEquals(0, afterClose.cardIndex)
    }
}
