package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class StreakState {
   NONE,
   ACTIVE,
   WAITING,
   RECOVERABLE
   @JvmStatic
   fun getEntries(): EnumEntries<StreakState> {
      return $ENTRIES;
   }
}
