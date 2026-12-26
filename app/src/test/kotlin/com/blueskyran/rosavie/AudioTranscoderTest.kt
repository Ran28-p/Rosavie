package com.blueskyran.rosavie

import kotlinx.coroutines.runBlocking
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.nio.file.Files
import java.nio.file.Path
import kotlin.math.sin
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AudioTranscoderTest {

    @Test
    fun `ffmpeg duration banner parses to milliseconds`() {
        assertEquals(185_230L, parseFfmpegDurationMs("  Duration: 00:03:05.23, start: 0.000000, bitrate: 128 kb/s"))
        assertEquals(3_661_500L, parseFfmpegDurationMs("Duration: 01:01:01.5"))
        assertNull(parseFfmpegDurationMs("frame=12 fps=0.0"))
    }


    private fun createDummyWav(path: Path, durationSec: Int = 1) {
        val sampleRate = 44100
        val numSamples = sampleRate * durationSec
        val dataSize = numSamples * 2
        val byteOut = ByteArrayOutputStream()
        DataOutputStream(byteOut).use { out ->
            out.writeBytes("RIFF")
            out.writeInt(Integer.reverseBytes(36 + dataSize))
            out.writeBytes("WAVE")
            out.writeBytes("fmt ")
            out.writeInt(Integer.reverseBytes(16))
            out.writeShort(java.lang.Short.reverseBytes(1).toInt())
            out.writeShort(java.lang.Short.reverseBytes(1).toInt())
            out.writeInt(Integer.reverseBytes(sampleRate))
            out.writeInt(Integer.reverseBytes(sampleRate * 2))
            out.writeShort(java.lang.Short.reverseBytes(2).toInt())
            out.writeShort(java.lang.Short.reverseBytes(16).toInt())
            out.writeBytes("data")
            out.writeInt(Integer.reverseBytes(dataSize))
            for (i in 0 until numSamples) {
                val sample = (sin(2.0 * Math.PI * 440.0 * i / sampleRate) * 32767).toInt().toShort()
                out.writeShort(java.lang.Short.reverseBytes(sample).toInt())
            }
        }
        Files.write(path, byteOut.toByteArray())
    }

    @Test
    fun transcodesWavToMp3AndFlac16AndFlac24() = runBlocking {
        val tempDir = Files.createTempDirectory("rosavie-transcode-test")
        val inputWav = tempDir.resolve("test.wav")
        createDummyWav(inputWav, durationSec = 1)
        val transcoder = FfmpegAudioTranscoder()
        val track = MusicTrack("v1", "Test Title", "Test Artist", 1, null)

        try {
            val mp3Out = tempDir.resolve("out.mp3")
            transcoder.transcode(inputWav, mp3Out, AudioExportFormat.MP3_320K, track)
            assertTrue(Files.isRegularFile(mp3Out))
            assertTrue(Files.size(mp3Out) > 1000L)

            val flac16Out = tempDir.resolve("out16.flac")
            transcoder.transcode(inputWav, flac16Out, AudioExportFormat.FLAC_16BIT, track)
            assertTrue(Files.isRegularFile(flac16Out))
            assertTrue(Files.size(flac16Out) > 1000L)

            val flac24Out = tempDir.resolve("out24.flac")
            transcoder.transcode(inputWav, flac24Out, AudioExportFormat.FLAC_24BIT, track)
            assertTrue(Files.isRegularFile(flac24Out))
            assertTrue(Files.size(flac24Out) > 1000L)

            // Verify no leftover .part files
            val leftovers = Files.list(tempDir).use { stream ->
                stream.filter { it.fileName.toString().endsWith(".part") }.toList()
            }
            assertTrue(leftovers.isEmpty())
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }
}
