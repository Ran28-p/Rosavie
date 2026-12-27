package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class KaraokeToggleTest {
    @Test
    fun togglingKaraokeUpdatesPlaybackState() {
        val playback = MusicPlayback(kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Unconfined))
        try {
            playback.setKaraokeMode(true)
            assertTrue(playback.state.value.karaokeModeEnabled)

            playback.setKaraokeMode(false)
            assertFalse(playback.state.value.karaokeModeEnabled)
        } finally {
            playback.close()
        }
    }
}
