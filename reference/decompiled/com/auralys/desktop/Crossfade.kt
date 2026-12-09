package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
internal object Crossfade {
   public const val MIN_FRAMES_DIVISOR: Int = 20

   public fun mixInto(aL: FloatArray, aR: FloatArray, bL: FloatArray, bR: FloatArray, n: Int, pos0: Int, total: Int) {
      if (pos0 >= total) {
         System.arraycopy(bL, 0, aL, 0, n);
         System.arraycopy(bR, 0, aR, 0, n);
      } else {
         val step: Double = (Math.PI / 2) / total;
         val cs: Double = Math.cos((Math.PI / 2) / (double)total);
         val sn: Double = Math.sin((Math.PI / 2) / (double)total);
         var c: Double = Math.cos((double)pos0 * step);
         var s: Double = Math.sin((double)pos0 * step);

         for (int i = 0; i < n; i++) {
            if (pos0 + i >= total) {
               aL[i] = bL[i];
               aR[i] = bR[i];
            } else {
               aL[i] = aL[i] * (float)c + bL[i] * (float)s;
               aR[i] = aR[i] * (float)c + bR[i] * (float)s;
               val c2: Double = c * cs - s * sn;
               s = s * cs + c * sn;
               c = c2;
            }
         }
      }
   }

   public fun weights(pos: Int, total: Int): Pair<Double, Double> {
      return TuplesKt.to(Math.cos((double)pos / (double)total * Math.PI / (double)2), Math.sin((double)pos / (double)total * Math.PI / (double)2));
   }

   public fun length(want: Long, remaining: Long, lenA: Long, lenB: Long, speed: Double, rate: Int): Int {
      val t: Long = ComparisonsKt.minOf(want, new long[]{remaining, (long)((double)lenA / speed / (double)2), (long)((double)lenB / speed / (double)2)});
      return if (t < rate / 20) 0 else (int)t;
   }
}
