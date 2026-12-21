package com.blueskyran.rosavie

import java.nio.file.Path

internal enum class AudioExportFormat(
    val extension: String,
    val displayName: String,
    val muxerName: String,
    val bitDepth: Int? = null,
) {
    MP3_320K("mp3", "MP3 320 kbps", "mp3"),
    FLAC_16BIT("flac", "FLAC 16-bit", "flac", 16),
    FLAC_24BIT("flac", "FLAC 24-bit", "flac", 24),
    ;

    fun buildFfmpegArgs(inputPath: Path, outputPath: Path, track: MusicTrack? = null): List<String> {
        val args = mutableListOf(
            "-hide_banner",
            "-nostdin",
            "-y",
            "-i",
            inputPath.toAbsolutePath().toString(),
            "-vn",
        )
        when (this) {
            MP3_320K -> {
                args.addAll(listOf("-c:a", "libmp3lame", "-b:a", "320k"))
            }
            FLAC_16BIT -> {
                args.addAll(listOf("-c:a", "flac", "-sample_fmt", "s16"))
            }
            FLAC_24BIT -> {
                args.addAll(listOf("-c:a", "flac", "-sample_fmt", "s32"))
            }
        }

        if (track != null) {
            if (track.title.isNotBlank()) {
                args.addAll(listOf("-metadata", "title=${track.title}"))
            }
            if (track.artist.isNotBlank()) {
                args.addAll(listOf("-metadata", "artist=${track.artist}"))
            }
        }

        args.addAll(listOf("-f", muxerName, outputPath.toAbsolutePath().toString()))
        return args
    }
}
