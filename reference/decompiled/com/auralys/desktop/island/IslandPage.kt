package com.auralys.desktop.island

import kotlin.enums.EnumEntries

public enum class IslandPage {
   MUSIC,
   LYRICS
   @JvmStatic
   fun getEntries(): EnumEntries<IslandPage> {
      return $ENTRIES;
   }
}
