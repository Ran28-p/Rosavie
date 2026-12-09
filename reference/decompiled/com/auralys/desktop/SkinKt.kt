package com.auralys.desktop

import androidx.compose.material3.ColorSchemeKt
import androidx.compose.material3.ContentColorKt
import androidx.compose.material3.MaterialThemeKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontFamilyKt
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.DesktopFont_desktopKt
import kotlin.jvm.functions.Function2

public final val LightSkin: Skin =
   new Skin(
      false,
      ColorKt.Color(4294309624L),
      ColorKt.Color(4293849331L),
      ColorKt.Color(4294967295L),
      ColorKt.Color(4293717746L),
      ColorKt.Color(4292862696L),
      ColorKt.Color(4279111958L),
      ColorKt.Color(4283060576L),
      ColorKt.Color(4284836986L),
      ColorKt.Color(4294309624L),
      ColorKt.Color(336466198),
      ColorKt.Color(219025686),
      ColorKt.Color(437129494),
      ColorKt.Color(336466198),
      ColorKt.Color(4291176488L),
      null
   )
   public final val DarkSkin: Skin =
   new Skin(
      true,
      ColorKt.Color(4278914063L),
      ColorKt.Color(4279243286L),
      ColorKt.Color(4279572252L),
      ColorKt.Color(4280164648L),
      ColorKt.Color(4280888630L),
      ColorKt.Color(4294112503L),
      ColorKt.Color(4290034374L),
      ColorKt.Color(4287337120L),
      ColorKt.Color(4278914063L),
      ColorKt.Color(452984831),
      ColorKt.Color(352321535),
      ColorKt.Color(620756991),
      ColorKt.Color(536870911),
      ColorKt.Color(4294937216L),
      null
   )
   public final val LocalSkin: ProvidableCompositionLocal<Skin> = CompositionLocalKt.staticCompositionLocalOf(SkinKt::LocalSkin$lambda$0)
public final val Jakarta: FontFamily =
   FontFamilyKt.FontFamily(
      new Font[]{
         DesktopFont_desktopKt.Font-RetOiIg$default("fonts/PlusJakartaSans-Regular.ttf", FontWeight.Companion.getNormal(), 0, 4, null),
         DesktopFont_desktopKt.Font-RetOiIg$default("fonts/PlusJakartaSans-Medium.ttf", FontWeight.Companion.getMedium(), 0, 4, null),
         DesktopFont_desktopKt.Font-RetOiIg$default("fonts/PlusJakartaSans-SemiBold.ttf", FontWeight.Companion.getSemiBold(), 0, 4, null),
         DesktopFont_desktopKt.Font-RetOiIg$default("fonts/PlusJakartaSans-Bold.ttf", FontWeight.Companion.getBold(), 0, 4, null),
         DesktopFont_desktopKt.Font-RetOiIg$default("fonts/PlusJakartaSans-ExtraBold.ttf", FontWeight.Companion.getExtraBold(), 0, 4, null)
      }
   )

@Composable
@ComposableInferredTarget(scheme = "[0[0]]")
@FunctionKeyMeta(key = -1193240473, startOffset = 7754, endOffset = 8878)
public fun AuralysTheme(skin: Skin, content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-1193240473);
   ComposerKt.sourceInformation(`$composer`, "C(AuralysTheme)N(skin,content)192@8754L122,192@8718L158:Skin.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(skin)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1193240473, `$dirty`, -1, "com.auralys.desktop.AuralysTheme (Skin.kt:177)");
      }

      MaterialThemeKt.MaterialTheme(
         if (skin.getDark())
            ColorSchemeKt.darkColorScheme-_VG5OTI$default(
               skin.getInk-0d7_KjU(),
               skin.getOnInk-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getMuted-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getMuted-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getBg-0d7_KjU(),
               skin.getText-0d7_KjU(),
               skin.getSheet-0d7_KjU(),
               skin.getText-0d7_KjU(),
               skin.getSheetAlt-0d7_KjU(),
               skin.getMuted-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getDanger-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getFaint-0d7_KjU(),
               skin.getHairline-0d7_KjU(),
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               -206037540,
               65535,
               null
            )
            else
            ColorSchemeKt.lightColorScheme-_VG5OTI$default(
               skin.getInk-0d7_KjU(),
               skin.getOnInk-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getMuted-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getMuted-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getBg-0d7_KjU(),
               skin.getText-0d7_KjU(),
               skin.getSheet-0d7_KjU(),
               skin.getText-0d7_KjU(),
               skin.getSheetAlt-0d7_KjU(),
               skin.getMuted-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getDanger-0d7_KjU(),
               0L,
               0L,
               0L,
               skin.getFaint-0d7_KjU(),
               skin.getHairline-0d7_KjU(),
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               0L,
               -206037540,
               65535,
               null
            ),
         null,
         null,
         ComposableLambdaKt.rememberComposableLambda(-1838863301, true, SkinKt::AuralysTheme$lambda$0, `$composer`, 54) as Function2,
         `$composer`,
         3072,
         6
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var46: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var46 != null) {
      var46.updateScope(SkinKt::AuralysTheme$lambda$1);
   }
}

fun `LocalSkin$lambda$0`(): Skin {
   return LightSkin;
}

@Composable
@FunctionKeyMeta(key = -1838863301, startOffset = 8754, endOffset = 8876)
fun `AuralysTheme$lambda$0`(`$skin`: Skin, `$content`: Function2, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C193@8764L106:Skin.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1838863301, `$changed`, -1, "com.auralys.desktop.AuralysTheme.<anonymous> (Skin.kt:193)");
      }

      CompositionLocalKt.CompositionLocalProvider(
         new ProvidedValue[]{LocalSkin.provides(`$skin`), ContentColorKt.getLocalContentColor().provides(Color.box-impl(`$skin`.getText-0d7_KjU()))},
         `$content`,
         `$composer`,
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

fun `AuralysTheme$lambda$1`(`$skin`: Skin, `$content`: Function2, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AuralysTheme(`$skin`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
