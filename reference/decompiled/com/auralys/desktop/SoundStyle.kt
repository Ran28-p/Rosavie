package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class SoundStyle(label: String, note: String, speed: Float, reverb: Float, lofi: Boolean = false, spatial: Boolean = false) {
   NORMAL("Normal", "Suara asli", 1.0F, 0.0F, false, false, 48, null),
   SPED_UP("Sped up", "Lebih cepat dan tinggi, 1.25x", 1.25F, 0.0F, false, false, 48, null),
   SLOWED_REVERB("Slowed + reverb", "Lebih pelan dan menggema, 0.85x", 0.85F, 1.0F, false, false, 48, null),
   NIGHTCORE("Nightcore", "Cepat sekali, 1.4x", 1.4F, 0.0F, false, false, 48, null),
   LOFI("Lo-fi", "Hangat, redup, sedikit gema", 0.94F, 0.45F, true, false, 32, null),
   SPATIAL("8D", "Suara berputar di sekeliling kepala", 1.0F, 0.35F, false, true, 16, null),
   CONCERT("Konser", "Gema ruangan besar", 1.0F, 0.75F, false, false, 48, null)
   public final val label: String
   public final val note: String
   public final val speed: Float
   public final val reverb: Float
   public final val lofi: Boolean
   public final val spatial: Boolean

   init {
      this.label = label;
      this.note = note;
      this.speed = speed;
      this.reverb = reverb;
      this.lofi = lofi;
      this.spatial = spatial;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<SoundStyle> {
      return $ENTRIES;
   }
}
