package com.auralys.desktop

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
private class OldSettings(skin: String = "PAPER", volume: Float = 0.8F) {
   public final val skin: String
   public final val volume: Float

   init {
      this.skin = skin;
      this.volume = volume;
   }

   fun OldSettings() {
      this(null, 0.0F, 3, null);
   }

   public companion object {
      public fun serializer(): KSerializer<OldSettings> {
         return OldSettings.$serializer.INSTANCE as KSerializer<OldSettings>;
      }
   }
}
