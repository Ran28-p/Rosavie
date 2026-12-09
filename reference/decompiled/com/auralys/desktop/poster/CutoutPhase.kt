package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class CutoutPhase {
   NONE,
   RUNNING,
   DONE,
   FAILED
   @JvmStatic
   fun getEntries(): EnumEntries<CutoutPhase> {
      return $ENTRIES;
   }
}
