package com.blueskyran.rosavie

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.IOException
import java.nio.charset.StandardCharsets
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption
import java.nio.channels.FileChannel

private const val LIBRARY_SCHEMA_VERSION = 2
private const val LEGACY_LIBRARY_SCHEMA_VERSION = 1
internal const val MAX_PLAY_EVENTS = 15_000
internal const val MAX_SEARCH_HISTORY = 50
private const val SEARCH_HISTORY_MAX_LENGTH = 200
private const val SEARCH_HISTORY_KEY_SEPARATOR = "\u0000"

internal enum class PlaybackEventType {
    STARTED,
    RESUMED,
    COMPLETED,
    SKIPPED,
    INTERRUPTED,
}

@Serializable
internal data class PlayEvent(
    val eventId: String,
    val type: PlaybackEventType,
    val track: MusicTrack,
    val timestampEpochMs: Long,
)

internal fun normalizeSearchQuery(query: String): String = query.trim().replace(Regex("\\s+"), " ")

internal fun searchHistoryKey(query: String): String = normalizeSearchQuery(query).lowercase() + SEARCH_HISTORY_KEY_SEPARATOR

internal fun boundedSearchHistory(values: List<String>): List<String> = values.asSequence()
    .map(::normalizeSearchQuery)
    .filter { it.isNotEmpty() && it.length <= SEARCH_HISTORY_MAX_LENGTH }
    .distinctBy(::searchHistoryKey)
    .take(MAX_SEARCH_HISTORY)
    .toList()

private val libraryJson = Json {
    encodeDefaults = true
    ignoreUnknownKeys = true
}

@Serializable
internal data class SessionLibraryState(
    val likedTracks: List<MusicTrack> = emptyList(),
    val recentTracks: List<MusicTrack> = emptyList(),
    val playlists: List<LocalMusicPlaylist> = emptyList(),
    val settings: Map<String, String> = emptyMap(),
    val playCounts: Map<String, Long> = emptyMap(),
    val playEvents: List<PlayEvent> = emptyList(),
    val searchHistory: List<String> = emptyList(),
    val lyricOffsetsMs: Map<String, Long> = emptyMap(),
    val lastQueue: List<MusicTrack> = emptyList(),
    val lastQueueIndex: Int = -1,
    val lastPositionMs: Long = 0L,
) {
    fun toggleLiked(track: MusicTrack): SessionLibraryState = copy(
        likedTracks = if (likedTracks.any { it.videoId == track.videoId }) {
            likedTracks.filterNot { it.videoId == track.videoId }
        } else {
            listOf(track) + likedTracks
        },
    )

    fun recordPlayed(track: MusicTrack): SessionLibraryState = copy(
        recentTracks = listOf(track) + recentTracks.filterNot { it.videoId == track.videoId },
        playCounts = playCounts + (track.videoId to ((playCounts[track.videoId] ?: 0L) + 1)),
    )

    fun recordPlaybackEvent(
        type: PlaybackEventType,
        track: MusicTrack,
        timestampEpochMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState {
        val event = PlayEvent(java.util.UUID.randomUUID().toString(), type, track, timestampEpochMs)
        val updatedEvents = (listOf(event) + playEvents).take(MAX_PLAY_EVENTS)
        return if (type == PlaybackEventType.STARTED) {
            copy(
                playEvents = updatedEvents,
                recentTracks = listOf(track) + recentTracks.filterNot { it.videoId == track.videoId },
                playCounts = playCounts + (track.videoId to ((playCounts[track.videoId] ?: 0L) + 1)),
            )
        } else {
            copy(playEvents = updatedEvents)
        }
    }

    fun recordSearch(query: String): SessionLibraryState {
        val normalized = normalizeSearchQuery(query)
        if (normalized.isEmpty() || normalized.length > SEARCH_HISTORY_MAX_LENGTH) return this
        return copy(searchHistory = boundedSearchHistory(listOf(normalized) + searchHistory))
    }

    fun removeSearch(query: String): SessionLibraryState = copy(
        searchHistory = searchHistory.filterNot { searchHistoryKey(it) == searchHistoryKey(query) },
    )

    fun clearSearchHistory(): SessionLibraryState = copy(searchHistory = emptyList())

    fun clearHistory(): SessionLibraryState = copy(
        recentTracks = emptyList(),
        playCounts = emptyMap(),
        playEvents = emptyList(),
    )

    fun createPlaylist(
        id: String,
        name: String,
        description: String = "",
        customCoverPath: String? = null,
        initialTracks: List<MusicTrack> = emptyList(),
        nowMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState {
        val trimmedName = name.trim()
        require(trimmedName.isNotEmpty()) { "Nama playlist wajib diisi." }
        val playlist = LocalMusicPlaylist(
            id = id,
            name = trimmedName,
            tracks = initialTracks.distinctBy(MusicTrack::videoId),
            description = description.trim(),
            customCoverPath = customCoverPath?.takeIf(String::isNotBlank),
            createdAtEpochMs = nowMs,
            updatedAtEpochMs = nowMs,
        )
        return copy(playlists = listOf(playlist) + playlists.filterNot { it.id == id })
    }

    fun updatePlaylistDetails(
        playlistId: String,
        name: String,
        description: String,
        customCoverPath: String?,
        nowMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState {
        val trimmedName = name.trim()
        require(trimmedName.isNotEmpty()) { "Nama playlist wajib diisi." }
        return copy(
            playlists = playlists.map { playlist ->
                if (playlist.id == playlistId) {
                    playlist.copy(
                        name = trimmedName,
                        description = description.trim(),
                        customCoverPath = customCoverPath?.takeIf(String::isNotBlank),
                        updatedAtEpochMs = nowMs,
                    )
                } else {
                    playlist
                }
            },
        )
    }

    fun toggleTrackInPlaylist(
        playlistId: String,
        track: MusicTrack,
        nowMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState = copy(
        playlists = playlists.map { playlist ->
            if (playlist.id != playlistId) {
                playlist
            } else {
                val exists = playlist.tracks.any { it.videoId == track.videoId }
                val updatedTracks = if (exists) {
                    playlist.tracks.filterNot { it.videoId == track.videoId }
                } else {
                    playlist.tracks + track
                }
                playlist.copy(tracks = updatedTracks, updatedAtEpochMs = nowMs)
            }
        },
    )

    fun addTrackToPlaylist(
        playlistId: String,
        track: MusicTrack,
        nowMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState = copy(
        playlists = playlists.map { playlist ->
            if (playlist.id != playlistId || playlist.tracks.any { it.videoId == track.videoId }) {
                playlist
            } else {
                playlist.copy(tracks = playlist.tracks + track, updatedAtEpochMs = nowMs)
            }
        },
    )

    fun removeTrackFromPlaylist(
        playlistId: String,
        index: Int,
        nowMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState = copy(
        playlists = playlists.map { playlist ->
            if (playlist.id != playlistId || index !in playlist.tracks.indices) {
                playlist
            } else {
                val updatedTracks = playlist.tracks.toMutableList().apply { removeAt(index) }
                playlist.copy(tracks = updatedTracks, updatedAtEpochMs = nowMs)
            }
        },
    )

    fun moveTrackInPlaylist(
        playlistId: String,
        fromIndex: Int,
        toIndex: Int,
        nowMs: Long = System.currentTimeMillis(),
    ): SessionLibraryState = copy(
        playlists = playlists.map { playlist ->
            if (
                playlist.id != playlistId ||
                fromIndex == toIndex ||
                fromIndex !in playlist.tracks.indices ||
                toIndex !in playlist.tracks.indices
            ) {
                playlist
            } else {
                val updatedTracks = playlist.tracks.toMutableList()
                val moved = updatedTracks.removeAt(fromIndex)
                updatedTracks.add(toIndex, moved)
                playlist.copy(tracks = updatedTracks, updatedAtEpochMs = nowMs)
            }
        },
    )
}

@Serializable
internal data class LocalMusicPlaylist(
    val id: String,
    val name: String,
    val tracks: List<MusicTrack> = emptyList(),
    val description: String = "",
    val customCoverPath: String? = null,
    val createdAtEpochMs: Long = 0L,
    val updatedAtEpochMs: Long = 0L,
)

@Serializable
private data class LibraryDocument(
    val schemaVersion: Int = LIBRARY_SCHEMA_VERSION,
    val state: SessionLibraryState = SessionLibraryState(),
)

internal class SessionLibrary(
    private val path: Path = defaultPath(),
) {
    private val lock = Any()
    private val mutableStorageError = MutableStateFlow<String?>(null)
    private var persistenceEnabled = true
    private val mutableState = MutableStateFlow(loadState())

    val state: StateFlow<SessionLibraryState> = mutableState
    val storageError: StateFlow<String?> = mutableStorageError
    val storageLocation: Path
        get() = path

    fun toggleLiked(track: MusicTrack) {
        update { it.toggleLiked(track) }
    }

    fun recordPlayed(track: MusicTrack) {
        update { it.recordPlayed(track) }
    }

    fun recordPlaybackEvent(type: PlaybackEventType, track: MusicTrack, timestampEpochMs: Long = System.currentTimeMillis()) {
        update { it.recordPlaybackEvent(type, track, timestampEpochMs) }
    }

    fun recordSearch(query: String) {
        update { it.recordSearch(query) }
    }

    fun removeSearch(query: String) {
        update { it.removeSearch(query) }
    }

    fun clearSearchHistory() {
        update(SessionLibraryState::clearSearchHistory)
    }

    fun savePlaylist(playlist: LocalMusicPlaylist) {
        update { current ->
            current.copy(playlists = listOf(playlist) + current.playlists.filterNot { it.id == playlist.id })
        }
    }

    fun createPlaylist(
        name: String,
        description: String = "",
        customCoverPath: String? = null,
        initialTracks: List<MusicTrack> = emptyList(),
    ): String {
        val id = java.util.UUID.randomUUID().toString()
        update { current ->
            current.createPlaylist(
                id = id,
                name = name,
                description = description,
                customCoverPath = customCoverPath,
                initialTracks = initialTracks,
            )
        }
        return id
    }

    fun updatePlaylistDetails(
        playlistId: String,
        name: String,
        description: String,
        customCoverPath: String?,
    ) {
        update { current ->
            current.updatePlaylistDetails(playlistId, name, description, customCoverPath)
        }
    }

    fun toggleTrackInPlaylist(playlistId: String, track: MusicTrack) {
        update { current -> current.toggleTrackInPlaylist(playlistId, track) }
    }

    fun addTrackToPlaylist(playlistId: String, track: MusicTrack) {
        update { current -> current.addTrackToPlaylist(playlistId, track) }
    }

    fun removeTrackFromPlaylist(playlistId: String, index: Int) {
        update { current -> current.removeTrackFromPlaylist(playlistId, index) }
    }

    fun moveTrackInPlaylist(playlistId: String, fromIndex: Int, toIndex: Int) {
        update { current -> current.moveTrackInPlaylist(playlistId, fromIndex, toIndex) }
    }

    fun removePlaylist(playlistId: String) {
        update { current -> current.copy(playlists = current.playlists.filterNot { it.id == playlistId }) }
    }

    fun setSetting(key: String, value: String) {
        update { current -> current.copy(settings = current.settings + (key to value)) }
    }

    fun setSettings(settings: Map<String, String>) {
        update { current -> current.copy(settings = current.settings + settings) }
    }

    fun setLyricOffset(videoId: String, offsetMs: Long) {
        if (videoId.isBlank()) return
        val clamped = offsetMs.coerceIn(-30_000L, 30_000L)
        update { current ->
            val next = if (clamped == 0L) {
                current.lyricOffsetsMs - videoId
            } else {
                current.lyricOffsetsMs + (videoId to clamped)
            }
            current.copy(lyricOffsetsMs = next)
        }
    }

    fun saveLastQueue(queue: List<MusicTrack>, index: Int, positionMs: Long) {
        val safeQueue = queue.take(200)
        val safeIndex = if (index in safeQueue.indices) index else -1
        val safePosition = positionMs.coerceAtLeast(0L)
        update { current ->
            if (current.lastQueue == safeQueue &&
                current.lastQueueIndex == safeIndex &&
                current.lastPositionMs == safePosition
            ) {
                current
            } else {
                current.copy(
                    lastQueue = safeQueue,
                    lastQueueIndex = safeIndex,
                    lastPositionMs = safePosition,
                )
            }
        }
    }

    fun clearHistory() {
        update(SessionLibraryState::clearHistory)
    }

    fun replaceState(state: SessionLibraryState) {
        update { state }
    }

    fun exportBackup(destination: Path) {
        synchronized(lock) {
            writeDocument(LibraryDocument(state = mutableState.value), destination)
        }
    }

    fun importBackup(source: Path) {
        synchronized(lock) {
            val document = readDocument(source)
            if (Files.isRegularFile(path)) {
                createSnapshot("before-import")
            }
            writeDocument(document, path)
            persistenceEnabled = true
            mutableState.value = document.state
            mutableStorageError.value = null
        }
    }

    private fun update(transform: (SessionLibraryState) -> SessionLibraryState) {
        synchronized(lock) {
            val updated = transform(mutableState.value)
            if (persistenceEnabled) {
                try {
                    writeState(updated)
                    mutableStorageError.value = null
                } catch (failure: IOException) {
                    mutableStorageError.value = failure.message ?: "Data pustaka gagal disimpan."
                } catch (failure: SerializationException) {
                    mutableStorageError.value = failure.message ?: "Data pustaka gagal diserialisasi."
                }
            }
            mutableState.value = updated
        }
    }

    private fun loadState(): SessionLibraryState {
        if (!Files.exists(path)) return SessionLibraryState()
        return try {
            readDocument(path).state
        } catch (failure: IOException) {
            recoverFromBackup(failure)
        } catch (failure: SerializationException) {
            recoverFromBackup(failure)
        }
    }

    private fun recoverFromBackup(failure: Exception): SessionLibraryState {
        val backup = path.resolveSibling("${path.fileName}.bak")
        if (Files.isRegularFile(backup)) {
            try {
                val recovered = readDocument(backup)
                val damaged = path.resolveSibling("${path.fileName}.damaged-${System.currentTimeMillis()}")
                Files.move(path, damaged, StandardCopyOption.REPLACE_EXISTING)
                writeDocument(recovered, path)
                return recovered.state
            } catch (_: Exception) {
                // Keep the unreadable primary untouched when the backup is also invalid.
            }
        }
        persistenceEnabled = false
        mutableStorageError.value = failure.message ?: "Data pustaka gagal dibaca."
        return SessionLibraryState()
    }

    private fun writeState(state: SessionLibraryState) {
        writeDocument(LibraryDocument(state = state), path)
    }

    private fun readDocument(source: Path): LibraryDocument {
        if (!Files.isRegularFile(source)) throw IOException("File backup tidak ditemukan atau bukan file biasa.")
        val document = libraryJson.decodeFromString<LibraryDocument>(Files.readString(source, StandardCharsets.UTF_8))
        if (document.schemaVersion !in LEGACY_LIBRARY_SCHEMA_VERSION..LIBRARY_SCHEMA_VERSION) {
            throw IOException("Versi data pustaka tidak didukung: ${document.schemaVersion}.")
        }
        return document.copy(
            schemaVersion = LIBRARY_SCHEMA_VERSION,
            state = document.state.copy(
                playEvents = document.state.playEvents.take(MAX_PLAY_EVENTS),
                searchHistory = boundedSearchHistory(document.state.searchHistory),
            ),
        )
    }

    private fun writeDocument(document: LibraryDocument, destination: Path) {
        Files.createDirectories(destination.toAbsolutePath().parent)
        val temp = destination.resolveSibling("${destination.fileName}.tmp")
        val backup = destination.resolveSibling("${destination.fileName}.bak")
        try {
            val jsonText = libraryJson.encodeToString(document)
            Files.writeString(temp, jsonText, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)
            FileChannel.open(temp, StandardOpenOption.WRITE).use { channel -> channel.force(true) }
            if (Files.isRegularFile(destination)) {
                Files.copy(destination, backup, StandardCopyOption.REPLACE_EXISTING)
                FileChannel.open(backup, StandardOpenOption.WRITE).use { channel -> channel.force(true) }
            }
            try {
                Files.move(temp, destination, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(temp, destination, StandardCopyOption.REPLACE_EXISTING)
            }
        } catch (failure: IOException) {
            try {
                Files.deleteIfExists(temp)
            } catch (cleanupFailure: IOException) {
                failure.addSuppressed(cleanupFailure)
            }
            throw IOException("Data pustaka gagal disimpan: ${failure.message ?: "kesalahan file"}", failure)
        }
    }

    private fun createSnapshot(prefix: String) {
        val directory = path.toAbsolutePath().parent
        val snapshot = directory.resolve("${path.fileName}.$prefix-${System.currentTimeMillis()}.json")
        Files.copy(path, snapshot, StandardCopyOption.REPLACE_EXISTING)
        val snapshots = Files.list(directory).use { files ->
            files.filter { candidate -> candidate.fileName.toString().startsWith("${path.fileName}.$prefix-") }
                .sorted(compareBy { it.fileName.toString() })
                .toList()
        }
        snapshots.dropLast(3).forEach(Files::deleteIfExists)
    }

    private companion object {
        fun defaultPath(): Path = Path.of(
            System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"),
        ).resolve("Rosavie").resolve("library.json")
    }
}
