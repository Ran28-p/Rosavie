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
    val audioStreamInfo: AudioStreamInfo? = null,
    val integratedLufs: Double? = null,
    val truePeakDbtp: Double? = null,
    val loudnessAnalysisPending: Boolean = false,
    val loudnessAnalysisError: String? = null,
    val loudnessNormalizationApplied: Boolean = false,
    val equalizerError: String? = null,
    val audioEngine: AudioEngine? = null,
    val lyricOffsetMs: Long = 0L,
    val karaokeModeEnabled: Boolean = false,
) {
    val current: MusicTrack?
        get() = queue.getOrNull(currentIndex)
}

internal data class ResolvedAudioFile(
    val path: Path,
    val streamInfo: AudioStreamInfo,
)

internal class MusicPlayback(
    private val scope: CoroutineScope,
    preferredLyricsSource: String? = null,
    private val audioPlayer: AudioPlayer = ProfileAudioPlayer(),
    private val lyricsRepository: LyricsRepository = LyricsRepository(),
    private val resolveAudioFile: (suspend (String) -> ResolvedAudioFile)? = null,
    private val discardAudioFile: (Path) -> Unit = YouTubePlaybackBuffer()::discard,
    private val loudnessAnalyzer: AudioLoudnessAnalyzer = FfmpegLoudnessAnalyzer(),
    private val sponsorBlockClient: SponsorBlockClient = SponsorBlockClient(),
    private val audioCache: AudioCache? = null,
    private val onPlaybackEvent: (PlaybackEventType, MusicTrack) -> Unit = { _, _ -> },
) {
    @Volatile
    private var audioPreferences = AudioPreferences()
    private val persistentCache: AudioCache? = audioCache ?: if (resolveAudioFile == null) {
        AudioCache(maxBytesProvider = { audioPreferences.audioCacheCapGb.toLong() * 1024L * 1024L * 1024L })
    } else {
        null
    }
    private val audioResolver: suspend (String) -> ResolvedAudioFile =
        resolveAudioFile ?: defaultAudioResolver(
            qualityProvider = { audioPreferences.qualityPreset },
            cacheEnabledProvider = { audioPreferences.audioCacheEnabled },
            audioCache = persistentCache,
        )
    private val playbackLock = Any()
    private val mutableState = MutableStateFlow(PlaybackState())
    private val mutableSpectrumBars = MutableStateFlow(FloatArray(SpectrumMeter.DEFAULT_BARS))
    val spectrumBars: StateFlow<FloatArray> = mutableSpectrumBars
    private val generation = AtomicInteger(0)
    private val startedGeneration = AtomicInteger(-1)
    @Volatile
    private var preferredLyricsSource: String? = preferredLyricsSource
    @Volatile
    private var baseVolume = 1.0
    @Volatile
    private var loudnessMeasurement: LoudnessMeasurement? = null
    @Volatile
    private var lyricOffsetLookup: (String) -> Long = { 0L }
    @Volatile
    private var activeSponsorSegments: List<SponsorSegment> = emptyList()
    private val skippedSponsorStarts = java.util.Collections.synchronizedSet(mutableSetOf<Long>())
    @Volatile
    private var prefetchedVideoId: String? = null
    private var playbackSpeed = 1.0
    private var stopAfterCurrentTrack = false
    private var sleepTimerJob: Job? = null
    private var currentAudioLoadJob: Job? = null
    private var loudnessAnalysisJob: Job? = null
    private var sponsorBlockJob: Job? = null
    private var prefetchJob: Job? = null
    @Volatile
    private var currentAudioPath: Path? = null

    val state: StateFlow<PlaybackState> = mutableState

    fun prepare() {
        audioPlayer.setSpectrumListener { bars ->
            mutableSpectrumBars.value = bars
        }
        audioPlayer.prepare()
    }

    fun currentAudioFile(): Path? = currentAudioPath

    fun setKaraokeMode(enabled: Boolean) {
        val next = audioPreferences.copy(karaokeModeEnabled = enabled)
        audioPreferences = next
        audioPlayer.setEqualizer(next) { message ->
            mutableState.update { it.copy(equalizerError = message) }
        }
        mutableState.update { it.copy(karaokeModeEnabled = enabled) }
    }

    fun setPreferredLyricsSource(source: String?) {
        preferredLyricsSource = source
    }

    fun setLyricOffsetLookup(lookup: (String) -> Long) {
        lyricOffsetLookup = lookup
        mutableState.update { current ->
            val videoId = current.current?.videoId ?: return@update current
            current.copy(lyricOffsetMs = lookup(videoId))
        }
    }

    fun updateLyricOffset(offsetMs: Long) {
        val clamped = offsetMs.coerceIn(-30_000L, 30_000L)
        mutableState.update { current -> current.copy(lyricOffsetMs = clamped) }
    }

    fun loadLocalLyrics(path: Path) {
        val track = mutableState.value.current ?: return
        val outcome = lyricsRepository.loadLocalLyrics(path, track)
        mutableState.update { current ->
            if (current.current?.videoId != track.videoId) current
            else current.copy(
                lyrics = when (outcome) {
                    is LyricsOutcome.Found -> TrackLyricsState(source = outcome.source, lines = outcome.lines)
                    LyricsOutcome.NotFound -> TrackLyricsState(message = "File .lrc tidak berisi lirik sinkron.")
                    is LyricsOutcome.Failed -> TrackLyricsState(message = outcome.message)
                },
            )
        }
    }

    fun setAudioPreferences(preferences: AudioPreferences) {
        audioPreferences = preferences
        audioPlayer.setDspProfile(preferences.dspProfile) { message ->
            mutableState.update { current ->
                current.copy(
                    equalizerError = message,
                    audioEngine = audioPlayer.activeEngine.takeIf { current.audioStreamInfo != null },
                )
            }
        }
        audioPlayer.setEqualizer(preferences) { message ->
            mutableState.update { current ->
                current.copy(
                    equalizerError = message,
                    audioEngine = audioPlayer.activeEngine.takeIf { current.audioStreamInfo != null },
                )
            }
        }
        val measurement = loudnessMeasurement
        if (!preferences.loudnessNormalizationEnabled) {
            audioPlayer.setNormalizationGainDb(0.0)
            mutableState.update { it.copy(loudnessNormalizationApplied = false) }
        } else if (measurement != null) {
            applyNormalization(measurement, preferences)
        } else {
            audioPlayer.setNormalizationGainDb(0.0)
            mutableState.update { it.copy(loudnessNormalizationApplied = false) }
        }
        mutableState.update { current ->
            current.copy(audioEngine = audioPlayer.activeEngine.takeIf { current.audioStreamInfo != null })
        }
    }

    fun playQueue(tracks: List<MusicTrack>, startAt: Int, initialPositionMs: Long = 0L, autoPlay: Boolean = true) {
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
                isLoading = autoPlay,
                positionMs = initialPositionMs.coerceAtLeast(0L),
                lyrics = TrackLyricsState(isLoading = true),
                repeatMode = finalSnapshot.repeatMode,
                shuffleEnabled = finalSnapshot.shuffleEnabled,
                unshuffledQueue = finalSnapshot.unshuffledQueue,
                playbackSpeed = playbackSpeed,
                stopAfterCurrentTrack = stopAfterCurrentTrack,
            )
            nextGeneration
        }
        if (autoPlay) {
            loadCurrent(requestGeneration, initialPositionMs)
        }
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
                    cancelAudioWork()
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
        val duration = current.durationMs.takeIf { it > 0 }
            ?: current.current?.durationSeconds?.times(1000L)
            ?: return
        if (current.current == null || duration <= 0) return
        val position = positionMs.coerceIn(0, duration)
        audioPlayer.seekTo(position)
        mutableState.value = current.copy(positionMs = position, durationMs = duration)
    }

    fun togglePlayback() {
        val current = mutableState.value
        val track = current.current ?: return
        if (current.isLoading) return
        if (current.isPlaying) {
            audioPlayer.pause()
            mutableSpectrumBars.value = FloatArray(SpectrumMeter.DEFAULT_BARS)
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
                audioEngine = null,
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
                audioEngine = null,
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
            cancelAudioWork()
            mutableSpectrumBars.value = FloatArray(SpectrumMeter.DEFAULT_BARS)
            audioPlayer.setSpectrumListener(null)
            audioPlayer.close()
        }
    }

    private fun loadCurrent(requestGeneration: Int, initialPositionMs: Long = 0L) {
        val track = mutableState.value.current ?: return
        cancelAudioWork()
        activeSponsorSegments = emptyList()
        skippedSponsorStarts.clear()
        prefetchedVideoId = null
        mutableState.update { current ->
            if (requestGeneration != generation.get()) current
            else current.copy(lyricOffsetMs = lyricOffsetLookup(track.videoId))
        }
        if (audioPreferences.sponsorBlockEnabled) {
            sponsorBlockJob = scope.launch {
                val segments = sponsorBlockClient.fetchSegments(track.videoId)
                if (requestGeneration == generation.get()) {
                    activeSponsorSegments = segments
                }
            }
        }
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
        currentAudioLoadJob = scope.launch {
            try {
                loudnessMeasurement = null
                audioPlayer.setNormalizationGainDb(0.0)
                mutableState.update { current ->
                    if (requestGeneration != generation.get()) current
                    else current.copy(
                        audioStreamInfo = null,
                        audioEngine = null,
                        integratedLufs = null,
                        truePeakDbtp = null,
                        loudnessAnalysisPending = false,
                        loudnessAnalysisError = null,
                        loudnessNormalizationApplied = false,
                        equalizerError = null,
                    )
                }
                val resolvedAudio = audioResolver(track.videoId)
                currentAudioPath = resolvedAudio.path
                if (requestGeneration != generation.get()) {
                    if (persistentCache?.isManagedPath(resolvedAudio.path) != true) {
                        discardAudioFile(resolvedAudio.path)
                    }
                    return@launch
                }
                mutableState.update { current ->
                    if (requestGeneration != generation.get()) current
                    else current.copy(
                        audioStreamInfo = resolvedAudio.streamInfo,
                        integratedLufs = null,
                        truePeakDbtp = null,
                        loudnessAnalysisPending = true,
                        loudnessAnalysisError = null,
                        loudnessNormalizationApplied = false,
                        equalizerError = null,
                    )
                }
                if (audioPreferences.loudnessNormalizationEnabled) {
                    analyzeLoudness(requestGeneration, resolvedAudio.path)
                }
                audioPlayer.play(
                    file = resolvedAudio.path,
                    onReady = { duration ->
                        if (requestGeneration == generation.get()) {
                            audioPlayer.setVolume(baseVolume)
                            if (initialPositionMs > 0L) {
                                audioPlayer.seekTo(initialPositionMs.coerceAtMost(duration.takeIf { it > 0 } ?: initialPositionMs))
                            }
                            val startedNow = startedGeneration.getAndSet(requestGeneration) != requestGeneration
                            mutableState.update { current ->
                                if (requestGeneration != generation.get()) current
                                else current.copy(
                                    isLoading = false,
                                    isPlaying = if (current.isLoading) true else current.isPlaying,
                                    audioEngine = audioPlayer.activeEngine,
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
                            handlePositionUpdate(requestGeneration, position)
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
                                    audioEngine = null,
                                )
                            }
                        }
                    },
                )
                if (!audioPreferences.loudnessNormalizationEnabled) {
                    loudnessAnalysisJob = scope.launch {
                        analyzeLoudness(requestGeneration, resolvedAudio.path)
                    }
                }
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
                            audioEngine = null,
                        )
                    }
                }
            }
        }
    }

    private fun handlePositionUpdate(requestGeneration: Int, position: Long) {
        var effectivePosition = position
        val current = mutableState.value
        if (requestGeneration != generation.get()) return

        if (audioPreferences.sponsorBlockEnabled && activeSponsorSegments.isNotEmpty()) {
            val durationSec = current.durationMs / 1000.0
            val hit = activeSponsorSegments.firstOrNull { segment ->
                segment.fits(durationSec) &&
                    effectivePosition in segment.startMs..(segment.endMs - 200L) &&
                    skippedSponsorStarts.add(segment.startMs)
            }
            if (hit != null) {
                audioPlayer.seekTo(hit.endMs)
                effectivePosition = hit.endMs
            }
        }

        mutableState.update { state ->
            if (requestGeneration != generation.get()) state
            else state.copy(positionMs = effectivePosition)
        }

        if (current.durationMs > 0 && effectivePosition >= (current.durationMs * 3L) / 4L) {
            val nextIndex = PlaybackQueue.nextIndex(current.toSnapshot(), fromCompletion = true)
            val nextTrack = nextIndex?.let { current.queue.getOrNull(it) }
            if (nextTrack != null && nextTrack.videoId != prefetchedVideoId && prefetchJob?.isActive != true) {
                prefetchedVideoId = nextTrack.videoId
                prefetchJob = scope.launch(Dispatchers.IO) {
                    runCatching { audioResolver(nextTrack.videoId) }
                }
            }
        }

        val crossfadeMs = audioPreferences.crossfadeMs
        if (crossfadeMs > 0 && current.durationMs > crossfadeMs) {
            val remaining = current.durationMs - effectivePosition
            if (remaining in 1L..crossfadeMs.toLong()) {
                val factor = remaining.toDouble() / crossfadeMs.toDouble()
                audioPlayer.setVolume((baseVolume * factor).coerceIn(0.0, 1.0))
            }
        }
    }

    private fun cancelAudioWork() {
        currentAudioLoadJob?.cancel()
        currentAudioLoadJob = null
        loudnessAnalysisJob?.cancel()
        loudnessAnalysisJob = null
        sponsorBlockJob?.cancel()
        sponsorBlockJob = null
        prefetchJob?.cancel()
        prefetchJob = null
    }

    private suspend fun analyzeLoudness(requestGeneration: Int, audioFile: Path): LoudnessMeasurement? {
        return try {
            val measurement = loudnessAnalyzer.analyze(audioFile)
            if (requestGeneration != generation.get()) return null
            loudnessMeasurement = measurement
            val preferences = audioPreferences
            if (preferences.loudnessNormalizationEnabled) {
                applyNormalization(measurement, preferences)
            } else {
                audioPlayer.setNormalizationGainDb(0.0)
                mutableState.update { current ->
                    if (requestGeneration != generation.get()) current
                    else current.copy(loudnessNormalizationApplied = false)
                }
            }
            mutableState.update { current ->
                if (requestGeneration != generation.get()) current
                else current.copy(
                    integratedLufs = measurement.integratedLufs,
                    truePeakDbtp = measurement.truePeakDbtp,
                    loudnessAnalysisPending = false,
                    loudnessAnalysisError = null,
                )
            }
            measurement
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            if (requestGeneration == generation.get()) {
                loudnessMeasurement = null
                audioPlayer.setNormalizationGainDb(0.0)
                mutableState.update { current ->
                    if (requestGeneration != generation.get()) current
                    else current.copy(
                        loudnessAnalysisPending = false,
                        loudnessAnalysisError = failure.message ?: "Analisis loudness gagal.",
                        loudnessNormalizationApplied = false,
                    )
                }
            }
            null
        }
    }

    private fun applyNormalization(measurement: LoudnessMeasurement, preferences: AudioPreferences) {
        val gain = measurement.gainForTarget(
            targetLufs = preferences.targetLufs,
            preampDb = preferences.preampDb,
            equalizerBoostDb = if (preferences.equalizerEnabled) {
                preferences.bandGainsDb.maxOrNull() ?: 0.0
            } else {
                0.0
            },
        )
        audioPlayer.setNormalizationGainDb(gain)
        mutableState.update {
            it.copy(loudnessNormalizationApplied = preferences.loudnessNormalizationEnabled)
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
                    audioEngine = null,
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
                    audioEngine = null,
                    lyrics = TrackLyricsState(isLoading = true),
                )
                nextGen
            } else {
                mutableState.value = current.copy(
                    isLoading = false,
                    isPlaying = false,
                    positionMs = current.durationMs,
                    audioEngine = null,
                )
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
        fun defaultAudioResolver(
            qualityProvider: () -> AudioQualityPreset,
            cacheEnabledProvider: () -> Boolean,
            audioCache: AudioCache?,
        ): suspend (String) -> ResolvedAudioFile {
            val resolver = YouTubeStreamResolver()
            val playbackBuffer = YouTubePlaybackBuffer()
            return { videoId ->
                val cached = if (cacheEnabledProvider() && audioCache != null) {
                    audioCache.get(videoId)
                } else {
                    null
                }
                if (cached != null) {
                    cached
                } else {
                    val quality = qualityProvider()
                    val resolved = try {
                        resolveStream(videoId, quality, resolver, playbackBuffer)
                    } catch (failure: Exception) {
                        if (!failure.message.orEmpty().contains("HTTP 403")) throw failure
                        resolveStream(videoId, quality, resolver, playbackBuffer)
                    }
                    if (cacheEnabledProvider() && audioCache != null) {
                        val cachedPath = audioCache.put(videoId, resolved.path, resolved.streamInfo)
                        if (cachedPath != resolved.path) {
                            playbackBuffer.discard(resolved.path)
                        }
                        resolved.copy(path = cachedPath)
                    } else {
                        resolved
                    }
                }
            }
        }

        private suspend fun resolveStream(
            videoId: String,
            qualityPreset: AudioQualityPreset,
            resolver: YouTubeStreamResolver,
            playbackBuffer: YouTubePlaybackBuffer,
        ): ResolvedAudioFile {
            val stream = resolver.resolveAudioStream(videoId, qualityPreset)
            val path = playbackBuffer.cache(stream)
            return ResolvedAudioFile(
                path = path,
                streamInfo = AudioStreamInfo(
                    mimeType = stream.mimeType,
                    codecs = stream.codecs,
                    bitrateBps = stream.bitrate,
                    sampleRateHz = stream.sampleRate,
                ),
            )
        }
    }
}
