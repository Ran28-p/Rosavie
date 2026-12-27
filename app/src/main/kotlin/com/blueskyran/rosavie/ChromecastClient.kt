package com.blueskyran.rosavie

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.security.SecureRandom
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocket
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

/**
 * Chromecast (Google Cast v2) TLS protobuf + local HTTP WAV streaming client (Option B).
 */
internal object CastMessageCodec {
    fun encode(source: String, destination: String, namespace: String, payload: String): ByteArray {
        val body = ByteArrayOutputStream()
        // protocol_version = 0 (CASTV2_1_0)
        body.write(0x08)
        body.write(0x00)
        writeStringField(body, 2, source)
        writeStringField(body, 3, destination)
        writeStringField(body, 4, namespace)
        // payload_type = 0 (STRING)
        body.write(0x28)
        body.write(0x00)
        writeStringField(body, 6, payload)
        val bodyBytes = body.toByteArray()
        val frame = ByteArray(4 + bodyBytes.size)
        ByteBuffer.wrap(frame, 0, 4).order(ByteOrder.BIG_ENDIAN).putInt(bodyBytes.size)
        bodyBytes.copyInto(frame, 4)
        return frame
    }

    fun decode(body: ByteArray): Pair<String, String> {
        var namespace = ""
        var payload = ""
        var at = 0
        while (at < body.size) {
            val (key, nextAt) = readVarint(body, at)
            at = nextAt
            val wire = (key and 7L).toInt()
            val field = (key ushr 3).toInt()
            when (wire) {
                0 -> {
                    val (_, afterVal) = readVarint(body, at)
                    at = afterVal
                }
                2 -> {
                    val (lenLong, afterLen) = readVarint(body, at)
                    val len = lenLong.toInt()
                    at = afterLen
                    if (len < 0 || at + len > body.size) break
                    val str = String(body, at, len, StandardCharsets.UTF_8)
                    at += len
                    if (field == 4) namespace = str
                    else if (field == 6) payload = str
                }
                else -> break
            }
        }
        return namespace to payload
    }

    private fun writeStringField(out: ByteArrayOutputStream, field: Int, value: String) {
        val bytes = value.toByteArray(StandardCharsets.UTF_8)
        out.write((field shl 3) or 2)
        writeVarint(out, bytes.size.toLong())
        out.write(bytes)
    }

    private fun writeVarint(out: ByteArrayOutputStream, value: Long) {
        var n = value
        while (true) {
            val b = (n and 0x7fL).toInt()
            n = n ushr 7
            if (n == 0L) {
                out.write(b)
                return
            }
            out.write(b or 0x80)
        }
    }

    private fun readVarint(data: ByteArray, start: Int): Pair<Long, Int> {
        var n = 0L
        var shift = 0
        var pos = start
        while (pos < data.size && shift < 64) {
            val b = data[pos++].toInt() and 0xff
            n = n or ((b and 0x7f).toLong() shl shift)
            if ((b and 0x80) == 0) return n to pos
            shift += 7
        }
        return n to pos
    }
}

internal class ChromecastSession private constructor(
    private val socket: SSLSocket,
    private val transportId: String,
    private val httpServer: ServerSocket,
    private val streamStop: AtomicBoolean,
) {
    private val out: OutputStream = socket.outputStream
    private var nextId = 10L

    fun setVolume(level: Double) {
        val clamped = level.coerceIn(0.0, 1.0)
        send(
            "receiver-0",
            NS_RECEIVER,
            """{"type":"SET_VOLUME","volume":{"level":$clamped},"requestId":${nextId++}}""",
        )
    }

    fun stopPlayback() {
        streamStop.set(true)
        runCatching {
            send(
                "receiver-0",
                NS_RECEIVER,
                """{"type":"STOP","requestId":${nextId++}}""",
            )
        }
        close()
    }

    fun close() {
        streamStop.set(true)
        runCatching { socket.close() }
        runCatching { httpServer.close() }
    }

    private fun send(destination: String, namespace: String, payload: String) {
        val frame = CastMessageCodec.encode("sender-0", destination, namespace, payload)
        synchronized(out) {
            out.write(frame)
            out.flush()
        }
    }

    companion object {
        private const val MEDIA_RECEIVER_APP_ID = "CC1AD845"
        private const val NS_CONNECTION = "urn:x-cast:com.google.cast.tp.connection"
        private const val NS_HEARTBEAT = "urn:x-cast:com.google.cast.tp.heartbeat"
        private const val NS_RECEIVER = "urn:x-cast:com.google.cast.receiver"
        private const val NS_MEDIA = "urn:x-cast:com.google.cast.media"

        fun castAudioFile(
            speaker: DiscoveredCastSpeaker,
            audioFile: Path,
            title: String,
        ): ChromecastSession {
            require(Files.isRegularFile(audioFile)) { "File audio tidak ditemukan." }
            val ffmpeg = FfmpegRuntime.ensureInstalled()
            val trustAll = arrayOf<TrustManager>(object : X509TrustManager {
                override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) = Unit
                override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) = Unit
                override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
            })
            val ctx = SSLContext.getInstance("TLS").apply { init(null, trustAll, SecureRandom()) }
            val rawTcp = Socket().apply { connect(InetSocketAddress(speaker.host, speaker.port), 5000) }
            val ssl = ctx.socketFactory.createSocket(rawTcp, speaker.host, speaker.port, true) as SSLSocket
            ssl.soTimeout = 5000
            ssl.startHandshake()

            val localIp = rawTcp.localAddress.hostAddress
            val server = ServerSocket(0, 2, InetAddress.getByName(localIp))
            val streamStop = AtomicBoolean(false)
            startWavHttpServer(server, streamStop, ffmpeg, audioFile)

            val out = ssl.outputStream
            val inp = ssl.inputStream
            val json = Json { ignoreUnknownKeys = true }

            fun writeMsg(dest: String, ns: String, payload: String) {
                out.write(CastMessageCodec.encode("sender-0", dest, ns, payload))
                out.flush()
            }

            writeMsg("receiver-0", NS_CONNECTION, """{"type":"CONNECT","origin":{},"userAgent":"Rosavie"}""")
            writeMsg("receiver-0", NS_RECEIVER, """{"type":"LAUNCH","appId":"$MEDIA_RECEIVER_APP_ID","requestId":1}""")

            var transportId = ""
            val deadline = System.currentTimeMillis() + 6000
            while (System.currentTimeMillis() < deadline && transportId.isEmpty()) {
                val (ns, payload) = readCastFrame(inp) ?: break
                if (ns == NS_HEARTBEAT && payload.contains("PING")) {
                    writeMsg("receiver-0", NS_HEARTBEAT, """{"type":"PONG"}""")
                } else if (ns == NS_RECEIVER && payload.contains("RECEIVER_STATUS")) {
                    val obj = runCatching { json.parseToJsonElement(payload).jsonObject }.getOrNull() ?: continue
                    val apps = obj["status"]?.jsonObject?.get("applications")?.jsonArray ?: continue
                    val app = apps.firstOrNull {
                        it.jsonObject["appId"]?.jsonPrimitive?.content == MEDIA_RECEIVER_APP_ID
                    }?.jsonObject ?: continue
                    transportId = app["transportId"]?.jsonPrimitive?.content.orEmpty()
                }
            }
            if (transportId.isEmpty()) {
                streamStop.set(true)
                runCatching { ssl.close() }
                runCatching { server.close() }
                error("Chromecast tidak memulai Default Media Receiver.")
            }

            writeMsg(transportId, NS_CONNECTION, """{"type":"CONNECT","origin":{},"userAgent":"Rosavie"}""")
            val streamUrl = "http://$localIp:${server.localPort}/stream.wav"
            val escapedTitle = title.replace("\"", "'")
            val loadJson = """{"type":"LOAD","autoplay":true,"requestId":2,"media":{"contentId":"$streamUrl","contentType":"audio/wav","streamType":"LIVE","metadata":{"metadataType":0,"title":"$escapedTitle"}}}"""
            writeMsg(transportId, NS_MEDIA, loadJson)

            return ChromecastSession(ssl, transportId, server, streamStop)
        }

        private fun readCastFrame(inp: InputStream): Pair<String, String>? {
            val lenBytes = ByteArray(4)
            var read = 0
            while (read < 4) {
                val r = inp.read(lenBytes, read, 4 - read)
                if (r < 0) return null
                read += r
            }
            val len = ByteBuffer.wrap(lenBytes).order(ByteOrder.BIG_ENDIAN).int
            if (len <= 0 || len > (1 shl 20)) return null
            val body = ByteArray(len)
            read = 0
            while (read < len) {
                val r = inp.read(body, read, len - read)
                if (r < 0) return null
                read += r
            }
            return CastMessageCodec.decode(body)
        }

        private fun startWavHttpServer(
            server: ServerSocket,
            stop: AtomicBoolean,
            ffmpeg: Path,
            audioFile: Path,
        ) {
            Thread({
                try {
                    server.soTimeout = 15_000
                    while (!stop.get()) {
                        val client = try { server.accept() } catch (_: Exception) { break }
                        client.use { sock ->
                            sock.getInputStream().bufferedReader().readLine()
                            val hdr = "HTTP/1.1 200 OK\r\nContent-Type: audio/wav\r\nConnection: close\r\n\r\n"
                            sock.getOutputStream().write(hdr.toByteArray(StandardCharsets.US_ASCII))
                            val cmd = listOf(
                                ffmpeg.toString(), "-hide_banner", "-nostdin", "-loglevel", "error",
                                "-i", audioFile.toAbsolutePath().toString(),
                                "-vn", "-ac", "2", "-ar", "44100", "-f", "wav", "pipe:1",
                            )
                            val proc = ProcessBuilder(cmd).start()
                            try {
                                val buf = ByteArray(16 * 1024)
                                val pIn = proc.inputStream
                                val cOut = sock.getOutputStream()
                                while (!stop.get()) {
                                    val n = pIn.read(buf)
                                    if (n < 0) break
                                    cOut.write(buf, 0, n)
                                }
                                cOut.flush()
                            } finally {
                                if (proc.isAlive) proc.destroyForcibly()
                                proc.waitFor(2, TimeUnit.SECONDS)
                            }
                        }
                    }
                } catch (_: Exception) {
                }
            }, "Rosavie-Cast-HTTP").apply {
                isDaemon = true
                start()
            }
        }
    }
}

