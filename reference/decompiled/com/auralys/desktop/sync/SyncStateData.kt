package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class SyncStateData(links: List<PlaylistLink> = CollectionsKt.emptyList(), likedAt: Map<String, Long> = MapsKt.emptyMap(), lastSyncAt: Long = 0L) {
   public final val links: List<PlaylistLink>
   public final val likedAt: Map<String, Long>
   public final val lastSyncAt: Long

   init {
      this.links = links;
      this.likedAt = likedAt;
      this.lastSyncAt = lastSyncAt;
   }

   public operator fun component1(): List<PlaylistLink> {
      return this.links;
   }

   public operator fun component2(): Map<String, Long> {
      return this.likedAt;
   }

   public operator fun component3(): Long {
      return this.lastSyncAt;
   }

   public fun copy(links: List<PlaylistLink> = this.links, likedAt: Map<String, Long> = this.likedAt, lastSyncAt: Long = this.lastSyncAt): SyncStateData {
      return new SyncStateData(links, likedAt, lastSyncAt);
   }

   public override fun toString(): String {
      return "SyncStateData(links=${this.links}, likedAt=${this.likedAt}, lastSyncAt=${this.lastSyncAt})";
   }

   public override fun hashCode(): Int {
      return (this.links.hashCode() * 31 + this.likedAt.hashCode()) * 31 + java.lang.Long.hashCode(this.lastSyncAt);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SyncStateData) {
         return false;
      } else {
         val var2: SyncStateData = other as SyncStateData;
         if (!(this.links == (other as SyncStateData).links)) {
            return false;
         } else if (!(this.likedAt == var2.likedAt)) {
            return false;
         } else {
            return this.lastSyncAt == var2.lastSyncAt;
         }
      }
   }

   fun SyncStateData() {
      this(null, null, 0L, 7, null);
   }

   public companion object {
      public fun serializer(): KSerializer<SyncStateData> {
         return SyncStateData.$serializer.INSTANCE as KSerializer<SyncStateData>;
      }
   }
}
