package com.blueskyran.rosavie

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
internal data class CollabRoomMember(
    val uid: String,
    val displayName: String,
    val role: CollaborativeRole = CollaborativeRole.EDITOR,
    val joinedAtEpochMs: Long = 0L,
)

@Serializable
internal data class CollabRoomState(
    val schemaVersion: Int = FreeTierLimits.CLOUD_ROOM_SCHEMA_VERSION,
    val roomId: String,
    val name: String,
    val description: String = "",
    val ownerUid: String,
    val revision: Long = 1L,
    val tracks: List<SharedPlaylistTrack> = emptyList(),
    val members: Map<String, CollabRoomMember> = emptyMap(),
    val lastOperationIds: List<String> = emptyList(),
    val updatedAtEpochMs: Long = 0L,
)

internal sealed interface CollabMutation {
    data class AddTrack(val track: SharedPlaylistTrack) : CollabMutation
    data class RemoveTrack(val videoId: String) : CollabMutation
    data class Rename(val name: String, val description: String) : CollabMutation
    data class MoveTrack(val fromIndex: Int, val toIndex: Int) : CollabMutation
}

internal sealed interface CollabMutationResult {
    data class Applied(val state: CollabRoomState) : CollabMutationResult
    data class DuplicateIgnored(val state: CollabRoomState) : CollabMutationResult
    data class Rejected(val reason: String) : CollabMutationResult
}

internal object CollabRoomReducer {
    private const val MAX_REMEMBERED_OPS = 40

    fun apply(
        current: CollabRoomState,
        actorUid: String,
        expectedRevision: Long,
        operationId: String,
        mutation: CollabMutation,
        nowEpochMs: Long,
    ): CollabMutationResult {
        val member = current.members[actorUid]
            ?: return CollabMutationResult.Rejected("Bukan anggota room.")
        if (operationId.isBlank()) return CollabMutationResult.Rejected("ID operasi wajib diisi.")
        if (operationId in current.lastOperationIds) return CollabMutationResult.DuplicateIgnored(current)
        if (expectedRevision != current.revision) {
            return CollabMutationResult.Rejected("Konflik revisi: server v${current.revision}, lokal v$expectedRevision.")
        }
        if (member.role == CollaborativeRole.VIEWER) {
            return CollabMutationResult.Rejected("Peran VIEWER tidak dapat mengubah playlist.")
        }
        val next = applyMutation(current, member.role, mutation) ?: return CollabMutationResult.Rejected("Perubahan tidak valid atau tidak diizinkan.")
        return CollabMutationResult.Applied(
            next.copy(
                revision = current.revision + 1L,
                lastOperationIds = (current.lastOperationIds + operationId).takeLast(MAX_REMEMBERED_OPS),
                updatedAtEpochMs = nowEpochMs,
            ),
        )
    }

    private fun applyMutation(
        current: CollabRoomState,
        role: CollaborativeRole,
        mutation: CollabMutation,
    ): CollabRoomState? = when (mutation) {
        is CollabMutation.AddTrack -> {
            if (!JamSafety.isVideoId(mutation.track.videoId)) null
            else if (current.tracks.any { it.videoId == mutation.track.videoId }) current
            else if (current.tracks.size >= FreeTierLimits.CLOUD_MAX_ROOM_TRACKS) null
            else current.copy(
                tracks = current.tracks + mutation.track.copy(
                    title = mutation.track.title.trim().take(FreeTierLimits.SHARE_MAX_TRACK_TITLE_CHARS),
                    artist = mutation.track.artist.trim().take(FreeTierLimits.SHARE_MAX_ARTIST_CHARS),
                    thumbnailUrl = mutation.track.thumbnailUrl?.takeIf(JamSafety::isAllowedYouTubeImage),
                ),
            )
        }
        is CollabMutation.RemoveTrack -> current.copy(tracks = current.tracks.filterNot { it.videoId == mutation.videoId })
        is CollabMutation.Rename -> {
            val clean = mutation.name.trim().take(FreeTierLimits.SHARE_MAX_TITLE_CHARS)
            if (role != CollaborativeRole.OWNER || clean.isEmpty()) null
            else current.copy(name = clean, description = mutation.description.trim().take(FreeTierLimits.SHARE_MAX_DESCRIPTION_CHARS))
        }
        is CollabMutation.MoveTrack -> {
            if (mutation.fromIndex !in current.tracks.indices || mutation.toIndex !in current.tracks.indices) null
            else current.copy(tracks = current.tracks.toMutableList().apply { add(mutation.toIndex, removeAt(mutation.fromIndex)) })
        }
    }
}

@Serializable
internal data class SparkGroupSessionState(
    val schemaVersion: Int = FreeTierLimits.CLOUD_ROOM_SCHEMA_VERSION,
    val sessionId: String,
    val hostUid: String,
    val currentTrack: SharedPlaylistTrack? = null,
    val queue: List<SharedPlaylistTrack> = emptyList(),
    val isPlaying: Boolean = false,
    val positionMs: Long = 0L,
    val updatedAtEpochMs: Long = 0L,
    val expiresAtEpochMs: Long = 0L,
    val revision: Long = 1L,
) {
    fun isExpired(nowEpochMs: Long): Boolean = expiresAtEpochMs in 1..nowEpochMs

    fun estimatedPositionMs(nowEpochMs: Long, maxDriftMs: Long = 15_000L): Long {
        if (!isPlaying) return positionMs.coerceAtLeast(0L)
        val elapsed = (nowEpochMs - updatedAtEpochMs).coerceIn(0L, maxDriftMs)
        val durationLimit = currentTrack?.durationSeconds?.times(1000L)
        val estimated = (positionMs + elapsed).coerceAtLeast(0L)
        return if (durationLimit != null && durationLimit > 0L) estimated.coerceAtMost(durationLimit) else estimated
    }
}

internal class FreeCollabRepository(
    private val config: FirebaseConfig,
    private val quotaGuard: CloudQuotaGuard = CloudQuotaGuard(),
) {
    private val client = HttpClient(OkHttp)
    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    val configured: Boolean
        get() = config.apiKey.isNotBlank() && config.projectId.isNotBlank() && config.databaseUrl.isNotBlank()

    fun budgetSnapshot(): CloudBudgetSnapshot = quotaGuard.current()

    suspend fun pullRoom(user: RosavieUser, roomId: String): Result<CollabRoomState?> = runCatching {
        check(configured) { "Firebase belum dikonfigurasi." }
        check(JamSafety.isVideoId(roomId) || roomId.matches(Regex("^[A-Za-z0-9_-]{6,32}$"))) { "Kode room tidak valid." }
        val decision = quotaGuard.checkDownload(FreeTierLimits.CLOUD_MAX_ROOM_BYTES.toLong())
        if (decision is CloudBudgetDecision.Blocked) error(decision.reason)
        val response = client.get(roomUrl(roomId)) { header("Authorization", "Bearer ${user.idToken}") }
        if (response.status.value == 401 || response.status.value == 403 || response.status.value == 429) {
            quotaGuard.pauseForRemoteError("Cloud dijeda (HTTP ${response.status.value}).")
            error("Akses cloud ditolak atau melebihi batas (HTTP ${response.status.value}).")
        }
        if (response.status.value == 404) return@runCatching null
        if (response.status.value !in 200..299) error("Gagal memuat room: HTTP ${response.status.value}")
        val raw = response.body<String>()
        quotaGuard.recordDownload(raw.length.toLong())
        if (raw.trim() == "null") null else json.decodeFromString(CollabRoomState.serializer(), raw)
    }

    suspend fun pushRoom(user: RosavieUser, room: CollabRoomState): Result<Unit> = runCatching {
        check(configured) { "Firebase belum dikonfigurasi." }
        val countCheck = quotaGuard.validateRoomCounts(room.tracks.size, room.members.size)
        if (countCheck is CloudBudgetDecision.Blocked) error(countCheck.reason)
        val payload = json.encodeToString(room)
        val writeCheck = quotaGuard.checkWrite(payload.toByteArray().size)
        if (writeCheck is CloudBudgetDecision.Blocked) error(writeCheck.reason)
        val response = client.put(roomUrl(room.roomId)) {
            header("Authorization", "Bearer ${user.idToken}")
            header("Content-Type", ContentType.Application.Json.toString())
            setBody(payload)
        }
        if (response.status.value == 401 || response.status.value == 403 || response.status.value == 429) {
            quotaGuard.pauseForRemoteError("Cloud dijeda (HTTP ${response.status.value}).")
            error("Penulisan cloud ditolak atau melebihi batas (HTTP ${response.status.value}).")
        }
        if (response.status.value !in 200..299) error("Gagal menyimpan room: HTTP ${response.status.value}")
        quotaGuard.recordWrite()
    }

    fun close() = client.close()

    private fun roomUrl(roomId: String): String =
        "${config.databaseUrl.trimEnd('/')}/collabRooms/$roomId.json"
}
