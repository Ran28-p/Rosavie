package com.auralys.desktop

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DevDecodeCompare.kt\ncom/auralys/desktop/DevDecodeCompareKt\n*L\n1#1,325:1\n120#2:326\n*E\n"])
internal class `DevDecodeCompareKt$decodeCompare$$inlined$sortedBy$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues(
         (double)10 * Math.log10((a as Worst).getSig() / RangesKt.coerceAtLeast((a as Worst).getErr(), 1.0E-30)),
         (double)10 * Math.log10((b as Worst).getSig() / RangesKt.coerceAtLeast((b as Worst).getErr(), 1.0E-30))
      );
   }
}
