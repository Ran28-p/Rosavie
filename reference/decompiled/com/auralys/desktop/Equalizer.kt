package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class Equalizer(sampleRate: Int) {
   private final val sampleRate: Int
   private final val centers: FloatArray
   private final val states: Array<com.auralys.desktop.Equalizer.State>
   private final var setting: com.auralys.desktop.Equalizer.Setting
   private final var lastGains: List<Float>?

   init {
      this.sampleRate = sampleRate;
      this.centers = new float[]{32.0F, 64.0F, 125.0F, 250.0F, 500.0F, 1000.0F, 2000.0F, 4000.0F, 8000.0F, 16000.0F};
      var var7: Int = 0;
      val var3: Int = this.centers.length;

      val var4: Array<Equalizer.State>;
      for (var4 = new Equalizer.State[this.centers.length]; var7 < var3; var7++) {
         var4[var7] = new Equalizer.State();
      }

      this.states = var4;
      this.setting = new Equalizer.Setting(new Equalizer.Coef[this.centers.length], 1.0F);
   }

   public fun set(gainsDb: List<Float>) {
      if (!(gainsDb == this.lastGains)) {
         this.lastGains = CollectionsKt.toList(gainsDb);
         var boost: Int = 0;
         val var4: Int = this.centers.length;

         val var5: Array<Equalizer.Coef>;
         for (var5 = new Equalizer.Coef[this.centers.length]; boost < var4; boost++) {
            val var10000: java.lang.Float = CollectionsKt.getOrNull(gainsDb, boost) as java.lang.Float;
            val g: Float = var10000 ?: 0.0F;
            val var7: Equalizer.Coef;
            if (g != 0.0F && !(this.centers[boost] >= this.sampleRate / 2.2F)) {
               val a: Double = Math.pow(10.0, (double)g / 40.0);
               val w0: Double = (Math.PI * 2) * this.centers[boost] / this.sampleRate;
               val alpha: Double = Math.sin((Math.PI * 2) * (double)this.centers[boost] / (double)this.sampleRate) / 2.3;
               val cosW: Double = Math.cos(w0);
               var7 = new Equalizer.Coef(
                  (float)((1 + alpha * a) / (1 + alpha / a)),
                  (float)(-2 * cosW / (1 + alpha / a)),
                  (float)((1 - alpha * a) / (1 + alpha / a)),
                  (float)(-2 * cosW / (1 + alpha / a)),
                  (float)((1 - alpha / a) / (1 + alpha / a))
               );
            } else {
               var7 = null;
            }

            var5[boost] = var7;
         }

         val var22: java.lang.Float = CollectionsKt.maxOrNull(CollectionsKt.take(gainsDb, this.centers.length));
         this.setting = new Equalizer.Setting(
            var5, (float)Math.pow(10.0, (double)(-(if (var22 != null) RangesKt.coerceAtLeast(var22, 0.0F) else 0.0F)) * 0.5 / 20.0)
         );
      }
   }

   public fun clear() {
      for (Equalizer.State s : this.states) {
         s.clear();
      }
   }

   public fun process(left: FloatArray, right: FloatArray, frames: Int) {
      val now: Equalizer.Setting = this.setting;
      var pre: Int = 0;

      for (int i = this.setting.getCoefs().length; k < i; k++) {
         val c: Equalizer.Coef = now.getCoefs()[pre];
         val s: Equalizer.State = this.states[pre];
         if (c == null) {
            s.clear();
         } else {
            for (int ix = 0; ix < frames; ix++) {
               val xl: Float = left[ix];
               val yl: Float = c.getB0() * left[ix] + c.getB1() * s.getX1L() + c.getB2() * s.getX2L() - c.getA1() * s.getY1L() - c.getA2() * s.getY2L();
               s.setX2L(s.getX1L());
               s.setX1L(xl);
               s.setY2L(s.getY1L());
               s.setY1L(yl);
               left[ix] = yl;
               val xr: Float = right[ix];
               val yr: Float = c.getB0() * right[ix] + c.getB1() * s.getX1R() + c.getB2() * s.getX2R() - c.getA1() * s.getY1R() - c.getA2() * s.getY2R();
               s.setX2R(s.getX1R());
               s.setX1R(xr);
               s.setY2R(s.getY1R());
               s.setY1R(yr);
               right[ix] = yr;
            }
         }
      }

      val var14: Float = now.getPreamp();
      if (var14 != 1.0F) {
         for (int ix = 0; ix < frames; ix++) {
            left[ix] *= var14;
            right[ix] *= var14;
         }
      }
   }

   private class Coef(b0: Float, b1: Float, b2: Float, a1: Float, a2: Float) {
      public final val b0: Float
      public final val b1: Float
      public final val b2: Float
      public final val a1: Float
      public final val a2: Float

      init {
         this.b0 = b0;
         this.b1 = b1;
         this.b2 = b2;
         this.a1 = a1;
         this.a2 = a2;
      }
   }

   private class Setting(vararg coefs: Any, preamp: Float) {
      public final val coefs: Array<com.auralys.desktop.Equalizer.Coef?>
      public final val preamp: Float

      init {
         this.coefs = coefs;
         this.preamp = preamp;
      }
   }

   private class State {
      public final var x1L: Float
         internal set

      public final var x2L: Float
         internal set

      public final var y1L: Float
         internal set

      public final var y2L: Float
         internal set

      public final var x1R: Float
         internal set

      public final var x2R: Float
         internal set

      public final var y1R: Float
         internal set

      public final var y2R: Float
         internal set

      public fun clear() {
         this.x1L = 0.0F;
         this.x2L = 0.0F;
         this.y1L = 0.0F;
         this.y2L = 0.0F;
         this.x1R = 0.0F;
         this.x2R = 0.0F;
         this.y1R = 0.0F;
         this.y2R = 0.0F;
      }
   }
}
