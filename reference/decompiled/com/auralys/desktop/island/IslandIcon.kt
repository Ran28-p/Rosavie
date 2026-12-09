package com.auralys.desktop.island

import kotlin.enums.EnumEntries

public enum class IslandIcon {
   PLAY,
   PAUSE,
   NEXT,
   HEART,
   LYRICS,
   VOL_MUTE,
   VOL_LOW,
   VOL_HIGH,
   CLOSE,
   EQ,
   SETTINGS,
   HIDE,
   SYNC,
   DOWNLOAD,
   MOON,
   NOTE
   @JvmStatic
   fun getEntries(): EnumEntries<IslandIcon> {
      return $ENTRIES;
   }
}
