package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.util.UUID

internal enum class AudioExportStatus {
    PENDING,
    RESOLVING,
    DOWNLOADING,
    TRANSCODING,
    COMPLETED,
    CANCELLED,
    FAILED,
}

internal data class AudioExportJob(
    val id: String,
    val track: MusicTrack,
    val format: AudioExportFormat,
    val outputPath: Path,
    val status: AudioExportStatus,
    val progress: Float = 0f,
    val error: String? = null,
    val createdAtEpochMs: Long = System.currentTimeMillis(),
)

internal data class ResolvedAudioStream(
    val audioUrl: String,
    val mimeType: String?,
    val headers: Map<String, String>,
    val contentLengthBytes: Long?,
)

internal fun interface StreamResolverPort {
    suspend fun resolveAudioStream(videoId: String): ResolvedAudioStream
}

internal class AudioExportService(
    private val streamResolver: StreamResolverPort,
    private val downloader: AudioStreamDownloader = HttpAudioStreamDownloader(),
    private val transcoder: AudioTranscoder = FfmpegAudioTranscoder(),
    private val tempDirectory: Path = Path.of(System.getProperty("java.io.tmpdir"), "rosavie-export-temp"),
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO),
) {
    private val _jobs = MutableStateFlow<List<AudioExportJob>>(emptyList())
    val jobs: StateFlow<List<AudioExportJob>> = _jobs.asStateFlow()

    private val activeTasks = mutableMapOf<String, Job>()

    fun enqueueExport(
        track: MusicTrack,
        format: AudioExportFormat,
        destinationDirectory: Path,
    ): AudioExportJob {
        val sanitizedTitle = sanitizeFilename("${track.artist} - ${track.title}")
        val targetPath = resolveUniquePath(destinationDirectory, sanitizedTitle, format.extension)
        val jobId = UUID.randomUUID().toString()
        val initialJob = AudioExportJob(
            id = jobId,
            track = track,
            format = format,
            outputPath = targetPath,
            status = AudioExportStatus.PENDING,
        )

        _jobs.update { current -> listOf(initialJob) + current }

        val coroutineJob = scope.launch {
            runExport(initialJob)
        }
        synchronized(activeTasks) {
            activeTasks[jobId] = coroutineJob
        }
        coroutineJob.invokeOnCompletion {
            synchronized(activeTasks) {
                activeTasks.remove(jobId)
            }
        }
        return initialJob
    }

    fun cancelExport(jobId: String) {
        synchronized(activeTasks) {
            activeTasks[jobId]?.cancel()
        }
        updateJob(jobId) {
            if (it.status != AudioExportStatus.COMPLETED && it.status != AudioExportStatus.FAILED) {
                it.copy(status = AudioExportStatus.CANCELLED, error = "Dibatalkan oleh pengguna")
            } else {
                it
            }
        }
    }

    fun removeJob(jobId: String) {
        cancelExport(jobId)
        _jobs.update { list -> list.filterNot { it.id == jobId } }
    }

    private suspend fun runExport(job: AudioExportJob) {
        var tempSource: Path? = null
        try {
            updateJob(job.id) { it.copy(status = AudioExportStatus.RESOLVING, progress = 0.05f) }
            val stream = streamResolver.resolveAudioStream(job.track.videoId)

            updateJob(job.id) { it.copy(status = AudioExportStatus.DOWNLOADING, progress = 0.1f) }
            Files.createDirectories(tempDirectory)
            tempSource = Files.createTempFile(tempDirectory, "source-${job.id}-", ".m4a")

            downloader.download(
                audioUrl = stream.audioUrl,
                mimeType = stream.mimeType,
                headers = stream.headers,
                contentLengthBytes = stream.contentLengthBytes,
                destination = tempSource,
            ) { downloaded, total ->
                val ratio = if (total != null && total > 0) {
                    (downloaded.toFloat() / total.toFloat()).coerceIn(0f, 1f)
                } else {
                    0.5f
                }
                updateJob(job.id) { it.copy(progress = 0.1f + ratio * 0.6f) }
            }

            updateJob(job.id) { it.copy(status = AudioExportStatus.TRANSCODING, progress = 0.75f) }
            transcoder.transcode(
                inputAudio = tempSource,
                outputDestination = job.outputPath,
                format = job.format,
                track = job.track,
            )

            updateJob(job.id) { it.copy(status = AudioExportStatus.COMPLETED, progress = 1.0f, error = null) }
        } catch (cancelled: CancellationException) {
            updateJob(job.id) {
                if (it.status != AudioExportStatus.CANCELLED) {
                    it.copy(status = AudioExportStatus.CANCELLED, error = "Dibatalkan")
                } else {
                    it
                }
            }
            throw cancelled
        } catch (failure: Exception) {
            updateJob(job.id) {
                it.copy(
                    status = AudioExportStatus.FAILED,
                    error = failure.message ?: "Gagal mengekspor audio",
                )
            }
        } finally {
            tempSource?.let { path ->
                try {
                    Files.deleteIfExists(path)
                } catch (_: IOException) {
                }
            }
        }
    }

    private fun updateJob(jobId: String, transform: (AudioExportJob) -> AudioExportJob) {
        _jobs.update { list ->
            list.map { if (it.id == jobId) transform(it) else it }
        }
    }

    companion object {
        fun sanitizeFilename(name: String): String {
            val cleaned = name.replace(Regex("""[\\/:*?"<>|]"""), "_").trim()
            return cleaned.ifEmpty { "Rosavie-Export" }
        }

        fun resolveUniquePath(dir: Path, baseName: String, extension: String): Path {
            var candidate = dir.resolve("$baseName.$extension")
            var index = 1
            while (Files.exists(candidate)) {
                candidate = dir.resolve("$baseName ($index).$extension")
                index++
            }
            return candidate
        }
    }
}
