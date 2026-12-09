
package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@FunctionKeyMeta(key = 1498316445, startOffset = 227, endOffset = 518)
public fun ShadeRow() {
   `$composer` = `$composer`.startRestartGroup(1498316445);
   ComposerKt.sourceInformation(`$composer`, "C(ShadeRow)12@467L49,8@303L213:ShadeSettings.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1498316445, `$changed`, -1, "com.auralys.desktop.ShadeRow (ShadeSettings.kt:6)");
      }

      val level: ShadeLevel = ShadeLevel.Companion.parse(Store.INSTANCE.getSettings().getShade());
      var var10000: java.lang.String = "Efek berbayang";
      var var10001: Any = null;
      val var10002: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Mati", ShadeLevel.OFF), TuplesKt.to("Lembut", ShadeLevel.SOFT), TuplesKt.to("Kuat", ShadeLevel.STRONG)}
      );
      var var10003: ShadeLevel = level;
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1068067214, "CC(remember):ShadeSettings.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = ShadeSettingsKt::ShadeRow$lambda$0$0;
         var10000 = "Efek berbayang";
         var10001 = null;
         var10003 = level;
         var10004 = false;
         `$composer`.updateRememberedValue(var15);
         var10005 = var15;
      } else {
         var10005 = `it$iv`;
      }

      val var17: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var17, `$composer`, 197046, 16);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var18: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var18 != null) {
      var18.updateScope(ShadeSettingsKt::ShadeRow$lambda$1);
   }
}

fun `ShadeRow$lambda$0$0$0`(`$v`: ShadeLevel, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      `$v`.name(),
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -2049,
      -1,
      1023,
      null
   );
}

fun `ShadeRow$lambda$0$0`(v: ShadeLevel): Unit {
   Store.INSTANCE.update(ShadeSettingsKt::ShadeRow$lambda$0$0$0);
   return Unit.INSTANCE;
}

fun `ShadeRow$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ShadeRow(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
