package com.blueskyran.rosavie

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets
import java.time.Duration

internal data class PublicYouTubePlaylist(
    val id: String,
    val name: String,
    val tracks: List<MusicTrack>,
)

internal class YouTubePublicPlaylistClient {
    private val http = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(8))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build()

    suspend fun importPlaylist(input: String): PublicYouTubePlaylist = withContext(Dispatchers.IO) {
        val playlistId = parsePlaylistId(input)
        val request = HttpRequest.newBuilder(URI.create("https://www.youtube.com/playlist?list=$playlistId"))
            .timeout(Duration.ofSeconds(20))
            .header("Accept", "text/html")
            .header("User-Agent", USER_AGENT)
            .GET()
            .build()
        val response = http.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
        if (response.statusCode() !in 200..299) {
            throw IOException("YouTube gagal memuat playlist (HTTP ${response.statusCode()}).")
        }
        if (response.uri().host !in ALLOWED_HOSTS) {
            throw IOException("YouTube mengarahkan impor ke host yang tidak didukung.")
        }
        parsePublicYouTubePlaylist(playlistId, response.body())
    }

    internal fun parsePlaylistId(input: String): String {
        val uri = try {
            URI.create(input.trim())
        } catch (_: IllegalArgumentException) {
            throw IllegalArgumentException("Masukkan URL playlist YouTube publik yang valid.")
        }
        require(uri.scheme == "https" && uri.host in ALLOWED_HOSTS && uri.rawUserInfo == null) {
            "Masukkan URL playlist YouTube publik yang valid."
        }
        require(uri.path == "/playlist") { "URL YouTube harus mengarah ke playlist." }
        return uri.rawQuery.orEmpty().split('&')
            .mapNotNull { entry ->
                val parts = entry.split('=', limit = 2)
                if (parts.firstOrNull() == "list") parts.getOrNull(1) else null
            }
            .firstOrNull()
            ?.takeIf(PLAYLIST_ID::matches)
            ?: throw IllegalArgumentException("ID playlist YouTube tidak valid.")
    }

    private companion object {
        const val USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) RosavieDesktop/2.0"
        val ALLOWED_HOSTS = setOf("youtube.com", "www.youtube.com", "music.youtube.com")
        val PLAYLIST_ID = Regex("[A-Za-z0-9_-]{1,128}")
    }
}

internal fun parsePublicYouTubePlaylist(playlistId: String, html: String): PublicYouTubePlaylist {
    val markerIndex = html.indexOf("ytInitialData")
    if (markerIndex < 0) {
        throw IOException("Daftar lagu tidak tersedia. Playlist mungkin privat atau tidak dapat diakses.")
    }
    val objectStart = html.indexOf('{', markerIndex + "ytInitialData".length)
    if (objectStart < 0) throw IOException("Data playlist YouTube tidak valid.")
    val root = try {
        Json.parseToJsonElement(extractJsonObject(html, objectStart)).jsonObject
    } catch (_: IOException) {
        throw IOException("Data playlist YouTube tidak valid.")
    } catch (_: Exception) {
        throw IOException("Data playlist YouTube tidak valid.")
    }
    val name = root.findObject("playlistMetadataRenderer")?.string("title")
        ?.takeIf(String::isNotBlank) ?: "YouTube playlist"
    val tracks = root.collectPlaylistVideos()
        .mapNotNull(::parseVideo)
        .distinctBy(MusicTrack::videoId)
        .take(100)
    if (tracks.isEmpty()) {
        throw IOException("Daftar lagu tidak tersedia. Playlist mungkin privat, kosong, atau tidak dapat diakses.")
    }
    return PublicYouTubePlaylist(playlistId, name, tracks)
}

private fun extractJsonObject(source: String, start: Int): String {
    var depth = 0
    var inString = false
    var escaped = false
    for (index in start until source.length) {
        val char = source[index]
        if (inString) {
            if (escaped) escaped = false
            else if (char == '\\') escaped = true
            else if (char == '"') inString = false
        } else {
            when (char) {
                '"' -> inString = true
                '{' -> depth++
                '}' -> {
                    depth--
                    if (depth == 0) return source.substring(start, index + 1)
                }
            }
        }
    }
    throw IOException("Data playlist YouTube terpotong.")
}

private fun JsonObject.findObject(key: String): JsonObject? {
    this[key]?.let { if (it is JsonObject) return it }
    for (value in values) {
        when (value) {
            is JsonObject -> value.findObject(key)?.let { return it }
            is JsonArray -> value.forEach { element ->
                if (element is JsonObject) element.findObject(key)?.let { return it }
            }
            else -> Unit
        }
    }
    return null
}

private fun JsonObject.collectPlaylistVideos(): List<JsonObject> {
    val output = mutableListOf<JsonObject>()
    fun visit(element: JsonElement) {
        when (element) {
            is JsonObject -> {
                (element["playlistVideoRenderer"] as? JsonObject)?.let(output::add)
                element.values.forEach(::visit)
            }
            is JsonArray -> element.forEach(::visit)
            else -> Unit
        }
    }
    visit(this)
    return output
}

private fun parseVideo(renderer: JsonObject): MusicTrack? {
    val id = renderer.string("videoId")?.takeIf { VIDEO_ID.matches(it) } ?: return null
    val title = renderer.text("title")?.takeIf(String::isNotBlank) ?: return null
    val artist = renderer.text("shortBylineText") ?: renderer.text("longBylineText") ?: ""
    val duration = renderer.string("lengthSeconds")?.toIntOrNull()
    val thumbnail = renderer.findObject("thumbnail")?.get("thumbnails")
        ?.let { it as? JsonArray }
        ?.lastOrNull()
        ?.let { it as? JsonObject }
        ?.string("url")
    return MusicTrack(id, title, artist, duration, thumbnail)
}

private fun JsonObject.string(key: String): String? = (this[key] as? JsonPrimitive)?.contentOrNull

private fun JsonObject.text(key: String): String? {
    val element = this[key] ?: return null
    if (element is JsonPrimitive) return element.contentOrNull
    if (element is JsonObject) {
        element.string("simpleText")?.let { return it }
        return (element["runs"] as? JsonArray)
            ?.mapNotNull { (it as? JsonObject)?.string("text") }
            ?.joinToString("")
    }
    return null
}

private val VIDEO_ID = Regex("[A-Za-z0-9_-]{11}")

