package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nLoudness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Loudness.kt\ncom/auralys/desktop/LoudnessEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,351:1\n1#2:352\n*E\n"])
public class LoudnessEngine(sampleRate: Int, lookaheadMs: Double = 5.0, releaseMs: Double = 120.0, glideMs: Double = 40.0) {
   public final val sampleRate: Int
   public final val lookaheadFrames: Int
   private final val window: Int
   private final val glideCoef: Double
   private final val releaseCoef: Float
   private final val delayL: FloatArray
   private final val delayR: FloatArray
   private final var delayPos: Int
   private final val dequeValue: FloatArray
   private final val dequeIndex: LongArray
   private final var dequeHead: Int
   private final var dequeSize: Int
   private final val history: FloatArray
   private final var historyPos: Int
   private final var historySum: Double
   private final var held: Float
   private final var unityRun: Int
   private final var frameIndex: Long
   private final var gain: Double
   private final var snapGain: Boolean
   private final val silenceL: FloatArray
   private final val silenceR: FloatArray

   public final val currentGain: Float
      public final get() {
         return (float)this.gain;
      }


   public final var fastPath: Boolean
      internal set

   init {
      this.sampleRate = sampleRate;
      if (this.sampleRate <= 0) {
         throw new IllegalArgumentException("sampleRate must be positive".toString());
      } else {
         this.lookaheadFrames = Math.max(1, MathKt.roundToInt((double)this.sampleRate * lookaheadMs / 1000.0));
         this.window = this.lookaheadFrames + 1;
         this.glideCoef = 1.0 - Math.exp(-1.0 / (glideMs / 1000.0 * (double)this.sampleRate));
         this.releaseCoef = LoudnessEngine.Companion.access$coefficient(Companion, releaseMs, this.sampleRate);
         this.delayL = new float[this.lookaheadFrames];
         this.delayR = new float[this.lookaheadFrames];
         this.dequeValue = new float[this.window + 1];
         this.dequeIndex = new long[this.window + 1];
         var var8: Int = 0;
         val var9: Int = this.window;

         val var10: FloatArray;
         for (var10 = new float[this.window]; var8 < var9; var8++) {
            var10[var8] = 1.0F;
         }

         this.history = var10;
         this.historySum = this.window;
         this.held = 1.0F;
         this.gain = 1.0;
         this.snapGain = true;
         this.silenceL = new float[this.lookaheadFrames];
         this.silenceR = new float[this.lookaheadFrames];
         this.fastPath = true;
      }
   }

   public fun reset() {
      ArraysKt.fill$default(this.delayL, 0.0F, 0, 0, 6, null);
      ArraysKt.fill$default(this.delayR, 0.0F, 0, 0, 6, null);
      this.delayPos = 0;
      this.dequeHead = 0;
      this.dequeSize = 0;
      ArraysKt.fill$default(this.history, 1.0F, 0, 0, 6, null);
      this.historyPos = 0;
      this.historySum = this.window;
      this.held = 1.0F;
      this.unityRun = 0;
      this.frameIndex = 0L;
      this.snapGain = true;
   }

   public fun process(left: FloatArray, right: FloatArray, frames: Int, targetGain: Float, limit: Boolean) {
      if (frames < 0 || frames > left.length || frames > right.length) {
         throw new IllegalArgumentException("buffer too small".toString());
      } else {
         val target: Double = targetGain;
         if (this.snapGain) {
            this.gain = target;
            this.snapGain = false;
         }

         if (this.fastPath && this.quietBlock(left, right, frames, target)) {
            var var24: Int = this.delayPos;

            for (int f = 0; f < frames; f++) {
               val var25: Float = left[f];
               val var26: Float = right[f];
               left[f] = this.delayL[var24];
               right[f] = this.delayR[var24];
               this.delayL[var24] = var25;
               this.delayR[var24] = var26;
               if (++var24 == this.lookaheadFrames) {
                  var24 = 0;
               }
            }

            this.delayPos = var24;
            this.frameIndex += frames;
            this.historyPos = (int)(((long)this.historyPos + frames) % this.window);
            this.dequeValue[this.dequeHead] = 1.0F;
            this.dequeIndex[this.dequeHead] = this.frameIndex - 1L;
            this.dequeSize = 1;
            this.unityRun = (int)Math.min((long)this.unityRun + (long)frames, 1073741823L);
         } else {
            var g: Double = this.gain;

            for (int fx = 0; fx < frames; fx++) {
               g += (target - g) * this.glideCoef;
               if (Math.abs(target - g) < 1.0E-7) {
                  g = target;
               }

               val gf: Float = (float)g;
               val limiting: Boolean = limit || Math.abs(g - 1.0) > 0.001;
               var xl: Float = left[fx] * gf;
               var xr: Float = right[fx] * gf;
               if (xl - xl != 0.0F) {
                  xl = 0.0F;
               }

               if (xr - xr != 0.0F) {
                  xr = 0.0F;
               }

               left[fx] = this.delayL[this.delayPos];
               right[fx] = this.delayR[this.delayPos];
               this.delayL[this.delayPos] = xl;
               this.delayR[this.delayPos] = xr;
               val al: Int = this.delayPos++;
               if (this.delayPos == this.lookaheadFrames) {
                  this.delayPos = 0;
               }

               val var27: Float = Math.abs(xl);
               val ar: Float = Math.abs(xr);
               val windowMin: Float = this.pushMinimum(
                  if (limiting && (if (var27 > ar) var27 else ar) > 0.89125F)
                     Companion.softCeiling(if (var27 > ar) var27 else ar) / (if (var27 > ar) var27 else ar)
                     else
                     1.0F
               );
               val var10001: Float;
               if (windowMin < this.held) {
                  var10001 = windowMin;
               } else {
                  val applied: Float = this.held + (windowMin - this.held) * this.releaseCoef;
                  var10001 = if (windowMin >= 1.0F && 1.0F - (this.held + (windowMin - this.held) * this.releaseCoef) < 1.0E-6F)
                     1.0F
                     else
                     this.held + (windowMin - this.held) * this.releaseCoef;
               }

               this.held = var10001;
               this.historySum = this.historySum + ((double)this.held - this.history[this.historyPos]);
               this.history[this.historyPos] = this.held;
               var var28: Int = this.historyPos++;
               if (this.historyPos == this.window) {
                  this.historyPos = 0;
               }

               if (this.held == 1.0F) {
                  this.unityRun++;
                  if (this.unityRun >= this.window) {
                     this.historySum = this.window;
                  }
               } else {
                  this.unityRun = 0;
               }

               var28 = this.frameIndex++;
               val var30: Float = (float)(this.historySum / this.window);
               if ((float)(this.historySum / this.window) != 1.0F) {
                  left[fx] *= var30;
                  right[fx] *= var30;
               }
            }

            this.gain = g;
         }
      }
   }

   private fun quietBlock(left: FloatArray, right: FloatArray, frames: Int, target: Double): Boolean {
      if (this.gain == 1.0
         && target == 1.0
         && this.held == 1.0F
         && this.unityRun >= this.window
         && this.dequeSize == 1
         && this.dequeValue[this.dequeHead] == 1.0F) {
         for (int f = 0; f < frames; f++) {
            if (!(Math.abs(left[f]) <= 0.89125F) || !(Math.abs(right[f]) <= 0.89125F)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public fun drain(outLeft: FloatArray, outRight: FloatArray, targetGain: Float, limit: Boolean): Int {
      System.arraycopy(this.silenceL, 0, outLeft, 0, this.lookaheadFrames);
      System.arraycopy(this.silenceR, 0, outRight, 0, this.lookaheadFrames);
      this.process(outLeft, outRight, this.lookaheadFrames, targetGain, limit);
      return this.lookaheadFrames;
   }

   private fun pushMinimum(value: Float): Float {
      val cap: Int = this.dequeValue.length;

      while (this.dequeSize > 0) {
         if (!(
            this.dequeValue[if (this.dequeHead + this.dequeSize - 1 >= cap) this.dequeHead + this.dequeSize - 1 - cap else this.dequeHead + this.dequeSize - 1]
               >= value
         )) {
            break;
         }

         this.dequeSize += -1;
      }

      val var7: Int = if (this.dequeHead + this.dequeSize >= cap) this.dequeHead + this.dequeSize - cap else this.dequeHead + this.dequeSize;
      this.dequeValue[if (this.dequeHead + this.dequeSize >= cap) this.dequeHead + this.dequeSize - cap else this.dequeHead + this.dequeSize] = value;
      this.dequeIndex[var7] = this.frameIndex;
      var var8: Int = this.dequeSize++;

      while (this.dequeIndex[this.dequeHead] <= this.frameIndex - this.window) {
         var8 = this.dequeHead++;
         if (this.dequeHead == cap) {
            this.dequeHead = 0;
         }

         this.dequeSize += -1;
      }

      return this.dequeValue[this.dequeHead];
   }

   public companion object {
      public const val CEILING: Float
      public const val KNEE_START: Float
      public const val LOOKAHEAD_MS: Double
      public const val RELEASE_MS: Double
      public const val GLIDE_MS: Double
      private const val SETTLE: Float
      private const val GAIN_SETTLE: Double
      private const val UNITY_BAND: Double

      public fun softCeiling(peak: Float): Float {
         return if (peak <= 0.89125F) peak else 0.89125F + 0.052810013F * (float)Math.tanh((double)((peak - 0.89125F) / 0.052810013F));
      }

      private fun coefficient(ms: Double, rate: Int): Float {
         return (float)(1.0 - Math.exp(-1.0 / (ms / 1000.0 * (double)rate)));
      }
   }
}
