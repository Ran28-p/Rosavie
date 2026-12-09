package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.time.LocalDate
import java.time.YearMonth
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nStreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/StreakRecoveries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,614:1\n1801#2,10:615\n2199#2:625\n2200#2:627\n1811#2:628\n2118#2,4:629\n1#3:626\n*S KotlinDebug\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/StreakRecoveries\n*L\n157#1:615,10\n157#1:625\n157#1:627\n157#1:628\n168#1:629,4\n157#1:626\n*E\n"])
public object StreakRecoveries {
   public fun parse(stored: String?): List<com.auralys.desktop.StreakRecoveries.Entry> {
      var var10000: java.lang.String = stored;
      if (stored == null) {
         var10000 = "";
      }

      val var20: java.lang.Iterable = StringsKt.split$default(var10000, new char[]{','}, false, 0, 6, null);
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
         val p: java.util.List = StringsKt.split$default(`element$iv$iv$iv` as java.lang.String, new char[]{':'}, false, 0, 6, null);
         var10000 = CollectionsKt.getOrNull(p, 0) as java.lang.String;
         val var21: java.lang.Long = if (var10000 != null) StringsKt.toLongOrNull(var10000) else null;
         var10000 = CollectionsKt.getOrNull(p, 1) as java.lang.String;
         val b: java.lang.Long = if (var10000 != null) StringsKt.toLongOrNull(var10000) else null;
         val var26: StreakRecoveries.Entry = if (p.size() == 2 && var21 != null && b != null) new StreakRecoveries.Entry(var21, b) else null;
         if (var26 != null) {
            `destination$iv$iv`.add(var26);
         }
      }

      return `destination$iv$iv` as MutableList<StreakRecoveries.Entry>;
   }

   public fun serialize(entries: List<com.auralys.desktop.StreakRecoveries.Entry>): String {
      return CollectionsKt.joinToString$default(entries, ",", null, null, 0, null, StreakRecoveries::serialize$lambda$0, 30, null);
   }

   public fun left(entries: List<com.auralys.desktop.StreakRecoveries.Entry>, today: Long): Int {
      val month: YearMonth = YearMonth.from(LocalDate.ofEpochDay(today));
      val `$this$count$iv`: java.lang.Iterable = entries;
      val var10000: Int;
      if (entries is java.util.Collection && (entries as java.util.Collection).isEmpty()) {
         var10000 = 0;
      } else {
         val `count$iv`: Int = 0;

         for (Object element$iv : $this$count$iv) {
            if (YearMonth.from(LocalDate.ofEpochDay((`element$iv` as StreakRecoveries.Entry).getUsedOnDay())) == month) {
               if (++`count$iv` < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         var10000 = `count$iv`;
      }

      return RangesKt.coerceAtLeast(5 - var10000, 0);
   }

   @JvmStatic
   fun `serialize$lambda$0`(it: StreakRecoveries.Entry): java.lang.CharSequence {
      return "${it.getMissedDay()}:${it.getUsedOnDay()}";
   }

   @StabilityInferred(parameters = 1)
   public data class Entry(missedDay: Long, usedOnDay: Long) {
      public final val missedDay: Long
      public final val usedOnDay: Long

      init {
         this.missedDay = missedDay;
         this.usedOnDay = usedOnDay;
      }

      public operator fun component1(): Long {
         return this.missedDay;
      }

      public operator fun component2(): Long {
         return this.usedOnDay;
      }

      public fun copy(missedDay: Long = this.missedDay, usedOnDay: Long = this.usedOnDay): com.auralys.desktop.StreakRecoveries.Entry {
         return new StreakRecoveries.Entry(missedDay, usedOnDay);
      }

      public override fun toString(): String {
         return "Entry(missedDay=${this.missedDay}, usedOnDay=${this.usedOnDay})";
      }

      public override fun hashCode(): Int {
         return java.lang.Long.hashCode(this.missedDay) * 31 + java.lang.Long.hashCode(this.usedOnDay);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is StreakRecoveries.Entry) {
            return false;
         } else {
            val var2: StreakRecoveries.Entry = other as StreakRecoveries.Entry;
            if (this.missedDay != (other as StreakRecoveries.Entry).missedDay) {
               return false;
            } else {
               return this.usedOnDay == var2.usedOnDay;
            }
         }
      }
   }
}
