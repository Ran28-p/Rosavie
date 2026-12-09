package com.auralys.desktop

import java.io.File
import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DevEngineStress.kt\ncom/auralys/desktop/DevEngineStressKt\n*L\n1#1,325:1\n20#2:326\n*E\n"])
internal class `DevEngineStressKt$engineStress$$inlined$sortedBy$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues((a as File).getName(), (b as File).getName());
   }
}
