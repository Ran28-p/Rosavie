package com.auralys.desktop

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
private class Backup(settings: Settings = new Settings(
         null,
         null,
         0.0F,
         null,
         false,
         false,
         false,
         false,
         0.0F,
         null,
         0.0F,
         false,
         false,
         null,
         null,
         0,
         false,
         false,
         null,
         null,
         false,
         null,
         null,
         0,
         false,
         null,
         false,
         false,
         false,
         0,
         false,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         false,
         0,
         null,
         null,
         false,
         0,
         false,
         false,
         0,
         0,
         false,
         false,
         0,
         0,
         0,
         false,
         false,
         0,
         false,
         false,
         0,
         false,
         false,
         false,
         0,
         false,
         false,
         0,
         null,
         0,
         false,
         0,
         0,
         false,
         false,
         null,
         null,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         null,
         null,
         0,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         -1,
         -1,
         -1,
         1023,
         null
      ),
   liked: List<SavedSong> = CollectionsKt.emptyList(),
   playlists: List<UserPlaylist> = CollectionsKt.emptyList(),
   saved: List<SavedItem> = CollectionsKt.emptyList(),
   events: List<PlayEvent> = CollectionsKt.emptyList(),
   days: List<Long> = CollectionsKt.emptyList()
) {
   public final val settings: Settings
   public final val liked: List<SavedSong>
   public final val playlists: List<UserPlaylist>
   public final val saved: List<SavedItem>
   public final val events: List<PlayEvent>
   public final val days: List<Long>

   init {
      this.settings = settings;
      this.liked = liked;
      this.playlists = playlists;
      this.saved = saved;
      this.events = events;
      this.days = days;
   }

   fun Backup() {
      this(null, null, null, null, null, null, 63, null);
   }

   public companion object {
      public fun serializer(): KSerializer<Backup> {
         return Backup.$serializer.INSTANCE as KSerializer<Backup>;
      }
   }
}
