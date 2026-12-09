package com.auralys.desktop.island

import com.auralys.desktop.LyricsState

public interface IslandSource {
   public val hasSong: Boolean
   public val songKey: String?
   public val title: String
   public val artist: String
   public val coverUrl: String?
   public val playing: Boolean
   public val durationMs: Long
   public val lyrics: LyricsState
   public val lyricOffsetMs: Long
   public val volume: Float

   public open val speed: Float
      public open get() {
         return 1.0F;
      }


   public open val liked: Boolean
      public open get() {
         return false;
      }


   public abstract fun positionMs(): Long {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @Deprecated
      @JvmStatic
      fun getSpeed(`$this`: IslandSource): Float {
         return IslandSource.access$getSpeed$jd(`$this`);
      }

      @Deprecated
      @JvmStatic
      fun getLiked(`$this`: IslandSource): Boolean {
         return IslandSource.access$getLiked$jd(`$this`);
      }
   }
}
