package com.auralys.desktop.sync

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3

// $VF: Class flags could not be determined
internal class `ComposableSingletons$SyncDialogKt` {
   @JvmStatic
   public ComposableSingletons$SyncDialogKt INSTANCE = new ComposableSingletons$SyncDialogKt();
   @JvmStatic
   private Function3<Function0<Unit>, Composer, Integer, Unit> lambda$996169581 = ComposableLambdaKt.composableLambdaInstance(
      996169581, false, ComposableSingletons$SyncDialogKt::lambda_996169581$lambda$0
   ) as ((() -> Unit)?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-29712482 = ComposableLambdaKt.composableLambdaInstance(
      -29712482, false, ComposableSingletons$SyncDialogKt::lambda__29712482$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$996169581$AuralysDesktop_app`(): ((() -> Unit)?, Composer?, Int?) -> Unit {
      return lambda$996169581;
   }

   fun `getLambda$-29712482$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-29712482;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 996169581, startOffset = 2032, endOffset = 2066)
   @JvmStatic
   fun `lambda_996169581$lambda$0`(dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(dismiss)48@2045L19:SyncDialog.kt#ejie6d");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
      }

      if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               996169581, `$dirty`, -1, "com.auralys.desktop.sync.ComposableSingletons$SyncDialogKt.lambda$996169581.<anonymous> (SyncDialog.kt:48)"
            );
         }

         SyncDialogKt.SyncDialog(dismiss, `$composer`, 14 and `$dirty`);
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
   @FunctionKeyMeta(key = -29712482, startOffset = 5536, endOffset = 5539)
   @JvmStatic
   fun `lambda__29712482$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:SyncDialog.kt#ejie6d");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -29712482, `$changed`, -1, "com.auralys.desktop.sync.ComposableSingletons$SyncDialogKt.lambda$-29712482.<anonymous> (SyncDialog.kt:107)"
            );
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
