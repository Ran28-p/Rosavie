package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.YTItem
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSettingsExtra.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsExtra.kt\ncom/auralys/desktop/ExtraRules\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n832#2:206\n862#2,2:207\n*S KotlinDebug\n*F\n+ 1 SettingsExtra.kt\ncom/auralys/desktop/ExtraRules\n*L\n50#1:206\n50#1:207,2\n*E\n"])
public object ExtraRules {
   public final val startPageNames: List<String> = CollectionsKt.listOf(new java.lang.String[]{"Beranda", "Jelajahi", "Pustaka"})

   public fun startRoute(page: Int): Route {
      var var10000: Route;
      switch (page) {
         case 1:
            var10000 = Route.Explore.INSTANCE;
            break;
         case 2:
            var10000 = new Route.Library(0, 1, null);
            break;
         default:
            var10000 = Route.Home.INSTANCE;
      }

      return var10000;
   }

   public fun cornerScale(style: Int): Float {
      var var10000: Float;
      switch (style) {
         case 0:
            var10000 = 0.4F;
            break;
         case 1:
         default:
            var10000 = 1.0F;
            break;
         case 2:
            var10000 = 1.5F;
      }

      return var10000;
   }

   public fun rowHeightDp(density: Int): Int {
      return if (density == 1) 46 else 56;
   }

   public fun restartsSong(positionMs: Long, restartSec: Int, index: Int): Boolean {
      return index <= 0 || restartSec > 0 && positionMs > restartSec * 1000L;
   }

   public fun historyCutoff(days: Int, nowMs: Long): Long? {
      return if (days <= 0) null else nowMs - (long)days * 86400000L;
   }

   public fun startVolume(percent: Int): Float? {
      return if (percent < 0) null else (float)RangesKt.coerceIn(percent, 0, 100) / 100.0F;
   }

   public fun searchFilter(i: Int): Int {
      return RangesKt.coerceIn(i, 0, 4);
   }

   public fun <T : YTItem> withoutExplicit(items: List<T>, hide: Boolean): List<T> {
      val var10000: java.util.List;
      if (hide) {
         val `$this$filterNot$iv`: java.lang.Iterable = items;
         val `destination$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filterNot$iv) {
            if (!(`element$iv$iv` as YTItem).getExplicit()) {
               `destination$iv$iv`.add(`element$iv$iv`);
            }
         }

         var10000 = `destination$iv$iv` as java.util.List;
      } else {
         var10000 = items;
      }

      return var10000;
   }

   public fun <T> radioSlice(items: List<T>, size: Int): List<T> {
      return if (size > 0) CollectionsKt.take(items, size) else items;
   }

   public fun pruneHistory() {
      val var10000: java.lang.Long = this.historyCutoff(Store.INSTANCE.getSettings().getHistoryDays(), System.currentTimeMillis());
      if (var10000 != null) {
         Store.INSTANCE.pruneEvents(var10000);
      }
   }
}
