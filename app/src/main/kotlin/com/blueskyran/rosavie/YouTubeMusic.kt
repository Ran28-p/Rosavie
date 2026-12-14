package com.blueskyran.rosavie

import com.metrolist.innertube.YouTube
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.PlaylistItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import com.metrolist.innertubex.models.YouTubeLocale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlin.random.Random

@Serializable
internal data class MusicTrack(
    val videoId: String,
    val title: String,
    val artist: String,
    val durationSeconds: Int?,
    val thumbnailUrl: String?,
)

internal data class HomeMusicSection(
    val title: String,
    val results: List<MusicSearchResult>,
)

internal enum class MusicSearchCategory(val label: String, val filter: YouTube.SearchFilter) {
    SONGS("Lagu", YouTube.SearchFilter.FILTER_SONG),
    ALBUMS("Album", YouTube.SearchFilter.FILTER_ALBUM),
    ARTISTS("Artis", YouTube.SearchFilter.FILTER_ARTIST),
    PLAYLISTS("Playlist", YouTube.SearchFilter.FILTER_FEATURED_PLAYLIST),
    VIDEOS("Video", YouTube.SearchFilter.FILTER_VIDEO),
}

internal data class MusicSearchResult(
    val id: String,
    val title: String,
    val subtitle: String,
    val thumbnailUrl: String?,
    val category: MusicSearchCategory,
    val track: MusicTrack? = null,
    val browseId: String? = null,
)

internal class YouTubeMusicRepository {
    internal companion object {
        private val curatedMixPool: List<Pair<String, String>> = listOf(
            "Chill Vibes & Lo-Fi" to "chill lofi beats playlist",
            "Rainy Day Cozy" to "rainy day cozy acoustic playlist",
            "Sunny Morning Indie" to "sunny morning indie feel good playlist",
            "Late Night Mood" to "late night r&b chill playlist",
            "Cloudy Evening Jazz" to "cloudy evening cafe jazz playlist",
            "Romantic & Love Songs" to "romantic love songs acoustic playlist",
            "Focus & Study" to "deep focus study instrumental playlist",
            "Midnight Stars Ambient" to "midnight ambient chill playlist",
            "Top Hits Mix" to "top hits mix playlist",
            "Night Drive Synth" to "night drive synthwave chill playlist",
            "Coffee Shop Acoustics" to "coffee shop acoustic covers playlist",
            "Workout & Energy" to "upbeat pop workout mix playlist",
        )

        fun pickCuratedQueries(seed: Int, count: Int = 5): List<Pair<String, String>> {
            if (seed <= 0) return curatedMixPool.take(count)
            val rng = Random(seed.toLong() * 7919L + 31L)
            return curatedMixPool.shuffled(rng).take(count)
        }
    }

    suspend fun homeSections(refreshSeed: Int = 0): List<HomeMusicSection> = withContext(Dispatchers.IO) {
        YouTube.locale = YouTubeLocale("ID", "id")
        if (YouTube.visitorData.isNullOrBlank()) {
            YouTube.visitorData = YouTube.visitorData().getOrThrow()
        }
        val baseSections = YouTube.home().getOrThrow().sections.mapNotNull { section ->
            val items = section.items.mapNotNull { it.toHomeSearchResult() }
            val ordered = if (refreshSeed > 0) items.shuffled(Random(refreshSeed + section.title.hashCode())) else items
            if (ordered.isEmpty()) null else HomeMusicSection(section.title, ordered)
        }

        val curated = coroutineScope {
            pickCuratedQueries(refreshSeed).mapIndexed { idx, (title, query) ->
                async {
                    runCatching {
                        val items = YouTube.search(query, MusicSearchCategory.PLAYLISTS.filter, false)
                            .getOrThrow()
                            .items
                            .mapNotNull { it.toSearchResult(MusicSearchCategory.PLAYLISTS) }
                        val ordered = if (refreshSeed > 0) items.shuffled(Random(refreshSeed * 31 + idx)) else items
                        if (ordered.isEmpty()) null else HomeMusicSection(title, ordered)
                    }.getOrNull()
                }
            }.awaitAll().filterNotNull()
        }

        val combined = baseSections + curated
        if (refreshSeed > 0 && baseSections.size > 1) {
            listOf(baseSections.first()) + (baseSections.drop(1) + curated).shuffled(Random(refreshSeed))
        } else {
            combined
        }
    }

    suspend fun search(query: String, category: MusicSearchCategory): List<MusicSearchResult> = withContext(Dispatchers.IO) {
        val normalizedQuery = query.trim()
        require(normalizedQuery.isNotEmpty()) { "Masukkan judul lagu atau nama artis." }

        YouTube.locale = YouTubeLocale("ID", "id")
        if (YouTube.visitorData.isNullOrBlank()) {
            YouTube.visitorData = YouTube.visitorData().getOrThrow()
        }
        YouTube.search(normalizedQuery, category.filter, false)
            .getOrThrow()
            .items
            .mapNotNull { it.toSearchResult(category) }
    }

    private fun YTItem.toHomeSearchResult(): MusicSearchResult? = when (this) {
        is SongItem -> toSearchResult(MusicSearchCategory.SONGS)
        is AlbumItem -> toSearchResult(MusicSearchCategory.ALBUMS)
        is ArtistItem -> toSearchResult(MusicSearchCategory.ARTISTS)
        is PlaylistItem -> toSearchResult(MusicSearchCategory.PLAYLISTS)
        else -> null
    }

    suspend fun tracksFor(result: MusicSearchResult): List<MusicTrack> = withContext(Dispatchers.IO) {
        result.track?.let { return@withContext listOf(it) }
        when (result.category) {
            MusicSearchCategory.ALBUMS ->
                YouTube.album(result.browseId ?: result.id, false).getOrThrow().songs.map { it.toMusicTrack() }
            MusicSearchCategory.ARTISTS ->
                YouTube.artist(result.id).getOrThrow().sections
                    .flatMap { it.items }
                    .filterIsInstance<SongItem>()
                    .map { it.toMusicTrack() }
            MusicSearchCategory.PLAYLISTS ->
                YouTube.playlist(result.id).getOrThrow().songs.map { it.toMusicTrack() }
            MusicSearchCategory.SONGS, MusicSearchCategory.VIDEOS -> emptyList()
        }
    }

    private fun YTItem.toSearchResult(category: MusicSearchCategory): MusicSearchResult? = when (this) {
        is SongItem -> {
            val track = toMusicTrack()
            MusicSearchResult(
                id = track.videoId,
                title = track.title,
                subtitle = track.artist,
                thumbnailUrl = track.thumbnailUrl,
                category = category,
                track = track,
            )
        }
        is AlbumItem -> MusicSearchResult(
            id = id,
            title = title,
            subtitle = listOfNotNull(artists?.joinToString { it.name }, year?.toString()).joinToString(" · "),
            thumbnailUrl = thumbnail,
            category = MusicSearchCategory.ALBUMS,
            browseId = browseId,
        )
        is ArtistItem -> MusicSearchResult(
            id = id,
            title = title,
            subtitle = "Artis",
            thumbnailUrl = thumbnail,
            category = MusicSearchCategory.ARTISTS,
        )
        is PlaylistItem -> MusicSearchResult(
            id = id,
            title = title,
            subtitle = author?.name ?: songCountText.orEmpty(),
            thumbnailUrl = thumbnail,
            category = MusicSearchCategory.PLAYLISTS,
        )
        else -> null
    }

    private fun SongItem.toMusicTrack() = MusicTrack(
        videoId = id,
        title = title,
        artist = artists.joinToString { it.name },
        durationSeconds = duration,
        thumbnailUrl = thumbnail,
    )
}
