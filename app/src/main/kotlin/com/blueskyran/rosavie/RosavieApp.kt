package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import java.io.IOException
import java.time.YearMonth
import javax.swing.JFileChooser

@Composable
internal fun WindowScope.RosavieApp(
    isMaximized: Boolean = false,
    isMinimized: Boolean = false,
    onMinimize: () -> Unit = {},
    onToggleMaximize: () -> Unit = {},
    onCloseWindow: () -> Unit = {},
    sessionLibraryOverride: SessionLibrary? = null,
) {
    WithRosavieImageLoader {
        val repository = remember { YouTubeMusicRepository() }
        val spotify = remember { SpotifyPublicPlaylistClient() }
        val youtubePublicPlaylist = remember { YouTubePublicPlaylistClient() }
        val scope = rememberCoroutineScope()
        val sessionLibrary = remember(sessionLibraryOverride) {
            sessionLibraryOverride ?: SessionLibrary()
        }
        val monthlyWrappedStore = remember { MonthlyListeningStore(defaultWrappedPath()) }
        var monthlyWrappedRefresh by remember { mutableStateOf(0) }
        val listeningStatisticsTracker = remember(monthlyWrappedStore) {
            ListeningStatisticsTracker(monthlyWrappedStore) { monthlyWrappedRefresh += 1 }
        }
        val sessionLibraryState by sessionLibrary.state.collectAsState()
        val persistedThemeSpec = remember(sessionLibraryState.settings) {
            ThemeSpecStorage.load(sessionLibraryState.settings)
        }
        var previewThemeSpec by remember { mutableStateOf<ThemeSpec?>(null) }
        val activeThemeSpec = previewThemeSpec ?: persistedThemeSpec

        RosavieTheme(
            spec = activeThemeSpec,
            onPreviewSpec = { next -> previewThemeSpec = next },
            onCommitSpec = { next ->
                previewThemeSpec = null
                sessionLibrary.setSetting(ThemeSpecStorage.SETTING_KEY, ThemeSpecStorage.encode(next))
            },
        ) {
            var page by remember { mutableStateOf(AppPage.HOME) }
            val pageHistory = remember { mutableStateListOf<AppPage>() }
            var wrappedMonth by remember { mutableStateOf(YearMonth.now()) }
            var wrappedStory by remember { mutableStateOf(WrappedStoryState()) }
            val wrappedReport = remember(wrappedMonth, monthlyWrappedRefresh) { monthlyWrappedStore.report(wrappedMonth) }
            val wrappedMonths = remember(monthlyWrappedRefresh) { monthlyWrappedStore.months() }
            var query by remember { mutableStateOf("") }
            var results by remember { mutableStateOf<List<MusicSearchResult>>(emptyList()) }
            var homeSections by remember { mutableStateOf<List<HomeMusicSection>>(emptyList()) }
            var homeLoading by remember { mutableStateOf(true) }
            var homeError by remember { mutableStateOf<String?>(null) }
            var homeRequest by remember { mutableStateOf(0) }
            var homeSeed by remember { mutableStateOf(0) }
            var searchCategory by remember { mutableStateOf(MusicSearchCategory.SONGS) }
            var resultHeading by remember { mutableStateOf<String?>(null) }
            var searchRequest by remember { mutableStateOf(0) }
            var searching by remember { mutableStateOf(false) }
            var error by remember { mutableStateOf<String?>(null) }
            val libraryStorageError by sessionLibrary.storageError.collectAsState()
            val preferredLyricsSource = sessionLibraryState.settings["lyrics.source"] ?: "BetterLyrics"
            val playbackPreferences = PlaybackPreferences.fromSettings(sessionLibraryState.settings)
            val playback = remember(scope, sessionLibrary) {
                MusicPlayback(scope, preferredLyricsSource) { type, track ->
                    sessionLibrary.recordPlaybackEvent(type, track)
                }
            }
            val playbackState by playback.state.collectAsState()
            val spectrumBars by playback.spectrumBars.collectAsState()
            val exportService = remember {
                val resolver = YouTubeStreamResolver()
                AudioExportService(
                    streamResolver = { videoId ->
                        val s = resolver.resolveAudioStream(videoId)
                        ResolvedAudioStream(
                            audioUrl = s.audioUrl,
                            mimeType = s.mimeType,
                            headers = s.headers,
                            contentLengthBytes = s.contentLengthBytes,
                        )
                    },
                )
            }
            val exportJobs by exportService.jobs.collectAsState()
            var trackPendingExport by remember { mutableStateOf<MusicTrack?>(null) }
            var audioPreferences by remember {
                mutableStateOf(AudioPreferences.fromSettings(sessionLibraryState.settings))
            }
            LaunchedEffect(sessionLibraryState.settings) {
                val persistedAudioPreferences = AudioPreferences.fromSettings(sessionLibraryState.settings)
                if (persistedAudioPreferences != audioPreferences) {
                    audioPreferences = persistedAudioPreferences
                }
            }
            LaunchedEffect(playback, audioPreferences) {
                playback.setAudioPreferences(audioPreferences)
            }
            LaunchedEffect(playback, sessionLibraryState.lyricOffsetsMs) {
                playback.setLyricOffsetLookup { videoId -> sessionLibraryState.lyricOffsetsMs[videoId] ?: 0L }
            }
            LaunchedEffect(
                listeningStatisticsTracker,
                playbackState.current?.videoId,
                playbackState.isPlaying,
                playbackState.positionMs / 1_000L,
                playbackState.durationMs,
                playbackState.error,
                playbackState.playbackRequestId,
            ) {
                listeningStatisticsTracker.onState(playbackState)
            }
            DisposableEffect(listeningStatisticsTracker) {
                onDispose { listeningStatisticsTracker.closeSession() }
            }
            LaunchedEffect(playback, sessionLibraryState.lyricOffsetsMs) {
                playback.setLyricOffsetLookup { videoId -> sessionLibraryState.lyricOffsetsMs[videoId] ?: 0L }
            }
            var volume by remember {
                mutableFloatStateOf(
                    sessionLibraryState.settings["playback.volume"]?.toFloatOrNull()?.coerceIn(0f, 1f) ?: 1f,
                )
            }
            LaunchedEffect(volume) {
                playback.setVolume(volume.toDouble())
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
                DynamicIslandOverlayCompose(
                    onTogglePlayback = playback::togglePlayback,
                    onPrevious = playback::previous,
                    onNext = playback::next,
                    onToggleShuffle = playback::toggleShuffle,
                    onCycleRepeat = playback::cycleRepeatMode,
                    onSeek = playback::seekTo,
                    onToggleLyrics = { islandLyricsVisible = !islandLyricsVisible },
                    onOpenNowPlaying = {
                        page = AppPage.NOW_PLAYING
                        (window as? java.awt.Frame)?.let { frame ->
                            frame.extendedState = frame.extendedState and java.awt.Frame.ICONIFIED.inv()
                        }
                        window.isVisible = true
                        window.toFront()
                    },
                )
            }
            var spotifyPlaylistUrl by remember { mutableStateOf("") }
            var spotifyPlaylist by remember { mutableStateOf<SpotifyPlaylist?>(null) }
            var spotifyMatches by remember { mutableStateOf<List<SpotifyTrackMatch>>(emptyList()) }
            var spotifyProgress by remember { mutableStateOf<String?>(null) }
            var spotifyBusy by remember { mutableStateOf(false) }
            var spotifyMessage by remember { mutableStateOf<String?>(null) }
            var spotifyError by remember { mutableStateOf<String?>(null) }
            var youtubePlaylistUrl by remember { mutableStateOf("") }
            var youtubeBusy by remember { mutableStateOf(false) }
            var youtubeProgress by remember { mutableStateOf<String?>(null) }
            var youtubeMessage by remember { mutableStateOf<String?>(null) }
            var youtubeError by remember { mutableStateOf<String?>(null) }
            var user by remember { mutableStateOf<RosavieUser?>(null) }
            var syncStatus by remember { mutableStateOf("Mode Lokal") }
            val firebaseConfig = remember { FirebaseSync.loadConfig() }
            val firebase = remember(firebaseConfig) { FirebaseSync(firebaseConfig) }
            val googleYouTube = remember { GoogleYouTubeClient() }
            val credentialStore = remember { DpapiCredentialStore() }
            var storedAuthBundle by remember { mutableStateOf<StoredAuthBundle?>(null) }
            val authBundleMutex = remember { Mutex() }
            var persistedGoogleSession by remember { mutableStateOf<GoogleYouTubeSession?>(null) }
            var googleYouTubeData by remember { mutableStateOf(GoogleYouTubeData()) }
            suspend fun persistAuthBundle(update: (StoredAuthBundle) -> StoredAuthBundle) {
                authBundleMutex.withLock {
                    val next = update(storedAuthBundle ?: StoredAuthBundle())
                    storedAuthBundle = next
                    withContext(Dispatchers.IO) { credentialStore.save(next) }
                }
            }
            val activeGoogleClientId = GoogleYouTubeClient.resolveClientId(
                sessionLibraryState.settings[GoogleYouTubeClient.CLIENT_ID_SETTING_KEY]
                    ?.takeIf(String::isNotBlank)
                    ?: firebaseConfig.googleClientId,
            )
            val activeGoogleClientSecret = GoogleYouTubeClient.resolveClientSecret(firebaseConfig.clientSecret)
            DisposableEffect(firebase, googleYouTube) {
                onDispose {
                    firebase.close()
                    googleYouTube.close()
                }
            }
            LaunchedEffect(Unit) {
                val loaded = withContext(Dispatchers.IO) { runCatching { credentialStore.load() }.getOrNull() }
                val legacy = GoogleYouTubeClient.loadSession(sessionLibraryState.settings)
                val bundle = if (loaded?.googleYouTubeSession == null && legacy != null) {
                    (loaded ?: StoredAuthBundle()).copy(googleYouTubeSession = legacy).also {
                        withContext(Dispatchers.IO) { runCatching { credentialStore.save(it) } }
                    }
                } else loaded
                storedAuthBundle = bundle
                persistedGoogleSession = bundle?.googleYouTubeSession
                if (sessionLibraryState.settings.containsKey(GoogleYouTubeClient.SESSION_SETTING_KEY)) {
                    sessionLibrary.setSetting(GoogleYouTubeClient.SESSION_SETTING_KEY, "")
                }
                bundle?.firebaseSession?.let { stored ->
                    val restored = stored.toRosavieUser()
                    user = restored
                    runCatching {
                        val (freshUser, cloud) = firebase.pull(restored)
                        user = freshUser
                        val next = (storedAuthBundle ?: StoredAuthBundle()).copy(firebaseSession = freshUser.toStoredSession())
                        storedAuthBundle = next
                        withContext(Dispatchers.IO) { credentialStore.save(next) }
                        if (cloud != null) sessionLibrary.replaceState(mergeLibraryStates(sessionLibrary.state.value, cloud))
                    }.onFailure {
                        user = null
                        syncStatus = "Mode Lokal"
                    }
                }
            }
            LaunchedEffect(persistedGoogleSession, homeSeed) {
                val session = persistedGoogleSession ?: run {
                    googleYouTubeData = GoogleYouTubeData()
                    return@LaunchedEffect
                }
                runCatching {
                    val (refreshed, data) = googleYouTube.fetchYouTubeData(
                        session = session,
                        clientId = activeGoogleClientId,
                        clientSecret = activeGoogleClientSecret.orEmpty(),
                    )
                    if (refreshed != session) {
                        persistedGoogleSession = refreshed
                        persistAuthBundle { it.copy(googleYouTubeSession = refreshed) }
                    }
                    googleYouTubeData = data
                }.onFailure { failure ->
                    if (failure is CancellationException) throw failure
                    persistedGoogleSession = null
                    googleYouTubeData = GoogleYouTubeData()
                    youtubeError = "Sesi Google kedaluwarsa. Silakan login ulang."
                    persistAuthBundle { it.copy(googleYouTubeSession = null) }
                }
            }
            var selectedPlaylistId by remember { mutableStateOf<String?>(null) }
            var selectedMixResult by remember { mutableStateOf<MusicSearchResult?>(null) }
            var mixTracks by remember { mutableStateOf<List<MusicTrack>>(emptyList()) }
            var mixLoading by remember { mutableStateOf(false) }
            var mixError by remember { mutableStateOf<String?>(null) }
            var mixRequest by remember { mutableStateOf(0) }
            var playlistDialogState by remember { mutableStateOf<PlaylistDialogState?>(null) }
            var aiPlaylistDialogOpen by remember { mutableStateOf(false) }
            var importSharedPlaylistOpen by remember { mutableStateOf(false) }
            var playlistPendingShare by remember { mutableStateOf<LocalMusicPlaylist?>(null) }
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
                    if (refreshed != activeUser) {
                        user = refreshed
                        persistAuthBundle { it.copy(firebaseSession = refreshed.toStoredSession()) }
                    }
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
            val discordRpcEnabled = sessionLibraryState.settings[DiscordPresenceService.ENABLED_SETTING_KEY]
                ?.toBooleanStrictOrNull() ?: true
            val discordClientId = sessionLibraryState.settings[DiscordPresenceService.CLIENT_ID_SETTING_KEY]
                ?.takeIf(String::isNotBlank) ?: DiscordPresenceService.DEFAULT_CLIENT_ID
            val discordPresence = remember(sessionLibrary) {
                DiscordPresenceService(
                    clientIdProvider = {
                        sessionLibrary.state.value.settings[DiscordPresenceService.CLIENT_ID_SETTING_KEY]
                            ?.takeIf(String::isNotBlank) ?: DiscordPresenceService.DEFAULT_CLIENT_ID
                    },
                    enabledProvider = {
                        sessionLibrary.state.value.settings[DiscordPresenceService.ENABLED_SETTING_KEY]
                            ?.toBooleanStrictOrNull() ?: true
                    },
                )
            }
            DisposableEffect(discordPresence) {
                onDispose { discordPresence.close() }
            }
            LaunchedEffect(
                discordRpcEnabled,
                discordClientId,
                playbackState.current,
                playbackState.isPlaying,
                playbackState.durationMs,
                playbackState.positionMs / 15_000L,
            ) {
                discordPresence.update(playbackState)
            }
            val globalHotkeysEnabled = sessionLibraryState.settings[GlobalHotkeys.ENABLED_SETTING_KEY]
                ?.toBooleanStrictOrNull() ?: true
            val globalHotkeys = remember(playback) {
                GlobalHotkeys(
                    onPlayPause = { scope.launch(Dispatchers.Main) { playback.togglePlayback() } },
                    onNext = { scope.launch(Dispatchers.Main) { playback.next() } },
                    onPrevious = { scope.launch(Dispatchers.Main) { playback.previous() } },
                    onStop = {
                        scope.launch(Dispatchers.Main) {
                            if (playback.state.value.isPlaying) playback.togglePlayback()
                        }
                    },
                )
            }
            LaunchedEffect(globalHotkeysEnabled) {
                globalHotkeys.setEnabled(globalHotkeysEnabled)
            }
            DisposableEffect(globalHotkeys) {
                onDispose { globalHotkeys.close() }
            }
            var queueRestored by remember { mutableStateOf(false) }
            LaunchedEffect(Unit) {
                if (!queueRestored) {
                    queueRestored = true
                    val saved = sessionLibrary.state.value
                    if (saved.lastQueue.isNotEmpty() && saved.lastQueueIndex in saved.lastQueue.indices) {
                        playback.playQueue(
                            tracks = saved.lastQueue,
                            startAt = saved.lastQueueIndex,
                            initialPositionMs = saved.lastPositionMs,
                            autoPlay = false,
                        )
                    }
                }
            }
            LaunchedEffect(
                playbackState.queue,
                playbackState.currentIndex,
                playbackState.positionMs / 5_000L,
            ) {
                if (queueRestored && playbackState.queue.isNotEmpty() && playbackState.currentIndex in playbackState.queue.indices) {
                    sessionLibrary.saveLastQueue(
                        queue = playbackState.queue,
                        index = playbackState.currentIndex,
                        positionMs = playbackState.positionMs,
                    )
                }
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
            LaunchedEffect(isMinimized) {
                // Minimizing always enters the compact two-line mode first.
                if (isMinimized) islandLyricsVisible = false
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
            LaunchedEffect(playbackPreferences.speed) {
                playback.setPlaybackSpeed(playbackPreferences.speed)
            }
            LaunchedEffect(playbackPreferences.sleepTimerMinutes) {
                playback.setSleepTimer(playbackPreferences.sleepTimerMinutes)
            }
            LaunchedEffect(playbackPreferences.stopAfterCurrentTrack) {
                playback.setStopAfterCurrentTrack(playbackPreferences.stopAfterCurrentTrack)
            }
            val activeLyricIndex = playbackState.lyrics.lines.indexOfLast { it.startMs <= playbackState.positionMs }
            val karaokeTick = playbackState.positionMs / 150L
            LaunchedEffect(
                islandEnabled,
                isMinimized,
                islandLyricsVisible,
                playbackState.current,
                playbackState.isLoading,
                playbackState.isPlaying,
                playbackState.error,
                playbackState.lyrics,
                activeLyricIndex,
                karaokeTick,
            ) {
                if (islandEnabled && isMinimized && playbackState.current != null) {
                    island.update(playbackState, islandLyricsVisible)
                } else {
                    island.hide()
                }
            }

            fun runSpotifyAction(action: suspend () -> Unit) {
                if (spotifyBusy) return
                spotifyBusy = true
                spotifyError = null
                scope.launch {
                    try { action() }
                    catch (cancelled: CancellationException) { throw cancelled }
                    catch (failure: Exception) { spotifyError = failure.message ?: "Spotify request failed." }
                    finally { spotifyBusy = false; spotifyProgress = null }
                }
            }

            fun runYouTubePublicAction(action: suspend () -> Unit) {
                if (youtubeBusy) return
                youtubeBusy = true
                youtubeError = null
                youtubeMessage = null
                scope.launch {
                    try { action() }
                    catch (cancelled: CancellationException) { throw cancelled }
                    catch (failure: Exception) { youtubeError = failure.message ?: "YouTube request failed." }
                    finally { youtubeBusy = false; youtubeProgress = null }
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

            fun loadHome(refresh: Boolean = false) {
                if (refresh) homeSeed += 1
                val activeSeed = homeSeed
                val request = homeRequest + 1
                homeRequest = request
                homeLoading = true
                homeError = null
                scope.launch {
                    try {
                        val sections = repository.homeSections(activeSeed)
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

            suspend fun completeSignIn(authenticated: RosavieUser): RosavieUser {
                user = authenticated
                persistAuthBundle { it.copy(firebaseSession = authenticated.toStoredSession()) }
                syncStatus = "Menyinkronkan…"
                val (cloudUser, cloud) = firebase.pull(authenticated)
                if (cloud != null) sessionLibrary.replaceState(mergeLibraryStates(sessionLibraryState, cloud))
                val merged = sessionLibrary.state.value.copy(playEvents = emptyList())
                val pushedUser = firebase.push(cloudUser, merged)
                user = pushedUser
                persistAuthBundle { it.copy(firebaseSession = pushedUser.toStoredSession()) }
                lastSyncedState = merged
                syncStatus = "Tersinkronisasi"
                return pushedUser
            }

            fun navigateTo(target: AppPage) {
                if (target != page) {
                    pageHistory.add(page)
                    if (pageHistory.size > 20) pageHistory.removeAt(0)
                    page = target
                }
            }

            fun navigateBack() {
                if (searchActive) {
                    clearSearchToHome()
                } else if (pageHistory.isNotEmpty()) {
                    page = pageHistory.removeAt(pageHistory.lastIndex)
                }
            }

            fun openMixResult(result: MusicSearchResult) {
                val request = mixRequest + 1
                mixRequest = request
                selectedMixResult = result
                mixTracks = emptyList()
                mixError = null
                mixLoading = true
                navigateTo(AppPage.MIX_DETAIL)
                scope.launch {
                    try {
                        val tracks = repository.tracksFor(result)
                        if (request == mixRequest) {
                            mixTracks = tracks
                            if (tracks.isEmpty()) mixError = "Tidak ada lagu yang dapat diputar dari mix ini."
                        }
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: Exception) {
                        if (request == mixRequest) mixError = failure.message ?: "Daftar lagu mix gagal dimuat."
                    } finally {
                        if (request == mixRequest) mixLoading = false
                    }
                }
            }

            val themePalette = RosavieThemeTokens.colors

            CompositionLocalProvider(LocalOnExportTrack provides { trackPendingExport = it }) {
            BoxWithConstraints(
                modifier = Modifier.fillMaxSize().background(themePalette.backgroundBrush()),
            ) {
                val compactSidebar = maxWidth < 960.dp
                val showCompanion = maxHeight >= 640.dp

                Column(modifier = Modifier.fillMaxSize()) {
                    Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        Sidebar(
                            selected = page,
                            searchActive = searchActive,
                            canGoBack = searchActive || pageHistory.isNotEmpty(),
                            compact = compactSidebar,
                            showCompanion = showCompanion,
                            isMinimized = isMinimized,
                            onBack = ::navigateBack,
                            onSelect = { target ->
                                if (target == AppPage.HOME) clearSearchToHome() else navigateTo(target)
                            },
                            onOpenSearch = {
                                if (page != AppPage.HOME && page != AppPage.EXPLORE) {
                                    navigateTo(AppPage.HOME)
                                }
                                searchActive = true
                            },
                            onCompanionClick = { navigateTo(AppPage.SETTINGS) },
                        )

                        Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                            val nonHomeTopPadding = if ((page == AppPage.HOME || page == AppPage.EXPLORE) && !searchActive) 0.dp else 74.dp

                            Row(modifier = Modifier.fillMaxSize()) {
                                Box(modifier = Modifier.weight(1f).fillMaxHeight().padding(top = nonHomeTopPadding)) {
                                    val youtubeUserSections = remember(googleYouTubeData) {
                                        buildList {
                                            if (googleYouTubeData.playlists.isNotEmpty()) {
                                                add(HomeMusicSection("Your YouTube Playlists", googleYouTubeData.playlists))
                                            }
                                            if (googleYouTubeData.likedTracks.isNotEmpty()) {
                                                add(
                                                    HomeMusicSection(
                                                        "Your YouTube Likes",
                                                        googleYouTubeData.likedTracks.map { t ->
                                                            MusicSearchResult(
                                                                id = t.videoId,
                                                                title = t.title,
                                                                subtitle = t.artist,
                                                                thumbnailUrl = t.thumbnailUrl,
                                                                category = MusicSearchCategory.SONGS,
                                                                track = t,
                                                            )
                                                        },
                                                    ),
                                                )
                                            }
                                        }
                                    }
                                    when (page) {
                                        AppPage.HOME, AppPage.EXPLORE -> HomeScreen(
                                            modifier = Modifier.fillMaxSize(),
                                            isMinimized = isMinimized,
                                            recentTracks = sessionLibraryState.recentTracks,
                                            likedCount = sessionLibraryState.likedTracks.size,
                                            searchHistory = sessionLibraryState.searchHistory,
                                            onSearchHistorySelected = { selectedQuery ->
                                                searchSongs(searchCategory, selectedQuery)
                                            },
                                            onRemoveSearchHistory = sessionLibrary::removeSearch,
                                            onClearSearchHistory = sessionLibrary::clearSearchHistory,
                                            sections = youtubeUserSections + homeSections,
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
                                            onRetry = { loadHome(refresh = false) },
                                            onRefresh = { loadHome(refresh = true) },
                                            onExploreMore = { searchSongs(MusicSearchCategory.SONGS, query.ifBlank { "Top Hits" }) },
                                            onOpenHistory = { navigateTo(AppPage.HISTORY) },
                                            onOpenPlaylists = { navigateTo(AppPage.PLAYLISTS) },
                                            onOpenLiked = { navigateTo(AppPage.LIKED) },
                                            onSelectPlaylist = { playlistId ->
                                                selectedPlaylistId = playlistId
                                                navigateTo(AppPage.PLAYLIST_DETAIL)
                                            },
                                            onSelectMix = ::openMixResult,
                                            onSelectResult = { result ->
                                                val track = result.track
                                                if (track != null) {
                                                    playback.playQueue(listOf(track), 0)
                                                    navigateTo(AppPage.NOW_PLAYING)
                                                } else {
                                                    openSearchResult(result)
                                                }
                                            },
                                            onPlaySearchResult = ::playSearchResult,
                                            onPlay = { track -> playback.playQueue(listOf(track), 0); navigateTo(AppPage.NOW_PLAYING) },
                                            onPlayQueue = { tracks, index -> playback.playQueue(tracks, index); navigateTo(AppPage.NOW_PLAYING) },
                                            onToggleLiked = sessionLibrary::toggleLiked,
                                            onPlayNext = playback::playNext,
                                            onAddToQueue = playback::addToQueue,
                                            onAddTracksToQueue = playback::addTracksToQueue,
                                            onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                            onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                        )
                                        AppPage.PLAYLISTS -> PlaylistsOverviewScreen(
                                            modifier = Modifier.fillMaxSize(),
                                            playlists = sessionLibraryState.playlists,
                                            likedCount = sessionLibraryState.likedTracks.size,
                                            onCreatePlaylist = { playlistDialogState = PlaylistDialogState.Create() },
                                            onGenerateAiPlaylist = { aiPlaylistDialogOpen = true },
                                            onImportSharedPlaylist = { importSharedPlaylistOpen = true },
                                            onSelectPlaylist = { playlistId ->
                                                selectedPlaylistId = playlistId
                                                navigateTo(AppPage.PLAYLIST_DETAIL)
                                            },
                                            onDeletePlaylist = { playlistToDelete = it },
                                            onOpenLiked = { navigateTo(AppPage.LIKED) },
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
                                    playbackSpeed = playbackPreferences.speed,
                                    onPlaybackSpeedChange = {
                                        sessionLibrary.setSetting("playback.speed", it.toString())
                                        playback.setPlaybackSpeed(it)
                                    },
                                    sleepTimerLabel = sleepTimerLabel(playbackPreferences),
                                    onSleepTimerChange = { minutes ->
                                        sessionLibrary.setSetting("playback.sleepTimerMinutes", minutes?.toString().orEmpty())
                                        if (minutes == null) playback.cancelSleepTimer() else playback.setSleepTimer(minutes)
                                        settingsMessage = if (minutes == null) "Timer tidur dinonaktifkan." else "Timer tidur diatur: $minutes menit."
                                    },
                                    stopAfterCurrentTrack = playbackState.stopAfterCurrentTrack,
                                    onStopAfterCurrentTrackChange = { enabled ->
                                        sessionLibrary.setSetting("playback.stopAfterCurrentTrack", enabled.toString())
                                        playback.setStopAfterCurrentTrack(enabled)
                                        settingsMessage = if (enabled) "Pemutaran akan berhenti setelah lagu ini." else "Pemutaran berlanjut ke lagu berikutnya."
                                    },
                                    audioPreferences = audioPreferences,
                                    audioStreamInfo = playbackState.audioStreamInfo,
                                    audioEngine = playbackState.audioEngine,
                                    integratedLufs = playbackState.integratedLufs,
                                    truePeakDbtp = playbackState.truePeakDbtp,
                                    loudnessAnalysisPending = playbackState.loudnessAnalysisPending,
                                    loudnessAnalysisError = playbackState.loudnessAnalysisError,
                                    loudnessNormalizationApplied = playbackState.loudnessNormalizationApplied,
                                    equalizerError = playbackState.equalizerError,
                                    onAudioPreferencesChange = { audioPreferences = it },
                                    onAudioPreferencesCommit = { committed ->
                                        audioPreferences = committed
                                        sessionLibrary.setSettings(committed.toSettings())
                                    },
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
                                    discordRpcEnabled = discordRpcEnabled,
                                    onDiscordRpcEnabledChange = { enabled ->
                                        sessionLibrary.setSetting(DiscordPresenceService.ENABLED_SETTING_KEY, enabled.toString())
                                    },
                                    discordClientId = discordClientId,
                                    onDiscordClientIdChange = { nextId ->
                                        sessionLibrary.setSetting(DiscordPresenceService.CLIENT_ID_SETTING_KEY, nextId.trim())
                                    },
                                    globalHotkeysEnabled = globalHotkeysEnabled,
                                    onGlobalHotkeysEnabledChange = { enabled ->
                                        sessionLibrary.setSetting(GlobalHotkeys.ENABLED_SETTING_KEY, enabled.toString())
                                    },
                                )
                                AppPage.LIBRARY -> SpotifyLibraryScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    playlistUrl = spotifyPlaylistUrl,
                                    onPlaylistUrlChange = { spotifyPlaylistUrl = it },
                                    youtubePlaylistUrl = youtubePlaylistUrl,
                                    onYoutubePlaylistUrlChange = { youtubePlaylistUrl = it },
                                    youtubeBusy = youtubeBusy,
                                    youtubeProgress = youtubeProgress,
                                    youtubeMessage = youtubeMessage,
                                    youtubeError = youtubeError,
                                    onYoutubeImport = {
                                        runYouTubePublicAction {
                                            youtubeProgress = "Memuat playlist YouTube..."
                                            val imported = youtubePublicPlaylist.importPlaylist(youtubePlaylistUrl)
                                            sessionLibrary.savePlaylist(LocalMusicPlaylist(imported.id, imported.name, imported.tracks))
                                            youtubeMessage = "${imported.tracks.size} lagu dari ${imported.name} tersimpan di Pustaka."
                                        }
                                    },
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
                                    onPrevious = playback::previous,
                                    onTogglePlayback = playback::togglePlayback,
                                    onNext = playback::next,
                                    onToggleShuffle = playback::toggleShuffle,
                                    onCycleRepeat = playback::cycleRepeatMode,
                                    onSeek = playback::seekTo,
                                    onAdjustLyricOffset = { deltaMs ->
                                        val videoId = playbackState.current?.videoId ?: return@NowPlayingScreen
                                        val nextOffset = if (deltaMs == 0L) 0L else playbackState.lyricOffsetMs + deltaMs
                                        sessionLibrary.setLyricOffset(videoId, nextOffset)
                                        playback.updateLyricOffset(nextOffset)
                                    },
                                    onLoadLocalLrc = {
                                        val chooser = JFileChooser().apply {
                                            dialogTitle = "Pilih file lirik (.lrc)"
                                            fileFilter = javax.swing.filechooser.FileNameExtensionFilter("LRC Lyrics (*.lrc)", "lrc")
                                        }
                                        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
                                            chooser.selectedFile?.toPath()?.let(playback::loadLocalLyrics)
                                        }
                                    },
                                    spectrumBars = spectrumBars,
                                    onToggleKaraoke = {
                                        val enabled = !playbackState.karaokeModeEnabled
                                        audioPreferences = audioPreferences.copy(karaokeModeEnabled = enabled)
                                        sessionLibrary.setSettings(audioPreferences.toSettings())
                                        playback.setAudioPreferences(audioPreferences)
                                    },
                                )
                                AppPage.DOWNLOADS -> DownloadsScreen(
                                    Modifier.fillMaxSize(),
                                    exportJobs = exportJobs,
                                    onCancelExport = exportService::cancelExport,
                                    onRemoveExport = exportService::removeJob,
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
                                            onSharePlaylist = { playlistPendingShare = activePlaylist },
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
                                AppPage.MIX_DETAIL -> {
                                    val activeMix = selectedMixResult
                                    if (activeMix != null) {
                                        MixSongsDetailScreen(
                                            modifier = Modifier.fillMaxSize(),
                                            mix = activeMix,
                                            tracks = mixTracks,
                                            loading = mixLoading,
                                            error = mixError,
                                            allPlaylists = sessionLibraryState.playlists,
                                            isLiked = { track -> sessionLibraryState.likedTracks.any { it.videoId == track.videoId } },
                                            onBack = ::navigateBack,
                                            onRetry = { openMixResult(activeMix) },
                                            onPlayAll = {
                                                if (mixTracks.isNotEmpty()) {
                                                    playback.playQueue(mixTracks, 0)
                                                    page = AppPage.NOW_PLAYING
                                                }
                                            },
                                            onShufflePlay = {
                                                if (mixTracks.isNotEmpty()) {
                                                    playback.playQueue(mixTracks.shuffled(), 0)
                                                    page = AppPage.NOW_PLAYING
                                                }
                                            },
                                            onPlayAt = { index ->
                                                if (index in mixTracks.indices) {
                                                    playback.playQueue(mixTracks, index)
                                                    page = AppPage.NOW_PLAYING
                                                }
                                            },
                                            onPlayQueue = { tracks, index ->
                                                playback.playQueue(tracks, index)
                                                page = AppPage.NOW_PLAYING
                                            },
                                            onToggleLiked = sessionLibrary::toggleLiked,
                                            onPlayNext = playback::playNext,
                                            onAddToQueue = playback::addToQueue,
                                            onAddTracksToQueue = playback::addTracksToQueue,
                                            onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                                            onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                                        )
                                    } else {
                                        EmptyLibraryScreen(Modifier.fillMaxSize(), "Mix Songs tidak ditemukan")
                                    }
                                }
                                        AppPage.STATS -> StatisticsScreen(
                                            Modifier.fillMaxSize(),
                                            recentTracks = sessionLibraryState.recentTracks,
                                            playCounts = sessionLibraryState.playCounts,
                                            likedCount = sessionLibraryState.likedTracks.size,
                                        )
                                        AppPage.MONTHLY_WRAPPED -> MonthlyWrappedScreen(
                                            modifier = Modifier.fillMaxSize(),
                                            report = wrappedReport,
                                            availableMonths = wrappedMonths,
                                            storyState = wrappedStory,
                                            onMonthChange = { nextMonth ->
                                                wrappedMonth = nextMonth
                                                wrappedStory = wrappedStory.close()
                                            },
                                            onOpenStory = { wrappedStory = wrappedStory.open(wrappedReport) },
                                            onCloseStory = { wrappedStory = wrappedStory.close() },
                                            onStoryPrevious = { wrappedStory = wrappedStory.previous() },
                                            onStoryNext = { wrappedStory = wrappedStory.next() },
                                            onPlayTopSongs = {
                                                val songs = wrappedReport.topSongs.map { it.track }
                                                if (songs.isNotEmpty()) {
                                                    playback.playQueue(songs, 0)
                                                    wrappedStory = wrappedStory.close()
                                                    navigateTo(AppPage.NOW_PLAYING)
                                                }
                                            },
                                        )
                                    }
                                }
                                androidx.compose.animation.AnimatedVisibility(
                                    visible = queueDrawerOpen,
                                    enter = androidx.compose.animation.slideInHorizontally { it } + androidx.compose.animation.fadeIn(),
                                    exit = androidx.compose.animation.slideOutHorizontally { it } + androidx.compose.animation.fadeOut(),
                                ) {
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

                            // SeamlessTopBar overlaid so HeroBackground bleeds full-bleed behind Search & ProfileAvatar on Home
                            SeamlessTopBar(
                                query = query,
                                onQueryChange = { query = it },
                                onSearch = { searchSongs(searchCategory) },
                                onHomeClick = ::clearSearchToHome,
                                isMaximized = isMaximized,
                                onMinimize = onMinimize,
                                onToggleMaximize = onToggleMaximize,
                                onCloseWindow = onCloseWindow,
                                auth = {
                                    AuthControls(
                                        user = user,
                                        syncStatus = syncStatus,
                                        googleYouTubeSession = persistedGoogleSession,
                                        onOpenCustomize = { navigateTo(AppPage.SETTINGS) },
                                        onGoogleSignIn = {
                                            val result = googleYouTube.signIn(activeGoogleClientId, activeGoogleClientSecret.orEmpty())
                                            persistedGoogleSession = result.youtubeSession
                                            persistAuthBundle { it.copy(googleYouTubeSession = result.youtubeSession) }
                                            if (firebase.configured) {
                                                val authenticated = firebase.signInWithGoogleIdToken(result.idToken)
                                                completeSignIn(authenticated)
                                            }
                                        },
                                        onSignOut = {
                                            user = null
                                            lastSyncedState = null
                                            syncStatus = "Mode Lokal"
                                            scope.launch {
                                                persistAuthBundle { it.copy(firebaseSession = null) }
                                            }
                                        },
                                        onGoogleYouTubeSignOut = {
                                            persistedGoogleSession = null
                                            scope.launch {
                                                persistAuthBundle { it.copy(googleYouTubeSession = null) }
                                            }
                                            googleYouTubeData = GoogleYouTubeData()
                                        },
                                    )
                                },
                            )
                        }
                    }

                    libraryStorageError?.let { storageError -> StorageErrorBanner(storageError) }
                    MiniPlayer(
                        state = playbackState,
                        playlists = sessionLibraryState.playlists,
                        queueOpen = queueDrawerOpen,
                        volume = volume,
                        onVolumeChange = { nextVol ->
                            volume = nextVol
                            sessionLibrary.setSetting("playback.volume", nextVol.toString())
                        },
                        onToggleQueue = { queueDrawerOpen = !queueDrawerOpen },
                        onToggleFullscreen = onToggleMaximize,
                        onPrevious = playback::previous,
                        onToggle = playback::togglePlayback,
                        onNext = playback::next,
                        onToggleShuffle = playback::toggleShuffle,
                        onCycleRepeat = playback::cycleRepeatMode,
                        onOpenNowPlaying = { navigateTo(AppPage.NOW_PLAYING) },
                        onSeek = playback::seekTo,
                        onPlayNext = playback::playNext,
                        onAddToQueue = playback::addToQueue,
                        onToggleTrackInPlaylist = sessionLibrary::toggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = { track -> playlistDialogState = PlaylistDialogState.Create(track) },
                    )
                }
            }
            if (aiPlaylistDialogOpen) {
                AiPlaylistGeneratorDialog(
                    state = sessionLibraryState,
                    onDismiss = { aiPlaylistDialogOpen = false },
                    onPlayPreview = { tracks ->
                        if (tracks.isNotEmpty()) {
                            playback.playQueue(tracks, 0)
                            page = AppPage.NOW_PLAYING
                        }
                    },
                    onSavePlaylist = { name, description, tracks ->
                        val newId = sessionLibrary.createPlaylist(
                            name = name,
                            description = description,
                            initialTracks = tracks,
                        )
                        selectedPlaylistId = newId
                        page = AppPage.PLAYLIST_DETAIL
                    },
                )
            }
            if (importSharedPlaylistOpen) {
                PlaylistShareImportDialog(
                    onDismiss = { importSharedPlaylistOpen = false },
                    onImportConfirmed = { payload ->
                        val newId = sessionLibrary.createPlaylist(
                            name = payload.name,
                            description = payload.description,
                            initialTracks = PlaylistShareCodec.toMusicTracks(payload),
                        )
                        selectedPlaylistId = newId
                        page = AppPage.PLAYLIST_DETAIL
                    },
                )
            }
            playlistPendingShare?.let { playlist ->
                PlaylistShareExportDialog(
                    playlist = playlist,
                    onDismiss = { playlistPendingShare = null },
                )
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
                DeletePlaylistDialog(
                    playlist = selected,
                    onConfirm = {
                        sessionLibrary.removePlaylist(selected.id)
                        if (selectedPlaylistId == selected.id) {
                            selectedPlaylistId = null
                            if (page == AppPage.PLAYLIST_DETAIL) page = AppPage.HOME
                        }
                        playlistToDelete = null
                    },
                    onDismiss = { playlistToDelete = null },
                )
            }
            trackPendingExport?.let { track ->
                val savedDir = sessionLibraryState.settings["export.directory"]
                    ?.takeIf(String::isNotBlank)
                    ?.let { java.nio.file.Path.of(it) }
                    ?: defaultExportDirectory()
                AudioExportDialog(
                    track = track,
                    initialDirectory = savedDir,
                    onDismiss = { trackPendingExport = null },
                    onConfirm = { format, dir ->
                        sessionLibrary.setSetting("export.directory", dir.toAbsolutePath().toString())
                        exportService.enqueueExport(track, format, dir)
                        trackPendingExport = null
                        navigateTo(AppPage.DOWNLOADS)
                    },
                )
            }
            }
        }
    }
}
