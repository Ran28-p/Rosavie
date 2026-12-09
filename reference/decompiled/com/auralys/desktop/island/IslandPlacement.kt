package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/IslandPlacement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,488:1\n296#2,2:489\n1#3:491\n*S KotlinDebug\n*F\n+ 1 IslandGeometry.kt\ncom/auralys/desktop/island/IslandPlacement\n*L\n163#1:489,2\n*E\n"])
public object IslandPlacement {
   public fun scaleFor(dpi: Int, userScale: Float): Float {
      return RangesKt.coerceIn(dpi, 48, 480) / 96.0F * userScale;
   }

   public fun fitScale(scale: Float, monitorWidthPx: Int, widestDp: Float = 672.0F): Float {
      return Math.min(scale, (float)monitorWidthPx * 0.96F / widestDp);
   }

   public fun boxSize(s: IslandSurface, scale: Float, floating: Boolean): Pair<Int, Int> {
      return IslandMetrics.INSTANCE.boxPx(IslandMetrics.INSTANCE.boxClass(s), scale, floating);
   }

   public fun place(mon: MonitorPx, boxW: Int, boxH: Int): BoxPx {
      return new BoxPx(mon.getLeft() + (mon.getWidth() - boxW) / 2, mon.getTop(), boxW, boxH);
   }

   public fun choose(monitors: List<MonitorPx>, primary: MonitorPx?, cursorX: Int, cursorY: Int, cursorScreen: Boolean): MonitorPx? {
      if (cursorScreen) {
         val var9: java.util.Iterator = monitors.iterator();

         var var10000: Any;
         while (true) {
            if (!var9.hasNext()) {
               var10000 = null;
               break;
            }

            val `element$iv`: Any = var9.next();
            if (cursorX >= (`element$iv` as MonitorPx).getLeft()
               && cursorX < (`element$iv` as MonitorPx).getRight()
               && cursorY >= (`element$iv` as MonitorPx).getTop()
               && cursorY < (`element$iv` as MonitorPx).getBottom()) {
               var10000 = `element$iv`;
               break;
            }
         }

         val var6: MonitorPx = var10000 as MonitorPx;
         if (var10000 as MonitorPx != null) {
            return var6;
         }
      }

      var var14: MonitorPx = primary;
      if (primary == null) {
         var14 = CollectionsKt.firstOrNull(monitors) as MonitorPx;
      }

      return var14;
   }
}
