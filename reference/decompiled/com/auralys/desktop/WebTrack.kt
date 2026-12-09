package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
internal class WebTrack(title: String, artists: List<String>) {
   public final val title: String
   public final val artists: List<String>

   init {
      this.title = title;
      this.artists = artists;
   }
}
