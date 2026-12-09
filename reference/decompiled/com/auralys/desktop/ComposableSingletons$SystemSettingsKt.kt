package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function2

// $VF: Class flags could not be determined
internal class `ComposableSingletons$SystemSettingsKt` {
   @JvmStatic
   public ComposableSingletons$SystemSettingsKt INSTANCE = new ComposableSingletons$SystemSettingsKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$1595522744 = ComposableLambdaKt.composableLambdaInstance(
      1595522744, false, ComposableSingletons$SystemSettingsKt::lambda_1595522744$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$1595522744$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$1595522744;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1595522744, startOffset = 1369, endOffset = 1371)
   @JvmStatic
   fun `lambda_1595522744$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:SystemSettings.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1595522744, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$SystemSettingsKt.lambda$1595522744.<anonymous> (SystemSettings.kt:27)"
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
