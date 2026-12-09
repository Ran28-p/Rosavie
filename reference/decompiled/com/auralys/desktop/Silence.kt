package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
internal object Silence {
   public const val THRESHOLD: Float = 0.0031623F
   public const val MAX_TRIM_MS: Int = 2500
   public const val LEAD_MARGIN_MS: Int = 10
   public const val TAIL_MARGIN_MS: Int = 40

   public fun firstLoud(b: PcmBlock, from: Int = 0): Int {
      val l: FloatArray = b.getLeft();
      val r: FloatArray = b.getRight();
      var i: Int = from;

      for (int var6 = b.getFrames(); i < var6; i++) {
         if (Math.abs(l[i]) >= 0.0031623F || Math.abs(r[i]) >= 0.0031623F) {
            return i;
         }
      }

      return -1;
   }

   public fun lastLoud(b: PcmBlock): Int {
      val l: FloatArray = b.getLeft();
      val r: FloatArray = b.getRight();

      for (int i = b.getFrames() - 1; -1 < i; i--) {
         if (Math.abs(l[i]) >= 0.0031623F || Math.abs(r[i]) >= 0.0031623F) {
            return i;
         }
      }

      return -1;
   }
}
