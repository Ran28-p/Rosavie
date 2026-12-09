package com.auralys.desktop.island

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nIslandUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandUi.kt\ncom/auralys/desktop/island/ComposableSingletons$IslandUiKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,972:1\n118#2:973\n118#2:974\n*S KotlinDebug\n*F\n+ 1 IslandUi.kt\ncom/auralys/desktop/island/ComposableSingletons$IslandUiKt\n*L\n691#1:973\n695#1:974\n*E\n"])
internal class `ComposableSingletons$IslandUiKt` {
   @JvmStatic
   public ComposableSingletons$IslandUiKt INSTANCE = new ComposableSingletons$IslandUiKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$1815118450 = ComposableLambdaKt.composableLambdaInstance(
      1815118450, false, ComposableSingletons$IslandUiKt::lambda_1815118450$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-2145502295 = ComposableLambdaKt.composableLambdaInstance(
      -2145502295, false, ComposableSingletons$IslandUiKt::lambda__2145502295$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$1815118450$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$1815118450;
   }

   fun `getLambda$-2145502295$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-2145502295;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1815118450, startOffset = 37189, endOffset = 37260)
   @JvmStatic
   fun `lambda_1815118450$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C690@37191L67:IslandUi.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1815118450, `$changed`, -1, "com.auralys.desktop.island.ComposableSingletons$IslandUiKt.lambda$1815118450.<anonymous> (IslandUi.kt:690)"
            );
         }

         IslandIconsKt.IslandIconView-raHPLZ4(
            IslandIcon.NEXT, IslandType.INSTANCE.getInk-0d7_KjU(), Dp.constructor-impl((float)28), null, false, true, `$composer`, 196998, 24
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
   @FunctionKeyMeta(key = -2145502295, startOffset = 37402, endOffset = 37460)
   @JvmStatic
   fun `lambda__2145502295$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C694@37404L54:IslandUi.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -2145502295, `$changed`, -1, "com.auralys.desktop.island.ComposableSingletons$IslandUiKt.lambda$-2145502295.<anonymous> (IslandUi.kt:694)"
            );
         }

         IslandIconsKt.IslandIconView-raHPLZ4(
            IslandIcon.NEXT, IslandType.INSTANCE.getInk-0d7_KjU(), Dp.constructor-impl((float)28), null, false, false, `$composer`, 390, 56
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
