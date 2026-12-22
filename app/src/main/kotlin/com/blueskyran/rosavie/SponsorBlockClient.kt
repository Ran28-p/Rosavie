package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runInterruptible
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.time.Duration
import kotlin.math.abs

internal data class SponsorSegment(
    val startSec: Double,
    val endSec: Double,
    val videoDurationSec: Double = 0.0,
) {
    val startMs: Long get() = (startSec * 1000.0).toLong().coerceAtLeast(0L)
    val endMs: Long get() = (endSec * 1000.0).toLong().coerceAtLeast(startMs)

    fun fits(durationSec: Double): Boolean =
        videoDurationSec <= 0.0 || durationSec <= 0.0 || abs(videoDurationSec - durationSec) < 3.0
}

internal class SponsorBlockClient(
    private val httpGet: (suspend (String) -> String)? = null,
    private val requestTimeoutMs: Long = DEFAULT_TIMEOUT_MS,
) {
    private val client: HttpClient by lazy {
        HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(4))
            .build()
    }

    suspend fun fetchSegments(videoId: String): List<SponsorSegment> = withContext(Dispatchers.IO) {
        if (videoId.isBlank()) return@withContext emptyList()
        val prefix = sha256Prefix4(videoId)
        val url = "https://sponsor.ajay.app/api/skipSegments/$prefix" +
            "?categories=%5B%22music_offtopic%22,%22sponsor%22,%22selfpromo%22,%22interaction%22%5D" +
            "&actionType=skip"
        try {
            val body = withTimeout(requestTimeoutMs) {
                httpGet?.invoke(url) ?: defaultHttpGet(url)
            }
            parseSegments(body, videoId)
        } catch (cancelled: CancellationException) {
            if (cancelled is kotlinx.coroutines.TimeoutCancellationException) emptyList() else throw cancelled
        } catch (_: Exception) {
            emptyList()
        }
    }

    private suspend fun defaultHttpGet(url: String): String = runInterruptible(Dispatchers.IO) {
        val request = HttpRequest.newBuilder(URI.create(url))
            .timeout(Duration.ofSeconds(4))
            .header("User-Agent", "RosavieDesktop/2.0")
            .GET()
            .build()
        val response = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
        if (response.statusCode() == 404) return@runInterruptible "[]"
        if (response.statusCode() !in 200..299) {
            throw IOException("HTTP ${response.statusCode()}")
        }
        response.body()
    }

    companion object {
        private const val DEFAULT_TIMEOUT_MS = 3_500L

        internal fun sha256Prefix4(videoId: String): String {
            val digest = MessageDigest.getInstance("SHA-256")
                .digest(videoId.toByteArray(StandardCharsets.UTF_8))
            return "%02x%02x".format(digest[0], digest[1])
        }

        internal fun parseSegments(jsonBody: String, videoId: String): List<SponsorSegment> {
            val trimmed = jsonBody.trim()
            if (trimmed.isEmpty() || trimmed == "[]") return emptyList()
            val root = runCatching { Json.parseToJsonElement(trimmed) }.getOrNull() as? JsonArray
                ?: return emptyList()

            val segments = buildList {
                for (entryElement in root) {
                    val entry = entryElement as? JsonObject ?: continue
                    val entryVideoId = (entry["videoID"] as? JsonPrimitive)?.contentOrNull ?: continue
                    if (entryVideoId != videoId) continue
                    val rawSegments = entry["segments"] as? JsonArray ?: continue
                    for (segElement in rawSegments) {
                        val segObj = segElement as? JsonObject ?: continue
                        val actionType = (segObj["actionType"] as? JsonPrimitive)?.contentOrNull
                        if (actionType != "skip") continue
                        val bounds = segObj["segment"] as? JsonArray ?: continue
                        if (bounds.size < 2) continue
                        val start = (bounds[0] as? JsonPrimitive)?.doubleOrNull ?: continue
                        val end = (bounds[1] as? JsonPrimitive)?.doubleOrNull ?: continue
                        if (!start.isFinite() || !end.isFinite() || start < 0.0 || end <= start + 0.5) continue
                        val videoDuration = (segObj["videoDuration"] as? JsonPrimitive)?.doubleOrNull ?: 0.0
                        add(SponsorSegment(start, end, if (videoDuration.isFinite()) videoDuration else 0.0))
                    }
                }
            }
            return segments.sortedBy { it.startSec }
        }
    }
}
