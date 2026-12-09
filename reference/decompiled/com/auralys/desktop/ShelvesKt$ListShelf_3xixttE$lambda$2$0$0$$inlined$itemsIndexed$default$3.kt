package com.auralys.desktop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Shelves.kt\ncom/auralys/desktop/ShelvesKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,523:1\n337#2:524\n338#2:557\n339#2:566\n340#2:571\n87#3:525\n84#3,9:526\n94#3:570\n81#4,6:535\n88#4,6:550\n96#4:569\n402#5,9:541\n411#5:556\n412#5,2:567\n2199#6:558\n2200#6:565\n1047#7,6:559\n*S KotlinDebug\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelvesKt\n*L\n337#1:525\n337#1:526,9\n337#1:570\n337#1:535,6\n337#1:550,6\n337#1:569\n337#1:541,9\n337#1:556\n337#1:567,2\n338#1:558\n338#1:565\n338#1:559,6\n*E\n"])
internal class `ShelvesKt$ListShelf_3xixttE$lambda$2$0$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `ShelvesKt$ListShelf_3xixttE$lambda$2$0$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: ShelfFill.Fit, var3: Function2, var4: java.util.List
   ) {
      this.$items = `$items`;
      this.$fit$inlined = var2;
      this.$onOpen$inlined = var3;
      this.$songs$inlined = var4;
   }

   @Composable
   @FunctionKeyMeta(key = 2039820996, startOffset = 10658, endOffset = 10700)
   fun LazyItemScope.invoke(it: Int, `$composer`: Composer, `$changed`: Int) {
      ComposerKt.sourceInformation(`$composer`, "CN(it)214@10668L26:LazyDsl.kt#428nma");
      var `$dirty`: Int = `$changed`;
      if ((`$changed` and 6) == 0) {
         `$dirty` = `$changed` or (if (`$composer`.changed(`$this$items`)) 4 else 2);
      }

      if ((`$changed` and 48) == 0) {
         `$dirty` |= if (`$composer`.changed(it)) 32 else 16;
      }

      if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2039820996, `$dirty`, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
         }

         var var10001: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty` or 112 and `$dirty`;
         val page: java.util.List = var10001 as java.util.List;
         `$composer`.startReplaceGroup(-880748118);
         ComposerKt.sourceInformation(`$composer`, "CN(page)*336@16875L135:Shelves.kt#31dvcs");
         val `modifier$iv`: Modifier = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, this.$fit$inlined.getSize-D9Ej5fM());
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
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 0 shr 6;
         val `$composerx`: Composer = `$composer`;
         val `$this$ListShelf_3xixttE_u24lambda_u242_u240_u240_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1256879101, "C:Shelves.kt#31dvcs");
         `$composer`.startReplaceGroup(-1067834015);
         ComposerKt.sourceInformation(`$composer`, "*337@16967L23,337@16953L37");

         val `$this$forEach$iv`: java.lang.Iterable;
         for (Object element$iv : $this$forEach$iv) {
            val song: SongItem = `element$iv` as SongItem;
            var var10000: SongItem = `element$iv` as SongItem;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, -679551898, "CC(remember):Shelves.kt#9igjgp");
            val `invalid$iv`: Boolean = `$composerx`.changed(this.$onOpen$inlined) or `$composerx`.changedInstance(song) or `$composerx`.changedInstance(
               this.$songs$inlined
            );
            val `it$iv`: Any = `$composerx`.rememberedValue();
            if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
               var10001 = `it$iv`;
            } else {
               var10001 = new Function0<Unit>(this.$onOpen$inlined, song, this.$songs$inlined) {
                  {
                     this.$onOpen = `$onOpen`;
                     this.$song = `$song`;
                     this.$songs = `$songs`;
                  }

                  public final void invoke() {
                     this.$onOpen.invoke(this.$song, this.$songs);
                  }
               };
               var10000 = song;
               `$composerx`.updateRememberedValue(var10001);
               var10001 = var10001;
            }

            val var53: Function0 = var10001 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ShelvesKt.access$ListRow(var10000, var53, `$composerx`, 0);
         }

         `$composerx`.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
