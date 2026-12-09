package com.auralys.desktop.island

import androidx.compose.foundation.BackgroundKt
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
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nIslandShots.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandShots.kt\ncom/auralys/desktop/island/ComposableSingletons$IslandShotsKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,335:1\n87#2:336\n83#2,10:337\n87#2:403\n83#2,10:404\n94#2:559\n94#2:567\n81#3,6:347\n88#3,6:362\n81#3,6:380\n88#3,6:395\n81#3,6:414\n88#3,6:429\n81#3,6:448\n88#3,6:463\n96#3:473\n81#3,6:487\n88#3,6:502\n81#3,6:523\n88#3,6:538\n96#3:548\n96#3:554\n96#3:558\n96#3:562\n96#3:566\n402#4,9:353\n411#4:368\n402#4,9:386\n411#4:401\n402#4,9:420\n411#4:435\n402#4,9:454\n411#4:469\n412#4,2:471\n402#4,9:493\n411#4:508\n402#4,9:529\n411#4:544\n412#4,2:546\n412#4,2:552\n412#4,2:556\n412#4,2:560\n412#4,2:564\n118#5:369\n118#5:402\n118#5:436\n118#5:470\n118#5:475\n118#5:509\n118#5:510\n118#5:511\n118#5:512\n118#5:513\n118#5:545\n118#5:550\n118#5:551\n70#6:370\n67#6,9:371\n70#6:514\n68#6,8:515\n77#6:549\n77#6:563\n99#7:437\n95#7,10:438\n106#7:474\n99#7:476\n95#7,10:477\n106#7:555\n*S KotlinDebug\n*F\n+ 1 IslandShots.kt\ncom/auralys/desktop/island/ComposableSingletons$IslandShotsKt\n*L\n301#1:336\n301#1:337,10\n305#1:403\n305#1:404,10\n305#1:559\n301#1:567\n301#1:347,6\n301#1:362,6\n304#1:380,6\n304#1:395,6\n305#1:414,6\n305#1:429,6\n306#1:448,6\n306#1:463,6\n306#1:473\n309#1:487,6\n309#1:502,6\n315#1:523,6\n315#1:538,6\n315#1:548\n309#1:554\n305#1:558\n304#1:562\n301#1:566\n301#1:353,9\n301#1:368\n304#1:386,9\n304#1:401\n305#1:420,9\n305#1:435\n306#1:454,9\n306#1:469\n306#1:471,2\n309#1:493,9\n309#1:508\n315#1:529,9\n315#1:544\n315#1:546,2\n309#1:552,2\n305#1:556,2\n304#1:560,2\n301#1:564,2\n304#1:369\n305#1:402\n306#1:436\n307#1:470\n309#1:475\n310#1:509\n311#1:510\n312#1:511\n313#1:512\n315#1:513\n316#1:545\n319#1:550\n320#1:551\n304#1:370\n304#1:371,9\n315#1:514\n315#1:515,8\n315#1:549\n304#1:563\n306#1:437\n306#1:438,10\n306#1:474\n309#1:476\n309#1:477,10\n309#1:555\n*E\n"])
internal class `ComposableSingletons$IslandShotsKt` {
   @JvmStatic
   public ComposableSingletons$IslandShotsKt INSTANCE = new ComposableSingletons$IslandShotsKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1137638042 = ComposableLambdaKt.composableLambdaInstance(
      -1137638042, false, ComposableSingletons$IslandShotsKt::lambda__1137638042$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$-1137638042$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1137638042;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -1137638042, startOffset = 14933, endOffset = 16864)
   @JvmStatic
   fun `lambda__1137638042$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C300@14947L1907:IslandShots.kt#n2ylkx");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1137638042, `$changed`, -1, "com.auralys.desktop.island.ComposableSingletons$IslandShotsKt.lambda$-1137638042.<anonymous> (IslandShots.kt:300)"
            );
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

         val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$composerx`: Composer = `$composer`;
         val `$this$lambda__1137638042_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1419199417, "C:IslandShots.kt#n2ylkx");
         `$composer`.startReplaceGroup(-1708348612);
         ComposerKt.sourceInformation(`$composer`, "*303@15114L1708");

         for (boolean light : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
            val p: IslandPalette = if (var149) IslandPalettes.INSTANCE.getLIGHT() else IslandPalettes.INSTANCE.getDARK();
            val var151: Modifier = PaddingKt.padding-3ABfNKs(
               BackgroundKt.background-bw27NRU$default(
                  SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)210)),
                  if (var149) p.getBodyTop-0d7_KjU() else p.getBodyBottom-0d7_KjU(),
                  null,
                  2,
                  null
               ),
               Dp.constructor-impl((float)16)
            );
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
            );
            val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
            val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
            val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var151);
            val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
            val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composerx`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composerx`.startReusableNode();
            if (`$composerx`.getInserting()) {
               `$composerx`.createNode(`factory$iv$iv$ivx`);
            } else {
               `$composerx`.useNode();
            }

            val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composerx`);
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
            val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            val `$changedxx`: Int = 6 or 112 and 0 shr 6;
            val `$this$lambda__1137638042_u24lambda_u240_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 1270775981, "C304@15250L1550:IslandShots.kt#n2ylkx");
            val var154: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14)) as Vertical;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
            );
            val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
            val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
               var154, Alignment.Companion.getStart(), `$composerx`, 14 and 48 shr 3 or 112 and 48 shr 3
            );
            val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
            val `localMap$iv$ivxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
            val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$ivx`);
            val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
            val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composerx`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composerx`.startReusableNode();
            if (`$composerx`.getInserting()) {
               `$composerx`.createNode(`factory$iv$iv$ivxx`);
            } else {
               `$composerx`.useNode();
            }

            val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = Updater.constructor-impl(`$composerx`);
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
            val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            val `$changedxxx`: Int = 6 or 112 and 48 shr 6;
            val `$this$lambda__1137638042_u24lambda_u240_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, -923708203, "C305@15338L236,308@15603L1171:IslandShots.kt#n2ylkx");
            var var156: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14)) as Horizontal;
            var var159: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            var `modifier$ivxx`: Modifier = Modifier.Companion as Modifier;
            var `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var156, var159, `$composerx`, 14 and 432 shr 3 or 112 and 432 shr 3);
            var `$changed$iv$ivxxx`: Int = 112 and 432 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            var `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
            var `localMap$iv$ivxxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
            var `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$ivxx`);
            var `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
            var `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composerx`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composerx`.startReusableNode();
            if (`$composerx`.getInserting()) {
               `$composerx`.createNode(`factory$iv$iv$ivxxx`);
            } else {
               `$composerx`.useNode();
            }

            var `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = Updater.constructor-impl(`$composerx`);
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
            var `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            var `$changedxxxx`: Int = 6 or 112 and 432 shr 6;
            var `$composerxx`: Composer = `$composerx`;
            var `$this$lambda__1137638042_u24lambda_u240_u240_u240_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, -864107790, "C:IslandShots.kt#n2ylkx");
            `$composerx`.startReplaceGroup(2050335537);
            ComposerKt.sourceInformation(`$composerx`, "*306@15510L34");

            for (IslandIcon icon : IslandIcon.getEntries()) {
               IslandIconsKt.IslandIconView-raHPLZ4(size, p.getInk-0d7_KjU(), Dp.constructor-impl((float)32), null, false, false, `$composerxx`, 384, 56);
            }

            `$composerxx`.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            `$composerx`.endNode();
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            var156 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14)) as Horizontal;
            var159 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            `modifier$ivxx` = Modifier.Companion as Modifier;
            `measurePolicy$ivxxx` = RowKt.rowMeasurePolicy(var156, var159, `$composerx`, 14 and 432 shr 3 or 112 and 432 shr 3);
            `$changed$iv$ivxxx` = 112 and 432 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            `compositeKeyHash$iv$ivxxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
            `localMap$iv$ivxxx` = `$composerx`.getCurrentCompositionLocalMap();
            `materialized$iv$ivxxx` = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$ivxx`);
            `factory$iv$iv$ivxxx` = ComposeUiNode.Companion.getConstructor();
            `$changed$iv$iv$ivxxx` = 6 or 896 and `$changed$iv$ivxxx` shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composerx`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composerx`.startReusableNode();
            if (`$composerx`.getInserting()) {
               `$composerx`.createNode(`factory$iv$iv$ivxxx`);
            } else {
               `$composerx`.useNode();
            }

            `$this$Layout_u24lambda_u240$iv$ivxxx` = Updater.constructor-impl(`$composerx`);
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
            `$changed$ivxxx` = 14 and `$changed$iv$iv$ivxxx` shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            `$changedxxxx` = 6 or 112 and 432 shr 6;
            `$composerxx` = `$composerx`;
            `$this$lambda__1137638042_u24lambda_u240_u240_u240_u240_u241` = RowScopeInstance.INSTANCE as RowScope;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 1408494818, "C309@15742L46,310@15821L111,311@15965L58,312@16056L45:IslandShots.kt#n2ylkx");
            IslandIconsKt.IslandIconView-raHPLZ4(
               IslandIcon.HEART, p.getDim-0d7_KjU(), Dp.constructor-impl((float)32), null, false, false, `$composerx`, 390, 56
            );
            IslandIconsKt.IslandIconView-raHPLZ4(
               IslandIcon.HEART,
               IslandPalettes.accent-HVXsYX8$default(IslandPalettes.INSTANCE, IslandAccent.MERAH_MUDA, p, null, 0, 8, null),
               Dp.constructor-impl((float)32),
               null,
               true,
               false,
               `$composerx`,
               24966,
               40
            );
            IslandIconsKt.IslandIconView-raHPLZ4(
               IslandIcon.NEXT, p.getInk-0d7_KjU(), Dp.constructor-impl((float)32), null, false, true, `$composerx`, 196998, 24
            );
            IslandIconsKt.IslandIconView-raHPLZ4(IslandIcon.NEXT, p.getInk-0d7_KjU(), Dp.constructor-impl((float)32), null, false, false, `$composerx`, 390, 56);
            `$composerx`.startReplaceGroup(461089232);
            ComposerKt.sourceInformation(`$composerx`, "*314@16209L268");

            for (boolean playing : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
               val var200: Modifier = BackgroundKt.background-bw27NRU$default(
                  ClipKt.clip(
                     SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)46)), RoundedCornerShapeKt.getCircleShape() as Shape
                  ),
                  p.getPlayDisc-0d7_KjU(),
                  null,
                  2,
                  null
               );
               val var203: Alignment = Alignment.Companion.getCenter();
               ComposerKt.sourceInformationMarkerStart(
                  `$composerxx`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
               );
               val `measurePolicy$ivxxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var203, false);
               val `$changed$iv$ivxxxx`: Int = 112 and 48 shl 3;
               ComposerKt.sourceInformationMarkerStart(
                  `$composerxx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
               );
               val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerxx`, 0));
               val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composerxx`.getCurrentCompositionLocalMap();
               val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerxx`, var200);
               val `factory$iv$iv$ivxxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
               val `$changed$iv$iv$ivxxxx`: Int = 6 or 896 and `$changed$iv$ivxxxx` shl 6;
               ComposerKt.sourceInformationMarkerStart(
                  `$composerxx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
               );
               if (`$composerxx`.getApplier() !is Applier) {
                  ComposablesKt.invalidApplier();
               }

               `$composerxx`.startReusableNode();
               if (`$composerxx`.getInserting()) {
                  `$composerxx`.createNode(`factory$iv$iv$ivxxxx`);
               } else {
                  `$composerxx`.useNode();
               }

               val `$this$Layout_u24lambda_u240$iv$ivxxxx`: Composer = Updater.constructor-impl(`$composerxx`);
               Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `measurePolicy$ivxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
               Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
               Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
               Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
               Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
               val `$changed$ivxxxx`: Int = 14 and `$changed$iv$iv$ivxxxx` shr 6;
               ComposerKt.sourceInformationMarkerStart(`$composerxx`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
               val `$changedxxxxx`: Int = 6 or 112 and 48 shr 6;
               val `$this$lambda__1137638042_u24lambda_u240_u240_u240_u240_u241_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
               ComposerKt.sourceInformationMarkerStart(`$composerxx`, -42238816, "C315@16355L84:IslandShots.kt#n2ylkx");
               IslandIconsKt.IslandIconView-raHPLZ4(
                  if (var194) IslandIcon.PAUSE else IslandIcon.PLAY,
                  p.getPlayInk-0d7_KjU(),
                  Dp.constructor-impl((float)30),
                  null,
                  false,
                  false,
                  `$composerxx`,
                  384,
                  56
               );
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
               `$composerxx`.endNode();
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
            }

            `$composerxx`.endReplaceGroup();
            `$composerxx`.startReplaceGroup(461102060);
            ComposerKt.sourceInformation(`$composerxx`, "*318@16578L51");
            var var187: java.util.Iterator = CollectionsKt.listOf(new java.lang.Float[]{0.0F, 0.3F, 0.9F}).iterator();

            while (var187.hasNext()) {
               IslandIconsKt.IslandIconView-raHPLZ4(
                  IslandIcons.INSTANCE.volume((var187.next() as java.lang.Number).floatValue()),
                  p.getInk-0d7_KjU(),
                  Dp.constructor-impl((float)32),
                  null,
                  false,
                  false,
                  `$composerxx`,
                  384,
                  56
               );
            }

            `$composerxx`.endReplaceGroup();
            `$composerxx`.startReplaceGroup(461105833);
            ComposerKt.sourceInformation(`$composerxx`, "*319@16695L49");
            var187 = CollectionsKt.listOf(new Integer[]{16, 20, 24}).iterator();

            while (var187.hasNext()) {
               IslandIconsKt.IslandIconView-raHPLZ4(
                  IslandIcon.LYRICS,
                  p.getDim-0d7_KjU(),
                  Dp.constructor-impl((float)(var187.next() as java.lang.Number).intValue()),
                  null,
                  false,
                  false,
                  `$composerxx`,
                  6,
                  56
               );
            }

            `$composerxx`.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            `$composerx`.endNode();
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            `$composerx`.endNode();
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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

      return Unit.INSTANCE;
   }
}
