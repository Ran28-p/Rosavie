package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import java.nio.file.Files
import java.nio.file.Path

class RovieCommandTest {
    @Test
    fun parsesExactWakePhraseAndPlaybackCommands() {
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("Hey Rovie, play"))
        assertEquals(RovieCommand.PAUSE, RovieCommandParser.parse("jeda"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("Hey Rovie, lagu berikutnya"))
        assertEquals(RovieCommand.PREVIOUS, RovieCommandParser.parse("sebelumnya"))
        assertEquals(RovieCommand.OPEN_NOW_PLAYING, RovieCommandParser.parse("buka yang sedang diputar"))
        assertEquals(RovieCommand.NEXT, RovieCommandParser.parse("Hey Rovie, tolong skip!"))
        assertEquals(RovieCommand.PLAY, RovieCommandParser.parse("putarkan musik"))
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
            private var wakeChecks = 0

            override suspend fun transcribe(wav: Path, language: String): String =
                if (language == "en" && wakeChecks++ == 0) {
                    firstNoWakeCheck.complete(Unit)
                    "play"
                } else if (language == "en") {
                    "Hey Rovie"
                } else {
                    "Hey Rovie, play"
                }

            override fun stop() = Unit
        }
        val service = RovieVoiceService(
            executeCommand = { command ->
                executedCommand.complete(command)
                "Baik."
            },
            audioCapture = audioCapture,
            voiceResponder = RovieVoiceResponder { },
            recognizerFactory = { recognizer },
            commandDispatcher = Dispatchers.Unconfined,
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
    fun rejectsUnknownOrEmptyInput() {
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse(""))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("nyalakan lampu"))
        assertEquals(RovieCommand.UNKNOWN, RovieCommandParser.parse("Hai Rovie, jeda"))
    }
}
