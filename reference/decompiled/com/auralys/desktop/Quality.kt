package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object Quality {
   public final val level: Int
      public final get() {
         return Store.INSTANCE.getSettings().getPerf();
      }


   public final val backdropBlur: Boolean
      public final get() {
         return this.getLevel() == 0 && Store.INSTANCE.getSettings().getGlassFull();
      }


   public final val coverBlur: Boolean
      public final get() {
         return this.getLevel() == 0;
      }


   public final val lyricBlur: Boolean
      public final get() {
         return this.getLevel() == 0 && Store.INSTANCE.getSettings().getLyricsBlur();
      }


   public final val endless: Boolean
      public final get() {
         return this.getLevel() < 2 && Store.INSTANCE.getSettings().getAnimations();
      }

}
