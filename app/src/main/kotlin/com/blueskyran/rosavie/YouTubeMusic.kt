package com.blueskyran.rosavie

import com.metrolist.innertube.YouTube
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.PlaylistItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import com.metrolist.innertubex.models.YouTubeLocale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable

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
    suspend fun homeSections(): List<HomeMusicSection> = withContext(Dispatchers.IO) {
        YouTube.locale = YouTubeLocale("ID", "id")
        if (YouTube.visitorData.isNullOrBlank()) {
            YouTube.visitorData = YouTube.visitorData().getOrThrow()
        }
        YouTube.home().getOrThrow().sections.mapNotNull { section ->
            val results = section.items.mapNotNull { it.toHomeSearchResult() }
            if (results.isEmpty()) null else HomeMusicSection(section.title, results)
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
            subtitle = listOfNotNull(artists?.joinToString { it.name }, year?.toString()).joinToString(" Â· "),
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
