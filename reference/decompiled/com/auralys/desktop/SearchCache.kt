package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.Locale

@StabilityInferred(parameters = 1)
public object SearchCache {
   public const val TtlMs: Long = 300000L
   public final val results: TimedLru<String, SearchHit> = new TimedLru(12, 300000L, null, 4, null)

   public fun key(query: String, filter: Int): String {
      val var10001: java.lang.String = StringsKt.trim(query).toString().toLowerCase(Locale.ROOT);
      return "$filter|${new Regex("\\s+").replace(var10001, " ")}";
   }
}
