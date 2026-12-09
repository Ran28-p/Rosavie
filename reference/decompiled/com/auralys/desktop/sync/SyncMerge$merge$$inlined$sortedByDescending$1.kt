package com.auralys.desktop.sync

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SyncMerge.kt\ncom/auralys/desktop/sync/SyncMerge\n*L\n1#1,325:1\n103#2:326\n*E\n"])
internal class `SyncMerge$merge$$inlined$sortedByDescending$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      var var10000: java.lang.Long = (b as SnapLiked).getAt();
      val var8: java.lang.Comparable = var10000 ?: java.lang.Long.MIN_VALUE;
      var10000 = (a as SnapLiked).getAt();
      return ComparisonsKt.compareValues(var8, var10000 ?: java.lang.Long.MIN_VALUE);
   }
}
