package com.auralys.desktop.island

import kotlin.enums.EnumEntries

public enum class IslandSurface {
   NONE,
   HOTZONE,
   COMPACT,
   LINE,
   MUSIC,
   LYRICS,
   TOAST,
   VOLUME,
   MENU
   @JvmStatic
   fun getEntries(): EnumEntries<IslandSurface> {
      return $ENTRIES;
   }
}
