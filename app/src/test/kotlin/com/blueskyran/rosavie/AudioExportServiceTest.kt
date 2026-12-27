package com.blueskyran.rosavie

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AudioExportServiceTest {

    @Test
    fun completesExportSuccessfullyWithMockDownloaderAndTranscoder() = runBlocking {
        val tempDir = Files.createTempDirectory("rosavie-export-svc-test")
        val destDir = tempDir.resolve("output")
        Files.createDirectories(destDir)

        val mockStream = ResolvedAudioStream(
            audioUrl = "https://example.com/audio.m4a",
            mimeType = "audio/mp4; codecs=\"mp4a.40.2\"",
            headers = emptyMap(),
            contentLengthBytes = 1024L,
        )

        val mockDownloader = AudioStreamDownloader { _, _, _, _, dest, onProgress ->
            Files.write(dest, ByteArray(1024))
            onProgress?.invoke(1024L, 1024L)
            dest
        }

        val mockTranscoder = AudioTranscoder { input, output, format, _ ->
            assertTrue(Files.exists(input))
            Files.writeString(output, "transcoded-${format.extension}")
            output
        }

        val service = AudioExportService(
            streamResolver = { mockStream },
            downloader = mockDownloader,
            transcoder = mockTranscoder,
            tempDirectory = tempDir.resolve("temp"),
            scope = CoroutineScope(SupervisorJob()),
        )

        try {
            val track = MusicTrack("vid1", "Track/Name?", "Artist:One", 120, null)
            val job = service.enqueueExport(track, AudioExportFormat.MP3_320K, destDir)

            // Wait up to 2s for completion
            repeat(40) {
                val current = service.jobs.value.firstOrNull { it.id == job.id }
                if (current?.status == AudioExportStatus.COMPLETED) return@repeat
                delay(50)
            }

            val finished = service.jobs.value.first { it.id == job.id }
            assertEquals(AudioExportStatus.COMPLETED, finished.status)
            assertEquals(1.0f, finished.progress)
            assertTrue(Files.exists(finished.outputPath))
            assertEquals("Artist_One - Track_Name_.mp3", finished.outputPath.fileName.toString())
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }

    @Test
    fun marksJobAsFailedWhenStreamResolverThrows() = runBlocking {
        val tempDir = Files.createTempDirectory("rosavie-export-fail-test")
        val service = AudioExportService(
            streamResolver = { throw IOException("Network unavailable") },
            tempDirectory = tempDir,
            scope = CoroutineScope(SupervisorJob()),
        )

        try {
            val track = MusicTrack("vid2", "Fail Track", "Artist", 100, null)
            val job = service.enqueueExport(track, AudioExportFormat.FLAC_16BIT, tempDir)

            repeat(40) {
                val current = service.jobs.value.firstOrNull { it.id == job.id }
                if (current?.status == AudioExportStatus.FAILED) return@repeat
                delay(50)
            }

            val failed = service.jobs.value.first { it.id == job.id }
            assertEquals(AudioExportStatus.FAILED, failed.status)
            assertEquals("Network unavailable", failed.error)
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }
}
