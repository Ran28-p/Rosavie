package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals

class IslandSettingsTest {
    @Test
    fun migratesLegacyWidthsAndClampsOthers() {
        assertEquals(760, parseIslandWidth(null))
        assertEquals(760, parseIslandWidth("420"))
        assertEquals(880, parseIslandWidth("520"))
        assertEquals(620, parseIslandWidth("100"))
        assertEquals(920, parseIslandWidth("5000"))
        assertEquals(700, parseIslandWidth("700"))
        assertEquals(760, parseIslandWidth("abc"))
    }

    @Test
    fun acceptsOnlyKnownPositions() {
        assertEquals("LEFT", parseIslandPosition("LEFT"))
        assertEquals("CENTER", parseIslandPosition("TOP"))
        assertEquals("CENTER", parseIslandPosition(null))
    }
}
