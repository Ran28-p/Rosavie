package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalScrollbarStyle
import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.automirrored.filled.PlaylistPlay
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.WindowScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import java.io.IOException
import javax.swing.JFileChooser
import javax.swing.filechooser.FileNameExtensionFilter

private fun parseIslandWidth(raw: String?): Int =
    raw?.toIntOrNull()?.coerceIn(380, 620) ?: 420

private fun parseIslandPosition(raw: String?): String =
    raw?.takeIf { it in setOf("CENTER", "LEFT", "RIGHT") } ?: "CENTER"

@Composable
internal fun WindowScope.RosavieApp(
    isMaximized: Boolean = false,
    onMinimize: () -> Unit = {},
    onToggleMaximize: () -> Unit = {},
    onCloseWindow: () -> Unit = {},
    sessionLibraryOverride: SessionLibrary? = null,
) {
    WithRosavieImageLoader {
        RosavieTheme {
            var page by remember { mutableStateOf(AppPage.HOME) }
            var query by remember { mutableStateOf("") }
            var results by remember { mutableStateOf<List<MusicSearchResult>>(emptyList()) }
            var homeSections by remember { mutableStateOf<List<HomeMusicSection>>(emptyList()) }
            var homeLoading by remember { mutableStateOf(true) }
            var homeError by remember { mutableStateOf<String?>(null) }
            var homeRequest by remember { mutableStateOf(0) }
            var searchCategory by remember { mutableStateOf(MusicSearchCategory.SONGS) }
            var resultHeading by remember { mutableStateOf<String?>(null) }
            var searchRequest by remember { mutableStateOf(0) }
            var searching by remember { mutableStateOf(false) }
            var error by remember { mutableStateOf<String?>(null) }
            val repository = remember { YouTubeMusicRepository() }
            val spotify = remember { SpotifyPublicPlaylistClient() }
            val scope = rememberCoroutineScope()
            val sessionLibrary = remember(sessionLibraryOverride) {
                sessionLibraryOverride ?: SessionLibrary()
            }
            val sessionLibraryState by sessionLibrary.state.collectAsState()
            val libraryStorageError by sessionLibrary.storageError.collectAsState()
            val preferredLyricsSource = sessionLibraryState.settings["lyrics.source"] ?: "BetterLyrics"
            val playback = remember(scope, sessionLibrary) {
                MusicPlayback(scope, preferredLyricsSource) { type, track ->
                    sessionLibrary.recordPlaybackEvent(type, track)
                }
            }
            val playbackState by playback.state.collectAsState()
            val rovieVoiceEnabled = sessionLibraryState.settings["rovie.voice.enabled"] == "true"
            val rovieVoice = remember(playback) {
                RovieVoiceService(
                    executeCommand = { command ->
                        when (command) {
                            RovieCommand.PLAY -> {
                                if (!playback.state.value.isPlaying) playback.togglePlayback()
                                "Baik, pemutaran dilanjutkan."
                            }
                            RovieCommand.PAUSE -> {
                                if (playback.state.value.isPlaying) playback.togglePlayback()
                                "Baik, pemutaran dijeda."
                            }
                            RovieCommand.NEXT -> {
                                playback.next()
                                "Memutar lagu berikutnya."
                            }
                            RovieCommand.PREVIOUS -> {
                                playback.previous()
                                "Memutar lagu sebelumnya."
                            }
                            RovieCommand.OPEN_NOW_PLAYING -> {
                                page = AppPage.NOW_PLAYING
                                "Membuka pemutar."
                            }
                            RovieCommand.UNKNOWN -> null
                        }
                    },
                )
            }
            val rovieVoiceState by rovieVoice.state.collectAsState()

            LaunchedEffect(rovieVoiceEnabled) {
                if (rovieVoiceEnabled) rovieVoice.start(scope) else rovieVoice.stop()
            }
            DisposableEffect(rovieVoice) {
                onDispose { rovieVoice.stop() }
            }

            val persistedIslandEnabled = sessionLibraryState.settings["island.enabled"] == "true"
            val persistedIslandLyricsVisible = sessionLibraryState.settings["island.lyricsVisible"] == "true"
            val persistedIslandWidth = parseIslandWidth(sessionLibraryState.settings["island.width"])
            val persistedIslandPosition = parseIslandPosition(sessionLibraryState.settings["island.position"])

            var islandEnabled by remember { mutableStateOf(persistedIslandEnabled) }
            var islandLyricsVisible by remember { mutableStateOf(persistedIslandLyricsVisible) }
            var islandWidth by remember { mutableStateOf(persistedIslandWidth) }
            var islandPosition by remember { mutableStateOf(persistedIslandPosition) }

            LaunchedEffect(sessionLibraryState.settings) {
                islandEnabled = persistedIslandEnabled
                islandLyricsVisible = persistedIslandLyricsVisible
                islandWidth = persistedIslandWidth
                islandPosition = persistedIslandPosition
            }

            var settingsMessage by remember { mutableStateOf<String?>(null) }
            var settingsError by remember { mutableStateOf<String?>(null) }
            val island = remember(playback) {
                DynamicIslandOverlay(
                    onTogglePlayback = playback::togglePlayback,
                    onPrevious = playback::previous,
                    onNext = playback::next,
                    onToggleLyrics = { islandLyricsVisible = !islandLyricsVisible },
                    onOpenNowPlaying = { page = AppPage.NOW_PLAYING },
                )
            }
            var spotifyPlaylistUrl by remember { mutableStateOf("") }
            var spotifyPlaylist by remember { mutableStateOf<SpotifyPlaylist?>(null) }
            var spotifyMatches by remember { mutableStateOf<List<SpotifyTrackMatch>>(emptyList()) }
            var spotifyProgress by remember { mutableStateOf<String?>(null) }
            var spotifyBusy by remember { mutableStateOf(false) }
            var spotifyMessage by remember { mutableStateOf<String?>(null) }
            var spotifyError by remember { mutableStateOf<String?>(null) }
            var user by remember { mutableStateOf<RosavieUser?>(null) }
            var syncStatus by remember { mutableStateOf("Mode Lokal") }
            val firebase = remember { FirebaseSync(FirebaseSync.loadConfig()) }
            DisposableEffect(firebase) {
                onDispose { firebase.close() }
            }
            var selectedPlaylistId by remember { mutableStateOf<String?>(null) }
            var playlistDialogState by remember { mutableStateOf<PlaylistDialogState?>(null) }
            var playlistToDelete by remember { mutableStateOf<LocalMusicPlaylist?>(null) }
            var lastSyncedState by remember { mutableStateOf<SessionLibraryState?>(null) }
            var queueDrawerOpen by remember { mutableStateOf(false) }
            var searchActive by remember { mutableStateOf(false) }

            LaunchedEffect(user, sessionLibraryState) {
                val activeUser = user ?: return@LaunchedEffect
                val syncableState = sessionLibraryState.copy(playEvents = emptyList())
                if (lastSyncedState == syncableState) return@LaunchedEffect
                kotlinx.coroutines.delay(500)
                syncStatus = "Menyinkronkan…"
                try {
                    val refreshed = firebase.push(activeUser, syncableState)
                    if (refreshed != activeUser) user = refreshed
                    lastSyncedState = syncableState
                    syncStatus = "Tersinkronisasi"
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Exception) {
                    syncStatus = "Gagal sinkronisasi"
                }
            }

            DisposableEffect(playback) {
                onDispose { playback.close() }
            }
            DisposableEffect(island) {
                onDispose { island.close() }
            }
            LaunchedEffect(islandEnabled) {
                if (sessionLibrary.state.value.settings["island.enabled"] != islandEnabled.toString()) {
                    sessionLibrary.setSetting("island.enabled", islandEnabled.toString())
                }
            }
            LaunchedEffect(islandLyricsVisible) {
                if (sessionLibrary.state.value.settings["island.lyricsVisible"] != islandLyricsVisible.toString()) {
                    sessionLibrary.setSetting("island.lyricsVisible", islandLyricsVisible.toString())
                }
            }
            LaunchedEffect(islandWidth) {
                if (sessionLibrary.state.value.settings["island.width"] != islandWidth.toString()) {
                    sessionLibrary.setSetting("island.width", islandWidth.toString())
                }
            }
            LaunchedEffect(islandPosition) {
                if (sessionLibrary.state.value.settings["island.position"] != islandPosition) {
                    sessionLibrary.setSetting("island.position", islandPosition)
                }
            }
            LaunchedEffect(islandWidth, islandPosition) {
                island.setAppearance(islandWidth, islandPosition)
            }
            LaunchedEffect(preferredLyricsSource) {
                playback.setPreferredLyricsSource(preferredLyricsSource)
            }
            val activeLyricIndex = playbackState.lyrics.lines.indexOfLast { it.startMs <= playbackState.positionMs }
            LaunchedEffect(
                islandEnabled,
                islandLyricsVisible,
                playbackState.current,
                playbackState.isLoading,
                playbackState.isPlaying,
                playbackState.error,
                playbackState.lyrics,
                activeLyricIndex,
            ) {
                if (islandEnabled) island.update(playbackState, islandLyricsVisible) else island.hide()
            }

            fun runSpotifyAction(action: suspend () -> Unit) {
                if (spotifyBusy) return
                spotifyBusy = true
                spotifyError = null
                scope.launch {
                    try {
                        action()
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: Exception) {
                        spotifyError = failure.message ?: "Spotify request failed."
                    } finally {
                        spotifyBusy = false
                        spotifyProgress = null
                    }
                }
            }

            fun clearSearchToHome() {
                searchRequest += 1
                query = ""
                results = emptyList()
                resultHeading = null
                error = null
                searching = false
                searchActive = false
                page = AppPage.HOME
            }

            fun searchSongs(category: MusicSearchCategory = searchCategory, queryOverride: String? = null) {
                searchCategory = category
                page = AppPage.HOME
                resultHeading = null
                val request = searchRequest + 1
                searchRequest = request
                val requestedQuery = queryOverride ?: query
                if (queryOverride != null) query = queryOverride
                if (requestedQuery.isBlank()) {
                    results = emptyList()
                    error = null
                    searching = false
                    searchActive = false
                    return
                }
                searchActive = true
                val searchQuery = requestedQuery
                searching = true
                error = null
                scope.launch {
                    try {
                        val searchResults = repository.search(searchQuery, category)
                        if (request == searchRequest) {
                            sessionLibrary.recordSearch(searchQuery)
                            results = searchResults
                        }
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: Exception) {
                        if (request == searchRequest) {
                            results = emptyList()
                            error = failure.message ?: "Pencarian YouTube Music gagal."
                        }
                    } finally {
                        if (request == searchRequest) searching = false
                    }
                }
            }

            LaunchedEffect(query) {
                if (query.isBlank()) {
                    if (resultHeading == null) {
                        results = emptyList()
                        error = null
                        searching = false
                        searchActive = false
                    }
                } else {
                    kotlinx.coroutines.delay(450)
                    searchSongs(searchCategory)
                }
            }

            fun loadHome() {
                val request = homeRequest + 1
                homeRequest = request
                homeLoading = true
                homeError = null
                scope.launch {
                    try {
                        val sections = repository.homeSections()
                        if (request == homeRequest) homeSections = sections
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: Exception) {
                        if (request == homeRequest) {
                            homeSections = emptyList()
                            homeError = failure.message ?: "Rekomendasi YouTube Music gagal dimuat."
                        }
                    } finally {
                        if (request == homeRequest) homeLoading = false
                    }
                }
            }

            fun chooseBackupFile(export: Boolean) {
                val chooser = JFileChooser().apply {
                    dialogTitle = if (export) "Ekspor cadangan ${RosavieBranding.DISPLAY_NAME}" else "Pulihkan cadangan ${RosavieBranding.DISPLAY_NAME}"
                    if (export) selectedFile = java.io.File("rosavie-library.json")
                }
                val result = if (export) chooser.showSaveDialog(null) else chooser.showOpenDialog(null)
                if (result != JFileChooser.APPROVE_OPTION) return
                val selectedPath = chooser.selectedFile.toPath()
                settingsMessage = null
                settingsError = null
                scope.launch {
                    try {
                        withContext(Dispatchers.IO) {
                            if (export) sessionLibrary.exportBackup(selectedPath) else sessionLibrary.importBackup(selectedPath)
                        }
                        settingsMessage = if (export) "Cadangan berhasil diekspor." else "Cadangan berhasil dipulihkan."
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: IOException) {
                        settingsError = failure.message ?: "Operasi cadangan gagal."
                    } catch (failure: SerializationException) {
                        settingsError = "File cadangan tidak valid."
                    }
                }
            }

            LaunchedEffect(repository) {
                loadHome()
            }

            fun openSearchResult(result: MusicSearchResult) {
                val request = searchRequest + 1
                searchRequest = request
                page = AppPage.HOME
                searchActive = true
                resultHeading = result.title
                searching = true
                error = null
                scope.launch {
                    try {
                        val tracks = repository.tracksFor(result)
                        if (request == searchRequest) {
                            searchCategory = MusicSearchCategory.SONGS
                            results = tracks.map { track ->
                                MusicSearchResult(
                                    id = track.videoId,
                                    title = track.title,
                                    subtitle = track.artist,
                                    thumbnailUrl = track.thumbnailUrl,
                                    category = MusicSearchCategory.SONGS,
                                    track = track,
                                )
                            }
                            if (tracks.isEmpty()) error = "Tidak ada lagu yang dapat diputar dari hasil ini."
                        }
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: Exception) {
                        if (request == searchRequest) {
                            results = emptyList()
                            error = failure.message ?: "Daftar lagu gagal dimuat."
                        }
                    } finally {
                        if (request == searchRequest) searching = false
                    }
                }
            }

            fun playSearchResult(result: MusicSearchResult) {
                val track = result.track ?: return
                val queue = results.mapNotNull(MusicSearchResult::track)
                val index = queue.indexOfFirst { it.videoId == track.videoId }
                if (index >= 0) {
                    playback.playQueue(queue, index)
                    page = AppPage.NOW_PLAYING
                }
            }

            Row(
                modifier = Modifier.fillMaxSize().background(RosavieColors.background),
            ) {
                Sidebar(
                    selected = page,
                    playlists = sessionLibraryState.playlists,
                    selectedPlaylistId = if (page == AppPage.PLAYLIST_DETAIL) selectedPlaylistId else null,
                    onSelect = { target ->
                        if (target == AppPage.HOME) clearSearchToHome() else page = target
                    },
                    onCreatePlaylist = { playlistDialogState = PlaylistDialogState.Create() },
                    onSelectPlaylist = { playlistId ->
                        selectedPlaylistId = playlistId
                        page = AppPage.PLAYLIST_DETAIL
                    },
                )
                Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    SeamlessTopBar(
                        query = query,
                        onQueryChange = { query = it },
                        onSearch = { searchSongs(searchCategory) },
                        onHomeClick = ::clearSearchToHome,
                        onMinimize = onMinimize,
                        onToggleMaximize = onToggleMaximize,
                        onCloseWindow = onCloseWindow,
                        auth = {
                            if (rovieVoiceEnabled) {
                                val indicatorColor = when {
                                    rovieVoiceState.phase == RovieVoicePhase.ERROR -> Color(0xFFFF9A8B)
                                    rovieVoiceState.phase == RovieVoicePhase.SPEAKING -> RosavieColors.accent
                                    rovieVoiceState.microphoneActive -> Color(0xFF79D4A5)
                                    else -> RosavieColors.muted
                                }
                                val indicatorLabel = when {
                                    rovieVoiceState.phase == RovieVoicePhase.ERROR -> "Rovie bermasalah"
                                    rovieVoiceState.microphoneActive -> "Mikrofon aktif"
                                    rovieVoiceState.phase == RovieVoicePhase.SPEAKING -> "Rovie berbicara"
                                    else -> rovieVoiceState.phase.label
                                }
                                Row(
                                    modifier = Modifier.clip(CircleShape).background(RosavieColors.raised)
                                        .clickable { page = AppPage.SETTINGS }
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Box(Modifier.size(8.dp).clip(CircleShape).background(indicatorColor))
                                    Text(indicatorLabel, color = RosavieColors.text, fontSize = 11.sp)
                                }
                                Spacer(Modifier.width(10.dp))
                            }
                            AuthControls(
                                user = user,
                                syncStatus = syncStatus,
                                onAuthenticate = { email, password, name, register ->
                                    val authenticated = if (register) firebase.register(email, password, name) else firebase.signIn(email, password)
                                    user = authenticated
                                    syncStatus = "Menyinkronkan…"
                                    val (cloudUser, cloud) = firebase.pull(authenticated)
                                    if (cloud != null) sessionLibrary.replaceState(mergeLibraryStates(sessionLibraryState, cloud))
                                    val merged = sessionLibrary.state.value.copy(playEvents = emptyList())
                                    val pushedUser = firebase.push(cloudUser, merged)
                                    user = pushedUser
                                    lastSyncedState = merged
                                    syncStatus = "Tersinkronisasi"
                                },
                                onGoogleSignIn = {
                                    val authenticated = firebase.signInWithGoogle()
                                    user = authenticated
                                    syncStatus = "Menyinkronkan…"
                                    val (cloudUser, cloud) = firebase.pull(authenticated)
                                    if (cloud != null) sessionLibrary.replaceState(mergeLibraryStates(sessionLibraryState, cloud))
                                    val merged = sessionLibrary.state.value.copy(playEvents = emptyList())
                                    val pushedUser = firebase.push(cloudUser, merged)
                                    user = pushedUser
                                    lastSyncedState = merged
                                    syncStatus = "Tersinkronisasi"
                                },
                                onSignOut = { user = null; lastSyncedState = null; syncStatus = "Mode Lokal" },
                            )
                        },
                    )
                    Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                            when (page) {
                                AppPage.HOME, AppPage.EXPLORE -> HomeScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    recentTracks = sessionLibraryState.recentTracks,
                                    searchHistory = sessionLibraryState.searchHistory,
                                    onSearchHistorySelected = { selectedQuery ->
                                        searchSongs(searchCategory, selectedQuery)
                                    },
                                    onRemoveSearchHistory = sessionLibrary::removeSearch,
                                    onClearSearchHistory = sessionLibrary::clearSearchHistory,
                                    sections = homeSections,
                                    loading = homeLoading,
                                    error = homeError,
                                    searchActive = searchActive,
                                    query = query,
                                    searchResults = results,
                                    searchCategory = searchCategory,
                                    searchHeading = resultHeading,
                                    searching = searching,
                                    searchError = error,
                                    isLiked = { track -> sessionLibraryState.likedTracks.any { it.videoId == track.videoId } },
                                    playlists = sessionLibraryState.playlists,
                                    onSearch = { searchSongs(searchCategory) },
                                    onClearSearch = ::clearSearchToHome,
                                    onCategorySelect = ::searchSongs,
                                    onRetry = ::loadHome,
                                    onSelectResult = { result ->
                                        val track = result.track
                                        if (track != null) {
                                            playback.playQueue(listOf(track), 0)
                                            page = AppPage.NOW_PLAYING
                                        } else {
                                            openSearchResult(result)
                                        }
                                    },
                                    onPlaySearchResult = ::playSearchResult,
                                    onPlay = { track -> playback.playQueue(listOf(track), 0); page = AppPage.NOW_PLAYING },
                                    onPlayQueue = { tracks, index -> playback.playQueue(tracks, index); page = AppPage.NOW_PLAYING },
                                    onToggleLiked = sessionLibrary::toggleLiked,
                                    onPlayNext = playback::playNext,
                                    onAddToQueue = playback::addToQueue,
                                    onAddTracksToQueue = playback::addTracksToQueue,
                                    onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                    onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                )
                                AppPage.SETTINGS -> SettingsScreen(
                                    Modifier.fillMaxSize(),
                                    islandEnabled = islandEnabled,
                                    onIslandEnabledChange = { islandEnabled = it },
                                    islandLyricsVisible = islandLyricsVisible,
                                    onIslandLyricsVisibleChange = { islandLyricsVisible = it },
                                    islandWidth = islandWidth,
                                    onIslandWidthChange = { islandWidth = it },
                                    islandPosition = islandPosition,
                                    onIslandPositionChange = { islandPosition = it },
                                    lyricsSource = preferredLyricsSource,
                                    onLyricsSourceChange = { sessionLibrary.setSetting("lyrics.source", it) },
                                    storageLocation = sessionLibrary.storageLocation,
                                    settingsMessage = settingsMessage,
                                    settingsError = settingsError,
                                    onExportBackup = { chooseBackupFile(export = true) },
                                    onImportBackup = { chooseBackupFile(export = false) },
                                    onClearHistory = {
                                        sessionLibrary.clearHistory()
                                        settingsMessage = "Riwayat pemutaran dihapus."
                                        settingsError = null
                                    },
                                    rovieVoiceEnabled = rovieVoiceEnabled,
                                    onRovieVoiceEnabledChange = {
                                        sessionLibrary.setSetting("rovie.voice.enabled", it.toString())
                                    },
                                    rovieVoiceState = rovieVoiceState,
                                    onRovieRetry = { rovieVoice.restart(scope) },
                                    onRovieCommand = { rawCommand ->
                                        when (RovieCommandParser.parse(rawCommand)) {
                                            RovieCommand.PLAY -> {
                                                if (!playback.state.value.isPlaying) playback.togglePlayback()
                                            }
                                            RovieCommand.PAUSE -> {
                                                if (playback.state.value.isPlaying) playback.togglePlayback()
                                            }
                                            RovieCommand.NEXT -> playback.next()
                                            RovieCommand.PREVIOUS -> playback.previous()
                                            RovieCommand.OPEN_NOW_PLAYING -> page = AppPage.NOW_PLAYING
                                            RovieCommand.UNKNOWN -> Unit
                                        }
                                    },
                                )
                                AppPage.LIBRARY -> SpotifyLibraryScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    playlistUrl = spotifyPlaylistUrl,
                                    onPlaylistUrlChange = { spotifyPlaylistUrl = it },
                                    playlist = spotifyPlaylist,
                                    savedPlaylists = sessionLibraryState.playlists,
                                    matches = spotifyMatches,
                                    busy = spotifyBusy,
                                    progress = spotifyProgress,
                                    message = spotifyMessage,
                                    error = spotifyError,
                                    onImport = {
                                        spotifyPlaylist = null
                                        spotifyMatches = emptyList()
                                        spotifyMessage = null
                                        runSpotifyAction {
                                            val imported = spotify.importPlaylist(spotifyPlaylistUrl)
                                            spotifyPlaylist = imported
                                            spotifyProgress = "Mencocokkan ${imported.tracks.size} lagu..."
                                            val matches = SpotifyTrackMatcher.matchPlaylist(imported.tracks, repository) { done, total ->
                                                spotifyProgress = "Mencocokkan $done dari $total lagu"
                                            }
                                            spotifyMatches = matches
                                            val selectedCount = matches.count { it.selected != null }
                                            if (selectedCount > 0) {
                                                sessionLibrary.savePlaylist(
                                                    LocalMusicPlaylist(imported.id, imported.name, matches.mapNotNull(SpotifyTrackMatch::selected)),
                                                )
                                            }
                                            spotifyMessage = "$selectedCount dari ${matches.size} lagu siap diputar melalui YouTube Music."
                                        }
                                    },
                                    onSelectCandidate = { index, candidate ->
                                        val updatedMatches = spotifyMatches.mapIndexed { matchIndex, match ->
                                            if (index == matchIndex) match.copy(selected = candidate, error = null) else match
                                        }
                                        spotifyMatches = updatedMatches
                                        spotifyPlaylist?.let { imported ->
                                            val selectedTracks = updatedMatches.mapNotNull(SpotifyTrackMatch::selected)
                                            if (selectedTracks.isNotEmpty()) {
                                                sessionLibrary.savePlaylist(LocalMusicPlaylist(imported.id, imported.name, selectedTracks))
                                            }
                                        }
                                    },
                                    onPlayMatched = {
                                        val tracks = spotifyMatches.mapNotNull(SpotifyTrackMatch::selected)
                                        if (tracks.isNotEmpty()) {
                                            playback.playQueue(tracks, 0)
                                            page = AppPage.NOW_PLAYING
                                        }
                                    },
                                    onPlaySavedPlaylist = { playlist ->
                                        if (playlist.tracks.isNotEmpty()) {
                                            playback.playQueue(playlist.tracks, 0)
                                            page = AppPage.NOW_PLAYING
                                        }
                                    },
                                    onRemoveSavedPlaylist = sessionLibrary::removePlaylist,
                                )
                                AppPage.LIKED -> SessionTracksScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    title = "Disukai",
                                    emptyMessage = "Lagu yang kamu sukai akan muncul di sini.",
                                    tracks = sessionLibraryState.likedTracks,
                                    isLiked = { true },
                                    playlists = sessionLibraryState.playlists,
                                    onToggleLiked = sessionLibrary::toggleLiked,
                                    onPlay = { index ->
                                        playback.playQueue(sessionLibraryState.likedTracks, index)
                                        page = AppPage.NOW_PLAYING
                                    },
                                    onPlayQueue = { tracks, index ->
                                        playback.playQueue(tracks, index)
                                        page = AppPage.NOW_PLAYING
                                    },
                                    onPlayNext = playback::playNext,
                                    onAddToQueue = playback::addToQueue,
                                    onAddTracksToQueue = playback::addTracksToQueue,
                                    onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                    onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                )
                                AppPage.HISTORY -> SessionTracksScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    title = "Terakhir diputar",
                                    emptyMessage = "Lagu yang diputar selama sesi ini akan muncul di sini.",
                                    tracks = sessionLibraryState.recentTracks,
                                    isLiked = { track -> sessionLibraryState.likedTracks.any { it.videoId == track.videoId } },
                                    playlists = sessionLibraryState.playlists,
                                    onToggleLiked = sessionLibrary::toggleLiked,
                                    onPlay = { index ->
                                        playback.playQueue(sessionLibraryState.recentTracks, index)
                                        page = AppPage.NOW_PLAYING
                                    },
                                    onPlayQueue = { tracks, index ->
                                        playback.playQueue(tracks, index)
                                        page = AppPage.NOW_PLAYING
                                    },
                                    onPlayNext = playback::playNext,
                                    onAddToQueue = playback::addToQueue,
                                    onAddTracksToQueue = playback::addTracksToQueue,
                                    onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                    onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                )
                                AppPage.NOW_PLAYING -> NowPlayingScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    state = playbackState,
                                    isLiked = playbackState.current?.let { current ->
                                        sessionLibraryState.likedTracks.any { it.videoId == current.videoId }
                                    } == true,
                                    playlists = sessionLibraryState.playlists,
                                    onToggleLiked = { playbackState.current?.let(sessionLibrary::toggleLiked) },
                                    onPlayNext = playback::playNext,
                                    onAddToQueue = playback::addToQueue,
                                    onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                    onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                    onPlayQueueItem = playback::playAt,
                                )
                                AppPage.DOWNLOADS -> DownloadsScreen(
                                    Modifier.fillMaxSize(),
                                    tracks = emptyList(),
                                )
                                AppPage.PLAYLIST_DETAIL -> {
                                    val activePlaylist = sessionLibraryState.playlists.firstOrNull { it.id == selectedPlaylistId }
                                    if (activePlaylist != null) {
                                        PlaylistDetailScreen(
                                            modifier = Modifier.fillMaxSize(),
                                            playlist = activePlaylist,
                                            allPlaylists = sessionLibraryState.playlists,
                                            isLiked = { track -> sessionLibraryState.likedTracks.any { it.videoId == track.videoId } },
                                            onPlayAll = {
                                                if (activePlaylist.tracks.isNotEmpty()) {
                                                    playback.playQueue(activePlaylist.tracks, 0)
                                                    page = AppPage.NOW_PLAYING
                                                }
                                            },
                                            onShufflePlay = {
                                                if (activePlaylist.tracks.isNotEmpty()) {
                                                    playback.playQueue(activePlaylist.tracks.shuffled(), 0)
                                                    page = AppPage.NOW_PLAYING
                                                }
                                            },
                                            onPlayAt = { index ->
                                                if (index in activePlaylist.tracks.indices) {
                                                    playback.playQueue(activePlaylist.tracks, index)
                                                    page = AppPage.NOW_PLAYING
                                                }
                                            },
                                            onPlayQueue = { tracks, index ->
                                                playback.playQueue(tracks, index)
                                                page = AppPage.NOW_PLAYING
                                            },
                                            onEditPlaylist = { playlistDialogState = PlaylistDialogState.Edit(activePlaylist) },
                                            onDeletePlaylist = { playlistToDelete = activePlaylist },
                                            onMoveTrack = { fromIndex, toIndex ->
                                                sessionLibrary.moveTrackInPlaylist(activePlaylist.id, fromIndex, toIndex)
                                            },
                                            onRemoveTrack = { index ->
                                                sessionLibrary.removeTrackFromPlaylist(activePlaylist.id, index)
                                            },
                                            onToggleLiked = sessionLibrary::toggleLiked,
                                            onPlayNext = playback::playNext,
                                            onAddToQueue = playback::addToQueue,
                                            onAddTracksToQueue = playback::addTracksToQueue,
                                            onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                            onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                        )
                                    } else {
                                        EmptyLibraryScreen(Modifier.fillMaxSize(), "Playlist tidak ditemukan")
                                    }
                                }
                                AppPage.STATS -> StatisticsScreen(
                                    Modifier.fillMaxSize(),
                                    recentTracks = sessionLibraryState.recentTracks,
                                    playCounts = sessionLibraryState.playCounts,
                                    likedCount = sessionLibraryState.likedTracks.size,
                                )
                            }
                        }
                        if (queueDrawerOpen) {
                            QueueDrawer(
                                state = playbackState,
                                onClose = { queueDrawerOpen = false },
                                onPlayAt = playback::playAt,
                                onMoveItem = playback::moveQueueItem,
                                onRemoveItem = playback::removeQueueItem,
                                onClearUpcoming = playback::clearUpcomingQueue,
                            )
                        }
                    }
                    libraryStorageError?.let { storageError ->
                        Text(
                            "Penyimpanan lokal: $storageError",
                            color = RosavieColors.accent,
                            fontSize = 11.sp,
                            modifier = Modifier.fillMaxWidth().background(RosavieColors.surface).padding(horizontal = 24.dp, vertical = 7.dp),
                        )
                    }
                    MiniPlayer(
                        state = playbackState,
                        playlists = sessionLibraryState.playlists,
                        queueOpen = queueDrawerOpen,
                        onToggleQueue = { queueDrawerOpen = !queueDrawerOpen },
                        onPrevious = playback::previous,
                        onToggle = playback::togglePlayback,
                        onNext = playback::next,
                        onOpenNowPlaying = { page = AppPage.NOW_PLAYING },
                        onSeek = playback::seekTo,
                        onPlayNext = playback::playNext,
                        onAddToQueue = playback::addToQueue,
                        onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                    )
                }
            }
            playlistDialogState?.let { dialogState ->
                PlaylistEditorDialog(
                    state = dialogState,
                    onDismiss = { playlistDialogState = null },
                    onSaveCreate = { name, description, customCoverPath, initialTrack ->
                        val newId = sessionLibrary.createPlaylist(
                            name = name,
                            description = description,
                            customCoverPath = customCoverPath,
                            initialTracks = listOfNotNull(initialTrack),
                        )
                        selectedPlaylistId = newId
                        if (initialTrack == null) {
                            page = AppPage.PLAYLIST_DETAIL
                        }
                        playlistDialogState = null
                    },
                    onSaveEdit = { playlistId, name, description, customCoverPath ->
                        sessionLibrary.updatePlaylistDetails(playlistId, name, description, customCoverPath)
                        playlistDialogState = null
                    },
                    onRequestDelete = { playlist ->
                        playlistDialogState = null
                        playlistToDelete = playlist
                    },
                )
            }
            playlistToDelete?.let { selected ->
                AlertDialog(
                    onDismissRequest = { playlistToDelete = null },
                    containerColor = RosavieColors.surface,
                    titleContentColor = RosavieColors.text,
                    textContentColor = RosavieColors.muted,
                    title = { Text("Hapus playlist?") },
                    text = { Text("Playlist \"${selected.name}\" akan dihapus permanen dari pustaka.") },
                    confirmButton = {
                        TextButton(onClick = {
                            sessionLibrary.removePlaylist(selected.id)
                            if (selectedPlaylistId == selected.id) {
                                selectedPlaylistId = null
                                if (page == AppPage.PLAYLIST_DETAIL) page = AppPage.HOME
                            }
                            playlistToDelete = null
                        }) { Text("Hapus", color = RosavieColors.accent) }
                    },
                    dismissButton = {
                        TextButton(onClick = { playlistToDelete = null }) { Text("Batal", color = RosavieColors.muted) }
                    },
                )
            }
        }
    }
}

@Composable
private fun SearchHeader(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().height(68.dp).padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.width(470.dp).height(42.dp).clip(CircleShape)
                .background(RosavieColors.raised)
                .border(1.dp, RosavieColors.outline.copy(alpha = 0.55f), CircleShape)
                .padding(horizontal = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Search, null, tint = RosavieColors.muted, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(12.dp))
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.weight(1f),
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 14.sp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                decorationBox = { inner ->
                    Box {
                        if (query.isEmpty()) Text("Cari lagu, album, artis, playlist, atau video", color = RosavieColors.muted, fontSize = 14.sp)
                        inner()
                    }
                },
            )
            IconButton(onClick = onSearch, modifier = Modifier.size(30.dp)) {
                Icon(Icons.Default.Search, "Cari", tint = RosavieColors.muted, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun SearchScreen(
    modifier: Modifier,
    query: String,
    results: List<MusicSearchResult>,
    category: MusicSearchCategory,
    heading: String?,
    searching: Boolean,
    error: String?,
    onCategorySelect: (MusicSearchCategory) -> Unit,
    onPlay: (MusicSearchResult) -> Unit,
    onOpenResult: (MusicSearchResult) -> Unit,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onToggleLiked: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
        Text(heading ?: "Jelajahi", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MusicSearchCategory.entries.forEach { type ->
                SearchChip(type.label, selected = type == category) { onCategorySelect(type) }
            }
        }

        Spacer(Modifier.height(20.dp))
        when {
            searching -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = RosavieColors.accent)
            }
            error != null -> Text(error, color = RosavieColors.accent, fontSize = 14.sp)
            results.isEmpty() -> Text(
                if (query.isBlank()) "Cari lagu, album, artis, playlist, atau video untuk memulai." else "Tidak ada hasil. Coba kata kunci lain.",
                color = RosavieColors.muted,
                fontSize = 14.sp,
            )
            else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                itemsIndexed(results, key = { index, result -> "$index-${result.id}" }) { _, result ->
                    val track = result.track
                    if (track != null) {
                        TrackRow(
                            track = track,
                            isLiked = isLiked(track),
                            playlists = playlists,
                            onClick = { onPlay(result) },
                            onToggleLiked = { onToggleLiked(track) },
                            onAddToQueue = { onAddToQueue(track) },
                            onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                            onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        )
                    } else {
                        SearchResultRow(result, onClick = { onOpenResult(result) })
                    }
                }
            }
        }
    }
}

@Composable
private fun SpotifyLibraryScreen(
    modifier: Modifier,
    playlistUrl: String,
    onPlaylistUrlChange: (String) -> Unit,
    playlist: SpotifyPlaylist?,
    savedPlaylists: List<LocalMusicPlaylist>,
    matches: List<SpotifyTrackMatch>,
    busy: Boolean,
    progress: String?,
    message: String?,
    error: String?,
    onImport: () -> Unit,
    onSelectCandidate: (Int, MusicTrack) -> Unit,
    onPlayMatched: () -> Unit,
    onPlaySavedPlaylist: (LocalMusicPlaylist) -> Unit,
    onRemoveSavedPlaylist: (String) -> Unit,
) {
    var playlistToDelete by remember { mutableStateOf<LocalMusicPlaylist?>(null) }
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
        Text("Pustaka", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text)
        Spacer(Modifier.height(18.dp))
        Surface(color = RosavieColors.surface, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(19.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Impor playlist Spotify publik", color = RosavieColors.text, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "Spotify Free didukung. Rosavie membaca metadata playlist publik tanpa API key, lalu mencari kecocokan di YouTube Music.",
                    color = RosavieColors.muted,
                    fontSize = 12.sp,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    InputField("URL playlist", playlistUrl, onPlaylistUrlChange, "https://open.spotify.com/playlist/â€¦", Modifier.weight(1f))
                    ActionButton("Impor & cocokkan", busy || playlistUrl.isBlank(), onImport)
                }
                Text("Maksimal 100 lagu. Playlist privat tidak dapat diimpor.", color = RosavieColors.muted, fontSize = 11.sp)
                if (busy) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), color = RosavieColors.accent, strokeWidth = 2.dp)
                        Text(progress ?: "Memuat playlist...", color = RosavieColors.muted, fontSize = 12.sp)
                    }
                }
                message?.let { Text(it, color = RosavieColors.accent, fontSize = 12.sp) }
                error?.let { Text(it, color = Color(0xFFFF9A8B), fontSize = 12.sp) }
            }
        }
        if (savedPlaylists.isNotEmpty()) {
            Spacer(Modifier.height(18.dp))
            Text("Playlist tersimpan", color = RosavieColors.text, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            savedPlaylists.forEach { saved ->
                Surface(color = RosavieColors.surface, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().padding(top = 7.dp)) {
                    Row(
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(saved.name, color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            Text("${saved.tracks.size} lagu cocok", color = RosavieColors.muted, fontSize = 11.sp)
                        }
                        Button(onClick = { onPlaySavedPlaylist(saved) }, enabled = saved.tracks.isNotEmpty()) { Text("Putar") }
                        TextButton(onClick = { playlistToDelete = saved }) { Text("Hapus") }
                    }
                }
            }
        }
        playlist?.let { imported ->
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(imported.name, color = RosavieColors.text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Text("${imported.tracks.size} lagu dari Spotify · Audio melalui YouTube Music", color = RosavieColors.muted, fontSize = 12.sp)
                }
                ActionButton("Putar yang cocok", busy || matches.none { it.selected != null }, onPlayMatched)
            }
            Spacer(Modifier.height(10.dp))
            if (matches.isEmpty()) {
                Text("Playlist ini tidak memiliki lagu yang dapat dicocokkan.", color = RosavieColors.muted, fontSize = 13.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    itemsIndexed(matches, key = { _, match -> match.source.id }) { index, match ->
                        Surface(
                            color = RosavieColors.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                Text(match.source.name, color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                                Text(match.source.artist.ifBlank { "Artis tidak tersedia" }, color = RosavieColors.muted, fontSize = 11.sp)
                                when {
                                    match.error != null -> Text("Pencarian gagal: ${match.error}", color = Color(0xFFFF9A8B), fontSize = 11.sp)
                                    match.candidates.isEmpty() -> Text("Tidak ditemukan di YouTube Music.", color = RosavieColors.muted, fontSize = 11.sp)
                                    else -> {
                                        Text(
                                            if (match.selected == null) "Pilih kecocokan:" else "Dipilih: ${match.selected.title}",
                                            color = RosavieColors.accent,
                                            fontSize = 11.sp,
                                        )
                                        match.candidates.forEach { candidate ->
                                            Button(
                                                onClick = { onSelectCandidate(index, candidate) },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = if (match.selected?.videoId == candidate.videoId) RosavieColors.raised else RosavieColors.surface,
                                                    contentColor = RosavieColors.text,
                                                ),
                                                modifier = Modifier.fillMaxWidth(),
                                            ) {
                                                Text(
                                                    "${candidate.title} · ${candidate.artist}",
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    playlistToDelete?.let { selected ->
        AlertDialog(
            onDismissRequest = { playlistToDelete = null },
            title = { Text("Hapus playlist?") },
            text = { Text("Playlist ${selected.name} akan dihapus dari pustaka lokal.") },
            confirmButton = {
                TextButton(onClick = {
                    onRemoveSavedPlaylist(selected.id)
                    playlistToDelete = null
                }) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { playlistToDelete = null }) { Text("Batal") }
            },
        )
    }
}

@Composable
private fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(label, color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(5.dp))
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp)).background(RosavieColors.raised).padding(horizontal = 12.dp, vertical = 10.dp),
            textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 12.sp),
            decorationBox = { inner ->
                Box {
                    if (value.isEmpty()) Text(placeholder, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    inner()
                }
            },
        )
    }
}

@Composable
private fun ActionButton(label: String, disabled: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !disabled,
        shape = RoundedCornerShape(9.dp),
        colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
    ) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
internal fun SearchChip(label: String, selected: Boolean, onClick: (() -> Unit)? = null) {
    Surface(
        color = if (selected) RosavieColors.raised else RosavieColors.surface,
        shape = RoundedCornerShape(9.dp),
        border = BorderStroke(1.dp, if (selected) RosavieColors.accent else RosavieColors.outline),
        modifier = Modifier.then(if (onClick == null) Modifier else Modifier.clickable(onClick = onClick)),
    ) {
        Text(label, color = if (selected) RosavieColors.text else RosavieColors.muted, modifier = Modifier.padding(horizontal = 15.dp, vertical = 9.dp), fontSize = 13.sp)
    }
}

@Composable
internal fun TrackRow(
    track: MusicTrack,
    isLiked: Boolean,
    playlists: List<LocalMusicPlaylist>,
    onClick: () -> Unit,
    onToggleLiked: () -> Unit,
    onAddToQueue: () -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    showActions: Boolean = true,
    selectionMode: Boolean = false,
    selected: Boolean = false,
    onToggleSelect: () -> Unit = {},
    onPlayNext: () -> Unit = {},
) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
            .background(if (selectionMode && selected) RosavieColors.raised.copy(alpha = 0.65f) else Color.Transparent)
            .clickable(onClick = if (selectionMode) onToggleSelect else onClick)
            .padding(horizontal = 9.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (selectionMode) {
            Checkbox(
                checked = selected,
                onCheckedChange = { onToggleSelect() },
                colors = CheckboxDefaults.colors(
                    checkedColor = RosavieColors.accent,
                    uncheckedColor = RosavieColors.muted,
                    checkmarkColor = RosavieColors.background,
                ),
                modifier = Modifier.size(32.dp),
            )
            Spacer(Modifier.width(6.dp))
        }
        TrackArtwork(track.thumbnailUrl, Modifier.size(42.dp), RoundedCornerShape(8.dp))
        Spacer(Modifier.width(13.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(track.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(3.dp))
            Text(track.artist, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        if (showActions) {
            IconButton(onClick = onAddToQueue, modifier = Modifier.size(34.dp)) {
                Icon(Icons.Default.Add, "Tambahkan ke antrean", tint = RosavieColors.muted, modifier = Modifier.size(18.dp))
            }
            IconButton(onClick = onToggleLiked, modifier = Modifier.size(34.dp)) {
                Icon(
                    if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    if (isLiked) "Hapus dari disukai" else "Sukai",
                    tint = if (isLiked) RosavieColors.accent else RosavieColors.muted,
                    modifier = Modifier.size(18.dp),
                )
            }
            AddToPlaylistButton(
                track = track,
                playlists = playlists,
                onPlayNext = onPlayNext,
                onAddToQueue = onAddToQueue,
                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
            )
        }
        Text(track.durationSeconds?.let(::formatDuration) ?: "—", color = RosavieColors.muted, fontSize = 12.sp)
    }
}

@Composable
internal fun SearchResultRow(result: MusicSearchResult, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick).padding(horizontal = 9.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TrackArtwork(
            result.thumbnailUrl,
            Modifier.size(48.dp),
            if (result.category == MusicSearchCategory.ARTISTS) CircleShape else RoundedCornerShape(8.dp),
        )
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(result.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(3.dp))
            Text(result.subtitle, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Text("Lihat lagu", color = RosavieColors.accent, fontSize = 12.sp)
        Icon(Icons.Default.PlayArrow, null, tint = RosavieColors.accent, modifier = Modifier.padding(start = 5.dp).size(18.dp))
    }
}

@Composable
private fun SessionTracksScreen(
    modifier: Modifier,
    title: String,
    emptyMessage: String,
    tracks: List<MusicTrack>,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlay: (Int) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    var selectionMode by remember { mutableStateOf(false) }
    var selectedVideoIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    val selectedTracks = remember(tracks, selectedVideoIds) {
        tracks.filter { it.videoId in selectedVideoIds }
    }
    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(title, color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                if (tracks.isNotEmpty()) {
                    SearchChip("Pilih Banyak", selected = selectionMode) {
                        selectionMode = !selectionMode
                        if (!selectionMode) selectedVideoIds = emptySet()
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            if (tracks.isEmpty()) {
                Text(emptyMessage, color = RosavieColors.muted, fontSize = 14.sp)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                    itemsIndexed(tracks, key = { index, track -> "$index-${track.videoId}" }) { index, track ->
                        TrackRow(
                            track = track,
                            isLiked = isLiked(track),
                            playlists = playlists,
                            selectionMode = selectionMode,
                            selected = track.videoId in selectedVideoIds,
                            onToggleSelect = {
                                selectedVideoIds = if (track.videoId in selectedVideoIds) {
                                    selectedVideoIds - track.videoId
                                } else {
                                    selectedVideoIds + track.videoId
                                }
                            },
                            onClick = { onPlay(index) },
                            onToggleLiked = { onToggleLiked(track) },
                            onPlayNext = { onPlayNext(track) },
                            onAddToQueue = { onAddToQueue(track) },
                            onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                            onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        )
                    }
                }
            }
        }
        if (selectionMode && selectedTracks.isNotEmpty()) {
            MultiSelectActionBar(
                selectedCount = selectedTracks.size,
                onPlayAll = {
                    onPlayQueue(selectedTracks, 0)
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
                onAddToQueue = {
                    onAddTracksToQueue(selectedTracks)
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
                onCancel = {
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
            )
        }
    }
}

@Composable
private fun EmptyLibraryScreen(modifier: Modifier, label: String) {
    Column(
        modifier = modifier.fillMaxWidth().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(label, color = RosavieColors.text, fontSize = 29.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("Koleksimu akan muncul di sini.", color = RosavieColors.muted, fontSize = 14.sp)
    }
}

@Composable
private fun DownloadsScreen(modifier: Modifier, tracks: List<MusicTrack>) {
    Column(modifier = modifier.fillMaxWidth().padding(32.dp)) {
        Text("Unduhan", color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        if (tracks.isEmpty()) {
            Text("Belum ada file audio lokal.", color = RosavieColors.muted, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                "Rosavie tidak menyimpan stream YouTube yang dibatasi. Unduhan hanya tersedia dari sumber yang mengizinkan penyimpanan.",
                color = RosavieColors.muted,
                fontSize = 12.sp,
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                itemsIndexed(tracks, key = { index, track -> "$index-${track.videoId}" }) { _, track ->
                    TrackRow(track, false, emptyList(), {}, {}, {}, { _, _ -> }, {}, showActions = false)
                }
            }
        }
    }
}

@Composable
private fun StatisticsScreen(
    modifier: Modifier,
    recentTracks: List<MusicTrack>,
    playCounts: Map<String, Long>,
    likedCount: Int,
) {
    val recentById = recentTracks.associateBy(MusicTrack::videoId)
    val topTracks = playCounts.entries.sortedByDescending { it.value }
        .mapNotNull { (videoId, count) -> recentById[videoId]?.let { it to count } }
        .take(5)
    Column(modifier = modifier.fillMaxWidth().padding(32.dp)) {
        Text("Statistik", color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SettingsCard("Pemutaran", playCounts.values.sum().toString(), Modifier.weight(1f))
            SettingsCard("Lagu unik", playCounts.size.toString(), Modifier.weight(1f))
            SettingsCard("Disukai", likedCount.toString(), Modifier.weight(1f))
        }
        Spacer(Modifier.height(20.dp))
        Text("Paling sering diputar", color = RosavieColors.text, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        if (topTracks.isEmpty()) {
            Text("Statistik akan terisi setelah kamu memutar lagu.", color = RosavieColors.muted, fontSize = 13.sp)
        } else {
            topTracks.forEach { (track, count) ->
                TrackRow(track, false, emptyList(), {}, {}, {}, { _, _ -> }, {}, showActions = false)
                Text("$count kali diputar", color = RosavieColors.muted, fontSize = 11.sp, modifier = Modifier.padding(start = 64.dp, bottom = 8.dp))
            }
        }
    }
}

@Composable
private fun SettingsScreen(
    modifier: Modifier,
    islandEnabled: Boolean,
    onIslandEnabledChange: (Boolean) -> Unit,
    islandLyricsVisible: Boolean,
    onIslandLyricsVisibleChange: (Boolean) -> Unit,
    islandWidth: Int,
    onIslandWidthChange: (Int) -> Unit,
    islandPosition: String,
    onIslandPositionChange: (String) -> Unit,
    lyricsSource: String,
    onLyricsSourceChange: (String) -> Unit,
    storageLocation: java.nio.file.Path,
    settingsMessage: String?,
    settingsError: String?,
    onExportBackup: () -> Unit,
    onImportBackup: () -> Unit,
    onClearHistory: () -> Unit,
    rovieVoiceEnabled: Boolean,
    onRovieVoiceEnabledChange: (Boolean) -> Unit,
    rovieVoiceState: RovieVoiceState,
    onRovieRetry: () -> Unit,
    onRovieCommand: (String) -> Unit,
) {
    var selectedTab by remember { mutableStateOf(SettingsTab.APPEARANCE) }
    var confirmClearHistory by remember { mutableStateOf(false) }
    var rovieCommand by remember { mutableStateOf("") }
    var rovieResult by remember { mutableStateOf<String?>(null) }
    var autoStartEnabled by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
        Text("Pengaturan", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = RosavieColors.text)
        Spacer(Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(SettingsTab.entries, key = SettingsTab::name) { tab ->
                SearchChip(tab.label, selectedTab == tab) { selectedTab = tab }
            }
        }
        Spacer(Modifier.height(20.dp))
        when (selectedTab) {
            SettingsTab.APPEARANCE -> {
                SettingsCard("Tema", "Blushing Sunset: plum gelap, blush rose, dan peach glow.")
                SettingsCard("Bahasa", "Bahasa antarmuka saat ini: Indonesia.")
            }
            SettingsTab.PLAYER -> {
                SettingsCard("Sumber audio", "YouTube Music melalui Innertube.")
                SettingsCard("Mode pemutaran", "Audio dengan cover art; video tertanam tidak aktif.")
                SettingsCard("Antrean", "Pemutaran berikutnya mengikuti antrean.")
            }
            SettingsTab.LYRICS -> {
                SettingsCard("Prioritas sumber", "Pilih penyedia yang dicoba lebih dahulu.")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("BetterLyrics", "LyricsPlus").forEach { source ->
                        SearchChip(source, lyricsSource.equals(source, ignoreCase = true)) {
                            onLyricsSourceChange(source)
                        }
                    }
                }
                SettingsCard("Fallback", "LrcLib tetap dicoba bila penyedia prioritas tidak menemukan lirik.")
            }
            SettingsTab.CONTENT -> {
                SettingsCard("Wilayah", "Indonesia (ID) · Bahasa Indonesia (id)")
                SettingsCard("Video", "Hasil video diputar sebagai audio di pemutar Rosavie.")
            }
            SettingsTab.STORAGE -> {
                SettingsCard("Data koleksi", "Disimpan lokal dan dipertahankan setelah app ditutup.")
                Text(storageLocation.toString(), color = RosavieColors.muted, fontSize = 12.sp)
            }
            SettingsTab.PRIVACY -> {
                SettingsCard("Privasi", "Suka, riwayat, playlist, dan pengaturan disimpan lokal.")
                Button(onClick = { confirmClearHistory = true }) { Text("Hapus riwayat") }
            }
            SettingsTab.BACKUP -> {
                SettingsCard("Cadangan lokal", "Ekspor atau pulihkan playlist, suka, riwayat, statistik, dan pengaturan.")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = onExportBackup) { Text("Ekspor") }
                    Button(onClick = onImportBackup) { Text("Pulihkan") }
                }
                SettingsCard("Sinkronisasi HP", "Belum tersedia: diperlukan aplikasi pendamping dan protokol yang kompatibel.")
            }
            SettingsTab.SYSTEM -> {
                SettingsCard("Platform", "Rosavie Desktop untuk Windows.")
                SettingsCard("Pembaruan", "Pembaruan dilakukan melalui installer MSI.")
                SettingsCard("Mulai bersama Windows", "Tambahkan atau hapus Rosavie dari startup Windows.") {
                    Switch(
                        checked = autoStartEnabled,
                        onCheckedChange = {
                            autoStartEnabled = it
                            WindowsDesktopIntegration.setAutoStart(it)
                        },
                    )
                }
                SettingsCard("Tray Windows", "Ikon tray tersedia untuk membuka atau menutup aplikasi.")
            }
            SettingsTab.DYNAMIC_ISLAND -> {
                SettingsCard("Dynamic Island", "Tampilkan pemutar mini di atas jendela lain.") {
                    Switch(checked = islandEnabled, onCheckedChange = onIslandEnabledChange)
                }
                SettingsCard("Lirik dua baris", "Perluas overlay untuk menampilkan lirik aktif dan baris berikutnya.") {
                    Switch(checked = islandLyricsVisible, onCheckedChange = onIslandLyricsVisibleChange)
                }
                Text("Ukuran", color = RosavieColors.muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SearchChip("Kecil", islandWidth == 420) { onIslandWidthChange(420) }
                    SearchChip("Lebar", islandWidth == 520) { onIslandWidthChange(520) }
                }
                Text("Posisi", color = RosavieColors.muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("CENTER" to "Tengah", "LEFT" to "Kiri", "RIGHT" to "Kanan").forEach { (value, label) ->
                        SearchChip(label, islandPosition == value) { onIslandPositionChange(value) }
                    }
                }
                SettingsCard("Lapisan", "Overlay selalu di atas jendela lain.")
            }
            SettingsTab.ROVIE -> {
                SettingsCard("Rovie", "Asisten suara modular untuk kontrol pemutar.")
                SettingsCard("Status", "Wake phrase lokal â€œHey Rovieâ€ melalui Whisper. Perintah hanya diproses setelah wake phrase.")
                SettingsCard("Privasi", "Audio diproses lokal dan tidak dikirim. Model Whisper sekitar 57 MiB diunduh saat Rovie diaktifkan.")
                SettingsCard("Aktivasi suara", "Rovie nonaktif secara default. Aktifkan mikrofon untuk mendengar Hey Rovie.") {
                    Switch(
                        checked = rovieVoiceEnabled,
                        onCheckedChange = onRovieVoiceEnabledChange,
                    )
                }
                val indicatorColor = when (rovieVoiceState.phase) {
                    RovieVoicePhase.ERROR -> Color(0xFFFF9A8B)
                    RovieVoicePhase.SPEAKING -> RosavieColors.accent
                    else -> if (rovieVoiceState.microphoneActive) {
                        Color(0xFF79D4A5)
                    } else {
                        RosavieColors.muted
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(RosavieColors.raised).padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        Modifier.size(10.dp).clip(CircleShape).background(indicatorColor),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "${if (rovieVoiceState.microphoneActive) "Mikrofon aktif" else "Mikrofon nonaktif"} · ${rovieVoiceState.phase.label}",
                            color = RosavieColors.text,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                        )
                        Text(rovieVoiceState.message, color = RosavieColors.muted, fontSize = 12.sp)
                    }
                    if (rovieVoiceState.phase == RovieVoicePhase.ERROR) {
                        TextButton(onClick = onRovieRetry) { Text("Coba lagi") }
                    }
                }
                BasicTextField(
                    value = rovieCommand,
                    onValueChange = { rovieCommand = it },
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(RosavieColors.raised)
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 14.sp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(onGo = {
                        val command = RovieCommandParser.parse(rovieCommand)
                        if (command == RovieCommand.UNKNOWN) {
                            rovieResult = "Perintah tidak dikenali."
                        } else {
                            onRovieCommand(rovieCommand)
                            rovieResult = "Perintah dijalankan."
                        }
                    }),
                )
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    val command = RovieCommandParser.parse(rovieCommand)
                    if (command == RovieCommand.UNKNOWN) {
                        rovieResult = "Perintah tidak dikenali."
                    } else {
                        onRovieCommand(rovieCommand)
                        rovieResult = "Perintah dijalankan."
                    }
                }) { Text("Jalankan perintah") }
                rovieResult?.let {
                    Text(it, color = RosavieColors.accent, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                }
            }
            SettingsTab.ABOUT -> {
                SettingsCard(RosavieBranding.DISPLAY_NAME, RosavieBranding.TAGLINE)
                SettingsCard("Versi", "1.9.7")
                SettingsCard("Pengembang", RosavieBranding.DEVELOPER)
                SettingsCard("Platform", "Windows Desktop")
                SettingsCard("Data", "Pustaka tersimpan lokal di folder Rosavie.")
            }
        }
        settingsMessage?.let { Text(it, color = RosavieColors.accent, fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp)) }
        settingsError?.let { Text(it, color = Color(0xFFFF9A8B), fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp)) }
    }
    if (confirmClearHistory) {
        AlertDialog(
            onDismissRequest = { confirmClearHistory = false },
            title = { Text("Hapus riwayat?") },
            text = { Text("Riwayat dan statistik pemutaran akan dihapus dari perangkat ini.") },
            confirmButton = {
                TextButton(onClick = {
                    onClearHistory()
                    confirmClearHistory = false
                }) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearHistory = false }) { Text("Batal") }
            },
        )
    }
}

@Composable
private fun SettingsCard(
    title: String,
    detail: String,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(16.dp))
            .background(RosavieColors.surface).padding(horizontal = 20.dp, vertical = 17.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = RosavieColors.text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(detail, color = RosavieColors.muted, fontSize = 13.sp)
        }
        if (trailing != null) {
            trailing()
        } else if (title == "Dynamic Island") {
            Icon(Icons.Default.Tune, null, tint = RosavieColors.accent, modifier = Modifier.size(20.dp))
        }
    }
}


@Composable
private fun NowPlayingScreen(
    modifier: Modifier,
    state: PlaybackState,
    isLiked: Boolean,
    playlists: List<LocalMusicPlaylist>,
    onToggleLiked: () -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    onPlayQueueItem: (Int) -> Unit,
) {
    var queueVisible by remember { mutableStateOf(false) }
    var ambientEnabled by remember { mutableStateOf(false) }
    val activeIndex = state.lyrics.lines.indexOfLast { it.startMs <= state.positionMs }
    val lyricListState = rememberLazyListState()
    LaunchedEffect(state.current?.videoId, activeIndex) {
        if (activeIndex >= 0) lyricListState.animateScrollToItem(activeIndex)
        else lyricListState.scrollToItem(0)
    }

    Row(
        modifier = modifier.fillMaxWidth()
            .background(
                if (ambientEnabled) Brush.radialGradient(
                    listOf(RosavieColors.raised.copy(alpha = 0.72f), RosavieColors.background),
                ) else Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent)),
            )
            .padding(horizontal = 38.dp, vertical = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(34.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(0.9f).fillMaxHeight(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            TrackArtwork(
                state.current?.thumbnailUrl,
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(24.dp),
                fallbackIconSize = 88.dp,
            )
            Text(state.current?.title ?: "Belum ada lagu diputar", color = RosavieColors.text, fontSize = 25.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(state.current?.artist ?: "Pilih lagu dari pencarian", color = RosavieColors.muted, fontSize = 15.sp)
            state.error?.let { Text(it, color = Color(0xFFFF9A8B), fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onToggleLiked, enabled = state.current != null) {
                    Icon(
                        if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        if (isLiked) "Hapus dari disukai" else "Sukai",
                        tint = if (isLiked) RosavieColors.accent else RosavieColors.muted,
                    )
                }
                state.current?.let { currentTrack ->
                    AddToPlaylistButton(
                        track = currentTrack,
                        playlists = playlists,
                        onPlayNext = { onPlayNext(currentTrack) },
                        onAddToQueue = { onAddToQueue(currentTrack) },
                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                    )
                }
            }
        }
        Column(modifier = Modifier.weight(1.1f).fillMaxHeight(), horizontalAlignment = Alignment.Start) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    state.lyrics.source?.let { "Lirik: $it" } ?: "Lirik tersinkron",
                    color = RosavieColors.muted,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f),
                )
                IconButton(onClick = { queueVisible = !queueVisible }, enabled = state.queue.isNotEmpty()) {
                    Icon(Icons.AutoMirrored.Filled.QueueMusic, "Tampilkan antrean", tint = if (queueVisible) RosavieColors.accent else RosavieColors.muted)
                }
                IconButton(onClick = { ambientEnabled = !ambientEnabled }) {
                    Icon(
                        Icons.Default.Tune,
                        if (ambientEnabled) "Matikan Mode Ambient" else "Aktifkan Mode Ambient",
                        tint = if (ambientEnabled) RosavieColors.accent else RosavieColors.muted,
                    )
                }
            }
            Spacer(Modifier.height(18.dp))
            when {
                state.lyrics.isLoading -> CircularProgressIndicator(color = RosavieColors.accent)
                state.lyrics.lines.isEmpty() -> Text(
                    state.lyrics.message ?: "Lirik akan tampil saat lagu diputar.",
                    color = RosavieColors.muted,
                    fontSize = 15.sp,
                )
                else -> {
                    LazyColumn(
                        state = lyricListState,
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(13.dp),
                    ) {
                        itemsIndexed(state.lyrics.lines) { index, line ->
                            Text(
                                line.text,
                                color = if (index == activeIndex) RosavieColors.text else RosavieColors.muted,
                                fontSize = if (index == activeIndex) 22.sp else 17.sp,
                                fontWeight = if (index == activeIndex) FontWeight.Bold else FontWeight.Medium,
                                lineHeight = if (index == activeIndex) 28.sp else 22.sp,
                            )
                        }
                    }
                }
            }
        }
        if (queueVisible) {
            Column(modifier = Modifier.weight(0.9f).fillMaxHeight()) {
                Text("Antrean", color = RosavieColors.text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text("${state.queue.size} lagu", color = RosavieColors.muted, fontSize = 12.sp)
                Spacer(Modifier.height(12.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    itemsIndexed(state.queue, key = { index, track -> "$index-${track.videoId}" }) { index, track ->
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp))
                                .background(if (index == state.currentIndex) RosavieColors.raised else Color.Transparent)
                                .clickable { onPlayQueueItem(index) }
                                .padding(horizontal = 8.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TrackArtwork(track.thumbnailUrl, Modifier.size(36.dp), RoundedCornerShape(7.dp))
                            Spacer(Modifier.width(9.dp))
                            Column(Modifier.weight(1f)) {
                                Text(track.title, color = RosavieColors.text, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(track.artist, color = RosavieColors.muted, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            if (index == state.currentIndex) {
                                Icon(
                                    if (state.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    null,
                                    tint = RosavieColors.accent,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

internal fun formatDuration(seconds: Int): String {
    val minutes = seconds / 60
    val remainder = seconds % 60
    return "%d:%02d".format(minutes, remainder)
}

internal fun formatDurationMs(milliseconds: Long): String =
    formatDuration((milliseconds.coerceAtLeast(0L) / 1000).toInt())

@Composable
internal fun AddToPlaylistButton(
    track: MusicTrack,
    playlists: List<LocalMusicPlaylist>,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
    onPlayNext: () -> Unit = {},
    onAddToQueue: () -> Unit = {},
    iconSize: androidx.compose.ui.unit.Dp = 18.dp,
    buttonSize: androidx.compose.ui.unit.Dp = 34.dp,
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        IconButton(onClick = { expanded = true }, modifier = Modifier.size(buttonSize)) {
            Icon(Icons.Default.MoreVert, "Menu lagu", tint = RosavieColors.muted, modifier = Modifier.size(iconSize))
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = RosavieColors.surface,
        ) {
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.PlaylistPlay, null, tint = RosavieColors.text, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Putar Berikutnya", color = RosavieColors.text, fontSize = 13.sp)
                    }
                },
                onClick = {
                    expanded = false
                    onPlayNext()
                },
            )
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.PlaylistAdd, null, tint = RosavieColors.text, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Tambahkan ke Antrean", color = RosavieColors.text, fontSize = 13.sp)
                    }
                },
                onClick = {
                    expanded = false
                    onAddToQueue()
                },
            )
            HorizontalDivider(color = RosavieColors.outline, modifier = Modifier.padding(vertical = 4.dp))
            Text(
                "Tambahkan ke Playlist",
                color = RosavieColors.muted,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            )
            DropdownMenuItem(
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Add, null, tint = RosavieColors.accent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Playlist Baru", color = RosavieColors.accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                },
                onClick = {
                    expanded = false
                    onCreateNewPlaylistWithTrack(track)
                },
            )
            if (playlists.isNotEmpty()) {
                HorizontalDivider(color = RosavieColors.outline, modifier = Modifier.padding(vertical = 4.dp))
            }
            playlists.forEach { playlist ->
                val inPlaylist = playlist.tracks.any { it.videoId == track.videoId }
                DropdownMenuItem(
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            PlaylistCoverArtwork(
                                playlist = playlist,
                                modifier = Modifier.size(24.dp),
                                shape = RoundedCornerShape(5.dp),
                                fallbackIconSize = 12.dp,
                            )
                            Text(
                                playlist.name,
                                color = RosavieColors.text,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                            if (inPlaylist) {
                                Icon(Icons.Default.Check, "Sudah ada di playlist", tint = RosavieColors.accent, modifier = Modifier.size(16.dp))
                            }
                        }
                    },
                    onClick = {
                        onToggleTrackInPlaylist(playlist.id, track)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Composable
private fun PlaylistEditorDialog(
    state: PlaylistDialogState,
    onDismiss: () -> Unit,
    onSaveCreate: (name: String, description: String, customCoverPath: String?, initialTrack: MusicTrack?) -> Unit,
    onSaveEdit: (playlistId: String, name: String, description: String, customCoverPath: String?) -> Unit,
    onRequestDelete: (LocalMusicPlaylist) -> Unit,
) {
    val existing = (state as? PlaylistDialogState.Edit)?.playlist
    val initialTrack = (state as? PlaylistDialogState.Create)?.initialTrack
    var name by remember(state) { mutableStateOf(existing?.name ?: "") }
    var description by remember(state) { mutableStateOf(existing?.description ?: "") }
    var customCoverPath by remember(state) { mutableStateOf(existing?.customCoverPath) }
    val previewTracks = remember(existing, initialTrack) {
        existing?.tracks ?: listOfNotNull(initialTrack)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = RosavieColors.surface,
        titleContentColor = RosavieColors.text,
        textContentColor = RosavieColors.text,
        title = {
            Text(
                if (existing != null) "Edit Playlist" else "Buat Playlist Baru",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.width(380.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    PlaylistCoverArtwork(
                        tracks = previewTracks,
                        customCoverPath = customCoverPath,
                        modifier = Modifier.size(84.dp),
                        shape = RoundedCornerShape(12.dp),
                        fallbackIconSize = 30.dp,
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Sampul Playlist", color = RosavieColors.muted, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            SearchChip("Kolase otomatis", selected = customCoverPath == null) {
                                customCoverPath = null
                            }
                            SearchChip("Pilih gambar", selected = customCoverPath != null) {
                                val chooser = JFileChooser().apply {
                                    dialogTitle = "Pilih sampul playlist"
                                    fileFilter = FileNameExtensionFilter("Gambar (PNG, JPG, WEBP)", "png", "jpg", "jpeg", "webp")
                                }
                                if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                                    customCoverPath = chooser.selectedFile.absolutePath
                                }
                            }
                        }
                    }
                }
                InputField(
                    label = "Nama playlist (wajib)",
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Misal: Favorit Malam",
                )
                InputField(
                    label = "Deskripsi singkat (opsional)",
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Ceritakan suasana playlist ini",
                )
            }
        },
        confirmButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                if (existing != null) {
                    TextButton(onClick = { onRequestDelete(existing) }) {
                        Text("Hapus", color = Color(0xFFFF8A7A))
                    }
                }
                TextButton(onClick = onDismiss) {
                    Text("Batal", color = RosavieColors.muted)
                }
                Button(
                    onClick = {
                        if (existing != null) {
                            onSaveEdit(existing.id, name, description, customCoverPath)
                        } else {
                            onSaveCreate(name, description, customCoverPath, initialTrack)
                        }
                    },
                    enabled = name.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                    shape = RoundedCornerShape(9.dp),
                ) {
                    Text(if (existing != null) "Simpan" else "Buat", fontWeight = FontWeight.SemiBold)
                }
            }
        },
    )
}

@Composable
private fun PlaylistDetailScreen(
    modifier: Modifier,
    playlist: LocalMusicPlaylist,
    allPlaylists: List<LocalMusicPlaylist>,
    isLiked: (MusicTrack) -> Boolean,
    onPlayAll: () -> Unit,
    onShufflePlay: () -> Unit,
    onPlayAt: (Int) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onEditPlaylist: () -> Unit,
    onDeletePlaylist: () -> Unit,
    onMoveTrack: (fromIndex: Int, toIndex: Int) -> Unit,
    onRemoveTrack: (index: Int) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    var selectionMode by remember(playlist.id) { mutableStateOf(false) }
    var selectedVideoIds by remember(playlist.id) { mutableStateOf<Set<String>>(emptySet()) }
    val selectedTracks = remember(playlist.tracks, selectedVideoIds) {
        playlist.tracks.filter { it.videoId in selectedVideoIds }
    }
    val totalDurationSeconds = playlist.tracks.sumOf { it.durationSeconds ?: 0 }
    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp, vertical = 18.dp)) {
            Surface(
                color = RosavieColors.surface,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, RosavieColors.outline),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(22.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(22.dp),
                ) {
                    PlaylistCoverArtwork(
                        playlist = playlist,
                        modifier = Modifier.size(156.dp),
                        shape = RoundedCornerShape(16.dp),
                        fallbackIconSize = 54.dp,
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("PLAYLIST", color = RosavieColors.accent, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                        Text(
                            playlist.name,
                            color = RosavieColors.text,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (playlist.description.isNotBlank()) {
                            Text(playlist.description, color = RosavieColors.muted, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                        val durationText = if (totalDurationSeconds > 0) " • ${formatDuration(totalDurationSeconds)}" else ""
                        Text("${playlist.tracks.size} lagu$durationText", color = RosavieColors.muted, fontSize = 12.sp)
                        Spacer(Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Button(
                                onClick = onPlayAll,
                                enabled = playlist.tracks.isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                                shape = RoundedCornerShape(10.dp),
                            ) {
                                Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Putar Semua", fontWeight = FontWeight.SemiBold)
                            }
                            Button(
                                onClick = onShufflePlay,
                                enabled = playlist.tracks.isNotEmpty(),
                                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
                                shape = RoundedCornerShape(10.dp),
                            ) {
                                Icon(Icons.Default.Shuffle, null, modifier = Modifier.size(17.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Acak")
                            }
                            if (playlist.tracks.isNotEmpty()) {
                                SearchChip("Pilih Banyak", selected = selectionMode) {
                                    selectionMode = !selectionMode
                                    if (!selectionMode) selectedVideoIds = emptySet()
                                }
                            }
                            IconButton(onClick = onEditPlaylist) {
                                Icon(Icons.Default.Edit, "Edit playlist", tint = RosavieColors.muted)
                            }
                            IconButton(onClick = onDeletePlaylist) {
                                Icon(Icons.Default.DeleteOutline, "Hapus playlist", tint = RosavieColors.muted)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            if (playlist.tracks.isEmpty()) {
                Text(
                    "Playlist ini masih kosong. Gunakan menu titik tiga (â‹®) pada lagu untuk menambahkannya ke sini.",
                    color = RosavieColors.muted,
                    fontSize = 14.sp,
                )
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                    itemsIndexed(playlist.tracks, key = { index, track -> "${playlist.id}-$index-${track.videoId}" }) { index, track ->
                        val isSelected = track.videoId in selectedVideoIds
                        Row(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                .background(if (selectionMode && isSelected) RosavieColors.raised.copy(alpha = 0.65f) else Color.Transparent)
                                .clickable {
                                    if (selectionMode) {
                                        selectedVideoIds = if (isSelected) selectedVideoIds - track.videoId else selectedVideoIds + track.videoId
                                    } else {
                                        onPlayAt(index)
                                    }
                                }
                                .padding(horizontal = 9.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (selectionMode) {
                                Checkbox(
                                    checked = isSelected,
                                    onCheckedChange = {
                                        selectedVideoIds = if (isSelected) selectedVideoIds - track.videoId else selectedVideoIds + track.videoId
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = RosavieColors.accent,
                                        uncheckedColor = RosavieColors.muted,
                                        checkmarkColor = RosavieColors.background,
                                    ),
                                    modifier = Modifier.size(30.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                            } else {
                                Text(
                                    "${index + 1}",
                                    color = RosavieColors.muted,
                                    fontSize = 12.sp,
                                    modifier = Modifier.width(26.dp),
                                )
                            }
                            TrackArtwork(track.thumbnailUrl, Modifier.size(42.dp), RoundedCornerShape(8.dp))
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, color = RosavieColors.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Spacer(Modifier.height(2.dp))
                                Text(track.artist, color = RosavieColors.muted, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(
                                onClick = { onMoveTrack(index, index - 1) },
                                enabled = index > 0,
                                modifier = Modifier.size(30.dp),
                            ) {
                                Icon(
                                    Icons.Default.KeyboardArrowUp,
                                    "Geser naik",
                                    tint = if (index > 0) RosavieColors.muted else RosavieColors.outline,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            IconButton(
                                onClick = { onMoveTrack(index, index + 1) },
                                enabled = index < playlist.tracks.lastIndex,
                                modifier = Modifier.size(30.dp),
                            ) {
                                Icon(
                                    Icons.Default.KeyboardArrowDown,
                                    "Geser turun",
                                    tint = if (index < playlist.tracks.lastIndex) RosavieColors.muted else RosavieColors.outline,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                            IconButton(onClick = { onAddToQueue(track) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Add, "Tambahkan ke antrean", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                            }
                            IconButton(onClick = { onToggleLiked(track) }, modifier = Modifier.size(32.dp)) {
                                val liked = isLiked(track)
                                Icon(
                                    if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    if (liked) "Hapus dari disukai" else "Sukai",
                                    tint = if (liked) RosavieColors.accent else RosavieColors.muted,
                                    modifier = Modifier.size(17.dp),
                                )
                            }
                            AddToPlaylistButton(
                                track = track,
                                playlists = allPlaylists,
                                onPlayNext = { onPlayNext(track) },
                                onAddToQueue = { onAddToQueue(track) },
                                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                                buttonSize = 32.dp,
                                iconSize = 17.dp,
                            )
                            IconButton(onClick = { onRemoveTrack(index) }, modifier = Modifier.size(32.dp)) {
                                Icon(Icons.Default.Close, "Hapus dari playlist", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                            }
                            Spacer(Modifier.width(6.dp))
                            Text(track.durationSeconds?.let(::formatDuration) ?: "—", color = RosavieColors.muted, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
        if (selectionMode && selectedTracks.isNotEmpty()) {
            MultiSelectActionBar(
                selectedCount = selectedTracks.size,
                onPlayAll = {
                    onPlayQueue(selectedTracks, 0)
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
                onAddToQueue = {
                    onAddTracksToQueue(selectedTracks)
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
                onCancel = {
                    selectionMode = false
                    selectedVideoIds = emptySet()
                },
            )
        }
    }
}

@Composable
internal fun MultiSelectActionBar(
    selectedCount: Int,
    onPlayAll: () -> Unit,
    onAddToQueue: () -> Unit,
    onCancel: () -> Unit,
) {
    Surface(
        color = RosavieColors.surface,
        border = BorderStroke(1.dp, RosavieColors.outline),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("$selectedCount lagu dipilih", color = RosavieColors.text, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Button(
                onClick = onPlayAll,
                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background),
                shape = RoundedCornerShape(9.dp),
            ) {
                Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text("Putar Semua", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            Button(
                onClick = onAddToQueue,
                colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
                shape = RoundedCornerShape(9.dp),
            ) {
                Icon(Icons.AutoMirrored.Filled.PlaylistAdd, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text("Tambahkan ke Antrean", fontSize = 12.sp)
            }
            TextButton(onClick = onCancel) {
                Text("Batal", color = RosavieColors.muted, fontSize = 12.sp)
            }
        }
    }
}
