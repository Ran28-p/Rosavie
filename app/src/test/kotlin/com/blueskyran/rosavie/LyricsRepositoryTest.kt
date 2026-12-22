package com.blueskyran.rosavie

import java.io.IOException
import java.util.concurrent.atomic.AtomicInteger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class LyricsRepositoryTest {
    private val track = MusicTrack(
        videoId = "lyrics-test",
        title = "Test Song",
        artist = "Test Artist",
        durationSeconds = 180,
        thumbnailUrl = null,
    )

    @Test
    fun `caches successful lookup for same track and provider preference`() = runBlocking {
        val requests = AtomicInteger()
        val repository = LyricsRepository { url ->
            requests.incrementAndGet()
            when {
                "boidu.dev" in url -> """{"ttml":"<tt><body><p begin=\"1s\">Cached line</p></body></tt>"}"""
                else -> error("Unexpected provider: $url")
            }
        }

        val first = repository.findLyrics(track)
        val second = repository.findLyrics(track)

        assertIs<LyricsOutcome.Found>(first)
        assertEquals("BetterLyrics", first.source)
        assertEquals(first, second)
        assertEquals(1, requests.get())
    }

    @Test
    fun `deduplicates concurrent lookup for same track`() = runBlocking {
        val requests = AtomicInteger()
        val repository = LyricsRepository { url ->
            requests.incrementAndGet()
            check("boidu.dev" in url)
            delay(50)
            """{"ttml":"<tt><body><p begin=\"1s\">Shared line</p></body></tt>"}"""
        }

        val outcomes = List(2) { async { repository.findLyrics(track) } }.awaitAll()

        assertEquals(1, requests.get())
        assertIs<LyricsOutcome.Found>(outcomes.first())
        assertEquals(outcomes.first(), outcomes.last())
    }

    @Test
    fun `falls back after provider timeout`() = runBlocking {
        val repository = LyricsRepository(providerTimeoutMs = 20) { url ->
            when {
                "boidu.dev" in url -> {
                    delay(100)
                    error("Timed out provider must be cancelled")
                }
                "lyricsplus" in url -> """{"lyrics":[{"time":1000,"text":"Fallback line"}]}"""
                else -> error("Unexpected provider: $url")
            }
        }

        val outcome = repository.findLyrics(track)

        assertIs<LyricsOutcome.Found>(outcome)
        assertEquals("LyricsPlus", outcome.source)
        assertEquals("Fallback line", outcome.lines.single().text)
    }

    @Test
    fun `falls back when provider response is invalid`() = runBlocking {
        val repository = LyricsRepository { url ->
            when {
                "boidu.dev" in url -> """{"ttml":"<tt><body><p begin=\"bad\">Broken</p></body></tt>"}"""
                "lyricsplus" in url -> """{"lyrics":[{"time":1000,"text":"Valid fallback"}]}"""
                else -> error("Unexpected provider: $url")
            }
        }

        val outcome = repository.findLyrics(track)

        assertIs<LyricsOutcome.Found>(outcome)
        assertEquals("LyricsPlus", outcome.source)
        assertEquals("Valid fallback", outcome.lines.single().text)
    }

    @Test
    fun `failed lookup is not cached and succeeds on retry`() = runBlocking {
        val requests = AtomicInteger()
        val repository = LyricsRepository { url ->
            val attempt = requests.incrementAndGet()
            if (attempt <= 6) throw IOException("temporary error")
            when {
                "boidu.dev" in url -> """{"ttml":"<tt><body><p begin=\"1s\">Recovered</p></body></tt>"}"""
                else -> error("Unexpected provider: $url")
            }
        }

        val failed = repository.findLyrics(track)
        val recovered = repository.findLyrics(track)

        assertIs<LyricsOutcome.Failed>(failed)
        assertIs<LyricsOutcome.Found>(recovered)
        assertEquals("Recovered", recovered.lines.single().text)
    }

    @Test
    fun `cancelling caller propagates CancellationException`() = runBlocking {
        val started = CompletableDeferred<Unit>()
        val repository = LyricsRepository {
            started.complete(Unit)
            delay(5_000)
            ""
        }

        var caughtCancellation = false
        val job = launch {
            try {
                repository.findLyrics(track)
            } catch (_: CancellationException) {
                caughtCancellation = true
            }
        }
        started.await()
        job.cancelAndJoin()

        assertTrue(caughtCancellation)
    }

    @Test
    fun `disk cache persists found lyrics and loadLocalLyrics parses LRC files`() = runBlocking {
        val tempDir = java.nio.file.Files.createTempDirectory("rosavie-lyrics-cache-test")
        try {
            val requests = AtomicInteger()
            val cacheDir = tempDir.resolve("lyrics_cache")
            val firstRepo = LyricsRepository(
                cacheDirectory = cacheDir,
                httpGet = { url ->
                    requests.incrementAndGet()
                    if ("boidu.dev" in url) """{"ttml":"<tt><body><p begin=\"1s\">Saved line</p></body></tt>"}"""
                    else ""
                },
            )
            val first = firstRepo.findLyrics(track)
            assertIs<LyricsOutcome.Found>(first)
            assertEquals(1, requests.get())

            val secondRepo = LyricsRepository(
                cacheDirectory = cacheDir,
                httpGet = { error("Should not hit network when disk cache is warm") },
            )
            val cached = secondRepo.findLyrics(track)
            assertIs<LyricsOutcome.Found>(cached)
            assertEquals("Saved line", cached.lines.single().text)

            val lrcFile = tempDir.resolve("custom.lrc")
            java.nio.file.Files.writeString(lrcFile, "[00:05.00]Local lyric line")
            val local = secondRepo.loadLocalLyrics(lrcFile, track)
            assertIs<LyricsOutcome.Found>(local)
            assertEquals("Local LRC", local.source)
            assertEquals("Local lyric line", local.lines.single().text)
        } finally {
            tempDir.toFile().deleteRecursively()
        }
    }
}
