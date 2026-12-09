package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class PosterSong(id: String, title: String, artist: String, coverUrl: String?, durationSec: Int) {
   public final val id: String
   public final val title: String
   public final val artist: String
   public final val coverUrl: String?
   public final val durationSec: Int

   init {
      this.id = id;
      this.title = title;
      this.artist = artist;
      this.coverUrl = coverUrl;
      this.durationSec = durationSec;
   }
}
