package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class TrayCommand {
   PLAY_PAUSE,
   PREVIOUS,
   NEXT,
   OPEN,
   ISLAND,
   QUIT
   @JvmStatic
   fun getEntries(): EnumEntries<TrayCommand> {
      return $ENTRIES;
   }
}
