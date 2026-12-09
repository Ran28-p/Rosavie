
package com.auralys.desktop

import androidx.compose.animation.AnimatedContentKt
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterExitTransitionKt
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.ScrollKt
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
import androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.CloseKt
import androidx.compose.material.icons.rounded.OpenInFullKt
import androidx.compose.material.icons.rounded.PauseKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.SkipNextKt
import androidx.compose.material.icons.rounded.SkipPreviousKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.ProgressIndicatorKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.awt.Color
import java.awt.Font
import java.awt.Graphics2D
import java.awt.Image
import java.awt.RenderingHints
import java.awt.Shape
import java.awt.Toolkit
import java.awt.datatransfer.DataFlavor
import java.awt.datatransfer.Transferable
import java.awt.image.BufferedImage
import java.io.File
import java.io.InputStream
import java.lang.runtime.SwitchBootstraps
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpRequest.Builder
import java.net.http.HttpResponse.BodyHandlers
import java.time.Duration
import java.util.ArrayList
import java.util.HashSet
import java.util.Locale
import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicInteger
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.AwaitKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.SemaphoreKt
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonElementKt
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

private final val http: HttpClient
private final val importAgent: String = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/124.0"
private const val EMBED_LIMIT: Int = 100

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1806122570, startOffset = 3328, endOffset = 6416)
public fun MiniPlayer(player: PlayerController, host: WindowHost) {
   `$composer` = `$composer`.startRestartGroup(-1806122570);
   ComposerKt.sourceInformation(`$composer`, "C(MiniPlayer)N(player,host)82@3414L7,85@3503L2911:Extras.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(host) else `$composer`.changedInstance(host))) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1806122570, `$dirty`, -1, "com.auralys.desktop.MiniPlayer (Extras.kt:81)");
      }

      val song: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.consume(song);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `propagateMinConstraints$iv` as Skin;
      val var37: SongItem = player.getCurrent();
      val showLyrics: Boolean = Store.INSTANCE.getSettings().getMiniLyrics();
      val var38: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var38);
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
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$MiniPlayer_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 387340672, "C86@3541L48,87@3636L2772,87@3603L2805:Extras.kt#31dvcs");
      WidgetsKt.Ambient(
         if (var37 != null) var37.getThumbnail() else null,
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         false,
         false,
         `$composer`,
         48,
         12
      );
      host.DragArea(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         ComposableLambdaKt.rememberComposableLambda(-1037510111, true, ExtrasKt::MiniPlayer$lambda$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         54 or 896 and `$dirty` shl 3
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

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(ExtrasKt::MiniPlayer$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 541109021, startOffset = 6520, endOffset = 8500)
private fun MiniLyrics(player: PlayerController) {
   `$composer` = `$composer`.startRestartGroup(541109021);
   ComposerKt.sourceInformation(`$composer`, "C(MiniLyrics)N(player)129@6588L7,130@6611L28,144@7389L1109:Extras.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(541109021, `$dirty`, -1, "com.auralys.desktop.MiniLyrics (Extras.kt:128)");
      }

      val `pos$delegate`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var next: java.lang.String = (java.lang.String)`$composer`.consume(`pos$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = next as Skin;
      val var52: State = NowPlayingKt.rememberLivePosition(player, `$composer`, PlayerController.$stable or 14 and `$dirty`);
      val lyrics: LyricsState = player.getLyrics();
      val var81: Pair;
      if (lyrics is LyricsState.Synced) {
         val var56: Long = MiniLyrics$lambda$0(var52) + 120 + player.getLyricOffsetMs();
         val var63: java.util.List = (lyrics as LyricsState.Synced).getLines();
         val var67: java.util.ListIterator = var63.listIterator(var63.size());

         while (true) {
            if (var67.hasPrevious()) {
               if ((var67.previous() as LyricLine).getMs() > var56) {
                  continue;
               }

               var82 = var67.nextIndex();
               break;
            }

            var82 = -1;
            break;
         }

         label138: {
            val var83: LyricLine = CollectionsKt.getOrNull((lyrics as LyricsState.Synced).getLines(), var82) as LyricLine;
            if (var83 != null) {
               val var84: java.lang.String = var83.getText();
               if (var84 != null) {
                  var85 = if (!StringsKt.isBlank(var84)) var84 else null;
                  if (var85 != null) {
                     break label138;
                  }
               }
            }

            var85 = if (var82 < 0) "" else "♪";
         }

         val var73: java.util.Iterator = CollectionsKt.drop((lyrics as LyricsState.Synced).getLines(), var82 + 1).iterator();

         while (true) {
            if (var73.hasNext()) {
               val `modifier$iv$iv`: Any = var73.next();
               if (StringsKt.isBlank((`modifier$iv$iv` as LyricLine).getText())) {
                  continue;
               }

               var86 = `modifier$iv$iv`;
               break;
            }

            var86 = null;
            break;
         }

         var var10001: java.lang.String = if (var86 as LyricLine != null) (var86 as LyricLine).getText() else null;
         if (var10001 == null) {
            var10001 = "";
         }

         var81 = TuplesKt.to(var85, var10001);
      } else if (lyrics !is LyricsState.Plain) {
         if (lyrics == LyricsState.Loading.INSTANCE) {
            var81 = TuplesKt.to("Mencari lirik…", "");
         } else {
            if (!(lyrics == LyricsState.None.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            var81 = TuplesKt.to(if (player.getCurrent() == null) "" else "Lirik belum tersedia", "");
         }
      } else {
         val `verticalArrangement$iv`: java.util.Iterator = StringsKt.lines((lyrics as LyricsState.Plain).getText()).iterator();

         while (true) {
            if (`verticalArrangement$iv`.hasNext()) {
               val `horizontalAlignment$iv`: Any = `verticalArrangement$iv`.next();
               if (StringsKt.isBlank(`horizontalAlignment$iv` as java.lang.String)) {
                  continue;
               }

               var10000 = `horizontalAlignment$iv`;
               break;
            }

            var10000 = null;
            break;
         }

         var var80: java.lang.String = var10000 as java.lang.String;
         if (var10000 as java.lang.String == null) {
            var80 = "";
         }

         var81 = TuplesKt.to(var80, "");
      }

      val var54: java.lang.String = var81.component1() as java.lang.String;
      next = var81.component2() as java.lang.String;
      val var59: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)10), 0.0F, 0.0F, 13, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var74: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var59);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var74, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$MiniLyrics_u24lambda_u245`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1861422272, "C147@7546L431,152@8023L287,145@7479L831,155@8319L173:Extras.kt#31dvcs");
      var var88: java.lang.String = var54;
      var var91: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -632688382, "CC(remember):Extras.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var46: Function1 = ExtrasKt::MiniLyrics$lambda$5$0$0;
         var88 = var54;
         var91 = null;
         `$composer`.updateRememberedValue(var46);
         var10002 = var46;
      } else {
         var10002 = `it$iv`;
      }

      val var47: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      AnimatedContentKt.AnimatedContent(
         var88,
         (Modifier)var91,
         var47,
         null,
         "mini-lyric",
         null,
         ComposableLambdaKt.rememberComposableLambda(-1749829443, true, ExtrasKt::MiniLyrics$lambda$5$1, `$composer`, 54) as Function4,
         `$composer`,
         1597824,
         42
      );
      TextKt.Text-Nvy7gAk(
         next,
         PaddingKt.padding-qDBjuR0$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)3), 0.0F, 0.0F, 13, null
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
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getBody(),
            0L,
            TextUnitKt.getSp(15),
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

   val var90: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var90 != null) {
      var90.updateScope(ExtrasKt::MiniLyrics$lambda$6);
   }
}

private fun fetchPage(url: String, language: String? = null): String {
   val builder: Builder = HttpRequest.newBuilder(new URI(StringsKt.trim(url).toString())).timeout(Duration.ofSeconds(25L)).header("User-Agent", importAgent);
   if (language != null) {
      builder.header("Accept-Language", language);
   }

   val response: HttpResponse = http.send(builder.GET().build(), BodyHandlers.ofString());
   val var4: Int = response.statusCode();
   if (200 > var4 || var4 >= 300) {
      throw new HttpFailure(response.statusCode());
   } else {
      val var10000: Any = response.body();
      return var10000 as java.lang.String;
   }
}

@JvmSynthetic
fun `fetchPage$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 2) != 0) {
      var1 = null;
   }

   return fetchPage(var0, var1);
}

private fun findKey(e: JsonElement?, key: String): JsonElement? {
   var var10000: JsonElement;
   switch (SwitchBootstraps.typeSwitch<"typeSwitch",JsonObject,JsonArray>(e, 0)) {
      case 0:
         var10000 = (e as JsonObject).get(key) as JsonElement;
         if (var10000 == null) {
            val var7: java.util.Iterator = (e as JsonObject).values().iterator();

            while (true) {
               if (!var7.hasNext()) {
                  var10000 = null;
                  break;
               }

               val var9: JsonElement = findKey(var7.next() as JsonElement, key);
               if (var9 != null) {
                  var10000 = var9;
                  break;
               }
            }
         }
         break;
      case 1:
         for (JsonElement it : (java.lang.Iterable)e) {
            it = findKey(it, key);
            if (it != null) {
               return it;
            }
         }

         var10000 = null;
         break;
      default:
         var10000 = null;
   }

   return var10000;
}

internal suspend fun importSpotify(url: String, onStatus: (String) -> Unit = ..., onProgress: (Int, Int) -> Unit): ImportResult {
   return BuildersKt.withContext(
      Dispatchers.getIO() as CoroutineContext,
      (
         new Function2<CoroutineScope, Continuation<? super ImportResult>, Object>(url, onStatus, onProgress, null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            int label;

            {
               super(2, `$completionx`);
               this.$url = `$url`;
               this.$onStatus = `$onStatus`;
               this.$onProgress = `$onProgress`;
            }

            // $VF: Handled exception range with multiple entry points by splitting it
            // $VF: Duplicated exception handlers to handle obfuscated exceptions
            public final Object invokeSuspend(Object $result) {
               var var28: Any;
               var var35: java.lang.String;
               var var36: java.lang.String;
               var var37: java.lang.String;
               var var38: JsonElement;
               var var39: java.lang.String;
               var var40: JsonArray;
               var var41: java.util.List;
               var var43: java.util.List;
               var var46: java.lang.String;
               label173: {
                  var var56: Int;
                  var var10001: java.lang.String;
                  label172: {
                     label171: {
                        var28 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var57: Any;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              val var58: MatchResult = Regex.find$default(new Regex("playlist/([A-Za-z0-9]+)"), this.$url, 0, 2, null);
                              if (var58 == null) {
                                 throw new IllegalStateException("Tautan playlist Spotify tidak dikenali".toString());
                              }

                              val var59: java.util.List = var58.getGroupValues();
                              if (var59 == null) {
                                 throw new IllegalStateException("Tautan playlist Spotify tidak dikenali".toString());
                              }

                              val var60: java.lang.String = var59.get(1) as java.lang.String;
                              if (var60 == null) {
                                 throw new IllegalStateException("Tautan playlist Spotify tidak dikenali".toString());
                              }

                              var35 = var60;
                              var36 = ExtrasKt.fetchPage$default("https://open.spotify.com/embed/playlist/$var60", null, 2, null);
                              val var61: MatchResult = Regex.find$default(
                                 new Regex("<script id=\"__NEXT_DATA__\"[^>]*>(.*?)</script>", RegexOption.DOT_MATCHES_ALL), var36, 0, 2, null
                              );
                              if (var61 == null) {
                                 throw new IllegalStateException("Spotify tidak memberi daftar lagu (playlist mungkin privat)".toString());
                              }

                              val var62: java.util.List = var61.getGroupValues();
                              if (var62 == null) {
                                 throw new IllegalStateException("Spotify tidak memberi daftar lagu (playlist mungkin privat)".toString());
                              }

                              val var63: java.lang.String = var62.get(1) as java.lang.String;
                              if (var63 == null) {
                                 throw new IllegalStateException("Spotify tidak memberi daftar lagu (playlist mungkin privat)".toString());
                              }

                              label165: {
                                 var37 = var63;
                                 var38 = Json.Default.parseToJsonElement(var63);
                                 val var42: JsonElement = ExtrasKt.access$findKey(var38, "name");
                                 val var64: JsonPrimitive = var42 as? JsonPrimitive;
                                 if ((var42 as? JsonPrimitive) != null) {
                                    var65 = JsonElementKt.getContentOrNull(var64);
                                    if (var65 != null) {
                                       break label165;
                                    }
                                 }

                                 var65 = "Dari Spotify";
                              }

                              var39 = var65;
                              val var44: JsonElement = ExtrasKt.access$findKey(var38, "trackList");
                              val var66: JsonArray = var44 as? JsonArray;
                              if ((var44 as? JsonArray) == null) {
                                 throw new IllegalStateException("Daftar lagu tidak ditemukan".toString());
                              }

                              var40 = var66;
                              val var45: java.lang.Iterable = var66 as java.lang.Iterable;
                              val `$this$map$iv`: java.util.Collection = new ArrayList();

                              for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                                 val var20: JsonElement = `element$iv$iv$iv` as JsonElement;
                                 val var67: JsonObject = `element$iv$iv$iv` as JsonElement as? JsonObject;
                                 var var68: SpotifyTrack;
                                 if ((var20 as? JsonObject) == null) {
                                    var68 = null;
                                 } else {
                                    label183: {
                                       var var23: Any = var67.get("title");
                                       val var69: JsonPrimitive = var23 as? JsonPrimitive;
                                       if ((var23 as? JsonPrimitive) != null) {
                                          val var70: java.lang.String = JsonElementKt.getContentOrNull(var69);
                                          if (var70 != null) {
                                             var68 = new SpotifyTrack;
                                             var23 = var67.get("subtitle");
                                             var var10003: java.lang.String = if ((var23 as? JsonPrimitive) != null)
                                                JsonElementKt.getContentOrNull(var23 as? JsonPrimitive)
                                                else
                                                null;
                                             if (var10003 == null) {
                                                var10003 = "";
                                             }

                                             var68./* $VF: Unable to resugar constructor */<init>(var70, var10003);
                                             break label183;
                                          }
                                       }

                                       var68 = null;
                                    }
                                 }

                                 if (var68 != null) {
                                    `$this$map$iv`.add(var68);
                                 }
                              }

                              var41 = `$this$map$iv` as java.util.List;
                              var43 = `$this$map$iv` as java.util.List;
                              var46 = null;
                              if (var41.size() < 100) {
                                 break label173;
                              }

                              this.$onStatus.invoke("Playlist panjang, membaca seluruh daftar dari halaman Spotify…");

                              try {
                                 val var71: SpotifyWeb = SpotifyWeb.INSTANCE;
                                 val var10002: Function2 = <unrepresentable>::invokeSuspend$lambda$1;
                                 val var73: Continuation = this as Continuation;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable(var35);
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(var36);
                                 this.L$2 = SpillingKt.nullOutSpilledVariable(var37);
                                 this.L$3 = SpillingKt.nullOutSpilledVariable(var38);
                                 this.L$4 = var39;
                                 this.L$5 = SpillingKt.nullOutSpilledVariable(var40);
                                 this.L$6 = var41;
                                 this.L$7 = var43;
                                 this.label = 1;
                                 var57 = var71.read(var35, var10002, var73);
                              } catch (var31: CancellationException) {
                                 throw var31;
                              } catch (var32: Exception) {
                                 var56 = var41.size();
                                 var10001 = var32.getMessage();
                                 if (var10001 != null) {
                                    break label172;
                                 }
                                 break label171;
                              }

                              if (var57 === var28) {
                                 return var28;
                              }
                              break;
                           case 1:
                              var46 = null;
                              var43 = this.L$7 as java.util.List;
                              var41 = this.L$6 as java.util.List;
                              var40 = this.L$5 as JsonArray;
                              var39 = this.L$4 as java.lang.String;
                              var38 = this.L$3 as JsonElement;
                              var37 = this.L$2 as java.lang.String;
                              var36 = this.L$1 as java.lang.String;
                              var35 = this.L$0 as java.lang.String;

                              try {
                                 ResultKt.throwOnFailure(`$result`);
                                 var57 = `$result`;
                                 break;
                              } catch (var33: CancellationException) {
                                 throw var33;
                              } catch (var34: Exception) {
                                 var56 = var41.size();
                                 var10001 = var34.getMessage();
                                 if (var10001 != null) {
                                    break label172;
                                 }
                                 break label171;
                              }
                           case 2:
                              var46 = this.L$8 as java.lang.String;
                              var43 = this.L$7 as java.util.List;
                              var41 = this.L$6 as java.util.List;
                              var40 = this.L$5 as JsonArray;
                              var39 = this.L$4 as java.lang.String;
                              var38 = this.L$3 as JsonElement;
                              var37 = this.L$2 as java.lang.String;
                              var36 = this.L$1 as java.lang.String;
                              var35 = this.L$0 as java.lang.String;
                              ResultKt.throwOnFailure(`$result`);
                              return `$result`;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           val e: SpotifyWebResult = var57 as SpotifyWebResult;
                           if ((var57 as SpotifyWebResult).getTracks().size() > var41.size()) {
                              val var48: java.lang.Iterable = e.getTracks();
                              val var50: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));

                              for (Object item$iv$iv : $this$map$iv) {
                                 var50.add(
                                    new SpotifyTrack(
                                       (`item$iv$iv` as WebTrack).getTitle(),
                                       CollectionsKt.joinToString$default((`item$iv$iv` as WebTrack).getArtists(), ", ", null, null, 0, null, null, 62, null)
                                    )
                                 );
                              }

                              var43 = var50 as java.util.List;
                              if (!e.getComplete()) {
                                 var46 = "Hanya ${e.getTracks().size()}${if (e.getTotal() > 0) " dari ${e.getTotal()}" else ""} lagu yang terbaca";
                              }
                           } else if (e.getTotal() > var41.size()) {
                              var46 = "Hanya ${var41.size()} dari ${e.getTotal()} lagu yang terbaca";
                           }
                           break label173;
                        } catch (var29: CancellationException) {
                           throw var29;
                        } catch (var30: Exception) {
                           var56 = var41.size();
                           var10001 = var30.getMessage();
                           if (var10001 != null) {
                              break label172;
                           }
                        }
                     }

                     var10001 = "halaman Spotify tidak bisa dibaca";
                  }

                  var46 = "Hanya $var56 lagu pertama yang terbaca: $var10001";
               }

               val var72: Function2 = this.$onProgress;
               val var10004: Continuation = this as Continuation;
               this.L$0 = SpillingKt.nullOutSpilledVariable(var35);
               this.L$1 = SpillingKt.nullOutSpilledVariable(var36);
               this.L$2 = SpillingKt.nullOutSpilledVariable(var37);
               this.L$3 = SpillingKt.nullOutSpilledVariable(var38);
               this.L$4 = SpillingKt.nullOutSpilledVariable(var39);
               this.L$5 = SpillingKt.nullOutSpilledVariable(var40);
               this.L$6 = SpillingKt.nullOutSpilledVariable(var41);
               this.L$7 = SpillingKt.nullOutSpilledVariable(var43);
               this.L$8 = SpillingKt.nullOutSpilledVariable(var46);
               this.label = 2;
               val var10000: Any = ExtrasKt.access$matchTracks(var39, var43, var72, var46, var10004);
               return if (var10000 === var28) var28 else var10000;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$url, this.$onStatus, this.$onProgress, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super ImportResult> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            private static final Unit invokeSuspend$lambda$1(Function1 $onStatus, int read, int total) {
               `$onStatus`.invoke("Membaca halaman Spotify… $read${if (total > 0) " dari $total lagu" else " lagu"}");
               return Unit.INSTANCE;
            }
         }
      ) as Function2,
      `$completion`
   );
}

@JvmSynthetic
fun `importSpotify$default`(var0: java.lang.String, var1: Function1, var2: Function2, var3: Continuation, var4: Int, var5: Any): Any {
   if ((var4 and 2) != 0) {
      var1 = ExtrasKt::importSpotify$lambda$0;
   }

   return importSpotify(var0, var1, var2, var3);
}

private fun plain(s: String): String {
   val var10000: java.lang.String = s.toLowerCase(Locale.ROOT);
   return StringsKt.trim(
         new Regex("[^\\p{L}\\p{N}]+").replace(new Regex("\\s-\\s.*$").replace(new Regex("\\(.*?\\)|\\[.*?]").replace(var10000, " "), " "), " ")
      )
      .toString();
}

private fun pickMatch(t: SpotifyTrack, results: List<SongItem>): SongItem? {
   val wantTitle: java.lang.String = plain(t.getTitle());
   val wantArtist: java.lang.String = plain(t.getArtist());
   val top: java.util.List = CollectionsKt.take(results, 6);
   val `$i$f$firstOrNull`: java.util.Iterator = top.iterator();

   var var10000: Any;
   while (true) {
      if (!`$i$f$firstOrNull`.hasNext()) {
         var10000 = null;
         break;
      }

      val it: Any = `$i$f$firstOrNull`.next();
      if (pickMatch$titleOk(wantTitle, it as SongItem) && pickMatch$artistOk(wantArtist, it as SongItem)) {
         var10000 = (SongItem)it;
         break;
      }
   }

   var10000 = var10000;
   if (var10000 == null) {
      val var15: java.util.Iterator = top.iterator();

      while (true) {
         if (!var15.hasNext()) {
            var10000 = null;
            break;
         }

         val var16: Any = var15.next();
         if (pickMatch$titleOk(wantTitle, var16 as SongItem)) {
            var10000 = (SongItem)var16;
            break;
         }
      }

      var10000 = var10000;
      if (var10000 == null) {
         var10000 = CollectionsKt.firstOrNull(top) as SongItem;
         var10000 = if (var10000 != null) (if (pickMatch$artistOk(wantArtist, var10000) && wantArtist.length() > 0) var10000 else null) else null;
      }
   }

   return var10000;
}

private suspend fun matchTracks(name: String, tracks: List<SpotifyTrack>, onProgress: (Int, Int) -> Unit, warning: String? = ...): ImportResult {
   var `$continuation`: Continuation;
   label85: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label85;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         Object L$6;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return ExtrasKt.access$matchTracks(null, null, null, null, this as Continuation);
         }
      };
   }

   var lostToNetwork: AtomicInteger;
   var var10000: Any;
   label79: {
      val `$result`: Any = `$continuation`.result;
      val var27: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure(`$result`);
            if (tracks.isEmpty()) {
               throw new IllegalStateException("Playlist kosong".toString());
            }

            var10000 = Backend.INSTANCE;
            `$continuation`.L$0 = name;
            `$continuation`.L$1 = tracks;
            `$continuation`.L$2 = onProgress;
            `$continuation`.L$3 = warning;
            `$continuation`.label = 1;
            if (((Backend)var10000).await(`$continuation`) === var27) {
               return var27;
            }
            break;
         case 1:
            warning = `$continuation`.L$3 as java.lang.String;
            onProgress = `$continuation`.L$2 as Function2;
            tracks = `$continuation`.L$1 as java.util.List;
            name = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            break;
         case 2:
            val gate: Semaphore = `$continuation`.L$6 as Semaphore;
            lostToNetwork = `$continuation`.L$5 as AtomicInteger;
            val done: AtomicInteger = `$continuation`.L$4 as AtomicInteger;
            warning = `$continuation`.L$3 as java.lang.String;
            onProgress = `$continuation`.L$2 as Function2;
            tracks = `$continuation`.L$1 as java.util.List;
            name = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            var10000 = `$result`;
            break label79;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      val var29: AtomicInteger = new AtomicInteger();
      lostToNetwork = new AtomicInteger();
      val var30: Semaphore = SemaphoreKt.Semaphore$default(4, 0, 2, null);
      var10000 = (
         new Function2<CoroutineScope, Continuation<? super java.util.List<? extends SongItem>>, Object>(tracks, var30, lostToNetwork, onProgress, var29, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$tracks = `$tracks`;
               this.$gate = `$gate`;
               this.$lostToNetwork = `$lostToNetwork`;
               this.$onProgress = `$onProgress`;
               this.$done = `$done`;
            }

            public final Object invokeSuspend(Object $result) {
               val `$this$coroutineScope`: CoroutineScope = this.L$0 as CoroutineScope;
               val var18: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val `$this$map$iv`: java.lang.Iterable = this.$tracks;
                     val var4: Semaphore = this.$gate;
                     val var5: AtomicInteger = this.$lostToNetwork;
                     val var6: Function2 = this.$onProgress;
                     val var7: AtomicInteger = this.$done;
                     val var8: java.util.List = this.$tracks;
                     val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

                     for (Object item$iv$iv : $this$map$iv) {
                        `destination$iv$iv`.add(
                           BuildersKt.async$default(
                              `$this$coroutineScope`,
                              null,
                              null,
                              (
                                 new Function2<CoroutineScope, Continuation<? super SongItem>, Object>(
                                    var4, var5, `item$iv$iv` as SpotifyTrack, var6, var7, var8, null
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
                           )
                        );
                     }

                     var10000 = `destination$iv$iv` as java.util.List;
                     val var10001: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$coroutineScope`);
                     this.label = 1;
                     var10000 = AwaitKt.awaitAll((java.util.Collection)var10000, var10001);
                     if (var10000 === var18) {
                        return var18;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = `$result`;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return var10000;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               val var3: Function2 = new <anonymous constructor>(this.$tracks, this.$gate, this.$lostToNetwork, this.$onProgress, this.$done, `$completion`);
               var3.L$0 = value;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super java.util.List<SongItem>> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }
      ) as Function2;
      `$continuation`.L$0 = name;
      `$continuation`.L$1 = tracks;
      `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(onProgress);
      `$continuation`.L$3 = warning;
      `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var29);
      `$continuation`.L$5 = lostToNetwork;
      `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var30);
      `$continuation`.label = 2;
      var10000 = CoroutineScopeKt.coroutineScope((Function2)var10000, `$continuation`);
      if (var10000 === var27) {
         return var27;
      }
   }

   val hits: java.util.List = var10000 as java.util.List;
   val songs: java.lang.Iterable = var10000 as java.util.List;
   val var45: Int;
   if (var10000 as java.util.List is java.util.Collection && ((var10000 as java.util.List) as java.util.Collection).isEmpty()) {
      var45 = 0;
   } else {
      val `$i$f$distinctBy`: Int = 0;

      for (Object element$iv : $this$count$iv) {
         if (`list$iv` as SongItem != null) {
            if (++`$i$f$distinctBy` < 0) {
               CollectionsKt.throwCountOverflow();
            }
         }
      }

      var45 = `$i$f$distinctBy`;
   }

   val var32: java.lang.Iterable = CollectionsKt.filterNotNull(hits);
   val var37: HashSet = new HashSet();
   val var39: ArrayList = new ArrayList();

   for (Object e$iv : $this$distinctBy$iv) {
      if (var37.add((var41 as SongItem).getId())) {
         var39.add(var41);
      }
   }

   val var31: java.util.List = var39;
   val var33: java.lang.String = if (var45 == tracks.size())
      null
      else
      "$var45 dari ${tracks.size()} lagu cocok di YouTube Music${if (lostToNetwork.get() > 0)
         " (${lostToNetwork.get()} pencarian gagal karena koneksi)"
         else
         ""}";
   var10000 = name;
   var var10001: java.util.List = var31;
   val var36: java.lang.CharSequence = CollectionsKt.joinToString$default(
      CollectionsKt.listOfNotNull(new java.lang.String[]{warning, var33}), ". ", null, null, 0, null, null, 62, null
   );
   val var10002: java.lang.CharSequence;
   if (StringsKt.isBlank(var36)) {
      var10000 = name;
      var10001 = var31;
      var10002 = null;
   } else {
      var10002 = var36;
   }

   return new ImportResult((java.lang.String)var10000, var10001, var10002 as java.lang.String);
}

@JvmSynthetic
fun `matchTracks$default`(var0: java.lang.String, var1: java.util.List, var2: Function2, var3: java.lang.String, var4: Continuation, var5: Int, var6: Any): Any {
   if ((var5 and 8) != 0) {
      var3 = null;
   }

   return matchTracks(var0, var1, var2, var3, var4);
}

private fun collectApple(e: JsonElement?, out: MutableList<SpotifyTrack>, seen: MutableSet<String>) {
   switch (SwitchBootstraps.typeSwitch<"typeSwitch",JsonObject,JsonArray>(e, 0)) {
      case 0:
         val var13: Any = (e as JsonObject).get("title");
         val var11: java.lang.String = if ((var13 as? JsonPrimitive) != null) JsonElementKt.getContentOrNull(var13 as? JsonPrimitive) else null;
         val var15: Any = (e as JsonObject).get("artistName");
         val var12: java.lang.String = if ((var15 as? JsonPrimitive) != null) JsonElementKt.getContentOrNull(var15 as? JsonPrimitive) else null;
         if (var11 != null && var12 != null && (e as java.util.Map).containsKey("duration") && seen.add("$var11|$var12")) {
            out.add(new SpotifyTrack(var11, var12));
         }

         for (Object element$iv : var13) {
            collectApple(var18 as JsonElement, out, seen);
         }
         break;
      case 1:
         val `$this$forEach$iv`: java.lang.Iterable;
         for (Object element$iv : $this$forEach$iv) {
            collectApple(`element$iv` as JsonElement, out, seen);
         }
      default:
   }
}

internal suspend fun importApple(url: String, onProgress: (Int, Int) -> Unit): ImportResult {
   return BuildersKt.withContext(
      Dispatchers.getIO() as CoroutineContext,
      (
         new Function2<CoroutineScope, Continuation<? super ImportResult>, Object>(url, onProgress, null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
               super(2, `$completionx`);
               this.$url = `$url`;
               this.$onProgress = `$onProgress`;
            }

            public final Object invokeSuspend(Object $result) {
               val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0: {
                     var var7: java.lang.String;
                     label42: {
                        ResultKt.throwOnFailure(`$result`);
                        var7 = ExtrasKt.access$fetchPage(this.$url, "en-US,en;q=0.9");
                        var10000 = Regex.find$default(new Regex("<meta property=\"og:title\" content=\"([^\"]+)\""), var7, 0, 2, null);
                        if (var10000 != null) {
                           val var12: java.util.List = var10000.getGroupValues();
                           if (var12 != null) {
                              val var13: java.lang.String = var12.get(1) as java.lang.String;
                              if (var13 != null) {
                                 val var14: java.lang.String = StringsKt.replace$default(var13, "&amp;", "&", false, 4, null);
                                 if (var14 != null) {
                                    val var15: java.lang.String = StringsKt.replace$default(var14, "&#39;", "'", false, 4, null);
                                    if (var15 != null) {
                                       val var16: java.lang.String = StringsKt.replace$default(var15, " on Apple Music", "", false, 4, null);
                                       if (var16 != null) {
                                          var10000 = StringsKt.trim(var16).toString();
                                          if (var10000 != null) {
                                             break label42;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        var10000 = "Dari Apple Music";
                     }

                     var10000 = Regex.find$default(
                        new Regex("<script[^>]*id=\"serialized-server-data\"[^>]*>(.*?)</script>", RegexOption.DOT_MATCHES_ALL), var7, 0, 2, null
                     );
                     if (var10000 == null) {
                        throw new IllegalStateException("Apple Music tidak memberi daftar lagu (playlist mungkin privat)".toString());
                     }

                     val var19: java.util.List = var10000.getGroupValues();
                     if (var19 == null) {
                        throw new IllegalStateException("Apple Music tidak memberi daftar lagu (playlist mungkin privat)".toString());
                     }

                     val var20: java.lang.String = var19.get(1) as java.lang.String;
                     if (var20 == null) {
                        throw new IllegalStateException("Apple Music tidak memberi daftar lagu (playlist mungkin privat)".toString());
                     }

                     val var10: ArrayList = new ArrayList();
                     ExtrasKt.access$collectApple(Json.Default.parseToJsonElement(var20), var10, new HashSet());
                     val var10001: java.util.List = var10;
                     val var10002: Function2 = this.$onProgress;
                     val var10004: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(var7);
                     this.L$1 = SpillingKt.nullOutSpilledVariable(var10000);
                     this.L$2 = SpillingKt.nullOutSpilledVariable(var20);
                     this.L$3 = SpillingKt.nullOutSpilledVariable(var10);
                     this.label = 1;
                     var10000 = (MatchResult)ExtrasKt.matchTracks$default((java.lang.String)var10000, var10001, var10002, null, var10004, 8, null);
                     if (var10000 === var6) {
                        return var6;
                     }
                     break;
                  }
                  case 1: {
                     val tracks: ArrayList = this.L$3 as ArrayList;
                     val raw: java.lang.String = this.L$2 as java.lang.String;
                     val name: java.lang.String = this.L$1 as java.lang.String;
                     val body: java.lang.String = this.L$0 as java.lang.String;
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = (MatchResult)`$result`;
                     break;
                  }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return var10000;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$url, this.$onProgress, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super ImportResult> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }
      ) as Function2,
      `$completion`
   );
}

internal suspend fun importLink(url: String, onStatus: (String) -> Unit = ..., onProgress: (Int, Int) -> Unit): ImportResult {
   if (StringsKt.contains$default(url, "spotify.com", false, 2, null)) {
      return importSpotify(url, onStatus, onProgress, `$completion`);
   } else if (!StringsKt.contains$default(url, "music.apple.com", false, 2, null) && !StringsKt.contains$default(url, "apple.com", false, 2, null)) {
      throw new IllegalStateException("Tautan tidak dikenali. Pakai tautan playlist Spotify atau Apple Music.".toString());
   } else {
      return importApple(url, onProgress, `$completion`);
   }
}

@JvmSynthetic
fun `importLink$default`(var0: java.lang.String, var1: Function1, var2: Function2, var3: Continuation, var4: Int, var5: Any): Any {
   if ((var4 and 2) != 0) {
      var1 = ExtrasKt::importLink$lambda$0;
   }

   return importLink(var0, var1, var2, var3);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 967392698, startOffset = 18215, endOffset = 21706)
public fun SpotifyImportDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(967392698);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(SpotifyImportDialog)N(dismiss)330@18287L7,331@18318L7,332@18342L24,333@18383L31,334@18435L50,335@18504L42,336@18566L42,338@18793L35,338@18760L68,339@18881L38,339@18858L61,340@18936L1384,369@20325L1379:Extras.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(967392698, `$dirty`, -1, "com.auralys.desktop.SpotifyImportDialog (Extras.kt:329)");
      }

      val nav: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `status$delegate`: Any = `$composer`.consume(nav);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `status$delegate` as Skin;
      val scope: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `failure$delegate`: Any = `$composer`.consume(scope);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var83: Nav = `failure$delegate` as Nav;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      var `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var146: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var146);
         var10000 = var146;
      } else {
         var10000 = `$composer$iv`;
      }

      var `modifier$iv$iv`: Any = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951452249, "CC(remember):Extras.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.rememberedValue();
      if (`modifier$iv` === Composer.Companion.getEmpty()) {
         val `value$ivx`: Any = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
         `$composer`.updateRememberedValue(`value$ivx`);
         var10000 = `value$ivx`;
      } else {
         var10000 = `modifier$iv`;
      }

      val var86: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951453932, "CC(remember):Extras.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         `$composer$iv` = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(`$composer$iv`);
         var10000 = `$composer$iv`;
      } else {
         var10000 = `it$ivx`;
      }

      `status$delegate` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951456132, "CC(remember):Extras.kt#9igjgp");
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val `value$ivx`: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(`value$ivx`);
         var10000 = `value$ivx`;
      } else {
         var10000 = `it$ivxx`;
      }

      `failure$delegate` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951458116, "CC(remember):Extras.kt#9igjgp");
      `$composer$iv` = `$composer`.rememberedValue();
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val `value$ivx`: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(`value$ivx`);
         var10000 = `value$ivx`;
      } else {
         var10000 = `$composer$iv`;
      }

      val var97: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SpotifyImportDialog$lambda$4((MutableState<Pair<Integer, Integer>>)`status$delegate`) != null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951465373, "CC(remember):Extras.kt#9igjgp");
      `$composer$iv` = `$composer`.rememberedValue();
      var var217: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         var217 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableState<Pair<Integer, Integer>>)`status$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$progress$delegate = `$progress$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     Overlay.INSTANCE.setBusy(ExtrasKt.access$SpotifyImportDialog$lambda$4(this.$progress$delegate) != null);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$progress$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var217);
         var217 = var217;
      } else {
         var217 = `$composer$iv`;
      }

      val var98: Function2 = var217 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var98, `$composer`, 0);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951468192, "CC(remember):Extras.kt#9igjgp");
      `$composer$iv` = `$composer`.rememberedValue();
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         var217 = ExtrasKt::SpotifyImportDialog$lambda$13$0;
         `$composer`.updateRememberedValue(var217);
         var217 = var217;
      } else {
         var217 = `$composer$iv`;
      }

      val var99: Function1 = var217 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var99, `$composer`, 54);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1951471298, "CC(remember):Extras.kt#9igjgp");
      val var123: Boolean = `$composer`.changedInstance(`modifier$iv$iv`) or (`$dirty` and 14) == 4 or `$composer`.changedInstance(var83);
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!var123 && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxxx`;
      } else {
         `modifier$iv$iv` = ExtrasKt::SpotifyImportDialog$lambda$14$0;
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10000 = `modifier$iv$iv`;
      }

      `modifier$iv` = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = SizeKt.widthIn-VpY3zN4$default(
         PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)26)), 0.0F, Dp.constructor-impl((float)520), 1, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var149: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var149, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$SpotifyImportDialog_u24lambda_u2415`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1949249770, "C370@20389L41,371@20439L291,372@20758L13,372@20739L128,381@21419L30,382@21458L240:Extras.kt#31dvcs"
      );
      TextKt.Text-Nvy7gAk(
         "Impor playlist", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "Tempel tautan playlist Spotify atau Apple Music yang publik (playlist Spotify panjang dibaca lewat Microsoft Edge/Chrome yang tersembunyi). Lagunya dicocokkan satu per satu di YouTube Music.",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)8), 0.0F, Dp.constructor-impl((float)16), 5, null),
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
         T.INSTANCE.getBody(),
         `$composer`,
         54,
         0,
         131064
      );
      var10000 = SpotifyImportDialog$lambda$1(var86);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2015341469, "CC(remember):Extras.kt#9igjgp");
      val `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         var217 = ExtrasKt::SpotifyImportDialog$lambda$15$0$0;
         `$composer`.updateRememberedValue(var217);
         var217 = var217;
      } else {
         var217 = `it$ivxxxx`;
      }

      val var151: Function1 = var217 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysField-yKJFJhA(
         (java.lang.String)var10000,
         var151,
         "Tautan Spotify atau Apple Music",
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         (Function0<Unit>)`modifier$iv`,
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
      val var152: Pair = SpotifyImportDialog$lambda$4((MutableState<Pair<Integer, Integer>>)`status$delegate`);
      if (var152 == null) {
         `$composer`.startReplaceGroup(-1948784617);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1948784616);
         ComposerKt.sourceInformation(`$composer`, "*374@20914L372");
         val var158: Int = (var152.component1() as java.lang.Number).intValue();
         val var163: Int = (var152.component2() as java.lang.Number).intValue();
         val var173: Modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)16), 0.0F, 0.0F, 13, null);
         val `measurePolicy$iv$iv`: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `compositeKeyHash$iv$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
            Arrangement.INSTANCE.getStart(), `measurePolicy$iv$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
         );
         val `$composer$iv$iv$iv`: Int = 112 and 390 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `$this$Layout_u24lambda_u240$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var173);
         val `$changed$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
         val var66: Int = 6 or 896 and `$composer$iv$iv$iv` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(`$changed$ivx`);
         } else {
            `$composer`.useNode();
         }

         val `$composerx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$composerx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$composerx`, `$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(`$composerx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(`$composerx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$composerx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         val var70: Int = 14 and var66 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 390 shr 6;
         val `$this$SpotifyImportDialog_u24lambda_u2415_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 483006891, "C375@21015L85,376@21117L29,377@21163L109:Extras.kt#31dvcs");
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
            skin.getInk-0d7_KjU(),
            Dp.constructor-impl((float)2),
            0L,
            0,
            0.0F,
            `$composer`,
            390,
            56
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
         var10000 = SpotifyImportDialog$lambda$7((MutableState<java.lang.String>)`failure$delegate`);
         if (var10000 == null) {
            var10000 = if (var163 <= 1 && var158 == 0) "Membaca playlist…" else "Mencocokkan lagu $var158 dari $var163…";
         }

         TextKt.Text-Nvy7gAk(
            (java.lang.String)var10000,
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
            0,
            0,
            131070
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      }

      val var153: java.lang.String = SpotifyImportDialog$lambda$10(var97);
      if (var153 == null) {
         `$composer`.startReplaceGroup(-1948369775);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1948369774);
         ComposerKt.sourceInformation(`$composer`, "*380@21320L88");
         TextKt.Text-Nvy7gAk(
            var153,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)12), 0.0F, 0.0F, 13, null),
            skin.getDanger-0d7_KjU(),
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
            48,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)), `$composer`, 6);
      val var155: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var169: Horizontal = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)10), Alignment.Companion.getEnd());
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var169, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      val var179: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var155);
      val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val var182: Int = 6 or 896 and var179 shl 6;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val var186: Int = 14 and var182 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val var188: Int = 6 or 112 and 54 shr 6;
      val var189: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1071280024, "C383@21569L22,384@21604L84:Extras.kt#31dvcs");
      WidgetsKt.Pill("Batal", dismiss, null, null, false, false, false, `$composer`, 6 or 112 and `$dirty` shl 3, 124);
      WidgetsKt.Pill(
         "Impor",
         (Function0<Unit>)`modifier$iv`,
         null,
         null,
         true,
         SpotifyImportDialog$lambda$4((MutableState<Pair<Integer, Integer>>)`status$delegate`) == null
            && !StringsKt.isBlank(SpotifyImportDialog$lambda$1(var86)),
         false,
         `$composer`,
         24582,
         76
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

   val var216: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var216 != null) {
      var216.updateScope(ExtrasKt::SpotifyImportDialog$lambda$16);
   }
}

private fun loadFont(resource: String, style: Int, size: Float): Font {
   var var3: Any;
   try {
      val var10001: InputStream = Engine.class.getResourceAsStream(resource);
      var3 = Result.constructor-impl(Font.createFont(0, var10001).deriveFont(style, size));
   } catch (var5: java.lang.Throwable) {
      var3 = Result.constructor-impl(ResultKt.createFailure(var5));
   }

   return (if (Result.isFailure-impl(var3)) new Font("SansSerif", style, (int)size) else var3) as Font;
}

public fun renderSongCard(song: SongItem, lines: List<String>): BufferedImage {
   val w: Int = 1080;
   val out: BufferedImage = new BufferedImage(1080, 1350, 1);
   val g: Graphics2D = out.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
   g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
   g.setColor(new Color(7, 19, 31));
   g.fillRect(0, 0, 1080, 1350);

   var size: BufferedImage;
   try {
      val var10000: URI = new URI;
      var var10002: java.lang.String = ComponentsKt.sized(song.getThumbnail(), 800);
      if (var10002 == null) {
         var10002 = song.getThumbnail();
      }

      var10000./* $VF: Unable to resugar constructor */<init>(var10002);
      size = (BufferedImage)Result.constructor-impl(ImageIO.read(var10000.toURL()));
   } catch (var25: java.lang.Throwable) {
      size = (BufferedImage)Result.constructor-impl(ResultKt.createFailure(var25));
   }

   val cover: BufferedImage = if (Result.isFailure-impl(size)) null else size;
   if (cover != null) {
      size = new BufferedImage(18, 22, 1);
      val cx: Graphics2D = size.createGraphics();
      cx.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      cx.drawImage(cover, 0, 0, 18, 22, null);
      cx.dispose();
      g.drawImage(size, -80, -80, 1080 + 160, 1350 + 160, null);
   }

   g.setColor(new Color(0, 0, 0, 120));
   g.fillRect(0, 0, 1080, 1350);
   val var29: Int = (1080 - 620) / 2;
   if (cover != null) {
      g.setColor(new Color(0, 0, 0, 90));
      g.fillRoundRect(var29 + 10, 150, 620, 620, 56, 56);
      val title: java.awt.geom.RoundRectangle2D.Float = new java.awt.geom.RoundRectangle2D.Float(var29, 130.0F, 620, 620, 56.0F, 56.0F);
      val var31: Shape = g.getClip();
      g.setClip(title);
      g.drawImage(cover, var29, 130, 620, 620, null);
      g.setClip(var31);
   }

   val var30: Font = loadFont("/fonts/PlusJakartaSans-Bold.ttf", 0, 56.0F);
   val var32: Font = loadFont("/fonts/PlusJakartaSans-Medium.ttf", 0, 32.0F);
   val lyric: Font = loadFont("/fonts/PlusJakartaSans-Bold.ttf", 0, 42.0F);
   g.setColor(new Color(242, 244, 247));
   g.setFont(var30);
   val t: java.lang.String = StringsKt.take(song.getTitle(), 40);
   g.drawString(t, (1080 - g.getFontMetrics().stringWidth(t)) / 2, 850);
   g.setFont(var32);
   g.setColor(new Color(242, 244, 247, 190));
   var var34: Int = 850 + 52;
   val a: java.lang.String = StringsKt.take(ComponentsKt.artistsOf(song), 48);
   g.drawString(a, (1080 - g.getFontMetrics().stringWidth(a)) / 2, var34);
   g.setFont(lyric);
   g.setColor(new Color(255, 255, 255));
   var34 = var34 + 110;
   val `$this$forEach$iv`: java.lang.Iterable = lines;
   val var18: java.util.Collection = new ArrayList();

   for (Object element$iv$iv : $this$filter$iv) {
      if (!StringsKt.isBlank(text as java.lang.String)) {
         var18.add(text);
      }
   }

   for (Object element$iv : $this$filter$iv) {
      val var45: java.lang.String = if ((var41 as java.lang.String).length() > 38)
         "${StringsKt.take(var41 as java.lang.String, 36)}…"
         else
         var41 as java.lang.String;
      g.drawString(var45, (w - g.getFontMetrics().stringWidth(var45)) / 2, var34);
      var34 += 64;
   }

   var var38: Any;
   try {
      var38 = Result.constructor-impl(ImageIO.read(Engine.class.getResourceAsStream("/logo.png")));
   } catch (var24: java.lang.Throwable) {
      var38 = Result.constructor-impl(ResultKt.createFailure(var24));
   }

   val var46: BufferedImage = (if (Result.isFailure-impl(var38)) null else var38) as BufferedImage;
   if (var46 != null) {
      g.drawImage(var46, w / 2 - 150, 1350 - 130, 64, 64, null);
      g.setFont(loadFont("/fonts/PlusJakartaSans-ExtraBold.ttf", 0, 42.0F));
      g.setColor(new Color(242, 244, 247));
      g.drawString("Auralys", w / 2 - 70, 1350 - 83);
   }

   g.dispose();
   return out;
}

public fun copyImage(image: Image): Boolean {
   var var1: Any;
   try {
      Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new Transferable(image) {
         {
            this.$image = `$image`;
         }

         @Override
         public DataFlavor[] getTransferDataFlavors() {
            return new DataFlavor[]{DataFlavor.imageFlavor};
         }

         @Override
         public boolean isDataFlavorSupported(DataFlavor flavor) {
            return flavor == DataFlavor.imageFlavor;
         }

         @Override
         public Object getTransferData(DataFlavor flavor) {
            return this.$image;
         }
      }, null);
      var1 = Result.constructor-impl(Unit.INSTANCE);
   } catch (var3: java.lang.Throwable) {
      var1 = Result.constructor-impl(ResultKt.createFailure(var3));
   }

   return Result.isSuccess-impl(var1);
}

public fun shareSongCard(player: PlayerController) {
   val var10000: SongItem = player.getCurrent();
   if (var10000 == null) {
      Toasts.show$default(Toasts.INSTANCE, "Putar lagu dulu", false, null, null, 14, null);
   } else {
      Toasts.show$default(Toasts.INSTANCE, "Membuat kartu…", false, null, null, 14, null);
      val var2: Thread = new Thread(ExtrasKt::shareSongCard$lambda$1);
      var2.setDaemon(true);
      var2.start();
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1084565416, startOffset = 26948, endOffset = 28723)
public fun ShortcutsDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1084565416);
   ComposerKt.sourceInformation(`$composer`, "C(ShortcutsDialog)N(dismiss)499@27016L7,517@28038L640,526@28680L41,517@27995L726:Extras.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1084565416, `$dirty`, -1, "com.auralys.desktop.ShortcutsDialog (Extras.kt:498)");
      }

      val rows: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var9: Any = `$composer`.consume(rows);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      OverlayKt.DialogFrame(
         "Pintasan keyboard",
         null,
         ComposableLambdaKt.rememberComposableLambda(-1209597504, true, ExtrasKt::ShortcutsDialog$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(-1223847649, true, ExtrasKt::ShortcutsDialog$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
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

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(ExtrasKt::ShortcutsDialog$lambda$2);
   }
}

fun `MiniLyrics$lambda$0`(`$pos$delegate`: State<java.lang.Long>): Long {
   return (`$pos$delegate`.getValue() as java.lang.Number).longValue();
}

fun `pickMatch$titleOk`(wantTitle: java.lang.String, s: SongItem): Boolean {
   val title: java.lang.String = plain(s.getTitle());
   return title.length() > 0
      && wantTitle.length() > 0
      && (title == wantTitle || StringsKt.contains$default(title, wantTitle, false, 2, null) || StringsKt.contains$default(wantTitle, title, false, 2, null));
}

fun `pickMatch$artistOk`(wantArtist: java.lang.String, s: SongItem): Boolean {
   if (wantArtist.length() != 0) {
      var `$this$any$iv`: java.lang.Iterable = s.getArtists();
      val `element$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$any$iv`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `element$iv`.add(plain((`item$iv$iv` as Artist).getName()));
      }

      `$this$any$iv` = `element$iv` as java.util.List;
      var var10000: Boolean;
      if (`element$iv` as java.util.List is java.util.Collection && ((`element$iv` as java.util.List) as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         label73: {
            for (Object element$ivx : $this$map$iv) {
               if ((`element$ivx` as java.lang.String).length() > 0
                  && (
                     StringsKt.contains$default(wantArtist, `element$ivx` as java.lang.String, false, 2, null)
                        || StringsKt.contains$default(`element$ivx` as java.lang.String, wantArtist, false, 2, null)
                  )) {
                  var10000 = true;
                  break label73;
               }
            }

            var10000 = false;
         }
      }

      if (!var10000) {
         return false;
      }
   }

   return true;
}

fun `SpotifyImportDialog$lambda$1`(`$link$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$link$delegate` as State).getValue() as java.lang.String;
}

fun `SpotifyImportDialog$lambda$2`(`$link$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$link$delegate`.setValue(var1);
}

fun `SpotifyImportDialog$lambda$4`(`$progress$delegate`: MutableState<Pair<Integer, Integer>>): Pair<Integer, Integer> {
   return (`$progress$delegate` as State).getValue() as Pair<Integer, Integer>;
}

fun `SpotifyImportDialog$lambda$5`(`$progress$delegate`: MutableState<Pair<Integer, Integer>>, var1: Pair<Integer, Integer>) {
   `$progress$delegate`.setValue(var1);
}

fun `SpotifyImportDialog$lambda$7`(`$status$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$status$delegate` as State).getValue() as java.lang.String;
}

fun `SpotifyImportDialog$lambda$8`(`$status$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$status$delegate`.setValue(var1);
}

fun `SpotifyImportDialog$lambda$10`(`$failure$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$failure$delegate` as State).getValue() as java.lang.String;
}

fun `SpotifyImportDialog$lambda$11`(`$failure$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$failure$delegate`.setValue(var1);
}

fun `MiniPlayer$lambda$0$0$0$0$0$1$0$0`(`$player`: PlayerController): Unit {
   `$player`.previous();
   return Unit.INSTANCE;
}

fun `MiniPlayer$lambda$0$0$0$0$0$1$1$0`(`$player`: PlayerController): Unit {
   `$player`.toggle();
   return Unit.INSTANCE;
}

fun `MiniPlayer$lambda$0$0$0$0$0$1$3$0`(`$player`: PlayerController): Unit {
   PlayerController.next$default(`$player`, false, 1, null);
   return Unit.INSTANCE;
}

fun `MiniPlayer$lambda$0$0$0$0$1$0$0`(): Unit {
   Mini.INSTANCE.setActive(false);
   return Unit.INSTANCE;
}

fun `MiniPlayer$lambda$0$0$0$0$1$1$0$0`(it: Settings): Settings {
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
      !it.getMiniLyrics(),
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
      null,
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
      -67108865,
      -1,
      -1,
      1023,
      null
   );
}

fun `MiniPlayer$lambda$0$0$0$0$1$1$0`(): Unit {
   Store.INSTANCE.update(ExtrasKt::MiniPlayer$lambda$0$0$0$0$1$1$0$0);
   return Unit.INSTANCE;
}

fun `MiniPlayer$lambda$0$0$0$0$1$2$0`(`$host`: WindowHost): Unit {
   `$host`.minimize();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1037510111, startOffset = 3636, endOffset = 6408)
fun `MiniPlayer$lambda$0$0`(
   `$showLyrics`: Boolean, `$player`: PlayerController, `$song`: SongItem, `$skin`: Skin, `$host`: WindowHost, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C88@3650L2748:Extras.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1037510111, `$changed`, -1, "com.auralys.desktop.MiniPlayer.<anonymous>.<anonymous> (Extras.kt:88)");
      }

      val var164: Modifier = PaddingKt.padding-3ABfNKs(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)14)
      );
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var164);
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
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$MiniPlayer_u24lambda_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -906967350, "C89@3714L2619:Extras.kt#31dvcs");
      val `modifier$iv`: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$MiniPlayer_u24lambda_u240_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1898124374, "C90@3813L61,91@3895L29,92@3945L1647,113@5613L702:Extras.kt#31dvcs");
      ComponentsKt.Cover-y0ezcJw(
         if (`$song` != null) `$song`.getThumbnail() else null,
         Dp.constructor-impl((float)116),
         null,
         false,
         Dp.box-impl(Dp.constructor-impl((float)16)),
         true,
         `$composer`,
         221232,
         12
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)16)), `$composer`, 6);
      var var168: Modifier = RowScope.weight$default(`$this$MiniPlayer_u24lambda_u240_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      var `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var168);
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

      var var270: java.lang.String;
      label142: {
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
         val `$this$MiniPlayer_u24lambda_u240_u240_u240_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -367395569, "C93@3999L110,94@4134L124,95@4283L1247,111@5555L15:Extras.kt#31dvcs");
         if (`$song` != null) {
            var270 = `$song`.getTitle();
            if (var270 != null) {
               break label142;
            }
         }

         var270 = "Pilih lagu untuk mulai";
      }

      label137: {
         TextKt.Text-Nvy7gAk(
            var270,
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
         if (`$song` != null) {
            var270 = ComponentsKt.artistsOf(`$song`);
            if (var270 != null) {
               break label137;
            }
         }

         var270 = "";
      }

      TextKt.Text-Nvy7gAk(
         var270,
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
      val var194: Vertical = Alignment.Companion.getCenterVertically();
      val var202: HorizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8));
      var var211: Any = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null);
      val var217: Horizontal = var202 as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var217, var194, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3);
      val `$changed$iv$ivxxx`: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)var211);
      val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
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
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 438 shr 6;
      val `$this$MiniPlayer_u24lambda_u240_u240_u240_u240_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1533372000, "C96@4508L21,96@4458L86,97@4599L19,97@4585L73,98@4687L710,109@5472L17,109@5426L78:Extras.kt#31dvcs"
      );
      val var273: ImageVector = SkipPreviousKt.getSkipPrevious(Rounded.INSTANCE);
      var var283: java.lang.String = "Sebelumnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1890198462, "CC(remember):Extras.kt#9igjgp");
      val `$i$f$getDp`: Boolean = `$composer`.changedInstance(`$player`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`$i$f$getDp` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var132: Function0 = ExtrasKt::MiniPlayer$lambda$0$0$0$0$0$1$0$0;
         var283 = "Sebelumnya";
         `$composer`.updateRememberedValue(var132);
         var10002 = var132;
      }

      val touch: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var273, var283, touch, null, null, Dp.constructor-impl((float)36), 0.0F, false, false, `$composer`, 196656, 472);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1890195552, "CC(remember):Extras.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changedInstance(`$player`);
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var270 = (java.lang.String)`it$ivxx`;
      } else {
         val `value$iv`: Any = ExtrasKt::MiniPlayer$lambda$0$0$0$0$0$1$1$0;
         `$composer`.updateRememberedValue(`value$iv`);
         var270 = (java.lang.String)`value$iv`;
      }

      var var234: Function0 = var270 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var236: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)42))
               .then(MotionKt.rememberTouch(var234, false, 1.07F, 0.9F, null, `$composer`, 3456, 18).getModifier()),
            RoundedCornerShapeKt.getCircleShape() as androidx.compose.ui.graphics.Shape
         ),
         `$skin`.getInk-0d7_KjU(),
         null,
         2,
         null
      );
      val var240: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivxxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var240, false);
      val `$changed$iv$ivxxxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var236);
      val `factory$iv$iv$ivxxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxxx`: Int = 6 or 896 and `$changed$iv$ivxxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$MiniPlayer_u24lambda_u240_u240_u240_u240_u240_u241_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -953629936, "C:Extras.kt#31dvcs");
      val ink: Long = `$skin`.getOnInk-0d7_KjU();
      if (`$player`.getLoading()) {
         `$composer`.startReplaceGroup(-953566077);
         ComposerKt.sourceInformation(`$composer`, "104@5050L80");
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
            ink,
            Dp.constructor-impl((float)2),
            0L,
            0,
            0.0F,
            `$composer`,
            390,
            56
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-953372482);
         ComposerKt.sourceInformation(`$composer`, "106@5208L125");
         IconKt.Icon-ww6aTOc(
            if (`$player`.getPlaying()) PauseKt.getPause(Rounded.INSTANCE) else PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)26)),
            ink,
            `$composer`,
            432,
            0
         );
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var279: ImageVector = SkipNextKt.getSkipNext(Rounded.INSTANCE);
      var283 = "Berikutnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1890167618, "CC(remember):Extras.kt#9igjgp");
      `invalid$ivx` = `$composer`.changedInstance(`$player`);
      `it$ivxx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var255: Function0 = ExtrasKt::MiniPlayer$lambda$0$0$0$0$0$1$3$0;
         var283 = "Berikutnya";
         `$composer`.updateRememberedValue(var255);
         var10002 = var255;
      }

      var234 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var279, var283, var234, null, null, Dp.constructor-impl((float)36), 0.0F, false, false, `$composer`, 196656, 472);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      AppKt.SeekBar(`$player`, `$composer`, PlayerController.$stable);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var176: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var168 = Modifier.Companion as Modifier;
      `measurePolicy$ivxx` = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), var176, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      `$changed$iv$ivxx` = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var168);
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

      val `$this$Layout_u24lambda_u240$iv$ivxxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val var188: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val var190: Int = 6 or 112 and 384 shr 6;
      val var191: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -855744682, "C114@5760L23,114@5698L118,115@5893L57,115@5841L163,117@6241L19,117@6167L126:Extras.kt#31dvcs"
      );
      val var280: ImageVector = OpenInFullKt.getOpenInFull(Rounded.INSTANCE);
      var283 = "Kembali ke jendela penuh";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 249491409, "CC(remember):Extras.kt#9igjgp");
      var211 = `$composer`.rememberedValue();
      if (var211 === Composer.Companion.getEmpty()) {
         val `$composer$iv`: Function0 = ExtrasKt::MiniPlayer$lambda$0$0$0$0$1$0$0;
         var283 = "Kembali ke jendela penuh";
         `$composer`.updateRememberedValue(`$composer$iv`);
         var10002 = `$composer$iv`;
      } else {
         var10002 = var211;
      }

      var var225: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var280, var283, var225, null, null, Dp.constructor-impl((float)34), Dp.constructor-impl((float)18), false, false, `$composer`, 1769904, 408
      );
      val var281: ImageVector = androidx.compose.material.icons.rounded.LyricsKt.getLyrics(Rounded.INSTANCE);
      var283 = "Lirik di mode mini";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 249495699, "CC(remember):Extras.kt#9igjgp");
      var211 = `$composer`.rememberedValue();
      if (var211 === Composer.Companion.getEmpty()) {
         val var223: Function0 = ExtrasKt::MiniPlayer$lambda$0$0$0$0$1$1$0;
         var283 = "Lirik di mode mini";
         `$composer`.updateRememberedValue(var223);
         var10002 = var223;
      } else {
         var10002 = var211;
      }

      var225 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var281, var283, var225, null, null, Dp.constructor-impl((float)34), Dp.constructor-impl((float)18), false, `$showLyrics`, `$composer`, 1769904, 152
      );
      val var282: ImageVector = CloseKt.getClose(Rounded.INSTANCE);
      var283 = "Sembunyikan ke taskbar (musik tetap main)";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 249506797, "CC(remember):Extras.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(`$host`);
      var211 = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && var211 != Composer.Companion.getEmpty()) {
         var10002 = var211;
      } else {
         val var224: Function0 = ExtrasKt::MiniPlayer$lambda$0$0$0$0$1$2$0;
         var283 = "Sembunyikan ke taskbar (musik tetap main)";
         `$composer`.updateRememberedValue(var224);
         var10002 = var224;
      }

      var225 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var282, var283, var225, null, null, Dp.constructor-impl((float)34), Dp.constructor-impl((float)18), false, false, `$composer`, 1769520, 408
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
      if (`$showLyrics`) {
         `$composer`.startReplaceGroup(386467197);
         ComposerKt.sourceInformation(`$composer`, "120@6366L18");
         MiniLyrics(`$player`, `$composer`, PlayerController.$stable);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-904401481);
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

   return Unit.INSTANCE;
}

fun `MiniPlayer$lambda$1`(`$player`: PlayerController, `$host`: WindowHost, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MiniPlayer(`$player`, `$host`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MiniLyrics$lambda$5$0$0$0`(it: Int): Int {
   return it / 2;
}

fun `MiniLyrics$lambda$5$0$0$1`(it: Int): Int {
   return -it / 2;
}

fun AnimatedContentTransitionScope.`MiniLyrics$lambda$5$0$0`(): ContentTransform {
   return AnimatedContentKt.togetherWith(
      EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
         .plus(
            EnterExitTransitionKt.slideInVertically(
               AnimationSpecKt.tween$default(300, 0, null, 6, null) as FiniteAnimationSpec, ExtrasKt::MiniLyrics$lambda$5$0$0$0
            )
         ),
      EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(160, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
         .plus(
            EnterExitTransitionKt.slideOutVertically(
               AnimationSpecKt.tween$default(220, 0, null, 6, null) as FiniteAnimationSpec, ExtrasKt::MiniLyrics$lambda$5$0$0$1
            )
         )
   );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1749829443, startOffset = 8023, endOffset = 8310)
fun `MiniLyrics$lambda$5$1`(`$skin`: Skin, `$this$AnimatedContent`: AnimatedContentScope, line: java.lang.String, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(line)153@8045L255:Extras.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 48) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(line)) 32 else 16);
   }

   if (`$composer`.shouldExecute((`$dirty` and 145) != 144, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1749829443, `$dirty`, -1, "com.auralys.desktop.MiniLyrics.<anonymous>.<anonymous> (Extras.kt:153)");
      }

      TextKt.Text-Nvy7gAk(
         line,
         SizeKt.heightIn-VpY3zN4$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)26), 0.0F, 2, null
         ),
         `$skin`.getText-0d7_KjU(),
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
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getTitle(),
            0L,
            TextUnitKt.getSp(19),
            FontWeight.Companion.getBold(),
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
            TextUnitKt.getSp(24),
            null,
            null,
            null,
            0,
            0,
            null,
            16646137,
            null
         ),
         `$composer`,
         48 or 14 and `$dirty` shr 3,
         24960,
         110584
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `MiniLyrics$lambda$6`(`$player`: PlayerController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MiniLyrics(`$player`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `importSpotify$lambda$0`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `importLink$lambda$0`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun DisposableEffectScope.`SpotifyImportDialog$lambda$13$0`(): DisposableEffectResult {
   return new ExtrasKt$SpotifyImportDialog$lambda$13$0$$inlined$onDispose$1();
}

fun `SpotifyImportDialog$lambda$14$0`(
   `$scope`: CoroutineScope,
   `$progress$delegate`: MutableState,
   `$link$delegate`: MutableState,
   `$failure$delegate`: MutableState,
   `$status$delegate`: MutableState,
   `$dismiss`: Function0,
   `$nav`: Nav
): Unit {
   if (SpotifyImportDialog$lambda$4(`$progress$delegate`) == null && !StringsKt.isBlank(SpotifyImportDialog$lambda$1(`$link$delegate`))) {
      SpotifyImportDialog$lambda$11(`$failure$delegate`, null);
      SpotifyImportDialog$lambda$5(`$progress$delegate`, TuplesKt.to(0, 1));
      val address: java.lang.String = StringsKt.trim(SpotifyImportDialog$lambda$1(`$link$delegate`)).toString();
      BuildersKt.launch$default(
         `$scope`,
         null,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
               address, `$status$delegate`, `$progress$delegate`, `$dismiss`, `$nav`, `$failure$delegate`, null
            ) {
               Object L$1;
               int label;

               {
                  super(2, `$completionx`);
                  this.$address = `$address`;
                  this.$status$delegate = `$status$delegate`;
                  this.$progress$delegate = `$progress$delegate`;
                  this.$dismiss = `$dismiss`;
                  this.$nav = `$nav`;
                  this.$failure$delegate = `$failure$delegate`;
               }

               // $VF: Handled exception range with multiple entry points by splitting it
               // $VF: Duplicated exception handlers to handle obfuscated exceptions
               public final Object invokeSuspend(Object $result) {
                  var var31: CoroutineScope;
                  label63: {
                     val `$this$launch`: CoroutineScope = this.L$0 as CoroutineScope;
                     val var23: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var3x: CoroutineScope = `$this$launch`;
                           val var4: java.lang.String = this.$address;
                           val var5: MutableState = this.$status$delegate;
                           val var6: MutableState = this.$progress$delegate;

                           try {
                              val var10001: Function1 = <unrepresentable>::invokeSuspend$lambda$0$0;
                              val var10002: Function2 = <unrepresentable>::invokeSuspend$lambda$0$1;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$launch`);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(var3x);
                              this.label = 1;
                              var10000 = ExtrasKt.importLink(var4, var10001, var10002, this);
                           } catch (var25: java.lang.Throwable) {
                              var31 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var25));
                              break label63;
                           }

                           if (var10000 === var23) {
                              return var23;
                           }
                           break;
                        case 1:
                           var31 = this.L$1 as CoroutineScope;

                           try {
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = `$result`;
                              break;
                           } catch (var26: java.lang.Throwable) {
                              var31 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var26));
                              break label63;
                           }
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     try {
                        var31 = (CoroutineScope)Result.constructor-impl(var10000 as ImportResult);
                     } catch (var24: java.lang.Throwable) {
                        var31 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var24));
                     }
                  }

                  val var28: Function0 = this.$dismiss;
                  val var29: Nav = this.$nav;
                  val var30: MutableState = this.$failure$delegate;
                  val var32: MutableState = this.$progress$delegate;
                  val var34: MutableState = this.$failure$delegate;
                  val var9: MutableState = this.$progress$delegate;
                  val var10: MutableState = this.$status$delegate;
                  val var38: java.lang.Throwable = Result.exceptionOrNull-impl(var31);
                  if (var38 == null) {
                     val it: ImportResult = var31 as ImportResult;
                     val name: java.lang.String = (var31 as ImportResult).component1();
                     val songs: java.util.List = (var31 as ImportResult).component2();
                     val warning: java.lang.String = it.component3();
                     if (songs.isEmpty()) {
                        ExtrasKt.access$SpotifyImportDialog$lambda$11(var30, "Tidak ada lagu yang cocok ditemukan di YouTube Music");
                        ExtrasKt.access$SpotifyImportDialog$lambda$5(var32, null);
                     } else {
                        val p: UserPlaylist = Store.createPlaylist$default(Store.INSTANCE, name, null, 2, null);

                        val `$this$forEach$iv`: java.lang.Iterable;
                        for (Object element$iv : $this$forEach$iv) {
                           Store.INSTANCE.addToPlaylist(p.getId(), `element$iv` as SongItem);
                        }

                        Toasts.show$default(Toasts.INSTANCE, "${songs.size()} lagu diimpor ke \"$name\"", false, null, null, 14, null);
                        if (warning != null) {
                           Toasts.show$default(Toasts.INSTANCE, warning, true, null, null, 12, null);
                        }

                        var28.invoke();
                        var29.root(new Route.Local(p.getId()));
                     }
                  } else {
                     ExtrasKt.access$SpotifyImportDialog$lambda$11(
                        var34,
                        if (var38 is CancellationException)
                           "Impor dibatalkan"
                           else
                           StringsKt.removePrefix(Errors.INSTANCE.friendly(var38, "mengimpor"), "Gagal mengimpor: ")
                     );
                     ExtrasKt.access$SpotifyImportDialog$lambda$5(var9, null);
                     ExtrasKt.access$SpotifyImportDialog$lambda$8(var10, null);
                  }

                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(
                     this.$address, this.$status$delegate, this.$progress$delegate, this.$dismiss, this.$nav, this.$failure$delegate, `$completion`
                  );
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               private static final Unit invokeSuspend$lambda$0$0(MutableState $status$delegate, java.lang.String it) {
                  ExtrasKt.access$SpotifyImportDialog$lambda$8(`$status$delegate`, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invokeSuspend$lambda$0$1(MutableState $status$delegate, MutableState $progress$delegate, int d, int t) {
                  ExtrasKt.access$SpotifyImportDialog$lambda$8(`$status$delegate`, null);
                  ExtrasKt.access$SpotifyImportDialog$lambda$5(`$progress$delegate`, TuplesKt.to(d, t));
                  return Unit.INSTANCE;
               }
            }
         ) as Function2,
         3,
         null
      );
   }

   return Unit.INSTANCE;
}

fun `SpotifyImportDialog$lambda$15$0$0`(`$link$delegate`: MutableState, it: java.lang.String): Unit {
   SpotifyImportDialog$lambda$2(`$link$delegate`, it);
   return Unit.INSTANCE;
}

fun `SpotifyImportDialog$lambda$16`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SpotifyImportDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `shareSongCard$lambda$1`(`$player`: PlayerController, `$song`: SongItem) {
   var var2: Any;
   try {
      val image: LyricsState = `$player`.getLyrics();
      var var10000: java.util.List;
      switch (SwitchBootstraps.typeSwitch<"typeSwitch",LyricsState.Synced,LyricsState.Plain>(l, 0)) {
         case 0:
            val it: Long = `$player`.livePosition() + `$player`.getLyricOffsetMs();
            val `$this$map$iv`: java.util.List = (image as LyricsState.Synced).getLines();
            val `$this$mapTo$iv$iv`: java.util.ListIterator = `$this$map$iv`.listIterator(`$this$map$iv`.size());

            while (true) {
               if (`$this$mapTo$iv$iv`.hasPrevious()) {
                  if ((`$this$mapTo$iv$iv`.previous() as LyricLine).getMs() > it) {
                     continue;
                  }

                  var31 = `$this$mapTo$iv$iv`.nextIndex();
                  break;
               }

               var31 = -1;
               break;
            }

            val var25: java.lang.Iterable = CollectionsKt.take(
               CollectionsKt.drop((image as LyricsState.Synced).getLines(), RangesKt.coerceAtLeast(var31, 0)), 4
            );
            val var28: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var25, 10));

            for (Object item$iv$iv : $this$map$iv) {
               var28.add((`item$iv$iv` as LyricLine).getText());
            }

            var10000 = var28 as java.util.List;
            break;
         case 1:
            var10000 = CollectionsKt.take(StringsKt.lines((image as LyricsState.Plain).getText()), 3);
            break;
         default:
            var10000 = CollectionsKt.emptyList();
      }

      val var23: BufferedImage = renderSongCard(`$song`, var10000);
      val dir: File = KnownFolders.INSTANCE.picturesAuralys();
      ImageIO.write(var23, "png", new File(dir, "Kartu-${StringsKt.take(new Regex("[\\\\/:*?\"<>|]").replace(`$song`.getTitle(), "_"), 40)}.png"));
      Toasts.show$default(
         Toasts.INSTANCE,
         if (copyImage(var23))
            "Kartu tersimpan di ${dir.getPath()} dan disalin"
            else
            "Kartu tersimpan di ${dir.getPath()} (clipboard sedang dipakai program lain)",
         false,
         null,
         null,
         14,
         null
      );
      var2 = Result.constructor-impl(Unit.INSTANCE);
   } catch (var21: java.lang.Throwable) {
      var2 = Result.constructor-impl(ResultKt.createFailure(var21));
   }

   val var32: java.lang.Throwable = Result.exceptionOrNull-impl(var2);
   if (var32 != null) {
      Toasts.show$default(Toasts.INSTANCE, "Gagal membuat kartu: ${var32.getMessage()}", true, null, null, 12, null);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1209597504, startOffset = 28038, endOffset = 28678)
fun `ShortcutsDialog$lambda$0`(`$rows`: java.util.List, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C518@28130L21,518@28048L624:Extras.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1209597504, `$changed`, -1, "com.auralys.desktop.ShortcutsDialog.<anonymous> (Extras.kt:518)");
      }

      val var77: Modifier = ScrollKt.verticalScroll$default(
         SizeKt.heightIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)400), 1, null),
         ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
         false,
         null,
         false,
         14,
         null
      );
      val var79: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var79, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$ShortcutsDialog_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1283505250, "C:Extras.kt#31dvcs");
      `$composer`.startReplaceGroup(235691424);
      ComposerKt.sourceInformation(`$composer`, "*520@28266L382");

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val keys: java.lang.String = (`element$iv` as Pair).component1() as java.lang.String;
         val what: java.lang.String = (`element$iv` as Pair).component2() as java.lang.String;
         val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
            Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composerx`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$iv`);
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
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$ShortcutsDialog_u24lambda_u240_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -741257396, "C521@28340L161,522@28522L108:Extras.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            keys,
            PaddingKt.padding-VpY3zN4(
               BackgroundKt.background-bw27NRU$default(
                  ClipKt.clip(
                     SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)170)),
                     RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.ui.graphics.Shape
                  ),
                  `$skin`.getHover-0d7_KjU(),
                  null,
                  2,
                  null
               ),
               Dp.constructor-impl((float)12),
               Dp.constructor-impl((float)6)
            ),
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
            `$composerx`,
            0,
            0,
            131068
         );
         TextKt.Text-Nvy7gAk(
            what,
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)14), 0.0F, 0.0F, 0.0F, 14, null),
            `$skin`.getMuted-0d7_KjU(),
            null,
            TextUnitKt.getSp(14),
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
            `$composerx`,
            24624,
            0,
            131048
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

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1223847649, startOffset = 28680, endOffset = 28721)
fun `ShortcutsDialog$lambda$1`(`$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C526@28682L37:Extras.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1223847649, `$changed`, -1, "com.auralys.desktop.ShortcutsDialog.<anonymous> (Extras.kt:526)");
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ShortcutsDialog$lambda$2`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ShortcutsDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$findKey`(e: JsonElement, key: java.lang.String): JsonElement {
   return findKey(e, key);
}

@JvmSynthetic
fun `access$matchTracks`(name: java.lang.String, tracks: java.util.List, onProgress: Function2, warning: java.lang.String, `$completion`: Continuation): Any {
   return matchTracks(name, tracks, onProgress, warning, `$completion`);
}

@JvmSynthetic
fun `access$pickMatch`(t: SpotifyTrack, results: java.util.List): SongItem {
   return pickMatch(t, results);
}

@JvmSynthetic
fun `access$fetchPage`(url: java.lang.String, language: java.lang.String): java.lang.String {
   return fetchPage(url, language);
}

@JvmSynthetic
fun `access$collectApple`(e: JsonElement, out: java.util.List, seen: java.util.Set) {
   collectApple(e, out, seen);
}

@JvmSynthetic
fun `access$SpotifyImportDialog$lambda$4`(`$progress$delegate`: MutableState): Pair {
   return SpotifyImportDialog$lambda$4(`$progress$delegate`);
}

@JvmSynthetic
fun `access$SpotifyImportDialog$lambda$11`(`$failure$delegate`: MutableState, var1: java.lang.String) {
   SpotifyImportDialog$lambda$11(`$failure$delegate`, var1);
}

@JvmSynthetic
fun `access$SpotifyImportDialog$lambda$5`(`$progress$delegate`: MutableState, var1: Pair) {
   SpotifyImportDialog$lambda$5(`$progress$delegate`, var1);
}

@JvmSynthetic
fun `access$SpotifyImportDialog$lambda$8`(`$status$delegate`: MutableState, var1: java.lang.String) {
   SpotifyImportDialog$lambda$8(`$status$delegate`, var1);
}
