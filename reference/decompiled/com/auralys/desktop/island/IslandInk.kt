package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.Color.Companion
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/IslandInk\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,488:1\n2091#2,3:489\n*S KotlinDebug\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/IslandInk\n*L\n347#1:489,3\n*E\n"])
public object IslandInk {
   public final val base: Color
   private final val inkLight: Color

   private fun lin(c: Float): Double {
      return if (c <= 0.04045F) c / 12.92 else Math.pow(((double)c + 0.055) / 1.055, 2.4);
   }

   public fun luminance(c: Color): Double {
      return 0.2126 * this.lin(Color.getRed-impl(c)) + 0.7152 * this.lin(Color.getGreen-impl(c)) + 0.0722 * this.lin(Color.getBlue-impl(c));
   }

   public fun contrast(a: Color, b: Color): Double {
      val la: Double = this.luminance-8_81llA(a);
      val lb: Double = this.luminance-8_81llA(b);
      return (Math.max(la, lb) + 0.05) / (Math.min(la, lb) + 0.05);
   }

   public fun hslOf(c: Color): FloatArray {
      val r: Float = Color.getRed-impl(c);
      val g: Float = Color.getGreen-impl(c);
      val b: Float = Color.getBlue-impl(c);
      val hi: Float = Math.max(r, Math.max(g, b));
      val lo: Float = Math.min(r, Math.min(g, b));
      val l: Float = (hi + lo) / 2.0F;
      val d: Float = hi - lo;
      if (hi - lo < 1.0E-4F) {
         return new float[]{0.0F, 0.0F, l};
      } else {
         val s: Float = d / RangesKt.coerceAtLeast(1.0F - Math.abs(2.0F * l - 1.0F), 1.0E-4F);
         var h: Float = (if (hi == r) (g - b) / d % 6.0F else (if (hi == g) (b - r) / d + 2.0F else (r - g) / d + 4.0F)) * 60.0F;
         if ((if (hi == r) (g - b) / d % 6.0F else (if (hi == g) (b - r) / d + 2.0F else (r - g) / d + 4.0F)) * 60.0F < 0.0F) {
            h += 360.0F;
         }

         return new float[]{h, RangesKt.coerceIn(s, 0.0F, 1.0F), l};
      }
   }

   public fun carry(tint: Color, warm: Float, other: Float): com.auralys.desktop.island.IslandInk.Carry {
      val hsl: FloatArray = this.hslOf-8_81llA(tint);
      return new IslandInk.Carry(hsl[0], Math.min(hsl[1], if (15.0F <= hsl[0] && hsl[0] <= 75.0F) warm else other));
   }

   public fun lightWash(tint: Color?): com.auralys.desktop.island.IslandInk.Wash? {
      if (tint == null) {
         return null;
      } else {
         val k: IslandInk.Carry = this.carry-ek8zF_U(tint.unbox-impl(), 0.6F, 0.6F);
         var l: Float = 0.92F;

         var left: Long;
         for (left = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), 0.92F, 0.0F, null, 24, null);
            l < 0.99F && this.contrast--OWjLjI(inkLight, left) < 4.6;
            left = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), RangesKt.coerceAtMost(l, 1.0F), 0.0F, null, 24, null)
         ) {
            l += 0.01F;
         }

         var lr: Float = RangesKt.coerceAtMost(l + 0.04F, 0.99F);

         var right: Long;
         for (right = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), lr, 0.0F, null, 24, null);
            lr < 0.995F && this.contrast--OWjLjI(this.lerp-2_19RoU(right, inkLight, 0.68F), right) < 4.6;
            right = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), RangesKt.coerceAtMost(lr, 1.0F), 0.0F, null, 24, null)
         ) {
            lr += 0.005F;
         }

         return new IslandInk.Wash(left, right, true, null);
      }
   }

   public fun wash(tint: Color?): com.auralys.desktop.island.IslandInk.Wash? {
      if (tint == null) {
         return null;
      } else {
         val k: IslandInk.Carry = this.carry-ek8zF_U(tint.unbox-impl(), 0.24F, 0.46F);
         var l: Float = 0.27F;

         var left: Long;
         for (left = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), 0.27F, 0.0F, null, 24, null);
            l > 0.04F && this.contrast--OWjLjI(Color.Companion.getWhite-0d7_KjU(), left) < 4.6;
            left = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), RangesKt.coerceAtLeast(l, 0.0F), 0.0F, null, 24, null)
         ) {
            l -= 0.01F;
         }

         var lr: Float = Math.min(l * 0.64F, 0.17F);

         var right: Long;
         for (right = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), lr, 0.0F, null, 24, null);
            lr > 0.01F && this.contrast--OWjLjI(this.lerp-2_19RoU(right, Color.Companion.getWhite-0d7_KjU(), 0.5F), right) < 4.6;
            right = Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), RangesKt.coerceAtLeast(lr, 0.0F), 0.0F, null, 24, null)
         ) {
            lr -= 0.005F;
         }

         return new IslandInk.Wash(left, right, false, 4, null);
      }
   }

   public fun washFor(light: Boolean, tint: Color?): com.auralys.desktop.island.IslandInk.Wash? {
      return if (light) this.lightWash-Y2TPw74(tint) else this.wash-Y2TPw74(tint);
   }

   public fun readable(base: Color, ink: Color, grounds: List<Color>, target: Double): Color {
      var k: Float = 0.0F;
      var var18: Long = base;

      while (k < 1.0F) {
         val `$this$any$iv`: java.lang.Iterable = grounds;
         var var10000: Boolean;
         if (grounds is java.util.Collection && (grounds as java.util.Collection).isEmpty()) {
            var10000 = false;
         } else {
            label48: {
               for (Object element$iv : $this$any$iv) {
                  if (INSTANCE.contrast--OWjLjI(var18, (`element$iv` as Color).unbox-impl()) < target) {
                     var10000 = true;
                     break label48;
                  }
               }

               var10000 = false;
            }
         }

         if (!var10000) {
            break;
         }

         k = RangesKt.coerceAtMost(k + 0.05F, 1.0F);
         var18 = this.mix-2_19RoU(base, ink, k);
      }

      return var18;
   }

   public fun accentOf(tint: Color, light: Boolean): Color {
      val hsl: FloatArray = this.hslOf-8_81llA(tint);
      return Companion.hsl-JlNiLsg$default(
         Color.Companion, hsl[0], RangesKt.coerceIn(hsl[1] * 1.5F, 0.0F, 0.85F), if (light) 0.3F else 0.76F, 0.0F, null, 24, null
      );
   }

   public fun dimmed(bg: Color): Color {
      return this.lerp-2_19RoU(bg, Color.Companion.getWhite-0d7_KjU(), 0.62F);
   }

   private fun mix(a: Color, b: Color, k: Float): Color {
      return this.lerp-2_19RoU(a, b, k);
   }

   private fun lerp(a: Color, b: Color, k: Float): Color {
      return ColorKt.Color$default(
         Color.getRed-impl(a) + (Color.getRed-impl(b) - Color.getRed-impl(a)) * k,
         Color.getGreen-impl(a) + (Color.getGreen-impl(b) - Color.getGreen-impl(a)) * k,
         Color.getBlue-impl(a) + (Color.getBlue-impl(b) - Color.getBlue-impl(a)) * k,
         1.0F,
         null,
         16,
         null
      );
   }

   @StabilityInferred(parameters = 1)
   public class Carry(hue: Float, sat: Float) {
      public final val hue: Float
      public final val sat: Float

      init {
         this.hue = hue;
         this.sat = sat;
      }
   }

   @StabilityInferred(parameters = 1)
   public class Wash(left: Color, right: Color, light: Boolean = ...) : IslandInk.Wash(left, right, light) {
      public final val left: Color
      public final val right: Color
      public final val light: Boolean

      fun Wash(left: Long, right: Long, light: Boolean) {
         this.left = left;
         this.right = right;
         this.light = light;
      }
   }
}
