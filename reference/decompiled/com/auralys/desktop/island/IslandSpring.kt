package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object IslandSpring {
   public const val DAMPING: Float = 0.8F
   public const val STIFFNESS: Float = 95.0F

   public fun simulate(damping: Float = 0.8F, stiffness: Float = 95.0F): com.auralys.desktop.island.IslandSpring.Result {
      val dt: Double = 5.0E-4;
      var x: Double = 0.0;
      var v: Double = 0.0;
      var peak: Double = 0.0;
      var settled: Double = 0.0;
      var t: Double = 0.0;
      val c: Double = 2.0 * damping * Math.sqrt((double)stiffness);

      while (t < 3.0) {
         v += (-stiffness * (x - 1.0) - c * v) * dt;
         x += v * dt;
         t += dt;
         if (x > peak) {
            peak = x;
         }

         if (Math.abs(x - 1.0) > 0.02) {
            settled = t;
         }
      }

      return new IslandSpring.Result(RangesKt.coerceAtLeast(peak - 1.0, 0.0) * 100.0, settled * 1000.0);
   }

   public fun step(tMs: Double, damping: Float = 0.8F, stiffness: Float = 95.0F): Double {
      if (tMs <= 0.0) {
         return 0.0;
      } else {
         val t: Double = tMs / 1000.0;
         val w: Double = Math.sqrt((double)stiffness);
         val wd: Double = w * Math.sqrt((double)1 - (double)damping * (double)damping);
         return 1.0 - Math.exp(-((double)damping) * w * t) * (Math.cos(wd * t) + damping * w / wd * Math.sin(wd * t));
      }
   }

   public fun analyticOvershootPercent(damping: Float): Double {
      return Math.exp(-Math.PI * (double)damping / Math.sqrt(1.0 - (double)(damping * damping))) * 100.0;
   }

   @StabilityInferred(parameters = 1)
   public class Result(overshootPercent: Double, settleMs: Double) {
      public final val overshootPercent: Double
      public final val settleMs: Double

      init {
         this.overshootPercent = overshootPercent;
         this.settleMs = settleMs;
      }
   }
}
