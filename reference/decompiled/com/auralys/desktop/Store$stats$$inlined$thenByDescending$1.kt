package com.auralys.desktop

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenByDescending$1\n+ 2 Store.kt\ncom/auralys/desktop/Store\n*L\n1#1,325:1\n488#2:326\n*E\n"])
internal class `Store$stats$$inlined$thenByDescending$1`<T> : Comparator {
   fun `Store$stats$$inlined$thenByDescending$1`(`$receiver`: Comparator) {
      this.$this_thenByDescending = `$receiver`;
   }

   override final fun compare(a: T, b: T): Int {
      val previousCompare: Int = this.$this_thenByDescending.compare(a, b);
      return if (previousCompare != 0) previousCompare else ComparisonsKt.compareValues((b as Ranked).getMinutes(), (a as Ranked).getMinutes());
   }
}
