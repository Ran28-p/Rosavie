package com.blueskyran.rosavie

import java.nio.file.Path
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class RovieIntegrationTest {
    private class FakeAudioPlayer : AudioPlayer {
        val volumeHistory = mutableListOf<Double>()
        override fun prepare(onReady: () -> Unit, onError: (String) -> Unit) = onReady()
        override fun play(file: Path, onReady: (Long) -> Unit, onPosition: (Long) -> Unit, onFinished: () -> Unit, onError: (String) -> Unit) = onReady(1_000)
        override fun pause() = Unit
        override fun resume() = Unit
        override fun seekTo(positionMs: Long) = Unit
        override fun setVolume(level: Double) { volumeHistory += level }
        override fun close() = Unit
    }

    private fun playback(player: FakeAudioPlayer): MusicPlayback = MusicPlayback(
        scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined),
        audioPlayer = player,
    )

    @Test
    fun `set volume maps percent to player level`() {
        val player = FakeAudioPlayer()
        val result = executeRovieCommand(RovieCommand.SetVolume(35), playback(player), openNowPlaying = {})
        assertEquals("Volume 35 percent.", result)
        assertEquals(listOf(0.35), player.volumeHistory)
    }

    @Test
    fun `play query delegates query and returns response`() {
        val player = FakeAudioPlayer()
        var query: String? = null
        val result = executeRovieCommand(
            RovieCommand.PlayQuery("blue sky"),
            playback(player),
            playQuery = { query = it },
            openNowPlaying = {},
        )
        assertEquals("blue sky", query)
        assertEquals("Looking for blue sky.", result)
    }

    @Test
    fun `unknown command returns null`() {
        assertNull(executeRovieCommand(RovieCommand.UNKNOWN, playback(FakeAudioPlayer()), openNowPlaying = {}))
    }
}
