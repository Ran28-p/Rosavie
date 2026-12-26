package com.blueskyran.rosavie

import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.util.Locale
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import java.util.concurrent.locks.ReentrantLock
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.DataLine
import javax.sound.sampled.SourceDataLine
import kotlin.concurrent.withLock
import kotlin.math.roundToInt

internal class ProfileAudioPlayer : AudioPlayer {
    private val lock = Any()
    private val streamPlayer = StreamAudioPlayer(deleteMediaFiles = false)
    private val pcmPlayer = FfmpegPcmAudioPlayer()
    private var activePlayer: AudioPlayer = streamPlayer
    private var profile = DspProfile.DIRECT
    private var preferences = AudioPreferences()
    private var normalizationGainDb = 0.0
    private var volume = 1.0
    private var rate = 1.0
    private var sourceFile: Path? = null
    private var positionMs = 0L
    private var playing = false
    private var callbacks: PlaybackCallbacks? = null
    private var dspErrorHandler: (String) -> Unit = {}
    @Volatile
    private var spectrumListener: ((FloatArray) -> Unit)? = null

    override val activeEngine: AudioEngine
        get() = synchronized(lock) {
            if (activePlayer === pcmPlayer) AudioEngine.FFMPEG_PCM else AudioEngine.JAVA_FX
        }

    override fun prepare(onReady: () -> Unit, onError: (String) -> Unit) =
        streamPlayer.prepare(onReady, onError)

    override fun play(
        file: Path,
        onReady: (durationMs: Long) -> Unit,
        onPosition: (positionMs: Long) -> Unit,
        onFinished: () -> Unit,
        onError: (message: String) -> Unit,
    ) {
        synchronized(lock) {
            activePlayer.stop()
            sourceFile?.takeIf { it != file }?.let(::stopAndDeleteIfTemporary)
            sourceFile = file
            positionMs = 0L
            playing = true
            callbacks = PlaybackCallbacks(onReady, onPosition, onFinished, onError)
            activePlayer = if (shouldUsePcmPlayer(file)) pcmPlayer else streamPlayer
            applyStoredSettings()
            startActivePlayer(positionMs)
        }
    }

    override fun pause() {
        synchronized(lock) {
            playing = false
            activePlayer.pause()
        }
    }

    override fun resume() {
        synchronized(lock) {
            playing = true
            activePlayer.resume()
        }
    }

    override fun seekTo(positionMs: Long) {
        synchronized(lock) {
            this.positionMs = positionMs.coerceAtLeast(0)
            activePlayer.seekTo(this.positionMs)
        }
    }

    override fun setVolume(level: Double) {
        synchronized(lock) {
            volume = level.coerceIn(0.0, 1.0)
            activePlayer.setVolume(volume)
        }
    }

    override fun setRate(rate: Double) {
        synchronized(lock) {
            this.rate = rate.coerceIn(0.5, 2.0)
            activePlayer.setRate(this.rate)
        }
    }

    override fun setEqualizer(preferences: AudioPreferences, onError: (String) -> Unit) {
        synchronized(lock) {
            val changed = this.preferences != preferences
            this.preferences = preferences
            dspErrorHandler = onError
            val nextPlayer = if (shouldUsePcmPlayer(sourceFile)) pcmPlayer else streamPlayer
            val engineChanged = activePlayer !== nextPlayer
            if (engineChanged) {
                activePlayer.stop()
                activePlayer = nextPlayer
                applyStoredSettings()
                if (sourceFile != null) startActivePlayer(positionMs)
            } else {
                activePlayer.setEqualizer(preferences, onError)
                if (changed && activePlayer === pcmPlayer) restartActivePlayer()
            }
        }
    }

    override fun setDspProfile(profile: DspProfile, onError: (String) -> Unit) {
        synchronized(lock) {
            dspErrorHandler = onError
            if (this.profile == profile) return
            this.profile = profile
            activePlayer.setDspProfile(profile, onError)
            val nextPlayer = if (shouldUsePcmPlayer(sourceFile)) pcmPlayer else streamPlayer
            if (activePlayer === nextPlayer) {
                if (activePlayer === pcmPlayer) restartActivePlayer()
                return
            }
            if (sourceFile == null) {
                activePlayer.stop()
                activePlayer = nextPlayer
                applyStoredSettings()
            } else {
                positionMs = positionMs.coerceAtLeast(0)
                activePlayer.stop()
                activePlayer = nextPlayer
                applyStoredSettings()
                startActivePlayer(positionMs)
            }
        }
    }

    private fun shouldUsePcmPlayer(file: Path? = sourceFile): Boolean {
        if (profile != DspProfile.DIRECT) return true
        if (preferences.equalizerEnabled) return true
        if (preferences.skipSilenceEnabled || preferences.crossfadeMs > 0) return true
        if (preferences.semitoneShift != 0.0) return true
        if (preferences.karaokeModeEnabled) return true
        return isWebmContainer(file)
    }

    private fun stopAndDeleteIfTemporary(file: Path?) {
        if (file == null) return
        val tempRoot = Path.of(System.getProperty("java.io.tmpdir"), "rosavie-playback").toAbsolutePath().normalize()
        if (file.toAbsolutePath().normalize().startsWith(tempRoot)) {
            streamPlayer.stopAndDelete(file)
        } else {
            streamPlayer.stop()
        }
    }

    private fun isWebmContainer(file: Path?): Boolean =
        file?.fileName?.toString()?.endsWith(".webm", ignoreCase = true) == true

    override fun setNormalizationGainDb(gainDb: Double) {
        require(gainDb.isFinite()) { "Gain normalisasi harus berupa angka terbatas." }
        synchronized(lock) {
            val normalized = gainDb.coerceIn(
                LoudnessMeasurement.MIN_NORMALIZATION_GAIN_DB,
                LoudnessMeasurement.MAX_NORMALIZATION_GAIN_DB,
            )
            if (normalizationGainDb == normalized) return
            normalizationGainDb = normalized
            activePlayer.setNormalizationGainDb(normalized)
            if (activePlayer === pcmPlayer) restartActivePlayer()
        }
    }

    override fun setSpectrumListener(listener: ((FloatArray) -> Unit)?) {
        synchronized(lock) {
            spectrumListener = listener
            streamPlayer.setSpectrumListener(listener)
            pcmPlayer.setSpectrumListener(listener)
        }
    }

    override fun close() {
        synchronized(lock) {
            pcmPlayer.close()
            stopAndDeleteIfTemporary(sourceFile)
            sourceFile = null
            callbacks = null
            playing = false
        }
    }

    private fun restartActivePlayer() {
        if (sourceFile == null) return
        activePlayer.stop()
        startActivePlayer(positionMs)
    }

    private fun applyStoredSettings() {
        activePlayer.setVolume(volume)
        activePlayer.setRate(rate)
        activePlayer.setDspProfile(profile, dspErrorHandler)
        activePlayer.setEqualizer(preferences, dspErrorHandler)
        activePlayer.setNormalizationGainDb(normalizationGainDb)
    }

    private fun startActivePlayer(startAtMs: Long) {
        val file = sourceFile ?: return
        val player = activePlayer
        val handlers = callbacks ?: return
        val canFallbackToJavaFx = !isWebmContainer(file)
        try {
            val onReady: (Long) -> Unit = { duration ->
                synchronized(lock) {
                    if (player !== activePlayer) return@synchronized
                    if (startAtMs > 0 && player !== pcmPlayer) player.seekTo(startAtMs)
                    if (!playing) player.pause()
                    handlers.onReady(duration)
                }
            }
            val onPosition: (Long) -> Unit = { position ->
                synchronized(lock) {
                    if (player !== activePlayer) return@synchronized
                    positionMs = position
                    handlers.onPosition(position)
                }
            }
            val onFinished: () -> Unit = {
                synchronized(lock) {
                    if (player !== activePlayer) return@synchronized
                    stopAndDeleteIfTemporary(sourceFile)
                    sourceFile = null
                    callbacks = null
                    playing = false
                    handlers.onFinished()
                }
            }
            val onError: (String) -> Unit = { message ->
                synchronized(lock) {
                    if (player !== activePlayer) return@synchronized
                    if (player === pcmPlayer && canFallbackToJavaFx && shouldUsePcmPlayer(file)) {
                        val failedPosition = positionMs
                        dspErrorHandler("DSP gagal; beralih ke JavaFX: $message")
                        pcmPlayer.stop()
                        activePlayer = streamPlayer
                        applyStoredSettings()
                        startActivePlayer(failedPosition)
                    } else {
                        stopAndDeleteIfTemporary(sourceFile)
                        sourceFile = null
                        callbacks = null
                        playing = false
                        handlers.onError(message)
                    }
                }
            }
            if (player === pcmPlayer) {
                pcmPlayer.playFrom(
                    file = file,
                    startAtMs = startAtMs,
                    onReady = onReady,
                    onPosition = onPosition,
                    onFinished = onFinished,
                    onError = onError,
                )
            } else {
                player.play(
                    file = file,
                    onReady = onReady,
                    onPosition = onPosition,
                    onFinished = onFinished,
                    onError = onError,
                )
            }
        } catch (failure: Exception) {
            if (player === pcmPlayer && canFallbackToJavaFx && shouldUsePcmPlayer(file)) {
                val failedPosition = startAtMs
                dspErrorHandler("DSP tidak tersedia; beralih ke JavaFX: ${failure.message ?: "kesalahan output PCM"}")
                pcmPlayer.stop()
                activePlayer = streamPlayer
                applyStoredSettings()
                startActivePlayer(failedPosition)
            } else {
                stopAndDeleteIfTemporary(sourceFile)
                sourceFile = null
                callbacks = null
                playing = false
                handlers.onError(failure.message ?: "Pemutaran audio gagal.")
            }
        }
    }

    private data class PlaybackCallbacks(
        val onReady: (Long) -> Unit,
        val onPosition: (Long) -> Unit,
        val onFinished: () -> Unit,
        val onError: (String) -> Unit,
    )
}

internal fun parseProbeDurationMs(output: String): Long {
    val seconds = output.trim().toDoubleOrNull() ?: return 0L
    if (!seconds.isFinite() || seconds <= 0.0) return 0L
    return (seconds * 1_000.0).toLong()
}

internal fun parseFfmpegDurationMs(output: String): Long? {
    val match = FFMPEG_DURATION_REGEX.find(output) ?: return null
    val hours = match.groupValues[1].toLongOrNull() ?: return null
    val minutes = match.groupValues[2].toLongOrNull() ?: return null
    val seconds = match.groupValues[3].toLongOrNull() ?: return null
    val fraction = match.groupValues[4].padEnd(3, '0').take(3).toLongOrNull() ?: return null
    return hours * 3_600_000L + minutes * 60_000L + seconds * 1_000L + fraction
}

private val FFMPEG_DURATION_REGEX = Regex("""Duration:\s*(\d+):(\d+):(\d+)\.(\d+)""")

internal data class PcmOutputFormat(
    val sampleRateHz: Int,
    val bitsPerSample: Int,
    val channels: Int = 2,
) {
    val frameSize: Int
        get() = (bitsPerSample / 8) * channels

    val ffmpegCodec: String
        get() = if (bitsPerSample == 16) "pcm_s16le" else "pcm_s24le"

    val ffmpegFormat: String
        get() = if (bitsPerSample == 16) "s16le" else "s24le"

    fun toAudioFormat(): AudioFormat =
        AudioFormat(sampleRateHz.toFloat(), bitsPerSample, channels, true, false)
}

internal object FfmpegPcmPipeline {
    val PRIMARY_FORMAT = PcmOutputFormat(sampleRateHz = 96_000, bitsPerSample = 24, channels = 2)
    val FALLBACK_FORMAT = PcmOutputFormat(sampleRateHz = 48_000, bitsPerSample = 16, channels = 2)
    const val PREBUFFER_MS = 150
    private const val LINE_BUFFER_MS = 200
    private const val READ_CHUNKS = 1024

    fun pcmChunkSize(frameSize: Int): Int {
        require(frameSize > 0) { "Frame size must be positive." }
        return frameSize * READ_CHUNKS
    }

    fun prebufferBytes(sampleRateHz: Int, frameSize: Int, prebufferMs: Int = PREBUFFER_MS): Int {
        val rawBytes = (sampleRateHz.toLong() * frameSize * prebufferMs / 1000L).toInt()
        val aligned = rawBytes - (rawBytes % frameSize)
        return aligned.coerceAtLeast(frameSize)
    }

    fun lineBufferSize(sampleRateHz: Int, frameSize: Int): Int =
        prebufferBytes(sampleRateHz, frameSize, LINE_BUFFER_MS)

    fun buildFilterGraph(
        profile: DspProfile,
        detected: FfmpegDspSupport,
        sampleRateHz: Int,
        preferences: AudioPreferences,
        normalizationGainDb: Double,
        rate: Double,
    ): List<String> = buildList {
        if (profile != DspProfile.DIRECT) {
            add(
                if (detected.soxrResampler) {
                    "aresample=$sampleRateHz:resampler=soxr:precision=28:dither_method=shibata"
                } else {
                    "aresample=$sampleRateHz:resampler=swr:filter_size=64:filter_type=kaiser:kaiser_beta=9"
                },
            )
        }
        if (profile == DspProfile.ACOUSTIC_CLARITY) {
            add("crystalizer=i=1.5:c=true")
        }
        if (preferences.equalizerEnabled) {
            EQUALIZER_FREQUENCIES_HZ.zip(preferences.bandGainsDb).forEach { (frequency, gain) ->
                if (gain != 0.0) add("equalizer=f=$frequency:t=q:w=1:g=$gain")
            }
        }
        val equalizerHeadroom = if (preferences.equalizerEnabled) {
            -(preferences.bandGainsDb.maxOrNull() ?: 0.0).coerceAtLeast(0.0)
        } else {
            0.0
        }
        val totalGain = preferences.preampDb + normalizationGainDb + equalizerHeadroom
        if (totalGain != 0.0) add("volume=${totalGain}dB")
        if (preferences.karaokeModeEnabled) {
            if ("stereotools" in detected.filters) {
                add("stereotools=slev=0.05:mode=ms>lr")
            } else {
                add("pan=stereo|c0=c0-0.85*c1|c1=c1-0.85*c0")
            }
        }
        if (preferences.skipSilenceEnabled) {
            add("silenceremove=start_periods=1:start_duration=0.35:start_threshold=-50dB:stop_periods=-1:stop_duration=0.6:stop_threshold=-50dB")
        }
        if (preferences.crossfadeMs > 0) {
            add("afade=t=in:st=0:d=%.3f".format(Locale.ROOT, preferences.crossfadeMs / 1000.0))
        }
        val semitones = preferences.semitoneShift
        if (semitones != 0.0) {
            val pitchFactor = Math.pow(2.0, semitones / 12.0)
            if ("rubberband" in detected.filters) {
                add("rubberband=pitch=%.6f:tempo=%.6f".format(Locale.ROOT, pitchFactor, rate))
            } else {
                val targetRate = (sampleRateHz * pitchFactor).roundToInt().coerceAtLeast(8_000)
                add("asetrate=$targetRate")
                add("aresample=$sampleRateHz")
                val combinedTempo = (rate / pitchFactor).coerceIn(0.5, 4.0)
                if (combinedTempo != 1.0) {
                    appendAtempoFilters(this, combinedTempo)
                }
            }
        } else if (rate != 1.0) {
            appendAtempoFilters(this, rate)
        }
        if (isNotEmpty()) {
            add(
                when (detected.limiterFilter) {
                    "alimiter" -> "alimiter=limit=0.95:attack=5:release=50"
                    else -> "acompressor=threshold=0.95:ratio=20:attack=5:release=50:makeup=1"
                },
            )
        }
    }

    fun buildCommand(
        ffmpegExecutable: Path,
        file: Path,
        startAtMs: Long,
        outputFormat: PcmOutputFormat,
        filterGraph: List<String>,
    ): List<String> = buildList {
        addAll(listOf(ffmpegExecutable.toString(), "-hide_banner", "-nostdin", "-loglevel", "error"))
        if (startAtMs > 0) addAll(listOf("-ss", "%.3f".format(Locale.ROOT, startAtMs / 1000.0)))
        addAll(listOf("-i", file.toAbsolutePath().toString(), "-map", "0:a:0", "-vn"))
        if (filterGraph.isNotEmpty()) {
            addAll(listOf("-af", filterGraph.joinToString(",")))
        }
        addAll(
            listOf(
                "-f", outputFormat.ffmpegFormat,
                "-acodec", outputFormat.ffmpegCodec,
                "-ar", outputFormat.sampleRateHz.toString(),
                "-ac", outputFormat.channels.toString(),
                "pipe:1",
            ),
        )
    }

    private fun appendAtempoFilters(target: MutableList<String>, tempo: Double) {
        var remaining = tempo
        while (remaining > 2.0) {
            target.add("atempo=2.0")
            remaining /= 2.0
        }
        while (remaining < 0.5) {
            target.add("atempo=0.5")
            remaining /= 0.5
        }
        if (kotlin.math.abs(remaining - 1.0) > 1e-4) {
            target.add("atempo=%.6f".format(Locale.ROOT, remaining))
        }
    }
}

private class FfmpegPcmAudioPlayer : AudioPlayer {
    @Volatile
    private var session: PcmSession? = null
    @Volatile
    private var audioPreferences = AudioPreferences()
    @Volatile
    private var normalizationGainDb = 0.0
    @Volatile
    private var volume = 1.0
    @Volatile
    private var rate = 1.0
    @Volatile
    private var profile = DspProfile.DIRECT
    @Volatile
    private var support = FfmpegDspSupport(emptySet(), false)
    @Volatile
    private var spectrumListener: ((FloatArray) -> Unit)? = null
    private val spectrumMeter = SpectrumMeter()
    private var spectrumRing = FloatArray(SpectrumMeter.WINDOW_SIZE)
    private var spectrumRingFill = 0

    override fun prepare(onReady: () -> Unit, onError: (String) -> Unit) {
        try {
            support = FfmpegDspSupportDetector.detect()
            onReady()
        } catch (failure: Exception) {
            onError(failure.message ?: "Filter FFmpeg tidak tersedia.")
        }
    }

    override fun play(
        file: Path,
        onReady: (durationMs: Long) -> Unit,
        onPosition: (positionMs: Long) -> Unit,
        onFinished: () -> Unit,
        onError: (message: String) -> Unit,
    ) {
        startSession(file, 0L, PcmCallbacks(onReady, onPosition, onFinished, onError))
    }

    fun playFrom(
        file: Path,
        startAtMs: Long,
        onReady: (durationMs: Long) -> Unit,
        onPosition: (positionMs: Long) -> Unit,
        onFinished: () -> Unit,
        onError: (message: String) -> Unit,
    ) = startSession(file, startAtMs, PcmCallbacks(onReady, onPosition, onFinished, onError))

    override fun pause() {
        session?.let { active ->
            active.pauseLock.withLock { active.paused = true }
            active.line.stop()
        }
    }

    override fun resume() {
        session?.let { active ->
            active.pauseLock.withLock {
                active.paused = false
                active.resumed.signalAll()
            }
            if (active.lineStarted) {
                active.line.start()
            }
        }
    }

    override fun seekTo(positionMs: Long) {
        val active = session ?: return
        val startAt = positionMs.coerceAtLeast(0)
        val callbacks = active.callbacks
        val file = active.file
        val wasPaused = active.paused
        startSession(file, startAt, callbacks)
        if (wasPaused) pause()
    }

    override fun setVolume(level: Double) {
        volume = level.coerceIn(0.0, 1.0)
    }

    override fun setRate(rate: Double) {
        this.rate = rate.coerceIn(0.5, 2.0)
        session?.let { active ->
            val position = currentPosition(active)
            val callbacks = active.callbacks
            val file = active.file
            startSession(file, position, callbacks)
        }
    }

    override fun setEqualizer(preferences: AudioPreferences, onError: (String) -> Unit) {
        audioPreferences = preferences
        profile = preferences.dspProfile
    }

    override fun setDspProfile(profile: DspProfile, onError: (String) -> Unit) {
        this.profile = profile
    }

    override fun setNormalizationGainDb(gainDb: Double) {
        normalizationGainDb = gainDb
    }

    override fun setSpectrumListener(listener: ((FloatArray) -> Unit)?) {
        spectrumListener = listener
    }

    override fun stop() {
        session?.let(::stopSession)
        session = null
    }

    override fun close() = stop()

    private fun startSession(file: Path, startAtMs: Long, callbacks: PcmCallbacks) {
        stop()
        val detected = support
            .takeIf { it.filters.isNotEmpty() }
            ?: FfmpegDspSupportDetector.detect().also { support = it }
        require(profile.isAvailable(detected)) { "Filter FFmpeg untuk profil ini tidak tersedia." }
        require(Files.isRegularFile(file)) { "File audio untuk DSP tidak ditemukan." }

        val (outputFormat, line) = openSourceDataLine()
        val ffmpegPath = FfmpegRuntime.ensureInstalled()
        val filterGraph = FfmpegPcmPipeline.buildFilterGraph(
            profile = profile,
            detected = detected,
            sampleRateHz = outputFormat.sampleRateHz,
            preferences = audioPreferences,
            normalizationGainDb = normalizationGainDb,
            rate = rate,
        )
        val cmd = FfmpegPcmPipeline.buildCommand(
            ffmpegExecutable = ffmpegPath,
            file = file,
            startAtMs = startAtMs,
            outputFormat = outputFormat,
            filterGraph = filterGraph,
        )

        var process: Process? = null
        val nextSessionRef = AtomicReference<PcmSession?>(null)
        try {
            process = ProcessBuilder(cmd).redirectErrorStream(false).start()
            val lastStderrLine = AtomicReference<String?>(null)
            val durationReported = java.util.concurrent.atomic.AtomicBoolean(false)
            val stderrThread = Thread({
                try {
                    process.errorStream.bufferedReader().useLines { lines ->
                        lines.forEach { lineText ->
                            val trimmed = lineText.trim()
                            if (trimmed.isNotEmpty()) {
                                lastStderrLine.set(trimmed)
                                if (!durationReported.get()) {
                                    parseFfmpegDurationMs(trimmed)?.let { duration ->
                                        if (duration > 0 && durationReported.compareAndSet(false, true)) {
                                            nextSessionRef.get()?.knownDurationMs = duration
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (_: IOException) {
                    // Stream closed on process termination
                }
            }, "Rosavie-FFmpeg-Stderr").apply {
                isDaemon = true
                start()
            }

            val nextSession = PcmSession(
                file = file,
                basePositionMs = startAtMs,
                knownDurationMs = probeDurationMs(file),
                outputFormat = outputFormat,
                process = process,
                stderrThread = stderrThread,
                lastStderrLine = lastStderrLine,
                line = line,
                callbacks = callbacks,
            )
            nextSessionRef.set(nextSession)
            session = nextSession
            nextSession.worker = Thread({ pumpPcm(nextSession) }, "Rosavie-FFmpeg-PCM").apply {
                isDaemon = true
                start()
            }
        } catch (failure: Exception) {
            process?.let(::stopProcess)
            line.close()
            throw failure
        }
    }

    private fun openSourceDataLine(): Pair<PcmOutputFormat, SourceDataLine> {
        val candidates = listOf(FfmpegPcmPipeline.PRIMARY_FORMAT, FfmpegPcmPipeline.FALLBACK_FORMAT)
        var lastFailure: Exception? = null
        for (candidate in candidates) {
            val format = candidate.toAudioFormat()
            val lineInfo = DataLine.Info(SourceDataLine::class.java, format)
            if (!AudioSystem.isLineSupported(lineInfo)) continue
            try {
                val line = AudioSystem.getSourceDataLine(format)
                val bufferBytes = FfmpegPcmPipeline.lineBufferSize(candidate.sampleRateHz, candidate.frameSize)
                line.open(format, bufferBytes)
                return candidate to line
            } catch (failure: Exception) {
                lastFailure = failure
            }
        }
        throw IllegalStateException(
            "Perangkat audio tidak mendukung PCM 24-bit/96kHz maupun fallback 16-bit/48kHz.",
            lastFailure,
        )
    }

    private fun pumpPcm(active: PcmSession) {
        val frameSize = active.outputFormat.frameSize
        val chunkSize = FfmpegPcmPipeline.pcmChunkSize(frameSize)
        val prebufferTarget = FfmpegPcmPipeline.prebufferBytes(
            active.outputFormat.sampleRateHz,
            frameSize,
        )
        var bufferedBeforeStart = 0
        var remainder = ByteArray(0)
        try {
            active.process.inputStream.use { input ->
                val buffer = ByteArray(chunkSize)
                while (!active.stopped) {
                    awaitResume(active)
                    val read = input.read(buffer)
                    if (read < 0) break
                    if (read == 0) continue
                    val combined = ByteArray(remainder.size + read)
                    remainder.copyInto(combined)
                    buffer.copyInto(combined, remainder.size, 0, read)
                    val alignedSize = combined.size - (combined.size % frameSize)
                    if (alignedSize > 0) {
                        scaleVolume(combined, alignedSize, volume, active.outputFormat.bitsPerSample)
                        emitSpectrum(combined, alignedSize, active.outputFormat)
                        var offset = 0
                        while (offset < alignedSize && !active.stopped) {
                            awaitResume(active)
                            val written = active.line.write(combined, offset, alignedSize - offset)
                            offset += written
                            if (!active.lineStarted) {
                                bufferedBeforeStart += written
                                if (bufferedBeforeStart >= prebufferTarget) {
                                    startLineAndNotifyReady(active)
                                }
                            }
                        }
                        if (active.lineStarted) {
                            active.callbacks.onPosition(currentPosition(active))
                        }
                    }
                    remainder = combined.copyOfRange(alignedSize, combined.size)
                }
            }

            if (!active.stopped && !active.lineStarted) {
                startLineAndNotifyReady(active)
            }

            if (!active.process.waitFor(STOP_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)) {
                stopProcess(active.process)
                throw IOException("Proses FFmpeg tidak berhenti setelah output PCM selesai.")
            }
            active.stderrThread.join(STDERR_JOIN_TIMEOUT_MILLIS)
            val exitCode = active.process.exitValue()
            if (active.stopped) return
            if (exitCode != 0) {
                val detail = active.lastStderrLine.get()
                throw IOException(detail ?: "FFmpeg gagal menghasilkan PCM (exit code $exitCode).")
            }
            active.line.drain()
            if (session === active && !active.stopped) {
                session = null
                active.line.close()
                active.callbacks.onFinished()
            }
        } catch (failure: Exception) {
            if (session === active && !active.stopped) {
                session = null
                active.line.close()
                active.callbacks.onError(failure.message ?: "Pemrosesan PCM gagal.")
            }
        } finally {
            if (active.process.isAlive) stopProcess(active.process)
            active.stderrThread.join(STDERR_JOIN_TIMEOUT_MILLIS)
            active.line.close()
        }
    }

    private fun probeDurationMs(file: Path): Long {
        return try {
            val ffprobe = FfmpegRuntime.ensureInstalled().resolveSibling("ffprobe.exe")
            if (!Files.isRegularFile(ffprobe)) return 0L
            val process = ProcessBuilder(
                ffprobe.toString(),
                "-v", "error",
                "-show_entries", "format=duration",
                "-of", "default=noprint_wrappers=1:nokey=1",
                file.toAbsolutePath().toString(),
            ).redirectErrorStream(true).start()
            val output = process.inputStream.bufferedReader().use { it.readText() }
            if (!process.waitFor(2_000, TimeUnit.MILLISECONDS)) {
                process.destroyForcibly()
                return 0L
            }
            parseProbeDurationMs(output)
        } catch (_: Exception) {
            0L
        }
    }

    private fun startLineAndNotifyReady(active: PcmSession) {
        if (active.lineStarted || active.stopped) return
        active.line.start()
        active.lineStarted = true
        active.callbacks.onReady(active.knownDurationMs)
    }

    private fun awaitResume(active: PcmSession) {
        active.pauseLock.withLock {
            while (active.paused && !active.stopped) active.resumed.await()
        }
    }

    private fun currentPosition(active: PcmSession): Long =
        active.basePositionMs + (active.line.framePosition * 1000.0 / active.outputFormat.sampleRateHz * rate).toLong()

    private fun stopSession(active: PcmSession) {
        active.stopped = true
        active.pauseLock.withLock {
            active.stopped = true
            active.paused = false
            active.resumed.signalAll()
        }
        active.line.stop()
        active.line.flush()
        active.line.close()
        stopProcess(active.process)
        active.stderrThread.join(STDERR_JOIN_TIMEOUT_MILLIS)
        active.worker?.takeIf { it !== Thread.currentThread() }?.join(STOP_TIMEOUT_MILLIS)
    }

    private fun stopProcess(process: Process) {
        if (process.isAlive) {
            process.destroy()
            if (!process.waitFor(STOP_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)) {
                process.destroyForcibly()
                process.waitFor(STOP_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)
            }
        }
    }

    private fun emitSpectrum(pcm: ByteArray, length: Int, format: PcmOutputFormat) {
        val listener = spectrumListener ?: return
        val mono = PcmMonoConverter.toMonoFloats(pcm, length, format.bitsPerSample, format.channels)
        if (mono.isEmpty()) return
        val needed = SpectrumMeter.WINDOW_SIZE
        if (mono.size >= needed) {
            mono.copyInto(spectrumRing, 0, mono.size - needed, mono.size)
            spectrumRingFill = needed
        } else {
            val shift = (spectrumRingFill + mono.size - needed).coerceAtLeast(0)
            if (shift > 0 && spectrumRingFill > shift) {
                spectrumRing.copyInto(spectrumRing, 0, shift, spectrumRingFill)
            }
            val start = (spectrumRingFill - shift).coerceAtLeast(0)
            mono.copyInto(spectrumRing, start)
            spectrumRingFill = (start + mono.size).coerceAtMost(needed)
        }
        if (spectrumRingFill >= needed) {
            spectrumMeter.computeBars(spectrumRing, format.sampleRateHz)?.let(listener)
        }
    }

    private fun scaleVolume(pcm: ByteArray, length: Int, gain: Double, bitsPerSample: Int) {
        if (gain >= 0.9999) return
        if (bitsPerSample == 16) {
            var index = 0
            while (index + 1 < length) {
                val raw = (pcm[index].toInt() and 0xff) or (pcm[index + 1].toInt() shl 8)
                val scaled = (raw * gain).roundToInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                pcm[index] = scaled.toByte()
                pcm[index + 1] = (scaled shr 8).toByte()
                index += 2
            }
            return
        }
        var index = 0
        while (index + 2 < length) {
            val raw = (pcm[index].toInt() and 0xff) or
                ((pcm[index + 1].toInt() and 0xff) shl 8) or
                ((pcm[index + 2].toInt() and 0xff) shl 16)
            val sample = if (raw and 0x800000 != 0) raw or -0x1000000 else raw
            val scaled = (sample * gain).roundToInt().coerceIn(-0x800000, 0x7fffff)
            pcm[index] = scaled.toByte()
            pcm[index + 1] = (scaled shr 8).toByte()
            pcm[index + 2] = (scaled shr 16).toByte()
            index += 3
        }
    }

    private data class PcmCallbacks(
        val onReady: (Long) -> Unit,
        val onPosition: (Long) -> Unit,
        val onFinished: () -> Unit,
        val onError: (String) -> Unit,
    )

    private data class PcmSession(
        val file: Path,
        val outputFormat: PcmOutputFormat,
        val process: Process,
        val stderrThread: Thread,
        val lastStderrLine: AtomicReference<String?>,
        val line: SourceDataLine,
        val callbacks: PcmCallbacks,
        var basePositionMs: Long = 0,
        @Volatile var knownDurationMs: Long = 0,
        val pauseLock: ReentrantLock = ReentrantLock(),
        val resumed: java.util.concurrent.locks.Condition = pauseLock.newCondition(),
        @Volatile var paused: Boolean = false,
        @Volatile var stopped: Boolean = false,
        @Volatile var lineStarted: Boolean = false,
        @Volatile var worker: Thread? = null,
    )

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 750L
        const val STDERR_JOIN_TIMEOUT_MILLIS = 250L
    }
}
