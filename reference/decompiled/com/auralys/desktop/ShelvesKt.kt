package com.auralys.desktop

import androidx.compose.animation.SingleValueAnimationKt
import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollExtensionsKt
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyListStateKt
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeftKt
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
import androidx.compose.material.icons.rounded.MoreVertKt
import androidx.compose.material.icons.rounded.MusicNoteKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material3.IconKt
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
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.LayoutCoordinatesKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import coil3.compose.SingletonAsyncImageKt
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope

@Composable
@FunctionKeyMeta(key = 36394319, startOffset = 11154, endOffset = 11498)
public fun ShelfStyleRow() {
   `$composer` = `$composer`.startRestartGroup(36394319);
   ComposerKt.sourceInformation(`$composer`, "C(ShelfStyleRow)226@11447L49,221@11180L316:Shelves.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(36394319, `$changed`, -1, "com.auralys.desktop.ShelfStyleRow (Shelves.kt:220)");
      }

      var var10000: java.lang.String = "Gaya rak di Beranda";
      var var10001: java.lang.String = "Bervariasi: daftar, kartu besar dan kartu lebar bergantian. Seragam: satu baris kartu kecil di semua rak.";
      val var10002: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Bervariasi", "VARIASI"), TuplesKt.to("Seragam", "SERAGAM")});
      val var10003: java.lang.String = Store.INSTANCE.getSettings().getShelfStyle();
      var var10004: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 615211616, "CC(remember):Shelves.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var14: Function1 = ShelvesKt::ShelfStyleRow$lambda$0$0;
         var10000 = "Gaya rak di Beranda";
         var10001 = "Bervariasi: daftar, kartu besar dan kartu lebar bergantian. Seragam: satu baris kartu kecil di semua rak.";
         var10004 = false;
         `$composer`.updateRememberedValue(var14);
         var10005 = var14;
      } else {
         var10005 = `it$iv`;
      }

      val var16: Function1 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.ChoiceRow(var10000, var10001, var10002, var10003, var10004, var16, `$composer`, 197046, 16);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var17: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var17 != null) {
      var17.updateScope(ShelvesKt::ShelfStyleRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -232426863, startOffset = 11630, endOffset = 13358)
public fun AdaptiveShelf(title: String, items: List<YTItem>, onOpen: (YTItem, List<SongItem>) -> Unit, modifier: Modifier = ..., index: Int? = ...) {
   `$composer` = `$composer`.startRestartGroup(-232426863);
   ComposerKt.sourceInformation(
      `$composer`, "C(AdaptiveShelf)N(title,items,onOpen,modifier,index)238@11825L7,240@11908L46,242@12081L54,244@12292L7:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(items) else `$composer`.changedInstance(items))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onOpen)) 256 else 128;
   }

   if ((var7 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if ((var7 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(index)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if ((var7 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var7 and 16) != 0) {
         index = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-232426863, `$dirty`, -1, "com.auralys.desktop.AdaptiveShelf (Shelves.kt:237)");
      }

      var var115: java.lang.String;
      label150: {
         val page: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         val avail: Any = `$composer`.consume(page);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var10000: Route = CollectionsKt.lastOrNull((avail as Nav).getStack() as java.util.List) as Route;
         if (var10000 != null) {
            var115 = var10000.toString();
            if (var115 != null) {
               break label150;
            }
         }

         var115 = "?";
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -23907009, "CC(remember):Shelves.kt#9igjgp");
      val var34: Boolean = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changed(items);
      val `other$iv`: Any = `$composer`.rememberedValue();
      if (!var34 && `other$iv` != Composer.Companion.getEmpty()) {
         var115 = (java.lang.String)`other$iv`;
      } else {
         val `$i$f$getDp`: Any = ShelfPlan.INSTANCE.profileOf(items);
         `$composer`.updateRememberedValue(`$i$f$getDp`);
         var115 = (java.lang.String)`$i$f$getDp`;
      }

      val var31: ShelfProfile = var115 as ShelfProfile;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var32: ShelfLayout = ShelfRhythm.INSTANCE
         .layoutFor(var115, title, var31, Quality.INSTANCE.getLevel(), Store.INSTANCE.getSettings().getShelfStyle(), index);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -23901465, "CC(remember):Shelves.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changed(items);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var115 = (java.lang.String)`it$ivx`;
      } else {
         val `$this$filterIsInstance$iv`: java.lang.Iterable = items;
         val `destination$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (`element$iv$iv` is SongItem) {
               `destination$iv$iv`.add(`element$iv$iv`);
            }
         }

         val `value$iv`: Any = `destination$iv$iv` as java.util.List;
         `$composer`.updateRememberedValue(`destination$iv$iv` as java.util.List);
         var115 = (java.lang.String)`value$iv`;
      }

      val var35: java.util.List = var115 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var37: CompositionLocal = ComponentsKt.getLocalPageWidth() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var78: Any = `$composer`.consume(var37);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var36: Float = Dp.constructor-impl(
         (var78 as Dp).unbox-impl() - Dp.constructor-impl(Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)8)) * (float)2)
      );
      switch (ShelvesKt.WhenMappings.$EnumSwitchMapping$0[layout.ordinal()]) {
         case 1:
            `$composer`.startReplaceGroup(-23892206);
            ComposerKt.sourceInformation(`$composer`, "246@12427L7,246@12370L65");
            val var53: CompositionLocal = ComponentsKt.getLocalPageWidth() as CompositionLocal;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            val var114: Any = `$composer`.consume(var53);
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            ListShelf-3xixttE(
               title, var35, onOpen, modifier, (var114 as Dp).unbox-impl(), `$composer`, 14 and `$dirty` or 896 and `$dirty` or 7168 and `$dirty`
            );
            `$composer`.endReplaceGroup();
            break;
         case 2:
            `$composer`.startReplaceGroup(-23889191);
            ComposerKt.sourceInformation(`$composer`, "247@12528L7,247@12464L72");
            val var52: CompositionLocal = ComponentsKt.getLocalPageWidth() as CompositionLocal;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            val var113: Any = `$composer`.consume(var52);
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            TileShelf-aoAMqTM(
               title,
               items,
               var35,
               onOpen,
               modifier,
               (var113 as Dp).unbox-impl(),
               `$composer`,
               14 and `$dirty` or 112 and `$dirty` or 7168 and `$dirty` shl 3 or '\ue000' and `$dirty` shl 3
            );
            `$composer`.endReplaceGroup();
            break;
         case 3: {
            `$composer`.startReplaceGroup(-740460542);
            ComposerKt.sourceInformation(`$composer`, "250@12746L47,250@12643L150");
            val var51: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
               ShelfFill.INSTANCE, var36, Dp.constructor-impl((float)216), Dp.constructor-impl((float)264), Dp.constructor-impl((float)8), 0, 16, null
            );
            CardShelf-nbWgWpA(
               title,
               items,
               var35,
               onOpen,
               modifier,
               Dp.constructor-impl(Dp.constructor-impl(var51.getSize-D9Ej5fM() + Dp.constructor-impl((float)8)) * (float)var51.getCount()),
               Dp.constructor-impl((float)8),
               ComposableLambdaKt.rememberComposableLambda(367603603, true, ShelvesKt::AdaptiveShelf$lambda$2, `$composer`, 54) as (YTItem?, (() -> Unit)?, Composer?, Int?) -> Unit,
               `$composer`,
               14155776 or 14 and `$dirty` or 112 and `$dirty` or 7168 and `$dirty` shl 3 or '\ue000' and `$dirty` shl 3
            );
            `$composer`.endReplaceGroup();
            break;
         }
         case 4: {
            `$composer`.startReplaceGroup(-740194655);
            ComposerKt.sourceInformation(`$composer`, "254@13014L48,254@12911L151");
            val var50: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
               ShelfFill.INSTANCE, var36, Dp.constructor-impl((float)296), Dp.constructor-impl((float)360), Dp.constructor-impl((float)8), 0, 16, null
            );
            CardShelf-nbWgWpA(
               title,
               items,
               var35,
               onOpen,
               modifier,
               Dp.constructor-impl(Dp.constructor-impl(var50.getSize-D9Ej5fM() + Dp.constructor-impl((float)8)) * (float)var50.getCount()),
               Dp.constructor-impl((float)8),
               ComposableLambdaKt.rememberComposableLambda(1062250610, true, ShelvesKt::AdaptiveShelf$lambda$3, `$composer`, 54) as (YTItem?, (() -> Unit)?, Composer?, Int?) -> Unit,
               `$composer`,
               14155776 or 14 and `$dirty` or 112 and `$dirty` or 7168 and `$dirty` shl 3 or '\ue000' and `$dirty` shl 3
            );
            `$composer`.endReplaceGroup();
            break;
         }
         case 5: {
            `$composer`.startReplaceGroup(-739926567);
            ComposerKt.sourceInformation(`$composer`, "258@13284L56,258@13181L159");
            val var49: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
               ShelfFill.INSTANCE, var36, Dp.constructor-impl((float)176), Dp.constructor-impl((float)216), Dp.constructor-impl((float)2), 0, 16, null
            );
            CardShelf-nbWgWpA(
               title,
               items,
               var35,
               onOpen,
               modifier,
               Dp.constructor-impl(Dp.constructor-impl(var49.getSize-D9Ej5fM() + Dp.constructor-impl((float)2)) * (float)var49.getCount()),
               Dp.constructor-impl((float)2),
               ComposableLambdaKt.rememberComposableLambda(1756897617, true, ShelvesKt::AdaptiveShelf$lambda$4, `$composer`, 54) as (YTItem?, (() -> Unit)?, Composer?, Int?) -> Unit,
               `$composer`,
               14155776 or 14 and `$dirty` or 112 and `$dirty` or 7168 and `$dirty` shl 3 or '\ue000' and `$dirty` shl 3
            );
            `$composer`.endReplaceGroup();
            break;
         }
         default:
            `$composer`.startReplaceGroup(-23892649);
            `$composer`.endReplaceGroup();
            throw new NoWhenBranchMatchedException();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var121: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var121 != null) {
      var121.updateScope(ShelvesKt::AdaptiveShelf$lambda$5);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 240008196, startOffset = 13459, endOffset = 14383)
private fun ShelfFrame(title: String, state: LazyListState, modifier: Modifier, step: Dp, headerExtra: (() -> Unit)? = ..., content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(240008196);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(ShelfFrame)N(title,state,modifier,step:c#ui.unit.Dp,headerExtra,content)274@13675L7,275@13699L24,276@13759L7,277@13788L593:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(state)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(step)) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(headerExtra)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 16) != 0) {
         headerExtra = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(240008196, `$dirty`, -1, "com.auralys.desktop.ShelfFrame (Shelves.kt:273)");
      }

      val scope: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `horizontalAlignment$iv`: Any = `$composer`.consume(scope);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `horizontalAlignment$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      val `modifier$iv$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (`modifier$iv$iv` === Composer.Companion.getEmpty()) {
         val var59: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var59);
         var10000 = var59;
      } else {
         var10000 = `modifier$iv$iv`;
      }

      val `$i$f$Layout`: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var45: CompositionLocal = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(var45);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val stepPx: Float = (`$changed$iv` as Density).toPx-0680j_4(step);
      val var47: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)28), 0.0F, 0.0F, 13, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var58: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val var60: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var47);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and var60 shl 6;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var58, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$ShelfFrame_jIwJxvA_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1999496873, "C278@13872L447,278@13851L468,283@14328L29,284@14366L9:Shelves.kt#31dvcs");
      ComponentsKt.SectionHeader(
         title,
         null,
         ComposableLambdaKt.rememberComposableLambda(-541624311, true, ShelvesKt::ShelfFrame_jIwJxvA$lambda$1$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         384 or 14 and `$dirty`,
         2
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)6)), `$composer`, 6);
      content.invoke(`$composer`, 14 and `$dirty` shr 15);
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

   val var64: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var64 != null) {
      var64.updateScope(ShelvesKt::ShelfFrame_jIwJxvA$lambda$2);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 529391785, startOffset = 14529, endOffset = 15244)
private fun CardShelf(
   title: String,
   items: List<YTItem>,
   songs: List<SongItem>,
   onOpen: (YTItem, List<SongItem>) -> Unit,
   modifier: Modifier,
   step: Dp,
   spacing: Dp,
   card: (YTItem, () -> Unit) -> Unit
) {
   `$composer` = `$composer`.startRestartGroup(529391785);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(CardShelf)N(title,items,songs,onOpen,modifier,step:c#ui.unit.Dp,spacing:c#ui.unit.Dp,card)300@14788L23,301@14857L385,301@14816L426:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(items) else `$composer`.changedInstance(items))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onOpen)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(step)) 131072 else 65536;
   }

   if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changed(spacing)) 1048576 else 524288;
   }

   if ((`$changed` and 12582912) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(card)) 8388608 else 4194304;
   }

   if (`$composer`.shouldExecute((`$dirty` and 4793491) != 4793490, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(529391785, `$dirty`, -1, "com.auralys.desktop.CardShelf (Shelves.kt:299)");
      }

      val state: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      ShelfFrame-jIwJxvA(
         title,
         state,
         modifier,
         step,
         null,
         ComposableLambdaKt.rememberComposableLambda(-2143286700, true, ShelvesKt::CardShelf_nbWgWpA$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         196608 or 14 and `$dirty` or 896 and `$dirty` shr 6 or 7168 and `$dirty` shr 6,
         16
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(ShelvesKt::CardShelf_nbWgWpA$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1782537952, startOffset = 15597, endOffset = 17042)
private fun ListShelf(title: String, songs: List<SongItem>, onOpen: (YTItem, List<SongItem>) -> Unit, modifier: Modifier, pageWidth: Dp) {
   `$composer` = `$composer`.startRestartGroup(-1782537952);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(ListShelf)N(title,songs,onOpen,modifier,pageWidth:c#ui.unit.Dp)317@15757L7,318@15781L23,326@16295L45,329@16448L167,333@16623L417,327@16345L695:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onOpen)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(pageWidth)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1782537952, `$dirty`, -1, "com.auralys.desktop.ListShelf (Shelves.kt:316)");
      }

      val state: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val rows: Any = `$composer`.consume(state);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val player: PlayerController = rows as PlayerController;
      val var26: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      val gap: Float = Dp.constructor-impl((float)12);
      val var28: Float = Dp.constructor-impl(
         pageWidth - Dp.constructor-impl(Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)6)) * (float)2)
      );
      val var30: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
         ShelfFill.INSTANCE, var28, Dp.constructor-impl((float)340), Dp.constructor-impl((float)460), gap, 0, 16, null
      );
      val var36: Int = ShelfFill.INSTANCE.listRows(songs.size(), var30.getCount());
      val var42: Int = (songs.size() + var36 - 1) / var36;
      var var55: ShelfFill.Fit = if (var42 < var30.getCount())
         ShelfFill.INSTANCE.fit-lDy3nrA(var28, Dp.constructor-impl((float)340), Dp.constructor-impl((float)460), gap, var42)
         else
         var30;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 673001613, "CC(remember):Shelves.kt#9igjgp");
      val var19: Boolean = ((`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changed(songs)) or `$composer`.changed(var36);
      val `it$iv`: Any = `$composer`.rememberedValue();
      if (!var19 && `it$iv` != Composer.Companion.getEmpty()) {
         var55 = (ShelfFill.Fit)`it$iv`;
      } else {
         val `value$iv`: Any = CollectionsKt.chunked(songs, var36);
         `$composer`.updateRememberedValue(`value$iv`);
         var55 = (ShelfFill.Fit)`value$iv`;
      }

      val var49: java.util.List = var55 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ShelfFrame-jIwJxvA(
         title,
         var26,
         modifier,
         Dp.constructor-impl(Dp.constructor-impl(var55.getSize-D9Ej5fM() + gap) * (float)var55.getCount()),
         ComposableLambdaKt.rememberComposableLambda(839406508, true, ShelvesKt::ListShelf_3xixttE$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(1921214795, true, ShelvesKt::ListShelf_3xixttE$lambda$2, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         221184 or 14 and `$dirty` or 896 and `$dirty` shr 3,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var57: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var57 != null) {
      var57.updateScope(ShelvesKt::ListShelf_3xixttE$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1577569828, startOffset = 17361, endOffset = 18382)
private fun TileShelf(title: String, items: List<YTItem>, songs: List<SongItem>, onOpen: (YTItem, List<SongItem>) -> Unit, modifier: Modifier, pageWidth: Dp) {
   `$composer` = `$composer`.startRestartGroup(1577569828);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(TileShelf)N(title,items,songs,onOpen,modifier,pageWidth:c#ui.unit.Dp)352@17529L23,355@17692L36,356@17805L575,356@17733L647:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(items) else `$composer`.changedInstance(items))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onOpen)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(pageWidth)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1577569828, `$dirty`, -1, "com.auralys.desktop.TileShelf (Shelves.kt:351)");
      }

      val state: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      val gap: Float = Dp.constructor-impl((float)10);
      val var22: ShelfFill.Fit = ShelfFill.INSTANCE
         .fit-lDy3nrA(
            Dp.constructor-impl(pageWidth - Dp.constructor-impl(ComponentsKt.getGutter() * (float)2)),
            Dp.constructor-impl((float)296),
            Dp.constructor-impl((float)400),
            gap,
            (items.size() + 1) / 2
         );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -78840152, "CC(remember):Shelves.kt#9igjgp");
      val var34: Boolean = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changed(items);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var37: Any;
      if (!var34 && `it$iv` != Composer.Companion.getEmpty()) {
         var37 = `it$iv`;
      } else {
         val `value$iv`: Any = CollectionsKt.chunked(items, 2);
         `$composer`.updateRememberedValue(`value$iv`);
         var37 = `value$iv`;
      }

      val var29: java.util.List = var37 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ShelfFrame-jIwJxvA(
         title,
         state,
         modifier,
         Dp.constructor-impl(Dp.constructor-impl(var22.getSize-D9Ej5fM() + gap) * (float)var22.getCount()),
         null,
         ComposableLambdaKt.rememberComposableLambda(-1121818407, true, ShelvesKt::TileShelf_aoAMqTM$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         196608 or 14 and `$dirty` or 896 and `$dirty` shr 6,
         16
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var38: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var38 != null) {
      var38.updateScope(ShelvesKt::TileShelf_aoAMqTM$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2136284664, startOffset = 18556, endOffset = 20397)
private fun TileCard(item: YTItem, width: Dp, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(2136284664);
   ComposerKt.sourceInformation(
      `$composer`, "C(TileCard)N(item,width:c#ui.unit.Dp,onClick)371@18642L7,372@18666L24,375@18815L232,380@19149L1246:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(item)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(width)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2136284664, `$dirty`, -1, "com.auralys.desktop.TileCard (Shelves.kt:370)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var shape: RoundedCornerShape = (RoundedCornerShape)`$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = shape as Skin;
      val var105: Touch = cardTouch(item, onClick, `$composer`, 14 and `$dirty` or 112 and `$dirty` shr 3);
      val tinted: Boolean = Quality.INSTANCE.getLevel() == 0;
      val var10000: Color;
      if (tinted) {
         `$composer`.startReplaceGroup(-24799015);
         ComposerKt.sourceInformation(`$composer`, "374@18754L33");
         val var107: Color = CoverTintKt.rememberCoverTint(item.getThumbnail(), `$composer`, 0);
         `$composer`.endReplaceGroup();
         var10000 = var107;
      } else {
         `$composer`.startReplaceGroup(-768731675);
         `$composer`.endReplaceGroup();
         var10000 = null;
      }

      val var108: State = SingleValueAnimationKt.animateColorAsState-euL9pac(
         if (tinted)
            (if (var10000 != null) ColorKt.lerp-jxsXWHM(var10000.unbox-impl(), Color.Companion.getBlack-0d7_KjU(), 0.42F) else ColorKt.Color(4280953390L))
            else
            skin.getSheetAlt-0d7_KjU(),
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 260 else 0, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         0,
         12
      );
      shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(
         Dp.constructor-impl((float)14 * ExtraRules.INSTANCE.cornerScale(Store.INSTANCE.getSettings().getCornerStyle()))
      );
      val var112: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, width), Dp.constructor-impl((float)72)).then(var105.getModifier()),
               shape as Shape
            ),
            TileCard_rAjV9yQ$lambda$1(var108),
            null,
            2,
            null
         )
         .then(
            if (tinted)
               Modifier.Companion as Modifier
               else
               BorderKt.border-xT4_qwU(Modifier.Companion as Modifier, Dp.constructor-impl((float)0.7), skin.getHairline-0d7_KjU(), shape as Shape)
         );
      val var116: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var116, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var112);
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
      val `$this$TileCard_rAjV9yQ_u24lambda_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -39367880, "C390@19478L452,398@19939L450:Shelves.kt#31dvcs");
      var var118: Modifier = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)72));
      val var121: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var121, false);
      var `$changed$iv$ivx`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var118);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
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

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 54 shr 6;
      val `$this$TileCard_rAjV9yQ_u24lambda_u242_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1938659500, "C391@19555L43:Shelves.kt#31dvcs");
      ComponentsKt.Cover-y0ezcJw(
         item.getThumbnail(), Dp.constructor-impl((float)72), null, false, Dp.box-impl(Dp.constructor-impl((float)0)), false, `$composer`, 24624, 44
      );
      if (item is SongItem && var105.getHovered()) {
         `$composer`.startReplaceGroup(-1938568206);
         ComposerKt.sourceInformation(`$composer`, "393@19668L238");
         val var145: Modifier = BackgroundKt.background-bw27NRU$default(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)72)),
            Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.38F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
         val var150: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var150, false);
         val `$changed$iv$ivxx`: Int = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var145);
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
         val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxxx`: Int = 6 or 112 and 54 shr 6;
         val `$this$TileCard_rAjV9yQ_u24lambda_u242_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1037495515, "C394@19797L91:Shelves.kt#31dvcs");
         IconKt.Icon-ww6aTOc(
            PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
            "Putar",
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)26)),
            Color.Companion.getWhite-0d7_KjU(),
            `$composer`,
            3504,
            0
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1938308736);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var118 = PaddingKt.padding-VpY3zN4$default(
         RowScope.weight$default(`$this$TileCard_rAjV9yQ_u24lambda_u242`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivx` = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      `$changed$iv$ivx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var118);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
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

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivx` = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 0 shr 6;
      val var141: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2000723585, "C399@20009L165,400@20187L192:Shelves.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         item.getTitle(),
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         if (tinted) Color.Companion.getWhite-0d7_KjU() else skin.getText-0d7_KjU(),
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
         2,
         0,
         null,
         T.INSTANCE.getTitle(),
         `$composer`,
         48,
         24960,
         110584
      );
      TextKt.Text-Nvy7gAk(
         ComponentsKt.subtitleOf(item),
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         if (tinted) Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.72F, 0.0F, 0.0F, 0.0F, 14, null) else skin.getMuted-0d7_KjU(),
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
         48,
         24960,
         110584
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

   val var164: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var164 != null) {
      var164.updateScope(ShelvesKt::TileCard_rAjV9yQ$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1880557756, startOffset = 20419, endOffset = 22690)
private fun ListRow(song: SongItem, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-1880557756);
   ComposerKt.sourceInformation(
      `$composer`, "C(ListRow)N(song,onClick)407@20495L7,408@20526L7,409@20563L7,411@20693L71,411@20635L130,412@20770L1918:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(song)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1880557756, `$dirty`, -1, "com.auralys.desktop.ListRow (Shelves.kt:406)");
      }

      val nav: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.consume(nav);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `modifier$iv` as Skin;
      val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `horizontalArrangement$iv`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var113: Nav = `horizontalArrangement$iv` as Nav;
      val var115: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `verticalAlignment$iv`: Any = `$composer`.consume(var115);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var114: PlayerController = `verticalAlignment$iv` as PlayerController;
      var var10000: SongItem = (`verticalAlignment$iv` as PlayerController).getCurrent();
      val var116: Boolean = (if (var10000 != null) var10000.getId() else null) == song.getId();
      var var224: Function0 = onClick;
      var var10001: Boolean = false;
      var var10002: Float = 0.0F;
      var var10003: Float = 0.995F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 965236939, "CC(remember):Shelves.kt#9igjgp");
      val var133: Boolean = `$composer`.changedInstance(song) or `$composer`.changedInstance(var114) or `$composer`.changedInstance(var113);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (!var133 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10004 = `$changed$iv`;
      } else {
         val var111: Function1 = ShelvesKt::ListRow$lambda$0$0;
         var224 = onClick;
         var10001 = false;
         var10002 = 0.0F;
         var10003 = 0.995F;
         `$composer`.updateRememberedValue(var111);
         var10004 = var111;
      }

      `modifier$iv` = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var118: Touch = MotionKt.rememberTouch(
         var224, var10001, var10002, var10003, (Function1<? super Offset, Unit>)`modifier$iv`, `$composer`, 3072 or 14 and `$dirty` shr 3, 6
      );
      `modifier$iv` = PaddingKt.padding-qDBjuR0$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)64))
                  .then(var118.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
            ),
            if (var116) skin.getSelect-0d7_KjU() else (if (var118.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)6),
         0.0F,
         Dp.constructor-impl((float)2),
         0.0F,
         10,
         null
      );
      `verticalAlignment$iv` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var137: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), (Vertical)`verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`modifier$iv`);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var137, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$ListRow_u24lambda_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -879312861, "C422@21154L719,434@21882L29,435@21920L335,439@22278L40,443@22407L90,444@22552L32,440@22327L355:Shelves.kt#31dvcs"
      );
      val `$this$dp$iv`: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `origin$delegate`: Modifier = Modifier.Companion as Modifier;
      var `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`$this$dp$iv`, false);
      var `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `origin$delegate`);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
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

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$ListRow_u24lambda_u241_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 75111175, "C423@21209L43:Shelves.kt#31dvcs");
      ComponentsKt.Cover-y0ezcJw(
         song.getThumbnail(), Dp.constructor-impl((float)52), null, false, Dp.box-impl(Dp.constructor-impl((float)8)), false, `$composer`, 24624, 44
      );
      if (var118.getHovered()) {
         `$composer`.startReplaceGroup(75174631);
         ComposerKt.sourceInformation(`$composer`, "425@21302L269");
         val var186: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)52)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)8)) as Shape
            ),
            Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.38F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
         val var195: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var195, false);
         val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var186);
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$ListRow_u24lambda_u241_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 665982873, "C426@21462L91:Shelves.kt#31dvcs");
         IconKt.Icon-ww6aTOc(
            PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
            "Putar",
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)),
            Color.Companion.getWhite-0d7_KjU(),
            `$composer`,
            3504,
            0
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else if (var116) {
         `$composer`.startReplaceGroup(75490769);
         ComposerKt.sourceInformation(`$composer`, "429@21622L227");
         val var189: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)52)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)8)) as Shape
            ),
            Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.38F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
         val var198: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var198, false);
         val var207: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var189);
         val var212: Function0 = ComposeUiNode.Companion.getConstructor();
         val var213: Int = 6 or 896 and var207 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var212);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
         val var217: Int = 14 and var213 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val var219: Int = 6 or 112 and 48 shr 6;
         val var220: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1913865606, "C430@21782L49:Shelves.kt#31dvcs");
         WidgetsKt.PlayingBars-KTwxG1Y(Color.Companion.getWhite-0d7_KjU(), null, var114.getPlaying(), `$composer`, 6, 2);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(75739668);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      `origin$delegate` = RowScope.weight$default(`$this$ListRow_u24lambda_u241`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivx` = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      `$changed$iv$ivx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, `origin$delegate`);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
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

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivxx` = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 0 shr 6;
      val var181: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1607994282, "C436@21962L164,437@22139L106:Shelves.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         song.getTitle(),
         null,
         0L,
         null,
         0L,
         null,
         if (var116) FontWeight.Companion.getBold() else null,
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
         110526
      );
      TextKt.Text-Nvy7gAk(
         ComponentsKt.artistsOf(song),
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, -998161776, "CC(remember):Shelves.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var165: Any = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
         `$composer`.updateRememberedValue(var165);
         var10000 = (SongItem)var165;
      } else {
         var10000 = (SongItem)`it$ivx`;
      }

      val var140: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var236: ImageVector = MoreVertKt.getMoreVert(Rounded.INSTANCE);
      var var240: java.lang.String = "Lainnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -998157598, "CC(remember):Shelves.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(song) or `$composer`.changedInstance(var114) or `$composer`.changedInstance(var113);
      `it$ivx` = `$composer`.rememberedValue();
      val var241: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var241 = `it$ivx`;
      } else {
         val var104: Function0 = ShelvesKt::ListRow$lambda$1$5$0;
         var240 = "Lainnya";
         `$composer`.updateRememberedValue(var104);
         var241 = var104;
      }

      val var141: Function0 = var241 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var var242: Function0 = var141;
      val var243: Modifier = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -998153016, "CC(remember):Shelves.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var106: Function1 = ShelvesKt::ListRow$lambda$1$6$0;
         var242 = var141;
         `$composer`.updateRememberedValue(var106);
         var10004 = var106;
      } else {
         var10004 = `it$ivx`;
      }

      val var142: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var236,
         var240,
         var242,
         OnGloballyPositionedModifierKt.onGloballyPositioned(var243, var142),
         Color.box-impl(skin.getMuted-0d7_KjU()),
         Dp.constructor-impl((float)34),
         Dp.constructor-impl((float)20),
         false,
         false,
         `$composer`,
         1772592,
         384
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

   val var237: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var237 != null) {
      var237.updateScope(ShelvesKt::ListRow$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1737438798, startOffset = 22800, endOffset = 23329)
private fun PlayDisc(alpha: Float, modifier: Modifier, size: Dp = ...) {
   `$composer` = `$composer`.startRestartGroup(-1737438798);
   ComposerKt.sourceInformation(`$composer`, "C(PlayDisc)N(alpha,modifier,size:c#ui.unit.Dp)459@22944L153,456@22871L456:Shelves.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(alpha)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         size = Dp.constructor-impl((float)38);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1737438798, `$dirty`, -1, "com.auralys.desktop.PlayDisc (Shelves.kt:455)");
      }

      val var10000: Modifier = SizeKt.size-3ABfNKs(modifier, size);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1063598027, "CC(remember):Shelves.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 14) == 4;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var53: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var53 = `$changed$iv`;
      } else {
         var53 = ShelvesKt::PlayDisc_6a0pyJM$lambda$0$0;
         `$composer`.updateRememberedValue(var53);
         var53 = var53;
      }

      val var44: Function1 = var53 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var45: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(var10000, var44), RoundedCornerShapeKt.getCircleShape() as Shape),
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22F, 0.0F, 0.0F, 0.0F, 14, null),
         null,
         2,
         null
      );
      val var46: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var50: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var46, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var45);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var50, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$PlayDisc_6a0pyJM_u24lambda_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -968032407, "C467@23227L98:Shelves.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
         "Putar",
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(size * 0.58F)),
         Color.Companion.getWhite-0d7_KjU(),
         `$composer`,
         3120,
         0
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

   val var52: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var52 != null) {
      var52.updateScope(ShelvesKt::PlayDisc_6a0pyJM$lambda$2);
   }
}

@Composable
@FunctionKeyMeta(key = -485899812, startOffset = 23351, endOffset = 23732)
private fun cardTouch(item: YTItem, onClick: () -> Unit): Touch {
   ComposerKt.sourceInformationMarkerStart(`$composer`, -485899812, "C(cardTouch)N(item,onClick)472@23432L7,473@23469L7,475@23521L209:Shelves.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-485899812, `$changed`, -1, "com.auralys.desktop.cardTouch (Shelves.kt:471)");
   }

   val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
   val `$i$f$getCurrent`: Any = `$composer`.consume(player);
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val nav: Nav = `$i$f$getCurrent` as Nav;
   val song: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
   val var10: Any = `$composer`.consume(song);
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var26: PlayerController = var10 as PlayerController;
   val var27: SongItem = item as? SongItem;
   var var10000: Function0 = onClick;
   var var10001: Boolean = false;
   var var10002: Float = 1.02F;
   var var10003: Float = 0.97F;
   val var10004: Function1;
   if (var27 == null) {
      `$composer`.startReplaceGroup(-1401225393);
      `$composer`.endReplaceGroup();
      var10004 = null;
   } else {
      `$composer`.startReplaceGroup(-1401225392);
      ComposerKt.sourceInformation(`$composer`, "*479@23648L73");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 308130319, "CC(remember):Shelves.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(var27) or `$composer`.changedInstance(var26) or `$composer`.changedInstance(nav);
      val `it$iv`: Any = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10000 = (Function0)`it$iv`;
      } else {
         val `value$iv`: Any = ShelvesKt::cardTouch$lambda$0$0$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = (Function0)`value$iv`;
      }

      val var20: Function1 = var10000 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = onClick;
      var10001 = false;
      var10002 = 1.02F;
      var10003 = 0.97F;
      `$composer`.endReplaceGroup();
      var10004 = var20;
   }

   val var28: Touch = MotionKt.rememberTouch(var10000, var10001, var10002, var10003, var10004, `$composer`, 3456 or 14 and `$changed` shr 3, 2);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var28;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 411544090, startOffset = 23884, endOffset = 26089)
private fun BigCard(item: YTItem, onClick: () -> Unit, width: Dp = ...) {
   `$composer` = `$composer`.startRestartGroup(411544090);
   ComposerKt.sourceInformation(`$composer`, "C(BigCard)N(item,onClick,width:c#ui.unit.Dp)486@23978L7,487@24002L24,488@24043L105:Shelves.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(item)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(width)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         width = Dp.constructor-impl((float)216);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(411544090, `$dirty`, -1, "com.auralys.desktop.BigCard (Shelves.kt:485)");
      }

      val var77: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `horizontalAlignment$iv`: Any = `$composer`.consume(var77);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var76: Skin = `horizontalAlignment$iv` as Skin;
      val var78: Touch = cardTouch(item, onClick, `$composer`, 14 and `$dirty` or 112 and `$dirty`);
      val `disc$delegate`: State = AnimateAsStateKt.animateFloatAsState(
         if (var78.getHovered() && item is SongItem) 1.0F else 0.0F,
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 150 else 0, 0, null, 6, null) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      if (Quality.INSTANCE.getLevel() == 0) {
         `$composer`.startReplaceGroup(-1821314366);
         ComposerKt.sourceInformation(`$composer`, "490@24198L33,491@24253L213,496@24521L936");
         val var79: Color = CoverTintKt.rememberCoverTint(item.getThumbnail(), `$composer`, 0);
         val var82: State = SingleValueAnimationKt.animateColorAsState-euL9pac(
            if (var79 != null) ColorKt.lerp-jxsXWHM(var79.unbox-impl(), Color.Companion.getBlack-0d7_KjU(), 0.42F) else ColorKt.Color(4280953390L),
            AnimationSpecKt.tween$default(if (MotionKt.animated()) 260 else 0, 0, null, 6, null) as AnimationSpec,
            null,
            null,
            `$composer`,
            0,
            12
         );
         val var88: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               PaddingKt.padding-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, width).then(var78.getModifier()), Dp.constructor-impl((float)8)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)18)) as Shape
            ),
            BigCard_6a0pyJM$lambda$2(var82),
            null,
            2,
            null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `$composer$iv$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         val `localMap$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `factory$iv$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `$composer$iv$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `$changed$iv$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var88);
         val `$i$f$ReusableComposeNode`: Function0 = ComposeUiNode.Companion.getConstructor();
         val var30: Int = 6 or 896 and `localMap$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`$i$f$ReusableComposeNode`);
         } else {
            `$composer`.useNode();
         }

         val `$composer$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$composer$iv`, `$composer$iv$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(`$composer$iv`, `$composer$iv$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         androidx.compose.runtime.Updater.set-impl(`$composer$iv`, `factory$iv$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$composer$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$composer$iv`, `$changed$iv$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changedx`: Int = 14 and var30 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val var37: Int = 6 or 112 and 0 shr 6;
         val `$changed$iv`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 521271017, "C497@24630L357,502@25000L447:Shelves.kt#31dvcs");
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         var `measurePolicy$iv`: Modifier = Modifier.Companion as Modifier;
         var `$composer$iv$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         var `localMap$iv$ivx`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         var `factory$iv$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         var `$composer$iv$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         var `$changed$iv$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `measurePolicy$iv`);
         var `$i$f$ReusableComposeNodex`: Function0 = ComposeUiNode.Companion.getConstructor();
         var var58: Int = 6 or 896 and `localMap$iv$ivx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`$i$f$ReusableComposeNodex`);
         } else {
            `$composer`.useNode();
         }

         var `$composer$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `$composer$iv$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `$composer$iv$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `factory$iv$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$composer$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `$changed$iv$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         var `$changedxx`: Int = 14 and var58 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         var var65: Int = 6 or 112 and 0 shr 6;
         val `$i$f$getDp`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 377221215, "C498@24652L51,499@24720L141:Shelves.kt#31dvcs");
         ComponentsKt.Cover-y0ezcJw(
            item.getThumbnail(),
            Dp.constructor-impl(width - Dp.constructor-impl((float)16)),
            null,
            false,
            Dp.box-impl(Dp.constructor-impl((float)0)),
            false,
            `$composer`,
            24576,
            44
         );
         BoxKt.Box(
            BackgroundKt.background$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(`$i$f$getDp`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomCenter()), 0.0F, 1, null),
                  Dp.constructor-impl((float)72)
               ),
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(BigCard_6a0pyJM$lambda$2(var82))}),
                  0.0F,
                  0.0F,
                  0,
                  14,
                  null
               ),
               null,
               0.0F,
               6,
               null
            ),
            `$composer`,
            0
         );
         if (item is SongItem) {
            `$composer`.startReplaceGroup(1951838764);
            ComposerKt.sourceInformation(`$composer`, "500@24900L73");
            PlayDisc-6a0pyJM(
               BigCard_6a0pyJM$lambda$0(`disc$delegate`),
               PaddingKt.padding-3ABfNKs(`$i$f$getDp`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomEnd()), Dp.constructor-impl((float)12)),
               Dp.constructor-impl((float)42),
               `$composer`,
               384,
               0
            );
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(377529695);
            `$composer`.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `measurePolicy$iv` = PaddingKt.padding-qDBjuR0(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)2),
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)14)
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         `$composer$iv$ivx` = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         `localMap$iv$ivx` = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         `factory$iv$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         `$composer$iv$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
         `$changed$iv$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, `measurePolicy$iv`);
         `$i$f$ReusableComposeNodex` = ComposeUiNode.Companion.getConstructor();
         var58 = 6 or 896 and `localMap$iv$ivx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`$i$f$ReusableComposeNodex`);
         } else {
            `$composer`.useNode();
         }

         `$composer$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `$composer$iv$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `$composer$iv$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `factory$iv$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$composer$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$composer$ivx`, `$changed$iv$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         `$changedxx` = 14 and var58 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         var65 = 6 or 112 and 0 shr 6;
         val var163: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 998941841, "C503@25114L138,504@25269L164:Shelves.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            item.getTitle(),
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Color.Companion.getWhite-0d7_KjU(),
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
            432,
            24960,
            110584
         );
         TextKt.Text-Nvy7gAk(
            ComponentsKt.subtitleOf(item),
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.72F, 0.0F, 0.0F, 0.0F, 14, null),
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
            432,
            24960,
            110584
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
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1820053410);
         ComposerKt.sourceInformation(`$composer`, "508@25479L602");
         val var81: Modifier = PaddingKt.padding-3ABfNKs(
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, width).then(var78.getModifier()), Dp.constructor-impl((float)8)
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var81);
         val var97: Function0 = ComposeUiNode.Companion.getConstructor();
         val var98: Int = 6 or 896 and `$changed$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var97);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val var101: Int = 14 and var98 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val var103: Int = 6 or 112 and 0 shr 6;
         val var104: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -523593054, "C509@25558L184,513@25755L30,514@25798L117,515@25928L143:Shelves.kt#31dvcs");
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
         val var143: Function0 = ComposeUiNode.Companion.getConstructor();
         val var146: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var143);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
         val var152: Int = 14 and var146 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val var157: Int = 6 or 112 and 0 shr 6;
         val var159: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1569559179, "C510@25580L36:Shelves.kt#31dvcs");
         ComponentsKt.Cover-y0ezcJw(
            item.getThumbnail(), Dp.constructor-impl(width - Dp.constructor-impl((float)16)), null, false, null, false, `$composer`, 0, 60
         );
         if (item is SongItem) {
            `$composer`.startReplaceGroup(-743365277);
            ComposerKt.sourceInformation(`$composer`, "511@25655L73");
            PlayDisc-6a0pyJM(
               BigCard_6a0pyJM$lambda$0(`disc$delegate`),
               PaddingKt.padding-3ABfNKs(var159.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomEnd()), Dp.constructor-impl((float)12)),
               Dp.constructor-impl((float)42),
               `$composer`,
               384,
               0
            );
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(-1569416952);
            `$composer`.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
         TextKt.Text-Nvy7gAk(
            item.getTitle(),
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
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
            48,
            24960,
            110588
         );
         TextKt.Text-Nvy7gAk(
            ComponentsKt.subtitleOf(item),
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            var76.getMuted-0d7_KjU(),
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
            48,
            24960,
            110584
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var197: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var197 != null) {
      var197.updateScope(ShelvesKt::BigCard_6a0pyJM$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -915308405, startOffset = 26205, endOffset = 28253)
private fun WideCard(item: YTItem, onClick: () -> Unit, width: Dp = ...) {
   `$composer` = `$composer`.startRestartGroup(-915308405);
   ComposerKt.sourceInformation(
      `$composer`, "C(WideCard)N(item,onClick,width:c#ui.unit.Dp)523@26300L7,524@26324L24,525@26365L105,529@26577L1674:Shelves.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(item)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(width)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         width = Dp.constructor-impl((float)296);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-915308405, `$dirty`, -1, "com.auralys.desktop.WideCard (Shelves.kt:522)");
      }

      val var89: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val picH: Any = `$composer`.consume(var89);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var88: Skin = picH as Skin;
      val var90: Touch = cardTouch(item, onClick, `$composer`, 14 and `$dirty` or 112 and `$dirty`);
      val `disc$delegate`: State = AnimateAsStateKt.animateFloatAsState(
         if (var90.getHovered() && item is SongItem) 1.0F else 0.0F,
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 150 else 0, 0, null, 6, null) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      val var91: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14));
      val var93: Float = Dp.constructor-impl(width - Dp.constructor-impl((float)16));
      val var95: Float = Dp.constructor-impl(Dp.constructor-impl(var93 * 9.0F) / 16.0F);
      val var99: Modifier = PaddingKt.padding-3ABfNKs(
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, width).then(var90.getModifier()), Dp.constructor-impl((float)8)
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var99);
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
      val `$this$WideCard_6a0pyJM_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1519881975, "C530@26652L1276,556@27937L30,557@27976L117,558@28102L143:Shelves.kt#31dvcs");
      val `$this$dp$iv`: Modifier = BorderKt.border-xT4_qwU(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, var93, var95), var91 as Shape), var88.getSheetAlt-0d7_KjU(), null, 2, null
         ),
         Dp.constructor-impl((float)0.7),
         var88.getHairline-0d7_KjU(),
         var91 as Shape
      );
      val `$i$f$getDp`: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`$i$f$getDp`, false);
      val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `$this$dp$iv`);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$WideCard_6a0pyJM_u24lambda_u241_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1162353898, "C534@26844L87:Shelves.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         MusicNoteKt.getMusicNote(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)48)),
         var88.getFaint-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      val var116: java.lang.String = item.getThumbnail();
      if (var116 != null) {
         `$composer`.startReplaceGroup(1162499473);
         ComposerKt.sourceInformation(`$composer`, "537@27016L266");
         SingletonAsyncImageKt.AsyncImage-10Xjiaw(
            ComponentsKt.sized(var116, if (Quality.INSTANCE.getLevel() == 2) 400 else 560),
            null,
            SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, var93, var95),
            null,
            null,
            null,
            ContentScale.Companion.getCrop(),
            0.0F,
            null,
            0,
            false,
            `$composer`,
            1572912,
            0,
            1976
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1162768987);
         `$composer`.endReplaceGroup();
      }

      if (item is SongItem) {
         `$composer`.startReplaceGroup(1162821904);
         ComposerKt.sourceInformation(`$composer`, "553@27831L73");
         var var137: Int = (item as SongItem).getDuration();
         var137 = if (var137 != null) (if (var137.intValue() > 0) var137 else null) else null;
         if (var137 == null) {
            `$composer`.startReplaceGroup(1162868651);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(1162868652);
            ComposerKt.sourceInformation(`$composer`, "*546@27420L376");
            TextKt.Text-Nvy7gAk(
               ComponentsKt.formatTime((long)var137.intValue() * 1000L),
               PaddingKt.padding-VpY3zN4(
                  BackgroundKt.background-bw27NRU$default(
                     ClipKt.clip(
                        PaddingKt.padding-3ABfNKs(
                           `$this$WideCard_6a0pyJM_u24lambda_u241_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomStart()),
                           Dp.constructor-impl((float)10)
                        ),
                        RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)6)) as Shape
                     ),
                     Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62F, 0.0F, 0.0F, 0.0F, 14, null),
                     null,
                     2,
                     null
                  ),
                  Dp.constructor-impl((float)6),
                  Dp.constructor-impl((float)2)
               ),
               Color.Companion.getWhite-0d7_KjU(),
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
               384,
               0,
               131064
            );
            `$composer`.endReplaceGroup();
         }

         PlayDisc-6a0pyJM(
            WideCard_6a0pyJM$lambda$0(`disc$delegate`),
            PaddingKt.padding-3ABfNKs(
               `$this$WideCard_6a0pyJM_u24lambda_u241_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomEnd()),
               Dp.constructor-impl((float)10)
            ),
            Dp.constructor-impl((float)40),
            `$composer`,
            384,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1163386011);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         item.getTitle(),
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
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
         48,
         24960,
         110588
      );
      TextKt.Text-Nvy7gAk(
         ComponentsKt.subtitleOf(item),
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         var88.getMuted-0d7_KjU(),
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
         48,
         24960,
         110584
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

   val var145: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var145 != null) {
      var145.updateScope(ShelvesKt::WideCard_6a0pyJM$lambda$2);
   }
}

fun `TileCard_rAjV9yQ$lambda$1`(`$panel$delegate`: State<Color>): Long {
   return (`$panel$delegate`.getValue() as Color).unbox-impl();
}

fun `ListRow$lambda$1$3`(`$origin$delegate`: MutableState<Offset>): Long {
   return ((`$origin$delegate` as State).getValue() as Offset).unbox-impl();
}

fun `ListRow$lambda$1$4`(`$origin$delegate`: MutableState<Offset>, var1: Long) {
   `$origin$delegate`.setValue(Offset.box-impl(var1));
}

fun `BigCard_6a0pyJM$lambda$0`(`$disc$delegate`: State<java.lang.Float>): Float {
   return (`$disc$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `BigCard_6a0pyJM$lambda$2`(`$panel$delegate`: State<Color>): Long {
   return (`$panel$delegate`.getValue() as Color).unbox-impl();
}

fun `WideCard_6a0pyJM$lambda$0`(`$disc$delegate`: State<java.lang.Float>): Float {
   return (`$disc$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `ShelfStyleRow$lambda$0$0$0`(`$v`: java.lang.String, it: Settings): Settings {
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
      `$v`,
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
      -4097,
      -1,
      1023,
      null
   );
}

fun `ShelfStyleRow$lambda$0$0`(v: java.lang.String): Unit {
   Store.INSTANCE.update(ShelvesKt::ShelfStyleRow$lambda$0$0$0);
   return Unit.INSTANCE;
}

fun `ShelfStyleRow$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ShelfStyleRow(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 367603603, startOffset = 12746, endOffset = 12793)
fun `AdaptiveShelf$lambda$2`(`$fit`: ShelfFill.Fit, item: YTItem, open: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(item,open)250@12762L29:Shelves.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(367603603, `$changed`, -1, "com.auralys.desktop.AdaptiveShelf.<anonymous> (Shelves.kt:250)");
   }

   BigCard-6a0pyJM(item, open, `$fit`.getSize-D9Ej5fM(), `$composer`, 14 and `$changed` or 112 and `$changed`, 0);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1062250610, startOffset = 13014, endOffset = 13062)
fun `AdaptiveShelf$lambda$3`(`$fit`: ShelfFill.Fit, item: YTItem, open: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(item,open)254@13030L30:Shelves.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(1062250610, `$changed`, -1, "com.auralys.desktop.AdaptiveShelf.<anonymous> (Shelves.kt:254)");
   }

   WideCard-6a0pyJM(item, open, `$fit`.getSize-D9Ej5fM(), `$composer`, 14 and `$changed` or 112 and `$changed`, 0);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1756897617, startOffset = 13284, endOffset = 13340)
fun `AdaptiveShelf$lambda$4`(`$fit`: ShelfFill.Fit, item: YTItem, open: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(item,open)258@13300L38:Shelves.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(1756897617, `$changed`, -1, "com.auralys.desktop.AdaptiveShelf.<anonymous> (Shelves.kt:258)");
   }

   ComponentsKt.ItemCard--jt2gSs(item, open, 0, `$fit`.getSize-D9Ej5fM(), `$composer`, 14 and `$changed` or 112 and `$changed`, 4);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   return Unit.INSTANCE;
}

fun `AdaptiveShelf$lambda$5`(
   `$title`: java.lang.String,
   `$items`: java.util.List,
   `$onOpen`: Function2,
   `$modifier`: Modifier,
   `$index`: Int,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   AdaptiveShelf(`$title`, `$items`, `$onOpen`, `$modifier`, `$index`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ShelfFrame_jIwJxvA$lambda$1$0$0$0`(`$scope`: CoroutineScope, `$state`: LazyListState, `$stepPx`: Float): Unit {
   BuildersKt.launch$default(`$scope`, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$state`, `$stepPx`, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$state = `$state`;
         this.$stepPx = `$stepPx`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: ScrollableState = this.$state as ScrollableState;
               val var10001: Float = -this.$stepPx;
               val var10003: Continuation = this as Continuation;
               this.label = 1;
               if (ScrollExtensionsKt.animateScrollBy$default(var10000, var10001, null, var10003, 2, null) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$state, this.$stepPx, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 3, null);
   return Unit.INSTANCE;
}

fun `ShelfFrame_jIwJxvA$lambda$1$0$1$0`(`$scope`: CoroutineScope, `$state`: LazyListState, `$stepPx`: Float): Unit {
   BuildersKt.launch$default(`$scope`, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$state`, `$stepPx`, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$state = `$state`;
         this.$stepPx = `$stepPx`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: ScrollableState = this.$state as ScrollableState;
               val var10001: Float = this.$stepPx;
               val var10003: Continuation = this as Continuation;
               this.label = 1;
               if (ScrollExtensionsKt.animateScrollBy$default(var10000, var10001, null, var10003, 2, null) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$state, this.$stepPx, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 3, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -541624311, startOffset = 13872, endOffset = 14319)
fun `ShelfFrame_jIwJxvA$lambda$1$0`(
   `$headerExtra`: Function2, `$state`: LazyListState, `$skin`: Skin, `$scope`: CoroutineScope, `$stepPx`: Float, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C280@13988L51,280@13920L188,281@14191L50,281@14121L188:Shelves.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-541624311, `$changed`, -1, "com.auralys.desktop.ShelfFrame.<anonymous>.<anonymous> (Shelves.kt:279)");
      }

      if (`$headerExtra` == null) {
         `$composer`.startReplaceGroup(662309104);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-809919183);
         ComposerKt.sourceInformation(`$composer`, "279@13899L8");
         `$headerExtra`.invoke(`$composer`, 0);
         `$composer`.endReplaceGroup();
      }

      var var7: ImageVector = KeyboardArrowLeftKt.getKeyboardArrowLeft(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE);
      var var8: Float = Dp.constructor-impl((float)34);
      var var25: Boolean = `$state`.getCanScrollBackward();
      var var28: Long = `$skin`.getMuted-0d7_KjU();
      var var10000: ImageVector = var7;
      var var10001: java.lang.String = "Geser kiri";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -809916292, "CC(remember):Shelves.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(`$scope`) or `$composer`.changed(`$state`) or `$composer`.changed(`$stepPx`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var22: Function0 = ShelvesKt::ShelfFrame_jIwJxvA$lambda$1$0$0$0;
         var10000 = var7;
         var10001 = "Geser kiri";
         `$composer`.updateRememberedValue(var22);
         var10002 = var22;
      }

      var var12: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var10000, var10001, var12, null, Color.box-impl(var28), var8, 0.0F, var25, false, `$composer`, 196656, 328);
      var7 = KeyboardArrowRightKt.getKeyboardArrowRight(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE);
      var8 = Dp.constructor-impl((float)34);
      var25 = `$state`.getCanScrollForward();
      var28 = `$skin`.getMuted-0d7_KjU();
      var10000 = var7;
      var10001 = "Geser kanan";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -809909797, "CC(remember):Shelves.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$scope`) or `$composer`.changed(`$state`) or `$composer`.changed(`$stepPx`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var38: Function0 = ShelvesKt::ShelfFrame_jIwJxvA$lambda$1$0$1$0;
         var10000 = var7;
         var10001 = "Geser kanan";
         `$composer`.updateRememberedValue(var38);
         var10002 = var38;
      }

      var12 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var10000, var10001, var12, null, Color.box-impl(var28), var8, 0.0F, var25, false, `$composer`, 196656, 328);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ShelfFrame_jIwJxvA$lambda$2`(
   `$title`: java.lang.String,
   `$state`: LazyListState,
   `$modifier`: Modifier,
   `$step`: Float,
   `$headerExtra`: Function2,
   `$content`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   ShelfFrame-jIwJxvA(
      `$title`, `$state`, `$modifier`, `$step`, `$headerExtra`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}

fun `CardShelf_nbWgWpA$lambda$0$0$0$0`(i: Int, item: YTItem): Any {
   return "$i:${item.getId()}";
}

fun `CardShelf_nbWgWpA$lambda$0$0$0`(
   `$items`: java.util.List, `$card`: Function4, `$onOpen`: Function2, `$songs`: java.util.List, `$this$LazyRow`: LazyListScope
): Unit {
   val `key$iv`: Function2 = ShelvesKt::CardShelf_nbWgWpA$lambda$0$0$0$0;
   `$this$LazyRow`.items(
      `$items`.size(),
      if (`key$iv` != null) new ShelvesKt$CardShelf_nbWgWpA$lambda$0$0$0$$inlined$itemsIndexed$default$1(`key$iv`, `$items`) else null,
      new ShelvesKt$CardShelf_nbWgWpA$lambda$0$0$0$$inlined$itemsIndexed$default$2(`$items`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996, true, new ShelvesKt$CardShelf_nbWgWpA$lambda$0$0$0$$inlined$itemsIndexed$default$3(`$items`, `$card`, `$onOpen`, `$songs`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2143286700, startOffset = 14857, endOffset = 15242)
fun `CardShelf_nbWgWpA$lambda$0`(
   `$state`: LazyListState,
   `$spacing`: Float,
   `$items`: java.util.List,
   `$card`: Function4,
   `$onOpen`: Function2,
   `$songs`: java.util.List,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C302@15022L214,302@14867L369:Shelves.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2143286700, `$changed`, -1, "com.auralys.desktop.CardShelf.<anonymous> (Shelves.kt:302)");
      }

      var var10000: Any = null;
      var var10001: LazyListState = `$state`;
      val var32: PaddingValues = PaddingKt.PaddingValues-YgX7TsA(
         Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)8)), Dp.constructor-impl((float)4)
      );
      var var10003: Boolean = false;
      val var10004: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(`$spacing`) as Horizontal;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1885788874, "CC(remember):Shelves.kt#9igjgp");
      val var31: Boolean = `$composer`.changedInstance(`$items`) or `$composer`.changed(`$card`) or `$composer`.changed(`$onOpen`) or `$composer`.changedInstance(
         `$songs`
      );
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var31 && `it$iv` != Composer.Companion.getEmpty()) {
         var10009 = `it$iv`;
      } else {
         val var25: Function1 = ShelvesKt::CardShelf_nbWgWpA$lambda$0$0$0;
         var10000 = null;
         var10001 = `$state`;
         var10003 = false;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var25);
         var10009 = var25;
      }

      val var27: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyRow(
         (Modifier)var10000,
         var10001,
         var32,
         var10003,
         var10004,
         (Vertical)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var27,
         `$composer`,
         0,
         489
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `CardShelf_nbWgWpA$lambda$1`(
   `$title`: java.lang.String,
   `$items`: java.util.List,
   `$songs`: java.util.List,
   `$onOpen`: Function2,
   `$modifier`: Modifier,
   `$step`: Float,
   `$spacing`: Float,
   `$card`: Function4,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   CardShelf-nbWgWpA(
      `$title`,
      `$items`,
      `$songs`,
      `$onOpen`,
      `$modifier`,
      `$step`,
      `$spacing`,
      `$card`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1)
   );
   return Unit.INSTANCE;
}

fun `ListShelf_3xixttE$lambda$1$0$0`(`$player`: PlayerController, `$songs`: java.util.List): Unit {
   `$player`.setShuffle(false);
   `$player`.play(`$songs`, 0);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 839406508, startOffset = 16448, endOffset = 16615)
fun `ListShelf_3xixttE$lambda$1`(`$player`: PlayerController, `$songs`: java.util.List, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C330@16482L49,330@16462L102,331@16577L28:Shelves.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(839406508, `$changed`, -1, "com.auralys.desktop.ListShelf.<anonymous> (Shelves.kt:330)");
      }

      var var10000: java.lang.String = "Putar semua";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -784196323, "CC(remember):Shelves.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changedInstance(`$songs`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var15: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var15 = `it$iv`;
      } else {
         var15 = ShelvesKt::ListShelf_3xixttE$lambda$1$0$0;
         var10000 = "Putar semua";
         `$composer`.updateRememberedValue(var15);
         var15 = var15;
      }

      val `$this$dp$iv`: Function0 = var15 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, `$this$dp$iv`, null, PlayArrowKt.getPlayArrow(Rounded.INSTANCE), false, false, false, `$composer`, 6, 116);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ListShelf_3xixttE$lambda$2$0$0$0`(i: Int, var1: java.util.List): Any {
   return "page$i";
}

fun `ListShelf_3xixttE$lambda$2$0$0`(
   `$pages`: java.util.List, `$fit`: ShelfFill.Fit, `$onOpen`: Function2, `$songs`: java.util.List, `$this$LazyRow`: LazyListScope
): Unit {
   val `key$iv`: Function2 = ShelvesKt::ListShelf_3xixttE$lambda$2$0$0$0;
   `$this$LazyRow`.items(
      `$pages`.size(),
      if (`key$iv` != null) new ShelvesKt$ListShelf_3xixttE$lambda$2$0$0$$inlined$itemsIndexed$default$1(`key$iv`, `$pages`) else null,
      new ShelvesKt$ListShelf_3xixttE$lambda$2$0$0$$inlined$itemsIndexed$default$2(`$pages`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996, true, new ShelvesKt$ListShelf_3xixttE$lambda$2$0$0$$inlined$itemsIndexed$default$3(`$pages`, `$fit`, `$onOpen`, `$songs`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1921214795, startOffset = 16623, endOffset = 17040)
fun `ListShelf_3xixttE$lambda$2`(
   `$state`: LazyListState,
   `$gap`: Float,
   `$pages`: java.util.List,
   `$fit`: ShelfFill.Fit,
   `$onOpen`: Function2,
   `$songs`: java.util.List,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C334@16784L250,334@16633L401:Shelves.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1921214795, `$changed`, -1, "com.auralys.desktop.ListShelf.<anonymous> (Shelves.kt:334)");
      }

      var var10000: Any = null;
      var var10001: LazyListState = `$state`;
      val var32: PaddingValues = PaddingKt.PaddingValues-YgX7TsA(
         Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)6)), Dp.constructor-impl((float)4)
      );
      var var10003: Boolean = false;
      val var10004: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(`$gap`) as Horizontal;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -548513883, "CC(remember):Shelves.kt#9igjgp");
      val var31: Boolean = `$composer`.changedInstance(`$pages`) or `$composer`.changed(`$fit`) or `$composer`.changed(`$onOpen`) or `$composer`.changedInstance(
         `$songs`
      );
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var31 && `it$iv` != Composer.Companion.getEmpty()) {
         var10009 = `it$iv`;
      } else {
         val var25: Function1 = ShelvesKt::ListShelf_3xixttE$lambda$2$0$0;
         var10000 = null;
         var10001 = `$state`;
         var10003 = false;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var25);
         var10009 = var25;
      }

      val var27: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyRow(
         (Modifier)var10000,
         var10001,
         var32,
         var10003,
         var10004,
         (Vertical)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var27,
         `$composer`,
         24576,
         489
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ListShelf_3xixttE$lambda$3`(
   `$title`: java.lang.String,
   `$songs`: java.util.List,
   `$onOpen`: Function2,
   `$modifier`: Modifier,
   `$pageWidth`: Float,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   ListShelf-3xixttE(`$title`, `$songs`, `$onOpen`, `$modifier`, `$pageWidth`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `TileShelf_aoAMqTM$lambda$1$0$0$0`(i: Int, page: java.util.List): Any {
   return "tile$i:${(CollectionsKt.first(page) as YTItem).getId()}";
}

fun `TileShelf_aoAMqTM$lambda$1$0$0`(
   `$pages`: java.util.List, `$fit`: ShelfFill.Fit, `$gap`: Float, `$onOpen`: Function2, `$songs`: java.util.List, `$this$LazyRow`: LazyListScope
): Unit {
   val `key$iv`: Function2 = ShelvesKt::TileShelf_aoAMqTM$lambda$1$0$0$0;
   `$this$LazyRow`.items(
      `$pages`.size(),
      if (`key$iv` != null) new ShelvesKt$TileShelf_aoAMqTM$lambda$1$0$0$$inlined$itemsIndexed$default$1(`key$iv`, `$pages`) else null,
      new ShelvesKt$TileShelf_aoAMqTM$lambda$1$0$0$$inlined$itemsIndexed$default$2(`$pages`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996, true, new ShelvesKt$TileShelf_aoAMqTM$lambda$1$0$0$$inlined$itemsIndexed$default$3(`$pages`, `$fit`, `$gap`, `$onOpen`, `$songs`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1121818407, startOffset = 17805, endOffset = 18380)
fun `TileShelf_aoAMqTM$lambda$1`(
   `$state`: LazyListState,
   `$gap`: Float,
   `$pages`: java.util.List,
   `$fit`: ShelfFill.Fit,
   `$onOpen`: Function2,
   `$songs`: java.util.List,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C357@17959L415,357@17815L559:Shelves.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1121818407, `$changed`, -1, "com.auralys.desktop.TileShelf.<anonymous> (Shelves.kt:357)");
      }

      var var10000: Any = null;
      var var10001: LazyListState = `$state`;
      val var27: PaddingValues = PaddingKt.PaddingValues-YgX7TsA(ComponentsKt.getGutter(), Dp.constructor-impl((float)6));
      var var10003: Boolean = false;
      val var10004: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(`$gap`) as Horizontal;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -30692488, "CC(remember):Shelves.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$pages`) or `$composer`.changed(`$fit`) or `$composer`.changed(`$onOpen`) or `$composer`.changedInstance(
         `$songs`
      );
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10009 = `it$iv`;
      } else {
         val var25: Function1 = ShelvesKt::TileShelf_aoAMqTM$lambda$1$0$0;
         var10000 = null;
         var10001 = `$state`;
         var10003 = false;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var25);
         var10009 = var25;
      }

      val var26: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyRow(
         (Modifier)var10000,
         var10001,
         var27,
         var10003,
         var10004,
         (Vertical)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var26,
         `$composer`,
         24576,
         489
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `TileShelf_aoAMqTM$lambda$2`(
   `$title`: java.lang.String,
   `$items`: java.util.List,
   `$songs`: java.util.List,
   `$onOpen`: Function2,
   `$modifier`: Modifier,
   `$pageWidth`: Float,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   TileShelf-aoAMqTM(`$title`, `$items`, `$songs`, `$onOpen`, `$modifier`, `$pageWidth`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `TileCard_rAjV9yQ$lambda$3`(`$item`: YTItem, `$width`: Float, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   TileCard-rAjV9yQ(`$item`, `$width`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ListRow$lambda$0$0`(`$song`: SongItem, `$player`: PlayerController, `$nav`: Nav, at: Offset): Unit {
   Overlay.INSTANCE.showMenu-9KIMszo(at.unbox-impl(), ComponentsKt.songMenu$default(`$song`, `$player`, `$nav`, null, 8, null), `$song`.getTitle());
   return Unit.INSTANCE;
}

fun `ListRow$lambda$1$5$0`(`$song`: SongItem, `$player`: PlayerController, `$nav`: Nav, `$origin$delegate`: MutableState): Unit {
   Overlay.INSTANCE
      .showMenu-9KIMszo(
         Offset.plus-MK-Hz9U(
            ListRow$lambda$1$3(`$origin$delegate`),
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(-214.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(34.0F) and 4294967295L)
         ),
         ComponentsKt.songMenu$default(`$song`, `$player`, `$nav`, null, 8, null),
         `$song`.getTitle()
      );
   return Unit.INSTANCE;
}

fun `ListRow$lambda$1$6$0`(`$origin$delegate`: MutableState, it: LayoutCoordinates): Unit {
   ListRow$lambda$1$4(`$origin$delegate`, LayoutCoordinatesKt.positionInRoot(it));
   return Unit.INSTANCE;
}

fun `ListRow$lambda$2`(`$song`: SongItem, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ListRow(`$song`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlayDisc_6a0pyJM$lambda$0$0`(`$alpha`: Float, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(`$alpha`);
   val sc: Float = 0.85F + 0.15F * `$alpha`;
   `$this$graphicsLayer`.setScaleX(0.85F + 0.15F * `$alpha`);
   `$this$graphicsLayer`.setScaleY(sc);
   return Unit.INSTANCE;
}

fun `PlayDisc_6a0pyJM$lambda$2`(
   `$alpha`: Float, `$modifier`: Modifier, `$size`: Float, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   PlayDisc-6a0pyJM(`$alpha`, `$modifier`, `$size`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `cardTouch$lambda$0$0$0`(`$s`: SongItem, `$player`: PlayerController, `$nav`: Nav, at: Offset): Unit {
   Overlay.INSTANCE.showMenu-9KIMszo(at.unbox-impl(), ComponentsKt.songMenu$default(`$s`, `$player`, `$nav`, null, 8, null), `$s`.getTitle());
   return Unit.INSTANCE;
}

fun `BigCard_6a0pyJM$lambda$5`(
   `$item`: YTItem, `$onClick`: Function0, `$width`: Float, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   BigCard-6a0pyJM(`$item`, `$onClick`, `$width`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `WideCard_6a0pyJM$lambda$2`(
   `$item`: YTItem, `$onClick`: Function0, `$width`: Float, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   WideCard-6a0pyJM(`$item`, `$onClick`, `$width`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$ListRow`(song: SongItem, onClick: Function0, `$composer`: Composer, `$changed`: Int) {
   ListRow(song, onClick, `$composer`, `$changed`);
}

@JvmSynthetic
fun `access$TileCard-rAjV9yQ`(item: YTItem, width: Float, onClick: Function0, `$composer`: Composer, `$changed`: Int) {
   TileCard-rAjV9yQ(item, width, onClick, `$composer`, `$changed`);
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[ShelfLayout.values().length];

      try {
         var0[ShelfLayout.LIST.ordinal()] = 1;
      } catch (var6: NoSuchFieldError) {
      }

      try {
         var0[ShelfLayout.TILE.ordinal()] = 2;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[ShelfLayout.BIG.ordinal()] = 3;
      } catch (var4: NoSuchFieldError) {
      }

      try {
         var0[ShelfLayout.WIDE.ordinal()] = 4;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[ShelfLayout.SMALL.ordinal()] = 5;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
