package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nShade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shade.kt\ncom/auralys/desktop/ShadeMath\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n1#2:364\n*E\n"])
public object ShadeMath {
   public const val CrossfadeMs: Int = 700
   public const val StopCount: Int = 14
   public const val MinStrength: Float = 0.004F
   public const val PageReach: Float = 0.5F
   private const val LightMinL: Float = 0.42F
   private const val LightMaxL: Float = 0.62F
   private const val DarkMinL: Float = 0.3F
   private const val DarkMaxL: Float = 0.5F
   private const val MaxSaturation: Float = 0.6F
   private const val LightMinLuminance: Float = 0.12F
   private const val DarkMaxLuminance: Float = 0.22F

   public fun topAlpha(level: ShadeLevel, dark: Boolean): Float {
      var var10000: Float;
      switch (ShadeMath.WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
         case 1:
            var10000 = 0.0F;
            break;
         case 2:
            var10000 = if (dark) 0.22F else 0.16F;
            break;
         case 3:
            var10000 = if (dark) 0.4F else 0.24F;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun reach(level: ShadeLevel): Float {
      var var10000: Float;
      switch (ShadeMath.WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
         case 1:
            var10000 = 0.0F;
            break;
         case 2:
            var10000 = 0.48F;
            break;
         case 3:
            var10000 = 0.58F;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun sidebarTone(side: Color, bg: Color, dark: Boolean): Color {
      return this.over-bKOvKu4(Color.copy-wmQWz5c$default(side, if (dark) 0.78F else 1.0F, 0.0F, 0.0F, 0.0F, 14, null), bg);
   }

   public fun pageAlpha(dark: Boolean): Float {
      return if (dark) 0.28F else 0.16F;
   }

   public fun tint(raw: Color, dark: Boolean): Color {
      val hsl: ShadeMath.Hsl = this.toHsl-8_81llA(raw);
      val lo: Float = if (dark) 0.3F else 0.42F;
      val hi: Float = if (dark) 0.5F else 0.62F;
      val s: Float = Math.min(hsl.getS(), 0.6F);
      var l: Float = RangesKt.coerceIn(hsl.getL(), lo, hi);
      var out: Long = this.hslToColor-XeAY9LY(hsl.getH(), s, l);
      val guard: Int = 0;
      if (dark) {
         while (this.relativeLuminance-8_81llA(out) > 0.22F && l > 0.04F && guard++ < 60) {
            l -= 0.01F;
            out = this.hslToColor-XeAY9LY(hsl.getH(), s, l);
         }
      } else {
         while (this.relativeLuminance-8_81llA(out) < 0.12F && l < 0.85F && guard++ < 60) {
            l += 0.01F;
            out = this.hslToColor-XeAY9LY(hsl.getH(), s, l);
         }
      }

      return out;
   }

   public fun weight(raw: Color): Float {
      return 0.4F
         + 0.6F
            * this.smoothstep(
               0.06F,
               0.35F,
               Math.max(Color.getRed-impl(raw), Math.max(Color.getGreen-impl(raw), Color.getBlue-impl(raw)))
                  - Math.min(Color.getRed-impl(raw), Math.min(Color.getGreen-impl(raw), Color.getBlue-impl(raw)))
            );
   }

   public fun falloff(t: Float): Float {
      return 0.5F * (1.0F + (float)Math.cos((double)((float) Math.PI * RangesKt.coerceIn(t, 0.0F, 1.0F))));
   }

   public fun stops(tint: Color, strength: Float): Array<Pair<Float, Color>> {
      var var4: Int = 0;

      val var5: Array<Pair>;
      for (var5 = new Pair[14]; var4 < 14; var4++) {
         var5[var4] = TuplesKt.to(
            (float)var4 / 13.0F,
            Color.box-impl(
               Color.copy-wmQWz5c$default(tint, RangesKt.coerceIn(strength * INSTANCE.falloff((float)var4 / 13.0F), 0.0F, 1.0F), 0.0F, 0.0F, 0.0F, 14, null)
            )
         );
      }

      return var5;
   }

   public fun washedAt(page: Color, tint: Color, strength: Float, t: Float): Color {
      return this.over-bKOvKu4(Color.copy-wmQWz5c$default(tint, strength * this.falloff(t), 0.0F, 0.0F, 0.0F, 14, null), page);
   }

   public fun target(level: ShadeLevel, dark: Boolean, playingRaw: Color?, pageTint: Color?): ShadeTarget {
      if (pageTint != null) {
         return new ShadeTarget(Color.box-impl(this.tint-5vOe2sY(pageTint.unbox-impl(), dark)), this.pageAlpha(dark), 0.5F, null);
      } else {
         return if (level != ShadeLevel.OFF && playingRaw != null)
            new ShadeTarget(
               Color.box-impl(this.tint-5vOe2sY(playingRaw.unbox-impl(), dark)),
               this.topAlpha(level, dark) * this.weight-8_81llA(playingRaw.unbox-impl()),
               this.reach(level),
               null
            )
            else
            new ShadeTarget(null, 0.0F, if (level === ShadeLevel.OFF) null else this.reach(level), null);
      }
   }

   public fun relativeLuminance(c: Color): Float {
      return (float)(
         0.2126 * relativeLuminance_8_81llA$channel(Color.getRed-impl(c))
            + 0.7152 * relativeLuminance_8_81llA$channel(Color.getGreen-impl(c))
            + 0.0722 * relativeLuminance_8_81llA$channel(Color.getBlue-impl(c))
      );
   }

   public fun over(fg: Color, bg: Color): Color {
      val a: Float = Color.getAlpha-impl(fg);
      return ColorKt.Color$default(
         Color.getRed-impl(fg) * a + Color.getRed-impl(bg) * ((float)1 - a),
         Color.getGreen-impl(fg) * a + Color.getGreen-impl(bg) * ((float)1 - a),
         Color.getBlue-impl(fg) * a + Color.getBlue-impl(bg) * ((float)1 - a),
         1.0F,
         null,
         16,
         null
      );
   }

   public fun contrast(text: Color, page: Color): Float {
      val l1: Float = this.relativeLuminance-8_81llA(this.over-bKOvKu4(text, page));
      val l2: Float = this.relativeLuminance-8_81llA(page);
      return (Math.max(l1, l2) + 0.05F) / (Math.min(l1, l2) + 0.05F);
   }

   public fun saturationOf(c: Color): Float {
      return this.toHsl-8_81llA(c).getS();
   }

   private fun smoothstep(a: Float, b: Float, x: Float): Float {
      val t: Float = RangesKt.coerceIn((x - a) / (b - a), 0.0F, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   public fun toHsl(color: Color): com.auralys.desktop.ShadeMath.Hsl {
      val r: Float = Color.getRed-impl(color);
      val g: Float = Color.getGreen-impl(color);
      val b: Float = Color.getBlue-impl(color);
      val hi: Float = Math.max(r, Math.max(g, b));
      val lo: Float = Math.min(r, Math.min(g, b));
      val l: Float = (hi + lo) / 2.0F;
      return new ShadeMath.Hsl(
         (
               if (hi - lo == 0.0F)
                  0.0F
                  else
                  (
                     if (hi == r)
                        (if ((g - b) / (hi - lo) % 6.0F < 0.0F) (g - b) / (hi - lo) % 6.0F + 6.0F else (g - b) / (hi - lo) % 6.0F)
                        else
                        (if (hi == g) (b - r) / (hi - lo) + 2.0F else (r - g) / (hi - lo) + 4.0F)
                  )
            )
            * 60.0F,
         if (hi - lo == 0.0F) 0.0F else (hi - lo) / (1.0F - Math.abs(2.0F * ((hi + lo) / 2.0F) - 1.0F)),
         (hi + lo) / 2.0F
      );
   }

   public fun hslToColor(h: Float, s: Float, l: Float): Color {
      val c: Float = (1.0F - Math.abs(2.0F * l - 1.0F)) * s;
      val x: Float = c * (1.0F - Math.abs(h / 60.0F % 2.0F - 1.0F));
      val m: Float = l - c / 2.0F;
      var var10000: Triple;
      switch (RangesKt.coerceIn((int)(h / 60.0F), 0, 5)) {
         case 0:
            var10000 = new Triple(c, x, 0.0F);
            break;
         case 1:
            var10000 = new Triple(x, c, 0.0F);
            break;
         case 2:
            var10000 = new Triple(0.0F, c, x);
            break;
         case 3:
            var10000 = new Triple(0.0F, x, c);
            break;
         case 4:
            var10000 = new Triple(x, 0.0F, c);
            break;
         default:
            var10000 = new Triple(c, 0.0F, x);
      }

      return ColorKt.Color$default(
         RangesKt.coerceIn((var10000.component1() as java.lang.Number).floatValue() + m, 0.0F, 1.0F),
         RangesKt.coerceIn((var10000.component2() as java.lang.Number).floatValue() + m, 0.0F, 1.0F),
         RangesKt.coerceIn((var10000.component3() as java.lang.Number).floatValue() + m, 0.0F, 1.0F),
         1.0F,
         null,
         16,
         null
      );
   }

   @JvmStatic
   fun `relativeLuminance_8_81llA$channel`(v: Float): Double {
      return if (v <= 0.03928) v / 12.92 else Math.pow(((double)v + 0.055) / 1.055, 2.4);
   }

   @StabilityInferred(parameters = 1)
   public class Hsl(h: Float, s: Float, l: Float) {
      public final val h: Float
      public final val s: Float
      public final val l: Float

      init {
         this.h = h;
         this.s = s;
         this.l = l;
      }
   }
}
