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
@SourceDebugExtension(["SMAP\nRecap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recap.kt\ncom/auralys/desktop/ComposableSingletons$RecapKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,405:1\n118#2:406\n118#2:407\n118#2:408\n118#2:409\n*S KotlinDebug\n*F\n+ 1 Recap.kt\ncom/auralys/desktop/ComposableSingletons$RecapKt\n*L\n114#1:406\n115#1:407\n126#1:408\n127#1:409\n*E\n"])
internal class `ComposableSingletons$RecapKt` {
   @JvmStatic
   public ComposableSingletons$RecapKt INSTANCE = new ComposableSingletons$RecapKt();
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$976368288 = ComposableLambdaKt.composableLambdaInstance(
      976368288, false, ComposableSingletons$RecapKt::lambda_976368288$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$91584701 = ComposableLambdaKt.composableLambdaInstance(
      91584701, false, ComposableSingletons$RecapKt::lambda_91584701$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-2144659176 = ComposableLambdaKt.composableLambdaInstance(
      -2144659176, false, ComposableSingletons$RecapKt::lambda__2144659176$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;

   fun `getLambda$976368288$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$976368288;
   }

   fun `getLambda$91584701$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$91584701;
   }

   fun `getLambda$-2144659176$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-2144659176;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 976368288, startOffset = 5167, endOffset = 5276)
   @JvmStatic
   fun LazyItemScope.`lambda_976368288$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C108@5169L105:Recap.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               976368288, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$RecapKt.lambda$976368288.<anonymous> (Recap.kt:108)"
            );
         }

         ScreensKt.Empty("Belum ada yang bisa direkap", "Dengarkan beberapa lagu dulu. Recap muncul dari riwayat dengarmu.", null, `$composer`, 54, 4);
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
   @FunctionKeyMeta(key = 91584701, startOffset = 5456, endOffset = 5582)
   @JvmStatic
   fun LazyItemScope.`lambda_91584701$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C113@5470L60,114@5543L29:Recap.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(91584701, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$RecapKt.lambda$91584701.<anonymous> (Recap.kt:113)");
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
   @FunctionKeyMeta(key = -2144659176, startOffset = 6094, endOffset = 6233)
   @JvmStatic
   fun LazyItemScope.`lambda__2144659176$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C125@6112L61,126@6190L29:Recap.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -2144659176, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$RecapKt.lambda$-2144659176.<anonymous> (Recap.kt:125)"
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
