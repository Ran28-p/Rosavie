package com.blueskyran.rosavie

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.util.UUID
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

internal data class RecognizedSong(
    val title: String,
    val artist: String,
)

internal sealed interface RecognizeOutcome {
    data class Matched(val song: RecognizedSong) : RecognizeOutcome
    data object NoMatch : RecognizeOutcome
    data class RateLimited(val retryAfterSeconds: Long) : RecognizeOutcome
    data class Error(val message: String) : RecognizeOutcome
}

internal class ShazamRecognizerClient(
    private val http: OkHttpClient = OkHttpClient.Builder()
        .callTimeout(10, TimeUnit.SECONDS)
        .build(),
) {
    private val json = Json { ignoreUnknownKeys = true }

    internal fun identify(signatureUri: String, durationMs: Int): RecognizeOutcome {
        val now = System.currentTimeMillis()
        val payload = """
            {
              "geolocation": {"altitude": 300, "latitude": 45, "longitude": 2},
              "signature": {"samplems": $durationMs, "timestamp": $now, "uri": "$signatureUri"},
              "timestamp": $now,
              "timezone": "Europe/Paris"
            }
        """.trimIndent()
        val url = "https://amp.shazam.com/discovery/v5/en/US/android/-/tag/" +
            "${UUID.randomUUID().toString().uppercase()}/${UUID.randomUUID()}" +
            "?sync=true&webv3=true&sampling=true&connected=&shazamapiversion=v3&sharehub=true&video=v3"
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", USER_AGENT)
            .header("Content-Language", "en_US")
            .post(payload.toRequestBody("application/json".toMediaType()))
            .build()

        return try {
            http.newCall(request).execute().use { response ->
                if (response.code == 429) {
                    val wait = response.header("Retry-After")?.toLongOrNull()?.coerceIn(1, 3600) ?: 60L
                    return RecognizeOutcome.RateLimited(wait)
                }
                if (!response.isSuccessful) {
                    return RecognizeOutcome.Error("Shazam HTTP ${response.code}")
                }
                val body = response.body.string()
                val song = parseResponse(body)
                if (song != null) RecognizeOutcome.Matched(song) else RecognizeOutcome.NoMatch
            }
        } catch (e: Exception) {
            RecognizeOutcome.Error(e.message ?: "Gagal menghubungi Shazam.")
        }
    }

    internal fun parseResponse(jsonText: String): RecognizedSong? {
        val root = runCatching { json.parseToJsonElement(jsonText).jsonObject }.getOrNull() ?: return null
        val track = root["track"]?.jsonObject ?: return null
        val title = track["title"]?.jsonPrimitive?.content ?: return null
        val artist = track["subtitle"]?.jsonPrimitive?.content ?: ""
        return RecognizedSong(title = title, artist = artist)
    }

    companion object {
        private const val USER_AGENT = "Dalvik/2.1.0 (Linux; U; Android 6.0.1; SM-G920F Build/MMB29K)"
    }
}
