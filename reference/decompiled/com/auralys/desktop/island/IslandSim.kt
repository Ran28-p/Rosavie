package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap

@StabilityInferred(parameters = 0)
internal class IslandSim(dpi: Int = 96,
   perfLevel: Int = 0,
   cfg: IslandConfig = new IslandConfig(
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
      ),
   screenW: Int = 1000,
   screenH: Int = 320
) {
   public final val perfLevel: Int

   public final var now: Long
      internal set

   public final var fullscreen: Boolean
      internal set

   public final var cursorPos: IntArray?
      internal set

   public final val sink: FakeSink
   public final val source: FakeSource
   public final val act: IslandActions
   public final val monitor: MonitorPx
   public final val scale: Float

   public final lateinit var core: IslandCore
      internal set

   public final var cover: ImageBitmap?
      internal set

   public final var tint: Color?
      internal set

   init {
      this.perfLevel = perfLevel;
      this.now = 10000L;
      this.sink = new FakeSink();
      this.source = new FakeSource(IslandSim::source$lambda$0);
      this.act = new IslandActions();
      this.monitor = new MonitorPx(0, 0, screenW, screenH, dpi);
      this.scale = dpi / 96.0F * cfg.getScale();
      this.setCore(new IslandCore(IslandSim::_init_$lambda$0, this.sink, new IslandEnv(this) {
         {
            this.this$0 = `$receiver`;
         }

         @Override
         public MonitorPx monitor(boolean cursorScreen) {
            return this.this$0.getMonitor();
         }

         @Override
         public boolean fullscreen() {
            return this.this$0.getFullscreen();
         }

         @Override
         public int[] cursor() {
            return this.this$0.getCursorPos();
         }
      }, this.source, this.act, IslandSim::_init_$lambda$1, IslandSim::_init_$lambda$2, IslandSim::_init_$lambda$3, null, 256, null));
      this.getCore().setConfig(cfg);
   }

   public fun hover(yDp: Float = 10.0F) {
      var var10000: BoxPx = this.getCore().getBox();
      if (var10000 == null) {
         var10000 = IslandPlacement.INSTANCE
            .place(
               this.monitor,
               (IslandPlacement.INSTANCE.boxSize(IslandSurface.COMPACT, (float)this.monitor.getDpi() / 96.0F, false).getFirst() as java.lang.Number).intValue(),
               10
            );
      }

      this.getCore().pointerMove((float)var10000.getW() / 2.0F, yDp * (float)this.monitor.getDpi() / 96.0F);
   }

   public fun runFor(ms: Long): Int {
      val end: Long = this.now + ms;

      for (int guard = 0; guard++ < 200000; this.getCore().advance()) {
         val w: Long = this.getCore().nextWake();
         if (w > end) {
            this.now = end;
            break;
         }

         if (w > this.now) {
            this.now = w;
         }
      }

      return (int)(this.getCore().getFrames() - this.getCore().getFrames());
   }

   fun IslandSim() {
      this(0, 0, null, 0, 0, 31, null);
   }

   @JvmStatic
   fun `source$lambda$0`(`this$0`: IslandSim): Long {
      return `this$0`.now;
   }

   @JvmStatic
   fun `_init_$lambda$0`(`this$0`: IslandSim): Long {
      return `this$0`.now;
   }

   @JvmStatic
   fun `_init_$lambda$1`(`this$0`: IslandSim): Int {
      return `this$0`.perfLevel;
   }

   @JvmStatic
   fun `_init_$lambda$2`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `_init_$lambda$3`(`this$0`: IslandSim, url: java.lang.String): Unit {
      `this$0`.getCore().setCover-t9lfQc4(url, `this$0`.cover, `this$0`.tint);
      return Unit.INSTANCE;
   }
}
