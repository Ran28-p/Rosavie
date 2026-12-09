package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 0)
public class QueueFile(songs: List<SavedSong> = CollectionsKt.emptyList(), index: Int = -1, positionMs: Long = 0L) {
   public final val songs: List<SavedSong>
   public final val index: Int
   public final val positionMs: Long

   init {
      this.songs = songs;
      this.index = index;
      this.positionMs = positionMs;
   }

   fun QueueFile() {
      this(null, 0, 0L, 7, null);
   }

   public companion object {
      public fun serializer(): KSerializer<QueueFile> {
         return QueueFile.$serializer.INSTANCE as KSerializer<QueueFile>;
      }
   }
}
