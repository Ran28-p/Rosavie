package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class Matte(w: Int, h: Int, alpha: ByteArray, model: String, millis: Long) {
   public final val w: Int
   public final val h: Int
   public final val alpha: ByteArray
   public final val model: String
   public final val millis: Long

   public final val coverage: Float
      public final get() {
         var n: Long = 0L;

         for (byte b : this.alpha) {
            if ((b and 255) > 127) {
               n++;
            }
         }

         return (float)n / RangesKt.coerceAtLeast(this.alpha.length, 1);
      }


   init {
      this.w = w;
      this.h = h;
      this.alpha = alpha;
      this.model = model;
      this.millis = millis;
   }
}
