package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.PlayEvent
import com.auralys.desktop.SavedItem
import com.auralys.desktop.SavedSong
import com.auralys.desktop.UserPlaylist

@StabilityInferred(parameters = 1)
public class SyncLocal(liked: List<SavedSong>,
   playlists: List<UserPlaylist>,
   saved: List<SavedItem>,
   events: List<PlayEvent>,
   days: List<Long>,
   searches: List<String>
) {
   public final val liked: List<SavedSong>
   public final val playlists: List<UserPlaylist>
   public final val saved: List<SavedItem>
   public final val events: List<PlayEvent>
   public final val days: List<Long>
   public final val searches: List<String>

   init {
      this.liked = liked;
      this.playlists = playlists;
      this.saved = saved;
      this.events = events;
      this.days = days;
      this.searches = searches;
   }
}
