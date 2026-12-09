package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nStreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/StreakTiers\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,614:1\n1745#2:615\n1820#2,3:616\n546#2,6:619\n*S KotlinDebug\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/StreakTiers\n*L\n225#1:615\n225#1:616,3\n241#1:619,6\n*E\n"])
public object StreakTiers {
   public final val all: List<StreakTier> =
      CollectionsKt.listOf(
         new StreakTier[]{
            INSTANCE.t(
               0,
               0,
               "Padam",
               CollectionsKt.listOf(new java.lang.Long[]{4294933026L, 4294941245L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294941245L, 4294947655L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294953310L, 4294963376L}),
               4294941245L,
               0,
               0,
               false
            ),
            INSTANCE.t(
               1,
               1,
               "Percikan",
               CollectionsKt.listOf(new java.lang.Long[]{4294933026L, 4294941245L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294941245L, 4294947655L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294953310L, 4294963376L}),
               4294941245L,
               0,
               2,
               false
            ),
            INSTANCE.t(
               2,
               3,
               "Menyala",
               CollectionsKt.listOf(new java.lang.Long[]{4294924831L, 4294937131L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294937131L, 4294947655L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294953310L, 4294963376L}),
               4294933026L,
               1,
               4,
               false
            ),
            INSTANCE.t(
               3,
               7,
               "Membara",
               CollectionsKt.listOf(new java.lang.Long[]{4293932572L, 4294928930L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294928930L, 4294942768L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294953047L, 4294963376L}),
               4294924831L,
               2,
               6,
               false
            ),
            INSTANCE.t(
               4,
               14,
               "Berkobar",
               CollectionsKt.listOf(new java.lang.Long[]{4292353594L, 4294921516L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294921516L, 4294941230L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294950989L, 4294962608L}),
               4294917437L,
               3,
               9,
               false
            ),
            INSTANCE.t(
               5,
               30,
               "Inferno",
               CollectionsKt.listOf(new java.lang.Long[]{4290057579L, 4294917486L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294917486L, 4294941261L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294948971L, 4294962120L}),
               4294913662L,
               4,
               12,
               false
            ),
            INSTANCE.t(
               6,
               50,
               "Api Biru",
               CollectionsKt.listOf(new java.lang.Long[]{4279715814L, 4281306367L}),
               CollectionsKt.listOf(new java.lang.Long[]{4281306367L, 4284274431L}),
               CollectionsKt.listOf(new java.lang.Long[]{4290310655L, 4294967295L}),
               4281306367L,
               4,
               15,
               false
            ),
            INSTANCE.t(
               7,
               100,
               "Plasma",
               CollectionsKt.listOf(new java.lang.Long[]{4286265087L, 4289096703L}),
               CollectionsKt.listOf(new java.lang.Long[]{4289096703L, 4292456191L}),
               CollectionsKt.listOf(new java.lang.Long[]{4293975295L, 4294967295L}),
               4287249919L,
               4,
               20,
               true
            ),
            INSTANCE.t(
               8,
               365,
               "Legenda",
               CollectionsKt.listOf(new java.lang.Long[]{4293827080L, 4294951450L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294951450L, 4294960768L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294963632L, 4294967295L}),
               4294947584L,
               4,
               24,
               true
            ),
            INSTANCE.t(
               9,
               1000,
               "Abadi",
               CollectionsKt.listOf(new java.lang.Long[]{4294917550L, 4286336511L, 4278237439L}),
               CollectionsKt.listOf(new java.lang.Long[]{4286336511L, 4278244607L, 4284284848L}),
               CollectionsKt.listOf(new java.lang.Long[]{4294967295L, 4293459958L}),
               4283279103L,
               4,
               28,
               true
            )
         }
      )

   private fun t(i: Int, days: Int, name: String, outer: List<Long>, mid: List<Long>, core: List<Long>, glow: Long, tongues: Int, embers: Int, halo: Boolean): StreakTier {
      var `$this$map$iv`: java.lang.Iterable = outer;
      var `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(outer, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(Color.box-impl(ColorKt.Color((`item$iv$iv` as java.lang.Number).longValue())));
      }

      val var25: java.util.List = `destination$iv$iv` as java.util.List;
      `$this$map$iv` = mid;
      `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(mid, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(Color.box-impl(ColorKt.Color((var50 as java.lang.Number).longValue())));
      }

      val var26: java.util.List = `destination$iv$iv` as java.util.List;
      `$this$map$iv` = core;
      `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(core, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(Color.box-impl(ColorKt.Color((var51 as java.lang.Number).longValue())));
      }

      return new StreakTier(i, days, name, var25, var26, `destination$iv$iv` as java.util.List, ColorKt.Color(glow), tongues, embers, halo, null);
   }

   public fun forDays(days: Int): StreakTier {
      val `iterator$iv`: java.util.ListIterator = all.listIterator(all.size());

      var var10000: Any;
      while (true) {
         if (`iterator$iv`.hasPrevious()) {
            val `element$iv`: Any = `iterator$iv`.previous();
            if ((`element$iv` as StreakTier).getMinDays() > days) {
               continue;
            }

            var10000 = (StreakTier)`element$iv`;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 == null) {
         var10000 = CollectionsKt.first(all) as StreakTier;
      }

      return var10000;
   }
}
