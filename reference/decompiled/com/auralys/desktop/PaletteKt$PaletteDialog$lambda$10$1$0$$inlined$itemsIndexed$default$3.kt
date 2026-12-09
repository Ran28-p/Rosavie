package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 Palette.kt\ncom/auralys/desktop/PaletteKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,523:1\n229#2:524\n231#2,3:531\n234#2,2:535\n236#2,2:538\n238#2,2:541\n230#2:544\n241#2:573\n242#2,3:606\n245#2,2:613\n247#2:619\n1047#3,6:525\n118#4:534\n118#4:537\n118#4:540\n118#4:543\n99#5,6:545\n106#5:618\n81#6,6:551\n88#6,6:566\n81#6,6:584\n88#6,6:599\n96#6:611\n96#6:617\n402#7,9:557\n411#7:572\n402#7,9:590\n411#7:605\n412#7,2:609\n412#7,2:615\n87#8:574\n84#8,9:575\n94#8:612\n*S KotlinDebug\n*F\n+ 1 Palette.kt\ncom/auralys/desktop/PaletteKt\n*L\n229#1:525,6\n233#1:534\n235#1:537\n237#1:540\n239#1:543\n230#1:545,6\n230#1:618\n230#1:551,6\n230#1:566,6\n241#1:584,6\n241#1:599,6\n241#1:611\n230#1:617\n230#1:557,9\n230#1:572\n241#1:590,9\n241#1:605\n241#1:609,2\n230#1:615,2\n241#1:574\n241#1:575,9\n241#1:612\n*E\n"])
internal class `PaletteKt$PaletteDialog$lambda$10$1$0$$inlined$itemsIndexed$default$3` : Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
   fun `PaletteKt$PaletteDialog$lambda$10$1$0$$inlined$itemsIndexed$default$3`(
      `$items`: java.util.List, var2: java.util.List, var3: Function0, var4: Skin, var5: MutableIntState
   ) {
      this.$items = `$items`;
      this.$results$inlined = var2;
      this.$dismiss$inlined = var3;
      this.$skin$inlined = var4;
      this.$selected$delegate$inlined = var5;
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

         val var10002: Any = this.$items.get(it);
         val `$changedx`: Int = 14 and `$dirty` or 112 and `$dirty`;
         val e: PaletteEntry = var10002 as PaletteEntry;
         `$composer`.startReplaceGroup(1010381085);
         ComposerKt.sourceInformation(`$composer`, "CN(i,e)*228@11370L31,228@11356L66,229@11443L1091:Palette.kt#31dvcs");
         ComposerKt.sourceInformationMarkerStart(`$composer`, -105954721, "CC(remember):Palette.kt#9igjgp");
         val `$i$f$getDp`: Boolean = ((`$changedx` and 112 xor 48) > 32 && `$composer`.changed(it) || (`$changedx` and 48) == 32) or `$composer`.changedInstance(
            this.$results$inlined
         ) or `$composer`.changed(this.$dismiss$inlined);
         var `horizontalArrangement$iv`: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (!`$i$f$getDp` && `horizontalArrangement$iv` != Composer.Companion.getEmpty()) {
            var10000 = `horizontalArrangement$iv`;
         } else {
            val `$changed$iv`: Any = new Function0<Unit>(it, this.$selected$delegate$inlined, this.$results$inlined, this.$dismiss$inlined) {
               {
                  this.$i = `$i`;
                  this.$selected$delegate = `$selected$delegate`;
                  this.$results = `$results`;
                  this.$dismiss = `$dismiss`;
               }

               public final void invoke() {
                  PaletteKt.access$PaletteDialog$lambda$5(this.$selected$delegate, this.$i);
                  PaletteKt.access$PaletteDialog$runSelected(this.$results, this.$dismiss, this.$selected$delegate);
               }
            };
            `$composer`.updateRememberedValue(`$changed$iv`);
            var10000 = `$changed$iv`;
         }

         val var19: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val touch: Touch = MotionKt.rememberTouch(var19, false, 0.0F, 0.99F, null, `$composer`, 3072, 22);
         val var90: Modifier = PaddingKt.padding-VpY3zN4$default(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)44))
                     .then(touch.getModifier()),
                  RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)10)) as Shape
               ),
               if (it == PaletteKt.access$PaletteDialog$lambda$4(this.$selected$delegate$inlined))
                  this.$skin$inlined.getSelect-0d7_KjU()
                  else
                  (if (touch.getHovered()) this.$skin$inlined.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)12),
            0.0F,
            2,
            null
         );
         val var81: Vertical = Alignment.Companion.getCenterVertically();
         `horizontalArrangement$iv` = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Horizontal;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
            (Horizontal)`horizontalArrangement$iv`, var81, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3
         );
         val `$changed$iv$iv`: Int = 112 and 432 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var90);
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 432 shr 6;
         val `$this$PaletteDialog_u24lambda_u2410_u241_u240_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2050891100, "C240@12093L336,244@12454L58:Palette.kt#31dvcs");
         val `modifier$iv`: Modifier = RowScope.weight$default(
            `$this$PaletteDialog_u24lambda_u2410_u241_u240_u240_u241`, Modifier.Companion as Modifier, 1.0F, false, 2, null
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
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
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
         val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
         val `$this$PaletteDialog_u24lambda_u2410_u241_u240_u240_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1239775713, "C241@12151L96:Palette.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            e.getTitle(),
            null,
            this.$skin$inlined.getText-0d7_KjU(),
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
            `$composer`,
            0,
            24960,
            110586
         );
         if (e.getSubtitle() != null) {
            `$composer`.startReplaceGroup(1239918901);
            ComposerKt.sourceInformation(`$composer`, "242@12300L103");
            TextKt.Text-Nvy7gAk(
               e.getSubtitle(),
               null,
               this.$skin$inlined.getMuted-0d7_KjU(),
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
               T.INSTANCE.getCaption(),
               `$composer`,
               0,
               24960,
               110586
            );
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(1240017884);
            `$composer`.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         TextKt.Text-Nvy7gAk(
            e.getGroup().getLabel(),
            null,
            this.$skin$inlined.getFaint-0d7_KjU(),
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
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }
   }
}
