package com.auralys.desktop.island

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.window.FrameWindowScope
import kotlin.jvm.functions.Function3

// $VF: Class flags could not be determined
internal class `ComposableSingletons$IslandLiveTestKt` {
   @JvmStatic
   public ComposableSingletons$IslandLiveTestKt INSTANCE = new ComposableSingletons$IslandLiveTestKt();
   @JvmStatic
   private Function3<FrameWindowScope, Composer, Integer, Unit> lambda$206882729 = ComposableLambdaKt.composableLambdaInstance(
      206882729, false, ComposableSingletons$IslandLiveTestKt::lambda_206882729$lambda$0
   ) as (FrameWindowScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<FrameWindowScope, Composer, Integer, Unit> lambda$361213797 = ComposableLambdaKt.composableLambdaInstance(
      361213797, false, ComposableSingletons$IslandLiveTestKt::lambda_361213797$lambda$0
   ) as (FrameWindowScope?, Composer?, Int?) -> Unit;

   fun `getLambda$206882729$AuralysDesktop_app`(): (FrameWindowScope?, Composer?, Int?) -> Unit {
      return lambda$206882729;
   }

   fun `getLambda$361213797$AuralysDesktop_app`(): (FrameWindowScope?, Composer?, Int?) -> Unit {
      return lambda$361213797;
   }

   @Composable
   @FunctionKeyMeta(key = 206882729, startOffset = 7183, endOffset = 7186)
   @JvmStatic
   fun FrameWindowScope.`lambda_206882729$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:IslandLiveTest.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               206882729,
               `$changed`,
               -1,
               "com.auralys.desktop.island.ComposableSingletons$IslandLiveTestKt.lambda$206882729.<anonymous> (IslandLiveTest.kt:129)"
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

   @Composable
   @FunctionKeyMeta(key = 361213797, startOffset = 9274, endOffset = 9277)
   @JvmStatic
   fun FrameWindowScope.`lambda_361213797$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:IslandLiveTest.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               361213797,
               `$changed`,
               -1,
               "com.auralys.desktop.island.ComposableSingletons$IslandLiveTestKt.lambda$361213797.<anonymous> (IslandLiveTest.kt:166)"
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
