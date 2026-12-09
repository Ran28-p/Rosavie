package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.LyricsState

@StabilityInferred(parameters = 0)
internal class FakeSource(clock: () -> Long) : IslandSource {
   private final val clock: () -> Long

   public final var has: Boolean
      internal set

   public final var key: String?
      internal set

   public final var ttl: String
      internal set

   public final var art: String
      internal set

   public final var url: String?
      internal set

   public final var isPlaying: Boolean
      internal set

   public final var dur: Long
      internal set

   public final var lyr: LyricsState
      internal set

   public final var offset: Long
      internal set

   public final var vol: Float
      internal set

   public final var likedNow: Boolean
      internal set

   private final var posAt: Long
   private final var stamp: Long

   public open val hasSong: Boolean
      public open get() {
         return this.has;
      }


   public open val songKey: String?
      public open get() {
         return this.key;
      }


   public open val title: String
      public open get() {
         return this.ttl;
      }


   public open val artist: String
      public open get() {
         return this.art;
      }


   public open val coverUrl: String?
      public open get() {
         return this.url;
      }


   public open val playing: Boolean
      public open get() {
         return this.isPlaying;
      }


   public open val durationMs: Long
      public open get() {
         return this.dur;
      }


   public open val lyrics: LyricsState
      public open get() {
         return this.lyr;
      }


   public open val lyricOffsetMs: Long
      public open get() {
         return this.offset;
      }


   public open val volume: Float
      public open get() {
         return this.vol;
      }


   public open val liked: Boolean
      public open get() {
         return this.likedNow;
      }


   init {
      this.clock = clock;
      this.has = true;
      this.key = "lagu-1";
      this.ttl = "Langit Kertas";
      this.art = "Mawar Senja";
      this.isPlaying = true;
      this.dur = 214000L;
      this.lyr = LyricsState.None.INSTANCE;
      this.vol = 0.7F;
      this.stamp = (this.clock.invoke() as java.lang.Number).longValue();
   }

   public override fun positionMs(): Long {
      return if (this.isPlaying)
         RangesKt.coerceAtMost(this.posAt + ((this.clock.invoke() as java.lang.Number).longValue() - this.stamp), this.dur)
         else
         this.posAt;
   }

   public fun seek(ms: Long) {
      this.posAt = ms;
      this.stamp = (this.clock.invoke() as java.lang.Number).longValue();
   }

   public fun playNow(p: Boolean) {
      this.posAt = this.positionMs();
      this.stamp = (this.clock.invoke() as java.lang.Number).longValue();
      this.isPlaying = p;
   }
}
