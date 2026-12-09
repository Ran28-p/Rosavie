
package com.auralys.desktop

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimatableKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.FlowLayoutKt
import androidx.compose.foundation.layout.FlowRowScope
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
import androidx.compose.material.icons.rounded.AutoAwesomeKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import com.metrolist.innertube.models.SongItem
import java.time.LocalDate
import java.util.ArrayList
import java.util.Arrays
import java.util.Locale
import java.util.NoSuchElementException
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -339492188, startOffset = 2075, endOffset = 5536)
public fun StatsScreen() {
   `$composer` = `$composer`.startRestartGroup(-339492188);
   ComposerKt.sourceInformation(
      `$composer`, "C(StatsScreen)48@2120L7,49@2157L7,50@2182L30,52@2291L53,53@2368L7,54@2465L3069,54@2380L3154:StatsScreen.kt#31dvcs"
   );
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-339492188, `$changed`, -1, "com.auralys.desktop.StatsScreen (StatsScreen.kt:47)");
      }

      val player: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var nav: Nav = (Nav)`$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = nav as Skin;
      val `range$delegate`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `this_$iv`: Any = `$composer`.consume(`range$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var28: PlayerController = `this_$iv` as PlayerController;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 165525282, "CC(remember):StatsScreen.kt#9igjgp");
      var `$this$cache$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$this$cache$iv` === Composer.Companion.getEmpty()) {
         val var44: Any = SnapshotStateKt.mutableStateOf$default(1, null, 2, null);
         `$composer`.updateRememberedValue(var44);
         var10000 = var44;
      } else {
         var10000 = `$this$cache$iv`;
      }

      val var30: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      switch (StatsScreen$lambda$1(var30)) {
         case 0:
            var10000 = 7;
            break;
         case 1:
            var10000 = 30;
            break;
         default:
            var10000 = null;
      }

      val var35: Int = StatsScreen$lambda$1(var30);
      val var38: Int = Store.INSTANCE.getEventRev();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 165528793, "CC(remember):StatsScreen.kt#9igjgp");
      val var45: Boolean = `$composer`.changed(var35) or `$composer`.changed(var38);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var45 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val `value$iv`: Any = Store.stats$default(Store.INSTANCE, (Integer)var10000, null, 0, 6, null);
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      }

      `$this$cache$iv` = var10000 as Stats;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `this_$iv` = NavKt.getLocalNav();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.consume((CompositionLocal)`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      nav = `it$ivxx` as Nav;
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 165537377, "CC(remember):StatsScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(nav) or `$composer`.changed(skin) or `$composer`.changedInstance(`$this$cache$iv`) or `$composer`.changedInstance(
         var28
      );
      `it$ivxx` = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivxx`;
      } else {
         val var26: Function1 = StatsScreenKt::StatsScreen$lambda$4$0;
         var10001 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var26);
         var10009 = var26;
      }

      `this_$iv` = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         (Modifier)var10000,
         (LazyListState)var10001,
         var10002,
         var10003,
         (Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         (Function1)`this_$iv`,
         `$composer`,
         6,
         506
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var55: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var55 != null) {
      var55.updateScope(StatsScreenKt::StatsScreen$lambda$5);
   }
}

private fun formatMinutes(min: Long): String {
   return if (min >= 60L) "${min / 60} j ${min % 60} m" else "$min m";
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1297018126, startOffset = 5725, endOffset = 6914)
private fun RecapEntryCard(onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1297018126);
   ComposerKt.sourceInformation(`$composer`, "C(RecapEntryCard)N(onClick)118@5792L7,119@5816L62,120@5883L1029:StatsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(onClick)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1297018126, `$dirty`, -1, "com.auralys.desktop.RecapEntryCard (StatsScreen.kt:117)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var103: Touch = MotionKt.rememberTouch(onClick, false, 1.01F, 0.99F, null, `$composer`, 3456 or 14 and `$dirty`, 18);
      val var104: Modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)8));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var104);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$RecapEntryCard_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2131922582, "C122@6015L45,121@5953L953:StatsScreen.kt#31dvcs");
      val var110: Modifier = PaddingKt.padding-VpY3zN4(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null).then(var103.getModifier()),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)20)) as Shape,
            false,
            false,
            `$composer`,
            48,
            12
         ),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)16)
      );
      val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var110);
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$RecapEntryCard_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 153265675, "C125@6192L256,128@6461L29,129@6503L271,133@6787L109:StatsScreen.kt#31dvcs");
      var var114: Modifier = BackgroundKt.background-bw27NRU(
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)44)),
         skin.getSheetAlt-0d7_KjU(),
         RoundedCornerShapeKt.getCircleShape() as Shape
      );
      val var118: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var118, false);
      var `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var114);
      var `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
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

      var `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var `$changedxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$RecapEntryCard_u24lambda_u240_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -15399891, "C126@6346L88:StatsScreen.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         AutoAwesomeKt.getAutoAwesome(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)),
         skin.getText-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)), `$composer`, 6);
      var114 = RowScope.weight$default(`$this$RecapEntryCard_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      `$changed$iv$ivxx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var114);
      `factory$iv$iv$ivxx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivxx` = 6 or 896 and `$changed$iv$ivxx` shl 6;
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

      `$this$Layout_u24lambda_u240$iv$ivxx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivxx` = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      `$changedxxx` = 6 or 112 and 0 shr 6;
      val var140: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 978047138, "C130@6549L119,131@6685L75:StatsScreen.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Recap kamu ${LocalDate.now().getYear()}",
         null,
         0L,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         TextOverflow.Companion.getEllipsis-gIe3tQ8(),
         false,
         1,
         0,
         null,
         T.INSTANCE.getSection(),
         `$composer`,
         0,
         24960,
         110590
      );
      TextKt.Text-Nvy7gAk(
         "Lagu, artis, dan menit teratas",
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
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      IconKt.Icon-ww6aTOc(
         KeyboardArrowRightKt.getKeyboardArrowRight(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)),
         skin.getFaint-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

   val var150: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var150 != null) {
      var150.updateScope(StatsScreenKt::RecapEntryCard$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -81751674, startOffset = 6936, endOffset = 7483)
private fun StatTile(label: String, value: String, note: String) {
   `$composer` = `$composer`.startRestartGroup(-81751674);
   ComposerKt.sourceInformation(`$composer`, "C(StatTile)N(label,value,note)140@7020L7,141@7032L449:StatsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(value)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-81751674, `$dirty`, -1, "com.auralys.desktop.StatTile (StatsScreen.kt:139)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var70: Modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)6));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var70);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$StatTile_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1215758194, "C143@7113L45,142@7070L405:StatsScreen.kt#31dvcs");
      val var77: Modifier = PaddingKt.padding-VpY3zN4(
         SurfacesKt.surface(
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)212)),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         ),
         Dp.constructor-impl((float)18),
         Dp.constructor-impl((float)16)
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var77);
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
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StatTile_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1230745234, "C145@7230L48,146@7291L114,147@7418L47:StatsScreen.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         label,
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
         T.INSTANCE.getSmall(),
         `$composer`,
         14 and `$dirty`,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         value,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
         0L,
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
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getDisplay(),
            0L,
            TextUnitKt.getSp(34),
            null,
            null,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0,
            0,
            TextUnitKt.getSp(40),
            null,
            null,
            null,
            0,
            0,
            null,
            16646141,
            null
         ),
         `$composer`,
         48 or 14 and `$dirty` shr 3,
         0,
         131068
      );
      TextKt.Text-Nvy7gAk(
         note,
         null,
         skin.getFaint-0d7_KjU(),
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
         14 and `$dirty` shr 6,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

   val var89: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var89 != null) {
      var89.updateScope(StatsScreenKt::StatTile$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1058372281, startOffset = 7505, endOffset = 8468)
private fun DayChart(values: List<Int>) {
   `$composer` = `$composer`.startRestartGroup(1058372281);
   ComposerKt.sourceInformation(
      `$composer`, "C(DayChart)N(values)154@7564L7,156@7646L27,157@7701L97,157@7678L120,161@7834L632,161@7803L663:StatsScreen.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(values) else `$composer`.changedInstance(values))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1058372281, `$dirty`, -1, "com.auralys.desktop.DayChart (StatsScreen.kt:153)");
      }

      val max: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `invalid$iv`: Any = `$composer`.consume(max);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `invalid$iv` as Skin;
      var var10000: Int = CollectionsKt.maxOrNull(values) as Int;
      val var17: Int = RangesKt.coerceAtLeast((int)(var10000 ?: 0), 1);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -811482572, "CC(remember):StatsScreen.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var30: Any = AnimatableKt.Animatable$default(0.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var30);
         var10000 = (Integer)var30;
      } else {
         var10000 = (Integer)`it$iv`;
      }

      val var18: Animatable = var10000 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var var35: java.util.List = values;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -811480742, "CC(remember):StatsScreen.kt#9igjgp");
      val var22: Boolean = `$composer`.changedInstance(var18);
      `it$iv` = `$composer`.rememberedValue();
      var var38: Any;
      if (!var22 && `it$iv` != Composer.Companion.getEmpty()) {
         var38 = `it$iv`;
      } else {
         var38 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var18, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$reveal = `$reveal`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10000: Animatable = this.$reveal;
                     val var10001: java.lang.Float = Boxing.boxFloat(0.0F);
                     val var10002: Continuation = this as Continuation;
                     this.label = 1;
                     if (var10000.snapTo(var10001, var10002) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  case 2:
                     ResultKt.throwOnFailure(`$result`);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               val var3: Animatable = this.$reveal;
               val var4: java.lang.Float = Boxing.boxFloat(1.0F);
               val var5: AnimationSpec = AnimationSpecKt.tween$default(if (MotionKt.animated()) 700 else 0, 0, null, 6, null) as AnimationSpec;
               val var10005: Continuation = this as Continuation;
               this.label = 2;
               return if (Animatable.animateTo$default(var3, var4, var5, null, null, var10005, 12, null) === var2) var2 else Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$reveal, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         var35 = values;
         `$composer`.updateRememberedValue(var38);
         var38 = var38;
      }

      val var19: Function2 = var38 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var35, var19, `$composer`, 14 and `$dirty`);
      val var36: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -811475951, "CC(remember):StatsScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(values)) or `$composer`.changed(var17) or `$composer`.changedInstance(
         var18
      ) or `$composer`.changed(skin);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$iv` != Composer.Companion.getEmpty()) {
         var38 = `it$iv`;
      } else {
         var38 = StatsScreenKt::DayChart$lambda$2$0;
         `$composer`.updateRememberedValue(var38);
         var38 = var38;
      }

      val var20: Function1 = var38 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var36, var20, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var37: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var37 != null) {
      var37.updateScope(StatsScreenKt::DayChart$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -826522953, startOffset = 8491, endOffset = 9574)
internal fun RankRow(rank: Int, r: Ranked, round: Boolean = ..., onClick: (() -> Unit)?) {
   `$composer` = `$composer`.startRestartGroup(-826522953);
   ComposerKt.sourceInformation(`$composer`, "C(RankRow)N(rank,r,round,onClick)179@8600L7,180@8624L42,181@8671L901:StatsScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(rank)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(r) else `$composer`.changedInstance(r))) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(round)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 4) != 0) {
         round = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-826522953, `$dirty`, -1, "com.auralys.desktop.RankRow (StatsScreen.kt:178)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var75: Touch = MotionKt.rememberTouch(onClick, false, 0.0F, 0.99F, null, `$composer`, 3072 or 14 and `$dirty` shr 9, 22);
      val var79: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU(
            SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-VpY3zN4$default(
                        Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
                     ),
                     0.0F,
                     1,
                     null
                  ),
                  Dp.constructor-impl((float)56)
               )
               .then(var75.getModifier()),
            if (var75.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
         ),
         Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
      );
      val var88: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var88, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var79);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$RankRow_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 340688933, "C191@9051L114,192@9174L36,193@9219L29,194@9257L244,198@9510L56:StatsScreen.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         java.lang.String.valueOf(rank),
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)36)),
         if (rank <= 3) skin.getText-0d7_KjU() else skin.getFaint-0d7_KjU(),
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
         T.INSTANCE.getTitle(),
         `$composer`,
         48,
         0,
         131064
      );
      ComponentsKt.Cover-y0ezcJw(r.getThumb(), Dp.constructor-impl((float)40), null, round, null, false, `$composer`, 48 or 7168 and `$dirty` shl 3, 52);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      val var91: Modifier = RowScope.weight$default(`$this$RankRow_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var91);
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$RankRow_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2028301870, "C195@9299L78,196@9390L101:StatsScreen.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         r.getTitle(),
         null,
         0L,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         TextOverflow.Companion.getEllipsis-gIe3tQ8(),
         false,
         1,
         0,
         null,
         T.INSTANCE.getTitle(),
         `$composer`,
         0,
         24960,
         110590
      );
      TextKt.Text-Nvy7gAk(
         r.getSubtitle(),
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
         TextOverflow.Companion.getEllipsis-gIe3tQ8(),
         false,
         1,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         0,
         24960,
         110586
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "${r.getCount()}×",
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
         T.INSTANCE.getSmall(),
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var108: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var108 != null) {
      var108.updateScope(StatsScreenKt::RankRow$lambda$1);
   }
}

fun `StatsScreen$lambda$1`(`$range$delegate`: MutableState<Integer>): Int {
   return ((`$range$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `StatsScreen$lambda$2`(`$range$delegate`: MutableState<Integer>, var1: Int) {
   `$range$delegate`.setValue(var1);
}

fun `StatsScreen$lambda$4$0$0$0$0`(`$nav`: Nav): Unit {
   `$nav`.push(Route.Recap.INSTANCE);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -280821840, startOffset = 2611, endOffset = 2655)
fun `StatsScreen$lambda$4$0$0`(`$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C57@2628L25,57@2613L40:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-280821840, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:57)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 713151977, "CC(remember):StatsScreen.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10000 = `it$iv`;
      } else {
         val `value$iv`: Any = StatsScreenKt::StatsScreen$lambda$4$0$0$0$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      }

      val var4: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      RecapEntryCard(var4, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `StatsScreen$lambda$4$0$1$0$0$0$0`(`$i`: Int, `$range$delegate`: MutableState): Unit {
   StatsScreen$lambda$2(`$range$delegate`, `$i`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1513363505, startOffset = 2792, endOffset = 3065)
fun `StatsScreen$lambda$4$0$1`(`$range$delegate`: MutableState, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C60@2806L249:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1513363505, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:60)");
      }

      val var52: Modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)8));
      val var54: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var54, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var52);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$StatsScreen_u24lambda_u244_u240_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2084338117, "C:StatsScreen.kt#31dvcs");
      `$composer`.startReplaceGroup(759974521);
      ComposerKt.sourceInformation(`$composer`, "*61@3026L13,61@3002L37");
      val var56: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{"7 hari", "30 hari", "Semua"});
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var37: Int = `index$iv`++;
         if (var37 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val label: java.lang.String = `item$iv` as java.lang.String;
         var var58: java.lang.String = `item$iv` as java.lang.String;
         val var59: Boolean = StatsScreen$lambda$1(`$range$delegate`) == var37;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1930038152, "CC(remember):StatsScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composerx`.changed(var37);
         val `it$iv`: Any = `$composerx`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var49: Function0 = StatsScreenKt::StatsScreen$lambda$4$0$1$0$0$0$0;
            var58 = label;
            `$composerx`.updateRememberedValue(var49);
            var10002 = var49;
         }

         val var51: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         WidgetsKt.Chip(var58, var59, var51, `$composerx`, 0);
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2129154101, startOffset = 3232, endOffset = 3567)
fun `StatsScreen$lambda$4$0$2`(`$skin`: Skin, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C67@3250L303:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2129154101, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:67)");
      }

      val var6: Locale = Locale.forLanguageTag("id-ID");
      val var8: Array<Any> = new Object[]{15000};
      val var10000: java.lang.String = java.lang.String.format(var6, "%,d", Arrays.copyOf(var8, var8.length));
      TextKt.Text-Nvy7gAk(
         "Dihitung dari $var10000 putaran terakhir. Yang lebih lama terhapus sendiri.",
         PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, ComponentsKt.getGutter(), 0.0F, 2, null),
         `$skin`.getFaint-0d7_KjU(),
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
         0,
         0,
         131064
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
@FunctionKeyMeta(key = 443853719, startOffset = 3993, endOffset = 4323)
fun `StatsScreen$lambda$4$0$3$0`(`$stats`: Stats, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C79@4011L68,80@4096L53,81@4166L56,82@4239L70:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            443853719, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:79)"
         );
      }

      StatTile("Waktu dengar", formatMinutes(`$stats`.getTotalMinutes()), "total", `$composer`, 390);
      StatTile("Putaran", java.lang.String.valueOf(`$stats`.getPlays()), "kali diputar", `$composer`, 390);
      StatTile("Lagu berbeda", java.lang.String.valueOf(`$stats`.getUniqueSongs()), "lagu", `$composer`, 390);
      StatTile("Hari aktif", java.lang.String.valueOf(`$stats`.getActiveDays()), "hari ada yang diputar", `$composer`, 390);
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
@FunctionKeyMeta(key = -987418446, startOffset = 3806, endOffset = 4333)
fun `StatsScreen$lambda$4$0$3`(`$stats`: Stats, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C78@3993L330,78@3820L503:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-987418446, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:78)");
      }

      FlowLayoutKt.FlowRow(
         PaddingKt.padding-VpY3zN4(
            Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)6)), Dp.constructor-impl((float)8)
         ),
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)0)) as androidx.compose.foundation.layout.Arrangement.Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)0)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(443853719, true, StatsScreenKt::StatsScreen$lambda$4$0$3$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         56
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
@FunctionKeyMeta(key = 806766899, startOffset = 4347, endOffset = 4679)
fun `StatsScreen$lambda$4$0$4`(`$stats`: Stats, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C86@4361L64,87@4438L30,88@4553L45,88@4481L188:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(806766899, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:86)");
      }

      ComponentsKt.SectionHeader(
         "14 hari terakhir",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)22), 0.0F, 0.0F, 13, null),
         null,
         `$composer`,
         54,
         4
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      val var36: Modifier = PaddingKt.padding-3ABfNKs(
         SurfacesKt.surface(
            SizeKt.height-3ABfNKs(
               SizeKt.fillMaxWidth$default(
                  PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, ComponentsKt.getGutter(), 0.0F, 2, null), 0.0F, 1, null
               ),
               Dp.constructor-impl((float)150)
            ),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            48,
            12
         ),
         Dp.constructor-impl((float)18)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var36);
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
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StatsScreen_u24lambda_u244_u240_u244_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1396395412, "C89@4633L22:StatsScreen.kt#31dvcs");
      DayChart(`$stats`.getLast14(), `$composer`, 0);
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

   return Unit.INSTANCE;
}

fun `StatsScreen$lambda$4$0$5$0$0$0`(`$player`: PlayerController, `$stats`: Stats, `$i`: Int): Unit {
   val `$this$map$iv`: java.lang.Iterable = `$stats`.getTopSongs();
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

   label22:
   for (Object item$iv$iv : $this$map$iv) {
      val it: Ranked = `item$iv$iv` as Ranked;

      val `$this$first$iv`: java.lang.Iterable;
      for (Object element$iv : $this$first$iv) {
         if ((`element$iv` as PlayEvent).getId() == it.getKey()) {
            `destination$iv$iv`.add(
               StoreKt.toSong(
                  new SavedSong(
                     (`element$iv` as PlayEvent).getId(),
                     (`element$iv` as PlayEvent).getTitle(),
                     (`element$iv` as PlayEvent).getArtist(),
                     (`element$iv` as PlayEvent).getThumb(),
                     null,
                     (`element$iv` as PlayEvent).getArtistId(),
                     null,
                     null,
                     192,
                     null
                  )
               )
            );
            continue label22;
         }
      }

      throw new NoSuchElementException("Collection contains no element matching the predicate.");
   }

   `$player`.play(`destination$iv$iv` as MutableList<SongItem>, `$i`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1719677305, startOffset = 4952, endOffset = 5179)
fun `StatsScreen$lambda$4$0$5$0`(
   `$i`: Int, `$r`: Ranked, `$player`: PlayerController, `$stats`: Stats, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C99@4992L169,99@4974L187:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1719677305, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:99)"
         );
      }

      val var10000: Int = `$i` + 1;
      var var10001: Ranked = `$r`;
      var var10002: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -952517406, "CC(remember):StatsScreen.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changedInstance(`$stats`) or `$composer`.changed(`$i`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10003: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10003 = `it$iv`;
      } else {
         val var18: Function0 = StatsScreenKt::StatsScreen$lambda$4$0$5$0$0$0;
         var10001 = `$r`;
         var10002 = false;
         `$composer`.updateRememberedValue(var18);
         var10003 = var18;
      }

      val var7: Function0 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      RankRow(var10000, var10001, var10002, var7, `$composer`, Ranked.$stable shl 3, 4);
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
@FunctionKeyMeta(key = -781104646, startOffset = 5465, endOffset = 5516)
fun `StatsScreen$lambda$4$0$6$0`(`$i`: Int, `$r`: Ranked, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C108@5467L47:StatsScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -781104646, `$changed`, -1, "com.auralys.desktop.StatsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StatsScreen.kt:108)"
         );
      }

      RankRow(`$i` + 1, `$r`, true, null, `$composer`, 3456 or Ranked.$stable shl 3, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `StatsScreen$lambda$4$0`(
   `$stats`: Stats, `$nav`: Nav, `$range$delegate`: MutableState, `$skin`: Skin, `$player`: PlayerController, `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$StatsScreenKt.INSTANCE.getLambda$1862312185$AuralysDesktop_app(), 3, null);
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-280821840, true, StatsScreenKt::StatsScreen$lambda$4$0$0) as Function3,
      3,
      null
   );
   if (!(Store.INSTANCE.getListeningDays() as java.util.Collection).isEmpty()) {
      LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$StatsScreenKt.INSTANCE.getLambda$1525193684$AuralysDesktop_app(), 3, null);
   }

   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(1513363505, true, StatsScreenKt::StatsScreen$lambda$4$0$1) as Function3,
      3,
      null
   );
   if (StatsScreen$lambda$1(`$range$delegate`) == 2 && Store.INSTANCE.getHistoryFull()) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-2129154101, true, StatsScreenKt::StatsScreen$lambda$4$0$2) as Function3,
         3,
         null
      );
   }

   if (Store.INSTANCE.getEvents().isEmpty()) {
      LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$StatsScreenKt.INSTANCE.getLambda$-334968756$AuralysDesktop_app(), 3, null);
      return Unit.INSTANCE;
   } else {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-987418446, true, StatsScreenKt::StatsScreen$lambda$4$0$3) as Function3,
         3,
         null
      );
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(806766899, true, StatsScreenKt::StatsScreen$lambda$4$0$4) as Function3,
         3,
         null
      );
      if (!`$stats`.getTopSongs().isEmpty()) {
         LazyListScope.item$default(
            `$this$LazyColumn`, null, null, ComposableSingletons$StatsScreenKt.INSTANCE.getLambda$1459216589$AuralysDesktop_app(), 3, null
         );
         val `$this$forEachIndexed$iv`: java.lang.Iterable = `$stats`.getTopSongs();
         var `index$iv`: Int = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            val var11: Int = `index$iv`++;
            if (var11 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            LazyListScope.item$default(
               `$this$LazyColumn`,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(1719677305, true, StatsScreenKt::StatsScreen$lambda$4$0$5$0) as Function3,
               3,
               null
            );
         }
      }

      if (!`$stats`.getTopArtists().isEmpty()) {
         LazyListScope.item$default(
            `$this$LazyColumn`, null, null, ComposableSingletons$StatsScreenKt.INSTANCE.getLambda$-1041565362$AuralysDesktop_app(), 3, null
         );
         val var15: java.lang.Iterable = `$stats`.getTopArtists();
         var var17: Int = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            val var20: Int = var17++;
            if (var20 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            LazyListScope.item$default(
               `$this$LazyColumn`,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(-781104646, true, StatsScreenKt::StatsScreen$lambda$4$0$6$0) as Function3,
               3,
               null
            );
         }
      }

      return Unit.INSTANCE;
   }
}

fun `StatsScreen$lambda$5`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StatsScreen(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `RecapEntryCard$lambda$1`(`$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RecapEntryCard(`$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StatTile$lambda$1`(
   `$label`: java.lang.String, `$value`: java.lang.String, `$note`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   StatTile(`$label`, `$value`, `$note`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `DayChart$lambda$2$0`(`$values`: java.util.List, `$max`: Int, `$reveal`: Animatable, `$skin`: Skin, `$this$Canvas`: DrawScope): Unit {
   val n: Int = `$values`.size();
   val gap: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)8));
   val var40: Float = (java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - gap * (n - 1)) / n;
   val var42: java.lang.Iterable = `$values`;
   var var43: Int = 0;

   for (Object item$iv : $this$forEachIndexed$iv) {
      val var44: Int = var43++;
      if (var44 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      val var45: Int = (`item$iv` as java.lang.Number).intValue();
      val h: Float = RangesKt.coerceAtLeast(
            java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * ((float)var45 / (float)`$max`),
            `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)3))
         )
         * (`$reveal`.getValue() as java.lang.Number).floatValue();
      val var54: Float = var44 * (var40 + gap);
      val var55: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - h;
      val color: Long = if (var45 == 0)
         `$skin`.getHairline-0d7_KjU()
         else
         (if (var44 == n - 1) `$skin`.getInk-0d7_KjU() else Color.copy-wmQWz5c$default(`$skin`.getInk-0d7_KjU(), 0.25F, 0.0F, 0.0F, 0.0F, 14, null));
      val var10002: Long = Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(var54) shl 32 or (long)java.lang.Float.floatToRawIntBits(var55) and 4294967295L
      );
      val var10003: Long = Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(var40) shl 32 or (long)java.lang.Float.floatToRawIntBits(h) and 4294967295L
      );
      val var48: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)4));
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$Canvas`,
         color,
         var10002,
         var10003,
         CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(var48) shl 32 or (long)java.lang.Float.floatToRawIntBits(var48) and 4294967295L),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
   }

   return Unit.INSTANCE;
}

fun `DayChart$lambda$3`(`$values`: java.util.List, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   DayChart(`$values`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `RankRow$lambda$1`(
   `$rank`: Int, `$r`: Ranked, `$round`: Boolean, `$onClick`: Function0, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   RankRow(`$rank`, `$r`, `$round`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
