package com.blueskyran.rosavie

import com.sun.net.httpserver.HttpServer
import kotlinx.coroutines.runBlocking
import java.net.InetSocketAddress
import java.nio.file.Files
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AudioStreamDownloaderTest {

    @Test
    fun reportsProgressAndDownloadsWholeStream() = runBlocking {
        val content = ByteArray(128 * 1024 + 7) { (it % 251).toByte() }
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/whole") { exchange ->
            exchange.responseHeaders.add("Content-Length", content.size.toString())
            exchange.sendResponseHeaders(200, content.size.toLong())
            exchange.responseBody.use { it.write(content) }
        }
        server.start()
        val tempDir = Files.createTempDirectory("rosavie-downloader-test")
        val destination = tempDir.resolve("downloaded.m4a")
        val downloader = HttpAudioStreamDownloader()
        val progressUpdates = CopyOnWriteArrayList<Pair<Long, Long?>>()

        try {
            val result = downloader.download(
                audioUrl = "http://127.0.0.1:${server.address.port}/whole",
                mimeType = "audio/mp4; codecs=\"mp4a.40.2\"",
                headers = emptyMap(),
                contentLengthBytes = null,
                destination = destination,
                onProgress = { downloaded, total ->
                    progressUpdates += downloaded to total
                },
            )

            assertEquals(destination, result)
            assertContentEquals(content, Files.readAllBytes(destination))
            assertTrue(progressUpdates.isNotEmpty())
            assertEquals(content.size.toLong(), progressUpdates.last().first)
            assertEquals(content.size.toLong(), progressUpdates.last().second)
        } finally {
            server.stop(0)
            tempDir.toFile().deleteRecursively()
        }
    }

    @Test
    fun acceptsAudioWebmStream() = runBlocking {
        val content = ByteArray(16 * 1024) { (it % 199).toByte() }
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/webm") { exchange ->
            exchange.responseHeaders.add("Content-Length", content.size.toString())
            exchange.sendResponseHeaders(200, content.size.toLong())
            exchange.responseBody.use { it.write(content) }
        }
        server.start()
        val tempDir = Files.createTempDirectory("rosavie-downloader-webm-test")
        val destination = tempDir.resolve("downloaded.webm")
        val downloader = HttpAudioStreamDownloader()

        try {
            val result = downloader.download(
                audioUrl = "http://127.0.0.1:${server.address.port}/webm",
                mimeType = "audio/webm; codecs=\"opus\"",
                headers = emptyMap(),
                contentLengthBytes = content.size.toLong(),
                destination = destination,
                onProgress = null,
            )

            assertEquals(destination, result)
            assertContentEquals(content, Files.readAllBytes(destination))
        } finally {
            server.stop(0)
            tempDir.toFile().deleteRecursively()
        }
    }
}
