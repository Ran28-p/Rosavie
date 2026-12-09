package com.auralys.desktop

import androidx.compose.foundation.layout.PaddingKt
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
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nStatsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatsScreen.kt\ncom/auralys/desktop/ComposableSingletons$StatsScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,202:1\n118#2:203\n118#2:204\n118#2:205\n118#2:206\n118#2:207\n*S KotlinDebug\n*F\n+ 1 StatsScreen.kt\ncom/auralys/desktop/ComposableSingletons$StatsScreenKt\n*L\n59#1:203\n95#1:204\n96#1:205\n106#1:206\n107#1:207\n*E\n"])
internal class `ComposableSingletons$StatsScreenKt` {
   @JvmStatic
   public ComposableSingletons$StatsScreenKt INSTANCE = new ComposableSingletons$StatsScreenKt();
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$1862312185 = ComposableLambdaKt.composableLambdaInstance(
      1862312185, false, ComposableSingletons$StatsScreenKt::lambda_1862312185$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$1525193684 = ComposableLambdaKt.composableLambdaInstance(
      1525193684, false, ComposableSingletons$StatsScreenKt::lambda_1525193684$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-334968756 = ComposableLambdaKt.composableLambdaInstance(
      -334968756, false, ComposableSingletons$StatsScreenKt::lambda__334968756$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$1459216589 = ComposableLambdaKt.composableLambdaInstance(
      1459216589, false, ComposableSingletons$StatsScreenKt::lambda_1459216589$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-1041565362 = ComposableLambdaKt.composableLambdaInstance(
      -1041565362, false, ComposableSingletons$StatsScreenKt::lambda__1041565362$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;

   fun `getLambda$1862312185$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$1862312185;
   }

   fun `getLambda$1525193684$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$1525193684;
   }

   fun `getLambda$-334968756$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-334968756;
   }

   fun `getLambda$1459216589$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$1459216589;
   }

   fun `getLambda$-1041565362$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-1041565362;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1862312185, startOffset = 2480, endOffset = 2507)
   @JvmStatic
   fun LazyItemScope.`lambda_1862312185$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C55@2482L23:StatsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1862312185, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$StatsScreenKt.lambda$1862312185.<anonymous> (StatsScreen.kt:55)"
            );
         }

         ComponentsKt.PageHeader("Statistik", null, null, null, `$composer`, 6, 14);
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
   @FunctionKeyMeta(key = 1525193684, startOffset = 2707, endOffset = 2778)
   @JvmStatic
   fun LazyItemScope.`lambda_1525193684$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C58@2709L67:StatsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1525193684, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$StatsScreenKt.lambda$1525193684.<anonymous> (StatsScreen.kt:58)"
            );
         }

         StreakKt.StreakPanel(
            PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)8)), `$composer`, 0, 0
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
   @FunctionKeyMeta(key = -334968756, startOffset = 3633, endOffset = 3752)
   @JvmStatic
   fun LazyItemScope.`lambda__334968756$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C74@3635L115:StatsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -334968756, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$StatsScreenKt.lambda$-334968756.<anonymous> (StatsScreen.kt:74)"
            );
         }

         ScreensKt.Empty("Belum ada data", "Dengarkan beberapa lagu dulu. Statistik muncul setelah lagu diputar sedikitnya 20 detik.", null, `$composer`, 54, 4);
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
   @FunctionKeyMeta(key = 1459216589, startOffset = 4740, endOffset = 4878)
   @JvmStatic
   fun LazyItemScope.`lambda_1459216589$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C94@4758L60,95@4835L29:StatsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1459216589, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$StatsScreenKt.lambda$1459216589.<anonymous> (StatsScreen.kt:94)"
            );
         }

         ComponentsKt.SectionHeader(
            "Lagu teratas",
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)28), 0.0F, 0.0F, 13, null),
            null,
            `$composer`,
            54,
            4
         );
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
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
   @FunctionKeyMeta(key = -1041565362, startOffset = 5266, endOffset = 5405)
   @JvmStatic
   fun LazyItemScope.`lambda__1041565362$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C105@5284L61,106@5362L29:StatsScreen.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1041565362, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$StatsScreenKt.lambda$-1041565362.<anonymous> (StatsScreen.kt:105)"
            );
         }

         ComponentsKt.SectionHeader(
            "Artis teratas",
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)28), 0.0F, 0.0F, 13, null),
            null,
            `$composer`,
            54,
            4
         );
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
