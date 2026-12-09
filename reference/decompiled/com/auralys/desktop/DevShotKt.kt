package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.DensityKt
import com.auralys.desktop.island.IslandShotsKt
import com.auralys.desktop.poster.PosterShotSceneKt
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.YouTube.SearchFilter
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.pages.SearchResult
import java.awt.image.BufferedImage
import java.io.File
import java.time.LocalDate
import java.util.ArrayList
import java.util.Locale
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

internal fun devAppearance(name: String): Appearance {
   val var10000: java.lang.String = StringsKt.trim(name).toString().toLowerCase(Locale.ROOT);
   switch (var10000.hashCode()) {
      case -887328209:
         if (var10000.equals("system")) {
            return Appearance.SYSTEM;
         }
         break;
      case 3075958:
         if (var10000.equals("dark")) {
            return Appearance.DARK;
         }
         break;
      case 98436988:
         if (var10000.equals("glass")) {
            return Appearance.DARK;
         }
      default:
   }

   return Appearance.LIGHT;
}

public fun devShot(scene: String, out: String, skinName: String) {
   if (scene == "system-thumb") {
      ThumbGlyphs.INSTANCE.sheet(new File(out));
   } else if (StringsKt.startsWith$default(scene, "island-", false, 2, null)) {
      IslandShotsKt.islandShot(scene, out);
   } else {
      System.setProperty("auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-shot-${System.nanoTime()}").getPath());
      BuildersKt.runBlockingK$default(
         null,
         (
            new Function2<CoroutineScope, Continuation<?>, Object>(scene, out, skinName, null) {
               Object L$1;
               Object L$2;
               Object L$3;
               Object L$4;
               Object L$5;
               Object L$6;
               Object L$7;
               Object L$8;
               Object L$9;
               Object L$10;
               long J$0;
               long J$1;
               int I$0;
               int I$1;
               int I$2;
               int I$3;
               int I$4;
               int I$5;
               int I$6;
               boolean Z$0;
               int label;

               {
                  super(2, `$completionx`);
                  this.$scene = `$scene`;
                  this.$out = `$out`;
                  this.$skinName = `$skinName`;
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  var appearance: Appearance;
                  var player: PlayerController;
                  var png: ObjectRef;
                  label630: {
                     var `$this$runBlocking`: CoroutineScope;
                     var var30: Any;
                     var var33: Int;
                     var var37: Int;
                     var var40: CoroutineScope;
                     var var49: SearchModel;
                     var var53: Boolean;
                     var var60: Boolean;
                     var var65: ObjectRef;
                     var var72: ObjectRef;
                     var var80: ImageComposeScene;
                     var var106: java.util.List;
                     var var120: Long;
                     var var140: Boolean;
                     var var151: Int;
                     var var161: java.util.List;
                     label631: {
                        var t0: Long;
                        label616: {
                           label638: {
                              label633: {
                                 var var10000: Any;
                                 label634: {
                                    label575: {
                                       label635: {
                                          label636: {
                                             label577: {
                                                label578: {
                                                   var var28: ObjectRef;
                                                   label545: {
                                                      `$this$runBlocking` = this.L$0 as CoroutineScope;
                                                      var30 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                      switch (this.label) {
                                                         case 0:
                                                            ResultKt.throwOnFailure(`$result`);
                                                            if (this.$scene == "splash") {
                                                               var31 = new ImageComposeScene(
                                                                  620,
                                                                  560,
                                                                  DensityKt.Density$default(1.0F, 0.0F, 2, null),
                                                                  null,
                                                                  ComposableSingletons$DevShotKt.INSTANCE.getLambda$2115548413$AuralysDesktop_app(),
                                                                  8,
                                                                  null
                                                               );
                                                               t0 = System.nanoTime();
                                                               var38 = CollectionsKt.listOf(
                                                                  new java.lang.Long[]{Boxing.boxLong(1100L), Boxing.boxLong(2100L), Boxing.boxLong(3000L)}
                                                               );
                                                               var41 = 0;
                                                               break label616;
                                                            }

                                                            appearance = DevShotKt.devAppearance(this.$skinName);
                                                            val var34: java.lang.String = System.getenv("AURALYS_SHOT_SIZE");
                                                            var10000 = var34;
                                                            if (var34 == null) {
                                                               var10000 = if (this.$scene == "gallery") "1280x1480" else "1280x830";
                                                            }

                                                            val var36: java.lang.Iterable = StringsKt.split$default(
                                                               var10000 as java.lang.CharSequence, new java.lang.String[]{"x"}, false, 0, 6, null
                                                            );
                                                            val var44: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var36, 10));

                                                            for (Object item$iv$iv : $this$map$iv) {
                                                               var44.add(Boxing.boxInt(Integer.parseInt(var61 as java.lang.String)));
                                                            }

                                                            var33 = ((var44 as java.util.List).get(0) as java.lang.Number).intValue();
                                                            var37 = ((var44 as java.util.List).get(1) as java.lang.Number).intValue();
                                                            var40 = CoroutineScopeKt.CoroutineScope(
                                                               SupervisorKt.SupervisorJob$default(null, 1, null)
                                                                  .plus(Dispatchers.getDefault() as CoroutineContext)
                                                            );
                                                            Store.INSTANCE.update(<unrepresentable>::invokeSuspend$lambda$1);
                                                            if (DevUiKt.isUiScene(this.$scene)) {
                                                               DevUiKt.runUiScene(this.$scene, this.$out, var33, var37);
                                                               throw new KotlinNothingValueException();
                                                            }

                                                            if (this.$scene == "poster") {
                                                               PosterShotSceneKt.posterShotScene(this.$out, var33, var37, var40);
                                                               throw new KotlinNothingValueException();
                                                            }

                                                            if (this.$scene == "share") {
                                                               val `$this$map$ivx`: java.lang.Iterable = CollectionsKt.listOf(
                                                                  new Triple[]{
                                                                     new Triple("1", "Negoro Angin", "Denny Caknan"),
                                                                     new Triple("2", "Yellow", "Coldplay"),
                                                                     new Triple("3", "Favorite Girl", "Justin Bieber"),
                                                                     new Triple("4", "Gravity", "Coldplay")
                                                                  }
                                                               );
                                                               val `destination$iv$ivx`: java.util.Collection = new ArrayList(
                                                                  CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10)
                                                               );

                                                               for (Object item$iv$iv : $this$map$ivx) {
                                                                  val var149: java.lang.String = (var118 as Triple).component1() as java.lang.String;
                                                                  `destination$iv$ivx`.add(
                                                                     new SongItem(
                                                                        var149,
                                                                        (var118 as Triple).component2() as java.lang.String,
                                                                        CollectionsKt.listOf(
                                                                           new Artist((var118 as Triple).component3() as java.lang.String, "UC$var149")
                                                                        ),
                                                                        null,
                                                                        Boxing.boxInt(200),
                                                                        null,
                                                                        null,
                                                                        null,
                                                                        "",
                                                                        false,
                                                                        null,
                                                                        null,
                                                                        null,
                                                                        null,
                                                                        null,
                                                                        false,
                                                                        null,
                                                                        130792,
                                                                        null
                                                                     )
                                                                  );
                                                               }

                                                               val var52: java.util.List = `destination$iv$ivx` as java.util.List;
                                                               val var57: java.lang.Iterable = `destination$iv$ivx` as java.util.List;
                                                               var var67: Int = 0;

                                                               for (Object item$iv : $this$forEachIndexed$iv) {
                                                                  val var104: Int = var67++;
                                                                  if (var104 < 0) {
                                                                     CollectionsKt.throwIndexOverflow();
                                                                  }

                                                                  val var119: SongItem = var90 as SongItem;
                                                                  var140 = (boolean)(4 - var104);

                                                                  for (int var160 = 0; var160 < networked; var160++) {
                                                                     Store.INSTANCE.addEvent(var119, 120000L);
                                                                  }
                                                               }

                                                               val var58: Long = LocalDate.now().toEpochDay();
                                                               val var91: java.util.Iterator = ((new IntRange(1, 12)) as java.lang.Iterable).iterator();

                                                               while (var91.hasNext()) {
                                                                  Store.INSTANCE
                                                                     .getListeningDays()
                                                                     .add(Boxing.boxLong(var58 - (long)(var91 as IntIterator).nextInt()));
                                                               }

                                                               invokeSuspend$save(
                                                                  this.$out, RecapKt.renderRecap(Store.INSTANCE.stats(null, null, 25), "2026"), "recap"
                                                               );
                                                               invokeSuspend$save(
                                                                  this.$out,
                                                                  StreakKt.renderStreakPoster(Streaks.compute$default(Streaks.INSTANCE, 0L, 1, null)),
                                                                  "streak"
                                                               );
                                                               invokeSuspend$save(
                                                                  this.$out,
                                                                  ExtrasKt.renderSongCard(
                                                                     var52.get(0) as SongItem,
                                                                     CollectionsKt.listOf(
                                                                        new java.lang.String[]{
                                                                           "Lampu kota menyala pelan", "Kita berjalan tanpa arah", "Angin malam membawa cerita"
                                                                        }
                                                                     )
                                                                  ),
                                                                  "card"
                                                               );
                                                               System.out.println("saved share pictures next to ${this.$out}");
                                                               System.exit(0);
                                                               throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                                                            }

                                                            player = new PlayerController(var40);
                                                            player.changeVolume(0.0F);
                                                            var49 = new SearchModel(var40);
                                                            var53 = SetsKt.setOf(
                                                                  new java.lang.String[]{
                                                                     "shelves",
                                                                     "search",
                                                                     "queue",
                                                                     "now",
                                                                     "menu",
                                                                     "library",
                                                                     "liked",
                                                                     "history",
                                                                     "playlist",
                                                                     "stats",
                                                                     "recap",
                                                                     "home-events"
                                                                  }
                                                               )
                                                               .contains(this.$scene);
                                                            var60 = this.$scene == "lyrics"
                                                               || this.$scene == "mini"
                                                               || this.$scene == "queue"
                                                               || this.$scene == "now"
                                                               || this.$scene == "menu"
                                                               || this.$scene == "library"
                                                               || this.$scene == "stats"
                                                               || this.$scene == "recap";
                                                            var65 = new ObjectRef();
                                                            var65.element = CollectionsKt.emptyList();
                                                            if (!var53) {
                                                               break label578;
                                                            }

                                                            var10000 = Backend.INSTANCE;
                                                            val var10001: Continuation = this as Continuation;
                                                            this.L$0 = `$this$runBlocking`;
                                                            this.L$1 = appearance;
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                                                            this.L$3 = player;
                                                            this.L$4 = var49;
                                                            this.L$5 = var65;
                                                            this.I$0 = var33;
                                                            this.I$1 = var37;
                                                            this.Z$0 = var53;
                                                            this.I$2 = var60;
                                                            this.label = 2;
                                                            if (((Backend)var10000).await(var10001) === var30) {
                                                               return var30;
                                                            }
                                                            break;
                                                         case 1: {
                                                            val var43: Long = this.J$1;
                                                            var41 = this.I$0;
                                                            t0 = this.J$0;
                                                            val var54: Image = this.L$3 as Image;
                                                            var38 = this.L$2 as java.util.List;
                                                            var31 = this.L$1 as ImageComposeScene;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            break label616;
                                                         }
                                                         case 2:
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            break;
                                                         case 3:
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var28 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            var10000 = (`$result` as Result).unbox-impl();
                                                            break label545;
                                                         case 4:
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            break label577;
                                                         case 5:
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            var10000 = (`$result` as Result).unbox-impl();
                                                            break label636;
                                                         case 6:
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            break label575;
                                                         case 7:
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            var10000 = (`$result` as Result).unbox-impl();
                                                            break label634;
                                                         case 8: {
                                                            val t0x: Long = this.J$1;
                                                            val var170: Int = this.I$6;
                                                            var162 = this.I$5;
                                                            var151 = this.I$4;
                                                            var140 = (boolean)this.I$3;
                                                            var120 = this.J$0;
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            val image: Image = this.L$10 as Image;
                                                            var106 = this.L$9 as java.util.List;
                                                            png = this.L$8 as ObjectRef;
                                                            var80 = this.L$7 as ImageComposeScene;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            var162++;
                                                            break label638;
                                                         }
                                                         case 9:
                                                            var151 = this.I$4;
                                                            var140 = (boolean)this.I$3;
                                                            var120 = this.J$0;
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var161 = this.L$10 as java.util.List;
                                                            var106 = this.L$9 as java.util.List;
                                                            png = this.L$8 as ObjectRef;
                                                            var80 = this.L$7 as ImageComposeScene;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            break label631;
                                                         case 10:
                                                            var151 = this.I$4;
                                                            var140 = (boolean)this.I$3;
                                                            var120 = this.J$0;
                                                            var60 = (boolean)this.I$2;
                                                            var53 = this.Z$0;
                                                            var37 = this.I$1;
                                                            var33 = this.I$0;
                                                            var161 = this.L$10 as java.util.List;
                                                            var106 = this.L$9 as java.util.List;
                                                            png = this.L$8 as ObjectRef;
                                                            var80 = this.L$7 as ImageComposeScene;
                                                            var72 = this.L$6 as ObjectRef;
                                                            var65 = this.L$5 as ObjectRef;
                                                            var49 = this.L$4 as SearchModel;
                                                            player = this.L$3 as PlayerController;
                                                            var40 = this.L$2 as CoroutineScope;
                                                            appearance = this.L$1 as Appearance;
                                                            ResultKt.throwOnFailure(`$result`);
                                                            val n: Data = Image.encodeToData$default(
                                                               var80.render(System.nanoTime() - var120), EncodedImageFormat.PNG, 0, 0, 6, null
                                                            );
                                                            png.element = if (n != null) n.getBytes() else null;
                                                            break label630;
                                                         default:
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                      }

                                                      var28 = var65;
                                                      var10000 = YouTube.INSTANCE;
                                                      val var10002: java.lang.String = SearchFilter.Companion.getFILTER_SONG-QembvnQ();
                                                      val var10004: Continuation = this as Continuation;
                                                      this.L$0 = `$this$runBlocking`;
                                                      this.L$1 = appearance;
                                                      this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                                                      this.L$3 = player;
                                                      this.L$4 = var49;
                                                      this.L$5 = var65;
                                                      this.L$6 = var65;
                                                      this.I$0 = var33;
                                                      this.I$1 = var37;
                                                      this.Z$0 = var53;
                                                      this.I$2 = var60;
                                                      this.label = 3;
                                                      var10000 = YouTube.search-MVsJJCw$default(
                                                         (YouTube)var10000, "coldplay yellow", var10002, false, var10004, 4, null
                                                      );
                                                      if (var10000 === var30) {
                                                         return var30;
                                                      }
                                                   }

                                                   val var74: SearchResult = (if (Result.isFailure-impl(var10000)) null else var10000) as SearchResult;
                                                   val var75: java.util.List = if (var74 != null) var74.getItems() else null;
                                                   var var216: java.util.List = var75;
                                                   if (var75 == null) {
                                                      var216 = CollectionsKt.emptyList();
                                                   }

                                                   val var76: java.lang.Iterable = var216;
                                                   val var107: java.util.Collection = new ArrayList();

                                                   for (Object element$iv$iv : var76) {
                                                      if (var141 is SongItem) {
                                                         var107.add(var141);
                                                      }
                                                   }

                                                   var28.element = var107 as java.util.List;
                                                }

                                                var var217: Route;
                                                label502: {
                                                   var72 = new ObjectRef();
                                                   val var82: java.lang.String = this.$scene;
                                                   switch (this.$scene.hashCode()) {
                                                      case -1309148525:
                                                         if (var82.equals("explore")) {
                                                            var217 = Route.Explore.INSTANCE;
                                                            break label502;
                                                         }
                                                         break;
                                                      case -906336856:
                                                         if (var82.equals("search")) {
                                                            var217 = Route.Search.INSTANCE;
                                                            break label502;
                                                         }
                                                         break;
                                                      case -887328209:
                                                         if (var82.equals("system")) {
                                                            var217 = new Route.Settings(7);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 92611469:
                                                         if (var82.equals("about")) {
                                                            var217 = new Route.Settings(8);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 102974381:
                                                         if (var82.equals("liked")) {
                                                            var217 = Route.Liked.INSTANCE;
                                                            break label502;
                                                         }
                                                         break;
                                                      case 108388543:
                                                         if (var82.equals("recap")) {
                                                            var217 = Route.Recap.INSTANCE;
                                                            break label502;
                                                         }
                                                         break;
                                                      case 109627663:
                                                         if (var82.equals("sound")) {
                                                            var217 = new Route.Settings(1);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 109757599:
                                                         if (var82.equals("stats")) {
                                                            var217 = Route.Stats.INSTANCE;
                                                            break label502;
                                                         }
                                                         break;
                                                      case 166208699:
                                                         if (var82.equals("library")) {
                                                            var217 = new Route.Library(0, 1, null);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 926934164:
                                                         if (var82.equals("history")) {
                                                            var217 = Route.History.INSTANCE;
                                                            break label502;
                                                         }
                                                         break;
                                                      case 1307396173:
                                                         if (var82.equals("settings-lirik")) {
                                                            var217 = new Route.Settings(2);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 1434631203:
                                                         if (var82.equals("settings")) {
                                                            var217 = new Route.Settings(0, 1, null);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 1782051262:
                                                         if (var82.equals("settings-privasi")) {
                                                            var217 = new Route.Settings(5);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 1797737215:
                                                         if (var82.equals("settings-island")) {
                                                            var217 = new Route.Settings(9);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 1851379005:
                                                         if (var82.equals("settings-konten")) {
                                                            var217 = new Route.Settings(3);
                                                            break label502;
                                                         }
                                                         break;
                                                      case 2074837328:
                                                         if (var82.equals("settings-simpan")) {
                                                            var217 = new Route.Settings(4);
                                                            break label502;
                                                         }
                                                      default:
                                                   }

                                                   var217 = Route.Home.INSTANCE;
                                                }

                                                var72.element = var217;
                                                if (!(this.$scene == "album")) {
                                                   break label635;
                                                }

                                                var10000 = Backend.INSTANCE;
                                                val var218: Continuation = this as Continuation;
                                                this.L$0 = `$this$runBlocking`;
                                                this.L$1 = appearance;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                                                this.L$3 = player;
                                                this.L$4 = var49;
                                                this.L$5 = var65;
                                                this.L$6 = var72;
                                                this.I$0 = var33;
                                                this.I$1 = var37;
                                                this.Z$0 = var53;
                                                this.I$2 = var60;
                                                this.label = 4;
                                                if (((Backend)var10000).await(var218) === var30) {
                                                   return var30;
                                                }
                                             }

                                             var10000 = YouTube.INSTANCE;
                                             val var226: java.lang.String = SearchFilter.Companion.getFILTER_ALBUM-QembvnQ();
                                             val var228: Continuation = this as Continuation;
                                             this.L$0 = `$this$runBlocking`;
                                             this.L$1 = appearance;
                                             this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                                             this.L$3 = player;
                                             this.L$4 = var49;
                                             this.L$5 = var65;
                                             this.L$6 = var72;
                                             this.I$0 = var33;
                                             this.I$1 = var37;
                                             this.Z$0 = var53;
                                             this.I$2 = var60;
                                             this.label = 5;
                                             var10000 = YouTube.search-MVsJJCw$default((YouTube)var10000, "coldplay parachutes", var226, false, var228, 4, null);
                                             if (var10000 === var30) {
                                                return var30;
                                             }
                                          }

                                          val var92: SearchResult = (if (Result.isFailure-impl(var10000)) null else var10000) as SearchResult;
                                          val var93: java.util.List = if (var92 != null) var92.getItems() else null;
                                          var10000 = var93;
                                          if (var93 == null) {
                                             var10000 = CollectionsKt.emptyList();
                                          }

                                          val var94: java.lang.Iterable = var10000 as java.lang.Iterable;
                                          val var132: java.util.Collection = new ArrayList();

                                          for (Object element$iv$ivx : var94) {
                                             if (`element$iv$ivx` is AlbumItem) {
                                                var132.add(`element$iv$ivx`);
                                             }
                                          }

                                          val var83: AlbumItem = CollectionsKt.firstOrNull(var132 as java.util.List) as AlbumItem;
                                          if (var83 != null) {
                                             var72.element = new Route.Album(var83.getBrowseId());
                                          }
                                       }

                                       if (!(this.$scene == "artist")) {
                                          break label633;
                                       }

                                       var10000 = Backend.INSTANCE;
                                       val var219: Continuation = this as Continuation;
                                       this.L$0 = `$this$runBlocking`;
                                       this.L$1 = appearance;
                                       this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                                       this.L$3 = player;
                                       this.L$4 = var49;
                                       this.L$5 = var65;
                                       this.L$6 = var72;
                                       this.I$0 = var33;
                                       this.I$1 = var37;
                                       this.Z$0 = var53;
                                       this.I$2 = var60;
                                       this.label = 6;
                                       if (((Backend)var10000).await(var219) === var30) {
                                          return var30;
                                       }
                                    }

                                    var10000 = YouTube.INSTANCE;
                                    val var227: java.lang.String = SearchFilter.Companion.getFILTER_ARTIST-QembvnQ();
                                    val var229: Continuation = this as Continuation;
                                    this.L$0 = `$this$runBlocking`;
                                    this.L$1 = appearance;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                                    this.L$3 = player;
                                    this.L$4 = var49;
                                    this.L$5 = var65;
                                    this.L$6 = var72;
                                    this.I$0 = var33;
                                    this.I$1 = var37;
                                    this.Z$0 = var53;
                                    this.I$2 = var60;
                                    this.label = 7;
                                    var10000 = YouTube.search-MVsJJCw$default((YouTube)var10000, "coldplay", var227, false, var229, 4, null);
                                    if (var10000 === var30) {
                                       return var30;
                                    }
                                 }

                                 val var95: SearchResult = (if (Result.isFailure-impl(var10000)) null else var10000) as SearchResult;
                                 val var96: java.util.List = if (var95 != null) var95.getItems() else null;
                                 var10000 = var96;
                                 if (var96 == null) {
                                    var10000 = CollectionsKt.emptyList();
                                 }

                                 val var97: java.lang.Iterable = var10000 as java.lang.Iterable;
                                 val var133: java.util.Collection = new ArrayList();

                                 for (Object element$iv$ivxx : var97) {
                                    if (`element$iv$ivxx` is ArtistItem) {
                                       var133.add(`element$iv$ivxx`);
                                    }
                                 }

                                 val var84: ArtistItem = CollectionsKt.firstOrNull(var133 as java.util.List) as ArtistItem;
                                 if (var84 != null) {
                                    var72.element = new Route.Artist(var84.getId());
                                 }
                              }

                              if (this.$scene == "search") {
                                 var49.setQuery("coldplay");
                                 BuildersKt.launch$default(
                                    `$this$runBlocking`,
                                    Dispatchers.getDefault() as CoroutineContext,
                                    null,
                                    (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var49, null) {
                                       int label;

                                       {
                                          super(2, `$completionx`);
                                          this.$searchModel = `$searchModel`;
                                       }

                                       public final Object invokeSuspend(Object $result) {
                                          IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure(`$result`);
                                                this.$searchModel.run();
                                                return Unit.INSTANCE;
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }

                                       public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                          return (new <anonymous constructor>(this.$searchModel, `$completion`)) as Continuation<Unit>;
                                       }

                                       public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                          return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                       }
                                    }) as Function2,
                                    2,
                                    null
                                 );
                              }

                              if (this.$scene == "library"
                                 || this.$scene == "liked"
                                 || this.$scene == "history"
                                 || this.$scene == "playlist"
                                 || this.$scene == "stats"
                                 || this.$scene == "recap"
                                 || this.$scene == "home-events") {
                                 for (Object element$iv : var85) {
                                    Store.INSTANCE.toggleLike(var122 as SongItem);
                                 }

                                 val var86: UserPlaylist = Store.INSTANCE
                                    .createPlaylist("Santai sore", CollectionsKt.getOrNull(var65.element as java.util.List, 1) as SongItem);

                                 for (Object element$iv : var99) {
                                    Store.INSTANCE.addToPlaylist(var86.getId(), var135 as SongItem);
                                 }

                                 Store.INSTANCE.createPlaylist("Belajar", CollectionsKt.getOrNull(var65.element as java.util.List, 2) as SongItem);
                                 val var100: java.lang.Iterable = CollectionsKt.take(var65.element as java.lang.Iterable, 6);
                                 var var124: Int = 0;

                                 for (Object item$iv : $this$forEachIndexed$iv) {
                                    var151 = var124++;
                                    if (var151 < 0) {
                                       CollectionsKt.throwIndexOverflow();
                                    }

                                    val var166: SongItem = var146 as SongItem;
                                    val var184: Int = var151 + 1;

                                    for (int w = 0; w < var184; w++) {
                                       Store.INSTANCE.addEvent(var166, 90000L + (long)(w * 20000));
                                    }
                                 }

                                 if (this.$scene == "playlist") {
                                    var72.element = new Route.Local(var86.getId());
                                 }
                              }

                              if (this.$scene == "home" || this.$scene == "home-events" || this.$scene == "stats" || this.$scene == "recap") {
                                 val var87: Long = LocalDate.now().toEpochDay();
                                 val var125: java.lang.String = System.getenv("AURALYS_SHOT_DAYS");
                                 var var209: java.lang.String = var125;
                                 if (var125 == null) {
                                    var209 = "12";
                                 }

                                 val var115: Int = Integer.parseInt(var209);
                                 val var127: Int = if (System.getenv("AURALYS_SHOT_GAP") == "1") 1 else 0;
                                 val var156: java.util.Iterator = ((new IntRange(1, var115)) as java.lang.Iterable).iterator();

                                 while (var156.hasNext()) {
                                    Store.INSTANCE.getListeningDays().add(Boxing.boxLong(var87 - (long)(var156 as IntIterator).nextInt() - (long)var127));
                                 }
                              }

                              if (this.$scene == "queue" || this.$scene == "now" || this.$scene == "menu") {
                                 BuildersKt.launch$default(
                                    `$this$runBlocking`,
                                    Dispatchers.getDefault() as CoroutineContext,
                                    null,
                                    (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(player, var65, null) {
                                       int label;

                                       {
                                          super(2, `$completionx`);
                                          this.$player = `$player`;
                                          this.$songs = `$songs`;
                                       }

                                       public final Object invokeSuspend(Object $result) {
                                          IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure(`$result`);
                                                PlayerController.play$default(this.$player, this.$songs.element as java.util.List, 0, 2, null);
                                                return Unit.INSTANCE;
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }

                                       public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                          return (new <anonymous constructor>(this.$player, this.$songs, `$completion`)) as Continuation<Unit>;
                                       }

                                       public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                          return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                       }
                                    }) as Function2,
                                    2,
                                    null
                                 );
                              }

                              if (this.$scene == "mini") {
                                 Mini.INSTANCE.setActive(true);
                              }

                              if (this.$scene == "lyrics" || this.$scene == "mini") {
                                 val var116: java.lang.Iterable = CollectionsKt.listOf(
                                    new java.lang.String[]{
                                       "Lampu kota menyala pelan",
                                       "Kita berjalan tanpa arah",
                                       "",
                                       "Angin malam membawa cerita",
                                       "Tentang hari yang hampir selesai",
                                       "Dan lagu ini tetap berputar",
                                       "Di kepala sampai pagi",
                                       "",
                                       "Pelan pelan semua terasa ringan"
                                    }
                                 );
                                 val var148: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var116, 10));
                                 var var168: Int = 0;

                                 for (Object item$iv$iv : $this$mapIndexed$iv) {
                                    val var185: Int = var168++;
                                    if (var185 < 0) {
                                       CollectionsKt.throwIndexOverflow();
                                    }

                                    var148.add(new LyricLine(4000L + (long)var185 * 4200L, var181 as java.lang.String, 0L, 4, null));
                                 }

                                 player.debugShow(
                                    new SongItem(
                                       "demo",
                                       "Lagu Contoh",
                                       CollectionsKt.listOf(new Artist("Auralys", null)),
                                       null,
                                       Boxing.boxInt(60),
                                       null,
                                       null,
                                       null,
                                       "",
                                       false,
                                       null,
                                       null,
                                       null,
                                       null,
                                       null,
                                       false,
                                       null,
                                       130792,
                                       null
                                    ),
                                    new LyricsState.Synced(var148 as java.util.List, null, 2, null),
                                    18500L,
                                    60000L
                                 );
                              }

                              var80 = new ImageComposeScene(
                                 var33,
                                 var37,
                                 DensityKt.Density$default(1.0F, 0.0F, 2, null),
                                 null,
                                 ComposableLambdaKt.composableLambdaInstance(-951895314, true, <unrepresentable>::invokeSuspend$lambda$10) as Function2,
                                 8,
                                 null
                              );
                              if (StringsKt.startsWith$default(this.$scene, "d-", false, 2, null)) {
                                 BuildersKt.launch$default(
                                    `$this$runBlocking`,
                                    Dispatchers.getDefault() as CoroutineContext,
                                    null,
                                    (
                                       new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$scene, null) {
                                          int label;

                                          {
                                             super(2, `$completionx`);
                                             this.$scene = `$scene`;
                                          }

                                          public final Object invokeSuspend(Object $result) {
                                             val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             switch (this.label) {
                                                case 0:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   val var10001: Continuation = this as Continuation;
                                                   this.label = 1;
                                                   if (DelayKt.delay(1500L, var10001) === var2) {
                                                      return var2;
                                                   }
                                                   break;
                                                case 1:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   break;
                                                default:
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }

                                             Overlay.INSTANCE
                                                .showDialog(
                                                   ComposableLambdaKt.composableLambdaInstance(2022512445, true, <unrepresentable>::invokeSuspend$lambda$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
                                                );
                                             return Unit.INSTANCE;
                                          }

                                          public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                             return (new <anonymous constructor>(this.$scene, `$completion`)) as Continuation<Unit>;
                                          }

                                          public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                             return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                          }

                                          @Composable
                                          @ComposableTarget(
                                             applier = "androidx.compose.ui.UiComposable"
                                          )
                                          @FunctionKeyMeta(
                                             key = 2022512445,
                                             startOffset = 10884,
                                             endOffset = 11484
                                          )
                                          private static final Unit invokeSuspend$lambda$0(
                                             java.lang.String $scene, Function0 dismiss, Composer $composer, int $changed
                                          ) {
                                             ComposerKt.sourceInformation(`$composer`, "CN(dismiss):DevShot.kt#31dvcs");
                                             var `$dirty`: Int = `$changed`;
                                             if ((`$changed` and 6) == 0) {
                                                `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
                                             }

                                             if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                   ComposerKt.traceEventStart(
                                                      2022512445,
                                                      `$dirty`,
                                                      -1,
                                                      "com.auralys.desktop.devShot.<anonymous>.<anonymous>.<anonymous> (DevShot.kt:180)"
                                                   );
                                                }

                                                label61: {
                                                   switch ($scene.hashCode()) {
                                                      case -1714461394:
                                                         if (`$scene`.equals("d-import")) {
                                                            `$composer`.startReplaceGroup(-1985713799);
                                                            ComposerKt.sourceInformation(`$composer`, "186@11247L28");
                                                            ExtrasKt.SpotifyImportDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case -1587256636:
                                                         if (`$scene`.equals("d-shortcuts")) {
                                                            `$composer`.startReplaceGroup(-1985709643);
                                                            ComposerKt.sourceInformation(`$composer`, "188@11377L24");
                                                            ExtrasKt.ShortcutsDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case -1328040037:
                                                         if (`$scene`.equals("d-licenses")) {
                                                            `$composer`.startReplaceGroup(-1985717644);
                                                            ComposerKt.sourceInformation(`$composer`, "184@11127L23");
                                                            AboutKt.LicensesDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case -46110674:
                                                         if (`$scene`.equals("d-sleep")) {
                                                            `$composer`.startReplaceGroup(-1985719471);
                                                            ComposerKt.sourceInformation(`$composer`, "183@11070L20");
                                                            PlayerDialogsKt.SleepDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case -46005658:
                                                         if (`$scene`.equals("d-sound")) {
                                                            `$composer`.startReplaceGroup(-1985722959);
                                                            ComposerKt.sourceInformation(`$composer`, "181@10961L20");
                                                            PlayerDialogsKt.SoundDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case 3025589:
                                                         if (`$scene`.equals("d-eq")) {
                                                            `$composer`.startReplaceGroup(-1985721323);
                                                            ComposerKt.sourceInformation(`$composer`, "182@11012L24");
                                                            PlayerDialogsKt.EqualizerDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case 93801655:
                                                         if (`$scene`.equals("d-new")) {
                                                            `$composer`.startReplaceGroup(-1985711875);
                                                            ComposerKt.sourceInformation(`$composer`, "187@11307L32");
                                                            ComponentsKt.NewPlaylistDialog(null, dismiss, `$composer`, 6 or 112 and `$dirty` shl 3);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                         break;
                                                      case 1895589739:
                                                         if (`$scene`.equals("d-changelog")) {
                                                            `$composer`.startReplaceGroup(-1985715691);
                                                            ComposerKt.sourceInformation(`$composer`, "185@11188L24");
                                                            AboutKt.ChangelogDialog(dismiss, `$composer`, 14 and `$dirty`);
                                                            `$composer`.endReplaceGroup();
                                                            break label61;
                                                         }
                                                      default:
                                                   }

                                                   `$composer`.startReplaceGroup(-1985707949);
                                                   ComposerKt.sourceInformation(`$composer`, "189@11430L22");
                                                   AboutKt.SupportDialog(dismiss, `$composer`, 14 and `$dirty`);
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
                                       }
                                    ) as Function2,
                                    2,
                                    null
                                 );
                              }

                              if (this.$scene == "menu") {
                                 BuildersKt.launch$default(
                                    `$this$runBlocking`,
                                    Dispatchers.getDefault() as CoroutineContext,
                                    null,
                                    (
                                       new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var65, player, null) {
                                          int label;

                                          {
                                             super(2, `$completionx`);
                                             this.$songs = `$songs`;
                                             this.$player = `$player`;
                                          }

                                          public final Object invokeSuspend(Object $result) {
                                             val var16: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             switch (this.label) {
                                                case 0:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   val var10001: Continuation = this as Continuation;
                                                   this.label = 1;
                                                   if (DelayKt.delay(9000L, var10001) === var16) {
                                                      return var16;
                                                   }
                                                   break;
                                                case 1:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   break;
                                                default:
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }

                                             val var10000: SongItem = CollectionsKt.firstOrNull(this.$songs.element as java.util.List) as SongItem;
                                             if (var10000 != null) {
                                                val var3: PlayerController = this.$player;
                                                Overlay.INSTANCE
                                                   .showMenu-9KIMszo(
                                                      Offset.constructor-impl(
                                                         (long)java.lang.Float.floatToRawIntBits(620.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                                                            200.0F
                                                         ) and 4294967295L
                                                      ),
                                                      ComponentsKt.songMenu$default(var10000, var3, new Nav(Route.Home.INSTANCE, var3), null, 8, null),
                                                      var10000.getTitle()
                                                   );
                                             }

                                             return Unit.INSTANCE;
                                          }

                                          public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                             return (new <anonymous constructor>(this.$songs, this.$player, `$completion`)) as Continuation<Unit>;
                                          }

                                          public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                             return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                          }
                                       }
                                    ) as Function2,
                                    2,
                                    null
                                 );
                              }

                              png = new ObjectRef();
                              var106 = new ArrayList();
                              var120 = System.nanoTime();
                              var151 = if (this.$scene == "gallery")
                                 6
                                 else
                                 (
                                    if (var60 != 0)
                                       18
                                       else
                                       (
                                          if ((
                                                   var140 = var53
                                                      || SetsKt.setOf(new java.lang.String[]{"home", "explore", "album", "artist"}).contains(this.$scene)
                                                )
                                                != 0)
                                             16
                                             else
                                             8
                                       )
                                 );
                              var162 = 0;
                           }

                           while (var162 < frames) {
                              val t0x: Long = System.nanoTime();
                              val var188: Image = var80.render(System.nanoTime() - var120);
                              if (var162 == var151 - 1) {
                                 val var190: Data = Image.encodeToData$default(var188, EncodedImageFormat.PNG, 0, 0, 6, null);
                                 png.element = if (var190 != null) var190.getBytes() else null;
                              }

                              var106.add(Boxing.boxLong((System.nanoTime() - t0x) / (long)1000000));
                              System.out.println("frame $var162 took ${(System.nanoTime() - t0x) / (long)1000000} ms");
                              val var211: Long = if (var60 != 0) 1300L else 1000L;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                              this.L$1 = appearance;
                              this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                              this.L$3 = player;
                              this.L$4 = SpillingKt.nullOutSpilledVariable(var49);
                              this.L$5 = SpillingKt.nullOutSpilledVariable(var65);
                              this.L$6 = SpillingKt.nullOutSpilledVariable(var72);
                              this.L$7 = var80;
                              this.L$8 = png;
                              this.L$9 = var106;
                              this.L$10 = SpillingKt.nullOutSpilledVariable(var188);
                              this.I$0 = var33;
                              this.I$1 = var37;
                              this.Z$0 = var53;
                              this.I$2 = var60;
                              this.J$0 = var120;
                              this.I$3 = var140;
                              this.I$4 = var151;
                              this.I$5 = var162;
                              this.I$6 = var162;
                              this.J$1 = t0x;
                              this.label = 8;
                              if (DelayKt.delay(var211, this) === var30) {
                                 return var30;
                              }

                              var162++;
                           }

                           var161 = CollectionsKt.sorted(CollectionsKt.takeLast(var106, 6));
                           System.out
                              .println(
                                 "render cost (CPU raster, last 6 frames): median ${var161.get(var161.size() / 2)} ms, level ${Store.INSTANCE
                                    .getSettings()
                                    .getPerf()}"
                              );
                           if (var60 == 0) {
                              break label630;
                           }

                           val var221: Continuation = this as Continuation;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                           this.L$1 = appearance;
                           this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                           this.L$3 = player;
                           this.L$4 = SpillingKt.nullOutSpilledVariable(var49);
                           this.L$5 = SpillingKt.nullOutSpilledVariable(var65);
                           this.L$6 = SpillingKt.nullOutSpilledVariable(var72);
                           this.L$7 = var80;
                           this.L$8 = png;
                           this.L$9 = SpillingKt.nullOutSpilledVariable(var106);
                           this.L$10 = SpillingKt.nullOutSpilledVariable(var161);
                           this.I$0 = var33;
                           this.I$1 = var37;
                           this.Z$0 = var53;
                           this.I$2 = var60;
                           this.J$0 = var120;
                           this.I$3 = var140;
                           this.I$4 = var151;
                           this.label = 9;
                           if (DelayKt.delay(14000L, var221) === var30) {
                              return var30;
                           }
                           break label631;
                        }

                        while (next < marks.size()) {
                           val var46: Long = (System.nanoTime() - t0) / 1000000;
                           val imagex: Image = var31.render(System.nanoTime() - t0);
                           if (var46 >= (var38.get(var41) as java.lang.Number).longValue()) {
                              val var215: File = new File(StringsKt.replace$default(this.$out, ".png", "-${var41 + 1}.png", false, 4, null));
                              val var224: Data = Image.encodeToData$default(imagex, EncodedImageFormat.PNG, 0, 0, 6, null);
                              FilesKt.writeBytes(var215, var224.getBytes());
                              var41++;
                           }

                           val var225: Continuation = this as Continuation;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                           this.L$1 = var31;
                           this.L$2 = var38;
                           this.L$3 = SpillingKt.nullOutSpilledVariable(imagex);
                           this.J$0 = t0;
                           this.I$0 = var41;
                           this.J$1 = var46;
                           this.label = 1;
                           if (DelayKt.delay(60L, var225) === var30) {
                              return var30;
                           }
                        }

                        System.out.println("saved splash stills");
                        System.exit(0);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                     }

                     var80.render(System.nanoTime() - var120);
                     val var222: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                     this.L$1 = appearance;
                     this.L$2 = SpillingKt.nullOutSpilledVariable(var40);
                     this.L$3 = player;
                     this.L$4 = SpillingKt.nullOutSpilledVariable(var49);
                     this.L$5 = SpillingKt.nullOutSpilledVariable(var65);
                     this.L$6 = SpillingKt.nullOutSpilledVariable(var72);
                     this.L$7 = var80;
                     this.L$8 = png;
                     this.L$9 = SpillingKt.nullOutSpilledVariable(var106);
                     this.L$10 = SpillingKt.nullOutSpilledVariable(var161);
                     this.I$0 = var33;
                     this.I$1 = var37;
                     this.Z$0 = var53;
                     this.I$2 = var60;
                     this.J$0 = var120;
                     this.I$3 = var140;
                     this.I$4 = var151;
                     this.label = 10;
                     if (DelayKt.delay(2500L, var222) === var30) {
                        return var30;
                     }

                     val var173: Data = Image.encodeToData$default(var80.render(System.nanoTime() - var120), EncodedImageFormat.PNG, 0, 0, 6, null);
                     png.element = if (var173 != null) var173.getBytes() else null;
                  }

                  val var212: File = new File(this.$out);
                  val var174: ByteArray = png.element as ByteArray;
                  if (png.element as ByteArray == null) {
                     throw new IllegalStateException("no image".toString());
                  } else {
                     FilesKt.writeBytes(var212, var174);
                     Engine.INSTANCE.stop();
                     System.out
                        .println(
                           "saved ${this.$out} (appearance ${appearance.name()}, engine=${Engine.INSTANCE.getMode()} position ${player.getPositionMs()} ms, playing=${player.getPlaying()}, error=${player.getError()})"
                        );
                     System.exit(0);
                     throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(this.$scene, this.$out, this.$skinName, `$completion`);
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<?> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               private static final boolean invokeSuspend$save(java.lang.String $out, BufferedImage image, java.lang.String suffix) {
                  return ImageIO.write(image, "png", new File(StringsKt.replace$default(`$out`, ".png", "-$suffix.png", false, 4, null)));
               }

               private static final Settings invokeSuspend$lambda$1(Appearance $appearance, Settings it) {
                  val var2: java.lang.String = `$appearance`.name();
                  val var3x: java.lang.String = Appearances.INSTANCE
                     .legacySkin(`$appearance` === Appearance.DARK || `$appearance` === Appearance.SYSTEM && SystemTheme.INSTANCE.getDark());
                  var var10000: java.lang.String = System.getenv("AURALYS_SHOT_PERF");
                  if (var10000 == null) {
                     var10000 = "0";
                  }

                  return Settings.copy$default(
                     it,
                     var3x,
                     var2,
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
                     Integer.parseInt(var10000),
                     true,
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
                     -1610612744,
                     -1,
                     -1,
                     1023,
                     null
                  );
               }

               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               @FunctionKeyMeta(
                  key = -951895314,
                  startOffset = 10228,
                  endOffset = 10635
               )
               private static final Unit invokeSuspend$lambda$10(
                  java.lang.String $scene,
                  PlayerController $player,
                  ObjectRef $songs,
                  ObjectRef $route,
                  SearchModel $searchModel,
                  Composer $composer,
                  int $changed
               ) {
                  ComposerKt.sourceInformation(`$composer`, "C:DevShot.kt#31dvcs");
                  if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-951895314, `$changed`, -1, "com.auralys.desktop.devShot.<anonymous>.<anonymous> (DevShot.kt:168)");
                     }

                     if (`$scene` == "gallery") {
                        `$composer`.startReplaceGroup(1755799578);
                        ComposerKt.sourceInformation(`$composer`, "169@10292L18");
                        DevGalleryKt.DevGallery(`$player`, `$composer`, PlayerController.$stable);
                        `$composer`.endReplaceGroup();
                     } else if (`$scene` == "shelves") {
                        `$composer`.startReplaceGroup(1755887215);
                        ComposerKt.sourceInformation(`$composer`, "171@10380L29");
                        DevShelvesTestKt.ShelvesGallery(`$player`, `$songs`.element as MutableList<SongItem>, `$composer`, PlayerController.$stable);
                        `$composer`.endReplaceGroup();
                     } else {
                        `$composer`.startReplaceGroup(1755965304);
                        ComposerKt.sourceInformation(`$composer`, "173@10455L148");
                        AppKt.App(
                           `$player`,
                           NoWindowHost.INSTANCE,
                           `$route`.element as Route,
                           `$scene` == "queue",
                           `$scene` == "now" || `$scene` == "lyrics",
                           `$searchModel`,
                           `$composer`,
                           48 or PlayerController.$stable or SearchModel.$stable shl 15,
                           0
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
            }
         ) as Function2,
         1,
         null
      );
   }
}
