package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.HorizontalScrollbar
import androidx.compose.foundation.Image
import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.QueueMusic
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.nio.file.Files
import java.nio.file.Path as JPath
import java.time.LocalTime

@Composable
internal fun HomeScreen(
    modifier: Modifier,
    isMinimized: Boolean,
    recentTracks: List<MusicTrack>,
    likedCount: Int,
    searchHistory: List<String>,
    onSearchHistorySelected: (String) -> Unit,
    onRemoveSearchHistory: (String) -> Unit,
    onClearSearchHistory: () -> Unit,
    sections: List<HomeMusicSection>,
    loading: Boolean,
    error: String?,
    searchActive: Boolean,
    query: String,
    searchResults: List<MusicSearchResult>,
    searchCategory: MusicSearchCategory,
    searchHeading: String?,
    searching: Boolean,
    searchError: String?,
    isLiked: (MusicTrack) -> Boolean,
    playlists: List<LocalMusicPlaylist>,
    onSearch: () -> Unit,
    onClearSearch: () -> Unit,
    onCategorySelect: (MusicSearchCategory) -> Unit,
    onRetry: () -> Unit,
    onRefresh: () -> Unit,
    onExploreMore: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenPlaylists: () -> Unit,
    onOpenLiked: () -> Unit,
    onSelectPlaylist: (String) -> Unit,
    onSelectMix: (MusicSearchResult) -> Unit,
    onSelectResult: (MusicSearchResult) -> Unit,
    onPlaySearchResult: (MusicSearchResult) -> Unit,
    onPlay: (MusicTrack) -> Unit,
    onPlayQueue: (List<MusicTrack>, Int) -> Unit,
    onToggleLiked: (MusicTrack) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onAddTracksToQueue: (List<MusicTrack>) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings
    val listState = rememberLazyListState()

    Box(modifier = modifier.fillMaxSize()) {
        if (searchActive) {
            SearchPanel(
                modifier = Modifier.fillMaxSize().padding(top = 74.dp),
                query = query,
                searchResults = searchResults,
                searchCategory = searchCategory,
                searchHeading = searchHeading,
                searching = searching,
                searchError = searchError,
                isLiked = isLiked,
                playlists = playlists,
                onClearSearch = onClearSearch,
                onCategorySelect = onCategorySelect,
                onSelectResult = onSelectResult,
                onPlaySearchResult = onPlaySearchResult,
                onPlayQueue = onPlayQueue,
                onToggleLiked = onToggleLiked,
                onPlayNext = onPlayNext,
                onAddToQueue = onAddToQueue,
                onAddTracksToQueue = onAddTracksToQueue,
                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
            )
        } else {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val wideLayout = maxWidth >= 1000.dp // content area >= 1000dp corresponds to window >= 1200dp

                val recommendedResults = remember(sections) {
                    sections.firstOrNull()?.results ?: emptyList()
                }
                val extraSections = remember(sections) {
                    if (sections.size > 1) sections.drop(1) else emptyList()
                }

                val onPlayMix: () -> Unit = {
                    val playable = sections.flatMap { it.results }.mapNotNull { it.track }
                    if (playable.isNotEmpty()) {
                        onPlayQueue(playable, 0)
                    } else if (recentTracks.isNotEmpty()) {
                        onPlayQueue(recentTracks, 0)
                    } else {
                        recommendedResults.firstOrNull()?.let(onSelectResult)
                    }
                }

                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp),
                ) {
                    item(key = "home-hero-and-main") {
                        if (wideLayout) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                // Hero full-bleed across top
                                HeroSection(
                                    spec = theme.spec,
                                    isMinimized = isMinimized,
                                    onPlayMix = onPlayMix,
                                    onExploreMore = onExploreMore,
                                    rightReserveDp = 288,
                                )

                                // Main content below hero + Right panel overlapping nicely
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 82.dp, start = 28.dp, end = 24.dp),
                                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                                ) {
                                    // Left/Center column below hero text
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(top = 294.dp),
                                        verticalArrangement = Arrangement.spacedBy(16.dp),
                                    ) {
                                        RecommendedSection(
                                            results = recommendedResults,
                                            loading = loading,
                                            error = error,
                                            playlists = playlists,
                                            onRetry = onRetry,
                                            onRefresh = onRefresh,
                                            onSeeAll = onExploreMore,
                                            onSelectResult = { result ->
                                                if (result.track == null && result.category == MusicSearchCategory.PLAYLISTS) {
                                                    onSelectMix(result)
                                                } else {
                                                    onSelectResult(result)
                                                }
                                            },
                                            onPlayNext = onPlayNext,
                                            onAddToQueue = onAddToQueue,
                                            onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                                            onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                                        )
                                    }

                                    // Right Panel (268dp)
                                    HomeRightPanel(
                                        recentTracks = recentTracks,
                                        playlists = playlists,
                                        likedCount = likedCount,
                                        onPlayTrack = onPlay,
                                        onOpenHistory = onOpenHistory,
                                        onOpenPlaylists = onOpenPlaylists,
                                        onOpenLiked = onOpenLiked,
                                        onSelectPlaylist = onSelectPlaylist,
                                        modifier = Modifier.width(268.dp).padding(top = 12.dp),
                                    )
                                }
                            }
                        } else {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                HeroSection(
                                    spec = theme.spec,
                                    isMinimized = isMinimized,
                                    onPlayMix = onPlayMix,
                                    onExploreMore = onExploreMore,
                                    rightReserveDp = 24,
                                )
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
                                    verticalArrangement = Arrangement.spacedBy(20.dp),
                                ) {
                                    RecommendedSection(
                                        results = recommendedResults,
                                        loading = loading,
                                        error = error,
                                        playlists = playlists,
                                        onRetry = onRetry,
                                        onRefresh = onRefresh,
                                        onSeeAll = onExploreMore,
                                        onSelectResult = { result ->
                                            if (result.track == null && result.category == MusicSearchCategory.PLAYLISTS) {
                                                onSelectMix(result)
                                            } else {
                                                onSelectResult(result)
                                            }
                                        },
                                        onPlayNext = onPlayNext,
                                        onAddToQueue = onAddToQueue,
                                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                                    )
                                    HomeRightPanel(
                                        recentTracks = recentTracks,
                                        playlists = playlists,
                                        likedCount = likedCount,
                                        onPlayTrack = onPlay,
                                        onOpenHistory = onOpenHistory,
                                        onOpenPlaylists = onOpenPlaylists,
                                        onOpenLiked = onOpenLiked,
                                        onSelectPlaylist = onSelectPlaylist,
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                            }
                        }
                    }

                    // Extra YouTube Music sections below
                    extraSections.forEachIndexed { index, section ->
                        item(key = "home-extra-heading-$index-${section.title}") {
                            Text(
                                text = section.title,
                                style = RosavieTypography.sectionTitle,
                                color = palette.textPrimary,
                                modifier = Modifier.padding(start = 28.dp, end = 28.dp, top = 20.dp, bottom = 10.dp),
                            )
                        }
                        item(key = "home-extra-row-$index-${section.title}") {
                            ScrollableMusicRow(
                                results = section.results,
                                keyPrefix = section.title,
                                playlists = playlists,
                                contentPadding = PaddingValues(horizontal = 28.dp),
                                onSelectResult = { result ->
                                    if (result.track == null && result.category == MusicSearchCategory.PLAYLISTS) {
                                        onSelectMix(result)
                                    } else {
                                        onSelectResult(result)
                                    }
                                },
                                onPlayNext = onPlayNext,
                                onAddToQueue = onAddToQueue,
                                onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                                onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                            )
                        }
                    }
                }
                VerticalScrollbar(
                    adapter = rememberScrollbarAdapter(listState),
                    modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight().padding(end = 4.dp, top = 8.dp, bottom = 8.dp),
                )
            }
        }
    }
}

@Composable
private fun HeroSection(
    spec: ThemeSpec,
    isMinimized: Boolean,
    onPlayMix: () -> Unit,
    onExploreMore: () -> Unit,
    rightReserveDp: Int,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings
    val heroMotion = rememberInfiniteTransition(label = "hero-background-motion")
    val heroPhase by heroMotion.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 25000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "hero-background-phase",
    )
    val motionEnabled = spec.animationEnabled && !isMinimized

    val bgBitmap = remember(spec.heroBackgroundId) {
        val builtIn = ThemeCatalog.builtInBackgrounds.firstOrNull { it.id == spec.heroBackgroundId }
        if (builtIn?.resourcePath != null) {
            ThemeImageCache.loadBitmap(builtIn.resourcePath, isCustomFile = false)
        } else {
            ThemeImageCache.loadBitmap(spec.heroBackgroundId, isCustomFile = true)
                ?: ThemeImageCache.loadBitmap(ThemeCatalog.builtInBackgrounds.first().resourcePath!!, isCustomFile = false)
        }
    }

    val charBitmap = remember(spec.heroCharacterId) {
        val id = spec.heroCharacterId
        if (id != null && id != "default_placeholder" && Files.isRegularFile(JPath.of(id))) {
            ThemeImageCache.loadBitmap(id, isCustomFile = true)
        } else {
            null
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(370.dp)
            .clip(RoundedCornerShape(0.dp)),
    ) {
        val heroW = constraints.maxWidth.toFloat()
        val heroH = constraints.maxHeight.toFloat()

        // L1: HeroBackground
        if (bgBitmap != null) {
            val zoom = spec.heroZoom.coerceIn(1f, 2f)
            val animatedZoom = zoom + if (motionEnabled) 0.05f * ((heroPhase + 1f) * 0.5f) else 0f
            val panX = (0.5f - spec.heroFocusX) * heroW * (zoom - 1f) * 0.5f
            val panY = (0.5f - spec.heroFocusY) * heroH * (zoom - 1f) * 0.5f
            Image(
                bitmap = bgBitmap,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = animatedZoom
                        scaleY = animatedZoom
                        translationX = panX + if (motionEnabled) heroPhase * 12f else 0f
                        translationY = panY
                    },
            )
        } else {
            Box(Modifier.fillMaxSize().background(palette.backgroundBrush()))
        }

        // L2: HeroCharacter (transparent character or explicit placeholder)
        if (spec.heroCharacterId != null) {
            val offsetX = spec.characterOffsetX * heroW
            val offsetY = spec.characterOffsetY * heroH
            if (charBitmap != null) {
                Image(
                    bitmap = charBitmap,
                    contentDescription = "Hero Character",
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.BottomEnd,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = (rightReserveDp - 12).coerceAtLeast(16).dp)
                        .height(330.dp)
                        .graphicsLayer {
                            scaleX = spec.characterScale
                            scaleY = spec.characterScale
                            translationX = offsetX
                            translationY = offsetY
                        },
                )
            } else if (spec.heroCharacterId == "default_placeholder") {
                // Explicit placeholder per rule 6 (no mockup slicing)
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = rightReserveDp.dp, bottom = 24.dp)
                        .graphicsLayer {
                            scaleX = spec.characterScale
                            scaleY = spec.characterScale
                            translationX = offsetX
                            translationY = offsetY
                        },
                    color = palette.surfacePanel.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(RosavieRadii.card),
                    border = BorderStroke(1.dp, palette.accent.copy(alpha = 0.45f)),
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text("Hero Character", color = palette.textPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        Text("Placeholder (Upload PNG)", color = palette.textSecondary, fontSize = 10.sp)
                    }
                }
            }
        }

        // L3: HeroOverlay (optional petals or ambient glow)
        if (spec.overlayId != null && spec.overlayId != "none" && spec.overlayAlpha > 0.01f) {
            HeroOverlayLayer(
                overlayId = spec.overlayId,
                alpha = spec.overlayAlpha,
                animationEnabled = spec.animationEnabled,
                isMinimized = isMinimized,
                accentColor = palette.accent,
                secondaryColor = palette.bubble,
                modifier = Modifier.fillMaxSize(),
            )
        }

        // L4: HeroScrim (left-to-right + bottom fade for readability)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0.0f to palette.bgBase.copy(alpha = 0.90f),
                        0.45f to palette.bgBase.copy(alpha = 0.52f),
                        0.85f to palette.bgBase.copy(alpha = 0.15f),
                        1.0f to Color.Transparent,
                    ),
                ),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, palette.bgBase),
                    ),
                ),
        )

        // L5: HeroContent
        val hour = remember { LocalTime.now().hour }
        val timeWord = when (hour) {
            in 5..11 -> strings.greetingMorning
            in 12..17 -> strings.greetingAfternoon
            else -> strings.greetingEvening
        }
        val greetingPrefix = if (spec.language == "id") "Selamat " else "Good "

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 32.dp, end = 32.dp, top = 84.dp, bottom = 36.dp),
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = palette.textPrimary)) { append(greetingPrefix) }
                    withStyle(SpanStyle(color = palette.accent)) { append("$timeWord,") }
                    append("\n")
                    withStyle(SpanStyle(color = palette.textPrimary)) { append(spec.userName) }
                },
                style = RosavieTypography.heroGreeting,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = strings.heroSubtitle,
                color = palette.textSecondary,
                fontSize = 15.sp,
            )
            Spacer(Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = onPlayMix,
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = palette.onAccent,
                    ),
                    modifier = Modifier
                        .height(39.dp)
                        .clip(CircleShape)
                        .background(palette.accentBrush(160f, 40f)),
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.playMix, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }

                OutlinedButton(
                    onClick = onExploreMore,
                    shape = CircleShape,
                    border = BorderStroke(1.dp, palette.outline),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = palette.surfacePanel.copy(alpha = 0.65f),
                        contentColor = palette.textPrimary,
                    ),
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    modifier = Modifier.height(39.dp),
                ) {
                    Text(strings.exploreMore, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
private fun HeroOverlayLayer(
    overlayId: String,
    alpha: Float,
    animationEnabled: Boolean,
    isMinimized: Boolean,
    accentColor: Color,
    secondaryColor: Color,
    modifier: Modifier = Modifier,
) {
    val overlayTransition = rememberInfiniteTransition(label = "hero-overlay-motion")
    val overlayPhase by overlayTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "hero-overlay-phase",
    )
    val motionEnabled = animationEnabled && !isMinimized

    Canvas(modifier = modifier) {
        if (overlayId == "petals") {
            val petals = listOf(
                Triple(0.32f, 0.25f, 18f),
                Triple(0.48f, 0.62f, -24f),
                Triple(0.62f, 0.18f, 35f),
                Triple(0.74f, 0.48f, -15f),
                Triple(0.85f, 0.28f, 42f),
                Triple(0.56f, 0.80f, 12f),
                Triple(0.70f, 0.72f, -38f),
            )
            petals.forEachIndexed { idx, (fx, fy, angle) ->
                val cx = if (motionEnabled) size.width * (1.05f - overlayPhase - (idx * 0.018f)) else size.width * fx
                val cy = if (motionEnabled) size.height * (fy + overlayPhase * (0.12f + (idx % 3) * 0.03f)) else size.height * fy
                val r = 7f + (idx % 3) * 3f
                rotate(angle, pivot = Offset(cx, cy)) {
                    val path = Path().apply {
                        moveTo(cx, cy - r)
                        quadraticTo(cx + r * 0.9f, cy, cx, cy + r)
                        quadraticTo(cx - r * 0.9f, cy, cx, cy - r)
                        close()
                    }
                    drawPath(path, color = secondaryColor.copy(alpha = alpha * 0.55f))
                }
            }
        } else if (overlayId == "waves") {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(accentColor.copy(alpha = alpha * 0.35f), Color.Transparent),
                    center = Offset(size.width * 0.68f, size.height * 0.45f),
                    radius = size.width * 0.42f,
                ),
            )
        }
    }
}

@Composable
private fun RecommendedSection(
    results: List<MusicSearchResult>,
    loading: Boolean,
    error: String?,
    playlists: List<LocalMusicPlaylist>,
    onRetry: () -> Unit,
    onRefresh: () -> Unit,
    onSeeAll: () -> Unit,
    onSelectResult: (MusicSearchResult) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Outlined.AutoAwesome, contentDescription = null, tint = palette.accent, modifier = Modifier.size(20.dp))
                Text(strings.recommendedForYou, style = RosavieTypography.sectionTitle, color = palette.textPrimary)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(palette.surfacePanel)
                        .border(1.dp, palette.outline, CircleShape)
                        .clickable(enabled = !loading, onClick = onRefresh)
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(Icons.Outlined.Refresh, contentDescription = strings.refreshLabel, tint = palette.accent, modifier = Modifier.size(14.dp))
                    Text(strings.refreshLabel, color = palette.textPrimary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
                if (error != null) {
                    Button(
                        onClick = onRetry,
                        colors = ButtonDefaults.buttonColors(containerColor = palette.surfacePanel, contentColor = palette.textPrimary),
                    ) {
                        Text(strings.retry)
                    }
                } else {
                    Text(
                        text = strings.seeAll,
                        color = palette.accent,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.clickable(onClick = onSeeAll),
                    )
                }
            }
        }

        when {
            loading -> Box(Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = palette.accent)
            }
            error != null -> Text(error, color = palette.accent, fontSize = 13.sp)
            results.isEmpty() -> Text(strings.noRecommendations, color = palette.textSecondary, fontSize = 13.sp)
            else -> {
                ScrollableMusicRow(
                    results = results,
                    keyPrefix = "rec",
                    playlists = playlists,
                    contentPadding = PaddingValues(0.dp),
                    onSelectResult = onSelectResult,
                    onPlayNext = onPlayNext,
                    onAddToQueue = onAddToQueue,
                    onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                    onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                )
            }
        }
    }
}

@Composable
private fun ScrollableMusicRow(
    results: List<MusicSearchResult>,
    keyPrefix: String,
    playlists: List<LocalMusicPlaylist>,
    contentPadding: PaddingValues,
    onSelectResult: (MusicSearchResult) -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    val rowState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(modifier = Modifier.fillMaxWidth()) {
            LazyRow(
                state = rowState,
                contentPadding = contentPadding,
                horizontalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                items(results, key = { "$keyPrefix-${it.category}-${it.id}" }) { result ->
                    HomeResultCard(
                        result = result,
                        playlists = playlists,
                        onSelect = { onSelectResult(result) },
                        onPlayNext = onPlayNext,
                        onAddToQueue = onAddToQueue,
                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                    )
                }
            }

            if (rowState.canScrollBackward) {
                IconButton(
                    onClick = {
                        scope.launch {
                            rowState.animateScrollToItem((rowState.firstVisibleItemIndex - 2).coerceAtLeast(0))
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 4.dp)
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(palette.surfacePanel.copy(alpha = 0.88f))
                        .border(1.dp, palette.outline, CircleShape),
                ) {
                    Icon(Icons.Outlined.ChevronLeft, contentDescription = "Scroll left", tint = palette.textPrimary, modifier = Modifier.size(18.dp))
                }
            }
            if (rowState.canScrollForward) {
                IconButton(
                    onClick = {
                        scope.launch {
                            rowState.animateScrollToItem((rowState.firstVisibleItemIndex + 2).coerceAtMost((results.size - 1).coerceAtLeast(0)))
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 4.dp)
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(palette.surfacePanel.copy(alpha = 0.88f))
                        .border(1.dp, palette.outline, CircleShape),
                ) {
                    Icon(Icons.Outlined.ChevronRight, contentDescription = "Scroll right", tint = palette.textPrimary, modifier = Modifier.size(18.dp))
                }
            }
        }
        HorizontalScrollbar(
            adapter = rememberScrollbarAdapter(rowState),
            modifier = Modifier.fillMaxWidth().padding(contentPadding),
        )
    }
}

@Composable
internal fun HomeResultCard(
    result: MusicSearchResult,
    playlists: List<LocalMusicPlaylist>,
    onSelect: () -> Unit,
    onPlayNext: (MusicTrack) -> Unit,
    onAddToQueue: (MusicTrack) -> Unit,
    onToggleTrackInPlaylist: (String, MusicTrack) -> Unit,
    onCreateNewPlaylistWithTrack: (MusicTrack) -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    Surface(
        modifier = Modifier
            .width(180.dp)
            .height(196.dp)
            .clickable(onClick = onSelect),
        color = palette.surface,
        shape = RoundedCornerShape(RosavieRadii.card),
        border = BorderStroke(1.dp, palette.outline),
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(10.dp)) {
            Box(modifier = Modifier.fillMaxWidth().height(126.dp)) {
                TrackArtwork(
                    url = result.thumbnailUrl,
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(RosavieRadii.thumbnail),
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(6.dp)
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(palette.accent)
                        .clickable(onClick = onSelect),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = palette.onAccent, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = result.title,
                        style = RosavieTypography.cardTitle,
                        color = palette.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = result.subtitle,
                        style = RosavieTypography.metadata,
                        color = palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                result.track?.let { track ->
                    AddToPlaylistButton(
                        track = track,
                        playlists = playlists,
                        onToggleTrackInPlaylist = onToggleTrackInPlaylist,
                        onCreateNewPlaylistWithTrack = onCreateNewPlaylistWithTrack,
                        onPlayNext = { onPlayNext(track) },
                        onAddToQueue = { onAddToQueue(track) },
                        iconSize = 15.dp,
                        buttonSize = 26.dp,
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeRightPanel(
    recentTracks: List<MusicTrack>,
    playlists: List<LocalMusicPlaylist>,
    likedCount: Int,
    onPlayTrack: (MusicTrack) -> Unit,
    onOpenHistory: () -> Unit,
    onOpenPlaylists: () -> Unit,
    onOpenLiked: () -> Unit,
    onSelectPlaylist: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Recently Played card
        Surface(
            color = palette.surfacePanel,
            shape = RoundedCornerShape(RosavieRadii.panel),
            border = BorderStroke(1.dp, palette.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Outlined.Schedule, contentDescription = null, tint = palette.textPrimary, modifier = Modifier.size(18.dp))
                        Text(strings.recentlyPlayed, style = RosavieTypography.cardTitle.copy(fontSize = 15.sp), color = palette.textPrimary)
                    }
                    Text(
                        text = strings.seeAll,
                        color = palette.accent,
                        fontSize = 12.sp,
                        modifier = Modifier.clickable(onClick = onOpenHistory),
                    )
                }

                if (recentTracks.isEmpty()) {
                    Text(strings.noRecentlyPlayed, color = palette.textSecondary, fontSize = 12.sp)
                } else {
                    recentTracks.take(4).forEach { track ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(RosavieRadii.thumbnail))
                                .clickable { onPlayTrack(track) }
                                .padding(vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TrackArtwork(
                                url = track.thumbnailUrl,
                                modifier = Modifier.size(54.dp),
                                shape = RoundedCornerShape(RosavieRadii.thumbnail),
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = track.title,
                                    style = RosavieTypography.cardTitle,
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = track.artist,
                                    style = RosavieTypography.metadata,
                                    color = palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Your Playlists card
        Surface(
            color = palette.surfacePanel,
            shape = RoundedCornerShape(RosavieRadii.panel),
            border = BorderStroke(1.dp, palette.outline),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.AutoMirrored.Outlined.QueueMusic, contentDescription = null, tint = palette.textPrimary, modifier = Modifier.size(18.dp))
                        Text(strings.yourPlaylists, style = RosavieTypography.cardTitle.copy(fontSize = 15.sp), color = palette.textPrimary)
                    }
                    Text(
                        text = strings.seeAll,
                        color = palette.accent,
                        fontSize = 12.sp,
                        modifier = Modifier.clickable(onClick = onOpenPlaylists),
                    )
                }

                // My Favorites tile
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(RosavieRadii.thumbnail))
                        .clickable(onClick = onOpenLiked)
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 42.dp, height = 34.dp)
                            .clip(RoundedCornerShape(RosavieRadii.thumbnail))
                            .background(palette.favorite),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Default.Favorite, contentDescription = null, tint = RosavieColors.cloudCream, modifier = Modifier.size(18.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(strings.myFavorites, style = RosavieTypography.cardTitle, color = palette.textPrimary, maxLines = 1)
                        Text(strings.songsCount(likedCount), style = RosavieTypography.metadata, color = palette.textSecondary)
                    }
                }

                playlists.take(3).forEach { playlist ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(RosavieRadii.thumbnail))
                            .clickable { onSelectPlaylist(playlist.id) }
                            .padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        PlaylistCoverArtwork(
                            playlist = playlist,
                            modifier = Modifier.size(width = 42.dp, height = 34.dp),
                            shape = RoundedCornerShape(RosavieRadii.thumbnail),
                            fallbackIconSize = 16.dp,
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = playlist.name,
                                style = RosavieTypography.cardTitle,
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = strings.songsCount(playlist.tracks.size),
                                style = RosavieTypography.metadata,
                                color = palette.textSecondary,
                            )
                        }
                    }
                }
            }
        }
    }
}
