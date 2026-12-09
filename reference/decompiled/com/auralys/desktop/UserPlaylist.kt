package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 0)
public data class UserPlaylist(id: String, name: String, songs: List<SavedSong> = CollectionsKt.emptyList(), createdAt: Long = System.currentTimeMillis()) {
   public final val id: String
   public final val name: String
   public final val songs: List<SavedSong>
   public final val createdAt: Long

   init {
      this.id = id;
      this.name = name;
      this.songs = songs;
      this.createdAt = createdAt;
   }

   public operator fun component1(): String {
      return this.id;
   }

   public operator fun component2(): String {
      return this.name;
   }

   public operator fun component3(): List<SavedSong> {
      return this.songs;
   }

   public operator fun component4(): Long {
      return this.createdAt;
   }

   public fun copy(id: String = this.id, name: String = this.name, songs: List<SavedSong> = this.songs, createdAt: Long = this.createdAt): UserPlaylist {
      return new UserPlaylist(id, name, songs, createdAt);
   }

   public override fun toString(): String {
      return "UserPlaylist(id=${this.id}, name=${this.name}, songs=${this.songs}, createdAt=${this.createdAt})";
   }

   public override fun hashCode(): Int {
      return ((this.id.hashCode() * 31 + this.name.hashCode()) * 31 + this.songs.hashCode()) * 31 + java.lang.Long.hashCode(this.createdAt);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is UserPlaylist) {
         return false;
      } else {
         val var2: UserPlaylist = other as UserPlaylist;
         if (!(this.id == (other as UserPlaylist).id)) {
            return false;
         } else if (!(this.name == var2.name)) {
            return false;
         } else if (!(this.songs == var2.songs)) {
            return false;
         } else {
            return this.createdAt == var2.createdAt;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<UserPlaylist> {
         return UserPlaylist.$serializer.INSTANCE as KSerializer<UserPlaylist>;
      }
   }
}
