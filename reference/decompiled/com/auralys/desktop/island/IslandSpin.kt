package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object IslandSpin {
   public fun periodMs(speed: Int): Long {
      var var10000: Long;
      switch (speed) {
         case 0:
            var10000 = 20000L;
            break;
         case 1:
         default:
            var10000 = 14000L;
            break;
         case 2:
            var10000 = 8000L;
      }

      return var10000;
   }

   public fun advance(angle: Float, dtMs: Long, speed: Int): Float {
      return (angle + (float)RangesKt.coerceAtLeast(dtMs, 0L) * 360.0F / (float)this.periodMs(speed)) % 360.0F;
   }
}
