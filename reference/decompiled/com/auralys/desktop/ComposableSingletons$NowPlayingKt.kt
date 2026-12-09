package com.auralys.desktop

import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nNowPlaying.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NowPlaying.kt\ncom/auralys/desktop/ComposableSingletons$NowPlayingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,343:1\n118#2:344\n*S KotlinDebug\n*F\n+ 1 NowPlaying.kt\ncom/auralys/desktop/ComposableSingletons$NowPlayingKt\n*L\n250#1:344\n*E\n"])
internal class `ComposableSingletons$NowPlayingKt` {
   @JvmStatic
   public ComposableSingletons$NowPlayingKt INSTANCE = new ComposableSingletons$NowPlayingKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$1116638857 = ComposableLambdaKt.composableLambdaInstance(
      1116638857, false, ComposableSingletons$NowPlayingKt::lambda_1116638857$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$1764866314 = ComposableLambdaKt.composableLambdaInstance(
      1764866314, false, ComposableSingletons$NowPlayingKt::lambda_1764866314$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-1881873525 = ComposableLambdaKt.composableLambdaInstance(
      -1881873525, false, ComposableSingletons$NowPlayingKt::lambda__1881873525$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-414522195 = ComposableLambdaKt.composableLambdaInstance(
      -414522195, false, ComposableSingletons$NowPlayingKt::lambda__414522195$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;

   fun `getLambda$1116638857$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$1116638857;
   }

   fun `getLambda$1764866314$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$1764866314;
   }

   fun `getLambda$-1881873525$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-1881873525;
   }

   fun `getLambda$-414522195$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-414522195;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1116638857, startOffset = 6015, endOffset = 6042)
   @JvmStatic
   fun `lambda_1116638857$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)112@6022L18:NowPlaying.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1116638857, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$NowPlayingKt.lambda$1116638857.<anonymous> (NowPlaying.kt:112)"
            );
         }

         PlayerDialogsKt.EqualizerDialog(d, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1764866314, startOffset = 6152, endOffset = 6175)
   @JvmStatic
   fun `lambda_1764866314$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)113@6159L14:NowPlaying.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1764866314, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$NowPlayingKt.lambda$1764866314.<anonymous> (NowPlaying.kt:113)"
            );
         }

         PlayerDialogsKt.SleepDialog(d, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -1881873525, startOffset = 6349, endOffset = 6372)
   @JvmStatic
   fun `lambda__1881873525$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)114@6356L14:NowPlaying.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1881873525, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$NowPlayingKt.lambda$-1881873525.<anonymous> (NowPlaying.kt:114)"
            );
         }

         PlayerDialogsKt.SoundDialog(d, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -414522195, startOffset = 13168, endOffset = 13203)
   @JvmStatic
   fun LazyItemScope.`lambda__414522195$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C249@13170L31:NowPlaying.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -414522195, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$NowPlayingKt.lambda$-414522195.<anonymous> (NowPlaying.kt:249)"
            );
         }

         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)150)), `$composer`, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
