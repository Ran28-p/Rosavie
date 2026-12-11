package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PlaybackPreferencesTest {
    @Test
    fun readsValidSettingsAndIgnoresInvalidValues() {
        val preferences = PlaybackPreferences.fromSettings(
            mapOf(
                "playback.speed" to "1.5",
                "playback.sleepTimerMinutes" to "30",
                "playback.stopAfterCurrentTrack" to "true",
            ),
        )

        assertEquals(1.5, preferences.speed)
        assertEquals(30, preferences.sleepTimerMinutes)
        assertEquals(true, preferences.stopAfterCurrentTrack)
        assertEquals("Setelah lagu ini", sleepTimerLabel(preferences))
    }

    @Test
    fun invalidSettingsUseSafeDefaults() {
        val preferences = PlaybackPreferences.fromSettings(
            mapOf("playback.speed" to "4", "playback.sleepTimerMinutes" to "-2"),
        )

        assertEquals(1.0, preferences.speed)
        assertNull(preferences.sleepTimerMinutes)
        assertEquals("Nonaktif", sleepTimerLabel(preferences))
    }

    @Test
    fun remainingTimerNeverBecomesNegative() {
        assertEquals(30_000L, remainingSleepTimerMs(100_000L, 1, 130_000L))
        assertEquals(0L, remainingSleepTimerMs(100_000L, 1, 170_000L))
    }
}
