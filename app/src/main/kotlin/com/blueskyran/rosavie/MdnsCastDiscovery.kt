package com.blueskyran.rosavie

import java.io.ByteArrayOutputStream
import java.net.DatagramPacket
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.MulticastSocket
import java.net.NetworkInterface
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.charset.StandardCharsets

internal enum class CastProtocol {
    CHROMECAST,
    AIRPLAY,
}

internal data class DiscoveredCastSpeaker(
    val id: String,
    val name: String,
    val host: String,
    val port: Int,
    val protocol: CastProtocol,
    val txtProperties: Map<String, String> = emptyMap(),
)

/**
 * Pure-JVM mDNS/DNS-SD discovery for `_googlecast._tcp.local.` and `_raop._tcp.local.`
 * (zero external dependency, multicast 224.0.0.251:5353).
 */
internal object MdnsCastDiscovery {
    private const val MDNS_ADDR = "224.0.0.251"
    private const val MDNS_PORT = 5353
    const val CHROMECAST_SERVICE = "_googlecast._tcp.local"
    const val AIRPLAY_SERVICE = "_raop._tcp.local"

    fun buildPtrQuery(serviceName: String): ByteArray {
        val out = ByteArrayOutputStream()
        out.write(byteArrayOf(0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0))
        writeDnsName(out, serviceName)
        out.write(byteArrayOf(0, 12, 0x80.toByte(), 1))
        return out.toByteArray()
    }

    private fun writeDnsName(out: ByteArrayOutputStream, name: String) {
        name.trimEnd('.').split('.').forEach { label ->
            val bytes = label.toByteArray(StandardCharsets.UTF_8)
            out.write(bytes.size and 0x3f)
            out.write(bytes)
        }
        out.write(0)
    }

    fun discover(timeoutMs: Int = 2500): List<DiscoveredCastSpeaker> {
        val group = InetAddress.getByName(MDNS_ADDR)
        val speakers = linkedMapOf<String, DiscoveredCastSpeaker>()
        val socket = MulticastSocket(null)
        socket.reuseAddress = true
        socket.bind(InetSocketAddress(MDNS_PORT))
        try {
            socket.soTimeout = 350
            NetworkInterface.getNetworkInterfaces()?.toList().orEmpty()
                .filter { it.isUp && !it.isLoopback && it.supportsMulticast() }
                .forEach { iface ->
                    runCatching { socket.joinGroup(InetSocketAddress(group, MDNS_PORT), iface) }
                }

            listOf(
                buildPtrQuery(CHROMECAST_SERVICE),
                buildPtrQuery(AIRPLAY_SERVICE),
            ).forEach { q ->
                socket.send(DatagramPacket(q, q.size, group, MDNS_PORT))
            }

            val deadline = System.currentTimeMillis() + timeoutMs
            val buf = ByteArray(4096)
            val srvMap = mutableMapOf<String, Pair<String, Int>>()
            val txtMap = mutableMapOf<String, Map<String, String>>()
            val aMap = mutableMapOf<String, String>()

            while (System.currentTimeMillis() < deadline) {
                val pkt = DatagramPacket(buf, buf.size)
                try {
                    socket.receive(pkt)
                    parsePacket(buf, pkt.length, srvMap, txtMap, aMap)
                } catch (_: Exception) {
                    // Timeout slice
                }
            }

            for ((fullName, srv) in srvMap) {
                val (targetHost, port) = srv
                val ip = aMap[targetHost] ?: targetHost
                val txt = txtMap[fullName].orEmpty()
                when {
                    fullName.contains(CHROMECAST_SERVICE, ignoreCase = true) -> {
                        val id = txt["id"]?.replace("-", "")?.lowercase() ?: fullName
                        val name = txt["fn"] ?: fullName.substringBefore('.')
                        speakers["cast:$id"] = DiscoveredCastSpeaker(
                            id = id,
                            name = name,
                            host = ip,
                            port = port,
                            protocol = CastProtocol.CHROMECAST,
                            txtProperties = txt,
                        )
                    }
                    fullName.contains(AIRPLAY_SERVICE, ignoreCase = true) -> {
                        val instance = fullName.substringBefore("._raop")
                        val display = instance.substringAfter('@', instance)
                        val id = instance.substringBefore('@', instance).lowercase()
                        speakers["airplay:$id"] = DiscoveredCastSpeaker(
                            id = id,
                            name = display,
                            host = ip,
                            port = port,
                            protocol = CastProtocol.AIRPLAY,
                            txtProperties = txt,
                        )
                    }
                }
            }
        } finally {
            runCatching { socket.close() }
        }
        return speakers.values.sortedBy { it.name.lowercase() }
    }

    internal fun parsePacket(
        data: ByteArray,
        length: Int,
        srvMap: MutableMap<String, Pair<String, Int>>,
        txtMap: MutableMap<String, Map<String, String>>,
        aMap: MutableMap<String, String>,
    ) {
        if (length < 12) return
        val buf = ByteBuffer.wrap(data, 0, length).order(ByteOrder.BIG_ENDIAN)
        buf.position(4)
        val qdCount = buf.short.toInt() and 0xffff
        val anCount = buf.short.toInt() and 0xffff
        val nsCount = buf.short.toInt() and 0xffff
        val arCount = buf.short.toInt() and 0xffff

        repeat(qdCount) {
            if (buf.position() >= length) return
            readName(data, length, buf)
            if (buf.remaining() < 4) return
            buf.position(buf.position() + 4)
        }

        val totalRecords = anCount + nsCount + arCount
        repeat(totalRecords) {
            if (buf.position() >= length) return
            val name = readName(data, length, buf)
            if (buf.remaining() < 10) return
            val type = buf.short.toInt() and 0xffff
            buf.short
            buf.int
            val rdLen = buf.short.toInt() and 0xffff
            val rdStart = buf.position()
            if (rdStart + rdLen > length) return

            when (type) {
                1 -> if (rdLen == 4) {
                    val ip = (0 until 4).joinToString(".") { (data[rdStart + it].toInt() and 0xff).toString() }
                    aMap[name] = ip
                }
                16 -> {
                    val props = mutableMapOf<String, String>()
                    var p = rdStart
                    val end = rdStart + rdLen
                    while (p < end) {
                        val len = data[p].toInt() and 0xff
                        p++
                        if (p + len > end) break
                        val entry = String(data, p, len, StandardCharsets.UTF_8)
                        val eq = entry.indexOf('=')
                        if (eq > 0) props[entry.substring(0, eq)] = entry.substring(eq + 1)
                        p += len
                    }
                    txtMap[name] = props
                }
                33 -> if (rdLen >= 6) {
                    val tmp = ByteBuffer.wrap(data, rdStart, rdLen).order(ByteOrder.BIG_ENDIAN)
                    tmp.short
                    tmp.short
                    val port = tmp.short.toInt() and 0xffff
                    val target = readName(data, length, tmp)
                    srvMap[name] = target to port
                }
            }
            buf.position(rdStart + rdLen)
        }
    }

    private fun readName(data: ByteArray, length: Int, buf: ByteBuffer): String {
        val parts = mutableListOf<String>()
        var pos = buf.position()
        var jumped = false
        var guard = 0
        while (pos < length && guard++ < 64) {
            val len = data[pos].toInt() and 0xff
            if (len == 0) {
                if (!jumped) buf.position(pos + 1)
                break
            }
            if ((len and 0xC0) == 0xC0) {
                if (pos + 1 >= length) break
                val ptr = ((len and 0x3F) shl 8) or (data[pos + 1].toInt() and 0xff)
                if (!jumped) buf.position(pos + 2)
                jumped = true
                pos = ptr
            } else {
                pos++
                if (pos + len > length) break
                parts.add(String(data, pos, len, StandardCharsets.UTF_8))
                pos += len
                if (!jumped) buf.position(pos)
            }
        }
        return parts.joinToString(".")
    }
}
