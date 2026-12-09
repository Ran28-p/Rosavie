package com.auralys.desktop.sync

import com.auralys.desktop.PlayEvent
import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SyncMerge.kt\ncom/auralys/desktop/sync/SyncMerge\n*L\n1#1,325:1\n230#2:326\n*E\n"])
internal class `SyncMerge$merge$$inlined$sortByDescending$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues((b as PlayEvent).getAt(), (a as PlayEvent).getAt());
   }
}
