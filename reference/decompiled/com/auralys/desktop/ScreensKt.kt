
package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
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
import androidx.compose.material.icons.rounded.CloseKt
import androidx.compose.material.icons.rounded.HistoryKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.SearchKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.ProgressIndicatorKt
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
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.Route.Mood
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import com.metrolist.innertube.pages.BrowseResult
import com.metrolist.innertube.pages.ChartsPage
import com.metrolist.innertube.pages.ExplorePage
import com.metrolist.innertube.pages.ChartsPage.ChartSection
import com.metrolist.innertube.pages.HomePage.Section
import com.metrolist.innertube.pages.MoodAndGenres.Item
import java.util.ArrayList
import java.util.Calendar
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2063204377, startOffset = 2292, endOffset = 2512)
public fun Loading() {
   `$composer` = `$composer`.startRestartGroup(2063204377);
   ComposerKt.sourceInformation(`$composer`, "C(Loading)54@2333L7,55@2345L165:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2063204377, `$changed`, -1, "com.auralys.desktop.Loading (Screens.kt:53)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var38: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val `contentAlignment$iv`: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`contentAlignment$iv`, false);
      val `$changed$iv$iv`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var38);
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
      val `$changedx`: Int = 6 or 112 and 54 shr 6;
      val `$this$Loading_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1560016356, "C55@2412L96:Screens.kt#31dvcs");
      ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)34)),
         skin.getInk-0d7_KjU(),
         Dp.constructor-impl((float)3),
         0L,
         0,
         0.0F,
         `$composer`,
         390,
         56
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

   val var42: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var42 != null) {
      var42.updateScope(ScreensKt::Loading$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -296584310, startOffset = 2526, endOffset = 3051)
public fun Failure(message: String, onRetry: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-296584310);
   ComposerKt.sourceInformation(`$composer`, "C(Failure)N(message,onRetry)60@2603L7,61@2615L434:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(message)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onRetry)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-296584310, `$dirty`, -1, "com.auralys.desktop.Failure (Screens.kt:59)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var42: Modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)40));
      val var43: Vertical = Arrangement.INSTANCE.getCenter() as Vertical;
      val var44: Horizontal = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(var43, var44, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3);
      val `$changed$iv$iv`: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var42);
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
      val `$changedx`: Int = 6 or 112 and 438 shr 6;
      val `$this$Failure_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 559478637, "C62@2765L52,63@2826L167,64@3002L41:Screens.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Halaman tidak bisa dimuat",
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
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSection(),
         `$composer`,
         6,
         0,
         131070
      );
      TextKt.Text-Nvy7gAk(
         message,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, Dp.constructor-impl((float)16), 5, null),
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getBody(),
         `$composer`,
         48 or 14 and `$dirty`,
         0,
         130040
      );
      WidgetsKt.Pill("Coba lagi", onRetry, null, null, true, false, false, `$composer`, 24582 or 112 and `$dirty`, 108);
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

   val var50: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var50 != null) {
      var50.updateScope(ScreensKt::Failure$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -408670605, startOffset = 3152, endOffset = 3741)
public fun Empty(title: String, note: String, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-408670605);
   ComposerKt.sourceInformation(`$composer`, "C(Empty)N(title,note,modifier)71@3249L7,72@3261L478:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-408670605, `$dirty`, -1, "com.auralys.desktop.Empty (Screens.kt:70)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var47: Modifier = PaddingKt.padding-VpY3zN4(
         SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), Dp.constructor-impl((float)40), Dp.constructor-impl((float)48)
      );
      val var50: Horizontal = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), var50, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var47);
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
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$Empty_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -788299410, "C73@3401L32,74@3442L133,75@3584L149:Screens.kt#31dvcs");
      BrandKt.StripedSun-RIQooxk(SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)76)), 0L, 0L, `$composer`, 6, 6);
      TextKt.Text-Nvy7gAk(
         title,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)20), 0.0F, 0.0F, 13, null),
         0L,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSection(),
         `$composer`,
         48 or 14 and `$dirty`,
         0,
         130044
      );
      TextKt.Text-Nvy7gAk(
         note,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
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
         130040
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

   val var61: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var61 != null) {
      var61.updateScope(ScreensKt::Empty$lambda$1);
   }
}

@Composable
@FunctionKeyMeta(key = -344663785, startOffset = 5203, endOffset = 5326)
public fun rememberPageScroll(key: Any): LazyListState {
   ComposerKt.sourceInformationMarkerStart(`$composer`, -344663785, "C(rememberPageScroll)N(key)117@5286L40:Screens.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-344663785, `$changed`, -1, "com.auralys.desktop.rememberPageScroll (Screens.kt:117)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, -509412897, "CC(remember):Screens.kt#9igjgp");
   val `invalid$iv`: Boolean = `$composer`.changed(key);
   val `it$iv`: Any = `$composer`.rememberedValue();
   val var10000: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var10000 = `it$iv`;
   } else {
      val `value$iv`: Any = PageMemory.INSTANCE.scroll(key);
      `$composer`.updateRememberedValue(`value$iv`);
      var10000 = `value$iv`;
   }

   val var4: LazyListState = var10000 as LazyListState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var4;
}

@Composable
@FunctionKeyMeta(key = 777844434, startOffset = 6009, endOffset = 7265)
public fun <T> LoadPage(key: Any?, load: (Continuation<Result<T>>) -> Any?, content: (T) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(777844434);
   ComposerKt.sourceInformation(`$composer`, "C(LoadPage)N(key,load,content)144@6152L63,145@6234L47,146@6301L35,147@6370L736,147@6341L765:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(key)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(load) else `$composer`.changedInstance(load))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(777844434, `$dirty`, -1, "com.auralys.desktop.LoadPage (Screens.kt:142)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 184196209, "CC(remember):Screens.kt#9igjgp");
      val d: Boolean = `$composer`.changed(key);
      val `$this$cache$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!d && `$this$cache$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$this$cache$iv`;
      } else {
         val `it$iv`: Any = SnapshotStateKt.mutableStateOf$default(PageMemory.INSTANCE.get(key), null, 2, null);
         `$composer`.updateRememberedValue(`it$iv`);
         var10000 = `it$iv`;
      }

      val `failed$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 184198817, "CC(remember):Screens.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(key);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val var41: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var41);
         var10000 = var41;
      }

      val `attempt$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 184200949, "CC(remember):Screens.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changed(key);
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxx`;
      } else {
         val var45: Any = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
         `$composer`.updateRememberedValue(var45);
         var10000 = var45;
      }

      val var24: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = key;
      var var10001: Int = LoadPage$lambda$7(var24);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 184203858, "CC(remember):Screens.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = `$composer`.changed(`failed$delegate`) or `$composer`.changed(var24) or `$composer`.changed(`attempt$delegate`) or (
         (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(load)
      ) or `$composer`.changedInstance(key);
      `it$ivxx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivxxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var20: Function2 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`failed$delegate`, var24, `attempt$delegate`, load, key, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$data$delegate = `$data$delegate`;
                  this.$attempt$delegate = `$attempt$delegate`;
                  this.$failed$delegate = `$failed$delegate`;
                  this.$load = `$load`;
                  this.$key = `$key`;
               }

               // $VF: Handled exception range with multiple entry points by splitting it
               // $VF: Duplicated exception handlers to handle obfuscated exceptions
               public final Object invokeSuspend(Object $result) {
                  var var3: Any;
                  label66: {
                     var var10000: Backend;
                     label70: {
                        val var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              if (ScreensKt.access$LoadPage$lambda$1(this.$data$delegate) != null
                                 && ScreensKt.access$LoadPage$lambda$7(this.$attempt$delegate) == 0) {
                                 return Unit.INSTANCE;
                              }

                              ScreensKt.access$LoadPage$lambda$5(this.$failed$delegate, null);

                              try {
                                 var10000 = Backend.INSTANCE;
                                 val var10001: Continuation = this as Continuation;
                                 this.label = 1;
                                 var10000 = var10000.await(var10001);
                              } catch (var14: CancellationException) {
                                 throw var14;
                              } catch (var15: Exception) {
                                 var3 = Result.constructor-impl(ResultKt.createFailure(var15));
                                 break label66;
                              }

                              if (var10000 === var9) {
                                 return var9;
                              }
                              break;
                           case 1:
                              try {
                                 ResultKt.throwOnFailure(`$result`);
                                 break;
                              } catch (var16: CancellationException) {
                                 throw var16;
                              } catch (var17: Exception) {
                                 var3 = Result.constructor-impl(ResultKt.createFailure(var17));
                                 break label66;
                              }
                           case 2:
                              try {
                                 ResultKt.throwOnFailure(`$result`);
                                 var10000 = (Backend)`$result`;
                                 break label70;
                              } catch (var18: CancellationException) {
                                 throw var18;
                              } catch (var19: Exception) {
                                 var3 = Result.constructor-impl(ResultKt.createFailure(var19));
                                 break label66;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           val var10002: Function2 = (new Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object>(this.$load, null) {
                              int label;

                              {
                                 super(2, `$completionx`);
                                 this.$load = `$load`;
                              }

                              public final Object invokeSuspend(Object $result) {
                                 val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 var var10000: Any;
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure(`$result`);
                                       var10000 = this.$load;
                                       this.label = 1;
                                       var10000 = (Function1)var10000.invoke(this);
                                       if (var10000 === var2) {
                                          return var2;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure(`$result`);
                                       var10000 = (Function1)`$result`;
                                       break;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 return var10000;
                              }

                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return (new <anonymous constructor>(this.$load, `$completion`)) as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super Result<? extends T>> p2) {
                                 return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }
                           }) as Function2;
                           val var10003: Continuation = this as Continuation;
                           this.label = 2;
                           var10000 = (Backend)ErrorsKt.withLimit(40000L, "Server tidak menjawab", var10002, var10003);
                        } catch (var12: CancellationException) {
                           throw var12;
                        } catch (var13: Exception) {
                           var3 = Result.constructor-impl(ResultKt.createFailure(var13));
                           break label66;
                        }

                        if (var10000 === var9) {
                           return var9;
                        }
                     }

                     try {
                        var3 = (var10000 as Result).unbox-impl();
                     } catch (var10: CancellationException) {
                        throw var10;
                     } catch (var11: Exception) {
                        var3 = Result.constructor-impl(ResultKt.createFailure(var11));
                     }
                  }

                  val e: Any = this.$key;
                  val var5: MutableState = this.$data$delegate;
                  val var6: MutableState = this.$failed$delegate;
                  val var23: java.lang.Throwable = Result.exceptionOrNull-impl(var3);
                  if (var23 == null) {
                     ScreensKt.access$LoadPage$lambda$2(var5, var3);
                     if (var3 != null) {
                        PageMemory.INSTANCE.put(e, var3);
                     }
                  } else {
                     ScreensKt.access$LoadPage$lambda$5(var6, Errors.INSTANCE.friendly(var23, "memuat halaman"));
                  }

                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$data$delegate, this.$attempt$delegate, this.$failed$delegate, this.$load, this.$key, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         var10000 = key;
         `$composer`.updateRememberedValue(var20);
         var10002 = var20;
      }

      val var25: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var10001, var25, `$composer`, 14 and `$dirty`);
      val var26: Any = LoadPage$lambda$1(`failed$delegate`);
      if (var26 != null) {
         `$composer`.startReplaceGroup(184228284);
         ComposerKt.sourceInformation(`$composer`, "170@7156L10");
         content.invoke(var26, `$composer`, 112 and `$dirty` shr 3);
         `$composer`.endReplaceGroup();
      } else if (LoadPage$lambda$4(`attempt$delegate`) == null) {
         `$composer`.startReplaceGroup(184231010);
         ComposerKt.sourceInformation(`$composer`, "172@7241L16");
         ShelfSkeletons(`$composer`, 0);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(184229489);
         ComposerKt.sourceInformation(`$composer`, "171@7211L13,171@7193L31");
         var10000 = LoadPage$lambda$4(`attempt$delegate`);
         ComposerKt.sourceInformationMarkerStart(`$composer`, 184230047, "CC(remember):Screens.kt#9igjgp");
         val `invalid$ivxxxx`: Boolean = `$composer`.changed(var24);
         val `it$ivxxx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivxxxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
            var10001 = (Integer)`it$ivxxx`;
         } else {
            val var53: Function0 = ScreensKt::LoadPage$lambda$10$0;
            `$composer`.updateRememberedValue(var53);
            var10001 = var53;
         }

         val var28: Function0 = var10001 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Failure((java.lang.String)var10000, var28, `$composer`, 0);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var52: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var52 != null) {
      var52.updateScope(ScreensKt::LoadPage$lambda$11);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1521273547, startOffset = 7279, endOffset = 7697)
public fun ShelfSkeletons() {
   `$composer` = `$composer`.startRestartGroup(-1521273547);
   ComposerKt.sourceInformation(`$composer`, "C(ShelfSkeletons)178@7306L389:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1521273547, `$changed`, -1, "com.auralys.desktop.ShelfSkeletons (Screens.kt:177)");
      }

      val var69: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)30), 0.0F, 0.0F, 13, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var69);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$ShelfSkeletons_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -909961661, "C:Screens.kt#31dvcs");
      `$composer`.startReplaceGroup(-2107563584);
      ComposerKt.sourceInformation(`$composer`, "*180@7465L10,180@7392L84,181@7489L190");
      val var30: Byte = 2;

      for (int var31 = 0; var31 < var30; var31++) {
         BoxKt.Box(
            WidgetsKt.skeleton(
               SizeKt.size-VpY3zN4(
                  PaddingKt.padding-qDBjuR0$default(
                     Modifier.Companion as Modifier, ComponentsKt.getGutter(), 0.0F, 0.0F, Dp.constructor-impl((float)14), 6, null
                  ),
                  Dp.constructor-impl((float)180),
                  Dp.constructor-impl((float)24)
               ),
               `$composerx`,
               0
            ),
            `$composerx`,
            0
         );
         val var74: Modifier = PaddingKt.padding-qDBjuR0$default(
            Modifier.Companion as Modifier, ComponentsKt.getGutter(), 0.0F, 0.0F, Dp.constructor-impl((float)30), 6, null
         );
         val var79: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(var79, Alignment.Companion.getTop(), `$composerx`, 14 and 48 shr 3 or 112 and 48 shr 3);
         val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var74);
         val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composerx`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composerx`.startReusableNode();
         if (`$composerx`.getInserting()) {
            `$composerx`.createNode(`factory$iv$iv$ivx`);
         } else {
            `$composerx`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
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
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 48 shr 6;
         val `$composerxx`: Composer = `$composerx`;
         val `$this$ShelfSkeletons_u24lambda_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -366587299, "C:Screens.kt#31dvcs");
         `$composerx`.startReplaceGroup(-1258751386);
         ComposerKt.sourceInformation(`$composerx`, "*182@7652L10,182@7626L37");
         val var62: Byte = 6;

         for (int var63 = 0; var63 < var62; var63++) {
            BoxKt.Box(
               WidgetsKt.skeleton(SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)160)), `$composerxx`, 6), `$composerxx`, 0
            );
         }

         `$composerxx`.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         `$composerx`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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

   val var85: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var85 != null) {
      var85.updateScope(ScreensKt::ShelfSkeletons$lambda$1);
   }
}

private fun greeting(): String {
   val var0: Int = Calendar.getInstance().get(11);
   return if (4 <= var0 && var0 < 11)
      "Selamat pagi"
      else
      (if (11 <= var0 && var0 < 15) "Selamat siang" else (if (15 <= var0 && var0 < 18) "Selamat sore" else "Selamat malam"));
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -492982940, startOffset = 8030, endOffset = 11319)
public fun HomeScreen() {
   `$composer` = `$composer`.startRestartGroup(-492982940);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(HomeScreen)200@8072L7,201@8109L7,203@8242L115,204@8382L89,205@8491L47,206@8557L42,207@8619L30,208@8666L24,234@9712L173,234@9688L197,242@9973L26,242@10051L1266,242@9930L1387:Screens.kt#31dvcs"
   );
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-492982940, `$changed`, -1, "com.auralys.desktop.HomeScreen (Screens.kt:199)");
      }

      val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `failed$delegate`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `failed$delegate` as Nav;
      val sections: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `attempt$delegate`: Any = `$composer`.consume(sections);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var35: PlayerController = `attempt$delegate` as PlayerController;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310195881, "CC(remember):Screens.kt#9igjgp");
      var scope: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (scope === Composer.Companion.getEmpty()) {
         val `$this$cache$iv`: SnapshotStateList = SnapshotStateKt.mutableStateListOf();
         if (HomeMemory.INSTANCE.fresh()) {
            `$this$cache$iv`.addAll(HomeMemory.INSTANCE.getSections());
         }

         `$composer`.updateRememberedValue(`$this$cache$iv`);
         var10000 = `$this$cache$iv`;
      } else {
         var10000 = scope;
      }

      val var36: SnapshotStateList = var10000 as SnapshotStateList;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310191427, "CC(remember):Screens.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val `invalid$iv`: Any = SnapshotStateKt.mutableStateOf$default(
            if (!(var36 as java.util.Collection).isEmpty()) HomeMemory.INSTANCE.getContinuation() else null, null, 2, null
         );
         `$composer`.updateRememberedValue(`invalid$iv`);
         var10000 = `invalid$iv`;
      } else {
         var10000 = `it$ivx`;
      }

      val var38: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310187981, "CC(remember):Screens.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var70: Any = SnapshotStateKt.mutableStateOf$default(var36.isEmpty(), null, 2, null);
         `$composer`.updateRememberedValue(var70);
         var10000 = var70;
      } else {
         var10000 = `it$ivxx`;
      }

      `failed$delegate` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310185874, "CC(remember):Screens.kt#9igjgp");
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val var72: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var72);
         var10000 = var72;
      } else {
         var10000 = `it$ivxxx`;
      }

      `attempt$delegate` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310183902, "CC(remember):Screens.kt#9igjgp");
      val `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         val var76: Any = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
         `$composer`.updateRememberedValue(var76);
         var10000 = var76;
      } else {
         var10000 = `it$ivxxxx`;
      }

      scope = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      val `value$iv`: Any = `$composer`.rememberedValue();
      if (`value$iv` === Composer.Companion.getEmpty()) {
         val var83: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var83);
         var10000 = var83;
      } else {
         var10000 = `value$iv`;
      }

      val var22: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = HomeScreen$lambda$11((MutableState<Integer>)scope);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310148783, "CC(remember):Screens.kt#9igjgp");
      val var63: Boolean = `$composer`.changedInstance(var22);
      val `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      var var93: Any;
      if (!var63 && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var93 = `it$ivxxxxx`;
      } else {
         var93 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
               var36,
               (MutableState<Integer>)scope,
               var38,
               var22,
               (MutableState<java.lang.Boolean>)`failed$delegate`,
               (MutableState<java.lang.String>)`attempt$delegate`,
               null
            ) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$sections = `$sections`;
                  this.$attempt$delegate = `$attempt$delegate`;
                  this.$continuation$delegate = `$continuation$delegate`;
                  this.$scope = `$scope`;
                  this.$loading$delegate = `$loading$delegate`;
                  this.$failed$delegate = `$failed$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        if (ScreensKt.access$HomeScreen$lambda$11(this.$attempt$delegate) == 0 && !(this.$sections as java.util.Collection).isEmpty()) {
                           return Unit.INSTANCE;
                        }

                        this.$sections.clear();
                        ScreensKt.access$HomeScreen$lambda$3(this.$continuation$delegate, null);
                        ScreensKt.access$HomeScreen$load(
                           this.$scope, this.$loading$delegate, this.$failed$delegate, this.$sections, this.$continuation$delegate, null
                        );
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (
                     new <anonymous constructor>(
                        this.$sections,
                        this.$attempt$delegate,
                        this.$continuation$delegate,
                        this.$scope,
                        this.$loading$delegate,
                        this.$failed$delegate,
                        `$completion`
                     )
                  ) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var93);
         var93 = var93;
      }

      `it$ivx` = var93 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivx`, `$composer`, 0);
      `it$ivx` = Store.INSTANCE.recentSongs(12);
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var93 = rememberPageScroll("home", `$composer`, 6);
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1310136842, "CC(remember):Screens.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`it$ivx`) or `$composer`.changedInstance(nav) or `$composer`.changedInstance(var22);
      val `it$ivxxxxxx`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivx` && `it$ivxxxxxx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivxxxxxx`;
      } else {
         val var33: Function1 = ScreensKt::HomeScreen$lambda$14$0;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var33);
         var10009 = var33;
      }

      `it$ivxx` = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         (Modifier)var10000,
         (LazyListState)var93,
         var10002,
         var10003,
         (Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         (Function1)`it$ivxx`,
         `$composer`,
         6,
         504
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var92: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var92 != null) {
      var92.updateScope(ScreensKt::HomeScreen$lambda$15);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -975593326, startOffset = 11465, endOffset = 12617)
private fun ContinueCard(songs: List<SongItem>) {
   `$composer` = `$composer`.startRestartGroup(-975593326);
   ComposerKt.sourceInformation(`$composer`, "C(ContinueCard)N(songs)270@11532L7,271@11569L7,274@11731L68,276@11887L45,275@11804L811:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-975593326, `$dirty`, -1, "com.auralys.desktop.ContinueCard (Screens.kt:269)");
      }

      val player: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `verticalAlignment$iv`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `verticalAlignment$iv` as Skin;
      val song: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(song);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var74: PlayerController = `$composer$iv` as PlayerController;
      val var75: SongItem = CollectionsKt.first(songs) as SongItem;
      CoverTintKt.PageTintEffect(if (var74.getCurrent() == null) var75.getThumbnail() else null, `$composer`, 0);
      val var79: Modifier = PaddingKt.padding-3ABfNKs(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(
               PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)6)), 0.0F, 1, null
            ),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24)) as Shape,
            false,
            false,
            `$composer`,
            48,
            12
         ),
         Dp.constructor-impl((float)16)
      );
      `verticalAlignment$iv` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), (androidx.compose.ui.Alignment.Vertical)`verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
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
      val `$this$ContinueCard_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2130424183, "C279@12021L59,280@12089L29,281@12127L362,286@12512L49,286@12498L111:Screens.kt#31dvcs");
      ComponentsKt.Cover-y0ezcJw(
         var75.getThumbnail(), Dp.constructor-impl((float)96), null, false, Dp.box-impl(Dp.constructor-impl((float)16)), true, `$composer`, 221232, 12
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)), `$composer`, 6);
      val var89: Modifier = RowScope.weight$default(`$this$ContinueCard_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var89);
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
      val `$this$ContinueCard_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1761198507, "C282@12169L54,283@12236L124,284@12373L106:Screens.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Lanjutkan",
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
      TextKt.Text-Nvy7gAk(
         var75.getTitle(),
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, 0.0F, 13, null),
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
         48,
         24960,
         110588
      );
      TextKt.Text-Nvy7gAk(
         ComponentsKt.artistsOf(var75),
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
      var var107: java.lang.String = "Putar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1315634177, "CC(remember):Screens.kt#9igjgp");
      val var96: Boolean = `$composer`.changedInstance(var74) or ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(songs));
      val var94: Any = `$composer`.rememberedValue();
      var var111: Any;
      if (!var96 && var94 != Composer.Companion.getEmpty()) {
         var111 = var94;
      } else {
         var111 = ScreensKt::ContinueCard$lambda$0$1$0;
         var107 = "Putar";
         `$composer`.updateRememberedValue(var111);
         var111 = var111;
      }

      val var90: Function0 = var111 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var107, var90, null, PlayArrowKt.getPlayArrow(Rounded.INSTANCE), true, false, false, `$composer`, 24582, 100);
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
      var108.updateScope(ScreensKt::ContinueCard$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -611544665, startOffset = 12757, endOffset = 12790)
public fun StreakCard() {
   `$composer` = `$composer`.startRestartGroup(-611544665);
   ComposerKt.sourceInformation(`$composer`, "C(StreakCard)292@12776L14:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-611544665, `$changed`, -1, "com.auralys.desktop.StreakCard (Screens.kt:292)");
      }

      StreakKt.StreakBanner(`$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(ScreensKt::StreakCard$lambda$0);
   }
}

@Composable
@FunctionKeyMeta(key = 1495273724, startOffset = 12882, endOffset = 14200)
public fun ExploreScreen() {
   `$composer` = `$composer`.startRestartGroup(1495273724);
   ComposerKt.sourceInformation(`$composer`, "C(ExploreScreen)298@12927L7,301@12989L286,306@13283L915,299@12939L1259:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1495273724, `$changed`, -1, "com.auralys.desktop.ExploreScreen (Screens.kt:297)");
      }

      val `this_$iv`: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$iv`: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `it$iv` as Nav;
      var var10000: java.lang.String = "explore";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1855991686, "CC(remember):Screens.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      var var18: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var18 = (
            new Function1<Continuation<? super Result<? extends Pair<? extends ExplorePage, ? extends ChartsPage>>>, Object>(null) {
               Object L$0;
               int label;

               {
                  super(1, `$completion`);
               }

               public final Object invokeSuspend(Object $result) {
                  var explore: Any;
                  var var10000: YouTube;
                  label42: {
                     val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = YouTube.INSTANCE;
                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           var10000 = var10000.explore-IoAF18A(var10001);
                           if (var10000 === var4) {
                              return var4;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = (`$result` as Result).unbox-impl();
                           break;
                        case 2:
                           explore = this.L$0;
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = (YouTube)(`$result` as Result).unbox-impl();
                           break label42;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     explore = var10000;
                     val var7: YouTube = YouTube.INSTANCE;
                     val var10002: Continuation = this as Continuation;
                     this.L$0 = var10000;
                     this.label = 2;
                     var10000 = (YouTube)YouTube.getChartsPage-gIAlu-s$default(var7, null, var10002, 1, null);
                     if (var10000 === var4) {
                        return var4;
                     }
                  }

                  if (Result.isFailure-impl(explore) && Result.isFailure-impl(var10000)) {
                     var var9: java.lang.Throwable = Result.exceptionOrNull-impl(explore);
                     if (var9 == null) {
                        var9 = new Exception("gagal");
                     }

                     var10000 = (YouTube)Result.constructor-impl(ResultKt.createFailure(var9));
                  } else {
                     var10000 = (YouTube)Result.constructor-impl(
                        TuplesKt.to(if (Result.isFailure-impl(explore)) null else explore, if (Result.isFailure-impl(var10000)) null else var10000)
                     );
                  }

                  return Result.box-impl(var10000);
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(Continuation<? super Result<Pair<ExplorePage, ChartsPage>>> p1) {
                  return (this.create(p1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function1;
         var10000 = "explore";
         `$composer`.updateRememberedValue(var18);
         var18 = var18;
      } else {
         var18 = `it$iv`;
      }

      val var12: Function1 = var18 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LoadPage(
         var10000,
         var12,
         ComposableLambdaKt.rememberComposableLambda(-1963920026, true, ScreensKt::ExploreScreen$lambda$1, `$composer`, 54) as Function3,
         `$composer`,
         390
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var17: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var17 != null) {
      var17.updateScope(ScreensKt::ExploreScreen$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1876119068, startOffset = 14222, endOffset = 15279)
private fun MoodWall(moods: List<Item>) {
   `$composer` = `$composer`.startRestartGroup(1876119068);
   ComposerKt.sourceInformation(`$composer`, "C(MoodWall)N(moods)328@14323L7,333@14552L725,329@14370L907:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(moods) else `$composer`.changedInstance(moods))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1876119068, `$dirty`, -1, "com.auralys.desktop.MoodWall (Screens.kt:327)");
      }

      val `$this$dp$iv`: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var9: Any = `$composer`.consume(`$this$dp$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      FlowLayoutKt.FlowRow(
         PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, ComponentsKt.getGutter(), 0.0F, 2, null),
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(1903042391, true, ScreensKt::MoodWall$lambda$0, `$composer`, 54) as Function3,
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

   val var14: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var14 != null) {
      var14.updateScope(ScreensKt::MoodWall$lambda$1);
   }
}

@Composable
@FunctionKeyMeta(key = -871328443, startOffset = 15293, endOffset = 15865)
public fun MoodScreen(route: Mood) {
   `$composer` = `$composer`.startRestartGroup(-871328443);
   ComposerKt.sourceInformation(`$composer`, "C(MoodScreen)N(route)353@15352L7,354@15393L48,354@15443L420,354@15364L499:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-871328443, `$dirty`, -1, "com.auralys.desktop.MoodScreen (Screens.kt:352)");
      }

      val `this_$iv`: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$iv`: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `it$iv` as Nav;
      var var10000: Route.Mood = route;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 171992245, "CC(remember):Screens.kt#9igjgp");
      val var16: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(route);
      `it$iv` = `$composer`.rememberedValue();
      var var20: Any;
      if (!var16 && `it$iv` != Composer.Companion.getEmpty()) {
         var20 = `it$iv`;
      } else {
         var20 = (new Function1<Continuation<? super Result<? extends BrowseResult>>, Object>(route, null) {
            int label;

            {
               super(1, `$completionx`);
               this.$route = `$route`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = YouTube.INSTANCE;
                     val var10001: java.lang.String = this.$route.getBrowseId();
                     val var10002: java.lang.String = this.$route.getParams();
                     val var10003: Continuation = this as Continuation;
                     this.label = 1;
                     var10000 = (YouTube)var10000.browse-0E7RQCE(var10001, var10002, var10003);
                     if (var10000 === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = (YouTube)(`$result` as Result).unbox-impl();
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Result.box-impl(var10000);
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$route, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(Continuation<? super Result<BrowseResult>> p1) {
               return (this.create(p1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function1;
         var10000 = route;
         `$composer`.updateRememberedValue(var20);
         var20 = var20;
      }

      val var15: Function1 = var20 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LoadPage(
         var10000,
         var15,
         ComposableLambdaKt.rememberComposableLambda(787494216, true, ScreensKt::MoodScreen$lambda$1, `$composer`, 54) as Function3,
         `$composer`,
         384 or Route.Mood.$stable or 14 and `$dirty`
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var19: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var19 != null) {
      var19.updateScope(ScreensKt::MoodScreen$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 261549361, startOffset = 20947, endOffset = 23922)
public fun SearchScreen(model: SearchModel, playing: String?) {
   `$composer` = `$composer`.startRestartGroup(261549361);
   ComposerKt.sourceInformation(`$composer`, "C(SearchScreen)N(model,playing)490@21029L7,491@21060L7,492@21072L2848:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(model)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(261549361, `$dirty`, -1, "com.auralys.desktop.SearchScreen (Screens.kt:489)");
      }

      val nav: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(nav);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val `modifier$iv`: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var118: Nav = `$changed$iv` as Nav;
      val var119: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var119);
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
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$SearchScreen_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1893010711, "C493@21113L388:Screens.kt#31dvcs");
      val var125: Modifier = PaddingKt.padding-qDBjuR0(
         Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)12), ComponentsKt.getGutter(), Dp.constructor-impl((float)14)
      );
      val var128: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(var128, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$composer$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `compositeKeyHash$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `localMap$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var125);
      val `materialized$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$composer$iv$iv$iv`: Int = 6 or 896 and `$composer$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`materialized$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val var56: Int = 14 and `$composer$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val var59: Int = 6 or 112 and 48 shr 6;
      val `$changedxx`: Composer = `$composer`;
      val `$composerx`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -677978427, "C:Screens.kt#31dvcs");
      `$composer`.startReplaceGroup(2056340330);
      ComposerKt.sourceInformation(`$composer`, "*495@21359L118,495@21329L148");
      val var63: java.lang.Iterable = SearchModel.Companion.getFilters();
      var `$i$f$forEach`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val `$this$dp$iv`: Int = `$i$f$forEach`++;
         if (`$this$dp$iv` < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val `$composer$ivx`: java.lang.String = (var67 as Pair).component1() as java.lang.String;
         var var246: java.lang.String = `$composer$ivx`;
         val var10001: Boolean = model.getFilter() == `$this$dp$iv`;
         ComposerKt.sourceInformationMarkerStart(`$changedxx`, 2001127408, "CC(remember):Screens.kt#9igjgp");
         val `$i$f$Row`: Boolean = `$composer`.changedInstance(model) or `$composer`.changed(`$this$dp$iv`);
         val `modifier$iv$iv`: Any = `$changedxx`.rememberedValue();
         val var10002: Any;
         if (!`$i$f$Row` && `modifier$iv$iv` != Composer.Companion.getEmpty()) {
            var10002 = `modifier$iv$iv`;
         } else {
            val `$changed$iv$ivx`: Function0 = ScreensKt::SearchScreen$lambda$0$0$0$0$0;
            var246 = `$composer$ivx`;
            `$changedxx`.updateRememberedValue(`$changed$iv$ivx`);
            var10002 = `$changed$iv$ivx`;
         }

         val `compositeKeyHash$iv$ivxx`: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$changedxx`);
         WidgetsKt.Chip(var246, var10001, `compositeKeyHash$iv$ivxx`, `$changedxx`, 0);
      }

      `$changedxx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$changedxx`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var126: java.util.List = model.getResults();
      if (model.getShowSuggestions() && !model.getSuggestions().isEmpty()) {
         `$composer`.startReplaceGroup(-1601488016);
         ComposerKt.sourceInformation(`$composer`, "504@21640L1045");
         val var133: Modifier = PaddingKt.padding-VpY3zN4$default(
            Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         val var182: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var133);
         val var191: Function0 = ComposeUiNode.Companion.getConstructor();
         val var193: Int = 6 or 896 and var182 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var191);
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
         val var200: Int = 14 and var193 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val var204: Int = 6 or 112 and 0 shr 6;
         val var206: Composer = `$composer`;
         val var208: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1648142593, "C:Screens.kt#31dvcs");
         `$composer`.startReplaceGroup(-1992827982);
         ComposerKt.sourceInformation(`$composer`, "*506@21799L32,506@21785L67,507@21877L768");

         val var212: java.lang.Iterable;
         for (Object element$iv : var212) {
            val var220: java.lang.String = var217 as java.lang.String;
            ComposerKt.sourceInformationMarkerStart(var206, -1509975043, "CC(remember):Screens.kt#9igjgp");
            val var227: Boolean = `$composer`.changedInstance(model) or `$composer`.changed(var220);
            val `$changed$ivxx`: Any = var206.rememberedValue();
            val var252: Any;
            if (!var227 && `$changed$ivxx` != Composer.Companion.getEmpty()) {
               var252 = `$changed$ivxx`;
            } else {
               val var235: Any = ScreensKt::SearchScreen$lambda$0$1$0$0$0;
               var206.updateRememberedValue(var235);
               var252 = var235;
            }

            val var236: Function0 = var252 as Function0;
            ComposerKt.sourceInformationMarkerEnd(var206);
            val var241: Touch = MotionKt.rememberTouch(var236, false, 0.0F, 0.99F, null, var206, 3072, 22);
            val var240: Modifier = PaddingKt.padding-VpY3zN4$default(
               BackgroundKt.background-bw27NRU$default(
                  ClipKt.clip(
                     SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)44))
                        .then(var241.getModifier()),
                     RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
                  ),
                  if (var241.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
                  null,
                  2,
                  null
               ),
               Dp.constructor-impl((float)12),
               0.0F,
               2,
               null
            );
            val var228: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(
               var206, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            val `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
               Arrangement.INSTANCE.getStart(), var228, var206, 14 and 384 shr 3 or 112 and 384 shr 3
            );
            val var242: Int = 112 and 384 shl 3;
            ComposerKt.sourceInformationMarkerStart(var206, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(var206, 0));
            val `localMap$iv$ivxx`: CompositionLocalMap = var206.getCurrentCompositionLocalMap();
            val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(var206, var240);
            val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
            val `$changed$iv$iv$ivx`: Int = 6 or 896 and var242 shl 6;
            ComposerKt.sourceInformationMarkerStart(var206, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
            if (var206.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            var206.startReusableNode();
            if (var206.getInserting()) {
               var206.createNode(`factory$iv$iv$ivx`);
            } else {
               var206.useNode();
            }

            val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(var206);
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
            );
            androidx.compose.runtime.Updater.set-impl(
               `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
            );
            androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
            val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
            ComposerKt.sourceInformationMarkerStart(var206, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            val `$changedxxx`: Int = 6 or 112 and 384 shr 6;
            val `$this$SearchScreen_u24lambda_u240_u241_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
            ComposerKt.sourceInformationMarkerStart(var206, 7065792, "C517@22425L84,518@22538L29,519@22596L23:Screens.kt#31dvcs");
            IconKt.Icon-ww6aTOc(
               SearchKt.getSearch(Rounded.INSTANCE),
               null,
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)19)),
               skin.getFaint-0d7_KjU(),
               var206,
               432,
               0
            );
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), var206, 6);
            TextKt.Text-Nvy7gAk(
               var220, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getBody(), var206, 0, 0, 131070
            );
            ComposerKt.sourceInformationMarkerEnd(var206);
            ComposerKt.sourceInformationMarkerEnd(var206);
            var206.endNode();
            ComposerKt.sourceInformationMarkerEnd(var206);
            ComposerKt.sourceInformationMarkerEnd(var206);
            ComposerKt.sourceInformationMarkerEnd(var206);
         }

         var206.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd(var206);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else if (model.getLoading()) {
         `$composer`.startReplaceGroup(-1601454537);
         ComposerKt.sourceInformation(`$composer`, "523@22715L124");
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val var131: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivxxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         val var181: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var131);
         val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
         val var192: Int = 6 or 896 and var181 shl 6;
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
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivxxx`: Int = 14 and var192 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val var203: Int = 6 or 112 and 0 shr 6;
         val var205: Composer = `$composer`;
         val var207: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -159897298, "C:Screens.kt#31dvcs");
         `$composer`.startReplaceGroup(-1667725963);
         ComposerKt.sourceInformation(`$composer`, "*523@22824L10,523@22736L99");
         val var211: Byte = 7;

         for (int var213 = 0; var213 < var211; var213++) {
            BoxKt.Box(
               WidgetsKt.skeleton(
                  SizeKt.height-3ABfNKs(
                     SizeKt.fillMaxWidth$default(
                        PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)5)), 0.0F, 1, null
                     ),
                     Dp.constructor-impl((float)46)
                  ),
                  var205,
                  0
               ),
               var205,
               0
            );
         }

         var205.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd(var205);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else if (model.getFailed() != null) {
         `$composer`.startReplaceGroup(-1601449470);
         ComposerKt.sourceInformation(`$composer`, "524@22900L15,524@22876L39");
         val var248: java.lang.String = model.getFailed();
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1601448726, "CC(remember):Screens.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(model);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         var var260: Any;
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var260 = `it$ivx`;
         } else {
            var260 = ScreensKt::SearchScreen$lambda$0$3$0;
            `$composer`.updateRememberedValue(var260);
            var260 = var260;
         }

         val var130: Function0 = var260 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Failure(var248, var130, `$composer`, 0);
         `$composer`.endReplaceGroup();
      } else if (var126 == null) {
         `$composer`.startReplaceGroup(-1601447216);
         ComposerKt.sourceInformation(`$composer`, "525@22947L21");
         RecentSearches(model, `$composer`, 14 and `$dirty`);
         `$composer`.endReplaceGroup();
      } else if (var126.isEmpty()) {
         `$composer`.startReplaceGroup(-1601445403);
         ComposerKt.sourceInformation(`$composer`, "526@23002L74");
         Empty("Tidak ada hasil", "Coba kata kunci lain atau filter yang berbeda.", null, `$composer`, 54, 4);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1894917024);
         ComposerKt.sourceInformation(`$composer`, "529@23311L579,529@23180L710");
         val var136: java.lang.Iterable = var126;
         val var154: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (var43 is SongItem) {
               var154.add(var43);
            }
         }

         val var129: java.util.List = var154 as java.util.List;
         val var247: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
         var var258: Any = null;
         val var263: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(
            Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)),
            0.0F,
            Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)),
            ComponentsKt.getDockPad(),
            2,
            null
         );
         var var10003: Boolean = false;
         var var10004: Any = null;
         var var10005: Any = null;
         var var10006: Any = null;
         var var10007: Boolean = false;
         var var10008: Any = null;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1601435010, "CC(remember):Screens.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(var126) or `$composer`.changedInstance(var118) or `$composer`.changedInstance(var129) or (
               `$dirty` and 112
            )
            == 32 or `$composer`.changedInstance(model);
         `measurePolicy$ivx` = (MeasurePolicy)`$composer`.rememberedValue();
         val var10009: Any;
         if (!`invalid$ivx` && `measurePolicy$ivx` != Composer.Companion.getEmpty()) {
            var10009 = `measurePolicy$ivx`;
         } else {
            val var115: Function1 = ScreensKt::SearchScreen$lambda$0$4$0;
            var258 = null;
            var10003 = false;
            var10004 = null;
            var10005 = null;
            var10006 = null;
            var10007 = false;
            var10008 = null;
            `$composer`.updateRememberedValue(var115);
            var10009 = var115;
         }

         val var139: Function1 = var10009 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         LazyDslKt.LazyColumn(
            var247,
            (LazyListState)var258,
            var263,
            var10003,
            (Vertical)var10004,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var139,
            `$composer`,
            6,
            506
         );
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

   val var117: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var117 != null) {
      var117.updateScope(ScreensKt::SearchScreen$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -822696101, startOffset = 23944, endOffset = 25517)
private fun RecentSearches(model: SearchModel) {
   `$composer` = `$composer`.startRestartGroup(-822696101);
   ComposerKt.sourceInformation(`$composer`, "C(RecentSearches)N(model)546@24010L7,552@24196L1319:Screens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(model)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-822696101, `$dirty`, -1, "com.auralys.desktop.RecentSearches (Screens.kt:545)");
      }

      val recent: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(recent);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      if (Store.INSTANCE.getSettings().getRecentSearches().isEmpty()) {
         `$composer`.startReplaceGroup(-1856004989);
         ComposerKt.sourceInformation(`$composer`, "549@24101L69");
         Empty("Cari apa hari ini?", "Ketik di kolom cari, lalu tekan Enter.", null, `$composer`, 54, 4);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var160: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var160 != null) {
            var160.updateScope(ScreensKt::RecentSearches$lambda$0);
         }

         return;
      }

      `$composer`.startReplaceGroup(-1855908889);
      `$composer`.endReplaceGroup();
      val var91: Modifier = PaddingKt.padding-VpY3zN4$default(
         Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)12)), 0.0F, 2, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var91);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$RecentSearches_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1161307887, "C553@24260L283,557@24552L29:Screens.kt#31dvcs");
      val var98: Modifier = PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)12), 0.0F, 2, null);
      val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$i$f$Row`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var98);
      val `measurePolicy$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$ivx`: Int = 6 or 896 and `$i$f$Row` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`measurePolicy$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `compositeKeyHash$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`compositeKeyHash$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(`compositeKeyHash$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      androidx.compose.runtime.Updater.set-impl(`compositeKeyHash$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`compositeKeyHash$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `materialized$iv$ivx`: Int = 14 and `$changed$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changed$iv$iv$ivx`: Int = 6 or 112 and 390 shr 6;
      val `$this$Layout_u24lambda_u240$iv$ivx`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -706798107, "C554@24364L77,555@24474L58,555@24454L79:Screens.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Pencarian terakhir",
         RowScope.weight$default(`$this$Layout_u24lambda_u240$iv$ivx`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
         T.INSTANCE.getSection(),
         `$composer`,
         6,
         0,
         131068
      );
      var var151: java.lang.String = "Hapus semua";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1085582127, "CC(remember):Screens.kt#9igjgp");
      val `$composerxx`: Any = `$composer`.rememberedValue();
      var var162: Any;
      if (`$composerxx` === Composer.Companion.getEmpty()) {
         var162 = ScreensKt::RecentSearches$lambda$1$0$0$0;
         var151 = "Hapus semua";
         `$composer`.updateRememberedValue(var162);
         var162 = var162;
      } else {
         var162 = `$composerxx`;
      }

      val var132: Function0 = var162 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var151, var132, null, null, false, false, false, `$composer`, 54, 124);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
      `$composer`.startReplaceGroup(-1284377087);
      ComposerKt.sourceInformation(`$composer`, "*559@24650L32,559@24636L68,560@24717L782");

      for (Object element$iv : var100) {
         val var105: java.lang.String = `element$iv` as java.lang.String;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 948845857, "CC(remember):Screens.kt#9igjgp");
         val `verticalAlignment$ivx`: Boolean = `$composer`.changedInstance(model) or `$composer`.changed(var105);
         val `$changed$ivx`: Any = `$composerx`.rememberedValue();
         if (!`verticalAlignment$ivx` && `$changed$ivx` != Composer.Companion.getEmpty()) {
            var151 = (java.lang.String)`$changed$ivx`;
         } else {
            val var117: Any = ScreensKt::RecentSearches$lambda$1$1$0$0;
            `$composerx`.updateRememberedValue(var117);
            var151 = (java.lang.String)var117;
         }

         val var118: Function0 = var151 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         val var123: Touch = MotionKt.rememberTouch(var118, false, 0.0F, 0.995F, null, `$composerx`, 3072, 22);
         val var122: Modifier = PaddingKt.padding-VpY3zN4$default(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)40))
                     .then(var123.getModifier()),
                  RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
               ),
               if (var123.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)12),
            0.0F,
            2,
            null
         );
         val var111: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
            Arrangement.INSTANCE.getStart(), var111, `$composerx`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         `$changed$iv$ivx` = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var122);
         val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
         `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composerx`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composerx`.startReusableNode();
         if (`$composerx`.getInserting()) {
            `$composerx`.createNode(`factory$iv$iv$ivx`);
         } else {
            `$composerx`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val var133: Int = 14 and `$changed$iv$iv$ivx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val var135: Int = 6 or 112 and 384 shr 6;
         val var136: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -540790956, "C564@25019L85,565@25121L29,566@25167L103:Screens.kt#31dvcs");
         IconKt.Icon-ww6aTOc(
            HistoryKt.getHistory(Rounded.INSTANCE),
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)18)),
            skin.getFaint-0d7_KjU(),
            `$composerx`,
            432,
            0
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composerx`, 6);
         TextKt.Text-Nvy7gAk(
            var105,
            RowScope.weight$default(var136, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
            T.INSTANCE.getBody(),
            `$composerx`,
            0,
            24960,
            110588
         );
         if (var123.getHovered()) {
            `$composerx`.startReplaceGroup(-540515150);
            ComposerKt.sourceInformation(`$composerx`, "567@25344L89,567@25306L179");
            val var142: ImageVector = CloseKt.getClose(Rounded.INSTANCE);
            val var148: Float = Dp.constructor-impl((float)28);
            val var149: Float = Dp.constructor-impl((float)16);
            val var77: Long = skin.getMuted-0d7_KjU();
            var var159: ImageVector = var142;
            var162 = "Hapus";
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 675301814, "CC(remember):Screens.kt#9igjgp");
            val `invalid$ivx`: Boolean = `$composerx`.changed(var105);
            val `it$ivxx`: Any = `$composerx`.rememberedValue();
            val var10002: Any;
            if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
               var10002 = `it$ivxx`;
            } else {
               val var87: Function0 = ScreensKt::RecentSearches$lambda$1$1$1$0$0;
               var159 = var142;
               var162 = "Hapus";
               `$composerx`.updateRememberedValue(var87);
               var10002 = var87;
            }

            val var144: Function0 = var10002 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            WidgetsKt.IconBtn-XW89MRY(
               var159, (java.lang.String)var162, var144, null, Color.box-impl(var77), var148, var149, false, false, `$composerx`, 1769520, 392
            );
            `$composerx`.endReplaceGroup();
         } else {
            `$composerx`.startReplaceGroup(-540343131);
            `$composerx`.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         `$composerx`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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

   val var161: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var161 != null) {
      var161.updateScope(ScreensKt::RecentSearches$lambda$2);
   }
}

fun <T> `LoadPage$lambda$1`(`$data$delegate`: MutableState<T>): T {
   return (T)(`$data$delegate` as State).getValue();
}

fun <T> `LoadPage$lambda$2`(`$data$delegate`: MutableState<T>, var1: T) {
   `$data$delegate`.setValue(var1);
}

fun `LoadPage$lambda$4`(`$failed$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$failed$delegate` as State).getValue() as java.lang.String;
}

fun `LoadPage$lambda$5`(`$failed$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$failed$delegate`.setValue(var1);
}

fun `LoadPage$lambda$7`(`$attempt$delegate`: MutableState<Integer>): Int {
   return ((`$attempt$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `LoadPage$lambda$8`(`$attempt$delegate`: MutableState<Integer>, var1: Int) {
   `$attempt$delegate`.setValue(var1);
}

fun `HomeScreen$lambda$2`(`$continuation$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$continuation$delegate` as State).getValue() as java.lang.String;
}

fun `HomeScreen$lambda$3`(`$continuation$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$continuation$delegate`.setValue(var1);
}

fun `HomeScreen$lambda$5`(`$loading$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$loading$delegate` as State).getValue() as java.lang.Boolean;
}

fun `HomeScreen$lambda$6`(`$loading$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$loading$delegate`.setValue(var1);
}

fun `HomeScreen$lambda$8`(`$failed$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$failed$delegate` as State).getValue() as java.lang.String;
}

fun `HomeScreen$lambda$9`(`$failed$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$failed$delegate`.setValue(var1);
}

fun `HomeScreen$lambda$11`(`$attempt$delegate`: MutableState<Integer>): Int {
   return ((`$attempt$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `HomeScreen$lambda$12`(`$attempt$delegate`: MutableState<Integer>, var1: Int) {
   `$attempt$delegate`.setValue(var1);
}

fun `HomeScreen$load`(
   scope: CoroutineScope,
   `loading$delegate`: MutableState<java.lang.Boolean>,
   `failed$delegate`: MutableState<java.lang.String>,
   sections: SnapshotStateList<Section>,
   `continuation$delegate`: MutableState<java.lang.String>,
   next: java.lang.String
) {
   HomeScreen$lambda$6(`loading$delegate`, true);
   HomeScreen$lambda$9(`failed$delegate`, null);
   BuildersKt.launch$default(
      scope,
      null,
      null,
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(next, sections, `continuation$delegate`, `failed$delegate`, `loading$delegate`, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1468)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1679)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1496)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1545)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1458)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:118)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:352)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:407)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:761)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:727)
      
      ) as Function2,
      3,
      null
   );
}

fun `Loading$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Loading(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Failure$lambda$1`(`$message`: java.lang.String, `$onRetry`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Failure(`$message`, `$onRetry`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Empty$lambda$1`(
   `$title`: java.lang.String, `$note`: java.lang.String, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   Empty(`$title`, `$note`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `LoadPage$lambda$10$0`(`$attempt$delegate`: MutableState): Unit {
   LoadPage$lambda$8(`$attempt$delegate`, LoadPage$lambda$7(`$attempt$delegate`) + 1);
   return Unit.INSTANCE;
}

fun `LoadPage$lambda$11`(`$key`: Any, `$load`: Function1, `$content`: Function3, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LoadPage(`$key`, `$load`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ShelfSkeletons$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ShelfSkeletons(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 678814685, startOffset = 10287, endOffset = 10331)
fun `HomeScreen$lambda$14$0$0`(`$recent`: java.util.List, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C246@10289L40:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(678814685, `$changed`, -1, "com.auralys.desktop.HomeScreen.<anonymous>.<anonymous>.<anonymous> (Screens.kt:246)");
      }

      val `$this$map$iv`: java.lang.Iterable = `$recent`;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$recent`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(StoreKt.toSong(`item$iv$iv` as SavedSong));
      }

      ContinueCard(`destination$iv$iv` as MutableList<SongItem>, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `HomeScreen$lambda$14$0$1$1$0`(`$nav`: Nav, item: YTItem, ctx: java.util.List): Unit {
   `$nav`.open(item, ctx);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 505547938, startOffset = 10370, endOffset = 10468)
fun `HomeScreen$lambda$14$0$1`(`$recent`: java.util.List, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C247@10429L36,247@10372L94:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(505547938, `$changed`, -1, "com.auralys.desktop.HomeScreen.<anonymous>.<anonymous>.<anonymous> (Screens.kt:247)");
      }

      val `$this$map$iv`: java.lang.Iterable = `$recent`;
      val `$i$f$cache`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$recent`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `$i$f$cache`.add(StoreKt.toSong(var11 as SavedSong));
      }

      val var10001: java.util.List = `$i$f$cache` as java.util.List;
      var var10000: java.lang.String = "Terakhir diputar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 500265894, "CC(remember):Screens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      val var19: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$iv` && var19 != Composer.Companion.getEmpty()) {
         var10002 = var19;
      } else {
         val var16: Function2 = ScreensKt::HomeScreen$lambda$14$0$1$1$0;
         var10000 = "Terakhir diputar";
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      }

      val var17: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComponentsKt.ShelfRow(var10000, var10001, var17, null, `$composer`, 6, 8);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `HomeScreen$lambda$14$0$2$0$0`(`$attempt$delegate`: MutableState): Unit {
   HomeScreen$lambda$12(`$attempt$delegate`, HomeScreen$lambda$11(`$attempt$delegate`) + 1);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -798233234, startOffset = 10622, endOffset = 10657)
fun `HomeScreen$lambda$14$0$2`(
   `$failed$delegate`: MutableState, `$attempt$delegate`: MutableState, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C251@10642L13,251@10624L31:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-798233234, `$changed`, -1, "com.auralys.desktop.HomeScreen.<anonymous>.<anonymous>.<anonymous> (Screens.kt:251)");
      }

      val var10000: java.lang.String = HomeScreen$lambda$8(`$failed$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1697008763, "CC(remember):Screens.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var14: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var14 = ScreensKt::HomeScreen$lambda$14$0$2$0$0;
         `$composer`.updateRememberedValue(var14);
         var14 = var14;
      } else {
         var14 = `it$iv`;
      }

      val var5: Function0 = var14 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      Failure(var10000, var5, `$composer`, 48);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `HomeScreen$lambda$14$0$4$0$0$0`(
   `$continuation$delegate`: MutableState,
   `$scope`: CoroutineScope,
   `$loading$delegate`: MutableState,
   `$failed$delegate`: MutableState,
   `$sections`: SnapshotStateList
): Unit {
   HomeScreen$load(`$scope`, `$loading$delegate`, `$failed$delegate`, `$sections`, `$continuation$delegate`, HomeScreen$lambda$2(`$continuation$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -351439410, startOffset = 10835, endOffset = 11287)
fun `HomeScreen$lambda$14$0$4`(
   `$scope`: CoroutineScope,
   `$loading$delegate`: MutableState,
   `$continuation$delegate`: MutableState,
   `$failed$delegate`: MutableState,
   `$sections`: SnapshotStateList,
   `$this$item`: LazyItemScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C255@10857L412:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-351439410, `$changed`, -1, "com.auralys.desktop.HomeScreen.<anonymous>.<anonymous>.<anonymous> (Screens.kt:255)");
      }

      val var47: Modifier = PaddingKt.padding-3ABfNKs(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)28)
      );
      val var48: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var48, false);
      val `$changed$iv$iv`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var47);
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
      val `$changedx`: Int = 6 or 112 and 54 shr 6;
      val `$this$HomeScreen_u24lambda_u2414_u240_u244_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2084820224, "C:Screens.kt#31dvcs");
      if (HomeScreen$lambda$5(`$loading$delegate`)) {
         `$composer`.startReplaceGroup(2084860461);
         ComposerKt.sourceInformation(`$composer`, "257@11054L7,257@11010L109");
         val var49: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         val var57: Any = `$composer`.consume(var49);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)28)),
            (var57 as Skin).getInk-0d7_KjU(),
            Dp.constructor-impl((float)3),
            0L,
            0,
            0.0F,
            `$composer`,
            390,
            56
         );
         `$composer`.endReplaceGroup();
      } else if (HomeScreen$lambda$2(`$continuation$delegate`) == null) {
         `$composer`.startReplaceGroup(2085092186);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(2006921337);
         ComposerKt.sourceInformation(`$composer`, "258@11198L22,258@11172L49");
         var var58: java.lang.String = "Muat lebih banyak";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2006922142, "CC(remember):Screens.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$scope`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var60: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var60 = `it$iv`;
         } else {
            var60 = ScreensKt::HomeScreen$lambda$14$0$4$0$0$0;
            var58 = "Muat lebih banyak";
            `$composer`.updateRememberedValue(var60);
            var60 = var60;
         }

         val var46: Function0 = var60 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var58, var46, null, null, false, false, false, `$composer`, 6, 124);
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

   return Unit.INSTANCE;
}

fun `HomeScreen$lambda$14$0`(
   `$recent`: java.util.List,
   `$sections`: SnapshotStateList,
   `$nav`: Nav,
   `$loading$delegate`: MutableState,
   `$failed$delegate`: MutableState,
   `$attempt$delegate`: MutableState,
   `$scope`: CoroutineScope,
   `$continuation$delegate`: MutableState,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$ScreensKt.INSTANCE.getLambda$42626543$AuralysDesktop_app(), 3, null);
   if (Store.INSTANCE.getSettings().getShowStreak()) {
      LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$ScreensKt.INSTANCE.getLambda$247584308$AuralysDesktop_app(), 3, null);
   }

   if (!`$recent`.isEmpty() && Store.INSTANCE.getSettings().getShowRecentHome()) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(678814685, true, ScreensKt::HomeScreen$lambda$14$0$0) as Function3,
         3,
         null
      );
      if (`$recent`.size() > 1) {
         LazyListScope.item$default(
            `$this$LazyColumn`,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(505547938, true, ScreensKt::HomeScreen$lambda$14$0$1) as Function3,
            3,
            null
         );
      }
   }

   if (`$sections`.isEmpty() && HomeScreen$lambda$5(`$loading$delegate`)) {
      LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$ScreensKt.INSTANCE.getLambda$-991250697$AuralysDesktop_app(), 3, null);
   } else if (`$sections`.isEmpty() && HomeScreen$lambda$8(`$failed$delegate`) != null) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-798233234, true, ScreensKt::HomeScreen$lambda$14$0$2) as Function3,
         3,
         null
      );
   } else {
      `$this$LazyColumn`.items(
         (`$sections` as java.util.List).size(),
         null,
         new ScreensKt$HomeScreen$lambda$14$0$$inlined$itemsIndexed$default$2(`$sections` as java.util.List),
         ComposableLambdaKt.composableLambdaInstance(
            2039820996, true, new ScreensKt$HomeScreen$lambda$14$0$$inlined$itemsIndexed$default$3(`$sections` as java.util.List, `$nav`)
         ) as Function4
      );
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-351439410, true, ScreensKt::HomeScreen$lambda$14$0$4) as Function3,
         3,
         null
      );
   }

   return Unit.INSTANCE;
}

fun `HomeScreen$lambda$15`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   HomeScreen(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ContinueCard$lambda$0$1$0`(`$player`: PlayerController, `$songs`: java.util.List): Unit {
   `$player`.setShuffle(false);
   `$player`.play(`$songs`, 0);
   return Unit.INSTANCE;
}

fun `ContinueCard$lambda$1`(`$songs`: java.util.List, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ContinueCard(`$songs`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakCard$lambda$0`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakCard(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ExploreScreen$lambda$1$0$0$1$0$0$0`(`$nav`: Nav, item: YTItem, ctx: java.util.List): Unit {
   `$nav`.open(item, ctx);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1864528792, startOffset = 13588, endOffset = 13660)
fun `ExploreScreen$lambda$1$0$0$1$0`(`$albums`: java.util.List, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C310@13621L36,310@13590L68:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1864528792, `$changed`, -1, "com.auralys.desktop.ExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Screens.kt:310)"
         );
      }

      var var10000: java.lang.String = "Rilis baru";
      var var10001: java.util.List = `$albums`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -810805588, "CC(remember):Screens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var15: Function2 = ScreensKt::ExploreScreen$lambda$1$0$0$1$0$0$0;
         var10000 = "Rilis baru";
         var10001 = `$albums`;
         `$composer`.updateRememberedValue(var15);
         var10002 = var15;
      }

      val var5: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComponentsKt.ShelfRow(var10000, var10001, var5, null, `$composer`, 6, 8);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ExploreScreen$lambda$1$0$0$3$0$0$0`(`$nav`: Nav, item: YTItem, ctx: java.util.List): Unit {
   `$nav`.open(item, ctx);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -880869193, startOffset = 13781, endOffset = 13861)
fun `ExploreScreen$lambda$1$0$0$3$0`(`$section`: ChartSection, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C313@13822L36,313@13783L76:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -880869193, `$changed`, -1, "com.auralys.desktop.ExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Screens.kt:313)"
         );
      }

      val var10000: java.lang.String = `$section`.getTitle();
      val var10001: java.util.List = `$section`.getItems();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -406735813, "CC(remember):Screens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var15: Function2 = ScreensKt::ExploreScreen$lambda$1$0$0$3$0$0$0;
         `$composer`.updateRememberedValue(var15);
         var10002 = var15;
      }

      val var5: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComponentsKt.ShelfRow(var10000, var10001, var5, null, `$composer`, 0, 8);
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
@FunctionKeyMeta(key = -1330857888, startOffset = 13976, endOffset = 14168)
fun `ExploreScreen$lambda$1$0$0$5$0`(`$moods`: java.util.List, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C317@13998L65,318@14084L30,319@14135L15:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1330857888, `$changed`, -1, "com.auralys.desktop.ExploreScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Screens.kt:317)"
         );
      }

      ComponentsKt.SectionHeader(
         "Suasana dan genre",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)30), 0.0F, 0.0F, 13, null),
         null,
         `$composer`,
         54,
         4
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      MoodWall(`$moods`, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ExploreScreen$lambda$1$0$0`(`$explore`: ExplorePage, `$charts`: ChartsPage, `$nav`: Nav, `$this$LazyColumn`: LazyListScope): Unit {
   LazyListScope.item$default(`$this$LazyColumn`, null, null, ComposableSingletons$ScreensKt.INSTANCE.getLambda$-465999813$AuralysDesktop_app(), 3, null);
   if (`$explore` != null) {
      var var10000: java.util.List = `$explore`.getNewReleaseAlbums();
      if (var10000 != null) {
         var10000 = if (!var10000.isEmpty()) var10000 else null;
         if (var10000 != null) {
            LazyListScope.item$default(
               `$this$LazyColumn`,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(-1864528792, true, ScreensKt::ExploreScreen$lambda$1$0$0$1$0) as Function3,
               3,
               null
            );
         }
      }
   }

   if (`$charts` != null) {
      val var27: java.util.List = `$charts`.getSections();
      if (var27 != null) {
         val var13: java.lang.Iterable = var27;
         val `element$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if (!(`element$iv$iv` as ChartSection).getItems().isEmpty()) {
               `element$iv`.add(`element$iv$iv`);
            }
         }

         for (Object element$ivx : $this$filter$iv) {
            LazyListScope.item$default(
               `$this$LazyColumn`,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(-880869193, true, ScreensKt::ExploreScreen$lambda$1$0$0$3$0) as Function3,
               3,
               null
            );
         }
      }
   }

   if (`$explore` != null) {
      var var28: java.util.List = `$explore`.getMoodAndGenres();
      if (var28 != null) {
         var28 = if (!var28.isEmpty()) var28 else null;
         if (var28 != null) {
            LazyListScope.item$default(
               `$this$LazyColumn`,
               null,
               null,
               ComposableLambdaKt.composableLambdaInstance(-1330857888, true, ScreensKt::ExploreScreen$lambda$1$0$0$5$0) as Function3,
               3,
               null
            );
         }
      }
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1963920026, startOffset = 13283, endOffset = 14198)
fun `ExploreScreen$lambda$1`(`$nav`: Nav, var1: Pair, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C307@13357L29,307@13438L754,307@13314L878:Screens.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-1963920026, `$changed`, -1, "com.auralys.desktop.ExploreScreen.<anonymous> (Screens.kt:307)");
   }

   val explore: ExplorePage = var1.component1() as ExplorePage;
   val charts: ChartsPage = var1.component2() as ChartsPage;
   val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
   val var10001: LazyListState = rememberPageScroll("explore", `$composer`, 6);
   val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
   var var10003: Boolean = false;
   var var10004: Any = null;
   var var10005: Any = null;
   var var10006: Any = null;
   var var10007: Boolean = false;
   var var10008: Any = null;
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1836496328, "CC(remember):Screens.kt#9igjgp");
   val `invalid$iv`: Boolean = `$composer`.changedInstance(explore) or `$composer`.changedInstance(`$nav`) or `$composer`.changedInstance(charts);
   val `it$iv`: Any = `$composer`.rememberedValue();
   val var10009: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var10009 = `it$iv`;
   } else {
      val var23: Function1 = ScreensKt::ExploreScreen$lambda$1$0$0;
      var10003 = false;
      var10004 = null;
      var10005 = null;
      var10006 = null;
      var10007 = false;
      var10008 = null;
      `$composer`.updateRememberedValue(var23);
      var10009 = var23;
   }

   val var6: Function1 = var10009 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   LazyDslKt.LazyColumn(
      var10000,
      var10001,
      var10002,
      var10003,
      (Vertical)var10004,
      (Horizontal)var10005,
      (FlingBehavior)var10006,
      var10007,
      (OverscrollEffect)var10008,
      var6,
      `$composer`,
      6,
      504
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   return Unit.INSTANCE;
}

fun `ExploreScreen$lambda$2`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ExploreScreen(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MoodWall$lambda$0$0$0$0`(`$nav`: Nav, `$mood`: Item): Unit {
   `$nav`.push(new Route.Mood(`$mood`.getEndpoint().getBrowseId(), `$mood`.getEndpoint().getParams(), `$mood`.getTitle()));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1903042391, startOffset = 14552, endOffset = 15277)
fun `MoodWall$lambda$0`(`$moods`: java.util.List, `$nav`: Nav, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*336@14731L82,336@14717L137,341@14995L72,337@14867L394:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1903042391, `$changed`, -1, "com.auralys.desktop.MoodWall.<anonymous> (Screens.kt:335)");
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val mood: Item = `element$iv` as Item;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 458093463, "CC(remember):Screens.kt#9igjgp");
         val `verticalAlignment$iv`: Boolean = `$composer`.changedInstance(`$nav`) or `$composer`.changedInstance(mood);
         val `$changed$iv`: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (!`verticalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
            var10000 = `$changed$iv`;
         } else {
            val `modifier$iv$iv`: Any = ScreensKt::MoodWall$lambda$0$0$0$0;
            `$composer`.updateRememberedValue(`modifier$iv$iv`);
            var10000 = `modifier$iv$iv`;
         }

         val `modifier$iv`: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val touch: Touch = MotionKt.rememberTouch(`modifier$iv`, false, 1.02F, 0.97F, null, `$composer`, 3456, 18);
         val var50: Modifier = PaddingKt.padding-VpY3zN4$default(
            SurfacesKt.surface(
               SizeKt.height-3ABfNKs(Modifier.Companion.then(touch.getModifier()), Dp.constructor-impl((float)52)),
               Surf.Control,
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
               false,
               touch.getHovered(),
               `$composer`,
               48,
               4
            ),
            Dp.constructor-impl((float)20),
            0.0F,
            2,
            null
         );
         val var43: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val var46: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var43, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
         val `$changed$iv$iv`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var50);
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
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var46, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 384 shr 6;
         val `$this$MoodWall_u24lambda_u240_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -313608647, "C345@15214L33:Screens.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            mood.getTitle(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 0, 0, 131070
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `MoodWall$lambda$1`(`$moods`: java.util.List, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MoodWall(`$moods`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1138548205, startOffset = 15602, endOffset = 15645)
fun `MoodScreen$lambda$1$0$0$0`(`$result`: BrowseResult, `$route`: Route.Mood, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C356@15604L39:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1138548205, `$changed`, -1, "com.auralys.desktop.MoodScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Screens.kt:356)"
         );
      }

      var var10000: java.lang.String = `$result`.getTitle();
      if (var10000 == null) {
         var10000 = `$route`.getTitle();
      }

      ComponentsKt.PageHeader(var10000, null, null, null, `$composer`, 0, 14);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `MoodScreen$lambda$1$0$0$2$0$0$0`(`$nav`: Nav, item: YTItem, ctx: java.util.List): Unit {
   `$nav`.open(item, ctx);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2020405155, startOffset = 15744, endOffset = 15833)
fun `MoodScreen$lambda$1$0$0$2$0`(
   `$shelf`: com.metrolist.innertube.pages.BrowseResult.Item, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C358@15794L36,358@15746L85:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            2020405155, `$changed`, -1, "com.auralys.desktop.MoodScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Screens.kt:358)"
         );
      }

      var var10000: java.lang.String = `$shelf`.getTitle();
      if (var10000 == null) {
         var10000 = "Pilihan";
      }

      val var10001: java.util.List = `$shelf`.getItems();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 284137799, "CC(remember):Screens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var15: Function2 = ScreensKt::MoodScreen$lambda$1$0$0$2$0$0$0;
         `$composer`.updateRememberedValue(var15);
         var10002 = var15;
      }

      val var5: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComponentsKt.ShelfRow(var10000, var10001, var5, null, `$composer`, 0, 8);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `MoodScreen$lambda$1$0$0`(`$result`: BrowseResult, `$route`: Route.Mood, `$nav`: Nav, `$this$LazyColumn`: LazyListScope): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-1138548205, true, ScreensKt::MoodScreen$lambda$1$0$0$0) as Function3,
      3,
      null
   );
   val `$this$forEach$iv`: java.lang.Iterable = `$result`.getItems();
   val `element$iv`: java.util.Collection = new ArrayList();

   for (Object element$iv$iv : $this$filter$iv) {
      if (!(`element$iv$iv` as com.metrolist.innertube.pages.BrowseResult.Item).getItems().isEmpty()) {
         `element$iv`.add(`element$iv$iv`);
      }
   }

   for (Object element$ivx : $this$filter$iv) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(2020405155, true, ScreensKt::MoodScreen$lambda$1$0$0$2$0) as Function3,
         3,
         null
      );
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 787494216, startOffset = 15443, endOffset = 15863)
fun `MoodScreen$lambda$1`(`$route`: Route.Mood, `$nav`: Nav, result: BrowseResult, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(result)355@15506L25,355@15583L274,355@15463L394:Screens.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(787494216, `$changed`, -1, "com.auralys.desktop.MoodScreen.<anonymous> (Screens.kt:355)");
   }

   val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
   val var10001: LazyListState = rememberPageScroll(`$route`, `$composer`, Route.Mood.$stable);
   val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
   var var10003: Boolean = false;
   var var10004: Any = null;
   var var10005: Any = null;
   var var10006: Any = null;
   var var10007: Boolean = false;
   var var10008: Any = null;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 867702234, "CC(remember):Screens.kt#9igjgp");
   val `invalid$iv`: Boolean = `$composer`.changedInstance(result) or `$composer`.changedInstance(`$route`) or `$composer`.changedInstance(`$nav`);
   val `it$iv`: Any = `$composer`.rememberedValue();
   val var10009: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var10009 = `it$iv`;
   } else {
      val var22: Function1 = ScreensKt::MoodScreen$lambda$1$0$0;
      var10003 = false;
      var10004 = null;
      var10005 = null;
      var10006 = null;
      var10007 = false;
      var10008 = null;
      `$composer`.updateRememberedValue(var22);
      var10009 = var22;
   }

   val var5: Function1 = var10009 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   LazyDslKt.LazyColumn(
      var10000,
      var10001,
      var10002,
      var10003,
      (Vertical)var10004,
      (Horizontal)var10005,
      (FlingBehavior)var10006,
      var10007,
      (OverscrollEffect)var10008,
      var5,
      `$composer`,
      6,
      504
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   return Unit.INSTANCE;
}

fun `MoodScreen$lambda$2`(`$route`: Route.Mood, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MoodScreen(`$route`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SearchScreen$lambda$0$0$0$0$0`(`$model`: SearchModel, `$i`: Int): Unit {
   `$model`.setFilter(`$i`);
   if (!StringsKt.isBlank(`$model`.getQuery())) {
      `$model`.run();
   }

   return Unit.INSTANCE;
}

fun `SearchScreen$lambda$0$1$0$0$0`(`$model`: SearchModel, `$s`: java.lang.String): Unit {
   `$model`.setQuery(`$s`);
   `$model`.run();
   return Unit.INSTANCE;
}

fun `SearchScreen$lambda$0$3$0`(`$model`: SearchModel): Unit {
   `$model`.run();
   return Unit.INSTANCE;
}

fun `SearchScreen$lambda$0$4$0$1$0$0$0`(`$model`: SearchModel): Unit {
   `$model`.loadMore();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -126065622, startOffset = 23523, endOffset = 23850)
fun `SearchScreen$lambda$0$4$0$1`(`$model`: SearchModel, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C533@23553L271:Screens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -126065622, `$changed`, -1, "com.auralys.desktop.SearchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Screens.kt:533)"
         );
      }

      val var41: Modifier = PaddingKt.padding-VpY3zN4$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)16), 1, null
      );
      val var42: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var42, false);
      val `$changed$iv$iv`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var41);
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
      val `$changedx`: Int = 6 or 112 and 54 shr 6;
      val `$this$SearchScreen_u24lambda_u240_u244_u240_u241_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2067824204, "C534@23743L20,534@23679L115:Screens.kt#31dvcs");
      val var43: java.lang.String = if (`$model`.getLoadingMore()) "Memuat…" else "Muat lebih banyak";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 620895288, "CC(remember):Screens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$model`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var44: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var44 = `it$iv`;
      } else {
         var44 = ScreensKt::SearchScreen$lambda$0$4$0$1$0$0$0;
         `$composer`.updateRememberedValue(var44);
         var44 = var44;
      }

      val var40: Function0 = var44 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var43, var40, null, null, false, !`$model`.getLoadingMore(), false, `$composer`, 0, 92);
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

fun `SearchScreen$lambda$0$4$0`(
   `$results`: java.util.List, `$model`: SearchModel, `$nav`: Nav, `$songs`: java.util.List, `$playing`: java.lang.String, `$this$LazyColumn`: LazyListScope
): Unit {
   `$this$LazyColumn`.items(
      `$results`.size(),
      null,
      new ScreensKt$SearchScreen$lambda$0$4$0$$inlined$itemsIndexed$default$2(`$results`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996, true, new ScreensKt$SearchScreen$lambda$0$4$0$$inlined$itemsIndexed$default$3(`$results`, `$nav`, `$songs`, `$playing`)
      ) as Function4
   );
   if (`$model`.getContinuation() != null) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-126065622, true, ScreensKt::SearchScreen$lambda$0$4$0$1) as Function3,
         3,
         null
      );
   }

   return Unit.INSTANCE;
}

fun `SearchScreen$lambda$1`(`$model`: SearchModel, `$playing`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SearchScreen(`$model`, `$playing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `RecentSearches$lambda$0`(`$model`: SearchModel, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RecentSearches(`$model`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `RecentSearches$lambda$1$0$0$0$0`(it: Settings): Settings {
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
      CollectionsKt.emptyList(),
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
      -2097153,
      -1,
      -1,
      1023,
      null
   );
}

fun `RecentSearches$lambda$1$0$0$0`(): Unit {
   Store.INSTANCE.update(ScreensKt::RecentSearches$lambda$1$0$0$0$0);
   return Unit.INSTANCE;
}

fun `RecentSearches$lambda$1$1$0$0`(`$model`: SearchModel, `$q`: java.lang.String): Unit {
   `$model`.setQuery(`$q`);
   `$model`.run();
   return Unit.INSTANCE;
}

fun `RecentSearches$lambda$1$1$1$0$0$0`(`$q`: java.lang.String, s: Settings): Settings {
   val `$this$filterNot$iv`: java.lang.Iterable = s.getRecentSearches();
   val `destination$iv$iv`: java.util.Collection = new ArrayList();

   for (Object element$iv$iv : $this$filterNot$iv) {
      if (!(`element$iv$iv` as java.lang.String == `$q`)) {
         `destination$iv$iv`.add(`element$iv$iv`);
      }
   }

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
      `destination$iv$iv` as java.util.List,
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
      -2097153,
      -1,
      -1,
      1023,
      null
   );
}

fun `RecentSearches$lambda$1$1$1$0$0`(`$q`: java.lang.String): Unit {
   Store.INSTANCE.update(ScreensKt::RecentSearches$lambda$1$1$1$0$0$0);
   return Unit.INSTANCE;
}

fun `RecentSearches$lambda$2`(`$model`: SearchModel, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RecentSearches(`$model`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$greeting`(): java.lang.String {
   return greeting();
}

@JvmSynthetic
fun `access$LoadPage$lambda$1`(`$data$delegate`: MutableState): Any {
   return LoadPage$lambda$1(`$data$delegate`);
}

@JvmSynthetic
fun `access$LoadPage$lambda$7`(`$attempt$delegate`: MutableState): Int {
   return LoadPage$lambda$7(`$attempt$delegate`);
}

@JvmSynthetic
fun `access$LoadPage$lambda$5`(`$failed$delegate`: MutableState, var1: java.lang.String) {
   LoadPage$lambda$5(`$failed$delegate`, var1);
}

@JvmSynthetic
fun `access$LoadPage$lambda$2`(`$data$delegate`: MutableState, var1: Any) {
   LoadPage$lambda$2(`$data$delegate`, var1);
}

@JvmSynthetic
fun `access$HomeScreen$lambda$11`(`$attempt$delegate`: MutableState): Int {
   return HomeScreen$lambda$11(`$attempt$delegate`);
}

@JvmSynthetic
fun `access$HomeScreen$lambda$3`(`$continuation$delegate`: MutableState, var1: java.lang.String) {
   HomeScreen$lambda$3(`$continuation$delegate`, var1);
}

@JvmSynthetic
fun `access$HomeScreen$load`(
   scope: CoroutineScope,
   `loading$delegate`: MutableState,
   `failed$delegate`: MutableState,
   sections: SnapshotStateList,
   `continuation$delegate`: MutableState,
   next: java.lang.String
) {
   HomeScreen$load(scope, `loading$delegate`, `failed$delegate`, sections, `continuation$delegate`, next);
}

@JvmSynthetic
fun `access$HomeScreen$lambda$2`(`$continuation$delegate`: MutableState): java.lang.String {
   return HomeScreen$lambda$2(`$continuation$delegate`);
}

@JvmSynthetic
fun `access$HomeScreen$lambda$9`(`$failed$delegate`: MutableState, var1: java.lang.String) {
   HomeScreen$lambda$9(`$failed$delegate`, var1);
}

@JvmSynthetic
fun `access$HomeScreen$lambda$6`(`$loading$delegate`: MutableState, var1: Boolean) {
   HomeScreen$lambda$6(`$loading$delegate`, var1);
}
