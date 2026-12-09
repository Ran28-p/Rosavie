package com.blueskyran.rosavie

import com.sun.net.httpserver.HttpServer
import kotlinx.coroutines.runBlocking
import java.net.InetSocketAddress
import java.nio.file.Files
import java.nio.file.Path
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class YouTubePlaybackBufferTest {
    @Test
    fun downloadsMp4RangesToATemporaryM4aFile() = runBlocking {
        val content = ByteArray(512 * 1024 + 19) { (it % 239).toByte() }
        val ranges = CopyOnWriteArrayList<String>()
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/audio") { exchange ->
            val range = exchange.requestHeaders.getFirst("Range")
            ranges += range.orEmpty()
            val match = Regex("bytes=(\\d+)-(\\d+)").matchEntire(range.orEmpty())
                ?: throw IllegalArgumentException("Expected a byte range.")
            val start = match.groupValues[1].toInt()
            val end = match.groupValues[2].toInt()
            val part = content.copyOfRange(start, end + 1)
            exchange.responseHeaders.add("Content-Range", "bytes $start-$end/${content.size}")
            exchange.sendResponseHeaders(206, part.size.toLong())
            exchange.responseBody.use { it.write(part) }
        }
        server.start()
        val cacheDirectory = Files.createTempDirectory("rosavie-buffer-test")
        val cache = YouTubePlaybackBuffer(cacheDirectory)
        var audioFile: Path? = null

        try {
            val cachedFile = cache.cache(
                audioUrl = "http://127.0.0.1:${server.address.port}/audio",
                mimeType = "audio/mp4; codecs=\"mp4a.40.2\"",
                headers = mapOf("User-Agent" to "RosavieTest"),
                contentLengthBytes = content.size.toLong(),
            )
            audioFile = cachedFile

            assertTrue(cachedFile.fileName.toString().endsWith(".m4a"))
            assertContentEquals(content, Files.readAllBytes(cachedFile))
            assertEquals(
                listOf("bytes=0-524287", "bytes=524288-${content.lastIndex}"),
                ranges.toList(),
            )
        } finally {
            audioFile?.let(cache::discard)
            server.stop(0)
            Files.deleteIfExists(cacheDirectory)
        }
    }
}
