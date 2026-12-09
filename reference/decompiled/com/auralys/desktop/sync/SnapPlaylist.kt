package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 0)
public data class SnapPlaylist(sid: String = "",
   name: String = "",
   createdAt: Long = 0L,
   songs: List<String> = CollectionsKt.emptyList(),
   browseId: String? = null
) {
   public final val sid: String
   public final val name: String
   public final val createdAt: Long
   public final val songs: List<String>
   public final val browseId: String?

   init {
      this.sid = sid;
      this.name = name;
      this.createdAt = createdAt;
      this.songs = songs;
      this.browseId = browseId;
   }

   public operator fun component1(): String {
      return this.sid;
   }

   public operator fun component2(): String {
      return this.name;
   }

   public operator fun component3(): Long {
      return this.createdAt;
   }

   public operator fun component4(): List<String> {
      return this.songs;
   }

   public operator fun component5(): String? {
      return this.browseId;
   }

   public fun copy(
      sid: String = this.sid,
      name: String = this.name,
      createdAt: Long = this.createdAt,
      songs: List<String> = this.songs,
      browseId: String? = this.browseId
   ): SnapPlaylist {
      return new SnapPlaylist(sid, name, createdAt, songs, browseId);
   }

   public override fun toString(): String {
      return "SnapPlaylist(sid=${this.sid}, name=${this.name}, createdAt=${this.createdAt}, songs=${this.songs}, browseId=${this.browseId})";
   }

   public override fun hashCode(): Int {
      return (((this.sid.hashCode() * 31 + this.name.hashCode()) * 31 + java.lang.Long.hashCode(this.createdAt)) * 31 + this.songs.hashCode()) * 31
         + (if (this.browseId == null) 0 else this.browseId.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SnapPlaylist) {
         return false;
      } else {
         val var2: SnapPlaylist = other as SnapPlaylist;
         if (!(this.sid == (other as SnapPlaylist).sid)) {
            return false;
         } else if (!(this.name == var2.name)) {
            return false;
         } else if (this.createdAt != var2.createdAt) {
            return false;
         } else if (!(this.songs == var2.songs)) {
            return false;
         } else {
            return this.browseId == var2.browseId;
         }
      }
   }

   fun SnapPlaylist() {
      this(null, null, 0L, null, null, 31, null);
   }

   public companion object {
      public fun serializer(): KSerializer<SnapPlaylist> {
         return SnapPlaylist.$serializer.INSTANCE as KSerializer<SnapPlaylist>;
      }
   }
}
