package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import java.io.ByteArrayInputStream
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import javax.sound.sampled.AudioFileFormat
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioInputStream
import javax.sound.sampled.AudioSystem
import kotlin.math.PI
import kotlin.math.sin

class RovieCommandTest {
    private class ScriptedCapture(
        private val failFirst: Int = 0,
        private val maxClips: Int = Int.MAX_VALUE,
    ) : RovieAudioCapture {
        @Volatile
        var records = 0

        override suspend fun open() = Unit

        override suspend fun record(durationMs: Long): Path {
            val index = records++
            if (index < failFirst) throw IOException("mic unavailable")
            if (index - failFirst >= maxClips) awaitCancellation()
            return Files.createTempFile("rovie-command-test-", ".wav")
        }

        override fun close() = Unit
    }

    private class WindowCapture(private val maxWindows: Int = 3) : RovieAudioCapture {
        @Volatile
        var windows = 0
        @Volatile
        var closes = 0

        override suspend fun open() = Unit

        override suspend fun record(durationMs: Long): Path = throw IOException("forward recording not expected")

        override suspend fun recordWindow(durationMs: Long): Path {
            if (windows++ >= maxWindows) awaitCancellation()
            return Files.createTempFile("rovie-command-test-", ".wav")
        }

        override fun close() {
            closes++
        }
    }

    private class ScriptedRecognizer(private vararg val transcripts: String) : RovieSpeechRecognizer {
        @Volatile
        var calls = 0

        override suspend fun transcribe(wav: Path, language: String): String {
            assertEquals(ROVIE_LANGUAGE, language)
            val index = calls++
            return transcripts.getOrElse(index) { "" }
        }

        override fun stop() = Unit
    }

    @Test
    fun parsesEnglishWakePhraseAndPlaybackCommands() {
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("Hey Rovie, play"))
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("Hey, Rovie. Resume."))
        assertEquals(RovieCommand.PAUSE, RovieCommandParser.parse("pause"))
        assertEquals(RovieCommand.PAUSE, RovieCommandParser.parse("Hey Rovie, stop the music"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("Hey Rovie, next song"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("Hey Rovie, please skip!"))
        assertEquals(RovieCommand.PREVIOUS, RovieCommandParser.parse("previous"))
        assertEquals(RovieCommand.OPEN_NOW_PLAYING, RovieCommandParser.parse("open now playing"))
        assertEquals(RovieCommand.OPEN_NOW_PLAYING, RovieCommandParser.parse("now playing"))
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("play music"))
    }

    @Test
    fun directionWinsOverPlay() {
        assertEquals(RovieCommand.PREVIOUS, RovieCommandParser.parse("play the previous song"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("play next"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("skip to next"))
        assertEquals(RovieCommand.PREVIOUS, RovieCommandParser.parse("go back"))
        assertEquals(RovieCommand.PREVIOUS, RovieCommandParser.parse("Hey Rovie, resume previous"))
    }

    @Test
    fun negationAndLyricsAreRejected() {
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("don't stop"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("Hey Rovie, do not skip"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("Hey Rovie, don\u2019t pause"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("baby come back to me"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("I want to play all night long"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("lyrics now playing"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("currently now playing"))
    }

    @Test
    fun rejectsUnknownEmptyAndNonEnglishInput() {
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse(""))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("turn on the lights"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("Hai Rovie, pause"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("jeda"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("lagu berikutnya"))
    }

    @Test
    fun playWithTextIsASearchQuery() {
        assertEquals(RovieCommand.PlayQuery("blinding lights"), RovieCommandParser.parse("Hey Rovie, play Blinding Lights"))
        assertEquals(RovieCommand.PlayQuery("take me to church"), RovieCommandParser.parse("play Take Me To Church"))
        assertEquals(RovieCommand.PlayQuery("dewa 19"), RovieCommandParser.parse("play something by Dewa 19"))
        assertEquals(RovieCommand.PlayQuery("dont stop believin"), RovieCommandParser.parse("play Don't Stop Believin'"))
        assertEquals(RovieCommand.PlayQuery("the weekend"), RovieCommandParser.parse("Hey Rovie, please play the Weekend"))
    }

    @Test
    fun plainPlayAndDirectionsAreNotQueries() {
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("Hey Rovie, play"))
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("play some music"))
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("play the song"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("play next song"))
        assertEquals(RovieCommand.PREVIOUS, RovieCommandParser.parse("play the previous song"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("don't play Blinding Lights"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("play one two three four five six seven eight nine"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("I want to play Blinding Lights"))
    }

    @Test
    fun parsesAbsoluteVolume() {
        assertEquals(RovieCommand.SetVolume(50), RovieCommandParser.parse("volume 50"))
        assertEquals(RovieCommand.SetVolume(30), RovieCommandParser.parse("Hey Rovie, set volume to 30 percent"))
        assertEquals(RovieCommand.SetVolume(30), RovieCommandParser.parse("set the volume to 30%"))
        assertEquals(RovieCommand.SetVolume(100), RovieCommandParser.parse("volume max"))
        assertEquals(RovieCommand.SetVolume(0), RovieCommandParser.parse("volume 0"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("volume 150"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("volume up"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("don't set volume 50"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("turn the volume 50 up and down again"))
    }

    @Test
    fun whisperTranscriptRemovesCliDiagnostics() {
        val output = """
            main: processing audio
            whisper_print_timings: total time = 123 ms
            Hey Rovie, play
        """.trimIndent()
        assertEquals("Hey Rovie, play", cleanWhisperTranscript(output))
    }

    @Test
    fun wakeDetectorRequiresPhraseAtStartAndRejectsAlias() = runBlocking {
        val recognizer = object : RovieSpeechRecognizer {
            var transcript = ""
            override suspend fun transcribe(wav: Path, language: String): String = transcript
            override fun stop() = Unit
        }
        val detector = WhisperWakeWordDetector(recognizer)

        recognizer.transcript = "Hey Rovie, play"
        assertNotNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "Hey Ruby, play"
        assertNotNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "\"Hey Robbie, play\""
        assertNotNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "Hey, Robby, next"
        assertNotNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "Hey, Rovie."
        assertNotNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "main: processing audio\nwhisper_print_timings: total time = 123 ms\nHey Rovie, play"
        assertNotNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "Please say Hey Rovie"
        assertNull(detector.detect(Path.of("wake.wav")))

        recognizer.transcript = "Hai Rovie, jeda"
        assertNull(detector.detect(Path.of("wake.wav")))
        assertFalse(RovieWakePhrase.isAtStart("Please say Hey Rovie"))
    }

    @Test
    fun commandExecutorWaitsForWakePhrase() = runBlocking {
        val firstNoWakeCheck = CompletableDeferred<Unit>()
        val allowSecondSample = CompletableDeferred<Unit>()
        val executedCommand = CompletableDeferred<RovieCommand>()
        val audioCapture = object : RovieAudioCapture {
            private var sampleCount = 0

            override suspend fun open() = Unit

            override suspend fun record(durationMs: Long): Path {
                if (sampleCount >= 2) awaitCancellation()
                if (sampleCount++ == 1) allowSecondSample.await()
                return Files.createTempFile("rovie-command-test-", ".wav")
            }

            override fun close() = Unit
        }
        val recognizer = object : RovieSpeechRecognizer {
            private var calls = 0

            override suspend fun transcribe(wav: Path, language: String): String =
                if (calls++ == 0) {
                    firstNoWakeCheck.complete(Unit)
                    "play"
                } else {
                    "Hey Rovie, play"
                }

            override fun stop() = Unit
        }
        val service = RovieVoiceService(
            executeCommand = { command ->
                executedCommand.complete(command)
                "Okay."
            },
            audioCapture = audioCapture,
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { recognizer },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { true },
        )

        service.start(this)
        try {
            withTimeout(2_000) { firstNoWakeCheck.await() }
            assertFalse(executedCommand.isCompleted)
            allowSecondSample.complete(Unit)
            assertEquals(RovieCommand.PLAY, withTimeout(2_000) { executedCommand.await() })
        } finally {
            service.stop()
        }
    }

    @Test
    fun wakeWithoutCommandCapturesSecondClipAndDucksMusic() = runBlocking {
        val executedCommand = CompletableDeferred<RovieCommand>()
        val capture = ScriptedCapture(maxClips = 2)
        val recognizer = ScriptedRecognizer("Hey Rovie", "next")
        val duckEvents = java.util.Collections.synchronizedList(mutableListOf<Boolean>())
        val service = RovieVoiceService(
            executeCommand = { command ->
                executedCommand.complete(command)
                "Okay."
            },
            audioCapture = capture,
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { recognizer },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { true },
            onDuck = { duckEvents.add(it) },
        )

        service.start(this)
        try {
            assertEquals(RovieCommand.NEXT, withTimeout(2_000) { executedCommand.await() })
            withTimeout(2_000) {
                while (duckEvents.size < 4) delay(5)
            }
            assertEquals(listOf(true, false, true, false), duckEvents.toList().take(4))
            assertEquals(2, recognizer.calls)
        } finally {
            service.stop()
        }
    }

    @Test
    fun silentClipsNeverReachRecognizer() = runBlocking {
        val capture = ScriptedCapture(maxClips = 3)
        val recognizer = ScriptedRecognizer("Hey Rovie, play")
        val service = RovieVoiceService(
            executeCommand = { "Okay." },
            audioCapture = capture,
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { recognizer },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { false },
        )

        service.start(this)
        try {
            withTimeout(2_000) {
                while (capture.records < 4) delay(5)
            }
            assertEquals(0, recognizer.calls)
        } finally {
            service.stop()
        }
    }

    @Test
    fun transientFailureDoesNotKillAssistant() = runBlocking {
        val executedCommand = CompletableDeferred<RovieCommand>()
        val service = RovieVoiceService(
            executeCommand = { command ->
                executedCommand.complete(command)
                "Okay."
            },
            audioCapture = ScriptedCapture(failFirst = 2, maxClips = 1),
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { ScriptedRecognizer("Hey Rovie, pause") },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { true },
            retryBaseDelayMs = 1,
        )

        service.start(this)
        try {
            assertEquals(RovieCommand.PAUSE, withTimeout(2_000) { executedCommand.await() })
        } finally {
            service.stop()
        }
    }

    @Test
    fun repeatedFailuresStopAssistantWithError() = runBlocking {
        val service = RovieVoiceService(
            executeCommand = { "Okay." },
            audioCapture = ScriptedCapture(failFirst = 100),
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { ScriptedRecognizer() },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { true },
            retryBaseDelayMs = 1,
            maxConsecutiveFailures = 2,
        )

        service.start(this)
        try {
            val finalState = withTimeout(2_000) {
                service.state.first { it.phase == RovieVoicePhase.ERROR && !it.message.contains("Mencoba lagi") }
            }
            assertTrue(finalState.message.contains("mic unavailable"))
        } finally {
            service.stop()
        }
    }

    @Test
    fun wakeListeningKeepsMicrophoneOpenBetweenWindows() = runBlocking {
        val capture = WindowCapture()
        val service = RovieVoiceService(
            executeCommand = { "Okay." },
            audioCapture = capture,
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { ScriptedRecognizer() },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { false },
        )

        service.start(this)
        try {
            withTimeout(2_000) {
                while (capture.windows < 4) delay(5)
            }
            assertEquals(0, capture.closes)
        } finally {
            service.stop()
        }
    }

    @Test
    fun microphoneClosesOnceWakePhraseIsHeard() = runBlocking {
        val capture = WindowCapture()
        val closesAtCommand = CompletableDeferred<Int>()
        val service = RovieVoiceService(
            executeCommand = {
                closesAtCommand.complete(capture.closes)
                "Okay."
            },
            audioCapture = capture,
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { ScriptedRecognizer("Hey Rovie, play") },
            commandDispatcher = Dispatchers.Unconfined,
            hasSpeech = { true },
        )

        service.start(this)
        try {
            assertEquals(1, withTimeout(2_000) { closesAtCommand.await() })
        } finally {
            service.stop()
        }
    }

    @Test
    fun overlapWindowRepeatsTailOfPreviousWindowAndResets() {
        val window = RovieOverlapWindow(overlapBytes = 4)
        assertContentEquals(byteArrayOf(1, 2, 3, 4, 5, 6), window.next(byteArrayOf(1, 2, 3, 4, 5, 6)))
        assertContentEquals(byteArrayOf(3, 4, 5, 6, 7, 8), window.next(byteArrayOf(7, 8)))
        window.reset()
        assertContentEquals(byteArrayOf(9), window.next(byteArrayOf(9)))
        assertContentEquals(byteArrayOf(9, 10), window.next(byteArrayOf(10)))
    }

    @Test
    fun adaptiveGateIgnoresSteadySoundButHearsLouderVoice() {
        val gate = RovieAdaptiveSilenceGate()
        val steady = writeWav(tone(0.1))
        val louder = writeWav(tone(0.5))
        try {
            assertTrue(gate(steady))
            assertFalse(gate(steady))
            assertTrue(gate(louder))
        } finally {
            Files.deleteIfExists(steady)
            Files.deleteIfExists(louder)
        }
    }

    @Test
    fun adaptiveGateStillRejectsSilence() {
        val gate = RovieAdaptiveSilenceGate()
        val silent = writeWav(ShortArray(16_000))
        try {
            assertFalse(gate(silent))
            assertFalse(gate(silent))
        } finally {
            Files.deleteIfExists(silent)
        }
    }

    @Test
    fun silenceGateSeparatesSilenceFromTone() {
        val silent = writeWav(ShortArray(16_000))
        val tone = writeWav(ShortArray(16_000) { (sin(2 * PI * 440 * it / 16_000) * 0.3 * 32_767).toInt().toShort() })
        try {
            assertFalse(RovieSilenceGate.hasSpeech(silent))
            assertTrue(RovieSilenceGate.hasSpeech(tone))
        } finally {
            Files.deleteIfExists(silent)
            Files.deleteIfExists(tone)
        }
    }

    private fun tone(amplitude: Double) =
        ShortArray(16_000) { (sin(2 * PI * 440 * it / 16_000) * amplitude * 32_767).toInt().toShort() }

    private fun writeWav(samples: ShortArray): Path {
        val bytes = ByteArray(samples.size * 2)
        samples.forEachIndexed { index, sample ->
            bytes[index * 2] = (sample.toInt() and 0xff).toByte()
            bytes[index * 2 + 1] = (sample.toInt() shr 8).toByte()
        }
        val format = AudioFormat(16_000f, 16, 1, true, false)
        val wav = Files.createTempFile("rovie-gate-test-", ".wav")
        AudioInputStream(ByteArrayInputStream(bytes), format, samples.size.toLong()).use { input ->
            AudioSystem.write(input, AudioFileFormat.Type.WAVE, wav.toFile())
        }
        return wav
    }
}
