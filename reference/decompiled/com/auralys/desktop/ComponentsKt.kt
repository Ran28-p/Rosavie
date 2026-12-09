
package com.auralys.desktop

import androidx.compose.animation.SingleValueAnimationKt
import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.rounded.QueueMusicKt
import androidx.compose.material.icons.rounded.AddKt
import androidx.compose.material.icons.rounded.AlbumKt
import androidx.compose.material.icons.rounded.DeleteKt
import androidx.compose.material.icons.rounded.DownloadDoneKt
import androidx.compose.material.icons.rounded.DownloadKt
import androidx.compose.material.icons.rounded.FavoriteBorderKt
import androidx.compose.material.icons.rounded.FavoriteKt
import androidx.compose.material.icons.rounded.LinkKt
import androidx.compose.material.icons.rounded.MoreHorizKt
import androidx.compose.material.icons.rounded.MusicNoteKt
import androidx.compose.material.icons.rounded.PersonKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.PlaylistAddKt
import androidx.compose.material.icons.rounded.SkipNextKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.ProgressIndicatorKt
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
import androidx.compose.runtime.ProvidableCompositionLocal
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import coil3.compose.SingletonAsyncImageKt
import com.metrolist.innertube.models.Album
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.EpisodeItem
import com.metrolist.innertube.models.PlaylistItem
import com.metrolist.innertube.models.PodcastItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.lang.runtime.SwitchBootstraps
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

public final val DockPad: Dp
public final val Gutter: Dp
public final val LocalWideRows: ProvidableCompositionLocal<Boolean> =
   CompositionLocalKt.compositionLocalOf$default(null, ComponentsKt::LocalWideRows$lambda$0, 1, null)
   public final val LocalPageWidth: ProvidableCompositionLocal<Dp> =
   CompositionLocalKt.compositionLocalOf$default(null, ComponentsKt::LocalPageWidth$lambda$0, 1, null)
   private final val sizeSuffix: Regex = new Regex("=(w\\d+-h\\d+|s\\d+)")
private final val AlbumColumn: Dp
private float DockPad = Dp.constructor-impl((float)112);
private float Gutter = Dp.constructor-impl((float)32);
private float AlbumColumn = Dp.constructor-impl((float)200);

public fun sized(url: String?, px: Int): String? {
   return if (url != null) sizeSuffix.replace(url, if (StringsKt.contains$default(url, "=w", false, 2, null)) "=w$px-h$px" else "=s$px") else null;
}

public fun formatTime(ms: Long): String {
   val total: Long = RangesKt.coerceAtLeast(ms / (long)1000, 0L);
   val var5: Array<Any> = new Object[]{total / (long)60, total % (long)60};
   val var10000: java.lang.String = java.lang.String.format("%d:%02d", Arrays.copyOf(var5, var5.length));
   return var10000;
}

public fun artistsOf(song: SongItem): String {
   return CollectionsKt.joinToString$default(song.getArtists(), ", ", null, null, 0, null, ComponentsKt::artistsOf$lambda$0, 30, null);
}

public fun subtitleOf(item: YTItem): String {
   var var10000: java.lang.String;
   switch (SwitchBootstraps.typeSwitch<"typeSwitch",SongItem,AlbumItem,PlaylistItem,ArtistItem,PodcastItem,EpisodeItem>(item, 0)) {
      case 0:
         var10000 = artistsOf(item as SongItem);
         break;
      case 1:
         val var4: Array<java.lang.String> = new java.lang.String[]{"Album", null, null};
         val var7: java.util.List = (item as AlbumItem).getArtists();
         var4[1] = if (var7 != null) CollectionsKt.joinToString$default(var7, ", ", null, null, 0, null, ComponentsKt::subtitleOf$lambda$0, 30, null) else null;
         val var8: Int = (item as AlbumItem).getYear();
         var4[2] = if (var8 != null) java.lang.String.valueOf(var8.intValue()) else null;
         var10000 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var4), " • ", null, null, 0, null, null, 62, null);
         break;
      case 2:
         val var3: Array<java.lang.String> = new java.lang.String[]{"Playlist", null, null};
         val var6: Artist = (item as PlaylistItem).getAuthor();
         var3[1] = if (var6 != null) var6.getName() else null;
         var3[2] = (item as PlaylistItem).getSongCountText();
         var10000 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var3), " • ", null, null, 0, null, null, 62, null);
         break;
      case 3:
         var10000 = "Artis";
         break;
      case 4:
         val var2: Array<java.lang.String> = new java.lang.String[]{"Podcast", null};
         val var5: Artist = (item as PodcastItem).getAuthor();
         var2[1] = if (var5 != null) var5.getName() else null;
         var10000 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var2), " • ", null, null, 0, null, null, 62, null);
         break;
      case 5:
         val var1: Array<java.lang.String> = new java.lang.String[2];
         val var10002: Artist = (item as EpisodeItem).getAuthor();
         var1[0] = if (var10002 != null) var10002.getName() else null;
         var1[1] = (item as EpisodeItem).getPublishDateText();
         var10000 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(var1), " • ", null, null, 0, null, null, 62, null);
         break;
      default:
         throw new NoWhenBranchMatchedException();
   }

   return var10000;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1600618405, startOffset = 5516, endOffset = 6801)
public fun Cover(url: String?, size: Dp, modifier: Modifier = ..., round: Boolean = ..., radius: Dp? = ..., lifted: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(-1600618405);
   ComposerKt.sourceInformation(
      `$composer`, "C(Cover)N(url,size:c#ui.unit.Dp,modifier,round,radius:c#ui.unit.Dp,lifted)122@5704L7,125@5925L874:Components.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(url)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 32 else 16;
   }

   if ((var8 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((var8 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(round)) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(radius)) 16384 else 8192;
   }

   if ((var8 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(lifted)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 4) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var8 and 8) != 0) {
         round = false;
      }

      if ((var8 and 16) != 0) {
         radius = null;
      }

      if ((var8 and 32) != 0) {
         lifted = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1600618405, `$dirty`, -1, "com.auralys.desktop.Cover (Components.kt:121)");
      }

      val r: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.consume(r);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `propagateMinConstraints$iv` as Skin;
      val var52: RoundedCornerShape = if (round)
         RoundedCornerShapeKt.getCircleShape()
         else
         RoundedCornerShapeKt.RoundedCornerShape-0680j_4(
            Dp.constructor-impl(
               (
                     if (radius != null)
                        radius.unbox-impl()
                        else
                        (
                           if (Dp.compareTo-0680j_4(size, Dp.constructor-impl((float)64)) <= 0)
                              Dp.constructor-impl((float)8)
                              else
                              (
                                 if (Dp.compareTo-0680j_4(size, Dp.constructor-impl((float)200)) <= 0)
                                    Dp.constructor-impl((float)12)
                                    else
                                    Dp.constructor-impl((float)16)
                              )
                        )
                  )
                  * ExtraRules.INSTANCE.cornerScale(Store.INSTANCE.getSettings().getCornerStyle())
            )
         );
      val var61: Modifier = BorderKt.border-xT4_qwU(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-3ABfNKs(modifier, size)
                  .then(
                     if (lifted)
                        SurfacesKt.softShadow-egsonGA(
                           Modifier.Companion as Modifier,
                           Dp.constructor-impl((float)14),
                           var52 as Shape,
                           Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (skin.getDark()) 0.4F else 0.08F, 0.0F, 0.0F, 0.0F, 14, null),
                           Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (skin.getDark()) 0.5F else 0.18F, 0.0F, 0.0F, 0.0F, 14, null)
                        )
                        else
                        Modifier.Companion as Modifier
                  ),
               var52 as Shape
            ),
            skin.getSheetAlt-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)0.7),
         skin.getHairline-0d7_KjU(),
         var52 as Shape
      );
      val var69: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var69, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var61);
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
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$Cover_y0ezcJw_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1075315098, "C134@6369L90:Components.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         MusicNoteKt.getMusicNote(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(size / (float)3)),
         skin.getFaint-0d7_KjU(),
         `$composer`,
         48,
         0
      );
      if (url != null) {
         `$composer`.startReplaceGroup(1075439717);
         ComposerKt.sourceInformation(`$composer`, "136@6499L284");
         SingletonAsyncImageKt.AsyncImage-10Xjiaw(
            sized(url, RangesKt.coerceAtLeast((int)(size * (if (Quality.INSTANCE.getLevel() == 2) 1.25F else 2.0F)), 96)),
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, size),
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
         `$composer`.startReplaceGroup(1075722561);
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

   val var76: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var76 != null) {
      var76.updateScope(ComponentsKt::Cover_y0ezcJw$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 2051525094, startOffset = 7018, endOffset = 7624)
public fun PageHeader(title: String, modifier: Modifier = ..., subtitle: String? = ..., trailing: (() -> Unit)? = ...) {
   `$composer` = `$composer`.startRestartGroup(2051525094);
   ComposerKt.sourceInformation(`$composer`, "C(PageHeader)N(title,modifier,subtitle,trailing)151@7176L7,152@7188L434:Components.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var6 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(subtitle)) 256 else 128;
   }

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(trailing)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var6 and 4) != 0) {
         subtitle = null;
      }

      if ((var6 and 8) != 0) {
         trailing = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2051525094, `$dirty`, -1, "com.auralys.desktop.PageHeader (Components.kt:150)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var72: Modifier = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null);
      val var75: Float = Gutter;
      val var73: Modifier = PaddingKt.padding-qDBjuR0(var72, Gutter, Dp.constructor-impl((float)8), var75, Dp.constructor-impl((float)14));
      val var76: Vertical = Alignment.Companion.getBottom();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var83: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var76, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var73);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var83, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$PageHeader_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -261020996, "C153@7331L258:Components.kt#31dvcs");
      val `modifier$ivx`: Modifier = RowScope.weight$default(`$this$PageHeader_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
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
      val `$this$PageHeader_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -790266379, "C154@7373L79:Components.kt#31dvcs");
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
         T.INSTANCE.getHeadline(),
         `$composer`,
         14 and `$dirty`,
         24960,
         110590
      );
      if (subtitle != null) {
         `$composer`.startReplaceGroup(-790156826);
         ComposerKt.sourceInformation(`$composer`, "155@7487L92");
         TextKt.Text-Nvy7gAk(
            subtitle,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, 0.0F, 13, null),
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
         `$composer`.startReplaceGroup(-790068414);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (trailing == null) {
         `$composer`.startReplaceGroup(-260754801);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-839695438);
         ComposerKt.sourceInformation(`$composer`, "157@7608L8");
         trailing.invoke(`$composer`, 14 and `$dirty` shr 9);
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

   val var85: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var85 != null) {
      var85.updateScope(ComponentsKt::PageHeader$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 1812373867, startOffset = 7638, endOffset = 8017)
public fun SectionHeader(title: String, modifier: Modifier = ..., trailing: (() -> Unit)? = ...) {
   `$composer` = `$composer`.startRestartGroup(1812373867);
   ComposerKt.sourceInformation(`$composer`, "C(SectionHeader)N(title,modifier,trailing)163@7752L263:Components.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(title)) 4 else 2);
   }

   if ((var5 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(trailing)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var5 and 4) != 0) {
         trailing = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1812373867, `$dirty`, -1, "com.auralys.desktop.SectionHeader (Components.kt:162)");
      }

      val `modifier$iv`: Modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), Gutter, 0.0F, 2, null);
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$SectionHeader_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1693072807, "C164@7868L78,165@7955L27:Components.kt#31dvcs");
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
         T.INSTANCE.getSection(),
         `$composer`,
         14 and `$dirty`,
         24960,
         110590
      );
      SpacerKt.Spacer(RowScope.weight$default(`$this$SectionHeader_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 0);
      if (trailing == null) {
         `$composer`.startReplaceGroup(1693200618);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(331714039);
         ComposerKt.sourceInformation(`$composer`, "166@8001L8");
         trailing.invoke(`$composer`, 14 and `$dirty` shr 6);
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

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(ComponentsKt::SectionHeader$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1825396459, startOffset = 8258, endOffset = 9265)
public fun SongListHeader(modifier: Modifier = ..., numbered: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(1825396459);
   ComposerKt.sourceInformation(`$composer`, "C(SongListHeader)N(modifier,numbered)177@8361L7,178@8398L7,179@8441L23,179@8410L853:Components.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((var4 and 1) != 0) {
      `$dirty` = `$changed` or 6;
   } else if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(numbered)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 1) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var4 and 2) != 0) {
         numbered = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1825396459, `$dirty`, -1, "com.auralys.desktop.SongListHeader (Components.kt:176)");
      }

      val wide: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(wide);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val `modifier$iv`: CompositionLocal = LocalWideRows as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var72: Boolean = `$changed$iv` as java.lang.Boolean;
      val var73: Modifier = ShadeKt.occludingShade-RPmYEkk(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), skin.getBg-0d7_KjU(), `$composer`, 0);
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var73);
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
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SongListHeader_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1556356309, "C180@8476L705,188@9190L67:Components.kt#31dvcs");
      val var80: Modifier = PaddingKt.padding-VpY3zN4$default(
         SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)36)),
         Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var80);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$SongListHeader_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -668996116, "C182@8716L29,183@8758L82,185@8966L163,186@9142L29:Components.kt#31dvcs");
      if (numbered) {
         `$composer`.startReplaceGroup(-668997171);
         ComposerKt.sourceInformation(`$composer`, "181@8623L80");
         TextKt.Text-Nvy7gAk(
            "#",
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)36)),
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
            54,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-668920291);
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)54)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         "Judul",
         RowScope.weight$default(`$this$SongListHeader_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
         131064
      );
      if (var72) {
         `$composer`.startReplaceGroup(-668758781);
         ComposerKt.sourceInformation(`$composer`, "184@8863L90");
         TextKt.Text-Nvy7gAk(
            "Album",
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, AlbumColumn),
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
            54,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-668672291);
         `$composer`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         "Durasi",
         PaddingKt.padding-qDBjuR0$default(
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)60)), 0.0F, 0.0F, Dp.constructor-impl((float)8), 0.0F, 11, null
         ),
         skin.getFaint-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getLabel(),
         `$composer`,
         54,
         0,
         130040
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)68)), `$composer`, 6);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      BoxKt.Box(
         BackgroundKt.background-bw27NRU$default(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)1)),
            skin.getHairline-0d7_KjU(),
            null,
            2,
            null
         ),
         `$composer`,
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

   val var109: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var109 != null) {
      var109.updateScope(ComponentsKt::SongListHeader$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1715279570, startOffset = 9279, endOffset = 13196)
public fun SongRow(
   song: SongItem,
   onClick: () -> Unit,
   modifier: Modifier = ...,
   number: Int? = ...,
   active: Boolean = ...,
   extraMenu: List<MenuEntry?> = ...,
   index: Int = ...
) {
   `$composer` = `$composer`.startRestartGroup(-1715279570);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SongRow)N(song,onClick,modifier,number,active,extraMenu,index)203@9600L7,204@9631L7,205@9668L7,206@9705L7,209@9923L82,209@9865L141,212@10114L3080:Components.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(song)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var9 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((var9 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(number)) 2048 else 1024;
   }

   if ((var9 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(active)) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if ((if ((`$changed` and 262144) == 0) `$composer`.changed(extraMenu) else `$composer`.changedInstance(extraMenu))) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var9 and 4) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var9 and 8) != 0) {
         number = null;
      }

      if ((var9 and 16) != 0) {
         active = false;
      }

      if ((var9 and 32) != 0) {
         extraMenu = CollectionsKt.emptyList();
      }

      if ((var9 and 64) != 0) {
         index = 0;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1715279570, `$dirty`, -1, "com.auralys.desktop.SongRow (Components.kt:202)");
      }

      val nav: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var shape: RoundedCornerShape = (RoundedCornerShape)`$composer`.consume(nav);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = shape as Skin;
      val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var touch: Touch = (Touch)`$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var109: Nav = touch as Nav;
      val var111: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var downloaded: Any = `$composer`.consume(var111);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var110: PlayerController = downloaded as PlayerController;
      val var114: CompositionLocal = LocalWideRows as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var progress: java.lang.Float = (java.lang.Float)`$composer`.consume(var114);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var112: Boolean = progress as java.lang.Boolean;
      val var115: Boolean = Store.INSTANCE.isLiked(song.getId());
      shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(
         Dp.constructor-impl((float)12 * ExtraRules.INSTANCE.cornerScale(Store.INSTANCE.getSettings().getCornerStyle()))
      );
      var var10000: Function0 = onClick;
      var var10001: Boolean = false;
      var var10002: Float = 0.0F;
      var var10003: Float = 0.995F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 883795584, "CC(remember):Components.kt#9igjgp");
      val `modifier$iv`: Boolean = `$composer`.changedInstance(song) or `$composer`.changedInstance(var110) or `$composer`.changedInstance(var109) or (
         (`$dirty` and 458752) == 131072 || (`$dirty` and 262144) != 0 && `$composer`.changedInstance(extraMenu)
      );
      var `verticalAlignment$iv`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (!`modifier$iv` && `verticalAlignment$iv` != Composer.Companion.getEmpty()) {
         var10004 = `verticalAlignment$iv`;
      } else {
         val var106: Function1 = ComponentsKt::SongRow$lambda$0$0;
         var10000 = onClick;
         var10001 = false;
         var10002 = 0.0F;
         var10003 = 0.995F;
         `$composer`.updateRememberedValue(var106);
         var10004 = var106;
      }

      downloaded = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      touch = MotionKt.rememberTouch(
         var10000, var10001, var10002, var10003, (Function1<? super Offset, Unit>)downloaded, `$composer`, 3072 or 14 and `$dirty` shr 3, 6
      );
      val var126: Boolean = Store.INSTANCE.downloadFor(song.getId()) != null;
      progress = var110.getDownloading().get(song.getId()) as java.lang.Float;
      val var130: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(
                     SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null),
                     Dp.constructor-impl((float)ExtraRules.INSTANCE.rowHeightDp(Store.INSTANCE.getSettings().getListDensity()))
                  )
                  .then(touch.getModifier()),
               shape as Shape
            ),
            if (active) skin.getSelect-0d7_KjU() else (if (touch.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
      );
      `verticalAlignment$iv` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), (Vertical)`verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var130);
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
      val `$this$SongRow_u24lambda_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 151170924, "C231@10982L28,232@11019L29,233@11057L334,243@11980L212,244@12201L337,249@12547L641:Components.kt#31dvcs"
      );
      if (number != null) {
         `$composer`.startReplaceGroup(151121478);
         ComposerKt.sourceInformation(`$composer`, "223@10553L410");
         val var136: Modifier = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)36));
         val var148: Alignment = Alignment.Companion.getCenterStart();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var148, false);
         val `$changed$iv$ivx`: Int = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var136);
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
         val `$changedxx`: Int = 6 or 112 and 54 shr 6;
         val `$this$SongRow_u24lambda_u241_u245`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1759861627, "C:Components.kt#31dvcs");
         if (touch.getHovered()) {
            `$composer`.startReplaceGroup(-1759824893);
            ComposerKt.sourceInformation(`$composer`, "225@10684L86");
            IconKt.Icon-ww6aTOc(
               PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
               null,
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
               skin.getText-0d7_KjU(),
               `$composer`,
               432,
               0
            );
            `$composer`.endReplaceGroup();
         } else if (active) {
            `$composer`.startReplaceGroup(-56764840);
            ComposerKt.sourceInformation(`$composer`, "226@10801L47");
            WidgetsKt.PlayingBars-KTwxG1Y(skin.getText-0d7_KjU(), null, var110.getPlaying(), `$composer`, 0, 2);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(-1759634429);
            ComposerKt.sourceInformation(`$composer`, "227@10877L54");
            TextKt.Text-Nvy7gAk(
               java.lang.String.valueOf(number.intValue()),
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
               0,
               0,
               131066
            );
            `$composer`.endReplaceGroup();
         }

         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(151538552);
         `$composer`.endReplaceGroup();
      }

      Cover-y0ezcJw(song.getThumbnail(), Dp.constructor-impl((float)40), null, false, null, false, `$composer`, 48, 60);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      var var139: Modifier = RowScope.weight$default(`$this$SongRow_u24lambda_u241`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      var var191: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var139);
      var var210: Function0 = ComposeUiNode.Companion.getConstructor();
      var var213: Int = 6 or 896 and var191 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var210);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      var var225: Int = 14 and var213 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var var231: Int = 6 or 112 and 0 shr 6;
      val var234: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 181587029, "C234@11099L163,235@11275L106:Components.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         song.getTitle(),
         null,
         0L,
         null,
         0L,
         null,
         if (active) FontWeight.Companion.getBold() else null,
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
         artistsOf(song),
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
      if (var112) {
         `$composer`.startReplaceGroup(151977574);
         ComposerKt.sourceInformation(`$composer`, "237@11410L178");
         val var292: Album = song.getAlbum();
         var var293: java.lang.String = if (var292 != null) var292.getName() else null;
         if (var293 == null) {
            var293 = "";
         }

         TextKt.Text-Nvy7gAk(
            var293,
            PaddingKt.padding-qDBjuR0$default(
               SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, AlbumColumn), 0.0F, 0.0F, Dp.constructor-impl((float)12), 0.0F, 11, null
            ),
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
            48,
            24960,
            110584
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(152148632);
         `$composer`.endReplaceGroup();
      }

      if (progress == null) {
         if (var126) {
            `$composer`.startReplaceGroup(152408133);
            ComposerKt.sourceInformation(`$composer`, "241@11846L115");
            IconKt.Icon-ww6aTOc(
               DownloadDoneKt.getDownloadDone(Rounded.INSTANCE),
               "Diunduh",
               SizeKt.size-3ABfNKs(
                  PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, 0.0F, Dp.constructor-impl((float)8), 0.0F, 11, null),
                  Dp.constructor-impl((float)17)
               ),
               skin.getMuted-0d7_KjU(),
               `$composer`,
               432,
               0
            );
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(152528568);
            `$composer`.endReplaceGroup();
         }
      } else {
         `$composer`.startReplaceGroup(152198449);
         ComposerKt.sourceInformation(`$composer`, "239@11670L12,239@11633L167");
         var139 = SizeKt.size-3ABfNKs(
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, 0.0F, Dp.constructor-impl((float)8), 0.0F, 11, null),
            Dp.constructor-impl((float)16)
         );
         val var91: Long = skin.getInk-0d7_KjU();
         val var93: Long = skin.getSheet3-0d7_KjU();
         val var170: Float = Dp.constructor-impl((float)2);
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1806025974, "CC(remember):Components.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changed(progress);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10000 = (Function0)`it$ivx`;
         } else {
            `localMap$iv$ivxx` = ComponentsKt::SongRow$lambda$1$2$0;
            `$composer`.updateRememberedValue(`localMap$iv$ivxx`);
            var10000 = `localMap$iv$ivxx`;
         }

         val var183: Function0 = var10000;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ProgressIndicatorKt.CircularProgressIndicator-IyT6zlY(var183, var139, var91, var170, var93, 0, 0.0F, `$composer`, 3120, 96);
         `$composer`.endReplaceGroup();
      }

      val var300: Int = song.getDuration();
      var var301: java.lang.String = if (var300 != null) formatTime((long)var300.intValue() * 1000L) else null;
      if (var301 == null) {
         var301 = "";
      }

      TextKt.Text-Nvy7gAk(
         var301,
         PaddingKt.padding-qDBjuR0$default(
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)60)), 0.0F, 0.0F, Dp.constructor-impl((float)8), 0.0F, 11, null
         ),
         skin.getFaint-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getCaption(),
         `$composer`,
         48,
         0,
         130040
      );
      var139 = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)34));
      var var157: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = BoxKt.maybeCachedBoxMeasurePolicy(var157, false);
      var191 = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var139);
      var210 = ComposeUiNode.Companion.getConstructor();
      var213 = 6 or 896 and var191 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var210);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      var225 = 14 and var213 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var231 = 6 or 112 and 54 shr 6;
      val var235: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 123401190, "C:Components.kt#31dvcs");
      if (!var115 && !touch.getHovered()) {
         `$composer`.startReplaceGroup(123640478);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(123428097);
         ComposerKt.sourceInformation(`$composer`, "246@12410L26,246@12325L189");
         val var305: ImageVector = if (var115) FavoriteKt.getFavorite(Rounded.INSTANCE) else FavoriteBorderKt.getFavoriteBorder(Rounded.INSTANCE);
         var var309: java.lang.String = "Suka";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1666552638, "CC(remember):Components.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(song);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         val var311: Any;
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var311 = `it$ivx`;
         } else {
            val var96: Function0 = ComponentsKt::SongRow$lambda$1$4$0$0;
            var309 = "Suka";
            `$composer`.updateRememberedValue(var96);
            var311 = var96;
         }

         val `$this$dp$iv`: Function0 = var311 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(
            var305,
            var309,
            `$this$dp$iv`,
            null,
            Color.box-impl(if (var115) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU()),
            Dp.constructor-impl((float)32),
            Dp.constructor-impl((float)19),
            false,
            false,
            `$composer`,
            1769520,
            392
         );
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var139 = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)34));
      var157 = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = BoxKt.maybeCachedBoxMeasurePolicy(var157, false);
      var191 = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var139);
      var210 = ComposeUiNode.Companion.getConstructor();
      var213 = 6 or 896 and var191 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var210);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      var225 = 14 and var213 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      var231 = 6 or 112 and 54 shr 6;
      val var236: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1602825107, "C:Components.kt#31dvcs");
      if (touch.getHovered()) {
         `$composer`.startReplaceGroup(-1602806849);
         ComposerKt.sourceInformation(`$composer`, "251@12676L40,255@12838L101,256@13002L32,252@12733L431");
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1887959733, "CC(remember):Components.kt#9igjgp");
         var `it$ivx`: Any = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var258: Any = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
            `$composer`.updateRememberedValue(var258);
            var10000 = (Function0)var258;
         } else {
            var10000 = (Function0)`it$ivx`;
         }

         val var263: MutableState = var10000 as MutableState;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var308: ImageVector = MoreHorizKt.getMoreHoriz(Rounded.INSTANCE);
         var var310: java.lang.String = "Lainnya";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1887964978, "CC(remember):Components.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(song) or `$composer`.changedInstance(var110) or `$composer`.changedInstance(var109) or (
            (`$dirty` and 458752) == 131072 || (`$dirty` and 262144) != 0 && `$composer`.changedInstance(extraMenu)
         );
         `it$ivx` = `$composer`.rememberedValue();
         val var313: Any;
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var313 = `it$ivx`;
         } else {
            val var285: Function0 = ComponentsKt::SongRow$lambda$1$5$3$0;
            var310 = "Lainnya";
            `$composer`.updateRememberedValue(var285);
            var313 = var285;
         }

         val var264: Function0 = var313 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var var314: Function0 = var264;
         val var315: Modifier = Modifier.Companion as Modifier;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1887970157, "CC(remember):Components.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var101: Function1 = ComponentsKt::SongRow$lambda$1$5$4$0;
            var314 = var264;
            `$composer`.updateRememberedValue(var101);
            var10004 = var101;
         } else {
            var10004 = `it$ivx`;
         }

         val var265: Function1 = var10004 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(
            var308,
            var310,
            var314,
            OnGloballyPositionedModifierKt.onGloballyPositioned(var315, var265),
            Color.box-impl(skin.getMuted-0d7_KjU()),
            Dp.constructor-impl((float)32),
            Dp.constructor-impl((float)19),
            false,
            false,
            `$composer`,
            1772592,
            384
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1602293675);
         `$composer`.endReplaceGroup();
      }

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

   val var108: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var108 != null) {
      var108.updateScope(ComponentsKt::SongRow$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1052509245, startOffset = 13278, endOffset = 14258)
public fun ItemRow(item: YTItem, onClick: () -> Unit, active: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(-1052509245);
   ComposerKt.sourceInformation(`$composer`, "C(ItemRow)N(item,onClick,active)273@13474L7,274@13498L43,275@13546L710:Components.kt#31dvcs");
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
      `$dirty` |= if (`$composer`.changed(active)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         active = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1052509245, `$dirty`, -1, "com.auralys.desktop.ItemRow (Components.kt:268)");
      }

      if (item is SongItem) {
         `$composer`.startReplaceGroup(-2041555623);
         ComposerKt.sourceInformation(`$composer`, "270@13388L39");
         SongRow(item as SongItem, onClick, null, null, active, null, 0, `$composer`, 14 and `$dirty` or 112 and `$dirty` or '\ue000' and `$dirty` shl 6, 108);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var91: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var91 != null) {
            var91.updateScope(ComponentsKt::ItemRow$lambda$0);
         }

         return;
      }

      `$composer`.startReplaceGroup(-2041488353);
      `$composer`.endReplaceGroup();
      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var72: Touch = MotionKt.rememberTouch(onClick, false, 0.0F, 0.995F, null, `$composer`, 3072 or 14 and `$dirty` shr 3, 22);
      val var75: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56))
                  .then(var72.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
            ),
            if (var72.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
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
      val `$this$ItemRow_u24lambda_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1956113568, "C285@13894L56,286@13959L29,287@13997L253:Components.kt#31dvcs");
      Cover-y0ezcJw(item.getThumbnail(), Dp.constructor-impl((float)40), null, item is ArtistItem, null, false, `$composer`, 48, 52);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      val var82: Modifier = RowScope.weight$default(`$this$ItemRow_u24lambda_u241`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var82);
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
      val `$this$ItemRow_u24lambda_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 439720401, "C288@14039L81,289@14133L107:Components.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         item.getTitle(),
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
         subtitleOf(item),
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

   val var92: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var92 != null) {
      var92.updateScope(ComponentsKt::ItemRow$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -82391646, startOffset = 14471, endOffset = 16073)
public fun ItemCard(item: YTItem, onClick: () -> Unit, index: Int = ..., width: Dp = ...) {
   `$composer` = `$composer`.startRestartGroup(-82391646);
   ComposerKt.sourceInformation(`$composer`, "C(ItemCard)N(item,onClick,index,width:c#ui.unit.Dp)299@14582L7,300@14606L62,307@15036L1035:Components.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(item)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(width)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1043) != 1042, `$dirty` and 1)) {
      if ((var6 and 4) != 0) {
         index = 0;
      }

      if ((var6 and 8) != 0) {
         width = Dp.constructor-impl((float)176);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-82391646, `$dirty`, -1, "com.auralys.desktop.ItemCard (Components.kt:298)");
      }

      val var104: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(var104);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var103: Skin = `$composer$iv` as Skin;
      val var105: Touch = MotionKt.rememberTouch(onClick, false, 1.02F, 0.97F, null, `$composer`, 3456 or 14 and `$dirty` shr 3, 18);
      if (Quality.INSTANCE.getLevel() == 0 && item !is ArtistItem && Store.INSTANCE.getSettings().getMeltCards()) {
         `$composer`.startReplaceGroup(-2102701147);
         ComposerKt.sourceInformation(`$composer`, "304@14982L28");
         MeltCard-6a0pyJM(item, var105, width, `$composer`, 14 and `$dirty` or 896 and `$dirty` shr 3, 0);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var131: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var131 != null) {
            var131.updateScope(ComponentsKt::ItemCard__jt2gSs$lambda$0);
         }

         return;
      }

      `$composer`.startReplaceGroup(-2102644448);
      `$composer`.endReplaceGroup();
      val var106: Modifier = PaddingKt.padding-3ABfNKs(
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, width).then(var105.getModifier()), Dp.constructor-impl((float)8)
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var106);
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
      val `$this$ItemCard__jt2gSs_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1221477933, "C313@15165L583,326@15757L30,327@15796L117,328@15922L143:Components.kt#31dvcs");
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `$this$dp$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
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
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$ItemCard__jt2gSs_u24lambda_u241_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2027523858, "C314@15183L64:Components.kt#31dvcs");
      Cover-y0ezcJw(item.getThumbnail(), Dp.constructor-impl(width - Dp.constructor-impl((float)16)), null, item is ArtistItem, null, false, `$composer`, 0, 52);
      if (item is SongItem && var105.getHovered()) {
         `$composer`.startReplaceGroup(2027635333);
         ComposerKt.sourceInformation(`$composer`, "321@15505L49,316@15317L407");
         val var119: Modifier = SurfacesKt.surface(
            SizeKt.size-3ABfNKs(
               PaddingKt.padding-3ABfNKs(
                  `$this$ItemCard__jt2gSs_u24lambda_u241_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomEnd()),
                  Dp.constructor-impl((float)10)
               ),
               Dp.constructor-impl((float)40)
            ),
            Surf.Glass,
            RoundedCornerShapeKt.getCircleShape() as Shape,
            true,
            false,
            `$composer`,
            3120,
            8
         );
         val var123: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var123, false);
         val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var119);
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
         val `$changedxxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$ItemCard__jt2gSs_u24lambda_u241_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1743818619, "C323@15633L89:Components.kt#31dvcs");
         IconKt.Icon-ww6aTOc(
            PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
            "Putar",
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)),
            var103.getText-0d7_KjU(),
            `$composer`,
            432,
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
         `$composer`.startReplaceGroup(2028057212);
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
         subtitleOf(item),
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         var103.getMuted-0d7_KjU(),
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

   val var132: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var132 != null) {
      var132.updateScope(ComponentsKt::ItemCard__jt2gSs$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 840914411, startOffset = 16452, endOffset = 18800)
private fun MeltCard(item: YTItem, touch: Touch, width: Dp = ...) {
   `$composer` = `$composer`.startRestartGroup(840914411);
   ComposerKt.sourceInformation(
      `$composer`, "C(MeltCard)N(item,touch,width:c#ui.unit.Dp)339@16530L33,340@16581L201,344@16799L105,346@17006L1792:Components.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(item)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(touch)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(width)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         width = Dp.constructor-impl((float)176);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(840914411, `$dirty`, -1, "com.auralys.desktop.MeltCard (Components.kt:338)");
      }

      val var105: Color = CoverTintKt.rememberCoverTint(item.getThumbnail(), `$composer`, 0);
      val var106: State = SingleValueAnimationKt.animateColorAsState-euL9pac(
         if (var105 != null) ColorKt.lerp-jxsXWHM(var105.unbox-impl(), Color.Companion.getBlack-0d7_KjU(), 0.42F) else ColorKt.Color(4280953390L),
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 260 else 0, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         0,
         12
      );
      val `disc$delegate`: State = AnimateAsStateKt.animateFloatAsState(
         if (touch.getHovered() && item is SongItem) 1.0F else 0.0F,
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 150 else 0, 0, null, 6, null) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      val var108: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            PaddingKt.padding-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, width).then(touch.getModifier()), Dp.constructor-impl((float)8)),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(
               Dp.constructor-impl((float)16 * ExtraRules.INSTANCE.cornerScale(Store.INSTANCE.getSettings().getCornerStyle()))
            ) as Shape
         ),
         MeltCard_6a0pyJM$lambda$1(var106),
         null,
         2,
         null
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var108);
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
      val `$this$MeltCard_6a0pyJM_u24lambda_u243`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -799077427, "C354@17191L1157,381@18357L435:Components.kt#31dvcs");
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      var `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      var `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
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
      var `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$MeltCard_6a0pyJM_u24lambda_u243_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 534362027, "C355@17209L51,357@17319L285:Components.kt#31dvcs");
      Cover-y0ezcJw(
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
               SizeKt.fillMaxWidth$default(
                  `$this$MeltCard_6a0pyJM_u24lambda_u243_u241`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomCenter()), 0.0F, 1, null
               ),
               Dp.constructor-impl((float)58)
            ),
            Companion.verticalGradient-8A-3gB4$default(
               Brush.Companion,
               CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(MeltCard_6a0pyJM$lambda$1(var106))}),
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
      if (item !is SongItem) {
         `$composer`.startReplaceGroup(535446995);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(534775256);
         ComposerKt.sourceInformation(`$composer`, "370@17859L206,365@17657L667");
         val var176: Modifier = SizeKt.size-3ABfNKs(
            PaddingKt.padding-3ABfNKs(
               `$this$MeltCard_6a0pyJM_u24lambda_u243_u241`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomEnd()),
               Dp.constructor-impl((float)10)
            ),
            Dp.constructor-impl((float)38)
         );
         ComposerKt.sourceInformationMarkerStart(`$composer`, -675479299, "CC(remember):Components.kt#9igjgp");
         val var162: Boolean = `$composer`.changed(`disc$delegate`);
         val `$changed$ivxx`: Any = `$composer`.rememberedValue();
         var var181: Any;
         if (!var162 && `$changed$ivxx` != Composer.Companion.getEmpty()) {
            var181 = `$changed$ivxx`;
         } else {
            var181 = ComponentsKt::MeltCard_6a0pyJM$lambda$3$0$0$0;
            `$composer`.updateRememberedValue(var181);
            var181 = var181;
         }

         val var149: Function1 = var181 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var150: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(var176, var149), RoundedCornerShapeKt.getCircleShape() as Shape),
            Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
         val var158: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var158, false);
         val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var150);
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
         val `$this$MeltCard_6a0pyJM_u24lambda_u243_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -177584934, "C378@18231L91:Components.kt#31dvcs");
         IconKt.Icon-ww6aTOc(
            PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
            "Putar",
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)),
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
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = PaddingKt.padding-qDBjuR0(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)12),
         Dp.constructor-impl((float)2),
         Dp.constructor-impl((float)12),
         Dp.constructor-impl((float)12)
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
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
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
      val var143: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -814099063, "C382@18467L138,383@18618L164:Components.kt#31dvcs");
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
         subtitleOf(item),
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var178: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var178 != null) {
      var178.updateScope(ComponentsKt::MeltCard_6a0pyJM$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -650629788, startOffset = 19087, endOffset = 19260)
public fun ShelfRow(title: String, items: List<YTItem>, onOpen: (YTItem, List<SongItem>) -> Unit, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-650629788);
   ComposerKt.sourceInformation(`$composer`, "C(ShelfRow)N(title,items,onOpen,modifier)394@19215L45:Components.kt#31dvcs");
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

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-650629788, `$dirty`, -1, "com.auralys.desktop.ShelfRow (Components.kt:394)");
      }

      ShelvesKt.AdaptiveShelf(
         title, items, onOpen, modifier, null, `$composer`, 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` or 7168 and `$dirty`, 16
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(ComponentsKt::ShelfRow$lambda$0);
   }
}

public fun songMenu(song: SongItem, player: PlayerController, nav: Nav, extra: List<MenuEntry?> = CollectionsKt.emptyList()): List<MenuEntry?> {
   val liked: Boolean = Store.INSTANCE.isLiked(song.getId());
   val downloaded: Boolean = Store.INSTANCE.downloadFor(song.getId()) != null;
   val var6: java.util.List = CollectionsKt.createListBuilder();
   var6.add(new MenuEntry("Putar berikutnya", SkipNextKt.getSkipNext(Rounded.INSTANCE), false, false, ComponentsKt::songMenu$lambda$0$0, 12, null));
   var6.add(
      new MenuEntry(
         "Tambah ke antrean",
         QueueMusicKt.getQueueMusic(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE),
         false,
         false,
         ComponentsKt::songMenu$lambda$0$1,
         12,
         null
      )
   );
   var6.add(new MenuEntry("Tambah ke playlist", PlaylistAddKt.getPlaylistAdd(Rounded.INSTANCE), false, true, ComponentsKt::songMenu$lambda$0$2, 4, null));
   var6.add(
      new MenuEntry(
         if (liked) "Hapus dari Disukai" else "Suka",
         if (liked) FavoriteKt.getFavorite(Rounded.INSTANCE) else FavoriteBorderKt.getFavoriteBorder(Rounded.INSTANCE),
         false,
         false,
         ComponentsKt::songMenu$lambda$0$3,
         12,
         null
      )
   );
   if (downloaded) {
      var6.add(new MenuEntry("Hapus unduhan", DeleteKt.getDelete(Rounded.INSTANCE), true, false, ComponentsKt::songMenu$lambda$0$4, 8, null));
   } else {
      var6.add(new MenuEntry("Unduh", DownloadKt.getDownload(Rounded.INSTANCE), false, false, ComponentsKt::songMenu$lambda$0$5, 12, null));
   }

   var6.add(null);
   val `$this$any$iv`: java.lang.Iterable = song.getArtists();
   var var10000: Boolean;
   if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
      var10000 = false;
   } else {
      label82: {
         for (Object element$iv : $this$any$iv) {
            if ((`element$iv` as Artist).getId() != null) {
               var10000 = true;
               break label82;
            }
         }

         var10000 = false;
      }
   }

   if (var10000) {
      var6.add(new MenuEntry("Buka artis", PersonKt.getPerson(Rounded.INSTANCE), false, false, ComponentsKt::songMenu$lambda$0$7, 12, null));
   }

   val var15: Album = song.getAlbum();
   if ((if (var15 != null) var15.getId() else null) != null) {
      var6.add(new MenuEntry("Buka album", AlbumKt.getAlbum(Rounded.INSTANCE), false, false, ComponentsKt::songMenu$lambda$0$8, 12, null));
   }

   var6.add(new MenuEntry("Salin tautan", LinkKt.getLink(Rounded.INSTANCE), false, false, ComponentsKt::songMenu$lambda$0$9, 12, null));
   if (!extra.isEmpty()) {
      var6.add(null);
      var6.addAll(extra);
   }

   return CollectionsKt.build(var6);
}

@JvmSynthetic
fun `songMenu$default`(var0: SongItem, var1: PlayerController, var2: Nav, var3: java.util.List, var4: Int, var5: Any): java.util.List {
   if ((var4 and 8) != 0) {
      var3 = CollectionsKt.emptyList();
   }

   return songMenu(var0, var1, var2, var3);
}

public fun playlistPicker(song: SongItem, at: Offset): MenuSpec {
   val entries: java.util.List = new ArrayList();
   entries.add(new MenuEntry("Playlist baru…", AddKt.getAdd(Rounded.INSTANCE), false, false, ComponentsKt::playlistPicker_Uv8p0NA$lambda$0, 12, null));
   if (!(Store.INSTANCE.getPlaylists() as java.util.Collection).isEmpty()) {
      entries.add(null);
   }

   val `$this$forEach$iv`: java.lang.Iterable;
   for (Object element$iv : $this$forEach$iv) {
      entries.add(
         new MenuEntry(
            (`element$iv` as UserPlaylist).getName(),
            QueueMusicKt.getQueueMusic(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE),
            false,
            false,
            ComponentsKt::playlistPicker_Uv8p0NA$lambda$1$0,
            12,
            null
         )
      );
   }

   return new MenuSpec(at, entries, "Tambah ke playlist", null);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 527149870, startOffset = 21744, endOffset = 22371)
public fun NewPlaylistDialog(first: SongItem?, dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(527149870);
   ComposerKt.sourceInformation(
      `$composer`, "C(NewPlaylistDialog)N(first,dismiss)439@21823L31,440@21872L128,448@22164L115,449@22287L82,445@22005L364:Components.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(first)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(dismiss)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(527149870, `$dirty`, -1, "com.auralys.desktop.NewPlaylistDialog (Components.kt:438)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -215113299, "CC(remember):Components.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var19: Any = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
         `$composer`.updateRememberedValue(var19);
         var10000 = var19;
      } else {
         var10000 = `$i$f$cache`;
      }

      val create: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -215111634, "CC(remember):Components.kt#9igjgp");
      val var16: Boolean = `$composer`.changedInstance(first) or (`$dirty` and 112) == 32;
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!var16 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivx`;
      } else {
         val `value$iv`: Any = ComponentsKt::NewPlaylistDialog$lambda$3$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      }

      val `$this$cache$iv`: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      OverlayKt.DialogFrame(
         "Playlist baru",
         if (first != null) "\"${first.getTitle()}\" akan langsung dimasukkan." else null,
         ComposableLambdaKt.rememberComposableLambda(2057788950, true, ComponentsKt::NewPlaylistDialog$lambda$4, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(-1160624937, true, ComponentsKt::NewPlaylistDialog$lambda$5, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3462,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var22: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var22 != null) {
      var22.updateScope(ComponentsKt::NewPlaylistDialog$lambda$6);
   }
}

fun `SongRow$lambda$1$5$1`(`$origin$delegate`: MutableState<Offset>): Long {
   return ((`$origin$delegate` as State).getValue() as Offset).unbox-impl();
}

fun `SongRow$lambda$1$5$2`(`$origin$delegate`: MutableState<Offset>, var1: Long) {
   `$origin$delegate`.setValue(Offset.box-impl(var1));
}

fun `MeltCard_6a0pyJM$lambda$1`(`$panel$delegate`: State<Color>): Long {
   return (`$panel$delegate`.getValue() as Color).unbox-impl();
}

fun `MeltCard_6a0pyJM$lambda$2`(`$disc$delegate`: State<java.lang.Float>): Float {
   return (`$disc$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `NewPlaylistDialog$lambda$1`(`$name$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$name$delegate` as State).getValue() as java.lang.String;
}

fun `NewPlaylistDialog$lambda$2`(`$name$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$name$delegate`.setValue(var1);
}

fun `LocalWideRows$lambda$0`(): Boolean {
   return false;
}

fun `LocalPageWidth$lambda$0`(): Dp {
   return Dp.box-impl(Dp.constructor-impl((float)1000));
}

fun `artistsOf$lambda$0`(it: Artist): java.lang.CharSequence {
   return it.getName();
}

fun `subtitleOf$lambda$0`(it: Artist): java.lang.CharSequence {
   return it.getName();
}

fun `Cover_y0ezcJw$lambda$1`(
   `$url`: java.lang.String,
   `$size`: Float,
   `$modifier`: Modifier,
   `$round`: Boolean,
   `$radius`: Dp,
   `$lifted`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Cover-y0ezcJw(
      `$url`, `$size`, `$modifier`, `$round`, `$radius`, `$lifted`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}

fun `PageHeader$lambda$1`(
   `$title`: java.lang.String,
   `$modifier`: Modifier,
   `$subtitle`: java.lang.String,
   `$trailing`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   PageHeader(`$title`, `$modifier`, `$subtitle`, `$trailing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `SectionHeader$lambda$1`(
   `$title`: java.lang.String, `$modifier`: Modifier, `$trailing`: Function2, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   SectionHeader(`$title`, `$modifier`, `$trailing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `SongListHeader$lambda$1`(`$modifier`: Modifier, `$numbered`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SongListHeader(`$modifier`, `$numbered`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `SongRow$lambda$0$0`(`$song`: SongItem, `$player`: PlayerController, `$nav`: Nav, `$extraMenu`: java.util.List, at: Offset): Unit {
   Overlay.INSTANCE.showMenu-9KIMszo(at.unbox-impl(), songMenu(`$song`, `$player`, `$nav`, `$extraMenu`), `$song`.getTitle());
   return Unit.INSTANCE;
}

fun `SongRow$lambda$1$2$0`(`$progress`: java.lang.Float): Float {
   return `$progress`;
}

fun `SongRow$lambda$1$4$0$0`(`$song`: SongItem): Unit {
   Store.INSTANCE.toggleLike(`$song`);
   return Unit.INSTANCE;
}

fun `SongRow$lambda$1$5$3$0`(`$song`: SongItem, `$player`: PlayerController, `$nav`: Nav, `$extraMenu`: java.util.List, `$origin$delegate`: MutableState): Unit {
   Overlay.INSTANCE
      .showMenu-9KIMszo(
         Offset.plus-MK-Hz9U(
            SongRow$lambda$1$5$1(`$origin$delegate`),
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(-214.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(34.0F) and 4294967295L)
         ),
         songMenu(`$song`, `$player`, `$nav`, `$extraMenu`),
         `$song`.getTitle()
      );
   return Unit.INSTANCE;
}

fun `SongRow$lambda$1$5$4$0`(`$origin$delegate`: MutableState, it: LayoutCoordinates): Unit {
   SongRow$lambda$1$5$2(`$origin$delegate`, LayoutCoordinatesKt.positionInRoot(it));
   return Unit.INSTANCE;
}

fun `SongRow$lambda$2`(
   `$song`: SongItem,
   `$onClick`: Function0,
   `$modifier`: Modifier,
   `$number`: Int,
   `$active`: Boolean,
   `$extraMenu`: java.util.List,
   `$index`: Int,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SongRow(
      `$song`,
      `$onClick`,
      `$modifier`,
      `$number`,
      `$active`,
      `$extraMenu`,
      `$index`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `ItemRow$lambda$0`(`$item`: YTItem, `$onClick`: Function0, `$active`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ItemRow(`$item`, `$onClick`, `$active`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ItemRow$lambda$2`(`$item`: YTItem, `$onClick`: Function0, `$active`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ItemRow(`$item`, `$onClick`, `$active`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ItemCard__jt2gSs$lambda$0`(
   `$item`: YTItem, `$onClick`: Function0, `$index`: Int, `$width`: Float, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   ItemCard--jt2gSs(`$item`, `$onClick`, `$index`, `$width`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ItemCard__jt2gSs$lambda$2`(
   `$item`: YTItem, `$onClick`: Function0, `$index`: Int, `$width`: Float, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   ItemCard--jt2gSs(`$item`, `$onClick`, `$index`, `$width`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `MeltCard_6a0pyJM$lambda$3$0$0$0`(`$disc$delegate`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(MeltCard_6a0pyJM$lambda$2(`$disc$delegate`));
   val sc: Float = 0.85F + 0.15F * MeltCard_6a0pyJM$lambda$2(`$disc$delegate`);
   `$this$graphicsLayer`.setScaleX(sc);
   `$this$graphicsLayer`.setScaleY(sc);
   return Unit.INSTANCE;
}

fun `MeltCard_6a0pyJM$lambda$4`(`$item`: YTItem, `$touch`: Touch, `$width`: Float, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MeltCard-6a0pyJM(`$item`, `$touch`, `$width`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ShelfRow$lambda$0`(
   `$title`: java.lang.String,
   `$items`: java.util.List,
   `$onOpen`: Function2,
   `$modifier`: Modifier,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   ShelfRow(`$title`, `$items`, `$onOpen`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$0`(`$player`: PlayerController, `$song`: SongItem): Unit {
   `$player`.enqueueNext(`$song`);
   Toasts.show$default(Toasts.INSTANCE, "Akan diputar berikutnya", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$1`(`$player`: PlayerController, `$song`: SongItem): Unit {
   `$player`.enqueueLast(`$song`);
   Toasts.show$default(Toasts.INSTANCE, "Ditambahkan ke antrean", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$2`(`$song`: SongItem): Unit {
   val var10000: Overlay = Overlay.INSTANCE;
   val var10002: MenuSpec = Overlay.INSTANCE.getMenu();
   var10000.replaceMenu(playlistPicker-Uv8p0NA(`$song`, if (var10002 != null) var10002.getAt-F1C5BW0() else Offset.Companion.getZero-F1C5BW0()));
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$3`(`$song`: SongItem): Unit {
   Store.INSTANCE.toggleLike(`$song`);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$4`(`$song`: SongItem): Unit {
   Store.INSTANCE.removeDownload(`$song`.getId());
   Toasts.show$default(Toasts.INSTANCE, "Unduhan dihapus", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$5`(`$player`: PlayerController, `$song`: SongItem): Unit {
   `$player`.download(`$song`);
   Toasts.show$default(Toasts.INSTANCE, "Mengunduh…", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$7`(`$nav`: Nav, `$song`: SongItem): Unit {
   `$nav`.openArtist(`$song`);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$8`(`$nav`: Nav, `$song`: SongItem): Unit {
   `$nav`.openAlbum(`$song`);
   return Unit.INSTANCE;
}

fun `songMenu$lambda$0$9`(`$song`: SongItem): Unit {
   Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(`$song`.getShareLink()), null);
   Toasts.show$default(Toasts.INSTANCE, "Tautan disalin", false, null, null, 14, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -408512899, startOffset = 21304, endOffset = 21351)
fun `playlistPicker_Uv8p0NA$lambda$0$0`(`$song`: SongItem, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(dismiss)427@21317L32:Components.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-408512899, `$dirty`, -1, "com.auralys.desktop.playlistPicker.<anonymous>.<anonymous> (Components.kt:427)");
      }

      NewPlaylistDialog(`$song`, dismiss, `$composer`, 112 and `$dirty` shl 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `playlistPicker_Uv8p0NA$lambda$0`(`$song`: SongItem): Unit {
   Overlay.INSTANCE
      .showDialog(
         ComposableLambdaKt.composableLambdaInstance(-408512899, true, ComponentsKt::playlistPicker_Uv8p0NA$lambda$0$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
      );
   return Unit.INSTANCE;
}

fun `playlistPicker_Uv8p0NA$lambda$1$0`(`$p`: UserPlaylist, `$song`: SongItem): Unit {
   if (Store.INSTANCE.addToPlaylist(`$p`.getId(), `$song`)) {
      Toasts.show$default(Toasts.INSTANCE, "Ditambahkan ke ${`$p`.getName()}", false, null, null, 14, null);
   } else {
      Toasts.show$default(Toasts.INSTANCE, "Sudah ada di ${`$p`.getName()}", false, null, null, 14, null);
   }

   return Unit.INSTANCE;
}

fun `NewPlaylistDialog$lambda$3$0`(`$first`: SongItem, `$dismiss`: Function0, `$name$delegate`: MutableState): Unit {
   Toasts.show$default(
      Toasts.INSTANCE,
      "Playlist \"${Store.INSTANCE.createPlaylist(NewPlaylistDialog$lambda$1(`$name$delegate`), `$first`).getName()}\" dibuat",
      false,
      null,
      null,
      14,
      null
   );
   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

fun `NewPlaylistDialog$lambda$4$0$0`(`$name$delegate`: MutableState, it: java.lang.String): Unit {
   NewPlaylistDialog$lambda$2(`$name$delegate`, it);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2057788950, startOffset = 22164, endOffset = 22279)
fun `NewPlaylistDialog$lambda$4`(`$create`: Function0, `$name$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C448@22185L13,448@22166L111:Components.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2057788950, `$changed`, -1, "com.auralys.desktop.NewPlaylistDialog.<anonymous> (Components.kt:448)");
      }

      val var10000: java.lang.String = NewPlaylistDialog$lambda$1(`$name$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1850225475, "CC(remember):Components.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var13: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var13 = ComponentsKt::NewPlaylistDialog$lambda$4$0$0;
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
         `$create`,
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
@FunctionKeyMeta(key = -1160624937, startOffset = 22287, endOffset = 22369)
fun `NewPlaylistDialog$lambda$5`(`$dismiss`: Function0, `$create`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C450@22297L22,451@22328L35:Components.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1160624937, `$changed`, -1, "com.auralys.desktop.NewPlaylistDialog.<anonymous> (Components.kt:450)");
      }

      WidgetsKt.Pill("Batal", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      WidgetsKt.Pill("Buat", `$create`, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `NewPlaylistDialog$lambda$6`(`$first`: SongItem, `$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   NewPlaylistDialog(`$first`, `$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
