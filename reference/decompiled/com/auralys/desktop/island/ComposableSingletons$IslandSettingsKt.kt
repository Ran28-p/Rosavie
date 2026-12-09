package com.auralys.desktop.island

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import com.auralys.desktop.Settings
import com.auralys.desktop.SettingsScreenKt
import com.auralys.desktop.Store
import com.auralys.desktop.Toasts
import com.auralys.desktop.WidgetsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nIslandSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandSettings.kt\ncom/auralys/desktop/island/ComposableSingletons$IslandSettingsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,281:1\n1047#2,6:282\n1047#2,6:288\n*S KotlinDebug\n*F\n+ 1 IslandSettings.kt\ncom/auralys/desktop/island/ComposableSingletons$IslandSettingsKt\n*L\n120#1:282,6\n271#1:288,6\n*E\n"])
internal class `ComposableSingletons$IslandSettingsKt` {
   @JvmStatic
   public ComposableSingletons$IslandSettingsKt INSTANCE = new ComposableSingletons$IslandSettingsKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$1119136267 = ComposableLambdaKt.composableLambdaInstance(
      1119136267, false, ComposableSingletons$IslandSettingsKt::lambda_1119136267$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$1514944308 = ComposableLambdaKt.composableLambdaInstance(
      1514944308, false, ComposableSingletons$IslandSettingsKt::lambda_1514944308$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$982569873 = ComposableLambdaKt.composableLambdaInstance(
      982569873, false, ComposableSingletons$IslandSettingsKt::lambda_982569873$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function3<ColumnScope, Composer, Integer, Unit> lambda$115118231 = ComposableLambdaKt.composableLambdaInstance(
      115118231, false, ComposableSingletons$IslandSettingsKt::lambda_115118231$lambda$0
   ) as (ColumnScope?, Composer?, Int?) -> Unit;

   fun `getLambda$1119136267$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$1119136267;
   }

   fun `getLambda$1514944308$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$1514944308;
   }

   fun `getLambda$982569873$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$982569873;
   }

   fun `getLambda$115118231$AuralysDesktop_app`(): (ColumnScope?, Composer?, Int?) -> Unit {
      return lambda$115118231;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1119136267, startOffset = 5276, endOffset = 5278)
   @JvmStatic
   fun `lambda_1119136267$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C:IslandSettings.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1119136267,
               `$changed`,
               -1,
               "com.auralys.desktop.island.ComposableSingletons$IslandSettingsKt.lambda$1119136267.<anonymous> (IslandSettings.kt:116)"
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

   @JvmStatic
   fun `lambda_1514944308$lambda$0$0$0`(): Unit {
      IslandHost.INSTANCE.clearMarker();
      Toasts.show$default(Toasts.INSTANCE, "Tutup Auralys lalu buka lagi supaya Dynamic Island menyala.", false, null, null, 14, null);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1514944308, startOffset = 5458, endOffset = 5668)
   @JvmStatic
   fun `lambda_1514944308$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C119@5494L159,119@5476L178:IslandSettings.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1514944308,
               `$changed`,
               -1,
               "com.auralys.desktop.island.ComposableSingletons$IslandSettingsKt.lambda$1514944308.<anonymous> (IslandSettings.kt:119)"
            );
         }

         var var10000: java.lang.String = "Coba lagi";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -132432045, "CC(remember):IslandSettings.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$IslandSettingsKt::lambda_1514944308$lambda$0$0$0;
            var10000 = "Coba lagi";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_982569873$lambda$0$0$0$0`(it: Settings): Settings {
      return IslandSettingsKt.resetIslandSettings(it);
   }

   @JvmStatic
   fun `lambda_982569873$lambda$0$0$0`(): Unit {
      Store.INSTANCE.update(ComposableSingletons$IslandSettingsKt::lambda_982569873$lambda$0$0$0$0);
      Toasts.show$default(Toasts.INSTANCE, "Pengaturan Dynamic Island dikembalikan.", false, null, null, 14, null);
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 982569873, startOffset = 15189, endOffset = 15376)
   @JvmStatic
   fun `lambda_982569873$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C270@15222L143,270@15203L163:IslandSettings.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               982569873,
               `$changed`,
               -1,
               "com.auralys.desktop.island.ComposableSingletons$IslandSettingsKt.lambda$982569873.<anonymous> (IslandSettings.kt:270)"
            );
         }

         var var10000: java.lang.String = "Atur ulang";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -643155968, "CC(remember):IslandSettings.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var11: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var11 = ComposableSingletons$IslandSettingsKt::lambda_982569873$lambda$0$0$0;
            var10000 = "Atur ulang";
            `$composer`.updateRememberedValue(var11);
            var11 = var11;
         } else {
            var11 = `it$iv`;
         }

         val var2: Function0 = var11 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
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
   @FunctionKeyMeta(key = 115118231, startOffset = 15039, endOffset = 15382)
   @JvmStatic
   fun ColumnScope.`lambda_115118231$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C269@15049L327:IslandSettings.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               115118231,
               `$changed`,
               -1,
               "com.auralys.desktop.island.ComposableSingletons$IslandSettingsKt.lambda$115118231.<anonymous> (IslandSettings.kt:269)"
            );
         }

         SettingsScreenKt.SettingRow(
            "Atur ulang Dynamic Island",
            "Semua pilihan di halaman ini kembali ke awal. Nyala atau matinya tidak berubah.",
            false,
            lambda$982569873,
            `$composer`,
            3510,
            0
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
