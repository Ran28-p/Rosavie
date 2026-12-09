
package com.auralys.desktop

import androidx.compose.animation.AnimatedContentKt
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.CrossfadeKt
import androidx.compose.animation.EnterExitTransitionKt
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimatableKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.FocusableKt
import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.BoxWithConstraintsKt
import androidx.compose.foundation.layout.BoxWithConstraintsScope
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
import androidx.compose.foundation.lazy.LazyListStateKt
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Outlined
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.outlined.QueueMusicKt
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
import androidx.compose.material.icons.outlined.BarChartKt
import androidx.compose.material.icons.outlined.DownloadKt
import androidx.compose.material.icons.outlined.ExploreKt
import androidx.compose.material.icons.outlined.HistoryKt
import androidx.compose.material.icons.outlined.HomeKt
import androidx.compose.material.icons.outlined.LibraryMusicKt
import androidx.compose.material.icons.outlined.SettingsKt
import androidx.compose.material.icons.rounded.CloseKt
import androidx.compose.material.icons.rounded.FavoriteBorderKt
import androidx.compose.material.icons.rounded.FavoriteKt
import androidx.compose.material.icons.rounded.GraphicEqKt
import androidx.compose.material.icons.rounded.KeyboardArrowDownKt
import androidx.compose.material.icons.rounded.PauseKt
import androidx.compose.material.icons.rounded.PictureInPictureAltKt
import androidx.compose.material.icons.rounded.PlayArrowKt
import androidx.compose.material.icons.rounded.RemoveCircleOutlineKt
import androidx.compose.material.icons.rounded.RepeatKt
import androidx.compose.material.icons.rounded.RepeatOneKt
import androidx.compose.material.icons.rounded.SearchKt
import androidx.compose.material.icons.rounded.ShuffleKt
import androidx.compose.material.icons.rounded.SkipNextKt
import androidx.compose.material.icons.rounded.SkipPreviousKt
import androidx.compose.material.icons.rounded.VolumeOffKt
import androidx.compose.material.icons.rounded.VolumeUpKt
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
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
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
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.FocusRequesterModifierKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.RectangleShapeKt
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.KeyEvent_desktopKt
import androidx.compose.ui.input.key.KeyInputModifierKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.island.IslandNav
import com.auralys.desktop.poster.PosterScreenKt
import com.kashif_e.backdrop.backdrops.LayerBackdrop
import com.kashif_e.backdrop.backdrops.LayerBackdropKt
import com.kashif_e.backdrop.backdrops.LayerBackdropModifierKt
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import java.util.HashSet
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt

private final val SidebarWidth: Dp
private final val BarHeight: Dp
private float SidebarWidth = Dp.constructor-impl((float)232);
private float BarHeight = Dp.constructor-impl((float)88);

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1006731741, startOffset = 5722, endOffset = 17417)
public fun App(
   player: PlayerController,
   host: WindowHost = ...,
   startRoute: Route = ...,
   startQueue: Boolean = ...,
   startNowPlaying: Boolean = ...,
   searchOverride: SearchModel? = ...
) {
   `$composer` = `$composer`.startRestartGroup(1006731741);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(App)N(player,host,startRoute,startQueue,startNowPlaying,searchOverride)126@5966L24,127@6005L36,129@6130L39,130@6192L44,131@6258L22,133@6433L150,133@6364L219,138@6790L125,138@6763L152,145@6993L27,145@6982L38,146@7041L44,147@7105L23,148@7145L29,150@7278L27,151@7331L40,151@7310L61,153@7396L10019,153@7377L10038:App.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((var8 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(host) else `$composer`.changedInstance(host))) 32 else 16;
   }

   if ((var8 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(startRoute) else `$composer`.changedInstance(startRoute))) 256 else 128;
   }

   if ((var8 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(startQueue)) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(startNowPlaying)) 16384 else 8192;
   }

   if ((var8 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if ((if ((`$changed` and 262144) == 0) `$composer`.changed(searchOverride) else `$composer`.changedInstance(searchOverride)))
         131072
         else
         65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 2) != 0) {
         host = NoWindowHost.INSTANCE;
      }

      if ((var8 and 4) != 0) {
         startRoute = Route.Home.INSTANCE;
      }

      if ((var8 and 8) != 0) {
         startQueue = false;
      }

      if ((var8 and 16) != 0) {
         startNowPlaying = false;
      }

      if ((var8 and 32) != 0) {
         searchOverride = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1006731741, `$dirty`, -1, "com.auralys.desktop.App (App.kt:125)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      var focus: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (focus === Composer.Companion.getEmpty()) {
         val var87: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var87);
         var10000 = (Nav)var87;
      } else {
         var10000 = (Nav)focus;
      }

      val `invalid$iv`: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101570593, "CC(remember):App.kt#9igjgp");
      var skin: Any = `$composer`.rememberedValue();
      if (skin === Composer.Companion.getEmpty()) {
         focus = new Nav(startRoute, player);
         `$composer`.updateRememberedValue(focus);
         var10000 = focus;
      } else {
         var10000 = skin;
      }

      val search: Nav = var10000 as Nav;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (searchOverride == null) {
         `$composer`.startReplaceGroup(-210978714);
         ComposerKt.sourceInformation(`$composer`, "128@6077L31");
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1101572892, "CC(remember):App.kt#9igjgp");
         focus = `$composer`.rememberedValue();
         if (focus === Composer.Companion.getEmpty()) {
            val var88: Any = new SearchModel(`invalid$iv`);
            `$composer`.updateRememberedValue(var88);
            var10000 = var88;
         } else {
            var10000 = focus;
         }

         val var36: SearchModel = var10000 as SearchModel;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
         var10000 = var36;
      } else {
         `$composer`.startReplaceGroup(1101572334);
         `$composer`.endReplaceGroup();
         var10000 = searchOverride;
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101574596, "CC(remember):App.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var79: Any = SnapshotStateKt.mutableStateOf$default(startQueue, null, 2, null);
         `$composer`.updateRememberedValue(var79);
         var10000 = var79;
      } else {
         var10000 = `it$ivx`;
      }

      val var34: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101576585, "CC(remember):App.kt#9igjgp");
      focus = `$composer`.rememberedValue();
      if (focus === Composer.Companion.getEmpty()) {
         val var89: Any = SnapshotStateKt.mutableStateOf$default(startNowPlaying, null, 2, null);
         `$composer`.updateRememberedValue(var89);
         var10000 = var89;
      } else {
         var10000 = focus;
      }

      val var37: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = search;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101578675, "CC(remember):App.kt#9igjgp");
      focus = `$composer`.rememberedValue();
      var var125: Any;
      if (focus === Composer.Companion.getEmpty()) {
         var125 = AppKt::App$lambda$8$0;
         var10000 = search;
         `$composer`.updateRememberedValue(var125);
         var125 = var125;
      } else {
         var125 = focus;
      }

      val var38: Function0 = var125 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000.setOnNavigate(var38);
      val var117: java.lang.Long = IslandNav.INSTANCE.getSettingsRequest();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101584403, "CC(remember):App.kt#9igjgp");
      val var49: Boolean = `$composer`.changedInstance(search);
      focus = `$composer`.rememberedValue();
      if (!var49 && focus != Composer.Companion.getEmpty()) {
         var125 = focus;
      } else {
         var125 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(search, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$nav = `$nav`;
            }

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (IslandNav.INSTANCE.getSettingsRequest() != 0L) {
                        this.$nav.root(new Route.Settings(9));
                     }

                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$nav, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var125);
         var125 = var125;
      }

      val var39: Function2 = var125 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var117, var39, `$composer`, 0);
      val var40: Appearance = Appearances.INSTANCE.parse(Store.INSTANCE.getSettings().getAppearance());
      var var118: Appearance = var40;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101595802, "CC(remember):App.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var40.ordinal());
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var125 = `it$ivxx`;
      } else {
         var125 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var40, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$appearance = `$appearance`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               while (this.$appearance == Appearance.SYSTEM) {
                  SystemTheme.INSTANCE.refresh();
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (DelayKt.delay(3000L, var10001) === var2) {
                     return var2;
                  }
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$appearance, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         var118 = var40;
         `$composer`.updateRememberedValue(var125);
         var125 = var125;
      }

      skin = var125 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var118, (Function2)skin, `$composer`, 0);
      skin = Appearances.INSTANCE.current();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101602200, "CC(remember):App.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(var10000);
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10000 = (Nav)`it$ivxxx`;
      } else {
         val `$i$f$cache`: Any = AppKt::App$lambda$11$0;
         `$composer`.updateRememberedValue(`$i$f$cache`);
         var10000 = (Nav)`$i$f$cache`;
      }

      val var50: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.SideEffect(var50, `$composer`, 0);
      val var120: SongItem = player.getCurrent();
      val var51: Color = CoverTintKt.rememberCoverTint(if (var120 != null) var120.getThumbnail() else null, `$composer`, 0);
      `it$ivx` = LayerBackdropKt.rememberLayerBackdrop(null, `$composer`, 0, 1);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101607066, "CC(remember):App.kt#9igjgp");
      val `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxx` === Composer.Companion.getEmpty()) {
         val var105: Any = new FocusRequester();
         `$composer`.updateRememberedValue(var105);
         var10000 = (Nav)var105;
      } else {
         var10000 = (Nav)`it$ivxxxx`;
      }

      `it$ivxx` = var10000 as FocusRequester;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101611320, "CC(remember):App.kt#9igjgp");
      var `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         val var108: Any = new HashSet();
         `$composer`.updateRememberedValue(var108);
         var10000 = (Nav)var108;
      } else {
         var10000 = (Nav)`it$ivxxxxx`;
      }

      `it$ivxxx` = var10000 as HashSet;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var123: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1101613029, "CC(remember):App.kt#9igjgp");
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         var125 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>((FocusRequester)`it$ivxx`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$focus = `$focus`;
            }

            public final Object invokeSuspend(Object $result) {
               val `$this$LaunchedEffect`: CoroutineScope = this.L$0 as CoroutineScope;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var4: FocusRequester = this.$focus;

                     try {
                        val var8: Any = Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(var4, 0, 1, null)));
                     } catch (var7: java.lang.Throwable) {
                        val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
                     }

                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               val var3: Function2 = new <anonymous constructor>(this.$focus, `$completion`);
               var3.L$0 = value;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var125);
         var125 = var125;
      } else {
         var125 = `it$ivxxxxx`;
      }

      val var86: Function2 = var125 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var123, var86, `$composer`, 6);
      SkinKt.AuralysTheme(
         (Skin)skin,
         ComposableLambdaKt.rememberComposableLambda(-2106902327, true, AppKt::App$lambda$15, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var124: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var124 != null) {
      var124.updateScope(AppKt::App$lambda$16);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1394662383, startOffset = 17439, endOffset = 19801)
private fun Page(route: Route, search: SearchModel, playing: String?) {
   `$composer` = `$composer`.startRestartGroup(1394662383);
   ComposerKt.sourceInformation(`$composer`, "C(Page)N(route,search,playing):App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(search) else `$composer`.changedInstance(search))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(playing)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1394662383, `$dirty`, -1, "com.auralys.desktop.Page (App.kt:300)");
      }

      if (route == Route.Home.INSTANCE) {
         `$composer`.startReplaceGroup(240757083);
         ComposerKt.sourceInformation(`$composer`, "302@17544L12");
         ScreensKt.HomeScreen(`$composer`, 0);
         `$composer`.endReplaceGroup();
      } else if (route == Route.Explore.INSTANCE) {
         `$composer`.startReplaceGroup(240758302);
         ComposerKt.sourceInformation(`$composer`, "303@17582L15");
         ScreensKt.ExploreScreen(`$composer`, 0);
         `$composer`.endReplaceGroup();
      } else if (route == Route.Search.INSTANCE) {
         `$composer`.startReplaceGroup(240759596);
         ComposerKt.sourceInformation(`$composer`, "304@17622L29");
         ScreensKt.SearchScreen(search, playing, `$composer`, SearchModel.$stable or 14 and `$dirty` shr 3 or 112 and `$dirty` shr 3);
         `$composer`.endReplaceGroup();
      } else if (route is Route.Library) {
         `$composer`.startReplaceGroup(240761452);
         ComposerKt.sourceInformation(`$composer`, "305@17680L29");
         LibraryScreenKt.LibraryScreen(route as Route.Library, playing, `$composer`, Route.Library.$stable or 14 and `$dirty` or 112 and `$dirty` shr 3);
         `$composer`.endReplaceGroup();
      } else if (route == Route.Liked.INSTANCE) {
         `$composer`.startReplaceGroup(240763302);
         ComposerKt.sourceInformation(`$composer`, "306@17733L183");
         val var28: java.lang.Iterable = Store.INSTANCE.getLiked() as java.lang.Iterable;
         val var35: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var28, 10));

         for (Object item$iv$iv : var28) {
            var35.add(StoreKt.toSong(var47 as SavedSong));
         }

         DetailScreensKt.SongCollection(
            "Disukai",
            "lagu yang kamu suka",
            var35 as MutableList<SongItem>,
            playing,
            "Belum ada lagu yang kamu suka",
            "Tekan ikon hati pada lagu mana pun.",
            null,
            null,
            true,
            `$composer`,
            100884534 or 7168 and `$dirty` shl 3,
            192
         );
         `$composer`.endReplaceGroup();
      } else if (route == Route.History.INSTANCE) {
         `$composer`.startReplaceGroup(240771195);
         ComposerKt.sourceInformation(`$composer`, "308@17954L1004");
         val var27: java.lang.Iterable = Store.recentSongs$default(Store.INSTANCE, 0, 1, null);
         val var34: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var27, 10));

         for (Object item$iv$iv : var27) {
            var34.add(StoreKt.toSong(var46 as SavedSong));
         }

         DetailScreensKt.SongCollection(
            "Terakhir diputar",
            "paling baru di atas",
            var34 as MutableList<SongItem>,
            playing,
            "Belum ada riwayat",
            "Lagu yang kamu putar muncul di sini.",
            null,
            ComposableSingletons$AppKt.INSTANCE.getLambda$-2266261$AuralysDesktop_app(),
            false,
            `$composer`,
            12804150 or 7168 and `$dirty` shl 3,
            320
         );
         `$composer`.endReplaceGroup();
      } else if (!(route == Route.Downloads.INSTANCE)) {
         if (route == Route.Stats.INSTANCE) {
            `$composer`.startReplaceGroup(240818460);
            ComposerKt.sourceInformation(`$composer`, "330@19462L13");
            StatsScreenKt.StatsScreen(`$composer`, 0);
            `$composer`.endReplaceGroup();
         } else if (route == Route.Recap.INSTANCE) {
            `$composer`.startReplaceGroup(240819644);
            ComposerKt.sourceInformation(`$composer`, "331@19499L13");
            RecapKt.RecapScreen(`$composer`, 0);
            `$composer`.endReplaceGroup();
         } else if (route is Route.Settings) {
            `$composer`.startReplaceGroup(240821028);
            ComposerKt.sourceInformation(`$composer`, "332@19542L21");
            SettingsScreenKt.SettingsScreen(route as Route.Settings, `$composer`, Route.Settings.$stable or 14 and `$dirty`);
            `$composer`.endReplaceGroup();
         } else if (route is Route.Poster) {
            `$composer`.startReplaceGroup(240823464);
            ComposerKt.sourceInformation(`$composer`, "333@19618L25");
            PosterScreenKt.PosterScreen((route as Route.Poster).getSongs(), `$composer`, 0);
            `$composer`.endReplaceGroup();
         } else if (route is Route.Local) {
            `$composer`.startReplaceGroup(240825138);
            ComposerKt.sourceInformation(`$composer`, "334@19670L35");
            DetailScreensKt.LocalPlaylistScreen(route as Route.Local, playing, `$composer`, Route.Local.$stable or 14 and `$dirty` or 112 and `$dirty` shr 3);
            `$composer`.endReplaceGroup();
         } else if (route is Route.Mood) {
            `$composer`.startReplaceGroup(240827072);
            ComposerKt.sourceInformation(`$composer`, "335@19731L17");
            ScreensKt.MoodScreen(route as Route.Mood, `$composer`, Route.Mood.$stable or 14 and `$dirty`);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(240828171);
            ComposerKt.sourceInformation(`$composer`, "336@19765L28");
            DetailScreensKt.DetailScreen(route, playing, `$composer`, 14 and `$dirty` or 112 and `$dirty` shr 3);
            `$composer`.endReplaceGroup();
         }
      } else {
         `$composer`.startReplaceGroup(240804039);
         ComposerKt.sourceInformation(`$composer`, "328@19299L124,325@18998L440");
         var `$this$map$iv`: java.lang.Iterable = Store.INSTANCE.getDownloads() as java.lang.Iterable;
         var `$this$cache$iv`: Long = 0L;

         for (Object it$iv : $this$map$iv) {
            `$this$cache$iv` += (`it$iv` as DownloadEntry).getBytes();
         }

         var var10001: java.lang.String = "${`$this$cache$iv` / 1048576} MB di komputer ini";
         `$this$map$iv` = Store.INSTANCE.getDownloads() as java.lang.Iterable;
         val var32: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

         for (Object item$iv$iv : $this$map$iv) {
            var32.add(StoreKt.toSong((var44 as DownloadEntry).getSong()));
         }

         val var18: java.util.List = var32 as java.util.List;
         var var10000: java.lang.String = "Unduhan";
         var10001 = var10001;
         var var10002: java.util.List = var18;
         var var10003: java.lang.String = playing;
         var var10004: java.lang.String = "Belum ada unduhan";
         var var10005: java.lang.String = "Pilih ⋯ pada lagu lalu Unduh. Lagunya bisa diputar tanpa internet.";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 240813355, "CC(remember):App.kt#9igjgp");
         val var37: Any = `$composer`.rememberedValue();
         val var10006: Any;
         if (var37 === Composer.Companion.getEmpty()) {
            val var23: Function1 = AppKt::Page$lambda$4$0;
            var10000 = "Unduhan";
            var10001 = var10001;
            var10002 = var18;
            var10003 = playing;
            var10004 = "Belum ada unduhan";
            var10005 = "Pilih ⋯ pada lagu lalu Unduh. Lagunya bisa diputar tanpa internet.";
            `$composer`.updateRememberedValue(var23);
            var10006 = var23;
         } else {
            var10006 = var37;
         }

         val var26: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         DetailScreensKt.SongCollection(
            var10000, var10001, var10002, var10003, var10004, var10005, var26, null, false, `$composer`, 1794054 or 7168 and `$dirty` shl 3, 384
         );
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var58: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var58 != null) {
      var58.updateScope(AppKt::Page$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2032337471, startOffset = 19912, endOffset = 22277)
private fun Sidebar(host: WindowHost, nav: Nav, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(2032337471);
   ComposerKt.sourceInformation(`$composer`, "C(Sidebar)N(host,nav,modifier)349@20104L37,345@20004L2271:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(host) else `$composer`.changedInstance(host))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(nav) else `$composer`.changedInstance(nav))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2032337471, `$dirty`, -1, "com.auralys.desktop.Sidebar (App.kt:343)");
      }

      val route: Route = nav.getRoute();
      val `modifier$iv`: Modifier = SurfacesKt.surface(
         SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier, SidebarWidth), 0.0F, 1, null),
         Surf.Sidebar,
         RectangleShapeKt.getRectangleShape(),
         false,
         false,
         `$composer`,
         432,
         12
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
      val `$this$Sidebar_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -724415332, "C351@20164L452,358@20667L21,358@20625L1320,371@22070L25,371@21954L141,372@22200L30,372@22104L126,373@22239L30:App.kt#31dvcs"
      );
      host.DragArea(
         SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)60)),
         ComposableSingletons$AppKt.INSTANCE.getLambda$-414525126$AuralysDesktop_app(),
         `$composer`,
         54 or 896 and `$dirty` shl 6
      );
      val var97: Modifier = PaddingKt.padding-qDBjuR0$default(
         ScrollKt.verticalScroll$default(
            ColumnScope.weight$default(`$this$Sidebar_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
            ScrollKt.rememberScrollState(0, `$composer`, 0, 1),
            false,
            null,
            false,
            14,
            null
         ),
         0.0F,
         Dp.constructor-impl((float)8),
         0.0F,
         0.0F,
         13,
         null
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var97);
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
      val `$composerx`: Composer = `$composer`;
      val `$this$Sidebar_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -739425002,
         "C359@20806L24,359@20725L105,360@20957L27,360@20843L141,361@20997L20,362@21130L29,362@21030L129,363@21293L25,363@21172L146,364@21430L27,364@21331L126,365@21594L29,365@21470L153:App.kt#31dvcs"
      );
      var var184: java.lang.String = "Beranda";
      var var195: ImageVector = HomeKt.getHome(Outlined.INSTANCE);
      var var10002: ImageVector = androidx.compose.material.icons.rounded.HomeKt.getHome(Rounded.INSTANCE);
      var var10003: Boolean = route == Route.Home.INSTANCE;
      var var10004: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 530338315, "CC(remember):App.kt#9igjgp");
      var `invalid$iv`: Boolean = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      var p: Any = `$composer`.rememberedValue();
      var var10005: Any;
      if (!`invalid$iv` && p != Composer.Companion.getEmpty()) {
         var10005 = p;
      } else {
         val var74: Function0 = AppKt::Sidebar$lambda$0$0$0$0;
         var184 = "Beranda";
         var10004 = null;
         `$composer`.updateRememberedValue(var74);
         var10005 = var74;
      }

      var `$this$forEach$iv`: Function0 = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, `$this$forEach$iv`, `$composer`, 6, 16);
      var184 = "Jelajahi";
      var195 = ExploreKt.getExplore(Outlined.INSTANCE);
      var10002 = androidx.compose.material.icons.rounded.ExploreKt.getExplore(Rounded.INSTANCE);
      var10003 = route == Route.Explore.INSTANCE || route is Route.Mood;
      var10004 = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 530343150, "CC(remember):App.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      p = `$composer`.rememberedValue();
      if (!`invalid$iv` && p != Composer.Companion.getEmpty()) {
         var10005 = p;
      } else {
         val var167: Function0 = AppKt::Sidebar$lambda$0$0$1$0;
         var184 = "Jelajahi";
         var10004 = null;
         `$composer`.updateRememberedValue(var167);
         var10005 = var167;
      }

      `$this$forEach$iv` = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, `$this$forEach$iv`, `$composer`, 6, 16);
      SideLabel("Koleksi", `$composer`, 6);
      var184 = "Pustaka";
      var195 = LibraryMusicKt.getLibraryMusic(Outlined.INSTANCE);
      var10002 = androidx.compose.material.icons.rounded.LibraryMusicKt.getLibraryMusic(Rounded.INSTANCE);
      var10003 = route is Route.Library;
      var10004 = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 530348688, "CC(remember):App.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      p = `$composer`.rememberedValue();
      if (!`invalid$iv` && p != Composer.Companion.getEmpty()) {
         var10005 = p;
      } else {
         val var168: Function0 = AppKt::Sidebar$lambda$0$0$2$0;
         var184 = "Pustaka";
         var10004 = null;
         `$composer`.updateRememberedValue(var168);
         var10005 = var168;
      }

      `$this$forEach$iv` = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, `$this$forEach$iv`, `$composer`, 6, 16);
      var184 = "Disukai";
      var195 = FavoriteBorderKt.getFavoriteBorder(Rounded.INSTANCE);
      var10002 = FavoriteKt.getFavorite(Rounded.INSTANCE);
      var10003 = route == Route.Liked.INSTANCE;
      var10004 = Store.INSTANCE.getLiked().size();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 530353900, "CC(remember):App.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      p = `$composer`.rememberedValue();
      if (!`invalid$iv` && p != Composer.Companion.getEmpty()) {
         var10005 = p;
      } else {
         val var169: Function0 = AppKt::Sidebar$lambda$0$0$3$0;
         var184 = "Disukai";
         `$composer`.updateRememberedValue(var169);
         var10005 = var169;
      }

      `$this$forEach$iv` = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, `$this$forEach$iv`, `$composer`, 6, 0);
      var184 = "Terakhir diputar";
      var195 = HistoryKt.getHistory(Outlined.INSTANCE);
      var10002 = androidx.compose.material.icons.rounded.HistoryKt.getHistory(Rounded.INSTANCE);
      var10003 = route == Route.History.INSTANCE;
      var10004 = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 530358286, "CC(remember):App.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      p = `$composer`.rememberedValue();
      if (!`invalid$iv` && p != Composer.Companion.getEmpty()) {
         var10005 = p;
      } else {
         val var170: Function0 = AppKt::Sidebar$lambda$0$0$4$0;
         var184 = "Terakhir diputar";
         var10004 = null;
         `$composer`.updateRememberedValue(var170);
         var10005 = var170;
      }

      `$this$forEach$iv` = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, `$this$forEach$iv`, `$composer`, 6, 16);
      var184 = "Unduhan";
      var195 = DownloadKt.getDownload(Outlined.INSTANCE);
      var10002 = androidx.compose.material.icons.rounded.DownloadKt.getDownload(Rounded.INSTANCE);
      var10003 = route == Route.Downloads.INSTANCE;
      var10004 = Store.INSTANCE.getDownloads().size();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 530363536, "CC(remember):App.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      p = `$composer`.rememberedValue();
      if (!`invalid$iv` && p != Composer.Companion.getEmpty()) {
         var10005 = p;
      } else {
         val var171: Function0 = AppKt::Sidebar$lambda$0$0$5$0;
         var184 = "Unduhan";
         `$composer`.updateRememberedValue(var171);
         var10005 = var171;
      }

      `$this$forEach$iv` = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, `$this$forEach$iv`, `$composer`, 6, 0);
      if ((Store.INSTANCE.getPlaylists() as java.util.Collection).isEmpty()) {
         `$composer`.startReplaceGroup(-738262193);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-738516858);
         ComposerKt.sourceInformation(`$composer`, "367@21688L21,*368@21888L31,368@21765L154");
         SideLabel("Playlist", `$composer`, 6);

         for (Object element$iv : var177) {
            p = var124 as UserPlaylist;
            var184 = (var124 as UserPlaylist).getName();
            var195 = QueueMusicKt.getQueueMusic(androidx.compose.material.icons.Icons.AutoMirrored.Outlined.INSTANCE);
            var10002 = androidx.compose.material.icons.automirrored.rounded.QueueMusicKt.getQueueMusic(
               androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE
            );
            var10003 = route == new Route.Local(((UserPlaylist)p).getId());
            var10004 = null;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, -270933445, "CC(remember):App.kt#9igjgp");
            val `invalid$ivx`: Boolean = ((`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav)) or `$composer`.changedInstance(
               p
            );
            val `it$ivx`: Any = `$composerx`.rememberedValue();
            if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
               var10005 = `it$ivx`;
            } else {
               val var86: Function0 = AppKt::Sidebar$lambda$0$0$6$0$0;
               var10004 = null;
               `$composerx`.updateRememberedValue(var86);
               var10005 = var86;
            }

            val var88: Function0 = var10005 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composerx`);
            NavItem(var184, var195, var10002, var10003, (Integer)var10004, var88, `$composerx`, 0, 16);
         }

         `$composerx`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var184 = "Statistik";
      var195 = BarChartKt.getBarChart(Outlined.INSTANCE);
      var10002 = androidx.compose.material.icons.rounded.BarChartKt.getBarChart(Rounded.INSTANCE);
      var10003 = route == Route.Stats.INSTANCE || route == Route.Recap.INSTANCE;
      var10004 = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -438951166, "CC(remember):App.kt#9igjgp");
      var `invalid$ivx`: Boolean = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10005 = `it$ivx`;
      } else {
         val var94: Function0 = AppKt::Sidebar$lambda$0$1$0;
         var184 = "Statistik";
         var10004 = null;
         `$composer`.updateRememberedValue(var94);
         var10005 = var94;
      }

      val var98: Function0 = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, var98, `$composer`, 6, 16);
      var184 = "Pengaturan";
      var195 = SettingsKt.getSettings(Outlined.INSTANCE);
      var10002 = androidx.compose.material.icons.rounded.SettingsKt.getSettings(Rounded.INSTANCE);
      var10003 = route is Route.Settings;
      var10004 = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -438947001, "CC(remember):App.kt#9igjgp");
      `invalid$ivx` = (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(nav);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10005 = `it$ivx`;
      } else {
         val var183: Function0 = AppKt::Sidebar$lambda$0$2$0;
         var184 = "Pengaturan";
         var10004 = null;
         `$composer`.updateRememberedValue(var183);
         var10005 = var183;
      }

      val var99: Function0 = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      NavItem(var184, var195, var10002, var10003, (Integer)var10004, var99, `$composer`, 6, 16);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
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

   val var194: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var194 != null) {
      var194.updateScope(AppKt::Sidebar$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -350541745, startOffset = 22299, endOffset = 22467)
private fun SideLabel(text: String) {
   `$composer` = `$composer`.startRestartGroup(-350541745);
   ComposerKt.sourceInformation(`$composer`, "C(SideLabel)N(text)379@22379L7,379@22333L132:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-350541745, `$dirty`, -1, "com.auralys.desktop.SideLabel (App.kt:378)");
      }

      val var4: TextStyle = T.INSTANCE.getLabel();
      val `this_$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var11: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         text,
         PaddingKt.padding-qDBjuR0$default(
            Modifier.Companion as Modifier, Dp.constructor-impl((float)24), Dp.constructor-impl((float)22), 0.0F, Dp.constructor-impl((float)6), 4, null
         ),
         (var11 as Skin).getFaint-0d7_KjU(),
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
         var4,
         `$composer`,
         48 or 14 and `$dirty`,
         0,
         131064
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var18: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var18 != null) {
      var18.updateScope(AppKt::SideLabel$lambda$0);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1216002745, startOffset = 22489, endOffset = 23686)
private fun NavItem(label: String, icon: ImageVector, iconSelected: ImageVector, selected: Boolean, count: Int? = ..., onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1216002745);
   ComposerKt.sourceInformation(`$composer`, "C(NavItem)N(label,icon,iconSelected,selected,count,onClick)384@22649L7,385@22673L61,386@22739L945:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(icon)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(iconSelected)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(selected)) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(count)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 16) != 0) {
         count = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1216002745, `$dirty`, -1, "com.auralys.desktop.NavItem (App.kt:383)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var50: Touch = MotionKt.rememberTouch(onClick, false, 1.0F, 0.98F, null, `$composer`, 3456 or 14 and `$dirty` shr 15, 18);
      val var55: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(
                     SizeKt.fillMaxWidth$default(
                        PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)12), Dp.constructor-impl((float)1)), 0.0F, 1, null
                     ),
                     Dp.constructor-impl((float)40)
                  )
                  .then(var50.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)10)) as Shape
            ),
            if (selected) skin.getSheet3-0d7_KjU() else (if (var50.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
      );
      val var62: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var62, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var55);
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
      val `$this$NavItem_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1971833008, "C397@23176L129,398@23314L29,399@23352L232:App.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         if (selected) iconSelected else icon,
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
         if (selected) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         label,
         RowScope.weight$default(`$this$NavItem_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         if (selected) skin.getText-0d7_KjU() else Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.86F, 0.0F, 0.0F, 0.0F, 14, null),
         null,
         0L,
         null,
         if (selected) FontWeight.Companion.getSemiBold() else null,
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
         T.INSTANCE.getNav(),
         `$composer`,
         14 and `$dirty`,
         24960,
         110520
      );
      if (count != null && count > 0) {
         `$composer`.startReplaceGroup(-1971401520);
         ComposerKt.sourceInformation(`$composer`, "400@23625L53");
         TextKt.Text-Nvy7gAk(
            java.lang.String.valueOf(count.intValue()),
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
      } else {
         `$composer`.startReplaceGroup(-1971350587);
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

   val var75: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var75 != null) {
      var75.updateScope(AppKt::NavItem$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1290603692, startOffset = 23862, endOffset = 25215)
private fun TopBar(host: WindowHost, search: SearchModel, route: Route, canBack: Boolean, onBack: () -> Unit, nav: Nav) {
   `$composer` = `$composer`.startRestartGroup(-1290603692);
   ComposerKt.sourceInformation(`$composer`, "C(TopBar)N(host,search,route,canBack,onBack,nav)407@24001L7,408@24066L1147,408@24018L1195:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(host) else `$composer`.changedInstance(host))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(search) else `$composer`.changedInstance(search))) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(canBack)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onBack)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if ((if ((`$changed` and 262144) == 0) `$composer`.changed(nav) else `$composer`.changedInstance(nav))) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1290603692, `$dirty`, -1, "com.auralys.desktop.TopBar (App.kt:406)");
      }

      val `$this$dp$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var14: Any = `$composer`.consume(`$this$dp$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      host.DragArea(
         SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56)),
         ComposableLambdaKt.rememberComposableLambda(-1873422651, true, AppKt::TopBar$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         54 or 896 and `$dirty` shl 6
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(AppKt::TopBar$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1174064007, startOffset = 25320, endOffset = 29922)
private fun PlayerBar(
   player: PlayerController,
   nowPlaying: Boolean,
   queueOpen: Boolean,
   onNowPlaying: () -> Unit,
   onQueue: () -> Unit,
   modifier: Modifier = ...
) {
   `$composer` = `$composer`.startRestartGroup(1174064007);
   ComposerKt.sourceInformation(
      `$composer`, "C(PlayerBar)N(player,nowPlaying,queueOpen,onNowPlaying,onQueue,modifier)441@25533L7,447@25669L35,443@25575L4345:App.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(nowPlaying)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(queueOpen)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onNowPlaying)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onQueue)) 16384 else 8192;
   }

   if ((var8 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 32) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1174064007, `$dirty`, -1, "com.auralys.desktop.PlayerBar (App.kt:440)");
      }

      val song: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(song);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var146: SongItem = player.getCurrent();
      val var147: Modifier = PaddingKt.padding-VpY3zN4$default(
         SurfacesKt.surface(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), BarHeight),
            Surf.Float,
            RectangleShapeKt.getRectangleShape(),
            false,
            false,
            `$composer`,
            432,
            12
         ),
         Dp.constructor-impl((float)20),
         0.0F,
         2,
         null
      );
      val var150: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var150, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var147);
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
      val `$this$PlayerBar_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1286141151, "C451@25819L1175,468@27004L1863,497@28877L1037:App.kt#31dvcs");
      var `modifier$iv`: Modifier = RowScope.weight$default(`$this$PlayerBar_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      var `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      var `$changed$iv$ivx`: Int = 112 and 384 shl 3;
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 384 shr 6;
      var `$this$PlayerBar_u24lambda_u240_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -263381074, "C:App.kt#31dvcs");
      if (var146 == null) {
         `$composer`.startReplaceGroup(-262423392);
         ComposerKt.sourceInformation(`$composer`, "464@26903L67");
         TextKt.Text-Nvy7gAk(
            "Pilih lagu untuk mulai",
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
            T.INSTANCE.getSmall(),
            `$composer`,
            6,
            0,
            131066
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-263367032);
         ComposerKt.sourceInformation(`$composer`, "453@25954L67,454@26038L67,455@26122L29,456@26168L429,462@26750L26,462@26665L200");
         var `invalid$iv`: Modifier = Modifier.Companion
            .then(MotionKt.rememberTouch(onNowPlaying, false, 1.04F, 0.95F, null, `$composer`, 3456 or 14 and `$dirty` shr 9, 18).getModifier());
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         var `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         var `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `invalid$iv`);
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         var `$changedxxx`: Int = 6 or 112 and 0 shr 6;
         val `$this$PlayerBar_u24lambda_u240_u241_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1550848809, "C454@26075L28:App.kt#31dvcs");
         ComponentsKt.Cover-y0ezcJw(var146.getThumbnail(), Dp.constructor-impl((float)56), null, false, null, false, `$composer`, 48, 60);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
         `invalid$iv` = `$this$PlayerBar_u24lambda_u240_u242`.weight(Modifier.Companion as Modifier, 1.0F, false);
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         `measurePolicy$ivxx` = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         `$changed$iv$ivxx` = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
         `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, `invalid$iv`);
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
         `$changedxxx` = 6 or 112 and 0 shr 6;
         val var281: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1156785222, "C457@26232L81,458@26334L106:App.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            var146.getTitle(),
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
            ComponentsKt.artistsOf(var146),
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
         val var287: java.lang.String = player.getError();
         if (var287 == null) {
            `$composer`.startReplaceGroup(-1156551701);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(-1156551700);
            ComposerKt.sourceInformation(`$composer`, "*459@26481L96");
            TextKt.Text-Nvy7gAk(
               var287,
               null,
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
         }

         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var200: Boolean = Store.INSTANCE.isLiked(var146.getId());
         val var230: ImageVector = if (var200) FavoriteKt.getFavorite(Rounded.INSTANCE) else FavoriteBorderKt.getFavoriteBorder(Rounded.INSTANCE);
         val var107: Long = if (var200) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU();
         val var212: Modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)6), 0.0F, 0.0F, 0.0F, 14, null);
         var var353: ImageVector = var230;
         var var10001: java.lang.String = "Suka";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 822813785, "CC(remember):App.kt#9igjgp");
         val `modifier$iv$iv`: Boolean = `$composer`.changedInstance(var146);
         val `$composer$iv$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`modifier$iv$iv` && `$composer$iv$iv` != Composer.Companion.getEmpty()) {
            var10002 = `$composer$iv$iv`;
         } else {
            val `value$iv`: Function0 = AppKt::PlayerBar$lambda$0$0$2$0;
            var353 = var230;
            var10001 = "Suka";
            `$composer`.updateRememberedValue(`value$iv`);
            var10002 = `value$iv`;
         }

         val var221: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(var353, var10001, var221, var212, Color.box-impl(var107), 0.0F, 0.0F, false, false, `$composer`, 3120, 480);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = SizeKt.widthIn-VpY3zN4$default(
         RowScope.weight$default(`$this$PlayerBar_u24lambda_u240`, Modifier.Companion as Modifier, 1.5F, false, 2, null),
         0.0F,
         Dp.constructor-impl((float)620),
         1,
         null
      );
      val var154: Horizontal = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivx` = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), var154, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      `$changed$iv$ivx` = 112 and 384 shl 3;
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
      `$changedxx` = 6 or 112 and 384 shr 6;
      val var191: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -140225201, "C469@27122L1707,494@28842L15:App.kt#31dvcs");
      val var196: Vertical = Alignment.Companion.getCenterVertically();
      val var206: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var202: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var206, var196, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val var255: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var202);
      val var266: Function0 = ComposeUiNode.Companion.getConstructor();
      val var268: Int = 6 or 896 and var255 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var266);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val var276: Int = 14 and var268 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val var280: Int = 6 or 112 and 432 shr 6;
      val var282: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -988538537,
         "C470@27283L36,470@27244L120,471@27431L21,471@27381L104,472@27528L19,472@27514L74,473@27605L716,485@28384L17,485@28338L96,489@28614L85,486@28451L364:App.kt#31dvcs"
      );
      var var355: ImageVector = ShuffleKt.getShuffle(Rounded.INSTANCE);
      var var368: java.lang.String = "Acak";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -31888627, "CC(remember):App.kt#9igjgp");
      val var296: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      var `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var378: Any;
      if (!var296 && `$i$f$cache` != Composer.Companion.getEmpty()) {
         var378 = `$i$f$cache`;
      } else {
         val var117: Function0 = AppKt::PlayerBar$lambda$0$1$0$0$0;
         var368 = "Acak";
         `$composer`.updateRememberedValue(var117);
         var378 = var117;
      }

      val touch: Function0 = var378 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var355, var368, touch, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, player.getShuffle(), `$composer`, 48, 232
      );
      val var345: ImageVector = SkipPreviousKt.getSkipPrevious(Rounded.INSTANCE);
      val var288: Float = Dp.constructor-impl((float)26);
      val var298: Float = Dp.constructor-impl((float)40);
      var355 = var345;
      var368 = "Sebelumnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -31883906, "CC(remember):App.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var378 = `it$ivx`;
      } else {
         val var342: Function0 = AppKt::PlayerBar$lambda$0$1$0$1$0;
         var355 = var345;
         var368 = "Sebelumnya";
         `$composer`.updateRememberedValue(var342);
         var378 = var342;
      }

      val var305: Function0 = var378 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var355, var368, var305, null, null, var298, var288, false, false, `$composer`, 1769520, 408);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -31880804, "CC(remember):App.kt#9igjgp");
      val `invalid$ivxx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var355 = (ImageVector)`it$ivxx`;
      } else {
         val var347: Any = AppKt::PlayerBar$lambda$0$1$0$2$0;
         `$composer`.updateRememberedValue(var347);
         var355 = (ImageVector)var347;
      }

      val var289: Function0 = var355 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var291: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)40))
               .then(MotionKt.rememberTouch(var289, false, 1.06F, 0.92F, null, `$composer`, 3456, 18).getModifier()),
            RoundedCornerShapeKt.getCircleShape() as Shape
         ),
         skin.getInk-0d7_KjU(),
         null,
         2,
         null
      );
      val var300: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `it$ivx` = BoxKt.maybeCachedBoxMeasurePolicy(var300, false);
      val var325: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var291);
      val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and var325 shl 6;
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

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `it$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$PlayerBar_u24lambda_u240_u241_u240_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 307095794, "C:App.kt#31dvcs");
      if (player.getLoading()) {
         `$composer`.startReplaceGroup(307104566);
         ComposerKt.sourceInformation(`$composer`, "478@27855L89");
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
            skin.getOnInk-0d7_KjU(),
            Dp.constructor-impl((float)2.5),
            0L,
            0,
            0.0F,
            `$composer`,
            390,
            56
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(307252436);
         ComposerKt.sourceInformation(`$composer`, "480@28061L220,480@27998L283");
         CrossfadeKt.Crossfade(
            player.getPlaying(),
            null,
            AnimationSpecKt.tween$default(140, 0, null, 6, null) as FiniteAnimationSpec,
            null,
            ComposableLambdaKt.rememberComposableLambda(728015296, true, AppKt::PlayerBar$lambda$0$1$0$3$0, `$composer`, 54) as Function3,
            `$composer`,
            24960,
            10
         );
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var292: ImageVector = SkipNextKt.getSkipNext(Rounded.INSTANCE);
      val var301: Float = Dp.constructor-impl((float)26);
      val var309: Float = Dp.constructor-impl((float)40);
      var355 = var292;
      var368 = "Berikutnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -31853414, "CC(remember):App.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var378 = `it$ivxxx`;
      } else {
         val var343: Function0 = AppKt::PlayerBar$lambda$0$1$0$4$0;
         var355 = var292;
         var368 = "Berikutnya";
         `$composer`.updateRememberedValue(var343);
         var378 = var343;
      }

      `$i$f$cache` = var378 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var355, var368, (Function0<Unit>)`$i$f$cache`, null, null, var309, var301, false, false, `$composer`, 1769520, 408);
      var355 = if (player.getRepeat() === Repeat.ONE) RepeatOneKt.getRepeatOne(Rounded.INSTANCE) else RepeatKt.getRepeat(Rounded.INSTANCE);
      var368 = "Ulangi";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -31845986, "CC(remember):App.kt#9igjgp");
      val `invalid$ivxxxx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      val `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var378 = `it$ivxxxx`;
      } else {
         val var344: Function0 = AppKt::PlayerBar$lambda$0$1$0$5$0;
         var368 = "Ulangi";
         `$composer`.updateRememberedValue(var344);
         var378 = var344;
      }

      val var293: Function0 = var378 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var355, var368, var293, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, player.getRepeat() != Repeat.OFF, `$composer`, 48, 232
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SeekBar(player, `$composer`, PlayerController.$stable or 14 and `$dirty`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = RowScope.weight$default(`$this$PlayerBar_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      val var162: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.getEnd();
      `verticalAlignment$iv` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      `measurePolicy$ivx` = RowKt.rowMeasurePolicy(var162, `verticalAlignment$iv`, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      `$changed$iv$ivx` = 112 and 432 shl 3;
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 432 shr 6;
      `$this$PlayerBar_u24lambda_u240_u242` = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         1862467384,
         "C498@29061L22,498@29005L98,499@29163L46,499@29116L157,500@29286L111,501@29410L105,502@29528L258,508@29828L27,508@29799L105:App.kt#31dvcs"
      );
      var355 = PictureInPictureAltKt.getPictureInPictureAlt(Rounded.INSTANCE);
      var368 = "Mode mini";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2018129474, "CC(remember):App.kt#9igjgp");
      var `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         val var246: Function0 = AppKt::PlayerBar$lambda$0$2$0$0;
         var368 = "Mode mini";
         `$composer`.updateRememberedValue(var246);
         var378 = var246;
      } else {
         var378 = `it$ivxxxxx`;
      }

      var var248: Function0 = var378 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(var355, var368, var248, null, Color.box-impl(skin.getMuted-0d7_KjU()), 0.0F, 0.0F, false, false, `$composer`, 432, 488);
      var355 = GraphicEqKt.getGraphicEq(Rounded.INSTANCE);
      var368 = "Gaya suara";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2018126186, "CC(remember):App.kt#9igjgp");
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         val var247: Function0 = AppKt::PlayerBar$lambda$0$2$1$0;
         var368 = "Gaya suara";
         `$composer`.updateRememberedValue(var247);
         var378 = var247;
      } else {
         var378 = `it$ivxxxxx`;
      }

      var248 = var378 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var355,
         var368,
         var248,
         null,
         Color.box-impl(skin.getMuted-0d7_KjU()),
         0.0F,
         0.0F,
         false,
         player.getStyle() != SoundStyle.NORMAL,
         `$composer`,
         432,
         232
      );
      WidgetsKt.IconBtn-XW89MRY(
         androidx.compose.material.icons.rounded.LyricsKt.getLyrics(Rounded.INSTANCE),
         "Lirik dan sedang diputar",
         onNowPlaying,
         null,
         Color.box-impl(skin.getMuted-0d7_KjU()),
         0.0F,
         0.0F,
         false,
         nowPlaying,
         `$composer`,
         48 or 896 and `$dirty` shr 3 or 234881024 and `$dirty` shl 21,
         232
      );
      WidgetsKt.IconBtn-XW89MRY(
         androidx.compose.material.icons.automirrored.rounded.QueueMusicKt.getQueueMusic(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE),
         "Antrean",
         onQueue,
         null,
         Color.box-impl(skin.getMuted-0d7_KjU()),
         0.0F,
         0.0F,
         false,
         queueOpen,
         `$composer`,
         48 or 896 and `$dirty` shr 6 or 234881024 and `$dirty` shl 18,
         232
      );
      IconKt.Icon-ww6aTOc(
         if (player.getVolume() <= 0.001F) VolumeOffKt.getVolumeOff(Rounded.INSTANCE) else VolumeUpKt.getVolumeUp(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(
            PaddingKt.padding-qDBjuR0$default(
               Modifier.Companion as Modifier, Dp.constructor-impl((float)10), 0.0F, Dp.constructor-impl((float)6), 0.0F, 10, null
            ),
            Dp.constructor-impl((float)20)
         ),
         skin.getMuted-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      val var367: Float = player.getVolume();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2018104925, "CC(remember):App.kt#9igjgp");
      val `invalid$ivxxxxx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxxxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var368 = (java.lang.String)`it$ivxxxxx`;
      } else {
         val var234: Function1 = AppKt::PlayerBar$lambda$0$2$2$0;
         `$composer`.updateRememberedValue(var234);
         var368 = var234;
      }

      val var251: Function1 = var368 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var367,
         var251,
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)96)),
         null,
         false,
         false,
         false,
         `$composer`,
         1573248,
         56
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

   val var145: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var145 != null) {
      var145.updateScope(AppKt::PlayerBar$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2122367329, startOffset = 29945, endOffset = 31039)
internal fun SeekBar(player: PlayerController) {
   `$composer` = `$composer`.startRestartGroup(2122367329);
   ComposerKt.sourceInformation(`$composer`, "C(SeekBar)N(player)515@30010L7,516@30034L28,517@30083L41,520@30259L778:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2122367329, `$dirty`, -1, "com.auralys.desktop.SeekBar (App.kt:514)");
      }

      val `live$delegate`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val fraction: Any = `$composer`.consume(`live$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = fraction as Skin;
      val var58: State = NowPlayingKt.rememberLivePosition(player, `$composer`, PlayerController.$stable or 14 and `$dirty`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -514457974, "CC(remember):App.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var66: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var66);
         var10000 = (java.lang.Float)var66;
      } else {
         var10000 = (java.lang.Float)`it$iv`;
      }

      val var59: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var60: Long = RangesKt.coerceAtLeast(player.getDurationMs(), 1L);
      var10000 = SeekBar$lambda$2(var59);
      val var62: Float = var10000 ?: RangesKt.coerceIn((float)SeekBar$lambda$0(var58) / (float)var60, 0.0F, 1.0F);
      val var63: Vertical = Alignment.Companion.getCenterVertically();
      val var65: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)1), 0.0F, 0.0F, 13, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var63, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3);
      val `$changed$iv$iv`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var65);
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
      val `$changedx`: Int = 6 or 112 and 390 shr 6;
      val `$this$SeekBar_u24lambda_u244`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1674887152, "C521@30377L121,524@30580L17,525@30635L119,522@30507L385,533@30901L130:App.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         ComponentsKt.formatTime((long)(var62 * (float)var60)),
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)42)),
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
         `$composer`,
         48,
         0,
         131064
      );
      val var69: Boolean = player.getCurrent() != null;
      val var71: Boolean = player.getPlaying();
      val var46: Modifier = RowScope.weight$default(`$this$SeekBar_u24lambda_u244`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      var var89: Float = var62;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 915808566, "CC(remember):App.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var10001: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var52: Function1 = AppKt::SeekBar$lambda$4$0$0;
         var89 = var62;
         `$composer`.updateRememberedValue(var52);
         var10001 = var52;
      } else {
         var10001 = `it$ivx`;
      }

      val var54: Function1 = var10001 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10001 = var54;
      var var10002: Modifier = var46;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 915810428, "CC(remember):App.kt#9igjgp");
      val var75: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player)) or `$composer`.changed(var60);
      `it$ivx` = `$composer`.rememberedValue();
      val var10003: Any;
      if (!var75 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10003 = `it$ivx`;
      } else {
         val var56: Function0 = AppKt::SeekBar$lambda$4$1$0;
         var10001 = var54;
         var10002 = var46;
         `$composer`.updateRememberedValue(var56);
         var10003 = var56;
      }

      val var85: Function0 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(var89, (Function1<? super java.lang.Float, Unit>)var10001, var10002, var85, var69, var71, false, `$composer`, 48, 64);
      TextKt.Text-Nvy7gAk(
         ComponentsKt.formatTime(player.getDurationMs()),
         PaddingKt.padding-qDBjuR0$default(
            SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)42)), Dp.constructor-impl((float)8), 0.0F, 0.0F, 0.0F, 14, null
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
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getCaption(),
         `$composer`,
         48,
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

   val var92: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var92 != null) {
      var92.updateScope(AppKt::SeekBar$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -758046999, startOffset = 31136, endOffset = 32801)
private fun QueuePanel(player: PlayerController, onClose: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-758046999);
   ComposerKt.sourceInformation(`$composer`, "C(QueuePanel)N(player,onClose)541@31225L7,547@31406L45,542@31237L1562:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClose)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-758046999, `$dirty`, -1, "com.auralys.desktop.QueuePanel (App.kt:540)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var111: Modifier = SurfacesKt.surface(
         SizeKt.fillMaxHeight$default(
            SizeKt.width-3ABfNKs(
               PaddingKt.padding-qDBjuR0$default(
                  Modifier.Companion as Modifier,
                  0.0F,
                  Dp.constructor-impl((float)44),
                  Dp.constructor-impl((float)16),
                  Dp.constructor-impl(BarHeight + Dp.constructor-impl((float)12)),
                  1,
                  null
               ),
               Dp.constructor-impl((float)372)
            ),
            0.0F,
            1,
            null
         ),
         Surf.Menu,
         RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)24)) as Shape,
         false,
         false,
         `$composer`,
         54,
         12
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var111);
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
      val `$this$QueuePanel_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1987737596, "C549@31469L636,557@32126L23,558@32187L89,558@32158L118,559@32390L403,559@32285L508:App.kt#31dvcs"
      );
      val var122: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)22),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)10),
         0.0F,
         8,
         null
      );
      val var125: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var125, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var122);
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
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$QueuePanel_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1265590894, "C550@31609L181,555@31974L121:App.kt#31dvcs");
      val `$this$dp$iv`: Modifier = RowScope.weight$default(`$this$QueuePanel_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `$this$dp$iv`);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$QueuePanel_u24lambda_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1235178319, "C551@31655L34,552@31706L70:App.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Antrean", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "${player.getQueue().size()} lagu",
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
      if (player.getQueue().size() <= player.getIndex() + 1) {
         `$composer`.startReplaceGroup(1265925011);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(456474691);
         ComposerKt.sourceInformation(`$composer`, "554@31863L62,554@31845L116");
         var var167: java.lang.String = "Bersihkan";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 456475213, "CC(remember):App.kt#9igjgp");
         val var160: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
         val var153: Any = `$composer`.rememberedValue();
         var var173: Any;
         if (!var160 && var153 != Composer.Companion.getEmpty()) {
            var173 = var153;
         } else {
            var173 = AppKt::QueuePanel$lambda$0$0$1$0;
            var167 = "Bersihkan";
            `$composer`.updateRememberedValue(var173);
            var173 = var173;
         }

         val var147: Function0 = var173 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(
            var167,
            var147,
            SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)34)),
            null,
            false,
            false,
            false,
            `$composer`,
            390,
            120
         );
         `$composer`.endReplaceGroup();
      }

      WidgetsKt.IconBtn-XW89MRY(
         CloseKt.getClose(Rounded.INSTANCE),
         "Tutup",
         onClose,
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)6), 0.0F, 0.0F, 0.0F, 14, null),
         null,
         Dp.constructor-impl((float)36),
         Dp.constructor-impl((float)19),
         false,
         false,
         `$composer`,
         1772592 or 896 and `$dirty` shl 3,
         400
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var123: LazyListState = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      val var169: Int = player.getIndex();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1449572148, "CC(remember):App.kt#9igjgp");
      val var131: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player)) or `$composer`.changed(var123);
      val var141: Any = `$composer`.rememberedValue();
      var var176: Any;
      if (!var131 && var141 != Composer.Companion.getEmpty()) {
         var176 = var141;
      } else {
         var176 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(player, var123, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$player = `$player`;
               this.$state = `$state`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (this.$player.getIndex() >= 0) {
                        val var10000: LazyListState = this.$state;
                        val var10001: Int = RangesKt.coerceAtLeast(this.$player.getIndex() - 1, 0);
                        val var10003: Continuation = this as Continuation;
                        this.label = 1;
                        if (LazyListState.animateScrollToItem$default(var10000, var10001, 0, var10003, 2, null) === var2) {
                           return var2;
                        }
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$player, this.$state, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var176);
         var176 = var176;
      }

      val var135: Function2 = var176 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var169, var135, `$composer`, 0);
      val var171: Modifier = PaddingKt.padding-VpY3zN4(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)8), Dp.constructor-impl((float)8)
      );
      var176 = var123;
      var var180: Any = null;
      var var181: Boolean = false;
      var var10004: Any = null;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Boolean = false;
      var var10008: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1449565338, "CC(remember):App.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player);
      `measurePolicy$ivx` = (MeasurePolicy)`$composer`.rememberedValue();
      val var10009: Any;
      if (!`invalid$ivx` && `measurePolicy$ivx` != Composer.Companion.getEmpty()) {
         var10009 = `measurePolicy$ivx`;
      } else {
         val var104: Function1 = AppKt::QueuePanel$lambda$0$2$0;
         var176 = var123;
         var180 = null;
         var181 = false;
         var10004 = null;
         var10005 = null;
         var10006 = null;
         var10007 = false;
         var10008 = null;
         `$composer`.updateRememberedValue(var104);
         var10009 = var104;
      }

      val var128: Function1 = var10009 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      LazyDslKt.LazyColumn(
         var171,
         (LazyListState)var176,
         (PaddingValues)var180,
         var181,
         (androidx.compose.foundation.layout.Arrangement.Vertical)var10004,
         (Horizontal)var10005,
         (FlingBehavior)var10006,
         var10007,
         (OverscrollEffect)var10008,
         var128,
         `$composer`,
         6,
         508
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

   val var172: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var172 != null) {
      var172.updateScope(AppKt::QueuePanel$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -702928229, startOffset = 33036, endOffset = 35470)
private fun ToastHost(modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(-702928229);
   ComposerKt.sourceInformation(`$composer`, "C(ToastHost)N(modifier)575@33097L7,577@33166L2302:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-702928229, `$dirty`, -1, "com.auralys.desktop.ToastHost (App.kt:574)");
      }

      val inverse: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `verticalArrangement$iv`: Any = `$composer`.consume(inverse);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `verticalArrangement$iv` as Skin;
      val var54: Skin = if ((`verticalArrangement$iv` as Skin).getDark()) SkinKt.getLightSkin() else SkinKt.getDarkSkin();
      val `$composer$iv`: Horizontal = Alignment.Companion.getCenterHorizontally();
      `verticalArrangement$iv` = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      val `$changed$iv`: Int = 432 or 14 and `$dirty`;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         (androidx.compose.foundation.layout.Arrangement.Vertical)`verticalArrangement$iv`,
         `$composer$iv`,
         `$composer`,
         14 and `$changed$iv` shr 3 or 112 and `$changed$iv` shr 3
      );
      val `$changed$iv$iv`: Int = 112 and `$changed$iv` shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, modifier);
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
      val `$changedx`: Int = 6 or 112 and `$changed$iv` shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$ToastHost_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 873176059, "C:App.kt#31dvcs");
      `$composer`.startReplaceGroup(-1634400613);
      ComposerKt.sourceInformation(`$composer`, "");

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val toast: Toasts.Toast = `element$iv` as Toasts.Toast;
         `$composerx`.startMovableGroup(-1056709751, (`element$iv` as Toasts.Toast).getId());
         ComposerKt.sourceInformation(`$composerx`, "580@33457L6,580@33533L1905,580@33396L2042");
         var var10000: Boolean = true;
         var var10001: Any = null;
         val var10002: FiniteAnimationSpec = AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -1056708857, "CC(remember):App.kt#9igjgp");
         val `it$iv`: Any = `$composerx`.rememberedValue();
         val var10003: Any;
         if (`it$iv` === Composer.Companion.getEmpty()) {
            val var51: Function1 = AppKt::ToastHost$lambda$0$0$0$0;
            var10000 = true;
            var10001 = null;
            `$composerx`.updateRememberedValue(var51);
            var10003 = var51;
         } else {
            var10003 = `it$iv`;
         }

         val var52: Function1 = var10003 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         WidgetsKt.Reveal(
            var10000,
            (Modifier)var10001,
            EnterExitTransitionKt.slideInVertically(var10002, var52)
               .plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)),
            EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
            ComposableLambdaKt.rememberComposableLambda(172636470, true, AppKt::ToastHost$lambda$0$0$1, `$composerx`, 54) as (Composer?, Int?) -> Unit,
            `$composerx`,
            28038,
            2
         );
         `$composerx`.endMovableGroup();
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

   val var59: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var59 != null) {
      var59.updateScope(AppKt::ToastHost$lambda$1);
   }
}

fun `App$lambda$3`(`$queueOpen$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$queueOpen$delegate` as State).getValue() as java.lang.Boolean;
}

fun `App$lambda$4`(`$queueOpen$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$queueOpen$delegate`.setValue(var1);
}

fun `App$lambda$6`(`$nowPlaying$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$nowPlaying$delegate` as State).getValue() as java.lang.Boolean;
}

fun `App$lambda$7`(`$nowPlaying$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$nowPlaying$delegate`.setValue(var1);
}

fun `SeekBar$lambda$0`(`$live$delegate`: State<java.lang.Long>): Long {
   return (`$live$delegate`.getValue() as java.lang.Number).longValue();
}

fun `SeekBar$lambda$2`(`$dragging$delegate`: MutableState<java.lang.Float>): java.lang.Float {
   return (`$dragging$delegate` as State).getValue() as java.lang.Float;
}

fun `SeekBar$lambda$3`(`$dragging$delegate`: MutableState<java.lang.Float>, var1: java.lang.Float) {
   `$dragging$delegate`.setValue(var1);
}

fun `App$lambda$8$0`(`$nowPlaying$delegate`: MutableState): Unit {
   App$lambda$7(`$nowPlaying$delegate`, false);
   return Unit.INSTANCE;
}

fun `App$lambda$11$0`(`$search`: SearchModel): Unit {
   Palette.INSTANCE.setSearch(`$search`);
   return Unit.INSTANCE;
}

fun `App$lambda$15$0$2$0`(`$dip`: Animatable, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha((`$dip`.getValue() as java.lang.Number).floatValue());
   return Unit.INSTANCE;
}

fun `App$lambda$15$0$4$0`(`$dip`: Animatable, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha((`$dip`.getValue() as java.lang.Number).floatValue());
   return Unit.INSTANCE;
}

fun `App$lambda$15$0$6$0$0$0$0$0`(`$nav`: Nav): Unit {
   `$nav`.back();
   return Unit.INSTANCE;
}

fun `App$lambda$15$0$6$0$0$0$1$0$0$0$0`(it: Int): Int {
   return 22;
}

fun AnimatedContentTransitionScope.`App$lambda$15$0$6$0$0$0$1$0$0$0`(): ContentTransform {
   return if (MotionKt.animated())
      AnimatedContentKt.togetherWith(
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 60, null, 4, null) as FiniteAnimationSpec, 0.0F, 2, null)
            .plus(
               EnterExitTransitionKt.slideInVertically(
                  AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, AppKt::App$lambda$15$0$6$0$0$0$1$0$0$0$0
               )
            ),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(110, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
      )
      else
      AnimatedContentKt.togetherWith(
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)
      );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2093496944, startOffset = 14123, endOffset = 14175)
fun `App$lambda$15$0$6$0$0$0$1$0$1`(
   `$search`: SearchModel, `$player`: PlayerController, `$this$AnimatedContent`: AnimatedContentScope, route: Route, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(route)245@14134L39:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 48) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 64) == 0) `$composer`.changed(route) else `$composer`.changedInstance(route))) 32 else 16);
   }

   if (`$composer`.shouldExecute((`$dirty` and 145) != 144, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            2093496944,
            `$dirty`,
            -1,
            "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:245)"
         );
      }

      val var10002: SongItem = `$player`.getCurrent();
      Page(route, `$search`, if (var10002 != null) var10002.getId() else null, `$composer`, 14 and `$dirty` shr 3 or SearchModel.$stable shl 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `App$lambda$15$0$6$0$0$0$1$0$2$0`(it: Int): Int {
   return it / 4;
}

fun `App$lambda$15$0$6$0$0$0$1$0$3$0`(it: Int): Int {
   return it / 4;
}

fun `App$lambda$15$0$6$0$0$0$1$0$4$0$0$0$0$0`(`$nowPlaying$delegate`: MutableState): Unit {
   App$lambda$7(`$nowPlaying$delegate`, false);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1925241270, startOffset = 14596, endOffset = 15306)
fun `App$lambda$15$0$6$0$0$0$1$0$4`(`$player`: PlayerController, `$nowPlaying$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C251@14638L630:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1925241270,
            `$changed`,
            -1,
            "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:251)"
         );
      }

      val `modifier$iv`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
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
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246_u240_u240_u240_u241_u240_u244_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1338079855, "C252@14712L73,253@14830L396:App.kt#31dvcs");
      val var10000: SongItem = `$player`.getCurrent();
      WidgetsKt.Ambient(
         if (var10000 != null) var10000.getThumbnail() else null,
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         true,
         false,
         `$composer`,
         432,
         8
      );
      val `modifier$ivx`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 6 shl 3;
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246_u240_u240_u240_u241_u240_u244_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1294838820, "C254@14911L173,255@15133L47:App.kt#31dvcs");
      var var100: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)16),
         Dp.constructor-impl((float)4),
         0.0F,
         0.0F,
         12,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      var `$changed$iv$ivxx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var100);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changedxxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246_u240_u240_u240_u241_u240_u244_u240_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1298651548, "C254@15027L22,254@14977L105:App.kt#31dvcs");
      val var128: ImageVector = KeyboardArrowDownKt.getKeyboardArrowDown(Rounded.INSTANCE);
      var var129: java.lang.String = "Tutup";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 512298860, "CC(remember):App.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var96: Function0 = AppKt::App$lambda$15$0$6$0$0$0$1$0$4$0$0$0$0$0;
         var129 = "Tutup";
         `$composer`.updateRememberedValue(var96);
         var10002 = var96;
      } else {
         var10002 = `it$iv`;
      }

      val `$this$dp$iv`: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY(
         var128, var129, `$this$dp$iv`, null, null, Dp.constructor-impl((float)40), Dp.constructor-impl((float)26), false, false, `$composer`, 1769904, 408
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var100 = ColumnScope.weight$default(
         `$this$App_u24lambda_u2415_u240_u246_u240_u240_u240_u241_u240_u244_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      `$changed$iv$ivxx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var100);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      `$changedxxx` = 6 or 112 and 0 shr 6;
      val var122: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1957461117, "C255@15160L18:App.kt#31dvcs");
      NowPlayingKt.NowPlaying(`$player`, `$composer`, PlayerController.$stable);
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
@FunctionKeyMeta(key = 1056278868, startOffset = 13387, endOffset = 15340)
fun `App$lambda$15$0$6$0$0$0$1$0`(
   `$nav`: Nav, `$search`: SearchModel, `$player`: PlayerController, `$nowPlaying$delegate`: MutableState, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C237@13550L477,245@14123L52,235@13425L750,248@14387L10,249@14546L10,250@14596L710,246@14212L1094:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1056278868,
            `$changed`,
            -1,
            "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:235)"
         );
      }

      val var10000: Route = `$nav`.getRoute();
      var var10001: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1471715985, "CC(remember):App.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var15: Function1 = AppKt::App$lambda$15$0$6$0$0$0$1$0$0$0;
         var10001 = null;
         `$composer`.updateRememberedValue(var15);
         var10002 = var15;
      } else {
         var10002 = (EnterTransition)`it$iv`;
      }

      var var6: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      AnimatedContentKt.AnimatedContent(
         var10000,
         (Modifier)var10001,
         var6,
         null,
         "page",
         null,
         ComposableLambdaKt.rememberComposableLambda(2093496944, true, AppKt::App$lambda$15$0$6$0$0$0$1$0$1, `$composer`, 54) as Function4,
         `$composer`,
         1597824,
         42
      );
      val var39: Boolean = App$lambda$6(`$nowPlaying$delegate`);
      var10001 = null;
      var10002 = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null);
      val var10003: FiniteAnimationSpec = AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1471742302, "CC(remember):App.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      var var10004: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var17: Function1 = AppKt::App$lambda$15$0$6$0$0$0$1$0$2$0;
         var10001 = null;
         `$composer`.updateRememberedValue(var17);
         var10004 = var17;
      } else {
         var10004 = `it$iv`;
      }

      var6 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10002 = var10002.plus(EnterExitTransitionKt.slideInVertically(var10003, var6));
      val var43: ExitTransition = EnterExitTransitionKt.fadeOut$default(
         AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null
      );
      var10004 = AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1471747390, "CC(remember):App.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      val var10005: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var18: Function1 = AppKt::App$lambda$15$0$6$0$0$0$1$0$3$0;
         `$composer`.updateRememberedValue(var18);
         var10005 = var18;
      } else {
         var10005 = `it$iv`;
      }

      var6 = var10005 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Reveal(
         var39,
         (Modifier)var10001,
         var10002,
         var43.plus(EnterExitTransitionKt.slideOutVertically((FiniteAnimationSpec)var10004, var6)),
         ComposableLambdaKt.rememberComposableLambda(1925241270, true, AppKt::App$lambda$15$0$6$0$0$0$1$0$4, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         28032,
         2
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
@FunctionKeyMeta(key = -1556208108, startOffset = 13165, endOffset = 15370)
fun `App$lambda$15$0$6$0$0$0$1`(
   `$nav`: Nav,
   `$search`: SearchModel,
   `$player`: PlayerController,
   `$nowPlaying$delegate`: MutableState,
   `$this$BoxWithConstraints`: BoxWithConstraintsScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C234@13387L1953,234@13283L2057:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1556208108,
            `$dirty`,
            -1,
            "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:234)"
         );
      }

      CompositionLocalKt.CompositionLocalProvider(
         new ProvidedValue[]{
            ComponentsKt.getLocalWideRows()
               .provides(Dp.compareTo-0680j_4(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM(), Dp.constructor-impl((float)880)) >= 0),
            ComponentsKt.getLocalPageWidth().provides(Dp.box-impl(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM()))
         },
         ComposableLambdaKt.rememberComposableLambda(1056278868, true, AppKt::App$lambda$15$0$6$0$0$0$1$0, `$composer`, 54) as Function2,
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

fun `App$lambda$15$0$6$1$0`(it: Int): Int {
   return it;
}

fun `App$lambda$15$0$6$2$0`(it: Int): Int {
   return it;
}

fun `App$lambda$15$0$6$3$0$0`(`$queueOpen$delegate`: MutableState): Unit {
   App$lambda$4(`$queueOpen$delegate`, false);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1079415589, startOffset = 15875, endOffset = 15966)
fun `App$lambda$15$0$6$3`(`$player`: PlayerController, `$queueOpen$delegate`: MutableState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C273@15926L21,273@15897L51:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1079415589, `$changed`, -1, "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:273)");
      }

      var var10000: PlayerController = `$player`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2063702950, "CC(remember):App.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var13: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         var13 = AppKt::App$lambda$15$0$6$3$0$0;
         var10000 = `$player`;
         `$composer`.updateRememberedValue(var13);
         var13 = var13;
      } else {
         var13 = `it$iv`;
      }

      val var4: Function0 = var13 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      QueuePanel(var10000, var4, `$composer`, 48 or PlayerController.$stable);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `App$lambda$15$0$6$4$0`(`$nowPlaying$delegate`: MutableState): Unit {
   App$lambda$7(`$nowPlaying$delegate`, !App$lambda$6(`$nowPlaying$delegate`));
   return Unit.INSTANCE;
}

fun `App$lambda$15$0$6$5$0`(`$queueOpen$delegate`: MutableState): Unit {
   App$lambda$4(`$queueOpen$delegate`, !App$lambda$3(`$queueOpen$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1458326130, startOffset = 16598, endOffset = 16629)
fun `App$lambda$15$0$6$6`(`$player`: PlayerController, `$host`: WindowHost, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C285@16600L27:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1458326130, `$changed`, -1, "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:285)");
      }

      AmbientModeKt.AmbientScreen(`$player`, `$host`, `$composer`, PlayerController.$stable, 0);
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
@FunctionKeyMeta(key = 544642809, startOffset = 17249, endOffset = 17307)
fun `App$lambda$15$0$6$7`(`$host`: WindowHost, `$this_Box`: BoxScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C292@17251L54:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(544642809, `$changed`, -1, "com.auralys.desktop.App.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:292)");
      }

      WidgetsKt.CaptionButtons(`$host`, `$this_Box`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopEnd()), `$composer`, 0, 0);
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
@FunctionKeyMeta(key = 1214254089, startOffset = 7648, endOffset = 17409)
fun `App$lambda$15$0`(
   `$skin`: Skin,
   `$focus`: FocusRequester,
   `$held`: HashSet,
   `$player`: PlayerController,
   `$nav`: Nav,
   `$host`: WindowHost,
   `$nowPlaying$delegate`: MutableState,
   `$queueOpen$delegate`: MutableState,
   `$backdrop`: LayerBackdrop,
   `$search`: SearchModel,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C160@7672L59,161@7772L100,161@7744L128,176@8318L21,179@8455L3404,172@8177L9222:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1214254089, `$changed`, -1, "com.auralys.desktop.App.<anonymous>.<anonymous> (App.kt:160)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1332924156, "CC(remember):App.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var173: Any = AnimatableKt.Animatable$default(1.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(var173);
         var10000 = var173;
      } else {
         var10000 = `$changed$iv`;
      }

      val `modifier$iv`: Animatable = var10000 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Mini.INSTANCE.getActive();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1332920915, "CC(remember):App.kt#9igjgp");
      var var151: Boolean = `$composer`.changedInstance(`modifier$iv`);
      `$changed$iv` = `$composer`.rememberedValue();
      var var252: Any;
      if (!var151 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var252 = `$changed$iv`;
      } else {
         var252 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`modifier$iv`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$dip = `$dip`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10000: Animatable = this.$dip;
                     val var10001: java.lang.Float = Boxing.boxFloat(0.0F);
                     val var10002: Continuation = this as Continuation;
                     this.label = 1;
                     if (var10000.snapTo(var10001, var10002) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  case 2:
                     ResultKt.throwOnFailure(`$result`);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               val var3: Animatable = this.$dip;
               val var4: java.lang.Float = Boxing.boxFloat(1.0F);
               val var5: AnimationSpec = AnimationSpecKt.tween$default(420, 0, null, 6, null) as AnimationSpec;
               val var10005: Continuation = this as Continuation;
               this.label = 2;
               return if (Animatable.animateTo$default(var3, var4, var5, null, null, var10005, 12, null) === var2) var2 else Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$dip, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var252);
         var252 = var252;
      }

      val var144: Function2 = var252 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var144, `$composer`, 0);
      if (Mini.INSTANCE.getActive()) {
         `$composer`.startReplaceGroup(1629258579);
         ComposerKt.sourceInformation(`$composer`, "166@7981L21,166@7920L182");
         var10000 = BackgroundKt.background-bw27NRU$default(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$skin`.getBg-0d7_KjU(), null, 2, null
         );
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1332914306, "CC(remember):App.kt#9igjgp");
         var151 = `$composer`.changedInstance(`modifier$iv`);
         `$changed$iv` = `$composer`.rememberedValue();
         if (!var151 && `$changed$iv` != Composer.Companion.getEmpty()) {
            var252 = `$changed$iv`;
         } else {
            var252 = AppKt::App$lambda$15$0$2$0;
            `$composer`.updateRememberedValue(var252);
            var252 = var252;
         }

         val var148: Function1 = var252 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var149: Modifier = GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, var148);
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val var179: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val var183: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val var185: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val var186: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val var187: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var149);
         val var188: Function0 = ComposeUiNode.Companion.getConstructor();
         val var189: Int = 6 or 896 and var183 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var188);
         } else {
            `$composer`.useNode();
         }

         val var191: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(var191, var179, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(var191, var186, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         androidx.compose.runtime.Updater.set-impl(var191, var185, ComposeUiNode.Companion.getSetCompositeKeyHash());
         androidx.compose.runtime.Updater.reconcile-impl(var191, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(var191, var187, ComposeUiNode.Companion.getSetModifier());
         val var193: Int = 14 and var189 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val var195: Int = 6 or 112 and 0 shr 6;
         val var196: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2081592319, "C167@8026L24,168@8071L13:App.kt#31dvcs");
         ExtrasKt.MiniPlayer(`$player`, `$host`, `$composer`, PlayerController.$stable);
         OverlayKt.OverlayHost(`$composer`, 0);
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

         return Unit.INSTANCE;
      }

      `$composer`.startReplaceGroup(1629510361);
      `$composer`.endReplaceGroup();
      var10000 = BackgroundKt.background-bw27NRU$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$skin`.getBg-0d7_KjU(), null, 2, null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1332903522, "CC(remember):App.kt#9igjgp");
      var151 = `$composer`.changedInstance(`modifier$iv`);
      `$changed$iv` = `$composer`.rememberedValue();
      if (!var151 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var252 = `$changed$iv`;
      } else {
         var252 = AppKt::App$lambda$15$0$4$0;
         `$composer`.updateRememberedValue(var252);
         var252 = var252;
      }

      val var145: Function1 = var252 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = FocusableKt.focusable$default(
         FocusRequesterModifierKt.focusRequester(GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, var145), `$focus`), false, null, 3, null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1332895755, "CC(remember):App.kt#9igjgp");
      var151 = `$composer`.changedInstance(`$held`) or `$composer`.changedInstance(`$player`) or `$composer`.changedInstance(`$nav`);
      `$changed$iv` = `$composer`.rememberedValue();
      if (!var151 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var252 = `$changed$iv`;
      } else {
         var252 = new Function1<KeyEvent, java.lang.Boolean>(`$held`, `$player`, `$nav`, `$nowPlaying$delegate`, `$queueOpen$delegate`) {
            {
               this.$held = `$held`;
               this.$player = `$player`;
               this.$nav = `$nav`;
               this.$nowPlaying$delegate = `$nowPlaying$delegate`;
               this.$queueOpen$delegate = `$queueOpen$delegate`;
            }

            public final java.lang.Boolean invoke_ZmokQxo/* $VF was: invoke-ZmokQxo*/(Object e) {
               if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(e), KeyEventType.Companion.getKeyUp-CS__XNY())) {
                  this.$held.remove(Key.box-impl(KeyEvent_desktopKt.getKey-ZmokQxo(e)));
                  return false;
               } else if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(e), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                  return false;
               } else {
                  val repeated: Boolean = !this.$held.add(Key.box-impl(KeyEvent_desktopKt.getKey-ZmokQxo(e)));
                  if (AmbientMode.INSTANCE.getActive()) {
                     AmbientMode.INSTANCE.poke();
                  }

                  val var10000: Boolean;
                  if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getEscape-EK5gGoQ())) {
                     if (Overlay.INSTANCE.getMenu() != null) {
                        Overlay.INSTANCE.closeMenu();
                     } else if (Overlay.INSTANCE.getDialog() != null) {
                        Overlay.INSTANCE.dismissByUser();
                     } else if (AmbientMode.INSTANCE.getActive()) {
                        AmbientMode.INSTANCE.close();
                     } else if (AppKt.access$App$lambda$6(this.$nowPlaying$delegate)) {
                        AppKt.access$App$lambda$7(this.$nowPlaying$delegate, false);
                     } else {
                        if (!AppKt.access$App$lambda$3(this.$queueOpen$delegate)) {
                           return false;
                        }

                        AppKt.access$App$lambda$4(this.$queueOpen$delegate, false);
                     }

                     var10000 = true;
                  } else if (!KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                     || !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getEquals-EK5gGoQ())
                        && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getPlus-EK5gGoQ())
                        && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getNumPadAdd-EK5gGoQ())) {
                     if (!KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                        || !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getMinus-EK5gGoQ())
                           && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getNumPadSubtract-EK5gGoQ())) {
                        if (!KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                           || !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getZero-EK5gGoQ())
                              && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getNumPad0-EK5gGoQ())) {
                           if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                              && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getK-EK5gGoQ())) {
                              if (!repeated) {
                                 Palette.INSTANCE.toggle();
                              }

                              var10000 = true;
                           } else if (Overlay.INSTANCE.getDialog() != null || Overlay.INSTANCE.getMenu() != null) {
                              var10000 = false;
                           } else if (Typing.INSTANCE.getActive()) {
                              var10000 = false;
                           } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getA-EK5gGoQ())
                              && !KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                              && !KeyEvent_desktopKt.isAltPressed-ZmokQxo(e)) {
                              if (!repeated) {
                                 AmbientMode.INSTANCE.toggle(this.$player.getCurrent() != null);
                              }

                              var10000 = true;
                           } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getSpacebar-EK5gGoQ())) {
                              if (!repeated) {
                                 this.$player.toggle();
                              }

                              var10000 = true;
                           } else if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                              && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionRight-EK5gGoQ())) {
                              if (!repeated) {
                                 PlayerController.next$default(this.$player, false, 1, null);
                              }

                              var10000 = true;
                           } else if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                              && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionLeft-EK5gGoQ())) {
                              if (!repeated) {
                                 this.$player.previous();
                              }

                              var10000 = true;
                           } else if ((
                                 !KeyEvent_desktopKt.isAltPressed-ZmokQxo(e)
                                    || !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionLeft-EK5gGoQ())
                              )
                              && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getBackspace-EK5gGoQ())) {
                              if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionRight-EK5gGoQ())) {
                                 this.$player.seek(RangesKt.coerceAtMost(this.$player.livePosition() + (long)5000, this.$player.getDurationMs()));
                                 var10000 = true;
                              } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionLeft-EK5gGoQ())) {
                                 this.$player.seek(RangesKt.coerceAtLeast(this.$player.livePosition() - (long)5000, 0L));
                                 var10000 = true;
                              } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionUp-EK5gGoQ())) {
                                 this.$player.changeVolume(RangesKt.coerceAtMost(this.$player.getVolume() + 0.05F, 1.0F));
                                 var10000 = true;
                              } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDirectionDown-EK5gGoQ())) {
                                 this.$player.changeVolume(RangesKt.coerceAtLeast(this.$player.getVolume() - 0.05F, 0.0F));
                                 var10000 = true;
                              } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getM-EK5gGoQ())) {
                                 this.$player.toggleMute();
                                 var10000 = true;
                              } else {
                                 var10000 = false;
                              }
                           } else {
                              if (!repeated && this.$nav.getCanBack()) {
                                 this.$nav.back();
                              }

                              var10000 = true;
                           }
                        } else {
                           if (!repeated) {
                              Display.INSTANCE.stepZoom(null);
                           }

                           var10000 = true;
                        }
                     } else {
                        if (!repeated) {
                           Display.INSTANCE.stepZoom(-1);
                        }

                        var10000 = true;
                     }
                  } else {
                     if (!repeated) {
                        Display.INSTANCE.stepZoom(1);
                     }

                     var10000 = true;
                  }

                  return var10000;
               }
            }
         };
         `$composer`.updateRememberedValue(var252);
         var252 = var252;
      }

      val var146: Function1 = var252 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var147: Modifier = KeyInputModifierKt.onPreviewKeyEvent((Modifier)var10000, var146);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var147);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -450540187,
         "C222@12014L3422,265@15454L57,270@15704L6,271@15813L6,272@15875L91,267@15529L437,280@16155L28,281@16215L26,276@15984L376,285@16598L31,285@16497L132,286@16646L107,287@16770L13:App.kt#31dvcs"
      );
      val `modifier$ivx`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null)
         .then(
            if (Quality.INSTANCE.getBackdropBlur())
               LayerBackdropModifierKt.layerBackdrop(Modifier.Companion as Modifier, `$backdrop`)
               else
               Modifier.Companion as Modifier
         );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 844942523, "C223@12143L72,226@12513L114,228@12789L36,229@12846L2572:App.kt#31dvcs");
      var10000 = `$player`.getCurrent();
      WidgetsKt.Ambient(
         if (var10000 != null) var10000.getThumbnail() else null,
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         false,
         false,
         `$composer`,
         3120,
         4
      );
      BoxKt.Box(
         BackgroundKt.background-bw27NRU$default(
            SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, SidebarWidth), 0.0F, 1, null),
            ShadeMath.INSTANCE.sidebarTone-2_19RoU(`$skin`.getSide-0d7_KjU(), `$skin`.getBg-0d7_KjU(), `$skin`.getDark()),
            null,
            2,
            null
         ),
         `$composer`,
         0
      );
      var10000 = `$player`.getCurrent();
      ShadeKt.ShadeWash(if (var10000 != null) var10000.getThumbnail() else null, null, `$composer`, 0, 2);
      val `modifier$ivxx`: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), SidebarWidth, 0.0F, 0.0F, 0.0F, 14, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivxx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivxx`);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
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
      val `$changedxxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1340250369, "C230@12930L2466:App.kt#31dvcs");
      val `modifier$ivxxx`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$ivxxx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivxxx`);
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

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$App_u24lambda_u2415_u240_u246_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 590669422, "C231@13055L14,231@12991L90,232@13165L2205,232@13110L2260:App.kt#31dvcs");
      var10000 = `$host`;
      var252 = `$search`;
      val var10002: Route = `$nav`.getRoute();
      val var10003: Boolean = `$nav`.getCanBack();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 850337528, "CC(remember):App.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$nav`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var10004: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10004 = `it$ivx`;
      } else {
         val var135: Function0 = AppKt::App$lambda$15$0$6$0$0$0$0$0;
         var10000 = `$host`;
         var252 = `$search`;
         `$composer`.updateRememberedValue(var135);
         var10004 = var135;
      }

      val var137: Function0 = var10004 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TopBar((WindowHost)var10000, (SearchModel)var252, var10002, var10003, var137, `$nav`, `$composer`, SearchModel.$stable shl 3 or Nav.$stable shl 15);
      BoxWithConstraintsKt.BoxWithConstraints(
         SizeKt.fillMaxWidth$default(
            ColumnScope.weight$default(`$this$App_u24lambda_u2415_u240_u246_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
            0.0F,
            1,
            null
         ),
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-1556208108, true, AppKt::App$lambda$15$0$6$0$0$0$1, `$composer`, 54) as Function3,
         `$composer`,
         3072,
         6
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
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      Sidebar(
         `$host`,
         `$nav`,
         `$this$App_u24lambda_u2415_u240_u246`.align(Modifier.Companion as Modifier, Alignment.Companion.getCenterStart()),
         `$composer`,
         Nav.$stable shl 3
      );
      val var249: Boolean = App$lambda$3(`$queueOpen$delegate`);
      var252 = `$this$App_u24lambda_u2415_u240_u246`.align(Modifier.Companion as Modifier, Alignment.Companion.getCenterEnd());
      val var262: FiniteAnimationSpec = AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 539768489, "CC(remember):App.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      val var265: Any;
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var141: Function1 = AppKt::App$lambda$15$0$6$1$0;
         `$composer`.updateRememberedValue(var141);
         var265 = var141;
      } else {
         var265 = `it$ivxx`;
      }

      val var198: Function1 = var265 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var263: EnterTransition = EnterExitTransitionKt.slideInHorizontally(var262, var198)
         .plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null));
      val var266: FiniteAnimationSpec = AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 539771977, "CC(remember):App.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var142: Function1 = AppKt::App$lambda$15$0$6$2$0;
         `$composer`.updateRememberedValue(var142);
         var10004 = var142;
      } else {
         var10004 = `it$ivxx`;
      }

      val var199: Function1 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Reveal(
         var249,
         (Modifier)var252,
         var263,
         EnterExitTransitionKt.slideOutHorizontally(var266, var199)
            .plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null)),
         ComposableLambdaKt.rememberComposableLambda(1079415589, true, AppKt::App$lambda$15$0$6$3, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         28032,
         0
      );
      var10000 = `$player`;
      val var259: Boolean = App$lambda$6(`$nowPlaying$delegate`);
      val var264: Boolean = App$lambda$3(`$queueOpen$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 539782943, "CC(remember):App.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      val var267: Any;
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var238: Function0 = AppKt::App$lambda$15$0$6$4$0;
         var10000 = `$player`;
         `$composer`.updateRememberedValue(var238);
         var267 = var238;
      } else {
         var267 = `it$ivxx`;
      }

      val var200: Function0 = var267 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var var268: Function0 = var200;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 539784861, "CC(remember):App.kt#9igjgp");
      `it$ivxx` = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var239: Function0 = AppKt::App$lambda$15$0$6$5$0;
         var268 = var200;
         `$composer`.updateRememberedValue(var239);
         var10004 = var239;
      } else {
         var10004 = `it$ivxx`;
      }

      val var201: Function0 = var10004 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      PlayerBar(
         (PlayerController)var10000,
         var259,
         var264,
         var268,
         var201,
         PaddingKt.padding-qDBjuR0$default(
            `$this$App_u24lambda_u2415_u240_u246`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomStart()),
            SidebarWidth,
            0.0F,
            0.0F,
            0.0F,
            14,
            null
         ),
         `$composer`,
         27648 or PlayerController.$stable,
         0
      );
      WidgetsKt.Reveal(
         AmbientMode.INSTANCE.getActive(),
         null,
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(420, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(260, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         ComposableLambdaKt.rememberComposableLambda(-1458326130, true, AppKt::App$lambda$15$0$6$6, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         28032,
         2
      );
      ToastHost(
         PaddingKt.padding-qDBjuR0$default(
            `$this$App_u24lambda_u2415_u240_u246`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomCenter()),
            SidebarWidth,
            0.0F,
            0.0F,
            Dp.constructor-impl(BarHeight + Dp.constructor-impl((float)16)),
            6,
            null
         ),
         `$composer`,
         0
      );
      OverlayKt.OverlayHost(`$composer`, 0);
      if (AmbientMode.INSTANCE.getActive() && !AmbientMode.INSTANCE.getChrome()) {
         `$composer`.startReplaceGroup(-445378657);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-445683294);
         ComposerKt.sourceInformation(`$composer`, "");
         if (AmbientMode.INSTANCE.getActive()) {
            `$composer`.startReplaceGroup(539817268);
            ComposerKt.sourceInformation(`$composer`, "292@17249L58,292@17226L81");
            SkinKt.AuralysTheme(
               SkinKt.getDarkSkin(),
               ComposableLambdaKt.rememberComposableLambda(544642809, true, AppKt::App$lambda$15$0$6$7, `$composer`, 54) as (Composer?, Int?) -> Unit,
               `$composer`,
               48
            );
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(539820025);
            ComposerKt.sourceInformation(`$composer`, "292@17313L54");
            WidgetsKt.CaptionButtons(
               `$host`, `$this$App_u24lambda_u2415_u240_u246`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopEnd()), `$composer`, 0, 0
            );
            `$composer`.endReplaceGroup();
         }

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

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2106902327, startOffset = 7396, endOffset = 17415)
fun `App$lambda$15`(
   `$nav`: Nav,
   `$player`: PlayerController,
   `$backdrop`: LayerBackdrop,
   `$coverTint`: Color,
   `$skin`: Skin,
   `$focus`: FocusRequester,
   `$held`: HashSet,
   `$host`: WindowHost,
   `$nowPlaying$delegate`: MutableState,
   `$queueOpen$delegate`: MutableState,
   `$search`: SearchModel,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C159@7648L9761,154@7406L10003:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2106902327, `$changed`, -1, "com.auralys.desktop.App.<anonymous> (App.kt:154)");
      }

      CompositionLocalKt.CompositionLocalProvider(
         new ProvidedValue[]{
            NavKt.getLocalNav().provides(`$nav`),
            NavKt.getLocalPlayer().provides(`$player`),
            SurfacesKt.getLocalBackdrop().provides(if (Quality.INSTANCE.getBackdropBlur()) `$backdrop` else null),
            CoverTintKt.getLocalCoverTint().provides(`$coverTint`)
         },
         ComposableLambdaKt.rememberComposableLambda(1214254089, true, AppKt::App$lambda$15$0, `$composer`, 54) as Function2,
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

fun `App$lambda$16`(
   `$player`: PlayerController,
   `$host`: WindowHost,
   `$startRoute`: Route,
   `$startQueue`: Boolean,
   `$startNowPlaying`: Boolean,
   `$searchOverride`: SearchModel,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   App(
      `$player`,
      `$host`,
      `$startRoute`,
      `$startQueue`,
      `$startNowPlaying`,
      `$searchOverride`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `Page$lambda$4$0$0`(`$s`: SongItem): Unit {
   Store.INSTANCE.removeDownload(`$s`.getId());
   return Unit.INSTANCE;
}

fun `Page$lambda$4$0`(s: SongItem): java.util.List {
   return CollectionsKt.listOf(
      new MenuEntry("Hapus unduhan", RemoveCircleOutlineKt.getRemoveCircleOutline(Rounded.INSTANCE), true, false, AppKt::Page$lambda$4$0$0, 8, null)
   );
}

fun `Page$lambda$5`(`$route`: Route, `$search`: SearchModel, `$playing`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Page(`$route`, `$search`, `$playing`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$0$0`(`$nav`: Nav): Unit {
   `$nav`.root(Route.Home.INSTANCE);
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$1$0`(`$nav`: Nav): Unit {
   `$nav`.root(Route.Explore.INSTANCE);
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$2$0`(`$nav`: Nav): Unit {
   `$nav`.root(new Route.Library(0, 1, null));
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$3$0`(`$nav`: Nav): Unit {
   `$nav`.root(Route.Liked.INSTANCE);
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$4$0`(`$nav`: Nav): Unit {
   `$nav`.root(Route.History.INSTANCE);
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$5$0`(`$nav`: Nav): Unit {
   `$nav`.root(Route.Downloads.INSTANCE);
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$0$6$0$0`(`$nav`: Nav, `$p`: UserPlaylist): Unit {
   `$nav`.root(new Route.Local(`$p`.getId()));
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$1$0`(`$nav`: Nav): Unit {
   `$nav`.root(Route.Stats.INSTANCE);
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$0$2$0`(`$nav`: Nav): Unit {
   `$nav`.root(new Route.Settings(0, 1, null));
   return Unit.INSTANCE;
}

fun `Sidebar$lambda$1`(`$host`: WindowHost, `$nav`: Nav, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Sidebar(`$host`, `$nav`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SideLabel$lambda$0`(`$text`: java.lang.String, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SideLabel(`$text`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `NavItem$lambda$1`(
   `$label`: java.lang.String,
   `$icon`: ImageVector,
   `$iconSelected`: ImageVector,
   `$selected`: Boolean,
   `$count`: Int,
   `$onClick`: Function0,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   NavItem(
      `$label`,
      `$icon`,
      `$iconSelected`,
      `$selected`,
      `$count`,
      `$onClick`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -417707779, startOffset = 24337, endOffset = 24455)
fun `TopBar$lambda$0$0$0$0`(`$onBack`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C412@24359L78:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-417707779, `$changed`, -1, "com.auralys.desktop.TopBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:412)");
      }

      WidgetsKt.IconBtn-XW89MRY(
         ArrowBackKt.getArrowBack(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE),
         "Kembali",
         `$onBack`,
         null,
         null,
         Dp.constructor-impl((float)40),
         0.0F,
         false,
         false,
         `$composer`,
         196656,
         472
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `TopBar$lambda$0$0$1$0$0`(`$search`: SearchModel, `$route`: Route, `$nav`: Nav, it: java.lang.String): Unit {
   `$search`.onQueryChange(it);
   if (!(`$route` == Route.Search.INSTANCE)) {
      `$nav`.root(Route.Search.INSTANCE);
   }

   return Unit.INSTANCE;
}

fun `TopBar$lambda$0$0$1$1$0`(`$route`: Route, `$nav`: Nav, `$search`: SearchModel): Unit {
   if (!(`$route` == Route.Search.INSTANCE)) {
      `$nav`.root(Route.Search.INSTANCE);
   }

   `$search`.run();
   return Unit.INSTANCE;
}

fun `TopBar$lambda$0$0$1$2$0$0`(`$search`: SearchModel): Unit {
   `$search`.onQueryChange("");
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 495698969, startOffset = 24933, endOffset = 25130)
fun `TopBar$lambda$0$0$1$2`(`$search`: SearchModel, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(495698969, `$changed`, -1, "com.auralys.desktop.TopBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:421)");
      }

      if (`$search`.getQuery().length() <= 0) {
         `$composer`.startReplaceGroup(1270595433);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1270482035);
         ComposerKt.sourceInformation(`$composer`, "421@25028L28,421@24990L118");
         val var4: ImageVector = CloseKt.getClose(Rounded.INSTANCE);
         val var5: Float = Dp.constructor-impl((float)26);
         val var20: Float = Dp.constructor-impl((float)16);
         val var22: Long = `$skin`.getMuted-0d7_KjU();
         var var10000: ImageVector = var4;
         var var10001: java.lang.String = "Hapus";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -374657579, "CC(remember):App.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$search`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var19: Function0 = AppKt::TopBar$lambda$0$0$1$2$0$0;
            var10000 = var4;
            var10001 = "Hapus";
            `$composer`.updateRememberedValue(var19);
            var10002 = var19;
         }

         val var9: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.IconBtn-XW89MRY(var10000, var10001, var9, null, Color.box-impl(var22), var5, var20, false, false, `$composer`, 1769520, 392);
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
@FunctionKeyMeta(key = -1873422651, startOffset = 24066, endOffset = 25213)
fun `TopBar$lambda$0`(
   `$canBack`: Boolean, `$onBack`: Function0, `$search`: SearchModel, `$route`: Route, `$nav`: Nav, `$skin`: Skin, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C409@24076L1131:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1873422651, `$changed`, -1, "com.auralys.desktop.TopBar.<anonymous> (App.kt:409)");
      }

      val var79: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)16),
         0.0F,
         Dp.constructor-impl((float)150),
         0.0F,
         10,
         null
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var79);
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
      val `$changedx`: Int = 6 or 112 and 390 shr 6;
      val `$this$TopBar_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1701882144, "C410@24203L266,415@24482L28,416@24523L674:App.kt#31dvcs");
      var var82: Modifier = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)40));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      var `$changed$iv$ivx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var82);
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
      var `$changedxx`: Int = 6 or 112 and 6 shr 6;
      var `$this$TopBar_u24lambda_u240_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1637066872, "C411@24337L118,411@24247L208:App.kt#31dvcs");
      WidgetsKt.Reveal(
         `$canBack`,
         null,
         EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(140, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, null, 6, null) as FiniteAnimationSpec, 0.0F, 2, null),
         ComposableLambdaKt.rememberComposableLambda(-417707779, true, AppKt::TopBar$lambda$0$0$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         28032,
         2
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
      var82 = RowScope.weight$default(`$this$TopBar_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivx` = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      `$changed$iv$ivx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, var82);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 0 shr 6;
      `$this$TopBar_u24lambda_u240_u240_u241` = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1839613494, "C418@24614L79,419@24833L67,420@24933L197,417@24566L617:App.kt#31dvcs");
      val var117: java.lang.String = `$search`.getQuery();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1741771949, "CC(remember):App.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(`$search`) or `$composer`.changedInstance(`$route`) or `$composer`.changedInstance(`$nav`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var119: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var119 = `it$iv`;
      } else {
         var119 = AppKt::TopBar$lambda$0$0$1$0$0;
         `$composer`.updateRememberedValue(var119);
         var119 = var119;
      }

      val `$this$dp$iv`: Function1 = var119 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var119 = `$this$dp$iv`;
      var var10002: java.lang.String = "Cari lagu, album, atau artis";
      val var121: Modifier = SizeKt.fillMaxWidth$default(
         SizeKt.widthIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)440), 1, null), 0.0F, 1, null
      );
      val var10004: ImageVector = SearchKt.getSearch(Rounded.INSTANCE);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1741764953, "CC(remember):App.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$route`) or `$composer`.changedInstance(`$nav`) or `$composer`.changedInstance(`$search`);
      `it$iv` = `$composer`.rememberedValue();
      val var10005: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10005 = `it$iv`;
      } else {
         val var77: Function0 = AppKt::TopBar$lambda$0$0$1$1$0;
         var119 = `$this$dp$iv`;
         var10002 = "Cari lagu, album, atau artis";
         `$composer`.updateRememberedValue(var77);
         var10005 = var77;
      }

      val var114: Function0 = var10005 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysField-yKJFJhA(
         var117,
         (Function1<? super java.lang.String, Unit>)var119,
         var10002,
         var121,
         var10004,
         var114,
         null,
         ComposableLambdaKt.rememberComposableLambda(495698969, true, AppKt::TopBar$lambda$0$0$1$2, `$composer`, 54) as (Composer?, Int?) -> Unit,
         false,
         true,
         0.0F,
         `$composer`,
         817892736,
         0,
         1344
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

   return Unit.INSTANCE;
}

fun `TopBar$lambda$1`(
   `$host`: WindowHost,
   `$search`: SearchModel,
   `$route`: Route,
   `$canBack`: Boolean,
   `$onBack`: Function0,
   `$nav`: Nav,
   `$$changed`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   TopBar(`$host`, `$search`, `$route`, `$canBack`, `$onBack`, `$nav`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$0$2$0`(`$song`: SongItem): Unit {
   Store.INSTANCE.toggleLike(`$song`);
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$1$0$0$0`(`$player`: PlayerController): Unit {
   `$player`.setShuffle(!`$player`.getShuffle());
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$1$0$1$0`(`$player`: PlayerController): Unit {
   `$player`.previous();
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$1$0$2$0`(`$player`: PlayerController): Unit {
   `$player`.toggle();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 728015296, startOffset = 28061, endOffset = 28281)
fun `PlayerBar$lambda$0$1$0$3$0`(`$skin`: Skin, playing: Boolean, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(playing)481@28102L153:App.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(playing)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            728015296, `$dirty`, -1, "com.auralys.desktop.PlayerBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:481)"
         );
      }

      IconKt.Icon-ww6aTOc(
         if (playing) PauseKt.getPause(Rounded.INSTANCE) else PlayArrowKt.getPlayArrow(Rounded.INSTANCE),
         if (playing) "Jeda" else "Putar",
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)26)),
         `$skin`.getOnInk-0d7_KjU(),
         `$composer`,
         384,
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

fun `PlayerBar$lambda$0$1$0$4$0`(`$player`: PlayerController): Unit {
   PlayerController.next$default(`$player`, false, 1, null);
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$1$0$5$0`(`$player`: PlayerController): Unit {
   `$player`.setRepeat(Repeat.getEntries().get((`$player`.getRepeat().ordinal() + 1) % Repeat.getEntries().size()) as Repeat);
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$2$0$0`(): Unit {
   Mini.INSTANCE.setActive(true);
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$2$1$0`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$AppKt.INSTANCE.getLambda$-744324597$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$0$2$2$0`(`$player`: PlayerController, it: Float): Unit {
   `$player`.changeVolume(it);
   return Unit.INSTANCE;
}

fun `PlayerBar$lambda$1`(
   `$player`: PlayerController,
   `$nowPlaying`: Boolean,
   `$queueOpen`: Boolean,
   `$onNowPlaying`: Function0,
   `$onQueue`: Function0,
   `$modifier`: Modifier,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   PlayerBar(
      `$player`,
      `$nowPlaying`,
      `$queueOpen`,
      `$onNowPlaying`,
      `$onQueue`,
      `$modifier`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `SeekBar$lambda$4$0$0`(`$dragging$delegate`: MutableState, it: Float): Unit {
   SeekBar$lambda$3(`$dragging$delegate`, it);
   return Unit.INSTANCE;
}

fun `SeekBar$lambda$4$1$0`(`$dragging$delegate`: MutableState, `$player`: PlayerController, `$duration`: Long): Unit {
   val var10000: java.lang.Float = SeekBar$lambda$2(`$dragging$delegate`);
   if (var10000 != null) {
      `$player`.seek((long)(var10000.floatValue() * (float)`$duration`));
   }

   SeekBar$lambda$3(`$dragging$delegate`, null);
   return Unit.INSTANCE;
}

fun `SeekBar$lambda$5`(`$player`: PlayerController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SeekBar(`$player`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `QueuePanel$lambda$0$0$1$0`(`$player`: PlayerController): Unit {
   `$player`.clearUpcoming();
   Toasts.show$default(Toasts.INSTANCE, "Antrean dibersihkan", false, null, null, 14, null);
   return Unit.INSTANCE;
}

fun `QueuePanel$lambda$0$2$0`(`$player`: PlayerController, `$this$LazyColumn`: LazyListScope): Unit {
   val `items$iv`: java.util.List = `$player`.getQueue();
   `$this$LazyColumn`.items(
      `items$iv`.size(),
      null,
      new AppKt$QueuePanel$lambda$0$2$0$$inlined$itemsIndexed$default$2(`items$iv`),
      ComposableLambdaKt.composableLambdaInstance(2039820996, true, new AppKt$QueuePanel$lambda$0$2$0$$inlined$itemsIndexed$default$3(`items$iv`, `$player`)) as Function4
   );
   return Unit.INSTANCE;
}

fun `QueuePanel$lambda$1`(`$player`: PlayerController, `$onClose`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   QueuePanel(`$player`, `$onClose`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ToastHost$lambda$0$0$0$0`(it: Int): Int {
   return it;
}

fun `ToastHost$lambda$0$0$1$0$0$0`(`$toast`: Toasts.Toast, `$this_Row`: RowScope, `$action`: Function0): Unit {
   Toasts.INSTANCE.getItems().remove(`$toast`);

   try {
      `$action`.invoke();
      val var7: Any = Result.constructor-impl(Unit.INSTANCE);
   } catch (var6: java.lang.Throwable) {
      val `$this$ToastHost_u24lambda_u240_u240_u241_u240_u240_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 172636470, startOffset = 33533, endOffset = 35438)
fun `ToastHost$lambda$0$0$1`(`$skin`: Skin, `$toast`: Toasts.Toast, `$inverse`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C582@33613L1807:App.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(172636470, `$changed`, -1, "com.auralys.desktop.ToastHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (App.kt:581)");
      }

      val shape: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14));
      val var75: Modifier = PaddingKt.padding-VpY3zN4(
         BackgroundKt.background-bw27NRU(
            SurfacesKt.softShadow-egsonGA(
               SizeKt.widthIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)560), 1, null),
               Dp.constructor-impl((float)12),
               shape as Shape,
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null),
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3F, 0.0F, 0.0F, 0.0F, 14, null)
            ),
            `$skin`.getText-0d7_KjU(),
            shape as Shape
         ),
         Dp.constructor-impl((float)18),
         Dp.constructor-impl((float)12)
      );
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
      val `$this$ToastHost_u24lambda_u240_u240_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 49189184, "C594@34321L99:App.kt#31dvcs");
      if (`$toast`.getError()) {
         `$composer`.startReplaceGroup(49171358);
         ComposerKt.sourceInformation(`$composer`, "591@34148L64,592@34241L29");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU(
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)),
               `$inverse`.getDanger-0d7_KjU(),
               RoundedCornerShapeKt.getCircleShape() as Shape
            ),
            `$composer`,
            0
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(49342416);
         `$composer`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         `$toast`.getText(),
         `$this$ToastHost_u24lambda_u240_u240_u241_u240`.weight(Modifier.Companion as Modifier, 1.0F, false),
         `$skin`.getOnInk-0d7_KjU(),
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
         0,
         0,
         131064
      );
      val var83: java.lang.String = `$toast`.getActionLabel();
      val var86: Function0 = `$toast`.getAction();
      if (var83 != null && var86 != null) {
         `$composer`.startReplaceGroup(49798457);
         ComposerKt.sourceInformation(`$composer`, "599@34791L56,599@34777L111,600@34917L29,601@34975L397");
         ComposerKt.sourceInformationMarkerStart(`$composer`, -829676406, "CC(remember):App.kt#9igjgp");
         val `propagateMinConstraints$iv`: Boolean = `$composer`.changedInstance(`$toast`) or (
            (`$changedx` and 14 xor 6) > 4 && `$composer`.changed(`$this$ToastHost_u24lambda_u240_u240_u241_u240`) || (`$changedx` and 6) == 4
         ) or `$composer`.changed(var86);
         val `$changed$ivx`: Any = `$composer`.rememberedValue();
         val var102: Any;
         if (!`propagateMinConstraints$iv` && `$changed$ivx` != Composer.Companion.getEmpty()) {
            var102 = `$changed$ivx`;
         } else {
            val `modifier$iv$iv`: Any = AppKt::ToastHost$lambda$0$0$1$0$0$0;
            `$composer`.updateRememberedValue(`modifier$iv$iv`);
            var102 = `modifier$iv$iv`;
         }

         val `modifier$iv`: Function0 = var102 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val touch: Touch = MotionKt.rememberTouch(`modifier$iv`, false, 1.04F, 0.95F, null, `$composer`, 3456, 18);
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
         val var97: Modifier = PaddingKt.padding-VpY3zN4(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(Modifier.Companion.then(touch.getModifier()), RoundedCornerShapeKt.RoundedCornerShape(50) as Shape),
               Color.copy-wmQWz5c$default(`$skin`.getOnInk-0d7_KjU(), if (touch.getHovered()) 0.26F else 0.16F, 0.0F, 0.0F, 0.0F, 14, null),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)12),
            Dp.constructor-impl((float)5)
         );
         val var89: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var89, false);
         val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var97);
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
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$ToastHost_u24lambda_u240_u240_u241_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2146963558, "C604@35291L79:App.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            var83,
            null,
            `$skin`.getOnInk-0d7_KjU(),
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
            T.INSTANCE.getChip(),
            `$composer`,
            0,
            27648,
            106490
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(50435600);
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

fun `ToastHost$lambda$1`(`$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ToastHost(`$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$App$lambda$6`(`$nowPlaying$delegate`: MutableState): Boolean {
   return App$lambda$6(`$nowPlaying$delegate`);
}

@JvmSynthetic
fun `access$App$lambda$7`(`$nowPlaying$delegate`: MutableState, var1: Boolean) {
   App$lambda$7(`$nowPlaying$delegate`, var1);
}

@JvmSynthetic
fun `access$App$lambda$3`(`$queueOpen$delegate`: MutableState): Boolean {
   return App$lambda$3(`$queueOpen$delegate`);
}

@JvmSynthetic
fun `access$App$lambda$4`(`$queueOpen$delegate`: MutableState, var1: Boolean) {
   App$lambda$4(`$queueOpen$delegate`, var1);
}
