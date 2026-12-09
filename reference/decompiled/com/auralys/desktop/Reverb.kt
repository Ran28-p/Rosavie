package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nDsp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dsp.kt\ncom/auralys/desktop/Reverb\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,224:1\n16144#2,2:225\n*S KotlinDebug\n*F\n+ 1 Dsp.kt\ncom/auralys/desktop/Reverb\n*L\n32#1:225,2\n*E\n"])
public class Reverb(sampleRate: Int) {
   private final val banks: Array<com.auralys.desktop.Reverb.Bank>

   init {
      var var2: Int = 0;

      val var3: Array<Reverb.Bank>;
      for (var3 = new Reverb.Bank[2]; var2 < 2; var2++) {
         var3[var2] = new Reverb.Bank(sampleRate, var2 * 23);
      }

      this.banks = var3;
   }

   public fun process(left: FloatArray, right: FloatArray, frames: Int, amount: Float) {
      val wet: Float = 3.5F * amount;
      val dry: Float = 1.0F - 0.120000005F * amount;

      for (int i = 0; i < frames; i++) {
         left[i] = Companion.softLimit(left[i] * dry + this.banks[0].process((left[i] + right[i]) * 0.5F * 0.015F) * wet);
         right[i] = Companion.softLimit(right[i] * dry + this.banks[1].process((left[i] + right[i]) * 0.5F * 0.015F) * wet);
      }
   }

   public fun clear() {
      val `$this$forEach$iv`: Any;
      for (Object element$iv : $this$forEach$iv) {
         ((Reverb.Bank)`element$iv`).clear();
      }
   }

   private class AllPass(size: Int) {
      private final val buffer: FloatArray
      private final var pos: Int

      init {
         this.buffer = new float[size];
      }

      public fun process(input: Float): Float {
         val buffered: Float = this.buffer[this.pos];
         val stored: Float = input + this.buffer[this.pos] * 0.5F;
         this.buffer[this.pos] = if (input + this.buffer[this.pos] * 0.5F < 1.0E-20F && input + this.buffer[this.pos] * 0.5F > -1.0E-20F)
            0.0F
            else
            input + this.buffer[this.pos] * 0.5F;
         this.pos++;
         if (this.pos == this.buffer.length) {
            this.pos = 0;
         }

         return buffered - input;
      }

      public fun clear() {
         ArraysKt.fill$default(this.buffer, 0.0F, 0, 0, 6, null);
         this.pos = 0;
      }
   }

   private class Bank(sampleRate: Int, spread: Int) {
      private final val scale: Float
      private final val combs: Array<com.auralys.desktop.Reverb.Comb>
      private final val all: Array<com.auralys.desktop.Reverb.AllPass>

      init {
         this.scale = sampleRate / 44100.0F;
         var var3: Int = 0;
         var var4: Int = Reverb.access$getCOMB$cp().length;

         val var5: Array<Reverb.Comb>;
         for (var5 = new Reverb.Comb[var4]; var3 < var4; var3++) {
            var5[var3] = new Reverb.Comb(RangesKt.coerceAtLeast((int)((float)(Reverb.access$getCOMB$cp()[var3] + spread) * this.scale), 1));
         }

         this.combs = var5;
         var3 = 0;
         var4 = Reverb.access$getALLPASS$cp().length;

         for (var10 = new Reverb.AllPass[var4]; var3 < var4; var3++) {
            var10[var3] = new Reverb.AllPass(RangesKt.coerceAtLeast((int)((float)(Reverb.access$getALLPASS$cp()[var3] + spread) * this.scale), 1));
         }

         this.all = var10;
      }

      public fun process(input: Float): Float {
         var sum: Float = 0.0F;
         var i: Int = 0;

         for (int var4 = this.combs.length; i < var4; i++) {
            sum += this.combs[i].process(input);
         }

         i = 0;

         for (int var6 = this.all.length; i < var6; i++) {
            sum = this.all[i].process(sum);
         }

         return sum;
      }

      public fun clear() {
         for (Reverb.Comb c : this.combs) {
            a.clear();
         }

         for (Reverb.AllPass a : this.all) {
            var8.clear();
         }
      }
   }

   private class Comb(size: Int) {
      private final val buffer: FloatArray
      private final var pos: Int
      private final var filtered: Float

      init {
         this.buffer = new float[size];
      }

      public fun process(input: Float): Float {
         val out: Float = this.buffer[this.pos];
         this.filtered = this.buffer[this.pos] * 0.75F + this.filtered * 0.25F;
         if (this.filtered < 1.0E-20F && this.filtered > -1.0E-20F) {
            this.filtered = 0.0F;
         }

         this.buffer[this.pos] = input + this.filtered * 0.86F;
         this.pos++;
         if (this.pos == this.buffer.length) {
            this.pos = 0;
         }

         return out;
      }

      public fun clear() {
         ArraysKt.fill$default(this.buffer, 0.0F, 0, 0, 6, null);
         this.filtered = 0.0F;
         this.pos = 0;
      }
   }

   public companion object {
      private final val COMB: IntArray
      private final val ALLPASS: IntArray
      private const val SPREAD: Int
      private const val FEEDBACK: Float
      private const val DAMP: Float
      private const val ALLPASS_FEEDBACK: Float
      private const val INPUT_GAIN: Float
      private const val DENORMAL: Float
      private const val DRY: Float
      private const val WET: Float
      private const val KNEE: Float
      private const val CEILING: Float

      public fun softLimit(x: Float): Float {
         val size: Float = Math.abs(x);
         if (size <= 0.8F) {
            return x;
         } else {
            val bent: Float = 0.8F + 0.18F * (float)Math.tanh((double)((size - 0.8F) / 0.18F));
            return if (x < 0.0F) -bent else bent;
         }
      }
   }
}
