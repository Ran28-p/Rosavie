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
    fun `mdns ptr query builds valid dns header for chromecast`() {
        val q = MdnsCastDiscovery.buildPtrQuery(MdnsCastDiscovery.CHROMECAST_SERVICE)
        assertTrue(q.size > 12)
        assertEquals(1, ((q[4].toInt() and 0xff) shl 8) or (q[5].toInt() and 0xff))
    }
}
