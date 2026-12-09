package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class Snapshot(v: Int = 1,
   platform: String = "",
   createdAt: Long = 0L,
   songs: List<SnapSong> = CollectionsKt.emptyList(),
   liked: List<SnapLiked> = CollectionsKt.emptyList(),
   playlists: List<SnapPlaylist> = CollectionsKt.emptyList(),
   saved: List<SnapSaved> = CollectionsKt.emptyList(),
   events: List<SnapEvent> = CollectionsKt.emptyList(),
   searches: List<String> = CollectionsKt.emptyList(),
   days: List<Long> = CollectionsKt.emptyList()
) {
   public final val v: Int
   public final val platform: String
   public final val createdAt: Long
   public final val songs: List<SnapSong>
   public final val liked: List<SnapLiked>
   public final val playlists: List<SnapPlaylist>
   public final val saved: List<SnapSaved>
   public final val events: List<SnapEvent>
   public final val searches: List<String>
   public final val days: List<Long>

   init {
      this.v = v;
      this.platform = platform;
      this.createdAt = createdAt;
      this.songs = songs;
      this.liked = liked;
      this.playlists = playlists;
      this.saved = saved;
      this.events = events;
      this.searches = searches;
      this.days = days;
   }

   public operator fun component1(): Int {
      return this.v;
   }

   public operator fun component2(): String {
      return this.platform;
   }

   public operator fun component3(): Long {
      return this.createdAt;
   }

   public operator fun component4(): List<SnapSong> {
      return this.songs;
   }

   public operator fun component5(): List<SnapLiked> {
      return this.liked;
   }

   public operator fun component6(): List<SnapPlaylist> {
      return this.playlists;
   }

   public operator fun component7(): List<SnapSaved> {
      return this.saved;
   }

   public operator fun component8(): List<SnapEvent> {
      return this.events;
   }

   public operator fun component9(): List<String> {
      return this.searches;
   }

   public operator fun component10(): List<Long> {
      return this.days;
   }

   public fun copy(
      v: Int = this.v,
      platform: String = this.platform,
      createdAt: Long = this.createdAt,
      songs: List<SnapSong> = this.songs,
      liked: List<SnapLiked> = this.liked,
      playlists: List<SnapPlaylist> = this.playlists,
      saved: List<SnapSaved> = this.saved,
      events: List<SnapEvent> = this.events,
      searches: List<String> = this.searches,
      days: List<Long> = this.days
   ): Snapshot {
      return new Snapshot(v, platform, createdAt, songs, liked, playlists, saved, events, searches, days);
   }

   public override fun toString(): String {
      return "Snapshot(v=${this.v}, platform=${this.platform}, createdAt=${this.createdAt}, songs=${this.songs}, liked=${this.liked}, playlists=${this.playlists}, saved=${this.saved}, events=${this.events}, searches=${this.searches}, days=${this.days})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (Integer.hashCode(this.v) * 31 + this.platform.hashCode()) * 31
                                                                        + java.lang.Long.hashCode(this.createdAt)
                                                                  )
                                                                  * 31
                                                               + this.songs.hashCode()
                                                         )
                                                         * 31
                                                      + this.liked.hashCode()
                                                )
                                                * 31
                                             + this.playlists.hashCode()
                                       )
                                       * 31
                                    + this.saved.hashCode()
                              )
                              * 31
                           + this.events.hashCode()
                     )
                     * 31
                  + this.searches.hashCode()
            )
            * 31
         + this.days.hashCode();
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is Snapshot) {
         return false;
      } else {
         val var2: Snapshot = other as Snapshot;
         if (this.v != (other as Snapshot).v) {
            return false;
         } else if (!(this.platform == var2.platform)) {
            return false;
         } else if (this.createdAt != var2.createdAt) {
            return false;
         } else if (!(this.songs == var2.songs)) {
            return false;
         } else if (!(this.liked == var2.liked)) {
            return false;
         } else if (!(this.playlists == var2.playlists)) {
            return false;
         } else if (!(this.saved == var2.saved)) {
            return false;
         } else if (!(this.events == var2.events)) {
            return false;
         } else if (!(this.searches == var2.searches)) {
            return false;
         } else {
            return this.days == var2.days;
         }
      }
   }

   fun Snapshot() {
      this(0, null, 0L, null, null, null, null, null, null, null, 1023, null);
   }

   public companion object {
      public fun serializer(): KSerializer<Snapshot> {
         return Snapshot.$serializer.INSTANCE as KSerializer<Snapshot>;
      }
   }
}
