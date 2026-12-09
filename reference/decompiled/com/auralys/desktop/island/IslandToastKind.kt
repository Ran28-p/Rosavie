package com.auralys.desktop.island

import kotlin.enums.EnumEntries

public enum class IslandToastKind {
   SONG,
   SLEEP,
   DOWNLOAD,
   SYNC
   @JvmStatic
   fun getEntries(): EnumEntries<IslandToastKind> {
      return $ENTRIES;
   }
}
