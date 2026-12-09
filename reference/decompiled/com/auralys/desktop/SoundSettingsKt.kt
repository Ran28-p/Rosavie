
package com.auralys.desktop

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
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import java.util.ArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1976154568, startOffset = 1016, endOffset = 1971)
public fun SoundSettingsGroups() {
   `$composer` = `$composer`.startRestartGroup(-1976154568);
   ComposerKt.sourceInformation(`$composer`, "C(SoundSettingsGroups)25@1110L859,25@1075L894:SoundSettings.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1976154568, `$changed`, -1, "com.auralys.desktop.SoundSettingsGroups (SoundSettings.kt:23)");
      }

      SoundGroup(
         "Volume dan peralihan",
         ComposableLambdaKt.rememberComposableLambda(1430372870, true, SoundSettingsKt::SoundSettingsGroups$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SoundSettingsKt::SoundSettingsGroups$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 753047533, startOffset = 1993, endOffset = 2367)
private fun SoundGroup(title: String, content: (ColumnScope) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(753047533);
   ComposerKt.sourceInformation(`$composer`, "C(SoundGroup)N(title,content)42@2095L7,43@2107L258:SoundSettings.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(753047533, `$dirty`, -1, "com.auralys.desktop.SoundGroup (SoundSettings.kt:41)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var61: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var61);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SoundGroup_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1913642719, "C44@2124L105,45@2269L45,45@2238L121:SoundSettings.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         title,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)4), 0.0F, 0.0F, Dp.constructor-impl((float)8), 6, null),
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
         T.INSTANCE.getChip(),
         `$composer`,
         48 or 14 and `$dirty`,
         0,
         131064
      );
      val var66: Modifier = PaddingKt.padding-VpY3zN4$default(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         ),
         0.0F,
         Dp.constructor-impl((float)4),
         1,
         null
      );
      val var68: Int = 7168 and `$dirty` shl 6;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and var68 shr 3 or 112 and var68 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and var68 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var66);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      content.invoke(ColumnScopeInstance.INSTANCE, `$composer`, 6 or 112 and var68 shr 6);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

   val var75: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var75 != null) {
      var75.updateScope(SoundSettingsKt::SoundGroup$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 797454608, startOffset = 2389, endOffset = 3098)
private fun SoundRow(title: String, note: String? = ..., divider: Boolean = ..., trailing: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(797454608);
   ComposerKt.sourceInformation(`$composer`, "C(SoundRow)N(title,note,divider,trailing)51@2525L7,52@2537L559:SoundSettings.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var6 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(trailing)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 2) != 0) {
         note = null;
      }

      if ((var6 and 4) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(797454608, `$dirty`, -1, "com.auralys.desktop.SoundRow (SoundSettings.kt:50)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var100: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var100);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SoundRow_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 705332069, "C53@2554L424:SoundSettings.kt#31dvcs");
      val var105: Modifier = PaddingKt.padding-VpY3zN4(
         SizeKt.heightIn-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56), 0.0F, 2, null
         ),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)10)
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var105);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$SoundRow_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1673129990, "C54@2713L232,58@2958L10:SoundSettings.kt#31dvcs");
      val var113: Modifier = PaddingKt.padding-qDBjuR0$default(
         RowScope.weight$default(`$this$SoundRow_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         0.0F,
         0.0F,
         Dp.constructor-impl((float)16),
         0.0F,
         11,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var113);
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

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SoundRow_u24lambda_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 983643948, "C55@2780L28:SoundSettings.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         title, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 14 and `$dirty`, 0, 131070
      );
      if (note != null) {
         `$composer`.startReplaceGroup(983704490);
         ComposerKt.sourceInformation(`$composer`, "56@2843L88");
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
         `$composer`.startReplaceGroup(983789058);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      trailing.invoke(`$composer`, 14 and `$dirty` shr 9);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (divider) {
         `$composer`.startReplaceGroup(-1362706848);
         ComposerKt.sourceInformation(`$composer`, "60@3000L90");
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
         `$composer`.startReplaceGroup(705847164);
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

   val var120: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var120 != null) {
      var120.updateScope(SoundSettingsKt::SoundRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -908737734, startOffset = 3120, endOffset = 3321)
private fun SoundSwitchRow(title: String, note: String? = ..., checked: Boolean, divider: Boolean = ..., onChange: (Boolean) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-908737734);
   ComposerKt.sourceInformation(`$composer`, "C(SoundSwitchRow)N(title,note,checked,divider,onChange)66@3285L36,66@3254L67:SoundSettings.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var7 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(checked)) 256 else 128;
   }

   if ((var7 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if ((var7 and 2) != 0) {
         note = null;
      }

      if ((var7 and 8) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-908737734, `$dirty`, -1, "com.auralys.desktop.SoundSwitchRow (SoundSettings.kt:66)");
      }

      SoundRow(
         title,
         note,
         divider,
         ComposableLambdaKt.rememberComposableLambda(1966504085, true, SoundSettingsKt::SoundSwitchRow$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3072 or 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` shr 3,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SoundSettingsKt::SoundSwitchRow$lambda$1);
   }
}

@Composable
@FunctionKeyMeta(key = -312606231, startOffset = 3343, endOffset = 3672)
private fun <T> SoundChoiceRow(title: String, note: String? = ..., options: List<Pair<String, T>>, selected: T, divider: Boolean = ..., onSelect: (T) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-312606231);
   ComposerKt.sourceInformation(`$composer`, "C(SoundChoiceRow)N(title,note,options,selected,divider,onSelect)70@3533L137,70@3502L168:SoundSettings.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var8 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(options) else `$composer`.changedInstance(options))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if ((if ((`$changed` and 4096) == 0) `$composer`.changed(selected) else `$composer`.changedInstance(selected))) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onSelect)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 2) != 0) {
         note = null;
      }

      if ((var8 and 16) != 0) {
         divider = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-312606231, `$dirty`, -1, "com.auralys.desktop.SoundChoiceRow (SoundSettings.kt:69)");
      }

      SoundRow(
         title,
         note,
         divider,
         ComposableLambdaKt.rememberComposableLambda(749974830, true, SoundSettingsKt::SoundChoiceRow$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3072 or 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` shr 6,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(SoundSettingsKt::SoundChoiceRow$lambda$1);
   }
}

fun `SoundSettingsGroups$lambda$0$1$0$0`(`$v`: java.lang.String, it: Settings): Settings {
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
      `$v`,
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
      -257,
      -1,
      1023,
      null
   );
}

fun `SoundSettingsGroups$lambda$0$1$0`(v: java.lang.String): Unit {
   Store.INSTANCE.update(SoundSettingsKt::SoundSettingsGroups$lambda$0$1$0$0);
   Engine.INSTANCE.syncPrefs();
   return Unit.INSTANCE;
}

fun `SoundSettingsGroups$lambda$0$2$0$0`(`$v`: Int, it: Settings): Settings {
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
      `$v`,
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
      -1025,
      -1,
      1023,
      null
   );
}

fun `SoundSettingsGroups$lambda$0$2$0`(v: Int): Unit {
   Store.INSTANCE.update(SoundSettingsKt::SoundSettingsGroups$lambda$0$2$0$0);
   Engine.INSTANCE.syncPrefs();
   return Unit.INSTANCE;
}

fun `SoundSettingsGroups$lambda$0$3$0$0`(`$v`: Boolean, it: Settings): Settings {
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
      `$v`,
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
      -513,
      -1,
      1023,
      null
   );
}

fun `SoundSettingsGroups$lambda$0$3$0`(v: Boolean): Unit {
   Store.INSTANCE.update(SoundSettingsKt::SoundSettingsGroups$lambda$0$3$0$0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1430372870, startOffset = 1110, endOffset = 1969)
fun `SoundSettingsGroups$lambda$0`(`$s`: Settings, `$this$SoundGroup`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C27@1352L103,27@1191L264,32@1709L102,32@1584L227,36@1913L50,36@1820L143:SoundSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1430372870, `$changed`, -1, "com.auralys.desktop.SoundSettingsGroups.<anonymous> (SoundSettings.kt:26)");
      }

      val changes: java.lang.Iterable = LoudnessLevel.getEntries() as java.lang.Iterable;
      val `invalid$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(changes, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `invalid$iv`.add(TuplesKt.to((var11 as LoudnessLevel).getLabel(), (var11 as LoudnessLevel).name()));
      }

      val levels: java.util.List = `invalid$iv` as java.util.List;
      var var10000: java.lang.String = "Tingkat kelantangan";
      var var10001: java.lang.String = if (`$s`.getNormalize()) null else "Berlaku jika Samakan volume lagu menyala.";
      var var10002: java.util.List = levels;
      val var10003: java.lang.String = LoudnessLevel.Companion.parse(`$s`.getLoudnessLevel()).name();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 198801197, "CC(remember):SoundSettings.kt#9igjgp");
      val var28: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (var28 === Composer.Companion.getEmpty()) {
         val var19: Function1 = SoundSettingsKt::SoundSettingsGroups$lambda$0$1$0;
         var10000 = "Tingkat kelantangan";
         var10002 = levels;
         var10004 = false;
         `$composer`.updateRememberedValue(var19);
         var10005 = var19;
      } else {
         var10005 = var28;
      }

      val var20: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SoundChoiceRow(var10000, var10001, var10002, var10003, var10004, var20, `$composer`, 196614, 16);
      val var21: java.util.List = CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("Tanpa jeda", 0),
            TuplesKt.to("2 dtk", 2),
            TuplesKt.to("4 dtk", 4),
            TuplesKt.to("6 dtk", 6),
            TuplesKt.to("8 dtk", 8),
            TuplesKt.to("12 dtk", 12)
         }
      );
      var10000 = "Peralihan lagu";
      var10001 = "Crossfade: akhir lagu dan awal lagu berikutnya saling menumpuk.";
      var10002 = var21;
      val var54: Int = `$s`.getCrossfadeSec();
      var10004 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 198812620, "CC(remember):SoundSettings.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var47: Function1 = SoundSettingsKt::SoundSettingsGroups$lambda$0$2$0;
         var10000 = "Peralihan lagu";
         var10001 = "Crossfade: akhir lagu dan awal lagu berikutnya saling menumpuk.";
         var10002 = var21;
         var10004 = false;
         `$composer`.updateRememberedValue(var47);
         var10005 = var47;
      } else {
         var10005 = `it$ivx`;
      }

      var var23: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SoundChoiceRow(var10000, var10001, var10002, var54, var10004, var23, `$composer`, 197046, 16);
      var10000 = "Lewati hening di awal dan akhir lagu";
      var10001 = null;
      val var53: Boolean = `$s`.getSkipSilence();
      var var55: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 198819096, "CC(remember):SoundSettings.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      val var57: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var46: Function1 = SoundSettingsKt::SoundSettingsGroups$lambda$0$3$0;
         var10000 = "Lewati hening di awal dan akhir lagu";
         var10001 = null;
         var55 = false;
         `$composer`.updateRememberedValue(var46);
         var57 = var46;
      } else {
         var57 = `it$ivx`;
      }

      var23 = var57 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SoundSwitchRow(var10000, var10001, var53, var55, var23, `$composer`, 27702, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SoundSettingsGroups$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SoundSettingsGroups(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SoundGroup$lambda$1`(`$title`: java.lang.String, `$content`: Function3, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SoundGroup(`$title`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SoundRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$divider`: Boolean,
   `$trailing`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SoundRow(`$title`, `$note`, `$divider`, `$trailing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1966504085, startOffset = 3285, endOffset = 3321)
fun `SoundSwitchRow$lambda$0`(`$checked`: Boolean, `$onChange`: Function1, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C66@3287L32:SoundSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1966504085, `$changed`, -1, "com.auralys.desktop.SoundSwitchRow.<anonymous> (SoundSettings.kt:66)");
      }

      WidgetsKt.AuralysSwitch(`$checked`, `$onChange`, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SoundSwitchRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$checked`: Boolean,
   `$divider`: Boolean,
   `$onChange`: Function1,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SoundSwitchRow(`$title`, `$note`, `$checked`, `$divider`, `$onChange`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `SoundChoiceRow$lambda$0$2$0`(`$onSelect`: Function1, `$options`: java.util.List, i: Int): Unit {
   `$onSelect`.invoke((`$options`.get(i) as Pair).getSecond());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 749974830, startOffset = 3533, endOffset = 3670)
fun `SoundChoiceRow$lambda$0`(`$options`: java.util.List, `$onSelect`: Function1, `$selected`: Any, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C71@3627L36,71@3543L121:SoundSettings.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(749974830, `$changed`, -1, "com.auralys.desktop.SoundChoiceRow.<anonymous> (SoundSettings.kt:71)");
      }

      val `$this$indexOfFirst$iv`: java.lang.Iterable = `$options`;
      val `$i$f$cache`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$options`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `$i$f$cache`.add((var11 as Pair).getFirst() as java.lang.String);
      }

      val var14: java.util.List = `$i$f$cache` as java.util.List;
      var `invalid$iv`: Int = 0;
      val var20: java.util.Iterator = `$options`.iterator();

      var var10000: Int;
      while (true) {
         if (!var20.hasNext()) {
            var10000 = -1;
            break;
         }

         if ((var20.next() as Pair).getSecond() == `$selected`) {
            var10000 = `invalid$iv`;
            break;
         }

         `invalid$iv`++;
      }

      var var28: java.util.List = var14;
      var var10001: Int = var10000;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -828691054, "CC(remember):SoundSettings.kt#9igjgp");
      val var19: Boolean = `$composer`.changed(`$onSelect`) or `$composer`.changedInstance(`$options`);
      val var23: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var19 && var23 != Composer.Companion.getEmpty()) {
         var10002 = var23;
      } else {
         val var16: Function1 = SoundSettingsKt::SoundChoiceRow$lambda$0$2$0;
         var28 = var14;
         var10001 = var10000;
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      }

      val var17: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Segmented(var28, var10001, var17, null, `$composer`, 0, 8);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SoundChoiceRow$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$options`: java.util.List,
   `$selected`: Any,
   `$divider`: Boolean,
   `$onSelect`: Function1,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SoundChoiceRow(
      `$title`, `$note`, `$options`, `$selected`, `$divider`, `$onSelect`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}
