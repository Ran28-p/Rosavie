package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class PlaylistLink(local: String, sid: String, browseId: String? = null) {
   public final val local: String
   public final val sid: String
   public final val browseId: String?

   init {
      this.local = local;
      this.sid = sid;
      this.browseId = browseId;
   }

   public operator fun component1(): String {
      return this.local;
   }

   public operator fun component2(): String {
      return this.sid;
   }

   public operator fun component3(): String? {
      return this.browseId;
   }

   public fun copy(local: String = this.local, sid: String = this.sid, browseId: String? = this.browseId): PlaylistLink {
      return new PlaylistLink(local, sid, browseId);
   }

   public override fun toString(): String {
      return "PlaylistLink(local=${this.local}, sid=${this.sid}, browseId=${this.browseId})";
   }

   public override fun hashCode(): Int {
      return (this.local.hashCode() * 31 + this.sid.hashCode()) * 31 + (if (this.browseId == null) 0 else this.browseId.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is PlaylistLink) {
         return false;
      } else {
         val var2: PlaylistLink = other as PlaylistLink;
         if (!(this.local == (other as PlaylistLink).local)) {
            return false;
         } else if (!(this.sid == var2.sid)) {
            return false;
         } else {
            return this.browseId == var2.browseId;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<PlaylistLink> {
         return PlaylistLink.$serializer.INSTANCE as KSerializer<PlaylistLink>;
      }
   }
}
