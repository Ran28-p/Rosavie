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
)

internal interface RovieAudioCapture {
    suspend fun open()
    suspend fun record(durationMs: Long): Path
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
    private val prefix = Regex("^\\s*hey\\s+rovie(?=$|[\\s,.:;!?-])", RegexOption.IGNORE_CASE)

    fun isAtStart(transcript: String): Boolean = prefix.containsMatchIn(transcript)

    fun removePrefix(transcript: String): String? {
        val match = prefix.find(transcript) ?: return null
        return transcript.substring(match.range.last + 1).trim().trimStart(',', ':', ';', '!', '?', '-', '.').trim()
    }
}

internal class WhisperWakeWordDetector(
    private val recognizer: RovieSpeechRecognizer,
) : RovieWakeWordDetector {
    override suspend fun detect(wav: Path): String? {
        val transcript = recognizer.transcribe(wav, language = "en")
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
    private val wakeWordDetectorFactory: (RovieSpeechRecognizer) -> RovieWakeWordDetector =
        ::WhisperWakeWordDetector,
    private val commandDispatcher: CoroutineDispatcher = Dispatchers.Main.immediate,
) {
    private val mutableState = MutableStateFlow(RovieVoiceState())
    val state: StateFlow<RovieVoiceState> = mutableState.asStateFlow()
    private var job: Job? = null
    private var recognizer: RovieSpeechRecognizer? = null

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
            val wakeWordDetector = wakeWordDetectorFactory(speechRecognizer)

            while (currentCoroutineContext().isActive) {
                setState(
                    RovieVoicePhase.LISTENING,
                    "Mendengarkan “Hey Rovie” secara lokal.",
                    microphoneActive = true,
                )
                val wakeClip = captureAudio(WAKE_SAMPLE_MS)
                setState(RovieVoicePhase.CHECKING_WAKE, "Memeriksa sampel audio secara lokal.")
                val commandTranscript = try {
                    if (wakeWordDetector.detect(wakeClip) == null) {
                        null
                    } else {
                        setState(RovieVoicePhase.PROCESSING_COMMAND, "Wake phrase terdeteksi; mengenali perintah.")
                        speechRecognizer.transcribe(wakeClip, language = "auto")
                    }
                } finally {
                    Files.deleteIfExists(wakeClip)
                }

                if (commandTranscript == null) {
                    continue
                }

                var command = RovieCommandParser.parse(commandTranscript)
                if (command == RovieCommand.UNKNOWN) {
                    setState(
                        RovieVoicePhase.AWAITING_COMMAND,
                        "Hey Rovie terdeteksi. Ucapkan perintah.",
                        microphoneActive = true,
                    )
                    val commandClip = captureAudio(COMMAND_SAMPLE_MS)
                    val commandTranscript = try {
                        setState(RovieVoicePhase.PROCESSING_COMMAND, "Mengenali perintah secara lokal.")
                        speechRecognizer.transcribe(commandClip, language = "auto")
                    } finally {
                        Files.deleteIfExists(commandClip)
                    }
                    command = RovieCommandParser.parse(commandTranscript)
                }

                if (command == RovieCommand.UNKNOWN) {
                    setState(
                        RovieVoicePhase.LISTENING,
                        "Perintah tidak dikenali. Ucapkan “Hey Rovie” untuk mencoba lagi.",
                        microphoneActive = true,
                    )
                    continue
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
                    continue
                }

                setState(RovieVoicePhase.SPEAKING, response)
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
            audioCapture.close()
            recognizer?.stop()
            recognizer = null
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

    private fun setState(
        phase: RovieVoicePhase,
        message: String,
        microphoneActive: Boolean = false,
    ) {
        mutableState.value = RovieVoiceState(phase, message, microphoneActive)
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

    override suspend fun open() = withContext(Dispatchers.IO) {
        if (line?.isOpen == true) return@withContext

        var lastFailure: Exception? = null
        for (sampleRate in listOf(16_000f, 44_100f)) {
            var candidate: TargetDataLine? = null
            try {
                val format = AudioFormat(sampleRate, 16, 1, true, false)
                val info = DataLine.Info(TargetDataLine::class.java, format)
                candidate = AudioSystem.getLine(info) as TargetDataLine
                candidate.open(format)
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

            val wav = Files.createTempFile("rosavie-rovie-", ".wav")
            try {
                val bytes = audioBytes.toByteArray()
                AudioInputStream(
                    ByteArrayInputStream(bytes),
                    format,
                    (bytes.size / frameSize).toLong(),
                ).use { input ->
                    AudioSystem.write(input, AudioFileFormat.Type.WAVE, wav.toFile())
                }
                wav
            } catch (failure: Exception) {
                Files.deleteIfExists(wav)
                throw failure
            }
        } finally {
            close()
        }
    }

    override fun close() {
        val activeLine = line
        line = null
        audioFormat = null
        if (activeLine?.isOpen == true) {
            activeLine.stop()
            activeLine.close()
        }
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
            ${'$'}voices = ${'$'}synth.GetInstalledVoices() | Where-Object { ${'$'}_.VoiceInfo.Gender -eq [System.Speech.Synthesis.VoiceGender]::Female }
            ${'$'}voice = ${'$'}voices | Where-Object { ${'$'}_.VoiceInfo.Culture.Name -like 'id*' } | Select-Object -First 1
            if (${'$'}null -eq ${'$'}voice) { ${'$'}voice = ${'$'}voices | Select-Object -First 1 }
            if (${'$'}null -eq ${'$'}voice) { throw 'Tidak ada suara perempuan Windows yang terpasang.' }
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
