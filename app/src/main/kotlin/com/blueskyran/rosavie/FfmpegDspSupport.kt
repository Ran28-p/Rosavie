package com.blueskyran.rosavie

import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.util.concurrent.TimeUnit

internal object FfmpegDspSupportDetector {
    private val FILTER_LINE = Regex("""(?m)^\s*[A-Z.]{2,3}\s+([a-z0-9_]+)\s""")

    fun detect(): FfmpegDspSupport {
        val executable = try {
            FfmpegRuntime.ensureInstalled()
        } catch (failure: IOException) {
            throw IOException("FFmpeg runtime unavailable: ${failure.message}", failure)
        }
        val outputFile = Files.createTempFile("rosavie-ffmpeg-filters-", ".log")
        try {
            val process = try {
                ProcessBuilder(executable.toString(), "-hide_banner", "-filters")
                    .redirectErrorStream(true)
                    .redirectOutput(outputFile.toFile())
                    .start()
            } catch (failure: IOException) {
                throw IOException("FFmpeg executable could not start at $executable: ${failure.message}", failure)
            }
            val exitCode = waitFor(process)
                ?: throw IOException("Pemeriksaan filter FFmpeg melewati batas waktu.")
            val output = Files.readString(outputFile)
            if (exitCode != 0) {
                val detail = output.lineSequence().lastOrNull(String::isNotBlank)?.trim()
                    ?: "FFmpeg failed to list filters."
                throw IOException("FFmpeg filter query failed at $executable: $detail")
            }
            val filters = parseFilters(output)
            if (filters.isEmpty()) {
                throw IOException("FFmpeg returned no parsable filters at $executable.")
            }
            return FfmpegDspSupport(
                filters = filters,
                soxrResampler = "aresample" in filters && supportsSoxr(executable),
                binaryPath = executable.toAbsolutePath().toString(),
            )
        } finally {
            Files.deleteIfExists(outputFile)
        }
    }

    internal fun parseFilters(output: String): Set<String> =
        FILTER_LINE.findAll(output).map { it.groupValues[1] }.toSet()

    private fun supportsSoxr(executable: Path): Boolean {
        val outputFile = Files.createTempFile("rosavie-ffmpeg-soxr-", ".log")
        try {
            val process = ProcessBuilder(
                executable.toString(),
                "-hide_banner",
                "-nostdin",
                "-f",
                "lavfi",
                "-i",
                "anullsrc=r=44100:cl=stereo",
                "-t",
                "0.1",
                "-af",
                "aresample=96000:resampler=soxr:precision=28",
                "-f",
                "null",
                "NUL",
            )
                .redirectErrorStream(true)
                .redirectOutput(outputFile.toFile())
                .start()
            return waitFor(process) == 0
        } finally {
            Files.deleteIfExists(outputFile)
        }
    }

    private fun waitFor(process: Process): Int? {
        try {
            if (!process.waitFor(DETECTION_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                stop(process)
                return null
            }
            return process.exitValue()
        } catch (interrupted: InterruptedException) {
            stop(process)
            Thread.currentThread().interrupt()
            throw IOException("Pemeriksaan FFmpeg dibatalkan.", interrupted)
        } finally {
            if (process.isAlive) stop(process)
        }
    }

    private fun stop(process: Process) {
        process.destroy()
        try {
            if (!process.waitFor(PROCESS_STOP_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)) {
                process.destroyForcibly()
                process.waitFor(PROCESS_STOP_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS)
            }
        } catch (interrupted: InterruptedException) {
            process.destroyForcibly()
            Thread.currentThread().interrupt()
        }
    }

    private const val DETECTION_TIMEOUT_SECONDS = 15L
    private const val PROCESS_STOP_TIMEOUT_MILLIS = 500L
}
