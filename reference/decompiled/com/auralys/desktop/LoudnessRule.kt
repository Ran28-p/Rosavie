package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nLoudness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Loudness.kt\ncom/auralys/desktop/LoudnessRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,351:1\n1#2:352\n*E\n"])
public object LoudnessRule {
   public const val MAX_BOOST_DB: Double = 6.0
   public const val MAX_CUT_DB: Double = 15.0
   public const val LEGACY_REFERENCE_LUFS: Double = -7.0
   private const val MIN_PLAUSIBLE_LUFS: Double = -70.0
   private const val MAX_PLAUSIBLE_LUFS: Double = 10.0

   public fun measuredLufs(loudnessDb: Double?, perceptualLoudnessDb: Double?): Double? {
      if (perceptualLoudnessDb != null) {
         val var3: java.lang.Double = if (INSTANCE.isPlausibleLufs(perceptualLoudnessDb.doubleValue())) perceptualLoudnessDb else null;
         if (var3 != null) {
            return var3.doubleValue();
         }
      }

      if (loudnessDb != null) {
         val var10000: java.lang.Double = if (Math.abs(loudnessDb.doubleValue()) <= java.lang.Double.MAX_VALUE) loudnessDb else null;
         if (var10000 != null) {
            val var6: java.lang.Double = var10000.doubleValue() + -7.0;
            return if (INSTANCE.isPlausibleLufs(var6.doubleValue())) var6 else null;
         }
      }

      return null;
   }

   public fun gainDb(measuredLufs: Double, targetLufs: Double, maxBoostDb: Double = 6.0, maxCutDb: Double = 15.0): Double {
      return if (Math.abs(measuredLufs) <= java.lang.Double.MAX_VALUE && Math.abs(targetLufs) <= java.lang.Double.MAX_VALUE)
         RangesKt.coerceIn(targetLufs - measuredLufs, -maxCutDb, maxBoostDb)
         else
         0.0;
   }

   public fun gainMb(loudnessDb: Double?, perceptualLoudnessDb: Double?, targetLufs: Double): Int? {
      val var10000: java.lang.Double = this.measuredLufs(loudnessDb, perceptualLoudnessDb);
      return if (var10000 != null) MathKt.roundToInt(gainDb$default(INSTANCE, var10000.doubleValue(), targetLufs, 0.0, 0.0, 12, null) * 100.0) else null;
   }

   public fun linearGain(gainDb: Double): Float {
      return (float)Math.pow(10.0, gainDb / 20.0);
   }

   public fun linearFor(measuredLufs: Double?, targetLufs: Double): Double {
      return if (measuredLufs == null) 1.0 else Math.pow(10.0, gainDb$default(this, measuredLufs, targetLufs, 0.0, 0.0, 12, null) / 20.0);
   }

   private fun Double.isPlausibleLufs(): Boolean {
      return Math.abs(`$this$isPlausibleLufs`) <= java.lang.Double.MAX_VALUE && -70.0 <= `$this$isPlausibleLufs` && `$this$isPlausibleLufs` <= 10.0;
   }
}
