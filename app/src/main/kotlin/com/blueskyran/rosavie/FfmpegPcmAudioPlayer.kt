package com.blueskyran.rosavie

import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.ReentrantLock
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.DataLine
import javax.sound.sampled.SourceDataLine
import kotlin.math.roundToInt
import kotlin.concurrent.withLock

internal class ProfileAudioPlayer : AudioPlayer {
    private val lock = Any()
    private val streamPlayer = StreamAudioPlayer(deleteMediaFiles = false)
    private val pcmPlayer = FfmpegPcmAudioPlayer()
    private var activePlayer: AudioPlayer = streamPlayer
    private var profile = DspProfile.STANDARD
    private var preferences = AudioPreferences()
    private var normalizationGainDb = 0.0
    private var volume = 1.0
    private var rate = 1.0
    private var sourceFile: Path? = null
    private var positionMs = 0L
    private var playing = false
    private var callbacks: PlaybackCallbacks? = null
    private var dspErrorHandler: (String) -> Unit = {}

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
            sourceFile?.takeIf { it != file }?.let(streamPlayer::stopAndDelete)
            sourceFile = file
            positionMs = 0L
            playing = true
            callbacks = PlaybackCallbacks(onReady, onPosition, onFinished, onError)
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
            activePlayer.setEqualizer(preferences, onError)
            if (changed && activePlayer === pcmPlayer) restartActivePlayer()
        }
    }

    override fun setDspProfile(profile: DspProfile, onError: (String) -> Unit) {
        synchronized(lock) {
            dspErrorHandler = onError
            if (this.profile == profile) return
            this.profile = profile
            activePlayer.setDspProfile(profile, onError)
            val nextPlayer = if (profile == DspProfile.STANDARD) streamPlayer else pcmPlayer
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

    override fun close() {
        synchronized(lock) {
            pcmPlayer.close()
            streamPlayer.stopAndDelete(sourceFile)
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
                    streamPlayer.stopAndDelete(sourceFile)
                    sourceFile = null
                    callbacks = null
                    playing = false
                    handlers.onFinished()
                }
            }
            val onError: (String) -> Unit = { message ->
                synchronized(lock) {
                    if (player !== activePlayer) return@synchronized
                    if (player === pcmPlayer && profile != DspProfile.STANDARD) {
                        val failedPosition = positionMs
                        dspErrorHandler("DSP gagal; beralih ke JavaFX: $message")
                        pcmPlayer.stop()
                        activePlayer = streamPlayer
                        applyStoredSettings()
                        startActivePlayer(failedPosition)
                    } else {
                        streamPlayer.stopAndDelete(sourceFile)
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
            if (player === pcmPlayer && profile != DspProfile.STANDARD) {
                val failedPosition = startAtMs
                dspErrorHandler("DSP tidak tersedia; beralih ke JavaFX: ${failure.message ?: "kesalahan output PCM"}")
                pcmPlayer.stop()
                activePlayer = streamPlayer
                applyStoredSettings()
                startActivePlayer(failedPosition)
            } else {
                streamPlayer.stopAndDelete(sourceFile)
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
    private var profile = DspProfile.HI_FI_RESAMPLING
    @Volatile
    private var support = FfmpegDspSupport(emptySet(), false)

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
            active.line.start()
        }
    }

    override fun seekTo(positionMs: Long) {
        val active = session ?: return
        val startAt = positionMs.coerceAtLeast(0)
        val callbacks = active.callbacks
        val file = active.file
        startSession(file, startAt, callbacks)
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
        val format = AudioFormat(OUTPUT_SAMPLE_RATE.toFloat(), OUTPUT_BITS, CHANNELS, true, false)
        val lineInfo = DataLine.Info(SourceDataLine::class.java, format)
        require(AudioSystem.isLineSupported(lineInfo)) {
            "Perangkat audio tidak mendukung PCM 24-bit/96kHz; JavaFX tetap dapat memutar sumber."
        }
        val line = AudioSystem.getSourceDataLine(format)
        line.open(format, OUTPUT_BUFFER_SIZE)
        val logFile = Files.createTempFile("rosavie-ffmpeg-dsp-", ".log")
        var process: Process? = null
        try {
            val startedProcess = ProcessBuilder(command(file, detected, startAtMs))
                .redirectError(logFile.toFile())
                .start()
            process = startedProcess
            val nextSession = PcmSession(
                file = file,
                basePositionMs = startAtMs,
                process = startedProcess,
                line = line,
                logFile = logFile,
                callbacks = callbacks,
            )
            session = nextSession
            line.start()
            callbacks.onReady(0L)
            nextSession.worker = Thread({ pumpPcm(nextSession) }, "Rosavie-FFmpeg-PCM").apply {
                isDaemon = true
                start()
            }
        } catch (failure: Exception) {
            process?.let(::stopProcess)
            line.close()
            Files.deleteIfExists(logFile)
            throw failure
        }
    }

    private fun command(file: Path, detected: FfmpegDspSupport, startAtMs: Long = 0): List<String> {
        val graph = buildList {
            add(if (detected.soxrResampler) {
                "aresample=$OUTPUT_SAMPLE_RATE:resampler=soxr:precision=28"
            } else {
                "aresample=$OUTPUT_SAMPLE_RATE:resampler=swr:filter_size=64:filter_type=kaiser:kaiser_beta=9"
            })
            if (audioPreferences.equalizerEnabled) {
                EQUALIZER_FREQUENCIES_HZ.zip(audioPreferences.bandGainsDb).forEach { (frequency, gain) ->
                    if (gain != 0.0) add("equalizer=f=$frequency:t=q:w=1:g=$gain")
                }
            }
            when (profile) {
                DspProfile.ACOUSTIC_CLARITY -> add("crystalizer=i=0.8:c=0")
                DspProfile.HEADPHONE_SOUNDSTAGE -> add("crossfeed=strength=0.15:range=0.5:level_in=0.9:level_out=1")
                else -> Unit
            }
            val equalizerHeadroom = if (audioPreferences.equalizerEnabled) {
                -(audioPreferences.bandGainsDb.maxOrNull() ?: 0.0).coerceAtLeast(0.0)
            } else {
                0.0
            }
            val totalGain = audioPreferences.preampDb + normalizationGainDb + equalizerHeadroom
            if (totalGain != 0.0) add("volume=${totalGain}dB")
            if (rate != 1.0) add("atempo=$rate")
            add(
                when (detected.limiterFilter) {
                    "alimiter" -> "alimiter=limit=0.891251:level=false"
                    else -> "acompressor=threshold=0.891251:ratio=20:attack=5:release=50:makeup=1"
                },
            )
        }
        return buildList {
            addAll(listOf(FfmpegRuntime.ensureInstalled().toString(), "-hide_banner", "-nostdin", "-loglevel", "error"))
            if (startAtMs > 0) addAll(listOf("-ss", "%.3f".format(java.util.Locale.ROOT, startAtMs / 1000.0)))
            addAll(
                listOf(
                    "-i", file.toAbsolutePath().toString(),
                    "-map", "0:a:0",
                    "-vn",
                    "-af", graph.joinToString(","),
                    "-ar", OUTPUT_SAMPLE_RATE.toString(),
                    "-ac", CHANNELS.toString(),
                    "-c:a", "pcm_s24le",
                    "-f", "s24le",
                    "pipe:1",
                ),
            )
        }
    }

    private fun pumpPcm(active: PcmSession) {
        var remainder = ByteArray(0)
        try {
            active.process.inputStream.use { input ->
                val buffer = ByteArray(PCM_CHUNK_SIZE)
                while (!active.stopped) {
                    awaitResume(active)
                    val read = input.read(buffer)
                    if (read < 0) break
                    val combined = ByteArray(remainder.size + read)
                    remainder.copyInto(combined)
                    buffer.copyInto(combined, remainder.size, 0, read)
                    val alignedSize = combined.size - combined.size % FRAME_SIZE
                    if (alignedSize > 0) {
                        scaleVolume(combined, alignedSize, volume)
                        var offset = 0
                        while (offset < alignedSize && !active.stopped) {
                            awaitResume(active)
                            offset += active.line.write(combined, offset, alignedSize - offset)
                        }
                        active.callbacks.onPosition(currentPosition(active))
                    }
                    remainder = combined.copyOfRange(alignedSize, combined.size)
                }
            }
            if (!active.process.waitFor(STOP_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)) {
                stopProcess(active.process)
                throw IOException("Proses FFmpeg tidak berhenti setelah output PCM selesai.")
            }
            val exitCode = active.process.exitValue()
            if (active.stopped) return
            if (exitCode != 0) {
                val detail = Files.readString(active.logFile).lineSequence()
                    .lastOrNull(String::isNotBlank)?.trim()
                throw IOException(detail ?: "FFmpeg gagal menghasilkan PCM.")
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
            active.line.close()
            Files.deleteIfExists(active.logFile)
        }
    }

    private fun awaitResume(active: PcmSession) {
        active.pauseLock.withLock {
            while (active.paused && !active.stopped) active.resumed.await()
        }
    }

    private fun currentPosition(active: PcmSession): Long =
        active.basePositionMs + (active.line.framePosition * 1000.0 / OUTPUT_SAMPLE_RATE * rate).toLong()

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

    private fun scaleVolume(pcm: ByteArray, length: Int, gain: Double) {
        if (gain >= 0.9999) return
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
        val process: Process,
        val line: SourceDataLine,
        val logFile: Path,
        val callbacks: PcmCallbacks,
        var basePositionMs: Long = 0,
        val pauseLock: ReentrantLock = ReentrantLock(),
        val resumed: java.util.concurrent.locks.Condition = pauseLock.newCondition(),
        @Volatile var paused: Boolean = false,
        @Volatile var stopped: Boolean = false,
        @Volatile var worker: Thread? = null,
    )

    private companion object {
        const val OUTPUT_SAMPLE_RATE = 96_000
        const val OUTPUT_BITS = 24
        const val CHANNELS = 2
        const val FRAME_SIZE = OUTPUT_BITS / 8 * CHANNELS
        const val PCM_CHUNK_SIZE = 64 * 1024
        const val OUTPUT_BUFFER_SIZE = OUTPUT_SAMPLE_RATE * FRAME_SIZE / 10
        const val STOP_TIMEOUT_MILLIS = 750L
    }
}
