package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.enums.EnumEntries
import kotlin.math.MathKt

@StabilityInferred(parameters = 1)
public object IslandMetrics {
   public final var topOffsetDp: Float
      internal set

   public final var flareFactor: Float = 1.0F
      internal set

   public const val SHADOW_DP: Float = 20.0F
   public const val FLARE_BIG_DP: Float = 28.0F
   public const val FLARE_MENU_DP: Float = 20.0F
   public const val FLARE_SMALL_DP: Float = 16.0F
   public const val GAP_DP: Float = 8.0F
   public const val LINE_MIN_DP: Float = 124.0F
   public const val LINE_MAX_DP: Float = 440.0F
   public const val HOT_W_DP: Float = 160.0F
   public const val HOT_H_PX: Int = 3
   public const val HIT_TOLERANCE_PX: Int = 6

   public fun boxClass(s: IslandSurface): com.auralys.desktop.island.IslandMetrics.BoxClass {
      var var10000: IslandMetrics.BoxClass;
      switch (IslandMetrics.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            var10000 = IslandMetrics.BoxClass.NONE;
            break;
         case 2:
            var10000 = IslandMetrics.BoxClass.HOT;
            break;
         case 3:
         case 4:
         case 5:
         case 6:
            var10000 = IslandMetrics.BoxClass.SMALL;
            break;
         case 7:
         case 8:
         case 9:
            var10000 = IslandMetrics.BoxClass.BIG;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun shapeDp(s: IslandSurface, lineDp: Float): Pair<Float, Float> {
      var var10000: Pair;
      switch (IslandMetrics.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            var10000 = TuplesKt.to(0.0F, 0.0F);
            break;
         case 2:
            var10000 = TuplesKt.to(160.0F, 0.0F);
            break;
         case 3:
            var10000 = TuplesKt.to(132.0F, 34.0F);
            break;
         case 4:
            var10000 = TuplesKt.to(RangesKt.coerceIn(lineDp, 124.0F, 440.0F), 36.0F);
            break;
         case 5:
            var10000 = TuplesKt.to(308.0F, 60.0F);
            break;
         case 6:
            var10000 = TuplesKt.to(236.0F, 44.0F);
            break;
         case 7:
            var10000 = TuplesKt.to(432.0F, 176.0F);
            break;
         case 8:
            var10000 = TuplesKt.to(576.0F, 176.0F);
            break;
         case 9:
            var10000 = TuplesKt.to(316.0F, 112.0F);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   private fun classMax(c: com.auralys.desktop.island.IslandMetrics.BoxClass): Triple<Float, Float, Float> {
      var var10000: Triple;
      switch (IslandMetrics.WhenMappings.$EnumSwitchMapping$1[c.ordinal()]) {
         case 1:
            var10000 = new Triple(440.0F, 60.0F, 16.0F);
            break;
         case 2:
            var10000 = new Triple(576.0F, 176.0F, 28.0F);
            break;
         default:
            var10000 = new Triple(0.0F, 0.0F, 0.0F);
      }

      return var10000;
   }

   public fun flareDp(s: IslandSurface, floating: Boolean): Float {
      var var10000: Float;
      if (floating) {
         var10000 = 0.0F;
      } else {
         switch (IslandMetrics.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
            case 2:
               var10000 = 0.0F;
               break;
            case 3:
            case 4:
            case 5:
            case 6:
            default:
               var10000 = 16.0F * flareFactor;
               break;
            case 7:
            case 8:
               var10000 = 28.0F * flareFactor;
               break;
            case 9:
               var10000 = 20.0F * flareFactor;
         }
      }

      return var10000;
   }

   public fun bottomRadiusDp(s: IslandSurface, heightDp: Float): Float {
      var var10000: Float;
      switch (IslandMetrics.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
         case 2:
            var10000 = 0.0F;
            break;
         case 3:
         case 4:
         case 5:
         case 6:
         default:
            var10000 = heightDp / 2.0F;
            break;
         case 7:
         case 8:
            var10000 = 32.0F;
            break;
         case 9:
            var10000 = 26.0F;
      }

      return var10000;
   }

   public fun topRadiusDp(s: IslandSurface, heightDp: Float, floating: Boolean): Float {
      return if (floating) this.bottomRadiusDp(s, heightDp) else 0.0F;
   }

   public fun evenRound(v: Float): Int {
      return 2 * MathKt.roundToInt(v / 2.0F);
   }

   public fun restWidthPx(s: IslandSurface, lineDp: Float, scale: Float): Int {
      return if (s === IslandSurface.NONE)
         0
         else
         (
            if (s === IslandSurface.HOTZONE)
               this.evenRound(160.0F * scale)
               else
               this.evenRound((this.shapeDp(s, lineDp).getFirst() as java.lang.Number).floatValue() * scale)
         );
   }

   public fun restHeightPx(s: IslandSurface, scale: Float): Int {
      return if (s === IslandSurface.NONE)
         0
         else
         (if (s === IslandSurface.HOTZONE) 3 else MathKt.roundToInt((this.shapeDp(s, 124.0F).getSecond() as java.lang.Number).floatValue() * scale));
   }

   public fun restFlarePx(s: IslandSurface, floating: Boolean, scale: Float): Int {
      return MathKt.roundToInt(this.flareDp(s, floating) * scale);
   }

   public fun restGapPx(floating: Boolean, scale: Float): Int {
      return if (floating) MathKt.roundToInt((8.0F + topOffsetDp) * scale) else 0;
   }

   public fun boxPx(c: com.auralys.desktop.island.IslandMetrics.BoxClass, scale: Float, floating: Boolean): Pair<Int, Int> {
      if (c === IslandMetrics.BoxClass.NONE) {
         return TuplesKt.to(0, 0);
      } else if (c === IslandMetrics.BoxClass.HOT) {
         return TuplesKt.to(this.evenUp(160.0F * scale), 3);
      } else {
         val var4: Triple = this.classMax(c);
         val w: Float = (var4.component1() as java.lang.Number).floatValue();
         val h: Float = (var4.component2() as java.lang.Number).floatValue();
         val f: Float = (var4.component3() as java.lang.Number).floatValue();
         val gap: Float = if (floating) 8.0F + topOffsetDp else 0.0F;
         return TuplesKt.to(this.evenUp((w + (float)2 * f + 40.0F) * scale), (int)Math.ceil((double)((h + 20.0F + gap) * scale) - 0.001));
      }
   }

   private fun evenUp(v: Float): Int {
      val c: Int = (int)Math.ceil((double)(v - 0.001F));
      return if (c % 2 == 0) c else c + 1;
   }

   public enum class BoxClass {
      NONE,
      HOT,
      SMALL,
      BIG
      @JvmStatic
      fun getEntries(): EnumEntries<IslandMetrics.BoxClass> {
         return $ENTRIES;
      }
   }
}
