package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object ThumbButtonModel {
   public fun build(s: ThumbState): List<ThumbButtonSpec> {
      val hidden: Boolean = !s.getEnabled();
      val on: Boolean = s.getHasSong();
      val liked: Boolean = s.getLiked() && s.getHasSong();
      return CollectionsKt.listOf(
         new ThumbButtonSpec[]{
            new ThumbButtonSpec(23041, if (liked) "Hapus dari Disukai" else "Suka", if (liked) ThumbIcon.HEART_FILLED else ThumbIcon.HEART_OUTLINE, on, hidden),
            new ThumbButtonSpec(23042, "Sebelumnya", ThumbIcon.PREVIOUS, on, hidden),
            new ThumbButtonSpec(23043, if (s.getPlaying()) "Jeda" else "Putar", if (s.getPlaying()) ThumbIcon.PAUSE else ThumbIcon.PLAY, on, hidden),
            new ThumbButtonSpec(23044, "Berikutnya", ThumbIcon.NEXT, on, hidden)
         }
      );
   }
}
