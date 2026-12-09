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
internal class `ComposableSingletons$AboutKt` {
   @JvmStatic
   public ComposableSingletons$AboutKt INSTANCE = new ComposableSingletons$AboutKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$-156305212 = ComposableLambdaKt.composableLambdaInstance(
      -156305212, false, ComposableSingletons$AboutKt::lambda__156305212$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$791012088 = ComposableLambdaKt.composableLambdaInstance(
      791012088, false, ComposableSingletons$AboutKt::lambda_791012088$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;

   fun `getLambda$-156305212$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$-156305212;
   }

   fun `getLambda$791012088$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$791012088;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -156305212, startOffset = 15148, endOffset = 15185)
   @JvmStatic
   fun `lambda__156305212$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)293@15161L22:About.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -156305212, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$AboutKt.lambda$-156305212.<anonymous> (About.kt:293)"
            );
         }

         AboutKt.SupportDialog(dismiss, `$composer`, 14 and `$dirty`);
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
   @FunctionKeyMeta(key = 791012088, startOffset = 16163, endOffset = 16202)
   @JvmStatic
   fun `lambda_791012088$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)313@16176L24:About.kt#31dvcs");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(791012088, `$dirty`, -1, "com.auralys.desktop.ComposableSingletons$AboutKt.lambda$791012088.<anonymous> (About.kt:313)");
         }

         AboutKt.ChangelogDialog(dismiss, `$composer`, 14 and `$dirty`);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
