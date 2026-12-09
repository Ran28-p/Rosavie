package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPcmEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PcmEngine.kt\ncom/auralys/desktop/Chain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,897:1\n1#2:898\n*E\n"])
internal class Chain(rate: Int, eq: List<Float>) {
   private final val rate: Int
   public final val equalizer: Equalizer
   private final val reverb: Reverb
   private final val lowCoeff: Float
   private final var lowL: Float
   private final var lowR: Float
   private final var phase: Double

   init {
      this.rate = rate;
      val var3: Equalizer = new Equalizer(this.rate);
      var3.set(eq);
      this.equalizer = var3;
      this.reverb = new Reverb(this.rate);
      this.lowCoeff = (float)(1 - Math.exp(-26389.37829015426 / (double)this.rate));
   }

   public fun clearForSeek() {
      this.reverb.clear();
   }

   public fun reset() {
      this.equalizer.clear();
      this.reverb.clear();
      this.lowL = 0.0F;
      this.lowR = 0.0F;
   }

   public fun copyPhaseFrom(o: Chain) {
      this.phase = o.phase;
   }

   public fun process(outL: FloatArray, outR: FloatArray, produced: Int, f: Fx) {
      this.equalizer.process(outL, outR, produced);
      if (f.getLofi()) {
         for (int i = 0; i < produced; i++) {
            this.lowL = this.lowL + this.lowCoeff * (outL[step] - this.lowL);
            outL[step] = this.lowL * 1.1F;
            this.lowR = this.lowR + this.lowCoeff * (outR[step] - this.lowR);
            outR[step] = this.lowR * 1.1F;
         }
      }

      if (f.getReverb() > 0.001F) {
         this.reverb.process(outL, outR, produced, f.getReverb());
      }

      if (f.getSpatial()) {
         val var11: Double = (Math.PI * 2) / (8.0 * this.rate);
         var gl: Float = 1.0F;
         var gr: Float = 1.0F;

         for (int i = 0; i < produced; i++) {
            if ((i and 31) == 0) {
               val pair: Pair = DspKt.equalPower((float)(0.5 + 0.5 * Math.sin(this.phase)));
               gl = (pair.getFirst() as java.lang.Number).floatValue();
               gr = (pair.getSecond() as java.lang.Number).floatValue();
            }

            outL[i] *= gl;
            outR[i] *= gr;
            this.phase += var11;
         }
      }
   }
}
