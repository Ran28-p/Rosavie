package com.auralys.desktop

import androidx.compose.runtime.DisposableEffectResult
import javafx.animation.AnimationTimer
import javafx.application.Platform
import javafx.scene.media.MediaPlayer
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef

@SourceDebugExtension(["SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 About.kt\ncom/auralys/desktop/AboutKt\n*L\n1#1,776:1\n182#2,6:777\n*E\n"])
public class `AboutKt$BannerVideo$lambda$11$0$$inlined$onDispose$2` : DisposableEffectResult {
   fun `AboutKt$BannerVideo$lambda$11$0$$inlined$onDispose$2`(var1: ObjectRef, var2: ObjectRef) {
      this.$player$inlined = var1;
      this.$timer$inlined = var2;
   }

   public open fun dispose() {
      if (System.getenv("AURALYS_DEBUG_VIDEO") == "1") {
         System.out.println("[banner] disposing, had player=${this.$player$inlined.element != null}");
      }

      Platform.runLater(new Runnable(this.$timer$inlined, this.$player$inlined) {
         {
            this.$timer = `$timer`;
            this.$player = `$player`;
         }

         @Override
         public final void run() {
            val var10000: AnimationTimer = this.$timer.element as AnimationTimer;
            if (this.$timer.element as AnimationTimer != null) {
               var10000.stop();
            }

            val var1: MediaPlayer = this.$player.element as MediaPlayer;
            if (this.$player.element as MediaPlayer != null) {
               var1.dispose();
            }
         }
      });
   }
}
