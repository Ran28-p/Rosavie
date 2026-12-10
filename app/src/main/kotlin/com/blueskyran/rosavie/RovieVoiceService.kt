package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URI
import java.nio.charset.StandardCharsets
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.security.MessageDigest
import java.util.Base64
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import javax.sound.sampled.AudioFileFormat
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioInputStream
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.DataLine
import javax.sound.sampled.TargetDataLine
import kotlin.math.sqrt

/** Voice commands and spoken replies are English only; this keeps recognition fast and the model small. */
internal const val ROVIE_LANGUAGE = "en"

internal enum class RovieVoicePhase(val label: String) {
    DISABLED("Nonaktif"),
    PREPARING("Menyiapkan mesin suara"),
    DOWNLOADING_MODEL("Mengunduh model suara"),
    LISTENING("Mendengarkan wake phrase"),
    CHECKING_WAKE("Memeriksa wake phrase"),
    AWAITING_COMMAND("Menunggu perintah"),
    PROCESSING_COMMAND("Mengenali perintah"),
    SPEAKING("Rovie sedang berbicara"),
    ERROR("Asisten suara mengalami masalah"),
}

internal data class RovieVoiceState(
    val phase: RovieVoicePhase = RovieVoicePhase.DISABLED,
    val message: String = "Rovie nonaktif.",
    val microphoneActive: Boolean = false,
    val lastHeard: String? = null,
)

internal interface RovieAudioCapture {
    suspend fun open()
    suspend fun record(durationMs: Long): Path

    /**
     * Wake listening: the microphone stays open between calls and each window overlaps the previous one,
     * so a phrase is never lost in the gap between clips. Fakes without this behavior just record a clip.
     */
    suspend fun recordWindow(durationMs: Long): Path = record(durationMs)

    fun close()
}

internal interface RovieSpeechRecognizer {
    suspend fun transcribe(wav: Path, language: String): String
    fun stop()
}

internal fun interface RovieWakeWordDetector {
    suspend fun detect(wav: Path): String?
}

internal fun interface RovieVoiceResponder {
    suspend fun speak(text: String)
}

internal object RovieWakePhrase {
    // Whisper often renders "Hey Rovie" as "Hey Robbie", "Hey Robby", "Hey Ruby", etc.
    // Greetings can be "Hey", "Hi", "Hei". Strip quotes and punctuation before matching.
    private val prefix = Regex(
        "^\\s*[\"“'‘]?(?:hey|hi|hei|ay)[\\s,.!?-]+(rovie|robie|roby|robbie|robby|rovi|rovy|rovey|rowie|rover|ruby|rubie|movie|ravi|robin)(?=$|[\\s,.:;!?\\-\"”'’])",
        RegexOption.IGNORE_CASE,
    )

    fun isAtStart(transcript: String): Boolean = prefix.containsMatchIn(transcript)

    fun removePrefix(transcript: String): String? {
        val match = prefix.find(transcript) ?: return null
        return transcript.substring(match.range.last + 1)
            .trim()
            .trimStart(',', ':', ';', '!', '?', '-', '.', '"', '“', '”', '\'', '‘', '’')
            .trim()
    }
}

/**
 * Cheap energy gate: skips Whisper for clips that are silent, which saves CPU and avoids
 * hallucinated text ("Thank you.") on empty audio. Fails open when the clip cannot be read.
 */
internal object RovieSilenceGate {
    private const val FRAME_MS = 20
    const val FRAME_RMS_THRESHOLD = 0.003
    const val MIN_ACTIVE_FRAMES = 4

    fun hasSpeech(wav: Path): Boolean {
        val levels = frameLevels(wav) ?: return true
        return levels.count { it >= FRAME_RMS_THRESHOLD } >= MIN_ACTIVE_FRAMES
    }

    /** RMS of every 20 ms frame, or null when the clip is unreadable or not 16-bit PCM (callers fail open). */
    fun frameLevels(wav: Path): List<Double>? = try {
        measure(wav)
    } catch (failure: Exception) {
        null
    }

    private fun measure(wav: Path): List<Double>? {
        AudioSystem.getAudioInputStream(wav.toFile()).use { stream ->
            val format = stream.format
            if (format.sampleSizeInBits != 16 || format.isBigEndian || format.encoding != AudioFormat.Encoding.PCM_SIGNED) {
                return null
            }
            val frameSize = format.frameSize
            val framesPerWindow = (format.sampleRate * FRAME_MS / 1_000).toInt().coerceAtLeast(1)
            val window = ByteArray(framesPerWindow * frameSize)
            val levels = ArrayList<Double>()
            while (true) {
                val read = readFully(stream, window)
                val frames = read / frameSize
                if (frames == 0) return levels
                var sum = 0.0
                for (index in 0 until frames) {
                    val offset = index * frameSize
                    val sample = (window[offset + 1].toInt() shl 8) or (window[offset].toInt() and 0xff)
                    val normalized = sample / 32_768.0
                    sum += normalized * normalized
                }
                levels.add(sqrt(sum / frames))
            }
        }
    }

    private fun readFully(stream: AudioInputStream, buffer: ByteArray): Int {
        var total = 0
        while (total < buffer.size) {
            val count = stream.read(buffer, total, buffer.size - total)
            if (count < 0) break
            total += count
        }
        return total
    }
}

/**
 * Raises the bar to FLOOR_FACTOR times the recent median level, so steady loud sound (music from the speakers)
 * does not keep waking Whisper while a nearer, louder voice still gets through. A quiet room behaves like
 * [RovieSilenceGate]. shortcut: FLOOR_FACTOR is untuned; adjust it with real microphone and speaker recordings.
 */
internal class RovieAdaptiveSilenceGate : (Path) -> Boolean {
    private var floor = 0.0

    @Synchronized
    override fun invoke(wav: Path): Boolean {
        val levels = RovieSilenceGate.frameLevels(wav) ?: return true
        if (levels.isEmpty()) return false
        val threshold = maxOf(RovieSilenceGate.FRAME_RMS_THRESHOLD, FLOOR_FACTOR * floor)
        val median = levels.sorted()[levels.size / 2]
        floor = if (floor == 0.0) median else floor * (1 - FLOOR_SMOOTHING) + median * FLOOR_SMOOTHING
        return levels.count { it >= threshold } >= RovieSilenceGate.MIN_ACTIVE_FRAMES
    }

    private companion object {
        const val FLOOR_FACTOR = 1.8
        const val FLOOR_SMOOTHING = 0.2
    }
}

/** Prepends the last [overlapBytes] of the previous window, so speech that straddles two windows stays whole. */
internal class RovieOverlapWindow(private val overlapBytes: Int) {
    private var tail = ByteArray(0)

    fun next(fresh: ByteArray): ByteArray {
        val window = tail + fresh
        tail = window.copyOfRange((window.size - overlapBytes).coerceAtLeast(0), window.size)
        return window
    }

    fun reset() {
        tail = ByteArray(0)
    }
}

internal fun cleanWhisperTranscript(output: String): String = output
    .lineSequence()
    .map(String::trim)
    .filter { it.isNotEmpty() }
    .filterNot { it.startsWith("main:") }
    .filterNot { it.startsWith("system_info:") }
    .filterNot { it.startsWith("whisper_") }
    .map { line ->
        // Strip out Whisper hallucinations like [Music], [Applause], [BLANK_AUDIO]
        line.replace(Regex("\\[[^\\]]*\\]"), " ")
            .replace(Regex("\\([^\\)]*\\)"), " ")
            .trim()
    }
    .filter { it.isNotEmpty() }
    .joinToString(" ")
    .trim('"', '“', '”', '\'', '‘', '’')
    .trim()

internal class WhisperWakeWordDetector(
    private val recognizer: RovieSpeechRecognizer,
    private val onTranscript: (String) -> Unit = {},
) : RovieWakeWordDetector {
    override suspend fun detect(wav: Path): String? {
        val transcript = cleanWhisperTranscript(recognizer.transcribe(wav, language = ROVIE_LANGUAGE))
        onTranscript(transcript)
        return transcript.takeIf(RovieWakePhrase::isAtStart)
    }
}

internal class RovieVoiceService(
    private val executeCommand: (RovieCommand) -> String?,
    private val audioCapture: RovieAudioCapture = JavaSoundRovieAudioCapture(),
    private val voiceResponder: RovieVoiceResponder = WindowsSapiVoiceResponder(),
    private val recognizerFactory: suspend (onDownloadProgress: (Int) -> Unit) -> RovieSpeechRecognizer = { onProgress ->
        val assets = RovieWhisperRuntimeAssets()
        val executable = assets.ensureExecutable()
        val model = assets.ensureModel(onProgress)
        WhisperCliSpeechRecognizer(executable, model)
    },
    private val wakeWordDetectorFactory: (RovieSpeechRecognizer, (String) -> Unit) -> RovieWakeWordDetector =
        ::WhisperWakeWordDetector,
    private val commandDispatcher: CoroutineDispatcher = Dispatchers.Main.immediate,
    private val hasSpeech: (Path) -> Boolean = RovieAdaptiveSilenceGate(),
    private val onDuck: (Boolean) -> Unit = {},
    private val retryBaseDelayMs: Long = 1_000L,
    private val maxConsecutiveFailures: Int = 5,
) {
    private val mutableState = MutableStateFlow(RovieVoiceState())
    val state: StateFlow<RovieVoiceState> = mutableState.asStateFlow()
    private var job: Job? = null
    private var recognizer: RovieSpeechRecognizer? = null
    private val duckLock = Any()
    private var ducked = false

    @Synchronized
    fun start(scope: CoroutineScope) {
        if (job?.isActive == true) return
        val previousJob = job
        job = scope.launch {
            previousJob?.join()
            currentCoroutineContext().ensureActive()
            runAssistant()
        }
    }

    @Synchronized
    fun restart(scope: CoroutineScope) {
        stop()
        start(scope)
    }

    @Synchronized
    fun stop() {
        job?.cancel()
        audioCapture.close()
        recognizer?.stop()
        duck(false)
        mutableState.value = RovieVoiceState()
    }

    private suspend fun runAssistant() {
        try {
            setState(RovieVoicePhase.PREPARING, "Menyiapkan pengenal lokal.")
            val speechRecognizer = recognizerFactory { progress ->
                setState(
                    RovieVoicePhase.DOWNLOADING_MODEL,
                    "Mengunduh model lokal: $progress%. Unduhan sekitar 57 MiB.",
                )
            }
            recognizer = speechRecognizer
            val wakeWordDetector = wakeWordDetectorFactory(speechRecognizer) { transcript ->
                updateLastHeard(transcript)
            }

            var consecutiveFailures = 0
            while (currentCoroutineContext().isActive) {
                try {
                    listenOnce(speechRecognizer, wakeWordDetector)
                    consecutiveFailures = 0
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (failure: Exception) {
                    consecutiveFailures += 1
                    val reason = failure.message
                        ?: "Periksa akses mikrofon, mesin Whisper, dan koneksi unduhan model."
                    if (consecutiveFailures >= maxConsecutiveFailures) {
                        setState(RovieVoicePhase.ERROR, reason)
                        return
                    }
                    setState(
                        RovieVoicePhase.ERROR,
                        "$reason Mencoba lagi ($consecutiveFailures/$maxConsecutiveFailures).",
                    )
                    delay(backoffDelayMs(consecutiveFailures))
                }
            }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            setState(
                RovieVoicePhase.ERROR,
                failure.message ?: "Periksa akses mikrofon, mesin Whisper, dan koneksi unduhan model.",
            )
        } finally {
            duck(false)
            audioCapture.close()
            recognizer?.stop()
            recognizer = null
        }
    }

    private suspend fun listenOnce(
        speechRecognizer: RovieSpeechRecognizer,
        wakeWordDetector: RovieWakeWordDetector,
    ) {
        setState(
            RovieVoicePhase.LISTENING,
            "Mendengarkan “Hey Rovie” secara lokal.",
            microphoneActive = true,
        )
        val wakeClip = captureWakeWindow()
        val wakeTranscript = try {
            if (!withContext(Dispatchers.IO) { hasSpeech(wakeClip) }) {
                null
            } else {
                setState(RovieVoicePhase.CHECKING_WAKE, "Memeriksa sampel audio secara lokal.", microphoneActive = true)
                wakeWordDetector.detect(wakeClip)
            }
        } finally {
            Files.deleteIfExists(wakeClip)
        }
        if (wakeTranscript == null) {
            setState(
                RovieVoicePhase.LISTENING,
                "Wake phrase belum terdeteksi. Ucapkan “Hey Rovie” lebih dekat ke mikrofon.",
                microphoneActive = true,
            )
            return
        }
        // The microphone stays open only while listening for the wake phrase or recording a command.
        audioCapture.close()

        setState(RovieVoicePhase.PROCESSING_COMMAND, "Wake phrase terdeteksi; mengenali perintah.")
        var command = RovieCommandParser.parse(cleanWhisperTranscript(wakeTranscript))
        if (command == RovieCommand.UNKNOWN) {
            voiceResponder.speak("Yes?")
            command = awaitSpokenCommand(speechRecognizer)
        }
        if (command == RovieCommand.UNKNOWN) {
            setState(
                RovieVoicePhase.LISTENING,
                "Perintah tidak dikenali. Ucapkan “Hey Rovie” untuk mencoba lagi.",
                microphoneActive = true,
            )
            return
        }

        val response = withContext(commandDispatcher) {
            executeCommand(command)
        }
        if (response == null) {
            setState(
                RovieVoicePhase.LISTENING,
                "Perintah tidak dapat dijalankan.",
                microphoneActive = true,
            )
            return
        }
        speakResponse(response)
    }

    private suspend fun awaitSpokenCommand(speechRecognizer: RovieSpeechRecognizer): RovieCommand {
        duck(true)
        try {
            setState(
                RovieVoicePhase.AWAITING_COMMAND,
                "Hey Rovie terdeteksi. Ucapkan perintah.",
                microphoneActive = true,
            )
            val commandClip = captureAudio(COMMAND_SAMPLE_MS)
            return try {
                if (!withContext(Dispatchers.IO) { hasSpeech(commandClip) }) {
                    RovieCommand.UNKNOWN
                } else {
                    setState(RovieVoicePhase.PROCESSING_COMMAND, "Mengenali perintah secara lokal.")
                    val transcript = cleanWhisperTranscript(
                        speechRecognizer.transcribe(commandClip, language = ROVIE_LANGUAGE),
                    )
                    updateLastHeard(transcript)
                    RovieCommandParser.parse(transcript)
                }
            } finally {
                Files.deleteIfExists(commandClip)
            }
        } finally {
            duck(false)
        }
    }

    private suspend fun speakResponse(response: String) {
        setState(RovieVoicePhase.SPEAKING, response)
        duck(true)
        try {
            voiceResponder.speak(response)
            setState(
                RovieVoicePhase.LISTENING,
                "Perintah dijalankan. Ucapkan “Hey Rovie” lagi.",
                microphoneActive = true,
            )
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            setState(
                RovieVoicePhase.ERROR,
                "Perintah dijalankan; balasan suara gagal: ${failure.message ?: "kesalahan SAPI"}",
            )
            delay(2_500)
        } finally {
            duck(false)
        }
    }

    private fun backoffDelayMs(failures: Int): Long =
        retryBaseDelayMs * (1L shl (failures - 1).coerceIn(0, 3))

    private fun duck(on: Boolean) {
        synchronized(duckLock) {
            if (ducked == on) return
            ducked = on
        }
        onDuck(on)
    }

    private suspend fun captureWakeWindow(): Path {
        audioCapture.open()
        return try {
            audioCapture.recordWindow(WAKE_SAMPLE_MS)
        } catch (failure: Exception) {
            audioCapture.close()
            throw failure
        }
    }

    private suspend fun captureAudio(durationMs: Long): Path {
        audioCapture.open()
        return try {
            audioCapture.record(durationMs)
        } finally {
            audioCapture.close()
        }
    }

    private fun updateLastHeard(transcript: String) {
        mutableState.value = mutableState.value.copy(lastHeard = transcript.ifBlank { "(kosong)" })
    }

    private fun setState(
        phase: RovieVoicePhase,
        message: String,
        microphoneActive: Boolean = false,
    ) {
        mutableState.value = mutableState.value.copy(
            phase = phase,
            message = message,
            microphoneActive = microphoneActive,
        )
    }

    private companion object {
        const val WAKE_SAMPLE_MS = 2_800L
        const val COMMAND_SAMPLE_MS = 5_000L
    }
}

private class JavaSoundRovieAudioCapture : RovieAudioCapture {
    @Volatile
    private var line: TargetDataLine? = null
    @Volatile
    private var audioFormat: AudioFormat? = null
    @Volatile
    private var overlapWindow: RovieOverlapWindow? = null

    override suspend fun open() = withContext(Dispatchers.IO) {
        if (line?.isOpen == true) return@withContext

        var lastFailure: Exception? = null
        for (sampleRate in listOf(16_000f, 44_100f)) {
            var candidate: TargetDataLine? = null
            try {
                val format = AudioFormat(sampleRate, 16, 1, true, false)
                val info = DataLine.Info(TargetDataLine::class.java, format)
                candidate = AudioSystem.getLine(info) as TargetDataLine
                candidate.open(format, (sampleRate * format.frameSize * BUFFER_SECONDS).toInt())
                candidate.start()
                audioFormat = format
                line = candidate
                return@withContext
            } catch (failure: Exception) {
                candidate?.close()
                lastFailure = failure
            }
        }
        throw IOException(
            "Mikrofon tidak tersedia atau izinnya ditolak. Periksa perangkat dan izin mikrofon Windows.",
            lastFailure,
        )
    }

    override suspend fun record(durationMs: Long): Path = withContext(Dispatchers.IO) {
        val activeLine = line ?: throw IOException("Mikrofon belum dibuka.")
        val format = audioFormat ?: throw IOException("Format mikrofon tidak tersedia.")
        try {
            val frameSize = format.frameSize
            val frameCount = (format.sampleRate * durationMs / 1_000).toInt()
            val requiredBytes = frameCount * frameSize
            val audioBytes = ByteArrayOutputStream(requiredBytes)
            val buffer = ByteArray(4_096)

            while (audioBytes.size() < requiredBytes) {
                currentCoroutineContext().ensureActive()
                val bytesToRead = minOf(buffer.size, requiredBytes - audioBytes.size())
                val count = activeLine.read(buffer, 0, bytesToRead)
                if (count < 0) throw IOException("Mikrofon berhenti saat merekam.")
                if (count > 0) audioBytes.write(buffer, 0, count)
            }

            writeWav(format, audioBytes.toByteArray())
        } finally {
            close()
        }
    }

    override suspend fun recordWindow(durationMs: Long): Path = withContext(Dispatchers.IO) {
        val activeLine = line ?: throw IOException("Mikrofon belum dibuka.")
        val format = audioFormat ?: throw IOException("Format mikrofon tidak tersedia.")
        val frameSize = format.frameSize
        fun bytesFor(ms: Long) = (format.sampleRate * ms / 1_000).toInt() * frameSize
        val overlap = overlapWindow ?: RovieOverlapWindow(bytesFor(OVERLAP_MS)).also { overlapWindow = it }
        val minimumBytes = bytesFor(durationMs - OVERLAP_MS)
        val maximumBytes = bytesFor(durationMs * 2)
        val fresh = ByteArrayOutputStream(minimumBytes)
        val buffer = ByteArray(4_096)
        // Audio captured while the previous window was being recognized is still buffered: take it all
        // (up to maximumBytes), so nothing falls in a gap.
        while (true) {
            currentCoroutineContext().ensureActive()
            val missing = minimumBytes - fresh.size()
            val wanted = if (missing > 0) missing else activeLine.available() / frameSize * frameSize
            val length = minOf(buffer.size, wanted, maximumBytes - fresh.size())
            if (length <= 0) break
            val count = activeLine.read(buffer, 0, length)
            if (count < 0) throw IOException("Mikrofon berhenti saat merekam.")
            if (count > 0) fresh.write(buffer, 0, count)
        }
        writeWav(format, overlap.next(fresh.toByteArray()))
    }

    private fun writeWav(format: AudioFormat, bytes: ByteArray): Path {
        val wav = Files.createTempFile("rosavie-rovie-", ".wav")
        try {
            AudioInputStream(ByteArrayInputStream(bytes), format, (bytes.size / format.frameSize).toLong()).use { input ->
                AudioSystem.write(input, AudioFileFormat.Type.WAVE, wav.toFile())
            }
            return wav
        } catch (failure: Exception) {
            Files.deleteIfExists(wav)
            throw failure
        }
    }

    override fun close() {
        val activeLine = line
        line = null
        audioFormat = null
        overlapWindow = null
        if (activeLine?.isOpen == true) {
            activeLine.stop()
            activeLine.close()
        }
    }

    private companion object {
        const val OVERLAP_MS = 1_000L
        const val BUFFER_SECONDS = 4
    }
}

private class RovieWhisperRuntimeAssets(
    private val root: Path = rovieVoiceDirectory(),
) {
    suspend fun ensureExecutable(): Path = withContext(Dispatchers.IO) {
        Files.createDirectories(root)
        val executable = root.resolve(WHISPER_EXECUTABLE_NAME)
        if (Files.isRegularFile(executable) && sha256(executable) == WHISPER_EXECUTABLE_SHA256) {
            return@withContext executable
        }

        val temporary = Files.createTempFile(root, "whisper-cli-", ".tmp")
        try {
            val input = javaClass.getResourceAsStream("/rovie/$WHISPER_EXECUTABLE_NAME")
                ?: throw IOException("Mesin Whisper tidak ada di paket aplikasi.")
            input.use { Files.copy(it, temporary, StandardCopyOption.REPLACE_EXISTING) }
            if (sha256(temporary) != WHISPER_EXECUTABLE_SHA256) {
                throw IOException("Validasi mesin Whisper gagal.")
            }
            moveReplacing(temporary, executable)
            executable
        } finally {
            Files.deleteIfExists(temporary)
        }
    }

    suspend fun ensureModel(onProgress: (Int) -> Unit): Path = withContext(Dispatchers.IO) {
        Files.createDirectories(root)
        val model = root.resolve(MODEL_NAME)
        if (Files.isRegularFile(model) && sha256(model) == MODEL_SHA256) return@withContext model

        downloadModel(model, onProgress)
        model
    }

    private suspend fun downloadModel(destination: Path, onProgress: (Int) -> Unit) {
        val temporary = Files.createTempFile(root, "whisper-model-", ".download")
        val connection = URI.create(MODEL_URL).toURL().openConnection() as HttpURLConnection
        try {
            connection.connectTimeout = 15_000
            connection.readTimeout = 15_000
            connection.instanceFollowRedirects = true
            if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                throw IOException("Unduhan model gagal: HTTP ${connection.responseCode}.")
            }
            if (connection.url.protocol != "https") {
                throw IOException("Unduhan model tidak menggunakan HTTPS.")
            }

            val digest = MessageDigest.getInstance("SHA-256")
            var totalBytes = 0L
            var lastReportedProgress = -1
            connection.inputStream.buffered().use { input ->
                Files.newOutputStream(temporary).buffered().use { output ->
                    val buffer = ByteArray(64 * 1_024)
                    while (true) {
                        currentCoroutineContext().ensureActive()
                        val count = input.read(buffer)
                        if (count < 0) break
                        totalBytes += count
                        if (totalBytes > MODEL_BYTES) {
                            throw IOException("Ukuran model unduhan tidak sesuai.")
                        }
                        digest.update(buffer, 0, count)
                        output.write(buffer, 0, count)
                        val progress = ((totalBytes * 100) / MODEL_BYTES).toInt()
                        if (progress != lastReportedProgress) {
                            onProgress(progress)
                            lastReportedProgress = progress
                        }
                    }
                }
            }
            val actualHash = digest.digest().toHexString()
            if (totalBytes != MODEL_BYTES || actualHash != MODEL_SHA256) {
                throw IOException("Validasi ukuran atau hash SHA-256 model gagal.")
            }
            moveReplacing(temporary, destination)
            onProgress(100)
        } finally {
            connection.disconnect()
            Files.deleteIfExists(temporary)
        }
    }

    private fun sha256(path: Path): String {
        val digest = MessageDigest.getInstance("SHA-256")
        Files.newInputStream(path).use { input ->
            val buffer = ByteArray(64 * 1_024)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().toHexString()
    }

    private fun ByteArray.toHexString(): String =
        joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }

    private fun moveReplacing(source: Path, destination: Path) {
        try {
            Files.move(
                source,
                destination,
                StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE,
            )
        } catch (_: AtomicMoveNotSupportedException) {
            Files.move(source, destination, StandardCopyOption.REPLACE_EXISTING)
        }
    }

    private companion object {
        const val WHISPER_EXECUTABLE_NAME = "whisper-cli-x86_64-pc-windows-msvc.exe"
        const val WHISPER_EXECUTABLE_SHA256 = "a3a3e872029f97448dbdaa133a76a250a9976c04fb0f3d721dbafb57b5b5c348"
        const val MODEL_NAME = "ggml-base-q5_1.bin"
        const val MODEL_BYTES = 59_707_625L
        const val MODEL_SHA256 = "422f1ae452ade6f30a004d7e5c6a43195e4433bc370bf23fac9cc591f01a8898"
        const val MODEL_URL =
            "https://huggingface.co/ggerganov/whisper.cpp/resolve/main/ggml-base-q5_1.bin"
    }
}

private class WhisperCliSpeechRecognizer(
    private val executable: Path,
    private val model: Path,
) : RovieSpeechRecognizer {
    private val activeProcess = AtomicReference<Process?>()

    override suspend fun transcribe(wav: Path, language: String): String = withContext(Dispatchers.IO) {
        val output = Files.createTempFile("rosavie-whisper-", ".txt")
        val process = try {
            ProcessBuilder(
                executable.toString(),
                "--model", model.toString(),
                "--file", wav.toString(),
                "--language", language,
                "--threads", "2",
                "--beam-size", "1",
                "--best-of", "1",
                "--no-prints",
                "--no-timestamps",
                "--no-gpu",
            )
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .redirectOutput(output.toFile())
                .start()
        } catch (failure: Exception) {
            Files.deleteIfExists(output)
            throw IOException("Whisper tidak dapat dijalankan: ${failure.message}", failure)
        }

        activeProcess.set(process)
        try {
            if (!process.waitFor(45, TimeUnit.SECONDS)) {
                process.destroyForcibly()
                throw IOException("Pengenalan suara melewati batas 45 detik.")
            }
            if (process.exitValue() != 0) {
                throw IOException("Whisper gagal mengenali audio (kode ${process.exitValue()}).")
            }
            Files.readString(output, StandardCharsets.UTF_8).trim()
        } finally {
            activeProcess.compareAndSet(process, null)
            if (process.isAlive) process.destroyForcibly()
            Files.deleteIfExists(output)
        }
    }

    override fun stop() {
        activeProcess.getAndSet(null)?.destroyForcibly()
    }
}

private class WindowsSapiVoiceResponder : RovieVoiceResponder {
    override suspend fun speak(text: String) = withContext(Dispatchers.IO) {
        val textBase64 = Base64.getEncoder().encodeToString(text.toByteArray(StandardCharsets.UTF_8))
        val script = """
            ${'$'}ErrorActionPreference = 'Stop'
            Add-Type -AssemblyName System.Speech
            ${'$'}synth = New-Object System.Speech.Synthesis.SpeechSynthesizer
            ${'$'}voices = ${'$'}synth.GetInstalledVoices() | Where-Object { ${'$'}_.Enabled -and ${'$'}_.VoiceInfo.Gender -eq [System.Speech.Synthesis.VoiceGender]::Female }
            ${'$'}voice = ${'$'}voices | Where-Object { ${'$'}_.VoiceInfo.Culture.Name -eq 'en-US' } | Select-Object -First 1
            if (${'$'}null -eq ${'$'}voice) { ${'$'}voice = ${'$'}voices | Where-Object { ${'$'}_.VoiceInfo.Culture.Name -like 'en*' } | Select-Object -First 1 }
            if (${'$'}null -eq ${'$'}voice) { throw 'No English female Windows voice is installed.' }
            ${'$'}synth.SelectVoice(${'$'}voice.VoiceInfo.Name)
            ${'$'}synth.Rate = -1
            ${'$'}synth.Volume = 82
            ${'$'}message = [Text.Encoding]::UTF8.GetString([Convert]::FromBase64String('$textBase64'))
            ${'$'}synth.Speak(${'$'}message)
        """.trimIndent()
        val encodedScript = Base64.getEncoder().encodeToString(
            script.toByteArray(StandardCharsets.UTF_16LE),
        )
        val process = try {
            ProcessBuilder(
                "powershell.exe",
                "-NoProfile",
                "-NonInteractive",
                "-EncodedCommand",
                encodedScript,
            )
                .redirectErrorStream(true)
                .start()
        } catch (failure: Exception) {
            throw IOException("Windows SAPI tidak dapat dijalankan: ${failure.message}", failure)
        }

        if (!process.waitFor(30, TimeUnit.SECONDS)) {
            process.destroyForcibly()
            throw IOException("Balasan suara Windows SAPI melewati batas 30 detik.")
        }
        val output = process.inputStream.bufferedReader(StandardCharsets.UTF_8).use { it.readText().trim() }
        if (process.exitValue() != 0) {
            throw IOException(output.ifBlank { "Windows SAPI gagal mengucapkan balasan." })
        }
    }
}

private fun rovieVoiceDirectory(): Path {
    val localAppData = System.getenv("LOCALAPPDATA")
        ?.takeIf(String::isNotBlank)
        ?.let { Path.of(it) }
        ?: Path.of(System.getProperty("user.home"), "AppData", "Local")
    return localAppData.resolve("Rosavie").resolve("voice")
}
