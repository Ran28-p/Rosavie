package com.blueskyran.rosavie

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.withContext
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.concurrent.TimeUnit
import java.util.zip.ZipInputStream

internal fun interface AudioLoudnessAnalyzer {
    suspend fun analyze(audioFile: Path): LoudnessMeasurement
}

internal class FfmpegLoudnessAnalyzer : AudioLoudnessAnalyzer {
    override suspend fun analyze(audioFile: Path): LoudnessMeasurement = withContext(Dispatchers.IO) {
        if (!Files.isRegularFile(audioFile)) throw IOException("File audio untuk analisis tidak ditemukan.")
        val executable = FfmpegRuntime.ensureInstalled()
        val logFile = Files.createTempFile("rosavie-loudness-", ".log")
        try {
            val process = ProcessBuilder(
                executable.toString(),
                "-hide_banner",
                "-nostats",
                "-nostdin",
                "-i",
                audioFile.toAbsolutePath().toString(),
                "-map",
                "0:a:0",
                "-af",
                "ebur128=peak=true",
                "-f",
                "null",
                "NUL",
            )
                .redirectErrorStream(true)
                .redirectOutput(logFile.toFile())
                .start()
            try {
                if (!runInterruptible { process.waitFor(ANALYSIS_TIMEOUT_MINUTES, TimeUnit.MINUTES) }) {
                    process.destroyForcibly()
                    throw IOException("Analisis loudness melewati batas waktu.")
                }

                val output = Files.readString(logFile)
                if (process.exitValue() != 0) {
                    val detail = output.lineSequence().lastOrNull(String::isNotBlank)?.trim()
                    throw IOException(detail ?: "FFmpeg gagal menganalisis audio.")
                }

                parseMeasurement(output) ?: throw IOException("FFmpeg tidak menghasilkan pengukuran LUFS yang valid.")
            } catch (failure: InterruptedException) {
                process.destroyForcibly()
                Thread.currentThread().interrupt()
                throw IOException("Analisis loudness dibatalkan.", failure)
            } finally {
                if (process.isAlive) process.destroyForcibly()
            }
        } finally {
            Files.deleteIfExists(logFile)
        }
    }

    internal companion object {
        private const val ANALYSIS_TIMEOUT_MINUTES = 10L
        private val INTEGRATED_LUFS = Regex("""(?m)^\s*I:\s*(-?\d+(?:\.\d+)?)\s+LUFS\s*$""")
        private val TRUE_PEAK = Regex("""(?m)^\s*Peak:\s*(-?\d+(?:\.\d+)?)\s+dBFS\s*$""")

        fun parseMeasurement(output: String): LoudnessMeasurement? {
            val summary = output.substringAfterLast("Summary:", missingDelimiterValue = "")
            if (summary.isEmpty()) return null
            val integrated = INTEGRATED_LUFS.find(summary)?.groupValues?.getOrNull(1)?.toDoubleOrNull()
                ?: return null
            val truePeakSection = summary.substringAfter("True peak:", missingDelimiterValue = "")
            val truePeak = TRUE_PEAK.find(truePeakSection)?.groupValues?.getOrNull(1)?.toDoubleOrNull()
                ?: return null
            if (!integrated.isFinite() || !truePeak.isFinite()) return null
            return LoudnessMeasurement(integrated, truePeak)
        }
    }
}

internal object FfmpegRuntime {
    private const val RESOURCE_PATH = "/audio/ffmpeg/windows-x64/ffmpeg-lgpl-shared.zip"
    private const val ARCHIVE_ROOT = "ffmpeg-master-latest-win64-lgpl-shared/"
    private const val INSTALL_DIRECTORY = "ffmpeg-lgpl-20261218"
    private val REQUIRED_FILES = listOf(
        "bin/ffmpeg.exe",
        "bin/ffprobe.exe",
        "bin/avcodec-63.dll",
        "bin/avdevice-63.dll",
        "bin/avfilter-12.dll",
        "bin/avformat-63.dll",
        "bin/avutil-61.dll",
        "bin/swresample-7.dll",
        "bin/swscale-10.dll",
        "LICENSE.txt",
    )

    @Synchronized
    fun ensureInstalled(): Path {
        val base = Path.of(
            System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"),
        ).resolve("Rosavie").resolve("audio-tools").resolve(INSTALL_DIRECTORY)
        val executable = base.resolve("ffmpeg.exe")
        val requiredFiles = REQUIRED_FILES.map { base.resolve(Path.of(it).fileName.toString()) }
        if (requiredFiles.all(Files::isRegularFile)) return executable

        val resource = FfmpegRuntime::class.java.getResourceAsStream(RESOURCE_PATH)
            ?: throw IOException("Runtime FFmpeg bawaan tidak tersedia.")
        Files.createDirectories(base)
        val expectedEntries = REQUIRED_FILES.associateBy { "$ARCHIVE_ROOT$it" }
        val extracted = mutableSetOf<String>()
        ZipInputStream(resource).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                val fileName = expectedEntries[entry.name]
                if (fileName != null && !entry.isDirectory) {
                    val target = base.resolve(Path.of(fileName).fileName.toString())
                    Files.copy(zip, target, StandardCopyOption.REPLACE_EXISTING)
                    extracted += fileName
                }
                zip.closeEntry()
            }
        }
        val missing = REQUIRED_FILES.filterNot(extracted::contains)
        if (missing.isNotEmpty()) {
            throw IOException("Runtime FFmpeg tidak lengkap: ${missing.joinToString()}.")
        }
        return executable
    }
}
