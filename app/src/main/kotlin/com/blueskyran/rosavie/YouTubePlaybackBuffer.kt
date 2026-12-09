package com.blueskyran.rosavie

import com.metrolist.innertubex.extraction.ExtractedStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption
import java.time.Duration

internal class YouTubePlaybackBuffer(
    private val cacheDirectory: Path = Path.of(System.getProperty("java.io.tmpdir"), "rosavie-playback"),
    private val http: HttpClient = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(15))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build(),
) {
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
    ): Path = withContext(Dispatchers.IO) {
        if (mimeType.isNullOrBlank() || !mimeType.contains("mp4", ignoreCase = true)) {
            throw IOException("Format audio tidak didukung${mimeType?.let { " ($it)" } ?: ""}.")
        }
        val uri = try {
            URI.create(audioUrl)
        } catch (_: IllegalArgumentException) {
            throw IOException("URL stream YouTube tidak valid.")
        }
        if (uri.scheme != "https" && !(uri.scheme == "http" && uri.host in LOOPBACK_HOSTS)) {
            throw IOException("URL stream YouTube tidak aman.")
        }

        val contentLength = contentLengthBytes?.takeIf { it > 0 }
        if (contentLength != null && contentLength > MAX_AUDIO_BYTES) {
            throw IOException("Ukuran stream audio melebihi batas pemutaran.")
        }

        Files.createDirectories(cacheDirectory)
        val partialFile = Files.createTempFile(cacheDirectory, "rosavie-", ".m4a.part")
        try {
            if (contentLength == null) {
                downloadWhole(uri, headers, partialFile)
            } else {
                downloadInRanges(uri, headers, contentLength, partialFile)
            }
            val audioFile = partialFile.resolveSibling(partialFile.fileName.toString().removeSuffix(".part"))
            try {
                Files.move(partialFile, audioFile, StandardCopyOption.ATOMIC_MOVE)
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(partialFile, audioFile, StandardCopyOption.REPLACE_EXISTING)
            }
            audioFile
        } catch (failure: Exception) {
            try {
                Files.deleteIfExists(partialFile)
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

    private fun downloadInRanges(uri: URI, headers: Map<String, String>, size: Long, destination: Path) {
        Files.newOutputStream(
            destination,
            StandardOpenOption.WRITE,
            StandardOpenOption.TRUNCATE_EXISTING,
        ).use { output ->
            var start = 0L
            while (start < size) {
                val end = minOf(start + RANGE_SIZE_BYTES - 1, size - 1)
                val response = http.send(
                    request(uri, headers, "bytes=$start-$end"),
                    HttpResponse.BodyHandlers.ofByteArray(),
                )
                val bytes = response.body()
                if (response.statusCode() == 200 && start == 0L && bytes.size.toLong() == size) {
                    output.write(bytes)
                    return
                }
                if (response.statusCode() != 206) {
                    throw IOException("Server stream menolak unduhan audio (HTTP ${response.statusCode()}).")
                }
                val expectedSize = end - start + 1
                if (bytes.size.toLong() != expectedSize) {
                    throw IOException("Data stream audio tidak lengkap.")
                }
                val contentRange = response.headers().firstValue("Content-Range").orElse("")
                if (contentRange != "bytes $start-$end/$size") {
                    throw IOException("Respons range stream audio tidak valid.")
                }
                output.write(bytes)
                start += bytes.size
            }
        }
    }

    private fun downloadWhole(uri: URI, headers: Map<String, String>, destination: Path) {
        val response = http.send(
            request(uri, headers, null, Duration.ofMinutes(3)),
            HttpResponse.BodyHandlers.ofInputStream(),
        )
        if (response.statusCode() !in 200..299) {
            response.body().close()
            throw IOException("Server stream menolak audio (HTTP ${response.statusCode()}).")
        }
        val declaredLength = response.headers().firstValueAsLong("Content-Length").orElse(-1)
        if (declaredLength > MAX_AUDIO_BYTES) {
            response.body().close()
            throw IOException("Ukuran stream audio melebihi batas pemutaran.")
        }
        var written = 0L
        response.body().use { input ->
            Files.newOutputStream(
                destination,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING,
            ).use { output ->
                val buffer = ByteArray(COPY_BUFFER_SIZE)
                while (true) {
                    val count = input.read(buffer)
                    if (count < 0) break
                    written += count
                    if (written > MAX_AUDIO_BYTES) {
                        throw IOException("Ukuran stream audio melebihi batas pemutaran.")
                    }
                    output.write(buffer, 0, count)
                }
            }
        }
        if (written == 0L || (declaredLength > 0 && written != declaredLength)) {
            throw IOException("Data stream audio tidak lengkap.")
        }
    }

    private fun request(
        uri: URI,
        headers: Map<String, String>,
        range: String?,
        timeout: Duration = Duration.ofSeconds(45),
    ): HttpRequest {
        val builder = HttpRequest.newBuilder(uri)
            .timeout(timeout)
            .header("Accept-Encoding", "identity")
            .GET()
        var hasUserAgent = false
        headers.forEach { (name, value) ->
            if (name.equals("user-agent", ignoreCase = true)) hasUserAgent = true
            if (name.lowercase() !in EXCLUDED_HEADERS) builder.header(name, value)
        }
        if (!hasUserAgent) {
            builder.header(
                "User-Agent",
                "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 Chrome/124.0 Safari/537.36",
            )
        }
        if (range != null) builder.header("Range", range)
        return builder.build()
    }

    private companion object {
        const val RANGE_SIZE_BYTES = 512 * 1024L
        const val COPY_BUFFER_SIZE = 64 * 1024
        const val MAX_AUDIO_BYTES = 128 * 1024 * 1024L
        val LOOPBACK_HOSTS = setOf("localhost", "127.0.0.1", "::1")
        val EXCLUDED_HEADERS = setOf("host", "content-length", "range", "accept-encoding")
    }
}
