package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
internal class SpotifyWebResult(tracks: List<WebTrack>, total: Int, complete: Boolean, diag: String) {
   public final val tracks: List<WebTrack>
   public final val total: Int
   public final val complete: Boolean
   public final val diag: String

   init {
      this.tracks = tracks;
      this.total = total;
      this.complete = complete;
      this.diag = diag;
   }
}
