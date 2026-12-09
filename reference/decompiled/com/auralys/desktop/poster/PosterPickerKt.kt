
package com.auralys.desktop.poster

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.FlingBehavior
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
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.CheckKt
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.AlphaKt
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.ComponentsKt
import com.auralys.desktop.MotionKt
import com.auralys.desktop.Nav
import com.auralys.desktop.NavKt
import com.auralys.desktop.OverlayKt
import com.auralys.desktop.Route
import com.auralys.desktop.Skin
import com.auralys.desktop.SkinKt
import com.auralys.desktop.T
import com.auralys.desktop.Touch
import com.auralys.desktop.WidgetsKt
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import java.util.HashSet
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

internal final var posterPickerSeed: List<String>?

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 275271314, startOffset = 3551, endOffset = 4864)
public fun PosterPickerDialog(songs: List<SongItem>, dismiss: () -> Unit, onPick: (List<SongItem>) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(275271314);
   ComposerKt.sourceInformation(
      `$composer`, "C(PosterPickerDialog)N(songs,dismiss,onPick)78@3669L46,79@3736L55,82@3870L817,97@4695L167,80@3796L1066:PosterPicker.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(dismiss)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onPick)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(275271314, `$dirty`, -1, "com.auralys.desktop.poster.PosterPickerDialog (PosterPicker.kt:77)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1752235776, "CC(remember):PosterPicker.kt#9igjgp");
      val `$this$cache$iv`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(songs);
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`$this$cache$iv` && `$i$f$cache` != Composer.Companion.getEmpty()) {
         var10000 = `$i$f$cache`;
      } else {
         val `value$iv`: java.lang.Iterable = songs;
         val `set$iv`: HashSet = new HashSet();
         val `list$iv`: ArrayList = new ArrayList();

         for (Object e$iv : $this$distinctBy$iv) {
            if (`set$iv`.add((`e$iv` as SongItem).getId())) {
               `list$iv`.add(`e$iv`);
            }
         }

         val `value$ivx`: Any = `list$iv`;
         `$composer`.updateRememberedValue(`list$iv`);
         var10000 = `value$ivx`;
      }

      val `selected$delegate`: java.util.List = var10000 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1752233623, "CC(remember):PosterPicker.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var10000 = posterPickerSeed;
         if (posterPickerSeed == null) {
            var10000 = CollectionsKt.emptyList();
         }

         val var29: Any = SnapshotStateKt.mutableStateOf$default(var10000, null, 2, null);
         `$composer`.updateRememberedValue(var29);
         var10000 = var29;
      } else {
         var10000 = `it$ivx`;
      }

      val `$this$cache$ivx`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      OverlayKt.DialogFrame(
         "Pilih lagu untuk poster",
         null,
         ComposableLambdaKt.rememberComposableLambda(-873385606, true, PosterPickerKt::PosterPickerDialog$lambda$4, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(-442468805, true, PosterPickerKt::PosterPickerDialog$lambda$5, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3462,
         2
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var33: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var33 != null) {
      var33.updateScope(PosterPickerKt::PosterPickerDialog$lambda$6);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 41778583, startOffset = 4886, endOffset = 5946)
private fun PickRow(song: SongItem, on: Boolean, disabled: Boolean, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(41778583);
   ComposerKt.sourceInformation(`$composer`, "C(PickRow)N(song,on,disabled,onClick)105@4994L7,106@5018L66,107@5089L855:PosterPicker.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(song)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(on)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(disabled)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(41778583, `$dirty`, -1, "com.auralys.desktop.poster.PickRow (PosterPicker.kt:104)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var72: Touch = MotionKt.rememberTouch(if (disabled) null else onClick, false, 0.0F, 0.99F, null, `$composer`, 3072, 22);
      val var75: Modifier = AlphaKt.alpha(
         PaddingKt.padding-VpY3zN4$default(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)54))
                     .then(var72.getModifier()),
                  RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
               ),
               if (on)
                  skin.getSelect-0d7_KjU()
                  else
                  (if (var72.getHovered() && !disabled) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)10),
            0.0F,
            2,
            null
         ),
         if (disabled) 0.45F else 1.0F
      );
      val var80: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var80, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var75);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$PickRow_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 23963814, "C118@5552L12,119@5573L29,120@5611L28,121@5648L29,122@5686L252:PosterPicker.kt#jtpkeh");
      CheckBox(on, null, `$composer`, 14 and `$dirty` shr 3, 2);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      ComponentsKt.Cover-y0ezcJw(song.getThumbnail(), Dp.constructor-impl((float)38), null, false, null, false, `$composer`, 48, 60);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      val var83: Modifier = RowScope.weight$default(`$this$PickRow_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var83);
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
      val `$this$PickRow_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1129660054, "C123@5728L81,124@5822L106:PosterPicker.kt#jtpkeh");
      TextKt.Text-Nvy7gAk(
         song.getTitle(),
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

   val var94: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var94 != null) {
      var94.updateScope(PosterPickerKt::PickRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1631508366, startOffset = 6069, endOffset = 6505)
internal fun CheckBox(on: Boolean, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(1631508366);
   ComposerKt.sourceInformation(`$composer`, "C(CheckBox)N(on,modifier)132@6153L7,134@6206L297:PosterPicker.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(on)) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1631508366, `$dirty`, -1, "com.auralys.desktop.poster.CheckBox (PosterPicker.kt:131)");
      }

      val shape: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(shape);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var43: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)7));
      val var46: Modifier = ClipKt.clip(SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((float)22)), var43 as Shape)
         .then(
            if (on)
               BackgroundKt.background-bw27NRU$default(Modifier.Companion as Modifier, skin.getInk-0d7_KjU(), null, 2, null)
               else
               BorderKt.border-xT4_qwU(Modifier.Companion as Modifier, Dp.constructor-impl((float)1.6), skin.getFaint-0d7_KjU(), var43 as Shape)
         );
      val var49: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var49, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var46);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$CheckBox_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1650263168, "C:PosterPicker.kt#jtpkeh");
      if (on) {
         `$composer`.startReplaceGroup(1650270855);
         ComposerKt.sourceInformation(`$composer`, "138@6414L83");
         IconKt.Icon-ww6aTOc(
            CheckKt.getCheck(Rounded.INSTANCE),
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)),
            skin.getOnInk-0d7_KjU(),
            `$composer`,
            432,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1650350618);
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

   val var53: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var53 != null) {
      var53.updateScope(PosterPickerKt::CheckBox$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2005879775, startOffset = 6613, endOffset = 6852)
internal fun PosterPickerHost(songs: List<SongItem>, dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(2005879775);
   ComposerKt.sourceInformation(`$composer`, "C(PosterPickerHost)N(songs,dismiss)145@6703L7,146@6750L100,146@6715L135:PosterPicker.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(dismiss)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2005879775, `$dirty`, -1, "com.auralys.desktop.poster.PosterPickerHost (PosterPicker.kt:144)");
      }

      val `this_$iv`: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$iv`: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `it$iv` as Nav;
      var var10000: java.util.List = songs;
      var var10001: Function0 = dismiss;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -789847645, "CC(remember):PosterPicker.kt#9igjgp");
      val var19: Boolean = (`$dirty` and 112) == 32 or `$composer`.changedInstance(nav);
      `it$iv` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var19 && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var16: Function1 = PosterPickerKt::PosterPickerHost$lambda$0$0;
         var10000 = songs;
         var10001 = dismiss;
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      }

      val var18: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      PosterPickerDialog(var10000, var10001, var18, `$composer`, 14 and `$dirty` or 112 and `$dirty`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var22: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var22 != null) {
      var22.updateScope(PosterPickerKt::PosterPickerHost$lambda$1);
   }
}

fun `PosterPickerDialog$lambda$2`(`$selected$delegate`: MutableState<java.util.List<java.lang.String>>): MutableList<java.lang.String> {
   return (`$selected$delegate` as State).getValue() as MutableList<java.lang.String>;
}

fun `PosterPickerDialog$lambda$3`(`$selected$delegate`: MutableState<java.util.List<java.lang.String>>, var1: MutableList<java.lang.String>) {
   `$selected$delegate`.setValue(var1);
}

fun `PosterPickerDialog$lambda$4$0$0$0$0`(`$list`: java.util.List, `$selected$delegate`: MutableState): Unit {
   PosterPickerDialog$lambda$3(`$selected$delegate`, PosterPick.firstIds$default(PosterPick.INSTANCE, `$list`, 0, 2, null));
   return Unit.INSTANCE;
}

fun `PosterPickerDialog$lambda$4$0$1$0$0`(it: SongItem): Any {
   return it.getId();
}

fun `PosterPickerDialog$lambda$4$0$1$0`(`$list`: java.util.List, `$selected$delegate`: MutableState, `$this$LazyColumn`: LazyListScope): Unit {
   val `key$iv`: Function1 = PosterPickerKt::PosterPickerDialog$lambda$4$0$1$0$0;
   val `contentType$iv`: Function1 = PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$1.INSTANCE;
   `$this$LazyColumn`.items(
      `$list`.size(),
      if (`key$iv` != null) new PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$2(`key$iv`, `$list`) else null,
      new PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$3(`contentType$iv`, `$list`),
      ComposableLambdaKt.composableLambdaInstance(
         802480018, true, new PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$4(`$list`, `$selected$delegate`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -873385606, startOffset = 3870, endOffset = 4687)
fun `PosterPickerDialog$lambda$4`(`$list`: java.util.List, `$selected$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C83@3884L793:PosterPicker.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-873385606, `$changed`, -1, "com.auralys.desktop.poster.PosterPickerDialog.<anonymous> (PosterPicker.kt:83)");
      }

      val var81: Modifier = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)470));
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var81);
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
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$PosterPickerDialog_u24lambda_u244_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1272290759, "C84@3933L332,88@4326L337,88@4282L381:PosterPicker.kt#jtpkeh");
      val var83: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)10), 7, null
      );
      val `invalid$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `invalid$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var83);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$PosterPickerDialog_u24lambda_u244_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1136093808, "C85@4056L83,86@4207L40,86@4160L87:PosterPicker.kt#jtpkeh");
      TextKt.Text-Nvy7gAk(
         PosterPick.counter$default(PosterPick.INSTANCE, PosterPickerDialog$lambda$2(`$selected$delegate`), 0, 2, null),
         RowScope.weight$default(`$this$PosterPickerDialog_u24lambda_u244_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
         T.INSTANCE.getTitle(),
         `$composer`,
         0,
         0,
         131068
      );
      var var94: java.lang.String = "Pilih 5 pertama";
      var var10001: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1699211492, "CC(remember):PosterPicker.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$list`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$ivx` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var69: Function0 = PosterPickerKt::PosterPickerDialog$lambda$4$0$0$0$0;
         var94 = "Pilih 5 pertama";
         var10001 = false;
         `$composer`.updateRememberedValue(var69);
         var10002 = var69;
      }

      val var92: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Chip(var94, var10001, var92, `$composer`, 48);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var96: Modifier = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)336), 1, null);
      var var97: Any = null;
      var10002 = null;
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -595218783, "CC(remember):PosterPicker.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$list`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivx`;
      } else {
         val var80: Function1 = PosterPickerKt::PosterPickerDialog$lambda$4$0$1$0;
         var97 = null;
         var10002 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var80);
         var10009 = var80;
      }

      val var85: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var96,
         (LazyListState)var97,
         (PaddingValues)var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var85,
         `$composer`,
         6,
         510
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

   return Unit.INSTANCE;
}

fun `PosterPickerDialog$lambda$5$0$0`(`$onPick`: Function1, `$list`: java.util.List, `$selected$delegate`: MutableState): Unit {
   `$onPick`.invoke(PosterPick.INSTANCE.chosen(`$list`, PosterPickerDialog$lambda$2(`$selected$delegate`)));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -442468805, startOffset = 4695, endOffset = 4862)
fun `PosterPickerDialog$lambda$5`(
   `$dismiss`: Function0, `$onPick`: Function1, `$list`: java.util.List, `$selected$delegate`: MutableState, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C98@4705L22,99@4751L45,99@4736L120:PosterPicker.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-442468805, `$changed`, -1, "com.auralys.desktop.poster.PosterPickerDialog.<anonymous> (PosterPicker.kt:98)");
      }

      WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Lanjut";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -10757464, "CC(remember):PosterPicker.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(`$onPick`) or `$composer`.changedInstance(`$list`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var15: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var15 = `it$iv`;
      } else {
         var15 = PosterPickerKt::PosterPickerDialog$lambda$5$0$0;
         var10000 = "Lanjut";
         `$composer`.updateRememberedValue(var15);
         var15 = var15;
      }

      val var6: Function0 = var15 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(
         var10000, var6, null, null, true, PosterPick.INSTANCE.canContinue(PosterPickerDialog$lambda$2(`$selected$delegate`)), false, `$composer`, 24582, 76
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PosterPickerDialog$lambda$6`(`$songs`: java.util.List, `$dismiss`: Function0, `$onPick`: Function1, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PosterPickerDialog(`$songs`, `$dismiss`, `$onPick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PickRow$lambda$1`(`$song`: SongItem, `$on`: Boolean, `$disabled`: Boolean, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PickRow(`$song`, `$on`, `$disabled`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `CheckBox$lambda$1`(`$on`: Boolean, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   CheckBox(`$on`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `PosterPickerHost$lambda$0$0`(`$dismiss`: Function0, `$nav`: Nav, chosen: java.util.List): Unit {
   `$dismiss`.invoke();
   val `$this$map$iv`: java.lang.Iterable = chosen;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(chosen, 10));

   for (Object item$iv$iv : $this$map$iv) {
      `destination$iv$iv`.add(PosterModelKt.toPosterSong(`item$iv$iv` as SongItem));
   }

   `$nav`.push(new Route.Poster(`destination$iv$iv` as MutableList<PosterSong>));
   return Unit.INSTANCE;
}

fun `PosterPickerHost$lambda$1`(`$songs`: java.util.List, `$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PosterPickerHost(`$songs`, `$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$PosterPickerDialog$lambda$2`(`$selected$delegate`: MutableState): java.util.List {
   return PosterPickerDialog$lambda$2(`$selected$delegate`);
}

@JvmSynthetic
fun `access$PickRow`(song: SongItem, on: Boolean, disabled: Boolean, onClick: Function0, `$composer`: Composer, `$changed`: Int) {
   PickRow(song, on, disabled, onClick, `$composer`, `$changed`);
}

@JvmSynthetic
fun `access$PosterPickerDialog$lambda$3`(`$selected$delegate`: MutableState, var1: java.util.List) {
   PosterPickerDialog$lambda$3(`$selected$delegate`, var1);
}
