package com.auralys.desktop.island

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Color.Companion
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import com.auralys.desktop.AppDirs
import com.auralys.desktop.CoverTints
import com.auralys.desktop.LyricLine
import com.auralys.desktop.LyricsState
import com.auralys.desktop.Settings
import com.auralys.desktop.Store
import com.sun.jna.Memory
import com.sun.jna.Pointer
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
import java.lang.management.ManagementFactory
import java.lang.management.ThreadMXBean
import java.util.ArrayList
import java.util.Arrays
import java.util.HashMap
import java.util.Random
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref.FloatRef
import kotlin.jvm.internal.Ref.IntRef
import kotlin.jvm.internal.Ref.ObjectRef
import kotlin.math.MathKt
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonKt
import kotlinx.serialization.json.JsonObject
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorInfo
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.ImageInfo
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Rect
import org.jetbrains.skia.Surface

internal final val demoLyricLines: List<LyricLine>

internal fun devData() {
   System.setProperty("auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-island-${System.nanoTime()}").getPath());
}

public fun islandTest() {
   System.out.println("=== ISLAND TEST: pure checks, no window, no screen ===");
   devData();
   val c: Checks = new Checks();
   if (System.getenv("AURALYS_QA_ONLY") != null) {
      IslandQaTestsKt.qaChecks(c);
      c.done("ISLAND QA");
      throw new KotlinNothingValueException();
   } else {
      modelChecks(c);
      placementChecks(c);
      pixelChecks(c);
      textChecks(c);
      settingsChecks(c);
      miscChecks(c);
      coreChecks(c);
      IslandLookTestsKt.lookChecks(c);
      IslandQaTestsKt.qaChecks(c);
      IslandJitterTestsKt.jitterChecks(c);
      dispatcherChecks(c);
      c.done("ISLAND TEST");
      throw new KotlinNothingValueException();
   }
}

private fun dispatcherChecks(c: Checks) {
   val woke: AtomicInteger = new AtomicInteger();
   val d: IslandThreadDispatcher = new IslandThreadDispatcher(IslandDevKt::dispatcherChecks$lambda$0);
   val ranOn: AtomicReference = new AtomicReference(null);
   val asker: Thread = new Thread(IslandDevKt::dispatcherChecks$lambda$1, "dev-asker");
   asker.start();
   asker.join();
   Checks.check$default(
      c,
      "dispatcher: work asked for from another thread does not run on that thread (ran on ${ranOn.get()}), it waits and wakes the island once (${woke.get()})",
      ranOn.get() == null && d.hasWork() && woke.get() == 1,
      null,
      4,
      null
   );
   Checks.check$default(
      c, "dispatcher: drain() runs it on the draining thread", d.drain() && ranOn.get() === Thread.currentThread() && !d.hasWork(), null, 4, null
   );
   val again: AtomicInteger = new AtomicInteger();
   d.dispatch(EmptyCoroutineContext.INSTANCE as CoroutineContext, IslandDevKt::dispatcherChecks$lambda$2);
   d.drain();
   Checks.check$default(c, "dispatcher: work queued by the work itself runs in the same drain (${again.get()} pieces)", again.get() == 2, null, 4, null);
   d.close();
   d.dispatch(EmptyCoroutineContext.INSTANCE as CoroutineContext, IslandDevKt::dispatcherChecks$lambda$3);
   d.drain();
   Checks.check$default(c, "dispatcher: after close() nothing is queued or run (${again.get()})", again.get() == 2 && !d.hasWork(), null, 4, null);
}

private fun modelChecks(c: Checks) {
   var var2: LongArray;
   var var21: IslandModel;
   var var36: Boolean;
   label324: {
      var2 = new long[]{1000L};
      Checks.check$default(c, "model: no song -> NONE", new IslandModel(IslandDevKt::modelChecks$lambda$1$0).getSurface() === IslandSurface.NONE, null, 4, null);
      Checks.check$default(
         c,
         "model: song, Ringkas -> COMPACT",
         modelChecks$fresh$default(var2, null, false, false, 14, null).getSurface() === IslandSurface.COMPACT,
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "model: song, Satu baris -> LINE",
         modelChecks$fresh$default(
               var2,
               new IslandConfig(
                  false,
                  IslandStyle.SATU_BARIS,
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
                  -67,
                  255,
                  null
               ),
               false,
               false,
               12,
               null
            )
            .getSurface() === IslandSurface.LINE,
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "model: song, Tersembunyi -> HOTZONE",
         modelChecks$fresh$default(
               var2,
               new IslandConfig(
                  false,
                  IslandStyle.TERSEMBUNYI,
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
                  -67,
                  255,
                  null
               ),
               false,
               false,
               12,
               null
            )
            .getSurface() === IslandSurface.HOTZONE,
         null,
         4,
         null
      );
      var2[0] = 1000L;
      var21 = new IslandModel(IslandDevKt::modelChecks$lambda$2$0);
      var21.setFacts(new IslandFacts(true, false, false, false, false, 30, null));
      var21.songChanged("a");
      if (var21.getSurface() === IslandSurface.TOAST) {
         val var10002: IslandModel.Toast = var21.getToast();
         if ((if (var10002 != null) var10002.getKind() else null) === IslandToastKind.SONG) {
            var36 = true;
            break label324;
         }
      }

      var36 = false;
   }

   Checks.check$default(c, "model: song change shows a SONG toast (Ringkas)", var36, null, 4, null);
   modelChecks$adv(var2, var21, 2999L);
   Checks.check$default(c, "model: toast still there at 2999 ms", var21.getSurface() === IslandSurface.TOAST, null, 4, null);
   modelChecks$adv(var2, var21, 2L);
   Checks.check$default(c, "model: toast gone at 3000 ms -> COMPACT", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.songChanged("a");
   Checks.check$default(c, "model: same song again does not toast", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var2[0] = 1000L;
   var21 = new IslandModel(IslandDevKt::modelChecks$lambda$3$0);
   var21.setConfig(
      new IslandConfig(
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
   );
   var21.setFacts(new IslandFacts(true, false, false, false, false, 30, null));
   var21.songChanged("a");
   Checks.check$default(
      c,
      "model: one-line style shows the title (forceTitle) for 3 s, still LINE",
      var21.getSurface() === IslandSurface.LINE && var21.getForceTitle(),
      null,
      4,
      null
   );
   modelChecks$adv(var2, var21, 3100L);
   Checks.check$default(c, "model: forceTitle ends", !var21.getForceTitle() && var21.getSurface() === IslandSurface.LINE, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   val h: Long = var2[0];
   var21.hoverEnter();
   c.check("model: hover schedules the opening at +120 ms", var21.nextDeadline() == h + (long)120, "deadline ${var21.nextDeadline() - h}");
   modelChecks$adv(var2, var21, 119L);
   Checks.check$default(c, "model: at +119 ms still COMPACT", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   modelChecks$adv(var2, var21, 1L);
   Checks.check$default(c, "model: at +120 ms MUSIC", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21.hoverLeave();
   Checks.check$default(c, "model: leaving schedules the closing at +600 ms", var21.nextDeadline() == var2[0] + (long)600, null, 4, null);
   modelChecks$adv(var2, var21, 599L);
   Checks.check$default(c, "model: at +599 ms still MUSIC", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   modelChecks$adv(var2, var21, 1L);
   Checks.check$default(c, "model: at +600 ms COMPACT again", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 60L);
   var21.hoverLeave();
   modelChecks$adv(var2, var21, 200L);
   Checks.check$default(
      c,
      "model: leaving before 120 ms cancels the opening",
      var21.getSurface() === IslandSurface.COMPACT && var21.nextDeadline() == java.lang.Long.MAX_VALUE,
      null,
      4,
      null
   );
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   var21.hoverLeave();
   modelChecks$adv(var2, var21, 300L);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 500L);
   Checks.check$default(c, "model: coming back within 600 ms keeps it open", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21 = modelChecks$fresh$default(
      var2,
      new IslandConfig(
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
         -69,
         255,
         null
      ),
      false,
      false,
      12,
      null
   );
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 500L);
   Checks.check$default(c, "model: click mode, hover alone does not open", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.bodyClick();
   Checks.check$default(c, "model: click mode, a click opens", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21.hoverLeave();
   modelChecks$adv(var2, var21, 700L);
   Checks.check$default(c, "model: click mode, leaving closes it", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   var21.bodyClick();
   Checks.check$default(c, "model: a click on the open island pins it", var21.getPinned() && var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21.hoverLeave();
   modelChecks$adv(var2, var21, 5000L);
   Checks.check$default(c, "model: pinned stays open when the pointer leaves", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21.bodyClick();
   Checks.check$default(c, "model: a second click lets go", !var21.getPinned(), null, 4, null);
   modelChecks$adv(var2, var21, 700L);
   Checks.check$default(c, "model: and it closes", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   var21.bodyClick();
   var21.openMenu();
   Checks.check$default(c, "model: the menu replaces a pinned island", var21.getSurface() === IslandSurface.MENU, null, 4, null);
   var21.hoverLeave();
   modelChecks$adv(var2, var21, 700L);
   Checks.check$default(
      c, "model: leaving closes the menu but a pinned island stays open", var21.getSurface() === IslandSurface.MUSIC && var21.getPinned(), null, 4, null
   );
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   Checks.check$default(c, "model: page starts on music", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21.toggleLyrics();
   Checks.check$default(c, "model: lyric button -> LYRICS", var21.getSurface() === IslandSurface.LYRICS, null, 4, null);
   var21.toggleLyrics();
   Checks.check$default(c, "model: and back -> MUSIC", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21.showToast(IslandToastKind.DOWNLOAD, "Diunduh: x");
   Checks.check$default(c, "model: a toast does not cover the open island", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.showToast(IslandToastKind.SLEEP, "Timer tidur selesai: musik dijeda");
   Checks.check$default(c, "model: sleep toast", var21.getSurface() === IslandSurface.TOAST, null, 4, null);
   modelChecks$adv(var2, var21, 3500L);
   Checks.check$default(c, "model: sleep toast lasts longer than 3.5 s", var21.getSurface() === IslandSurface.TOAST, null, 4, null);
   modelChecks$adv(var2, var21, 600L);
   Checks.check$default(c, "model: sleep toast ends at 4 s", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.showToast(IslandToastKind.DOWNLOAD, "Diunduh: x");
   modelChecks$adv(var2, var21, 3001L);
   Checks.check$default(c, "model: download toast ends at 3 s", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.volumeChanged();
   Checks.check$default(c, "model: volume HUD", var21.getSurface() === IslandSurface.VOLUME, null, 4, null);
   modelChecks$adv(var2, var21, 1401L);
   Checks.check$default(c, "model: volume HUD ends at 1.4 s", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   var21.volumeChanged();
   Checks.check$default(c, "model: open island shows volume inline", var21.getSurface() === IslandSurface.MUSIC && var21.getVolumeInline(), null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.setFacts(IslandFacts.copy$default(var21.getFacts(), false, false, true, false, false, 27, null));
   Checks.check$default(c, "model: main window active -> NONE", var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21.setFacts(IslandFacts.copy$default(var21.getFacts(), false, false, false, false, false, 27, null));
   Checks.check$default(c, "model: main window away -> COMPACT", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.setFacts(IslandFacts.copy$default(var21.getFacts(), false, false, false, true, false, 23, null));
   Checks.check$default(c, "model: full-screen app -> NONE", var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21.setConfig(
      IslandConfig.copy$default(
         var21.getConfig(),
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
         -129,
         255,
         null
      )
   );
   Checks.check$default(c, "model: full-screen rule off -> COMPACT", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.setConfig(
      IslandConfig.copy$default(
         var21.getConfig(),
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
   var21.setFacts(IslandFacts.copy$default(var21.getFacts(), false, false, true, false, false, 27, null));
   Checks.check$default(c, "model: window rule off -> still COMPACT", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.setConfig(
      IslandConfig.copy$default(
         var21.getConfig(),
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
         -2,
         255,
         null
      )
   );
   Checks.check$default(c, "model: switch off -> NONE", var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21.setConfig(
      IslandConfig.copy$default(
         var21.getConfig(),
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
         -2,
         255,
         null
      )
   );
   var21.setFacts(IslandFacts.copy$default(var21.getFacts(), false, false, false, false, true, 15, null));
   Checks.check$default(c, "model: failed -> NONE for good", var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   var21.setFacts(IslandFacts.copy$default(var21.getFacts(), false, false, false, false, false, 30, null));
   Checks.check$default(c, "model: the queue ends -> closes and NONE", !var21.getExpanded() && var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.hideUntilNextSong();
   Checks.check$default(c, "model: hide until next song -> NONE", var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21.songChanged("s1");
   Checks.check$default(c, "model: same song keeps it hidden", var21.getSurface() === IslandSurface.NONE, null, 4, null);
   var21.songChanged("s2");
   Checks.check$default(c, "model: the next song brings it back (with a toast)", var21.getSurface() === IslandSurface.TOAST, null, 4, null);
   var21 = modelChecks$fresh$default(var2, null, false, false, 14, null);
   var21.openMenu();
   Checks.check$default(c, "model: right click -> MENU", var21.getSurface() === IslandSurface.MENU, null, 4, null);
   modelChecks$adv(var2, var21, 700L);
   Checks.check$default(c, "model: the menu closes after the pointer is gone", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   var21.hoverEnter();
   var21.openMenu();
   modelChecks$adv(var2, var21, 5000L);
   Checks.check$default(c, "model: the menu stays while the pointer is on it", var21.getSurface() === IslandSurface.MENU, null, 4, null);
   modelChecks$adv(var2, var21, 1500L);
   Checks.check$default(c, "model: and closes by itself after 6 s", var21.getSurface() === IslandSurface.COMPACT, null, 4, null);
   Checks.check$default(
      c,
      "model: idle compact has no deadline at all (no timer)",
      modelChecks$fresh$default(var2, null, false, false, 14, null).nextDeadline() == java.lang.Long.MAX_VALUE,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "model: idle hot zone has no deadline either",
      modelChecks$fresh$default(
               var2,
               new IslandConfig(
                  false,
                  IslandStyle.TERSEMBUNYI,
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
                  -67,
                  255,
                  null
               ),
               false,
               false,
               12,
               null
            )
            .nextDeadline()
         == java.lang.Long.MAX_VALUE,
      null,
      4,
      null
   );
   Checks.check$default(
      c, "model: hidden has no deadline", new IslandModel(IslandDevKt::modelChecks$lambda$14$0).nextDeadline() == java.lang.Long.MAX_VALUE, null, 4, null
   );
   var21 = modelChecks$fresh$default(
      var2,
      new IslandConfig(
         false,
         IslandStyle.TERSEMBUNYI,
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
         -67,
         255,
         null
      ),
      false,
      false,
      12,
      null
   );
   var21.hoverEnter();
   modelChecks$adv(var2, var21, 130L);
   Checks.check$default(c, "model: the hot zone opens on hover", var21.getSurface() === IslandSurface.MUSIC, null, 4, null);
}

private fun placementChecks(c: Checks) {
   val monitors: java.util.List = CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("1920x1080", new MonitorPx(0, 0, 1920, 1080, 96)),
         TuplesKt.to("2560x1440", new MonitorPx(0, 0, 2560, 1440, 96)),
         TuplesKt.to("1366x768", new MonitorPx(0, 0, 1366, 768, 96)),
         TuplesKt.to("second at negative x", new MonitorPx(-1920, -200, 0, 880, 96)),
         TuplesKt.to("third above (negative y)", new MonitorPx(0, -1080, 1920, 0, 96))
      }
   );
   val var44: java.util.List = CollectionsKt.listOf(new Integer[]{96, 120, 144, 192});
   var var45: Int = 0;
   var first: java.lang.String = "";
   var combos: Int = 0;
   var widest: Double = 0.0;
   var classBad: Int = 0;

   for (Pair second : monitors) {
      val `$this$mapTo$iv$iv`: java.lang.String = second.component1() as java.lang.String;
      val fw: MonitorPx = second.component2() as MonitorPx;
      val fh: java.util.Iterator = var44.iterator();

      while (fh.hasNext()) {
         val dpi: Int = (fh.next() as java.lang.Number).intValue();

         for (int size = 0; size < 3; size++) {
            for (boolean floating : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
               val travel: MonitorPx = new MonitorPx(fw.getLeft(), fw.getTop(), fw.getRight(), fw.getBottom(), dpi);
               val scale: Float = IslandPlacement.fitScale$default(
                  IslandPlacement.INSTANCE,
                  IslandPlacement.INSTANCE
                     .scaleFor(
                        dpi,
                        new IslandConfig(
                              false,
                              null,
                              false,
                              var77,
                              aw,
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
                              -25,
                              255,
                              null
                           )
                           .getScale()
                     ),
                  travel.getWidth(),
                  0.0F,
                  4,
                  null
               );
               val v: HashMap = new HashMap();

               for (IslandSurface s : IslandSurface.getEntries()) {
                  if (cc != IslandSurface.NONE) {
                     val var24: Pair = IslandPlacement.INSTANCE.boxSize(cc, scale, var77);
                     val t: Int = (var24.component1() as java.lang.Number).intValue();
                     val h: Int = (var24.component2() as java.lang.Number).intValue();
                     val b: BoxPx = IslandPlacement.INSTANCE.place(travel, t, h);
                     combos++;
                     val inside: Boolean = b.getX() >= travel.getLeft()
                        && b.getX() + b.getW() <= travel.getRight()
                        && b.getY() == travel.getTop()
                        && b.getY() + b.getH() <= travel.getBottom();
                     val centered: Boolean = Math.abs(b.getX() - travel.getLeft() - (travel.getRight() - (b.getX() + b.getW()))) <= 1;
                     val even: Boolean = b.getW() % 2 == 0;
                     widest = Math.max(widest, (double)b.getW() / (double)travel.getWidth());
                     val var99: Boolean;
                     if (cc === IslandSurface.HOTZONE) {
                        var99 = b.getH() == 3;
                     } else {
                        val cls: Int = IslandMetrics.INSTANCE.restWidthPx(cc, 440.0F, scale);
                        val seen: Int = IslandMetrics.INSTANCE.restHeightPx(cc, scale);
                        val f: Int = IslandMetrics.INSTANCE.restFlarePx(cc, var77, scale);
                        val gap: Int = IslandMetrics.INSTANCE.restGapPx(var77, scale);
                        val shadow: Int = (int)(20.0F * scale);
                        val r: RectPx = IslandHit.INSTANCE.rect(cc, 440.0F, scale, var77, t);
                        var99 = cls % 2 == 0 && (t - cls) / 2 >= f + shadow - 1 && b.getH() >= gap + seen + shadow - 1 && r.getL() >= 0 && r.getR() <= t;
                     }

                     val var100: IslandMetrics.BoxClass = IslandMetrics.INSTANCE.boxClass(cc);
                     val var101: Pair = v.get(var100) as Pair;
                     if (var101 == null) {
                        v.put(var100, TuplesKt.to(t, h));
                     } else if (!(var101 == TuplesKt.to(t, h))) {
                        classBad++;
                     }

                     if (!inside || !centered || !even || !var99) {
                        var45++;
                        if (first.length() == 0) {
                           first = "$`$this$mapTo$iv$iv` dpi $dpi size $aw $cc float=$var77 box=$b scale=$scale";
                        }
                     }
                  }
               }
            }
         }
      }
   }

   c.check(
      "placement: $combos combinations (5 screens x 4 scalings x 3 sizes x 8 shapes x 2 positions) inside the screen, top-centred, even width, shape + flares + shadow + tolerance inside the box",
      var45 == 0,
      first
   );
   Checks.check$default(
      c,
      "placement: surfaces of one class (small: compact, line, toast, volume; big: music, lyrics, menu) always share the same window box",
      classBad == 0,
      null,
      4,
      null
   );
   val var54: Array<Any> = new Object[]{widest * (double)100};
   var var10001: java.lang.String = java.lang.String.format("%.1f", Arrays.copyOf(var54, var54.length));
   Checks.check$default(
      c, "placement: even the widest shape never takes more than 97 percent of a screen's width ($var10001 percent at most)", widest <= 0.97, null, 4, null
   );
   var var48: java.lang.Iterable = CollectionsKt.listOf(new Integer[]{96, 120, 144, 192});
   var var62: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));

   for (Object item$iv$iv : var48) {
      var62.add(IslandPlacement.INSTANCE.scaleFor((var71 as java.lang.Number).intValue(), 1.0F));
   }

   Checks.check$default(
      c,
      "placement: 100 percent = 1.0, 125 = 1.25, 150 = 1.5, 200 = 2.0",
      var62 as java.util.List == CollectionsKt.listOf(new java.lang.Float[]{1.0F, 1.25F, 1.5F, 2.0F}),
      null,
      4,
      null
   );
   var48 = CollectionsKt.listOf(new Integer[]{0, 1, 2});
   var62 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));

   for (Object item$iv$iv : var48) {
      var62.add(
         new IslandConfig(
               false,
               null,
               false,
               false,
               (var72 as java.lang.Number).intValue(),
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
            )
            .getScale()
      );
   }

   Checks.check$default(
      c,
      "placement: size choices scale 0.85 / 1.0 / 1.2",
      var62 as java.util.List == CollectionsKt.listOf(new java.lang.Float[]{0.85F, 1.0F, 1.2F}),
      null,
      4,
      null
   );
   Checks.check$default(c, "placement: a hit area of 40 dp stays at least 32 px even at the smallest size and 100 percent", true, null, 4, null);
   val var53: MonitorPx = new MonitorPx(0, 0, 1920, 1080, 96);
   val var57: MonitorPx = new MonitorPx(-1920, 0, 0, 1080, 96);
   Checks.check$default(
      c,
      "placement: cursor screen choice picks the monitor with the pointer",
      IslandPlacement.INSTANCE.choose(CollectionsKt.listOf(new MonitorPx[]{var53, var57}), var53, -500, 40, true) === var57,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "placement: main screen choice ignores the pointer",
      IslandPlacement.INSTANCE.choose(CollectionsKt.listOf(new MonitorPx[]{var53, var57}), var53, -500, 40, false) === var53,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "placement: pointer on no monitor falls back to the main one",
      IslandPlacement.INSTANCE.choose(CollectionsKt.listOf(new MonitorPx[]{var53, var57}), var53, 99999, 40, true) === var53,
      null,
      4,
      null
   );
   val var61: Pair = IslandPlacement.INSTANCE.boxSize(IslandSurface.MUSIC, 1.0F, true);
   val var64: Int = (var61.component1() as java.lang.Number).intValue();
   val var67: Int = (var61.component2() as java.lang.Number).intValue();
   val var70: Pair = IslandPlacement.INSTANCE.boxSize(IslandSurface.MUSIC, 1.0F, false);
   val var73: Int = (var70.component1() as java.lang.Number).intValue();
   val var76: Int = (var70.component2() as java.lang.Number).intValue();
   c.check(
      "placement: floating adds the gap above (8.0 dp), attached has none",
      var67 - var76 == 8 && var64 == var73,
      "floating $var64 x $var67, attached $var73 x $var76"
   );
   Checks.check$default(
      c,
      "corners: flare 28 dp and bottom 32 dp on music and lyrics, 16 dp flare and round bottom on the capsules, toast and volume, 20/26 on the menu, none when floating",
      IslandMetrics.INSTANCE.flareDp(IslandSurface.MUSIC, false) == 28.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.LYRICS, false) == 28.0F
         && IslandMetrics.INSTANCE.bottomRadiusDp(IslandSurface.MUSIC, 176.0F) == 32.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.COMPACT, false) == 16.0F
         && IslandMetrics.INSTANCE.bottomRadiusDp(IslandSurface.COMPACT, 34.0F) == 17.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.TOAST, false) == 16.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.VOLUME, false) == 16.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.LINE, false) == 16.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.MENU, false) == 20.0F
         && IslandMetrics.INSTANCE.bottomRadiusDp(IslandSurface.MENU, 112.0F) == 26.0F
         && IslandMetrics.INSTANCE.flareDp(IslandSurface.MUSIC, true) == 0.0F
         && IslandMetrics.INSTANCE.topRadiusDp(IslandSurface.MUSIC, 176.0F, true) == 32.0F
         && IslandMetrics.INSTANCE.topRadiusDp(IslandSurface.MUSIC, 176.0F, false) == 0.0F,
      null,
      4,
      null
   );
   var10001 = "hit: the pointer region has the flares and a 6 px tolerance (music at 100 percent: ${IslandHit.INSTANCE
      .rect(IslandSurface.MUSIC, 0.0F, 1.0F, false, 672)})";
   val var81: RectPx = IslandHit.INSTANCE.rect(IslandSurface.MUSIC, 0.0F, 1.0F, false, 672);
   Checks.check$default(
      c,
      var10001,
      var81.getL() == 86
         && var81.getR() == 586
         && var81.getT() == 0
         && var81.getB() == 182
         && IslandPlacement.INSTANCE.boxSize(IslandSurface.MUSIC, 1.0F, false) == TuplesKt.to(672, 196)
         && IslandPlacement.INSTANCE.boxSize(IslandSurface.COMPACT, 1.0F, false) == TuplesKt.to(512, 80),
      null,
      4,
      null
   );
   val var80: IslandSpring.Result = IslandSpring.simulate$default(IslandSpring.INSTANCE, 0.0F, 0.0F, 3, null);
   var var90: Array<Any> = new Object[]{var80.getOvershootPercent()};
   var10001 = java.lang.String.format("%.2f", Arrays.copyOf(var90, var90.length));
   var90 = new Object[]{IslandSpring.INSTANCE.analyticOvershootPercent(0.8F)};
   val var117: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var90, var90.length));
   Checks.check$default(c, "spring: overshoot at most 3 percent ($var10001 percent, formula $var117)", var80.getOvershootPercent() <= 3.0, null, 4, null);
   var90 = new Object[]{var80.getSettleMs()};
   var10001 = java.lang.String.format("%.0f", Arrays.copyOf(var90, var90.length));
   var10001 = "spring: settles within 300 to 460 ms ($var10001 ms to within 2 percent)";
   val var85: Double = var80.getSettleMs();
   Checks.check$default(c, var10001, 300.0 <= var85 && var85 <= 460.0, null, 4, null);
   var90 = new Object[]{IslandSpring.step$default(IslandSpring.INSTANCE, 200.0, 0.0F, 0.0F, 6, null)};
   var10001 = java.lang.String.format("%.3f", Arrays.copyOf(var90, var90.length));
   var10001 = "spring: the closed form used for the proof agrees with the simulation (at 200 ms: $var10001)";
   val var107: Double = IslandSpring.step$default(IslandSpring.INSTANCE, 200.0, 0.0F, 0.0F, 6, null);
   var var94: Double = 0.0;
   var var96: Double = 0.0;
   val var97: Double = 1.6F * Math.sqrt(95.0);

   for (double tx = 0.0; tx < 0.2; tx += 1.0E-4) {
      var96 += (-95.0F * (var94 - 1.0) - var97 * var96) * 1.0E-4;
      var94 += var96 * 1.0E-4;
   }

   label242: {
      Checks.check$default(c, var10001, Math.abs(var107 - var94) < 0.01, null, 4, null);
      val var88: Long = IslandMarquee.INSTANCE.travelMs(120.0F);
      var10001 = "marquee: rests 1.5 s at the start, glides, rests 1.5 s at the end, glides back (travel $var88 ms)";
      if (IslandMarquee.INSTANCE.phase(0L, var88) == 0.0F && IslandMarquee.INSTANCE.phase(1499L, var88) == 0.0F) {
         val var95: Float = IslandMarquee.INSTANCE.phase((long)1500 + var88 / (long)2, var88);
         if (0.4F <= var95
            && var95 <= 0.6F
            && IslandMarquee.INSTANCE.phase((long)1500 + var88 + (long)700, var88) == 1.0F
            && IslandMarquee.INSTANCE.phase((long)3000 + (long)2 * var88 - 1L, var88) < 0.05F
            && IslandMarquee.INSTANCE.restLeftMs(100L, var88) == 1400L
            && IslandMarquee.INSTANCE.restLeftMs(1510L, var88) == 0L) {
            var118 = true;
            break label242;
         }
      }

      var118 = false;
   }

   Checks.check$default(c, var10001, var118, null, 4, null);
}

private fun pixelChecks(c: Checks) {
   val tests: java.util.List = CollectionsKt.listOf(new Integer[]{-13408615, -2130739136, 16777215, 16777216, 1090519039, -16777216});
   val var16: java.util.List = CollectionsKt.listOf(new Integer[]{-13408615, -2139078624, 0, 16777216, 1077952576, -16777216});
   var var17: java.lang.Iterable = tests;
   var half: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(tests, 10));

   for (Object item$iv$iv : var17) {
      half.add(Bgra.INSTANCE.premultiply((`item$iv$iv` as java.lang.Number).intValue()));
   }

   val var10002: Boolean = half as java.util.List == var16;
   var17 = tests;
   half = new ArrayList(CollectionsKt.collectionSizeOrDefault(tests, 10));

   for (Object item$iv$iv : var17) {
      half.add(UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(Bgra.INSTANCE.premultiply((var30 as java.lang.Number).intValue())), 16));
   }

   c.check("pixels: premultiply known colours", var10002, (half as java.util.List).toString());
   val var19: Memory = new Memory(128L);
   var19.clear();
   val var21: Surface = Surface.Companion
      .makeRasterDirect(new ImageInfo(new ColorInfo(ColorType.BGRA_8888, ColorAlphaType.PREMUL, null), 8, 4), Pointer.nativeValue(var19 as Pointer), 32);
   val var23: Paint = new Paint();
   var23.setColor(-2130739136);
   var21.getCanvas().drawRect(Rect.Companion.makeXYWH(0.0F, 0.0F, 4.0F, 4.0F), var23);
   var23.setColor(16777216);
   var21.getCanvas().drawRect(Rect.Companion.makeXYWH(4.0F, 0.0F, 2.0F, 4.0F), var23);
   val var24: Int = var19.getInt(0L);
   val var26: Int = var19.getInt(16L);
   val var29: Int = var19.getInt(28L);
   c.check(
      "pixels: Skia's BGRA premultiplied output matches the helper (half-transparent orange)",
      Bgra.INSTANCE.near(var24, Bgra.INSTANCE.premultiply(-2130739136), 1),
      UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(var24), 16)
   );
   c.check(
      "pixels: byte order in memory is B, G, R, A",
      (var19.getByte(0L) and 255) == 32 && (var19.getByte(3L) and 255) == 128,
      "b0=${var19.getByte(0L)} b3=${var19.getByte(3L)}"
   );
   c.check("pixels: the hot zone's alpha 1 of 255 survives", var26 ushr 24 == 1, UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(var26), 16));
   Checks.check$default(c, "pixels: untouched memory is fully transparent (alpha 0)", var29 == 0, null, 4, null);
   var21.close();
   var23.close();
}

private fun textChecks(c: Checks) {
   val style: TextStyle = IslandUiKt.getIslandCapsuleStyle();
   val d1: Density = DensityKt.Density$default(1.0F, 0.0F, 2, null);
   val d2: Density = DensityKt.Density$default(2.0F, 0.0F, 2, null);
   val var4: Float = IslandText.INSTANCE.capsuleDp("Halo", style, d1);
   val mid: Float = IslandText.INSTANCE.capsuleDp("Perahu kertas menepi pelan", style, d1);
   val longLine: java.lang.String = "Dan malam pun belajar bernyanyi tentang rumah yang tak pernah jauh dari kita semua ${StringsKt.repeat(
      "sambil menunggu pagi ", 8
   )}";
   val var7: Float = IslandText.INSTANCE.capsuleDp(longLine, style, d1);
   var arabic: Array<Any> = new Object[]{var4};
   var var10001: java.lang.String = java.lang.String.format("%.0f", Arrays.copyOf(arabic, arabic.length));
   Checks.check$default(c, "text: a short line gets the minimum capsule ($var10001 dp)", var4 == 124.0F, null, 4, null);
   arabic = new Object[]{mid};
   var10001 = java.lang.String.format("%.0f", Arrays.copyOf(arabic, arabic.length));
   Checks.check$default(c, "text: a normal line is wider than the minimum and under the maximum ($var10001 dp)", mid > 124.0F && mid < 440.0F, null, 4, null);
   arabic = new Object[]{var7};
   var10001 = java.lang.String.format("%.0f", Arrays.copyOf(arabic, arabic.length));
   Checks.check$default(c, "text: a very long line stops at the maximum ($var10001 dp)", var7 == 440.0F, null, 4, null);
   val var21: IslandText.Fit = IslandText.INSTANCE.fit(longLine, style, d1, 300);
   Checks.check$default(c, "text: a long line is cut with an ellipsis at the room it has", var21.getTruncated() && var21.getWidthPx() == 300, null, 4, null);
   Checks.check$default(c, "text: a short line is not cut", !IslandText.INSTANCE.fit("Halo", style, d1, 300).getTruncated(), null, 4, null);
   Checks.check$default(c, "text: an empty line takes no room", IslandText.INSTANCE.fit("", style, d1, 300).getWidthPx() == 0, null, 4, null);
   Checks.check$default(c, "text: an invented Arabic line is right to left", IslandText.INSTANCE.isRtl("هذا سطر تجريبي قصير للاختبار"), null, 4, null);
   Checks.check$default(c, "text: an invented Hebrew line is right to left", IslandText.INSTANCE.isRtl("זה שיר לדוגמה בלבד"), null, 4, null);
   Checks.check$default(
      c,
      "text: Latin and Indonesian are left to right",
      !IslandText.INSTANCE.isRtl("Perahu kertas menepi pelan") && !IslandText.INSTANCE.isRtl("123 ... ok"),
      null,
      4,
      null
   );
   val rtlWidth: Float = IslandText.INSTANCE.capsuleDp("هذا سطر تجريبي قصير للاختبار", style, d1);
   val b: Array<Any> = new Object[]{rtlWidth};
   var10001 = java.lang.String.format("%.0f", Arrays.copyOf(b, b.length));
   Checks.check$default(c, "text: the Arabic line gets a capsule between the limits ($var10001 dp)", 124.0F <= rtlWidth && rtlWidth <= 440.0F, null, 4, null);
   val var25: Float = IslandText.INSTANCE.capsuleDp("Perahu kertas menepi pelan", style, d1);
   val var26: Float = IslandText.INSTANCE.capsuleDp("Perahu kertas menepi pelan", style, d2);
   var monotone: Array<Any> = new Object[]{var25};
   var10001 = java.lang.String.format("%.1f", Arrays.copyOf(monotone, monotone.length));
   monotone = new Object[]{var26};
   val var10002: java.lang.String = java.lang.String.format("%.1f", Arrays.copyOf(monotone, monotone.length));
   Checks.check$default(
      c, "text: the capsule has the same width in dp at 100 and 200 percent ($var10001 and $var10002)", Math.abs(var25 - var26) <= 3.0F, null, 4, null
   );
   var var28: Float = 0.0F;
   var var30: Boolean = true;
   val var16: java.util.Iterator = CollectionsKt.listOf(new Integer[]{5, 15, 25, 40, 60, 90}).iterator();

   while (var16.hasNext()) {
      val w: Float = IslandText.INSTANCE.capsuleDp(StringsKt.repeat("kata ", (var16.next() as java.lang.Number).intValue()), style, d1);
      if (w < var28) {
         var30 = false;
      }

      var28 = w;
   }

   Checks.check$default(c, "text: a longer line is never given a narrower capsule", var30, null, 4, null);
   Checks.check$default(
      c,
      "text: the title line is 'Judul - Artis'",
      IslandUiKt.islandTitleLine$default("Langit Kertas", "Mawar Senja", false, 4, null) == "Langit Kertas - Mawar Senja"
         && IslandUiKt.islandTitleLine$default("Langit Kertas", "", false, 4, null) == "Langit Kertas",
      null,
      4,
      null
   );
}

private fun settingsChecks(c: Checks) {
   val json: Json = JsonKt.Json$default(null, IslandDevKt::settingsChecks$lambda$0, 1, null);
   val custom: Settings = new Settings(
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
      1,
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
      "SATU_BARIS",
      1,
      true,
      2,
      1,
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
      -536870913,
      -1,
      -4081,
      1023,
      null
   );
   val back: Settings = json.decodeFromString(
      Settings.Companion.serializer() as DeserializationStrategy, json.encodeToString(Settings.Companion.serializer() as SerializationStrategy, custom)
   ) as Settings;
   Checks.check$default(c, "settings: every island choice survives a write and a read", back == custom, null, 4, null);
   val cfg: IslandConfig = IslandSettingsMap.INSTANCE.configOf(back);
   c.check(
      "settings: the choices become the matching configuration",
      cfg
         == new IslandConfig(
            true,
            IslandStyle.SATU_BARIS,
            false,
            true,
            2,
            true,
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
            -256,
            255,
            null
         ),
      cfg.toString()
   );
   val old: Settings = json.decodeFromString(Settings.Companion.serializer() as DeserializationStrategy, "{\"skin\":\"PAPER\",\"volume\":0.5,\"perf\":0}") as Settings;
   Checks.check$default(
      c,
      "settings: a file from before the island gets the defaults",
      old.getIsland() == -1
         && old.getIslandStyle() == "RINGKAS"
         && old.getIslandOpen() == 0
         && !old.getIslandFloat()
         && old.getIslandSize() == 1
         && old.getIslandScreen() == 0
         && old.getIslandHideApp()
         && old.getIslandHideFull(),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "settings: automatic = on at performance level 0 and 1",
      IslandSettingsMap.INSTANCE
            .configOf(
               new Settings(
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
                  -536870913,
                  -1,
                  -1,
                  1023,
                  null
               )
            )
            .getEnabled()
         && IslandSettingsMap.INSTANCE
            .configOf(
               new Settings(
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
                  1,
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
                  -536870913,
                  -1,
                  -1,
                  1023,
                  null
               )
            )
            .getEnabled(),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "settings: automatic = off at performance level 2 (the user can switch it on)",
      !IslandSettingsMap.INSTANCE
            .configOf(
               new Settings(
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
                  2,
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
                  -536870913,
                  -1,
                  -1,
                  1023,
                  null
               )
            )
            .getEnabled()
         && IslandSettingsMap.INSTANCE
            .configOf(
               new Settings(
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
                  2,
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
                  -536870913,
                  -1,
                  -17,
                  1023,
                  null
               )
            )
            .getEnabled(),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "settings: off means off at every level",
      !IslandSettingsMap.INSTANCE
         .configOf(
            new Settings(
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
               -536870913,
               -1,
               -17,
               1023,
               null
            )
         )
         .getEnabled(),
      null,
      4,
      null
   );
   val text: IslandConfig = IslandSettingsMap.INSTANCE
      .configOf(
         new Settings(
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
            "xyz",
            0,
            false,
            9,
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
            -289,
            1023,
            null
         )
      );
   Checks.check$default(
      c,
      "settings: an unknown style falls back to Ringkas, a wild size is held in range",
      text.getStyle() === IslandStyle.RINGKAS && text.getSize() == 2,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "settings: unknown keys of a later version are ignored",
      (json.decodeFromString(Settings.Companion.serializer() as DeserializationStrategy, "{\"island\":1,\"someFutureKey\":\"x\"}") as Settings).getIsland()
         == 1,
      null,
      4,
      null
   );
   Store.INSTANCE.update(IslandDevKt::settingsChecks$lambda$2);
   Store.INSTANCE.flush();
   val var19: java.lang.String = FilesKt.readText$default(new File(Store.INSTANCE.getDir(), "settings.json"), null, 1, null);
   val var20: Settings = json.decodeFromString(Settings.Companion.serializer() as DeserializationStrategy, var19) as Settings;
   Checks.check$default(
      c,
      "settings: Store writes the island keys to settings.json and they read back",
      var20.getIsland() == 1
         && var20.getIslandStyle() == "TERSEMBUNYI"
         && var20.getIslandSize() == 0
         && StringsKt.contains$default(var19, "islandStyle", false, 2, null),
      null,
      4,
      null
   );
   val asOld: java.util.Set = parseToJsonElementKeys(json, var19);
   val var21: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{"skin", "volume", "perf"});
   var var10000: Boolean;
   if (var21 is java.util.Collection && (var21 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var12: java.util.Iterator = var21.iterator();

      while (true) {
         if (!var12.hasNext()) {
            var10000 = true;
            break;
         }

         if (!asOld.contains(var12.next() as java.lang.String)) {
            var10000 = false;
            break;
         }
      }
   }

   Checks.check$default(c, "settings: the older keys are all still in the file", var10000, null, 4, null);
}

private fun Json.parseToJsonElementKeys(text: String): Set<String> {
   val var10000: JsonElement = `$this$parseToJsonElementKeys`.parseToJsonElement(text);
   return (var10000 as JsonObject).keySet();
}

private fun miscChecks(c: Checks) {
   Checks.check$default(
      c, "toasts: 'Diunduh: x' is a download toast", IslandToastKinds.INSTANCE.classify("Diunduh: Lagu") === IslandToastKind.DOWNLOAD, null, 4, null
   );
   Checks.check$default(
      c,
      "toasts: the sleep timer message is a sleep toast",
      IslandToastKinds.INSTANCE.classify("Timer tidur selesai: musik dijeda") === IslandToastKind.SLEEP,
      null,
      4,
      null
   );
   Checks.check$default(
      c, "toasts: 'Sinkron selesai' is a sync toast", IslandToastKinds.INSTANCE.classify("Sinkron selesai") === IslandToastKind.SYNC, null, 4, null
   );
   Checks.check$default(
      c,
      "toasts: other messages stay in the app",
      IslandToastKinds.INSTANCE.classify("Cadangan disimpan") == null && IslandToastKinds.INSTANCE.classify("Gagal mengunduh: x") == null,
      null,
      4,
      null
   );
   var var19: java.lang.Iterable = CollectionsKt.listOf(new Integer[]{2, 3, 4});
   var var10000: Boolean;
   if (var19 is java.util.Collection && (var19 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var3: java.util.Iterator = var19.iterator();

      while (true) {
         if (!var3.hasNext()) {
            var10000 = true;
            break;
         }

         if (!IslandBusy.INSTANCE.isFullscreenState((var3.next() as java.lang.Number).intValue())) {
            var10000 = false;
            break;
         }
      }
   }

   Checks.check$default(c, "busy: busy, d3d full screen and presentation hide the island", var10000, null, 4, null);
   var19 = CollectionsKt.listOf(new Integer[]{0, 1, 5, 6, 7});
   if (var19 is java.util.Collection && (var19 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var24: java.util.Iterator = var19.iterator();

      while (true) {
         if (!var24.hasNext()) {
            var10000 = true;
            break;
         }

         if (IslandBusy.INSTANCE.isFullscreenState((var24.next() as java.lang.Number).intValue())) {
            var10000 = false;
            break;
         }
      }
   }

   Checks.check$default(c, "busy: not-present, ready and accepting do not", var10000, null, 4, null);
   val var22: Random = new Random(7L);
   var var39: Double = 99.0;
   var var40: Double = 99.0;
   val var26: Short = 400;

   for (int var31 = 0; var31 < var26; var31++) {
      val var42: IslandInk.Wash = IslandInk.INSTANCE
         .wash-Y2TPw74(
            Color.box-impl(
               Companion.hsl-JlNiLsg$default(
                  Color.Companion, var22.nextFloat() * 360.0F, 0.1F + var22.nextFloat() * 0.45F, 0.35F + var22.nextFloat() * 0.2F, 0.0F, null, 24, null
               )
            )
         );
      var39 = Math.min(var39, IslandInk.INSTANCE.contrast--OWjLjI(Color.Companion.getWhite-0d7_KjU(), var42.getLeft-0d7_KjU()));
      var40 = Math.min(var40, IslandInk.INSTANCE.contrast--OWjLjI(IslandInk.INSTANCE.dimmed-l2rxGTc(var42.getRight-0d7_KjU()), var42.getRight-0d7_KjU()));
   }

   var var32: Array<Any> = new Object[]{var39};
   var var10001: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var32, var32.length));
   Checks.check$default(c, "wash: white text on the cover wash keeps 4.5:1 for 400 random cover colours (worst $var10001)", var39 >= 4.5, null, 4, null);
   var32 = new Object[]{var40};
   var10001 = java.lang.String.format("%.2f", Arrays.copyOf(var32, var32.length));
   Checks.check$default(c, "wash: the dimmed lyric lines keep 4.5:1 too (worst $var10001)", var40 >= 4.5, null, 4, null);
   Checks.check$default(c, "wash: no cover colour = no wash", IslandInk.INSTANCE.wash-Y2TPw74(null) == null, null, 4, null);
   IslandHost.INSTANCE.fail("test of the failure path");
   Checks.check$default(
      c,
      "failure: the marker island.off is written next to the settings and the island counts as failed",
      new File(AppDirs.INSTANCE.getData(), "island.off").isFile() && IslandHost.INSTANCE.markerPresent() && IslandHost.INSTANCE.getFailedThisRun(),
      null,
      4,
      null
   );
   IslandHost.INSTANCE.clearMarker();
   Checks.check$default(c, "failure: 'Coba lagi' removes the marker", !IslandHost.INSTANCE.markerPresent(), null, 4, null);
   val var29: Double = IslandInk.INSTANCE.contrast--OWjLjI(Color.Companion.getWhite-0d7_KjU(), IslandInk.INSTANCE.getBase-0d7_KjU());
   val var36: Array<Any> = new Object[]{var29};
   var10001 = java.lang.String.format("%.1f", Arrays.copyOf(var36, var36.length));
   Checks.check$default(c, "ink: white on the island's black is $var10001:1", var29 >= 15.0, null, 4, null);
}

private fun coreChecks(c: Checks) {
   val cfg: IslandConfig = new IslandConfig(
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
   var sim: IslandSim = new IslandSim(96, 0, cfg, 0, 0, 24, null);
   sim.getSource().playNow(false);
   sim.getCore().sourceChanged();
   var box: Int = sim.runFor(1500L);
   Checks.check$default(
      c, "core: a song makes the island appear (frames drawn: $box)", 1 <= box && box < 121 && sim.getSink().getPresented() > 0, null, 4, null
   );
   val xl: BoxPx = sim.getCore().getBox();
   Checks.check$default(
      c, "core: the song toast sits in the small window box ($xl)", xl != null && xl.getW() == 512 && xl.getH() == 80 && xl.getY() == 0, null, 4, null
   );
   var gap: Int = sim.runFor(4000L);
   val tw: BoxPx = sim.getCore().getBox();
   Checks.check$default(c, "core: then Ringkas keeps the SAME window box: the window does not follow the shape ($tw)", tw != null && tw == xl, null, 4, null);
   var th: Int = sim.getSink().pixel(sim.getSink().getW() / 2, 17);
   var f: Int = sim.getSink().pixel(0, sim.getSink().getH() - 1);
   Checks.check$default(
      c,
      "core: pixel in the middle of the pill is opaque and dark (${UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(th), 16)})",
      th ushr 24 == 255 && (th shr 16 and 255) < 60,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "core: pixel in the far corner of the box is fully transparent (${UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(f), 16)})",
      f ushr 24 == 0,
      null,
      4,
      null
   );
   val rb: Long = sim.getCore().getWakes();
   var xr: Int = sim.runFor(60000L);
   Checks.check$default(c, "core: 60 s of a paused, closed island draws 0 frames (drew $xr; the song toast used $gap)", xr == 0, null, 4, null);
   val seam: Long = sim.getCore().getWakes() - rb;
   Checks.check$default(
      c,
      "core: and wakes only for the 2 s poll ($seam wakes in the idle minute, about 30 expected; $rb during the 5.5 s song toast)",
      0L <= seam && seam < 41L && rb < 400L,
      null,
      4,
      null
   );
   sim = new IslandSim(
      96,
      0,
      IslandConfig.copy$default(
         cfg,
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
         -2,
         255,
         null
      ),
      0,
      0,
      24,
      null
   );
   sim.getCore().sourceChanged();
   Checks.check$default(
      c,
      "core: a switched-off island draws 0 frames in 60 s and has no timer (nextWake=${sim.getCore().nextWake()})",
      sim.runFor(60000L) == 0 && sim.getCore().nextWake() == java.lang.Long.MAX_VALUE,
      null,
      4,
      null
   );
   sim = new IslandSim(96, 0, cfg, 0, 0, 24, null);
   sim.getSource().setHas(false);
   sim.getCore().sourceChanged();
   Checks.check$default(c, "core: nothing queued draws 0 frames in 60 s", sim.runFor(60000L) == 0 && sim.getSink().getPresented() == 0, null, 4, null);
   sim = new IslandSim(
      96,
      0,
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
      ),
      0,
      0,
      24,
      null
   );
   sim.getSource().setLyr(new LyricsState.Synced(demoLyricLines, null, 2, null));
   sim.getSource().seek(3500L);
   sim.getCore().sourceChanged();
   sim.runFor(3600L);
   box = sim.getCore().getUi().getLineKey();
   sim.runFor(4400L);
   val var55: Int = sim.getCore().getUi().getLineKey();
   Checks.check$default(
      c,
      "core: the one-line capsule follows the lyrics (line $box then $var55)",
      var55 > box && sim.getCore().getModel().getSurface() === IslandSurface.LINE,
      null,
      4,
      null
   );
   val var66: Array<Any> = new Object[]{sim.getCore().getUi().getLineWidthDp()};
   var var10001: java.lang.String = java.lang.String.format("%.0f", Arrays.copyOf(var66, var66.length));
   var10001 = "core: the capsule width follows the line ($var10001 dp)";
   val var61: Float = sim.getCore().getUi().getLineWidthDp();
   Checks.check$default(c, var10001, 124.0F <= var61 && var61 <= 440.0F, null, 4, null);
   sim.getSource().setLyr(LyricsState.None.INSTANCE);
   sim.getCore().sourceChanged();
   sim.runFor(500L);
   Checks.check$default(
      c,
      "core: no synced lyrics -> the capsule shows 'Judul - Artis'",
      sim.getCore().getUi().getLineKey() == -1 && sim.getCore().getUi().getCurLine().length() == 0,
      null,
      4,
      null
   );
   sim = new IslandSim(96, 0, cfg, 0, 0, 24, null);
   sim.getCore().sourceChanged();
   sim.runFor(3500L);
   sim.hover(17.0F);
   sim.runFor(300L);
   Checks.check$default(
      c,
      "core: hover opens the music view (${sim.getCore().getModel().getSurface()})",
      sim.getCore().getModel().getSurface() === IslandSurface.MUSIC,
      null,
      4,
      null
   );
   sim.getAct().getToggleLyrics().invoke();
   sim.runFor(500L);
   Checks.check$default(c, "core: the lyric button switches to the lyrics view", sim.getCore().getModel().getSurface() === IslandSurface.LYRICS, null, 4, null);
   box = sim.runFor(4000L);
   Checks.check$default(
      c, "core: the open lyrics view at 100 percent keeps drawing only for the sweep ($box frames in 4 s)", 1 <= box && box < 201, null, 4, null
   );
   sim.getCore().pointerLeave();
   sim.runFor(1500L);
   Checks.check$default(c, "core: leaving closes it", sim.getCore().getModel().getSurface() === IslandSurface.COMPACT, null, 4, null);
   sim.getCore().wheel(1);
   val var62: Array<Any> = new Object[]{sim.getCore().getUi().getVolume()};
   var10001 = java.lang.String.format("%.2f", Arrays.copyOf(var62, var62.length));
   Checks.check$default(
      c,
      "core: the wheel raises the volume by 5 percent ($var10001)",
      Math.abs(sim.getCore().getUi().getVolume() - 0.75F) < 0.001F && sim.getCore().getModel().getSurface() === IslandSurface.VOLUME,
      null,
      4,
      null
   );
   sim = new IslandSim(96, 2, cfg, 0, 0, 24, null);
   sim.getSource().playNow(true);
   sim.getCore().sourceChanged();
   sim.runFor(5500L);
   box = sim.runFor(10000L);
   Checks.check$default(c, "core: at performance level 2 the pill's bars are static (0 frames in 10 s while playing, drew $box)", box == 0, null, 4, null);
   val var57: IslandSim = new IslandSim(96, 0, cfg, 0, 0, 24, null);
   var57.getCore().sourceChanged();
   var57.runFor(5500L);
   gap = var57.runFor(10000L);
   c.check("core: at level 0 the bars move at most 15 times a second ($gap frames in 10 s)", 50 <= gap && gap < 153, java.lang.String.valueOf(gap));
   val var38: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 120, 144, 192}).iterator();

   while (var38.hasNext()) {
      val var46: Int = (var38.next() as java.lang.Number).intValue();
      val var53: Float = var46 / 96.0F;
      val simx: IslandSim = new IslandSim(var46, 0, cfg, (int)(1400 * (var46 / 96.0F)), (int)(500 * (var46 / 96.0F)));
      simx.getCore().sourceChanged();
      simx.runFor(5200L);
      simx.hover(17.0F);
      simx.runFor(1800L);
      val var10000: BoxPx = simx.getCore().getBox();
      val boxx: BoxPx = var10000;
      val var67: Int = IslandMetrics.INSTANCE.restWidthPx(IslandSurface.MUSIC, 0.0F, var53);
      th = IslandMetrics.INSTANCE.restHeightPx(IslandSurface.MUSIC, var53);
      f = IslandMetrics.INSTANCE.restFlarePx(IslandSurface.MUSIC, false, var53);
      val var70: Int = MathKt.roundToInt(IslandMetrics.INSTANCE.bottomRadiusDp(IslandSurface.MUSIC, 176.0F) * var53);
      val xlx: Int = (var10000.getW() - var67) / 2;
      xr = xlx + var67;
      var var72: Int = 0;
      val tip: Int = (int)Math.sqrt(2.0 * (double)f) + 2;
      var gapL: Int = xlx - f + tip;

      for (int bodyL = idle + corner - tip; x < bodyL; x++) {
         if (coreChecks$a(simx, gapL, 0) != 255) {
            var72++;
         }
      }

      Checks.check$default(
         c, "notch @${var46 * 100 / 96}%: row 0 is fully covered from flare to flare, no seam or gap ($var72 pixels not opaque)", var72 == 0, null, 4, null
      );
      gapL = coreChecks$a(simx, xlx - 1, th / 2);
      val var74: Int = coreChecks$a(simx, xlx, th / 2);
      val bodyR: Int = coreChecks$a(simx, xr - 1, th / 2);
      val gapR: Int = coreChecks$a(simx, xr, th / 2);
      val shL: Int = coreChecks$a(simx, xlx - 4, th / 2);
      val shR: Int = coreChecks$a(simx, xr + 3, th / 2);
      Checks.check$default(
         c,
         "notch @${var46 * 100 / 96}%: the body's edges sit exactly on whole pixels at rest (inside $var74/$bodyR; the pixel just outside is $gapL/$gapR, the same as the shadow further out, $shL/$shR: no half-covered edge pixel)",
         var74 == 255 && bodyR == 255 && Math.abs(gapL - shL) <= 16 && Math.abs(gapR - shR) <= 16,
         null,
         4,
         null
      );
      val top: Pair = coreChecks$span(var10000, simx, 1);
      val body: Pair = coreChecks$span(var10000, simx, f + 4);
      val bottom: java.lang.Iterable = RangesKt.until(0, Math.min(f + 2, 30)) as java.lang.Iterable;
      var var77: Boolean;
      if (bottom is java.util.Collection && (bottom as java.util.Collection).isEmpty()) {
         var77 = true;
      } else {
         label293: {
            val var26: java.util.Iterator = bottom.iterator();

            while (var26.hasNext()) {
               val var30: Pair = coreChecks$span(boxx, simx, (var26 as IntIterator).nextInt());
               if (Math.abs((var30.component1() as java.lang.Number).intValue() - 0 - (boxx.getW() - 1 - (var30.component2() as java.lang.Number).intValue()))
                  > 1) {
                  var77 = false;
                  break label293;
               }
            }

            var77 = true;
         }
      }

      Checks.check$default(
         c,
         "notch @${var46 * 100 / 96}%: the top corners are concave: the black is ${(top.getSecond() as java.lang.Number).intValue()
            - (top.getFirst() as java.lang.Number).intValue()
            - ((body.getSecond() as java.lang.Number).intValue() - (body.getFirst() as java.lang.Number).intValue())} px wider at row 1 than in the body (flare $f px)",
         (top.getSecond() as java.lang.Number).intValue()
               - (top.getFirst() as java.lang.Number).intValue()
               - ((body.getSecond() as java.lang.Number).intValue() - (body.getFirst() as java.lang.Number).intValue())
            >= f,
         null,
         4,
         null
      );
      Checks.check$default(c, "notch @${var46 * 100 / 96}%: both flares are mirror images (rows 0..${Math.min(f + 2, 30)})", var77, null, 4, null);
      val var75: Pair = coreChecks$span(boxx, simx, th - 1);
      val var76: Int = (var75.getSecond() as java.lang.Number).intValue() - (var75.getFirst() as java.lang.Number).intValue();
      Checks.check$default(
         c,
         "notch @${var46 * 100 / 96}%: the bottom corners are large and round (bottom row ${var76 + 1} px wide of $var67, radius $var70 px)",
         var76 < var67 - var70 && var76 > var67 - 2 * var70 - 4,
         null,
         4,
         null
      );
   }

   sim = new IslandSim(
      96,
      0,
      IslandConfig.copy$default(
         cfg,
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
      1400,
      500
   );
   sim.getCore().sourceChanged();
   sim.runFor(5200L);
   sim.hover(17.0F);
   sim.runFor(1800L);
   val var78: BoxPx = sim.getCore().getBox();
   val var59: Int = (var78.getW() - 432) / 2;
   gap = IslandMetrics.INSTANCE.restGapPx(true, 1.0F);
   Checks.check$default(
      c,
      "notch: floating = a gap of $gap px above, the shape's top edge below it, rounded top corners (corner pixel ${coreChecks$lambda$7$a(sim, var59, gap)}, edge pixel ${coreChecks$lambda$7$a(
         sim, var59 + 100, gap
      )})",
      coreChecks$lambda$7$a(sim, var59, gap) < 60
         && coreChecks$lambda$7$a(sim, var59 + 100, gap) == 255
         && coreChecks$lambda$7$a(sim, var59 + 100, gap - 1) < 60,
      null,
      4,
      null
   );
}

public fun islandBench() {
   System.out.println("=== ISLAND BENCH: every shape drawn offscreen with the CPU rasteriser, no window ===");
   devData();
   val var10000: ThreadMXBean = ManagementFactory.getThreadMXBean();
   val tmx: com.sun.management.ThreadMXBean = var10000 as com.sun.management.ThreadMXBean;
   val tid: Long = Thread.currentThread().getId();
   val cfg: IslandConfig = new IslandConfig(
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
   val var4: Pair = demoCover();
   val cover: ImageBitmap = var4.component1() as ImageBitmap;
   val tint: Color = var4.component2() as Color;
   System.out.println("shape     scale   median ms   p95 ms   alloc KB/frame   frames");
   val tails: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 192}).iterator();

   while (tails.hasNext()) {
      val var38: Int = (tails.next() as java.lang.Number).intValue();

      for (IslandSurface s : CollectionsKt.listOf(
         new IslandSurface[]{
            IslandSurface.COMPACT, IslandSurface.LINE, IslandSurface.MUSIC, IslandSurface.LYRICS, IslandSurface.TOAST, IslandSurface.VOLUME, IslandSurface.MENU
         }
      )) {
         val sim: IslandSim = new IslandSim(
            var38,
            0,
            IslandConfig.copy$default(
               cfg,
               false,
               if (var44 === IslandSurface.LINE) IslandStyle.SATU_BARIS else IslandStyle.RINGKAS,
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
            ),
            1400 * var38 / 96,
            500 * var38 / 96
         );
         sim.setCover(cover);
         sim.setTint-Y2TPw74(tint);
         sim.getSource().setUrl("demo://cover");
         sim.getSource().setLyr(new LyricsState.Synced(demoLyricLines, null, 2, null));
         sim.getSource().seek(14000L);
         sim.getCore().sourceChanged();
         sim.runFor(3500L);
         switch (IslandDevKt.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
               IslandSim.hover$default(sim, 0.0F, 1, null);
               sim.runFor(1500L);
               break;
            case 2:
               IslandSim.hover$default(sim, 0.0F, 1, null);
               sim.runFor(700L);
               sim.getAct().getToggleLyrics().invoke();
               sim.runFor(1500L);
               break;
            case 3:
               sim.getCore().showToast(IslandToastKind.DOWNLOAD, "Diunduh: Langit Kertas");
               sim.runFor(900L);
               break;
            case 4:
               sim.getCore().wheel(1);
               sim.runFor(900L);
               break;
            case 5:
               IslandSim.hover$default(sim, 0.0F, 1, null);
               sim.getCore().rightDown();
               sim.runFor(900L);
            default:
         }

         val f0: IslandSurface = sim.getCore().getModel().getSurface();
         val a0: ArrayList = new ArrayList();
         var alloc: Long = 0L;
         var s0: Int = 40;

         for (int b0 = 0; b0 < frames; b0++) {
            val lastPush: IslandUiState = sim.getCore().getUi();
            lastPush.setBarsPhase(lastPush.getBarsPhase() + 0.3F);
            sim.getCore().getUi().setSweep((sim.getCore().getUi().getSweep() + 0.01F) % 1.0F);
            sim.setNow(sim.getNow() + (long)33);
            sim.getCore().advance();
         }

         s0 = 0;
         val var56: Short = 300;

         for (int g0 = 0; g0 < var56; g0++) {
            var a1: IslandUiState = sim.getCore().getUi();
            a1.setBarsPhase(a1.getBarsPhase() + 0.3F);
            sim.getCore().getUi().setSweep((sim.getCore().getUi().getSweep() + 0.013F) % 1.0F);
            a1 = sim.getCore().getUi();
            a1.setPositionMs(a1.getPositionMs() + (long)33);
            sim.setNow(sim.getNow() + (long)33);
            sim.getCore().forceFrame();
            val pushes: Long = tmx.getThreadAllocatedBytes(tid);
            val t0: Long = System.nanoTime();
            val drew: Boolean = sim.getCore().advance();
            val t0x: Double = (System.nanoTime() - t0) / 1000000.0;
            val drewx: Long = tmx.getThreadAllocatedBytes(tid);
            if (drew) {
               a0.add(t0x);
               alloc += drewx - pushes;
               s0++;
            }
         }

         CollectionsKt.sort(a0);
         val var60: Array<Any> = new Object[7];
         var60[0] = var44;
         var60[1] = var38 * 100 / 96;
         var var94: Array<Any> = var60;
         var var10001: Byte = 2;
         var var63: java.util.List = a0;
         var var67: Int = a0.size() / 2;
         var var10002: Any;
         if (0 <= var67 && var67 < var63.size()) {
            var10002 = var63.get(var67);
         } else {
            val var34: java.lang.Double = 0.0;
            var94 = var60;
            var10001 = 2;
            var10002 = var34;
         }

         var94[var10001] = var10002;
         var var95: Array<Any> = var60;
         var10001 = 3;
         var63 = a0;
         var67 = RangesKt.coerceAtMost(a0.size() * 95 / 100, a0.size() - 1);
         if (0 <= var67 && var67 < var63.size()) {
            var10002 = var63.get(var67);
         } else {
            val var91: java.lang.Double = 0.0;
            var95 = var60;
            var10001 = 3;
            var10002 = var91;
         }

         var95[var10001] = var10002;
         var60[4] = (double)alloc / 1024.0 / (double)RangesKt.coerceAtLeast(s0, 1);
         var60[5] = s0;
         var60[6] = if (f0 != var44) "  (shape was $f0)" else "";
         val var96: java.lang.String = java.lang.String.format("%-9s %4d%%   %9.2f   %6.2f   %14.1f   %d%s", Arrays.copyOf(var60, var60.length));
         System.out.println((Object)var96);
      }
   }

   System.out.println("");
   System.out.println("morph: compact -> open (frames drawn while the shape grows; 1 window change)");
   val var37: ArrayList = new ArrayList();
   val var39: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 192}).iterator();

   while (var39.hasNext()) {
      val var42: Int = (var39.next() as java.lang.Number).intValue();
      val var45: IslandSim = new IslandSim(var42, 0, cfg, 1400 * var42 / 96, 500 * var42 / 96);
      var45.setCover(cover);
      var45.setTint-Y2TPw74(tint);
      var45.getSource().setUrl("demo://cover");
      var45.getSource().setLyr(new LyricsState.Synced(demoLyricLines, null, 2, null));
      var45.getSource().playNow(false);
      var45.getCore().sourceChanged();
      var45.runFor(3500L);
      val var48: ArrayList = new ArrayList();
      IslandSim.hover$default(var45, 0.0F, 1, null);
      val var50: Int = 0;
      val var52: Long = tmx.getThreadAllocatedBytes(tid);
      var var54: Int = 0;
      val var59: Int = var45.getSink().getBoxChanges();
      val var61: Long = var45.getNow();
      var var69: Long = var61;
      var var74: Int = var45.getSink().getPresented();
      val fr: Long = var45.getNow() + 1800;

      while (sim.getNow() < end && guard++ < 9000) {
         var45.setNow(Math.max(var45.getNow(), RangesKt.coerceAtMost(var45.getCore().nextWake(), fr)));
         val var80: Long = System.nanoTime();
         if (var45.getCore().advance()) {
            var48.add((double)(System.nanoTime() - var80) / 1000000.0);
            var54++;
         }

         if (var45.getSink().getPresented() != var74) {
            var74 = var45.getSink().getPresented();
            var69 = var45.getNow();
         }
      }

      var37.add(var69 - var61);
      val var76: Long = tmx.getThreadAllocatedBytes(tid);
      CollectionsKt.sort(var48);
      val var27: Array<Any> = new Object[8];
      var27[0] = var42 * 100 / 96;
      var27[1] = var54;
      var27[2] = CollectionsKt.last(var37);
      var var98: Array<Any> = var27;
      var var103: Byte = 3;
      var var84: java.util.List = var48;
      var var29: Int = var48.size() / 2;
      var var106: Any;
      if (0 <= var29 && var29 < var84.size()) {
         var106 = var84.get(var29);
      } else {
         val var92: java.lang.Double = 0.0;
         var98 = var27;
         var103 = 3;
         var106 = var92;
      }

      var98[var103] = var106;
      var var99: Array<Any> = var27;
      var103 = 4;
      var84 = var48;
      var29 = RangesKt.coerceAtMost(var48.size() * 95 / 100, var48.size() - 1);
      if (0 <= var29 && var29 < var84.size()) {
         var106 = var84.get(var29);
      } else {
         val var93: java.lang.Double = 0.0;
         var99 = var27;
         var103 = 4;
         var106 = var93;
      }

      var99[var103] = var106;
      var106 = CollectionsKt.lastOrNull(var48) as java.lang.Double;
      var27[5] = java.lang.Double.valueOf((double)(var106 ?: 0.0));
      var27[6] = (double)(var76 - var52) / 1024.0 / (double)RangesKt.coerceAtLeast(var54, 1);
      var27[7] = var45.getSink().getBoxChanges() - var59;
      val var100: java.lang.String = java.lang.String.format(
         "  %d%%: %d frames in 1800 ms (the spring's last pixel change %d ms after the hover), median %.2f ms, p95 %.2f ms, max %.2f ms, %.1f KB per frame, window changes %d",
         Arrays.copyOf(var27, var27.length)
      );
      System.out.println((Object)var100);
   }

   System.out.println("");
   System.out.println("while playing: frames drawn and window updates (UpdateLayeredWindow calls) per second, 10 s, settled");

   for (int level = 0; level < 3; level++) {
      for (boolean open : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
         val var49: IslandSim = new IslandSim(96, var40, cfg, 0, 0, 24, null);
         var49.setCover(cover);
         var49.setTint-Y2TPw74(tint);
         var49.getSource().setUrl("demo://cover");
         var49.getSource().setLyr(new LyricsState.Synced(demoLyricLines, null, 2, null));
         var49.getSource().seek(500L);
         var49.getCore().sourceChanged();
         var49.runFor(5500L);
         if (var47) {
            IslandSim.hover$default(var49, 0.0F, 1, null);
            var49.runFor(1800L);
         }

         val var51: Long = var49.getCore().getFrames();
         val p0: Int = var49.getSink().getPresented();
         val var55: Long = var49.getCore().getSkipped();
         val var62: Int = var49.getSink().getBoxChanges();
         val var65: Long = tmx.getThreadAllocatedBytes(tid);
         var49.runFor(10000L);
         val a1x: Long = tmx.getThreadAllocatedBytes(tid);
         val var75: Long = var49.getCore().getFrames() - var51;
         val var79: Array<Any> = new Object[]{
            var40,
            if (var47) "open music view" else "compact (bars)",
            (double)var75 / 10.0,
            (double)(var49.getSink().getPresented() - p0) / 10.0,
            var49.getCore().getSkipped() - var55,
            var49.getSink().getBoxChanges() - var62,
            (double)(a1x - var65) / 1024.0 / (double)RangesKt.coerceAtLeast(var75, 1L)
         };
         val var101: java.lang.String = java.lang.String.format(
            "  level %d, %-16s frames %5.1f/s, window updates %5.1f/s, identical frames skipped %d, window geometry changes %d, %.1f KB allocated per frame",
            Arrays.copyOf(var79, var79.length)
         );
         System.out.println((Object)var101);
      }
   }

   System.out.println("");
   System.out.println("idle: simulated 60 s with no input");
   islandBench$idle$default(cfg, "HIDDEN (switched off)", 0, IslandDevKt::islandBench$lambda$6, 4, null);
   islandBench$idle$default(cfg, "HIDDEN (nothing queued)", 0, IslandDevKt::islandBench$lambda$7, 4, null);
   islandBench$idle$default(cfg, "COMPACT, paused", 0, IslandDevKt::islandBench$lambda$8, 4, null);
   islandBench$idle$default(cfg, "COMPACT, paused, one-line style", 0, IslandDevKt::islandBench$lambda$9, 4, null);
   islandBench$idle$default(cfg, "HOT ZONE (Tersembunyi)", 0, IslandDevKt::islandBench$lambda$10, 4, null);
   islandBench$idle(cfg, "COMPACT, playing, level 2 (static bars)", 2, IslandDevKt::islandBench$lambda$11);
   System.out.println("=== ISLAND BENCH done ===");
   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

public fun islandSelfTest() {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
   //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
   //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
   //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
   //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
   //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
   //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.<init>(InvocationExprent.java:136)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:490)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:134)
   //
   // Bytecode:
   // 000: ldc_w "=== ISLAND SELFTEST: the real layered window, only at x=-32000 (outside every monitor), never shown on a screen ==="
   // 003: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 006: swap
   // 007: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 00a: invokestatic com/auralys/desktop/island/IslandDevKt.devData ()V
   // 00d: new com/auralys/desktop/island/Checks
   // 010: dup
   // 011: invokespecial com/auralys/desktop/island/Checks.<init> ()V
   // 014: astore 0
   // 015: ldc_w "os.name"
   // 018: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 01b: dup
   // 01c: ifnonnull 023
   // 01f: pop
   // 020: ldc_w ""
   // 023: ldc_w "Windows"
   // 026: bipush 0
   // 027: bipush 2
   // 028: aconst_null
   // 029: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 02c: ifne 048
   // 02f: ldc_w "not Windows: skipped"
   // 032: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 035: swap
   // 036: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 039: bipush 0
   // 03a: invokestatic java/lang/System.exit (I)V
   // 03d: new java/lang/RuntimeException
   // 040: dup
   // 041: ldc_w "System.exit returned normally, while it was supposed to halt JVM."
   // 044: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
   // 047: athrow
   // 048: new com/auralys/desktop/island/FakeSource
   // 04b: dup
   // 04c: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$0 ()J, ()Ljava/lang/Long; ]
   // 051: invokespecial com/auralys/desktop/island/FakeSource.<init> (Lkotlin/jvm/functions/Function0;)V
   // 054: astore 1
   // 055: new com/auralys/desktop/island/IslandActions
   // 058: dup
   // 059: invokespecial com/auralys/desktop/island/IslandActions.<init> ()V
   // 05c: astore 2
   // 05d: bipush 4
   // 05e: newarray 10
   // 060: astore 3
   // 061: new kotlin/jvm/internal/Ref$FloatRef
   // 064: dup
   // 065: invokespecial kotlin/jvm/internal/Ref$FloatRef.<init> ()V
   // 068: astore 4
   // 06a: aload 4
   // 06c: ldc_w -1.0
   // 06f: putfield kotlin/jvm/internal/Ref$FloatRef.element F
   // 072: aload 2
   // 073: aload 3
   // 074: invokedynamic invoke ([I)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$1 ([I)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 079: invokevirtual com/auralys/desktop/island/IslandActions.setOpenApp (Lkotlin/jvm/functions/Function0;)V
   // 07c: aload 2
   // 07d: aload 3
   // 07e: invokedynamic invoke ([I)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$2 ([I)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 083: invokevirtual com/auralys/desktop/island/IslandActions.setToggle (Lkotlin/jvm/functions/Function0;)V
   // 086: aload 2
   // 087: aload 3
   // 088: aload 4
   // 08a: invokedynamic invoke ([ILkotlin/jvm/internal/Ref$FloatRef;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$3 ([ILkotlin/jvm/internal/Ref$FloatRef;F)Lkotlin/Unit;, (Ljava/lang/Float;)Lkotlin/Unit; ]
   // 08f: invokevirtual com/auralys/desktop/island/IslandActions.setSetVolume (Lkotlin/jvm/functions/Function1;)V
   // 092: aload 2
   // 093: aload 3
   // 094: invokedynamic invoke ([I)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$4 ([I)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 099: invokevirtual com/auralys/desktop/island/IslandActions.setOpenSettings (Lkotlin/jvm/functions/Function0;)V
   // 09c: new kotlin/jvm/internal/Ref$ObjectRef
   // 09f: dup
   // 0a0: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
   // 0a3: astore 5
   // 0a5: aload 5
   // 0a7: new com/auralys/desktop/island/IslandConfig
   // 0aa: dup
   // 0ab: bipush 0
   // 0ac: aconst_null
   // 0ad: bipush 0
   // 0ae: bipush 0
   // 0af: bipush 0
   // 0b0: bipush 0
   // 0b1: bipush 0
   // 0b2: bipush 0
   // 0b3: aconst_null
   // 0b4: bipush 0
   // 0b5: bipush 0
   // 0b6: aconst_null
   // 0b7: bipush 0
   // 0b8: bipush 0
   // 0b9: bipush 0
   // 0ba: bipush 0
   // 0bb: bipush 0
   // 0bc: lconst_0
   // 0bd: lconst_0
   // 0be: bipush 0
   // 0bf: bipush 0
   // 0c0: bipush 0
   // 0c1: bipush 0
   // 0c2: bipush 0
   // 0c3: bipush 0
   // 0c4: bipush 0
   // 0c5: bipush 0
   // 0c6: aconst_null
   // 0c7: aconst_null
   // 0c8: aconst_null
   // 0c9: bipush 0
   // 0ca: bipush 0
   // 0cb: bipush 0
   // 0cc: bipush 0
   // 0cd: bipush 0
   // 0ce: bipush 0
   // 0cf: bipush 0
   // 0d0: bipush 0
   // 0d1: bipush 0
   // 0d2: bipush 0
   // 0d3: sipush -193
   // 0d6: sipush 255
   // 0d9: aconst_null
   // 0da: invokespecial com/auralys/desktop/island/IslandConfig.<init> (ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0dd: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 0e0: new kotlin/jvm/internal/Ref$ObjectRef
   // 0e3: dup
   // 0e4: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
   // 0e7: astore 6
   // 0e9: bipush 0
   // 0ea: istore 7
   // 0ec: aload 1
   // 0ed: aload 2
   // 0ee: aload 5
   // 0f0: aload 6
   // 0f2: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$newRunner (Lcom/auralys/desktop/island/FakeSource;Lcom/auralys/desktop/island/IslandActions;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)Lcom/auralys/desktop/island/IslandRunner;
   // 0f5: astore 8
   // 0f7: aload 8
   // 0f9: invokevirtual com/auralys/desktop/island/IslandRunner.start ()V
   // 0fc: invokestatic java/lang/System.currentTimeMillis ()J
   // 0ff: sipush 2500
   // 102: i2l
   // 103: ladd
   // 104: lstore 9
   // 106: invokestatic java/lang/System.currentTimeMillis ()J
   // 109: lload 9
   // 10b: lcmp
   // 10c: ifge 120
   // 10f: aload 8
   // 111: invokevirtual com/auralys/desktop/island/IslandRunner.isReady ()Z
   // 114: ifne 120
   // 117: ldc2_w 10
   // 11a: invokestatic java/lang/Thread.sleep (J)V
   // 11d: goto 106
   // 120: aload 8
   // 122: aload 1
   // 123: invokedynamic invoke (Lcom/auralys/desktop/island/FakeSource;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$10$0 (Lcom/auralys/desktop/island/FakeSource;Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit;, (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit; ]
   // 128: invokevirtual com/auralys/desktop/island/IslandRunner.post (Lkotlin/jvm/functions/Function1;)V
   // 12b: invokestatic java/lang/System.currentTimeMillis ()J
   // 12e: lload 9
   // 130: lcmp
   // 131: ifge 150
   // 134: aload 8
   // 136: invokevirtual com/auralys/desktop/island/IslandRunner.isReady ()Z
   // 139: ifeq 147
   // 13c: aload 8
   // 13e: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 141: invokevirtual com/auralys/desktop/island/IslandWindow.isVisible ()Z
   // 144: ifne 150
   // 147: ldc2_w 10
   // 14a: invokestatic java/lang/Thread.sleep (J)V
   // 14d: goto 12b
   // 150: ldc2_w 300
   // 153: invokestatic java/lang/Thread.sleep (J)V
   // 156: aload 8
   // 158: invokevirtual com/auralys/desktop/island/IslandRunner.requestStop ()V
   // 15b: aload 8
   // 15d: ldc2_w 2500
   // 160: invokevirtual com/auralys/desktop/island/IslandRunner.join (J)V
   // 163: nop
   // 164: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 167: pop
   // 168: ldc2_w 250
   // 16b: invokestatic java/lang/Thread.sleep (J)V
   // 16e: getstatic com/auralys/desktop/island/IslandWindow.Companion Lcom/auralys/desktop/island/IslandWindow$Companion;
   // 171: invokevirtual com/auralys/desktop/island/IslandWindow$Companion.resourceCounts ()Lkotlin/Triple;
   // 174: astore 7
   // 176: aload 7
   // 178: invokevirtual kotlin/Triple.getFirst ()Ljava/lang/Object;
   // 17b: aload 7
   // 17d: invokevirtual kotlin/Triple.getSecond ()Ljava/lang/Object;
   // 180: aload 7
   // 182: invokevirtual kotlin/Triple.getThird ()Ljava/lang/Object;
   // 185: invokedynamic makeConcatWithConstants (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "resources before (after the warm-up round): handles=\u0001 gdi=\u0001 user=\u0001" ]
   // 18a: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 18d: swap
   // 18e: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 191: aload 1
   // 192: aload 2
   // 193: aload 5
   // 195: aload 6
   // 197: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$newRunner (Lcom/auralys/desktop/island/FakeSource;Lcom/auralys/desktop/island/IslandActions;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)Lcom/auralys/desktop/island/IslandRunner;
   // 19a: astore 8
   // 19c: invokestatic java/lang/System.currentTimeMillis ()J
   // 19f: lstore 9
   // 1a1: nop
   // 1a2: aload 8
   // 1a4: invokevirtual com/auralys/desktop/island/IslandRunner.start ()V
   // 1a7: aload 0
   // 1a8: ldc_w "window: the island thread starts and the window is created"
   // 1ab: ldc2_w 2000
   // 1ae: ldc_w "ready"
   // 1b1: aload 8
   // 1b3: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$13 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 1b8: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 1bb: aconst_null
   // 1bc: bipush 4
   // 1bd: aconst_null
   // 1be: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1c1: aload 8
   // 1c3: aload 1
   // 1c4: invokedynamic invoke (Lcom/auralys/desktop/island/FakeSource;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$14 (Lcom/auralys/desktop/island/FakeSource;Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit;, (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit; ]
   // 1c9: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$onThread (Lcom/auralys/desktop/island/IslandRunner;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
   // 1cc: pop
   // 1cd: aload 0
   // 1ce: ldc_w "window: a song makes the window visible (at the test position only)"
   // 1d1: ldc2_w 1500
   // 1d4: ldc_w "visible"
   // 1d7: aload 8
   // 1d9: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$15 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 1de: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 1e1: aconst_null
   // 1e2: bipush 4
   // 1e3: aconst_null
   // 1e4: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e7: ldc2_w 1000
   // 1ea: ldc_w "opaque pixel"
   // 1ed: aload 8
   // 1ef: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$16 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 1f4: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 1f7: pop
   // 1f8: aload 8
   // 1fa: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1fd: invokevirtual com/auralys/desktop/island/IslandCore.getBox ()Lcom/auralys/desktop/island/BoxPx;
   // 200: astore 11
   // 202: aload 0
   // 203: aload 11
   // 205: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/BoxPx;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: placed at x=-32000.. y=-32000, far outside every monitor (box \u0001)" ]
   // 20a: aload 11
   // 20c: ifnull 23a
   // 20f: aload 11
   // 211: invokevirtual com/auralys/desktop/island/BoxPx.getY ()I
   // 214: sipush -32000
   // 217: if_icmpne 23a
   // 21a: aload 11
   // 21c: invokevirtual com/auralys/desktop/island/BoxPx.getX ()I
   // 21f: sipush -30000
   // 222: if_icmpge 23a
   // 225: aload 11
   // 227: invokevirtual com/auralys/desktop/island/BoxPx.getX ()I
   // 22a: aload 11
   // 22c: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 22f: iadd
   // 230: sipush -30000
   // 233: if_icmpge 23a
   // 236: bipush 1
   // 237: goto 23b
   // 23a: bipush 0
   // 23b: aconst_null
   // 23c: bipush 4
   // 23d: aconst_null
   // 23e: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 241: aload 8
   // 243: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 246: invokevirtual com/auralys/desktop/island/IslandWindow.nativeRect ()[I
   // 249: astore 12
   // 24b: aload 0
   // 24c: aload 12
   // 24e: dup
   // 24f: ifnull 258
   // 252: invokestatic kotlin/collections/ArraysKt.toList ([I)Ljava/util/List;
   // 255: goto 25a
   // 258: pop
   // 259: aconst_null
   // 25a: aload 11
   // 25c: dup
   // 25d: ifnull 269
   // 260: invokevirtual com/auralys/desktop/island/BoxPx.getX ()I
   // 263: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 266: goto 26b
   // 269: pop
   // 26a: aconst_null
   // 26b: aload 11
   // 26d: dup
   // 26e: ifnull 27a
   // 271: invokevirtual com/auralys/desktop/island/BoxPx.getY ()I
   // 274: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 277: goto 27c
   // 27a: pop
   // 27b: aconst_null
   // 27c: aload 11
   // 27e: dup
   // 27f: ifnull 28b
   // 282: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 285: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 288: goto 28d
   // 28b: pop
   // 28c: aconst_null
   // 28d: aload 11
   // 28f: dup
   // 290: ifnull 29c
   // 293: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 296: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 299: goto 29e
   // 29c: pop
   // 29d: aconst_null
   // 29e: invokedynamic makeConcatWithConstants (Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: Windows itself reports the rectangle \u0001 = the box (\u0001, \u0001, +\u0001, +\u0001) and the window as visible" ]
   // 2a3: aload 12
   // 2a5: ifnull 2f6
   // 2a8: aload 11
   // 2aa: ifnull 2f6
   // 2ad: aload 12
   // 2af: bipush 0
   // 2b0: iaload
   // 2b1: aload 11
   // 2b3: invokevirtual com/auralys/desktop/island/BoxPx.getX ()I
   // 2b6: if_icmpne 2f6
   // 2b9: aload 12
   // 2bb: bipush 1
   // 2bc: iaload
   // 2bd: aload 11
   // 2bf: invokevirtual com/auralys/desktop/island/BoxPx.getY ()I
   // 2c2: if_icmpne 2f6
   // 2c5: aload 12
   // 2c7: bipush 2
   // 2c8: iaload
   // 2c9: aload 12
   // 2cb: bipush 0
   // 2cc: iaload
   // 2cd: isub
   // 2ce: aload 11
   // 2d0: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2d3: if_icmpne 2f6
   // 2d6: aload 12
   // 2d8: bipush 3
   // 2d9: iaload
   // 2da: aload 12
   // 2dc: bipush 1
   // 2dd: iaload
   // 2de: isub
   // 2df: aload 11
   // 2e1: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2e4: if_icmpne 2f6
   // 2e7: aload 8
   // 2e9: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 2ec: invokevirtual com/auralys/desktop/island/IslandWindow.nativeVisible ()Z
   // 2ef: ifeq 2f6
   // 2f2: bipush 1
   // 2f3: goto 2f7
   // 2f6: bipush 0
   // 2f7: aconst_null
   // 2f8: bipush 4
   // 2f9: aconst_null
   // 2fa: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2fd: aload 8
   // 2ff: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 302: invokevirtual com/auralys/desktop/island/IslandWindow.nativeExStyle ()I
   // 305: istore 13
   // 307: aload 0
   // 308: iload 13
   // 30a: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
   // 30d: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: extended style has LAYERED, TOPMOST, TOOLWINDOW and NOACTIVATE (0x\u0001): no focus, no taskbar button, no Alt+Tab entry" ]
   // 312: iload 13
   // 314: ldc_w 134742152
   // 317: iand
   // 318: ldc_w 134742152
   // 31b: if_icmpne 322
   // 31e: bipush 1
   // 31f: goto 323
   // 322: bipush 0
   // 323: aconst_null
   // 324: bipush 4
   // 325: aconst_null
   // 326: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 329: ldc2_w 1500
   // 32c: ldc_w "entrance finished"
   // 32f: aload 8
   // 331: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$17 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 336: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 339: pop
   // 33a: aload 11
   // 33c: ifnull 3be
   // 33f: bipush 0
   // 340: bipush 6
   // 342: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 345: checkcast java/lang/Iterable
   // 348: astore 15
   // 34a: bipush 0
   // 34b: istore 16
   // 34d: aload 15
   // 34f: astore 17
   // 351: new java/util/ArrayList
   // 354: dup
   // 355: aload 15
   // 357: bipush 10
   // 359: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 35c: invokespecial java/util/ArrayList.<init> (I)V
   // 35f: checkcast java/util/Collection
   // 362: astore 18
   // 364: bipush 0
   // 365: istore 19
   // 367: aload 17
   // 369: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 36e: astore 20
   // 370: aload 20
   // 372: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 377: ifeq 3b5
   // 37a: aload 20
   // 37c: checkcast kotlin/collections/IntIterator
   // 37f: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 382: istore 21
   // 384: aload 18
   // 386: iload 21
   // 388: istore 22
   // 38a: astore 33
   // 38c: bipush 0
   // 38d: istore 23
   // 38f: ldc2_w 15
   // 392: invokestatic java/lang/Thread.sleep (J)V
   // 395: aload 8
   // 397: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 39a: aload 11
   // 39c: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 39f: bipush 2
   // 3a0: idiv
   // 3a1: bipush 17
   // 3a3: invokevirtual com/auralys/desktop/island/IslandWindow.readPixel (II)I
   // 3a6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 3a9: aload 33
   // 3ab: swap
   // 3ac: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 3b1: pop
   // 3b2: goto 370
   // 3b5: aload 18
   // 3b7: checkcast java/util/List
   // 3ba: nop
   // 3bb: goto 3c5
   // 3be: bipush 0
   // 3bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 3c2: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 3c5: astore 14
   // 3c7: aload 14
   // 3c9: checkcast java/lang/Iterable
   // 3cc: astore 17
   // 3ce: bipush 0
   // 3cf: istore 18
   // 3d1: aload 17
   // 3d3: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 3d8: astore 19
   // 3da: aload 19
   // 3dc: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 3e1: ifne 3e8
   // 3e4: aconst_null
   // 3e5: goto 44c
   // 3e8: aload 19
   // 3ea: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 3ef: astore 20
   // 3f1: aload 19
   // 3f3: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 3f8: ifne 400
   // 3fb: aload 20
   // 3fd: goto 44c
   // 400: aload 20
   // 402: checkcast java/lang/Number
   // 405: invokevirtual java/lang/Number.intValue ()I
   // 408: istore 21
   // 40a: bipush 0
   // 40b: istore 22
   // 40d: iload 21
   // 40f: bipush 24
   // 411: iushr
   // 412: istore 21
   // 414: aload 19
   // 416: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 41b: astore 22
   // 41d: aload 22
   // 41f: checkcast java/lang/Number
   // 422: invokevirtual java/lang/Number.intValue ()I
   // 425: istore 23
   // 427: bipush 0
   // 428: istore 24
   // 42a: iload 23
   // 42c: bipush 24
   // 42e: iushr
   // 42f: istore 23
   // 431: iload 21
   // 433: iload 23
   // 435: if_icmpge 440
   // 438: aload 22
   // 43a: astore 20
   // 43c: iload 23
   // 43e: istore 21
   // 440: aload 19
   // 442: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 447: ifne 414
   // 44a: aload 20
   // 44c: checkcast java/lang/Integer
   // 44f: dup
   // 450: ifnull 459
   // 453: invokevirtual java/lang/Integer.intValue ()I
   // 456: goto 45b
   // 459: pop
   // 45a: bipush 0
   // 45b: istore 15
   // 45d: aload 11
   // 45f: ifnull 475
   // 462: aload 8
   // 464: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 467: bipush 0
   // 468: aload 11
   // 46a: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 46d: bipush 1
   // 46e: isub
   // 46f: invokevirtual com/auralys/desktop/island/IslandWindow.readPixel (II)I
   // 472: goto 476
   // 475: bipush -1
   // 476: istore 16
   // 478: iload 15
   // 47a: bipush 24
   // 47c: iushr
   // 47d: sipush 255
   // 480: if_icmpeq 50e
   // 483: aload 11
   // 485: ifnull 50e
   // 488: bipush 0
   // 489: bipush 40
   // 48b: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 48e: checkcast kotlin/ranges/IntProgression
   // 491: bipush 3
   // 492: invokestatic kotlin/ranges/RangesKt.step (Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;
   // 495: checkcast java/lang/Iterable
   // 498: ldc_w " "
   // 49b: checkcast java/lang/CharSequence
   // 49e: aconst_null
   // 49f: aconst_null
   // 4a0: bipush 0
   // 4a1: aconst_null
   // 4a2: aload 8
   // 4a4: aload 11
   // 4a6: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;Lcom/auralys/desktop/island/BoxPx;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$20 (Lcom/auralys/desktop/island/IslandRunner;Lcom/auralys/desktop/island/BoxPx;I)Ljava/lang/CharSequence;, (Ljava/lang/Integer;)Ljava/lang/CharSequence; ]
   // 4ab: bipush 30
   // 4ad: aconst_null
   // 4ae: invokestatic kotlin/collections/CollectionsKt.joinToString$default (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
   // 4b1: astore 17
   // 4b3: invokestatic java/lang/System.currentTimeMillis ()J
   // 4b6: lload 9
   // 4b8: lsub
   // 4b9: aload 11
   // 4bb: aload 8
   // 4bd: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4c0: invokevirtual com/auralys/desktop/island/IslandCore.getFrames ()J
   // 4c3: aload 8
   // 4c5: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4c8: invokevirtual com/auralys/desktop/island/IslandCore.getPushes ()J
   // 4cb: aload 8
   // 4cd: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4d0: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 4d3: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 4d6: aload 8
   // 4d8: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4db: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 4de: invokevirtual com/auralys/desktop/island/IslandUiState.getEntered ()Z
   // 4e1: aload 8
   // 4e3: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4e6: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 4e9: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 4ec: getstatic com/auralys/desktop/island/IslandTheme.INSTANCE Lcom/auralys/desktop/island/IslandTheme;
   // 4ef: invokevirtual com/auralys/desktop/island/IslandTheme.getP ()Lcom/auralys/desktop/island/IslandPalette;
   // 4f2: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 4f5: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 4f8: if_acmpne 4ff
   // 4fb: bipush 1
   // 4fc: goto 500
   // 4ff: bipush 0
   // 500: aload 17
   // 502: invokedynamic makeConcatWithConstants (JLcom/auralys/desktop/island/BoxPx;JJLcom/auralys/desktop/island/IslandSurface;ZFZLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "   (diagnostic) t=\u0001 ms, box \u0001, frames=\u0001 pushes=\u0001 surface=\u0001 entered=\u0001 spin=\u0001 theme=\u0001; \u0001" ]
   // 507: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 50a: swap
   // 50b: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 50e: aload 0
   // 50f: iload 15
   // 511: invokestatic kotlin/UInt.constructor-impl (I)I
   // 514: bipush 16
   // 516: invokestatic kotlin/text/UStringsKt.toString-V7xB4Y4 (II)Ljava/lang/String;
   // 519: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: pixel read back from our own DIB: middle of the pill is opaque and dark (\u0001)" ]
   // 51e: iload 15
   // 520: bipush 24
   // 522: iushr
   // 523: sipush 255
   // 526: if_icmpne 53b
   // 529: iload 15
   // 52b: bipush 16
   // 52d: ishr
   // 52e: sipush 255
   // 531: iand
   // 532: bipush 60
   // 534: if_icmpge 53b
   // 537: bipush 1
   // 538: goto 53c
   // 53b: bipush 0
   // 53c: aconst_null
   // 53d: bipush 4
   // 53e: aconst_null
   // 53f: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 542: aload 0
   // 543: iload 16
   // 545: invokestatic kotlin/UInt.constructor-impl (I)I
   // 548: bipush 16
   // 54a: invokestatic kotlin/text/UStringsKt.toString-V7xB4Y4 (II)Ljava/lang/String;
   // 54d: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: pixel read back: far corner is fully transparent, so clicks fall through (\u0001)" ]
   // 552: iload 16
   // 554: bipush 24
   // 556: iushr
   // 557: ifne 55e
   // 55a: bipush 1
   // 55b: goto 55f
   // 55e: bipush 0
   // 55f: aconst_null
   // 560: bipush 4
   // 561: aconst_null
   // 562: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 565: aload 8
   // 567: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 56a: astore 17
   // 56c: aload 17
   // 56e: sipush 512
   // 571: lconst_0
   // 572: aload 17
   // 574: aload 11
   // 576: dup
   // 577: ifnull 580
   // 57a: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 57d: goto 583
   // 580: pop
   // 581: bipush 100
   // 583: bipush 2
   // 584: idiv
   // 585: bipush 14
   // 587: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 58a: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 58d: aload 0
   // 58e: ldc_w "input: a pointer resting on the pill opens it (WM_MOUSEMOVE -> hover -> 120 ms -> music view)"
   // 591: ldc2_w 1500
   // 594: ldc_w "open"
   // 597: aload 8
   // 599: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$21 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 59e: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 5a1: aconst_null
   // 5a2: bipush 4
   // 5a3: aconst_null
   // 5a4: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 5a7: aload 8
   // 5a9: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 5ac: invokevirtual com/auralys/desktop/island/IslandCore.getBox ()Lcom/auralys/desktop/island/BoxPx;
   // 5af: astore 18
   // 5b1: aload 0
   // 5b2: aload 18
   // 5b4: dup
   // 5b5: ifnull 5c1
   // 5b8: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 5bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 5be: goto 5c3
   // 5c1: pop
   // 5c2: aconst_null
   // 5c3: aload 18
   // 5c5: dup
   // 5c6: ifnull 5d2
   // 5c9: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 5cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 5cf: goto 5d4
   // 5d2: pop
   // 5d3: aconst_null
   // 5d4: invokedynamic makeConcatWithConstants (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: the window grew with the shape (\u0001 x \u0001)" ]
   // 5d9: aload 18
   // 5db: ifnull 5f8
   // 5de: aload 18
   // 5e0: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 5e3: sipush 400
   // 5e6: if_icmple 5f8
   // 5e9: aload 18
   // 5eb: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 5ee: sipush 150
   // 5f1: if_icmple 5f8
   // 5f4: bipush 1
   // 5f5: goto 5f9
   // 5f8: bipush 0
   // 5f9: aconst_null
   // 5fa: bipush 4
   // 5fb: aconst_null
   // 5fc: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 5ff: aload 18
   // 601: ifnull 65a
   // 604: aload 18
   // 606: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 609: sipush 432
   // 60c: isub
   // 60d: bipush 2
   // 60e: idiv
   // 60f: istore 19
   // 611: ldc2_w 250
   // 614: invokestatic java/lang/Thread.sleep (J)V
   // 617: aload 17
   // 619: sipush 513
   // 61c: lconst_1
   // 61d: aload 17
   // 61f: iload 19
   // 621: bipush 48
   // 623: iadd
   // 624: bipush 48
   // 626: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 629: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 62c: aload 17
   // 62e: sipush 514
   // 631: lconst_0
   // 632: aload 17
   // 634: iload 19
   // 636: bipush 48
   // 638: iadd
   // 639: bipush 48
   // 63b: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 63e: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 641: aload 0
   // 642: ldc_w "input: a click on the cover asks the app to open (WM_LBUTTONDOWN/UP -> Compose tap)"
   // 645: ldc2_w 1500
   // 648: ldc_w "cover tap"
   // 64b: aload 3
   // 64c: invokedynamic invoke ([I)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$22 ([I)Z, ()Ljava/lang/Boolean; ]
   // 651: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 654: aconst_null
   // 655: bipush 4
   // 656: aconst_null
   // 657: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 65a: aload 18
   // 65c: ifnull 6f4
   // 65f: aload 18
   // 661: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 664: sipush 432
   // 667: isub
   // 668: bipush 2
   // 669: idiv
   // 66a: istore 19
   // 66c: aload 17
   // 66e: sipush 513
   // 671: lconst_1
   // 672: aload 17
   // 674: iload 19
   // 676: sipush 300
   // 679: iadd
   // 67a: bipush 4
   // 67b: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 67e: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 681: aload 17
   // 683: sipush 514
   // 686: lconst_0
   // 687: aload 17
   // 689: iload 19
   // 68b: sipush 300
   // 68e: iadd
   // 68f: bipush 4
   // 690: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 693: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 696: aload 0
   // 697: ldc_w "input: a tap on the body of the open island pins it (parent of the buttons gets only what they leave)"
   // 69a: ldc2_w 1500
   // 69d: ldc_w "pin"
   // 6a0: aload 8
   // 6a2: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$23 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 6a7: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 6aa: aconst_null
   // 6ab: bipush 4
   // 6ac: aconst_null
   // 6ad: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 6b0: aload 17
   // 6b2: sipush 513
   // 6b5: lconst_1
   // 6b6: aload 17
   // 6b8: iload 19
   // 6ba: sipush 300
   // 6bd: iadd
   // 6be: bipush 4
   // 6bf: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 6c2: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 6c5: aload 17
   // 6c7: sipush 514
   // 6ca: lconst_0
   // 6cb: aload 17
   // 6cd: iload 19
   // 6cf: sipush 300
   // 6d2: iadd
   // 6d3: bipush 4
   // 6d4: invokevirtual com/auralys/desktop/island/IslandWindow.makeLParam (II)J
   // 6d7: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 6da: aload 0
   // 6db: ldc_w "input: a second tap lets go of the pin"
   // 6de: ldc2_w 1500
   // 6e1: ldc_w "unpin"
   // 6e4: aload 8
   // 6e6: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$24 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 6eb: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 6ee: aconst_null
   // 6ef: bipush 4
   // 6f0: aconst_null
   // 6f1: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 6f4: aload 17
   // 6f6: sipush 519
   // 6f9: lconst_0
   // 6fa: lconst_0
   // 6fb: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 6fe: aload 0
   // 6ff: ldc_w "input: a middle click toggles play/pause"
   // 702: ldc2_w 1000
   // 705: ldc_w "middle"
   // 708: aload 3
   // 709: invokedynamic invoke ([I)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$25 ([I)Z, ()Ljava/lang/Boolean; ]
   // 70e: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 711: aconst_null
   // 712: bipush 4
   // 713: aconst_null
   // 714: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 717: aload 17
   // 719: sipush 522
   // 71c: ldc2_w 7864320
   // 71f: lconst_0
   // 720: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 723: ldc2_w 1000
   // 726: ldc_w "wheel"
   // 729: aload 3
   // 72a: invokedynamic invoke ([I)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$26 ([I)Z, ()Ljava/lang/Boolean; ]
   // 72f: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 732: istore 19
   // 734: aload 0
   // 735: aload 4
   // 737: getfield kotlin/jvm/internal/Ref$FloatRef.element F
   // 73a: invokedynamic makeConcatWithConstants (F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "input: one wheel notch up raises the volume by 5 percent (got \u0001)" ]
   // 73f: iload 19
   // 741: ifeq 75b
   // 744: aload 4
   // 746: getfield kotlin/jvm/internal/Ref$FloatRef.element F
   // 749: ldc_w 0.75
   // 74c: fsub
   // 74d: invokestatic java/lang/Math.abs (F)F
   // 750: ldc_w 0.001
   // 753: fcmpg
   // 754: ifge 75b
   // 757: bipush 1
   // 758: goto 75c
   // 75b: bipush 0
   // 75c: aconst_null
   // 75d: bipush 4
   // 75e: aconst_null
   // 75f: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 762: aload 17
   // 764: sipush 516
   // 767: lconst_0
   // 768: lconst_0
   // 769: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 76c: aload 0
   // 76d: ldc_w "input: a right click opens the little menu"
   // 770: ldc2_w 1000
   // 773: ldc_w "menu"
   // 776: aload 8
   // 778: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$27 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 77d: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 780: aconst_null
   // 781: bipush 4
   // 782: aconst_null
   // 783: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 786: aload 17
   // 788: sipush 675
   // 78b: lconst_0
   // 78c: lconst_0
   // 78d: invokevirtual com/auralys/desktop/island/IslandWindow.postForTest (IJJ)V
   // 790: aload 0
   // 791: ldc_w "input: the pointer leaving closes it again after about 600 ms (WM_MOUSELEAVE)"
   // 794: ldc2_w 1800
   // 797: ldc_w "close"
   // 79a: aload 8
   // 79c: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$28 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 7a1: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 7a4: aconst_null
   // 7a5: bipush 4
   // 7a6: aconst_null
   // 7a7: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 7aa: aload 0
   // 7ab: ldc_w "window: nothing went wrong inside (no fault)"
   // 7ae: aload 6
   // 7b0: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 7b3: ifnonnull 7c2
   // 7b6: aload 8
   // 7b8: invokevirtual com/auralys/desktop/island/IslandRunner.isAlive ()Z
   // 7bb: ifeq 7c2
   // 7be: bipush 1
   // 7bf: goto 7c3
   // 7c2: bipush 0
   // 7c3: aload 6
   // 7c5: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 7c8: checkcast java/lang/String
   // 7cb: dup
   // 7cc: ifnonnull 7d3
   // 7cf: pop
   // 7d0: ldc_w ""
   // 7d3: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 7d6: bipush 0
   // 7d7: istore 20
   // 7d9: bipush 0
   // 7da: istore 21
   // 7dc: aload 8
   // 7de: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 7e1: invokevirtual com/auralys/desktop/island/IslandWindow.getUlwCalls ()I
   // 7e4: istore 22
   // 7e6: invokestatic java/lang/System.currentTimeMillis ()J
   // 7e9: sipush 3500
   // 7ec: i2l
   // 7ed: ladd
   // 7ee: lstore 23
   // 7f0: invokestatic java/lang/System.currentTimeMillis ()J
   // 7f3: lload 23
   // 7f5: lcmp
   // 7f6: ifge 829
   // 7f9: iload 21
   // 7fb: bipush 3
   // 7fc: if_icmpge 829
   // 7ff: ldc2_w 100
   // 802: invokestatic java/lang/Thread.sleep (J)V
   // 805: aload 8
   // 807: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 80a: invokevirtual com/auralys/desktop/island/IslandWindow.getUlwCalls ()I
   // 80d: istore 25
   // 80f: iload 25
   // 811: iload 22
   // 813: isub
   // 814: bipush 2
   // 815: if_icmpgt 81f
   // 818: iload 21
   // 81a: bipush 1
   // 81b: iadd
   // 81c: goto 820
   // 81f: bipush 0
   // 820: istore 21
   // 822: iload 25
   // 824: istore 22
   // 826: goto 7f0
   // 829: nop
   // 82a: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 82d: pop
   // 82e: aload 8
   // 830: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 833: invokevirtual com/auralys/desktop/island/IslandWindow.getUlwCalls ()I
   // 836: istore 20
   // 838: aload 8
   // 83a: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 83d: invokevirtual com/auralys/desktop/island/IslandWindow.getGeometryCalls ()I
   // 840: istore 21
   // 842: aload 8
   // 844: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 847: invokevirtual com/auralys/desktop/island/IslandCore.getFrames ()J
   // 84a: lstore 22
   // 84c: aload 8
   // 84e: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 851: invokevirtual com/auralys/desktop/island/IslandCore.getSkipped ()J
   // 854: lstore 24
   // 856: new java/lang/StringBuilder
   // 859: dup
   // 85a: invokespecial java/lang/StringBuilder.<init> ()V
   // 85d: astore 26
   // 85f: bipush 0
   // 860: istore 27
   // 862: iload 20
   // 864: istore 27
   // 866: bipush 28
   // 868: istore 28
   // 86a: bipush 0
   // 86b: istore 29
   // 86d: iload 29
   // 86f: iload 28
   // 871: if_icmpge 8a1
   // 874: iload 29
   // 876: istore 30
   // 878: bipush 0
   // 879: istore 31
   // 87b: ldc2_w 25
   // 87e: invokestatic java/lang/Thread.sleep (J)V
   // 881: aload 8
   // 883: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 886: invokevirtual com/auralys/desktop/island/IslandWindow.getUlwCalls ()I
   // 889: istore 32
   // 88b: aload 26
   // 88d: iload 32
   // 88f: iload 27
   // 891: isub
   // 892: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
   // 895: pop
   // 896: iload 32
   // 898: istore 27
   // 89a: nop
   // 89b: iinc 29 1
   // 89e: goto 86d
   // 8a1: aload 8
   // 8a3: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 8a6: invokevirtual com/auralys/desktop/island/IslandWindow.getUlwCalls ()I
   // 8a9: iload 20
   // 8ab: isub
   // 8ac: istore 28
   // 8ae: aload 8
   // 8b0: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 8b3: invokevirtual com/auralys/desktop/island/IslandWindow.getGeometryCalls ()I
   // 8b6: iload 21
   // 8b8: isub
   // 8b9: istore 29
   // 8bb: aload 0
   // 8bc: iload 28
   // 8be: iload 29
   // 8c0: aload 26
   // 8c2: aload 8
   // 8c4: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 8c7: invokevirtual com/auralys/desktop/island/IslandCore.getFrames ()J
   // 8ca: lload 22
   // 8cc: lsub
   // 8cd: aload 8
   // 8cf: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 8d2: invokevirtual com/auralys/desktop/island/IslandCore.getSkipped ()J
   // 8d5: lload 24
   // 8d7: lsub
   // 8d8: invokedynamic makeConcatWithConstants (IILjava/lang/StringBuilder;JJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: 700 ms of the pill's bars = \u0001 UpdateLayeredWindow calls (about 10; 15 a second at most), \u0001 geometry changes (0 expected); per 25 ms: \u0001; frames \u0001, identical skipped \u0001" ]
   // 8dd: bipush 3
   // 8de: iload 28
   // 8e0: if_icmpgt 8f2
   // 8e3: iload 28
   // 8e5: bipush 12
   // 8e7: if_icmpge 8ee
   // 8ea: bipush 1
   // 8eb: goto 8f3
   // 8ee: bipush 0
   // 8ef: goto 8f3
   // 8f2: bipush 0
   // 8f3: ifeq 8ff
   // 8f6: iload 29
   // 8f8: ifne 8ff
   // 8fb: bipush 1
   // 8fc: goto 900
   // 8ff: bipush 0
   // 900: aconst_null
   // 901: bipush 4
   // 902: aconst_null
   // 903: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 906: aload 5
   // 908: aload 5
   // 90a: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 90d: checkcast com/auralys/desktop/island/IslandConfig
   // 910: bipush 0
   // 911: getstatic com/auralys/desktop/island/IslandStyle.TERSEMBUNYI Lcom/auralys/desktop/island/IslandStyle;
   // 914: bipush 0
   // 915: bipush 0
   // 916: bipush 0
   // 917: bipush 0
   // 918: bipush 0
   // 919: bipush 0
   // 91a: aconst_null
   // 91b: bipush 0
   // 91c: bipush 0
   // 91d: aconst_null
   // 91e: bipush 0
   // 91f: bipush 0
   // 920: bipush 0
   // 921: bipush 0
   // 922: bipush 0
   // 923: lconst_0
   // 924: lconst_0
   // 925: bipush 0
   // 926: bipush 0
   // 927: bipush 0
   // 928: bipush 0
   // 929: bipush 0
   // 92a: bipush 0
   // 92b: bipush 0
   // 92c: bipush 0
   // 92d: aconst_null
   // 92e: aconst_null
   // 92f: aconst_null
   // 930: bipush 0
   // 931: bipush 0
   // 932: bipush 0
   // 933: bipush 0
   // 934: bipush 0
   // 935: bipush 0
   // 936: bipush 0
   // 937: bipush 0
   // 938: bipush 0
   // 939: bipush 0
   // 93a: bipush -3
   // 93c: sipush 255
   // 93f: aconst_null
   // 940: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 943: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 946: aload 8
   // 948: aload 5
   // 94a: invokedynamic invoke (Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$31 (Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit;, (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit; ]
   // 94f: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$onThread (Lcom/auralys/desktop/island/IslandRunner;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
   // 952: pop
   // 953: ldc2_w 1000
   // 956: ldc_w "hot zone"
   // 959: aload 8
   // 95b: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$32 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 960: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 963: pop
   // 964: ldc2_w 800
   // 967: ldc_w "hot zone drawn"
   // 96a: aload 8
   // 96c: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$33 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // 971: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // 974: pop
   // 975: aload 8
   // 977: invokevirtual com/auralys/desktop/island/IslandRunner.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 97a: invokevirtual com/auralys/desktop/island/IslandCore.getBox ()Lcom/auralys/desktop/island/BoxPx;
   // 97d: astore 30
   // 97f: aload 30
   // 981: ifnull 997
   // 984: aload 8
   // 986: invokevirtual com/auralys/desktop/island/IslandRunner.getWindow ()Lcom/auralys/desktop/island/IslandWindow;
   // 989: aload 30
   // 98b: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 98e: bipush 2
   // 98f: idiv
   // 990: bipush 1
   // 991: invokevirtual com/auralys/desktop/island/IslandWindow.readPixel (II)I
   // 994: goto 998
   // 997: bipush 0
   // 998: istore 31
   // 99a: aload 0
   // 99b: aload 30
   // 99d: iload 31
   // 99f: invokestatic kotlin/UInt.constructor-impl (I)I
   // 9a2: bipush 16
   // 9a4: invokestatic kotlin/text/UStringsKt.toString-V7xB4Y4 (II)Ljava/lang/String;
   // 9a7: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/BoxPx;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "window: the hot zone is \u0001 and its pixels have alpha 1 (\u0001), so Windows hands the pointer to it" ]
   // 9ac: aload 30
   // 9ae: ifnull 9c7
   // 9b1: aload 30
   // 9b3: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 9b6: bipush 3
   // 9b7: if_icmpne 9c7
   // 9ba: iload 31
   // 9bc: bipush 24
   // 9be: iushr
   // 9bf: bipush 1
   // 9c0: if_icmpne 9c7
   // 9c3: bipush 1
   // 9c4: goto 9c8
   // 9c7: bipush 0
   // 9c8: aconst_null
   // 9c9: bipush 4
   // 9ca: aconst_null
   // 9cb: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 9ce: aload 8
   // 9d0: invokevirtual com/auralys/desktop/island/IslandRunner.requestStop ()V
   // 9d3: aload 8
   // 9d5: ldc2_w 2500
   // 9d8: invokevirtual com/auralys/desktop/island/IslandRunner.join (J)V
   // 9db: goto 9f0
   // 9de: astore 11
   // 9e0: aload 8
   // 9e2: invokevirtual com/auralys/desktop/island/IslandRunner.requestStop ()V
   // 9e5: aload 8
   // 9e7: ldc2_w 2500
   // 9ea: invokevirtual com/auralys/desktop/island/IslandRunner.join (J)V
   // 9ed: aload 11
   // 9ef: athrow
   // 9f0: invokestatic java/lang/System.currentTimeMillis ()J
   // 9f3: lload 9
   // 9f5: lsub
   // 9f6: lstore 11
   // 9f8: aload 0
   // 9f9: lload 11
   // 9fb: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "teardown: the island thread has ended and the window is destroyed (window lived about \u0001 ms)" ]
   // a00: aload 8
   // a02: invokevirtual com/auralys/desktop/island/IslandRunner.isAlive ()Z
   // a05: ifne a0c
   // a08: bipush 1
   // a09: goto a0d
   // a0c: bipush 0
   // a0d: aconst_null
   // a0e: bipush 4
   // a0f: aconst_null
   // a10: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // a13: bipush 0
   // a14: istore 13
   // a16: new kotlin/jvm/internal/Ref$ObjectRef
   // a19: dup
   // a1a: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
   // a1d: astore 14
   // a1f: new kotlin/jvm/internal/Ref$IntRef
   // a22: dup
   // a23: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // a26: astore 15
   // a28: new com/auralys/desktop/island/IslandRunner
   // a2b: dup
   // a2c: aload 1
   // a2d: checkcast com/auralys/desktop/island/IslandSource
   // a30: aload 2
   // a31: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$0 ()I, ()Ljava/lang/Integer; ]
   // a36: invokedynamic invoke ()Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$1 (Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lkotlin/Unit;, (Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lkotlin/Unit; ]
   // a3b: aload 5
   // a3d: invokedynamic invoke (Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$2 (Lkotlin/jvm/internal/Ref$ObjectRef;)Lcom/auralys/desktop/island/IslandConfig;, ()Lcom/auralys/desktop/island/IslandConfig; ]
   // a42: aload 14
   // a44: invokedynamic invoke (Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$3 (Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // a49: aload 15
   // a4b: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$4 (Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandWindow;)Lcom/auralys/desktop/island/IslandEnv;, (Lcom/auralys/desktop/island/IslandWindow;)Lcom/auralys/desktop/island/IslandEnv; ]
   // a50: bipush 0
   // a51: invokespecial com/auralys/desktop/island/IslandRunner.<init> (Lcom/auralys/desktop/island/IslandSource;Lcom/auralys/desktop/island/IslandActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V
   // a54: astore 16
   // a56: aload 16
   // a58: invokevirtual com/auralys/desktop/island/IslandRunner.start ()V
   // a5b: ldc2_w 2000
   // a5e: ldc_w "bad runner ready"
   // a61: aload 16
   // a63: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$5 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // a68: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // a6b: pop
   // a6c: aload 16
   // a6e: aload 1
   // a6f: invokedynamic invoke (Lcom/auralys/desktop/island/FakeSource;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$6 (Lcom/auralys/desktop/island/FakeSource;Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit;, (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit; ]
   // a74: invokevirtual com/auralys/desktop/island/IslandRunner.post (Lkotlin/jvm/functions/Function1;)V
   // a77: ldc2_w 1500
   // a7a: ldc_w "bad runner visible"
   // a7d: aload 16
   // a7f: invokedynamic invoke (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$7 (Lcom/auralys/desktop/island/IslandRunner;)Z, ()Ljava/lang/Boolean; ]
   // a84: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // a87: pop
   // a88: aload 16
   // a8a: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$8 (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit;, (Lcom/auralys/desktop/island/IslandRunner;)Lkotlin/Unit; ]
   // a8f: invokevirtual com/auralys/desktop/island/IslandRunner.post (Lkotlin/jvm/functions/Function1;)V
   // a92: ldc2_w 2000
   // a95: ldc_w "fault reported"
   // a98: aload 14
   // a9a: invokedynamic invoke (Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/island/IslandDevKt.islandSelfTest$lambda$34$9 (Lkotlin/jvm/internal/Ref$ObjectRef;)Z, ()Ljava/lang/Boolean; ]
   // a9f: invokestatic com/auralys/desktop/island/IslandDevKt.islandSelfTest$until (JLjava/lang/String;Lkotlin/jvm/functions/Function0;)Z
   // aa2: istore 17
   // aa4: aload 16
   // aa6: invokevirtual com/auralys/desktop/island/IslandRunner.requestStop ()V
   // aa9: aload 16
   // aab: ldc2_w 2500
   // aae: invokevirtual com/auralys/desktop/island/IslandRunner.join (J)V
   // ab1: aload 0
   // ab2: aload 14
   // ab4: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // ab7: invokedynamic makeConcatWithConstants (Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "failure: a failing Win32 call ends the island thread and is reported (\u0001)" ]
   // abc: iload 17
   // abe: ifeq acd
   // ac1: aload 16
   // ac3: invokevirtual com/auralys/desktop/island/IslandRunner.isAlive ()Z
   // ac6: ifne acd
   // ac9: bipush 1
   // aca: goto ace
   // acd: bipush 0
   // ace: aconst_null
   // acf: bipush 4
   // ad0: aconst_null
   // ad1: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // ad4: nop
   // ad5: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // ad8: pop
   // ad9: ldc2_w 150
   // adc: invokestatic java/lang/Thread.sleep (J)V
   // adf: getstatic com/auralys/desktop/island/IslandWindow.Companion Lcom/auralys/desktop/island/IslandWindow$Companion;
   // ae2: invokevirtual com/auralys/desktop/island/IslandWindow$Companion.resourceCounts ()Lkotlin/Triple;
   // ae5: astore 13
   // ae7: aload 13
   // ae9: invokevirtual kotlin/Triple.getFirst ()Ljava/lang/Object;
   // aec: aload 13
   // aee: invokevirtual kotlin/Triple.getSecond ()Ljava/lang/Object;
   // af1: aload 13
   // af3: invokevirtual kotlin/Triple.getThird ()Ljava/lang/Object;
   // af6: invokedynamic makeConcatWithConstants (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "resources after:  handles=\u0001 gdi=\u0001 user=\u0001" ]
   // afb: getstatic java/lang/System.out Ljava/io/PrintStream;
   // afe: swap
   // aff: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // b02: aload 0
   // b03: ldc_w "teardown: GDI objects and USER objects are back at the baseline"
   // b06: aload 13
   // b08: invokevirtual kotlin/Triple.getSecond ()Ljava/lang/Object;
   // b0b: checkcast java/lang/Number
   // b0e: invokevirtual java/lang/Number.intValue ()I
   // b11: aload 7
   // b13: invokevirtual kotlin/Triple.getSecond ()Ljava/lang/Object;
   // b16: checkcast java/lang/Number
   // b19: invokevirtual java/lang/Number.intValue ()I
   // b1c: if_icmpne b3c
   // b1f: aload 13
   // b21: invokevirtual kotlin/Triple.getThird ()Ljava/lang/Object;
   // b24: checkcast java/lang/Number
   // b27: invokevirtual java/lang/Number.intValue ()I
   // b2a: aload 7
   // b2c: invokevirtual kotlin/Triple.getThird ()Ljava/lang/Object;
   // b2f: checkcast java/lang/Number
   // b32: invokevirtual java/lang/Number.intValue ()I
   // b35: if_icmpne b3c
   // b38: bipush 1
   // b39: goto b3d
   // b3c: bipush 0
   // b3d: aload 7
   // b3f: invokevirtual kotlin/Triple.getSecond ()Ljava/lang/Object;
   // b42: aload 13
   // b44: invokevirtual kotlin/Triple.getSecond ()Ljava/lang/Object;
   // b47: aload 7
   // b49: invokevirtual kotlin/Triple.getThird ()Ljava/lang/Object;
   // b4c: aload 13
   // b4e: invokevirtual kotlin/Triple.getThird ()Ljava/lang/Object;
   // b51: invokedynamic makeConcatWithConstants (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "gdi \u0001->\u0001, user \u0001->\u0001" ]
   // b56: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // b59: aload 0
   // b5a: ldc_w "teardown: kernel handles are back at the baseline (+2 allowed for the JVM's own helper threads)"
   // b5d: aload 13
   // b5f: invokevirtual kotlin/Triple.getFirst ()Ljava/lang/Object;
   // b62: checkcast java/lang/Number
   // b65: invokevirtual java/lang/Number.intValue ()I
   // b68: aload 7
   // b6a: invokevirtual kotlin/Triple.getFirst ()Ljava/lang/Object;
   // b6d: checkcast java/lang/Number
   // b70: invokevirtual java/lang/Number.intValue ()I
   // b73: bipush 2
   // b74: iadd
   // b75: if_icmpgt b7c
   // b78: bipush 1
   // b79: goto b7d
   // b7c: bipush 0
   // b7d: aload 7
   // b7f: invokevirtual kotlin/Triple.getFirst ()Ljava/lang/Object;
   // b82: aload 13
   // b84: invokevirtual kotlin/Triple.getFirst ()Ljava/lang/Object;
   // b87: invokedynamic makeConcatWithConstants (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001->\u0001" ]
   // b8c: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // b8f: aload 0
   // b90: ldc_w "ISLAND SELFTEST"
   // b93: invokevirtual com/auralys/desktop/island/Checks.done (Ljava/lang/String;)Ljava/lang/Void;
   // b96: pop
   // b97: new kotlin/KotlinNothingValueException
   // b9a: dup
   // b9b: invokespecial kotlin/KotlinNothingValueException.<init> ()V
   // b9e: athrow
}

internal fun demoCover(): Pair<ImageBitmap, Color?> {
   val img: BufferedImage = new BufferedImage(192, 192, 2);
   val g: Graphics2D = img.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   g.setPaint(new GradientPaint(0.0F, 0.0F, new java.awt.Color(16032345), 192.0F, 192.0F, new java.awt.Color(12337036)));
   g.fillRect(0, 0, 192, 192);
   g.setColor(new java.awt.Color(255, 255, 255, 70));
   g.fillOval(-30, 96, 160, 160);
   g.setColor(new java.awt.Color(40, 20, 80, 120));
   g.fillOval(96, 12, 90, 90);
   g.setColor(new java.awt.Color(255, 240, 200, 200));
   g.fillOval(120, 40, 34, 34);
   g.dispose();
   var var3: Int = 0;

   val var4: IntArray;
   for (var4 = new int[4096]; var3 < 4096; var3++) {
      var4[var3] = img.getRGB(var3 % 64 * 3, var3 / 64 * 3);
   }

   return TuplesKt.to(DesktopImageConverters_desktopKt.toComposeImageBitmap(img), CoverTints.INSTANCE.dominant-ijrfgN4(var4));
}

fun `modelChecks$fresh`(clk: LongArray, cfg: IslandConfig, song: Boolean, playing: Boolean): IslandModel {
   clk[0] = 1000L;
   val m: IslandModel = new IslandModel(IslandDevKt::modelChecks$fresh$lambda$0);
   m.setConfig(cfg);
   m.setFacts(new IslandFacts(song, playing, false, false, false, 28, null));
   if (song) {
      m.songChanged("s1");
   }

   clk[0] += 3100;
   m.tick();
   return m;
}

@JvmSynthetic
fun `modelChecks$fresh$default`(var0: LongArray, var1: IslandConfig, var2: Boolean, var3: Boolean, var4: Int, var5: Any): IslandModel {
   if ((var4 and 2) != 0) {
      var1 = new IslandConfig(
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
   }

   if ((var4 and 4) != 0) {
      var2 = true;
   }

   if ((var4 and 8) != 0) {
      var3 = false;
   }

   return modelChecks$fresh(var0, var1, var2, var3);
}

fun `modelChecks$adv`(clk: LongArray, m: IslandModel, ms: Long) {
   clk[0] += ms;
   m.tick();
}

fun `coreChecks$lambda$7$a`(sim: IslandSim, x: Int, y: Int): Int {
   return sim.getSink().pixel(x, y) ushr 24;
}

fun `coreChecks$a`(sim: IslandSim, x: Int, y: Int): Int {
   return sim.getSink().pixel(x, y) ushr 24;
}

fun `coreChecks$span`(box: BoxPx, sim: IslandSim, y: Int): Pair<Integer, Integer> {
   var l: Int = -1;
   var r: Int = -1;
   var x: Int = 0;

   for (int var6 = box.getW(); x < var6; x++) {
      if (coreChecks$a(sim, x, y) > 127) {
         if (l < 0) {
            l = x;
         }

         r = x;
      }
   }

   return TuplesKt.to(l, r);
}

fun `islandBench$idle`(cfg: IslandConfig, label: java.lang.String, level: Int, setup: (IslandSim?) -> Unit) {
   val sim: IslandSim = new IslandSim(96, level, cfg, 0, 0, 24, null);
   setup.invoke(sim);
   sim.runFor(6000L);
   val before: Long = sim.getCore().getFrames();
   val pushed: Int = sim.getSink().getPresented();
   val w0: Long = sim.getCore().getWakes();
   sim.runFor(60000L);
   val var11: Array<Any> = new Object[]{label, sim.getCore().getFrames() - before, sim.getSink().getPresented() - pushed, sim.getCore().getWakes() - w0};
   val var10000: java.lang.String = java.lang.String.format(
      "  %-40s frames in 60 s: %d, window updates: %d (core woke %d times)", Arrays.copyOf(var11, var11.length)
   );
   System.out.println((Object)var10000);
}

@JvmSynthetic
fun `islandBench$idle$default`(var0: IslandConfig, var1: java.lang.String, var2: Int, var3: Function1, var4: Int, var5: Any) {
   if ((var4 and 4) != 0) {
      var2 = 0;
   }

   islandBench$idle(var0, var1, var2, var3);
}

fun `islandSelfTest$newRunner`(src: FakeSource, act: IslandActions, cfg: ObjectRef<IslandConfig>, fault: ObjectRef<java.lang.String>): IslandRunner {
   return new IslandRunner(
      src,
      act,
      IslandDevKt::islandSelfTest$newRunner$lambda$5,
      IslandDevKt::islandSelfTest$newRunner$lambda$6,
      IslandDevKt::islandSelfTest$newRunner$lambda$7,
      IslandDevKt::islandSelfTest$newRunner$lambda$8,
      IslandDevKt::islandSelfTest$newRunner$lambda$9,
      false
   );
}

fun `islandSelfTest$until`(ms: Long, what: java.lang.String, cond: () -> java.lang.Boolean): Boolean {
   val end: Long = System.currentTimeMillis() + ms;

   while (System.currentTimeMillis() < end) {
      if (cond.invoke() as java.lang.Boolean) {
         return true;
      }

      Thread.sleep(10L);
   }

   System.out.println("   (timed out waiting for: $what)");
   return false;
}

fun <T> `islandSelfTest$onThread`(runner: IslandRunner, f: (IslandRunner?) -> T): T {
   val box: AtomicReference = new AtomicReference(null);
   val done: AtomicBoolean = new AtomicBoolean(false);
   runner.post(IslandDevKt::islandSelfTest$onThread$lambda$11);
   islandSelfTest$until(1500L, "island thread task", IslandDevKt::islandSelfTest$onThread$lambda$12);
   return (T)box.get();
}

fun `dispatcherChecks$lambda$0`(`$woke`: AtomicInteger): Unit {
   `$woke`.incrementAndGet();
   return Unit.INSTANCE;
}

fun `dispatcherChecks$lambda$1$0`(`$ranOn`: AtomicReference) {
   `$ranOn`.set(Thread.currentThread());
}

fun `dispatcherChecks$lambda$1`(`$d`: IslandThreadDispatcher, `$ranOn`: AtomicReference) {
   `$d`.dispatch(EmptyCoroutineContext.INSTANCE as CoroutineContext, IslandDevKt::dispatcherChecks$lambda$1$0);
}

fun `dispatcherChecks$lambda$2$0`(`$again`: AtomicInteger) {
   `$again`.incrementAndGet();
}

fun `dispatcherChecks$lambda$2`(`$again`: AtomicInteger, `$d`: IslandThreadDispatcher) {
   `$again`.incrementAndGet();
   `$d`.dispatch(EmptyCoroutineContext.INSTANCE as CoroutineContext, IslandDevKt::dispatcherChecks$lambda$2$0);
}

fun `dispatcherChecks$lambda$3`(`$again`: AtomicInteger) {
   `$again`.incrementAndGet();
}

fun `modelChecks$lambda$1$0`(`$clk`: LongArray): Long {
   return `$clk`[0];
}

fun `modelChecks$lambda$2$0`(`$clk`: LongArray): Long {
   return `$clk`[0];
}

fun `modelChecks$lambda$3$0`(`$clk`: LongArray): Long {
   return `$clk`[0];
}

fun `modelChecks$lambda$14$0`(`$clk`: LongArray): Long {
   return `$clk`[0];
}

fun JsonBuilder.`settingsChecks$lambda$0`(): Unit {
   `$this$Json`.setIgnoreUnknownKeys(true);
   `$this$Json`.setEncodeDefaults(true);
   return Unit.INSTANCE;
}

fun `settingsChecks$lambda$2`(it: Settings): Settings {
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
      -305,
      1023,
      null
   );
}

fun `islandBench$lambda$6`(`$cfg`: IslandConfig, it: IslandSim): Unit {
   it.getCore()
      .setConfig(
         IslandConfig.copy$default(
            `$cfg`,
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
            -2,
            255,
            null
         )
      );
   it.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandBench$lambda$7`(it: IslandSim): Unit {
   it.getSource().setHas(false);
   it.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandBench$lambda$8`(it: IslandSim): Unit {
   it.getSource().playNow(false);
   it.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandBench$lambda$9`(`$cfg`: IslandConfig, it: IslandSim): Unit {
   it.getCore()
      .setConfig(
         IslandConfig.copy$default(
            `$cfg`,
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
      );
   it.getSource().playNow(false);
   it.getSource().setLyr(new LyricsState.Synced(demoLyricLines, null, 2, null));
   it.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandBench$lambda$10`(`$cfg`: IslandConfig, it: IslandSim): Unit {
   it.getCore()
      .setConfig(
         IslandConfig.copy$default(
            `$cfg`,
            false,
            IslandStyle.TERSEMBUNYI,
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
      );
   it.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandBench$lambda$11`(it: IslandSim): Unit {
   it.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$0`(): Long {
   return System.nanoTime() / 1000000;
}

fun `islandSelfTest$lambda$1`(`$counts`: IntArray): Unit {
   val var1: Int = `$counts`[0]++;
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$2`(`$counts`: IntArray): Unit {
   val var1: Int = `$counts`[1]++;
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$3`(`$counts`: IntArray, `$lastVol`: FloatRef, v: Float): Unit {
   val var3: Int = `$counts`[2]++;
   `$lastVol`.element = v;
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$4`(`$counts`: IntArray): Unit {
   val var1: Int = `$counts`[3]++;
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$10$0`(`$src`: FakeSource, r: IslandRunner): Unit {
   `$src`.setHas(true);
   r.getCore().sourceChanged();
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$13`(`$runner`: IslandRunner): Boolean {
   return `$runner`.isReady();
}

fun `islandSelfTest$lambda$14`(`$src`: FakeSource, r: IslandRunner): Unit {
   `$src`.setHas(true);
   r.getCore().sourceChanged();
   r.getCore().getModel().dismissToast();
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$15`(`$runner`: IslandRunner): Boolean {
   return `$runner`.isReady() && `$runner`.getWindow().isVisible();
}

fun `islandSelfTest$lambda$16`(`$runner`: IslandRunner): Boolean {
   if (`$runner`.isReady()) {
      val var10000: BoxPx = `$runner`.getCore().getBox();
      if (var10000 != null && `$runner`.getWindow().readPixel(var10000.getW() / 2, 17) ushr 24 == 255) {
         return true;
      }
   }

   return false;
}

fun `islandSelfTest$lambda$17`(`$runner`: IslandRunner): Boolean {
   return `$runner`.getCore().getUi().getEntered();
}

fun `islandSelfTest$lambda$20`(`$runner`: IslandRunner, `$box`: BoxPx, y: Int): java.lang.CharSequence {
   return "y$y=${UStringsKt.toString-V7xB4Y4(UInt.constructor-impl(`$runner`.getWindow().readPixel(`$box`.getW() / 2, y)), 16)}";
}

fun `islandSelfTest$lambda$21$0`(it: IslandRunner): IslandSurface {
   return it.getCore().getModel().getSurface();
}

fun `islandSelfTest$lambda$21`(`$runner`: IslandRunner): Boolean {
   return islandSelfTest$onThread(`$runner`, IslandDevKt::islandSelfTest$lambda$21$0) === IslandSurface.MUSIC;
}

fun `islandSelfTest$lambda$22`(`$counts`: IntArray): Boolean {
   return `$counts`[0] > 0;
}

fun `islandSelfTest$lambda$23$0`(it: IslandRunner): Boolean {
   return it.getCore().getModel().getPinned();
}

fun `islandSelfTest$lambda$23`(`$runner`: IslandRunner): Boolean {
   return islandSelfTest$onThread(`$runner`, IslandDevKt::islandSelfTest$lambda$23$0) == true;
}

fun `islandSelfTest$lambda$24$0`(it: IslandRunner): Boolean {
   return it.getCore().getModel().getPinned();
}

fun `islandSelfTest$lambda$24`(`$runner`: IslandRunner): Boolean {
   return islandSelfTest$onThread(`$runner`, IslandDevKt::islandSelfTest$lambda$24$0) == false;
}

fun `islandSelfTest$lambda$25`(`$counts`: IntArray): Boolean {
   return `$counts`[1] > 0;
}

fun `islandSelfTest$lambda$26`(`$counts`: IntArray): Boolean {
   return `$counts`[2] > 0;
}

fun `islandSelfTest$lambda$27$0`(it: IslandRunner): IslandSurface {
   return it.getCore().getModel().getSurface();
}

fun `islandSelfTest$lambda$27`(`$runner`: IslandRunner): Boolean {
   return islandSelfTest$onThread(`$runner`, IslandDevKt::islandSelfTest$lambda$27$0) === IslandSurface.MENU;
}

fun `islandSelfTest$lambda$28$0`(it: IslandRunner): IslandSurface {
   return it.getCore().getModel().getSurface();
}

fun `islandSelfTest$lambda$28`(`$runner`: IslandRunner): Boolean {
   return islandSelfTest$onThread(`$runner`, IslandDevKt::islandSelfTest$lambda$28$0) === IslandSurface.COMPACT;
}

fun `islandSelfTest$lambda$31`(`$cfg`: ObjectRef, r: IslandRunner): Unit {
   r.getCore().setConfig(`$cfg`.element as IslandConfig);
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$32`(`$runner`: IslandRunner): Boolean {
   val var10000: BoxPx = `$runner`.getCore().getBox();
   return var10000 != null && var10000.getH() == 3;
}

fun `islandSelfTest$lambda$33`(`$runner`: IslandRunner): Boolean {
   val var10000: BoxPx = `$runner`.getCore().getBox();
   return var10000 != null && `$runner`.getWindow().readPixel(var10000.getW() / 2, 1) ushr 24 != 0;
}

fun `islandSelfTest$lambda$34$0`(): Int {
   return 0;
}

fun `islandSelfTest$lambda$34$1`(var0: java.lang.String, var1: Function2): Unit {
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$34$2`(`$cfg`: ObjectRef): IslandConfig {
   return IslandConfig.copy$default(
      `$cfg`.element as IslandConfig,
      false,
      IslandStyle.RINGKAS,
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
   );
}

fun `islandSelfTest$lambda$34$3`(`$reported`: ObjectRef, it: java.lang.String): Unit {
   `$reported`.element = it;
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$34$4`(`$calls`: IntRef, w: IslandWindow): IslandEnv {
   w.setTrackLeave(false);
   return new IslandEnv(`$calls`) {
      {
         this.$calls = `$calls`;
      }

      @Override
      public MonitorPx monitor(boolean cursorScreen) {
         this.$calls.element++;
         if (this.$calls.element > 1) {
            throw new IslandFault("test: a Win32 call failed");
         } else {
            return new MonitorPx(-31900, -32000, -30000, -31000, 96);
         }
      }
   };
}

fun `islandSelfTest$lambda$34$5`(`$bad`: IslandRunner): Boolean {
   return `$bad`.isReady();
}

fun `islandSelfTest$lambda$34$6`(`$src`: FakeSource, r: IslandRunner): Unit {
   `$src`.setHas(true);
   r.getCore().sourceChanged();
   r.getCore().getModel().dismissToast();
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$34$7`(`$bad`: IslandRunner): Boolean {
   return `$bad`.isReady() && `$bad`.getWindow().isVisible();
}

fun `islandSelfTest$lambda$34$8`(r: IslandRunner): Unit {
   r.getCore().displayChanged();
   return Unit.INSTANCE;
}

fun `islandSelfTest$lambda$34$9`(`$reported`: ObjectRef): Boolean {
   return `$reported`.element != null;
}

fun `modelChecks$fresh$lambda$0`(`$clk`: LongArray): Long {
   return `$clk`[0];
}

fun `islandSelfTest$newRunner$lambda$5`(): Int {
   return 0;
}

fun `islandSelfTest$newRunner$lambda$6`(var0: java.lang.String, var1: Function2): Unit {
   return Unit.INSTANCE;
}

fun `islandSelfTest$newRunner$lambda$7`(`$cfg`: ObjectRef): IslandConfig {
   return `$cfg`.element as IslandConfig;
}

fun `islandSelfTest$newRunner$lambda$8`(`$fault`: ObjectRef, it: java.lang.String): Unit {
   `$fault`.element = it;
   return Unit.INSTANCE;
}

fun `islandSelfTest$newRunner$lambda$9`(w: IslandWindow): IslandEnv {
   w.setTrackLeave(false);
   return new IslandEnv() {
      @Override
      public MonitorPx monitor(boolean cursorScreen) {
         return new MonitorPx(-31900, -32000, -30000, -31000, 96);
      }
   };
}

fun `islandSelfTest$onThread$lambda$11`(`$box`: AtomicReference, `$f`: Function1, `$done`: AtomicBoolean, r: IslandRunner): Unit {
   `$box`.set(`$f`.invoke(r));
   `$done`.set(true);
   return Unit.INSTANCE;
}

fun `islandSelfTest$onThread$lambda$12`(`$done`: AtomicBoolean): Boolean {
   return `$done`.get();
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[IslandSurface.values().length];

      try {
         var0[IslandSurface.MUSIC.ordinal()] = 1;
      } catch (var6: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.LYRICS.ordinal()] = 2;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.TOAST.ordinal()] = 3;
      } catch (var4: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.VOLUME.ordinal()] = 4;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.MENU.ordinal()] = 5;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
