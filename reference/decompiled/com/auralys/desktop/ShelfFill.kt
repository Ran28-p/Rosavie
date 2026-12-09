package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.unit.Dp
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nShelves.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelfFill\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,562:1\n128#2:563\n*S KotlinDebug\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelfFill\n*L\n90#1:563\n*E\n"])
public object ShelfFill {
   public fun fit(avail: Dp, min: Dp, max: Dp, gap: Dp, limit: Int = ...): com.auralys.desktop.ShelfFill.Fit {
      val count: Int = RangesKt.coerceAtMost(
         RangesKt.coerceAtLeast((int)Math.floor((double)((avail + gap) / (min + gap))), 1), RangesKt.coerceAtLeast(limit, 1)
      );
      return new ShelfFill.Fit(count, Dp.constructor-impl(RangesKt.coerceIn((avail - gap * (float)(count - 1)) / (float)count, min, max)), null);
   }

   public fun listRows(songs: Int, columns: Int): Int {
      return RangesKt.coerceIn((songs + columns - 1) / RangesKt.coerceAtLeast(columns, 1), 2, 4);
   }

   @StabilityInferred(parameters = 1)
   public class Fit(count: Int, size: Dp) : ShelfFill.Fit(count, size) {
      public final val count: Int
      public final val size: Dp

      fun Fit(count: Int, size: Float) {
         this.count = count;
         this.size = size;
      }
   }
}
