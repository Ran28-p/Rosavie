package com.blueskyran.rosavie

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.withContext
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.concurrent.TimeUnit

internal fun interface AudioTranscoder {
    suspend fun transcode(
        inputAudio: Path,
        outputDestination: Path,
        format: AudioExportFormat,
        track: MusicTrack?,
    ): Path
}

internal class FfmpegAudioTranscoder : AudioTranscoder {
    override suspend fun transcode(
        inputAudio: Path,
        outputDestination: Path,
        format: AudioExportFormat,
        track: MusicTrack?,
    ): Path = withContext(Dispatchers.IO) {
        if (!Files.isRegularFile(inputAudio)) {
            throw IOException("File audio sumber không tồn tại: $inputAudio")
        }

        val parentDir = outputDestination.parent ?: Path.of(".")
        Files.createDirectories(parentDir)

        val tempOutput = Files.createTempFile(parentDir, "export-transcode-", ".${format.extension}.part")
        val ffmpegPath = FfmpegRuntime.ensureInstalled()
        val logFile = Files.createTempFile("rosavie-transcode-", ".log")

        val command = mutableListOf(ffmpegPath.toString())
        command.addAll(format.buildFfmpegArgs(inputAudio, tempOutput, track))

        try {
            val process = ProcessBuilder(command)
                .redirectErrorStream(true)
                .redirectOutput(logFile.toFile())
                .start()

            try {
                if (!runInterruptible { process.waitFor(TRANSCODE_TIMEOUT_MINUTES, TimeUnit.MINUTES) }) {
                    process.destroyForcibly()
                    throw IOException("Quá trình chuyển mã âm thanh vượt quá thời gian chờ ($TRANSCODE_TIMEOUT_MINUTES phút).")
                }

                if (process.exitValue() != 0) {
                    val logOutput = Files.readString(logFile)
                    val lastLine = logOutput.lineSequence().lastOrNull(String::isNotBlank)?.trim()
                    throw IOException(lastLine ?: "FFmpeg chuyển mã thất bại với mã lỗi ${process.exitValue()}.")
                }

                if (!Files.exists(tempOutput) || Files.size(tempOutput) == 0L) {
                    throw IOException("FFmpeg không tạo ra file đầu ra hợp lệ.")
                }

                try {
                    Files.move(tempOutput, outputDestination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING)
                } catch (_: Exception) {
                    Files.move(tempOutput, outputDestination, StandardCopyOption.REPLACE_EXISTING)
                }
                outputDestination
            } catch (cancelled: InterruptedException) {
                process.destroyForcibly()
                Thread.currentThread().interrupt()
                throw IOException("Quá trình xuất âm thanh đã bị huỷ.", cancelled)
            } finally {
                if (process.isAlive) {
                    process.destroyForcibly()
                }
            }
        } finally {
            Files.deleteIfExists(tempOutput)
            Files.deleteIfExists(logFile)
        }
    }

    companion object {
        private const val TRANSCODE_TIMEOUT_MINUTES = 10L
    }
}
