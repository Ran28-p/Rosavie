package com.auralys.desktop

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Lyrics.kt\ncom/auralys/desktop/Lyrics\n*L\n1#1,325:1\n304#2:326\n*E\n"])
internal class `Lyrics$lrcLib$$inlined$sortedBy$1`<T> : Comparator {
   fun `Lyrics$lrcLib$$inlined$sortedBy$1`(var1: Query) {
      this.$q$inlined = var1;
   }

   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues(
         if (this.$q$inlined.getDurationSec() > 0 && (a as LrcLibEntry).getDuration() != null)
            Math.abs((a as LrcLibEntry).getDuration() - (double)this.$q$inlined.getDurationSec())
            else
            0.0,
         if (this.$q$inlined.getDurationSec() > 0 && (b as LrcLibEntry).getDuration() != null)
            Math.abs((b as LrcLibEntry).getDuration() - (double)this.$q$inlined.getDurationSec())
            else
            0.0
      );
   }
}
