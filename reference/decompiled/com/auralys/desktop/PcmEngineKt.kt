package com.auralys.desktop

import java.util.Arrays

private fun PcmBlock.dropFirst(n: Int): PcmBlock {
   return new PcmBlock(
      `$this$dropFirst`.getFrames() - n,
      ArraysKt.copyOfRange(`$this$dropFirst`.getLeft(), n, `$this$dropFirst`.getFrames()),
      ArraysKt.copyOfRange(`$this$dropFirst`.getRight(), n, `$this$dropFirst`.getFrames())
   );
}

private fun PcmBlock.takeFirst(n: Int): PcmBlock {
   val var10003: FloatArray = Arrays.copyOf(`$this$takeFirst`.getLeft(), n);
   val var10004: FloatArray = Arrays.copyOf(`$this$takeFirst`.getRight(), n);
   return new PcmBlock(n, var10003, var10004);
}

private fun cubic(a: Float, b: Float, c: Float, d: Float, t: Float): Float {
   return (((-0.5F * a + 1.5F * b - 1.5F * c + 0.5F * d) * t + (a - 2.5F * b + 2.0F * c - 0.5F * d)) * t + (-0.5F * a + 0.5F * c)) * t + b;
}

@JvmSynthetic
fun `access$dropFirst`(`$receiver`: PcmBlock, n: Int): PcmBlock {
   return dropFirst(`$receiver`, n);
}

@JvmSynthetic
fun `access$takeFirst`(`$receiver`: PcmBlock, n: Int): PcmBlock {
   return takeFirst(`$receiver`, n);
}

@JvmSynthetic
fun `access$cubic`(a: Float, b: Float, c: Float, d: Float, t: Float): Float {
   return cubic(a, b, c, d, t);
}
