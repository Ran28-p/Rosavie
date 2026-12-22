package com.blueskyran.rosavie

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import java.util.concurrent.TimeUnit
import kotlin.random.Random

/**
 * Listen Together / Jam client (Option A: lightweight WebSocket relay sync).
 * Protocol compatible with ytm-rs `jam.rs` (`wss://jam.aerimusic.app`, overridable via `ROSAVIE_JAM_SERVER`).
 */
@Serializable
internal data class JamMember(
    val id: String,
    val name: String,
)

@Serializable
internal data class JamTrack(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("artist") val artist: String,
    @SerialName("duration") val durationSeconds: Int? = null,
    @SerialName("thumbs") val thumbnailUrl: String? = null,
) {
    fun toMusicTrack(): MusicTrack = MusicTrack(
        videoId = id,
        title = title,
        artist = artist,
        durationSeconds = durationSeconds,
        thumbnailUrl = thumbnailUrl,
    )

    companion object {
        fun fromMusicTrack(track: MusicTrack): JamTrack = JamTrack(
            id = track.videoId,
            title = track.title,
            artist = track.artist,
            durationSeconds = track.durationSeconds,
            thumbnailUrl = track.thumbnailUrl?.takeIf { JamSafety.isAllowedYouTubeImage(it) },
        )
    }
}  

@Serializable
internal data class JamRoomState(
    val vid: String = "",
    val pos: Long = 0L,
    val playing: Boolean = false,
    val queue: List<JamTrack> = emptyList(),
    val index: Int = 0,
)

internal enum class JamRole {
    NONE,
    HOST,
    GUEST,
}

internal data class JamUiState(
    val active: Boolean = false,
    val role: JamRole = JamRole.NONE,
    val roomCode: String = "",
    val status: String = "Tidak terhubung",
    val members: List<JamMember> = emptyList(),
    val allowGuestControl: Boolean = false,
    val allowGuestQueue: Boolean = true,
    val error: String? = null,
)

internal object JamSafety {
    private val VIDEO_ID_REGEX = Regex("^[A-Za-z0-9_-]{11}$")
    private val ROOM_CODE_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"

    fun isVideoId(id: String): Boolean = VIDEO_ID_REGEX.matches(id)

    fun isAllowedYouTubeImage(url: String): Boolean {
        if (!url.startsWith("https://")) return false
        val host = url.removePrefix("https://").substringBefore('/').substringBefore('?').substringBefore('#')
        if (host.isEmpty() || !host.all { it.isLetterOrDigit() || it == '.' || it == '-' }) return false
        return host == "ytimg.com" || host.endsWith(".ytimg.com") ||
            host == "googleusercontent.com" || host.endsWith(".googleusercontent.com") ||
            host == "ggpht.com" || host.endsWith(".ggpht.com")
    }

    fun sanitizeTrack(track: JamTrack): JamTrack? {
        if (!isVideoId(track.id)) return null
        val safeThumb = track.thumbnailUrl?.takeIf(::isAllowedYouTubeImage)
        return track.copy(thumbnailUrl = safeThumb)
    }

    fun generateRoomCode(length: Int = 6): String =
        CharArray(length) { ROOM_CODE_ALPHABET[Random.nextInt(ROOM_CODE_ALPHABET.length)] }.concatToString()
}

internal class JamSessionManager(
    private val scope: CoroutineScope,
    private val playback: MusicPlayback,
    private val serverUrl: String = System.getenv("ROSAVIE_JAM_SERVER")?.takeIf { it.startsWith("wss://") }
        ?: "wss://jam.aerimusic.app",
    private val http: OkHttpClient = OkHttpClient.Builder()
        .pingInterval(20, TimeUnit.SECONDS)
        .build(),
) {
    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }
    private val mutableState = MutableStateFlow(JamUiState())
    val state: StateFlow<JamUiState> = mutableState

    private var socket: WebSocket? = null
    private var heartbeatJob: Job? = null
    private var myId: String = ""
    private var hostId: String = ""
    private var lastSyncedVid: String = ""

    fun hostRoom(displayName: String, code: String = JamSafety.generateRoomCode()) {
        connect(code.trim().uppercase(), create = true, displayName = displayName.ifBlank { "Host" })
    }

    fun joinRoom(code: String, displayName: String) {
        val normalized = code.trim().uppercase()
        if (normalized.length < 4) {
            mutableState.update { it.copy(error = "Kode room minimal 4 karakter.") }
            return
        }
        connect(normalized, create = false, displayName = displayName.ifBlank { "Guest" })
    }

    fun leaveRoom() {
        heartbeatJob?.cancel()
        heartbeatJob = null
        runCatching { socket?.send("""{"t":"bye"}""") }
        socket?.close(1000, "leave")
        socket = null
        lastSyncedVid = ""
        mutableState.value = JamUiState()
    }

    fun setGuestPermissions(control: Boolean, queue: Boolean) {
        if (mutableState.value.role != JamRole.HOST) return
        socket?.send("""{"t":"control","on":$control,"queue":$queue}""")
        mutableState.update { it.copy(allowGuestControl = control, allowGuestQueue = queue) }
    }

    fun broadcastHostState() {
        if (mutableState.value.role != JamRole.HOST) return
        val pb = playback.state.value
        val vid = pb.current?.videoId ?: ""
        val queue = pb.queue.map(JamTrack::fromMusicTrack)
        val roomState = JamRoomState(
            vid = vid,
            pos = pb.positionMs,
            playing = pb.isPlaying,
            queue = queue,
            index = pb.currentIndex.coerceAtLeast(0),
        )
        val payload = json.encodeToString(roomState).dropLast(1) + ",\"t\":\"state\"}"
        socket?.send(payload)
    }

    private fun connect(code: String, create: Boolean, displayName: String) {
        leaveRoom()
        mutableState.value = JamUiState(
            active = true,
            role = if (create) JamRole.HOST else JamRole.GUEST,
            roomCode = code,
            status = "Menghubungkan ke room $code...",
        )

        val request = Request.Builder().url(serverUrl).build()
        socket = http.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                val hello = """{"t":"hello","code":"$code","create":$create,"name":${json.encodeToString(displayName)}}"""
                webSocket.send(hello)
                if (create) {
                    startHostHeartbeat()
                }
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                handleMessage(text)
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                mutableState.update {
                    it.copy(
                        active = false,
                        status = "Terputus",
                        error = t.message ?: "Koneksi Jam gagal.",
                    )
                }
            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                mutableState.update { it.copy(active = false, status = "Room ditutup") }
            }
        })
    }

    private fun startHostHeartbeat() {
        heartbeatJob?.cancel()
        heartbeatJob = scope.launch(Dispatchers.Default) {
            while (isActive && mutableState.value.role == JamRole.HOST) {
                delay(3000)
                val pb = playback.state.value
                val vid = pb.current?.videoId ?: ""
                if (vid.isNotEmpty()) {
                    val tick = """{"t":"tick","vid":"$vid","pos":${pb.positionMs},"playing":${pb.isPlaying}}"""
                    socket?.send(tick)
                }
            }
        }
    }

    internal fun handleMessage(text: String) {
        val obj = runCatching { json.parseToJsonElement(text).jsonObject }.getOrNull() ?: return
        val type = obj["t"]?.jsonPrimitive?.content ?: return
        when (type) {
            "welcome" -> {
                myId = obj["you"]?.jsonPrimitive?.content.orEmpty()
                hostId = obj["host"]?.jsonPrimitive?.content.orEmpty()
                val role = if (myId.isNotEmpty() && myId == hostId) JamRole.HOST else JamRole.GUEST
                val control = obj["control"]?.jsonPrimitive?.content?.toBooleanStrictOrNull() ?: false
                val queue = obj["queue"]?.jsonPrimitive?.content?.toBooleanStrictOrNull() ?: true
                mutableState.update {
                    it.copy(
                        active = true,
                        role = role,
                        status = if (role == JamRole.HOST) "Menjadi Host (${it.roomCode})" else "Bergabung ke ${it.roomCode}",
                        allowGuestControl = control,
                        allowGuestQueue = queue,
                        error = null,
                    )
                }
                if (role == JamRole.HOST) broadcastHostState()
            }
            "control" -> {
                val on = obj["on"]?.jsonPrimitive?.content?.toBooleanStrictOrNull() ?: false
                val q = obj["queue"]?.jsonPrimitive?.content?.toBooleanStrictOrNull() ?: true
                mutableState.update { it.copy(allowGuestControl = on, allowGuestQueue = q) }
            }
            "state" -> {
                if (mutableState.value.role != JamRole.GUEST) return
                applyRemoteState(obj)
            }
            "tick" -> {
                if (mutableState.value.role != JamRole.GUEST) return
                val vid = obj["vid"]?.jsonPrimitive?.content.orEmpty()
                val pos = obj["pos"]?.jsonPrimitive?.content?.toLongOrNull() ?: return
                val playing = obj["playing"]?.jsonPrimitive?.content?.toBooleanStrictOrNull() ?: return
                if (vid.isNotEmpty() && JamSafety.isVideoId(vid)) {
                    syncGuestPlayback(vid, pos, playing)
                }
            }
            "ended" -> {
                leaveRoom()
                mutableState.update { it.copy(status = "Room diakhiri oleh host") }
            }
            "error" -> {
                val msg = obj["msg"]?.jsonPrimitive?.content ?: obj["code"]?.jsonPrimitive?.content ?: "Jam error"
                mutableState.update { it.copy(error = msg) }
            }
        }
    }

    private fun applyRemoteState(obj: JsonObject) {
        val state = runCatching { json.decodeFromJsonElement(JamRoomState.serializer(), obj) }.getOrNull() ?: return
        val safeQueue = state.queue.mapNotNull(JamSafety::sanitizeTrack)
        if (safeQueue.isEmpty() || state.index !in safeQueue.indices) return
        val tracks = safeQueue.map(JamTrack::toMusicTrack)
        val targetTrack = tracks[state.index]
        if (lastSyncedVid != targetTrack.videoId) {
            lastSyncedVid = targetTrack.videoId
            scope.launch(Dispatchers.Main) {
                playback.playQueue(tracks, state.index)
            }
        }
        syncGuestPlayback(targetTrack.videoId, state.pos, state.playing)
    }

    private fun syncGuestPlayback(vid: String, posMs: Long, playing: Boolean) {
        val cur = playback.state.value
        if (cur.current?.videoId != vid) return
        val drift = kotlin.math.abs(cur.positionMs - posMs)
        scope.launch(Dispatchers.Main) {
            if (drift > 2500L && cur.durationMs > 0) {
                playback.seekTo(posMs.coerceIn(0L, cur.durationMs))
            }
            if (cur.isPlaying != playing && !cur.isLoading) {
                playback.togglePlayback()
            }
        }
    }
}
