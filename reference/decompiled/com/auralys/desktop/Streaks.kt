package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nStreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/Streaks\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,614:1\n1745#2:615\n1820#2,3:616\n2091#2,3:619\n2091#2,3:622\n1227#2:625\n1#3:626\n*S KotlinDebug\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/Streaks\n*L\n179#1:615\n179#1:616,3\n183#1:619,3\n190#1:622,3\n193#1:625\n*E\n"])
public object Streaks {
   public fun dayOf(at: Long): Long {
      return Instant.ofEpochMilli(at).atZone(ZoneId.systemDefault()).toLocalDate().toEpochDay();
   }

   public fun compute(today: Long = LocalDate.now().toEpochDay()): ListeningStreak {
      val entries: java.util.List = StreakRecoveries.INSTANCE.parse(Store.INSTANCE.getSettings().getStreakRecoveries());
      val var10000: ListeningStreak.Companion = ListeningStreak.Companion;
      val var10001: java.util.Collection = Store.INSTANCE.getListeningDays().toList();
      var `$this$any$iv`: java.lang.Iterable = entries;
      val `element$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));

      for (Object item$iv$iv : $this$any$iv) {
         `element$iv`.add((`item$iv$iv` as StreakRecoveries.Entry).getMissedDay());
      }

      val var10002: java.util.Collection = `element$iv` as java.util.List;
      val var10004: Long = Store.INSTANCE.playMillisOn(today);
      val var10005: Int = StreakRecoveries.INSTANCE.left(entries, today);
      `$this$any$iv` = entries;
      var var28: Boolean;
      if (entries is java.util.Collection && (entries as java.util.Collection).isEmpty()) {
         var28 = false;
      } else {
         label44: {
            for (Object element$ivx : $this$any$iv) {
               if ((`element$ivx` as StreakRecoveries.Entry).getUsedOnDay() == today) {
                  var28 = true;
                  break label44;
               }
            }

            var28 = false;
         }
      }

      return var10000.from(var10001, var10002, today, var10004, var10005, var28);
   }

   public fun recover(missed: Long, today: Long) {
      val entries: java.util.List = StreakRecoveries.INSTANCE.parse(Store.INSTANCE.getSettings().getStreakRecoveries());
      val kept: java.lang.Iterable = entries;
      var var10000: Boolean;
      if (entries is java.util.Collection && (entries as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         label41: {
            for (Object element$iv : $this$any$iv) {
               if ((`element$iv` as StreakRecoveries.Entry).getMissedDay() == missed) {
                  var10000 = true;
                  break label41;
               }
            }

            var10000 = false;
         }
      }

      if (!var10000 && StreakRecoveries.INSTANCE.left(entries, today) > 0) {
         Store.INSTANCE.update(Streaks::recover$lambda$2);
      }
   }

   public fun refreshRecovery() {
      val today: Long = LocalDate.now().toEpochDay();
      val s: ListeningStreak = this.compute(today);
      if (s.getCanRecoverNow()) {
         val var10000: java.lang.Long = s.getMissedDay();
         if (var10000 != null) {
            INSTANCE.recover(var10000.longValue(), today);
         }
      }
   }

   @JvmStatic
   fun `recover$lambda$2`(`$kept`: java.util.List, `$missed`: Long, `$today`: Long, it: Settings): Settings {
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
         StreakRecoveries.INSTANCE.serialize(CollectionsKt.plus(`$kept`, new StreakRecoveries.Entry(`$missed`, `$today`))),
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
         -33554433,
         -1,
         -1,
         1023,
         null
      );
   }
}
