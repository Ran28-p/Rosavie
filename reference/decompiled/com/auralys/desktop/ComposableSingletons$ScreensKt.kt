package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function3

// $VF: Class flags could not be determined
internal class `ComposableSingletons$ScreensKt` {
   @JvmStatic
   public ComposableSingletons$ScreensKt INSTANCE = new ComposableSingletons$ScreensKt();
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$42626543 = ComposableLambdaKt.composableLambdaInstance(
      42626543, false, ComposableSingletons$ScreensKt::lambda_42626543$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$247584308 = ComposableLambdaKt.composableLambdaInstance(
      247584308, false, ComposableSingletons$ScreensKt::lambda_247584308$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-991250697 = ComposableLambdaKt.composableLambdaInstance(
      -991250697, false, ComposableSingletons$ScreensKt::lambda__991250697$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-465999813 = ComposableLambdaKt.composableLambdaInstance(
      -465999813, false, ComposableSingletons$ScreensKt::lambda__465999813$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;

   fun `getLambda$42626543$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$42626543;
   }

   fun `getLambda$247584308$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$247584308;
   }

   fun `getLambda$-991250697$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-991250697;
   }

   fun `getLambda$-465999813$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-465999813;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 42626543, startOffset = 10066, endOffset = 10140)
   @JvmStatic
   fun LazyItemScope.`lambda_42626543$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C243@10068L70:Screens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               42626543, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$ScreensKt.lambda$42626543.<anonymous> (Screens.kt:243)"
            );
         }

         ComponentsKt.PageHeader(
            if (Store.INSTANCE.getSettings().getShowGreeting()) ScreensKt.access$greeting() else "Beranda", null, null, null, `$composer`, 0, 14
         );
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
   @FunctionKeyMeta(key = 247584308, startOffset = 10185, endOffset = 10201)
   @JvmStatic
   fun LazyItemScope.`lambda_247584308$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C244@10187L12:Screens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               247584308, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$ScreensKt.lambda$247584308.<anonymous> (Screens.kt:244)"
            );
         }

         ScreensKt.StreakCard(`$composer`, 0);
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
   @FunctionKeyMeta(key = -991250697, startOffset = 10544, endOffset = 10564)
   @JvmStatic
   fun LazyItemScope.`lambda__991250697$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C250@10546L16:Screens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -991250697, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$ScreensKt.lambda$-991250697.<anonymous> (Screens.kt:250)"
            );
         }

         ScreensKt.ShelfSkeletons(`$composer`, 0);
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
   @FunctionKeyMeta(key = -465999813, startOffset = 13457, endOffset = 13483)
   @JvmStatic
   fun LazyItemScope.`lambda__465999813$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C308@13459L22:Screens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -465999813, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$ScreensKt.lambda$-465999813.<anonymous> (Screens.kt:308)"
            );
         }

         ComponentsKt.PageHeader("Jelajahi", null, null, null, `$composer`, 6, 14);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
