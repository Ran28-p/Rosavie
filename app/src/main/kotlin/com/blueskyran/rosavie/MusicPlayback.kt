package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.nio.file.Path
import java.util.concurrent.atomic.AtomicInteger

internal data class PlaybackState(
    val queue: List<MusicTrack> = emptyList(),
    val currentIndex: Int = -1,
    val playbackRequestId: Int = 0,
    val isLoading: Boolean = false,
    val isPlaying: Boolean = false,
    val positionMs: Long = 0,
    val durationMs: Long = 0,
    val error: String? = null,
    val lyrics: TrackLyricsState = TrackLyricsState(),
    val repeatMode: RepeatMode = RepeatMode.OFF,
    val shuffleEnabled: Boolean = false,
    val unshuffledQueue: List<MusicTrack>? = null,
    val playbackSpeed: Double = 1.0,
    val sleepTimerRemainingMs: Long? = null,
    val stopAfterCurrentTrack: Boolean = false,
) {
    val current: MusicTrack?
        get() = queue.getOrNull(currentIndex)
}

internal class MusicPlayback(
    private val scope: CoroutineScope,
    preferredLyricsSource: String? = null,
    private val audioPlayer: AudioPlayer = StreamAudioPlayer(),
    private val lyricsRepository: LyricsRepository = LyricsRepository(),
    private val resolveAudioFile: suspend (String) -> Path = defaultAudioResolver(),
    private val discardAudioFile: (Path) -> Unit = YouTubePlaybackBuffer()::discard,
    private val onPlaybackEvent: (PlaybackEventType, MusicTrack) -> Unit = { _, _ -> },
) {
    private val playbackLock = Any()
    private val mutableState = MutableStateFlow(PlaybackState())
    private val generation = AtomicInteger(0)
    private val startedGeneration = AtomicInteger(-1)
    @Volatile
    private var preferredLyricsSource: String? = preferredLyricsSource
    @Volatile
    private var baseVolume = 1.0
    private var playbackSpeed = 1.0
    private var stopAfterCurrentTrack = false
    private var sleepTimerJob: Job? = null

    val state: StateFlow<PlaybackState> = mutableState

    fun prepare() {
        audioPlayer.prepare()
    }

    fun setPreferredLyricsSource(source: String?) {
        preferredLyricsSource = source
    }

    fun playQueue(tracks: List<MusicTrack>, startAt: Int) {
        require(startAt in tracks.indices) { "Indeks lagu tidak valid." }
        val requestGeneration = synchronized(playbackLock) {
            val current = mutableState.value
            val nextGeneration = generation.incrementAndGet()
            val baseSnapshot = QueueSnapshot(
                queue = tracks,
                currentIndex = startAt,
                repeatMode = current.repeatMode,
                shuffleEnabled = false,
                unshuffledQueue = null,
            )
            val finalSnapshot = if (current.shuffleEnabled) {
                PlaybackQueue.toggleShuffle(baseSnapshot)
            } else {
                baseSnapshot
            }
            mutableState.value = PlaybackState(
                queue = finalSnapshot.queue,
                currentIndex = finalSnapshot.currentIndex,
                playbackRequestId = nextGeneration,
                isLoading = true,
                lyrics = TrackLyricsState(isLoading = true),
                repeatMode = finalSnapshot.repeatMode,
                shuffleEnabled = finalSnapshot.shuffleEnabled,
                unshuffledQueue = finalSnapshot.unshuffledQueue,
            )
            nextGeneration
        }
        loadCurrent(requestGeneration)
    }

    fun playAt(index: Int) {
        val current = mutableState.value
        if (index !in current.queue.indices) return
        playQueue(current.queue, index)
    }

    fun addToQueue(track: MusicTrack) {
        val current = mutableState.value
        if (current.current == null) {
            playQueue(listOf(track), 0)
        } else {
            mutableState.update { state ->
                state.copy(
                    queue = state.queue + track,
                    unshuffledQueue = state.unshuffledQueue?.let { it + track },
                )
            }
        }
    }

    fun playNext(track: MusicTrack) {
        val current = mutableState.value
        if (current.current == null || current.currentIndex !in current.queue.indices) {
            playQueue(listOf(track), 0)
        } else {
            mutableState.update { state ->
                val updated = state.queue.toMutableList()
                val insertAt = (state.currentIndex + 1).coerceIn(0, updated.size)
                updated.add(insertAt, track)
                state.copy(
                    queue = updated,
                    unshuffledQueue = state.unshuffledQueue?.let { it + track },
                )
            }
        }
    }

    fun addTracksToQueue(tracks: List<MusicTrack>) {
        if (tracks.isEmpty()) return
        val current = mutableState.value
        if (current.current == null) {
            playQueue(tracks, 0)
        } else {
            mutableState.update { state ->
                state.copy(
                    queue = state.queue + tracks,
                    unshuffledQueue = state.unshuffledQueue?.let { it + tracks },
                )
            }
        }
    }

    fun moveQueueItem(fromIndex: Int, toIndex: Int) {
        synchronized(playbackLock) {
            mutableState.update { current ->
                val moved = PlaybackQueue.moveItem(current.toSnapshot(), fromIndex, toIndex)
                current.copy(queue = moved.queue, currentIndex = moved.currentIndex)
            }
        }
    }

    fun removeQueueItem(index: Int) {
        var nextGenerationToLoad: Int? = null
        synchronized(playbackLock) {
            val current = mutableState.value
            if (index !in current.queue.indices) return
            if (index == current.currentIndex) {
                val removed = PlaybackQueue.removeItem(current.toSnapshot(), index)
                if (removed.queue.isEmpty()) {
                    generation.incrementAndGet()
                    audioPlayer.close()
                    mutableState.value = PlaybackState(
                        repeatMode = current.repeatMode,
                        shuffleEnabled = current.shuffleEnabled,
                    )
                } else {
                    val nextGeneration = generation.incrementAndGet()
                    val updatedUnshuffled = current.unshuffledQueue?.filterNot { it.videoId == current.queue[index].videoId }
                    mutableState.value = PlaybackState(
                        queue = removed.queue,
                        currentIndex = removed.currentIndex,
                        playbackRequestId = nextGeneration,
                        isLoading = true,
                        lyrics = TrackLyricsState(isLoading = true),
                        repeatMode = current.repeatMode,
                        shuffleEnabled = current.shuffleEnabled,
                        unshuffledQueue = updatedUnshuffled,
                    )
                    nextGenerationToLoad = nextGeneration
                }
                return@synchronized
            }
            val removed = PlaybackQueue.removeItem(current.toSnapshot(), index)
            val removedTrack = current.queue[index]
            mutableState.value = current.copy(
                queue = removed.queue,
                currentIndex = removed.currentIndex,
                unshuffledQueue = current.unshuffledQueue?.filterNot { it.videoId == removedTrack.videoId },
            )
        }
        nextGenerationToLoad?.let(::loadCurrent)
    }

    fun clearUpcomingQueue() {
        synchronized(playbackLock) {
            mutableState.update { current ->
                val active = current.current ?: return@update current
                current.copy(
                    queue = listOf(active),
                    currentIndex = 0,
                    unshuffledQueue = if (current.shuffleEnabled) listOf(active) else null,
                )
            }
        }
    }

    fun cycleRepeatMode() {
        synchronized(playbackLock) {
            mutableState.update { current ->
                current.copy(repeatMode = PlaybackQueue.cycleRepeat(current.repeatMode))
            }
        }
    }

    fun toggleShuffle() {
        synchronized(playbackLock) {
            mutableState.update { current ->
                val shuffled = PlaybackQueue.toggleShuffle(current.toSnapshot())
                current.copy(
                    queue = shuffled.queue,
                    currentIndex = shuffled.currentIndex,
                    shuffleEnabled = shuffled.shuffleEnabled,
                    unshuffledQueue = shuffled.unshuffledQueue,
                )
            }
        }
    }

    fun seekTo(positionMs: Long) {
        val current = mutableState.value
        if (current.current == null || current.durationMs <= 0) return
        val position = positionMs.coerceIn(0, current.durationMs)
        audioPlayer.seekTo(position)
        mutableState.value = current.copy(positionMs = position)
    }

    fun togglePlayback() {
        val current = mutableState.value
        val track = current.current ?: return
        if (current.isLoading) return
        if (current.isPlaying) {
            audioPlayer.pause()
            mutableState.value = current.copy(isPlaying = false)
        } else {
            audioPlayer.resume()
            mutableState.value = current.copy(isPlaying = true)
            emitPlaybackEvent(PlaybackEventType.RESUMED, track)
        }
    }

    /** Sets the user's music volume. */
    fun setVolume(level: Double) {
        baseVolume = level.coerceIn(0.0, 1.0)
        audioPlayer.setVolume(baseVolume)
    }

    fun setPlaybackSpeed(speed: Double) {
        val normalized = PlaybackPreferences.PLAYBACK_SPEEDS.minByOrNull { kotlin.math.abs(it - speed) } ?: 1.0
        playbackSpeed = normalized
        audioPlayer.setRate(normalized)
        mutableState.update { it.copy(playbackSpeed = normalized) }
    }

    fun setSleepTimer(minutes: Int?) {
        require(minutes == null || minutes > 0) { "Durasi timer harus lebih besar dari nol." }
        sleepTimerJob?.cancel()
        sleepTimerJob = null
        if (minutes == null) {
            mutableState.update { it.copy(sleepTimerRemainingMs = null) }
            return
        }
        stopAfterCurrentTrack = false
        val durationMs = minutes * 60_000L
        mutableState.update { it.copy(sleepTimerRemainingMs = durationMs, stopAfterCurrentTrack = false) }
        sleepTimerJob = scope.launch {
            val startedAt = System.currentTimeMillis()
            while (true) {
                val remaining = remainingSleepTimerMs(startedAt, minutes, System.currentTimeMillis())
                if (remaining <= 0L) break
                mutableState.update { it.copy(sleepTimerRemainingMs = remaining) }
                delay(minOf(remaining, 1_000L))
            }
            audioPlayer.pause()
            mutableState.update { it.copy(isPlaying = false, sleepTimerRemainingMs = null) }
            sleepTimerJob = null
        }
    }

    fun setStopAfterCurrentTrack(enabled: Boolean) {
        stopAfterCurrentTrack = enabled
        if (enabled) {
            sleepTimerJob?.cancel()
            sleepTimerJob = null
        }
        mutableState.update { it.copy(sleepTimerRemainingMs = null, stopAfterCurrentTrack = enabled) }
    }

    fun cancelSleepTimer() {
        sleepTimerJob?.cancel()
        sleepTimerJob = null
        mutableState.update { it.copy(sleepTimerRemainingMs = null) }
    }

    fun next() {
        val nextGeneration = synchronized(playbackLock) {
            val current = mutableState.value
            current.current?.let { emitPlaybackEvent(PlaybackEventType.SKIPPED, it) }
            val nextIndex = PlaybackQueue.nextIndex(current.toSnapshot(), fromCompletion = false) ?: return
            val nextGen = generation.incrementAndGet()
            mutableState.value = current.copy(
                currentIndex = nextIndex,
                playbackRequestId = nextGen,
                isLoading = true,
                isPlaying = false,
                positionMs = 0,
                durationMs = 0,
                error = null,
                lyrics = TrackLyricsState(isLoading = true),
            )
            nextGen
        }
        loadCurrent(nextGeneration)
    }

    fun previous() {
        val nextGeneration = synchronized(playbackLock) {
            val current = mutableState.value
            if (current.current == null) return
            current.current?.let { emitPlaybackEvent(PlaybackEventType.SKIPPED, it) }
            val previous = PlaybackQueue.previousAction(current.toSnapshot(), current.positionMs)
            if (previous.first == PreviousAction.RESTART) {
                audioPlayer.seekTo(0)
                mutableState.value = current.copy(positionMs = 0)
                return
            }
            val nextGen = generation.incrementAndGet()
            mutableState.value = current.copy(
                currentIndex = previous.second,
                playbackRequestId = nextGen,
                isLoading = true,
                isPlaying = false,
                positionMs = 0,
                durationMs = 0,
                error = null,
                lyrics = TrackLyricsState(isLoading = true),
            )
            nextGen
        }
        loadCurrent(nextGeneration)
    }

    fun close() {
        synchronized(playbackLock) {
            generation.incrementAndGet()
            sleepTimerJob?.cancel()
            sleepTimerJob = null
            audioPlayer.close()
        }
    }

    private fun loadCurrent(requestGeneration: Int) {
        val track = mutableState.value.current ?: return
        scope.launch {
            try {
                val outcome = lyricsRepository.findLyrics(track, preferredLyricsSource)
                if (requestGeneration != generation.get()) return@launch
                mutableState.update { current ->
                    if (requestGeneration != generation.get()) current
                    else current.copy(
                        lyrics = when (outcome) {
                            is LyricsOutcome.Found -> TrackLyricsState(
                                source = outcome.source,
                                lines = outcome.lines,
                            )
                            LyricsOutcome.NotFound -> TrackLyricsState(message = "Lirik tidak ditemukan.")
                            is LyricsOutcome.Failed -> TrackLyricsState(message = outcome.message)
                        },
                    )
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                if (requestGeneration == generation.get()) {
                    mutableState.update { current ->
                        if (requestGeneration != generation.get()) current
                        else current.copy(
                            lyrics = TrackLyricsState(message = failure.message ?: "Pencarian lirik gagal."),
                        )
                    }
                }
            }
        }
        scope.launch {
            try {
                val audioFile = resolveAudioFile(track.videoId)
                if (requestGeneration != generation.get()) {
                    discardAudioFile(audioFile)
                    return@launch
                }
                audioPlayer.play(
                    file = audioFile,
                    onReady = { duration ->
                        if (requestGeneration == generation.get()) {
                            val startedNow = startedGeneration.getAndSet(requestGeneration) != requestGeneration
                            mutableState.update { current ->
                                if (requestGeneration != generation.get()) current
                                else current.copy(
                                    isLoading = false,
                                    isPlaying = true,
                                    durationMs = duration.takeIf { it > 0 }
                                        ?: track.durationSeconds?.times(1000L)
                                        ?: 0L,
                                    error = null,
                                )
                            }
                            if (startedNow && requestGeneration == generation.get()) {
                                emitPlaybackEvent(PlaybackEventType.STARTED, track)
                            }
                        }
                    },
                    onPosition = { position ->
                        if (requestGeneration == generation.get()) {
                            mutableState.update { current ->
                                if (requestGeneration != generation.get()) current
                                else current.copy(positionMs = position)
                            }
                        }
                    },
                    onFinished = { finishCurrent(requestGeneration) },
                    onError = { message ->
                        if (requestGeneration == generation.get()) {
                            emitPlaybackEvent(PlaybackEventType.INTERRUPTED, track)
                            mutableState.update { current ->
                                if (requestGeneration != generation.get()) current
                                else current.copy(
                                    isLoading = false,
                                    isPlaying = false,
                                    error = message,
                                )
                            }
                        }
                    },
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                if (requestGeneration == generation.get()) {
                    emitPlaybackEvent(PlaybackEventType.INTERRUPTED, track)
                    mutableState.update { current ->
                        if (requestGeneration != generation.get()) current
                        else current.copy(
                            isLoading = false,
                            isPlaying = false,
                            error = failure.message ?: "Stream YouTube Music gagal dimuat.",
                        )
                    }
                }
            }
        }
    }

    private fun emitPlaybackEvent(type: PlaybackEventType, track: MusicTrack) {
        runCatching { onPlaybackEvent(type, track) }
    }

    private fun finishCurrent(requestGeneration: Int) {
        val nextGenerationToLoad = synchronized(playbackLock) {
            if (requestGeneration != generation.get()) return
            val current = mutableState.value
            current.current?.let { emitPlaybackEvent(PlaybackEventType.COMPLETED, it) }
            if (stopAfterCurrentTrack) {
                stopAfterCurrentTrack = false
                mutableState.value = current.copy(
                    isLoading = false,
                    isPlaying = false,
                    positionMs = current.durationMs,
                    sleepTimerRemainingMs = null,
                    stopAfterCurrentTrack = false,
                )
                return@synchronized null
            }
            val nextIndex = PlaybackQueue.nextIndex(current.toSnapshot(), fromCompletion = true)
            if (nextIndex != null) {
                val nextGen = generation.incrementAndGet()
                mutableState.value = current.copy(
                    currentIndex = nextIndex,
                    playbackRequestId = nextGen,
                    isLoading = true,
                    isPlaying = false,
                    positionMs = 0,
                    durationMs = 0,
                    error = null,
                    lyrics = TrackLyricsState(isLoading = true),
                )
                nextGen
            } else {
                mutableState.value = current.copy(isLoading = false, isPlaying = false, positionMs = current.durationMs)
                null
            }
        }
        nextGenerationToLoad?.let(::loadCurrent)
    }

    private fun PlaybackState.toSnapshot(): QueueSnapshot = QueueSnapshot(
        queue = queue,
        currentIndex = currentIndex,
        repeatMode = repeatMode,
        shuffleEnabled = shuffleEnabled,
        unshuffledQueue = unshuffledQueue,
    )

    private companion object {
        fun defaultAudioResolver(): suspend (String) -> Path {
            val resolver = YouTubeStreamResolver()
            val playbackBuffer = YouTubePlaybackBuffer()
            return { videoId ->
                try {
                    playbackBuffer.cache(resolver.resolveAudioStream(videoId))
                } catch (failure: Exception) {
                    if (!failure.message.orEmpty().contains("HTTP 403")) throw failure
                    playbackBuffer.cache(resolver.resolveAudioStream(videoId))
                }
            }
        }
    }
}
