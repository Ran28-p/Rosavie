package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class AutostartState {
   UNAVAILABLE,
   OFF,
   ON,
   STALE
   @JvmStatic
   fun getEntries(): EnumEntries<AutostartState> {
      return $ENTRIES;
   }
}
