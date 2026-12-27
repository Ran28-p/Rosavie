package com.blueskyran.rosavie

import kotlin.math.ln

/**
 * Pure, deterministic local recommendation engine operating solely on
 * [SessionLibraryState]. Requires no network, API keys, or hosted models.
 */
internal object RecommendationEngine {
    fun generate(
        state: SessionLibraryState,
        request: RecommendationRequest = RecommendationRequest(),
    ): List<RecommendationItem> {
        val limit = request.limit.coerceIn(1, FreeTierLimits.RECOMMENDATION_MAX_SIZE)
        val candidates = collectCandidates(state)
            .filterNot { it.videoId in request.excludeVideoIds }
        if (candidates.isEmpty()) return emptyList()

        val likedIds = state.likedTracks.mapTo(mutableSetOf()) { it.videoId }
        val recentRank = state.recentTracks.mapIndexed { index, track -> track.videoId to index }.toMap()
        val completedCounts = mutableMapOf<String, Int>()
        val skippedCounts = mutableMapOf<String, Int>()
        state.playEvents.forEach { event ->
            when (event.type) {
                PlaybackEventType.COMPLETED -> completedCounts[event.track.videoId] = (completedCounts[event.track.videoId] ?: 0) + 1
                PlaybackEventType.SKIPPED -> skippedCounts[event.track.videoId] = (skippedCounts[event.track.videoId] ?: 0) + 1
                else -> Unit
            }
        }
        val playlistMembership = mutableMapOf<String, Int>()
        state.playlists.forEach { playlist ->
            playlist.tracks.forEach { track ->
                playlistMembership[track.videoId] = (playlistMembership[track.videoId] ?: 0) + 1
            }
        }
        val targetArtist = request.targetArtist?.trim()?.lowercase()?.takeIf(String::isNotEmpty)
        val filtered = if (request.intent == RecommendationIntent.ARTIST && targetArtist != null) {
            candidates.filter { it.artist.lowercase().contains(targetArtist) }
        } else {
            candidates
        }
        if (filtered.isEmpty()) return emptyList()
        val totalRecent = state.recentTracks.size.coerceAtLeast(1)

        return filtered.map { track ->
            val reasons = mutableListOf<String>()
            var score = 0.0
            if (track.videoId in likedIds) {
                score += if (request.intent == RecommendationIntent.FRESH) 0.5 else FreeTierLimits.RECOMMENDATION_LIKE_BOOST
                reasons += "Disukai"
            }
            val playCount = (state.playCounts[track.videoId] ?: 0L).coerceAtLeast(0L)
            val completed = completedCounts[track.videoId] ?: 0
            val skipped = skippedCounts[track.videoId] ?: 0
            val inPlaylists = playlistMembership[track.videoId] ?: 0
            val recentIndex = recentRank[track.videoId]
            score += scoreForIntent(request.intent, playCount, completed, inPlaylists, recentIndex, totalRecent, targetArtist != null, reasons)
            if (skipped > 0) {
                score -= ln(skipped.toDouble() + 1.0) * FreeTierLimits.RECOMMENDATION_SKIP_PENALTY
                reasons += "Dilewati ${skipped}x"
            }
            if (reasons.isEmpty()) reasons += "Dari pustaka lokal"
            RecommendationItem(track = track, score = score, reasons = reasons.distinct().take(3))
        }.sortedWith(
            compareByDescending<RecommendationItem> { it.score }
                .thenBy { it.track.title.lowercase() }
                .thenBy { it.track.artist.lowercase() }
                .thenBy { it.track.videoId },
        ).take(limit)
    }

    fun generatePlaylistPreview(
        state: SessionLibraryState,
        request: RecommendationRequest = RecommendationRequest(),
    ): GeneratedPlaylistPreview {
        val items = generate(state, request)
        val trimmedArtist = request.targetArtist?.trim().orEmpty()
        val suggestedName = when (request.intent) {
            RecommendationIntent.MIX -> "Mix Lokal Rosavie"
            RecommendationIntent.REPLAY -> "Putar Ulang Favorit"
            RecommendationIntent.FRESH -> "Penemuan Pustaka"
            RecommendationIntent.ARTIST -> if (trimmedArtist.isNotEmpty()) "Fokus: $trimmedArtist" else "Fokus Artis"
        }
        val description = when (request.intent) {
            RecommendationIntent.MIX -> "Dibuat otomatis secara lokal dari lagu yang disukai, riwayat, dan playlistmu."
            RecommendationIntent.REPLAY -> "Lagu yang paling sering diputar dan diselesaikan secara lokal."
            RecommendationIntent.FRESH -> "Lagu dari pustakamu yang jarang muncul di riwayat terbaru."
            RecommendationIntent.ARTIST -> if (trimmedArtist.isNotEmpty()) "Kumpulan lagu lokal untuk artis \"$trimmedArtist\"." else "Kumpulan lagu lokal berdasarkan artis pilihan."
        }
        return GeneratedPlaylistPreview(suggestedName = suggestedName, description = description, intent = request.intent, items = items)
    }

    fun availableArtists(state: SessionLibraryState, limit: Int = 20): List<String> =
        collectCandidates(state)
            .map { it.artist.trim() }
            .filter { it.isNotEmpty() }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key.lowercase() })
            .take(limit)
            .map { it.key }

    private fun scoreForIntent(
        intent: RecommendationIntent,
        playCount: Long,
        completed: Int,
        inPlaylists: Int,
        recentIndex: Int?,
        totalRecent: Int,
        targetArtistMatched: Boolean,
        reasons: MutableList<String>,
    ): Double {
        var score = 0.0
        when (intent) {
            RecommendationIntent.MIX -> {
                if (playCount > 0) {
                    score += ln(playCount.toDouble() + 1.0) * FreeTierLimits.RECOMMENDATION_PLAY_WEIGHT
                    reasons += "Diputar ${playCount}x"
                }
                if (completed > 0) {
                    score += ln(completed.toDouble() + 1.0) * FreeTierLimits.RECOMMENDATION_COMPLETED_BOOST
                    reasons += "Sering selesai"
                }
                if (recentIndex != null) {
                    score += (1.0 - recentIndex.toDouble() / totalRecent.toDouble()) * FreeTierLimits.RECOMMENDATION_RECENCY_MAX_BOOST
                    if (recentIndex < 5) reasons += "Baru diputar"
                }
                if (inPlaylists > 0) {
                    score += inPlaylists.coerceAtMost(3) * 0.75
                    reasons += "Ada di $inPlaylists playlist"
                }
            }
            RecommendationIntent.REPLAY -> {
                if (playCount > 0) {
                    score += playCount.toDouble() * FreeTierLimits.RECOMMENDATION_PLAY_WEIGHT
                    reasons += "Diputar ${playCount}x"
                }
                if (completed > 0) {
                    score += completed.toDouble() * FreeTierLimits.RECOMMENDATION_COMPLETED_BOOST
                    reasons += "Selesai ${completed}x"
                }
                if (inPlaylists > 0) score += inPlaylists.coerceAtMost(3) * 0.5
            }
            RecommendationIntent.FRESH -> {
                score += if (playCount == 0L) 3.5 else (1.0 / (playCount + 1.0)) * 3.0
                if (playCount <= 1L) reasons += "Jarang diputar"
                if (recentIndex != null) {
                    score += (recentIndex.toDouble() / totalRecent.toDouble()) * 2.0
                } else {
                    score += 2.0
                    reasons += "Belum di riwayat terbaru"
                }
                if (inPlaylists > 0) {
                    score += 0.6
                    reasons += "Tersimpan di playlist"
                }
            }
            RecommendationIntent.ARTIST -> {
                score += 3.0
                if (targetArtistMatched) reasons += "Artis cocok"
                if (playCount > 0) {
                    score += ln(playCount.toDouble() + 1.0) * FreeTierLimits.RECOMMENDATION_PLAY_WEIGHT
                    reasons += "Diputar ${playCount}x"
                }
            }
        }
        return score
    }

    private fun collectCandidates(state: SessionLibraryState): List<MusicTrack> {
        val seen = LinkedHashMap<String, MusicTrack>()
        fun add(track: MusicTrack) {
            val id = track.videoId.trim()
            if (id.isNotEmpty() && !seen.containsKey(id)) seen[id] = track
        }
        state.likedTracks.forEach(::add)
        state.recentTracks.forEach(::add)
        state.playlists.forEach { it.tracks.forEach(::add) }
        state.playEvents.forEach { add(it.track) }
        return seen.values.toList()
    }
}
