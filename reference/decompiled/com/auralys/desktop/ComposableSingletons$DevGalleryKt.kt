package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.SearchKt
import androidx.compose.material.icons.rounded.ShuffleKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nDevGallery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevGallery.kt\ncom/auralys/desktop/ComposableSingletons$DevGalleryKt\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n57#2:186\n60#3:187\n23#4:188\n118#5:189\n118#5:228\n118#5:233\n118#5:295\n118#5:367\n118#5:368\n118#5:377\n118#5:391\n70#6:190\n67#6,9:191\n77#6:232\n70#6:392\n67#6,9:393\n77#6:427\n81#7,6:200\n88#7,6:215\n96#7:231\n81#7,6:245\n88#7,6:260\n96#7:293\n81#7,6:305\n88#7,6:320\n96#7:353\n81#7,6:402\n88#7,6:417\n96#7:426\n402#8,9:206\n411#8:221\n412#8,2:229\n402#8,9:251\n411#8:266\n412#8,2:291\n402#8,9:311\n411#8:326\n412#8,2:351\n402#8,9:408\n411#8,3:423\n1047#9,6:222\n1047#9,6:267\n1047#9,6:273\n1047#9,6:279\n1047#9,6:285\n1047#9,6:327\n1047#9,6:333\n1047#9,6:339\n1047#9,6:345\n1047#9,6:355\n1047#9,6:361\n1047#9,6:371\n1047#9,6:379\n1047#9,6:385\n99#10:234\n95#10,10:235\n106#10:294\n99#10:296\n97#10,8:297\n106#10:354\n2208#11,2:369\n2210#11:378\n*S KotlinDebug\n*F\n+ 1 DevGallery.kt\ncom/auralys/desktop/ComposableSingletons$DevGalleryKt\n*L\n59#1:186\n59#1:187\n59#1:188\n58#1:189\n60#1:228\n67#1:233\n73#1:295\n99#1:367\n108#1:368\n109#1:377\n112#1:391\n58#1:190\n58#1:191,9\n58#1:232\n112#1:392\n112#1:393,9\n112#1:427\n58#1:200,6\n58#1:215,6\n58#1:231\n67#1:245,6\n67#1:260,6\n67#1:293\n73#1:305,6\n73#1:320,6\n73#1:353\n112#1:402,6\n112#1:417,6\n112#1:426\n58#1:206,9\n58#1:221\n58#1:229,2\n67#1:251,9\n67#1:266\n67#1:291,2\n73#1:311,9\n73#1:326\n73#1:351,2\n112#1:408,9\n112#1:423,3\n59#1:222,6\n68#1:267,6\n69#1:273,6\n70#1:279,6\n71#1:285,6\n74#1:327,6\n75#1:333,6\n76#1:339,6\n77#1:345,6\n98#1:355,6\n99#1:361,6\n109#1:371,6\n114#1:379,6\n115#1:385,6\n67#1:234\n67#1:235,10\n67#1:294\n73#1:296\n73#1:297,8\n73#1:354\n109#1:369,2\n109#1:378\n*E\n"])
internal class `ComposableSingletons$DevGalleryKt` {
   @JvmStatic
   public ComposableSingletons$DevGalleryKt INSTANCE = new ComposableSingletons$DevGalleryKt();
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$393802333 = ComposableLambdaKt.composableLambdaInstance(
      393802333, false, ComposableSingletons$DevGalleryKt::lambda_393802333$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-64833186 = ComposableLambdaKt.composableLambdaInstance(
      -64833186, false, ComposableSingletons$DevGalleryKt::lambda__64833186$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-523468705 = ComposableLambdaKt.composableLambdaInstance(
      -523468705, false, ComposableSingletons$DevGalleryKt::lambda__523468705$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-982104224 = ComposableLambdaKt.composableLambdaInstance(
      -982104224, false, ComposableSingletons$DevGalleryKt::lambda__982104224$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$604080733 = ComposableLambdaKt.composableLambdaInstance(
      604080733, false, ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-148179051 = ComposableLambdaKt.composableLambdaInstance(
      -148179051, false, ComposableSingletons$DevGalleryKt::lambda__148179051$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$1484718678 = ComposableLambdaKt.composableLambdaInstance(
      1484718678, false, ComposableSingletons$DevGalleryKt::lambda_1484718678$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$1713494906 = ComposableLambdaKt.composableLambdaInstance(
      1713494906, false, ComposableSingletons$DevGalleryKt::lambda_1713494906$lambda$0
   ) as (Composer?, Int?) -> Unit;
   @JvmStatic
   private Function2<Composer, Integer, Unit> lambda$-1177350889 = ComposableLambdaKt.composableLambdaInstance(
      -1177350889, false, ComposableSingletons$DevGalleryKt::lambda__1177350889$lambda$0
   ) as (Composer?, Int?) -> Unit;

   fun `getLambda$393802333$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$393802333;
   }

   fun `getLambda$-64833186$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-64833186;
   }

   fun `getLambda$-523468705$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-523468705;
   }

   fun `getLambda$-982104224$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-982104224;
   }

   fun `getLambda$604080733$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$604080733;
   }

   fun `getLambda$-148179051$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-148179051;
   }

   fun `getLambda$1484718678$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$1484718678;
   }

   fun `getLambda$1713494906$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$1713494906;
   }

   fun `getLambda$-1177350889$AuralysDesktop_app`(): (Composer?, Int?) -> Unit {
      return lambda$-1177350889;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 393802333, startOffset = 2782, endOffset = 2793)
   @JvmStatic
   fun `lambda_393802333$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C54@2784L7:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               393802333, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$393802333.<anonymous> (DevGallery.kt:54)"
            );
         }

         DevGalleryKt.access$Tints(`$composer`, 0);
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
   @FunctionKeyMeta(key = -64833186, startOffset = 2852, endOffset = 2867)
   @JvmStatic
   fun `lambda__64833186$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C55@2854L11:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -64833186, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$-64833186.<anonymous> (DevGallery.kt:55)"
            );
         }

         DevGalleryKt.access$TypeScale(`$composer`, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun DrawScope.`lambda__523468705$lambda$0$0$0$0`(): Unit {
      BrandKt.drawStripedSun-PrpMGN8$default(
         `$this$Canvas`, java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - 260.0F, 18.0F, 190.0F, 0L, 0L, 0L, 0.9F, 56, null
      );
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -523468705, startOffset = 2907, endOffset = 3437)
   @JvmStatic
   fun `lambda__523468705$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C57@2937L474:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -523468705, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$-523468705.<anonymous> (DevGallery.kt:57)"
            );
         }

         val var42: Modifier = BackgroundKt.background$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)110)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24)) as Shape
            ),
            Companion.linearGradient-mHitzGk$default(
               Brush.Companion,
               CollectionsKt.listOf(
                  new Color[]{
                     Color.box-impl(Brand.INSTANCE.getNavy900-0d7_KjU()),
                     Color.box-impl(Brand.INSTANCE.getNavy700-0d7_KjU()),
                     Color.box-impl(Brand.INSTANCE.getBlue600-0d7_KjU())
                  }
               ),
               0L,
               0L,
               0,
               14,
               null
            ),
            null,
            0.0F,
            6,
            null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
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
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$this$lambda__523468705_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 398799506, "C58@3192L62,58@3161L93,59@3287L94:DevGallery.kt#31dvcs");
         val var52: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
         ComposerKt.sourceInformationMarkerStart(`$composer`, 982697527, "CC(remember):DevGallery.kt#9igjgp");
         val `$this$dp$iv`: Any = `$composer`.rememberedValue();
         var var55: Any;
         if (`$this$dp$iv` === Composer.Companion.getEmpty()) {
            var55 = ComposableSingletons$DevGalleryKt::lambda__523468705$lambda$0$0$0$0;
            `$composer`.updateRememberedValue(var55);
            var55 = var55;
         } else {
            var55 = `$this$dp$iv`;
         }

         val var37: Function1 = var55 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         CanvasKt.Canvas(var52, var37, `$composer`, 54);
         TextKt.Text-Nvy7gAk(
            "Recap 2026",
            PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)),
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
            T.INSTANCE.getSection(),
            `$composer`,
            438,
            0,
            131064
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

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -982104224, startOffset = 3486, endOffset = 3567)
   @JvmStatic
   fun `lambda__982104224$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C62@3488L77:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -982104224, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$-982104224.<anonymous> (DevGallery.kt:62)"
            );
         }

         ScreensKt.Empty("Belum ada lagu yang kamu suka", "Tekan ikon hati pada lagu mana pun.", null, `$composer`, 54, 4);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$0$0$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$0$1$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$0$2$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$0$3$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$1$0$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$1$1$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$1$2$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_604080733$lambda$0$1$3$0`(): Unit {
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 604080733, startOffset = 3731, endOffset = 4569)
   @JvmStatic
   fun `lambda_604080733$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C66@3761L399,72@4189L354:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               604080733, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$604080733.<anonymous> (DevGallery.kt:66)"
            );
         }

         val var43: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Horizontal;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
         val `$changed$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var43, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
         val `measurePolicy$iv$iv`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         var `$changed$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `$i$f$Layout`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `compositeKeyHash$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
         val `localMap$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `factory$iv$iv$iv`: Int = 6 or 896 and `measurePolicy$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`localMap$iv$iv`);
         } else {
            `$composer`.useNode();
         }

         val `$changed$iv$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `$changed$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `$i$f$Layout`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `$changed$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$changed$iv$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$changed$iv$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$this$Layout_u24lambda_u240$iv$iv`: Int = 14 and `factory$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$composer$iv`: Int = 6 or 112 and 48 shr 6;
         val `$changedx`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1998271828, "C67@3866L2,67@3852L64,68@3962L2,68@3949L46,69@4042L2,69@4028L32,70@4110L2,70@4093L37:DevGallery.kt#31dvcs"
         );
         var var10000: java.lang.String = "Putar";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1727028539, "CC(remember):DevGallery.kt#9igjgp");
         var `invalid$iv`: Any = `$composer`.rememberedValue();
         var var128: Any;
         if (`invalid$iv` === Composer.Companion.getEmpty()) {
            var128 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$0$0$0;
            var10000 = "Putar";
            `$composer`.updateRememberedValue(var128);
            var128 = var128;
         } else {
            var128 = `invalid$iv`;
         }

         var var37: Function0 = var128 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var37, null, PlayArrowKt.getPlayArrow(Rounded.INSTANCE), true, false, false, `$composer`, 24630, 100);
         var10000 = "Acak";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1727031611, "CC(remember):DevGallery.kt#9igjgp");
         `invalid$iv` = `$composer`.rememberedValue();
         if (`invalid$iv` === Composer.Companion.getEmpty()) {
            var128 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$0$1$0;
            var10000 = "Acak";
            `$composer`.updateRememberedValue(var128);
            var128 = var128;
         } else {
            var128 = `invalid$iv`;
         }

         var37 = var128 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var37, null, ShuffleKt.getShuffle(Rounded.INSTANCE), false, false, false, `$composer`, 54, 116);
         var10000 = "Hapus";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1727034171, "CC(remember):DevGallery.kt#9igjgp");
         `invalid$iv` = `$composer`.rememberedValue();
         if (`invalid$iv` === Composer.Companion.getEmpty()) {
            var128 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$0$2$0;
            var10000 = "Hapus";
            `$composer`.updateRememberedValue(var128);
            var128 = var128;
         } else {
            var128 = `invalid$iv`;
         }

         var37 = var128 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var37, null, null, false, false, true, `$composer`, 1572918, 60);
         var10000 = "Nonaktif";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1727036347, "CC(remember):DevGallery.kt#9igjgp");
         `invalid$iv` = `$composer`.rememberedValue();
         if (`invalid$iv` === Composer.Companion.getEmpty()) {
            var128 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$0$3$0;
            var10000 = "Nonaktif";
            `$composer`.updateRememberedValue(var128);
            var128 = var128;
         } else {
            var128 = `invalid$iv`;
         }

         var37 = var128 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var37, null, null, false, false, false, `$composer`, 196662, 92);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var42: HorizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8));
         val var48: Modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)12), 0.0F, 0.0F, 13, null);
         val var49: Horizontal = var42 as Horizontal;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(var49, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
         `$changed$iv$iv` = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var48);
         val var56: Function0 = ComposeUiNode.Companion.getConstructor();
         val var57: Int = 6 or 896 and `$changed$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var56);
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
         val var60: Int = 14 and var57 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val var61: Int = 6 or 112 and 54 shr 6;
         val `$this$lambda_604080733_u24lambda_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, -1483043871, "C73@4340L2,73@4321L21,74@4396L2,74@4375L23,75@4452L2,75@4431L23,76@4511L2,76@4487L26:DevGallery.kt#31dvcs"
         );
         var10000 = "Lagu";
         var var135: Boolean = true;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1156218364, "CC(remember):DevGallery.kt#9igjgp");
         var `it$ivx`: Any = `$composer`.rememberedValue();
         var var10002: Any;
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var40: Function0 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$1$0$0;
            var10000 = "Lagu";
            var135 = true;
            `$composer`.updateRememberedValue(var40);
            var10002 = var40;
         } else {
            var10002 = `it$ivx`;
         }

         var var41: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var135, var41, `$composer`, 438);
         var10000 = "Album";
         var var136: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1156216572, "CC(remember):DevGallery.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var114: Function0 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$1$1$0;
            var10000 = "Album";
            var136 = false;
            `$composer`.updateRememberedValue(var114);
            var10002 = var114;
         } else {
            var10002 = `it$ivx`;
         }

         var41 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var136, var41, `$composer`, 438);
         var10000 = "Artis";
         var var137: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1156214780, "CC(remember):DevGallery.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var115: Function0 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$1$2$0;
            var10000 = "Artis";
            var137 = false;
            `$composer`.updateRememberedValue(var115);
            var10002 = var115;
         } else {
            var10002 = `it$ivx`;
         }

         var41 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var137, var41, `$composer`, 438);
         var10000 = "Playlist";
         var var138: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1156212892, "CC(remember):DevGallery.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var116: Function0 = ComposableSingletons$DevGalleryKt::lambda_604080733$lambda$0$1$3$0;
            var10000 = "Playlist";
            var138 = false;
            `$composer`.updateRememberedValue(var116);
            var10002 = var116;
         } else {
            var10002 = `it$ivx`;
         }

         var41 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var138, var41, `$composer`, 438);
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

   @JvmStatic
   fun `lambda__148179051$lambda$0$0$0`(it: java.lang.String): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda__148179051$lambda$0$1$0`(it: java.lang.String): Unit {
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = -148179051, startOffset = 6018, endOffset = 6290)
   @JvmStatic
   fun `lambda__148179051$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C97@6065L2,97@6048L62,98@6164L2,98@6139L125:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -148179051, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$-148179051.<anonymous> (DevGallery.kt:97)"
            );
         }

         var var10000: java.lang.String = "";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -666145737, "CC(remember):DevGallery.kt#9igjgp");
         var `it$iv`: Any = `$composer`.rememberedValue();
         var var21: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var21 = ComposableSingletons$DevGalleryKt::lambda__148179051$lambda$0$0$0;
            var10000 = "";
            `$composer`.updateRememberedValue(var21);
            var21 = var21;
         } else {
            var21 = `it$iv`;
         }

         var `$this$dp$iv`: Function1 = var21 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.AuralysField-yKJFJhA(
            var10000,
            `$this$dp$iv`,
            "Nama playlist",
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            null,
            null,
            null,
            null,
            false,
            false,
            0.0F,
            `$composer`,
            3510,
            0,
            2032
         );
         var10000 = "coldplay";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -666142569, "CC(remember):DevGallery.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var21 = ComposableSingletons$DevGalleryKt::lambda__148179051$lambda$0$1$0;
            var10000 = "coldplay";
            `$composer`.updateRememberedValue(var21);
            var21 = var21;
         } else {
            var21 = `it$iv`;
         }

         `$this$dp$iv` = var21 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.AuralysField-yKJFJhA(
            var10000,
            `$this$dp$iv`,
            "Cari",
            PaddingKt.padding-qDBjuR0$default(
               SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)10), 0.0F, 0.0F, 13, null
            ),
            SearchKt.getSearch(Rounded.INSTANCE),
            null,
            null,
            null,
            false,
            true,
            0.0F,
            `$composer`,
            805309878,
            0,
            1504
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_1484718678$lambda$0$0$0$0`(): Unit {
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1484718678, startOffset = 6336, endOffset = 7024)
   @JvmStatic
   fun `lambda_1484718678$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C107@6810L55,*108@6936L2,108@6925L71:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1484718678, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$1484718678.<anonymous> (DevGallery.kt:101)"
            );
         }

         val songs: java.util.List = CollectionsKt.listOf(
            new SongItem[]{
               DevGalleryKt.access$demoSong("1", "Negoro Angin", "Denny Caknan", "Negoro Angin", 214),
               DevGalleryKt.access$demoSong("2", "Yellow", "Coldplay", "Parachutes", 269),
               DevGalleryKt.access$demoSong("3", "Favorite Girl", "Justin Bieber", "My World", 200)
            }
         );
         if (!Store.INSTANCE.isLiked("3")) {
            Store.INSTANCE.toggleLike(songs.get(2) as SongItem);
         }

         ComponentsKt.SongListHeader(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)560)), true, `$composer`, 54, 0);
         val var21: java.lang.Iterable = songs;
         var `index$iv`: Int = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            val var8: Int = `index$iv`++;
            if (var8 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            val s: SongItem = `item$iv` as SongItem;
            var var26: SongItem = `item$iv` as SongItem;
            ComposerKt.sourceInformationMarkerStart(`$composer`, -260796279, "CC(remember):DevGallery.kt#9igjgp");
            val `it$iv`: Any = `$composer`.rememberedValue();
            var var27: Any;
            if (`it$iv` === Composer.Companion.getEmpty()) {
               var27 = ComposableSingletons$DevGalleryKt::lambda_1484718678$lambda$0$0$0$0;
               var26 = s;
               `$composer`.updateRememberedValue(var27);
               var27 = var27;
            } else {
               var27 = `it$iv`;
            }

            val `$this$dp$iv`: Function0 = var27 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            ComponentsKt.SongRow(
               var26,
               `$this$dp$iv`,
               SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)560)),
               var8 + 1,
               var8 == 1,
               null,
               0,
               `$composer`,
               432,
               96
            );
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_1713494906$lambda$0$0$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `lambda_1713494906$lambda$0$1$0`(): Unit {
      return Unit.INSTANCE;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 1713494906, startOffset = 7313, endOffset = 7471)
   @JvmStatic
   fun `lambda_1713494906$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C113@7365L2,113@7351L17,114@7419L2,114@7405L32:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               1713494906, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$1713494906.<anonymous> (DevGallery.kt:113)"
            );
         }

         var var10000: java.lang.String = "Batal";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1696131964, "CC(remember):DevGallery.kt#9igjgp");
         var `it$iv`: Any = `$composer`.rememberedValue();
         var var20: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var20 = ComposableSingletons$DevGalleryKt::lambda_1713494906$lambda$0$0$0;
            var10000 = "Batal";
            `$composer`.updateRememberedValue(var20);
            var20 = var20;
         } else {
            var20 = `it$iv`;
         }

         var var2: Function0 = var20 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, false, `$composer`, 54, 124);
         var10000 = "Hapus";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1696133692, "CC(remember):DevGallery.kt#9igjgp");
         `it$iv` = `$composer`.rememberedValue();
         if (`it$iv` === Composer.Companion.getEmpty()) {
            var20 = ComposableSingletons$DevGalleryKt::lambda_1713494906$lambda$0$1$0;
            var10000 = "Hapus";
            `$composer`.updateRememberedValue(var20);
            var20 = var20;
         } else {
            var20 = `it$iv`;
         }

         var2 = var20 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var2, null, null, false, false, true, `$composer`, 1572918, 60);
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
   @FunctionKeyMeta(key = -1177350889, startOffset = 7065, endOffset = 7527)
   @JvmStatic
   fun `lambda__1177350889$lambda$0`(`$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C111@7122L45,111@7095L406:DevGallery.kt#31dvcs");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(
               -1177350889, `$changed`, -1, "com.auralys.desktop.ComposableSingletons$DevGalleryKt.lambda$-1177350889.<anonymous> (DevGallery.kt:111)"
            );
         }

         val var31: Modifier = SurfacesKt.surface(
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)460)),
            Surf.Menu,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)28)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var31);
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$this$lambda__1177350889_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 50627526, "C112@7203L268:DevGallery.kt#31dvcs");
         OverlayKt.DialogFrame(
            "Hapus semua riwayat?", "Terakhir diputar dan Statistik akan kosong. Ini tidak bisa dibatalkan.", null, lambda$1713494906, `$composer`, 3126, 4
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
}
