package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function2

// $VF: Class flags could not be determined
internal class `ComposableSingletons$OverlayKt` {
   @JvmStatic
   public ComposableSingletons$OverlayKt INSTANCE = new ComposableSingletons$OverlayKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-13295644 = ComposableLambdaKt.composableLambdaInstance(
      -13295644, false, ComposableSingletons$OverlayKt::lambda__13295644$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$-13295644$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-13295644;
   }

   @Composable
   @FunctionKeyMeta(key = -13295644, startOffset = 10389, endOffset = 10391)
   @JvmStatic
   fun `lambda__13295644$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:Overlay.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -13295644, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$OverlayKt.lambda$-13295644.<anonymous> (Overlay.kt:236)"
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
