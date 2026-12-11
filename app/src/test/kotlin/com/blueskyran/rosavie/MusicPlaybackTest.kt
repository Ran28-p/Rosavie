package com.blueskyran.rosavie

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MusicPlaybackTest {
    private fun track(id: String) = MusicTrack(
        videoId = id,
        title = "Title $id",
        artist = "Artist $id",
        durationSeconds = 180,
        thumbnailUrl = null,
    )

    private class FakeAudioPlayer : AudioPlayer {
        var lastOnReady: ((Long) -> Unit)? = null
        var lastOnFinished: (() -> Unit)? = null
        var closeCount = 0
        val volumeHistory = mutableListOf<Double>()
        val rateHistory = mutableListOf<Double>()

        override fun prepare(onReady: () -> Unit, onError: (String) -> Unit) = onReady()

        override fun play(
            file: Path,
            onReady: (durationMs: Long) -> Unit,
            onPosition: (positionMs: Long) -> Unit,
            onFinished: () -> Unit,
            onError: (message: String) -> Unit,
        ) {
            lastOnReady = onReady
            lastOnFinished = onFinished
            onReady(180_000L)
        }

        override fun pause() = Unit
        override fun resume() = Unit
        override fun seekTo(positionMs: Long) = Unit
        override fun setVolume(level: Double) {
            volumeHistory += level
        }
        override fun setRate(rate: Double) {
            rateHistory += rate
        }
        override fun close() {
            closeCount += 1
        }
    }

    @Test
    fun `toggleShuffle restores original queue order when turned off`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = { Path.of("fake-$it.m4a") },
            discardAudioFile = {},
        )
        val tracks = (1..6).map { track("v$it") }
        playback.playQueue(tracks, 2)
        delay(50)

        playback.toggleShuffle()
        assertTrue(playback.state.value.shuffleEnabled)
        assertEquals("v3", playback.state.value.current?.videoId)

        playback.toggleShuffle()
        assertFalse(playback.state.value.shuffleEnabled)
        assertEquals(tracks.map(MusicTrack::videoId), playback.state.value.queue.map(MusicTrack::videoId))
        assertEquals(2, playback.state.value.currentIndex)
        scope.cancel()
    }

    @Test
    fun `playback speed is normalized and applied to the audio player`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = { Path.of("fake-$it.m4a") },
            discardAudioFile = {},
        )

        playback.setPlaybackSpeed(1.4)

        assertEquals(1.5, playback.state.value.playbackSpeed)
        assertEquals(listOf(1.5), player.rateHistory)
        scope.cancel()
    }

    @Test
    fun `stop after current track prevents automatic queue advance`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = { Path.of("fake-$it.m4a") },
            discardAudioFile = {},
        )
        playback.playQueue(listOf(track("a"), track("b")), 0)
        delay(50)
        playback.setStopAfterCurrentTrack(true)
        player.lastOnFinished?.invoke()

        assertEquals("a", playback.state.value.current?.videoId)
        assertFalse(playback.state.value.isPlaying)
        scope.cancel()
    }


    @Test
    fun `playQueue preserves repeatMode across new queue`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = { Path.of("fake-$it.m4a") },
            discardAudioFile = {},
        )
        playback.cycleRepeatMode()
        assertEquals(RepeatMode.ALL, playback.state.value.repeatMode)

        playback.playQueue(listOf(track("a"), track("b")), 0)
        delay(50)
        assertEquals(RepeatMode.ALL, playback.state.value.repeatMode)
        scope.cancel()
    }

    @Test
    fun `stale completion callback is ignored after track change`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = { Path.of("fake-$it.m4a") },
            discardAudioFile = {},
        )
        playback.playQueue(listOf(track("a"), track("b"), track("c")), 0)
        delay(50)
        val staleFinished = player.lastOnFinished

        playback.playQueue(listOf(track("x"), track("y")), 0)
        delay(50)
        val currentRequestId = playback.state.value.playbackRequestId

        staleFinished?.invoke()
        delay(50)

        assertEquals(currentRequestId, playback.state.value.playbackRequestId)
        assertEquals("x", playback.state.value.current?.videoId)
        scope.cancel()
    }

}
