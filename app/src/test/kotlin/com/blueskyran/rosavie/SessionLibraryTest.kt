package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import java.nio.file.Files

class SessionLibraryTest {
    private val first = MusicTrack("one", "First", "Artist", 180, null)
    private val updatedFirst = first.copy(title = "First (updated)")
    private val second = MusicTrack("two", "Second", "Artist", 200, null)

    @Test
    fun togglesLikedTrackByVideoId() {
        val liked = SessionLibraryState().toggleLiked(first).toggleLiked(second)
        val removed = liked.toggleLiked(updatedFirst)

        assertEquals(listOf(second), removed.likedTracks)
    }

    @Test
    fun movesMostRecentTrackToFrontWithoutDuplicates() {
        val recent = SessionLibraryState()
            .recordPlayed(first)
            .recordPlayed(second)
            .recordPlayed(updatedFirst)

        assertEquals(listOf(updatedFirst, second), recent.recentTracks)
    }

    @Test
    fun recordsBoundedTypedPlaybackEventsAndProjectsStartedTracksToRecentHistory() {
        val state = SessionLibraryState()
            .recordPlaybackEvent(PlaybackEventType.STARTED, first, 100L)
            .recordPlaybackEvent(PlaybackEventType.RESUMED, first, 200L)
            .recordPlaybackEvent(PlaybackEventType.COMPLETED, first, 300L)

        assertEquals(listOf(first), state.recentTracks)
        assertEquals(1L, state.playCounts[first.videoId])
        assertEquals(listOf(PlaybackEventType.COMPLETED, PlaybackEventType.RESUMED, PlaybackEventType.STARTED), state.playEvents.map { it.type })
    }

    @Test
    fun normalizesDeduplicatesAndClearsSearchHistory() {
        val state = SessionLibraryState()
            .recordSearch("  New   Song ")
            .recordSearch("new song")
            .recordSearch("Artist")

        assertEquals(listOf("Artist", "new song"), state.searchHistory)
        assertEquals(listOf("new song"), state.removeSearch(" artist ").searchHistory)
        assertTrue(state.clearSearchHistory().searchHistory.isEmpty())
    }

    @Test
    fun keepsSearchHistoryBounded() {
        val history = (0..MAX_SEARCH_HISTORY + 10).fold(SessionLibraryState()) { state, index ->
            state.recordSearch("query-$index")
        }.searchHistory
        assertEquals(MAX_SEARCH_HISTORY, history.size)
    }

    @Test
    fun persistsLibraryAcrossInstances() {
        val directory = Files.createTempDirectory("rosavie-library-test")
        val path = directory.resolve("library.json")
        val playlist = LocalMusicPlaylist("mix", "Mix", listOf(first, second))
        try {
            val library = SessionLibrary(path)
            library.toggleLiked(first)
            library.recordPlayed(second)
            library.savePlaylist(playlist)
            library.setSetting("island.enabled", "true")

            val reopened = SessionLibrary(path)

            assertEquals(listOf(first), reopened.state.value.likedTracks)
            assertEquals(listOf(second), reopened.state.value.recentTracks)
            assertEquals(listOf(playlist), reopened.state.value.playlists)
            assertEquals("true", reopened.state.value.settings["island.enabled"])
            assertEquals(null, reopened.storageError.value)
        } finally {
            Files.deleteIfExists(path)
            Files.deleteIfExists(directory.resolve("library.json.tmp"))
            Files.list(directory).use { files -> files.forEach { Files.deleteIfExists(it) } }
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun doesNotOverwriteUnreadableLibraryFile() {
        val directory = Files.createTempDirectory("rosavie-library-corrupt-test")
        val path = directory.resolve("library.json")
        val originalBytes = "{not-json".toByteArray()
        try {
            Files.write(path, originalBytes)
            val library = SessionLibrary(path)

            assertNotNull(library.storageError.value)
            library.toggleLiked(first)

            assertContentEquals(originalBytes, Files.readAllBytes(path))
        } finally {
            Files.deleteIfExists(path)
            Files.deleteIfExists(directory.resolve("library.json.tmp"))
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun exportsAndRestoresVersionedBackup() {
        val directory = Files.createTempDirectory("rosavie-library-backup-test")
        val sourcePath = directory.resolve("source.json")
        val backupPath = directory.resolve("backup.json")
        val restoredPath = directory.resolve("restored.json")
        try {
            val source = SessionLibrary(sourcePath)
            source.toggleLiked(first)
            source.recordPlayed(second)
            source.savePlaylist(LocalMusicPlaylist("playlist", "Saved", listOf(first)))
            source.exportBackup(backupPath)

            val restored = SessionLibrary(restoredPath)
            restored.importBackup(backupPath)

            assertEquals(source.state.value, restored.state.value)
            assertEquals(source.state.value, SessionLibrary(restoredPath).state.value)
        } finally {
            Files.deleteIfExists(sourcePath)
            Files.deleteIfExists(backupPath)
            Files.deleteIfExists(restoredPath)
            Files.deleteIfExists(sourcePath.resolveSibling("${sourcePath.fileName}.tmp"))
            Files.deleteIfExists(backupPath.resolveSibling("${backupPath.fileName}.tmp"))
            Files.deleteIfExists(restoredPath.resolveSibling("${restoredPath.fileName}.tmp"))
            Files.list(directory).use { files -> files.forEach { Files.deleteIfExists(it) } }
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun recoversFromBackupWhileRetainingDamagedPrimaryFile() {
        val directory = Files.createTempDirectory("rosavie-library-recovery-test")
        val path = directory.resolve("library.json")
        val backup = path.resolveSibling("${path.fileName}.bak")
        try {
            val library = SessionLibrary(path)
            library.toggleLiked(first)
            library.toggleLiked(second)
            Files.writeString(path, "{broken")

            val reopened = SessionLibrary(path)

            assertEquals(listOf(first), reopened.state.value.likedTracks)
            assertEquals(null, reopened.storageError.value)
            assertTrue(Files.isRegularFile(backup))
            assertTrue(Files.list(directory).use { files ->
                files.anyMatch { candidate -> candidate.fileName.toString().startsWith("library.json.damaged-") }
            })
        } finally {
            Files.list(directory).use { files -> files.forEach { Files.deleteIfExists(it) } }
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun snapshotsCurrentLibraryBeforeImportAndRetainsThreeNewestSnapshots() {
        val directory = Files.createTempDirectory("rosavie-library-import-snapshot-test")
        val path = directory.resolve("library.json")
        val source = directory.resolve("backup-source.json")
        try {
            val library = SessionLibrary(path)
            library.toggleLiked(first)
            val imported = SessionLibrary(source)
            imported.toggleLiked(second)
            imported.exportBackup(source)

            repeat(4) {
                library.importBackup(source)
                Thread.sleep(2)
            }

            val snapshots = Files.list(directory).use { files ->
                files.filter { candidate -> candidate.fileName.toString().startsWith("library.json.before-import-") }.toList()
            }
            assertEquals(3, snapshots.size)
            assertEquals(listOf(second), library.state.value.likedTracks)
        } finally {
            Files.list(directory).use { files -> files.forEach { Files.deleteIfExists(it) } }
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun createsEditsReordersAndPersistsPlaylistWithMetadata() {
        val directory = Files.createTempDirectory("rosavie-playlist-crud-test")
        val path = directory.resolve("library.json")
        val trackOne = MusicTrack("v1", "Song One", "Artist A", 215, "https://example.com/1.jpg")
        val trackTwo = MusicTrack("v2", "Song Two", "Artist B", 185, "https://example.com/2.jpg")
        try {
            val library = SessionLibrary(path)
            val id = library.createPlaylist(
                name = "Malam Tenang",
                description = "Lagu santai",
                customCoverPath = "cover.png",
                initialTracks = listOf(trackOne),
            )
            library.toggleTrackInPlaylist(id, trackTwo)
            library.moveTrackInPlaylist(id, 1, 0)
            library.updatePlaylistDetails(id, "Malam Syahdu", "Update deskripsi", null)

            val reopened = SessionLibrary(path)
            val playlist = reopened.state.value.playlists.single { it.id == id }
            assertEquals("Malam Syahdu", playlist.name)
            assertEquals("Update deskripsi", playlist.description)
            assertEquals(null, playlist.customCoverPath)
            assertEquals(listOf(trackTwo, trackOne), playlist.tracks)

            reopened.removeTrackFromPlaylist(id, 0)
            assertEquals(listOf(trackOne), reopened.state.value.playlists.single { it.id == id }.tracks)

            reopened.removePlaylist(id)
            assertTrue(reopened.state.value.playlists.none { it.id == id })
            assertTrue(SessionLibrary(path).state.value.playlists.none { it.id == id })
        } finally {
            Files.deleteIfExists(path)
            Files.deleteIfExists(directory.resolve("library.json.tmp"))
            Files.list(directory).use { files -> files.forEach { Files.deleteIfExists(it) } }
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun mergeLibraryStatesKeepsNewerPlaylistVersion() {
        val older = LocalMusicPlaylist("p1", "Lama", listOf(first), updatedAtEpochMs = 100L)
        val newer = LocalMusicPlaylist("p1", "Baru", listOf(first, second), updatedAtEpochMs = 200L)
        val merged = mergeLibraryStates(
            local = SessionLibraryState(playlists = listOf(older)),
            cloud = SessionLibraryState(playlists = listOf(newer)),
        )
        assertEquals(listOf(newer), merged.playlists)
    }
}
