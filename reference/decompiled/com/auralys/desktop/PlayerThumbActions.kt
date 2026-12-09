package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/PlayerThumbActions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,516:1\n1#2:517\n*E\n"])
public class PlayerThumbActions(player: PlayerController) : ThumbActions {
   private final val player: PlayerController
   private final val base: ControllerActions

   init {
      this.player = player;
      this.base = new ControllerActions(this.player);
   }

   public override fun like() {
      val var10000: SongItem = this.player.getCurrent();
      if (var10000 != null) {
         Store.INSTANCE.toggleLike(var10000);
      }
   }

   public override fun previous() {
      this.base.previous();
   }

   public override fun playPause() {
      this.base.playPause();
   }

   public override fun next() {
      this.base.next();
   }
}
