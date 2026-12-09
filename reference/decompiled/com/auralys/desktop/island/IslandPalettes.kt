package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.Color.Companion
import java.util.ArrayList

@StabilityInferred(parameters = 1)
public object IslandPalettes {
   public final val DARK: IslandPalette =
      new IslandPalette(
         false,
         ColorKt.Color(4279177235L),
         ColorKt.Color(4278453253L),
         Color.Companion.getWhite-0d7_KjU(),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.62F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null),
         0.2F,
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.96F, 0.0F, 0.0F, 0.0F, 14, null),
         ColorKt.Color(4278716683L),
         ColorKt.Color(4280493355L),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.Companion.getTransparent-0d7_KjU(),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.09F, 0.0F, 0.0F, 0.0F, 14, null),
         null
      )
      private final val lightInk: Color
   public final val LIGHT: IslandPalette =
      new IslandPalette(
         true,
         ColorKt.Color(4294967295L),
         ColorKt.Color(4293717490L),
         lightInk,
         Color.copy-wmQWz5c$default(lightInk, 0.68F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(lightInk, 0.5F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(lightInk, 0.68F, 0.0F, 0.0F, 0.0F, 14, null),
         0.14F,
         Color.copy-wmQWz5c$default(lightInk, 0.95F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.Companion.getWhite-0d7_KjU(),
         ColorKt.Color(4293059818L),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(lightInk, 0.07F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(lightInk, 0.1F, 0.0F, 0.0F, 0.0F, 14, null),
         Color.copy-wmQWz5c$default(lightInk, 0.1F, 0.0F, 0.0F, 0.0F, 14, null),
         null
      )

   private fun mix(a: Color, b: Color, k: Float): Color {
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

   public fun resolve(mode: IslandThemeMode, appDark: Boolean, tint: Color?): IslandPalette {
      var var10000: IslandPalette;
      switch (IslandPalettes.WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
         case 1:
            var10000 = DARK;
            break;
         case 2:
            var10000 = LIGHT;
            break;
         case 3:
            var10000 = if (appDark) DARK else LIGHT;
            break;
         case 4:
            if (tint == null) {
               var10000 = DARK;
            } else if (IslandInk.INSTANCE.luminance-8_81llA(tint.unbox-impl()) > 0.3) {
               val k: IslandInk.Carry = IslandInk.INSTANCE.carry-ek8zF_U(tint.unbox-impl(), 0.6F, 0.6F);
               var10000 = new IslandPalette(
                  LIGHT.getLight(),
                  Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), 0.955F, 0.0F, null, 24, null),
                  Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat(), 0.9F, 0.0F, null, 24, null),
                  LIGHT.getInk-0d7_KjU(),
                  LIGHT.getDim-0d7_KjU(),
                  LIGHT.getFaint-0d7_KjU(),
                  LIGHT.getUnsung-0d7_KjU(),
                  LIGHT.getTrackAlpha(),
                  LIGHT.getPlayDisc-0d7_KjU(),
                  LIGHT.getPlayInk-0d7_KjU(),
                  Companion.hsl-JlNiLsg$default(Color.Companion, k.getHue(), k.getSat() * 0.6F, 0.86F, 0.0F, null, 24, null),
                  LIGHT.getGloss-0d7_KjU(),
                  LIGHT.getRim-0d7_KjU(),
                  LIGHT.getOutline-0d7_KjU(),
                  LIGHT.getDivider-0d7_KjU(),
                  null
               );
            } else {
               val var5: IslandInk.Carry = IslandInk.INSTANCE.carry-ek8zF_U(tint.unbox-impl(), 0.22F, 0.38F);
               var10000 = new IslandPalette(
                  DARK.getLight(),
                  Companion.hsl-JlNiLsg$default(Color.Companion, var5.getHue(), var5.getSat(), 0.15F, 0.0F, null, 24, null),
                  Companion.hsl-JlNiLsg$default(Color.Companion, var5.getHue(), var5.getSat(), 0.07F, 0.0F, null, 24, null),
                  DARK.getInk-0d7_KjU(),
                  DARK.getDim-0d7_KjU(),
                  DARK.getFaint-0d7_KjU(),
                  DARK.getDim-0d7_KjU(),
                  DARK.getTrackAlpha(),
                  DARK.getPlayDisc-0d7_KjU(),
                  DARK.getPlayInk-0d7_KjU(),
                  Companion.hsl-JlNiLsg$default(Color.Companion, var5.getHue(), var5.getSat() * 0.7F, 0.22F, 0.0F, null, 24, null),
                  DARK.getGloss-0d7_KjU(),
                  DARK.getRim-0d7_KjU(),
                  DARK.getOutline-0d7_KjU(),
                  DARK.getDivider-0d7_KjU(),
                  null
               );
            }
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun accent(a: IslandAccent, p: IslandPalette, tint: Color?, opacityPct: Int = ...): Color {
      var var10000: Long;
      switch (IslandPalettes.WhenMappings.$EnumSwitchMapping$1[a.ordinal()]) {
         case 1:
            var10000 = p.getInk-0d7_KjU();
            break;
         case 2:
            var10000 = if (tint == null) p.getInk-0d7_KjU() else IslandInk.INSTANCE.accentOf-5vOe2sY(tint.unbox-impl(), p.getLight());
            break;
         case 3:
            var10000 = if (p.getLight()) ColorKt.Color(4292352864L) else ColorKt.Color(4294930332L);
            break;
         case 4:
            var10000 = if (p.getLight()) ColorKt.Color(4279592408L) else ColorKt.Color(4285379583L);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      val grounds: ArrayList = new ArrayList(8);
      grounds.add(Color.box-impl(p.getBodyTop-0d7_KjU()));
      grounds.add(Color.box-impl(p.getBodyBottom-0d7_KjU()));
      val var14: IslandInk.Wash = IslandInk.INSTANCE.washFor-0Yiz4hI(p.getLight(), tint);
      if (var14 != null) {
         grounds.add(Color.box-impl(var14.getLeft-0d7_KjU()));
         grounds.add(Color.box-impl(var14.getRight-0d7_KjU()));
      }

      if (opacityPct < 100) {
         val k: Float = RangesKt.coerceIn(opacityPct, 0, 100) / 100.0F;
         val var9: java.util.Iterator = CollectionsKt.listOf(new Color[]{Color.box-impl(p.getBodyTop-0d7_KjU()), Color.box-impl(p.getBodyBottom-0d7_KjU())})
            .iterator();

         while (var9.hasNext()) {
            val var13: Long = (var9.next() as Color).unbox-impl();
            grounds.add(Color.box-impl(this.mix-2_19RoU(Color.Companion.getWhite-0d7_KjU(), var13, k)));
            grounds.add(Color.box-impl(this.mix-2_19RoU(Color.Companion.getBlack-0d7_KjU(), var13, k)));
         }
      }

      return IslandInk.INSTANCE.readable-6vV8vXo(var10000, p.getInk-0d7_KjU(), grounds, 4.5);
   }
}
