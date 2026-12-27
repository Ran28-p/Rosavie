package com.blueskyran.rosavie

import kotlinx.serialization.Serializable

/**
 * Centralized, conservative limits for free-by-default Rosavie features.
 * Cloud limits sit well below Firebase Spark's published project-wide quotas
 * (RTDB: 1 GB stored, 360 MB/day downloaded as checked 2026-12-27).
 */
internal object FreeTierLimits {
    const val RECOMMENDATION_DEFAULT_SIZE = 20
    const val RECOMMENDATION_MAX_SIZE = 50
    const val RECOMMENDATION_SKIP_PENALTY = 1.5
    const val RECOMMENDATION_LIKE_BOOST = 4.0
    const val RECOMMENDATION_PLAY_WEIGHT = 1.25
    const val RECOMMENDATION_COMPLETED_BOOST = 1.0
    const val RECOMMENDATION_RECENCY_MAX_BOOST = 2.5

    const val SHARE_SCHEMA_VERSION = 1
    const val SHARE_MAX_PAYLOAD_CHARS = 64_000
    const val SHARE_MAX_TRACKS = 100
    const val SHARE_MAX_TITLE_CHARS = 120
    const val SHARE_MAX_DESCRIPTION_CHARS = 300
    const val SHARE_MAX_TRACK_TITLE_CHARS = 200
    const val SHARE_MAX_ARTIST_CHARS = 160

    const val CLOUD_ROOM_SCHEMA_VERSION = 1
    const val CLOUD_MAX_ROOM_TRACKS = 100
    const val CLOUD_MAX_ROOM_MEMBERS = 16
    const val CLOUD_MAX_OPS_PER_MINUTE = 12
    const val CLOUD_MAX_WRITES_PER_DAY = 250
    const val CLOUD_MAX_DOWNLOAD_BYTES_PER_DAY = 15L * 1024L * 1024L
    const val CLOUD_MAX_ROOM_BYTES = 64 * 1024
    const val CLOUD_HEARTBEAT_INTERVAL_MS = 15_000L
    const val CLOUD_SESSION_TTL_MS = 2 * 60 * 60 * 1000L
}

internal enum class RecommendationIntent(val label: String) {
    MIX("Mix Personal"),
    REPLAY("Favorit & Sering Diputar"),
    FRESH("Jarang Diputar"),
    ARTIST("Fokus Artis"),
}

@Serializable
internal data class RecommendationRequest(
    val intent: RecommendationIntent = RecommendationIntent.MIX,
    val targetArtist: String? = null,
    val limit: Int = FreeTierLimits.RECOMMENDATION_DEFAULT_SIZE,
    val excludeVideoIds: Set<String> = emptySet(),
)

@Serializable
internal data class RecommendationItem(
    val track: MusicTrack,
    val score: Double,
    val reasons: List<String>,
)

@Serializable
internal data class GeneratedPlaylistPreview(
    val suggestedName: String,
    val description: String,
    val intent: RecommendationIntent,
    val items: List<RecommendationItem>,
) {
    val tracks: List<MusicTrack>
        get() = items.map(RecommendationItem::track)
}

@Serializable
internal data class SharedPlaylistTrack(
    val videoId: String,
    val title: String,
    val artist: String,
    val durationSeconds: Int? = null,
    val thumbnailUrl: String? = null,
)

@Serializable
internal data class SharedPlaylistPayload(
    val schemaVersion: Int = FreeTierLimits.SHARE_SCHEMA_VERSION,
    val name: String,
    val description: String = "",
    val tracks: List<SharedPlaylistTrack> = emptyList(),
)

internal enum class CollaborativeRole {
    OWNER,
    EDITOR,
    VIEWER,
}

@Serializable
internal data class CloudBudgetSnapshot(
    val epochDay: Long,
    val writesUsed: Int = 0,
    val downloadBytesUsed: Long = 0L,
    val pausedReason: String? = null,
)

internal sealed interface CloudBudgetDecision {
    data object Allowed : CloudBudgetDecision
    data class Blocked(val reason: String) : CloudBudgetDecision
}

internal class CloudQuotaGuard(
    private val maxWritesPerDay: Int = FreeTierLimits.CLOUD_MAX_WRITES_PER_DAY,
    private val maxDownloadBytesPerDay: Long = FreeTierLimits.CLOUD_MAX_DOWNLOAD_BYTES_PER_DAY,
    private val maxRoomBytes: Int = FreeTierLimits.CLOUD_MAX_ROOM_BYTES,
    private val maxRoomTracks: Int = FreeTierLimits.CLOUD_MAX_ROOM_TRACKS,
    private val maxRoomMembers: Int = FreeTierLimits.CLOUD_MAX_ROOM_MEMBERS,
    private val clockDay: () -> Long = { java.time.LocalDate.now().toEpochDay() },
) {
    private var snapshot = CloudBudgetSnapshot(epochDay = clockDay())

    fun current(): CloudBudgetSnapshot {
        rollDayIfNeeded()
        return snapshot
    }

    fun checkWrite(estimatedBytes: Int = 0): CloudBudgetDecision {
        rollDayIfNeeded()
        snapshot.pausedReason?.let { return CloudBudgetDecision.Blocked(it) }
        if (estimatedBytes > maxRoomBytes) {
            return CloudBudgetDecision.Blocked("Ukuran data melebihi batas aman ${maxRoomBytes / 1024} KB.")
        }
        if (snapshot.writesUsed >= maxWritesPerDay) {
            return CloudBudgetDecision.Blocked("Batas harian tulis cloud tercapai ($maxWritesPerDay). Fitur lokal tetap aktif.")
        }
        return CloudBudgetDecision.Allowed
    }

    fun recordWrite() {
        rollDayIfNeeded()
        snapshot = snapshot.copy(writesUsed = snapshot.writesUsed + 1)
    }

    fun checkDownload(estimatedBytes: Long): CloudBudgetDecision {
        rollDayIfNeeded()
        snapshot.pausedReason?.let { return CloudBudgetDecision.Blocked(it) }
        if (estimatedBytes < 0) return CloudBudgetDecision.Blocked("Ukuran unduhan tidak valid.")
        if (snapshot.downloadBytesUsed + estimatedBytes > maxDownloadBytesPerDay) {
            return CloudBudgetDecision.Blocked("Batas harian unduh cloud tercapai. Fitur lokal tetap aktif.")
        }
        return CloudBudgetDecision.Allowed
    }

    fun recordDownload(bytes: Long) {
        rollDayIfNeeded()
        snapshot = snapshot.copy(downloadBytesUsed = (snapshot.downloadBytesUsed + bytes.coerceAtLeast(0L)))
    }

    fun validateRoomCounts(trackCount: Int, memberCount: Int): CloudBudgetDecision = when {
        trackCount > maxRoomTracks -> CloudBudgetDecision.Blocked("Maksimal $maxRoomTracks lagu per room.")
        memberCount > maxRoomMembers -> CloudBudgetDecision.Blocked("Maksimal $maxRoomMembers anggota per room.")
        else -> CloudBudgetDecision.Allowed
    }

    fun pauseForRemoteError(reason: String) {
        rollDayIfNeeded()
        snapshot = snapshot.copy(pausedReason = reason.ifBlank { "Cloud dihentikan sementara karena batas atau izin." })
    }

    fun resume() {
        rollDayIfNeeded()
        snapshot = snapshot.copy(pausedReason = null)
    }

    private fun rollDayIfNeeded() {
        val today = clockDay()
        if (snapshot.epochDay != today) {
            snapshot = CloudBudgetSnapshot(epochDay = today)
        }
    }
}

