package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class TrackGain(sampleRate: Int, glideMs: Double = 40.0) {
   private final val coef: Double

   public final var gain: Double
      private set

   init {
      this.coef = 1.0 - Math.exp(-1.0 / (glideMs / 1000.0 * (double)sampleRate));
      this.gain = 1.0;
   }

   public fun snap(g: Double) {
      this.gain = g;
   }

   public fun apply(left: FloatArray, right: FloatArray, from: Int, frames: Int, target: Double) {
      var g: Double = this.gain;
      if (this.gain != 1.0 || target != 1.0) {
         val end: Int = from + frames;
         if (this.gain != target) {
            for (int i = from; i < end; i++) {
               g += (target - g) * this.coef;
               if (Math.abs(target - g) < 1.0E-7) {
                  g = target;
               }

               left[var13] *= (float)g;
               right[var13] *= (float)g;
            }

            this.gain = g;
         } else {
            val i: Float = (float)this.gain;

            for (int ix = from; ix < end; ix++) {
               left[ix] *= i;
               right[ix] *= i;
            }
         }
      }
   }

   private companion object {
      public const val GAIN_SETTLE: Double
   }
}
