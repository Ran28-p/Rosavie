package com.auralys.desktop.sync

import java.io.File
import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SyncStore.kt\ncom/auralys/desktop/sync/SyncBackup\n*L\n1#1,325:1\n47#2:326\n*E\n"])
internal class `SyncBackup$make$$inlined$sortedByDescending$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues((b as File).getName(), (a as File).getName());
   }
}
