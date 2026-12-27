package com.blueskyran.rosavie

import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

internal sealed interface PlaylistShareImportOutcome {
    data class Valid(val payload: SharedPlaylistPayload) : PlaylistShareImportOutcome
    data class Invalid(val message: String) : PlaylistShareImportOutcome
}

/**
 * Privacy-safe, offline per-playlist share codec.
 * Exports only explicit allowlisted metadata and playback IDs — never tokens,
 * local cover paths, listening history, or unselected library state.
 */
internal object PlaylistShareCodec {
    private val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
    }

    fun export(playlist: LocalMusicPlaylist): String {
        val safeTracks = playlist.tracks
            .filter { JamSafety.isVideoId(it.videoId) }
            .distinctBy { it.videoId }
            .take(FreeTierLimits.SHARE_MAX_TRACKS)
            .map { track ->
                SharedPlaylistTrack(
                    videoId = track.videoId,
                    title = track.title.trim().take(FreeTierLimits.SHARE_MAX_TRACK_TITLE_CHARS),
                    artist = track.artist.trim().take(FreeTierLimits.SHARE_MAX_ARTIST_CHARS),
                    durationSeconds = track.durationSeconds?.takeIf { it in 1..86_400 },
                    thumbnailUrl = track.thumbnailUrl?.takeIf(JamSafety::isAllowedYouTubeImage),
                )
            }
        val payload = SharedPlaylistPayload(
            schemaVersion = FreeTierLimits.SHARE_SCHEMA_VERSION,
            name = playlist.name.trim().ifBlank { "Playlist Rosavie" }.take(FreeTierLimits.SHARE_MAX_TITLE_CHARS),
            description = playlist.description.trim().take(FreeTierLimits.SHARE_MAX_DESCRIPTION_CHARS),
            tracks = safeTracks,
        )
        return json.encodeToString(payload)
    }

    fun import(raw: String): PlaylistShareImportOutcome {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) {
            return PlaylistShareImportOutcome.Invalid("Tempel kode/JSON playlist terlebih dahulu.")
        }
        if (trimmed.length > FreeTierLimits.SHARE_MAX_PAYLOAD_CHARS) {
            return PlaylistShareImportOutcome.Invalid("Data playlist terlalu besar (maksimal ${FreeTierLimits.SHARE_MAX_PAYLOAD_CHARS / 1000} KB).")
        }
        val parsed = try {
            json.decodeFromString(SharedPlaylistPayload.serializer(), trimmed)
        } catch (_: SerializationException) {
            return PlaylistShareImportOutcome.Invalid("Format playlist tidak valid.")
        } catch (_: IllegalArgumentException) {
            return PlaylistShareImportOutcome.Invalid("Format playlist tidak valid.")
        }

        if (parsed.schemaVersion != FreeTierLimits.SHARE_SCHEMA_VERSION) {
            return PlaylistShareImportOutcome.Invalid("Versi format playlist tidak didukung (${parsed.schemaVersion}).")
        }
        val name = parsed.name.trim()
        if (name.isEmpty()) {
            return PlaylistShareImportOutcome.Invalid("Nama playlist wajib diisi.")
        }
        if (name.length > FreeTierLimits.SHARE_MAX_TITLE_CHARS) {
            return PlaylistShareImportOutcome.Invalid("Nama playlist terlalu panjang.")
        }
        if (parsed.description.length > FreeTierLimits.SHARE_MAX_DESCRIPTION_CHARS) {
            return PlaylistShareImportOutcome.Invalid("Deskripsi playlist terlalu panjang.")
        }
        if (parsed.tracks.size > FreeTierLimits.SHARE_MAX_TRACKS) {
            return PlaylistShareImportOutcome.Invalid("Maksimal ${FreeTierLimits.SHARE_MAX_TRACKS} lagu per berbagi playlist.")
        }

        val sanitizedTracks = mutableListOf<SharedPlaylistTrack>()
        val seenIds = mutableSetOf<String>()
        for (track in parsed.tracks) {
            if (!JamSafety.isVideoId(track.videoId)) {
                return PlaylistShareImportOutcome.Invalid("ID lagu tidak valid: ${track.videoId.take(24)}")
            }
            if (!seenIds.add(track.videoId)) continue
            val title = track.title.trim()
            if (title.isEmpty() || title.length > FreeTierLimits.SHARE_MAX_TRACK_TITLE_CHARS) {
                return PlaylistShareImportOutcome.Invalid("Judul lagu tidak valid untuk ID ${track.videoId}.")
            }
            val artist = track.artist.trim().take(FreeTierLimits.SHARE_MAX_ARTIST_CHARS)
            val safeThumb = track.thumbnailUrl?.takeIf(JamSafety::isAllowedYouTubeImage)
            val safeDuration = track.durationSeconds?.takeIf { it in 1..86_400 }
            sanitizedTracks += SharedPlaylistTrack(
                videoId = track.videoId,
                title = title,
                artist = artist,
                durationSeconds = safeDuration,
                thumbnailUrl = safeThumb,
            )
        }

        return PlaylistShareImportOutcome.Valid(
            SharedPlaylistPayload(
                schemaVersion = FreeTierLimits.SHARE_SCHEMA_VERSION,
                name = name,
                description = parsed.description.trim(),
                tracks = sanitizedTracks,
            ),
        )
    }

    fun toMusicTracks(payload: SharedPlaylistPayload): List<MusicTrack> =
        payload.tracks.map { track ->
            MusicTrack(
                videoId = track.videoId,
                title = track.title,
                artist = track.artist,
                durationSeconds = track.durationSeconds,
                thumbnailUrl = track.thumbnailUrl,
            )
        }
}
