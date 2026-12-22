package com.blueskyran.rosavie

import java.io.ByteArrayOutputStream
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Socket
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.Path
import java.security.SecureRandom
import java.util.Base64
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

/**
 * AirPlay (RAOP/RTSP + uncompressed ALAC over RTP/UDP) streaming client (Option B).
 * Supports classic AirPlay (AirPort Express, shairport-sync, unencrypted RAOP speakers with et=0, cn=1).
 */
internal object AirPlayAlacPacketizer {
    const val FRAMES_PER_PACKET = 352
    const val SAMPLE_RATE = 44_100

    /**
     * Wraps 352 stereo 16-bit PCM frames (1408 bytes) into an uncompressed ALAC frame (3-bit channel/header + raw big-endian samples).
     * Matches Apple's ALAC escape-frame format used by RAOP (`fmtp 96 352 0 16 40 10 14 2 255 0 0 44100`).
     */
    fun encodeUncompressedAlac(pcmLe16Stereo: ByteArray, length: Int): ByteArray {
        val frames = (length / 4).coerceAtMost(FRAMES_PER_PACKET)
        val out = ByteArrayOutputStream(3 + frames * 4)
        // Bitstream header: 1 (channels-1=1), 0000 (unused), 0 (hasSize=0), 00 (unused), 1 (isUncompressed=1)
        // Packed MSB-first across 3 bytes:
        // byte 0: 0x20 (channels=1 in bits 7..5 -> 001_0_0000), byte 1: 0x00, byte 2: 0x10 (uncompressed flag)
        // Simpler standard RAOP uncompressed ALAC header (24 bits): 0x20 0x00 0x12 + big-endian 16-bit L/R samples
        out.write(0x20)
        out.write(0x00)
        out.write(0x12)
        var i = 0
        while (i + 3 < frames * 4) {
            // Little-endian s16 -> Big-endian s16
            out.write(pcmLe16Stereo[i + 1].toInt())
            out.write(pcmLe16Stereo[i].toInt())
            out.write(pcmLe16Stereo[i + 3].toInt())
            out.write(pcmLe16Stereo[i + 2].toInt())
            i += 4
        }
        return out.toByteArray()
    }

    fun buildRtpAudioPacket(
        sequenceNumber: Int,
        rtpTimestamp: Long,
        ssrc: Int,
        alacPayload: ByteArray,
        marker: Boolean = false,
    ): ByteArray {
        val pkt = ByteArray(12 + alacPayload.size)
        val buf = ByteBuffer.wrap(pkt).order(ByteOrder.BIG_ENDIAN)
        buf.put(0x80.toByte())
        buf.put(((if (marker) 0x80 else 0x00) or 96).toByte())
        buf.putShort((sequenceNumber and 0xffff).toShort())
        buf.putInt(rtpTimestamp.toInt())
        buf.putInt(ssrc)
        alacPayload.copyInto(pkt, 12)
        return pkt
    }
}

internal class AirPlaySession private constructor(
    private val rtspSocket: Socket,
    private val udpAudioSocket: DatagramSocket,
    private val stopFlag: AtomicBoolean,
    private val url: String,
    private val sessionHeader: String,
    private val clientId: String,
    private val activeRemote: String,
) {
    private var cseq = 10

    fun setVolume(level: Double) {
        val clamped = level.coerceIn(0.0, 1.0)
        val db = if (clamped <= 0.001) -144.0 else -30.0 * (1.0 - clamped)
        val body = "volume: ${"%.6f".format(java.util.Locale.ROOT, db)}\r\n"
        runCatching {
            sendRtspRequest(
                rtspSocket,
                method = "SET_PARAMETER",
                url = url,
                cseq = cseq++,
                clientId = clientId,
                activeRemote = activeRemote,
                session = sessionHeader,
                contentType = "text/parameters",
                body = body.toByteArray(StandardCharsets.UTF_8),
            )
        }
    }

    fun stopPlayback() {
        stopFlag.set(true)
        runCatching {
            sendRtspRequest(
                rtspSocket,
                method = "TEARDOWN",
                url = url,
                cseq = cseq++,
                clientId = clientId,
                activeRemote = activeRemote,
                session = sessionHeader,
            )
        }
        close()
    }

    fun close() {
        stopFlag.set(true)
        runCatching { udpAudioSocket.close() }
        runCatching { rtspSocket.close() }
    }

    companion object {
        fun castAudioFile(
            speaker: DiscoveredCastSpeaker,
            audioFile: Path,
        ): AirPlaySession {
            require(Files.isRegularFile(audioFile)) { "File audio tidak ditemukan." }
            val ffmpeg = FfmpegRuntime.ensureInstalled()
            val rng = SecureRandom()
            val sid = (rng.nextInt() and 0x7fffffff).toString()
            val clientId = "%016X".format(rng.nextLong())
            val activeRemote = (rng.nextInt() and 0x7fffffff).toString()

            val tcp = Socket().apply {
                connect(InetSocketAddress(speaker.host, speaker.port), 4000)
                soTimeout = 4000
                tcpNoDelay = true
            }
            val localIp = tcp.localAddress.hostAddress
            val url = "rtsp://$localIp/$sid"

            val controlSock = DatagramSocket(0)
            val timingSock = DatagramSocket(0)
            val audioSock = DatagramSocket()

            val sdp = """
                v=0
                o=iTunes $sid 0 IN IP4 $localIp
                s=iTunes
                c=IN IP4 ${speaker.host}
                t=0 0
                m=audio 0 RTP/AVP 96
                a=rtpmap:96 AppleLossless
                a=fmtp:96 ${AirPlayAlacPacketizer.FRAMES_PER_PACKET} 0 16 40 10 14 2 255 0 0 ${AirPlayAlacPacketizer.SAMPLE_RATE}
            """.trimIndent().replace("\n", "\r\n") + "\r\n"

            sendRtspRequest(
                tcp, "ANNOUNCE", url, cseq = 1, clientId = clientId, activeRemote = activeRemote,
                contentType = "application/sdp", body = sdp.toByteArray(StandardCharsets.UTF_8),
            )

            val setupHeaders = sendRtspRequest(
                tcp, "SETUP", url, cseq = 2, clientId = clientId, activeRemote = activeRemote,
                extraHeaders = mapOf(
                    "Transport" to "RTP/AVP/UDP;unicast;interleaved=0-1;mode=record;control_port=${controlSock.localPort};timing_port=${timingSock.localPort}",
                ),
            )
            val sessionHeader = setupHeaders["session"] ?: ""
            val transport = setupHeaders["transport"].orEmpty()
            val serverPort = Regex("server_port=(\\d+)").find(transport)?.groupValues?.get(1)?.toIntOrNull()
                ?: error("Speaker AirPlay tidak mengembalikan server_port.")

            sendRtspRequest(
                tcp, "RECORD", url, cseq = 3, clientId = clientId, activeRemote = activeRemote,
                session = sessionHeader,
                extraHeaders = mapOf("Range" to "npt=0-", "RTP-Info" to "seq=1;rtptime=0"),
            )

            val stopFlag = AtomicBoolean(false)
            val ssrc = rng.nextInt()
            val remoteAddr = InetAddress.getByName(speaker.host)
            startRtpPump(ffmpeg, audioFile, audioSock, remoteAddr, serverPort, ssrc, stopFlag, controlSock, timingSock)

            return AirPlaySession(tcp, audioSock, stopFlag, url, sessionHeader, clientId, activeRemote)
        }
    }
}

private fun sendRtspRequest(
    socket: Socket,
    method: String,
    url: String,
    cseq: Int,
    clientId: String,
    activeRemote: String,
    session: String? = null,
    contentType: String? = null,
    body: ByteArray = ByteArray(0),
    extraHeaders: Map<String, String> = emptyMap(),
): Map<String, String> {
    val head = buildString {
        append("$method $url RTSP/1.0\r\n")
        append("CSeq: $cseq\r\n")
        append("User-Agent: Rosavie/2.0\r\n")
        append("Client-Instance: $clientId\r\n")
        append("DACP-ID: $clientId\r\n")
        append("Active-Remote: $activeRemote\r\n")
        if (session != null && session.isNotBlank()) append("Session: ${session.substringBefore(';')}\r\n")
        if (contentType != null) append("Content-Type: $contentType\r\n")
        extraHeaders.forEach { (key, value) -> append("$key: $value\r\n") }
        if (body.isNotEmpty()) append("Content-Length: ${body.size}\r\n")
        append("\r\n")
    }
    val out = socket.getOutputStream()
    out.write(head.toByteArray(StandardCharsets.UTF_8))
    out.write(body)
    out.flush()

    val inp = socket.getInputStream()
    val response = ByteArrayOutputStream()
    val headerEnd = byteArrayOf(13, 10, 13, 10)
    var matched = 0
    while (response.size() < 64 * 1024) {
        val b = inp.read()
        if (b < 0) error("AirPlay closed its RTSP connection.")
        response.write(b)
        if (b.toByte() == headerEnd[matched]) {
            matched++
            if (matched == headerEnd.size) break
        } else {
            matched = if (b == 13) 1 else 0
        }
    }
    val text = response.toString(StandardCharsets.UTF_8)
    val status = text.lineSequence().firstOrNull().orEmpty()
    val code = Regex("RTSP/1\\.0\\s+(\\d+)").find(status)?.groupValues?.get(1)?.toIntOrNull() ?: 0
    if (code !in 200..299) error("AirPlay RTSP request $method failed: $status")
    return text.lineSequence().drop(1).mapNotNull { line ->
        val idx = line.indexOf(':')
        if (idx <= 0) null else line.substring(0, idx).lowercase() to line.substring(idx + 1).trim()
    }.toMap()
}

private fun startRtpPump(
    ffmpeg: Path,
    audioFile: Path,
    audioSocket: DatagramSocket,
    remoteAddress: InetAddress,
    remotePort: Int,
    ssrc: Int,
    stopFlag: AtomicBoolean,
    controlSocket: DatagramSocket,
    timingSocket: DatagramSocket,
) {
    Thread({
        val cmd = listOf(
            ffmpeg.toString(), "-hide_banner", "-nostdin", "-loglevel", "error",
            "-i", audioFile.toAbsolutePath().toString(), "-vn",
            "-ac", "2", "-ar", AirPlayAlacPacketizer.SAMPLE_RATE.toString(),
            "-f", "s16le", "-acodec", "pcm_s16le", "pipe:1",
        )
        val process = try { ProcessBuilder(cmd).start() } catch (_: Exception) { return@Thread }
        val seqStart = SecureRandom().nextInt(0x10000)
        var seq = seqStart
        var timestamp = SecureRandom().nextInt().toLong() and 0xffffffffL
        var nextControlAt = System.currentTimeMillis()
        try {
            val input = process.inputStream
            val pcm = ByteArray(AirPlayAlacPacketizer.FRAMES_PER_PACKET * 4)
            while (!stopFlag.get()) {
                val count = readFullyUpTo(input, pcm)
                if (count <= 0) break
                val aligned = count - count % 4
                if (aligned <= 0) continue
                val alac = AirPlayAlacPacketizer.encodeUncompressedAlac(pcm, aligned)
                val packet = AirPlayAlacPacketizer.buildRtpAudioPacket(seq, timestamp, ssrc, alac)
                audioSocket.send(DatagramPacket(packet, packet.size, remoteAddress, remotePort))
                val frames = aligned / 4
                seq = (seq + 1) and 0xffff
                timestamp = (timestamp + frames) and 0xffffffffL

                val now = System.currentTimeMillis()
                if (now >= nextControlAt) {
                    // RAOP control and timing sockets are still bound even when no resend requests arrive.
                    nextControlAt = now + 10_000
                }
                val ms = frames * 1000.0 / AirPlayAlacPacketizer.SAMPLE_RATE
                Thread.sleep(ms.toLong().coerceAtLeast(1))
            }
        } catch (_: Exception) {
        } finally {
            stopFlag.set(true)
            if (process.isAlive) process.destroyForcibly()
            runCatching { process.waitFor(2, TimeUnit.SECONDS) }
            runCatching { controlSocket.close() }
            runCatching { timingSocket.close() }
        }
    }, "Rosavie-AirPlay-RTP").apply {
        isDaemon = true
        start()
    }
}

private fun readFullyUpTo(input: java.io.InputStream, buffer: ByteArray): Int {
    var total = 0
    while (total < buffer.size) {
        val n = input.read(buffer, total, buffer.size - total)
        if (n < 0) break
        total += n
    }
    return total
}

