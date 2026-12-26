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
        var currentEngine = AudioEngine.JAVA_FX
        override val activeEngine: AudioEngine
            get() = currentEngine

        var lastOnReady: ((Long) -> Unit)? = null
        var lastOnFinished: (() -> Unit)? = null
        val seekHistory = mutableListOf<Long>()
        var closeCount = 0
        val volumeHistory = mutableListOf<Double>()
        val rateHistory = mutableListOf<Double>()
        val equalizerHistory = mutableListOf<AudioPreferences>()
        val normalizationGainHistory = mutableListOf<Double>()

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
        override fun seekTo(positionMs: Long) {
            seekHistory += positionMs
        }
        override fun setVolume(level: Double) {
            volumeHistory += level
        }
        override fun setRate(rate: Double) {
            rateHistory += rate
        }
        override fun setEqualizer(preferences: AudioPreferences, onError: (String) -> Unit) {
            equalizerHistory += preferences
        }
        override fun setNormalizationGainDb(gainDb: Double) {
            normalizationGainHistory += gainDb
        }
        override fun close() {
            closeCount += 1
        }
    }

    private fun resolvedAudio(id: String) = ResolvedAudioFile(
        path = Path.of("fake-$id.m4a"),
        streamInfo = AudioStreamInfo(
            mimeType = "audio/mp4",
            codecs = "mp4a.40.2",
            bitrateBps = 128_000,
            sampleRateHz = 44_100,
        ),
    )

    @Test
    fun `setAudioPreferences forwards karaoke toggle to active player`() {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(scope = scope, audioPlayer = player, discardAudioFile = {})
        try {
            playback.setAudioPreferences(AudioPreferences(karaokeModeEnabled = true))
            assertTrue(player.equalizerHistory.last().karaokeModeEnabled)

            playback.setAudioPreferences(AudioPreferences(karaokeModeEnabled = false))
            assertFalse(player.equalizerHistory.last().karaokeModeEnabled)
        } finally {
            playback.close()
            scope.cancel()
        }
    }

    @Test
    fun `toggleShuffle restores original queue order when turned off`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = ::resolvedAudio,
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
    fun `seek uses catalog duration when player reports zero`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = ::resolvedAudio,
            discardAudioFile = {},
        )
        playback.playQueue(listOf(track("a")), 0)
        delay(20)
        player.lastOnReady?.invoke(0L)
        delay(20)

        playback.seekTo(45_000L)

        assertEquals(listOf(45_000L), player.seekHistory)
        assertEquals(45_000L, playback.state.value.positionMs)
        assertEquals(180_000L, playback.state.value.durationMs)
        scope.cancel()
    }

    @Test
    fun `playback speed is normalized and applied to the audio player`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = ::resolvedAudio,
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
            resolveAudioFile = ::resolvedAudio,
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
            resolveAudioFile = ::resolvedAudio,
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
            resolveAudioFile = ::resolvedAudio,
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

    @Test
    fun `equalizer preference changes apply without restarting playback or queue`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = ::resolvedAudio,
            discardAudioFile = {},
            loudnessAnalyzer = AudioLoudnessAnalyzer { LoudnessMeasurement(-18.0, -4.0) },
        )
        val tracks = listOf(track("a"), track("b"))
        playback.playQueue(tracks, 0)
        delay(50)
        val requestId = playback.state.value.playbackRequestId
        val settings = AudioPreferences().withPreset(EqualizerPreset.ROCK)

        playback.setAudioPreferences(settings)

        assertEquals(requestId, playback.state.value.playbackRequestId)
        assertEquals(tracks.map(MusicTrack::videoId), playback.state.value.queue.map(MusicTrack::videoId))
        assertEquals(0, player.closeCount)
        assertEquals(settings, player.equalizerHistory.last())
        scope.cancel()
    }

    @Test
    fun `playback information follows active audio engine changes`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = ::resolvedAudio,
            discardAudioFile = {},
        )
        playback.playQueue(listOf(track("engine")), 0)
        delay(50)
        assertEquals(AudioEngine.JAVA_FX, playback.state.value.audioEngine)

        player.currentEngine = AudioEngine.FFMPEG_PCM
        playback.setAudioPreferences(AudioPreferences().copy(dspProfile = DspProfile.HI_RES_UPSAMPLING))
        assertEquals(AudioEngine.FFMPEG_PCM, playback.state.value.audioEngine)

        player.currentEngine = AudioEngine.JAVA_FX
        playback.setAudioPreferences(AudioPreferences())
        assertEquals(AudioEngine.JAVA_FX, playback.state.value.audioEngine)
        scope.cancel()
    }

    @Test
    fun `loudness normalization uses measured LUFS and true peak before playing`() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Unconfined)
        val player = FakeAudioPlayer()
        val playback = MusicPlayback(
            scope = scope,
            audioPlayer = player,
            resolveAudioFile = ::resolvedAudio,
            discardAudioFile = {},
            loudnessAnalyzer = AudioLoudnessAnalyzer { LoudnessMeasurement(-18.0, -4.0) },
        )
        playback.setAudioPreferences(AudioPreferences(loudnessNormalizationEnabled = true))

        playback.playQueue(listOf(track("a")), 0)
        delay(50)

        assertEquals(3.0, player.normalizationGainHistory.last())
        assertTrue(playback.state.value.loudnessNormalizationApplied)
        assertEquals(-18.0, playback.state.value.integratedLufs)
        assertEquals("audio/mp4", playback.state.value.audioStreamInfo?.mimeType)
        scope.cancel()
    }

}
