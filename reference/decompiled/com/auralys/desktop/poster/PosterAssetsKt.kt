package com.auralys.desktop.poster

import java.nio.ByteBuffer
import java.nio.ByteOrder

internal const val CUTOUT_MARGIN: Int = 3

internal fun intsToBgra(src: IntArray, off: Int, count: Int, dst: ByteArray) {
   ByteBuffer.wrap(dst).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer().put(src, off, count);
}
