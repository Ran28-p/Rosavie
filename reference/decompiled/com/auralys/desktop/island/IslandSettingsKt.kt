
package com.auralys.desktop.island

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.Settings
import com.auralys.desktop.SettingsScreenKt
import com.auralys.desktop.Skin
import com.auralys.desktop.SkinKt
import com.auralys.desktop.Store
import com.auralys.desktop.T
import com.auralys.desktop.WidgetsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

public fun resetIslandSettings(s: Settings): Settings {
   val d: Settings = new Settings(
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
      null,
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
      -1,
      -1,
      1023,
      null
   );
   return Settings.copy$default(
      s,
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
      null,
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
      d.getIslandStyle(),
      d.getIslandOpen(),
      d.getIslandFloat(),
      d.getIslandSize(),
      d.getIslandScreen(),
      d.getIslandHideApp(),
      d.getIslandHideFull(),
      d.getIslandTheme(),
      d.getIslandCover(),
      d.getIslandSpin(),
      d.getIslandSizePct(),
      d.getIslandTop(),
      d.getIslandFlare(),
      d.getIslandOpacity(),
      d.getIslandOpenMs(),
      d.getIslandCloseMs(),
      d.getIslandPauseHide(),
      d.getIslandShowCover(),
      d.getIslandShowArtist(),
      d.getIslandShowProgress(),
      d.getIslandShowLyric(),
      d.getIslandShowHeart(),
      d.getIslandShowBars(),
      d.getIslandShowDots(),
      d.getIslandBars(),
      d.getIslandProgress(),
      d.getIslandAccent(),
      d.getIslandAnim(),
      d.getIslandToastSong(),
      d.getIslandToastVolume(),
      d.getIslandToastSync(),
      d.getIslandToastDownload(),
      d.getIslandToastSleep(),
      d.getIslandClickLeft(),
      d.getIslandClickMid(),
      d.getIslandWheel(),
      d.getIslandOnlyPlaying(),
      -1,
      -1,
      31,
      0,
      null
   );
}

public fun islandSizePercentOf(s: Settings): Int {
   val var1: Int = s.getIslandSizePct();
   var var10000: Int;
   if (70 <= var1 && var1 < 141) {
      var10000 = s.getIslandSizePct();
   } else {
      switch (RangesKt.coerceIn(s.getIslandSize(), 0, 2)) {
         case 0:
            var10000 = 85;
            break;
         case 1:
         default:
            var10000 = 100;
            break;
         case 2:
            var10000 = 120;
      }
   }

   return var10000;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -587810524, startOffset = 3365, endOffset = 4647)
private fun StepSliderRow(
   title: String,
   note: String?,
   value: Int,
   from: Int,
   to: Int,
   step: Int,
   unit: String,
   divider: Boolean = ...,
   onChange: (Int) -> Unit
) {
   `$composer` = `$composer`.startRestartGroup(-587810524);
   ComposerKt.sourceInformation(
      `$composer`, "C(StepSliderRow)N(title,note,value,from,to,step,unit,divider,onChange)80@3547L7,82@3596L1049:IslandSettings.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(value)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(from)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(to)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(step)) 131072 else 65536;
   }

   if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changed(unit)) 1048576 else 524288;
   }

   if ((var11 and 128) != 0) {
      `$dirty` |= 12582912;
   } else if ((`$changed` and 12582912) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 8388608 else 4194304;
   }

   if ((`$changed` and 100663296) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 67108864 else 33554432;
   }

   if (`$composer`.shouldExecute((`$dirty` and 38347923) != 38347922, `$dirty` and 1)) {
      if ((var11 and 128) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-587810524, `$dirty`, -1, "com.auralys.desktop.island.StepSliderRow (IslandSettings.kt:79)");
      }

      val span: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(span);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var138: Float = to - from;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StepSliderRow_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -645134937, "C83@3613L914:IslandSettings.kt#n2ylkx");
      val var141: Modifier = PaddingKt.padding-qDBjuR0(
         Modifier.Companion as Modifier,
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)10),
         Dp.constructor-impl((float)20),
         if (divider) Dp.constructor-impl((float)6) else Dp.constructor-impl((float)2)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var141);
      val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StepSliderRow_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -339171999, "C84@3731L382,93@4215L216,91@4126L391:IslandSettings.kt#n2ylkx");
      val `invalid$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `invalid$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
      val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$StepSliderRow_u24lambda_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 801282021, "C85@3801L223,89@4041L58:IslandSettings.kt#n2ylkx");
      val `modifier$ivxx`: Modifier = RowScope.weight$default(
         `$this$StepSliderRow_u24lambda_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivxxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivxx`);
      val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StepSliderRow_u24lambda_u240_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1937760034, "C86@3851L28:IslandSettings.kt#n2ylkx");
      TextKt.Text-Nvy7gAk(
         title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 14 and `$dirty`, 0, 131070
      );
      if (note != null) {
         `$composer`.startReplaceGroup(-1937695648);
         ComposerKt.sourceInformation(`$composer`, "87@3918L88");
         TextKt.Text-Nvy7gAk(
            note,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, 0.0F, 13, null),
            skin.getMuted-0d7_KjU(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getSmall(),
            `$composer`,
            48 or 14 and `$dirty` shr 3,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1937611080);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "$value$unit",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getCaption(),
         `$composer`,
         0,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var167: Float = RangesKt.coerceIn((float)(value - from) / var138, 0.0F, 1.0F);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1812041432, "CC(remember):IslandSettings.kt#9igjgp");
      val var159: Boolean = (`$dirty` and 7168) == 2048 or `$composer`.changed(var138) or (`$dirty` and 458752) == 131072 or (`$dirty` and '\ue000') == 16384 or (
            `$dirty` and 896
         )
         == 256 or (`$dirty` and 234881024) == 67108864;
      val var160: Any = `$composer`.rememberedValue();
      val var10001: Any;
      if (!var159 && var160 != Composer.Companion.getEmpty()) {
         var10001 = var160;
      } else {
         val var136: Function1 = IslandSettingsKt::StepSliderRow$lambda$0$0$1$0;
         `$composer`.updateRememberedValue(var136);
         var10001 = var136;
      }

      val var162: Function1 = var10001 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var167, var162, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), null, false, false, false, `$composer`, 1573248, 56
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (divider) {
         `$composer`.startReplaceGroup(533407540);
         ComposerKt.sourceInformation(`$composer`, "102@4549L90");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)20), 0.0F, 0.0F, 0.0F, 14, null),
                     0.0F,
                     1,
                     null
                  ),
                  Dp.constructor-impl((float)1)
               ),
               skin.getHairline-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-644148952);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var170: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var170 != null) {
      var170.updateScope(IslandSettingsKt::StepSliderRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -928396359, startOffset = 4706, endOffset = 15384)
public fun IslandSettings() {
   `$composer` = `$composer`.startRestartGroup(-928396359);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(IslandSettings)111@4817L867,111@4811L873,130@5908L1474,130@5882L1500,155@7498L1666,155@7471L1693,180@9265L1675,180@9252L1688,205@11036L288,205@11021L303,214@11460L1241,214@11442L1259,234@12805L627,234@12782L650,243@13536L848,243@13513L871,261@14480L473,261@14465L488,268@15033L349:IslandSettings.kt#n2ylkx"
   );
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-928396359, `$changed`, -1, "com.auralys.desktop.island.IslandSettings (IslandSettings.kt:108)");
      }

      val s: Settings = Store.INSTANCE.getSettings();
      SettingsScreenKt.Group(
         null,
         ComposableLambdaKt.rememberComposableLambda(-437382858, true, IslandSettingsKt::IslandSettings$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         48,
         1
      );
      SettingsScreenKt.Group(
         "Warna dan sampul",
         ComposableLambdaKt.rememberComposableLambda(390160799, true, IslandSettingsKt::IslandSettings$lambda$1, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Bentuk dan ukuran",
         ComposableLambdaKt.rememberComposableLambda(-181090434, true, IslandSettingsKt::IslandSettings$lambda$2, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Isi",
         ComposableLambdaKt.rememberComposableLambda(-752341667, true, IslandSettingsKt::IslandSettings$lambda$3, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Gerak",
         ComposableLambdaKt.rememberComposableLambda(-1323592900, true, IslandSettingsKt::IslandSettings$lambda$4, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      val hover: Boolean = s.getIslandOpen() != 1;
      SettingsScreenKt.Group(
         "Perilaku",
         ComposableLambdaKt.rememberComposableLambda(-1894844133, true, IslandSettingsKt::IslandSettings$lambda$5, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Pemberitahuan",
         ComposableLambdaKt.rememberComposableLambda(1828871930, true, IslandSettingsKt::IslandSettings$lambda$6, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Klik dan roda",
         ComposableLambdaKt.rememberComposableLambda(1257620697, true, IslandSettingsKt::IslandSettings$lambda$7, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(
         "Layar",
         ComposableLambdaKt.rememberComposableLambda(686369464, true, IslandSettingsKt::IslandSettings$lambda$8, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      SettingsScreenKt.Group(null, ComposableSingletons$IslandSettingsKt.INSTANCE.getLambda$115118231$AuralysDesktop_app(), `$composer`, 48, 1);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(IslandSettingsKt::IslandSettings$lambda$9);
   }
}

private fun nearest(v: Int, choices: List<Int>): Int {
   val `iterator$iv`: java.util.Iterator = choices.iterator();
   val var10000: Any;
   if (!`iterator$iv`.hasNext()) {
      var10000 = null;
   } else {
      var `minElem$iv`: Any = `iterator$iv`.next();
      if (!`iterator$iv`.hasNext()) {
         var10000 = `minElem$iv`;
      } else {
         var var10: Int = Math.abs((`minElem$iv` as java.lang.Number).intValue() - v);

         do {
            val var11: Any = `iterator$iv`.next();
            val var12: Int = Math.abs((var11 as java.lang.Number).intValue() - v);
            if (var10 > var12) {
               `minElem$iv` = var11;
               var10 = var12;
            }
         } while (iterator$iv.hasNext());

         var10000 = `minElem$iv`;
      }
   }

   return if (var10000 as Int != null) var10000 as Int else v;
}

fun `StepSliderRow$lambda$0$0$1$0`(`$from`: Int, `$span`: Float, `$step`: Int, `$to`: Int, `$value`: Int, `$onChange`: Function1, f: Float): Unit {
   val q: Int = RangesKt.coerceIn(`$from` + MathKt.roundToInt(((float)`$from` + f * `$span` - (float)`$from`) / (float)`$step`) * `$step`, `$from`, `$to`);
   if (q != `$value`) {
      `$onChange`.invoke(q);
   }

   return Unit.INSTANCE;
}

fun `StepSliderRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$value`: Int,
   `$from`: Int,
   `$to`: Int,
   `$step`: Int,
   `$unit`: java.lang.String,
   `$divider`: Boolean,
   `$onChange`: Function1,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   StepSliderRow(
      `$title`,
      `$note`,
      `$value`,
      `$from`,
      `$to`,
      `$step`,
      `$unit`,
      `$divider`,
      `$onChange`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$0$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      if (`$v`) 1 else 0,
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
      -1,
      -17,
      1023,
      null
   );
}

fun `IslandSettings$lambda$0$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -437382858, startOffset = 4817, endOffset = 5684)
fun `IslandSettings$lambda$0`(`$on`: Boolean, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C112@5014L79,112@4827L266:IslandSettings.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-437382858, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:112)");
      }

      var var10000: java.lang.String = "Dynamic Island";
      var var10001: java.lang.String = "Pemutar kecil di tepi atas layar, untuk melihat lagu dan lirik tanpa membuka Auralys.";
      var var10002: Boolean = `$on`;
      val var10003: Boolean = IslandHost.INSTANCE.getFailedThisRun() || IslandHost.INSTANCE.markerPresent();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 581874853, "CC(remember):IslandSettings.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = IslandSettingsKt::IslandSettings$lambda$0$0$0;
         var10000 = "Dynamic Island";
         var10001 = "Pemutar kecil di tepi atas layar, untuk melihat lagu dan lirik tanpa membuka Auralys.";
         var10002 = `$on`;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      val var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, var10001, var10002, var10003, var4, `$composer`, 24630, 0);
      if (IslandHost.INSTANCE.getFailedThisRun()) {
         `$composer`.startReplaceGroup(858370704);
         ComposerKt.sourceInformation(`$composer`, "116@5146L132");
         SettingsScreenKt.SettingRow(
            "Dynamic Island dimatikan karena ada masalah",
            "Tutup Auralys lalu buka lagi untuk mencobanya lagi.",
            false,
            ComposableSingletons$IslandSettingsKt.INSTANCE.getLambda$1119136267$AuralysDesktop_app(),
            `$composer`,
            3510,
            0
         );
         `$composer`.endReplaceGroup();
      } else if (IslandHost.INSTANCE.markerPresent()) {
         `$composer`.startReplaceGroup(858569228);
         ComposerKt.sourceInformation(`$composer`, "118@5340L328");
         SettingsScreenKt.SettingRow(
            "Dynamic Island dimatikan karena ada masalah",
            "Sudah dimatikan sejak masalah terakhir.",
            false,
            ComposableSingletons$IslandSettingsKt.INSTANCE.getLambda$1514944308$AuralysDesktop_app(),
            `$composer`,
            3510,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(858907500);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$1$0$0$0`(`$v`: IslandThemeMode, it: Settings): Settings {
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
      null,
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
      `$v`.name(),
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
      -1,
      -4097,
      1023,
      null
   );
}

fun `IslandSettings$lambda$1$0$0`(v: IslandThemeMode): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$1$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$1$1$0$0`(`$v`: IslandAccent, it: Settings): Settings {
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
      null,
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
      `$v`.name(),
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
      -1,
      Integer.MAX_VALUE,
      1023,
      null
   );
}

fun `IslandSettings$lambda$1$1$0`(v: IslandAccent): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$1$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$1$2$0$0`(`$v`: IslandCoverShape, it: Settings): Settings {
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
      null,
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
      `$v`.name(),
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
      -1,
      -8193,
      1023,
      null
   );
}

fun `IslandSettings$lambda$1$2$0`(v: IslandCoverShape): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$1$2$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$1$3$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -16385,
      1023,
      null
   );
}

fun `IslandSettings$lambda$1$3$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$1$3$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 390160799, startOffset = 5908, endOffset = 7382)
fun `IslandSettings$lambda$1`(
   `$theme`: IslandThemeMode, `$s`: Settings, `$cover`: IslandCoverShape, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C135@6220L55,131@5918L357,140@6611L56,136@6284L383,145@6938L55,141@6676L317:IslandSettings.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(390160799, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:131)");
      }

      var var10000: java.lang.String = "Tema";
      var var10001: java.lang.String = "Aplikasi mengikuti tema aplikasi. Sampul mengambil warna dari sampul lagu.";
      var var10002: java.util.List = CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("Gelap", IslandThemeMode.GELAP),
            TuplesKt.to("Terang", IslandThemeMode.TERANG),
            TuplesKt.to("Aplikasi", IslandThemeMode.SISTEM),
            TuplesKt.to("Sampul", IslandThemeMode.SAMPUL)
         }
      );
      var var10003: IslandThemeMode = `$theme`;
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1282383126, "CC(remember):IslandSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var18: Function1 = IslandSettingsKt::IslandSettings$lambda$1$0$0;
         var10000 = "Tema";
         var10001 = "Aplikasi mengikuti tema aplikasi. Sampul mengambil warna dari sampul lagu.";
         var10003 = `$theme`;
         var10004 = false;
         `$composer`.updateRememberedValue(var18);
         var10005 = var18;
      } else {
         var10005 = `it$iv`;
      }

      var var19: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var10003, var10004, var19, `$composer`, 197046, 16);
      var10000 = "Warna aksen";
      var10001 = "Untuk bilah progres, equalizer, lirik yang sedang dinyanyikan, dan hati.";
      var10002 = CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("Netral", IslandAccent.PUTIH),
            TuplesKt.to("Sampul", IslandAccent.SAMPUL),
            TuplesKt.to("Merah muda", IslandAccent.MERAH_MUDA),
            TuplesKt.to("Biru", IslandAccent.BIRU)
         }
      );
      val var66: IslandAccent = IslandAccent.Companion.parse(`$s`.getIslandAccent());
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1282395639, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var54: Function1 = IslandSettingsKt::IslandSettings$lambda$1$1$0;
         var10000 = "Warna aksen";
         var10001 = "Untuk bilah progres, equalizer, lirik yang sedang dinyanyikan, dan hati.";
         var10004 = false;
         `$composer`.updateRememberedValue(var54);
         var10005 = var54;
      } else {
         var10005 = `it$iv`;
      }

      var19 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var66, var10004, var19, `$composer`, 197046, 16);
      var10000 = "Bentuk sampul";
      var10001 = null;
      var10002 = CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("Persegi", IslandCoverShape.BULAT),
            TuplesKt.to("Lingkaran", IslandCoverShape.LINGKARAN),
            TuplesKt.to("Piringan", IslandCoverShape.PIRINGAN)
         }
      );
      var var67: IslandCoverShape = `$cover`;
      var10004 = `$cover` === IslandCoverShape.PIRINGAN;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1282406102, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var55: Function1 = IslandSettingsKt::IslandSettings$lambda$1$2$0;
         var10000 = "Bentuk sampul";
         var10001 = null;
         var67 = `$cover`;
         `$composer`.updateRememberedValue(var55);
         var10005 = var55;
      } else {
         var10005 = `it$iv`;
      }

      var19 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var67, var10004, var19, `$composer`, 197046, 0);
      if (`$cover` === IslandCoverShape.PIRINGAN) {
         `$composer`.startReplaceGroup(1099995317);
         ComposerKt.sourceInformation(`$composer`, "150@7317L49,147@7056L310");
         var10000 = "Putaran piringan";
         var10001 = "Berputar saat lagu diputar, berhenti saat dijeda. Tidak berputar di Kinerja Ringan.";
         var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Pelan", 0), TuplesKt.to("Normal", 1), TuplesKt.to("Cepat", 2)});
         val var68: Int = RangesKt.coerceIn(`$s`.getIslandSpin(), 0, 2);
         var10004 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1282418224, "CC(remember):IslandSettings.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var56: Function1 = IslandSettingsKt::IslandSettings$lambda$1$3$0;
            var10000 = "Putaran piringan";
            var10001 = "Berputar saat lagu diputar, berhenti saat dijeda. Tidak berputar di Kinerja Ringan.";
            var10004 = false;
            `$composer`.updateRememberedValue(var56);
            var10005 = var56;
         } else {
            var10005 = `it$iv`;
         }

         var19 = var10005 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var68, var10004, var19, `$composer`, 221622, 0);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1100316291);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$0$0$0`(`$v`: java.lang.String, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -33,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$0$0`(v: java.lang.String): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -129,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$2$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -33025,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$2$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$2$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$3$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -32769,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$3$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$3$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$4$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -65537,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$4$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$4$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$5$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -131073,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$5$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$5$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$2$6$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -262145,
      1023,
      null
   );
}

fun `IslandSettings$lambda$2$6$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$2$6$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -181090434, startOffset = 7498, endOffset = 9164)
fun `IslandSettings$lambda$2`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C160@7771L50,156@7508L313,161@7922L50,161@7830L142,166@8256L68,163@8075L249,167@8410L52,167@8333L129,176@9106L52,176@8957L201:IslandSettings.kt#n2ylkx"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-181090434, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:156)");
      }

      var var10000: java.lang.String = "Gaya ringkas";
      var var10001: Any = null;
      var var10002: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Ringkas", "RINGKAS"), TuplesKt.to("Satu baris lirik", "SATU_BARIS"), TuplesKt.to("Tersembunyi", "TERSEMBUNYI")}
      );
      val var10003: java.lang.String = IslandStyle.Companion.parse(`$s`.getIslandStyle()).name();
      var var10004: Short = 0;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2065760848, "CC(remember):IslandSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = IslandSettingsKt::IslandSettings$lambda$2$0$0;
         var10000 = "Gaya ringkas";
         var10001 = null;
         var10004 = 0;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var var20: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, (boolean)var10004, var20, `$composer`, 196662, 16);
      var10000 = "Posisi";
      var10001 = null;
      var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Menempel", false), TuplesKt.to("Mengambang", true)});
      val var121: java.lang.Boolean = `$s`.getIslandFloat();
      var10004 = (boolean)0;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2065765680, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var91: Function1 = IslandSettingsKt::IslandSettings$lambda$2$1$0;
         var10000 = "Posisi";
         var10001 = null;
         var10004 = (boolean)0;
         `$composer`.updateRememberedValue(var91);
         var10005 = var91;
      } else {
         var10005 = `it$iv`;
      }

      var20 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var121, var10004, var20, `$composer`, 197046, 16);
      var10000 = "Ukuran";
      var10001 = null;
      var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Kecil", 0), TuplesKt.to("Sedang", 1), TuplesKt.to("Besar", 2)});
      val var24: Int = `$s`.getIslandSizePct();
      val var122: Int = if (70 <= var24 && var24 < 141) -1 else RangesKt.coerceIn(`$s`.getIslandSize(), 0, 2);
      var10004 = (boolean)0;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2065776386, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var92: Function1 = IslandSettingsKt::IslandSettings$lambda$2$2$0;
         var10000 = "Ukuran";
         var10001 = null;
         var10004 = (boolean)0;
         `$composer`.updateRememberedValue(var92);
         var10005 = var92;
      } else {
         var10005 = `it$iv`;
      }

      var20 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var122, var10004, var20, `$composer`, 197046, 16);
      var10000 = "Ukuran tepat";
      var10001 = null;
      val var117: Int = islandSizePercentOf(`$s`);
      var var123: Byte = 70;
      var10004 = 140;
      var var135: Byte = 5;
      var var10006: java.lang.String = "%";
      var var10007: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2065781298, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      var var10008: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var19: Function1 = IslandSettingsKt::IslandSettings$lambda$2$3$0;
         var10000 = "Ukuran tepat";
         var10001 = null;
         var123 = 70;
         var10004 = 140;
         var135 = 5;
         var10006 = "%";
         var10007 = false;
         `$composer`.updateRememberedValue(var19);
         var10008 = var19;
      } else {
         var10008 = `it$iv`;
      }

      var20 = var10008 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      StepSliderRow(var10000, (java.lang.String)var10001, var117, var123, var10004, var135, var10006, var10007, var20, `$composer`, 102460470, 128);
      if (`$s`.getIslandFloat()) {
         `$composer`.startReplaceGroup(-385205717);
         ComposerKt.sourceInformation(`$composer`, "169@8617L48,169@8504L161");
         var10000 = "Jarak dari atas";
         var10001 = "Hanya untuk posisi Mengambang.";
         val var118: Int = RangesKt.coerceIn(`$s`.getIslandTop(), 0, 40);
         var var124: Byte = 0;
         var var130: Byte = 40;
         var var136: Byte = 1;
         var10006 = " dp";
         var10007 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2065787918, "CC(remember):IslandSettings.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var101: Function1 = IslandSettingsKt::IslandSettings$lambda$2$4$0;
            var10000 = "Jarak dari atas";
            var10001 = "Hanya untuk posisi Mengambang.";
            var124 = 0;
            var130 = 40;
            var136 = 1;
            var10006 = " dp";
            var10007 = false;
            `$composer`.updateRememberedValue(var101);
            var10008 = var101;
         } else {
            var10008 = `it$iv`;
         }

         var20 = var10008 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         StepSliderRow(var10000, (java.lang.String)var10001, var118, var124, var130, var136, var10006, var10007, var20, `$composer`, 102460470, 128);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-385013703);
         ComposerKt.sourceInformation(`$composer`, "174@8888L50,171@8695L243");
         var10000 = "Lengkung sudut atas";
         var10001 = "Hanya untuk posisi Menempel.";
         var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Lembut", 0), TuplesKt.to("Sedang", 1), TuplesKt.to("Kuat", 2)});
         val var125: Int = RangesKt.coerceIn(`$s`.getIslandFlare(), 0, 2);
         var var131: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2065796592, "CC(remember):IslandSettings.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var95: Function1 = IslandSettingsKt::IslandSettings$lambda$2$5$0;
            var10000 = "Lengkung sudut atas";
            var10001 = "Hanya untuk posisi Menempel.";
            var131 = false;
            `$composer`.updateRememberedValue(var95);
            var10005 = var95;
         } else {
            var10005 = `it$iv`;
         }

         var20 = var10005 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var125, var131, var20, `$composer`, 197046, 16);
         `$composer`.endReplaceGroup();
      }

      var10000 = "Kepekatan";
      var10001 = "Di bawah 100% layar di belakang terlihat sedikit.";
      val var120: Int = RangesKt.coerceIn(`$s`.getIslandOpacity(), 80, 100);
      var var126: Byte = 80;
      var var132: Byte = 100;
      var var138: Byte = 1;
      var10006 = "%";
      var10007 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2065803570, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var102: Function1 = IslandSettingsKt::IslandSettings$lambda$2$6$0;
         var10000 = "Kepekatan";
         var10001 = "Di bawah 100% layar di belakang terlihat sedikit.";
         var126 = 80;
         var132 = 100;
         var138 = 1;
         var10006 = "%";
         var10007 = false;
         `$composer`.updateRememberedValue(var102);
         var10008 = var102;
      } else {
         var10008 = `it$iv`;
      }

      var20 = var10008 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      StepSliderRow(var10000, (java.lang.String)var10001, var120, var126, var132, var138, var10006, var10007, var20, `$composer`, 115043382, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -4194305,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -8388609,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$2$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -33554433,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$2$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$3$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -67108865,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$3$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$4$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -268435457,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$4$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$4$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$5$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -16777217,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$5$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$5$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$6$0$0`(`$v`: IslandProgressStyle, it: Settings): Settings {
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
      null,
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
      `$v`.name(),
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
      -1,
      -1073741825,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$6$0`(v: IslandProgressStyle): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$6$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$7$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -134217729,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$7$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$7$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$3$8$0$0`(`$v`: IslandBarsStyle, it: Settings): Settings {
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
      null,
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
      `$v`.name(),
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
      -1,
      -536870913,
      1023,
      null
   );
}

fun `IslandSettings$lambda$3$8$0`(v: IslandBarsStyle): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$3$8$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -752341667, startOffset = 9265, endOffset = 10940)
fun `IslandSettings$lambda$3`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C181@9320L54,181@9275L99,182@9433L55,182@9383L105,183@9613L54,183@9497L170,184@9726L54,184@9676L104,185@9840L53,185@9789L104,186@9957L57,186@9902L112,194@10477L53,194@10402L128:IslandSettings.kt#n2ylkx"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-752341667, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:181)");
      }

      var var10000: java.lang.String = "Sampul";
      var var10001: Any = null;
      var var10002: Boolean = `$s`.getIslandShowCover();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445834445, "CC(remember):IslandSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = IslandSettingsKt::IslandSettings$lambda$3$0$0;
         var10000 = "Sampul";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Nama artis";
      var10001 = null;
      var10002 = `$s`.getIslandShowArtist();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445830828, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var99: Function1 = IslandSettingsKt::IslandSettings$lambda$3$1$0;
         var10000 = "Nama artis";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var99);
         var10004 = var99;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Baris lirik";
      var10001 = "Baris yang sedang dinyanyikan, di bawah artis dan di pil satu baris.";
      var10002 = `$s`.getIslandShowLyric();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445825069, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var100: Function1 = IslandSettingsKt::IslandSettings$lambda$3$2$0;
         var10000 = "Baris lirik";
         var10001 = "Baris yang sedang dinyanyikan, di bawah artis dan di pil satu baris.";
         var10003 = false;
         `$composer`.updateRememberedValue(var100);
         var10004 = var100;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Tombol hati";
      var10001 = null;
      var10002 = `$s`.getIslandShowHeart();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445821453, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var101: Function1 = IslandSettingsKt::IslandSettings$lambda$3$3$0;
         var10000 = "Tombol hati";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var101);
         var10004 = var101;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Titik halaman";
      var10001 = null;
      var10002 = `$s`.getIslandShowDots();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445817806, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var102: Function1 = IslandSettingsKt::IslandSettings$lambda$3$4$0;
         var10000 = "Titik halaman";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var102);
         var10004 = var102;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Bilah progres";
      var10001 = null;
      var10002 = `$s`.getIslandShowProgress();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445814058, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var103: Function1 = IslandSettingsKt::IslandSettings$lambda$3$5$0;
         var10000 = "Bilah progres";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var103);
         var10004 = var103;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      if (`$s`.getIslandShowProgress()) {
         `$composer`.startReplaceGroup(-1870462675);
         ComposerKt.sourceInformation(`$composer`, "192@10325L58,188@10063L320");
         var10000 = "Gaya progres";
         var10001 = null;
         val var129: java.util.List = CollectionsKt.listOf(
            new Pair[]{
               TuplesKt.to("Tipis", IslandProgressStyle.TIPIS),
               TuplesKt.to("Tebal", IslandProgressStyle.TEBAL),
               TuplesKt.to("Titik", IslandProgressStyle.TITIK)
            }
         );
         val var137: IslandProgressStyle = IslandProgressStyle.Companion.parse(`$s`.getIslandProgress());
         var var145: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1445802281, "CC(remember):IslandSettings.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         val var10005: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var16: Function1 = IslandSettingsKt::IslandSettings$lambda$3$6$0;
            var10000 = "Gaya progres";
            var10001 = null;
            var145 = false;
            `$composer`.updateRememberedValue(var16);
            var10005 = var16;
         } else {
            var10005 = `it$iv`;
         }

         var4 = var10005 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var129, var137, var145, var4, `$composer`, 197046, 16);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1870132091);
         `$composer`.endReplaceGroup();
      }

      var10000 = "Equalizer";
      var10001 = null;
      var10002 = `$s`.getIslandShowBars();
      var10003 = `$s`.getIslandShowBars();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1445797422, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var105: Function1 = IslandSettingsKt::IslandSettings$lambda$3$7$0;
         var10000 = "Equalizer";
         var10001 = null;
         `$composer`.updateRememberedValue(var105);
         var10004 = var105;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 0);
      if (`$s`.getIslandShowBars()) {
         `$composer`.startReplaceGroup(-1869953872);
         ComposerKt.sourceInformation(`$composer`, "200@10870L54,196@10575L349");
         var10000 = "Gaya equalizer";
         var10001 = "Diam: batang tidak bergerak.";
         val var131: java.util.List = CollectionsKt.listOf(
            new Pair[]{
               TuplesKt.to("Batang", IslandBarsStyle.BATANG), TuplesKt.to("Gelombang", IslandBarsStyle.GELOMBANG), TuplesKt.to("Diam", IslandBarsStyle.MATI)
            }
         );
         val var139: IslandBarsStyle = IslandBarsStyle.Companion.parse(`$s`.getIslandBars());
         var var147: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1445784845, "CC(remember):IslandSettings.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         val var148: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var107: Function1 = IslandSettingsKt::IslandSettings$lambda$3$8$0;
            var10000 = "Gaya equalizer";
            var10001 = "Diam: batang tidak bergerak.";
            var147 = false;
            `$composer`.updateRememberedValue(var107);
            var148 = var107;
         } else {
            var148 = `it$iv`;
         }

         var4 = var148 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var131, var139, var147, var4, `$composer`, 221622, 0);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1869595419);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$4$0$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -1,
      1022,
      null
   );
}

fun `IslandSettings$lambda$4$0$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$4$0$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1323592900, startOffset = 11036, endOffset = 11324)
fun `IslandSettings$lambda$4`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C209@11269L49,206@11046L272:IslandSettings.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1323592900, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:206)");
      }

      var var10000: java.lang.String = "Kecepatan animasi";
      var var10001: java.lang.String = "Mati: bentuk langsung berubah, tanpa gerak.";
      val var10002: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Mati", 0), TuplesKt.to("Halus", 1), TuplesKt.to("Normal", 2), TuplesKt.to("Cepat", 3)}
      );
      val var10003: Int = RangesKt.coerceIn(`$s`.getIslandAnim(), 0, 3);
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -662449779, "CC(remember):IslandSettings.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = IslandSettingsKt::IslandSettings$lambda$4$0$0;
         var10000 = "Kecepatan animasi";
         var10001 = "Mati: bentuk langsung berubah, tanpa gerak.";
         var10004 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      val var17: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var10003, var10004, var17, `$composer`, 221622, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$5$0$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -65,
      1023,
      null
   );
}

fun `IslandSettings$lambda$5$0$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$5$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$5$1$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -524289,
      1023,
      null
   );
}

fun `IslandSettings$lambda$5$1$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$5$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$5$2$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -1048577,
      1023,
      null
   );
}

fun `IslandSettings$lambda$5$2$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$5$2$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$5$3$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -2097153,
      1023,
      null
   );
}

fun `IslandSettings$lambda$5$3$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$5$3$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$5$4$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
      -1,
      -1,
      -1,
      511,
      null
   );
}

fun `IslandSettings$lambda$5$4$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$5$4$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1894844133, startOffset = 11460, endOffset = 12701)
fun `IslandSettings$lambda$5`(`$s`: Settings, `$hover`: Boolean, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C215@11586L49,215@11470L165,225@12169L52,222@11930L291,229@12429L54,226@12230L253,230@12639L56,230@12492L203:IslandSettings.kt#n2ylkx"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1894844133, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:215)");
      }

      var var10000: java.lang.String = "Membuka";
      var var10001: Any = null;
      var var10002: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Saat kursor di atas", 0), TuplesKt.to("Saat diklik", 1)});
      var var10003: Int = if (`$s`.getIslandOpen() == 1) 1 else 0;
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 120925772, "CC(remember):IslandSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var17: Function1 = IslandSettingsKt::IslandSettings$lambda$5$0$0;
         var10000 = "Membuka";
         var10001 = null;
         var10004 = false;
         `$composer`.updateRememberedValue(var17);
         var10005 = var17;
      } else {
         var10005 = `it$iv`;
      }

      var var18: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var18, `$composer`, 197046, 16);
      if (`$hover`) {
         `$composer`.startReplaceGroup(-546193187);
         ComposerKt.sourceInformation(`$composer`, "220@11860L51,217@11669L242");
         var10000 = "Jeda sebelum membuka";
         var10001 = null;
         var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Cepat", 60), TuplesKt.to("Sedang", 120), TuplesKt.to("Lambat", 300)});
         var10003 = nearest(`$s`.getIslandOpenMs(), CollectionsKt.listOf(new Integer[]{60, 120, 300}));
         var10004 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 120934542, "CC(remember):IslandSettings.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var69: Function1 = IslandSettingsKt::IslandSettings$lambda$5$1$0;
            var10000 = "Jeda sebelum membuka";
            var10001 = null;
            var10004 = false;
            `$composer`.updateRememberedValue(var69);
            var10005 = var69;
         } else {
            var10005 = `it$iv`;
         }

         var18 = var10005 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var18, `$composer`, 197046, 16);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-545937561);
         `$composer`.endReplaceGroup();
      }

      var10000 = "Jeda sebelum menutup";
      var10001 = "Waktu setelah kursor pergi sampai Dynamic Island menutup.";
      var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Cepat", 300), TuplesKt.to("Sedang", 600), TuplesKt.to("Lambat", 1200)});
      var10003 = nearest(`$s`.getIslandCloseMs(), CollectionsKt.listOf(new Integer[]{300, 600, 1200}));
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 120944431, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var70: Function1 = IslandSettingsKt::IslandSettings$lambda$5$2$0;
         var10000 = "Jeda sebelum menutup";
         var10001 = "Waktu setelah kursor pergi sampai Dynamic Island menutup.";
         var10004 = false;
         `$composer`.updateRememberedValue(var70);
         var10005 = var70;
      } else {
         var10005 = `it$iv`;
      }

      var18 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var18, `$composer`, 197046, 16);
      var10000 = "Sembunyikan saat dijeda";
      var10001 = null;
      var10002 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Tidak", 0), TuplesKt.to("10 dtk", 10), TuplesKt.to("30 dtk", 30), TuplesKt.to("60 dtk", 60)});
      var10003 = nearest(`$s`.getIslandPauseHide(), CollectionsKt.listOf(new Integer[]{0, 10, 30, 60}));
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 120952753, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var71: Function1 = IslandSettingsKt::IslandSettings$lambda$5$3$0;
         var10000 = "Sembunyikan saat dijeda";
         var10001 = null;
         var10004 = false;
         `$composer`.updateRememberedValue(var71);
         var10005 = var71;
      } else {
         var10005 = `it$iv`;
      }

      var18 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var18, `$composer`, 197046, 16);
      var10000 = "Tampil hanya saat memutar";
      var10001 = "Saat musik dijeda, Dynamic Island hilang sampai lagu diputar lagi.";
      val var83: Boolean = `$s`.getIslandOnlyPlaying();
      var var90: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 120959475, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var94: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var68: Function1 = IslandSettingsKt::IslandSettings$lambda$5$4$0;
         var10000 = "Tampil hanya saat memutar";
         var10001 = "Saat musik dijeda, Dynamic Island hilang sampai lagu diputar lagi.";
         var90 = false;
         `$composer`.updateRememberedValue(var68);
         var94 = var68;
      } else {
         var94 = `it$iv`;
      }

      var18 = var94 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var83, var90, var18, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$6$0$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -1,
      1021,
      null
   );
}

fun `IslandSettings$lambda$6$0$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$6$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$6$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -1,
      1019,
      null
   );
}

fun `IslandSettings$lambda$6$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$6$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$6$2$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
      false,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -1,
      1015,
      null
   );
}

fun `IslandSettings$lambda$6$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$6$2$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$6$3$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
      false,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -1,
      1007,
      null
   );
}

fun `IslandSettings$lambda$6$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$6$3$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$6$4$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
      0,
      0,
      0,
      false,
      -1,
      -1,
      -1,
      991,
      null
   );
}

fun `IslandSettings$lambda$6$4$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$6$4$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1828871930, startOffset = 12805, endOffset = 13432)
fun `IslandSettings$lambda$6`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C235@12867L54,235@12815L106,236@12985L56,236@12930L111,237@13115L54,237@13050L119,238@13236L58,238@13178L116,239@13371L55,239@13303L123:IslandSettings.kt#n2ylkx"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1828871930, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:235)");
      }

      var var10000: java.lang.String = "Lagu berganti";
      var var10001: Any = null;
      var var10002: Boolean = `$s`.getIslandToastSong();
      var var10003: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 904302704, "CC(remember):IslandSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = IslandSettingsKt::IslandSettings$lambda$6$0$0;
         var10000 = "Lagu berganti";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var15);
         var10004 = var15;
      } else {
         var10004 = `it$iv`;
      }

      var var4: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Volume berubah";
      var10001 = null;
      var10002 = `$s`.getIslandToastVolume();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 904306482, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var56: Function1 = IslandSettingsKt::IslandSettings$lambda$6$1$0;
         var10000 = "Volume berubah";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var56);
         var10004 = var56;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Sinkronisasi dengan ponsel";
      var10001 = null;
      var10002 = `$s`.getIslandToastSync();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 904310640, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var57: Function1 = IslandSettingsKt::IslandSettings$lambda$6$2$0;
         var10000 = "Sinkronisasi dengan ponsel";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var57);
         var10004 = var57;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Unduhan selesai";
      var10001 = null;
      var10002 = `$s`.getIslandToastDownload();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 904314516, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var58: Function1 = IslandSettingsKt::IslandSettings$lambda$6$3$0;
         var10000 = "Unduhan selesai";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var58);
         var10004 = var58;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 24630, 8);
      var10000 = "Timer tidur";
      var10001 = null;
      var10002 = `$s`.getIslandToastSleep();
      var10003 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 904318833, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var59: Function1 = IslandSettingsKt::IslandSettings$lambda$6$4$0;
         var10000 = "Timer tidur";
         var10001 = null;
         var10003 = false;
         `$composer`.updateRememberedValue(var59);
         var10004 = var59;
      } else {
         var10004 = `it$iv`;
      }

      var4 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var10002, var10003, var4, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$7$0$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
      0,
      0,
      false,
      -1,
      -1,
      -1,
      959,
      null
   );
}

fun `IslandSettings$lambda$7$0$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$7$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$7$1$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
      0,
      false,
      -1,
      -1,
      -1,
      895,
      null
   );
}

fun `IslandSettings$lambda$7$1$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$7$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$7$2$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
      false,
      -1,
      -1,
      -1,
      767,
      null
   );
}

fun `IslandSettings$lambda$7$2$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$7$2$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1257620697, startOffset = 13536, endOffset = 14384)
fun `IslandSettings$lambda$7`(`$hover`: Boolean, `$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C253@14032L53,250@13859L226,257@14328L50,254@14094L284:IslandSettings.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1257620697, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:244)");
      }

      if (`$hover`) {
         `$composer`.startReplaceGroup(778491236);
         ComposerKt.sourceInformation(`$composer`, "248@13786L54,245@13571L269");
         var var10000: java.lang.String = "Klik kiri";
         var var10001: java.lang.String = "Klik di bagian kosong Dynamic Island.";
         val var10002: java.util.List = CollectionsKt.listOf(
            new Pair[]{TuplesKt.to("Sematkan", 0), TuplesKt.to("Putar atau jeda", 1), TuplesKt.to("Buka Auralys", 2)}
         );
         val var10003: Int = RangesKt.coerceIn(`$s`.getIslandClickLeft(), 0, 2);
         var var10004: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1687687695, "CC(remember):IslandSettings.kt#9igjgp");
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10005: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var17: Function1 = IslandSettingsKt::IslandSettings$lambda$7$0$0;
            var10000 = "Klik kiri";
            var10001 = "Klik di bagian kosong Dynamic Island.";
            var10004 = false;
            `$composer`.updateRememberedValue(var17);
            var10005 = var17;
         } else {
            var10005 = `it$iv`;
         }

         val var18: Function1 = var10005 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var10003, var10004, var18, `$composer`, 197046, 16);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(778772809);
         `$composer`.endReplaceGroup();
      }

      var var45: java.lang.String = "Klik tengah";
      var var47: Any = null;
      var var49: java.util.List = CollectionsKt.listOf(
         new Pair[]{TuplesKt.to("Putar atau jeda", 0), TuplesKt.to("Lagu berikutnya", 1), TuplesKt.to("Tidak ada", 2)}
      );
      var var51: Int = RangesKt.coerceIn(`$s`.getIslandClickMid(), 0, 2);
      var var53: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1687695566, "CC(remember):IslandSettings.kt#9igjgp");
      var var27: Any = `$composer`.rememberedValue();
      var var55: Any;
      if (var27 === Composer.Companion.getEmpty()) {
         val var43: Function1 = IslandSettingsKt::IslandSettings$lambda$7$1$0;
         var45 = "Klik tengah";
         var47 = null;
         var53 = false;
         `$composer`.updateRememberedValue(var43);
         var55 = var43;
      } else {
         var55 = var27;
      }

      var var20: Function1 = var55 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var45, (java.lang.String)var47, var49, var51, var53, var20, `$composer`, 197046, 16);
      var45 = "Roda tetikus";
      var47 = "Ke bawah untuk lagu berikutnya, ke atas untuk lagu sebelumnya.";
      var49 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Volume", 0), TuplesKt.to("Ganti lagu", 1), TuplesKt.to("Tidak ada", 2)});
      var51 = RangesKt.coerceIn(`$s`.getIslandWheel(), 0, 2);
      var53 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1687705035, "CC(remember):IslandSettings.kt#9igjgp");
      var27 = `$composer`.rememberedValue();
      if (var27 === Composer.Companion.getEmpty()) {
         val var44: Function1 = IslandSettingsKt::IslandSettings$lambda$7$2$0;
         var45 = "Roda tetikus";
         var47 = "Ke bawah untuk lagu berikutnya, ke atas untuk lagu sebelumnya.";
         var53 = false;
         `$composer`.updateRememberedValue(var44);
         var55 = var44;
      } else {
         var55 = var27;
      }

      var20 = var55 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var45, (java.lang.String)var47, var49, var51, var53, var20, `$composer`, 221622, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$8$0$0$0`(`$v`: Int, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -513,
      1023,
      null
   );
}

fun `IslandSettings$lambda$8$0$0`(v: Int): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$8$0$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$8$1$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -1025,
      1023,
      null
   );
}

fun `IslandSettings$lambda$8$1$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$8$1$0$0);
   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$8$2$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      null,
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
      `$v`,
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
      -1,
      -2049,
      1023,
      null
   );
}

fun `IslandSettings$lambda$8$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(IslandSettingsKt::IslandSettings$lambda$8$2$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 686369464, startOffset = 14480, endOffset = 14953)
fun `IslandSettings$lambda$8`(`$s`: Settings, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C262@14606L51,262@14490L167,263@14741L52,263@14666L127,264@14894L53,264@14802L145:IslandSettings.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(686369464, `$changed`, -1, "com.auralys.desktop.island.IslandSettings.<anonymous> (IslandSettings.kt:262)");
      }

      var var10000: java.lang.String = "Layar";
      var var10001: Any = null;
      val var10002: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Layar utama", 0), TuplesKt.to("Layar tempat kursor", 1)});
      val var10003: Int = if (`$s`.getIslandScreen() == 1) 1 else 0;
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1823904597, "CC(remember):IslandSettings.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var16: Function1 = IslandSettingsKt::IslandSettings$lambda$8$0$0;
         var10000 = "Layar";
         var10001 = null;
         var10004 = false;
         `$composer`.updateRememberedValue(var16);
         var10005 = var16;
      } else {
         var10005 = `it$iv`;
      }

      var var17: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, (java.lang.String)var10001, var10002, var10003, var10004, var17, `$composer`, 197046, 16);
      var10000 = "Sembunyikan saat jendela Auralys aktif";
      var10001 = null;
      val var44: Boolean = `$s`.getIslandHideApp();
      var var46: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1823900276, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var48: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var38: Function1 = IslandSettingsKt::IslandSettings$lambda$8$1$0;
         var10000 = "Sembunyikan saat jendela Auralys aktif";
         var10001 = null;
         var46 = false;
         `$composer`.updateRememberedValue(var38);
         var48 = var38;
      } else {
         var48 = `it$iv`;
      }

      var17 = var48 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var44, var46, var17, `$composer`, 24630, 8);
      var10000 = "Sembunyikan saat aplikasi layar penuh";
      var10001 = null;
      val var45: Boolean = `$s`.getIslandHideFull();
      var var47: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1823895379, "CC(remember):IslandSettings.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var49: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var39: Function1 = IslandSettingsKt::IslandSettings$lambda$8$2$0;
         var10000 = "Sembunyikan saat aplikasi layar penuh";
         var10001 = null;
         var47 = false;
         `$composer`.updateRememberedValue(var39);
         var49 = var39;
      } else {
         var49 = `it$iv`;
      }

      var17 = var49 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.SwitchRow(var10000, (java.lang.String)var10001, var45, var47, var17, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `IslandSettings$lambda$9`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   IslandSettings(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
