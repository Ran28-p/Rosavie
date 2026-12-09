package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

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
) {
    val current: MusicTrack?
        get() = queue.getOrNull(currentIndex)
}

internal class MusicPlayback(
    private val scope: CoroutineScope,
    preferredLyricsSource: String? = null,
    private val onPlaybackEvent: (PlaybackEventType, MusicTrack) -> Unit = { _, _ -> },
) {
    private val resolver = YouTubeStreamResolver()
    private val playbackBuffer = YouTubePlaybackBuffer()
    private val lyricsRepository = LyricsRepository()
    private val audioPlayer = StreamAudioPlayer()
    private val mutableState = MutableStateFlow(PlaybackState())
    @Volatile
    private var generation = 0
    @Volatile
    private var startedGeneration = -1
    @Volatile
    private var preferredLyricsSource: String? = preferredLyricsSource

    val state: StateFlow<PlaybackState> = mutableState

    fun prepare() {
        audioPlayer.prepare()
    }

    fun setPreferredLyricsSource(source: String?) {
        preferredLyricsSource = source
    }

    fun playQueue(tracks: List<MusicTrack>, startAt: Int) {
        require(startAt in tracks.indices) { "Indeks lagu tidak valid." }
        generation += 1
        val requestGeneration = generation
        mutableState.value = PlaybackState(
            queue = tracks,
            currentIndex = startAt,
            playbackRequestId = requestGeneration,
            isLoading = true,
            lyrics = TrackLyricsState(isLoading = true),
        )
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
            mutableState.value = current.copy(queue = current.queue + track)
        }
    }

    fun playNext(track: MusicTrack) {
        val current = mutableState.value
        if (current.current == null || current.currentIndex !in current.queue.indices) {
            playQueue(listOf(track), 0)
        } else {
            val updated = current.queue.toMutableList()
            updated.add(current.currentIndex + 1, track)
            mutableState.value = current.copy(queue = updated)
        }
    }

    fun addTracksToQueue(tracks: List<MusicTrack>) {
        if (tracks.isEmpty()) return
        val current = mutableState.value
        if (current.current == null) {
            playQueue(tracks, 0)
        } else {
            mutableState.value = current.copy(queue = current.queue + tracks)
        }
    }

    fun moveQueueItem(fromIndex: Int, toIndex: Int) {
        val current = mutableState.value
        if (
            fromIndex == toIndex ||
            fromIndex !in current.queue.indices ||
            toIndex !in current.queue.indices
        ) return
        val updated = current.queue.toMutableList()
        val moved = updated.removeAt(fromIndex)
        updated.add(toIndex, moved)
        val newCurrentIndex = when (current.currentIndex) {
            fromIndex -> toIndex
            in (minOf(fromIndex, toIndex)..maxOf(fromIndex, toIndex)) -> {
                if (fromIndex < toIndex) current.currentIndex - 1 else current.currentIndex + 1
            }
            else -> current.currentIndex
        }
        mutableState.value = current.copy(queue = updated, currentIndex = newCurrentIndex)
    }

    fun removeQueueItem(index: Int) {
        val current = mutableState.value
        if (index !in current.queue.indices) return
        if (index == current.currentIndex) {
            val updated = current.queue.toMutableList().apply { removeAt(index) }
            if (updated.isEmpty()) {
                generation += 1
                audioPlayer.close()
                mutableState.value = PlaybackState()
            } else {
                playQueue(updated, index.coerceAtMost(updated.lastIndex))
            }
            return
        }
        val updated = current.queue.toMutableList().apply { removeAt(index) }
        val newCurrentIndex = if (index < current.currentIndex) current.currentIndex - 1 else current.currentIndex
        mutableState.value = current.copy(queue = updated, currentIndex = newCurrentIndex)
    }

    fun clearUpcomingQueue() {
        val current = mutableState.value
        val active = current.current ?: return
        mutableState.value = current.copy(queue = listOf(active), currentIndex = 0)
    }

    fun cycleRepeatMode() {
        val current = mutableState.value
        mutableState.value = current.copy(repeatMode = PlaybackQueue.cycleRepeat(current.repeatMode))
    }

    fun toggleShuffle() {
        val current = mutableState.value
        val shuffled = PlaybackQueue.toggleShuffle(
            QueueSnapshot(
                queue = current.queue,
                currentIndex = current.currentIndex,
                repeatMode = current.repeatMode,
                shuffleEnabled = current.shuffleEnabled,
                unshuffledQueue = if (current.shuffleEnabled) current.queue else null,
            ),
        )
        mutableState.value = current.copy(queue = shuffled.queue, currentIndex = shuffled.currentIndex, shuffleEnabled = shuffled.shuffleEnabled)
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

    fun next() {
        val current = mutableState.value
        current.current?.let { emitPlaybackEvent(PlaybackEventType.SKIPPED, it) }
        val nextIndex = PlaybackQueue.nextIndex(
            QueueSnapshot(current.queue, current.currentIndex, current.repeatMode, current.shuffleEnabled),
            fromCompletion = false,
        ) ?: return
        generation += 1
        mutableState.value = current.copy(
            currentIndex = nextIndex,
            playbackRequestId = generation,
            isLoading = true,
            isPlaying = false,
            positionMs = 0,
            durationMs = 0,
            error = null,
            lyrics = TrackLyricsState(isLoading = true),
        )
        loadCurrent(generation)
    }

    fun previous() {
        val current = mutableState.value
        if (current.current == null) return
        current.current?.let { emitPlaybackEvent(PlaybackEventType.SKIPPED, it) }
        val previous = PlaybackQueue.previousAction(
            QueueSnapshot(current.queue, current.currentIndex, current.repeatMode, current.shuffleEnabled),
            current.positionMs,
        )
        if (previous.first == PreviousAction.RESTART) {
            audioPlayer.seekTo(0)
            mutableState.value = current.copy(positionMs = 0)
            return
        }
        generation += 1
        mutableState.value = current.copy(
            currentIndex = previous.second,
            playbackRequestId = generation,
            isLoading = true,
            isPlaying = false,
            positionMs = 0,
            durationMs = 0,
            error = null,
            lyrics = TrackLyricsState(isLoading = true),
        )
        loadCurrent(generation)
    }

    fun close() {
        generation += 1
        audioPlayer.close()
    }

    private fun loadCurrent(requestGeneration: Int) {
        val track = mutableState.value.current ?: return
        scope.launch {
            try {
                val outcome = lyricsRepository.findLyrics(track, preferredLyricsSource)
                if (requestGeneration != generation) return@launch
                mutableState.value = mutableState.value.copy(
                    lyrics = when (outcome) {
                        is LyricsOutcome.Found -> TrackLyricsState(
                            source = outcome.source,
                            lines = outcome.lines,
                        )
                        LyricsOutcome.NotFound -> TrackLyricsState(message = "Lirik tidak ditemukan.")
                        is LyricsOutcome.Failed -> TrackLyricsState(message = outcome.message)
                    },
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                if (requestGeneration == generation) {
                    mutableState.value = mutableState.value.copy(
                        lyrics = TrackLyricsState(message = failure.message ?: "Pencarian lirik gagal."),
                    )
                }
            }
        }
        scope.launch {
            try {
                val audioFile = resolveAndCacheWithRetry(track.videoId)
                if (requestGeneration != generation) {
                    playbackBuffer.discard(audioFile)
                    return@launch
                }
                if (requestGeneration != generation) {
                    playbackBuffer.discard(audioFile)
                    return@launch
                }
                audioPlayer.play(
                    file = audioFile,
                    onReady = { duration ->
                        if (requestGeneration == generation) {
                            if (startedGeneration != requestGeneration) {
                                startedGeneration = requestGeneration
                                emitPlaybackEvent(PlaybackEventType.STARTED, track)
                            }
                            mutableState.value = mutableState.value.copy(
                                isLoading = false,
                                isPlaying = true,
                                durationMs = duration.takeIf { it > 0 }
                                    ?: track.durationSeconds?.times(1000L)
                                    ?: 0L,
                                error = null,
                            )
                        }
                    },
                    onPosition = { position ->
                        if (requestGeneration == generation) {
                            mutableState.value = mutableState.value.copy(positionMs = position)
                        }
                    },
                    onFinished = { finishCurrent(requestGeneration) },
                    onError = { message ->
                        if (requestGeneration == generation) {
                            emitPlaybackEvent(PlaybackEventType.INTERRUPTED, track)
                            mutableState.value = mutableState.value.copy(
                                isLoading = false,
                                isPlaying = false,
                                error = message,
                            )
                        }
                    },
                )
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                if (requestGeneration == generation) {
                    emitPlaybackEvent(PlaybackEventType.INTERRUPTED, track)
                    mutableState.value = mutableState.value.copy(
                        isLoading = false,
                        isPlaying = false,
                        error = failure.message ?: "Stream YouTube Music gagal dimuat.",
                    )
                }
            }
        }
    }

    private suspend fun resolveAndCacheWithRetry(videoId: String): java.nio.file.Path {
        return try {
            playbackBuffer.cache(resolver.resolveAudioStream(videoId))
        } catch (failure: Exception) {
            if (!failure.message.orEmpty().contains("HTTP 403")) throw failure
            playbackBuffer.cache(resolver.resolveAudioStream(videoId))
        }
    }

    private fun emitPlaybackEvent(type: PlaybackEventType, track: MusicTrack) {
        runCatching { onPlaybackEvent(type, track) }
    }

    private fun finishCurrent(requestGeneration: Int) {
        if (requestGeneration != generation) return
        val current = mutableState.value
        current.current?.let { emitPlaybackEvent(PlaybackEventType.COMPLETED, it) }
        val nextIndex = PlaybackQueue.nextIndex(
            QueueSnapshot(current.queue, current.currentIndex, current.repeatMode, current.shuffleEnabled),
            fromCompletion = true,
        )
        if (nextIndex != null) {
            generation += 1
            mutableState.value = current.copy(
                currentIndex = nextIndex,
                playbackRequestId = generation,
                isLoading = true,
                isPlaying = false,
                positionMs = 0,
                durationMs = 0,
                error = null,
                lyrics = TrackLyricsState(isLoading = true),
            )
            loadCurrent(generation)
        } else {
            mutableState.value = current.copy(isLoading = false, isPlaying = false, positionMs = current.durationMs)
        }
    }
}
