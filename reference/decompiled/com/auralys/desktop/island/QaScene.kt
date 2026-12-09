package com.auralys.desktop.island

import kotlin.enums.EnumEntries

internal enum class QaScene(surface: IslandSurface) {
   COMPACT(IslandSurface.COMPACT),
   LINE(IslandSurface.LINE),
   MUSIC(IslandSurface.MUSIC),
   LYRICS(IslandSurface.LYRICS),
   TOAST(IslandSurface.TOAST),
   SONG_TOAST(IslandSurface.TOAST),
   VOLUME(IslandSurface.VOLUME),
   MENU(IslandSurface.MENU)
   public final val surface: IslandSurface

   init {
      this.surface = surface;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<QaScene> {
      return $ENTRIES;
   }
}
