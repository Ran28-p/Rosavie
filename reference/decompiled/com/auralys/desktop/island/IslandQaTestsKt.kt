package com.auralys.desktop.island

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Color.Companion
import com.auralys.desktop.CoverTints
import com.auralys.desktop.LyricLine
import com.auralys.desktop.LyricsState
import com.auralys.desktop.Settings
import com.auralys.desktop.SystemTheme
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
import java.lang.management.BufferPoolMXBean
import java.lang.management.ManagementFactory
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.Arrays
import java.util.HashMap
import java.util.Locale
import java.util.NoSuchElementException
import java.util.Random
import java.util.Map.Entry
import javax.imageio.ImageIO
import kotlin.internal.ProgressionUtilKt
import kotlin.jvm.functions.Function1

internal final val qaCovers: List<Pair<String, Int>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("merah", 15022389),
         TuplesKt.to("oranye", 16485376),
         TuplesKt.to("kuning", 16635957),
         TuplesKt.to("hijau", 4431943),
         TuplesKt.to("teal", 35195),
         TuplesKt.to("biru", 1992437),
         TuplesKt.to("ungu", 9315498),
         TuplesKt.to("pink", 15483002),
         TuplesKt.to("cokelat", 7162945),
         TuplesKt.to("merahpekat", 16711680),
         TuplesKt.to("abu", 8421504),
         TuplesKt.to("hitam", 657930),
         TuplesKt.to("putih", 16119285)
      }
   )
   private final var qaSongCounter: Int = 100
private final var qaSims: Int
private final val qaRefs: ArrayList<WeakReference<IslandSim>> = new ArrayList()
private final val qaBase: IslandConfig =
   new IslandConfig(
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
   )
   private final val qaAll: Set<QaScene> = CollectionsKt.toSet(QaScene.getEntries() as java.lang.Iterable)

internal fun qaTintOf(rgb: Int): Color? {
   var var1: Int = 0;
   val var2: IntArray = new int[4096];

   for (; var1 < 4096; var1++) {
      var2[var1] = -16777216 or rgb;
   }

   return CoverTints.INSTANCE.dominant-ijrfgN4(var2);
}

internal fun qaCoverBitmap(rgb: Int, solid: Boolean = false): ImageBitmap {
   val img: BufferedImage = new BufferedImage(192, 192, 2);
   val g: Graphics2D = img.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   val a: java.awt.Color = new java.awt.Color(rgb);
   if (solid) {
      g.setColor(a);
      g.fillRect(0, 0, 192, 192);
   } else {
      g.setPaint(new GradientPaint(0.0F, 0.0F, a.brighter(), 192.0F, 192.0F, a.darker()));
      g.fillRect(0, 0, 192, 192);
      g.setColor(new java.awt.Color(255, 255, 255, 60));
      g.fillOval(30, 60, 120, 120);
   }

   g.dispose();
   return DesktopImageConverters_desktopKt.toComposeImageBitmap(img);
}

@JvmSynthetic
fun `qaCoverBitmap$default`(var0: Int, var1: Boolean, var2: Int, var3: Any): ImageBitmap {
   if ((var2 and 2) != 0) {
      var1 = false;
   }

   return qaCoverBitmap(var0, var1);
}

internal fun qaSim(
   cfg: IslandConfig,
   rgb: Int?,
   dpi: Int = 96,
   perf: Int = 2,
   screenW: Int = 1400,
   screenH: Int = 520,
   lyrics: Boolean = true,
   playing: Boolean = true,
   solid: Boolean = false
): IslandSim {
   qaSims++;
   if (qaSims % 40 == 0) {
      System.gc();
      var var10000: java.util.List = ManagementFactory.getPlatformMXBeans(BufferPoolMXBean.class);
      val `$this$count$iv`: java.util.Iterator = var10000.iterator();

      while (true) {
         if (!`$this$count$iv`.hasNext()) {
            var10000 = null;
            break;
         }

         val `$i$f$count`: Any = `$this$count$iv`.next();
         if ((`$i$f$count` as BufferPoolMXBean).getName() == "direct") {
            var10000 = (java.util.List)`$i$f$count`;
            break;
         }
      }

      val sim: BufferPoolMXBean = var10000 as BufferPoolMXBean;
      val var20: Runtime = Runtime.getRuntime();
      val var22: java.lang.Iterable = qaRefs;
      val var27: Int;
      if (qaRefs is java.util.Collection && qaRefs.isEmpty()) {
         var27 = 0;
      } else {
         val var24: Int = 0;

         for (Object element$iv : $this$count$iv) {
            if ((`element$iv` as WeakReference).get() != null) {
               if (++var24 < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         var27 = var24;
      }

      System.out
         .println(
            "   (qa sims ${qaSims}: direct buffers ${(if (sim != null) sim.getMemoryUsed() else -1L) / (long)1024} KB in ${if (sim != null)
               sim.getCount()
               else
               null} buffers, heap ${(var20.totalMemory() - var20.freeMemory()) / (long)1048576} MB, $var27 of ${qaRefs.size()} earlier sims still reachable)"
         );
   }

   val var19: IslandSim = new IslandSim(dpi, perf, cfg, screenW * dpi / 96, screenH * dpi / 96);
   qaRefs.add(new WeakReference<>(var19));
   if (rgb != null) {
      var19.setCover(qaCoverBitmap(rgb, solid));
      var19.setTint-Y2TPw74(qaTintOf(rgb));
      var19.getSource().setUrl("demo://qa-$rgb-$solid");
   }

   var19.getSource().setLyr(if (lyrics) new LyricsState.Synced(IslandDevKt.getDemoLyricLines(), null, 2, null) else LyricsState.None.INSTANCE);
   var19.getSource().seek(2000L);
   var19.getCore().sourceChanged();
   var19.runFor(3600L);
   var19.getSource().seek(13900L);
   var19.getCore().sourceChanged();
   var19.runFor(200L);
   if (!playing) {
      var19.getSource().playNow(false);
      var19.getCore().sourceChanged();
      var19.runFor(300L);
   }

   return var19;
}

@JvmSynthetic
fun `qaSim$default`(
   var0: IslandConfig, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Boolean, var7: Boolean, var8: Boolean, var9: Int, var10: Any
): IslandSim {
   if ((var9 and 4) != 0) {
      var2 = 96;
   }

   if ((var9 and 8) != 0) {
      var3 = 2;
   }

   if ((var9 and 16) != 0) {
      var4 = 1400;
   }

   if ((var9 and 32) != 0) {
      var5 = 520;
   }

   if ((var9 and 64) != 0) {
      var6 = true;
   }

   if ((var9 and 128) != 0) {
      var7 = true;
   }

   if ((var9 and 256) != 0) {
      var8 = false;
   }

   return qaSim(var0, var1, var2, var3, var4, var5, var6, var7, var8);
}

internal fun qaReach(sim: IslandSim, scene: QaScene) {
   val cfg: IslandConfig = sim.getCore().getUi().getCfg();
   val hoverY: Float = if (cfg.getFloating()) 25.0F + cfg.getTopOffsetDp() else 10.0F;
   switch (IslandQaTestsKt.WhenMappings.$EnumSwitchMapping$0[scene.ordinal()]) {
      case 1:
      case 2:
         break;
      case 3:
         sim.hover(hoverY);
         sim.runFor(1500L);
         break;
      case 4:
         sim.hover(hoverY);
         sim.runFor(500L);
         sim.getAct().getToggleLyrics().invoke();
         sim.runFor(1500L);
         break;
      case 5:
         sim.getCore().showToast(IslandToastKind.DOWNLOAD, "Diunduh: Langit Kertas");
         sim.runFor(900L);
         break;
      case 6:
         sim.getSource().setKey("lagu-${qaSongCounter++}");
         sim.getSource().setTtl("Pulang Sebelum Fajar");
         sim.getSource().setArt("Mawar Senja");
         sim.getCore().sourceChanged();
         sim.runFor(900L);
         break;
      case 7:
         sim.getCore().wheel(1);
         sim.runFor(900L);
         break;
      case 8:
         sim.hover(hoverY);
         sim.getCore().rightDown();
         sim.runFor(900L);
         break;
      default:
         throw new NoWhenBranchMatchedException();
   }

   sim.getCore().forceFrame();
   sim.runFor(40L);
}

internal fun IslandSim.dispose() {
   val var1: IslandSim = `$this$dispose`;

   try {
      var1.getCore().close();
      val var5: Any = Result.constructor-impl(Unit.INSTANCE);
   } catch (var4: java.lang.Throwable) {
      val `$this$dispose_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
   }

   `$this$dispose`.getSink().release();
}

internal fun qaFrame(sim: IslandSim): QaFrame {
   val w: Int = sim.getSink().getW();
   val h: Int = sim.getSink().getH();
   var var3: Int = 0;
   val var4: Int = w * h;

   val var5: IntArray;
   for (var5 = new int[w * h]; var3 < var4; var3++) {
      var5[var3] = sim.getSink().pixel(var3 % w, var3 / w);
   }

   return new QaFrame(w, h, var5, sim.getCore().getModel().getSurface());
}

internal fun qaScene(
   cfg: IslandConfig,
   scene: QaScene,
   rgb: Int? = 15022389,
   dpi: Int = 96,
   lyrics: Boolean = true,
   playing: Boolean = true,
   solid: Boolean = false,
   screenW: Int = 1400,
   perf: Int = 2
): QaFrame? {
   val sim: IslandSim = qaSim$default(
      if (scene === QaScene.LINE)
         IslandConfig.copy$default(
            cfg,
            false,
            IslandStyle.SATU_BARIS,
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
            -3,
            255,
            null
         )
         else
         cfg,
      rgb,
      dpi,
      perf,
      screenW,
      0,
      lyrics,
      playing,
      solid,
      32,
      null
   );
   qaReach(sim, scene);
   val frame: QaFrame = if (sim.getCore().getModel().getSurface() === scene.getSurface() && sim.getSink().getVisible()) qaFrame(sim) else null;
   dispose(sim);
   return frame;
}

@JvmSynthetic
fun `qaScene$default`(
   var0: IslandConfig, var1: QaScene, var2: Int, var3: Int, var4: Boolean, var5: Boolean, var6: Boolean, var7: Int, var8: Int, var9: Int, var10: Any
): QaFrame {
   if ((var9 and 4) != 0) {
      var2 = 15022389;
   }

   if ((var9 and 8) != 0) {
      var3 = 96;
   }

   if ((var9 and 16) != 0) {
      var4 = true;
   }

   if ((var9 and 32) != 0) {
      var5 = true;
   }

   if ((var9 and 64) != 0) {
      var6 = false;
   }

   if ((var9 and 128) != 0) {
      var7 = 1400;
   }

   if ((var9 and 256) != 0) {
      var8 = 2;
   }

   return qaScene(var0, var1, var2, var3, var4, var5, var6, var7, var8);
}

internal fun qaDiff(a: QaFrame, b: QaFrame, tol: Int = 3): Int {
   if (a.getW() == b.getW() && a.getH() == b.getH()) {
      var n: Int = 0;
      var i: Int = 0;

      for (int var5 = a.getPx().length; i < var5; i++) {
         val p: Int = a.getPx()[i];
         val q: Int = b.getPx()[i];
         if (p != q) {
            var far: Boolean = false;
            var sh: Int = 0;
            val var10: Int = ProgressionUtilKt.getProgressionLastElement(0, 24, 8);
            if (0 <= var10) {
               while (true) {
                  if (Math.abs((p ushr sh and 255) - (q ushr sh and 255)) > tol) {
                     far = true;
                  }

                  if (sh == var10) {
                     break;
                  }

                  sh += 8;
               }
            }

            if (far) {
               n++;
            }
         }
      }

      return n;
   } else {
      return Math.max(a.getW() * a.getH(), 1);
   }
}

@JvmSynthetic
fun `qaDiff$default`(var0: QaFrame, var1: QaFrame, var2: Int, var3: Int, var4: Any): Int {
   if ((var3 and 4) != 0) {
      var2 = 3;
   }

   return qaDiff(var0, var1, var2);
}

private fun qaOver(fg: Color, bg: Color): Color {
   return ColorKt.Color$default(
      Color.getRed-impl(fg) * Color.getAlpha-impl(fg) + Color.getRed-impl(bg) * ((float)1 - Color.getAlpha-impl(fg)),
      Color.getGreen-impl(fg) * Color.getAlpha-impl(fg) + Color.getGreen-impl(bg) * ((float)1 - Color.getAlpha-impl(fg)),
      Color.getBlue-impl(fg) * Color.getAlpha-impl(fg) + Color.getBlue-impl(bg) * ((float)1 - Color.getAlpha-impl(fg)),
      1.0F,
      null,
      16,
      null
   );
}

private fun qaChroma(c: Color): Float {
   return Math.max(Color.getRed-impl(c), Math.max(Color.getGreen-impl(c), Color.getBlue-impl(c)))
      - Math.min(Color.getRed-impl(c), Math.min(Color.getGreen-impl(c), Color.getBlue-impl(c)));
}

private fun qaF(v: Double): String {
   val var3: Array<Any> = new Object[]{v};
   val var10000: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var3, var3.length));
   return var10000;
}

internal fun qaChecks(c: Checks) {
   qaColourChecks(c);
   qaCoverChecks(c);
   qaOptionChecks(c);
   qaLiveChecks(c);
   qaAnimChecks(c);
   qaGeometryChecks(c);
   qaLifecycleChecks(c);
}

private fun qaColourChecks(c: Checks) {
   val rng: Random = new Random(11L);
   val tints: ArrayList = new ArrayList();

   for (Pair wAcc : qaCovers) {
      tints.add(TuplesKt.to(wAcc.component1() as java.lang.String, qaTintOf((wAcc.component2() as java.lang.Number).intValue())));
   }

   for (Pair var67 : qaCovers) {
      tints.add(
         TuplesKt.to(
            "raw-${var67.component1() as java.lang.String}",
            Color.box-impl(ColorKt.Color(4278190080L or (long)(var67.component2() as java.lang.Number).intValue()))
         )
      );
   }

   tints.add(TuplesKt.to("none", null));
   var var65: Int = 150;

   for (int var68 = 0; var68 < combos; var68++) {
      tints.add(
         TuplesKt.to(
            "rnd$var68",
            Color.box-impl(
               Companion.hsl-JlNiLsg$default(
                  Color.Companion, rng.nextFloat() * 360.0F, 0.03F + rng.nextFloat() * 0.97F, 0.05F + rng.nextFloat() * 0.9F, 0.0F, null, 24, null
               )
            )
         )
      );
   }

   var65 = 0;
   var var69: Double = 99.0;
   var var73: java.lang.String = "";
   var wAcc80: Double = 99.0;
   var wInk: Double = 99.0;
   var wDim: Double = 99.0;
   var wWashInk: Double = 99.0;
   var wWashDim: Double = 99.0;
   var wWashUns: Double = 99.0;
   var wInk80: Double = 99.0;
   var wDim80: Double = 99.0;
   var wUns80: Double = 99.0;
   var wUns: Double = 99.0;
   var muddy: Int = 0;
   var muddyAt: java.lang.String = "";
   var notWhite: Int = 0;
   var notWhiteAt: java.lang.String = "";
   var monochrome: Int = 0;
   var monoAt: java.lang.String = "";
   var maxDarkChroma: Float = 0.0F;
   var maxDarkWashSat: Float = 0.0F;
   var lightWashMinLum: Double = 9.0;

   for (IslandThemeMode mode : IslandThemeMode.getEntries()) {
      for (boolean appDark : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
         var var10000: java.util.Iterator = tints.iterator();
         val a: java.util.Iterator = var10000;

         while (a.hasNext()) {
            var10000 = (java.util.Iterator)a.next();
            val d: java.lang.String = (var10000 as Pair).component1() as java.lang.String;
            val da: Color = (var10000 as Pair).component2() as Color;
            val p: IslandPalette = IslandPalettes.INSTANCE.resolve-t9lfQc4(red, var80, da);
            val wash: IslandInk.Wash = IslandInk.INSTANCE.washFor-0Yiz4hI(p.getLight(), da);
            val sat: java.util.Iterator = CollectionsKt.listOf(new Color[]{Color.box-impl(p.getBodyTop-0d7_KjU()), Color.box-impl(p.getBodyBottom-0d7_KjU())})
               .iterator();

            while (sat.hasNext()) {
               val var88: Long = (sat.next() as Color).unbox-impl();
               wInk = Math.min(wInk, IslandInk.INSTANCE.contrast--OWjLjI(p.getInk-0d7_KjU(), var88));
               wDim = Math.min(wDim, IslandInk.INSTANCE.contrast--OWjLjI(qaOver--OWjLjI(p.getDim-0d7_KjU(), var88), var88));
               wUns = Math.min(wUns, IslandInk.INSTANCE.contrast--OWjLjI(qaOver--OWjLjI(p.getUnsung-0d7_KjU(), var88), var88));
               val op: java.util.Iterator = CollectionsKt.listOf(
                     new Color[]{Color.box-impl(Color.Companion.getWhite-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}
                  )
                  .iterator();

               while (op.hasNext()) {
                  val var99: Long = (op.next() as Color).unbox-impl();
                  val grounds: Long = ColorKt.Color$default(
                     Color.getRed-impl(var88) * 0.8F + Color.getRed-impl(var99) * 0.2F,
                     Color.getGreen-impl(var88) * 0.8F + Color.getGreen-impl(var99) * 0.2F,
                     Color.getBlue-impl(var88) * 0.8F + Color.getBlue-impl(var99) * 0.2F,
                     1.0F,
                     null,
                     16,
                     null
                  );
                  wInk80 = Math.min(wInk80, IslandInk.INSTANCE.contrast--OWjLjI(p.getInk-0d7_KjU(), grounds));
                  wDim80 = Math.min(wDim80, IslandInk.INSTANCE.contrast--OWjLjI(qaOver--OWjLjI(p.getDim-0d7_KjU(), grounds), grounds));
                  wUns80 = Math.min(wUns80, IslandInk.INSTANCE.contrast--OWjLjI(qaOver--OWjLjI(p.getUnsung-0d7_KjU(), grounds), grounds));
               }
            }

            if (wash != null) {
               wWashInk = Math.min(wWashInk, IslandInk.INSTANCE.contrast--OWjLjI(p.getInk-0d7_KjU(), wash.getLeft-0d7_KjU()));
               wWashDim = Math.min(
                  wWashDim, IslandInk.INSTANCE.contrast--OWjLjI(qaOver--OWjLjI(p.getDim-0d7_KjU(), wash.getRight-0d7_KjU()), wash.getRight-0d7_KjU())
               );
               wWashUns = Math.min(
                  wWashUns, IslandInk.INSTANCE.contrast--OWjLjI(qaOver--OWjLjI(p.getUnsung-0d7_KjU(), wash.getRight-0d7_KjU()), wash.getRight-0d7_KjU())
               );
            }

            if (red === IslandThemeMode.SAMPUL && da != null) {
               val var85: Boolean = !p.getLight();
               val var89: Float = Math.max(qaChroma-8_81llA(p.getBodyTop-0d7_KjU()), qaChroma-8_81llA(p.getBodyBottom-0d7_KjU()));
               val ok: Boolean = if (var85)
                  var89 <= 0.125F && IslandInk.INSTANCE.luminance-8_81llA(p.getBodyTop-0d7_KjU()) <= 0.06
                  else
                  var89 <= 0.13F && IslandInk.INSTANCE.luminance-8_81llA(p.getBodyBottom-0d7_KjU()) >= 0.6;
               if (var85) {
                  maxDarkChroma = Math.max(maxDarkChroma, var89);
               }

               if (!ok) {
                  muddy++;
                  if (muddyAt.length() == 0) {
                     val var100: Array<Any> = new Object[]{var89};
                     val var10001: java.lang.String = java.lang.String.format("%.3f", Arrays.copyOf(var100, var100.length));
                     muddyAt = "$d chroma $var10001 dark=$var85";
                  }
               }
            }

            if (wash != null && !p.getLight()) {
               val var86: Float = IslandInk.INSTANCE.hslOf-8_81llA(wash.getLeft-0d7_KjU())[1];
               maxDarkWashSat = Math.max(maxDarkWashSat, var86);
               if (var86 > 0.47F || IslandInk.INSTANCE.luminance-8_81llA(wash.getLeft-0d7_KjU()) > 0.13) {
                  muddy++;
                  if (muddyAt.length() == 0) {
                     var var93: Array<Any> = new Object[]{var86};
                     val var114: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var93, var93.length));
                     var93 = new Object[]{IslandInk.INSTANCE.luminance-8_81llA(wash.getLeft-0d7_KjU())};
                     val var10002: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var93, var93.length));
                     muddyAt = "wash of $d sat $var114 lum $var10002";
                  }
               }
            }

            if (red === IslandThemeMode.TERANG && wash != null) {
               lightWashMinLum = Math.min(
                  lightWashMinLum,
                  Math.min(IslandInk.INSTANCE.luminance-8_81llA(wash.getLeft-0d7_KjU()), IslandInk.INSTANCE.luminance-8_81llA(wash.getRight-0d7_KjU()))
               );
               if (p != IslandPalettes.INSTANCE.getLIGHT()
                  || IslandInk.INSTANCE.luminance-8_81llA(wash.getLeft-0d7_KjU()) < 0.72
                  || IslandInk.INSTANCE.luminance-8_81llA(wash.getRight-0d7_KjU()) < 0.82) {
                  notWhite++;
                  if (notWhiteAt.length() == 0) {
                     notWhiteAt = "$d left ${qaF(IslandInk.INSTANCE.luminance-8_81llA(wash.getLeft-0d7_KjU()))} right ${qaF(
                        IslandInk.INSTANCE.luminance-8_81llA(wash.getRight-0d7_KjU())
                     )}";
                  }
               }
            }

            for (IslandAccent acc : IslandAccent.getEntries()) {
               val var95: java.util.Iterator = CollectionsKt.listOf(new Integer[]{100, 80}).iterator();

               while (var95.hasNext()) {
                  val var98: Int = (var95.next() as java.lang.Number).intValue();
                  var65++;
                  val var101: Long = IslandPalettes.INSTANCE.accent-HVXsYX8(var92, p, da, var98);
                  val var102: ArrayList = new ArrayList();
                  var102.add(Color.box-impl(p.getBodyTop-0d7_KjU()));
                  var102.add(Color.box-impl(p.getBodyBottom-0d7_KjU()));
                  if (wash != null) {
                     var102.add(Color.box-impl(wash.getLeft-0d7_KjU()));
                     var102.add(Color.box-impl(wash.getRight-0d7_KjU()));
                  }

                  var worst: Double = 99.0;
                  var10000 = var102.iterator();
                  var gap: java.util.Iterator = var10000;

                  while (gap.hasNext()) {
                     var10000 = (java.util.Iterator)gap.next();
                     worst = Math.min(worst, IslandInk.INSTANCE.contrast--OWjLjI(var101, (var10000 as Color).unbox-impl()));
                  }

                  if (var98 == 100) {
                     if (worst < var69) {
                        var69 = worst;
                        var73 = "$red/${if (var80) "gelap" else "terang"} $var92 $d";
                     }
                  } else {
                     gap = CollectionsKt.listOf(new Color[]{Color.box-impl(p.getBodyTop-0d7_KjU()), Color.box-impl(p.getBodyBottom-0d7_KjU())}).iterator();

                     while (gap.hasNext()) {
                        val var106: Long = (gap.next() as Color).unbox-impl();
                        val var59: java.util.Iterator = CollectionsKt.listOf(
                              new Color[]{Color.box-impl(Color.Companion.getWhite-0d7_KjU()), Color.box-impl(Color.Companion.getBlack-0d7_KjU())}
                           )
                           .iterator();

                        while (var59.hasNext()) {
                           val var108: Long = (var59.next() as Color).unbox-impl();
                           worst = Math.min(
                              worst,
                              IslandInk.INSTANCE
                                 .contrast--OWjLjI(
                                    var101,
                                    ColorKt.Color$default(
                                       Color.getRed-impl(var106) * 0.8F + Color.getRed-impl(var108) * 0.2F,
                                       Color.getGreen-impl(var106) * 0.8F + Color.getGreen-impl(var108) * 0.2F,
                                       Color.getBlue-impl(var106) * 0.8F + Color.getBlue-impl(var108) * 0.2F,
                                       1.0F,
                                       null,
                                       16,
                                       null
                                    )
                                 )
                           );
                        }
                     }

                     wAcc80 = Math.min(wAcc80, worst);
                  }

                  if (var98 == 100 && red === IslandThemeMode.SAMPUL && var92 === IslandAccent.SAMPUL && da != null) {
                     val var104: Float = Math.abs(IslandInk.INSTANCE.hslOf-8_81llA(var101)[2] - IslandInk.INSTANCE.hslOf-8_81llA(p.getBodyTop-0d7_KjU())[2]);
                     if (var104 < 0.4F) {
                        monochrome++;
                        if (monoAt.length() == 0) {
                           val var58: Array<Any> = new Object[]{var104};
                           val var115: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var58, var58.length));
                           monoAt = "$d lightness gap $var115";
                        }
                     }
                  }
               }
            }
         }
      }
   }

   Checks.check$default(
      c,
      "colour: $var65 combinations (4 themes x light/dark app x ${tints.size()} cover colours x 4 accents x 2 opacities): the accent keeps 4.5:1 on both ends of the body and of the wash (worst ${qaF(
         var69
      )} at $var73)",
      var69 >= 4.5,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "colour: at 80 percent covering the accent also keeps 4.5:1 over a pure white and a pure black desktop (worst ${qaF(wAcc80)})",
      wAcc80 >= 4.5,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "colour: ink keeps ${qaF(wInk)}:1, the dim lines ${qaF(wDim)}:1 and the unsung lines ${qaF(wUns)}:1 on every body (at least 7, 4.5 and 4.5)",
      wInk >= 7.0 && wDim >= 4.5 && wUns >= 4.5,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "colour: at 80 percent covering, over a pure white and a pure black desktop, ink keeps ${qaF(wInk80)}:1, the dim lines ${qaF(wDim80)}:1 and the unsung lines ${qaF(
         wUns80
      )}:1 (at least 6.5, 3.5 and 3.5: the body lets the desktop through)",
      wInk80 >= 6.5 && wDim80 >= 3.5 && wUns80 >= 3.5,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "colour: on every wash the ink keeps ${qaF(wWashInk)}:1, the dim lines ${qaF(wWashDim)}:1 and the unsung lines ${qaF(wWashUns)}:1",
      wWashInk >= 4.5 && wWashDim >= 4.5 && wWashUns >= 4.5,
      null,
      4,
      null
   );
   var var77: Array<Any> = new Object[]{maxDarkChroma};
   val var116: java.lang.String = java.lang.String.format("%.3f", Arrays.copyOf(var77, var77.length));
   var77 = new Object[]{maxDarkWashSat};
   val var117: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var77, var77.length));
   Checks.check$default(
      c,
      "colour: no cover colour makes a muddy body or wash (deep dark body: chroma at most $var116, dark wash saturation at most $var117; offenders $muddy $muddyAt)",
      muddy == 0,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "colour: the light theme stays white-ish for every cover colour (the palette is the plain light one, the blush is at least ${qaF(lightWashMinLum)} bright; offenders $notWhite $notWhiteAt)",
      notWhite == 0,
      null,
      4,
      null
   );
   Checks.check$default(
      c, "colour: the cover accent on the cover theme is not monochrome on monochrome (offenders $monochrome $monoAt)", monochrome == 0, null, 4, null
   );
   val var112: Color = qaTintOf(15022389);
   val var79: Long = var112.unbox-impl();
   val var113: IslandInk.Wash = IslandInk.INSTANCE.lightWash-Y2TPw74(Color.box-impl(var79));
   val ax: Long = IslandPalettes.accent-HVXsYX8$default(
      IslandPalettes.INSTANCE, IslandAccent.SAMPUL, IslandPalettes.INSTANCE.getLIGHT(), Color.box-impl(var79), 0, 8, null
   );
   Checks.check$default(
      c,
      "colour: a red cover on the light island gives a blush (${qaF(IslandInk.INSTANCE.luminance-8_81llA(var113.getLeft-0d7_KjU()))} bright) and a deep red accent (${qaF(
         IslandInk.INSTANCE.luminance-8_81llA(ax)
      )})",
      IslandInk.INSTANCE.luminance-8_81llA(var113.getLeft-0d7_KjU()) > 0.78
         && IslandInk.INSTANCE.luminance-8_81llA(ax) < 0.12
         && IslandInk.INSTANCE.contrast--OWjLjI(ax, var113.getLeft-0d7_KjU()) >= 4.5,
      null,
      4,
      null
   );
   val var83: IslandPalette = IslandPalettes.INSTANCE.resolve-t9lfQc4(IslandThemeMode.SAMPUL, false, Color.box-impl(var79));
   val var84: Long = IslandPalettes.accent-HVXsYX8$default(IslandPalettes.INSTANCE, IslandAccent.SAMPUL, var83, Color.box-impl(var79), 0, 8, null);
   Checks.check$default(
      c,
      "colour: a red cover on the cover theme gives a deep wine body and a light rose accent, not red on red (body ${qaF(
         IslandInk.INSTANCE.luminance-8_81llA(var83.getBodyTop-0d7_KjU())
      )}, accent ${qaF(IslandInk.INSTANCE.luminance-8_81llA(var84))}, ${qaF(IslandInk.INSTANCE.contrast--OWjLjI(var84, var83.getBodyTop-0d7_KjU()))}:1)",
      !var83.getLight()
         && IslandInk.INSTANCE.luminance-8_81llA(var83.getBodyTop-0d7_KjU()) < 0.04
         && IslandInk.INSTANCE.luminance-8_81llA(var84) > 0.4
         && IslandInk.INSTANCE.contrast--OWjLjI(var84, var83.getBodyTop-0d7_KjU()) >= 7.0,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "follow: the app set to Terang gives the white island, set to Gelap the black one",
      !qaColourChecks$appDarkOf("LIGHT")
         && qaColourChecks$appDarkOf("DARK")
         && IslandPalettes.INSTANCE.resolve-t9lfQc4(IslandThemeMode.SISTEM, qaColourChecks$appDarkOf("LIGHT"), null) === IslandPalettes.INSTANCE.getLIGHT()
         && IslandPalettes.INSTANCE.resolve-t9lfQc4(IslandThemeMode.SISTEM, qaColourChecks$appDarkOf("DARK"), null) === IslandPalettes.INSTANCE.getDARK(),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "follow: the app set to Ikuti sistem (and an unknown value) takes what Windows says (${SystemTheme.INSTANCE.getDark()}), as the app's own look does",
      qaColourChecks$appDarkOf("SYSTEM") == SystemTheme.INSTANCE.getDark()
         && qaColourChecks$appDarkOf("zzz") == SystemTheme.INSTANCE.getDark()
         && qaColourChecks$appDarkOf("") == SystemTheme.INSTANCE.getDark(),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "follow: it is the cover colour that decides the Sampul theme, never the app (light app and dark app give the same palette)",
      Color.equals-impl0(
         IslandPalettes.INSTANCE.resolve-t9lfQc4(IslandThemeMode.SAMPUL, true, qaTintOf(15022389)).getBodyTop-0d7_KjU(),
         IslandPalettes.INSTANCE.resolve-t9lfQc4(IslandThemeMode.SAMPUL, false, qaTintOf(15022389)).getBodyTop-0d7_KjU()
      ),
      null,
      4,
      null
   );
}

private fun qaCoverStats(f: QaFrame): Triple<Int, Int, Double>? {
   label38: {
      var minX: Int = Integer.MAX_VALUE;
      var maxX: Int = -1;
      var minY: Int = Integer.MAX_VALUE;
      var maxY: Int = -1;
      var n: Int = 0;
      var bw: Int = 0;

      for (int bh = f.getH(); y < bh; y++) {
         var x: Int = 0;

         for (int var9 = f.getW(); x < var9; x++) {
            val p: Int = f.at(x, bw);
            if (p ushr 24 >= 250 && (p shr 16 and 255) >= 150 && (p and 255) >= 150 && (p shr 8 and 255) <= 110) {
               n++;
               minX = Math.min(minX, x);
               maxX = Math.max(maxX, x);
               minY = Math.min(minY, bw);
               maxY = Math.max(maxY, bw);
            }
         }
      }

      return if (n == 0) null else new Triple(maxX - minX + 1, maxY - minY + 1, (double)n / ((double)(maxX - minX + 1) * (double)(maxY - minY + 1)));
   }
}

private fun qaCoverChecks(c: Checks) {
   val sizes: java.util.Map = MapsKt.mapOf(
      new Pair[]{
         TuplesKt.to(QaScene.COMPACT, 22),
         TuplesKt.to(QaScene.LINE, 24),
         TuplesKt.to(QaScene.MUSIC, 64),
         TuplesKt.to(QaScene.LYRICS, 56),
         TuplesKt.to(QaScene.SONG_TOAST, 44)
      }
   );
   var var27: Int = 0;
   var bad: Int = 0;
   var badAt: java.lang.String = "";
   var worstSquare: Double = 9.0;
   var bestRound: Double = 0.0;
   var worstRound: Double = 0.0;
   var minGap: Double = 9.0;
   val var13: java.util.Iterator = CollectionsKt.listOf(new Integer[]{70, 100, 140}).iterator();

   while (var13.hasNext()) {
      val var30: Int = (var13.next() as java.lang.Number).intValue();
      val slow: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 144}).iterator();

      while (slow.hasNext()) {
         val var35: Int = (slow.next() as java.lang.Number).intValue();

         for (Entry sq : sizes.entrySet()) {
            val ci: QaScene = sq.getKey() as QaScene;
            val sim: Int = (sq.getValue() as java.lang.Number).intValue();
            var var10000: QaFrame = qaScene$default(
               IslandConfig.copy$default(
                  qaBase,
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
                  IslandCoverShape.BULAT,
                  0,
                  var30,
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
                  -10241,
                  255,
                  null
               ),
               ci,
               16711935,
               var35,
               false,
               false,
               true,
               0,
               0,
               432,
               null
            );
            val var57: Triple = if (var10000 != null) qaCoverStats(var10000) else null;
            var10000 = qaScene$default(
               IslandConfig.copy$default(
                  qaBase,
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
                  IslandCoverShape.LINGKARAN,
                  0,
                  var30,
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
                  -10241,
                  255,
                  null
               ),
               ci,
               16711935,
               var35,
               false,
               false,
               true,
               0,
               0,
               432,
               null
            );
            val var59: Triple = if (var10000 != null) qaCoverStats(var10000) else null;
            var27++;
            val var50: Float = sim * (var35 / 96.0F * var30 / 100.0F);
            val var54: java.lang.String = if (var57 != null && var59 != null)
               (
                  if (Math.abs((var57.getFirst() as java.lang.Number).floatValue() - (float)sim * ((float)var35 / 96.0F * (float)var30 / 100.0F)) > 2.5
                        || Math.abs((var57.getSecond() as java.lang.Number).floatValue() - (float)sim * ((float)var35 / 96.0F * (float)var30 / 100.0F)) > 2.5)
                     "square cover ${var57.getFirst()}x${var57.getSecond()} px, expected ${qaF(
                        (double)((float)sim * ((float)var35 / 96.0F * (float)var30 / 100.0F))
                     )}"
                     else
                     (
                        if (Math.abs((var59.getFirst() as java.lang.Number).floatValue() - (float)sim * ((float)var35 / 96.0F * (float)var30 / 100.0F)) > 2.5)
                           "round cover ${var59.getFirst()} px, expected ${qaF((double)((float)sim * ((float)var35 / 96.0F * (float)var30 / 100.0F)))}"
                           else
                           (
                              if ((var57.getThird() as java.lang.Number).doubleValue() < 0.82)
                                 "the 'Persegi' cover is round (fill ${qaF((var57.getThird() as java.lang.Number).doubleValue())})"
                                 else
                                 (
                                    if (!((var59.getThird() as java.lang.Number).doubleValue() < 0.62)
                                          && !((var59.getThird() as java.lang.Number).doubleValue() > 0.82))
                                       ""
                                       else
                                       "the 'Lingkaran' cover is not a circle (fill ${qaF((var59.getThird() as java.lang.Number).doubleValue())})"
                                 )
                           )
                     )
               )
               else
               "no cover drawn";
            if (var54.length() > 0) {
               bad++;
               if (badAt.length() == 0) {
                  badAt = "$ci at $var30% $var35 dpi: $var54";
               }
            } else if (var57 != null && var59 != null) {
               worstSquare = Math.min(worstSquare, (var57.getThird() as java.lang.Number).doubleValue());
               bestRound = Math.max(bestRound, (var59.getThird() as java.lang.Number).doubleValue());
               worstRound = if (worstRound == 0.0)
                  (var59.getThird() as java.lang.Number).doubleValue()
                  else
                  Math.min(worstRound, (var59.getThird() as java.lang.Number).doubleValue());
               minGap = Math.min(minGap, (var57.getThird() as java.lang.Number).doubleValue() - (var59.getThird() as java.lang.Number).doubleValue());
            }
         }
      }
   }

   Checks.check$default(
      c,
      "cover shape: Persegi stays a rounded square (fill at least ${qaF(worstSquare)}) and Lingkaran a circle (${qaF(worstRound)}..${qaF(bestRound)}), at the right size, in 5 surfaces x 3 sizes x 2 DPI = $var27 cases (bad $bad: $badAt)",
      bad == 0,
      null,
      4,
      null
   );
   Checks.check$default(
      c, "cover shape: Persegi and Lingkaran differ clearly in every one of them (smallest fill gap ${qaF(minGap)})", minGap > 0.05, null, 4, null
   );
   var var31: Int = 0;
   var var33: java.lang.String = "";

   for (QaScene scene : sizes.keySet()) {
      val var40: QaFrame = qaScene$default(
         IslandConfig.copy$default(
            qaBase,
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
            -1048577,
            255,
            null
         ),
         var38,
         16711935,
         0,
         false,
         false,
         true,
         0,
         0,
         440,
         null
      );
      if (var40 == null || qaCoverStats(var40) != null) {
         var31++;
         if (var33.length() == 0) {
            var33 = var38.name();
         }
      }
   }

   Checks.check$default(c, "cover switch: with 'Sampul' off no surface draws the cover (offenders $var31 $var33)", var31 == 0, null, 4, null);
   val var32: IslandConfig = IslandConfig.copy$default(
      qaBase,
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
      IslandCoverShape.PIRINGAN,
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
      -2049,
      255,
      null
   );
   val var34: Float = qaCoverChecks$lambda$3$turned(
      IslandConfig.copy$default(
         var32,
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
         -4097,
         255,
         null
      ),
      4000L
   );
   val var37: Float = qaCoverChecks$lambda$3$turned(
      IslandConfig.copy$default(
         var32,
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
         1,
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
         -4097,
         255,
         null
      ),
      4000L
   );
   val var39: Float = qaCoverChecks$lambda$3$turned(
      IslandConfig.copy$default(
         var32,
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
         2,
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
         -4097,
         255,
         null
      ),
      4000L
   );
   Checks.check$default(
      c,
      "record: the three speeds turn 72 / 103 / 180 degrees in 4 s in the open music view (${qaF((double)var34)} / ${qaF((double)var37)} / ${qaF((double)var39)})",
      Math.abs(var34 - 72.0F) < 8.0F && Math.abs(var37 - 102.9F) < 8.0F && Math.abs(var39 - 180.0F) < 8.0F,
      null,
      4,
      null
   );
   val var41: Float = qaCoverChecks$lambda$3$turned(qaBase, 2000L);
   val var42: Float = qaCoverChecks$lambda$3$turned(
      IslandConfig.copy$default(
         qaBase,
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
         IslandCoverShape.LINGKARAN,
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
         -2049,
         255,
         null
      ),
      2000L
   );
   Checks.check$default(
      c, "record: it does not turn with the shape set to Persegi or Lingkaran ($var41 / $var42)", var41 == 0.0F && var42 == 0.0F, null, 4, null
   );
   Checks.check$default(
      c,
      "record: it does not turn with the cover off, with motion off, with the app's animations off",
      qaCoverChecks$lambda$3$turned(
               IslandConfig.copy$default(
                  var32,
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
                  -1048577,
                  255,
                  null
               ),
               2000L
            )
            == 0.0F
         && qaCoverChecks$lambda$3$turned(
               IslandConfig.copy$default(
                  var32,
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
                  -1073741825,
                  255,
                  null
               ),
               2000L
            )
            == 0.0F
         && qaCoverChecks$lambda$3$turned(
               IslandConfig.copy$default(
                  var32,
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
                  -1025,
                  255,
                  null
               ),
               2000L
            )
            == 0.0F,
      null,
      4,
      null
   );
   val var43: IslandSim = qaSim$default(var32, 15022389, 0, 0, 0, 0, false, false, false, 500, null);
   IslandSim.hover$default(var43, 0.0F, 1, null);
   var43.runFor(1500L);
   val var44: Float = qaCoverChecks$lambda$3$rate(var43, 1000L);
   var43.getSource().playNow(false);
   var43.getCore().sourceChanged();
   var43.runFor(100L);
   val var45: Float = qaCoverChecks$lambda$3$rate(var43, 1000L);
   var43.getSource().playNow(true);
   var43.getCore().sourceChanged();
   var43.runFor(100L);
   val var47: Float = qaCoverChecks$lambda$3$rate(var43, 1000L);
   var43.getCore()
      .setConfig(
         IslandConfig.copy$default(
            var32,
            false,
            null,
            false,
            false,
            0,
            false,
            false,
            false,
            IslandThemeMode.TERANG,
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
            -257,
            255,
            null
         )
      );
   val var51: Float = qaCoverChecks$lambda$3$rate(var43, 1000L);
   var43.getCore()
      .setConfig(
         IslandConfig.copy$default(
            var32,
            false,
            null,
            false,
            false,
            0,
            false,
            false,
            false,
            IslandThemeMode.TERANG,
            false,
            false,
            IslandCoverShape.BULAT,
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
            -2305,
            255,
            null
         )
      );
   val var55: Float = qaCoverChecks$lambda$3$rate(var43, 1000L);
   var43.getCore().setConfig(var32);
   val var56: Float = qaCoverChecks$lambda$3$rate(var43, 1000L);
   dispose(var43);
   Checks.check$default(
      c,
      "record: it turns while playing (${qaF((double)var44)}), stops on pause (${qaF((double)var45)}), goes on on resume (${qaF((double)var47)}), keeps turning after a theme change (${qaF(
         (double)var51
      )}), stops for another shape (${qaF((double)var55)}) and turns again (${qaF((double)var56)})",
      15.0F <= var44
         && var44 <= 40.0F
         && var45 == 0.0F
         && 15.0F <= var47
         && var47 <= 40.0F
         && 15.0F <= var51
         && var51 <= 40.0F
         && var55 == 0.0F
         && 15.0F <= var56
         && var56 <= 40.0F,
      null,
      4,
      null
   );
}

private fun qaOptionChecks(c: Checks) {
   val b: IslandConfig = qaBase;
   val cover: java.util.Set = SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.MUSIC, QaScene.LYRICS, QaScene.SONG_TOAST});
   val var17: java.util.Set = SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.MUSIC, QaScene.LYRICS});
   val var18: java.util.List = CollectionsKt.listOf(
      new QaOpt[]{
         new QaOpt(
            "Tema: Terang",
            b,
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.TERANG,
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
               -257,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Tema: Warna sampul",
            b,
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.SAMPUL,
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
               -257,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Tema: Ikuti aplikasi (aplikasi terang atau gelap)",
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.SISTEM,
               true,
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
               -769,
               255,
               null
            ),
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.SISTEM,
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
               -769,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Aksen: Sampul",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandAccent.SAMPUL,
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
               -536870913,
               255,
               null
            ),
            var17,
            SetsKt.setOf(new QaScene[]{QaScene.TOAST, QaScene.SONG_TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Aksen: Merah muda",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandAccent.MERAH_MUDA,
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
               -536870913,
               255,
               null
            ),
            var17,
            SetsKt.setOf(new QaScene[]{QaScene.TOAST, QaScene.SONG_TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Aksen: Biru",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandAccent.BIRU,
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
               -536870913,
               255,
               null
            ),
            var17,
            SetsKt.setOf(new QaScene[]{QaScene.TOAST, QaScene.SONG_TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Bentuk sampul: Lingkaran",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandCoverShape.LINGKARAN,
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
               -2049,
               255,
               null
            ),
            cover,
            SetsKt.setOf(new QaScene[]{QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Bentuk sampul: Piringan",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandCoverShape.PIRINGAN,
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
               -2049,
               255,
               null
            ),
            cover,
            SetsKt.setOf(new QaScene[]{QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Ukuran 140%",
            b,
            IslandConfig.copy$default(
               b,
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
               140,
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
               -8193,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Ukuran 70%",
            b,
            IslandConfig.copy$default(
               b,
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
               70,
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
               -8193,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Ukuran: preset Besar",
            b,
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               2,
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
               -17,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Kepekatan 80%",
            b,
            IslandConfig.copy$default(
               b,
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
               80,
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
               -65537,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Lengkung sudut: Lembut",
            b,
            IslandConfig.copy$default(
               b,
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
               -32769,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Lengkung sudut: Sedang",
            b,
            IslandConfig.copy$default(
               b,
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
               1,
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
               -32769,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Jarak dari atas (mengambang)",
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               true,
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
               -9,
               255,
               null
            ),
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               true,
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
               24,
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
               -16393,
               255,
               null
            ),
            qaAll,
            null,
            false,
            0,
            112,
            null
         ),
         new QaOpt(
            "Jarak dari atas (menempel: tidak berpengaruh)",
            b,
            IslandConfig.copy$default(
               b,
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
               24,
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
               -16385,
               255,
               null
            ),
            SetsKt.emptySet(),
            qaAll,
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Lengkung sudut (mengambang: tidak berpengaruh)",
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               true,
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
               -9,
               255,
               null
            ),
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               true,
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
               -32777,
               255,
               null
            ),
            SetsKt.emptySet(),
            qaAll,
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Sampul",
            b,
            IslandConfig.copy$default(
               b,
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
               -1048577,
               255,
               null
            ),
            cover,
            SetsKt.setOf(new QaScene[]{QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Nama artis",
            b,
            IslandConfig.copy$default(
               b,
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
               -2097153,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.MUSIC, QaScene.LYRICS, QaScene.SONG_TOAST}),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Nama artis (pil satu baris tanpa lirik)",
            b,
            IslandConfig.copy$default(
               b,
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
               -2097153,
               255,
               null
            ),
            SetsKt.setOf(QaScene.LINE),
            SetsKt.emptySet(),
            false,
            0,
            64,
            null
         ),
         new QaOpt(
            "Isi: Baris lirik",
            b,
            IslandConfig.copy$default(
               b,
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
               -8388609,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.LINE, QaScene.MUSIC}),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LYRICS, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Tombol hati",
            b,
            IslandConfig.copy$default(
               b,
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
               -16777217,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.MUSIC, QaScene.LYRICS}),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Titik halaman",
            b,
            IslandConfig.copy$default(
               b,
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
               -67108865,
               255,
               null
            ),
            SetsKt.setOf(QaScene.MUSIC),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.LYRICS, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Bilah progres",
            b,
            IslandConfig.copy$default(
               b,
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
               -4194305,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.MUSIC, QaScene.LYRICS}),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Isi: Equalizer",
            b,
            IslandConfig.copy$default(
               b,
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
               -33554433,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.MUSIC}),
            SetsKt.setOf(new QaScene[]{QaScene.LINE, QaScene.LYRICS, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Gaya equalizer: Gelombang",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandBarsStyle.GELOMBANG,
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
               -134217729,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.MUSIC}),
            SetsKt.setOf(new QaScene[]{QaScene.LINE, QaScene.LYRICS, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Gaya equalizer: Mati (tingkat Seimbang, batang bergerak)",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandBarsStyle.MATI,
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
               -134217729,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.MUSIC}),
            SetsKt.setOf(new QaScene[]{QaScene.LINE, QaScene.LYRICS, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            1,
            32,
            null
         ),
         new QaOpt(
            "Gaya progres: Tebal",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandProgressStyle.TEBAL,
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
               -268435457,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.MUSIC, QaScene.LYRICS}),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         ),
         new QaOpt(
            "Gaya progres: Titik",
            b,
            IslandConfig.copy$default(
               b,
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
               IslandProgressStyle.TITIK,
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
               -268435457,
               255,
               null
            ),
            SetsKt.setOf(new QaScene[]{QaScene.MUSIC, QaScene.LYRICS}),
            SetsKt.setOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.TOAST, QaScene.VOLUME, QaScene.MENU}),
            false,
            0,
            96,
            null
         )
      }
   );
   val var19: HashMap = new HashMap();
   var missing: Int = 0;

   for (QaScene scene : QaScene.getEntries()) {
      val x: QaFrame = qaOptionChecks$frame$default(var19, b, problems, true, 0, 16, null);
      val p: QaFrame = qaScene$default(b, problems, 15022389, 0, false, false, false, 0, 0, 504, null);
      if (x == null || p == null || qaDiff$default(x, p, 0, 4, null) != 0) {
         missing++;
      }
   }

   Checks.check$default(
      c,
      "options: all 8 surfaces are reached and drawn the same way twice (unstable $missing), so a picture difference below means the option",
      missing == 0,
      null,
      4,
      null
   );
   var var45: Int = 0;
   missing = 0;
   var var47: Int = 0;
   val var48: ArrayList = new ArrayList();

   for (QaOpt o : opts) {
      for (QaScene scenex : QaScene.getEntries()) {
         val x: QaFrame = qaOptionChecks$frame(var19, var51.getA(), scenex, var51.getLyrics(), var51.getPerf());
         val y: QaFrame = qaOptionChecks$frame(var19, var51.getB(), scenex, var51.getLyrics(), var51.getPerf());
         if (x != null && y != null) {
            val d: Int = qaDiff$default(x, y, 0, 4, null);
            if (var51.getOn().contains(scenex)) {
               var45++;
               if (d < 8) {
                  missing++;
                  var48.add("${var51.getName()} @ $scenex: no effect ($d px)");
               }
            } else if (var51.getOff().contains(scenex)) {
               var45++;
               if (d != 0) {
                  var47++;
                  var48.add("${var51.getName()} @ $scenex: changes the picture ($d px) but is not meant to");
               }
            }
         } else {
            var48.add("${var51.getName()} @ $scenex: the surface was not reached");
         }
      }
   }

   System.out.println("options: ${var18.size()} options x 8 surfaces, $var45 cells checked");

   for (java.lang.String p : CollectionsKt.take(problems, 40)) {
      System.out.println("   $var52");
   }

   Checks.check$default(
      c,
      "options: ${var18.size()} options x 8 surfaces = $var45 cells: each option changes the picture in every surface it belongs to ($missing without effect) and in none of the others ($var47 leaks)",
      var48.isEmpty(),
      null,
      4,
      null
   );
}

private fun qaAnimChecks(c: Checks) {
   val `$this$map$iv`: java.lang.Iterable = (new IntRange(0, 3)) as java.lang.Iterable;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));
   val var7: java.util.Iterator = `$this$map$iv`.iterator();

   while (var7.hasNext()) {
      `destination$iv$iv`.add(qaAnimChecks$settleMs((var7 as IntIterator).nextInt()));
   }

   Checks.check$default(
      c,
      "motion: opening the island takes ${(`destination$iv$iv` as java.util.List).get(0)} / ${(`destination$iv$iv` as java.util.List).get(1)} / ${(`destination$iv$iv` as java.util.List)
         .get(2)} / ${(`destination$iv$iv` as java.util.List).get(3)} ms to settle for Mati / Halus / Normal / Cepat (Mati jumps, then Cepat < Normal < Halus)",
      ((`destination$iv$iv` as java.util.List).get(0) as java.lang.Number).longValue()
            < ((`destination$iv$iv` as java.util.List).get(3) as java.lang.Number).longValue()
         && ((`destination$iv$iv` as java.util.List).get(3) as java.lang.Number).longValue()
            < ((`destination$iv$iv` as java.util.List).get(2) as java.lang.Number).longValue()
         && ((`destination$iv$iv` as java.util.List).get(2) as java.lang.Number).longValue()
            < ((`destination$iv$iv` as java.util.List).get(1) as java.lang.Number).longValue(),
      null,
      4,
      null
   );
}

private fun qaLiveChecks(c: Checks) {
   val b: IslandConfig = qaBase;
   val changes: java.util.List = CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to(
            "theme Terang",
            IslandConfig.copy$default(
               qaBase,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.TERANG,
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
               -257,
               255,
               null
            )
         ),
         TuplesKt.to(
            "theme Warna sampul",
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.SAMPUL,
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
               -257,
               255,
               null
            )
         ),
         TuplesKt.to(
            "theme Ikuti aplikasi (terang)",
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.SISTEM,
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
               -769,
               255,
               null
            )
         ),
         TuplesKt.to(
            "aksen Biru",
            IslandConfig.copy$default(
               b,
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
               IslandAccent.BIRU,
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
               -536870913,
               255,
               null
            )
         ),
         TuplesKt.to(
            "aksen Sampul",
            IslandConfig.copy$default(
               b,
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
               IslandAccent.SAMPUL,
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
               -536870913,
               255,
               null
            )
         ),
         TuplesKt.to(
            "sampul Lingkaran",
            IslandConfig.copy$default(
               b,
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
               IslandCoverShape.LINGKARAN,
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
               -2049,
               255,
               null
            )
         ),
         TuplesKt.to(
            "sampul Piringan",
            IslandConfig.copy$default(
               b,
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
               IslandCoverShape.PIRINGAN,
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
               -2049,
               255,
               null
            )
         ),
         TuplesKt.to(
            "ukuran 130%",
            IslandConfig.copy$default(
               b,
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
               130,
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
               -8193,
               255,
               null
            )
         ),
         TuplesKt.to(
            "ukuran 75%",
            IslandConfig.copy$default(
               b,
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
               75,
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
               -8193,
               255,
               null
            )
         ),
         TuplesKt.to(
            "kepekatan 80%",
            IslandConfig.copy$default(
               b,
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
               80,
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
               -65537,
               255,
               null
            )
         ),
         TuplesKt.to(
            "lengkung Lembut",
            IslandConfig.copy$default(
               b,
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
               -32769,
               255,
               null
            )
         ),
         TuplesKt.to(
            "tanpa sampul",
            IslandConfig.copy$default(
               b,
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
               -1048577,
               255,
               null
            )
         ),
         TuplesKt.to(
            "tanpa bilah progres",
            IslandConfig.copy$default(
               b,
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
               -4194305,
               255,
               null
            )
         ),
         TuplesKt.to(
            "gaya progres Titik",
            IslandConfig.copy$default(
               b,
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
               IslandProgressStyle.TITIK,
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
               -268435457,
               255,
               null
            )
         ),
         TuplesKt.to(
            "mengambang",
            IslandConfig.copy$default(
               b,
               false,
               null,
               false,
               true,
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
               12,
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
               -16393,
               255,
               null
            )
         )
      }
   );
   var var17: Int = 0;
   val bad: ArrayList = new ArrayList();

   for (QaScene scene : CollectionsKt.listOf(new QaScene[]{QaScene.COMPACT, QaScene.LINE, QaScene.MUSIC, QaScene.LYRICS})) {
      for (Pair cfgCustom : changes) {
         val cfgReset: java.lang.String = cfgCustom.component1() as java.lang.String;
         val sim: IslandConfig = cfgCustom.component2() as IslandConfig;
         val before: IslandConfig = if (var22 === QaScene.LINE)
            IslandConfig.copy$default(
               b,
               false,
               IslandStyle.SATU_BARIS,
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
               -3,
               255,
               null
            )
            else
            b;
         val live: IslandConfig = if (var22 === QaScene.LINE)
            IslandConfig.copy$default(
               sim,
               false,
               IslandStyle.SATU_BARIS,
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
               -3,
               255,
               null
            )
            else
            sim;
         val fresh: IslandSim = qaSim$default(before, 15022389, 0, 0, 0, 0, false, false, false, 380, null);
         qaReach(fresh, var22);
         fresh.getCore().setConfig(live);
         if (var22 === QaScene.MUSIC || var22 === QaScene.LYRICS) {
            fresh.hover(if (live.getFloating()) 25.0F + (float)live.getTopOffsetDp() else 10.0F);
         }

         fresh.runFor(1800L);
         fresh.getCore().forceFrame();
         fresh.runFor(40L);
         val livex: QaFrame = qaFrame(fresh);
         dispose(fresh);
         val freshx: QaFrame = qaScene$default(live, var22, 15022389, 0, false, false, false, 0, 0, 472, null);
         var17++;
         if (freshx == null) {
            bad.add("$var22 / $cfgReset: the fresh island did not reach the scene");
         } else if (livex.getSurface() != var22.getSurface()) {
            bad.add("$var22 / $cfgReset: the live island is in ${livex.getSurface()} afterwards");
         } else {
            val d: Int = qaDiff$default(livex, freshx, 0, 4, null);
            if (d > 20) {
               bad.add("$var22 / $cfgReset: the live picture differs from a fresh island in $d px");
            }
         }
      }
   }

   for (java.lang.String p : CollectionsKt.take(bad, 20)) {
      System.out.println("   $var23");
   }

   Checks.check$default(
      c,
      "live: $var17 changes of a setting while the island is showing (4 surfaces x ${changes.size()} settings) repaint at once and end in the same picture as a fresh island of the new settings (bad ${bad.size()})",
      bad.isEmpty(),
      null,
      4,
      null
   );
   var simx: IslandSim = qaSim$default(b, 15022389, 0, 0, 0, 0, false, false, false, 380, null);
   qaReach(simx, QaScene.LYRICS);
   var var27: Int = qaLiveChecks$lambda$0$washPx(simx);
   simx.getCore()
      .setConfig(
         IslandConfig.copy$default(
            b,
            false,
            null,
            false,
            false,
            0,
            false,
            false,
            false,
            IslandThemeMode.TERANG,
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
            -257,
            255,
            null
         )
      );
   simx.runFor(900L);
   simx.getCore().forceFrame();
   simx.runFor(40L);
   var var30: Int = qaLiveChecks$lambda$0$washPx(simx);
   val var33: Function1 = IslandQaTestsKt::qaLiveChecks$lambda$0$0;
   Checks.check$default(
      c,
      "live: the lyrics wash turns light with the theme at once (${UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(var27), 16)} -> ${UStringsKt.toString-V7xB4Y4(
         UInt.constructor-impl(var30), 16
      )})",
      (var33.invoke(var27) as java.lang.Number).doubleValue() < 70.0 && (var33.invoke(var30) as java.lang.Number).doubleValue() > 200.0,
      null,
      4,
      null
   );
   simx.getCore().setConfig(b);
   simx.runFor(900L);
   simx.getCore().forceFrame();
   simx.runFor(40L);
   Checks.check$default(
      c,
      "live: and dark again with the theme (${UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(qaLiveChecks$lambda$0$washPx(simx)), 16)})",
      (var33.invoke(qaLiveChecks$lambda$0$washPx(simx)) as java.lang.Number).doubleValue() < 70.0,
      null,
      4,
      null
   );
   dispose(simx);
   simx = qaSim$default(
      IslandConfig.copy$default(
         b,
         false,
         null,
         false,
         false,
         0,
         false,
         false,
         false,
         IslandThemeMode.SISTEM,
         true,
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
         -769,
         255,
         null
      ),
      15022389,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      380,
      null
   );
   qaReach(simx, QaScene.MUSIC);
   var27 = qaLiveChecks$lambda$1$mid(simx);
   simx.getCore()
      .setConfig(
         IslandConfig.copy$default(
            b,
            false,
            null,
            false,
            false,
            0,
            false,
            false,
            false,
            IslandThemeMode.SISTEM,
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
            -769,
            255,
            null
         )
      );
   simx.runFor(900L);
   simx.getCore().forceFrame();
   simx.runFor(40L);
   var30 = qaLiveChecks$lambda$1$mid(simx);
   simx.getCore()
      .setConfig(
         IslandConfig.copy$default(
            b,
            false,
            null,
            false,
            false,
            0,
            false,
            false,
            false,
            IslandThemeMode.SISTEM,
            true,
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
            -769,
            255,
            null
         )
      );
   simx.runFor(900L);
   simx.getCore().forceFrame();
   simx.runFor(40L);
   val var34: Int = qaLiveChecks$lambda$1$mid(simx);
   val var10001: java.lang.String = Integer.toString(var27, CharsKt.checkRadix(16));
   val var10002: java.lang.String = Integer.toString(var30, CharsKt.checkRadix(16));
   val var10003: java.lang.String = Integer.toString(var34, CharsKt.checkRadix(16));
   Checks.check$default(
      c,
      "follow: the island follows the app's theme live, light and back ($var10001 -> $var10002 -> $var10003)",
      (var27 shr 16 and 255) < 64 && (var30 shr 16 and 255) > 192 && (var34 shr 16 and 255) < 64,
      null,
      4,
      null
   );
   dispose(simx);
   val var26: Settings = new Settings(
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
      "TERANG",
      "PIRINGAN",
      0,
      125,
      0,
      0,
      85,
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
      "TEBAL",
      "BIRU",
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
      871976959,
      1023,
      null
   );
   val var29: Settings = IslandSettingsKt.resetIslandSettings(var26);
   val var32: IslandConfig = IslandConfig.copy$default(
      IslandSettingsMap.INSTANCE.configOf(var26),
      true,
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
      -194,
      255,
      null
   );
   val var35: IslandConfig = IslandConfig.copy$default(
      IslandSettingsMap.INSTANCE.configOf(var29),
      true,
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
      -194,
      255,
      null
   );
   val simxx: IslandSim = qaSim$default(var32, 15022389, 0, 0, 0, 0, false, false, false, 380, null);
   qaReach(simxx, QaScene.MUSIC);
   val var37: QaFrame = qaFrame(simxx);
   simxx.getCore().setConfig(var35);
   simxx.runFor(900L);
   IslandSim.hover$default(simxx, 0.0F, 1, null);
   simxx.runFor(900L);
   simxx.getCore().forceFrame();
   simxx.runFor(40L);
   val var38: QaFrame = qaFrame(simxx);
   dispose(simxx);
   val var39: QaFrame = qaScene$default(var35, QaScene.MUSIC, null, 0, false, false, false, 0, 0, 476, null);
   Checks.check$default(
      c,
      "reset: 'Atur ulang' while the island is open repaints it as a fresh default island (differs from the custom one in ${qaDiff$default(
         var37, var38, 0, 4, null
      )} px, from a fresh default in ${if (var39 == null) -1 else qaDiff$default(var38, var39, 0, 4, null)} px)",
      var39 != null && qaDiff$default(var37, var38, 0, 4, null) > 500 && qaDiff$default(var38, var39, 0, 4, null) <= 20,
      null,
      4,
      null
   );
}

private fun qaGeometryChecks(c: Checks) {
   val b: IslandConfig = qaBase;
   var cases: Int = 0;
   val bad: ArrayList = new ArrayList();
   var worstEdge: Int = 0;
   val var5: java.util.Iterator = CollectionsKt.listOf(new Integer[]{70, 85, 100, 115, 140}).iterator();

   while (var5.hasNext()) {
      val var37: Int = (var5.next() as java.lang.Number).intValue();
      val odd: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 120, 144, 192}).iterator();

      while (odd.hasNext()) {
         val var50: Int = (odd.next() as java.lang.Number).intValue();

         for (QaScene scene : QaScene.getEntries()) {
            val f30: IslandConfig = IslandConfig.copy$default(
               b,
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
               var37,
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
               -8193,
               255,
               null
            );
            val d30: IslandSim = qaSim$default(
               if (f0 === QaScene.LINE)
                  IslandConfig.copy$default(
                     f30,
                     false,
                     IslandStyle.SATU_BARIS,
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
                     -3,
                     255,
                     null
                  )
                  else
                  f30,
               15022389,
               var50,
               2,
               1400,
               0,
               false,
               false,
               false,
               480,
               null
            );
            qaReach(d30, f0);
            cases++;
            val tag: java.lang.String = "$f0 $var37% $var50 dpi";
            if (d30.getCore().getModel().getSurface() === f0.getSurface() && d30.getSink().getVisible()) {
               val text: QaFrame = qaFrame(d30);
               val var10000: BoxPx = d30.getSink().getLastBox();
               val `$this$getOrPut$iv`: MonitorPx = d30.getMonitor();
               val a: Float = d30.getCore().getUi().getLineWidthDp();
               val s: Float = d30.getScale();
               dispose(d30);
               if (var10000.getX() < 0
                  || var10000.getY() < 0
                  || var10000.getX() + var10000.getW() > `$this$getOrPut$iv`.getWidth()
                  || var10000.getY() + var10000.getH() > `$this$getOrPut$iv`.getHeight()) {
                  bad.add("$tag: the window box $var10000 is outside the screen ${`$this$getOrPut$iv`.getWidth()}x${`$this$getOrPut$iv`.getHeight()}");
               }

               val edge: Pair = IslandPlacement.INSTANCE.boxSize(f0.getSurface(), s, false);
               val first: Int = (edge.component1() as java.lang.Number).intValue();
               val last: Int = (edge.component2() as java.lang.Number).intValue();
               if (text.getW() != first || text.getH() != last) {
                  bad.add("$tag: the window box is ${text.getW()}x${text.getH()}, the class box is $firstx$last");
               }

               var x: Int = 0;
               var y: Int = 0;

               for (int tw = f.getH(); y < tw; y++) {
                  x = Math.max(Math.max(x, text.alpha(0, y)), text.alpha(text.getW() - 1, y));
               }

               y = 0;

               for (int var118 = f.getW(); y < var118; y++) {
                  x = Math.max(x, text.alpha(y, text.getH() - 1));
               }

               worstEdge = Math.max(worstEdge, x);
               if (x > 6) {
                  bad.add("$tag: the picture reaches the edge of its window (alpha $x): something is cut");
               }

               y = IslandMetrics.INSTANCE.restHeightPx(f0.getSurface(), s);
               val var119: Int = IslandMetrics.INSTANCE.restWidthPx(f0.getSurface(), a, s);
               val xx: Int = y / 2;
               var firstx: Int = -1;
               var lastx: Int = -1;
               var measured: Int = 0;

               for (int left = f.getW(); x < left; x++) {
                  if (text.alpha(measured, xx) >= 250) {
                     if (firstx < 0) {
                        firstx = measured;
                     }

                     lastx = measured;
                  }
               }

               measured = if (firstx < 0) 0 else lastx - firstx + 1;
               if (Math.abs((if (firstx < 0) 0 else lastx - firstx + 1) - var119) > 3 + var119 / 100) {
                  bad.add("$tag: the shape is $measured px wide, it should be $var119");
               }

               if (firstx >= 0) {
                  val right: Int = text.getW() - 1 - lastx;
                  if (Math.abs(firstx - right) > 2) {
                     bad.add("$tag: the shape is not centred in its window ($firstx px left, $right px right)");
                  }
               }
            } else {
               bad.add("$tag: the surface was not reached");
            }
         }
      }
   }

   for (java.lang.String p : CollectionsKt.take(bad, 20)) {
      System.out.println("   $var38");
   }

   Checks.check$default(
      c,
      "geometry: 8 surfaces x 5 sizes (70..140) x 4 DPI (96..192) = $cases cases: inside the screen, the class box, nothing cut (worst edge alpha $worstEdge), the right width, centred (bad ${bad.size()})",
      bad.isEmpty(),
      null,
      4,
      null
   );
   var var39: Int = 0;
   var var43: ArrayList = new ArrayList();
   val var56: java.util.Iterator = CollectionsKt.listOf(new Integer[]{70, 100, 140}).iterator();

   while (var56.hasNext()) {
      val var52: Int = (var56.next() as java.lang.Number).intValue();
      val var63: HashMap = new HashMap();

      for (QaScene scenex : QaScene.getEntries()) {
         val var79: IslandSim = qaSim$default(
            if (scenex === QaScene.LINE)
               IslandConfig.copy$default(
                  b,
                  false,
                  IslandStyle.SATU_BARIS,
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
                  var52,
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
                  -8195,
                  255,
                  null
               )
               else
               IslandConfig.copy$default(
                  b,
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
                  var52,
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
                  -8193,
                  255,
                  null
               ),
            15022389,
            144,
            2,
            0,
            0,
            false,
            false,
            false,
            496,
            null
         );
         qaReach(var79, scenex);
         val var88: BoxPx = var79.getSink().getLastBox();
         dispose(var79);
         if (var88 != null) {
            val var90: IslandMetrics.BoxClass = IslandMetrics.INSTANCE.boxClass(scenex.getSurface());
            val var93: java.util.Map = var63;
            val var98: Any = var63.get(var90);
            val var125: Any;
            if (var98 == null) {
               var93.put(var90, var88);
               var125 = var88;
            } else {
               var125 = var98;
            }

            val var106: BoxPx = var125 as BoxPx;
            var39++;
            if (var106.getW() != var88.getW() || var106.getH() != var88.getH() || var106.getX() != var88.getX() || var106.getY() != var88.getY()) {
               var43.add("$var52%: $scenex has $var88, the class ${var90.name()} has $var106");
            }
         }
      }
   }

   val var10002: Int = var43.size();
   var var10003: java.lang.String = CollectionsKt.firstOrNull(var43) as java.lang.String;
   if (var10003 == null) {
      var10003 = "";
   }

   Checks.check$default(
      c,
      "box rule: at 70, 100 and 140 percent every surface of a class has the very same window box, position and size ($var39 surfaces, odd $var10002 $var10003)",
      var43.isEmpty(),
      null,
      4,
      null
   );
   val oddx: ArrayList = new ArrayList();
   var var53: java.util.Iterator = CollectionsKt.listOf(new Integer[]{70, 100, 140}).iterator();

   while (var53.hasNext()) {
      val var45: Int = (var53.next() as java.lang.Number).intValue();

      for (QaScene scenexx : CollectionsKt.listOf(new QaScene[]{QaScene.COMPACT, QaScene.MUSIC, QaScene.MENU})) {
         val var69: ArrayList = new ArrayList();
         val var80: java.util.Iterator = CollectionsKt.listOf(new Integer[]{0, 1, 2}).iterator();

         while (var80.hasNext()) {
            val var126: QaFrame = qaScene$default(
               IslandConfig.copy$default(
                  b,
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
                  var45,
                  0,
                  (var80.next() as java.lang.Number).intValue(),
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
                  -40961,
                  255,
                  null
               ),
               scenexx,
               15022389,
               96,
               false,
               false,
               false,
               0,
               0,
               496,
               null
            );
            if (var126 != null) {
               var69.add(
                  qaGeometryChecks$lambda$1$runWidth(var126, 0)
                     - qaGeometryChecks$lambda$1$runWidth(var126, IslandMetrics.INSTANCE.restHeightPx(scenexx.getSurface(), (float)var45 / 100.0F) / 2)
               );
            }
         }

         if (var69.size() != 3
            || (var69.get(0) as java.lang.Number).intValue() >= (var69.get(1) as java.lang.Number).intValue()
            || (var69.get(1) as java.lang.Number).intValue() >= (var69.get(2) as java.lang.Number).intValue()) {
            oddx.add("$scenexx $var45%: the extra width at the top edge is $var69, it should grow with Lembut < Sedang < Kuat");
         }
      }
   }

   var var10001: Int = oddx.size();
   var var128: java.lang.String = CollectionsKt.firstOrNull(oddx) as java.lang.String;
   if (var128 == null) {
      var128 = "";
   }

   Checks.check$default(
      c,
      "flare: at 70, 100 and 140 percent the notch widens at the top edge more with each step Lembut < Sedang < Kuat (odd $var10001 $var128)",
      oddx.isEmpty(),
      null,
      4,
      null
   );
   val oddxx: ArrayList = new ArrayList();
   var53 = CollectionsKt.listOf(new Integer[]{70, 100, 140}).iterator();

   while (var53.hasNext()) {
      val var47: Int = (var53.next() as java.lang.Number).intValue();
      val scalex: Float = var47 / 100.0F;
      val var65: Int = qaGeometryChecks$lambda$2$topRow(
         IslandConfig.copy$default(
            b,
            false,
            null,
            false,
            true,
            0,
            false,
            false,
            false,
            null,
            false,
            false,
            null,
            0,
            var47,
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
            -24585,
            255,
            null
         )
      );
      val var70: Int = qaGeometryChecks$lambda$2$topRow(
         IslandConfig.copy$default(
            b,
            false,
            null,
            false,
            true,
            0,
            false,
            false,
            false,
            null,
            false,
            false,
            null,
            0,
            var47,
            30,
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
            -24585,
            255,
            null
         )
      );
      val var76: Int = qaGeometryChecks$lambda$2$topRow(
         IslandConfig.copy$default(
            b,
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
            var47,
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
            -24577,
            255,
            null
         )
      );
      val var81: Int = qaGeometryChecks$lambda$2$topRow(
         IslandConfig.copy$default(
            b,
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
            var47,
            30,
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
            -24577,
            255,
            null
         )
      );
      if (Math.abs((float)(var70 - var65) - (float)30 * scalex) > 2.5F) {
         oddxx.add("$var47%: floating moved ${var70 - var65} px for 30 dp (${(float)30 * scalex} expected)");
      }

      if (var76 != var81 || var76 != 0) {
         oddxx.add("$var47%: docked is at $var76 / $var81 (it must stay at the top whatever the distance)");
      }
   }

   var10001 = oddxx.size();
   var var129: java.lang.String = CollectionsKt.firstOrNull(oddxx) as java.lang.String;
   if (var129 == null) {
      var129 = "";
   }

   Checks.check$default(
      c,
      "top offset: in the floating style 'Jarak dari atas' moves the island by that many dp at 70, 100 and 140 percent; the docked style never moves (odd $var10001 $var129)",
      oddxx.isEmpty(),
      null,
      4,
      null
   );
   val var42: java.lang.String = "Dan di antara lampu-lampu kecil yang menunggu di jendela setiap rumah yang pernah kita singgahi sebelum pagi akan tiba menemukan kita utuh kembali";
   val var55: java.util.List = CollectionsKt.listOf(
      new java.lang.String[]{
         "هذا سطر تجريبي قصير جدا",
         "نكتب كلمات من نسج الخيال والأحلام التي لا تنتهي أبدا في ليالي الشتاء الطويلة",
         "ونعد النجوم واحدة واحدة",
         "والريح تحمل الأخبار من بعيد"
      }
   );
   var43 = new ArrayList();
   val var66: java.util.Iterator = CollectionsKt.listOf(new Integer[]{70, 100, 140}).iterator();

   while (var66.hasNext()) {
      val pctx: Int = (var66.next() as java.lang.Number).intValue();
      val var77: java.util.List = qaGeometryChecks$lambda$3$lines(CollectionsKt.listOf(new java.lang.String[]{"Satu", "Dua pelan", "Tiga", "Empat"}));

      for (Pair var83 : CollectionsKt.listOf(
         new Pair[]{
            TuplesKt.to("long", qaGeometryChecks$lambda$3$lines(CollectionsKt.listOf(new java.lang.String[]{"Satu", long, long, long}))),
            TuplesKt.to("rtl", qaGeometryChecks$lambda$3$lines(rtl))
         }
      )) {
         val var87: java.lang.String = var83.component1() as java.lang.String;
         val var89: java.util.List = var83.component2() as java.util.List;

         for (QaScene scenexx : CollectionsKt.listOf(new QaScene[]{QaScene.LYRICS, QaScene.LINE, QaScene.MUSIC})) {
            val var95: QaFrame = qaGeometryChecks$lambda$3$shot(scenexx, b, pctx, var89);
            val var97: QaFrame = qaGeometryChecks$lambda$3$shot(scenexx, b, pctx, var77);
            if (var95 != null && var97 != null) {
               var var99: Int = 0;
               var var102: Int = 0;

               for (int var107 = a.getH(); y < var107; y++) {
                  var99 = Math.max(Math.max(var99, var95.alpha(0, var102)), var95.alpha(var95.getW() - 1, var102));
               }

               var102 = 0;

               for (int var108 = a.getW(); y < var108; y++) {
                  var99 = Math.max(var99, var95.alpha(var102, var95.getH() - 1));
               }

               if (var99 > 6) {
                  var43.add("$var87 $scenexx $pctx%: leaks to the window edge ($var99)");
               }

               if (var95.getW() != var97.getW() || var95.getH() != var97.getH()) {
                  var43.add("$var87 $scenexx $pctx%: the long line changed the window box");
               }

               if (scenexx === QaScene.LYRICS && var95.getW() == var97.getW()) {
                  val var104: Float = pctx / 100.0F;
                  val var109: Int = (var95.getW() - IslandMetrics.INSTANCE.restWidthPx(IslandSurface.LYRICS, 0.0F, (float)pctx / 100.0F)) / 2;
                  var var112: Int = 0;
                  var yx: Int = 0;

                  for (int var120 = a.getH(); yx < var120; yx++) {
                     var var121: Int = var109;

                     for (int var122 = shapeLeft + (int)(286 * sc); x < var122; x++) {
                        if (var95.at(var121, yx) != var97.at(var121, yx)) {
                           var112++;
                        }
                     }
                  }

                  if (var112 > 0) {
                     var43.add("$var87 LYRICS $pctx%: the lyric text leaks into the left column ($var112 px)");
                  }
               }

               if (scenexx === QaScene.LINE) {
                  var102 = -1;
                  var var110: Int = -1;
                  var var113: Int = 0;

                  for (int var117 = a.getW(); x < var117; x++) {
                     if (var95.alpha(var113, (int)((float)(18 * pctx) / 100.0F)) >= 250) {
                        if (var102 < 0) {
                           var102 = var113;
                        }

                        var110 = var113;
                     }
                  }

                  if (var110 - var102 + 1 > 440.0F * pctx / 100.0F + 4) {
                     var43.add("$var87 LINE $pctx%: the capsule is ${var110 - var102 + 1} px, the most is ${440.0F * (float)pctx / 100.0F}");
                  }
               }
            } else {
               var43.add("$var87 $scenexx $pctx%: not reached");
            }
         }
      }
   }

   for (java.lang.String p : CollectionsKt.take(odd, 10)) {
      System.out.println("   $var62");
   }

   Checks.check$default(
      c,
      "lyrics: very long lines and right-to-left lines at 70, 100 and 140 percent change no window box, reach no window edge, stay out of the left column and keep the capsule under its largest width (odd ${var43.size()})",
      var43.isEmpty(),
      null,
      4,
      null
   );
}

private fun qaLifecycleChecks(c: Checks) {
   val b: IslandConfig = IslandConfig.copy$default(
      qaBase,
      false,
      null,
      false,
      false,
      0,
      false,
      true,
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
      -65,
      255,
      null
   );
   var odd: IslandSim = qaSim$default(b, 15022389, 0, 1, 0, 0, false, false, false, 500, null);
   IslandSim.hover$default(odd, 0.0F, 1, null);
   odd.runFor(600L);
   odd.getCore().getModel().bodyClick();
   odd.getCore().forceFrame();
   odd.runFor(1000L);
   var steps: Boolean = odd.getCore().getModel().getPinned()
      && odd.getCore().getModel().getExpanded()
      && odd.getCore().getModel().getSurface() === IslandSurface.MUSIC;
   odd.getCore().setAppActive(true);
   odd.runFor(1000L);
   var seed: Boolean = odd.getCore().getModel().getSurface() === IslandSurface.NONE && !odd.getSink().getVisible();
   odd.getCore().showToast(IslandToastKind.DOWNLOAD, "Diunduh: x");
   odd.getCore().wheel(1);
   odd.runFor(400L);
   var p: Boolean = !odd.getSink().getVisible();
   odd.getCore().setAppActive(false);
   odd.runFor(1500L);
   val cfg: Boolean = odd.getSink().getVisible() && odd.getCore().getModel().getPinned();
   Checks.check$default(
      c,
      "lifecycle: a pinned island is hidden while Auralys is in front with the option on ($seed, even for a toast or a volume change: $p), and is back, still pinned, when it goes behind ($cfg)",
      steps && seed && p && cfg,
      null,
      4,
      null
   );
   odd.getCore()
      .setConfig(
         IslandConfig.copy$default(
            b,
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
            -65,
            255,
            null
         )
      );
   odd.getCore().setAppActive(true);
   odd.runFor(600L);
   Checks.check$default(
      c,
      "lifecycle: with the option off the pinned island stays when Auralys is in front (${odd.getSink().getVisible()})",
      odd.getSink().getVisible(),
      null,
      4,
      null
   );
   dispose(odd);
   odd = qaSim$default(b, 15022389, 0, 1, 0, 0, false, false, false, 500, null);
   odd.getCore().setAppActive(true);
   odd.runFor(1000L);
   steps = (boolean)odd.getSink().getPresented();
   val var41: java.util.Iterator = CollectionsKt.listOf(new java.lang.Long[]{20L, 80L, 150L, 200L}).iterator();

   while (var41.hasNext()) {
      val var46: Long = (var41.next() as java.lang.Number).longValue();
      odd.getCore().setAppActive(false);
      odd.runFor(var46);
      odd.getCore().setAppActive(true);
      odd.runFor(700L);
   }

   p = (boolean)(odd.getSink().getPresented() - steps);
   Checks.check$default(
      c,
      "lifecycle: a loss of focus shorter than 220 ms (Alt-Tab, a screenshot tool) shows nothing: $p frames presented in four of them",
      p == 0 && !odd.getSink().getVisible(),
      null,
      4,
      null
   );
   odd.getCore().setAppActive(false);
   odd.runFor(200L);
   seed = !odd.getSink().getVisible();
   odd.runFor(600L);
   val sim: Boolean = odd.getSink().getVisible() && odd.getCore().getModel().getSurface() === IslandSurface.COMPACT;
   odd.getCore().setAppActive(true);
   odd.runFor(700L);
   Checks.check$default(
      c,
      "lifecycle: a real move to another window shows the island after 220 ms ($seed, $sim) and coming back hides it at once (${!odd.getSink().getVisible()})",
      seed && sim && !odd.getSink().getVisible(),
      null,
      4,
      null
   );
   dispose(odd);
   odd = qaSim$default(b, 15022389, 0, 1, 0, 0, false, false, false, 500, null);
   IslandSim.hover$default(odd, 0.0F, 1, null);
   odd.runFor(600L);
   var var30: Boolean = odd.getCore().getModel().getExpanded();
   odd.getCore().setAppActive(true);
   odd.runFor(1500L);
   odd.getCore().setAppActive(false);
   odd.runFor(6000L);
   Checks.check$default(
      c,
      "lifecycle: an island that hid itself while the pointer was on it comes back closed (opened $var30, then expanded=${odd.getCore()
         .getModel()
         .getExpanded()}, ${odd.getCore().getModel().getSurface()})",
      var30 && !odd.getCore().getModel().getExpanded() && odd.getCore().getModel().getSurface() === IslandSurface.COMPACT,
      null,
      4,
      null
   );
   val var36: IslandSim = qaSim$default(
      IslandConfig.copy$default(
         b,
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
         -65,
         255,
         null
      ),
      15022389,
      0,
      1,
      0,
      0,
      false,
      false,
      false,
      500,
      null
   );
   IslandSim.hover$default(var36, 0.0F, 1, null);
   var36.runFor(600L);
   var36.getCore().getModel().hideUntilNextSong();
   var36.runFor(1500L);
   var36.getSource().setKey("lagu-next");
   var36.getCore().sourceChanged();
   var36.runFor(6000L);
   Checks.check$default(
      c,
      "lifecycle: 'hide until the next song' under the pointer: the next song's island is closed (${var36.getCore().getModel().getExpanded()}, ${var36.getCore()
         .getModel()
         .getSurface()})",
      !var36.getCore().getModel().getExpanded() && var36.getCore().getModel().getSurface() === IslandSurface.COMPACT,
      null,
      4,
      null
   );
   dispose(odd);
   dispose(var36);
   val var27: ArrayList = new ArrayList();
   val var37: java.util.Iterator = CollectionsKt.listOf(new java.lang.Long[]{0L, 16L, 40L, 90L, 150L, 220L, 300L, 450L}).iterator();

   while (var37.hasNext()) {
      val var43: Long = (var37.next() as java.lang.Number).longValue();
      val simx: IslandSim = qaSim$default(b, 15022389, 0, 1, 0, 0, false, false, false, 500, null);
      simx.getCore().setAppActive(true);
      simx.runFor(800L);
      simx.getCore().setAppActive(false);
      simx.runFor(220L + var43);
      simx.getCore().setAppActive(true);
      simx.runFor(1200L);
      if (simx.getSink().getVisible() || simx.getCore().getModel().getSurface() != IslandSurface.NONE) {
         var27.add("entrance cut after $var43 ms: still visible");
      }

      dispose(simx);
      val simxx: IslandSim = qaSim$default(b, 15022389, 0, 1, 0, 0, false, false, false, 500, null);
      simxx.runFor(600L);
      simxx.getCore().setAppActive(true);
      simxx.runFor(var43);
      simxx.getCore().setAppActive(false);
      simxx.runFor(1720L);
      val song: QaFrame = if (simxx.getSink().getVisible()) qaFrame(simxx) else null;
      if (song == null) {
         var27.add("exit cut after $var43 ms: the island is not back");
      } else {
         val m: Int = song.getW() / 2;
         val tag: Int = IslandMetrics.INSTANCE.restHeightPx(IslandSurface.COMPACT, simxx.getScale()) / 2;
         if (song.alpha(m, tag) < 250 || song.alpha(m, 0) < 250) {
            var27.add("exit cut after $var43 ms: the capsule is not whole (alpha ${song.alpha(m, tag)})");
         }

         if (!simxx.getCore().getUi().getEntered()) {
            var27.add("exit cut after $var43 ms: the entrance never finished");
         }
      }

      dispose(simxx);
   }

   for (java.lang.String px : CollectionsKt.take(odd, 8)) {
      System.out.println("   $px");
   }

   val var10001: Int = var27.size();
   var var10002: java.lang.String = CollectionsKt.firstOrNull(var27) as java.lang.String;
   if (var10002 == null) {
      var10002 = "";
   }

   Checks.check$default(
      c,
      "lifecycle: an entrance or an exit cut off at 8 different moments always ends with the island whole or gone (odd $var10001 $var10002)",
      var27.isEmpty(),
      null,
      4,
      null
   );
   val oddx: ArrayList = new ArrayList();
   var30 = (boolean)0;

   for (int seedx = 1; seedx < 25; seedx++) {
      val var44: Random = new Random(seedx * 7919L);
      var var49: IslandConfig = IslandConfig.copy$default(
         qaBase,
         false,
         CollectionsKt.listOf(new IslandStyle[]{IslandStyle.RINGKAS, IslandStyle.SATU_BARIS, IslandStyle.RINGKAS}).get(seedx % 3) as IslandStyle,
         false,
         seedx % 4 == 0,
         0,
         false,
         true,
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
         60L,
         300L,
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
         -393291,
         255,
         null
      );
      val simxx: IslandSim = qaSim$default(var49, 15022389, 0, if (seedx % 2 == 0) 2 else 1, 1400, 0, false, false, false, 484, null);
      var var57: Int = 0;
      val var59: Byte = 60;

      for (int var61 = 0; var61 < var59; var61++) {
         var30++;
         switch (rng.nextInt(16)) {
            case 0:
            case 1:
               simxx.getCore().setAppActive(true);
               break;
            case 2:
            case 3:
               simxx.getCore().setAppActive(false);
               break;
            case 4:
               simxx.hover(if (var49.getFloating()) 25.0F + (float)var49.getTopOffsetDp() else 10.0F);
               break;
            case 5:
               simxx.getCore().pointerMove(-400.0F, 900.0F);
               break;
            case 6:
               simxx.getCore().showToast(IslandToastKind.getEntries().get(var44.nextInt(IslandToastKind.getEntries().size())) as IslandToastKind, "Diunduh: x");
               break;
            case 7:
               simxx.getCore().wheel(if (var44.nextBoolean()) 1 else -1);
               break;
            case 8:
               simxx.hover(if (var49.getFloating()) 25.0F + (float)var49.getTopOffsetDp() else 10.0F);
               simxx.getCore().getModel().bodyClick();
               break;
            case 9:
               simxx.hover(if (var49.getFloating()) 25.0F + (float)var49.getTopOffsetDp() else 10.0F);
               simxx.getCore().rightDown();
               break;
            case 10:
               simxx.getSource().setKey("lagu-fz-$seedx-${var57++}");
               simxx.getCore().sourceChanged();
               break;
            case 11:
               var49 = IslandConfig.copy$default(
                  var49,
                  false,
                  null,
                  false,
                  false,
                  0,
                  false,
                  false,
                  false,
                  IslandThemeMode.getEntries().get(var44.nextInt(4)) as IslandThemeMode,
                  false,
                  false,
                  IslandCoverShape.getEntries().get(var44.nextInt(3)) as IslandCoverShape,
                  0,
                  (CollectionsKt.listOf(new Integer[]{0, 70, 100, 140}).get(var44.nextInt(4)) as java.lang.Number).intValue(),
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
                  IslandAccent.getEntries().get(var44.nextInt(4)) as IslandAccent,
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
                  -536881409,
                  255,
                  null
               );
               simxx.getCore().setConfig(var49);
               break;
            case 12:
               simxx.getSource().playNow(var44.nextBoolean());
               simxx.getCore().sourceChanged();
               break;
            case 13:
               simxx.getAct().getToggleLyrics().invoke();
               break;
            case 14:
               simxx.hover(if (var49.getFloating()) 25.0F + (float)var49.getTopOffsetDp() else 10.0F);
               simxx.getCore().middleDown();
            default:
         }

         simxx.runFor((long)var44.nextInt(0, 450));
      }

      simxx.getCore().pointerMove(-400.0F, 900.0F);
      simxx.getCore().setAppActive(false);
      simxx.runFor(8000L);
      if (simxx.getCore().getModel().getPinned()) {
         simxx.hover(if (var49.getFloating()) 25.0F + (float)var49.getTopOffsetDp() else 10.0F);
         simxx.runFor(200L);
         simxx.getCore().getModel().bodyClick();
         simxx.getCore().pointerMove(-400.0F, 900.0F);
      }

      simxx.runFor(15000L);
      val var60: IslandModel = simxx.getCore().getModel();
      val var62: java.lang.String = "seed $seedx";
      if (var60.getMenuOpen()) {
         oddx.add("$var62: the menu is stuck open");
      }

      if (var60.getExpanded()) {
         oddx.add("$var62: stuck open (surface ${var60.getSurface()}, pinned ${var60.getPinned()}, hovering ${var60.getHovering()})");
      }

      if (simxx.getSink().getVisible() != (var60.getSurface() != IslandSurface.NONE)) {
         oddx.add("$var62: drawn=${simxx.getSink().getVisible()} but the model says ${var60.getSurface()}");
      }

      if (simxx.getSink().getVisible()) {
         val box: QaFrame = qaFrame(simxx);
         var var64: Int = 0;
         var i: Int = 0;

         for (int var65 = f.getPx().length; i < var65; i++) {
            if (box.getPx()[i] ushr 24 >= 250) {
               var64++;
            }
         }

         if (var64 < 600) {
            oddx.add("$var62: the island is on the screen but blank ($var64 opaque px)");
         }
      }

      val var63: BoxPx = simxx.getSink().getLastBox();
      if (var63 != null
         && simxx.getSink().getVisible()
         && (var63.getX() < 0 || var63.getX() + var63.getW() > simxx.getMonitor().getWidth() || var63.getY() < 0)) {
         oddx.add("$var62: the box $var63 is off the screen");
      }

      dispose(simxx);
   }

   for (java.lang.String px : CollectionsKt.take(oddx, 8)) {
      System.out.println("   $px");
   }

   val var67: Int = oddx.size();
   var var10003: java.lang.String = CollectionsKt.firstOrNull(oddx) as java.lang.String;
   if (var10003 == null) {
      var10003 = "";
   }

   Checks.check$default(
      c,
      "lifecycle: 24 random runs of $var30 steps (focus, pointer, toasts, wheel, clicks, menu, songs, play and pause, settings) all end calm: not stuck open, no stuck menu, nothing blank, the window box on the screen (odd $var67 $var10003)",
      oddx.isEmpty(),
      null,
      4,
      null
   );
}

private fun cropOf(sim: IslandSim): BufferedImage {
   val w: Int = sim.getSink().getW();
   val h: Int = sim.getSink().getH();
   val img: BufferedImage = new BufferedImage(w, h, 2);

   for (int y = 0; y < h; y++) {
      for (int x = 0; x < w; x++) {
         img.setRGB(x, y, sim.getSink().pixel(x, y));
      }
   }

   return img;
}

internal fun colorSheets(out: String, onlyTheme: String = "") {
   val setups: java.util.List = CollectionsKt.listOf(
      new Triple[]{
         new Triple("gelap", IslandThemeMode.GELAP, true),
         new Triple("terang", IslandThemeMode.TERANG, false),
         new Triple("ikuti-terang", IslandThemeMode.SISTEM, false),
         new Triple("ikuti-gelap", IslandThemeMode.SISTEM, true),
         new Triple("sampul", IslandThemeMode.SAMPUL, false)
      }
   );
   val var26: java.util.List = CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to(IslandAccent.PUTIH, "netral"),
         TuplesKt.to(IslandAccent.SAMPUL, "sampul"),
         TuplesKt.to(IslandAccent.MERAH_MUDA, "merahmuda"),
         TuplesKt.to(IslandAccent.BIRU, "biru")
      }
   );
   val var27: java.util.List = qaCovers;

   for (Triple var6 : setups) {
      val setupName: java.lang.String = var6.component1() as java.lang.String;
      val mode: IslandThemeMode = var6.component2() as IslandThemeMode;
      val appDark: Boolean = var6.component3() as java.lang.Boolean;
      if (onlyTheme.length() <= 0 || onlyTheme == setupName) {
         for (QaScene scene : CollectionsKt.listOf(new QaScene[]{QaScene.LYRICS, QaScene.MUSIC})) {
            val cells: ArrayList = new ArrayList();
            val cw: java.util.Iterator = var27.iterator();

            while (cw.hasNext()) {
               val pad: Int = ((cw.next() as Pair).component2() as java.lang.Number).intValue();
               val labelW: java.util.Iterator = var26.iterator();

               while (labelW.hasNext()) {
                  val file: IslandSim = qaSim$default(
                     new IslandConfig(
                        false,
                        null,
                        false,
                        false,
                        0,
                        false,
                        false,
                        false,
                        mode,
                        appDark,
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
                        (labelW.next() as Pair).component1() as IslandAccent,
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
                        -536871873,
                        255,
                        null
                     ),
                     pad,
                     0,
                     2,
                     0,
                     0,
                     false,
                     false,
                     false,
                     500,
                     null
                  );
                  qaReach(file, var28);
                  cells.add(cropOf(file));
                  dispose(file);
               }
            }

            val var30: java.util.Iterator = cells.iterator();
            if (!var30.hasNext()) {
               throw new NoSuchElementException();
            }

            var var33: Int = (var30.next() as BufferedImage).getWidth();

            while (var30.hasNext()) {
               val var37: Int = (var30.next() as BufferedImage).getWidth();
               if (var33 < var37) {
                  var33 = var37;
               }
            }

            val var29: Int = var33;
            val var34: java.util.Iterator = cells.iterator();
            if (!var34.hasNext()) {
               throw new NoSuchElementException();
            }

            var var39: Int = (var34.next() as BufferedImage).getHeight();

            while (var34.hasNext()) {
               val var44: Int = (var34.next() as BufferedImage).getHeight();
               if (var39 < var44) {
                  var39 = var44;
               }
            }

            val ch: Int = var39;
            val var31: Int = 6;
            val var35: Int = 84;
            val var40: Int = 22;
            val var45: BufferedImage = new BufferedImage(84 + var26.size() * (var33 + 6), 22 + var27.size() * (var39 + 6), 1);
            val var47: Graphics2D = var45.createGraphics();
            var47.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            var47.setColor(new java.awt.Color(10132122));
            var47.fillRect(0, 0, var45.getWidth(), var45.getHeight());
            var47.setColor(java.awt.Color.BLACK);
            var var48: java.util.Iterator = var26.iterator();
            var var21: Int = 0;

            while (var48.hasNext()) {
               var47.drawString((var48.next() as Pair).getSecond() as java.lang.String, var35 + var21++ * (var29 + var31) + 8, 15);
            }

            var48 = var27.iterator();
            var21 = 0;

            while (var48.hasNext()) {
               var47.drawString((var48.next() as Pair).getFirst() as java.lang.String, 6, var40 + var21++ * (ch + var31) + 16);
            }

            var48 = cells.iterator();
            var21 = 0;

            while (var48.hasNext()) {
               val var55: Int = var21++;
               val var57: BufferedImage = var48.next() as BufferedImage;
               var47.drawImage(
                  var57, var35 + var55 % var26.size() * (var29 + var31) + (var29 - var57.getWidth()) / 2, var40 + var55 / var26.size() * (ch + var31), null
               );
            }

            var47.dispose();
            val var10005: java.lang.String = var28.name().toLowerCase(Locale.ROOT);
            val var51: File = new File(StringsKt.replace$default(out, ".png", "-$setupName-$var10005.png", false, 4, null));
            val var10000: File = var51.getParentFile();
            if (var10000 != null) {
               var10000.mkdirs();
            }

            ImageIO.write(var45, "png", var51);
            System.out.println("saved ${var51.getPath()} (${var45.getWidth()}x${var45.getHeight()})");
         }
      }
   }
}

@JvmSynthetic
fun `colorSheets$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = "";
   }

   colorSheets(var0, var1);
}

fun `qaColourChecks$appDarkOf`(appearance: java.lang.String): Boolean {
   return IslandSettingsMap.INSTANCE
      .configOf(
         new Settings(
            null,
            appearance,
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
            "SISTEM",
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
            -3,
            -1,
            -4097,
            1023,
            null
         )
      )
      .getAppDark();
}

fun `qaCoverChecks$lambda$3$turned`(cfg: IslandConfig, ms: Long): Float {
   val sim: IslandSim = qaSim$default(cfg, 15022389, 0, 0, 0, 0, false, false, false, 500, null);
   IslandSim.hover$default(sim, 0.0F, 1, null);
   sim.runFor(1500L);
   val a0: Float = sim.getCore().getUi().getSpin();
   sim.runFor(ms);
   val turn: Float = (sim.getCore().getUi().getSpin() - a0 + 360.0F) % 360.0F;
   dispose(sim);
   return turn;
}

fun `qaCoverChecks$lambda$3$rate`(sim: IslandSim, ms: Long): Float {
   val a0: Float = sim.getCore().getUi().getSpin();
   sim.runFor(ms);
   return (sim.getCore().getUi().getSpin() - a0 + 360.0F) % 360.0F;
}

fun `qaOptionChecks$frame`(cache: HashMap<MutableList<Any>, QaFrame>, cfg: IslandConfig, scene: QaScene, lyrics: Boolean, perf: Int): QaFrame {
   val `$this$getOrPut$iv`: java.util.Map = cache;
   val var11: Any = CollectionsKt.listOf(new Object[]{cfg, scene, lyrics, perf});
   val `value$iv`: Any = `$this$getOrPut$iv`.get(var11);
   val var10000: Any;
   if (`value$iv` == null) {
      val `answer$iv`: Any = qaScene$default(cfg, scene, 15022389, 0, lyrics, false, false, 0, perf, 232, null);
      `$this$getOrPut$iv`.put(var11, `answer$iv`);
      var10000 = `answer$iv`;
   } else {
      var10000 = `value$iv`;
   }

   return var10000 as QaFrame;
}

@JvmSynthetic
fun `qaOptionChecks$frame$default`(var0: HashMap, var1: IslandConfig, var2: QaScene, var3: Boolean, var4: Int, var5: Int, var6: Any): QaFrame {
   if ((var5 and 16) != 0) {
      var4 = 2;
   }

   return qaOptionChecks$frame(var0, var1, var2, var3, var4);
}

fun `qaAnimChecks$settleMs`(anim: Int): Long {
   val sim: IslandSim = qaSim$default(
      IslandConfig.copy$default(
         qaBase,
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
         anim,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         -1073741825,
         255,
         null
      ),
      15022389,
      0,
      0,
      0,
      0,
      false,
      false,
      false,
      372,
      null
   );
   IslandSim.hover$default(sim, 0.0F, 1, null);
   var t: Long = 0L;
   var lastFrameAt: Long = 0L;
   var frames: Long = sim.getCore().getFrames();

   while (t < 5000L) {
      sim.runFor(10L);
      t += 10;
      if (sim.getCore().getFrames() != frames) {
         frames = sim.getCore().getFrames();
         lastFrameAt = t;
      }

      if (t > 600L && t - lastFrameAt > 250L) {
         break;
      }
   }

   dispose(sim);
   return lastFrameAt;
}

fun `qaLiveChecks$lambda$0$washPx`(sim: IslandSim): Int {
   val f: QaFrame = qaFrame(sim);
   return f.at(f.getW() / 2 + (int)((float)220 * sim.getScale()), (int)((float)14 * sim.getScale()));
}

fun `qaLiveChecks$lambda$1$mid`(sim: IslandSim): Int {
   return sim.getSink().pixel(sim.getSink().getW() / 2, (int)((float)60 * sim.getScale())) and 16777215;
}

fun `qaGeometryChecks$lambda$1$runWidth`(f: QaFrame, y: Int): Int {
   var first: Int = -1;
   var last: Int = -1;
   var x: Int = 0;

   for (int var5 = f.getW(); x < var5; x++) {
      if (f.alpha(x, y) >= 128) {
         if (first < 0) {
            first = x;
         }

         last = x;
      }
   }

   return if (first < 0) 0 else last - first + 1;
}

fun `qaGeometryChecks$lambda$2$topRow`(cfg: IslandConfig): Int {
   val sim: IslandSim = qaSim$default(cfg, 15022389, 96, 2, 0, 0, false, false, false, 496, null);
   qaReach(sim, QaScene.COMPACT);
   val f: QaFrame = qaFrame(sim);
   val var10000: BoxPx = sim.getSink().getLastBox();
   dispose(sim);
   var y: Int = 0;

   while (y < f.getH() && f.alpha(f.getW() / 2, y) < 200) {
      y++;
   }

   return var10000.getY() + y;
}

fun `qaGeometryChecks$lambda$3$lines`(text: MutableList<java.lang.String>): MutableList<LyricLine> {
   val `$this$mapIndexed$iv`: java.lang.Iterable = text;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(text, 10));
   var `index$iv$iv`: Int = 0;

   for (Object item$iv$iv : $this$mapIndexed$iv) {
      val var9: Int = `index$iv$iv`++;
      if (var9 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      `destination$iv$iv`.add(new LyricLine(4000L + (long)var9 * 4300L, `item$iv$iv` as java.lang.String, 0L, 4, null));
   }

   return `destination$iv$iv` as MutableList<LyricLine>;
}

fun `qaGeometryChecks$lambda$3$shot`(scene: QaScene, b: IslandConfig, pct: Int, l: MutableList<LyricLine>): QaFrame {
   val var7: IslandSim = new IslandSim(
      96,
      2,
      if (scene === QaScene.LINE)
         IslandConfig.copy$default(
            b,
            false,
            IslandStyle.SATU_BARIS,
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
            pct,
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
            -8195,
            255,
            null
         )
         else
         IslandConfig.copy$default(
            b,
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
            pct,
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
            -8193,
            255,
            null
         ),
      1400,
      520
   );
   var7.setCover(qaCoverBitmap$default(15022389, false, 2, null));
   var7.setTint-Y2TPw74(qaTintOf(15022389));
   var7.getSource().setUrl("demo://qa-long");
   var7.getSource().setLyr(new LyricsState.Synced(l, null, 2, null));
   var7.getSource().seek(2000L);
   var7.getCore().sourceChanged();
   var7.runFor(3600L);
   var7.getSource().seek(9600L);
   var7.getCore().sourceChanged();
   var7.runFor(200L);
   qaReach(var7, scene);
   val out: QaFrame = if (var7.getCore().getModel().getSurface() === scene.getSurface()) qaFrame(var7) else null;
   dispose(var7);
   return out;
}

fun `qaLiveChecks$lambda$0$0`(p: Int): Double {
   return 0.2126 * (p shr 16 and 255) + 0.7152 * (p shr 8 and 255) + 0.0722 * (p and 255);
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[QaScene.values().length];

      try {
         var0[QaScene.COMPACT.ordinal()] = 1;
      } catch (var9: NoSuchFieldError) {
      }

      try {
         var0[QaScene.LINE.ordinal()] = 2;
      } catch (var8: NoSuchFieldError) {
      }

      try {
         var0[QaScene.MUSIC.ordinal()] = 3;
      } catch (var7: NoSuchFieldError) {
      }

      try {
         var0[QaScene.LYRICS.ordinal()] = 4;
      } catch (var6: NoSuchFieldError) {
      }

      try {
         var0[QaScene.TOAST.ordinal()] = 5;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[QaScene.SONG_TOAST.ordinal()] = 6;
      } catch (var4: NoSuchFieldError) {
      }

      try {
         var0[QaScene.VOLUME.ordinal()] = 7;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[QaScene.MENU.ordinal()] = 8;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
