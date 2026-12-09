package com.auralys.desktop

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 Palette.kt\ncom/auralys/desktop/PaletteMath\n*L\n1#1,325:1\n101#2:326\n*E\n"])
internal class `PaletteMath$rank$$inlined$compareByDescending$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues((b as Triple).getFirst() as java.lang.Comparable, (a as Triple).getFirst() as java.lang.Comparable);
   }
}
