package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class Appearance {
   SYSTEM,
   LIGHT,
   DARK
   @JvmStatic
   fun getEntries(): EnumEntries<Appearance> {
      return $ENTRIES;
   }
}
