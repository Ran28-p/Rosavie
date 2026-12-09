package com.blueskyran.rosavie

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import java.text.Normalizer
import java.util.concurrent.atomic.AtomicInteger

internal data class SpotifyTrackMatch(
    val source: SpotifyTrack,
    val candidates: List<MusicTrack>,
    val selected: MusicTrack? = null,
    val error: String? = null,
)

internal object SpotifyTrackMatcher {
    suspend fun matchPlaylist(
        tracks: List<SpotifyTrack>,
        repository: YouTubeMusicRepository,
        onProgress: (completed: Int, total: Int) -> Unit = { _, _ -> },
    ): List<SpotifyTrackMatch> = coroutineScope {
        val semaphore = Semaphore(3)
        val completed = AtomicInteger()
        tracks.map { source ->
            async {
                semaphore.withPermit {
                    val match = try {
                        val query = listOf(source.name, source.artist).filter(String::isNotBlank).joinToString(" ")
                        val candidates = repository.search(query, MusicSearchCategory.SONGS)
                            .mapNotNull(MusicSearchResult::track)
                            .distinctBy(MusicTrack::videoId)
                        rankCandidates(source, candidates)
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (failure: Exception) {
                        SpotifyTrackMatch(
                            source = source,
                            candidates = emptyList(),
                            error = failure.message ?: "Pencarian kecocokan YouTube Music gagal.",
                        )
                    }
                    onProgress(completed.incrementAndGet(), tracks.size)
                    match
                }
            }
        }.awaitAll()
    }

    fun rankCandidates(source: SpotifyTrack, candidates: List<MusicTrack>): SpotifyTrackMatch {
        val ranked = candidates
            .map { candidate -> candidate to score(source, candidate) }
            .sortedByDescending { it.second }
        val best = ranked.firstOrNull()
        val next = ranked.getOrNull(1)
        val selected = best?.takeIf {
            it.second >= AUTO_MATCH_THRESHOLD &&
                (next == null || it.second - next.second >= MIN_MATCH_GAP)
        }?.first
        return SpotifyTrackMatch(
            source = source,
            candidates = ranked.take(MAX_CANDIDATES).map { it.first },
            selected = selected,
        )
    }

    private fun score(source: SpotifyTrack, candidate: MusicTrack): Double {
        val titleScore = similarity(source.name, candidate.title)
        val artistScore = if (source.artist.isBlank()) 0.0 else similarity(source.artist, candidate.artist)
        val durationScore = durationSimilarity(source.durationSeconds, candidate.durationSeconds)
        val versionPenalty = unwantedVersionPenalty(source.name, candidate.title)
        val titleArtistScore = if (source.artist.isBlank()) titleScore else titleScore * TITLE_WEIGHT + artistScore * ARTIST_WEIGHT
        return (titleArtistScore * TITLE_ARTIST_WEIGHT + durationScore * DURATION_WEIGHT - versionPenalty).coerceIn(0.0, 1.0)
    }

    private fun durationSimilarity(sourceSeconds: Int?, candidateSeconds: Int?): Double {
        if (sourceSeconds == null || candidateSeconds == null || sourceSeconds <= 0 || candidateSeconds <= 0) return 0.0
        return (1.0 - (kotlin.math.abs(sourceSeconds - candidateSeconds) / 5.0)).coerceAtLeast(0.0)
    }

    private fun unwantedVersionPenalty(sourceTitle: String, candidateTitle: String): Double {
        val source = normalize(sourceTitle)
        val candidate = normalize(candidateTitle)
        val keywords = listOf("live", "cover", "karaoke", "remix", "sped up")
        return keywords.count { keyword -> keyword in candidate && keyword !in source } * VERSION_PENALTY
    }

    private fun similarity(left: String, right: String): Double {
        val normalizedLeft = normalize(left)
        val normalizedRight = normalize(right)
        if (normalizedLeft.isEmpty() || normalizedRight.isEmpty()) return 0.0
        if (normalizedLeft == normalizedRight) return 1.0
        val leftTokens = normalizedLeft.split(' ').toSet()
        val rightTokens = normalizedRight.split(' ').toSet()
        return leftTokens.intersect(rightTokens).size.toDouble() / leftTokens.union(rightTokens).size
    }

    private fun normalize(value: String): String = Normalizer.normalize(value.lowercase(), Normalizer.Form.NFKD)
        .replace(Regex("\\p{M}+"), "")
        .replace(Regex("[^\\p{L}\\p{N}]+"), " ")
        .trim()

    private const val TITLE_WEIGHT = 0.75
    private const val ARTIST_WEIGHT = 0.25
    private const val TITLE_ARTIST_WEIGHT = 0.85
    private const val DURATION_WEIGHT = 0.15
    private const val VERSION_PENALTY = 0.12
    private const val AUTO_MATCH_THRESHOLD = 0.84
    private const val MIN_MATCH_GAP = 0.08
    private const val MAX_CANDIDATES = 3
}
