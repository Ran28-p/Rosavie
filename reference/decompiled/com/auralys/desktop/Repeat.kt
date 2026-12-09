package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class Repeat {
   OFF,
   ALL,
   ONE
   @JvmStatic
   fun getEntries(): EnumEntries<Repeat> {
      return $ENTRIES;
   }
}
