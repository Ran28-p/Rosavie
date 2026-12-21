package com.blueskyran.rosavie

import java.nio.file.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AudioExportModelTest {

    @Test
    fun testBuildFfmpegArgsForMp3() {
        val input = Path.of("input.m4a")
        val output = Path.of("output.mp3")
        val track = MusicTrack(
            videoId = "v1",
            title = "Song Title",
            artist = "Song Artist",
            durationSeconds = 180,
            thumbnailUrl = null,
        )

        val args = AudioExportFormat.MP3_320K.buildFfmpegArgs(input, output, track)
        assertEquals("-c:a", args[6])
        assertEquals("libmp3lame", args[7])
        assertEquals("-b:a", args[8])
        assertEquals("320k", args[9])
        assertTrue(args.contains("title=Song Title"))
        assertTrue(args.contains("artist=Song Artist"))
        assertEquals(output.toAbsolutePath().toString(), args.last())
    }

    @Test
    fun testBuildFfmpegArgsForFlac16() {
        val input = Path.of("input.m4a")
        val output = Path.of("output.flac")

        val args = AudioExportFormat.FLAC_16BIT.buildFfmpegArgs(input, output)
        assertEquals("-c:a", args[6])
        assertEquals("flac", args[7])
        assertEquals("-sample_fmt", args[8])
        assertEquals("s16", args[9])
        assertEquals(output.toAbsolutePath().toString(), args.last())
    }

    @Test
    fun testBuildFfmpegArgsForFlac24() {
        val input = Path.of("input.m4a")
        val output = Path.of("output.flac")

        val args = AudioExportFormat.FLAC_24BIT.buildFfmpegArgs(input, output)
        assertEquals("-c:a", args[6])
        assertEquals("flac", args[7])
        assertEquals("-sample_fmt", args[8])
        assertEquals("s32", args[9])
        assertEquals(output.toAbsolutePath().toString(), args.last())
    }
}
