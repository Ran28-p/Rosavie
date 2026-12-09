package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function3

// $VF: Class flags could not be determined
internal class `ComposableSingletons$PaletteKt` {
   @JvmStatic
   public ComposableSingletons$PaletteKt INSTANCE = new ComposableSingletons$PaletteKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-566384233 = ComposableLambdaKt.composableLambdaInstance(
      -566384233, false, ComposableSingletons$PaletteKt::lambda__566384233$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-401644892 = ComposableLambdaKt.composableLambdaInstance(
      -401644892, false, ComposableSingletons$PaletteKt::lambda__401644892$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-1354846525 = ComposableLambdaKt.composableLambdaInstance(
      -1354846525, false, ComposableSingletons$PaletteKt::lambda__1354846525$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$1986919138 = ComposableLambdaKt.composableLambdaInstance(
      1986919138, false, ComposableSingletons$PaletteKt::lambda_1986919138$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-390085521 = ComposableLambdaKt.composableLambdaInstance(
      -390085521, false, ComposableSingletons$PaletteKt::lambda__390085521$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;

   fun `getLambda$-566384233$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-566384233;
   }

   fun `getLambda$-401644892$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-401644892;
   }

   fun `getLambda$-1354846525$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-1354846525;
   }

   fun `getLambda$1986919138$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$1986919138;
   }

   fun `getLambda$-390085521$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-390085521;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -566384233, startOffset = 4833, endOffset = 4870)
   @JvmStatic
   fun `lambda__566384233$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)111@4846L22:Palette.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -566384233, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$PaletteKt.lambda$-566384233.<anonymous> (Palette.kt:111)"
            );
         }

         PaletteKt.PaletteDialog(dismiss, `$composer`, 14 and `$dirty`);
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
   @FunctionKeyMeta(key = -401644892, startOffset = 7210, endOffset = 7233)
   @JvmStatic
   fun `lambda__401644892$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)156@7217L14:Palette.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -401644892, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$PaletteKt.lambda$-401644892.<anonymous> (Palette.kt:156)"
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
   @FunctionKeyMeta(key = -1354846525, startOffset = 7292, endOffset = 7319)
   @JvmStatic
   fun `lambda__1354846525$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)157@7299L18:Palette.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1354846525, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$PaletteKt.lambda$-1354846525.<anonymous> (Palette.kt:157)"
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
   @FunctionKeyMeta(key = 1986919138, startOffset = 7378, endOffset = 7401)
   @JvmStatic
   fun `lambda_1986919138$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)158@7385L14:Palette.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1986919138, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$PaletteKt.lambda$1986919138.<anonymous> (Palette.kt:158)"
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
   @FunctionKeyMeta(key = -390085521, startOffset = 7637, endOffset = 7664)
   @JvmStatic
   fun `lambda__390085521$lambda$0`(d: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(d)160@7644L18:Palette.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(d)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -390085521, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$PaletteKt.lambda$-390085521.<anonymous> (Palette.kt:160)"
            );
         }

         ExtrasKt.ShortcutsDialog(d, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
