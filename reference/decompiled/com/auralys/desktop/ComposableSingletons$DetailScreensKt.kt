package com.auralys.desktop

import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nDetailScreens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailScreens.kt\ncom/auralys/desktop/ComposableSingletons$DetailScreensKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,289:1\n118#2:290\n118#2:292\n118#2:294\n52#3:291\n52#3:293\n52#3:295\n*S KotlinDebug\n*F\n+ 1 DetailScreens.kt\ncom/auralys/desktop/ComposableSingletons$DetailScreensKt\n*L\n162#1:290\n228#1:292\n266#1:294\n162#1:291\n228#1:293\n266#1:295\n*E\n"])
internal class `ComposableSingletons$DetailScreensKt` {
   @JvmStatic
   public ComposableSingletons$DetailScreensKt INSTANCE = new ComposableSingletons$DetailScreensKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$292463714 = ComposableLambdaKt.composableLambdaInstance(
      292463714, false, ComposableSingletons$DetailScreensKt::lambda_292463714$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function4<LazyItemScope, Integer, Composer, Integer, Unit> lambda$1969033865 = ComposableLambdaKt.composableLambdaInstance(
      1969033865, false, ComposableSingletons$DetailScreensKt::lambda_1969033865$lambda$0
   ) as (LazyItemScope?, Int?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-374258187 = ComposableLambdaKt.composableLambdaInstance(
      -374258187, false, ComposableSingletons$DetailScreensKt::lambda__374258187$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function4<LazyItemScope, Integer, Composer, Integer, Unit> lambda$-1559055287 = ComposableLambdaKt.composableLambdaInstance(
      -1559055287, false, ComposableSingletons$DetailScreensKt::lambda__1559055287$lambda$0
   ) as (LazyItemScope?, Int?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<LazyItemScope, Composer, Integer, Unit> lambda$-1781617995 = ComposableLambdaKt.composableLambdaInstance(
      -1781617995, false, ComposableSingletons$DetailScreensKt::lambda__1781617995$lambda$0
   ) as (LazyItemScope?, Composer?, Int?) -> Unit;
   @JvmStatic
   private Function4<LazyItemScope, Integer, Composer, Integer, Unit> lambda$1184153802 = ComposableLambdaKt.composableLambdaInstance(
      1184153802, false, ComposableSingletons$DetailScreensKt::lambda_1184153802$lambda$0
   ) as (LazyItemScope?, Int?, Composer?, Int?) -> Unit;

   fun `getLambda$292463714$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$292463714;
   }

   fun `getLambda$1969033865$AuralysDesktop_app`(): (LazyItemScope?, Int?, Composer?, Int?) -> Unit {
      return lambda$1969033865;
   }

   fun `getLambda$-374258187$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-374258187;
   }

   fun `getLambda$-1559055287$AuralysDesktop_app`(): (LazyItemScope?, Int?, Composer?, Int?) -> Unit {
      return lambda$-1559055287;
   }

   fun `getLambda$-1781617995$AuralysDesktop_app`(): (LazyItemScope?, Composer?, Int?) -> Unit {
      return lambda$-1781617995;
   }

   fun `getLambda$1184153802$AuralysDesktop_app`(): (LazyItemScope?, Int?, Composer?, Int?) -> Unit {
      return lambda$1184153802;
   }

   @Composable
   @FunctionKeyMeta(key = 292463714, startOffset = 2014, endOffset = 2016)
   @JvmStatic
   fun `lambda_292463714$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:DetailScreens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               292463714, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DetailScreensKt.lambda$292463714.<anonymous> (DetailScreens.kt:43)"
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
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1969033865, startOffset = 8200, endOffset = 8265)
   @JvmStatic
   fun LazyItemScope.`lambda_1969033865$lambda$0`(it: Int, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(it)161@8202L61:DetailScreens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 129) != 128, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1969033865, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DetailScreensKt.lambda$1969033865.<anonymous> (DetailScreens.kt:161)"
            );
         }

         ComponentsKt.SongListHeader(
            PaddingKt.padding-VpY3zN4$default(
               Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
            ),
            false,
            `$composer`,
            0,
            2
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
   @FunctionKeyMeta(key = -374258187, startOffset = 10616, endOffset = 10618)
   @JvmStatic
   fun `lambda__374258187$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:DetailScreens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -374258187, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DetailScreensKt.lambda$-374258187.<anonymous> (DetailScreens.kt:209)"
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
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -1559055287, startOffset = 11564, endOffset = 11629)
   @JvmStatic
   fun LazyItemScope.`lambda__1559055287$lambda$0`(it: Int, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(it)227@11566L61:DetailScreens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 129) != 128, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1559055287, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DetailScreensKt.lambda$-1559055287.<anonymous> (DetailScreens.kt:227)"
            );
         }

         ComponentsKt.SongListHeader(
            PaddingKt.padding-VpY3zN4$default(
               Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
            ),
            false,
            `$composer`,
            0,
            2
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
   @FunctionKeyMeta(key = -1781617995, startOffset = 13358, endOffset = 13448)
   @JvmStatic
   fun LazyItemScope.`lambda__1781617995$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C263@13360L86:DetailScreens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1781617995, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DetailScreensKt.lambda$-1781617995.<anonymous> (DetailScreens.kt:263)"
            );
         }

         ScreensKt.Empty("Playlist masih kosong", "Pilih ⋯ pada lagu mana pun, lalu Tambah ke playlist.", null, `$composer`, 54, 4);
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
   @FunctionKeyMeta(key = 1184153802, startOffset = 13491, endOffset = 13556)
   @JvmStatic
   fun LazyItemScope.`lambda_1184153802$lambda$0`(it: Int, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "CN(it)265@13493L61:DetailScreens.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 129) != 128, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1184153802, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DetailScreensKt.lambda$1184153802.<anonymous> (DetailScreens.kt:265)"
            );
         }

         ComponentsKt.SongListHeader(
            PaddingKt.padding-VpY3zN4$default(
               Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
            ),
            false,
            `$composer`,
            0,
            2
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
