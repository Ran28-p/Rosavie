
package com.auralys.desktop

import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.lazy.LazyDslKt
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyListStateKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.SearchKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.IntState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.KeyEvent_desktopKt
import androidx.compose.ui.input.key.KeyInputModifierKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.poster.PosterEntry
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.CoroutineScope

private fun settingsSections(): List<String> {
   return CollectionsKt.listOf(new java.lang.String[]{"Tampilan", "Pemutar", "Lirik", "Konten", "Penyimpanan", "Privasi", "Cadangan", "Tentang"});
}

internal fun buildPaletteEntries(nav: Nav, player: PlayerController, query: String): List<PaletteEntry> {
   val entries: ArrayList = new ArrayList();
   buildPaletteEntries$page(entries, nav, "Beranda", Route.Home.INSTANCE, "home");
   buildPaletteEntries$page(entries, nav, "Jelajahi", Route.Explore.INSTANCE, "explore");
   buildPaletteEntries$page(entries, nav, "Pustaka", new Route.Library(0, 1, null), "library koleksi");
   buildPaletteEntries$page(entries, nav, "Disukai", Route.Liked.INSTANCE, "suka favorit");
   buildPaletteEntries$page(entries, nav, "Terakhir diputar", Route.History.INSTANCE, "riwayat");
   buildPaletteEntries$page(entries, nav, "Unduhan", Route.Downloads.INSTANCE, "download offline");
   buildPaletteEntries$page(entries, nav, "Statistik", Route.Stats.INSTANCE, "rekap streak");
   buildPaletteEntries$page$default(entries, nav, "Rekap", Route.Recap.INSTANCE, null, 16, null);
   buildPaletteEntries$page(entries, nav, "Pengaturan", new Route.Settings(0, 1, null), "setelan opsi");
   var liked: java.lang.Iterable = settingsSections();
   var `$i$f$forEachIndexed`: Int = 0;

   for (Object item$iv : $this$forEachIndexed$iv) {
      val `item$ivx`: Int = `$i$f$forEachIndexed`++;
      if (`item$ivx` < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      entries.add(
         new PaletteEntry(
            "Pengaturan: ${`destination$iv$iv` as java.lang.String}", PaletteGroup.PAGE, null, null, PaletteKt::buildPaletteEntries$lambda$1$0, 12, null
         )
      );
   }

   buildPaletteEntries$action(entries, "Putar atau jeda", "play pause", PaletteKt::buildPaletteEntries$lambda$2);
   buildPaletteEntries$action(entries, "Lagu berikutnya", "next lanjut", PaletteKt::buildPaletteEntries$lambda$3);
   buildPaletteEntries$action(entries, "Lagu sebelumnya", "previous kembali", PaletteKt::buildPaletteEntries$lambda$4);
   buildPaletteEntries$action(entries, "Acak: nyalakan atau matikan", "shuffle", PaletteKt::buildPaletteEntries$lambda$5);
   buildPaletteEntries$action(entries, "Mode ambient", "layar penuh fullscreen", PaletteKt::buildPaletteEntries$lambda$6);
   buildPaletteEntries$action(entries, "Mode mini", "pemutar kecil", PaletteKt::buildPaletteEntries$lambda$7);
   buildPaletteEntries$action(entries, "Gaya suara", "sound reverb nightcore", PaletteKt::buildPaletteEntries$lambda$8);
   buildPaletteEntries$action(entries, "Equalizer", "eq bass", PaletteKt::buildPaletteEntries$lambda$9);
   buildPaletteEntries$action(entries, "Timer tidur", "sleep", PaletteKt::buildPaletteEntries$lambda$10);
   buildPaletteEntries$action(entries, "Buat poster lagu", "poster foto gambar kartu", PaletteKt::buildPaletteEntries$lambda$11);
   buildPaletteEntries$action(entries, "Pintasan keyboard", "shortcut tombol", PaletteKt::buildPaletteEntries$lambda$12);
   buildPaletteEntries$action(entries, "Tema terang", "light", PaletteKt::buildPaletteEntries$lambda$13);
   buildPaletteEntries$action(entries, "Tema gelap", "dark", PaletteKt::buildPaletteEntries$lambda$14);
   buildPaletteEntries$action(entries, "Tema ikuti sistem", "system", PaletteKt::buildPaletteEntries$lambda$15);
   buildPaletteEntries$action(entries, "Efek berbayang: Mati", "shade", PaletteKt::buildPaletteEntries$lambda$16);
   buildPaletteEntries$action(entries, "Efek berbayang: Lembut", "shade", PaletteKt::buildPaletteEntries$lambda$17);
   buildPaletteEntries$action(entries, "Efek berbayang: Kuat", "shade", PaletteKt::buildPaletteEntries$lambda$18);
   if (PaletteMath.INSTANCE.normalize(query).length() > 0) {
      for (Object element$iv : $this$forEachIndexed$iv) {
         entries.add(
            new PaletteEntry((var26 as UserPlaylist).getName(), PaletteGroup.PLAYLIST, "playlist", null, PaletteKt::buildPaletteEntries$lambda$19$0, 8, null)
         );
      }

      liked = player.getQueue();
      `$i$f$forEachIndexed` = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var34: Int = `$i$f$forEachIndexed`++;
         if (var34 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         entries.add(
            new PaletteEntry(
               (var30 as SongItem).getTitle(),
               PaletteGroup.QUEUE,
               ComponentsKt.artistsOf(var30 as SongItem),
               ComponentsKt.artistsOf(var30 as SongItem),
               PaletteKt::buildPaletteEntries$lambda$20$0
            )
         );
      }

      var var20: java.lang.Iterable = Store.INSTANCE.getLiked() as java.lang.Iterable;
      val var31: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10));

      for (Object item$iv$iv : $this$map$iv) {
         var31.add(StoreKt.toSong(s as SavedSong));
      }

      val var17: java.util.List = var31 as java.util.List;
      var20 = var31 as java.util.List;
      var `index$ivx`: Int = 0;

      for (Object item$iv : $this$map$iv) {
         val var39: Int = `index$ivx`++;
         if (var39 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         entries.add(
            new PaletteEntry(
               (var36 as SongItem).getTitle(),
               PaletteGroup.LIKED,
               ComponentsKt.artistsOf(var36 as SongItem),
               ComponentsKt.artistsOf(var36 as SongItem),
               PaletteKt::buildPaletteEntries$lambda$22$0
            )
         );
      }

      entries.add(
         new PaletteEntry(
            "Cari \"${StringsKt.trim(query).toString()}\" di YouTube Music",
            PaletteGroup.SEARCH,
            null,
            null,
            PaletteKt::buildPaletteEntries$lambda$23,
            12,
            null
         )
      );
   }

   return entries;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 205873690, startOffset = 9252, endOffset = 12584)
public fun PaletteDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(205873690);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(PaletteDialog)N(dismiss)189@9318L7,190@9349L7,191@9386L7,192@9411L46,193@9478L33,194@9530L338,199@9897L16,199@9873L40,200@9930L23,201@9983L88,201@9958L113,211@10305L509,207@10194L2388:Palette.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(205873690, `$dirty`, -1, "com.auralys.desktop.PaletteDialog (Palette.kt:188)");
      }

      val nav: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var results: Any = `$composer`.consume(nav);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = results as Skin;
      val player: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var state: LazyListState = (LazyListState)`$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var62: Nav = state as Nav;
      val var64: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.consume(var64);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var63: PlayerController = `modifier$iv` as PlayerController;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 276125608, "CC(remember):Palette.kt#9igjgp");
      val `verticalArrangement$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`verticalArrangement$iv` === Composer.Companion.getEmpty()) {
         val var98: Any = SnapshotStateKt.mutableStateOf$default(Palette.INSTANCE.getSeedQuery$AuralysDesktop_app(), null, 2, null);
         `$composer`.updateRememberedValue(var98);
         var10000 = var98;
      } else {
         var10000 = `verticalArrangement$iv`;
      }

      val var67: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 276127739, "CC(remember):Palette.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var104: Any = SnapshotIntStateKt.mutableIntStateOf(0);
         `$composer`.updateRememberedValue(var104);
         var10000 = var104;
      } else {
         var10000 = `it$ivx`;
      }

      results = var10000 as MutableIntState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      state = PaletteDialog$lambda$1(var67);
      val var80: Int = Store.INSTANCE.getLiked().size();
      val var87: Int = Store.INSTANCE.getPlaylists().size();
      `it$ivx` = var63.getQueue();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 276129708, "CC(remember):Palette.kt#9igjgp");
      val `$i$f$Column`: Boolean = `$composer`.changed(state) or `$composer`.changed(var80) or `$composer`.changed(var87) or `$composer`.changed(`it$ivx`);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`$i$f$Column` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxx`;
      } else {
         val `$changed$iv$iv`: java.util.List = PaletteMath.INSTANCE
            .rank(PaletteDialog$lambda$1(var67), buildPaletteEntries(var62, var63, PaletteDialog$lambda$1(var67)));
         var `$i$f$Layout`: java.lang.Iterable = `$changed$iv$iv`;
         var `materialized$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if ((`$changed$iv$iv$iv` as PaletteEntry).getGroup() != PaletteGroup.SEARCH) {
               `materialized$iv$iv`.add(`$changed$iv$iv$iv`);
            }
         }

         var10000 = `materialized$iv$iv` as java.util.List;
         `$i$f$Layout` = `$changed$iv$iv`;
         `materialized$iv$iv` = new ArrayList();

         for (Object element$iv$ivx : $this$filter$iv) {
            if ((`element$iv$ivx` as PaletteEntry).getGroup() === PaletteGroup.SEARCH) {
               `materialized$iv$iv`.add(`element$iv$ivx`);
            }
         }

         val `$changed$iv`: Any = CollectionsKt.plus((java.util.Collection)var10000, `materialized$iv$iv` as java.util.List);
         `$composer`.updateRememberedValue(`$changed$iv`);
         var10000 = `$changed$iv`;
      }

      var `it$ivxxx`: Any = var10000 as java.util.List;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = `it$ivxxx`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 276141130, "CC(remember):Palette.kt#9igjgp");
      `it$ivxxx` = `$composer`.rememberedValue();
      var var169: Any;
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         var169 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>((MutableIntState)results, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$selected$delegate = `$selected$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     PaletteKt.access$PaletteDialog$lambda$5(this.$selected$delegate, 0);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$selected$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         var10000 = `it$ivxxx`;
         `$composer`.updateRememberedValue(var169);
         var169 = var169;
      } else {
         var169 = `it$ivxxx`;
      }

      state = var169 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, state, `$composer`, 0);
      state = LazyListStateKt.rememberLazyListState(0, 0, `$composer`, 0, 3);
      var10000 = PaletteDialog$lambda$4((MutableIntState)results);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 276143954, "CC(remember):Palette.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`it$ivxxx`) or `$composer`.changed(state);
      var `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var169 = `it$ivxxxx`;
      } else {
         var169 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>((java.util.List<PaletteEntry>)`it$ivxxx`, state, (MutableIntState)results, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$results = `$results`;
                  this.$state = `$state`;
                  this.$selected$delegate = `$selected$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        if (!this.$results.isEmpty()) {
                           val var10000: LazyListState = this.$state;
                           val var10001: Int = RangesKt.coerceAtLeast(PaletteKt.access$PaletteDialog$lambda$4(this.$selected$delegate) - 3, 0);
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
                  return (new <anonymous constructor>(this.$results, this.$state, this.$selected$delegate, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var169);
         var169 = var169;
      }

      `modifier$iv` = var169 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`modifier$iv`, `$composer`, 0);
      var10000 = PaddingKt.padding-3ABfNKs(
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)520)), Dp.constructor-impl((float)14)
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 276154679, "CC(remember):Palette.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(`it$ivxxx`) or (`$dirty` and 14) == 4;
      `it$ivxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var169 = `it$ivxxxx`;
      } else {
         var169 = new Function1<KeyEvent, java.lang.Boolean>((java.util.List<PaletteEntry>)`it$ivxxx`, (MutableIntState)results, dismiss) {
            {
               this.$results = `$results`;
               this.$selected$delegate = `$selected$delegate`;
               this.$dismiss = `$dismiss`;
            }

            public final java.lang.Boolean invoke_ZmokQxo/* $VF was: invoke-ZmokQxo*/(Object k) {
               if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(k), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                  return false;
               } else {
                  val var2: Long = KeyEvent_desktopKt.getKey-ZmokQxo(k);
                  val var10000: Boolean;
                  if (Key.equals-impl0(var2, Key.Companion.getDirectionDown-EK5gGoQ())) {
                     if (!this.$results.isEmpty()) {
                        PaletteKt.access$PaletteDialog$lambda$5(
                           this.$selected$delegate, (PaletteKt.access$PaletteDialog$lambda$4(this.$selected$delegate) + 1) % this.$results.size()
                        );
                     }

                     var10000 = true;
                  } else if (Key.equals-impl0(var2, Key.Companion.getDirectionUp-EK5gGoQ())) {
                     if (!this.$results.isEmpty()) {
                        PaletteKt.access$PaletteDialog$lambda$5(
                           this.$selected$delegate,
                           (PaletteKt.access$PaletteDialog$lambda$4(this.$selected$delegate) - 1 + this.$results.size()) % this.$results.size()
                        );
                     }

                     var10000 = true;
                  } else if (!Key.equals-impl0(var2, Key.Companion.getEnter-EK5gGoQ()) && !Key.equals-impl0(var2, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                     var10000 = false;
                  } else {
                     PaletteKt.access$PaletteDialog$runSelected(this.$results, this.$dismiss, this.$selected$delegate);
                     var10000 = true;
                  }

                  return var10000;
               }
            }
         };
         `$composer`.updateRememberedValue(var169);
         var169 = var169;
      }

      `modifier$iv` = var169 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = KeyInputModifierKt.onPreviewKeyEvent((Modifier)var10000, (Function1)`modifier$iv`);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var116: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val var119: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val var123: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val var125: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`modifier$iv`);
      val var127: Function0 = ComposeUiNode.Companion.getConstructor();
      val var130: Int = 6 or 896 and var119 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var127);
      } else {
         `$composer`.useNode();
      }

      val var134: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(var134, var116, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(var134, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      androidx.compose.runtime.Updater.set-impl(var134, var123, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(var134, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(var134, var125, ComposeUiNode.Companion.getSetModifier());
      val var136: Int = 14 and var130 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$PaletteDialog_u24lambda_u2410`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1676138895, "C221@10852L14,221@10832L156,222@10997L29:Palette.kt#31dvcs");
      var10000 = PaletteDialog$lambda$1(var67);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -500121422, "CC(remember):Palette.kt#9igjgp");
      val `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         var169 = PaletteKt::PaletteDialog$lambda$10$0$0;
         `$composer`.updateRememberedValue(var169);
         var169 = var169;
      } else {
         var169 = `it$ivxxxxx`;
      }

      val `$this$dp$iv`: Function1 = var169 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysField-yKJFJhA(
         (java.lang.String)var10000,
         `$this$dp$iv`,
         "Cari halaman, aksi, atau lagu",
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         SearchKt.getSearch(Rounded.INSTANCE),
         null,
         null,
         null,
         true,
         false,
         Dp.constructor-impl((float)48),
         `$composer`,
         100666800,
         6,
         736
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
      if (`it$ivxxx`.isEmpty()) {
         `$composer`.startReplaceGroup(1676326072);
         ComposerKt.sourceInformation(`$composer`, "224@11072L102");
         TextKt.Text-Nvy7gAk(
            "Tidak ada yang cocok.",
            PaddingKt.padding-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)),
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
            54,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1676496076);
         ComposerKt.sourceInformation(`$composer`, "226@11274L1292,226@11204L1362");
         var10000 = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)360), 1, null);
         var169 = state;
         var var10002: Any = null;
         var var178: Boolean = false;
         var var179: Any = null;
         var var10005: Any = null;
         var var10006: Any = null;
         var var10007: Boolean = false;
         var var10008: Any = null;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -500106640, "CC(remember):Palette.kt#9igjgp");
         val `invalid$ivxxx`: Boolean = `$composer`.changedInstance(`it$ivxxx`) or (`$dirty` and 14) == 4 or `$composer`.changed(skin);
         val `it$ivxxxxxx`: Any = `$composer`.rememberedValue();
         val var10009: Any;
         if (!`invalid$ivxxx` && `it$ivxxxxxx` != Composer.Companion.getEmpty()) {
            var10009 = `it$ivxxxxxx`;
         } else {
            val var58: Function1 = PaletteKt::PaletteDialog$lambda$10$1$0;
            var169 = state;
            var10002 = null;
            var178 = false;
            var179 = null;
            var10005 = null;
            var10006 = null;
            var10007 = false;
            var10008 = null;
            `$composer`.updateRememberedValue(var58);
            var10009 = var58;
         }

         val var139: Function1 = var10009 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         LazyDslKt.LazyColumn(
            (Modifier)var10000,
            (LazyListState)var169,
            (PaddingValues)var10002,
            var178,
            (Vertical)var179,
            (Horizontal)var10005,
            (FlingBehavior)var10006,
            var10007,
            (OverscrollEffect)var10008,
            var139,
            `$composer`,
            6,
            508
         );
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

   val var168: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var168 != null) {
      var168.updateScope(PaletteKt::PaletteDialog$lambda$11);
   }
}

internal fun uiTestPalette(check: (String, Boolean, String) -> Unit) {
   val ran: ObjectRef = new ObjectRef();
   ran.element = "";
   val entries: java.util.List = CollectionsKt.listOf(
      new PaletteEntry[]{
         uiTestPalette$e(ran, "Beranda", PaletteGroup.PAGE, "home"),
         uiTestPalette$e(ran, "Pustaka", PaletteGroup.PAGE, "library koleksi"),
         uiTestPalette$e$default(ran, "Pengaturan: Tampilan", PaletteGroup.PAGE, null, 8, null),
         uiTestPalette$e(ran, "Pengaturan", PaletteGroup.PAGE, "setelan"),
         uiTestPalette$e(ran, "Putar atau jeda", PaletteGroup.ACTION, "play pause"),
         uiTestPalette$e(ran, "Mode ambient", PaletteGroup.ACTION, "layar penuh"),
         uiTestPalette$e(ran, "Pelan Pelan", PaletteGroup.LIKED, "Lintang"),
         uiTestPalette$e(ran, "Lampu Kota", PaletteGroup.QUEUE, "Kelana"),
         uiTestPalette$e(ran, "Lampu Kota (live)", PaletteGroup.LIKED, "Kelana"),
         uiTestPalette$e$default(ran, "Cari \"x\" di YouTube Music", PaletteGroup.SEARCH, null, 8, null)
      }
   );
   var var15: java.lang.Iterable = PaletteMath.INSTANCE.rank("", entries);
   var var10000: Boolean;
   if (var15 is java.util.Collection && (var15 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val `$this$mapTo$iv$iv`: java.util.Iterator = var15.iterator();

      while (true) {
         if (!`$this$mapTo$iv$iv`.hasNext()) {
            var10000 = true;
            break;
         }

         val `$i$f$mapTo`: PaletteEntry = `$this$mapTo$iv$iv`.next() as PaletteEntry;
         if (`$i$f$mapTo`.getGroup() != PaletteGroup.PAGE && `$i$f$mapTo`.getGroup() != PaletteGroup.ACTION) {
            var10000 = false;
            break;
         }
      }
   }

   check.invoke("palette: an empty field shows only pages and actions", var10000 && PaletteMath.INSTANCE.rank("  ", entries).size() == 6, "");
   val var10002: PaletteEntry = CollectionsKt.firstOrNull(PaletteMath.INSTANCE.rank("pen", entries)) as PaletteEntry;
   check.invoke(
      "palette: a title that starts with the query comes first",
      (if (var10002 != null) var10002.getTitle() else null) == "Pengaturan",
      CollectionsKt.joinToString$default(PaletteMath.INSTANCE.rank("pen", entries), null, null, null, 0, null, PaletteKt::uiTestPalette$lambda$2, 31, null)
   );
   var15 = PaletteMath.INSTANCE.rank("pengaturan tam", entries);
   var var21: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10));

   for (Object item$iv$iv : var15) {
      var21.add((`item$iv$iv` as PaletteEntry).getTitle());
   }

   check.invoke(
      "palette: the longer phrase narrows (pengaturan tam -> Tampilan only)", var21 as java.util.List == CollectionsKt.listOf("Pengaturan: Tampilan"), ""
   );
   check.invoke(
      "palette: keywords find an entry (setelan, play, layar penuh)",
      (CollectionsKt.first(PaletteMath.INSTANCE.rank("setelan", entries)) as PaletteEntry).getTitle() == "Pengaturan"
         && (CollectionsKt.first(PaletteMath.INSTANCE.rank("play", entries)) as PaletteEntry).getTitle() == "Putar atau jeda"
         && (CollectionsKt.first(PaletteMath.INSTANCE.rank("layar", entries)) as PaletteEntry).getTitle() == "Mode ambient",
      ""
   );
   var15 = PaletteMath.INSTANCE.rank("kelana", entries);
   var21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10));

   for (Object item$iv$iv : var15) {
      var21.add((var27 as PaletteEntry).getTitle());
   }

   label53: {
      check.invoke(
         "palette: an artist finds the songs (kelana)",
         var21 as java.util.List == CollectionsKt.listOf(new java.lang.String[]{"Lampu Kota", "Lampu Kota (live)"}),
         CollectionsKt.joinToString$default(
            PaletteMath.INSTANCE.rank("kelana", entries), null, null, null, 0, null, PaletteKt::uiTestPalette$lambda$5, 31, null
         )
      );
      check.invoke(
         "palette: capitals and accents do not matter (PUSTAKA, pustákã)",
         (CollectionsKt.first(PaletteMath.INSTANCE.rank("PUSTAKA", entries)) as PaletteEntry).getTitle() == "Pustaka"
            && (CollectionsKt.first(PaletteMath.INSTANCE.rank("pustákã", entries)) as PaletteEntry).getTitle() == "Pustaka",
         ""
      );
      check.invoke("palette: no match gives an empty list", PaletteMath.INSTANCE.rank("zzzz", entries).isEmpty(), "");
      if ((CollectionsKt.first(PaletteMath.INSTANCE.rank("ambient", entries)) as PaletteEntry).getTitle() == "Mode ambient") {
         val var34: Int = PaletteMath.INSTANCE.score("bient", entries.get(5) as PaletteEntry);
         val var35: Int = var34;
         val var10003: Int = PaletteMath.INSTANCE.score("ambient", entries.get(5) as PaletteEntry);
         if (var35 < var10003) {
            var36 = true;
            break label53;
         }
      }

      var36 = false;
   }

   check.invoke("palette: a word start beats a match inside a word", var36, "");
   check.invoke(
      "palette: equal scores keep the group order (page before song)",
      (CollectionsKt.first(PaletteMath.INSTANCE.rank("lampu", entries)) as PaletteEntry).getGroup() === PaletteGroup.QUEUE,
      ""
   );
   (CollectionsKt.first(PaletteMath.INSTANCE.rank("beranda", entries)) as PaletteEntry).getRun().invoke();
   check.invoke("palette: Enter runs the chosen entry", ran.element == "Beranda", "");
}

fun `buildPaletteEntries$page`(entries: ArrayList<PaletteEntry>, `$nav`: Nav, title: java.lang.String, route: Route, keywords: java.lang.String): Boolean {
   return entries.add(new PaletteEntry(title, PaletteGroup.PAGE, keywords, null, PaletteKt::buildPaletteEntries$page$lambda$0, 8, null));
}

@JvmSynthetic
fun `buildPaletteEntries$page$default`(var0: ArrayList, var1: Nav, var2: java.lang.String, var3: Route, var4: java.lang.String, var5: Int, var6: Any): Boolean {
   if ((var5 and 16) != 0) {
      var4 = "";
   }

   return buildPaletteEntries$page(var0, var1, var2, var3, var4);
}

fun `buildPaletteEntries$action`(entries: ArrayList<PaletteEntry>, title: java.lang.String, keywords: java.lang.String, run: () -> Unit): Boolean {
   return entries.add(new PaletteEntry(title, PaletteGroup.ACTION, keywords, null, run, 8, null));
}

@JvmSynthetic
fun `buildPaletteEntries$action$default`(var0: ArrayList, var1: java.lang.String, var2: java.lang.String, var3: Function0, var4: Int, var5: Any): Boolean {
   if ((var4 and 4) != 0) {
      var2 = "";
   }

   return buildPaletteEntries$action(var0, var1, var2, var3);
}

fun `PaletteDialog$lambda$1`(`$query$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$query$delegate` as State).getValue() as java.lang.String;
}

fun `PaletteDialog$lambda$2`(`$query$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$query$delegate`.setValue(var1);
}

fun `PaletteDialog$lambda$4`(`$selected$delegate`: MutableIntState): Int {
   return (`$selected$delegate` as IntState).getIntValue();
}

fun `PaletteDialog$lambda$5`(`$selected$delegate`: MutableIntState, var1: Int) {
   `$selected$delegate`.setIntValue(var1);
}

fun `PaletteDialog$runSelected`(results: MutableList<PaletteEntry>, `$dismiss`: () -> Unit, `selected$delegate`: MutableIntState) {
   val var10000: PaletteEntry = CollectionsKt.getOrNull(results, PaletteDialog$lambda$4(`selected$delegate`)) as PaletteEntry;
   if (var10000 != null) {
      `$dismiss`.invoke();
      var10000.getRun().invoke();
   }
}

fun `uiTestPalette$e`(ran: ObjectRef<java.lang.String>, title: java.lang.String, group: PaletteGroup, keywords: java.lang.String): PaletteEntry {
   return new PaletteEntry(title, group, keywords, null, PaletteKt::uiTestPalette$e$lambda$0, 8, null);
}

@JvmSynthetic
fun `uiTestPalette$e$default`(var0: ObjectRef, var1: java.lang.String, var2: PaletteGroup, var3: java.lang.String, var4: Int, var5: Any): PaletteEntry {
   if ((var4 and 8) != 0) {
      var3 = "";
   }

   return uiTestPalette$e(var0, var1, var2, var3);
}

fun `buildPaletteEntries$lambda$1$0`(`$nav`: Nav, `$i`: Int): Unit {
   `$nav`.root(new Route.Settings(`$i`));
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$2`(`$player`: PlayerController): Unit {
   `$player`.toggle();
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$3`(`$player`: PlayerController): Unit {
   PlayerController.next$default(`$player`, false, 1, null);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$4`(`$player`: PlayerController): Unit {
   `$player`.previous();
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$5`(`$player`: PlayerController): Unit {
   `$player`.setShuffle(!`$player`.getShuffle());
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$6`(`$player`: PlayerController): Unit {
   AmbientMode.INSTANCE.toggle(`$player`.getCurrent() != null);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$7`(): Unit {
   Mini.INSTANCE.setActive(true);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$8`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$PaletteKt.INSTANCE.getLambda$-401644892$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$9`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$PaletteKt.INSTANCE.getLambda$-1354846525$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$10`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$PaletteKt.INSTANCE.getLambda$1986919138$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$11`(`$player`: PlayerController): Unit {
   val var10000: PosterEntry = PosterEntry.INSTANCE;
   val `$this$map$iv`: java.lang.Iterable = Store.INSTANCE.getLiked() as java.lang.Iterable;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

   for (Object item$iv$iv : $this$map$iv) {
      `destination$iv$iv`.add(StoreKt.toSong(`item$iv$iv` as SavedSong));
   }

   var10000.fromPalette(`destination$iv$iv` as MutableList<SongItem>, `$player`.getQueue());
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$12`(): Unit {
   Overlay.INSTANCE.showDialog(ComposableSingletons$PaletteKt.INSTANCE.getLambda$-390085521$AuralysDesktop_app());
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$13`(): Unit {
   Store.INSTANCE.setAppearance(Appearance.LIGHT);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$14`(): Unit {
   Store.INSTANCE.setAppearance(Appearance.DARK);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$15`(): Unit {
   Store.INSTANCE.setAppearance(Appearance.SYSTEM);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$16$0`(it: Settings): Settings {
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
      false,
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
      "OFF",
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
      -1,
      -2049,
      -1,
      1023,
      null
   );
}

fun `buildPaletteEntries$lambda$16`(): Unit {
   Store.INSTANCE.update(PaletteKt::buildPaletteEntries$lambda$16$0);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$17$0`(it: Settings): Settings {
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
      false,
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
      "SOFT",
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
      -1,
      -2049,
      -1,
      1023,
      null
   );
}

fun `buildPaletteEntries$lambda$17`(): Unit {
   Store.INSTANCE.update(PaletteKt::buildPaletteEntries$lambda$17$0);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$18$0`(it: Settings): Settings {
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
      false,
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
      "STRONG",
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
      -1,
      -2049,
      -1,
      1023,
      null
   );
}

fun `buildPaletteEntries$lambda$18`(): Unit {
   Store.INSTANCE.update(PaletteKt::buildPaletteEntries$lambda$18$0);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$19$0`(`$nav`: Nav, `$p`: UserPlaylist): Unit {
   `$nav`.root(new Route.Local(`$p`.getId()));
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$20$0`(`$player`: PlayerController, `$i`: Int): Unit {
   `$player`.jump(`$i`);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$22$0`(`$player`: PlayerController, `$liked`: java.util.List, `$i`: Int): Unit {
   `$player`.setShuffle(false);
   `$player`.play(`$liked`, `$i`);
   return Unit.INSTANCE;
}

fun `buildPaletteEntries$lambda$23`(`$nav`: Nav, `$query`: java.lang.String): Unit {
   val var10000: SearchModel = Palette.INSTANCE.getSearch();
   if (var10000 != null) {
      var10000.onQueryChange(StringsKt.trim(`$query`).toString());
      `$nav`.root(Route.Search.INSTANCE);
      var10000.run();
   } else {
      `$nav`.root(Route.Search.INSTANCE);
   }

   return Unit.INSTANCE;
}

fun `PaletteDialog$lambda$10$0$0`(`$query$delegate`: MutableState, it: java.lang.String): Unit {
   PaletteDialog$lambda$2(`$query$delegate`, it);
   return Unit.INSTANCE;
}

fun `PaletteDialog$lambda$10$1$0`(
   `$results`: java.util.List, `$dismiss`: Function0, `$skin`: Skin, `$selected$delegate`: MutableIntState, `$this$LazyColumn`: LazyListScope
): Unit {
   `$this$LazyColumn`.items(
      `$results`.size(),
      null,
      new PaletteKt$PaletteDialog$lambda$10$1$0$$inlined$itemsIndexed$default$2(`$results`),
      ComposableLambdaKt.composableLambdaInstance(
         2039820996,
         true,
         new PaletteKt$PaletteDialog$lambda$10$1$0$$inlined$itemsIndexed$default$3(`$results`, `$results`, `$dismiss`, `$skin`, `$selected$delegate`)
      ) as Function4
   );
   return Unit.INSTANCE;
}

fun `PaletteDialog$lambda$11`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PaletteDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `uiTestPalette$lambda$2`(it: PaletteEntry): java.lang.CharSequence {
   return it.getTitle();
}

fun `uiTestPalette$lambda$5`(it: PaletteEntry): java.lang.CharSequence {
   return it.getTitle();
}

fun `buildPaletteEntries$page$lambda$0`(`$nav`: Nav, `$route`: Route): Unit {
   `$nav`.root(`$route`);
   return Unit.INSTANCE;
}

fun `uiTestPalette$e$lambda$0`(`$ran`: ObjectRef, `$title`: java.lang.String): Unit {
   `$ran`.element = `$title`;
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$PaletteDialog$lambda$5`(`$selected$delegate`: MutableIntState, var1: Int) {
   PaletteDialog$lambda$5(`$selected$delegate`, var1);
}

@JvmSynthetic
fun `access$PaletteDialog$lambda$4`(`$selected$delegate`: MutableIntState): Int {
   return PaletteDialog$lambda$4(`$selected$delegate`);
}

@JvmSynthetic
fun `access$PaletteDialog$runSelected`(results: java.util.List, `$dismiss`: Function0, `selected$delegate`: MutableIntState) {
   PaletteDialog$runSelected(results, `$dismiss`, `selected$delegate`);
}
