package com.blueskyran.rosavie

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.charset.StandardCharsets
import java.util.UUID
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

internal class DiscordPresenceService(
    private val clientIdProvider: () -> String = { DEFAULT_CLIENT_ID },
    private val enabledProvider: () -> Boolean = { true },
) {
    private val executor = Executors.newSingleThreadExecutor { runnable ->
        Thread(runnable, "rosavie-discord-rpc").apply { isDaemon = true }
    }
    private val closed = AtomicBoolean(false)
    private var pipe: RandomAccessFile? = null
    private var connectedClientId: String? = null
    private var lastSignature: String? = null

    fun update(state: PlaybackState) {
        if (closed.get()) return
        val enabled = enabledProvider()
        val clientId = clientIdProvider().trim().ifEmpty { DEFAULT_CLIENT_ID }
        val track = state.current
        val signature = "$enabled|$clientId|${track?.videoId}|${state.isPlaying}|${state.durationMs}|${state.positionMs / 15_000L}"
        if (signature == lastSignature) return
        lastSignature = signature

        executor.execute {
            if (closed.get()) return@execute
            if (!enabled) {
                disconnect()
                return@execute
            }
            if (!ensureConnected(clientId)) return@execute
            val payload = if (track != null && state.isPlaying) {
                buildActivityPayload(track, state)
            } else {
                buildClearPayload()
            }
            if (!sendFrame(OP_FRAME, payload)) disconnect()
        }
    }

    fun close() {
        if (!closed.compareAndSet(false, true)) return
        executor.execute {
            runCatching { if (pipe != null) sendFrame(OP_FRAME, buildClearPayload()) }
            disconnect()
        }
        executor.shutdown()
    }

    private fun ensureConnected(clientId: String): Boolean {
        if (pipe != null && connectedClientId == clientId) return true
        disconnect()
        for (index in 0..9) {
            try {
                val handle = RandomAccessFile("\\\\.\\pipe\\discord-ipc-$index", "rw")
                pipe = handle
                connectedClientId = clientId
                val handshake = Json.encodeToString(buildJsonObject {
                    put("v", 1)
                    put("client_id", clientId)
                })
                if (!sendFrame(OP_HANDSHAKE, handshake)) {
                    disconnect()
                    continue
                }
                readFrame()
                return true
            } catch (_: IOException) {
                disconnect()
            }
        }
        return false
    }

    private fun sendFrame(opcode: Int, jsonPayload: String): Boolean {
        val handle = pipe ?: return false
        return try {
            val bytes = jsonPayload.toByteArray(StandardCharsets.UTF_8)
            val header = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN)
                .putInt(opcode).putInt(bytes.size).array()
            handle.write(ByteArrayOutputStream(8 + bytes.size).apply {
                write(header); write(bytes)
            }.toByteArray())
            true
        } catch (_: IOException) {
            false
        }
    }

    private fun readFrame(): String? {
        val handle = pipe ?: return null
        return try {
            val header = ByteArray(8)
            handle.readFully(header)
            val buffer = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN)
            buffer.int
            val length = buffer.int
            if (length <= 0 || length > 1024 * 1024) return null
            val body = ByteArray(length)
            handle.readFully(body)
            String(body, StandardCharsets.UTF_8)
        } catch (_: IOException) {
            null
        }
    }

    private fun disconnect() {
        runCatching { pipe?.close() }
        pipe = null
        connectedClientId = null
    }

    internal companion object {
        const val DEFAULT_CLIENT_ID = "1355427646910300250"
        const val ENABLED_SETTING_KEY = "discord.rpc.enabled"
        const val CLIENT_ID_SETTING_KEY = "discord.rpc.clientId"
        private const val OP_HANDSHAKE = 0
        private const val OP_FRAME = 1

        fun buildActivityPayload(track: MusicTrack, state: PlaybackState, nowMs: Long = System.currentTimeMillis()): String {
            val startEpochSec = ((nowMs - state.positionMs.coerceAtLeast(0L)) / 1000L).coerceAtLeast(0L)
            val endEpochSec = if (state.durationMs > 0L) {
                ((nowMs + (state.durationMs - state.positionMs).coerceAtLeast(0L)) / 1000L)
            } else null
            val activity = buildJsonObject {
                put("type", 2)
                put("details", track.title.take(128))
                put("state", track.artist.ifBlank { "Rosavie Desktop" }.take(128))
                put("timestamps", buildJsonObject {
                    put("start", startEpochSec)
                    if (endEpochSec != null) put("end", endEpochSec)
                })
                put("assets", buildJsonObject {
                    val thumb = track.thumbnailUrl?.takeIf { it.startsWith("http") }
                    put("large_image", thumb ?: "rosavie_logo")
                    put("large_text", "Rosavie Desktop")
                })
            }
            return Json.encodeToString(buildJsonObject {
                put("cmd", "SET_ACTIVITY")
                put("nonce", UUID.randomUUID().toString())
                put("args", buildJsonObject {
                    put("pid", ProcessHandle.current().pid())
                    put("activity", activity)
                })
            })
        }

        fun buildClearPayload(): String = Json.encodeToString(buildJsonObject {
            put("cmd", "SET_ACTIVITY")
            put("nonce", UUID.randomUUID().toString())
            put("args", buildJsonObject {
                put("pid", ProcessHandle.current().pid())
                put("activity", JsonNull)
            })
        })
    }
}
