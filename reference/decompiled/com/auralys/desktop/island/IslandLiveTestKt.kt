
package com.auralys.desktop.island

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.window.ApplicationScope
import androidx.compose.ui.window.Application_desktopKt
import androidx.compose.ui.window.Window_desktopKt
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.ImageLoader.Builder
import com.auralys.desktop.PlayerController
import com.auralys.desktop.Settings
import com.auralys.desktop.Store
import com.metrolist.innertube.models.Album
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.awt.EventQueue
import java.awt.Frame
import java.awt.image.BufferedImage
import java.io.BufferedReader
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.File
import java.io.InputStream
import java.io.InputStreamReader
import java.io.OutputStream
import java.io.Reader
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.util.ArrayList
import java.util.Arrays
import java.util.Random
import java.util.concurrent.CopyOnWriteArrayList
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.BooleanRef
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CompletableDeferredKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import kotlinx.coroutines.TimeoutKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

private final val uncaught: CopyOnWriteArrayList<String> = new CopyOnWriteArrayList()

private fun trapUncaught() {
   Thread.setDefaultUncaughtExceptionHandler(IslandLiveTestKt::trapUncaught$lambda$0);
}

private fun scan(runner: IslandRunner, t0: Long): LiveSample {
   val now: Long = (System.nanoTime() - t0) / 1000000;
   if (!runner.isReady()) {
      return new LiveSample(now, false, 0, 0, 0, 0, 0, 0L, 0L, 0L);
   } else {
      val box: BoxPx = runner.getCore().getBox();
      if (box == null) {
         return new LiveSample(
            now, runner.getWindow().isVisible(), 0, 0, 0, 0, 0, runner.getCore().getFrames(), runner.getCore().getPushes(), runner.getCore().getSkipped()
         );
      } else {
         var colored: Int = 0;
         var light: Int = 0;
         var center: Int = 0;

         for (int var9 = box.getH(); y < var9; y++) {
            var x: Int = 0;

            for (int var11 = box.getW(); x < var11; x++) {
               val p: Int = runner.getWindow().readPixel(x, center);
               if (p ushr 24 >= 128) {
                  val r: Int = p shr 16 and 255;
                  val g: Int = p shr 8 and 255;
                  val b: Int = p and 255;
                  val mx: Int = Math.max(r, Math.max(g, p and 255));
                  if (mx - Math.min(r, Math.min(g, b)) > 40) {
                     colored++;
                  }

                  if (mx > 180) {
                     light++;
                  }
               }
            }
         }

         return new LiveSample(
            now,
            runner.getWindow().isVisible(),
            box.getW(),
            box.getH(),
            runner.getWindow().readPixel(box.getW() / 2, 17) ushr 24,
            colored,
            light,
            runner.getCore().getFrames(),
            runner.getCore().getPushes(),
            runner.getCore().getSkipped()
         );
      }
   }
}

private suspend fun liveRound(label: String, pace: Boolean, png: File, scope: CoroutineScope, c: Checks, level: Int = ...) {
   var `$continuation`: Continuation;
   label143: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label143;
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
         Object L$7;
         Object L$8;
         Object L$9;
         boolean Z$0;
         int I$0;
         int I$1;
         int I$2;
         int I$3;
         long J$0;
         long J$1;
         long J$2;
         long J$3;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$liveRound(null, false, null, null, null, 0, this as Continuation);
         }
      };
   }

   var src: FakeSource;
   var fault: ObjectRef;
   var t0Cover: Long;
   var cfg: IslandConfig;
   var runner: IslandRunner;
   var waited: Int;
   var t0: Long;
   var marks: LongArray;
   var samples: ArrayList;
   var last: Int;
   var `$this$any$iv`: Int;
   var var34: Any;
   label137: {
      val `$result`: Any = `$continuation`.result;
      var34 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure(`$result`);
            System.out.println("--- $label (paceWithCompositor = $pace)");
            src = new FakeSource(IslandLiveTestKt::liveRound$lambda$0);
            src.setUrl(png.toURI().toString());
            fault = new ObjectRef();
            t0Cover = System.nanoTime();
            cfg = new IslandConfig(
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               null,
               false,
               false,
               null,
               0,
               0,
               0,
               0,
               0,
               0L,
               0L,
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
               -193,
               255,
               null
            );
            runner = new IslandRunner(
               src,
               new IslandActions(),
               IslandLiveTestKt::liveRound$lambda$1,
               IslandLiveTestKt::liveRound$lambda$2,
               IslandLiveTestKt::liveRound$lambda$3,
               IslandLiveTestKt::liveRound$lambda$4,
               IslandLiveTestKt::liveRound$lambda$5,
               pace
            );
            runner.start();
            waited = 0;
            break;
         case 1:
            waited = `$continuation`.I$1;
            t0Cover = `$continuation`.J$0;
            level = `$continuation`.I$0;
            pace = `$continuation`.Z$0;
            runner = `$continuation`.L$7 as IslandRunner;
            cfg = `$continuation`.L$6 as IslandConfig;
            fault = `$continuation`.L$5 as ObjectRef;
            src = `$continuation`.L$4 as FakeSource;
            c = `$continuation`.L$3 as Checks;
            scope = `$continuation`.L$2 as CoroutineScope;
            png = `$continuation`.L$1 as File;
            label = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            waited = waited + 10;
            break;
         case 2:
            val `element$iv`: Long = `$continuation`.J$3;
            val `$i$f$any`: Long = `$continuation`.J$2;
            `$this$any$iv` = `$continuation`.I$3;
            last = `$continuation`.I$2;
            t0 = `$continuation`.J$1;
            waited = `$continuation`.I$1;
            t0Cover = `$continuation`.J$0;
            level = `$continuation`.I$0;
            pace = `$continuation`.Z$0;
            samples = `$continuation`.L$9 as ArrayList;
            marks = `$continuation`.L$8 as LongArray;
            runner = `$continuation`.L$7 as IslandRunner;
            cfg = `$continuation`.L$6 as IslandConfig;
            fault = `$continuation`.L$5 as ObjectRef;
            src = `$continuation`.L$4 as FakeSource;
            c = `$continuation`.L$3 as Checks;
            scope = `$continuation`.L$2 as CoroutineScope;
            png = `$continuation`.L$1 as File;
            label = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            val var24: LiveSample = scan(runner, t0);
            samples.add(var24);
            val var28: Array<Any> = new Object[]{
               Boxing.boxLong(var24.getAtMs()),
               Boxing.boxBoolean(var24.getVisible()),
               Boxing.boxInt(var24.getW()),
               Boxing.boxInt(var24.getH()),
               Boxing.boxInt(var24.getCenterAlpha()),
               Boxing.boxInt(var24.getColored()),
               Boxing.boxInt(var24.getLight()),
               Boxing.boxLong(var24.getFrames()),
               Boxing.boxLong(var24.getPushes()),
               Boxing.boxLong(var24.getSkipped()),
               Boxing.boxBoolean(runner.isReady() && runner.getCore().getUi().getCover() != null),
               if (runner.isReady()) runner.getCore().getUi().getSurface() else null
            };
            val var10000: java.lang.String = java.lang.String.format(
               "   t=%5d ms  visible=%-5s box=%dx%d  centre alpha=%3d  coloured px=%5d  light px=%5d  frames=%d pushed=%d skipped=%d  ui.cover set=%s surface=%s",
               Arrays.copyOf(var28, var28.length)
            );
            System.out.println((Object)var10000);
            last++;
            break label137;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (true) {
         if (runner.isReady()) {
            t0 = System.nanoTime();
            runner.post(IslandLiveTestKt::liveRound$lambda$6);
            val var38: LongArray = new long[]{250L, 700L, 1500L, 2600L, 3600L, 5000L};
            marks = var38;
            samples = new ArrayList();
            last = 0;
            `$this$any$iv` = var38.length;
            break;
         }

         if (waited >= 2000) {
            t0 = System.nanoTime();
            runner.post(IslandLiveTestKt::liveRound$lambda$6);
            val var37: LongArray = new long[]{250L, 700L, 1500L, 2600L, 3600L, 5000L};
            marks = var37;
            samples = new ArrayList();
            last = 0;
            `$this$any$iv` = var37.length;
            break;
         }

         `$continuation`.L$0 = label;
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(png);
         `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(scope);
         `$continuation`.L$3 = c;
         `$continuation`.L$4 = src;
         `$continuation`.L$5 = fault;
         `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(cfg);
         `$continuation`.L$7 = runner;
         `$continuation`.Z$0 = pace;
         `$continuation`.I$0 = level;
         `$continuation`.J$0 = t0Cover;
         `$continuation`.I$1 = waited;
         `$continuation`.label = 1;
         if (DelayKt.delay(10L, `$continuation`) === var34) {
            return var34;
         }

         waited += 10;
      }
   }

   while (last < $this$any$iv) {
      val var42: Long = marks[last];
      val var44: Long = marks[last] - (System.nanoTime() - t0) / 1000000;
      if (var44 > 0L) {
         `$continuation`.L$0 = label;
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(png);
         `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(scope);
         `$continuation`.L$3 = c;
         `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(src);
         `$continuation`.L$5 = fault;
         `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(cfg);
         `$continuation`.L$7 = runner;
         `$continuation`.L$8 = marks;
         `$continuation`.L$9 = samples;
         `$continuation`.Z$0 = pace;
         `$continuation`.I$0 = level;
         `$continuation`.J$0 = t0Cover;
         `$continuation`.I$1 = waited;
         `$continuation`.J$1 = t0;
         `$continuation`.I$2 = last;
         `$continuation`.I$3 = `$this$any$iv`;
         `$continuation`.J$2 = var42;
         `$continuation`.J$3 = var44;
         `$continuation`.label = 2;
         if (DelayKt.delay(var44, `$continuation`) === var34) {
            return var34;
         }
      }

      val var46: LiveSample = scan(runner, t0);
      samples.add(var46);
      val var53: Array<Any> = new Object[]{
         Boxing.boxLong(var46.getAtMs()),
         Boxing.boxBoolean(var46.getVisible()),
         Boxing.boxInt(var46.getW()),
         Boxing.boxInt(var46.getH()),
         Boxing.boxInt(var46.getCenterAlpha()),
         Boxing.boxInt(var46.getColored()),
         Boxing.boxInt(var46.getLight()),
         Boxing.boxLong(var46.getFrames()),
         Boxing.boxLong(var46.getPushes()),
         Boxing.boxLong(var46.getSkipped()),
         Boxing.boxBoolean(runner.isReady() && runner.getCore().getUi().getCover() != null),
         if (runner.isReady()) runner.getCore().getUi().getSurface() else null
      };
      val var54: java.lang.String = java.lang.String.format(
         "   t=%5d ms  visible=%-5s box=%dx%d  centre alpha=%3d  coloured px=%5d  light px=%5d  frames=%d pushed=%d skipped=%d  ui.cover set=%s surface=%s",
         Arrays.copyOf(var53, var53.length)
      );
      System.out.println((Object)var54);
      last++;
   }

   runner.requestStop();
   runner.join(2500L);
   val var40: LiveSample = CollectionsKt.last(samples) as LiveSample;
   Checks.check$default(c, "$label: the island thread is alive and no fault was reported (${fault.element})", fault.element == null, null, 4, null);
   val var10001: java.lang.String = "$label: the window is visible";
   val var41: java.lang.Iterable = samples;
   var var55: Boolean;
   if (samples is java.util.Collection && (samples as java.util.Collection).isEmpty()) {
      var55 = false;
   } else {
      val var21: java.util.Iterator = var41.iterator();

      while (true) {
         if (!var21.hasNext()) {
            var55 = false;
            break;
         }

         if ((var21.next() as LiveSample).getVisible()) {
            var55 = true;
            break;
         }
      }
   }

   Checks.check$default(c, var10001, var55, null, 4, null);
   Checks.check$default(
      c,
      "$label: the pill is drawn opaque within 1.5 s (centre alpha ${(samples.get(2) as LiveSample).getCenterAlpha()})",
      (samples.get(2) as LiveSample).getCenterAlpha() == 255,
      null,
      4,
      null
   );
   Checks.check$default(c, "$label: frames kept coming (${var40.getFrames()})", var40.getFrames() > 5L, null, 4, null);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `liveRound$default`(
   var0: java.lang.String, var1: Boolean, var2: File, var3: CoroutineScope, var4: Checks, var5: Int, var6: Continuation, var7: Int, var8: Any
): Any {
   if ((var7 and 32) != 0) {
      var5 = 0;
   }

   return liveRound(var0, var1, var2, var3, var4, var5, var6);
}

public fun islandLiveTest(option: String? = null) {
   System.out
      .println("=== ISLAND LIVE TEST: runner inside a Compose application, real Coil cover, compositor pacing as in the app; window only at x=-32000 ===");
   IslandDevKt.devData();
   val c: Checks = new Checks();
   var var10000: java.lang.String = System.getProperty("os.name");
   if (var10000 == null) {
      var10000 = "";
   }

   if (!StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
      System.out.println("not Windows: skipped");
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      val png: File = new File(System.getProperty("java.io.tmpdir"), "auralys-island-live-cover-${System.nanoTime()}.png");
      val img: BufferedImage = new BufferedImage(256, 256, 1);

      for (int y = 0; y < 256; y++) {
         for (int x = 0; x < 256; x++) {
            img.setRGB(x, scope, x * 255 / 255 shl 16 or 255 - scope shl 8 or 255 - x);
         }
      }

      ImageIO.write(img, "png", png);
      SingletonImageLoader.setSafe(IslandLiveTestKt::islandLiveTest$lambda$0);
      val var6: CoroutineScope = CoroutineScopeKt.CoroutineScope(
         SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)
      );
      trapUncaught();
      Application_desktopKt.application(
         false, ComposableLambdaKt.composableLambdaInstance(229535286, true, IslandLiveTestKt::islandLiveTest$lambda$1) as Function3
      );
      CoroutineScopeKt.cancel$default(var6, null, 1, null);
      png.delete();
      Checks.check$default(c, "no exception escaped anywhere (${uncaught.size()}) ${CollectionsKt.take(uncaught, 3)}", uncaught.isEmpty(), null, 4, null);
      c.done("ISLAND LIVE TEST");
      throw new KotlinNothingValueException();
   }
}

@JvmSynthetic
fun `islandLiveTest$default`(var0: java.lang.String, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = null;
   }

   islandLiveTest(var0);
}

public fun islandHostTest(option: String? = null) {
   System.out.println("=== ISLAND HOST TEST: IslandHost + PlayerController + Store, inside a Compose application, window only at x=-32000 ===");
   IslandDevKt.devData();
   val c: Checks = new Checks();
   var var10000: java.lang.String = System.getProperty("os.name");
   if (var10000 == null) {
      var10000 = "";
   }

   if (!StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
      System.out.println("not Windows: skipped");
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      SingletonImageLoader.setSafe(IslandLiveTestKt::islandHostTest$lambda$0);
      trapUncaught();
      Application_desktopKt.application(
         false, ComposableLambdaKt.composableLambdaInstance(383866354, true, IslandLiveTestKt::islandHostTest$lambda$1) as Function3
      );
      Checks.check$default(c, "no exception escaped anywhere (${uncaught.size()}) ${CollectionsKt.take(uncaught, 3)}", uncaught.isEmpty(), null, 4, null);
      c.done("ISLAND HOST TEST");
      throw new KotlinNothingValueException();
   }
}

@JvmSynthetic
fun `islandHostTest$default`(var0: java.lang.String, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = null;
   }

   islandHostTest(var0);
}

private suspend fun hostRound(c: Checks, option: String?) {
   var `$continuation`: Continuation;
   label389: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label389;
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
         Object L$7;
         Object L$8;
         Object L$9;
         Object L$10;
         Object L$11;
         Object L$12;
         boolean Z$0;
         long J$0;
         long J$1;
         long J$2;
         int I$0;
         int I$1;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$hostRound(null, null, this as Continuation);
         }
      };
   }

   var scope: CoroutineScope;
   var server: ServerSocket;
   var player: PlayerController;
   var stopSpam: BooleanRef;
   label444: {
      var var29: Any;
      var var34: BufferedImage;
      var var35: ByteArray;
      var var39: java.lang.String;
      var var42: SongItem;
      var var44: Frame;
      var var46: Boolean;
      var var48: Long;
      var var50: IslandRunner;
      var var53: LiveSample;
      label439: {
         var var17: Int;
         label445: {
            val `$result`: Any = `$continuation`.result;
            var29 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext));
                  var34 = new BufferedImage(544, 544, 1);

                  for (int y = 0; y < 544; y++) {
                     for (int x = 0; x < 544; x++) {
                        var34.setRGB(var37, var36, var37 * 255 / 543 shl 16 or 255 - var36 * 255 / 543 shl 8 or 255 - var37 * 255 / 543);
                     }
                  }

                  val var38: ByteArrayOutputStream = new ByteArrayOutputStream();
                  ImageIO.write(var34, "png", var38);
                  var35 = var38.toByteArray();
                  server = new ServerSocket(0, 20, InetAddress.getByName("127.0.0.1"));
                  val var40: Thread = new Thread(IslandLiveTestKt::hostRound$lambda$1, "dev-cover-server");
                  var40.setDaemon(true);
                  var40.start();
                  var39 = "http://127.0.0.1:${server.getLocalPort()}/cover=w544-h544-l90-rj";
                  System.out.println("   cover served at $var39");
                  Store.INSTANCE.update(IslandLiveTestKt::hostRound$lambda$3);
                  IslandHost.INSTANCE.setTestEnvWrap$AuralysDesktop_app(IslandLiveTestKt::hostRound$lambda$4);
                  player = new PlayerController(scope);
                  player.changeVolume(0.0F);
                  var42 = new SongItem(
                     "devisland0001",
                     "Langit Kertas",
                     CollectionsKt.listOf(new Artist("Mawar Senja", null)),
                     new Album("Album Uji", "A1"),
                     Boxing.boxInt(214),
                     null,
                     null,
                     null,
                     if (option == "realcover") "https://i.ytimg.com/vi/dQw4w9WgXcQ/hqdefault.jpg" else var39,
                     false,
                     null,
                     null,
                     null,
                     null,
                     null,
                     false,
                     null,
                     130784,
                     null
                  );
                  var44 = new Frame("island host test (never shown)");
                  var46 = option == "preloaded";
                  if (var46) {
                     PlayerController.play$default(player, CollectionsKt.listOf(var42), 0, 2, null);
                     `$continuation`.L$0 = c;
                     `$continuation`.L$1 = option;
                     `$continuation`.L$2 = scope;
                     `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var34);
                     `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var35);
                     `$continuation`.L$5 = server;
                     `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var39);
                     `$continuation`.L$7 = player;
                     `$continuation`.L$8 = var42;
                     `$continuation`.L$9 = var44;
                     `$continuation`.Z$0 = var46;
                     `$continuation`.label = 1;
                     if (DelayKt.delay(1500L, `$continuation`) === var29) {
                        return var29;
                     }
                  }

                  IslandHost.INSTANCE.start(player, var44, IslandLiveTestKt::hostRound$lambda$5);
                  `$continuation`.L$0 = c;
                  `$continuation`.L$1 = option;
                  `$continuation`.L$2 = scope;
                  `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var34);
                  `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var35);
                  `$continuation`.L$5 = server;
                  `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var39);
                  `$continuation`.L$7 = player;
                  `$continuation`.L$8 = var42;
                  `$continuation`.L$9 = SpillingKt.nullOutSpilledVariable(var44);
                  `$continuation`.Z$0 = var46;
                  `$continuation`.label = 2;
                  if (DelayKt.delay(500L, `$continuation`) === var29) {
                     return var29;
                  }
                  break;
               case 1:
                  var46 = `$continuation`.Z$0;
                  var44 = `$continuation`.L$9 as Frame;
                  var42 = `$continuation`.L$8 as SongItem;
                  player = `$continuation`.L$7 as PlayerController;
                  var39 = `$continuation`.L$6 as java.lang.String;
                  server = `$continuation`.L$5 as ServerSocket;
                  var35 = `$continuation`.L$4 as ByteArray;
                  var34 = `$continuation`.L$3 as BufferedImage;
                  scope = `$continuation`.L$2 as CoroutineScope;
                  option = `$continuation`.L$1 as java.lang.String;
                  c = `$continuation`.L$0 as Checks;
                  ResultKt.throwOnFailure(`$result`);
                  IslandHost.INSTANCE.start(player, var44, IslandLiveTestKt::hostRound$lambda$5);
                  `$continuation`.L$0 = c;
                  `$continuation`.L$1 = option;
                  `$continuation`.L$2 = scope;
                  `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var34);
                  `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var35);
                  `$continuation`.L$5 = server;
                  `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var39);
                  `$continuation`.L$7 = player;
                  `$continuation`.L$8 = var42;
                  `$continuation`.L$9 = SpillingKt.nullOutSpilledVariable(var44);
                  `$continuation`.Z$0 = var46;
                  `$continuation`.label = 2;
                  if (DelayKt.delay(500L, `$continuation`) === var29) {
                     return var29;
                  }
                  break;
               case 2:
                  var46 = `$continuation`.Z$0;
                  var44 = `$continuation`.L$9 as Frame;
                  var42 = `$continuation`.L$8 as SongItem;
                  player = `$continuation`.L$7 as PlayerController;
                  var39 = `$continuation`.L$6 as java.lang.String;
                  server = `$continuation`.L$5 as ServerSocket;
                  var35 = `$continuation`.L$4 as ByteArray;
                  var34 = `$continuation`.L$3 as BufferedImage;
                  scope = `$continuation`.L$2 as CoroutineScope;
                  option = `$continuation`.L$1 as java.lang.String;
                  c = `$continuation`.L$0 as Checks;
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 3:
                  val left: Long = `$continuation`.J$2;
                  val m: Long = `$continuation`.J$1;
                  var17 = `$continuation`.I$1;
                  var54 = `$continuation`.I$0;
                  var48 = `$continuation`.J$0;
                  var46 = `$continuation`.Z$0;
                  var51 = `$continuation`.L$11 as LongArray;
                  stopSpam = `$continuation`.L$10 as BooleanRef;
                  var44 = `$continuation`.L$9 as Frame;
                  var42 = `$continuation`.L$8 as SongItem;
                  player = `$continuation`.L$7 as PlayerController;
                  var39 = `$continuation`.L$6 as java.lang.String;
                  server = `$continuation`.L$5 as ServerSocket;
                  var35 = `$continuation`.L$4 as ByteArray;
                  var34 = `$continuation`.L$3 as BufferedImage;
                  scope = `$continuation`.L$2 as CoroutineScope;
                  option = `$continuation`.L$1 as java.lang.String;
                  c = `$continuation`.L$0 as Checks;
                  ResultKt.throwOnFailure(`$result`);
                  val rx: IslandRunner = IslandHost.INSTANCE.getRunnerForTest$AuralysDesktop_app();
                  if (rx != null) {
                     if (!rx.isReady()) {
                        val st: Array<Any> = new Object[]{Boxing.boxLong(m), if (rx == null) "none" else "not ready"};
                        val var10000: java.lang.String = java.lang.String.format("   t=%5d ms  runner=%s", Arrays.copyOf(st, st.length));
                        System.out.println((Object)var10000);
                        var54++;
                     } else {
                        val var69: LiveSample = scan(rx, var48);
                        val var26: Array<Any> = new Object[]{
                           Boxing.boxLong(var69.getAtMs()),
                           Boxing.boxBoolean(var69.getVisible()),
                           Boxing.boxInt(var69.getW()),
                           Boxing.boxInt(var69.getH()),
                           Boxing.boxInt(var69.getCenterAlpha()),
                           Boxing.boxInt(var69.getLight()),
                           Boxing.boxInt(var69.getColored()),
                           Boxing.boxBoolean(rx.getCore().getUi().getCover() != null),
                           Boxing.boxLong(var69.getFrames()),
                           Boxing.boxLong(var69.getPushes()),
                           Boxing.boxLong(var69.getSkipped()),
                           Boxing.boxLong(rx.getCore().getWakes()),
                           Boxing.boxBoolean(IslandHost.INSTANCE.getFailedThisRun()),
                           "playing=${player.getPlaying()} hasSong=${player.getCurrent() != null} surface=${rx.getCore().getModel().getSurface()} facts=${rx.getCore()
                              .getModel()
                              .getFacts()} expanded=${rx.getCore().getModel().getExpanded()}"
                        };
                        val var86: java.lang.String = java.lang.String.format(
                           "   t=%5d ms  visible=%-5s box=%dx%d  centre alpha=%3d  light px=%5d  coloured px=%5d  cover set=%s  frames=%d pushed=%d skipped=%d wakes=%d  failed=%s  %s",
                           Arrays.copyOf(var26, var26.length)
                        );
                        System.out.println((Object)var86);
                        var54++;
                     }
                  } else {
                     val var78: Array<Any> = new Object[]{Boxing.boxLong(m), if (rx == null) "none" else "not ready"};
                     val var87: java.lang.String = java.lang.String.format("   t=%5d ms  runner=%s", Arrays.copyOf(var78, var78.length));
                     System.out.println((Object)var87);
                     var54++;
                  }
                  break label445;
               case 4:
                  var48 = `$continuation`.J$0;
                  var46 = `$continuation`.Z$0;
                  var53 = `$continuation`.L$12 as LiveSample;
                  var50 = `$continuation`.L$11 as IslandRunner;
                  stopSpam = `$continuation`.L$10 as BooleanRef;
                  var44 = `$continuation`.L$9 as Frame;
                  var42 = `$continuation`.L$8 as SongItem;
                  player = `$continuation`.L$7 as PlayerController;
                  var39 = `$continuation`.L$6 as java.lang.String;
                  server = `$continuation`.L$5 as ServerSocket;
                  var35 = `$continuation`.L$4 as ByteArray;
                  var34 = `$continuation`.L$3 as BufferedImage;
                  scope = `$continuation`.L$2 as CoroutineScope;
                  option = `$continuation`.L$1 as java.lang.String;
                  c = `$continuation`.L$0 as Checks;
                  ResultKt.throwOnFailure(`$result`);
                  break label439;
               case 5:
                  var48 = `$continuation`.J$0;
                  var46 = `$continuation`.Z$0;
                  var53 = `$continuation`.L$12 as LiveSample;
                  var50 = `$continuation`.L$11 as IslandRunner;
                  stopSpam = `$continuation`.L$10 as BooleanRef;
                  var44 = `$continuation`.L$9 as Frame;
                  var42 = `$continuation`.L$8 as SongItem;
                  player = `$continuation`.L$7 as PlayerController;
                  var39 = `$continuation`.L$6 as java.lang.String;
                  server = `$continuation`.L$5 as ServerSocket;
                  var35 = `$continuation`.L$4 as ByteArray;
                  var34 = `$continuation`.L$3 as BufferedImage;
                  scope = `$continuation`.L$2 as CoroutineScope;
                  option = `$continuation`.L$1 as java.lang.String;
                  c = `$continuation`.L$0 as Checks;
                  ResultKt.throwOnFailure(`$result`);
                  break label444;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var48 = System.nanoTime();
            if (option != null) {
               val var88: java.lang.String = StringsKt.removePrefix(option, "stall");
               if (var88 != null) {
                  val var89: java.lang.Long = StringsKt.toLongOrNull(var88);
                  if (var89 != null) {
                     EventQueue.invokeLater(IslandLiveTestKt::hostRound$lambda$6$0);
                  }
               }
            }

            stopSpam = new BooleanRef();
            if (option == "spam" || option == "spamlegacy") {
               val var52: Thread = new Thread(IslandLiveTestKt::hostRound$lambda$7, "dev-edt-spam");
               var52.setDaemon(true);
               var52.start();
            }

            if (option == "watchdog") {
               val var91: IslandRunner = IslandHost.INSTANCE.getRunnerForTest$AuralysDesktop_app();
               if (var91 != null) {
                  var91.post(IslandLiveTestKt::hostRound$lambda$9);
               }
            }

            label282:
            if (option != null) {
               switch (option.hashCode()) {
                  case -1106578487:
                     if (!option.equals("legacy")) {
                        break label282;
                     }
                     break;
                  case -140287473:
                     if (!option.equals("hammerlegacy")) {
                        break label282;
                     }
                     break;
                  case 995266642:
                     if (!option.equals("spamlegacy")) {
                        break label282;
                     }
                     break;
                  default:
                     break label282;
               }

               val var93: IslandRunner = IslandHost.INSTANCE.getRunnerForTest$AuralysDesktop_app();
               if (var93 != null) {
                  var93.post(IslandLiveTestKt::hostRound$lambda$10);
               }
            }

            if (!var46) {
               PlayerController.play$default(player, CollectionsKt.listOf(var42), 0, 2, null);
            }

            val var56: LongArray = new long[]{300L, 800L, 1500L, 2600L, 3600L, 5000L, 8000L, 12000L, 20000L};
            var51 = var56;
            var54 = 0;
            var17 = var56.length;
         }

         while (var54 < var17) {
            val var65: Long = var51[var54];
            val var66: Long = var51[var54] - (System.nanoTime() - var48) / 1000000;
            if (var66 > 0L) {
               `$continuation`.L$0 = c;
               `$continuation`.L$1 = option;
               `$continuation`.L$2 = scope;
               `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var34);
               `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var35);
               `$continuation`.L$5 = server;
               `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var39);
               `$continuation`.L$7 = player;
               `$continuation`.L$8 = var42;
               `$continuation`.L$9 = SpillingKt.nullOutSpilledVariable(var44);
               `$continuation`.L$10 = stopSpam;
               `$continuation`.L$11 = var51;
               `$continuation`.Z$0 = var46;
               `$continuation`.J$0 = var48;
               `$continuation`.I$0 = var54;
               `$continuation`.I$1 = var17;
               `$continuation`.J$1 = var65;
               `$continuation`.J$2 = var66;
               `$continuation`.label = 3;
               if (DelayKt.delay(var66, `$continuation`) === var29) {
                  return var29;
               }
            }

            val var67: IslandRunner = IslandHost.INSTANCE.getRunnerForTest$AuralysDesktop_app();
            if (var67 != null) {
               if (!var67.isReady()) {
                  val var79: Array<Any> = new Object[]{Boxing.boxLong(var65), if (var67 == null) "none" else "not ready"};
                  val var95: java.lang.String = java.lang.String.format("   t=%5d ms  runner=%s", Arrays.copyOf(var79, var79.length));
                  System.out.println((Object)var95);
                  var54++;
               } else {
                  val var74: LiveSample = scan(var67, var48);
                  val var85: Array<Any> = new Object[]{
                     Boxing.boxLong(var74.getAtMs()),
                     Boxing.boxBoolean(var74.getVisible()),
                     Boxing.boxInt(var74.getW()),
                     Boxing.boxInt(var74.getH()),
                     Boxing.boxInt(var74.getCenterAlpha()),
                     Boxing.boxInt(var74.getLight()),
                     Boxing.boxInt(var74.getColored()),
                     Boxing.boxBoolean(var67.getCore().getUi().getCover() != null),
                     Boxing.boxLong(var74.getFrames()),
                     Boxing.boxLong(var74.getPushes()),
                     Boxing.boxLong(var74.getSkipped()),
                     Boxing.boxLong(var67.getCore().getWakes()),
                     Boxing.boxBoolean(IslandHost.INSTANCE.getFailedThisRun()),
                     "playing=${player.getPlaying()} hasSong=${player.getCurrent() != null} surface=${var67.getCore().getModel().getSurface()} facts=${var67.getCore()
                        .getModel()
                        .getFacts()} expanded=${var67.getCore().getModel().getExpanded()}"
                  };
                  val var96: java.lang.String = java.lang.String.format(
                     "   t=%5d ms  visible=%-5s box=%dx%d  centre alpha=%3d  light px=%5d  coloured px=%5d  cover set=%s  frames=%d pushed=%d skipped=%d wakes=%d  failed=%s  %s",
                     Arrays.copyOf(var85, var85.length)
                  );
                  System.out.println((Object)var96);
                  var54++;
               }
            } else {
               val var81: Array<Any> = new Object[]{Boxing.boxLong(var65), if (var67 == null) "none" else "not ready"};
               val var97: java.lang.String = java.lang.String.format("   t=%5d ms  runner=%s", Arrays.copyOf(var81, var81.length));
               System.out.println((Object)var97);
               var54++;
            }
         }

         var var103: Boolean;
         var var10001: java.lang.String;
         label256: {
            var50 = IslandHost.INSTANCE.getRunnerForTest$AuralysDesktop_app();
            var53 = if (var50 != null && var50.isReady()) scan(var50, var48) else null;
            Checks.check$default(c, "the host started the island thread", var50 != null && var50.isReady(), null, 4, null);
            Checks.check$default(
               c, "the island did not fail (marker/fault)", !IslandHost.INSTANCE.getFailedThisRun() && !IslandHost.INSTANCE.markerPresent(), null, 4, null
            );
            Checks.check$default(c, "the window is visible", var53 != null && var53.getVisible(), null, 4, null);
            Checks.check$default(
               c,
               "the pill is opaque in the middle (alpha ${if (var53 != null) Boxing.boxInt(var53.getCenterAlpha()) else null})",
               var53 != null && var53.getCenterAlpha() == 255,
               null,
               4,
               null
            );
            Checks.check$default(
               c,
               "something light is drawn: the bars or the text (${if (var53 != null) Boxing.boxInt(var53.getLight()) else null} light pixels)",
               (if (var53 != null) var53.getLight() else 0) > 20,
               null,
               4,
               null
            );
            var10001 = "the real cover reached the island and is drawn (${if (var53 != null) Boxing.boxInt(var53.getColored()) else null} coloured pixels)";
            if ((if (var53 != null) var53.getColored() else 0) > 150) {
               label253: {
                  if (var50 != null) {
                     val var10002: IslandCore = var50.getCore();
                     if (var10002 != null) {
                        val var101: IslandUiState = var10002.getUi();
                        if (var101 != null) {
                           var102 = var101.getCover();
                           break label253;
                        }
                     }
                  }

                  var102 = null;
               }

               if (var102 != null) {
                  var103 = 1;
                  break label256;
               }
            }

            var103 = 0;
         }

         Checks.check$default(c, var10001, (boolean)var103, null, 4, null);
         if (option == "watchdog") {
            label243: {
               if (var50 != null) {
                  val var98: IslandCore = var50.getCore();
                  if (var98 != null) {
                     var99 = Boxing.boxInt(var98.getSceneRebuilds());
                     break label243;
                  }
               }

               var99 = null;
            }

            label238: {
               var10001 = "the watchdog rebuilt the broken scene ($var99 rebuilds)";
               if (var50 != null) {
                  val var104: IslandCore = var50.getCore();
                  if (var104 != null) {
                     var103 = var104.getSceneRebuilds();
                     break label238;
                  }
               }

               var103 = 0;
            }

            Checks.check$default(c, var10001, var103 >= 1, null, 4, null);
         }

         if ((option == "scenario" || option == "legacy" || option == "spam" || option == "spamlegacy") && var50 != null) {
            `$continuation`.L$0 = c;
            `$continuation`.L$1 = option;
            `$continuation`.L$2 = scope;
            `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var34);
            `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var35);
            `$continuation`.L$5 = server;
            `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var39);
            `$continuation`.L$7 = player;
            `$continuation`.L$8 = SpillingKt.nullOutSpilledVariable(var42);
            `$continuation`.L$9 = SpillingKt.nullOutSpilledVariable(var44);
            `$continuation`.L$10 = stopSpam;
            `$continuation`.L$11 = var50;
            `$continuation`.L$12 = SpillingKt.nullOutSpilledVariable(var53);
            `$continuation`.Z$0 = var46;
            `$continuation`.J$0 = var48;
            `$continuation`.label = 4;
            if (scenario(var50, player, var42, c, `$continuation`) === var29) {
               return var29;
            }
         }
      }

      if ((option == "hammer" || option == "hammerlegacy" || option == "spam" || option == "spamlegacy") && var50 != null) {
         `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(c);
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(option);
         `$continuation`.L$2 = scope;
         `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var34);
         `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var35);
         `$continuation`.L$5 = server;
         `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var39);
         `$continuation`.L$7 = player;
         `$continuation`.L$8 = SpillingKt.nullOutSpilledVariable(var42);
         `$continuation`.L$9 = SpillingKt.nullOutSpilledVariable(var44);
         `$continuation`.L$10 = stopSpam;
         `$continuation`.L$11 = SpillingKt.nullOutSpilledVariable(var50);
         `$continuation`.L$12 = SpillingKt.nullOutSpilledVariable(var53);
         `$continuation`.Z$0 = var46;
         `$continuation`.J$0 = var48;
         `$continuation`.label = 5;
         if (hammer(var50, c, `$continuation`) === var29) {
            return var29;
         }
      }
   }

   stopSpam.element = true;

   try {
      server.close();
      val var61: Any = Result.constructor-impl(Unit.INSTANCE);
   } catch (var31: java.lang.Throwable) {
      val var59: Any = Result.constructor-impl(ResultKt.createFailure(var31));
   }

   IslandHost.INSTANCE.stop();

   try {
      player.shutdown();
      val var64: Any = Result.constructor-impl(Unit.INSTANCE);
   } catch (var30: java.lang.Throwable) {
      val var62: Any = Result.constructor-impl(ResultKt.createFailure(var30));
   }

   CoroutineScopeKt.cancel$default(scope, null, 1, null);
   return Unit.INSTANCE;
}

private suspend fun scenario(r: IslandRunner, player: PlayerController, song: SongItem, c: Checks) {
   var `$continuation`: Continuation;
   label129: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label129;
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
         Object L$7;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$scenario(null, null, null, null, this as Continuation);
         }
      };
   }

   var var14: Any;
   var var19: Store;
   var var20: java.util.List;
   var var21: java.util.List;
   var var23: SongItem;
   label146: {
      label147: {
         label148: {
            label149: {
               label150: {
                  label151: {
                     label152: {
                        label153: {
                           label154: {
                              label102: {
                                 label101: {
                                    val `$result`: Any = `$continuation`.result;
                                    var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch ($continuation.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          System.out.println("--- scenario: what a person does");
                                          var19 = Store.INSTANCE;
                                          var20 = CollectionsKt.listOf(new IslandSurface[]{IslandSurface.COMPACT, IslandSurface.TOAST});
                                          var21 = CollectionsKt.listOf(IslandSurface.NONE);
                                          val var10005: Function0 = IslandLiveTestKt::scenario$lambda$5;
                                          `$continuation`.L$0 = r;
                                          `$continuation`.L$1 = player;
                                          `$continuation`.L$2 = song;
                                          `$continuation`.L$3 = c;
                                          `$continuation`.L$4 = var19;
                                          `$continuation`.L$5 = var20;
                                          `$continuation`.L$6 = var21;
                                          `$continuation`.label = 1;
                                          if (scenario$step$default(c, r, "switch off in Settings", var21, 0L, var10005, `$continuation`, 16, null) === var14) {
                                             return var14;
                                          }
                                          break;
                                       case 1:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break;
                                       case 2:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label101;
                                       case 3:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label102;
                                       case 4:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label154;
                                       case 5:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label153;
                                       case 6:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label152;
                                       case 7:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label151;
                                       case 8:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label150;
                                       case 9:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label149;
                                       case 10:
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label148;
                                       case 11:
                                          var23 = `$continuation`.L$7 as SongItem;
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label147;
                                       case 12:
                                          var23 = `$continuation`.L$7 as SongItem;
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          break label146;
                                       case 13:
                                          var23 = `$continuation`.L$7 as SongItem;
                                          var21 = `$continuation`.L$6 as java.util.List;
                                          var20 = `$continuation`.L$5 as java.util.List;
                                          var19 = `$continuation`.L$4 as Store;
                                          c = `$continuation`.L$3 as Checks;
                                          song = `$continuation`.L$2 as SongItem;
                                          player = `$continuation`.L$1 as PlayerController;
                                          r = `$continuation`.L$0 as IslandRunner;
                                          ResultKt.throwOnFailure(`$result`);
                                          return Unit.INSTANCE;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    val var27: Function0 = IslandLiveTestKt::scenario$lambda$6;
                                    `$continuation`.L$0 = r;
                                    `$continuation`.L$1 = player;
                                    `$continuation`.L$2 = song;
                                    `$continuation`.L$3 = c;
                                    `$continuation`.L$4 = var19;
                                    `$continuation`.L$5 = var20;
                                    `$continuation`.L$6 = var21;
                                    `$continuation`.label = 2;
                                    if (scenario$step$default(c, r, "switch on again", var20, 0L, var27, `$continuation`, 16, null) === var14) {
                                       return var14;
                                    }
                                 }

                                 val var28: Function0 = IslandLiveTestKt::scenario$lambda$7;
                                 `$continuation`.L$0 = r;
                                 `$continuation`.L$1 = player;
                                 `$continuation`.L$2 = song;
                                 `$continuation`.L$3 = c;
                                 `$continuation`.L$4 = var19;
                                 `$continuation`.L$5 = var20;
                                 `$continuation`.L$6 = var21;
                                 `$continuation`.label = 3;
                                 if (scenario$step$default(
                                    c, r, "Auralys window in front while 'hide when Auralys is active' is on", var21, 0L, var28, `$continuation`, 16, null
                                 ) === var14) {
                                    return var14;
                                 }
                              }

                              val var29: Function0 = IslandLiveTestKt::scenario$lambda$8;
                              `$continuation`.L$0 = r;
                              `$continuation`.L$1 = player;
                              `$continuation`.L$2 = song;
                              `$continuation`.L$3 = c;
                              `$continuation`.L$4 = var19;
                              `$continuation`.L$5 = var20;
                              `$continuation`.L$6 = var21;
                              `$continuation`.label = 4;
                              if (scenario$step$default(c, r, "Auralys window goes to the background", var20, 0L, var29, `$continuation`, 16, null) === var14) {
                                 return var14;
                              }
                           }

                           val var30: Function0 = IslandLiveTestKt::scenario$lambda$9;
                           `$continuation`.L$0 = r;
                           `$continuation`.L$1 = player;
                           `$continuation`.L$2 = song;
                           `$continuation`.L$3 = c;
                           `$continuation`.L$4 = var19;
                           `$continuation`.L$5 = var20;
                           `$continuation`.L$6 = var21;
                           `$continuation`.label = 5;
                           if (scenario$step$default(
                              c, r, "window in front again, then 'hide when active' is switched OFF", var20, 0L, var30, `$continuation`, 16, null
                           ) === var14) {
                              return var14;
                           }
                        }

                        val var10003: java.util.List = CollectionsKt.listOf(new IslandSurface[]{IslandSurface.LINE, IslandSurface.TOAST});
                        val var31: Function0 = IslandLiveTestKt::scenario$lambda$10;
                        `$continuation`.L$0 = r;
                        `$continuation`.L$1 = player;
                        `$continuation`.L$2 = song;
                        `$continuation`.L$3 = c;
                        `$continuation`.L$4 = var19;
                        `$continuation`.L$5 = var20;
                        `$continuation`.L$6 = var21;
                        `$continuation`.label = 6;
                        if (scenario$step$default(c, r, "one-line style", var10003, 0L, var31, `$continuation`, 16, null) === var14) {
                           return var14;
                        }
                     }

                     val var32: Function0 = IslandLiveTestKt::scenario$lambda$11;
                     `$continuation`.L$0 = r;
                     `$continuation`.L$1 = player;
                     `$continuation`.L$2 = song;
                     `$continuation`.L$3 = c;
                     `$continuation`.L$4 = var19;
                     `$continuation`.L$5 = var20;
                     `$continuation`.L$6 = var21;
                     `$continuation`.label = 7;
                     if (scenario$step$default(c, r, "small capsule again", var20, 0L, var32, `$continuation`, 16, null) === var14) {
                        return var14;
                     }
                  }

                  val var25: java.util.List = CollectionsKt.listOf(IslandSurface.MUSIC);
                  val var33: Function0 = IslandLiveTestKt::scenario$lambda$12;
                  `$continuation`.L$0 = r;
                  `$continuation`.L$1 = player;
                  `$continuation`.L$2 = song;
                  `$continuation`.L$3 = c;
                  `$continuation`.L$4 = var19;
                  `$continuation`.L$5 = var20;
                  `$continuation`.L$6 = var21;
                  `$continuation`.label = 8;
                  if (scenario$step$default(c, r, "pointer rests on the pill: it opens", var25, 0L, var33, `$continuation`, 16, null) === var14) {
                     return var14;
                  }
               }

               val var34: Function0 = IslandLiveTestKt::scenario$lambda$13;
               `$continuation`.L$0 = r;
               `$continuation`.L$1 = player;
               `$continuation`.L$2 = song;
               `$continuation`.L$3 = c;
               `$continuation`.L$4 = var19;
               `$continuation`.L$5 = var20;
               `$continuation`.L$6 = var21;
               `$continuation`.label = 9;
               if (scenario$step(c, r, "pointer leaves: it closes", var20, 5000L, var34, `$continuation`) === var14) {
                  return var14;
               }
            }

            val var35: Function0 = IslandLiveTestKt::scenario$lambda$14;
            `$continuation`.L$0 = r;
            `$continuation`.L$1 = player;
            `$continuation`.L$2 = song;
            `$continuation`.L$3 = c;
            `$continuation`.L$4 = var19;
            `$continuation`.L$5 = var20;
            `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var21);
            `$continuation`.label = 10;
            if (scenario$step$default(c, r, "'hide until the next song' (menu)", var21, 0L, var35, `$continuation`, 16, null) === var14) {
               return var14;
            }
         }

         var23 = new SongItem(
            "devisland0002",
            "Lampu Jendela",
            CollectionsKt.listOf(new Artist("Mawar Senja", null)),
            new Album("Album Uji", "A1"),
            Boxing.boxInt(180),
            null,
            null,
            null,
            song.getThumbnail(),
            false,
            null,
            null,
            null,
            null,
            null,
            false,
            null,
            130784,
            null
         );
         val var36: Function0 = IslandLiveTestKt::scenario$lambda$15;
         `$continuation`.L$0 = r;
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(player);
         `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(song);
         `$continuation`.L$3 = c;
         `$continuation`.L$4 = var19;
         `$continuation`.L$5 = var20;
         `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var21);
         `$continuation`.L$7 = SpillingKt.nullOutSpilledVariable(var23);
         `$continuation`.label = 11;
         if (scenario$step(c, r, "the next song starts", var20, 6000L, var36, `$continuation`) === var14) {
            return var14;
         }
      }

      val var26: java.util.List = CollectionsKt.listOf(IslandSurface.HOTZONE);
      val var37: Function0 = IslandLiveTestKt::scenario$lambda$16;
      `$continuation`.L$0 = r;
      `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(player);
      `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(song);
      `$continuation`.L$3 = c;
      `$continuation`.L$4 = var19;
      `$continuation`.L$5 = var20;
      `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var21);
      `$continuation`.L$7 = SpillingKt.nullOutSpilledVariable(var23);
      `$continuation`.label = 12;
      if (scenario$step$default(c, r, "hidden style: only the 3 px hot zone", var26, 0L, var37, `$continuation`, 16, null) === var14) {
         return var14;
      }
   }

   val var38: Function0 = IslandLiveTestKt::scenario$lambda$17;
   `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(r);
   `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(player);
   `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(song);
   `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(c);
   `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(var19);
   `$continuation`.L$5 = SpillingKt.nullOutSpilledVariable(var20);
   `$continuation`.L$6 = SpillingKt.nullOutSpilledVariable(var21);
   `$continuation`.L$7 = SpillingKt.nullOutSpilledVariable(var23);
   `$continuation`.label = 13;
   return if (scenario$step$default(c, r, "small capsule again", var20, 0L, var38, `$continuation`, 16, null) === var14) var14 else Unit.INSTANCE;
}

private suspend fun hammer(r: IslandRunner, c: Checks) {
   var `$continuation`: Continuation;
   label114: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label114;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         Object L$0;
         Object L$1;
         Object L$2;
         long J$0;
         int I$0;
         boolean Z$0;
         float F$0;
         float F$1;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$hammer(null, null, this as Continuation);
         }
      };
   }

   label117: {
      var var10: Any;
      var var13: Boolean;
      var var14: Random;
      var var18: Int;
      label105: {
         val `$result`: Any = `$continuation`.result;
         var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var19: Long;
         var var24: Boolean;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               System.out.println("--- hammer: 600 quick pointer events over the open island");
               r.post(IslandLiveTestKt::hammer$lambda$0);
               var19 = System.nanoTime() + 3000000000L;
               var24 = (boolean)0;
               break;
            case 1:
               var24 = (boolean)`$continuation`.I$0;
               var19 = `$continuation`.J$0;
               c = `$continuation`.L$1 as Checks;
               r = `$continuation`.L$0 as IslandRunner;
               ResultKt.throwOnFailure(`$result`);
               var24 = (boolean)(if (r.getCore().getModel().getSurface() === IslandSurface.MUSIC) 1 else 0);
               break;
            case 2: {
               val var22: Float = `$continuation`.F$1;
               val var20: Float = `$continuation`.F$0;
               var18 = `$continuation`.I$0;
               var13 = `$continuation`.Z$0;
               var14 = `$continuation`.L$2 as Random;
               c = `$continuation`.L$1 as Checks;
               r = `$continuation`.L$0 as IslandRunner;
               ResultKt.throwOnFailure(`$result`);
               r.post(IslandLiveTestKt::hammer$lambda$6);
               `$continuation`.L$0 = r;
               `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(c);
               `$continuation`.L$2 = var14;
               `$continuation`.Z$0 = var13;
               `$continuation`.I$0 = var18;
               `$continuation`.F$0 = var20;
               `$continuation`.F$1 = var22;
               `$continuation`.label = 3;
               if (DelayKt.delay(5L, `$continuation`) === var10) {
                  return var10;
               }

               var18++;
               break label105;
            }
            case 3: {
               val y: Float = `$continuation`.F$1;
               val x: Float = `$continuation`.F$0;
               var18 = `$continuation`.I$0;
               var13 = `$continuation`.Z$0;
               var14 = `$continuation`.L$2 as Random;
               c = `$continuation`.L$1 as Checks;
               r = `$continuation`.L$0 as IslandRunner;
               ResultKt.throwOnFailure(`$result`);
               var18++;
               break label105;
            }
            case 4:
               var13 = `$continuation`.Z$0;
               var14 = `$continuation`.L$2 as Random;
               c = `$continuation`.L$1 as Checks;
               r = `$continuation`.L$0 as IslandRunner;
               ResultKt.throwOnFailure(`$result`);
               break label117;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (true) {
            if (System.nanoTime() >= var19) {
               var13 = var24 != 0;
               Checks.check$default(c, "hammer: the island opened for the test", var24 != 0, null, 4, null);
               var14 = new Random(7L);
               var18 = 0;
               break;
            }

            if (var24 != 0) {
               var13 = var24 != 0;
               Checks.check$default(c, "hammer: the island opened for the test", var24 != 0, null, 4, null);
               var14 = new Random(7L);
               var18 = 0;
               break;
            }

            `$continuation`.L$0 = r;
            `$continuation`.L$1 = c;
            `$continuation`.J$0 = var19;
            `$continuation`.I$0 = var24;
            `$continuation`.label = 1;
            if (DelayKt.delay(50L, `$continuation`) === var10) {
               return var10;
            }

            var24 = (boolean)(if (r.getCore().getModel().getSurface() === IslandSurface.MUSIC) 1 else 0);
         }
      }

      while (i < 600) {
         val var21: Float = 120.0F + var14.nextInt(440);
         val var25: Float = 8.0F + var14.nextInt(160);
         r.post(IslandLiveTestKt::hammer$lambda$2);
         if (var18 % 7 == 0) {
            r.post(IslandLiveTestKt::hammer$lambda$3);
            r.post(IslandLiveTestKt::hammer$lambda$4);
         }

         if (var18 % 50 == 49) {
            r.post(IslandLiveTestKt::hammer$lambda$5);
            `$continuation`.L$0 = r;
            `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(c);
            `$continuation`.L$2 = var14;
            `$continuation`.Z$0 = var13;
            `$continuation`.I$0 = var18;
            `$continuation`.F$0 = var21;
            `$continuation`.F$1 = var25;
            `$continuation`.label = 2;
            if (DelayKt.delay(30L, `$continuation`) === var10) {
               return var10;
            }

            r.post(IslandLiveTestKt::hammer$lambda$6);
         }

         `$continuation`.L$0 = r;
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(c);
         `$continuation`.L$2 = var14;
         `$continuation`.Z$0 = var13;
         `$continuation`.I$0 = var18;
         `$continuation`.F$0 = var21;
         `$continuation`.F$1 = var25;
         `$continuation`.label = 3;
         if (DelayKt.delay(5L, `$continuation`) === var10) {
            return var10;
         }

         var18++;
      }

      `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(r);
      `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(c);
      `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(var14);
      `$continuation`.Z$0 = var13;
      `$continuation`.label = 4;
      if (DelayKt.delay(500L, `$continuation`) === var10) {
         return var10;
      }
   }

   System.out.println("   hammer done; uncaught so far: ${uncaught.size()}");
   return Unit.INSTANCE;
}

fun <T> `scenario$onIsland`(`$r`: IslandRunner, f: (IslandRunner?) -> T, `$completion`: Continuation<? super T>): Any {
   val d: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
   `$r`.post(IslandLiveTestKt::scenario$onIsland$lambda$0);
   return TimeoutKt.withTimeoutOrNull(2000L, (new Function2<CoroutineScope, Continuation<? super T>, Object>(d, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$d = `$d`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var10000 = this.$d;
               val var10001: Continuation = this as Continuation;
               this.label = 1;
               var10000 = (CompletableDeferred)var10000.await(var10001);
               if (var10000 === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               var10000 = (CompletableDeferred)`$result`;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$d, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super T> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, `$completion`);
}

fun `scenario$look`(`$r`: IslandRunner, `$completion`: Continuation<? super java.lang.String>): Any {
   return scenario$onIsland(`$r`, IslandLiveTestKt::scenario$look$lambda$1, `$completion`);
}

// $VF: Irreducible bytecode was duplicated to produce valid code
fun `scenario$wait`(ms: Long, cond: (Continuation<? super java.lang.Boolean>?) -> Any, `$completion`: Continuation<? super java.lang.Boolean>): Any {
   var `$continuation`: Continuation;
   label61: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label61;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         long J$0;
         long J$1;
         Object L$0;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$scenario$wait(0L, null, this as Continuation);
         }
      };
   }

   val `$result`: Any = `$continuation`.result;
   val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var11: Long;
   switch ($continuation.label) {
      case 0:
         ResultKt.throwOnFailure(`$result`);
         var11 = System.nanoTime() + ms * 1000000;
         break;
      case 1:
         var11 = `$continuation`.J$1;
         ms = `$continuation`.J$0;
         cond = `$continuation`.L$0 as Function1;
         ResultKt.throwOnFailure(`$result`);
         if (`$result` as java.lang.Boolean) {
            return Boxing.boxBoolean(true);
         }

         `$continuation`.L$0 = cond;
         `$continuation`.J$0 = ms;
         `$continuation`.J$1 = var11;
         `$continuation`.label = 2;
         if (DelayKt.delay(40L, `$continuation`) === var8) {
            return var8;
         }
         break;
      case 2:
         var11 = `$continuation`.J$1;
         ms = `$continuation`.J$0;
         cond = `$continuation`.L$0 as Function1;
         ResultKt.throwOnFailure(`$result`);
         break;
      case 3:
         var11 = `$continuation`.J$1;
         ms = `$continuation`.J$0;
         cond = `$continuation`.L$0 as Function1;
         ResultKt.throwOnFailure(`$result`);
         return `$result`;
      default:
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
   }

   while (System.nanoTime() < end) {
      `$continuation`.L$0 = cond;
      `$continuation`.J$0 = ms;
      `$continuation`.J$1 = var11;
      `$continuation`.label = 1;
      val var12: Any = cond.invoke(`$continuation`);
      if (var12 === var8) {
         return var8;
      }

      if (var12 as java.lang.Boolean) {
         return Boxing.boxBoolean(true);
      }

      `$continuation`.L$0 = cond;
      `$continuation`.J$0 = ms;
      `$continuation`.J$1 = var11;
      `$continuation`.label = 2;
      if (DelayKt.delay(40L, `$continuation`) === var8) {
         return var8;
      }
   }

   `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(cond);
   `$continuation`.J$0 = ms;
   `$continuation`.J$1 = var11;
   `$continuation`.label = 3;
   val var10000: Any = cond.invoke(`$continuation`);
   return if (var10000 === var8) var8 else var10000;
}

fun `scenario$surfaceIs`(`$r`: IslandRunner, s: Array<IslandSurface>, `$completion`: Continuation<? super java.lang.Boolean>): Any {
   var `$continuation`: Continuation;
   label20: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label20;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         Object L$0;
         Object L$1;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$scenario$surfaceIs(null, null, this as Continuation);
         }
      };
   }

   val `$result`: Any = `$continuation`.result;
   val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var10000: Any;
   switch ($continuation.label) {
      case 0:
         ResultKt.throwOnFailure(`$result`);
         val var10001: Function1 = IslandLiveTestKt::scenario$surfaceIs$lambda$2;
         `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(`$r`);
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(s);
         `$continuation`.label = 1;
         var10000 = scenario$onIsland(`$r`, var10001, `$continuation`);
         if (var10000 === var5) {
            return var5;
         }
         break;
      case 1:
         s = `$continuation`.L$1 as Array<IslandSurface>;
         `$r` = `$continuation`.L$0 as IslandRunner;
         ResultKt.throwOnFailure(`$result`);
         var10000 = `$result`;
         break;
      default:
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
   }

   return Boxing.boxBoolean(var10000 == Boxing.boxBoolean(true));
}

fun `scenario$drawnOk`(`$r`: IslandRunner, `$completion`: Continuation<? super java.lang.Boolean>): Any {
   var `$continuation`: Continuation;
   label20: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label20;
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
            return IslandLiveTestKt.access$scenario$drawnOk(null, this as Continuation);
         }
      };
   }

   val `$result`: Any = `$continuation`.result;
   val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var10000: Any;
   switch ($continuation.label) {
      case 0:
         ResultKt.throwOnFailure(`$result`);
         val var10001: Function1 = IslandLiveTestKt::scenario$drawnOk$lambda$3;
         `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(`$r`);
         `$continuation`.label = 1;
         var10000 = scenario$onIsland(`$r`, var10001, `$continuation`);
         if (var10000 === var4) {
            return var4;
         }
         break;
      case 1:
         `$r` = `$continuation`.L$0 as IslandRunner;
         ResultKt.throwOnFailure(`$result`);
         var10000 = `$result`;
         break;
      default:
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
   }

   return Boxing.boxBoolean(var10000 == Boxing.boxBoolean(true));
}

fun `scenario$hiddenOk`(`$r`: IslandRunner, `$completion`: Continuation<? super java.lang.Boolean>): Any {
   var `$continuation`: Continuation;
   label20: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label20;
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
            return IslandLiveTestKt.access$scenario$hiddenOk(null, this as Continuation);
         }
      };
   }

   val `$result`: Any = `$continuation`.result;
   val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var10000: Any;
   switch ($continuation.label) {
      case 0:
         ResultKt.throwOnFailure(`$result`);
         val var10001: Function1 = IslandLiveTestKt::scenario$hiddenOk$lambda$4;
         `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(`$r`);
         `$continuation`.label = 1;
         var10000 = scenario$onIsland(`$r`, var10001, `$continuation`);
         if (var10000 === var4) {
            return var4;
         }
         break;
      case 1:
         `$r` = `$continuation`.L$0 as IslandRunner;
         ResultKt.throwOnFailure(`$result`);
         var10000 = `$result`;
         break;
      default:
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
   }

   return Boxing.boxBoolean(var10000 == Boxing.boxBoolean(true));
}

fun `scenario$step`(
   `$c`: Checks,
   `$r`: IslandRunner,
   name: java.lang.String,
   want: MutableList<IslandSurface>,
   ms: Long,
   act: () -> Unit,
   `$completion`: Continuation<? super Unit>
): Any {
   var `$continuation`: Continuation;
   label61: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label61;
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
         Object L$7;
         long J$0;
         boolean Z$0;
         boolean Z$1;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return IslandLiveTestKt.access$scenario$step(null, null, null, null, 0L, null, this as Continuation);
         }
      };
   }

   var surf: Boolean;
   var pic: Boolean;
   var var10: Checks;
   var var11: java.lang.String;
   var var12: java.lang.String;
   var var10000: Any;
   label54: {
      var var16: Any;
      label53: {
         label52: {
            label65: {
               val `$result`: Any = `$continuation`.result;
               var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     act.invoke();
                     val var10001: Function1 = (new Function1<Continuation<? super java.lang.Boolean>, Object>(want, `$r`, null) {
                        int label;

                        {
                           super(1, `$completionx`);
                           this.$want = `$want`;
                           this.$r = `$r`;
                        }

                        public final Object invokeSuspend(Object $result) {
                           val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           var var10000: Any;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);
                                 var10000 = this.$r;
                                 val var2: Array<IslandSurface> = this.$want.toArray(new IslandSurface[0]);
                                 val var10001: Array<IslandSurface> = Arrays.copyOf(var2, var2.length);
                                 val var10002: Continuation = this as Continuation;
                                 this.label = 1;
                                 var10000 = IslandLiveTestKt.access$scenario$surfaceIs((IslandRunner)var10000, var10001, var10002);
                                 if (var10000 === var6) {
                                    return var6;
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

                        public final Continuation<Unit> create(Continuation<?> $completion) {
                           return (new <anonymous constructor>(this.$want, this.$r, `$completion`)) as Continuation<Unit>;
                        }

                        public final Object invoke(Continuation<? super java.lang.Boolean> p1) {
                           return (this.create(p1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                        }
                     }) as Function1;
                     `$continuation`.L$0 = `$c`;
                     `$continuation`.L$1 = `$r`;
                     `$continuation`.L$2 = name;
                     `$continuation`.L$3 = want;
                     `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(act);
                     `$continuation`.J$0 = ms;
                     `$continuation`.label = 1;
                     var10000 = scenario$wait(ms, var10001, `$continuation`);
                     if (var10000 === var16) {
                        return var16;
                     }
                     break;
                  case 1:
                     ms = `$continuation`.J$0;
                     act = `$continuation`.L$4 as Function0;
                     want = `$continuation`.L$3 as java.util.List;
                     name = `$continuation`.L$2 as java.lang.String;
                     `$r` = `$continuation`.L$1 as IslandRunner;
                     `$c` = `$continuation`.L$0 as Checks;
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = `$result`;
                     break;
                  case 2:
                     surf = `$continuation`.Z$0;
                     ms = `$continuation`.J$0;
                     act = `$continuation`.L$4 as Function0;
                     want = `$continuation`.L$3 as java.util.List;
                     name = `$continuation`.L$2 as java.lang.String;
                     `$r` = `$continuation`.L$1 as IslandRunner;
                     `$c` = `$continuation`.L$0 as Checks;
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = `$result`;
                     break label52;
                  case 3:
                     surf = `$continuation`.Z$0;
                     ms = `$continuation`.J$0;
                     act = `$continuation`.L$4 as Function0;
                     want = `$continuation`.L$3 as java.util.List;
                     name = `$continuation`.L$2 as java.lang.String;
                     `$r` = `$continuation`.L$1 as IslandRunner;
                     `$c` = `$continuation`.L$0 as Checks;
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = `$result`;
                     break label65;
                  case 4:
                     pic = `$continuation`.Z$1;
                     surf = `$continuation`.Z$0;
                     ms = `$continuation`.J$0;
                     var12 = `$continuation`.L$7 as java.lang.String;
                     var11 = `$continuation`.L$6 as java.lang.String;
                     var10 = `$continuation`.L$5 as Checks;
                     act = `$continuation`.L$4 as Function0;
                     want = `$continuation`.L$3 as java.util.List;
                     name = `$continuation`.L$2 as java.lang.String;
                     `$r` = `$continuation`.L$1 as IslandRunner;
                     `$c` = `$continuation`.L$0 as Checks;
                     ResultKt.throwOnFailure(`$result`);
                     var10000 = `$result`;
                     break label54;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               surf = var10000 as java.lang.Boolean;
               if (want == CollectionsKt.listOf(IslandSurface.NONE)) {
                  val var28: Function1 = (new Function1<Continuation<? super java.lang.Boolean>, Object>(`$r`, null) {
                     int label;

                     {
                        super(1, `$completionx`);
                        this.$r = `$r`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000: Any;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = this.$r;
                              val var10001: Continuation = this as Continuation;
                              this.label = 1;
                              var10000 = IslandLiveTestKt.access$scenario$hiddenOk((IslandRunner)var10000, var10001);
                              if (var10000 === var2) {
                                 return var2;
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

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.$r, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(Continuation<? super java.lang.Boolean> p1) {
                        return (this.create(p1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function1;
                  `$continuation`.L$0 = `$c`;
                  `$continuation`.L$1 = `$r`;
                  `$continuation`.L$2 = name;
                  `$continuation`.L$3 = want;
                  `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(act);
                  `$continuation`.J$0 = ms;
                  `$continuation`.Z$0 = surf;
                  `$continuation`.label = 2;
                  var10000 = scenario$wait(2500L, var28, `$continuation`);
                  if (var10000 === var16) {
                     return var16;
                  }
                  break label52;
               }

               val var27: Function1 = (new Function1<Continuation<? super java.lang.Boolean>, Object>(`$r`, null) {
                  int label;

                  {
                     super(1, `$completionx`);
                     this.$r = `$r`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = this.$r;
                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           var10000 = IslandLiveTestKt.access$scenario$drawnOk((IslandRunner)var10000, var10001);
                           if (var10000 === var2) {
                              return var2;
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

                  public final Continuation<Unit> create(Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.$r, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(Continuation<? super java.lang.Boolean> p1) {
                     return (this.create(p1) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function1;
               `$continuation`.L$0 = `$c`;
               `$continuation`.L$1 = `$r`;
               `$continuation`.L$2 = name;
               `$continuation`.L$3 = want;
               `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(act);
               `$continuation`.J$0 = ms;
               `$continuation`.Z$0 = surf;
               `$continuation`.label = 3;
               var10000 = scenario$wait(2500L, var27, `$continuation`);
               if (var10000 === var16) {
                  return var16;
               }
            }

            var26 = var10000 as java.lang.Boolean;
            break label53;
         }

         var26 = var10000 as java.lang.Boolean;
      }

      pic = var26;
      var12 = CollectionsKt.joinToString$default(want, "/", null, null, 0, null, null, 62, null);
      var11 = name;
      var10 = `$c`;
      `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(`$c`);
      `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(`$r`);
      `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(name);
      `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(want);
      `$continuation`.L$4 = SpillingKt.nullOutSpilledVariable(act);
      `$continuation`.L$5 = `$c`;
      `$continuation`.L$6 = name;
      `$continuation`.L$7 = var12;
      `$continuation`.J$0 = ms;
      `$continuation`.Z$0 = surf;
      `$continuation`.Z$1 = var26;
      `$continuation`.label = 4;
      var10000 = scenario$look(`$r`, `$continuation`);
      if (var10000 === var16) {
         return var16;
      }
   }

   Checks.check$default(var10, "scenario: $var11 -> $var12  [$var10000]", surf && pic, null, 4, null);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `scenario$step$default`(
   var0: Checks, var1: IslandRunner, var2: java.lang.String, var3: java.util.List, var4: Long, var6: Function0, var7: Continuation, var8: Int, var9: Any
): Any {
   if ((var8 and 16) != 0) {
      var4 = 4000L;
   }

   return scenario$step(var0, var1, var2, var3, var4, var6, var7);
}

fun `trapUncaught$lambda$0$0`(it: java.lang.Throwable): java.lang.Throwable {
   return it.getCause();
}

fun `trapUncaught$lambda$0`(t: Thread, e: java.lang.Throwable) {
   val var10000: CopyOnWriteArrayList = uncaught;
   var var10001: java.lang.String = t.getName();
   var var10002: java.lang.String = (e.getClass()::class).getSimpleName();
   val var10003: java.lang.String = e.getMessage();
   var10000.add("$var10001: $var10002: ${if (var10003 != null) StringsKt.take(var10003, 140) else null}");
   val var9: java.lang.String = t.getName();
   var10001 = (e.getClass()::class).getSimpleName();
   var10002 = e.getMessage();
   System.out.println("   !! uncaught on $var9: $var10001: ${if (var10002 != null) StringsKt.take(var10002, 200) else null}");
   val root: java.lang.Throwable = SequencesKt.last(SequencesKt.generateSequence(e, IslandLiveTestKt::trapUncaught$lambda$0$0)) as java.lang.Throwable;
   if (root != e) {
      val var10: java.lang.String = (root.getClass()::class).getQualifiedName();
      var10001 = root.getMessage();
      System.out.println("      root cause: $var10: ${if (var10001 != null) StringsKt.take(var10001, 200) else null}");
   }
   val `$this$forEach$iv`: java.lang.Iterable;
   for (Object element$iv : $this$forEach$iv) {
      System.out.println("         at ${`element$iv` as StackTraceElement}");
   }
}

fun `liveRound$lambda$0`(): Long {
   return System.nanoTime() / 1000000;
}

fun `liveRound$lambda$1`(`$level`: Int): Int {
   return `$level`;
}

fun `liveRound$lambda$2`(`$scope`: CoroutineScope, `$t0Cover`: Long, url: java.lang.String, deliver: Function2): Unit {
   IslandHost.INSTANCE.loadCover$AuralysDesktop_app(`$scope`, url, new Function2<ImageBitmap, Color, Unit>(`$t0Cover`, deliver) {
      {
         this.$t0Cover = `$t0Cover`;
         this.$deliver = `$deliver`;
      }

      public final void invoke_0Yiz4hI/* $VF was: invoke-0Yiz4hI*/(ImageBitmap bmp, Color tint) {
         var var4: Array<Any>;
         var var10000: Array<Any>;
         var var10001: Byte;
         var var10002: java.lang.String;
         label15: {
            var4 = new Object[]{(System.nanoTime() - this.$t0Cover) / (long)1000000, bmp != null, null, null};
            var10000 = var4;
            var10001 = 2;
            if (bmp != null) {
               val var9: java.lang.String = "${bmp.getWidth()}x${bmp.getHeight()}";
               var10000 = var4;
               var10001 = 2;
               var10002 = var9;
               if (var9 != null) {
                  break label15;
               }
            }

            var10002 = "";
         }

         var10000[var10001] = var10002;
         var4[3] = tint;
         val var11: java.lang.String = java.lang.String.format("   [cover delivered after %d ms: bitmap=%s %s, tint=%s]", Arrays.copyOf(var4, var4.length));
         System.out.println((Object)var11);
         this.$deliver.invoke(bmp, tint);
      }
   });
   return Unit.INSTANCE;
}

fun `liveRound$lambda$3`(`$cfg`: IslandConfig): IslandConfig {
   return `$cfg`;
}

fun `liveRound$lambda$4`(`$fault`: ObjectRef, it: java.lang.String): Unit {
   `$fault`.element = it;
   return Unit.INSTANCE;
}

fun `liveRound$lambda$5`(w: IslandWindow): IslandEnv {
   w.setTrackLeave(false);
   return new IslandEnv() {
      @Override
      public MonitorPx monitor(boolean cursorScreen) {
         return new MonitorPx(-31900, -32000, -30000, -31000, 96);
      }
   };
}

fun `liveRound$lambda$6`(`$src`: FakeSource, r: IslandRunner): Unit {
   `$src`.setHas(true);
   r.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandLiveTest$lambda$0`(context: PlatformContext): ImageLoader {
   return new Builder(context).build();
}

fun `islandLiveTest$lambda$1$0$0`(`$this_application`: ApplicationScope): Unit {
   `$this_application`.exitApplication();
   return Unit.INSTANCE;
}

@Composable
@FunctionKeyMeta(key = 229535286, startOffset = 7019, endOffset = 8029)
fun `islandLiveTest$lambda$1`(
   `$option`: java.lang.String,
   `$png`: File,
   `$scope`: CoroutineScope,
   `$c`: Checks,
   `$this$application`: ApplicationScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C130@7216L807,130@7195L828:IslandLiveTest.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$application`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(229535286, `$dirty`, -1, "com.auralys.desktop.island.islandLiveTest.<anonymous> (IslandLiveTest.kt:129)");
      }

      if (!(`$option` == "nowindow")) {
         `$composer`.startReplaceGroup(1540079870);
         ComposerKt.sourceInformation(`$composer`, "129@7106L21,129@7082L104");
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1540080555, "CC(remember):IslandLiveTest.kt#9igjgp");
         val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10000 = `it$iv`;
         } else {
            val `value$iv`: Any = IslandLiveTestKt::islandLiveTest$lambda$1$0$0;
            `$composer`.updateRememberedValue(`value$iv`);
            var10000 = `value$iv`;
         }

         val var8: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Window_desktopKt.Window(
            var8,
            null,
            false,
            "island test (never shown)",
            null,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            null,
            ComposableSingletons$IslandLiveTestKt.INSTANCE.getLambda$206882729$AuralysDesktop_app(),
            `$composer`,
            3456,
            3072,
            8178
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(497935660);
         `$composer`.endReplaceGroup();
      }

      val var24: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1540084861, "CC(remember):IslandLiveTest.kt#9igjgp");
      val var18: Boolean = `$composer`.changed(`$option`) or `$composer`.changedInstance(`$png`) or `$composer`.changedInstance(`$scope`) or `$composer`.changedInstance(
         `$c`
      ) or (`$dirty` and 14) == 4;
      val var20: Any = `$composer`.rememberedValue();
      var var25: Any;
      if (!var18 && var20 != Composer.Companion.getEmpty()) {
         var25 = var20;
      } else {
         var25 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$this$application`, `$option`, `$png`, `$scope`, `$c`, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$this_application = `$this_application`;
                  this.$option = `$option`;
                  this.$png = `$png`;
                  this.$scope = `$scope`;
                  this.$c = `$c`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val var10000: CoroutineContext = Dispatchers.getDefault() as CoroutineContext;
                        val var10001: Function2 = (
                           new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(
                              this.$option, this.$png, this.$scope, this.$c, null
                           ) {
                              Object L$1;
                              Object L$2;
                              Object L$3;
                              Object L$4;
                              Object L$5;
                              int label;

                              {
                                 super(2, `$completionx`);
                                 this.$option = `$option`;
                                 this.$png = `$png`;
                                 this.$scope = `$scope`;
                                 this.$c = `$c`;
                              }

                              // $VF: Handled exception range with multiple entry points by splitting it
                              // $VF: Duplicated exception handlers to handle obfuscated exceptions
                              public final Object invokeSuspend(Object $result) {
                                 var var25: CoroutineScope;
                                 label89: {
                                    label88: {
                                       label101: {
                                          var `$this$withContext`: CoroutineScope;
                                          var var5: File;
                                          var it: CoroutineScope;
                                          var var7: Checks;
                                          var var13: Any;
                                          label95: {
                                             `$this$withContext` = this.L$0 as CoroutineScope;
                                             var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             var var4: java.lang.String;
                                             switch (this.label) {
                                                case 0:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   val var3x: CoroutineScope = `$this$withContext`;
                                                   var4 = this.$option;
                                                   var5 = this.$png;
                                                   it = this.$scope;
                                                   var7 = this.$c;

                                                   var var31: Any;
                                                   try {
                                                      var25 = var3x;
                                                      if (var4 != null) {
                                                         var31 = StringsKt.removePrefix(var4, "stall");
                                                         if (var31 != null) {
                                                            var31 = StringsKt.toLongOrNull((java.lang.String)var31);
                                                            if (var31 != null) {
                                                               EventQueue.invokeLater(<unrepresentable>::invokeSuspend$lambda$0$0$0);
                                                            }
                                                         }
                                                      }

                                                      this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$withContext`);
                                                      this.L$1 = var4;
                                                      this.L$2 = var5;
                                                      this.L$3 = it;
                                                      this.L$4 = var7;
                                                      this.L$5 = SpillingKt.nullOutSpilledVariable(var3x);
                                                      this.label = 1;
                                                      var31 = IslandLiveTestKt.access$liveRound("level 0 (full effects), paced", true, var5, it, var7, 0, this);
                                                   } catch (var21: java.lang.Throwable) {
                                                      var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var21));
                                                      break label89;
                                                   }

                                                   if (var31 === var13) {
                                                      return var13;
                                                   }
                                                   break;
                                                case 1:
                                                   var25 = this.L$5 as CoroutineScope;
                                                   var7 = this.L$4 as Checks;
                                                   it = this.L$3 as CoroutineScope;
                                                   var5 = this.L$2 as File;
                                                   var4 = this.L$1 as java.lang.String;

                                                   try {
                                                      ResultKt.throwOnFailure(`$result`);
                                                      break;
                                                   } catch (var19: java.lang.Throwable) {
                                                      var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var19));
                                                      break label89;
                                                   }
                                                case 2:
                                                   var25 = this.L$4 as CoroutineScope;
                                                   var7 = this.L$3 as Checks;
                                                   it = this.L$2 as CoroutineScope;
                                                   var5 = this.L$1 as File;

                                                   try {
                                                      ResultKt.throwOnFailure(`$result`);
                                                      break label95;
                                                   } catch (var17: java.lang.Throwable) {
                                                      var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var17));
                                                      break label89;
                                                   }
                                                case 3:
                                                   var25 = this.L$1 as CoroutineScope;

                                                   try {
                                                      ResultKt.throwOnFailure(`$result`);
                                                      break label101;
                                                   } catch (var18: java.lang.Throwable) {
                                                      var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var18));
                                                      break label89;
                                                   }
                                                default:
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }

                                             var var32: Any;
                                             try {
                                                if (var4 != null) {
                                                   break label88;
                                                }

                                                this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$withContext`);
                                                this.L$1 = var5;
                                                this.L$2 = it;
                                                this.L$3 = var7;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(var25);
                                                this.L$5 = null;
                                                this.label = 2;
                                                var32 = IslandLiveTestKt.access$liveRound("level 1, paced", true, var5, it, var7, 1, this);
                                             } catch (var20: java.lang.Throwable) {
                                                var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var20));
                                                break label89;
                                             }

                                             if (var32 === var13) {
                                                return var13;
                                             }
                                          }

                                          var var33: Any;
                                          try {
                                             this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$withContext`);
                                             this.L$1 = SpillingKt.nullOutSpilledVariable(var25);
                                             this.L$2 = null;
                                             this.L$3 = null;
                                             this.L$4 = null;
                                             this.label = 3;
                                             var33 = IslandLiveTestKt.access$liveRound("level 2 (lightest, no motion), paced", true, var5, it, var7, 2, this);
                                          } catch (var16: java.lang.Throwable) {
                                             var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var16));
                                             break label89;
                                          }

                                          if (var33 === var13) {
                                             return var13;
                                          }
                                       }

                                       try {
                                          ;
                                       } catch (var15: java.lang.Throwable) {
                                          var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var15));
                                          break label89;
                                       }
                                    }

                                    try {
                                       var25 = (CoroutineScope)Result.constructor-impl(Unit.INSTANCE);
                                    } catch (var14: java.lang.Throwable) {
                                       var25 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var14));
                                    }
                                 }

                                 val var22: Checks = this.$c;
                                 val var34: java.lang.Throwable = Result.exceptionOrNull-impl(var25);
                                 if (var34 != null) {
                                    Checks.check$default(var22, "the rounds ran to the end ($var34)", false, null, 4, null);
                                 }

                                 return Result.box-impl(var25);
                              }

                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 val var3: Function2 = new <anonymous constructor>(this.$option, this.$png, this.$scope, this.$c, `$completion`);
                                 var3.L$0 = value;
                                 return var3 as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> p2) {
                                 return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              private static final void invokeSuspend$lambda$0$0$0(long $ms) {
                                 Thread.sleep(`$ms`);
                              }
                           }
                        ) as Function2;
                        val var10002: Continuation = this as Continuation;
                        this.label = 1;
                        if (BuildersKt.withContext(var10000, var10001, var10002) === var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  this.$this_application.exitApplication();
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$this_application, this.$option, this.$png, this.$scope, this.$c, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var25);
         var25 = var25;
      }

      val var17: Function2 = var25 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var24, var17, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `islandHostTest$lambda$0`(context: PlatformContext): ImageLoader {
   return new Builder(context).build();
}

fun `islandHostTest$lambda$1$0$0`(`$this_application`: ApplicationScope): Unit {
   `$this_application`.exitApplication();
   return Unit.INSTANCE;
}

@Composable
@FunctionKeyMeta(key = 383866354, startOffset = 8965, endOffset = 9593)
fun `islandHostTest$lambda$1`(`$option`: java.lang.String, `$c`: Checks, `$this$application`: ApplicationScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C167@9307L280,167@9286L301:IslandLiveTest.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$application`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(383866354, `$dirty`, -1, "com.auralys.desktop.island.islandHostTest.<anonymous> (IslandLiveTest.kt:166)");
      }

      if (!(`$option` == "nowindow")) {
         `$composer`.startReplaceGroup(-471614502);
         ComposerKt.sourceInformation(`$composer`, "166@9197L21,166@9173L104");
         ComposerKt.sourceInformationMarkerStart(`$composer`, -471613817, "CC(remember):IslandLiveTest.kt#9igjgp");
         val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10000 = `it$iv`;
         } else {
            val `value$iv`: Any = IslandLiveTestKt::islandHostTest$lambda$1$0$0;
            `$composer`.updateRememberedValue(`value$iv`);
            var10000 = `value$iv`;
         }

         val var6: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Window_desktopKt.Window(
            var6,
            null,
            false,
            "island test (never shown)",
            null,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            null,
            ComposableSingletons$IslandLiveTestKt.INSTANCE.getLambda$361213797$AuralysDesktop_app(),
            `$composer`,
            3456,
            3072,
            8178
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1735047728);
         `$composer`.endReplaceGroup();
      }

      val var22: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -471610038, "CC(remember):IslandLiveTest.kt#9igjgp");
      val var16: Boolean = `$composer`.changedInstance(`$c`) or `$composer`.changed(`$option`) or (`$dirty` and 14) == 4;
      val var18: Any = `$composer`.rememberedValue();
      var var23: Any;
      if (!var16 && var18 != Composer.Companion.getEmpty()) {
         var23 = var18;
      } else {
         var23 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$this$application`, `$c`, `$option`, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$this_application = `$this_application`;
                  this.$c = `$c`;
                  this.$option = `$option`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val var10000: CoroutineContext = Dispatchers.getDefault() as CoroutineContext;
                        val var10001: Function2 = (
                           new Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object>(this.$c, this.$option, null) {
                              Object L$1;
                              int label;

                              {
                                 super(2, `$completionx`);
                                 this.$c = `$c`;
                                 this.$option = `$option`;
                              }

                              // $VF: Handled exception range with multiple entry points by splitting it
                              // $VF: Duplicated exception handlers to handle obfuscated exceptions
                              public final Object invokeSuspend(Object $result) {
                                 var var14: CoroutineScope;
                                 label37: {
                                    val `$this$withContext`: CoroutineScope = this.L$0 as CoroutineScope;
                                    val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          val var3x: CoroutineScope = `$this$withContext`;
                                          val var4: Checks = this.$c;
                                          val var5: java.lang.String = this.$option;

                                          var var10000: Any;
                                          try {
                                             this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$withContext`);
                                             this.L$1 = SpillingKt.nullOutSpilledVariable(var3x);
                                             this.label = 1;
                                             var10000 = IslandLiveTestKt.access$hostRound(var4, var5, this);
                                          } catch (var10: java.lang.Throwable) {
                                             var14 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var10));
                                             break label37;
                                          }

                                          if (var10000 === var8) {
                                             return var8;
                                          }
                                          break;
                                       case 1:
                                          var14 = this.L$1 as CoroutineScope;

                                          try {
                                             ResultKt.throwOnFailure(`$result`);
                                             break;
                                          } catch (var11: java.lang.Throwable) {
                                             var14 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var11));
                                             break label37;
                                          }
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    try {
                                       var14 = (CoroutineScope)Result.constructor-impl(Unit.INSTANCE);
                                    } catch (var9: java.lang.Throwable) {
                                       var14 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var9));
                                    }
                                 }

                                 val var12: Checks = this.$c;
                                 val var17: java.lang.Throwable = Result.exceptionOrNull-impl(var14);
                                 if (var17 != null) {
                                    System.out.println("ROUND FAILED: $var17");
                                    var17.printStackTrace(System.out);
                                    Checks.check$default(var12, "the round ran to the end ($var17)", false, null, 4, null);
                                 }

                                 return Result.box-impl(var14);
                              }

                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 val var3: Function2 = new <anonymous constructor>(this.$c, this.$option, `$completion`);
                                 var3.L$0 = value;
                                 return var3 as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> p2) {
                                 return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }
                           }
                        ) as Function2;
                        val var10002: Continuation = this as Continuation;
                        this.label = 1;
                        if (BuildersKt.withContext(var10000, var10001, var10002) === var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  this.$this_application.exitApplication();
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$this_application, this.$c, this.$option, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var23);
         var23 = var23;
      }

      val var15: Function2 = var23 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var22, var15, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `hostRound$lambda$1$1`(`$s`: Socket, `$bytes`: ByteArray) {
   label48: {
      try {
         val var3: Closeable = `$s`;
         var var4: java.lang.Throwable = null;

         try {
            try {
               val sock: Socket = var3 as Socket;
               val var10000: InputStream = (var3 as Socket).getInputStream();
               val `$this$hostRound_u24lambda_u241_u241_u240_u240_u240`: Reader = new InputStreamReader(var10000, Charsets.ISO_8859_1);
               val input: BufferedReader = if (`$this$hostRound_u24lambda_u241_u241_u240_u240_u240` is BufferedReader)
                  `$this$hostRound_u24lambda_u241_u241_u240_u240_u240` as BufferedReader
                  else
                  new BufferedReader(`$this$hostRound_u24lambda_u241_u241_u240_u240_u240`, 8192);

               do {
                  var23 = input.readLine();
                  if (var23 == null) {
                     break;
                  }
               } while (var23.length() != 0);

               val var20: java.lang.String = "HTTP/1.1 200 OK\r\nContent-Type: image/png\r\nContent-Length: ${`$bytes`.length}\r\nConnection: close\r\n\r\n";
               val var21: OutputStream = sock.getOutputStream();
               val var10002: ByteArray = var20.getBytes(Charsets.ISO_8859_1);
               var21.write(var10002);
               var21.write(`$bytes`);
               var21.flush();
            } catch (var12: java.lang.Throwable) {
               var4 = var12;
               throw var12;
            }
         } catch (var13: java.lang.Throwable) {
            CloseableKt.closeFinally(var3, var4);
         }

         CloseableKt.closeFinally(var3, null);
      } catch (var14: java.lang.Throwable) {
         val var2: Any = Result.constructor-impl(ResultKt.createFailure(var14));
      }
   }
}

fun `hostRound$lambda$1`(`$server`: ServerSocket, `$bytes`: ByteArray) {
   while (!$server.isClosed()) {
      var it: Any;
      try {
         it = Result.constructor-impl(`$server`.accept());
      } catch (var6: java.lang.Throwable) {
         it = Result.constructor-impl(ResultKt.createFailure(var6));
      }

      val var10000: Socket = (if (Result.isFailure-impl(it)) null else it) as Socket;
      if (var10000 == null) {
         break;
      }

      val var3: Thread = new Thread(IslandLiveTestKt::hostRound$lambda$1$1, "dev-cover-conn");
      var3.setDaemon(true);
      var3.start();
   }
}

fun `hostRound$lambda$3`(it: Settings): Settings {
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
      1,
      "RINGKAS",
      0,
      false,
      0,
      0,
      false,
      true,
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
      -3121,
      1023,
      null
   );
}

fun `hostRound$lambda$4`(`$option`: java.lang.String, w: IslandWindow): IslandEnv {
   w.setTrackLeave(false);
   return new IslandEnv(`$option`, w) {
      {
         this.$option = `$option`;
         this.$w = `$w`;
      }

      @Override
      public MonitorPx monitor(boolean cursorScreen) {
         return new MonitorPx(-31900, -32000, -30000, -31000, 96);
      }

      @Override
      public boolean fullscreen() {
         return this.$option == "realfs" && this.$w.fullscreen();
      }

      public Void cursor() {
         return null;
      }
   };
}

fun `hostRound$lambda$5`(): Unit {
   return Unit.INSTANCE;
}

fun `hostRound$lambda$6$0`(`$ms`: Long) {
   Thread.sleep(`$ms`);
}

fun `hostRound$lambda$7$0`() {
   Snapshot.Companion.sendApplyNotifications();
}

fun `hostRound$lambda$7`(`$stopSpam`: BooleanRef) {
   while (!$stopSpam.element) {
      EventQueue.invokeLater(IslandLiveTestKt::hostRound$lambda$7$0);
      Thread.sleep(1L);
   }
}

fun `hostRound$lambda$9`(x: IslandRunner): Unit {
   x.getCore().setBreakNextScene$AuralysDesktop_app(true);
   return Unit.INSTANCE;
}

fun `hostRound$lambda$10`(x: IslandRunner): Unit {
   x.getCore().setLegacyUnconfined$AuralysDesktop_app(true);
   return Unit.INSTANCE;
}

fun `scenario$lambda$5$0`(it: Settings): Settings {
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
      -17,
      1023,
      null
   );
}

fun `scenario$lambda$5`(`$S`: Store): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$5$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$6$0`(it: Settings): Settings {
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
      1,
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
      -17,
      1023,
      null
   );
}

fun `scenario$lambda$6`(`$S`: Store): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$6$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$7$0`(it: Settings): Settings {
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
      true,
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
      -1025,
      1023,
      null
   );
}

fun `scenario$lambda$7$1`(x: IslandRunner): Unit {
   x.getCore().setAppActive(true);
   return Unit.INSTANCE;
}

fun `scenario$lambda$7`(`$S`: Store, `$r`: IslandRunner): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$7$0);
   `$r`.post(IslandLiveTestKt::scenario$lambda$7$1);
   return Unit.INSTANCE;
}

fun `scenario$lambda$8$0`(x: IslandRunner): Unit {
   x.getCore().setAppActive(false);
   return Unit.INSTANCE;
}

fun `scenario$lambda$8`(`$r`: IslandRunner): Unit {
   `$r`.post(IslandLiveTestKt::scenario$lambda$8$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$9$0`(x: IslandRunner): Unit {
   x.getCore().setAppActive(true);
   return Unit.INSTANCE;
}

fun `scenario$lambda$9$1`(it: Settings): Settings {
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
      -1025,
      1023,
      null
   );
}

fun `scenario$lambda$9`(`$r`: IslandRunner, `$S`: Store): Unit {
   `$r`.post(IslandLiveTestKt::scenario$lambda$9$0);
   `$S`.update(IslandLiveTestKt::scenario$lambda$9$1);
   return Unit.INSTANCE;
}

fun `scenario$lambda$10$0`(it: Settings): Settings {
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
      "SATU_BARIS",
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
      -33,
      1023,
      null
   );
}

fun `scenario$lambda$10`(`$S`: Store): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$10$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$11$0`(it: Settings): Settings {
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
      "RINGKAS",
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
      -33,
      1023,
      null
   );
}

fun `scenario$lambda$11`(`$S`: Store): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$11$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$12$0`(x: IslandRunner): Unit {
   x.getCore().pointerMove(256.0F, 10.0F);
   return Unit.INSTANCE;
}

fun `scenario$lambda$12`(`$r`: IslandRunner): Unit {
   `$r`.post(IslandLiveTestKt::scenario$lambda$12$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$13$0`(x: IslandRunner): Unit {
   x.getCore().pointerLeave();
   return Unit.INSTANCE;
}

fun `scenario$lambda$13`(`$r`: IslandRunner): Unit {
   `$r`.post(IslandLiveTestKt::scenario$lambda$13$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$14$0`(x: IslandRunner): Unit {
   x.getCore().getAct().getHideUntilNext().invoke();
   return Unit.INSTANCE;
}

fun `scenario$lambda$14`(`$r`: IslandRunner): Unit {
   `$r`.post(IslandLiveTestKt::scenario$lambda$14$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$15`(`$player`: PlayerController, `$song2`: SongItem): Unit {
   PlayerController.play$default(`$player`, CollectionsKt.listOf(`$song2`), 0, 2, null);
   return Unit.INSTANCE;
}

fun `scenario$lambda$16$0`(it: Settings): Settings {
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
      "TERSEMBUNYI",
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
      -33,
      1023,
      null
   );
}

fun `scenario$lambda$16`(`$S`: Store): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$16$0);
   return Unit.INSTANCE;
}

fun `scenario$lambda$17$0`(it: Settings): Settings {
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
      "RINGKAS",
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
      -33,
      1023,
      null
   );
}

fun `scenario$lambda$17`(`$S`: Store): Unit {
   `$S`.update(IslandLiveTestKt::scenario$lambda$17$0);
   return Unit.INSTANCE;
}

fun `hammer$lambda$0`(x: IslandRunner): Unit {
   x.getCore().pointerMove(336.0F, 12.0F);
   return Unit.INSTANCE;
}

fun `hammer$lambda$2`(`$x`: Float, `$y`: Float, it: IslandRunner): Unit {
   it.getCore().pointerMove(`$x`, `$y`);
   return Unit.INSTANCE;
}

fun `hammer$lambda$3`(`$x`: Float, `$y`: Float, it: IslandRunner): Unit {
   it.getCore().leftDown(`$x`, `$y`);
   return Unit.INSTANCE;
}

fun `hammer$lambda$4`(`$x`: Float, `$y`: Float, it: IslandRunner): Unit {
   it.getCore().leftUp(`$x`, `$y`);
   return Unit.INSTANCE;
}

fun `hammer$lambda$5`(it: IslandRunner): Unit {
   it.getCore().pointerMove(-20.0F, -20.0F);
   return Unit.INSTANCE;
}

fun `hammer$lambda$6`(it: IslandRunner): Unit {
   it.getCore().pointerMove(336.0F, 12.0F);
   return Unit.INSTANCE;
}

fun `scenario$onIsland$lambda$0`(`$d`: CompletableDeferred, `$f`: Function1, x: IslandRunner): Unit {
   `$d`.complete(`$f`.invoke(x));
   return Unit.INSTANCE;
}

fun `scenario$look$lambda$1`(x: IslandRunner): java.lang.String {
   return "surface=${x.getCore().getModel().getSurface()} windowVisible=${x.getWindow().isVisible()} light=${scan(x, System.nanoTime()).getLight()} expanded=${x.getCore()
      .getModel()
      .getExpanded()} hiddenUntilNext=${x.getCore().getModel().getHiddenUntilNextSong()}";
}

fun `scenario$surfaceIs$lambda$2`(`$s`: Array<IslandSurface>, x: IslandRunner): Boolean {
   return ArraysKt.contains(`$s`, x.getCore().getModel().getSurface());
}

fun `scenario$drawnOk$lambda$3`(x: IslandRunner): Boolean {
   return x.getWindow().isVisible() && scan(x, System.nanoTime()).getLight() > 20;
}

fun `scenario$hiddenOk$lambda$4`(x: IslandRunner): Boolean {
   return !x.getWindow().isVisible();
}

@JvmSynthetic
fun `access$liveRound`(label: java.lang.String, pace: Boolean, png: File, scope: CoroutineScope, c: Checks, level: Int, `$completion`: Continuation): Any {
   return liveRound(label, pace, png, scope, c, level, `$completion`);
}

@JvmSynthetic
fun `access$hostRound`(c: Checks, option: java.lang.String, `$completion`: Continuation): Any {
   return hostRound(c, option, `$completion`);
}

@JvmSynthetic
fun `access$scenario`(r: IslandRunner, player: PlayerController, song: SongItem, c: Checks, `$completion`: Continuation): Any {
   return scenario(r, player, song, c, `$completion`);
}

@JvmSynthetic
fun `access$hammer`(r: IslandRunner, c: Checks, `$completion`: Continuation): Any {
   return hammer(r, c, `$completion`);
}

@JvmSynthetic
fun `access$scenario$onIsland`(`$r`: IslandRunner, f: Function1, `$completion`: Continuation): Any {
   return scenario$onIsland(`$r`, f, `$completion`);
}

@JvmSynthetic
fun `access$scenario$look`(`$r`: IslandRunner, `$completion`: Continuation): Any {
   return scenario$look(`$r`, `$completion`);
}

@JvmSynthetic
fun `access$scenario$wait`(ms: Long, cond: Function1, `$completion`: Continuation): Any {
   return scenario$wait(ms, cond, `$completion`);
}

@JvmSynthetic
fun `access$scenario$surfaceIs`(`$r`: IslandRunner, s: Array<IslandSurface>, `$completion`: Continuation): Any {
   return scenario$surfaceIs(`$r`, s, `$completion`);
}

@JvmSynthetic
fun `access$scenario$drawnOk`(`$r`: IslandRunner, `$completion`: Continuation): Any {
   return scenario$drawnOk(`$r`, `$completion`);
}

@JvmSynthetic
fun `access$scenario$hiddenOk`(`$r`: IslandRunner, `$completion`: Continuation): Any {
   return scenario$hiddenOk(`$r`, `$completion`);
}

@JvmSynthetic
fun `access$scenario$step`(
   `$c`: Checks, `$r`: IslandRunner, name: java.lang.String, want: java.util.List, ms: Long, act: Function0, `$completion`: Continuation
): Any {
   return scenario$step(`$c`, `$r`, name, want, ms, act, `$completion`);
}
