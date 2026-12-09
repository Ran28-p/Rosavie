package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamilyResolver_sikioKt
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.ConstraintsKt
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.LayoutDirection
import java.text.Bidi
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/IslandText\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,488:1\n54#2:489\n85#3:490\n*S KotlinDebug\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/IslandText\n*L\n468#1:489\n468#1:490\n*E\n"])
public object IslandText {
   private final val measurer: TextMeasurer by LazyKt.lazy(IslandText::measurer_delegate$lambda$0)
      private final get() {
         return measurer$delegate.getValue() as TextMeasurer;
      }


   public const val CAPSULE_FIXED_DP: Float = 61.0F

   public fun isRtl(text: String): Boolean {
      return text.length() > 0 && !new Bidi(text, -2).baseIsLeftToRight();
   }

   public fun naturalPx(text: String, style: TextStyle, density: Density): Int {
      return if (text.length() == 0)
         0
         else
         (int)(
            TextMeasurer.measure-wNUYSr0$default(
                  this.getMeasurer(),
                  text,
                  style,
                  TextOverflow.Companion.getClip-gIe3tQ8(),
                  false,
                  1,
                  ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null),
                  null,
                  density,
                  null,
                  false,
                  832,
                  null
               )
               .getSize-YbymL2g() shr 32
         );
   }

   public fun fit(text: String, style: TextStyle, density: Density, maxWidthPx: Int): com.auralys.desktop.island.IslandText.Fit {
      if (text.length() == 0) {
         return new IslandText.Fit(0, false, false);
      } else {
         val natural: Int = this.naturalPx(text, style, density);
         return new IslandText.Fit(Math.min(natural, RangesKt.coerceAtLeast(maxWidthPx, 1)), natural > maxWidthPx, this.isRtl(text));
      }
   }

   public fun capsuleDp(text: String, style: TextStyle, density: Density): Float {
      return RangesKt.coerceIn(
         (float)this.fit(text, style, density, MathKt.roundToInt(379.0F * density.getDensity())).getWidthPx() / density.getDensity() + 61.0F, 124.0F, 440.0F
      );
   }

   @JvmStatic
   fun `measurer_delegate$lambda$0`(): TextMeasurer {
      return new TextMeasurer(FontFamilyResolver_sikioKt.createFontFamilyResolver(), DensityKt.Density$default(1.0F, 0.0F, 2, null), LayoutDirection.Ltr, 16);
   }

   @StabilityInferred(parameters = 1)
   public class Fit(widthPx: Int, truncated: Boolean, rtl: Boolean) {
      public final val widthPx: Int
      public final val truncated: Boolean
      public final val rtl: Boolean

      init {
         this.widthPx = widthPx;
         this.truncated = truncated;
         this.rtl = rtl;
      }
   }
}
