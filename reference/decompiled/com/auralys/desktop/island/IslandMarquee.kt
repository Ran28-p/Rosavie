package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object IslandMarquee {
   public const val PAUSE_MS: Long = 1500L
   private const val SPEED_DP_PER_S: Float = 30.0F

   public fun travelMs(overflowDp: Float): Long {
      return RangesKt.coerceIn((long)(overflowDp / 30.0F * 1000.0F), 1200L, 9000L);
   }

   private fun smooth(x: Float): Float {
      val c: Float = RangesKt.coerceIn(x, 0.0F, 1.0F);
      return c * c * (3 - 2 * c);
   }

   public fun phase(tMs: Long, travelMs: Long): Float {
      var t: Long = (tMs % (3000L + 2 * travelMs) + 3000L + 2 * travelMs) % (3000L + 2 * travelMs);
      if ((tMs % (3000L + 2 * travelMs) + 3000L + 2 * travelMs) % (3000L + 2 * travelMs) < 1500L) {
         return 0.0F;
      } else {
         t = t - 1500L;
         label13:
         if (t - 1500L < travelMs) {
            return this.smooth((float)t / (float)travelMs);
         } else {
            return if (t - travelMs < 1500L) 1.0F else 1.0F - this.smooth((float)(t - travelMs - 1500L) / (float)travelMs);
         }
      }
   }

   public fun restLeftMs(tMs: Long, travelMs: Long): Long {
      val t: Long = (tMs % (3000L + 2 * travelMs) + 3000L + 2 * travelMs) % (3000L + 2 * travelMs);
      if ((tMs % (3000L + 2 * travelMs) + 3000L + 2 * travelMs) % (3000L + 2 * travelMs) < 1500L) {
         return 1500L - t;
      } else {
         val t2: Long = t - 1500L - travelMs;
         return if (0L <= t - 1500L - travelMs && t - 1500L - travelMs < 1500L) 1500L - (t - 1500L - travelMs) else 0L;
      }
   }
}
