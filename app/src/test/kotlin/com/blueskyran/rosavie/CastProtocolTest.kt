package com.blueskyran.rosavie

import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CastProtocolTest {
    @Test
    fun `chromecast protobuf message encodes and decodes namespace and json payload`() {
        val frame = CastMessageCodec.encode(
            source = "sender-0",
            destination = "receiver-0",
            namespace = "urn:x-cast:com.google.cast.tp.heartbeat",
            payload = """{"type":"PING"}""",
        )
        val len = ByteBuffer.wrap(frame, 0, 4).order(ByteOrder.BIG_ENDIAN).int
        assertEquals(frame.size - 4, len)

        val (ns, payload) = CastMessageCodec.decode(frame.copyOfRange(4, frame.size))
        assertEquals("urn:x-cast:com.google.cast.tp.heartbeat", ns)
        assertEquals("""{"type":"PING"}""", payload)
    }

    @Test
    fun `mdns ptr query builds valid dns header for googlecast and raop`() {
        val q = MdnsCastDiscovery.buildPtrQuery(MdnsCastDiscovery.CHROMECAST_SERVICE)
        assertTrue(q.size > 12)
        assertEquals(1, ((q[4].toInt() and 0xff) shl 8) or (q[5].toInt() and 0xff))
    }

    @Test
    fun `airplay uncompressed alac and rtp packetizer produces expected header and payload size`() {
        val pcm = ByteArray(AirPlayAlacPacketizer.FRAMES_PER_PACKET * 4) { it.toByte() }
        val alac = AirPlayAlacPacketizer.encodeUncompressedAlac(pcm, pcm.size)
        assertEquals(3 + AirPlayAlacPacketizer.FRAMES_PER_PACKET * 4, alac.size)
        assertEquals(0x20.toByte(), alac[0])

        val rtp = AirPlayAlacPacketizer.buildRtpAudioPacket(42, 123456L, 0x11223344, alac)
        assertEquals(12 + alac.size, rtp.size)
        assertEquals(0x80.toByte(), rtp[0])
        assertEquals(96.toByte(), rtp[1])
    }
}
