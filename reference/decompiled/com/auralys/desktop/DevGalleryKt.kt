
package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.layout.Arrangement.Vertical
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
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import com.metrolist.innertube.models.Album
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1386725071, startOffset = 1920, endOffset = 7599)
public fun DevGallery(player: PlayerController) {
   `$composer` = `$composer`.startRestartGroup(-1386725071);
   ComposerKt.sourceInformation(`$composer`, "C(DevGallery)N(player)45@2014L36,47@2107L5490,47@2088L5509:DevGallery.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1386725071, `$dirty`, -1, "com.auralys.desktop.DevGallery (DevGallery.kt:43)");
      }

      val skin: Skin = Appearances.INSTANCE.current();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1202928427, "CC(remember):DevGallery.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val `value$iv`: Any = new Nav(Route.Home.INSTANCE, player);
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      } else {
         var10000 = `it$iv`;
      }

      val tint: Nav = var10000 as Nav;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SkinKt.AuralysTheme(
         skin,
         ComposableLambdaKt.rememberComposableLambda(-1295730747, true, DevGalleryKt::DevGallery$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var16: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var16 != null) {
      var16.updateScope(DevGalleryKt::DevGallery$lambda$2);
   }
}

private fun demoSong(id: String, title: String, artist: String, album: String, seconds: Int): SongItem {
   return new SongItem(
      id,
      title,
      CollectionsKt.listOf(new Artist(artist, null)),
      new Album(album, "A$id"),
      seconds,
      null,
      null,
      null,
      "",
      false,
      null,
      null,
      null,
      null,
      null,
      false,
      null,
      130784,
      null
   );
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 2058133424, startOffset = 7860, endOffset = 8072)
private fun Block(title: String, content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(2058133424);
   ComposerKt.sourceInformation(`$composer`, "C(Block)N(title,content)130@7924L146:DevGallery.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2058133424, `$dirty`, -1, "com.auralys.desktop.Block (DevGallery.kt:129)");
      }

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
      val `$this$Block_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -218585362, "C131@7987L7,131@7941L105,132@8055L9:DevGallery.kt#31dvcs");
      val var33: TextStyle = T.INSTANCE.getChip();
      val `this_$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var38: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         title,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)10), 7, null),
         (var38 as Skin).getMuted-0d7_KjU(),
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
         var33,
         `$composer`,
         48 or 14 and `$dirty`,
         0,
         131064
      );
      content.invoke(`$composer`, 14 and `$dirty` shr 3);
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

   val var43: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var43 != null) {
      var43.updateScope(DevGalleryKt::Block$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 23339780, startOffset = 8094, endOffset = 8795)
private fun Swatches(skin: Skin) {
   `$composer` = `$composer`.startRestartGroup(23339780);
   ComposerKt.sourceInformation(`$composer`, "C(Swatches)N(skin)139@8346L447:DevGallery.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(skin)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(23339780, `$dirty`, -1, "com.auralys.desktop.Swatches (DevGallery.kt:137)");
      }

      val items: java.util.List = CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("bg", Color.box-impl(skin.getBg-0d7_KjU())),
            TuplesKt.to("side", Color.box-impl(skin.getSide-0d7_KjU())),
            TuplesKt.to("sheet", Color.box-impl(skin.getSheet-0d7_KjU())),
            TuplesKt.to("alt", Color.box-impl(skin.getSheetAlt-0d7_KjU())),
            TuplesKt.to("3", Color.box-impl(skin.getSheet3-0d7_KjU())),
            TuplesKt.to("ink", Color.box-impl(skin.getText-0d7_KjU())),
            TuplesKt.to("text-2", Color.box-impl(skin.getMuted-0d7_KjU())),
            TuplesKt.to("text-3", Color.box-impl(skin.getFaint-0d7_KjU())),
            TuplesKt.to("danger", Color.box-impl(skin.getDanger-0d7_KjU()))
         }
      );
      val var78: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var77: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var78, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var77);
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
      val `$this$Swatches_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -542628924, "C:DevGallery.kt#31dvcs");
      `$composer`.startReplaceGroup(2060706009);
      ComposerKt.sourceInformation(`$composer`, "*141@8453L324");

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val name: java.lang.String = (`element$iv` as Pair).component1() as java.lang.String;
         val c: Long = ((`element$iv` as Pair).component2() as Color).unbox-impl();
         val `horizontalAlignment$iv`: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), `horizontalAlignment$iv`, `$composerx`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$ivx`);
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
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$Swatches_u24lambda_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -30630129, "C142@8530L126,143@8673L90:DevGallery.kt#31dvcs");
         BoxKt.Box(
            BorderKt.border-xT4_qwU(
               BackgroundKt.background-bw27NRU$default(
                  ClipKt.clip(
                     SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)44)),
                     RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)10)) as Shape
                  ),
                  c,
                  null,
                  2,
                  null
               ),
               Dp.constructor-impl((float)1),
               skin.getHairline-0d7_KjU(),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)10)) as Shape
            ),
            `$composerx`,
            0
         );
         TextKt.Text-Nvy7gAk(
            name,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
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
            `$composerx`,
            48,
            0,
            131064
         );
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

   val var90: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var90 != null) {
      var90.updateScope(DevGalleryKt::Swatches$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1592397141, startOffset = 8817, endOffset = 9862)
private fun Tints() {
   `$composer` = `$composer`.startRestartGroup(1592397141);
   ComposerKt.sourceInformation(`$composer`, "C(Tints)151@8856L7,154@9187L673:DevGallery.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1592397141, `$changed`, -1, "com.auralys.desktop.Tints (DevGallery.kt:150)");
      }

      val covers: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(covers);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var74: java.util.List = CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("merah", Tints$block(200, 60, 50)),
            TuplesKt.to("teal", Tints$block(40, 160, 170)),
            TuplesKt.to("pastel", Tints$block(250, 200, 210)),
            TuplesKt.to("neon", Tints$block(60, 255, 80)),
            TuplesKt.to("abu", Tints$block(128, 128, 128)),
            TuplesKt.to("gelap", Tints$block(10, 20, 60))
         }
      );
      val var77: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var75: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var77, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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
      val `$this$Tints_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -540038054, "C:DevGallery.kt#31dvcs");
      `$composer`.startReplaceGroup(-571609694);
      ComposerKt.sourceInformation(`$composer`, "*157@9346L498");

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val name: java.lang.String = (`element$iv` as Pair).component1() as java.lang.String;
         val px: IntArray = (`element$iv` as Pair).component2() as IntArray;
         val result: Color = CoverTints.INSTANCE.dominant-ijrfgN4(px);
         val `horizontalAlignment$iv`: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), `horizontalAlignment$iv`, `$composerx`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$ivx`);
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
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$Tints_u24lambda_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -228407010, "C158@9423L82,159@9522L208,160@9747L83:DevGallery.kt#31dvcs");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)44)),
                  RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)10)) as Shape
               ),
               ColorKt.Color(px[0]),
               null,
               2,
               null
            ),
            `$composerx`,
            0
         );
         BoxKt.Box(
            BorderKt.border-xT4_qwU(
               BackgroundKt.background-bw27NRU$default(
                  ClipKt.clip(
                     SizeKt.size-3ABfNKs(
                        PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
                        Dp.constructor-impl((float)26)
                     ),
                     RoundedCornerShapeKt.getCircleShape() as Shape
                  ),
                  if (result != null) result.unbox-impl() else skin.getSheetAlt-0d7_KjU(),
                  null,
                  2,
                  null
               ),
               Dp.constructor-impl((float)1),
               skin.getHairline-0d7_KjU(),
               RoundedCornerShapeKt.getCircleShape() as Shape
            ),
            `$composerx`,
            0
         );
         TextKt.Text-Nvy7gAk(
            if (result == null) "netral" else name,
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
            `$composerx`,
            0,
            0,
            131066
         );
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

   val var94: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var94 != null) {
      var94.updateScope(DevGalleryKt::Tints$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -695496707, startOffset = 9884, endOffset = 10955)
private fun TypeScale() {
   `$composer` = `$composer`.startRestartGroup(-695496707);
   ComposerKt.sourceInformation(`$composer`, "C(TypeScale)168@9927L7,169@9939L1014:DevGallery.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-695496707, `$changed`, -1, "com.auralys.desktop.TypeScale (DevGallery.kt:167)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var37: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var36: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var37, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$TypeScale_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -1050364145,
         "C170@10006L45,171@10060L56,172@10125L43,173@10177L65,174@10251L84,175@10344L83,176@10436L96,177@10541L82,178@10632L65,179@10706L29,180@10744L112,181@10865L82:DevGallery.kt#31dvcs"
      );
      TextKt.Text-Nvy7gAk(
         "Auralys 0123456789",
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
         T.INSTANCE.getDisplay(),
         `$composer`,
         6,
         0,
         131070
      );
      TextKt.Text-Nvy7gAk(
         "Beranda, Pustaka, Pengaturan",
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
         T.INSTANCE.getHeadline(),
         `$composer`,
         6,
         0,
         131070
      );
      TextKt.Text-Nvy7gAk(
         "Terakhir diputar", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "Negoro Angin  (judul baris, 15 SemiBold)",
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
         T.INSTANCE.getTitle(),
         `$composer`,
         6,
         0,
         131070
      );
      TextKt.Text-Nvy7gAk(
         "Teks paragraf 14 Regular: Auralys memutar musik tanpa iklan.",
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
         T.INSTANCE.getBody(),
         `$composer`,
         6,
         0,
         131070
      );
      TextKt.Text-Nvy7gAk(
         "Denny Caknan  ·  13 Medium, teks kedua",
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
         "18 lagu · 1 j 9 mnt · 0:11 1:11 8:88  (12 Medium)",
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
         T.INSTANCE.getCaption(),
         `$composer`,
         6,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "Koleksi  (12 SemiBold, kalimat biasa)",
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
         T.INSTANCE.getLabel(),
         `$composer`,
         6,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "Tombol 14 SemiBold  ·  Chip 13 SemiBold",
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
         T.INSTANCE.getButton(),
         `$composer`,
         6,
         0,
         131070
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)2)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         "Rata dengan angka: 1111  8888  0000",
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
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getBody(),
            0L,
            TextUnitKt.getSp(14),
            null,
            null,
            null,
            null,
            "tnum",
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
            0L,
            null,
            null,
            null,
            0,
            0,
            null,
            16777149,
            null
         ),
         `$composer`,
         6,
         0,
         131070
      );
      TextKt.Text-Nvy7gAk(
         "Tanpa tnum:        1111  8888  0000",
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
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getBody(),
            0L,
            TextUnitKt.getSp(14),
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
            0L,
            null,
            null,
            null,
            0,
            0,
            null,
            16777213,
            null
         ),
         `$composer`,
         6,
         0,
         131070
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

   val var46: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var46 != null) {
      var46.updateScope(DevGalleryKt::TypeScale$lambda$1);
   }
}

fun `DevGallery$lambda$1$0$0$0$1$0$1`(`$seg$delegate`: MutableState<Integer>): Int {
   return ((`$seg$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `DevGallery$lambda$1$0$0$0$1$0$2`(`$seg$delegate`: MutableState<Integer>, var1: Int) {
   `$seg$delegate`.setValue(var1);
}

fun `DevGallery$lambda$1$0$0$0$1$0$4`(`$tab$delegate`: MutableState<Integer>): Int {
   return ((`$tab$delegate` as State).getValue() as java.lang.Number).intValue();
}

fun `DevGallery$lambda$1$0$0$0$1$0$5`(`$tab$delegate`: MutableState<Integer>, var1: Int) {
   `$tab$delegate`.setValue(var1);
}

fun `Tints$block`(r: Int, g: Int, b: Int): IntArray {
   var var3: Int = 0;

   val var4: IntArray;
   for (var4 = new int[4096]; var3 < 4096; var3++) {
      var4[var3] = -16777216 or r shl 16 or g shl 8 or b;
   }

   return var4;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -779133402, startOffset = 2675, endOffset = 2693)
fun `DevGallery$lambda$1$0$0$0$0$0`(`$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C53@2677L14:DevGallery.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -779133402,
            `$changed`,
            -1,
            "com.auralys.desktop.DevGallery.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DevGallery.kt:53)"
         );
      }

      Swatches(`$skin`, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$6$0`(`$seg$delegate`: MutableState, it: Int): Unit {
   DevGallery$lambda$1$0$0$0$1$0$2(`$seg$delegate`, it);
   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$7$0`(`$tab$delegate`: MutableState, it: Int): Unit {
   DevGallery$lambda$1$0$0$0$1$0$5(`$tab$delegate`, it);
   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$8$0$0`(it: Boolean): Unit {
   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$8$1$0`(it: Boolean): Unit {
   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$9$0`(it: Float): Unit {
   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$10$0`(it: Float): Unit {
   return Unit.INSTANCE;
}

fun `DevGallery$lambda$1$0$0$0$1$0$11$0`(it: Float): Unit {
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1781076780, startOffset = 4636, endOffset = 5978)
fun `DevGallery$lambda$1$0$0$0$1$0`(`$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C80@4677L30,81@4747L30,82@4864L12,82@4806L71,83@4962L12,83@4906L100,84@5035L367,89@5451L2,89@5431L83,90@5543L61,91@5653L2,91@5633L64,92@5726L53,93@5828L2,93@5808L62,94@5899L53:DevGallery.kt#31dvcs"
   );
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1781076780,
            `$changed`,
            -1,
            "com.auralys.desktop.DevGallery.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DevGallery.kt:80)"
         );
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077166866, "CC(remember):DevGallery.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var91: Any = SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
         `$composer`.updateRememberedValue(var91);
         var10000 = var91;
      } else {
         var10000 = `$i$f$cache`;
      }

      val `tab$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077169106, "CC(remember):DevGallery.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var99: Any = SnapshotStateKt.mutableStateOf$default(1, null, 2, null);
         `$composer`.updateRememberedValue(var99);
         var10000 = var99;
      } else {
         var10000 = `it$ivx`;
      }

      val `$this$dp$iv`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = CollectionsKt.listOf(new java.lang.String[]{"Terang", "Gelap", "Ikuti sistem"});
      var var10001: Int = DevGallery$lambda$1$0$0$0$1$0$1(`tab$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077172832, "CC(remember):DevGallery.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      var var10002: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var46: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$6$0;
         `$composer`.updateRememberedValue(var46);
         var10002 = var46;
      } else {
         var10002 = `it$ivx`;
      }

      val var49: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Segmented((java.util.List<java.lang.String>)var10000, var10001, var49, null, `$composer`, 390, 8);
      var10000 = CollectionsKt.listOf(new java.lang.String[]{"Playlist", "Lagu", "Album", "Artis"});
      var10001 = DevGallery$lambda$1$0$0$0$1$0$4(`$this$dp$iv`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077175968, "CC(remember):DevGallery.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var123: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$7$0;
         `$composer`.updateRememberedValue(var123);
         var10002 = var123;
      } else {
         var10002 = `it$ivx`;
      }

      val var51: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Tabs(
         (java.util.List<java.lang.String>)var10000,
         var10001,
         var51,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)12), 0.0F, 0.0F, 13, null),
         `$composer`,
         3462,
         0
      );
      val var54: Modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)14), 0.0F, 0.0F, 13, null);
      val var65: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16)) as Horizontal;
      val var74: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var102: MeasurePolicy = RowKt.rowMeasurePolicy(var65, var74, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3);
      val `$changed$iv$iv`: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var54);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var102, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 438 shr 6;
      val `$this$DevGallery_u24lambda_u241_u240_u240_u240_u241_u240_u248`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -927902452, "C85@5225L2,85@5205L22,86@5281L2,86@5260L23,87@5316L56:DevGallery.kt#31dvcs");
      var var128: Boolean = true;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 247162802, "CC(remember):DevGallery.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      val var134: Any;
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var40: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$8$0$0;
         var128 = true;
         `$composer`.updateRememberedValue(var40);
         var134 = var40;
      } else {
         var134 = `it$ivxx`;
      }

      var var41: Function1 = var134 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSwitch(var128, var41, `$composer`, 54);
      var var129: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 247164594, "CC(remember):DevGallery.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      val var135: Any;
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var112: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$8$1$0;
         var129 = false;
         `$composer`.updateRememberedValue(var112);
         var135 = var112;
      } else {
         var135 = `it$ivxx`;
      }

      var41 = var135 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSwitch(var129, var41, `$composer`, 54);
      TextKt.Text-Nvy7gAk(
         "hidup, mati",
         null,
         `$skin`.getMuted-0d7_KjU(),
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
      var var130: Float = 0.4F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077191606, "CC(remember):DevGallery.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      val var136: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var120: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$9$0;
         var130 = 0.4F;
         `$composer`.updateRememberedValue(var120);
         var136 = var120;
      } else {
         var136 = `it$ivx`;
      }

      val var55: Function1 = var136 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var130,
         var55,
         PaddingKt.padding-qDBjuR0$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)8), 0.0F, 0.0F, 13, null
         ),
         null,
         false,
         true,
         false,
         `$composer`,
         197046,
         88
      );
      TextKt.Text-Nvy7gAk(
         "sedang diputar",
         null,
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
         T.INSTANCE.getCaption(),
         `$composer`,
         6,
         0,
         131066
      );
      var var131: Float = 0.4F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077198070, "CC(remember):DevGallery.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      val var138: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var121: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$10$0;
         var131 = 0.4F;
         `$composer`.updateRememberedValue(var121);
         var138 = var121;
      } else {
         var138 = `it$ivx`;
      }

      val var58: Function1 = var138 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var131, var58, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), null, false, false, false, `$composer`, 197046, 88
      );
      TextKt.Text-Nvy7gAk(
         "dijeda",
         null,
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
         T.INSTANCE.getCaption(),
         `$composer`,
         6,
         0,
         131066
      );
      var var132: Float = 0.7F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2077203670, "CC(remember):DevGallery.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      val var139: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var122: Function1 = DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0$11$0;
         var132 = 0.7F;
         `$composer`.updateRememberedValue(var122);
         var139 = var122;
      } else {
         var139 = `it$ivx`;
      }

      val var60: Function1 = var139 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var132, var60, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), null, false, false, false, `$composer`, 1573302, 56
      );
      TextKt.Text-Nvy7gAk(
         "volume",
         null,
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
         T.INSTANCE.getCaption(),
         `$composer`,
         6,
         0,
         131066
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
@FunctionKeyMeta(key = 820857989, startOffset = 2282, endOffset = 7591)
fun `DevGallery$lambda$1$0`(`$skin`: Skin, `$tint`: Long, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C49@2343L15,49@2296L5285:DevGallery.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(820857989, `$changed`, -1, "com.auralys.desktop.DevGallery.<anonymous>.<anonymous> (DevGallery.kt:49)");
      }

      val `modifier$iv`: Modifier = CoverTintKt.coverWash-Beb8uqY(
         BackgroundKt.background-bw27NRU$default(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$skin`.getBg-0d7_KjU(), null, 2, null
         ),
         Color.box-impl(`$tint`),
         0.0F,
         0.0F,
         `$composer`,
         48,
         6
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
      val `$this$DevGallery_u24lambda_u241_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -748204237, "C50@2378L5189:DevGallery.kt#31dvcs");
      val var89: Modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)32));
      val var91: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)48)) as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(var91, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      val `$changed$iv$ivx`: Int = 112 and 54 shl 3;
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 54 shr 6;
      val `$this$DevGallery_u24lambda_u241_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1402392233, "C51@2496L1093,64@3610L3939:DevGallery.kt#31dvcs");
      var `modifier$ivx`: Modifier = RowScope.weight$default(
         `$this$DevGallery_u24lambda_u241_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null
      );
      var var94: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)22)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var94, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      var `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var `$changedxxx`: Int = 6 or 112 and 48 shr 6;
      var `$this$DevGallery_u24lambda_u241_u240_u240_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1649460168, "C52@2601L34,53@2675L18,53@2660L33,54@2718L75,55@2818L49,56@2892L545,62@3462L105:DevGallery.kt#31dvcs"
      );
      TextKt.Text-Nvy7gAk(
         "Horizon", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getDisplay(), `$composer`, 6, 0, 131070
      );
      Block(
         "Warna",
         ComposableLambdaKt.rememberComposableLambda(-779133402, true, DevGalleryKt::DevGallery$lambda$1$0$0$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         54
      );
      Block(
         "Warna sampul (kotak: sampul buatan, bulatan: hasilnya)",
         ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$393802333$AuralysDesktop_app(),
         `$composer`,
         54
      );
      Block("Huruf: Plus Jakarta Sans", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$-64833186$AuralysDesktop_app(), `$composer`, 54);
      Block("Merek", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$-523468705$AuralysDesktop_app(), `$composer`, 54);
      Block("Halaman kosong", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$-982104224$AuralysDesktop_app(), `$composer`, 54);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$ivx` = RowScope.weight$default(`$this$DevGallery_u24lambda_u241_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      var94 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)22)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = ColumnKt.columnMeasurePolicy(var94, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      `$changed$iv$ivxx` = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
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
      `$changedxxx` = 6 or 112 and 48 shr 6;
      `$this$DevGallery_u24lambda_u241_u240_u240_u240_u241` = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -2102209277, "C65@3715L854,79@4636L1342,79@4594L1384,96@6003L287,100@6315L709,110@7049L478:DevGallery.kt#31dvcs"
      );
      Block("Tombol", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$604080733$AuralysDesktop_app(), `$composer`, 54);
      Block(
         "Pilihan, tab, sakelar, penggeser",
         ComposableLambdaKt.rememberComposableLambda(-1781076780, true, DevGalleryKt::DevGallery$lambda$1$0$0$0$1$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         54
      );
      Block("Kolom", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$-148179051$AuralysDesktop_app(), `$composer`, 54);
      Block("Daftar lagu", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$1484718678$AuralysDesktop_app(), `$composer`, 54);
      Block("Dialog", ComposableSingletons$DevGalleryKt.INSTANCE.getLambda$-1177350889$AuralysDesktop_app(), `$composer`, 54);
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

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1295730747, startOffset = 2107, endOffset = 7597)
fun `DevGallery$lambda$1`(`$nav`: Nav, `$player`: PlayerController, `$tint`: Long, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C48@2282L5309,48@2117L5474:DevGallery.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1295730747, `$changed`, -1, "com.auralys.desktop.DevGallery.<anonymous> (DevGallery.kt:48)");
      }

      CompositionLocalKt.CompositionLocalProvider(
         new ProvidedValue[]{
            NavKt.getLocalNav().provides(`$nav`),
            NavKt.getLocalPlayer().provides(`$player`),
            SurfacesKt.getLocalBackdrop().provides(null),
            CoverTintKt.getLocalCoverTint().provides(Color.box-impl(`$tint`)),
            ComponentsKt.getLocalWideRows().provides(true)
         },
         ComposableLambdaKt.rememberComposableLambda(820857989, true, DevGalleryKt::DevGallery$lambda$1$0, `$composer`, 54) as Function2,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `DevGallery$lambda$2`(`$player`: PlayerController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   DevGallery(`$player`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Block$lambda$1`(`$title`: java.lang.String, `$content`: Function2, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Block(`$title`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Swatches$lambda$1`(`$skin`: Skin, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Swatches(`$skin`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Tints$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Tints(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `TypeScale$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   TypeScale(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$Tints`(`$composer`: Composer, `$changed`: Int) {
   Tints(`$composer`, `$changed`);
}

@JvmSynthetic
fun `access$TypeScale`(`$composer`: Composer, `$changed`: Int) {
   TypeScale(`$composer`, `$changed`);
}

@JvmSynthetic
fun `access$demoSong`(id: java.lang.String, title: java.lang.String, artist: java.lang.String, album: java.lang.String, seconds: Int): SongItem {
   return demoSong(id, title, artist, album, seconds);
}
