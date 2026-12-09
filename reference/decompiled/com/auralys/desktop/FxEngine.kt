package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Engine.Callbacks
import java.io.File
import javafx.application.Platform
import javafx.beans.value.ObservableValue
import javafx.scene.media.Media
import javafx.scene.media.MediaException
import javafx.scene.media.MediaPlayer
import javafx.util.Duration
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nAudio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Audio.kt\ncom/auralys/desktop/FxEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,480:1\n1#2:481\n*E\n"])
public class FxEngine {
   private final var player: MediaPlayer?

   private fun fx(block: () -> Unit) {
      val var2: FxEngine = this;

      try {
         var var6: FxEngine = var2;
         Platform.startup(FxEngine::fx$lambda$0$0);
         var6 = (FxEngine)Result.constructor-impl(Unit.INSTANCE);
      } catch (var5: java.lang.Throwable) {
         val `$this$fx_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      Platform.setImplicitExit(false);
      Platform.runLater(FxEngine::fx$lambda$1);
   }

   public fun load(file: File, volume: Double, rate: Double, cb: Callbacks) {
      this.fx(FxEngine::load$lambda$0);
   }

   public fun play() {
      this.fx(FxEngine::play$lambda$0);
   }

   public fun pause() {
      this.fx(FxEngine::pause$lambda$0);
   }

   public fun seek(ms: Long) {
      this.fx(FxEngine::seek$lambda$0);
   }

   public fun setVolume(v: Double) {
      this.fx(FxEngine::setVolume$lambda$0);
   }

   public fun setRate(r: Double) {
      this.fx(FxEngine::setRate$lambda$0);
   }

   public fun stop() {
      this.fx(FxEngine::stop$lambda$0);
   }

   @JvmStatic
   fun `fx$lambda$0$0`() {
   }

   @JvmStatic
   fun `fx$lambda$1`(`$block`: Function0) {
      try {
         `$block`.invoke();
      } catch (var2: Exception) {
      }
   }

   @JvmStatic
   fun `load$lambda$0$0`(`$cb`: Engine.Callbacks, `$mp`: MediaPlayer) {
      `$cb`.getOnReady().invoke((long)`$mp`.getTotalDuration().toMillis());
      `$mp`.play();
   }

   @JvmStatic
   fun `load$lambda$0$1`(`$cb`: Engine.Callbacks) {
      `$cb`.getOnPlaying().invoke(true);
   }

   @JvmStatic
   fun `load$lambda$0$2`(`$cb`: Engine.Callbacks) {
      `$cb`.getOnPlaying().invoke(false);
   }

   @JvmStatic
   fun `load$lambda$0$3`(`$cb`: Engine.Callbacks) {
      `$cb`.getOnPlaying().invoke(false);
      `$cb`.getOnEnd().invoke();
   }

   @JvmStatic
   fun `load$lambda$0$4`(`$cb`: Engine.Callbacks, `$mp`: MediaPlayer) {
      var var2: java.lang.String;
      var var10000: Function1;
      label11: {
         var10000 = `$cb`.getOnError();
         val var10001: MediaException = `$mp`.getError();
         if (var10001 != null) {
            var2 = var10001.getMessage();
            if (var2 != null) {
               break label11;
            }
         }

         var2 = "Gagal memutar audio";
      }

      var10000.invoke(var2);
   }

   @JvmStatic
   fun `load$lambda$0$5`(`$cb`: Engine.Callbacks, var1: ObservableValue, var2: Duration, t: Duration): Unit {
      `$cb`.getOnTime().invoke((long)t.toMillis());
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `load$lambda$0$6`(`$tmp0`: Function3, p0: ObservableValue, p1: Any, p2: Any) {
      `$tmp0`.invoke(p0, p1, p2);
   }

   @JvmStatic
   fun `load$lambda$0`(`$file`: File, `this$0`: FxEngine, `$volume`: Double, `$rate`: Double, `$cb`: Engine.Callbacks): Unit {
      try {
         val e: MediaPlayer = new MediaPlayer(new Media(`$file`.toURI().toString()));
         `this$0`.player = e;
         e.setVolume(RangesKt.coerceIn(`$volume`, 0.0, 1.0));
         e.setRate(`$rate`);
         e.setOnReady(FxEngine::load$lambda$0$0);
         e.setOnPlaying(FxEngine::load$lambda$0$1);
         e.setOnPaused(FxEngine::load$lambda$0$2);
         e.setOnEndOfMedia(FxEngine::load$lambda$0$3);
         e.setOnError(FxEngine::load$lambda$0$4);
         e.currentTimeProperty().addListener(FxEngine::load$lambda$0$6);
      } catch (var8: Exception) {
         val var10000: Function1 = `$cb`.getOnError();
         var var10001: java.lang.String = var8.getMessage();
         if (var10001 == null) {
            var10001 = "Gagal memutar audio";
         }

         var10000.invoke(var10001);
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `play$lambda$0`(`this$0`: FxEngine): Unit {
      if (`this$0`.player != null) {
         `this$0`.player.play();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `pause$lambda$0`(`this$0`: FxEngine): Unit {
      if (`this$0`.player != null) {
         `this$0`.player.pause();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `seek$lambda$0`(`this$0`: FxEngine, `$ms`: Long): Unit {
      if (`this$0`.player != null) {
         `this$0`.player.seek(Duration.millis((double)`$ms`));
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `setVolume$lambda$0`(`this$0`: FxEngine, `$v`: Double): Unit {
      if (`this$0`.player != null) {
         `this$0`.player.setVolume(RangesKt.coerceIn(`$v`, 0.0, 1.0));
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `setRate$lambda$0`(`this$0`: FxEngine, `$r`: Double): Unit {
      if (`this$0`.player != null) {
         `this$0`.player.setRate(`$r`);
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `stop$lambda$0`(`this$0`: FxEngine): Unit {
      if (`this$0`.player != null) {
         `this$0`.player.dispose();
      }

      `this$0`.player = null;
      return Unit.INSTANCE;
   }
}
