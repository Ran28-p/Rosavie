package com.blueskyran.rosavie

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.io.StringReader
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets
import java.time.Duration
import javax.swing.text.MutableAttributeSet
import javax.swing.text.html.HTML
import javax.swing.text.html.HTMLEditorKit
import javax.swing.text.html.parser.ParserDelegator

internal data class SpotifyTrack(
    val id: String,
    val name: String,
    val artist: String,
    val uri: String = "",
    val durationSeconds: Int? = null,
)

internal data class SpotifyPlaylist(
    val id: String,
    val name: String,
    val tracks: List<SpotifyTrack>,
)

internal class SpotifyPublicPlaylistClient {
    private val http = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(8))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build()

    suspend fun importPlaylist(input: String): SpotifyPlaylist = withContext(Dispatchers.IO) {
        val playlistId = parsePlaylistId(input)
        val uri = URI.create("$EMBED_BASE/$playlistId")
        val request = HttpRequest.newBuilder(uri)
            .timeout(Duration.ofSeconds(20))
            .header("Accept", "text/html")
            .header("User-Agent", USER_AGENT)
            .GET()
            .build()
        val response = http.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
        if (response.statusCode() !in 200..299) {
            throw IOException("Spotify embed gagal dimuat (HTTP ${response.statusCode()}).")
        }
        if (response.uri().host != "open.spotify.com") {
            throw IOException("Spotify mengarahkan impor ke host yang tidak didukung.")
        }
        parsePublicPlaylist(playlistId, response.body())
    }

    internal fun parsePlaylistId(input: String): String {
        val value = input.trim()
        if (value.startsWith("spotify:playlist:")) {
            return value.removePrefix("spotify:playlist:").takeIf(PLAYLIST_ID::matches)
                ?: throw IllegalArgumentException("URI playlist Spotify tidak valid.")
        }
        val uri = try {
            URI.create(value)
        } catch (_: IllegalArgumentException) {
            throw IllegalArgumentException("Masukkan URL playlist Spotify publik yang valid.")
        }
        require(uri.scheme == "https" && uri.host in ALLOWED_HOSTS) {
            "Masukkan URL playlist Spotify publik yang valid."
        }
        val segments = uri.path.orEmpty().split('/').filter(String::isNotBlank)
        val playlistIndex = segments.indexOf("playlist")
        require(playlistIndex >= 0) { "URL Spotify harus mengarah ke playlist." }
        return segments.getOrNull(playlistIndex + 1)?.takeIf(PLAYLIST_ID::matches)
            ?: throw IllegalArgumentException("ID playlist Spotify tidak valid.")
    }

    private companion object {
        const val EMBED_BASE = "https://open.spotify.com/embed/playlist"
        const val USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) RosavieDesktop/2.0"
        val ALLOWED_HOSTS = setOf("open.spotify.com", "www.open.spotify.com")
        val PLAYLIST_ID = Regex("[A-Za-z0-9]{1,64}")
    }
}

internal fun parsePublicPlaylist(playlistId: String, html: String): SpotifyPlaylist {
    val parser = SpotifyEmbedParser()
    ParserDelegator().parse(StringReader(html), parser, true)
    if (!parser.hasTrackList) {
        throw IOException("Spotify tidak menyediakan daftar lagu. Playlist mungkin privat atau tidak tersedia.")
    }
    return SpotifyPlaylist(
        id = playlistId,
        name = parser.playlistName?.takeIf(String::isNotBlank)
            ?.replace(Regex("""\s+-\s+Spotify.*$"""), "")
            ?.trim()
            ?.ifBlank { "Spotify playlist" }
            ?: "Spotify playlist",
        tracks = parser.tracks.take(100),
    )
}

private class SpotifyEmbedParser : HTMLEditorKit.ParserCallback() {
    private enum class Field { TITLE, NAME, ARTIST, DURATION }

    private data class TrackBuilder(
        val row: Int,
        val name: StringBuilder = StringBuilder(),
        val artist: StringBuilder = StringBuilder(),
        val duration: StringBuilder = StringBuilder(),
    )

    val tracks = mutableListOf<SpotifyTrack>()
    var playlistName: String? = null
        private set
    var hasTrackList = false
        private set

    private var currentTrack: TrackBuilder? = null
    private var field: Field? = null
    private var trackRow = -1

    override fun handleStartTag(tag: HTML.Tag, attributes: MutableAttributeSet, position: Int) {
        val testId = attributes.getAttribute("data-testid")?.toString()
        when {
            tag == HTML.Tag.TITLE -> field = Field.TITLE
            tag == HTML.Tag.OL && attributes.getAttribute("aria-label")?.toString() == "Track list" ->
                hasTrackList = true
            tag == HTML.Tag.LI && testId?.startsWith("tracklist-row-") == true -> {
                trackRow = testId.substringAfterLast('-').toIntOrNull() ?: tracks.size
                currentTrack = TrackBuilder(trackRow)
            }
            currentTrack != null && tag == HTML.Tag.H3 -> field = Field.NAME
            currentTrack != null && tag == HTML.Tag.H4 -> field = Field.ARTIST
            currentTrack != null && tag == HTML.Tag.DIV && testId == "duration-cell" -> field = Field.DURATION
        }
    }

    override fun handleText(data: CharArray, position: Int) {
        val text = String(data)
        when (field) {
            Field.TITLE -> playlistName = text
            Field.NAME -> currentTrack?.name?.append(text)
            Field.ARTIST -> currentTrack?.artist?.append(text)
            Field.DURATION -> currentTrack?.duration?.append(text)
            null -> Unit
        }
    }

    override fun handleEndTag(tag: HTML.Tag, position: Int) {
        when (tag) {
            HTML.Tag.TITLE -> field = null
            HTML.Tag.H3, HTML.Tag.H4, HTML.Tag.DIV -> field = null
            HTML.Tag.LI -> {
                currentTrack?.let(::addTrack)
                currentTrack = null
                field = null
            }
            else -> Unit
        }
    }

    private fun addTrack(track: TrackBuilder) {
        val name = track.name.toString().trim()
        if (name.isBlank()) return
        val artist = track.artist.toString().trim()
        tracks += SpotifyTrack(
            id = "${track.row}:$name:$artist",
            name = name,
            artist = artist,
            durationSeconds = parseDuration(track.duration.toString()),
        )
    }

    private fun parseDuration(value: String): Int? {
        val parts = value.trim().split(':')
        if (parts.size != 2) return null
        val minutes = parts[0].toIntOrNull() ?: return null
        val seconds = parts[1].toIntOrNull() ?: return null
        if (seconds !in 0..59) return null
        return minutes * 60 + seconds
    }
}
