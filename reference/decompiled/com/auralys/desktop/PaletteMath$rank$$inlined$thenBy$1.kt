package com.auralys.desktop

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 Palette.kt\ncom/auralys/desktop/PaletteMath\n*L\n1#1,325:1\n101#2:326\n*E\n"])
internal class `PaletteMath$rank$$inlined$thenBy$1`<T> : Comparator {
   fun `PaletteMath$rank$$inlined$thenBy$1`(`$receiver`: Comparator) {
      this.$this_thenBy = `$receiver`;
   }

   override final fun compare(a: T, b: T): Int {
      val previousCompare: Int = this.$this_thenBy.compare(a, b);
      return if (previousCompare != 0)
         previousCompare
         else
         ComparisonsKt.compareValues(
            PaletteMath.INSTANCE.normalize(((a as Triple).getSecond() as PaletteEntry).getTitle()).length(),
            PaletteMath.INSTANCE.normalize(((b as Triple).getSecond() as PaletteEntry).getTitle()).length()
         );
   }
}
