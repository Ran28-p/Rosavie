package com.blueskyran.rosavie

internal fun parseIslandWidth(raw: String?): Int = when (val width = raw?.toIntOrNull()) {
    420 -> 760 // migrate the previous compact width
    520 -> 880 // migrate the previous wide width
    null -> 760
    else -> width.coerceIn(620, 920)
}

internal fun parseIslandPosition(raw: String?): String =
    raw?.takeIf { it in setOf("CENTER", "LEFT", "RIGHT") } ?: "CENTER"
