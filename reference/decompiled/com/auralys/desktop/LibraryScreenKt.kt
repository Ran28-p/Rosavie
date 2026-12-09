
package com.auralys.desktop

import androidx.compose.animation.CrossfadeKt
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.FiniteAnimationSpec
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
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.rounded.QueueMusicKt
import androidx.compose.material.icons.rounded.DownloadKt
import androidx.compose.material.icons.rounded.FavoriteKt
import androidx.compose.material.icons.rounded.HistoryKt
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
import androidx.compose.runtime.IntState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.saveable.RememberSaveableKt
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.Route.Library
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.util.ArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension

private final val libraryTabs: List<String> = CollectionsKt.listOf(new java.lang.String[]{"Playlist", "Lagu", "Album", "Artis", "Unduhan"})

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2102872386, startOffset = 1835, endOffset = 3365)
public fun LibraryScreen(route: Library, playing: String?) {
   `$composer` = `$composer`.startRestartGroup(2102872386);
   ComposerKt.sourceInformation(`$composer`, "C(LibraryScreen)N(route,playing)43@1924L7,44@1971L57,44@1947L81,45@2033L1330:LibraryScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2102872386, `$dirty`, -1, "com.auralys.desktop.LibraryScreen (LibraryScreen.kt:42)");
      }

      val `tab$delegate`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(`tab$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val player: PlayerController = `$composer$iv` as PlayerController;
      val `modifier$iv`: Array<Any> = new Object[]{route};
      var var10000: Array<Any> = `modifier$iv`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2069229061, "CC(remember):LibraryScreen.kt#9igjgp");
      val var52: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(route);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var67: Any;
      if (!var52 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var67 = `$changed$iv`;
      } else {
         var67 = LibraryScreenKt::LibraryScreen$lambda$0$0;
         var10000 = `modifier$iv`;
         `$composer`.updateRememberedValue(var67);
         var67 = var67;
      }

      val var49: Function0 = var67 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var48: MutableIntState = RememberSaveableKt.rememberSaveable(var10000, var49, `$composer`, 0) as MutableIntState;
      val var50: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var57: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var57, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$LibraryScreen_u24lambda_u243`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 29668328, "C46@2074L376,52@2482L12,52@2459L83,53@2551L29,54@2701L656,54@2616L741:LibraryScreen.kt#31dvcs"
      );
      ComponentsKt.PageHeader(
         "Pustaka", null, null, ComposableSingletons$LibraryScreenKt.INSTANCE.getLambda$-1533214780$AuralysDesktop_app(), `$composer`, 3078, 6
      );
      val var64: java.util.List = libraryTabs;
      val var68: Int = LibraryScreen$lambda$1(var48);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 278063492, "CC(remember):LibraryScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var48);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var43: Function1 = LibraryScreenKt::LibraryScreen$lambda$3$0$0;
         `$composer`.updateRememberedValue(var43);
         var10002 = var43;
      }

      val `$this$dp$iv`: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Tabs(
         var64,
         var68,
         `$this$dp$iv`,
         PaddingKt.padding-VpY3zN4$default(
            Modifier.Companion as Modifier, Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)16)), 0.0F, 2, null
         ),
         `$composer`,
         0,
         0
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
      CrossfadeKt.Crossfade(
         LibraryScreen$lambda$1(var48),
         null,
         AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec,
         null,
         ComposableLambdaKt.rememberComposableLambda(-892082498, true, LibraryScreenKt::LibraryScreen$lambda$3$1, `$composer`, 54) as Function3,
         `$composer`,
         24960,
         10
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

   val var66: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var66 != null) {
      var66.updateScope(LibraryScreenKt::LibraryScreen$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1151190654, startOffset = 3387, endOffset = 4056)
private fun SongList(songs: List<SongItem>, playing: String?, player: PlayerController, emptyTitle: String, emptyNote: String) {
   `$composer` = `$composer`.startRestartGroup(-1151190654);
   ComposerKt.sourceInformation(`$composer`, "C(SongList)N(songs,playing,player,emptyTitle,emptyNote)68@3643L411,68@3512L542:LibraryScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(emptyTitle)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(emptyNote)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1151190654, `$dirty`, -1, "com.auralys.desktop.SongList (LibraryScreen.kt:67)");
      }

      val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var37: PaddingValues = PaddingKt.PaddingValues-a9UjIt4$default(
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1807352477, "CC(remember):LibraryScreen.kt#9igjgp");
      val var35: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(songs)) or (`$dirty` and 7168) == 2048 or (
            `$dirty` and '\ue000'
         )
         == 16384 or ((`$dirty` and 896) == 256 || (`$dirty` and 512) != 0 && `$composer`.changedInstance(player)) or (`$dirty` and 112) == 32;
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var35 && `it$iv` != Composer.Companion.getEmpty()) {
         var10009 = `it$iv`;
      } else {
         val var25: Function1 = LibraryScreenKt::SongList$lambda$0$0;
         var10001 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var25);
         var10009 = var25;
      }

      val var28: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var10000,
         (LazyListState)var10001,
         var37,
         var10003,
         (Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var28,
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

   val var36: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var36 != null) {
      var36.updateScope(LibraryScreenKt::SongList$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -55059027, startOffset = 4078, endOffset = 5504)
private fun PlaylistsTab() {
   `$composer` = `$composer`.startRestartGroup(-55059027);
   ComposerKt.sourceInformation(`$composer`, "C(PlaylistsTab)81@4122L7,82@4275L1227,82@4134L1368:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-55059027, `$changed`, -1, "com.auralys.desktop.PlaylistsTab (LibraryScreen.kt:80)");
      }

      val `this_$iv`: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `it$iv`: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `it$iv` as Nav;
      val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4(
         Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)8)),
         Dp.constructor-impl((float)8),
         Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)8)),
         ComponentsKt.getDockPad()
      );
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1372109864, "CC(remember):LibraryScreen.kt#9igjgp");
      val var29: Boolean = `$composer`.changedInstance(nav);
      `it$iv` = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var29 && `it$iv` != Composer.Companion.getEmpty()) {
         var10009 = `it$iv`;
      } else {
         val var20: Function1 = LibraryScreenKt::PlaylistsTab$lambda$0$0;
         var10001 = null;
         var10003 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var20);
         var10009 = var20;
      }

      val var23: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var10000,
         (LazyListState)var10001,
         var10002,
         var10003,
         (Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var23,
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

   val var41: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var41 != null) {
      var41.updateScope(LibraryScreenKt::PlaylistsTab$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1486112537, startOffset = 5526, endOffset = 6434)
private fun SavedGrid(kind: String, emptyTitle: String, emptyNote: String) {
   `$composer` = `$composer`.startRestartGroup(1486112537);
   ComposerKt.sourceInformation(`$composer`, "C(SavedGrid)N(kind,emptyTitle,emptyNote)102@5618L7,104@5826L606,104@5685L747:LibraryScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(kind)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(emptyTitle)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(emptyNote)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1486112537, `$dirty`, -1, "com.auralys.desktop.SavedGrid (LibraryScreen.kt:101)");
      }

      val items: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `$i$f$cache`: java.util.Collection = (java.util.Collection)`$composer`.consume(items);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `$i$f$cache` as Nav;
      val `$this$filter$iv`: java.lang.Iterable = Store.INSTANCE.getSaved() as java.lang.Iterable;
      `$i$f$cache` = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if ((var14 as SavedItem).getKind() == kind) {
            `$i$f$cache`.add(var14);
         }
      }

      val var28: java.util.List = `$i$f$cache` as java.util.List;
      val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var10001: Any = null;
      val var10002: PaddingValues = PaddingKt.PaddingValues-a9UjIt4(
         Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)8)),
         Dp.constructor-impl((float)8),
         Dp.constructor-impl(ComponentsKt.getGutter() - Dp.constructor-impl((float)8)),
         ComponentsKt.getDockPad()
      );
      var var10003: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2069951305, "CC(remember):LibraryScreen.kt#9igjgp");
      val var38: Boolean = `$composer`.changedInstance(var28) or (`$dirty` and 112) == 32 or (`$dirty` and 896) == 256 or (`$dirty` and 14) == 4 or `$composer`.changedInstance(
         nav
      );
      val var50: Any = `$composer`.rememberedValue();
      val var10009: Any;
      if (!var38 && var50 != Composer.Companion.getEmpty()) {
         var10009 = var50;
      } else {
         val var26: Function1 = LibraryScreenKt::SavedGrid$lambda$1$0;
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

      val var30: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var10000,
         (LazyListState)var10001,
         var10002,
         var10003,
         (Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var30,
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

   val var53: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var53 != null) {
      var53.updateScope(LibraryScreenKt::SavedGrid$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -70127517, startOffset = 6607, endOffset = 7509)
private fun LibCard(title: String, note: String, thumb: String?, icon: ImageVector, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-70127517);
   ComposerKt.sourceInformation(`$composer`, "C(LibCard)N(title,note,thumb,icon,onClick)121@6767L7,122@6791L62,123@6858L649:LibraryScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(note)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(thumb)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(icon)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-70127517, `$dirty`, -1, "com.auralys.desktop.LibCard (LibraryScreen.kt:120)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var77: Modifier = PaddingKt.padding-3ABfNKs(
         SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)176), Dp.constructor-impl((float)232))
            .then(MotionKt.rememberTouch(onClick, false, 1.02F, 0.97F, null, `$composer`, 3456 or 14 and `$dirty` shr 12, 18).getModifier()),
         Dp.constructor-impl((float)8)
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LibCard_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1679433739, "C131@7316L30,132@7355L76,133@7440L61:LibraryScreen.kt#31dvcs");
      if (thumb != null) {
         `$composer`.startReplaceGroup(1679437117);
         ComposerKt.sourceInformation(`$composer`, "125@6991L20");
         ComponentsKt.Cover-y0ezcJw(thumb, Dp.constructor-impl((float)160), null, false, null, false, `$composer`, 48 or 14 and `$dirty` shr 6, 60);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1679494033);
         ComposerKt.sourceInformation(`$composer`, "127@7041L256");
         val var85: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)160)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
            ),
            skin.getSheetAlt-0d7_KjU(),
            null,
            2,
            null
         );
         val var91: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var91, false);
         val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var85);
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
         val `$this$LibCard_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1175804060, "C128@7215L68:LibraryScreen.kt#31dvcs");
         IconKt.Icon-ww6aTOc(
            icon,
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)48)),
            skin.getMuted-0d7_KjU(),
            `$composer`,
            432 or 14 and `$dirty` shr 9,
            0
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         title,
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
         14 and `$dirty`,
         24960,
         110590
      );
      TextKt.Text-Nvy7gAk(
         note,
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
         1,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         14 and `$dirty` shr 3,
         24576,
         114682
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

   val var99: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var99 != null) {
      var99.updateScope(LibraryScreenKt::LibCard$lambda$1);
   }
}

fun `LibraryScreen$lambda$1`(`$tab$delegate`: MutableIntState): Int {
   return (`$tab$delegate` as IntState).getIntValue();
}

fun `LibraryScreen$lambda$2`(`$tab$delegate`: MutableIntState, var1: Int) {
   `$tab$delegate`.setIntValue(var1);
}

fun `LibraryScreen$lambda$0$0`(`$route`: Route.Library): MutableIntState {
   return SnapshotIntStateKt.mutableIntStateOf(`$route`.getTab());
}

fun `LibraryScreen$lambda$3$0$0`(`$tab$delegate`: MutableIntState, it: Int): Unit {
   LibraryScreen$lambda$2(`$tab$delegate`, it);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -892082498, startOffset = 2701, endOffset = 3357)
fun `LibraryScreen$lambda$3$1`(`$playing`: java.lang.String, `$player`: PlayerController, current: Int, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(current):LibraryScreen.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(current)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-892082498, `$dirty`, -1, "com.auralys.desktop.LibraryScreen.<anonymous>.<anonymous> (LibraryScreen.kt:55)");
      }

      label59: {
         var `destination$iv$iv`: java.util.Collection;
         val var11: java.util.Iterator;
         switch (current) {
            case 0:
               `$composer`.startReplaceGroup(1702180652);
               ComposerKt.sourceInformation(`$composer`, "56@2764L14");
               PlaylistsTab(`$composer`, 0);
               `$composer`.endReplaceGroup();
               break label59;
            case 1: {
               `$composer`.startReplaceGroup(1702181920);
               ComposerKt.sourceInformation(`$composer`, "57@2800L130");
               val var16: java.lang.Iterable = Store.INSTANCE.getLiked() as java.lang.Iterable;
               `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10));

               for (Object item$iv$iv : $this$map$iv) {
                  `destination$iv$iv`.add(StoreKt.toSong(var21 as SavedSong));
               }

               SongList(
                  `destination$iv$iv` as MutableList<SongItem>,
                  `$playing`,
                  `$player`,
                  "Belum ada lagu yang kamu suka",
                  "Tekan ikon hati pada lagu mana pun.",
                  `$composer`,
                  27648 or PlayerController.$stable shl 6
               );
               `$composer`.endReplaceGroup();
               break label59;
            }
            case 2:
               `$composer`.startReplaceGroup(1702186741);
               ComposerKt.sourceInformation(`$composer`, "58@2952L87");
               SavedGrid("album", "Belum ada album tersimpan", "Buka sebuah album lalu tekan Simpan.", `$composer`, 438);
               `$composer`.endReplaceGroup();
               break label59;
            case 3:
               `$composer`.startReplaceGroup(1702190231);
               ComposerKt.sourceInformation(`$composer`, "59@3061L89");
               SavedGrid("artist", "Belum ada artis tersimpan", "Buka halaman artis lalu tekan Simpan.", `$composer`, 438);
               `$composer`.endReplaceGroup();
               break label59;
            default: {
               `$composer`.startReplaceGroup(1702193948);
               ComposerKt.sourceInformation(`$composer`, "60@3175L158");
               val `$this$map$iv`: java.lang.Iterable = Store.INSTANCE.getDownloads() as java.lang.Iterable;
               `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));
               var11 = `$this$map$iv`.iterator();
            }
         }

         while (var11.hasNext()) {
            `destination$iv$iv`.add(StoreKt.toSong((var11.next() as DownloadEntry).getSong()));
         }

         SongList(
            `destination$iv$iv` as MutableList<SongItem>,
            `$playing`,
            `$player`,
            "Belum ada unduhan",
            "Pilih ⋯ pada lagu lalu Unduh. Lagunya bisa diputar tanpa internet.",
            `$composer`,
            27648 or PlayerController.$stable shl 6
         );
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

fun `LibraryScreen$lambda$4`(`$route`: Route.Library, `$playing`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LibraryScreen(`$route`, `$playing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1146207949, startOffset = 3658, endOffset = 3793)
fun `SongList$lambda$0$0$0`(`$songs`: java.util.List, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1146207949, `$changed`, -1, "com.auralys.desktop.SongList.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:70)");
      }

      if (!`$songs`.isEmpty()) {
         `$composer`.startReplaceGroup(1994212516);
         ComposerKt.sourceInformation(`$composer`, "70@3696L87");
         val var34: Modifier = PaddingKt.padding-qDBjuR0$default(
            Modifier.Companion as Modifier, Dp.constructor-impl((float)12), Dp.constructor-impl((float)4), 0.0F, Dp.constructor-impl((float)12), 4, null
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 6 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var34);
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
         val `$changedx`: Int = 6 or 112 and 6 shr 6;
         val `$this$SongList_u24lambda_u240_u240_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 613395493, "C70@3763L18:LibraryScreen.kt#31dvcs");
         DetailScreensKt.PlayButtons(`$songs`, null, `$composer`, 0, 2);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1691129461);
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
@FunctionKeyMeta(key = -775981486, startOffset = 3828, endOffset = 3860)
fun `SongList$lambda$0$0$1`(
   `$emptyTitle`: java.lang.String, `$emptyNote`: java.lang.String, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C72@3830L28:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-775981486, `$changed`, -1, "com.auralys.desktop.SongList.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:72)");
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

fun `SongList$lambda$0$0`(
   `$songs`: java.util.List,
   `$emptyTitle`: java.lang.String,
   `$emptyNote`: java.lang.String,
   `$player`: PlayerController,
   `$playing`: java.lang.String,
   `$this$LazyColumn`: LazyListScope
): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(1146207949, true, LibraryScreenKt::SongList$lambda$0$0$0) as Function3,
      3,
      null
   );
   if (`$songs`.isEmpty()) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-775981486, true, LibraryScreenKt::SongList$lambda$0$0$1) as Function3,
         3,
         null
      );
   } else {
      LazyListScope.stickyHeader$default(
         `$this$LazyColumn`, null, null, ComposableSingletons$LibraryScreenKt.INSTANCE.getLambda$-672385507$AuralysDesktop_app(), 3, null
      );
   }

   `$this$LazyColumn`.items(
      `$songs`.size(),
      null,
      new LibraryScreenKt$SongList$lambda$0$0$$inlined$itemsIndexed$default$2(`$songs`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996, true, new LibraryScreenKt$SongList$lambda$0$0$$inlined$itemsIndexed$default$3(`$songs`, `$player`, `$songs`, `$playing`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

fun `SongList$lambda$1`(
   `$songs`: java.util.List,
   `$playing`: java.lang.String,
   `$player`: PlayerController,
   `$emptyTitle`: java.lang.String,
   `$emptyNote`: java.lang.String,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SongList(`$songs`, `$playing`, `$player`, `$emptyTitle`, `$emptyNote`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$0$0$0$0$0$0`(`$nav`: Nav): Unit {
   `$nav`.push(Route.Liked.INSTANCE);
   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$0$0$0$0$1$0`(`$nav`: Nav): Unit {
   `$nav`.push(Route.History.INSTANCE);
   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$0$0$0$0$2$0`(`$nav`: Nav): Unit {
   `$nav`.push(Route.Downloads.INSTANCE);
   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$0$0$0$0$3$0$0`(`$nav`: Nav, `$p`: UserPlaylist): Unit {
   `$nav`.push(new Route.Local(`$p`.getId()));
   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$0$0$0$0$5$0$0`(`$nav`: Nav, `$s`: SavedItem): Unit {
   `$nav`.push(new Route.Playlist(`$s`.getId()));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1716730637, startOffset = 4414, endOffset = 5359)
fun `PlaylistsTab$lambda$0$0$0$0`(`$nav`: Nav, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C85@4537L25,85@4432L130,86@4701L27,86@4579L149,87@4864L29,87@4745L148,*92@5293L34,92@5216L111:LibraryScreen.kt#31dvcs"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1716730637, `$changed`, -1, "com.auralys.desktop.PlaylistsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:85)"
         );
      }

      var var10000: java.lang.String = "Disukai";
      var var10001: java.lang.String = "${Store.INSTANCE.getLiked().size()} lagu";
      var var10002: SavedSong = CollectionsKt.firstOrNull(Store.INSTANCE.getLiked() as java.util.List) as SavedSong;
      val var88: java.lang.String = if (var10002 != null) var10002.getThumb() else null;
      var var10003: ImageVector = FavoriteKt.getFavorite(Rounded.INSTANCE);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -510696532, "CC(remember):LibraryScreen.kt#9igjgp");
      var `$this$filterTo$iv$iv`: Boolean = `$composer`.changedInstance(`$nav`);
      var s: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (!`$this$filterTo$iv$iv` && s != Composer.Companion.getEmpty()) {
         var10004 = s;
      } else {
         val var27: Function0 = LibraryScreenKt::PlaylistsTab$lambda$0$0$0$0$0$0;
         var10000 = "Disukai";
         `$composer`.updateRememberedValue(var27);
         var10004 = var27;
      }

      var `$this$forEach$iv`: Function0 = var10004 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LibCard(var10000, var10001, var88, var10003, `$this$forEach$iv`, `$composer`, 6);
      var10000 = "Terakhir diputar";
      var10001 = "${Store.recentSongs$default(Store.INSTANCE, 0, 1, null).size()} lagu";
      val var89: PlayEvent = CollectionsKt.firstOrNull(Store.INSTANCE.getEvents() as java.util.List) as PlayEvent;
      val var90: java.lang.String = if (var89 != null) var89.getThumb() else null;
      var10003 = HistoryKt.getHistory(Rounded.INSTANCE);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -510691282, "CC(remember):LibraryScreen.kt#9igjgp");
      `$this$filterTo$iv$iv` = `$composer`.changedInstance(`$nav`);
      s = `$composer`.rememberedValue();
      if (!`$this$filterTo$iv$iv` && s != Composer.Companion.getEmpty()) {
         var10004 = s;
      } else {
         val var78: Function0 = LibraryScreenKt::PlaylistsTab$lambda$0$0$0$0$1$0;
         var10000 = "Terakhir diputar";
         `$composer`.updateRememberedValue(var78);
         var10004 = var78;
      }

      label102: {
         `$this$forEach$iv` = var10004 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         LibCard(var10000, var10001, var90, var10003, `$this$forEach$iv`, `$composer`, 6);
         var10000 = "Unduhan";
         var10001 = "${Store.INSTANCE.getDownloads().size()} lagu";
         val var91: DownloadEntry = CollectionsKt.firstOrNull(Store.INSTANCE.getDownloads() as java.util.List) as DownloadEntry;
         if (var91 != null) {
            var10002 = var91.getSong();
            if (var10002 != null) {
               var93 = var10002.getThumb();
               break label102;
            }
         }

         var93 = null;
      }

      var10003 = DownloadKt.getDownload(Rounded.INSTANCE);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -510686064, "CC(remember):LibraryScreen.kt#9igjgp");
      `$this$filterTo$iv$iv` = `$composer`.changedInstance(`$nav`);
      s = `$composer`.rememberedValue();
      if (!`$this$filterTo$iv$iv` && s != Composer.Companion.getEmpty()) {
         var10004 = s;
      } else {
         val var79: Function0 = LibraryScreenKt::PlaylistsTab$lambda$0$0$0$0$2$0;
         var10000 = "Unduhan";
         `$composer`.updateRememberedValue(var79);
         var10004 = var79;
      }

      `$this$forEach$iv` = var10004 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LibCard(var10000, var10001, var93, var10003, `$this$forEach$iv`, `$composer`, 6);
      `$composer`.startReplaceGroup(-510683916);
      ComposerKt.sourceInformation(`$composer`, "*89@5070L31,89@4961L140");

      for (Object element$iv : var30) {
         s = var41 as UserPlaylist;
         var10000 = (var41 as UserPlaylist).getName();
         var10001 = "${(var41 as UserPlaylist).getSongs().size()} lagu";
         var10002 = CollectionsKt.firstOrNull(((UserPlaylist)s).getSongs()) as SavedSong;
         val var95: java.lang.String = if (var10002 != null) var10002.getThumb() else null;
         var10003 = QueueMusicKt.getQueueMusic(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1913718506, "CC(remember):LibraryScreen.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$nav`) or `$composer`.changedInstance(s);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10004 = `it$ivx`;
         } else {
            val var20: Function0 = LibraryScreenKt::PlaylistsTab$lambda$0$0$0$0$3$0$0;
            `$composer`.updateRememberedValue(var20);
            var10004 = var20;
         }

         val var22: Function0 = var10004 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         LibCard(var10000, var10001, var95, var10003, var22, `$composer`, 0);
      }

      `$composer`.endReplaceGroup();
      val var31: java.lang.Iterable = Store.INSTANCE.getSaved() as java.lang.Iterable;
      val var42: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if ((var56 as SavedItem).getKind() == "playlist") {
            var42.add(var56);
         }
      }

      for (Object element$iv : var32) {
         s = var43 as SavedItem;
         var10000 = (var43 as SavedItem).getTitle();
         var10001 = "Playlist";
         val var96: java.lang.String = ((SavedItem)s).getThumb();
         var10003 = QueueMusicKt.getQueueMusic(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1236841541, "CC(remember):LibraryScreen.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$nav`) or `$composer`.changedInstance(s);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10004 = `it$ivx`;
         } else {
            val var68: Function0 = LibraryScreenKt::PlaylistsTab$lambda$0$0$0$0$5$0$0;
            var10001 = "Playlist";
            `$composer`.updateRememberedValue(var68);
            var10004 = var68;
         }

         val var69: Function0 = var10004 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         LibCard(var10000, var10001, var96, var10003, var69, `$composer`, 48);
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
@FunctionKeyMeta(key = 1158472504, startOffset = 4290, endOffset = 5369)
fun `PlaylistsTab$lambda$0$0$0`(`$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C84@4414L945,84@4304L1055:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1158472504, `$changed`, -1, "com.auralys.desktop.PlaylistsTab.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:84)");
      }

      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2)) as androidx.compose.foundation.layout.Arrangement.Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(-1716730637, true, LibraryScreenKt::PlaylistsTab$lambda$0$0$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$0$0`(`$nav`: Nav, `$this$LazyColumn`: LazyListScope): Unit {
   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(1158472504, true, LibraryScreenKt::PlaylistsTab$lambda$0$0$0) as Function3,
      3,
      null
   );
   if (Store.INSTANCE.getPlaylists().isEmpty()) {
      LazyListScope.item$default(
         `$this$LazyColumn`, null, null, ComposableSingletons$LibraryScreenKt.INSTANCE.getLambda$-305252739$AuralysDesktop_app(), 3, null
      );
   }

   return Unit.INSTANCE;
}

fun `PlaylistsTab$lambda$1`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PlaylistsTab(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -763320247, startOffset = 5862, endOffset = 5894)
fun `SavedGrid$lambda$1$0$0`(
   `$emptyTitle`: java.lang.String, `$emptyNote`: java.lang.String, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C105@5864L28:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-763320247, `$changed`, -1, "com.auralys.desktop.SavedGrid.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:105)");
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

fun `SavedGrid$lambda$1$0$1$0$0$0$0`(`$nav`: Nav, `$yt`: YTItem): Unit {
   Nav.open$default(`$nav`, `$yt`, null, 2, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 621679763, startOffset = 6032, endOffset = 6416)
fun `SavedGrid$lambda$1$0$1$0`(
   `$items`: java.util.List, `$kind`: java.lang.String, `$nav`: Nav, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*111@6356L16,111@6343L41:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            621679763, `$changed`, -1, "com.auralys.desktop.SavedGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:108)"
         );
      }

      val `$this$forEachIndexed$iv`: java.lang.Iterable = `$items`;
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var11: Int = `index$iv`++;
         if (var11 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val s: SavedItem = `item$iv` as SavedItem;
         val var25: YTItem;
         if (`$kind` == "artist") {
            var25 = (new ArtistItem(s.getId(), s.getTitle(), s.getThumb(), null, null, null, null, false, 128, null)) as YTItem;
         } else {
            val var26: AlbumItem = new AlbumItem;
            val var10002: java.lang.String = s.getId();
            val var10003: java.lang.String = s.getId();
            val var10004: java.lang.String = s.getId();
            val var10005: java.lang.String = s.getTitle();
            var var10008: java.lang.String = s.getThumb();
            if (var10008 == null) {
               var10008 = "";
            }

            var26./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, null, null, var10008, false, 128, null);
            var25 = var26 as YTItem;
         }

         var var27: YTItem = var25;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1824367504, "CC(remember):LibraryScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$nav`) or `$composer`.changedInstance(var25);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var28: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var28 = `it$iv`;
         } else {
            var28 = LibraryScreenKt::SavedGrid$lambda$1$0$1$0$0$0$0;
            var27 = var25;
            `$composer`.updateRememberedValue(var28);
            var28 = var28;
         }

         val var24: Function0 = var28 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComponentsKt.ItemCard--jt2gSs(var27, var24, var11, 0.0F, `$composer`, 0, 8);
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
@FunctionKeyMeta(key = -1182816018, startOffset = 5908, endOffset = 6426)
fun `SavedGrid$lambda$1$0$1`(
   `$items`: java.util.List, `$kind`: java.lang.String, `$nav`: Nav, `$this$item`: LazyItemScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C107@6032L384,107@5922L494:LibraryScreen.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1182816018, `$changed`, -1, "com.auralys.desktop.SavedGrid.<anonymous>.<anonymous>.<anonymous> (LibraryScreen.kt:107)");
      }

      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2)) as androidx.compose.foundation.layout.Arrangement.Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(621679763, true, LibraryScreenKt::SavedGrid$lambda$1$0$1$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SavedGrid$lambda$1$0`(
   `$items`: java.util.List,
   `$emptyTitle`: java.lang.String,
   `$emptyNote`: java.lang.String,
   `$kind`: java.lang.String,
   `$nav`: Nav,
   `$this$LazyColumn`: LazyListScope
): Unit {
   if (`$items`.isEmpty()) {
      LazyListScope.item$default(
         `$this$LazyColumn`,
         null,
         null,
         ComposableLambdaKt.composableLambdaInstance(-763320247, true, LibraryScreenKt::SavedGrid$lambda$1$0$0) as Function3,
         3,
         null
      );
   }

   LazyListScope.item$default(
      `$this$LazyColumn`,
      null,
      null,
      ComposableLambdaKt.composableLambdaInstance(-1182816018, true, LibraryScreenKt::SavedGrid$lambda$1$0$1) as Function3,
      3,
      null
   );
   return Unit.INSTANCE;
}

fun `SavedGrid$lambda$2`(
   `$kind`: java.lang.String, `$emptyTitle`: java.lang.String, `$emptyNote`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   SavedGrid(`$kind`, `$emptyTitle`, `$emptyNote`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LibCard$lambda$1`(
   `$title`: java.lang.String,
   `$note`: java.lang.String,
   `$thumb`: java.lang.String,
   `$icon`: ImageVector,
   `$onClick`: Function0,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   LibCard(`$title`, `$note`, `$thumb`, `$icon`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
