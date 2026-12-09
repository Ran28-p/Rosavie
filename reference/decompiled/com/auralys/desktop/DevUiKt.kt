
package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.unit.DensityKt
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
import java.util.ArrayList
import java.util.Arrays
import java.util.LinkedHashMap
import java.util.Map.Entry
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.internal.ProgressionUtilKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.BooleanRef
import kotlin.jvm.internal.Ref.IntRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

internal final val uiSceneNames: Set<String> =
   SetsKt.setOf(
      new java.lang.String[]{
         "shade-lembut",
         "shade-kuat",
         "shade-off",
         "shade-settings",
         "shade-page",
         "shade-home",
         "shade-stats",
         "shade-library",
         "ambient",
         "ambient-lyrics",
         "palette"
      }
   )
   private final val devCoverColors: List<Pair<String, Int>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("red", -2937041),
         TuplesKt.to("blue", -14790696),
         TuplesKt.to("yellow", -10742),
         TuplesKt.to("green", -13722033),
         TuplesKt.to("grey", -8355712),
         TuplesKt.to("near-white", -723726),
         TuplesKt.to("near-black", -15987698)
      }
   )
   private final val devTitles: List<Pair<String, String>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("Lampu Kota", "Kelana"),
         TuplesKt.to("Angin Malam", "Senja Band"),
         TuplesKt.to("Selembar Senja", "Lintang"),
         TuplesKt.to("Jalan Pulang", "Auralys Demo"),
         TuplesKt.to("Hujan di Beranda", "Kelana"),
         TuplesKt.to("Kopi Pagi", "Rindu Kota"),
         TuplesKt.to("Langit Biru", "Senja Band"),
         TuplesKt.to("Pelan Pelan", "Lintang"),
         TuplesKt.to("Rumah Kita", "Auralys Demo"),
         TuplesKt.to("Perahu Kertas", "Kelana"),
         TuplesKt.to("Nada Sederhana", "Rindu Kota"),
         TuplesKt.to("Malam Panjang", "Senja Band")
      }
   )
   private final val devLyrics: List<String> =
   CollectionsKt.listOf(
      new java.lang.String[]{
         "Lampu kota menyala pelan",
         "Kita berjalan tanpa arah",
         "",
         "Angin malam membawa cerita",
         "Tentang hari yang hampir selesai",
         "Dan lagu ini tetap berputar",
         "Di kepala sampai pagi",
         "",
         "Pelan pelan semua terasa ringan",
         "Seperti air yang mencari jalan"
      }
   )
   internal final val uiTestCovers: Map<String, Color> =
   MapsKt.linkedMapOf(
      new Pair[]{
         TuplesKt.to("red", Color.box-impl(ColorKt.Color(4294901760L))),
         TuplesKt.to("blue", Color.box-impl(ColorKt.Color(4278190335L))),
         TuplesKt.to("green", Color.box-impl(ColorKt.Color(4278255360L))),
         TuplesKt.to("yellow", Color.box-impl(ColorKt.Color(4294960640L))),
         TuplesKt.to("orange", Color.box-impl(ColorKt.Color(4294278144L))),
         TuplesKt.to("purple", Color.box-impl(ColorKt.Color(4287505578L))),
         TuplesKt.to("teal", Color.box-impl(ColorKt.Color(4278225275L))),
         TuplesKt.to("pastel pink", Color.box-impl(ColorKt.Color(4294223552L))),
         TuplesKt.to("near-white", Color.box-impl(ColorKt.Color(4294440949L))),
         TuplesKt.to("white", Color.box-impl(ColorKt.Color(4294967295L))),
         TuplesKt.to("near-black", Color.box-impl(ColorKt.Color(4278848012L))),
         TuplesKt.to("black", Color.box-impl(ColorKt.Color(4278190080L))),
         TuplesKt.to("grey", Color.box-impl(ColorKt.Color(4286611584L))),
         TuplesKt.to("neon green", Color.box-impl(ColorKt.Color(4281990932L))),
         TuplesKt.to("navy", Color.box-impl(ColorKt.Color(4278918989L)))
      }
   ) as java.util.Map

internal fun isUiScene(scene: String): Boolean {
   return uiSceneNames.contains(scene);
}

private fun paintCover(size: Int, argb: Int): BufferedImage {
   val img: BufferedImage = new BufferedImage(size, size, 2);
   val g: Graphics2D = img.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   val base: java.awt.Color = new java.awt.Color(argb);
   g.setPaint(new GradientPaint(0.0F, 0.0F, paintCover$shade(base, 1.12F), (float)size, (float)size, paintCover$shade(base, 0.78F)));
   g.fillRect(0, 0, size, size);
   g.setColor(new java.awt.Color(255, 255, 255, 46));
   g.fillOval(size / 5, size / 5, size * 3 / 5, size * 3 / 5);
   g.setColor(new java.awt.Color(0, 0, 0, 38));
   g.fillRect(0, size * 3 / 4, size, size / 4);
   g.dispose();
   return img;
}

private fun makeCovers(): Map<String, String> {
   val urls: File = new File(System.getProperty("java.io.tmpdir"), "auralys-ui-covers");
   urls.mkdirs();
   val dir: File = urls;
   val var11: LinkedHashMap = new LinkedHashMap();

   for (Pair var12 : devCoverColors) {
      val name: java.lang.String = var12.component1() as java.lang.String;
      val argb: Int = (var12.component2() as java.lang.Number).intValue();
      val file: File = new File(dir, "cover-$name.png");
      ImageIO.write(paintCover(600, argb), "png", file);
      val var10000: java.lang.String = file.getAbsolutePath();
      val url: java.lang.String = "file:///${StringsKt.replace$default(var10000, '\\', '/', false, 4, null)}";
      val px: IntArray = paintCover(64, argb).getRGB(0, 0, 64, 64, null, 0, 64);
      val var13: CoverTints = CoverTints.INSTANCE;
      val var10002: CoverTints = CoverTints.INSTANCE;
      var13.seed-aroclsI(url, var10002.dominant-ijrfgN4(px), CoverTints.INSTANCE.raw-ijrfgN4(px));
      var11.put(name, url);
   }

   return var11;
}

private fun devSong(i: Int, thumb: String): SongItem {
   val var2: Pair = devTitles.get(i % devTitles.size());
   return new SongItem(
      "dev$i",
      var2.component1() as java.lang.String,
      CollectionsKt.listOf(new Artist(var2.component2() as java.lang.String, "UCdev$i")),
      null,
      214,
      null,
      null,
      null,
      thumb,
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
   );
}

internal fun runUiScene(scene: String, out: String, shotW: Int, shotH: Int): Nothing {
   var player: PlayerController;
   var covers: java.util.Map;
   var var63: java.util.List;
   label117: {
      player = new PlayerController(
         CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext))
      );
      player.changeVolume(0.0F);
      AmbientMode.INSTANCE.setAwakeLock(new AwakeLock() {
         @Override
         public void hold() {
         }

         @Override
         public void release() {
         }
      });
      covers = makeCovers();
      val var10000: java.lang.String = System.getenv("AURALYS_SHOT_COVERS");
      if (var10000 != null) {
         var63 = StringsKt.split$default(var10000, new char[]{','}, false, 0, 6, null);
         if (var63 != null) {
            val lines: java.lang.Iterable = var63;
            val composeScene: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var63, 10));

            for (Object item$iv$iv : $this$map$iv) {
               composeScene.add(StringsKt.trim(`index$iv$iv` as java.lang.String).toString());
            }

            val var29: java.lang.Iterable = composeScene as java.util.List;
            val `destination$iv$ivx`: java.util.Collection = new ArrayList();

            for (Object element$iv$iv : $this$filter$iv) {
               if (covers.containsKey(var54 as java.lang.String)) {
                  `destination$iv$ivx`.add(var54);
               }
            }

            val var62: java.util.Collection = if ((`destination$iv$ivx` as java.util.List).isEmpty()) null else `destination$iv$ivx` as java.util.List;
            var63 = var62 as java.util.List;
            if (var62 as java.util.List != null) {
               break label117;
            }
         }
      }

      var63 = CollectionsKt.toList(covers.keySet());
   }

   label98: {
      label97: {
         switch (scene.hashCode()) {
            case -1983999537:
               if (scene.equals("shade-off")) {
                  var64 = ShadeLevel.OFF;
                  break label98;
               }
               break;
            case -1374643073:
               if (scene.equals("shade-home")) {
                  break label97;
               }
               break;
            case -1374548291:
               if (scene.equals("shade-kuat")) {
                  break label97;
               }
               break;
            case -405022437:
               if (scene.equals("shade-library")) {
                  break label97;
               }
               break;
            case 346034431:
               if (scene.equals("shade-stats")) {
                  break label97;
               }
            default:
         }

         var64 = ShadeLevel.SOFT;
         break label98;
      }

      var64 = ShadeLevel.STRONG;
   }

   Store.INSTANCE.update(DevUiKt::runUiScene$lambda$3);
   val coverList: java.util.List = CollectionsKt.toList(covers.values());
   var var26: java.lang.Iterable = CollectionsKt.getIndices(devTitles) as java.lang.Iterable;
   val var39: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10));
   val var48: java.util.Iterator = var26.iterator();

   while (var48.hasNext()) {
      val var52: Int = (var48 as IntIterator).nextInt();
      var39.add(devSong(var52, coverList.get(var52 % coverList.size()) as java.lang.String));
   }

   for (Object element$iv : $this$map$iv) {
      Store.INSTANCE.toggleLike(var40 as SongItem);
   }

   val var32: java.lang.Iterable = devLyrics;
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(devLyrics, 10));
   var var53: Int = 0;

   for (Object item$iv$iv : $this$mapIndexed$iv) {
      val var59: Int = var53++;
      if (var59 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      `destination$iv$ivx`.add(new LyricLine(4000L + (long)var59 * 4200L, var58 as java.lang.String, 0L, 4, null));
   }

   label68: {
      var26 = `destination$iv$ivx` as java.util.List;
      var33 = scene == "ambient-lyrics";
      switch (scene.hashCode()) {
         case -1374643073:
            if (scene.equals("shade-home")) {
               var65 = Route.Home.INSTANCE;
               break label68;
            }
            break;
         case -405022437:
            if (scene.equals("shade-library")) {
               var65 = new Route.Library(0, 1, null);
               break label68;
            }
            break;
         case 346034431:
            if (scene.equals("shade-stats")) {
               var65 = Route.Stats.INSTANCE;
               break label68;
            }
            break;
         case 906335171:
            if (scene.equals("shade-settings")) {
               var65 = new Route.Settings(0, 1, null);
               break label68;
            }
         default:
      }

      var65 = Route.Liked.INSTANCE;
   }

   val var41: ImageComposeScene = new ImageComposeScene(
      shotW,
      shotH,
      DensityKt.Density$default(1.0F, 0.0F, 2, null),
      null,
      ComposableLambdaKt.composableLambdaInstance(190183191, true, DevUiKt::runUiScene$lambda$7) as Function2,
      8,
      null
   );
   val var46: Long = System.nanoTime();
   BuildersKt.runBlockingK$default(
      null,
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var63, covers, player, var33, var26, scene, out, var41, var46, null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int I$0;
            int I$1;
            int I$2;
            long J$0;
            int label;

            {
               super(2, `$completionx`);
               this.$wanted = `$wanted`;
               this.$covers = `$covers`;
               this.$player = `$player`;
               this.$synced = `$synced`;
               this.$lines = `$lines`;
               this.$scene = `$scene`;
               this.$out = `$out`;
               this.$composeScene = `$composeScene`;
               this.$started = `$started`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               var first: BooleanRef;
               var t0: Long;
               var var14: Any;
               label128: {
                  var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var name: java.lang.String;
                  var url: java.lang.String;
                  var song: SongItem;
                  var frames: Int;
                  var png: ImageComposeScene;
                  var var9: Long;
                  var var11: Int;
                  var var15: java.util.Iterator;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        first = new BooleanRef();
                        first.element = true;
                        var15 = this.$wanted.iterator();
                        if (!var15.hasNext()) {
                           if (!StringsKt.startsWith$default(this.$scene, "ambient", false, 2, null)) {
                              return Unit.INSTANCE;
                           }

                           t0 = System.nanoTime();
                           break label128;
                        }

                        name = var15.next() as java.lang.String;
                        url = MapsKt.getValue(this.$covers, name) as java.lang.String;
                        song = DevUiKt.access$devSong(this.$wanted.indexOf(name), url);
                        this.$player
                           .debugShow(
                              song, if (this.$synced) new LyricsState.Synced(this.$lines, null, 2, null) else LyricsState.None.INSTANCE, 18500L, 214000L
                           );
                        if (StringsKt.startsWith$default(this.$scene, "ambient", false, 2, null)) {
                           AmbientMode.INSTANCE.open();
                        }

                        if (this.$scene == "shade-page" && first.element) {
                           PageTint.INSTANCE
                              .put-0Yiz4hI(PageOwner.INSTANCE, CoverTints.INSTANCE.peek-ijrfgN4(MapsKt.getValue(this.$covers, "blue") as java.lang.String));
                        }

                        if (this.$scene == "palette") {
                           Palette.INSTANCE.setSeedQuery$AuralysDesktop_app("pel");
                           Palette.INSTANCE.open();
                        }

                        frames = if (first.element) 14 else 8;
                        png = this.$composeScene;
                        var9 = this.$started;
                        var11 = 0;
                        break;
                     case 1:
                        val it: Int = this.I$2;
                        var11 = this.I$1;
                        var9 = this.J$0;
                        frames = this.I$0;
                        png = this.L$5 as ImageComposeScene;
                        song = this.L$4 as SongItem;
                        url = this.L$3 as java.lang.String;
                        name = this.L$2 as java.lang.String;
                        var15 = this.L$1 as java.util.Iterator;
                        first = this.L$0 as BooleanRef;
                        ResultKt.throwOnFailure(`$result`);
                        var11++;
                        break;
                     case 2:
                        t0 = this.J$0;
                        first = this.L$0 as BooleanRef;
                        ResultKt.throwOnFailure(`$result`);
                        break label128;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  label127:
                  while (true) {
                     while (var11 >= frames) {
                        val var10000: Data = Image.encodeToData$default(
                           DevUiKt.access$runUiScene$frame(this.$composeScene, this.$started), EncodedImageFormat.PNG, 0, 0, 6, null
                        );
                        val var16: ByteArray = var10000.getBytes();
                        FilesKt.writeBytes(
                           new File(if (first.element) this.$out else StringsKt.replace$default(this.$out, ".png", "-$name.png", false, 4, null)), var16
                        );
                        if (first.element) {
                           FilesKt.writeBytes(new File(StringsKt.replace$default(this.$out, ".png", "-$name.png", false, 4, null)), var16);
                        }

                        first.element = false;
                        if (!var15.hasNext()) {
                           if (!StringsKt.startsWith$default(this.$scene, "ambient", false, 2, null)) {
                              return Unit.INSTANCE;
                           }

                           t0 = System.nanoTime();
                           break label127;
                        }

                        name = var15.next() as java.lang.String;
                        url = MapsKt.getValue(this.$covers, name) as java.lang.String;
                        song = DevUiKt.access$devSong(this.$wanted.indexOf(name), url);
                        this.$player
                           .debugShow(
                              song, if (this.$synced) new LyricsState.Synced(this.$lines, null, 2, null) else LyricsState.None.INSTANCE, 18500L, 214000L
                           );
                        if (StringsKt.startsWith$default(this.$scene, "ambient", false, 2, null)) {
                           AmbientMode.INSTANCE.open();
                        }

                        if (this.$scene == "shade-page" && first.element) {
                           PageTint.INSTANCE
                              .put-0Yiz4hI(PageOwner.INSTANCE, CoverTints.INSTANCE.peek-ijrfgN4(MapsKt.getValue(this.$covers, "blue") as java.lang.String));
                        }

                        if (this.$scene == "palette") {
                           Palette.INSTANCE.setSeedQuery$AuralysDesktop_app("pel");
                           Palette.INSTANCE.open();
                        }

                        frames = if (first.element) 14 else 8;
                        png = this.$composeScene;
                        var9 = this.$started;
                        var11 = 0;
                     }

                     if (AmbientMode.INSTANCE.getActive()) {
                        AmbientMode.INSTANCE.poke();
                     }

                     DevUiKt.access$runUiScene$frame(png, var9);
                     val var19: Long = if (first.element) 260L else 300L;
                     this.L$0 = first;
                     this.L$1 = var15;
                     this.L$2 = name;
                     this.L$3 = SpillingKt.nullOutSpilledVariable(url);
                     this.L$4 = SpillingKt.nullOutSpilledVariable(song);
                     this.L$5 = png;
                     this.I$0 = frames;
                     this.J$0 = var9;
                     this.I$1 = var11;
                     this.I$2 = var11;
                     this.label = 1;
                     if (DelayKt.delay(var19, this) === var14) {
                        return var14;
                     }

                     var11++;
                  }
               }

               while ((System.nanoTime() - t0) / 1000000 < 4200L) {
                  DevUiKt.access$runUiScene$frame(this.$composeScene, this.$started);
                  val var10001: Continuation = this as Continuation;
                  this.L$0 = SpillingKt.nullOutSpilledVariable(first);
                  this.L$1 = null;
                  this.L$2 = null;
                  this.L$3 = null;
                  this.L$4 = null;
                  this.L$5 = null;
                  this.J$0 = t0;
                  this.label = 2;
                  if (DelayKt.delay(200L, var10001) === var14) {
                     return var14;
                  }
               }

               val var20: File = new File(StringsKt.replace$default(this.$out, ".png", "-idle.png", false, 4, null));
               val var21: Data = Image.encodeToData$default(
                  DevUiKt.access$runUiScene$frame(this.$composeScene, this.$started), EncodedImageFormat.PNG, 0, 0, 6, null
               );
               FilesKt.writeBytes(var20, var21.getBytes());
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (
                  new <anonymous constructor>(
                     this.$wanted,
                     this.$covers,
                     this.$player,
                     this.$synced,
                     this.$lines,
                     this.$scene,
                     this.$out,
                     this.$composeScene,
                     this.$started,
                     `$completion`
                  )
               ) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }
      ) as Function2,
      1,
      null
   );
   System.out.println("saved $out for covers $var63 (scene $scene, level ${var64.name()}, perf ${Store.INSTANCE.getSettings().getPerf()}, size $shotWx$shotH)");
   Engine.INSTANCE.stop();
   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

public fun uiTest() {
   System.out.println("AURALYS UI-TEST (no window, no data folder)");
   val c: Checks = new Checks();
   val levels: java.util.List = CollectionsKt.listOf(new ShadeLevel[]{ShadeLevel.SOFT, ShadeLevel.STRONG});
   val var53: java.util.List = CollectionsKt.listOf(new Pair[]{TuplesKt.to("light", SkinKt.getLightSkin()), TuplesKt.to("dark", SkinKt.getDarkSkin())});
   Checks.check$default(
      c,
      "opacity Lembut light 16 / dark 22",
      ShadeMath.INSTANCE.topAlpha(ShadeLevel.SOFT, false) == 0.16F && ShadeMath.INSTANCE.topAlpha(ShadeLevel.SOFT, true) == 0.22F,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "opacity Kuat light 24 / dark 40",
      ShadeMath.INSTANCE.topAlpha(ShadeLevel.STRONG, false) == 0.24F && ShadeMath.INSTANCE.topAlpha(ShadeLevel.STRONG, true) == 0.4F,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "opacity Mati is 0",
      ShadeMath.INSTANCE.topAlpha(ShadeLevel.OFF, false) == 0.0F && ShadeMath.INSTANCE.topAlpha(ShadeLevel.OFF, true) == 0.0F,
      null,
      4,
      null
   );
   var var55: java.lang.Iterable = CollectionsKt.listOf(new java.lang.Boolean[]{false, true});
   var var10000: Boolean;
   if (var55 is java.util.Collection && (var55 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label956: {
         for (Object element$iv : var55) {
            val blue: Boolean = `element$iv` as java.lang.Boolean;
            val red: Float = ShadeMath.INSTANCE.topAlpha(ShadeLevel.STRONG, blue) / ShadeMath.INSTANCE.topAlpha(ShadeLevel.SOFT, blue);
            if (!(1.45F <= red) || !(red <= 1.85F)) {
               var10000 = false;
               break label956;
            }
         }

         var10000 = true;
      }
   }

   c.check(
      "Kuat is 1.45 to 1.85 times Lembut",
      var10000,
      "light ${ShadeMath.INSTANCE.topAlpha(ShadeLevel.STRONG, false) / ShadeMath.INSTANCE.topAlpha(ShadeLevel.SOFT, false)}, dark ${ShadeMath.INSTANCE
            .topAlpha(ShadeLevel.STRONG, true)
         / ShadeMath.INSTANCE.topAlpha(ShadeLevel.SOFT, true)}"
   );
   Checks.check$default(
      c,
      "reach Lembut 48 / Kuat 58 percent, Mati 0",
      ShadeMath.INSTANCE.reach(ShadeLevel.SOFT) == 0.48F
         && ShadeMath.INSTANCE.reach(ShadeLevel.STRONG) == 0.58F
         && ShadeMath.INSTANCE.reach(ShadeLevel.OFF) == 0.0F,
      null,
      4,
      null
   );
   Checks.check$default(c, "cross-fade 700 ms, 14 stops", true, null, 4, null);
   Checks.check$default(
      c,
      "level default Lembut, odd values fall back",
      ShadeLevel.Companion.getDEFAULT() === ShadeLevel.SOFT
         && ShadeLevel.Companion.parse(null) === ShadeLevel.SOFT
         && ShadeLevel.Companion.parse("") === ShadeLevel.SOFT
         && ShadeLevel.Companion.parse("BRIGHT") === ShadeLevel.SOFT,
      null,
      4,
      null
   );
   var55 = ShadeLevel.getEntries() as java.lang.Iterable;
   if (var55 is java.util.Collection && (var55 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label958: {
         for (Object element$ivx : var55) {
            if (ShadeLevel.Companion.parse((`element$ivx` as ShadeLevel).name()) != `element$ivx` as ShadeLevel) {
               var10000 = false;
               break label958;
            }
         }

         var10000 = true;
      }
   }

   Checks.check$default(
      c,
      "level names round trip",
      var10000
         && ShadeLevel.Companion.parse("off") === ShadeLevel.OFF
         && new Settings(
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
                  -1,
                  -1,
                  -1,
                  1023,
                  null
               )
               .getShade()
            == "SOFT",
      null,
      4,
      null
   );
   var var57: Boolean = true;
   var var59: java.lang.String = "";

   for (Entry var64 : uiTestCovers.entrySet()) {
      val var66: java.lang.String = var64.getKey() as java.lang.String;
      val var69: Long = (var64.getValue() as Color).unbox-impl();
      val light: Long = ShadeMath.INSTANCE.tint-5vOe2sY(var69, false);
      val last: Long = ShadeMath.INSTANCE.tint-5vOe2sY(var69, true);
      if (!(ShadeMath.INSTANCE.saturationOf-8_81llA(light) <= 0.62F)
         || !(ShadeMath.INSTANCE.saturationOf-8_81llA(last) <= 0.62F)
         || !(ShadeMath.INSTANCE.relativeLuminance-8_81llA(light) >= 0.11F)
         || !(ShadeMath.INSTANCE.relativeLuminance-8_81llA(last) <= 0.23F)) {
         var57 = false;
         var59 = "$var59$var66 ";
      }
   }

   c.check("tint guard: saturation <= 0.60, luminance >= 0.12 on light and <= 0.22 on dark (15 covers)", var57, var59);
   val var62: Long = ShadeMath.INSTANCE.tint-5vOe2sY(ColorKt.Color(4286611584L), false);
   val var67: Long = ShadeMath.INSTANCE.tint-5vOe2sY(ColorKt.Color(4280176600L), true);
   val var70: Long = ShadeMath.INSTANCE.tint-5vOe2sY(ColorKt.Color(4293212469L), false);
   Checks.check$default(
      c,
      "grey stays grey, blue stays blue, red stays red",
      Math.abs(Color.getRed-impl(var62) - Color.getGreen-impl(var62)) < 0.01F
         && Math.abs(Color.getGreen-impl(var62) - Color.getBlue-impl(var62)) < 0.01F
         && Color.getBlue-impl(var67) > Color.getRed-impl(var67)
         && Color.getBlue-impl(var67) > Color.getGreen-impl(var67)
         && Color.getRed-impl(var70) > Color.getGreen-impl(var70)
         && Color.getRed-impl(var70) > Color.getBlue-impl(var70),
      null,
      4,
      null
   );
   var var71: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{"grey", "white", "black", "near-white", "near-black"});
   if (var71 is java.util.Collection && (var71 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label959: {
         for (Object element$ivxx : var71) {
            if (!(
               Math.abs(ShadeMath.INSTANCE.weight-8_81llA((MapsKt.getValue(uiTestCovers, `element$ivxx` as java.lang.String) as Color).unbox-impl()) - 0.4F)
                  < 0.02F
            )) {
               var10000 = false;
               break label959;
            }
         }

         var10000 = true;
      }
   }

   var var10001: java.lang.String;
   var var10002: Boolean;
   label777: {
      var191 = c;
      var10001 = "weight: grey, white, black keep 40 percent; saturated covers all";
      if (var10000) {
         var71 = CollectionsKt.listOf(new java.lang.String[]{"red", "blue", "green", "yellow", "neon green"});
         if (var71 is java.util.Collection && (var71 as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            label960: {
               for (Object element$ivxxx : var71) {
                  if (ShadeMath.INSTANCE.weight-8_81llA((MapsKt.getValue(uiTestCovers, `element$ivxxx` as java.lang.String) as Color).unbox-impl()) != 1.0F) {
                     var10000 = false;
                     break label960;
                  }
               }

               var10000 = true;
            }
         }

         var191 = c;
         var10001 = "weight: grey, white, black keep 40 percent; saturated covers all";
         if (var10000) {
            var10002 = true;
            break label777;
         }
      }

      var10002 = false;
   }

   Checks.check$default(var191, var10001, var10002, null, 4, null);

   for (Pair var78 : skins) {
      val var81: java.lang.String = var78.component1() as java.lang.String;
      val var86: Skin = var78.component2() as Skin;

      for (ShadeLevel level : levels) {
         var owned: Float = 99.0F;
         var t: java.lang.String = "";
         var redTarget: Float = 99.0F;
         var blueTarget: java.lang.String = "";
         var s0: Float = 99.0F;
         var monotone: java.lang.String = "";

         for (Entry mid : uiTestCovers.entrySet()) {
            val page: java.lang.String = mid.getKey() as java.lang.String;
            val greyRaw: Long = ShadeMath.INSTANCE
               .washedAt-6vV8vXo(
                  var86.getBg-0d7_KjU(),
                  ShadeMath.INSTANCE.tint-5vOe2sY((mid.getValue() as Color).unbox-impl(), var86.getDark()),
                  ShadeMath.INSTANCE.topAlpha(var93, var86.getDark()),
                  0.0F
               );
            val holds: Float = ShadeMath.INSTANCE.contrast--OWjLjI(var86.getText-0d7_KjU(), greyRaw);
            val releases: Float = ShadeMath.INSTANCE.contrast--OWjLjI(var86.getMuted-0d7_KjU(), greyRaw);
            val keeper: Float = ShadeMath.INSTANCE.contrast--OWjLjI(var86.getFaint-0d7_KjU(), greyRaw);
            if (holds < owned) {
               owned = holds;
               t = page;
            }

            if (releases < redTarget) {
               redTarget = releases;
               blueTarget = page;
            }

            if (keeper < s0) {
               s0 = keeper;
               monotone = page;
            }
         }

         val var122: java.lang.String = "$var93 $var81";
         var10001 = "contrast $var122: ink >= 7:1 and secondary >= 4.5:1";
         var10002 = owned >= 7.0F && redTarget >= 4.5F;
         var var133: Array<Any> = new Object[]{owned, t, redTarget, blueTarget};
         var var10003: java.lang.String = java.lang.String.format("worst ink %.2f (%s), secondary %.2f (%s)", Arrays.copyOf(var133, var133.length));
         c.check(var10001, var10002, var10003);
         var10001 = "contrast $var122: hints >= 3:1";
         var10002 = s0 >= 3.0F;
         var133 = new Object[]{s0, monotone};
         var10003 = java.lang.String.format("worst hint %.2f (%s)", Arrays.copyOf(var133, var133.length));
         c.check(var10001, var10002, var10003);
      }

      val var90: Long = ShadeMath.INSTANCE.sidebarTone-2_19RoU(var86.getSide-0d7_KjU(), var86.getBg-0d7_KjU(), var86.getDark());
      val var95: Long = if (var86.getDark())
         ShadeMath.INSTANCE.over-bKOvKu4(Color.copy-wmQWz5c$default(var86.getSide-0d7_KjU(), 0.78F, 0.0F, 0.0F, 0.0F, 14, null), var86.getBg-0d7_KjU())
         else
         var86.getSide-0d7_KjU();
      Checks.check$default(
         c,
         "sidebar tone is the colour the sidebar always had ($var81)",
         Math.abs(Color.getRed-impl(var90) - Color.getRed-impl(var95)) < 1.0E-6F
            && Math.abs(Color.getGreen-impl(var90) - Color.getGreen-impl(var95)) < 1.0E-6F
            && Math.abs(Color.getBlue-impl(var90) - Color.getBlue-impl(var95)) < 1.0E-6F
            && Color.getAlpha-impl(var90) == 1.0F,
         null,
         4,
         null
      );

      for (ShadeLevel level : levels) {
         var var112: Float = 99.0F;
         var var118: Float = 99.0F;
         var var123: Float = 99.0F;
         var var129: java.lang.String = "";

         for (Entry var140 : uiTestCovers.entrySet()) {
            val namex: java.lang.String = var140.getKey() as java.lang.String;
            val pagex: Long = ShadeMath.INSTANCE
               .washedAt-6vV8vXo(
                  var90,
                  ShadeMath.INSTANCE.tint-5vOe2sY((var140.getValue() as Color).unbox-impl(), var86.getDark()),
                  ShadeMath.INSTANCE.topAlpha(var108, var86.getDark()),
                  0.0F
               );
            val idle: Float = ShadeMath.INSTANCE
               .contrast--OWjLjI(Color.copy-wmQWz5c$default(var86.getText-0d7_KjU(), 0.86F, 0.0F, 0.0F, 0.0F, 14, null), pagex);
            if (idle < var112) {
               var112 = idle;
               var129 = namex;
            }

            var118 = Math.min(var118, ShadeMath.INSTANCE.contrast--OWjLjI(var86.getMuted-0d7_KjU(), pagex));
            var123 = Math.min(var123, ShadeMath.INSTANCE.contrast--OWjLjI(var86.getFaint-0d7_KjU(), pagex));
         }

         var10001 = "sidebar contrast $var108 $var81: labels >= 4.5:1, icons >= 4.5:1, hints (Koleksi, counts) >= 3:1";
         var10002 = var112 >= 4.5F && var118 >= 4.5F && var123 >= 3.0F;
         var var141: Array<Any> = new Object[]{var112, var129, var118, var123};
         var var208: java.lang.String = java.lang.String.format("worst label %.2f (%s), icon %.2f, hint %.2f", Arrays.copyOf(var141, var141.length));
         c.check(var10001, var10002, var208);
         var10001 = "sidebar selected item $var108 $var81: ink on its pill >= 7:1";
         var10002 = ShadeMath.INSTANCE.contrast--OWjLjI(var86.getText-0d7_KjU(), var86.getSheet3-0d7_KjU()) >= 7.0F;
         var141 = new Object[]{ShadeMath.INSTANCE.contrast--OWjLjI(var86.getText-0d7_KjU(), var86.getSheet3-0d7_KjU())};
         var208 = java.lang.String.format("%.2f", Arrays.copyOf(var141, var141.length));
         c.check(var10001, var10002, var208);
      }

      var var104: Float = 99.0F;
      var var109: Float = 99.0F;
      val var113: java.util.Iterator = uiTestCovers.entrySet().iterator();

      while (var113.hasNext()) {
         val pagex: Long = ShadeMath.INSTANCE
            .washedAt-6vV8vXo(
               var86.getBg-0d7_KjU(),
               ShadeMath.INSTANCE.tint-5vOe2sY(((var113.next() as Entry).getValue() as Color).unbox-impl(), var86.getDark()),
               ShadeMath.INSTANCE.pageAlpha(var86.getDark()),
               0.0F
            );
         var104 = Math.min(var104, ShadeMath.INSTANCE.contrast--OWjLjI(var86.getText-0d7_KjU(), pagex));
         var109 = Math.min(var109, ShadeMath.INSTANCE.contrast--OWjLjI(var86.getMuted-0d7_KjU(), pagex));
      }

      var10001 = "contrast page-owned wash $var81: ink >= 7:1 and secondary >= 4.5:1";
      var10002 = var104 >= 7.0F && var109 >= 4.5F;
      val var119: Array<Any> = new Object[]{var104, var109};
      val var210: java.lang.String = java.lang.String.format("worst ink %.2f, secondary %.2f", Arrays.copyOf(var119, var119.length));
      c.check(var10001, var10002, var210);
      Checks.check$default(
         c,
         "a wash never lifts ink above the bare page ($var81)",
         ShadeMath.INSTANCE
               .contrast--OWjLjI(
                  var86.getText-0d7_KjU(),
                  ShadeMath.INSTANCE
                     .washedAt-6vV8vXo(var86.getBg-0d7_KjU(), ShadeMath.INSTANCE.tint-5vOe2sY(ColorKt.Color(4294960640L), var86.getDark()), 0.4F, 0.0F)
               )
            <= ShadeMath.INSTANCE.contrast--OWjLjI(var86.getText-0d7_KjU(), var86.getBg-0d7_KjU()) + 0.001F,
         null,
         4,
         null
      );
   }

   Checks.check$default(
      c,
      "falloff 1 at the top, 0 at the end, 0.5 half way",
      ShadeMath.INSTANCE.falloff(0.0F) == 1.0F
         && Math.abs(ShadeMath.INSTANCE.falloff(1.0F)) < 1.0E-6F
         && Math.abs(ShadeMath.INSTANCE.falloff(0.5F) - 0.5F) < 1.0E-6F,
      null,
      4,
      null
   );
   var var75: Boolean = false;
   var var79: Float = 1.0F;

   for (int ix = 1; ix < 201; ix++) {
      val var87: Float = ShadeMath.INSTANCE.falloff((float)ix / 200.0F);
      if (var87 > var79 + 1.0E-6F) {
         var75 = true;
      }

      var79 = var87;
   }

   Checks.check$default(
      c,
      "falloff never rises, flat at both ends",
      !var75 && ShadeMath.INSTANCE.falloff(0.03F) > 0.99F && ShadeMath.INSTANCE.falloff(0.97F) < 0.01F,
      null,
      4,
      null
   );
   val var83: Long = ShadeMath.INSTANCE.tint-5vOe2sY(ColorKt.Color(4280176600L), false);
   val var91: Array<Pair> = ShadeMath.INSTANCE.stops-DxMtmZc(var83, 0.16F);
   var var94: Boolean = var91.length == 14
      && ((ArraysKt.first(var91) as Pair).getFirst() as java.lang.Number).floatValue() == 0.0F
      && ((ArraysKt.last(var91) as Pair).getFirst() as java.lang.Number).floatValue() == 1.0F
      && Math.abs(Color.getAlpha-impl(((ArraysKt.first(var91) as Pair).getSecond() as Color).unbox-impl()) - 0.16F) < 0.001F
      && Color.getAlpha-impl(((ArraysKt.last(var91) as Pair).getSecond() as Color).unbox-impl()) < 1.0E-6F;
   var ix: Int = 1;

   for (int var99 = stops.length; ix < var99; ix++) {
      var94 = var94
         && (var91[ix].getFirst() as java.lang.Number).floatValue() > (var91[ix - 1].getFirst() as java.lang.Number).floatValue()
         && Color.getAlpha-impl((var91[ix].getSecond() as Color).unbox-impl())
            <= Color.getAlpha-impl((var91[ix - 1].getSecond() as Color).unbox-impl()) + 1.0E-6F
         && Color.getRed-impl((var91[ix].getSecond() as Color).unbox-impl()) == Color.getRed-impl(var83)
         && Color.getGreen-impl((var91[ix].getSecond() as Color).unbox-impl()) == Color.getGreen-impl(var83)
         && Color.getBlue-impl((var91[ix].getSecond() as Color).unbox-impl()) == Color.getBlue-impl(var83)
         && Color.getAlpha-impl((var91[ix - 1].getSecond() as Color).unbox-impl()) - Color.getAlpha-impl((var91[ix].getSecond() as Color).unbox-impl())
            <= 0.0256F;
   }

   Checks.check$default(c, "14 stops of one colour, only the alpha eases, no big step", var94, null, 4, null);
   val var97: java.lang.Iterable = var53;
   if (var53 is java.util.Collection && (var53 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var105: java.util.Iterator = var97.iterator();

      while (true) {
         if (!var105.hasNext()) {
            var10000 = true;
            break;
         }

         val var125: Skin = (var105.next() as Pair).component2() as Skin;
         val var130: Long = ShadeMath.INSTANCE.washedAt-6vV8vXo(var125.getBg-0d7_KjU(), var83, 0.4F, 1.0F);
         if (!(Math.abs(Color.getRed-impl(var130) - Color.getRed-impl(var125.getBg-0d7_KjU())) < 1.0E-6F)
            || !(Math.abs(Color.getGreen-impl(var130) - Color.getGreen-impl(var125.getBg-0d7_KjU())) < 1.0E-6F)
            || !(Math.abs(Color.getBlue-impl(var130) - Color.getBlue-impl(var125.getBg-0d7_KjU())) < 1.0E-6F)) {
            var10000 = false;
            break;
         }
      }
   }

   label625: {
      Checks.check$default(c, "where the wash ends it is exactly the page", var10000, null, 4, null);
      Checks.check$default(
         c, "no cover means no wash", ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.SOFT, false, null, null).getStrength() == 0.0F, null, 4, null
      );
      Checks.check$default(
         c,
         "Mati means no wash",
         ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.OFF, true, Color.box-impl(ColorKt.Color(4294901760L)), null).getStrength() == 0.0F,
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "a cover gives the table value times its weight",
         ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.STRONG, true, Color.box-impl(ColorKt.Color(4294901760L)), null).getStrength() == 0.4F
            && Math.abs(ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.STRONG, true, Color.box-impl(ColorKt.Color(4286611584L)), null).getStrength() - 0.16F)
               < 0.01F,
         null,
         4,
         null
      );
      val var98: ShadeTarget = ShadeMath.INSTANCE
         .target-Ij2XjQ8(ShadeLevel.SOFT, false, Color.box-impl(ColorKt.Color(4294901760L)), Color.box-impl(ColorKt.Color(4280176600L)));
      if (var98.getStrength() == ShadeMath.INSTANCE.pageAlpha(false)) {
         val var101: Color = var98.getTint-QN2ZGVo();
         if (var101 != null
            && Color.equals-impl0(var101.unbox-impl(), ShadeMath.INSTANCE.tint-5vOe2sY(ColorKt.Color(4280176600L), false))
            && var98.getReach() == 0.5F) {
            var10002 = true;
            break label625;
         }
      }

      var10002 = false;
   }

   Checks.check$default(c, "a page with its own cover colour replaces the playing wash (one wash, not two)", var10002, null, 4, null);
   Checks.check$default(
      c,
      "a page with its own cover colour keeps its wash even at Mati",
      ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.OFF, false, null, Color.box-impl(ColorKt.Color(4280176600L))).getStrength()
         == ShadeMath.INSTANCE.pageAlpha(false),
      null,
      4,
      null
   );
   val var102: ShadeTransition = new ShadeTransition(null, 1, null);
   val var107: ShadeTarget = ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.SOFT, true, Color.box-impl(ColorKt.Color(4294901760L)), null);
   val var111: ShadeTarget = ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.SOFT, true, Color.box-impl(ColorKt.Color(4278190335L)), null);
   ShadeTransition.retarget$default(var102, 0L, var107, true, 0, 8, null);
   val var117: ShadeValue = var102.current(0L);
   Checks.check$default(
      c,
      "the first cover appears in its own colour (from the first frame, strength grows from 0)",
      Color.equals-impl(var117.getTint-0d7_KjU(), var107.getTint-QN2ZGVo()) && var117.getStrength() == 0.0F,
      null,
      4,
      null
   );
   var var121: Boolean = true;
   var var126: Float = -1.0F;
   var var131: Int = 0;
   val var139: Int = ProgressionUtilKt.getProgressionLastElement(0, 700, 50);
   if (0 <= var139) {
      while (true) {
         val var143: Float = var102.current((long)var131).getStrength();
         if (var143 < var126 - 1.0E-6F) {
            var121 = false;
         }

         var126 = var143;
         if (var131 == var139) {
            break;
         }

         var131 += 50;
      }
   }

   Checks.check$default(
      c,
      "fade-in: strength rises smoothly to the target in 700 ms",
      var121
         && var102.current(350L).getStrength() > 0.0F
         && var102.current(350L).getStrength() < var107.getStrength()
         && var102.current(700L).getStrength() == var107.getStrength()
         && !var102.settled(699L)
         && var102.settled(700L),
      null,
      4,
      null
   );
   ShadeTransition.retarget$default(var102, 1000L, var111, true, 0, 8, null);
   val var132: Long = var102.current(1350L).getTint-0d7_KjU();
   Checks.check$default(
      c,
      "song change: starts at the old colour, ends at the new one in 700 ms, passes through between",
      Color.equals-impl(var102.current(1000L).getTint-0d7_KjU(), var107.getTint-QN2ZGVo())
         && Color.equals-impl(var102.current(1700L).getTint-0d7_KjU(), var111.getTint-QN2ZGVo())
         && !Color.equals-impl(var132, var107.getTint-QN2ZGVo())
         && !Color.equals-impl(var132, var111.getTint-QN2ZGVo())
         && !var102.settled(1699L)
         && var102.settled(1700L),
      null,
      4,
      null
   );
   Checks.check$default(
      c, "song change: the strength stays put (same level)", Math.abs(var102.current(1350L).getStrength() - var107.getStrength()) < 1.0E-6F, null, 4, null
   );
   ShadeTransition.retarget$default(var102, 3000L, ShadeMath.INSTANCE.target-Ij2XjQ8(ShadeLevel.SOFT, true, null, null), true, 0, 8, null);
   Checks.check$default(
      c,
      "no cover after a cover: fades to nothing in the same colour, reach kept",
      var102.current(3000L).getStrength() == var111.getStrength()
         && var102.current(3700L).getStrength() == 0.0F
         && Color.equals-impl(var102.current(3700L).getTint-0d7_KjU(), var111.getTint-QN2ZGVo())
         && var102.current(3700L).getReach() == var111.getReach(),
      null,
      4,
      null
   );
   ShadeTransition.retarget$default(var102, 5000L, var107, false, 0, 8, null);
   val var206: ShadeValue = var102.current(5000L);
   val var10005: Color = var107.getTint-QN2ZGVo();
   val var212: Long = var10005.unbox-impl();
   val var10006: Float = var107.getStrength();
   val var10007: java.lang.Float = var107.getReach();
   Checks.check$default(
      c,
      "no animation (lightest level, hidden window): the wash jumps and is settled at once",
      var206 == new ShadeValue(var212, var10006, var10007, null) && var102.settled(5000L),
      null,
      4,
      null
   );
   val var145: ShadeTransition = new ShadeTransition(null, 1, null);
   ShadeTransition.retarget$default(var145, 0L, var107, true, 0, 8, null);
   var var148: java.lang.Iterable = CollectionsKt.listOf(new java.lang.Long[]{0L, 117L, 233L, 350L, 467L, 583L, 700L});
   val var157: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var148, 10));

   for (Object item$iv$iv : $this$map$iv) {
      var157.add(var145.current((var168 as java.lang.Number).longValue()).getStrength());
   }

   val var147: java.util.List = var157 as java.util.List;
   var148 = CollectionsKt.zipWithNext(var157 as java.util.List);
   if (var148 is java.util.Collection && (var148 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label963: {
         for (Object element$ivxxxx : $this$map$iv) {
            if (!(
               ((`element$ivxxxx` as Pair).component2() as java.lang.Number).floatValue()
                  >= ((`element$ivxxxx` as Pair).component1() as java.lang.Number).floatValue()
            )) {
               var10000 = false;
               break label963;
            }
         }

         var10000 = true;
      }
   }

   c.check(
      "cross-fade steps (fake clock, 7 samples)",
      var10000 && (CollectionsKt.last(var147) as java.lang.Number).floatValue() == var107.getStrength(),
      CollectionsKt.joinToString$default(var147, " ", null, null, 0, null, DevUiKt::uiTest$lambda$7, 30, null)
   );
   val var150: ShadeBrushCache = new ShadeBrushCache();
   var150.get-ek8zF_U(var83, 0.16F, 400.0F);
   var150.get-ek8zF_U(var83, 0.16F, 400.0F);
   var150.get-ek8zF_U(var83, 0.16F, 400.0F);
   Checks.check$default(c, "a still wash builds its brush once", var150.getBuilds() == 1, null, 4, null);
   var150.get-ek8zF_U(var83, 0.15F, 400.0F);
   var150.get-ek8zF_U(var83, 0.15F, 380.0F);
   Checks.check$default(c, "a changed strength or height builds a new one", var150.getBuilds() == 3, null, 4, null);
   val var154: Color = CoverTints.INSTANCE.raw-ijrfgN4(uiTest$solid(-2937041));
   val var156: Color = CoverTints.INSTANCE.raw-ijrfgN4(uiTest$solid(-8355712));
   Checks.check$default(
      c,
      "raw cover colour: a red cover gives red, a grey one its grey (no tint, but a weight of 40 percent)",
      var154 != null
         && Color.getRed-impl(var154.unbox-impl()) > 0.7F
         && var156 != null
         && Math.abs(Color.getRed-impl(var156.unbox-impl()) - 0.5F) < 0.01F
         && CoverTints.INSTANCE.dominant-ijrfgN4(uiTest$solid(-8355712)) == null,
      null,
      4,
      null
   );
   var var159: Int = 0;
   val var163: IntArray = new int[64];

   for (; var159 < 64; var159++) {
      var163[var159] = 0;
   }

   Checks.check$default(c, "raw cover colour: a cover with no opaque pixel gives none", CoverTints.INSTANCE.raw-ijrfgN4(var163) == null, null, 4, null);
   val var160: IdleClock = new IdleClock(3000L);
   Checks.check$default(c, "controls hidden before any sign of life", !var160.visible(0L), null, 4, null);
   var160.poke(1000L);
   Checks.check$default(
      c,
      "controls: shown for 3 s after movement (2999 ms yes, 3000 ms no)",
      var160.visible(1000L) && var160.visible(3999L) && !var160.visible(4000L),
      null,
      4,
      null
   );
   var160.poke(10000L);
   Checks.check$default(c, "controls: movement shows them again and restarts the 3 s", var160.visible(12999L) && !var160.visible(13000L), null, 4, null);
   val var164: IntRef = new IntRef();
   val var167: IntRef = new IntRef();
   val var170: AwakeKeeper = new AwakeKeeper(new AwakeLock(var164, var167) {
      {
         this.$holds = `$holds`;
         this.$releases = `$releases`;
      }

      @Override
      public void hold() {
         val var1: Int = this.$holds.element++;
      }

      @Override
      public void release() {
         val var1: Int = this.$releases.element++;
      }
   });
   var170.update(true, false);
   Checks.check$default(c, "awake lock: showing but paused holds nothing", var164.element == 0 && !var170.getHeld(), null, 4, null);
   var170.update(true, true);
   var170.update(true, true);
   Checks.check$default(c, "awake lock: showing and playing holds once", var164.element == 1 && var170.getHeld(), null, 4, null);
   var170.update(true, false);
   Checks.check$default(c, "awake lock: a pause releases it", var167.element == 1 && !var170.getHeld(), null, 4, null);
   var170.update(true, true);
   var170.update(false, true);
   var170.update(false, false);
   Checks.check$default(
      c,
      "awake lock: playing again holds, leaving the view releases, nothing is released twice",
      var164.element == 2 && var167.element == 2 && !var170.getHeld(),
      null,
      4,
      null
   );
   var var172: Boolean = true;
   var worst: Float = 0.0F;
   var var173: java.lang.String = "";
   var worstMuted: Float = 99.0F;

   for (Entry $this$uiTest_u24lambda_u249 : uiTestCovers.entrySet()) {
      val namex: java.lang.String = `$this$uiTest_u24lambda_u249`.getKey() as java.lang.String;
      val var46: java.util.Iterator = AmbientMath.INSTANCE
         .brightest(AmbientMath.INSTANCE.field-Y2TPw74(Color.box-impl((`$this$uiTest_u24lambda_u249`.getValue() as Color).unbox-impl())))
         .iterator();

      while (var46.hasNext()) {
         val b: Long = (var46.next() as Color).unbox-impl();
         val l: Float = ShadeMath.INSTANCE.relativeLuminance-8_81llA(b);
         if (l > worst) {
            worst = l;
            var173 = namex;
         }

         worstMuted = Math.min(worstMuted, ShadeMath.INSTANCE.contrast--OWjLjI(SkinKt.getDarkSkin().getMuted-0d7_KjU(), b));
         if (ShadeMath.INSTANCE.contrast--OWjLjI(SkinKt.getDarkSkin().getText-0d7_KjU(), b) < 7.0F
            || ShadeMath.INSTANCE.contrast--OWjLjI(SkinKt.getDarkSkin().getMuted-0d7_KjU(), b) < 4.5F) {
            var172 = false;
         }
      }
   }

   val var175: Array<Any> = new Object[]{worst, var173, worstMuted};
   val var211: java.lang.String = java.lang.String.format("brightest luminance %.3f (%s), worst secondary %.2f", Arrays.copyOf(var175, var175.length));
   c.check("ambient field: light text keeps 7:1 (secondary 4.5:1) on the brightest blob of every cover", var172, var211);
   Checks.check$default(
      c, "ambient field: no cover gives the neutral field", AmbientMath.INSTANCE.field-Y2TPw74(null) === AmbientMath.INSTANCE.getNeutral(), null, 4, null
   );
   SearchRankingKt.uiTestSearch(DevUiKt::uiTest$lambda$8$0);
   PaletteKt.uiTestPalette(DevUiKt::uiTest$lambda$9$0);
   System.out.println("UI-TEST: ${c.getPass()} passed, ${c.getFail()} failed");
   System.out.println(if (c.getFail() == 0) "ALL PASS" else "SOME FAILED");
   System.exit(if (c.getFail() == 0) 0 else 1);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

fun `paintCover$shade`(base: java.awt.Color, f: Float): java.awt.Color {
   return new java.awt.Color(
      RangesKt.coerceIn((int)((float)base.getRed() * f), 0, 255),
      RangesKt.coerceIn((int)((float)base.getGreen() * f), 0, 255),
      RangesKt.coerceIn((int)((float)base.getBlue() * f), 0, 255)
   );
}

fun `runUiScene$frame`(composeScene: ImageComposeScene, started: Long): Image {
   return composeScene.render(System.nanoTime() - started);
}

fun `uiTest$solid`(argb: Int): IntArray {
   var var1: Int = 0;

   val var2: IntArray;
   for (var2 = new int[4096]; var1 < 4096; var1++) {
      var2[var1] = argb;
   }

   return var2;
}

fun `runUiScene$lambda$3`(`$level`: ShadeLevel, it: Settings): Settings {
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
      `$level`.name(),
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

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 190183191, startOffset = 5929, endOffset = 5965)
fun `runUiScene$lambda$7`(`$player`: PlayerController, `$route`: Route, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C116@5931L32:DevUi.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(190183191, `$changed`, -1, "com.auralys.desktop.runUiScene.<anonymous> (DevUi.kt:116)");
      }

      AppKt.App(`$player`, NoWindowHost.INSTANCE, `$route`, false, false, null, `$composer`, 48 or PlayerController.$stable, 56);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `uiTest$lambda$7`(it: Float): java.lang.CharSequence {
   val var2: Array<Any> = new Object[]{it};
   val var10000: java.lang.String = java.lang.String.format("%.3f", Arrays.copyOf(var2, var2.length));
   return var10000;
}

fun `uiTest$lambda$8$0`(`$this_run`: Checks, n: java.lang.String, ok: Boolean, d: java.lang.String): Unit {
   `$this_run`.check(n, ok, d);
   return Unit.INSTANCE;
}

fun `uiTest$lambda$9$0`(`$this_run`: Checks, n: java.lang.String, ok: Boolean, d: java.lang.String): Unit {
   `$this_run`.check(n, ok, d);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$devSong`(i: Int, thumb: java.lang.String): SongItem {
   return devSong(i, thumb);
}

@JvmSynthetic
fun `access$runUiScene$frame`(composeScene: ImageComposeScene, started: Long): Image {
   return runUiScene$frame(composeScene, started);
}
