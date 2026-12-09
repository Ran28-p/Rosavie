
package com.auralys.desktop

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
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.BookmarkBorderKt
import androidx.compose.material.icons.rounded.BookmarkKt
import androidx.compose.material.icons.rounded.DeleteKt
import androidx.compose.material.icons.rounded.EditKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.ShuffleKt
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.Route.Local
import com.auralys.desktop.poster.PosterEntryKt
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import com.metrolist.innertube.pages.AlbumPage
import com.metrolist.innertube.pages.ArtistPage
import com.metrolist.innertube.pages.ArtistSection
import com.metrolist.innertube.pages.PlaylistPage
import java.lang.runtime.SwitchBootstraps
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -1197050210, startOffset = 1943, endOffset = 2451)
public fun PlayButtons(songs: List<SongItem>, extra: () -> Unit = ...) {
   `$composer` = `$composer`.startRestartGroup(-1197050210);
   ComposerKt.sourceInformation(`$composer`, "C(PlayButtons)N(songs,extra)44@2049L7,45@2061L388:DetailScreens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(extra)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 2) != 0) {
         extra = ComposableSingletons$DetailScreensKt.INSTANCE.getLambda$292463714$AuralysDesktop_app();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1197050210, `$dirty`, -1, "com.auralys.desktop.PlayButtons (DetailScreens.kt:43)");
      }

      val `modifier$iv`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val player: PlayerController = `$changed$iv` as PlayerController;
      val var46: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Horizontal;
      val var48: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var45: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var46, var48, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$PlayButtons_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1305835990, "C46@2190L46,46@2176L138,47@2336L30,47@2323L104,48@2436L7:DetailScreens.kt#31dvcs");
      var var10000: java.lang.String = "Putar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -512065360, "CC(remember):DetailScreens.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(player) or ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(songs));
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var60: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var60 = `it$iv`;
      } else {
         var60 = DetailScreensKt::PlayButtons$lambda$0$0$0;
         var10000 = "Putar";
         `$composer`.updateRememberedValue(var60);
         var60 = var60;
      }

      var var43: Function0 = var60 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var43, null, PlayArrowKt.getPlayArrow(Rounded.INSTANCE), true, !songs.isEmpty(), false, `$composer`, 24582, 68);
      var10000 = "Acak";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -512060704, "CC(remember):DetailScreens.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(player) or ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(songs));
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var60 = `it$iv`;
      } else {
         var60 = DetailScreensKt::PlayButtons$lambda$0$1$0;
         var10000 = "Acak";
         `$composer`.updateRememberedValue(var60);
         var60 = var60;
      }

      var43 = var60 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var43, null, ShuffleKt.getShuffle(Rounded.INSTANCE), false, !songs.isEmpty(), false, `$composer`, 6, 84);
      extra.invoke(`$composer`, 14 and `$dirty` shr 3);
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

   val var59: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var59 != null) {
      var59.updateScope(DetailScreensKt::PlayButtons$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 137305552, startOffset = 2669, endOffset = 3810)
public fun Hero(kind: String, title: String, subtitle: String, cover: String?, round: Boolean, description: String?, buttons: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(137305552);
   ComposerKt.sourceInformation(
      `$composer`, "C(Hero)N(kind,title,subtitle,cover,round,description,buttons)66@2870L7,67@2882L21,68@2908L900:DetailScreens.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(kind)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(title)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(subtitle)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(cover)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(round)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(description)) 131072 else 65536;
   }

   if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(buttons)) 1048576 else 524288;
   }

   if (`$composer`.shouldExecute((`$dirty` and 599187) != 599186, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(137305552, `$dirty`, -1, "com.auralys.desktop.Hero (DetailScreens.kt:65)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      CoverTintKt.PageTintEffect(cover, `$composer`, 14 and `$dirty` shr 9);
      val var82: Modifier = PaddingKt.padding-qDBjuR0(
         Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)12), ComponentsKt.getGutter(), Dp.constructor-impl((float)24)
      );
      val var85: Vertical = Alignment.Companion.getBottom();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var92: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var85, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var82);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var92, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$Hero_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1451001350, "C69@3037L66,70@3112L29,71@3150L652:DetailScreens.kt#31dvcs");
      ComponentsKt.Cover-y0ezcJw(
         cover,
         Dp.constructor-impl((float)224),
         null,
         round,
         Dp.box-impl(Dp.constructor-impl((float)16)),
         true,
         `$composer`,
         221232 or 14 and `$dirty` shr 9 or 7168 and `$dirty` shr 3,
         4
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)28)), `$composer`, 6);
      val var95: Modifier = RowScope.weight$default(`$this$Hero_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var95);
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
      val `$this$Hero_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2117132939, "C72@3192L47,73@3252L119,78@3740L30,79@3783L9:DetailScreens.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         kind,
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
         title,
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
         3,
         0,
         null,
         T.INSTANCE.getDisplay(),
         `$composer`,
         48 or 14 and `$dirty` shr 3,
         24960,
         110588
      );
      if (!StringsKt.isBlank(subtitle)) {
         `$composer`.startReplaceGroup(-2116931440);
         ComposerKt.sourceInformation(`$composer`, "74@3411L92");
         TextKt.Text-Nvy7gAk(
            subtitle,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null),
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
            48 or 14 and `$dirty` shr 6,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-2116843028);
         `$composer`.endReplaceGroup();
      }

      val var101: java.lang.String = if (description != null) (if (!StringsKt.isBlank(description)) description else null) else null;
      if (var101 == null) {
         `$composer`.startReplaceGroup(-2116784191);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-2116784190);
         ComposerKt.sourceInformation(`$composer`, "*76@3579L134");
         TextKt.Text-Nvy7gAk(
            var101,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)8), 0.0F, 0.0F, 13, null),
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
            TextOverflow.Companion.getEllipsis-gIe3tQ8(),
            false,
            3,
            0,
            null,
            T.INSTANCE.getSmall(),
            `$composer`,
            48,
            24960,
            110584
         );
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)), `$composer`, 6);
      buttons.invoke(`$composer`, 14 and `$dirty` shr 18);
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

   val var115: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var115 != null) {
      var115.updateScope(DetailScreensKt::Hero$lambda$1);
   }
}

private suspend fun loadDetail(route: Route): Result<Detail> {
   var `$continuation`: Continuation;
   label173: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label173;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         Object L$0;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            val var10000: Any = DetailScreensKt.access$loadDetail(null, this as Continuation);
            return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Result.box-impl(var10000);
         }
      };
   }

   var var105: YouTube;
   label202: {
      label203: {
         val `$result`: Any = `$continuation`.result;
         val var49: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         label162:
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               switch (SwitchBootstraps.typeSwitch<"typeSwitch",Route.Album,Route.Playlist,Route.Artist>(route, 0)) {
                  case 0:
                     var105 = YouTube.INSTANCE;
                     val var118: java.lang.String = (route as Route.Album).getBrowseId();
                     `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(route);
                     `$continuation`.label = 1;
                     var105 = YouTube.album-0E7RQCE$default(var105, var118, false, `$continuation`, 2, null);
                     if (var105 === var49) {
                        return var49;
                     }
                     break label203;
                  case 1:
                     var105 = YouTube.INSTANCE;
                     val var117: java.lang.String = StringsKt.removePrefix((route as Route.Playlist).getId(), "VL");
                     `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(route);
                     `$continuation`.label = 2;
                     var105 = (YouTube)var105.playlist-gIAlu-s(var117, `$continuation`);
                     if (var105 === var49) {
                        return var49;
                     }
                     break label202;
                  case 2:
                     var105 = YouTube.INSTANCE;
                     val var10001: java.lang.String = (route as Route.Artist).getId();
                     `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(route);
                     `$continuation`.label = 3;
                     var105 = var105.artist-gIAlu-s(var10001, `$continuation`);
                     if (var105 === var49) {
                        return var49;
                     }
                     break label162;
                  default:
                     return Result.constructor-impl(ResultKt.createFailure(new IllegalArgumentException("Halaman tidak dikenal")));
               }
            case 1:
               route = `$continuation`.L$0 as Route;
               ResultKt.throwOnFailure(`$result`);
               var105 = (`$result` as Result).unbox-impl();
               break label203;
            case 2:
               route = `$continuation`.L$0 as Route;
               ResultKt.throwOnFailure(`$result`);
               var105 = (YouTube)(`$result` as Result).unbox-impl();
               break label202;
            case 3:
               route = `$continuation`.L$0 as Route;
               ResultKt.throwOnFailure(`$result`);
               var105 = (`$result` as Result).unbox-impl();
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (Result.isSuccess-impl(var105)) {
            val page: ArtistPage = var105 as ArtistPage;
            var var115: java.lang.String = (var105 as ArtistPage).getArtist().getTitle();
            var var10002: java.lang.String = CollectionsKt.joinToString$default(
               CollectionsKt.listOfNotNull(
                  new java.lang.String[]{(var105 as ArtistPage).getSubscriberCountText(), (var105 as ArtistPage).getMonthlyListenerCount()}
               ),
               " • ",
               null,
               null,
               0,
               null,
               null,
               62,
               null
            );
            var var10003: java.lang.String = page.getArtist().getThumbnail();
            val `$i$f$map`: java.lang.Iterable = page.getSections();
            val var7: java.lang.String = page.getDescription();
            val `destination$iv$iv`: java.util.Iterator = `$i$f$map`.iterator();

            while (true) {
               if (!`destination$iv$iv`.hasNext()) {
                  var105 = null;
                  break;
               }

               val `$i$f$mapTo`: Any = `destination$iv$iv`.next();
               val it: java.lang.Iterable = (`$i$f$mapTo` as ArtistSection).getItems();
               var var109: Boolean;
               if (it is java.util.Collection && (it as java.util.Collection).isEmpty()) {
                  var109 = false;
               } else {
                  val var21: java.util.Iterator = it.iterator();

                  while (true) {
                     if (!var21.hasNext()) {
                        var109 = false;
                        break;
                     }

                     if (var21.next() as YTItem is SongItem) {
                        var109 = true;
                        break;
                     }
                  }
               }

               if (var109) {
                  var105 = (YouTube)`$i$f$mapTo`;
                  break;
               }
            }

            var var129: java.util.List;
            var var10005: java.lang.String;
            label134: {
               var111 = "Artis";
               var115 = var115;
               var10002 = var10002;
               var10003 = var10003;
               var10005 = var7;
               val var10006: ArtistSection = var105 as ArtistSection;
               if (var105 as ArtistSection != null) {
                  var129 = var10006.getItems();
                  if (var129 != null) {
                     val var77: java.lang.Iterable = var129;
                     val var85: java.util.Collection = new ArrayList();

                     for (Object element$iv$iv : var77) {
                        if (var97 is SongItem) {
                           var85.add(var97);
                        }
                     }

                     val var102: java.util.List = var85 as java.util.List;
                     var111 = "Artis";
                     var115 = var115;
                     var10002 = var10002;
                     var10003 = var10003;
                     var10005 = var7;
                     var129 = var102;
                     break label134;
                  }
               }

               var129 = null;
            }

            if (var129 == null) {
               var129 = CollectionsKt.emptyList();
            }

            var var59: java.lang.Iterable = page.getSections();
            val var79: java.util.Collection = new ArrayList();

            for (Object element$iv$ivx : var59) {
               if (!(`element$iv$ivx` as ArtistSection).getItems().isEmpty()) {
                  var79.add(`element$iv$ivx`);
               }
            }

            var59 = var79 as java.util.List;
            val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var79 as java.util.List, 10));

            for (Object item$iv$iv : var59) {
               `destination$iv$ivx`.add(TuplesKt.to((var91 as ArtistSection).getTitle(), (var91 as ArtistSection).getItems()));
            }

            var105 = (YouTube)Result.constructor-impl(
               new Detail(var111, var115, var10002, var10003, true, var10005, var129, `destination$iv$ivx` as java.util.List, null, 256, null)
            );
         } else {
            var105 = (YouTube)Result.constructor-impl(var105);
         }

         return var105;
      }

      if (Result.isSuccess-impl(var105)) {
         val var56: AlbumPage = var105 as AlbumPage;
         val var119: java.lang.String = (var105 as AlbumPage).getAlbum().getTitle();
         val var62: Array<java.lang.String> = new java.lang.String[2];
         val var125: java.util.List = var56.getAlbum().getArtists();
         var62[0] = if (var125 != null)
            CollectionsKt.joinToString$default(var125, ", ", null, null, 0, null, DetailScreensKt::loadDetail$lambda$0$0, 30, null)
            else
            null;
         val var126: Int = var56.getAlbum().getYear();
         var62[1] = if (var126 != null) java.lang.String.valueOf(var126.intValue()) else null;
         val var121: java.lang.String = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var62), " • ", null, null, 0, null, null, 62, null);
         val var124: java.lang.String = var56.getAlbum().getThumbnail();
         val var63: java.lang.Iterable = var56.getSongs();
         val var81: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var63, 10));

         for (Object item$iv$iv : var63) {
            var81.add(
               if (StringsKt.isBlank((var92 as SongItem).getThumbnail()))
                  SongItem.copy$default(
                     var92 as SongItem,
                     null,
                     null,
                     null,
                     null,
                     null,
                     null,
                     null,
                     null,
                     var56.getAlbum().getThumbnail(),
                     false,
                     null,
                     null,
                     null,
                     null,
                     null,
                     false,
                     null,
                     130815,
                     null
                  )
                  else
                  var92 as SongItem
            );
         }

         var105 = (YouTube)Result.constructor-impl(
            new Detail(
               "Album",
               var119,
               var121,
               var124,
               false,
               null,
               var81 as java.util.List,
               if (var56.getOtherVersions().isEmpty()) CollectionsKt.emptyList() else CollectionsKt.listOf(TuplesKt.to("Versi lain", var56.getOtherVersions())),
               null,
               256,
               null
            )
         );
      } else {
         var105 = (YouTube)Result.constructor-impl(var105);
      }

      return var105;
   }

   if (Result.isSuccess-impl(var105)) {
      val var55: PlaylistPage = var105 as PlaylistPage;
      val var113: Detail = new Detail;
      val var123: java.lang.String = var55.getPlaylist().getTitle();
      val var61: Array<java.lang.String> = new java.lang.String[2];
      val var130: Artist = var55.getPlaylist().getAuthor();
      var61[0] = if (var130 != null) var130.getName() else null;
      var61[1] = var55.getPlaylist().getSongCountText();
      val var10004: java.lang.String = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var61), " • ", null, null, 0, null, null, 62, null);
      val var127: java.lang.String = var55.getPlaylist().getThumbnail();
      val var10007: java.lang.String = var55.getPlaylist().getDescription();
      val var10008: java.util.List = var55.getSongs();
      val var10009: java.util.List = CollectionsKt.emptyList();
      var var10010: java.lang.String = var55.getSongsContinuation();
      if (var10010 == null) {
         var10010 = var55.getContinuation();
      }

      var113./* $VF: Unable to resugar constructor */<init>("Playlist", var123, var10004, var127, false, var10007, var10008, var10009, var10010);
      var105 = (YouTube)Result.constructor-impl(var113);
   } else {
      var105 = (YouTube)Result.constructor-impl(var105);
   }

   return var105;
}

@Composable
@FunctionKeyMeta(key = -1745444621, startOffset = 6173, endOffset = 10162)
public fun DetailScreen(route: Route, playing: String?) {
   `$composer` = `$composer`.startRestartGroup(-1745444621);
   ComposerKt.sourceInformation(
      `$composer`, "C(DetailScreen)N(route,playing)135@6247L7,136@6284L7,137@6325L21,137@6348L3812,137@6296L3864:DetailScreens.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1745444621, `$dirty`, -1, "com.auralys.desktop.DetailScreen (DetailScreens.kt:134)");
      }

      val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `$i$f$cache` as Nav;
      val `this_$iv`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$iv`: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var17: PlayerController = `it$iv` as PlayerController;
      var var10000: Route = route;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1959936840, "CC(remember):DetailScreens.kt#9igjgp");
      val var20: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(route);
      `it$iv` = `$composer`.rememberedValue();
      var var25: Any;
      if (!var20 && `it$iv` != Composer.Companion.getEmpty()) {
         var25 = `it$iv`;
      } else {
         var25 = (new Function1<Continuation<? super Result<? extends Detail>>, Object>(route, null) {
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
                     var10000 = this.$route;
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     var10000 = DetailScreensKt.access$loadDetail((Route)var10000, var10001);
                     if (var10000 === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = (`$result` as Result).unbox-impl();
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Result.box-impl(var10000);
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$route, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(Continuation<? super Result<Detail>> p1) {
               return (this.create(p1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function1;
         var10000 = route;
         `$composer`.updateRememberedValue(var25);
         var25 = var25;
      }

      val var18: Function1 = var25 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ScreensKt.LoadPage(
         var10000,
         var18,
         ComposableLambdaKt.rememberComposableLambda(1718166464, true, DetailScreensKt::DetailScreen$lambda$1, `$composer`, 54) as Function3,
         `$composer`,
         384 or 14 and `$dirty`
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var24: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var24 != null) {
      var24.updateScope(DetailScreensKt::DetailScreen$lambda$2);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -1226176892, startOffset = 10355, endOffset = 11872)
public fun SongCollection(
   title: String,
   note: String,
   songs: List<SongItem>,
   playing: String?,
   emptyTitle: String,
   emptyNote: String,
   extraMenu: (SongItem) -> List<MenuEntry?> = ...,
   headerAction: () -> Unit = ...,
   posterButton: Boolean = ...
) {
   `$composer` = `$composer`.startRestartGroup(-1226176892);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SongCollection)N(title,note,songs,playing,emptyTitle,emptyNote,extraMenu,headerAction,posterButton)208@10556L15,213@10767L7,214@10864L1006,214@10779L1091:DetailScreens.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(emptyTitle)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(emptyNote)) 131072 else 65536;
   }

   if ((var11 and 64) != 0) {
      `$dirty` |= 1572864;
   } else if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(extraMenu)) 1048576 else 524288;
   }

   if ((var11 and 128) != 0) {
      `$dirty` |= 12582912;
   } else if ((`$changed` and 12582912) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(headerAction)) 8388608 else 4194304;
   }

   if ((var11 and 256) != 0) {
      `$dirty` |= 100663296;
   } else if ((`$changed` and 100663296) == 0) {
      `$dirty` |= if (`$composer`.changed(posterButton)) 67108864 else 33554432;
   }

   if (`$composer`.shouldExecute((`$dirty` and 38347923) != 38347922, `$dirty` and 1)) {
      if ((var11 and 64) != 0) {
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1534947661, "CC(remember):DetailScreens.kt#9igjgp");
         val `$i$f$cache`: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (`$i$f$cache` === Composer.Companion.getEmpty()) {
            val var41: Any = DetailScreensKt::SongCollection$lambda$0$0;
            `$composer`.updateRememberedValue(var41);
            var10000 = var41;
         } else {
            var10000 = `$i$f$cache`;
         }

         val player: Function1 = var10000 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         extraMenu = player;
      }

      if ((var11 and 128) != 0) {
         headerAction = ComposableSingletons$DetailScreensKt.INSTANCE.getLambda$-374258187$AuralysDesktop_app();
      }

      if ((var11 and 256) != 0) {
         posterButton = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1226176892, `$dirty`, -1, "com.auralys.desktop.SongCollection (DetailScreens.kt:212)");
      }

      val `this_$iv`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var var39: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var33: PlayerController = var39 as PlayerController;
      val var43: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1534936814, "CC(remember):DetailScreens.kt#9igjgp");
      val var36: Boolean = (`$dirty` and 14) == 4 or ((`$dirty` and 896) == 256 || (`$dirty` and 512) != 0 && `$composer`.changedInstance(songs)) or (
            `$dirty` and 234881024
         )
         == 67108864 or (`$dirty` and 112) == 32 or (`$dirty` and 29360128) == 8388608 or (`$dirty` and '\ue000') == 16384 or (`$dirty` and 458752) == 131072 or `$composer`.changedInstance(
         var33
      ) or (`$dirty` and 7168) == 2048 or (`$dirty` and 3670016) == 1048576;
      var39 = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var36 && var39 != Composer.Companion.getEmpty()) {
         var10009 = var39;
      } else {
         val var31: Function1 = DetailScreensKt::SongCollection$lambda$1$0;
         var10001 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var31);
         var10009 = var31;
      }

      val var34: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var43,
         (LazyListState)var10001,
         var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (androidx.compose.ui.Alignment.Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var34,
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

   val var44: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var44 != null) {
      var44.updateScope(DetailScreensKt::SongCollection$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -445262459, startOffset = 11886, endOffset = 13972)
public fun LocalPlaylistScreen(route: Local, playing: String?) {
   `$composer` = `$composer`.startRestartGroup(-445262459);
   ComposerKt.sourceInformation(
      `$composer`, "C(LocalPlaylistScreen)N(route,playing)237@11973L7,238@12010L7,245@12344L1626,245@12259L1711:DetailScreens.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-445262459, `$dirty`, -1, "com.auralys.desktop.LocalPlaylistScreen (DetailScreens.kt:236)");
      }

      val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `$this$cache$iv`: java.util.Iterator = (java.util.Iterator)`$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `$this$cache$iv` as Nav;
      val playlist: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `invalid$iv`: Any = `$composer`.consume(playlist);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var29: PlayerController = `invalid$iv` as PlayerController;
      `$this$cache$iv` = (Store.INSTANCE.getPlaylists() as java.lang.Iterable).iterator();

      var var10000: Any;
      while (true) {
         if (!`$this$cache$iv`.hasNext()) {
            var10000 = null;
            break;
         }

         `invalid$iv` = `$this$cache$iv`.next();
         if ((`invalid$iv` as UserPlaylist).getId() == route.getId()) {
            var10000 = (ScopeUpdateScope)`invalid$iv`;
            break;
         }
      }

      val var30: UserPlaylist = var10000 as UserPlaylist;
      if (var10000 as UserPlaylist == null) {
         `$composer`.startReplaceGroup(-1954678045);
         ComposerKt.sourceInformation(`$composer`, "241@12123L59");
         ScreensKt.Empty("Playlist tidak ditemukan", "Mungkin sudah dihapus.", null, `$composer`, 54, 4);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         var10000 = `$composer`.endRestartGroup();
         if (var10000 != null) {
            var10000.updateScope(DetailScreensKt::LocalPlaylistScreen$lambda$1);
         }

         return;
      }

      `$composer`.startReplaceGroup(-1954591555);
      `$composer`.endReplaceGroup();
      val var35: java.lang.Iterable = var30.getSongs();
      val var42: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var35, 10));

      for (Object item$iv$iv : $this$map$iv) {
         var42.add(StoreKt.toSong(var15 as SavedSong));
      }

      val var32: java.util.List = var42 as java.util.List;
      val var48: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1599522783, "CC(remember):DetailScreens.kt#9igjgp");
      val var41: Boolean = `$composer`.changedInstance(var30) or `$composer`.changedInstance(var32) or `$composer`.changedInstance(nav) or `$composer`.changedInstance(
         var29
      ) or (`$dirty` and 112) == 32;
      val var45: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var41 && var45 != Composer.Companion.getEmpty()) {
         var10009 = var45;
      } else {
         val var27: Function1 = DetailScreensKt::LocalPlaylistScreen$lambda$3$0;
         var10001 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var27);
         var10009 = var27;
      }

      val var36: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var48,
         (LazyListState)var10001,
         var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (androidx.compose.ui.Alignment.Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var36,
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

   val var50: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var50 != null) {
      var50.updateScope(DetailScreensKt::LocalPlaylistScreen$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -729897017, startOffset = 13994, endOffset = 14454)
private fun RenameDialog(playlist: UserPlaylist, dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-729897017);
   ComposerKt.sourceInformation(
      `$composer`, "C(RenameDialog)N(playlist,dismiss)278@14074L42,279@14132L73,283@14255L113,283@14370L82,283@14210L242:DetailScreens.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(playlist) else `$composer`.changedInstance(playlist))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(dismiss)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-729897017, `$dirty`, -1, "com.auralys.desktop.RenameDialog (DetailScreens.kt:277)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1351361487, "CC(remember):DetailScreens.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var13: Any = SnapshotStateKt.mutableStateOf$default(playlist.getName(), null, 2, null);
         `$composer`.updateRememberedValue(var13);
         var10000 = var13;
      } else {
         var10000 = `$i$f$cache`;
      }

      val save: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1351359600, "CC(remember):DetailScreens.kt#9igjgp");
      val var16: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(playlist)) or (`$dirty` and 112) == 32;
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var16 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val `value$iv`: Any = DetailScreensKt::RenameDialog$lambda$3$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      }

      val `$this$cache$iv`: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      OverlayKt.DialogFrame(
         "Ganti nama playlist",
         null,
         ComposableLambdaKt.rememberComposableLambda(1335443631, true, DetailScreensKt::RenameDialog$lambda$4, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(816151344, true, DetailScreensKt::RenameDialog$lambda$5, `$composer`, 54) as (Composer?, Int?) -> Unit,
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

   val var22: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var22 != null) {
      var22.updateScope(DetailScreensKt::RenameDialog$lambda$6);
   }
}

fun `DetailScreen$lambda$1$1`(`$extra$delegate`: MutableState<java.utilList<SongItem>>): MutableList<SongItem> {
   return (`$extra$delegate` as State).getValue() as MutableList<SongItem>;
}

fun `DetailScreen$lambda$1$2`(`$extra$delegate`: MutableState<java.utilList<SongItem>>, var1: MutableList<SongItem>) {
   `$extra$delegate`.setValue(var1);
}

fun `DetailScreen$lambda$1$4`(`$next$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$next$delegate` as State).getValue() as java.lang.String;
}

fun `DetailScreen$lambda$1$5`(`$next$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$next$delegate`.setValue(var1);
}

fun `DetailScreen$lambda$1$7`(`$loadingMore$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$loadingMore$delegate` as State).getValue() as java.lang.Boolean;
}

fun `DetailScreen$lambda$1$8`(`$loadingMore$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$loadingMore$delegate`.setValue(var1);
}

fun `RenameDialog$lambda$1`(`$name$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$name$delegate` as State).getValue() as java.lang.String;
}

fun `RenameDialog$lambda$2`(`$name$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$name$delegate`.setValue(var1);
}

fun `PlayButtons$lambda$0$0$0`(`$player`: PlayerController, `$songs`: java.util.List): Unit {
   `$player`.setShuffle(false);
   PlayerController.play$default(`$player`, `$songs`, 0, 2, null);
   return Unit.INSTANCE;
}

fun `PlayButtons$lambda$0$1$0`(`$player`: PlayerController, `$songs`: java.util.List): Unit {
   `$player`.playShuffled(`$songs`);
   return Unit.INSTANCE;
}

fun `PlayButtons$lambda$1`(`$songs`: java.util.List, `$extra`: Function2, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PlayButtons(`$songs`, `$extra`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `Hero$lambda$1`(
   `$kind`: java.lang.String,
   `$title`: java.lang.String,
   `$subtitle`: java.lang.String,
   `$cover`: java.lang.String,
   `$round`: Boolean,
   `$description`: java.lang.String,
   `$buttons`: Function2,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Hero(`$kind`, `$title`, `$subtitle`, `$cover`, `$round`, `$description`, `$buttons`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `loadDetail$lambda$0$0`(it: Artist): java.lang.CharSequence {
   return it.getName();
}

fun `DetailScreen$lambda$1$9$0$0$0$0$0$0`(`$savedKind`: java.lang.String, `$savedId`: java.lang.String, `$d`: Detail, `$isSaved`: Boolean): Unit {
   Store.INSTANCE.toggleSaved(new SavedItem(`$savedKind`, `$savedId`, `$d`.getTitle(), `$d`.getSubtitle(), `$d`.getThumb()));
   Toasts.show$default(Toasts.INSTANCE, if (`$isSaved`) "Dihapus dari Pustaka" else "Disimpan ke Pustaka", false, null, null, 14, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -232465123, startOffset = 7527, endOffset = 8070)
fun `DetailScreen$lambda$1$9$0$0$0$0`(
   `$isSaved`: Boolean, `$savedKind`: java.lang.String, `$savedId`: java.lang.String, `$d`: Detail, `$route`: Route, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C153@7655L159,151@7553L394:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -232465123,
            `$changed`,
            -1,
            "com.auralys.desktop.DetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:151)"
         );
      }

      val var10000: java.lang.String = if (`$isSaved`) "Tersimpan" else "Simpan";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -60679556, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(`$savedKind`) or `$composer`.changed(`$savedId`) or `$composer`.changedInstance(`$d`) or `$composer`.changed(
         `$isSaved`
      );
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var16: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var16 = `it$iv`;
      } else {
         var16 = DetailScreensKt::DetailScreen$lambda$1$9$0$0$0$0$0$0;
         `$composer`.updateRememberedValue(var16);
         var16 = var16;
      }

      val var7: Function0 = var16 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(
         var10000,
         var7,
         null,
         if (`$isSaved`) BookmarkKt.getBookmark(Rounded.INSTANCE) else BookmarkBorderKt.getBookmarkBorder(Rounded.INSTANCE),
         false,
         false,
         false,
         `$composer`,
         0,
         116
      );
      if (`$route` !is Route.Artist) {
         `$composer`.startReplaceGroup(-60667790);
         ComposerKt.sourceInformation(`$composer`, "156@8027L21");
         PosterEntryKt.PosterButton(`$d`.getSongs(), null, `$composer`, 0, 2);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1880681307);
         `$composer`.endReplaceGroup();
      }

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
@FunctionKeyMeta(key = 631067934, startOffset = 7484, endOffset = 8088)
fun `DetailScreen$lambda$1$9$0$0$0`(
   `$d`: Detail, `$isSaved`: Boolean, `$savedKind`: java.lang.String, `$savedId`: java.lang.String, `$route`: Route, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C150@7527L543,150@7506L564:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            631067934, `$changed`, -1, "com.auralys.desktop.DetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:150)"
         );
      }

      PlayButtons(
         `$d`.getSongs(),
         ComposableLambdaKt.rememberComposableLambda(-232465123, true, DetailScreensKt::DetailScreen$lambda$1$9$0$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48,
         0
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
@FunctionKeyMeta(key = -2093035829, startOffset = 7399, endOffset = 8102)
fun `DetailScreen$lambda$1$9$0$0`(
   `$d`: Detail,
   `$isSaved`: Boolean,
   `$savedKind`: java.lang.String,
   `$savedId`: java.lang.String,
   `$route`: Route,
   `$this$item`: LazyItemScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C149@7484L604,149@7417L671:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -2093035829, `$changed`, -1, "com.auralys.desktop.DetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:149)"
         );
      }

      Hero(
         `$d`.getKind(),
         `$d`.getTitle(),
         `$d`.getSubtitle(),
         `$d`.getThumb(),
         `$d`.getRound(),
         `$d`.getDescription(),
         ComposableLambdaKt.rememberComposableLambda(631067934, true, DetailScreensKt::DetailScreen$lambda$1$9$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         1572864
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `DetailScreen$lambda$1$9$0$2$0$0$0`(
   `$scope`: CoroutineScope, `$next$delegate`: MutableState, `$loadingMore$delegate`: MutableState, `$detail`: Detail, `$extra$delegate`: MutableState
): Unit {
   val var10000: java.lang.String = DetailScreen$lambda$1$4(`$next$delegate`);
   if (var10000 == null) {
      return Unit.INSTANCE;
   } else {
      val token: java.lang.String = var10000;
      DetailScreen$lambda$1$8(`$loadingMore$delegate`, true);
      BuildersKt.launch$default(
         `$scope`,
         null,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
               `$detail`, token, `$extra$delegate`, `$next$delegate`, `$loadingMore$delegate`, null
            )// $VF: Couldn't be decompiled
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
      return Unit.INSTANCE;
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -11341314, startOffset = 8551, endOffset = 9961)
fun `DetailScreen$lambda$1$9$0$2`(
   `$next$delegate`: MutableState,
   `$loadingMore$delegate`: MutableState,
   `$scope`: CoroutineScope,
   `$detail`: Detail,
   `$extra$delegate`: MutableState,
   `$this$item`: LazyItemScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C167@8577L1362:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -11341314, `$changed`, -1, "com.auralys.desktop.DetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:167)"
         );
      }

      val var45: Modifier = PaddingKt.padding-VpY3zN4$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)16), 1, null
      );
      val var46: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var46, false);
      val `$changed$iv$iv`: Int = 112 and 54 shl 3;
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
      val `$this$DetailScreen_u24lambda_u241_u249_u240_u242_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1565905139, "C168@8757L1131,168@8699L1214:DetailScreens.kt#31dvcs");
      val var47: java.lang.String = if (DetailScreen$lambda$1$7(`$loadingMore$delegate`)) "Memuat…" else "Muat lebih banyak";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1020342621, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(`$next$delegate`) or `$composer`.changed(`$loadingMore$delegate`) or `$composer`.changedInstance(`$scope`) or `$composer`.changedInstance(
         `$detail`
      ) or `$composer`.changed(`$extra$delegate`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var48: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var48 = `it$iv`;
      } else {
         var48 = DetailScreensKt::DetailScreen$lambda$1$9$0$2$0$0$0;
         `$composer`.updateRememberedValue(var48);
         var48 = var48;
      }

      val var44: Function0 = var48 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var47, var44, null, null, false, !DetailScreen$lambda$1$7(`$loadingMore$delegate`), false, `$composer`, 0, 92);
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

fun `DetailScreen$lambda$1$9$0$3$0$0$0`(`$nav`: Nav, item: YTItem, ctx: java.util.List): Unit {
   `$nav`.open(item, ctx);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1240306380, startOffset = 10066, endOffset = 10130)
fun `DetailScreen$lambda$1$9$0$3$0`(
   `$title`: java.lang.String, `$items`: java.util.List, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C191@10091L36,191@10068L60:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1240306380, `$changed`, -1, "com.auralys.desktop.DetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:191)"
         );
      }

      var var10000: java.lang.String = `$title`;
      var var10001: java.util.List = `$items`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2066477944, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var16: Function2 = DetailScreensKt::DetailScreen$lambda$1$9$0$3$0$0$0;
         var10000 = `$title`;
         var10001 = `$items`;
         `$composer`.updateRememberedValue(var16);
         var10002 = var16;
      }

      val var6: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComponentsKt.ShelfRow(var10000, var10001, var6, null, `$composer`, 0, 8);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `DetailScreen$lambda$1$9$0`(
   `$route`: Route,
   `$d`: Detail,
   `$isSaved`: Boolean,
   `$savedKind`: java.lang.String,
   `$savedId`: java.lang.String,
   `$player`: PlayerController,
   `$playing`: java.lang.String,
   `$next$delegate`: MutableState,
   `$loadingMore$delegate`: MutableState,
   `$scope`: CoroutineScope,
   `$detail`: Detail,
   `$extra$delegate`: MutableState,
   `$nav`: Nav,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-2093035829, true, DetailScreensKt::DetailScreen$lambda$1$9$0$0) as Function3,
      3,
      null
   );
   if (`$route` !is Route.Artist) {
      if (!`$d`.getSongs().isEmpty()) {
         LazyListScope.stickyHeader$default(
            `$this$LazyColumn`, null, null, ComposableSingletons$DetailScreensKt.INSTANCE.getLambda$1969033865$AuralysDesktop_app(), 3, null
         );
      }

      val `$i$f$forEach`: java.util.List = `$d`.getSongs();
      `$this$LazyColumn`.items(
         `$i$f$forEach`.size(),
         null,
         new DetailScreensKt$DetailScreen$lambda$1$9$0$$inlined$itemsIndexed$default$2(`$i$f$forEach`),
         ComposableLambdaKt.composableLambdaInstance(
            2039820996, true, new DetailScreensKt$DetailScreen$lambda$1$9$0$$inlined$itemsIndexed$default$3(`$i$f$forEach`, `$player`, `$d`, `$playing`)
         ) as Function4
      );
      if (DetailScreen$lambda$1$4(`$next$delegate`) != null) {
         LazyListScope.item$default(
            `$this$LazyColumn`,
            null,
            null,
            ComposableLambdaKt.composableLambdaInstance(-11341314, true, DetailScreensKt::DetailScreen$lambda$1$9$0$2) as Function3,
            3,
            null
         );
      }
   }

   val `$this$forEach$iv`: java.lang.Iterable;
   for (Object element$iv : $this$forEach$iv) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-1240306380, true, DetailScreensKt::DetailScreen$lambda$1$9$0$3$0) as Function3,
         3,
         null
      );
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1718166464, startOffset = 6348, endOffset = 10160)
fun `DetailScreen$lambda$1`(
   `$route`: Route, `$player`: PlayerController, `$playing`: java.lang.String, `$nav`: Nav, detail: Detail, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "CN(detail)142@6802L64,143@6887L56,144@6971L42,145@7034L24,147@7303L25,147@7380L2774,147@7260L2894:DetailScreens.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(detail) else `$composer`.changedInstance(detail))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1718166464, `$dirty`, -1, "com.auralys.desktop.DetailScreen.<anonymous> (DetailScreens.kt:138)");
      }

      var var10000: java.lang.String;
      switch (SwitchBootstraps.typeSwitch<"typeSwitch",Route.Album,Route.Artist>($route, 0)) {
         case 0:
            var10000 = "album";
            break;
         case 1:
            var10000 = "artist";
            break;
         default:
            var10000 = "playlist";
      }

      switch (SwitchBootstraps.typeSwitch<"typeSwitch",Route.Album,Route.Artist,Route.Playlist>($route, 0)) {
         case 0:
            var10000 = (`$route` as Route.Album).getBrowseId();
            break;
         case 1:
            var10000 = (`$route` as Route.Artist).getId();
            break;
         case 2:
            var10000 = (`$route` as Route.Playlist).getId();
            break;
         default:
            var10000 = "";
      }

      val isSaved: Boolean = Store.INSTANCE.isSaved(var10000, var10000);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1890544832, "CC(remember):DetailScreens.kt#9igjgp");
      val scope: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(detail);
      var `$composer$iv`: Any = `$composer`.rememberedValue();
      if (!scope && `$composer$iv` != Composer.Companion.getEmpty()) {
         var10000 = (java.lang.String)`$composer$iv`;
      } else {
         val var48: Any = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
         `$composer`.updateRememberedValue(var48);
         var10000 = (java.lang.String)var48;
      }

      val `next$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1890547544, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(detail);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = (java.lang.String)`it$ivx`;
      } else {
         val `it$iv`: Any = SnapshotStateKt.mutableStateOf$default(detail.getContinuation(), null, 2, null);
         `$composer`.updateRememberedValue(`it$iv`);
         var10000 = (java.lang.String)`it$iv`;
      }

      val `loadingMore$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1890550218, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$ivxx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changed(detail);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = (java.lang.String)`it$ivxx`;
      } else {
         val var56: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var56);
         var10000 = (java.lang.String)var56;
      }

      val var39: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      val `value$iv`: Any = `$composer`.rememberedValue();
      if (`value$iv` === Composer.Companion.getEmpty()) {
         val var60: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var60);
         var10000 = (java.lang.String)var60;
      } else {
         var10000 = (java.lang.String)`value$iv`;
      }

      val var27: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var41: Detail = if (DetailScreen$lambda$1$1(`next$delegate`).isEmpty())
         detail
         else
         new Detail(
            detail.getKind(),
            detail.getTitle(),
            detail.getSubtitle(),
            detail.getThumb(),
            detail.getRound(),
            detail.getDescription(),
            CollectionsKt.plus(detail.getSongs(), DetailScreen$lambda$1$1(`next$delegate`)),
            detail.getSections(),
            DetailScreen$lambda$1$4(`loadingMore$delegate`)
         );
      val var66: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var10001: LazyListState = ScreensKt.rememberPageScroll(`$route`, `$composer`, 0);
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, ComponentsKt.getDockPad(), 7, null);
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1890566038, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = `$composer`.changedInstance(var41) or `$composer`.changed(isSaved) or `$composer`.changed(var10000) or `$composer`.changed(
         var10000
      ) or `$composer`.changedInstance(`$route`) or `$composer`.changedInstance(`$player`) or `$composer`.changed(`$playing`) or `$composer`.changed(
         `loadingMore$delegate`
      ) or `$composer`.changed(var39) or `$composer`.changedInstance(var27) or (
         (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(detail)
      ) or `$composer`.changed(`next$delegate`) or `$composer`.changedInstance(`$nav`);
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivxxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10009 = `it$ivxxx`;
      } else {
         val var38: Function1 = DetailScreensKt::DetailScreen$lambda$1$9$0;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var38);
         var10009 = var38;
      }

      `$composer$iv` = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var66,
         var10001,
         var10002,
         var10003,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (androidx.compose.ui.Alignment.Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         (Function1)`$composer$iv`,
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

   return Unit.INSTANCE;
}

fun `DetailScreen$lambda$2`(`$route`: Route, `$playing`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   DetailScreen(`$route`, `$playing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SongCollection$lambda$0$0`(it: SongItem): java.util.List {
   return CollectionsKt.emptyList();
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1159350626, startOffset = 11129, endOffset = 11197)
fun `SongCollection$lambda$1$0$0$0$0`(`$posterButton`: Boolean, `$songs`: java.util.List, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1159350626,
            `$changed`,
            -1,
            "com.auralys.desktop.SongCollection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:218)"
         );
      }

      if (`$posterButton`) {
         `$composer`.startReplaceGroup(-1739420399);
         ComposerKt.sourceInformation(`$composer`, "218@11176L19");
         PosterEntryKt.PosterButton(`$songs`, null, `$composer`, 0, 2);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1912560740);
         `$composer`.endReplaceGroup();
      }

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
@FunctionKeyMeta(key = -2045070951, startOffset = 10879, endOffset = 11440)
fun `SongCollection$lambda$1$0$0`(
   `$title`: java.lang.String,
   `$songs`: java.util.List,
   `$note`: java.lang.String,
   `$headerAction`: Function2,
   `$posterButton`: Boolean,
   `$this$item`: LazyItemScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C216@10893L17,217@10923L507:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -2045070951, `$changed`, -1, "com.auralys.desktop.SongCollection.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:216)"
         );
      }

      ComponentsKt.PageHeader(`$title`, null, null, null, `$composer`, 0, 14);
      val var45: Modifier = PaddingKt.padding-qDBjuR0$default(
         Modifier.Companion as Modifier, ComponentsKt.getGutter(), 0.0F, ComponentsKt.getGutter(), Dp.constructor-impl((float)16), 2, null
      );
      val var47: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as Horizontal;
      val var48: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var47, var48, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$SongCollection_u24lambda_u241_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1983776692, "C218@11129L68,218@11110L87,219@11284L7,219@11214L127,220@11358L27,221@11402L14:DetailScreens.kt#31dvcs"
      );
      PlayButtons(
         `$songs`,
         ComposableLambdaKt.rememberComposableLambda(-1159350626, true, DetailScreensKt::SongCollection$lambda$1$0$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48,
         0
      );
      val var36: java.lang.String = "${`$songs`.size()} lagu • $`$note`";
      val var37: TextStyle = T.INSTANCE.getSmall();
      val `this_$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var42: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         var36,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)6), 0.0F, 0.0F, 0.0F, 14, null),
         (var42 as Skin).getMuted-0d7_KjU(),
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
         var37,
         `$composer`,
         48,
         0,
         131064
      );
      SpacerKt.Spacer(
         RowScope.weight$default(`$this$SongCollection_u24lambda_u241_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 0
      );
      `$headerAction`.invoke(`$composer`, 0);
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
@FunctionKeyMeta(key = 1742435252, startOffset = 11489, endOffset = 11521)
fun `SongCollection$lambda$1$0$1`(
   `$emptyTitle`: java.lang.String, `$emptyNote`: java.lang.String, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C225@11491L28:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1742435252, `$changed`, -1, "com.auralys.desktop.SongCollection.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:225)");
      }

      ScreensKt.Empty(`$emptyTitle`, `$emptyNote`, null, `$composer`, 0, 4);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SongCollection$lambda$1$0`(
   `$songs`: java.util.List,
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$headerAction`: Function2,
   `$posterButton`: Boolean,
   `$emptyTitle`: java.lang.String,
   `$emptyNote`: java.lang.String,
   `$player`: PlayerController,
   `$playing`: java.lang.String,
   `$extraMenu`: Function1,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-2045070951, true, DetailScreensKt::SongCollection$lambda$1$0$0) as Function3,
      3,
      null
   );
   if (`$songs`.isEmpty()) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(1742435252, true, DetailScreensKt::SongCollection$lambda$1$0$1) as Function3,
         3,
         null
      );
   } else {
      LazyListScope.stickyHeader$default(
         `$this$LazyColumn`, null, null, ComposableSingletons$DetailScreensKt.INSTANCE.getLambda$-1559055287$AuralysDesktop_app(), 3, null
      );
   }

   `$this$LazyColumn`.items(
      `$songs`.size(),
      null,
      new DetailScreensKt$SongCollection$lambda$1$0$$inlined$itemsIndexed$default$2(`$songs`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996,
         true,
         new DetailScreensKt$SongCollection$lambda$1$0$$inlined$itemsIndexed$default$3(`$songs`, `$player`, `$songs`, `$playing`, `$extraMenu`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

fun `SongCollection$lambda$2`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$songs`: java.util.List,
   `$playing`: java.lang.String,
   `$emptyTitle`: java.lang.String,
   `$emptyNote`: java.lang.String,
   `$extraMenu`: Function1,
   `$headerAction`: Function2,
   `$posterButton`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SongCollection(
      `$title`,
      `$note`,
      `$songs`,
      `$playing`,
      `$emptyTitle`,
      `$emptyNote`,
      `$extraMenu`,
      `$headerAction`,
      `$posterButton`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `LocalPlaylistScreen$lambda$1`(`$route`: Route.Local, `$playing`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LocalPlaylistScreen(`$route`, `$playing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1831704194, startOffset = 12666, endOffset = 12712)
fun `LocalPlaylistScreen$lambda$3$0$0$0$0$0$0$0`(`$playlist`: UserPlaylist, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(dismiss)250@12679L31:DetailScreens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1831704194,
            `$dirty`,
            -1,
            "com.auralys.desktop.LocalPlaylistScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:250)"
         );
      }

      RenameDialog(`$playlist`, dismiss, `$composer`, UserPlaylist.$stable or 112 and `$dirty` shl 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `LocalPlaylistScreen$lambda$3$0$0$0$0$0$0`(`$playlist`: UserPlaylist): Unit {
   Overlay.INSTANCE
      .showDialog(
         ComposableLambdaKt.composableLambdaInstance(1831704194, true, DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0$0$0$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
      );
   return Unit.INSTANCE;
}

fun `LocalPlaylistScreen$lambda$3$0$0$0$0$1$0$0$0$0$0`(`$playlist`: UserPlaylist, `$dismiss`: Function0, `$nav`: Nav): Unit {
   Store.INSTANCE.deletePlaylist(`$playlist`.getId());
   `$dismiss`.invoke();
   `$nav`.back();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 520944148, startOffset = 12976, endOffset = 13185)
fun `LocalPlaylistScreen$lambda$3$0$0$0$0$1$0$0$0`(`$dismiss`: Function0, `$playlist`: UserPlaylist, `$nav`: Nav, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C254@13010L22,255@13079L60,255@13065L90:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            520944148,
            `$changed`,
            -1,
            "com.auralys.desktop.LocalPlaylistScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:254)"
         );
      }

      WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Hapus";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1883844048, "CC(remember):DetailScreens.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$playlist`) or `$composer`.changed(`$dismiss`) or `$composer`.changedInstance(`$nav`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var14: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var14 = `it$iv`;
      } else {
         var14 = DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0$1$0$0$0$0$0;
         var10000 = "Hapus";
         `$composer`.updateRememberedValue(var14);
         var14 = var14;
      }

      val var5: Function0 = var14 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var5, null, null, false, false, true, `$composer`, 1572870, 60);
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
@FunctionKeyMeta(key = -1100585877, startOffset = 12829, endOffset = 13211)
fun `LocalPlaylistScreen$lambda$3$0$0$0$0$1$0$0`(`$playlist`: UserPlaylist, `$nav`: Nav, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(dismiss)253@12976L209,253@12870L315:DetailScreens.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1100585877,
            `$dirty`,
            -1,
            "com.auralys.desktop.LocalPlaylistScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:253)"
         );
      }

      OverlayKt.DialogFrame(
         "Hapus \"${`$playlist`.getName()}\"?",
         "Lagunya tidak ikut terhapus dari aplikasi, hanya daftarnya.",
         null,
         ComposableLambdaKt.rememberComposableLambda(520944148, true, DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0$1$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3120,
         4
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `LocalPlaylistScreen$lambda$3$0$0$0$0$1$0`(`$playlist`: UserPlaylist, `$nav`: Nav): Unit {
   Overlay.INSTANCE
      .showDialog(
         ComposableLambdaKt.composableLambdaInstance(-1100585877, true, DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0$1$0$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
      );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 589069192, startOffset = 12514, endOffset = 13285)
fun `LocalPlaylistScreen$lambda$3$0$0$0$0`(`$songs`: java.util.List, `$playlist`: UserPlaylist, `$nav`: Nav, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C249@12563L19,250@12645L69,250@12603L112,251@12784L449,258@13252L7,251@12736L531:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            589069192,
            `$changed`,
            -1,
            "com.auralys.desktop.LocalPlaylistScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:249)"
         );
      }

      PosterEntryKt.PosterButton(`$songs`, null, `$composer`, 0, 2);
      var var10000: ImageVector = EditKt.getEdit(Rounded.INSTANCE);
      var var10001: java.lang.String = "Ganti nama";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -840185299, "CC(remember):DetailScreens.kt#9igjgp");
      var `$changed$iv`: Boolean = `$composer`.changedInstance(`$playlist`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`$changed$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var15: Function0 = DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0$0$0;
         var10001 = "Ganti nama";
         `$composer`.updateRememberedValue(var15);
         var10002 = var15;
      }

      var `this_$iv`: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var10000, var10001, `this_$iv`, null, null, 0.0F, 0.0F, false, false, `$composer`, 48, 504);
      var10000 = DeleteKt.getDelete(Rounded.INSTANCE);
      var10001 = "Hapus playlist";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -840180471, "CC(remember):DetailScreens.kt#9igjgp");
      `$changed$iv` = `$composer`.changedInstance(`$playlist`) or `$composer`.changedInstance(`$nav`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`$changed$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var28: Function0 = DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0$1$0;
         var10001 = "Hapus playlist";
         `$composer`.updateRememberedValue(var28);
         var10002 = var28;
      }

      `this_$iv` = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var17: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      `it$iv` = `$composer`.consume(var17);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var10000, var10001, `this_$iv`, null, Color.box-impl((`it$iv` as Skin).getDanger-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 48, 488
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
@FunctionKeyMeta(key = -1857746329, startOffset = 12477, endOffset = 13299)
fun `LocalPlaylistScreen$lambda$3$0$0$0`(`$songs`: java.util.List, `$playlist`: UserPlaylist, `$nav`: Nav, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C248@12514L771,248@12495L790:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1857746329, `$changed`, -1, "com.auralys.desktop.LocalPlaylistScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:248)"
         );
      }

      PlayButtons(
         `$songs`,
         ComposableLambdaKt.rememberComposableLambda(589069192, true, DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48,
         0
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
@FunctionKeyMeta(key = -1190128102, startOffset = 12359, endOffset = 13309)
fun `LocalPlaylistScreen$lambda$3$0$0`(
   `$playlist`: UserPlaylist, `$songs`: java.util.List, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C247@12477L822,247@12373L926:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1190128102, `$changed`, -1, "com.auralys.desktop.LocalPlaylistScreen.<anonymous>.<anonymous>.<anonymous> (DetailScreens.kt:247)"
         );
      }

      val var10001: java.lang.String = `$playlist`.getName();
      val var10002: java.lang.String = "${`$songs`.size()} lagu";
      val var10003: SongItem = CollectionsKt.firstOrNull(`$songs`) as SongItem;
      Hero(
         "Playlist saya",
         var10001,
         var10002,
         if (var10003 != null) var10003.getThumbnail() else null,
         false,
         null,
         ComposableLambdaKt.rememberComposableLambda(-1857746329, true, DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         1794054
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `LocalPlaylistScreen$lambda$3$0`(
   `$songs`: java.util.List,
   `$playlist`: UserPlaylist,
   `$nav`: Nav,
   `$player`: PlayerController,
   `$playing`: java.lang.String,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-1190128102, true, DetailScreensKt::LocalPlaylistScreen$lambda$3$0$0) as Function3,
      3,
      null
   );
   if (`$songs`.isEmpty()) {
      LazyListScope.item$default(
         `$this$LazyColumn`, null, null, ComposableSingletons$DetailScreensKt.INSTANCE.getLambda$-1781617995$AuralysDesktop_app(), 3, null
      );
   } else {
      LazyListScope.stickyHeader$default(
         `$this$LazyColumn`, null, null, ComposableSingletons$DetailScreensKt.INSTANCE.getLambda$1184153802$AuralysDesktop_app(), 3, null
      );
   }

   `$this$LazyColumn`.items(
      `$songs`.size(),
      null,
      new DetailScreensKt$LocalPlaylistScreen$lambda$3$0$$inlined$itemsIndexed$default$2(`$songs`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996,
         true,
         new DetailScreensKt$LocalPlaylistScreen$lambda$3$0$$inlined$itemsIndexed$default$3(`$songs`, `$player`, `$songs`, `$playing`, `$playlist`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

fun `LocalPlaylistScreen$lambda$4`(`$route`: Route.Local, `$playing`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LocalPlaylistScreen(`$route`, `$playing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `RenameDialog$lambda$3$0`(`$playlist`: UserPlaylist, `$dismiss`: Function0, `$name$delegate`: MutableState): Unit {
   Store.INSTANCE.renamePlaylist(`$playlist`.getId(), RenameDialog$lambda$1(`$name$delegate`));
   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

fun `RenameDialog$lambda$4$0$0`(`$name$delegate`: MutableState, it: java.lang.String): Unit {
   RenameDialog$lambda$2(`$name$delegate`, it);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1335443631, startOffset = 14255, endOffset = 14368)
fun `RenameDialog$lambda$4`(`$save`: Function0, `$name$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C283@14276L13,283@14257L109:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1335443631, `$changed`, -1, "com.auralys.desktop.RenameDialog.<anonymous> (DetailScreens.kt:283)");
      }

      val var10000: java.lang.String = RenameDialog$lambda$1(`$name$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -833891428, "CC(remember):DetailScreens.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var13: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var13 = DetailScreensKt::RenameDialog$lambda$4$0$0;
         `$composer`.updateRememberedValue(var13);
         var13 = var13;
      } else {
         var13 = `it$iv`;
      }

      val var4: Function1 = var13 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysField-yKJFJhA(
         var10000,
         var4,
         "Nama playlist",
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         `$save`,
         null,
         null,
         true,
         false,
         0.0F,
         `$composer`,
         100666800,
         0,
         1744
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
@FunctionKeyMeta(key = 816151344, startOffset = 14370, endOffset = 14452)
fun `RenameDialog$lambda$5`(`$dismiss`: Function0, `$save`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C284@14380L22,285@14411L35:DetailScreens.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(816151344, `$changed`, -1, "com.auralys.desktop.RenameDialog.<anonymous> (DetailScreens.kt:284)");
      }

      WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      WidgetsKt.Pill("Simpan", `$save`, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `RenameDialog$lambda$6`(`$playlist`: UserPlaylist, `$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RenameDialog(`$playlist`, `$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$loadDetail`(route: Route, `$completion`: Continuation): Any {
   return loadDetail(route, `$completion`);
}

@JvmSynthetic
fun `access$DetailScreen$lambda$1$1`(`$extra$delegate`: MutableState): java.util.List {
   return DetailScreen$lambda$1$1(`$extra$delegate`);
}

@JvmSynthetic
fun `access$DetailScreen$lambda$1$2`(`$extra$delegate`: MutableState, var1: java.util.List) {
   DetailScreen$lambda$1$2(`$extra$delegate`, var1);
}

@JvmSynthetic
fun `access$DetailScreen$lambda$1$5`(`$next$delegate`: MutableState, var1: java.lang.String) {
   DetailScreen$lambda$1$5(`$next$delegate`, var1);
}

@JvmSynthetic
fun `access$DetailScreen$lambda$1$8`(`$loadingMore$delegate`: MutableState, var1: Boolean) {
   DetailScreen$lambda$1$8(`$loadingMore$delegate`, var1);
}
