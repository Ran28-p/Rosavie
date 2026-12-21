package com.blueskyran.rosavie

import com.metrolist.innertubex.extraction.ExtractedStream
import java.io.IOException
import java.net.http.HttpClient
import java.nio.file.Files
import java.nio.file.Path

internal class YouTubePlaybackBuffer(
    private val cacheDirectory: Path = Path.of(System.getProperty("java.io.tmpdir"), "rosavie-playback"),
    private val downloader: AudioStreamDownloader = HttpAudioStreamDownloader(),
) {
    constructor(
        cacheDirectory: Path,
        http: HttpClient,
    ) : this(cacheDirectory, HttpAudioStreamDownloader(http))

    suspend fun cache(stream: ExtractedStream): Path = cache(
        audioUrl = stream.audioUrl,
        mimeType = stream.mimeType,
        headers = stream.headers,
        contentLengthBytes = stream.contentLengthBytes,
    )

    internal suspend fun cache(
        audioUrl: String,
        mimeType: String?,
        headers: Map<String, String>,
        contentLengthBytes: Long?,
    ): Path {
        Files.createDirectories(cacheDirectory)
        val extension = when {
            mimeType?.contains("webm", ignoreCase = true) == true -> ".webm"
            mimeType?.contains("mp4", ignoreCase = true) == true -> ".m4a"
            else -> ".m4a"
        }
        val targetFile = Files.createTempFile(cacheDirectory, "rosavie-", extension)
        return try {
            downloader.download(
                audioUrl = audioUrl,
                mimeType = mimeType,
                headers = headers,
                contentLengthBytes = contentLengthBytes,
                destination = targetFile,
                onProgress = null,
            )
        } catch (failure: Exception) {
            try {
                Files.deleteIfExists(targetFile)
            } catch (cleanupFailure: IOException) {
                failure.addSuppressed(cleanupFailure)
            }
            throw failure
        }
    }

    fun discard(file: Path) {
        try {
            Files.deleteIfExists(file)
        } catch (failure: IOException) {
            System.getLogger("Rosavie.Playback").log(
                System.Logger.Level.WARNING,
                "Could not remove temporary playback buffer: $file",
                failure,
            )
        }
    }
}
