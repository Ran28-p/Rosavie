package com.blueskyran.rosavie

import java.nio.file.Files
import java.util.concurrent.atomic.AtomicLong
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AudioCacheTest {
    @Test
    fun `put and get persist audio stream info and evict LRU when exceeding cap`() {
        val tempDir = Files.createTempDirectory("rosavie-audio-cache-test")
        try {
            val clock = AtomicLong(1_000L)
            val cacheDir = tempDir.resolve("cache")
            val sourceDir = tempDir.resolve("src").also { Files.createDirectories(it) }
            val cache = AudioCache(
                cacheDirectory = cacheDir,
                maxBytesProvider = { 25L },
                nowProvider = { clock.getAndAdd(100L) },
            )

            val fileA = sourceDir.resolve("a.m4a").also { Files.write(it, ByteArray(10) { 1 }) }
            val fileB = sourceDir.resolve("b.webm").also { Files.write(it, ByteArray(10) { 2 }) }
            val fileC = sourceDir.resolve("c.m4a").also { Files.write(it, ByteArray(10) { 3 }) }

            val infoA = AudioStreamInfo("audio/mp4", "mp4a.40.2", 128_000, 44_100)
            val infoB = AudioStreamInfo("audio/webm", "opus", 160_000, 48_000)
            val infoC = AudioStreamInfo("audio/mp4", "mp4a.40.2", 256_000, 48_000)

            cache.put("vidA", fileA, infoA)
            cache.put("vidB", fileB, infoB)
            // Touch vidA so vidB becomes least-recently-used.
            val hitA = cache.get("vidA")
            assertNotNull(hitA)
            assertEquals("audio/mp4", hitA.streamInfo.mimeType)
            assertTrue(cache.isManagedPath(hitA.path))

            // Putting vidC (total 30 > cap 25) should evict vidB, keeping vidA and vidC.
            cache.put("vidC", fileC, infoC)
            assertTrue(cache.contains("vidA"))
            assertFalse(cache.contains("vidB"))
            assertTrue(cache.contains("vidC"))
            assertNull(cache.get("vidB"))
            assertEquals(20L, cache.totalSizeBytes())
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }
}
