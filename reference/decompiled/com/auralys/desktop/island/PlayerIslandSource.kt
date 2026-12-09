package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.ComponentsKt
import com.auralys.desktop.LyricsState
import com.auralys.desktop.PlayerController
import com.auralys.desktop.Store
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nIslandHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandHost.kt\ncom/auralys/desktop/island/PlayerIslandSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"])
public class PlayerIslandSource(p: PlayerController) : IslandSource {
   private final val p: PlayerController

   private final val song: SongItem?
      private final get() {
         return this.p.getCurrent();
      }


   public open val hasSong: Boolean
      public open get() {
         return this.getSong() != null;
      }


   public open val songKey: String?
      public open get() {
         val var10000: SongItem = this.getSong();
         return if (var10000 != null) var10000.getId() else null;
      }


   public open val title: String
      public open get() {
         val var10000: SongItem = this.getSong();
         var var1: java.lang.String = if (var10000 != null) var10000.getTitle() else null;
         if (var1 == null) {
            var1 = "";
         }

         return var1;
      }


   public open val artist: String
      public open get() {
         val var10000: SongItem = this.getSong();
         var var3: java.lang.String = if (var10000 != null) ComponentsKt.artistsOf(var10000) else null;
         if (var3 == null) {
            var3 = "";
         }

         return var3;
      }


   public open val coverUrl: String?
      public open get() {
         val var10000: SongItem = this.getSong();
         return if (var10000 != null) var10000.getThumbnail() else null;
      }


   public open val playing: Boolean
      public open get() {
         return this.p.getPlaying();
      }


   public open val durationMs: Long
      public open get() {
         return this.p.getDurationMs();
      }


   public open val lyrics: LyricsState
      public open get() {
         return this.p.getLyrics();
      }


   public open val lyricOffsetMs: Long
      public open get() {
         return this.p.getLyricOffsetMs();
      }


   public open val volume: Float
      public open get() {
         return this.p.getVolume();
      }


   public open val speed: Float
      public open get() {
         return this.p.getSpeed();
      }


   public open val liked: Boolean
      public open get() {
         val var10000: SongItem = this.getSong();
         if (var10000 != null) {
            val var3: java.lang.String = var10000.getId();
            if (var3 != null) {
               return Store.INSTANCE.isLiked(var3);
            }
         }

         return false;
      }


   init {
      this.p = p;
   }

   public override fun positionMs(): Long {
      return this.p.livePosition();
   }
}
