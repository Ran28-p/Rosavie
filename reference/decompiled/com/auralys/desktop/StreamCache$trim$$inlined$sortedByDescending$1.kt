package com.auralys.desktop

import java.io.File
import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 Audio.kt\ncom/auralys/desktop/StreamCache\n*L\n1#1,325:1\n68#2:326\n*E\n"])
internal class `StreamCache$trim$$inlined$sortedByDescending$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues((b as File).lastModified(), (a as File).lastModified());
   }
}
