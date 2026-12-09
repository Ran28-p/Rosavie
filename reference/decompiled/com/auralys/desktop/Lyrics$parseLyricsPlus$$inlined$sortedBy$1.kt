package com.auralys.desktop

import java.util.Comparator
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Lyrics.kt\ncom/auralys/desktop/Lyrics\n*L\n1#1,325:1\n282#2:326\n*E\n"])
internal class `Lyrics$parseLyricsPlus$$inlined$sortedBy$1`<T> : Comparator {
   override final fun compare(a: T, b: T): Int {
      return ComparisonsKt.compareValues((a as LyricLine).getMs(), (b as LyricLine).getMs());
   }
}
