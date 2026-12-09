package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.ArrayList
import java.util.SortedSet
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nStreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/ListeningStreak\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,614:1\n296#2,2:615\n546#2,6:617\n1745#2:623\n1820#2,3:624\n777#2:627\n873#2,2:628\n*S KotlinDebug\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/ListeningStreak\n*L\n92#1:615,2\n93#1:617,6\n105#1:623\n105#1:624,3\n105#1:627\n105#1:628,2\n*E\n"])
public data class ListeningStreak(current: Int,
   longest: Int,
   totalDays: Int,
   state: StreakState,
   todayMinutes: Int = 0,
   recoveriesLeft: Int = 5,
   missedDay: Long? = null,
   canRecoverNow: Boolean = false,
   recoveredToday: Boolean = false,
   recoveryBlocked: Boolean = false
) {
   public final val current: Int
   public final val longest: Int
   public final val totalDays: Int
   public final val state: StreakState
   public final val todayMinutes: Int
   public final val recoveriesLeft: Int
   public final val missedDay: Long?
   public final val canRecoverNow: Boolean
   public final val recoveredToday: Boolean
   public final val recoveryBlocked: Boolean

   public final val lit: Boolean
      public final get() {
         return this.state === StreakState.ACTIVE;
      }


   public final val tier: StreakTier
      public final get() {
         return StreakTiers.INSTANCE.forDays(this.current);
      }


   public final val nextMilestone: Int?
      public final get() {
         val var3: java.util.Iterator = MILESTONES.iterator();

         var var10000: Any;
         while (true) {
            if (var3.hasNext()) {
               val `element$iv`: Any = var3.next();
               if ((`element$iv` as java.lang.Number).intValue() <= this.current) {
                  continue;
               }

               var10000 = `element$iv`;
               break;
            }

            var10000 = null;
            break;
         }

         return var10000 as Int;
      }


   public final val previousMilestone: Int
      public final get() {
         val `iterator$iv`: java.util.ListIterator = MILESTONES.listIterator(MILESTONES.size());

         var var10000: Any;
         while (true) {
            if (`iterator$iv`.hasPrevious()) {
               val `element$iv`: Any = `iterator$iv`.previous();
               if ((`element$iv` as java.lang.Number).intValue() > this.current) {
                  continue;
               }

               var10000 = `element$iv`;
               break;
            }

            var10000 = null;
            break;
         }

         return if (var10000 as Int != null) var10000 as Int else 0;
      }


   public final val milestoneProgress: Float
      public final get() {
         val var10000: Int = this.getNextMilestone();
         if (var10000 != null) {
            val next: Int = var10000;
            val start: Int = this.getPreviousMilestone();
            return RangesKt.coerceIn((float)(this.current - start) / (float)(next - start), 0.0F, 1.0F);
         } else {
            return 1.0F;
         }
      }


   public final val recoveryProgress: Float
      public final get() {
         return RangesKt.coerceIn((float)this.todayMinutes / (float)10, 0.0F, 1.0F);
      }


   init {
      this.current = current;
      this.longest = longest;
      this.totalDays = totalDays;
      this.state = state;
      this.todayMinutes = todayMinutes;
      this.recoveriesLeft = recoveriesLeft;
      this.missedDay = missedDay;
      this.canRecoverNow = canRecoverNow;
      this.recoveredToday = recoveredToday;
      this.recoveryBlocked = recoveryBlocked;
   }

   public operator fun component1(): Int {
      return this.current;
   }

   public operator fun component2(): Int {
      return this.longest;
   }

   public operator fun component3(): Int {
      return this.totalDays;
   }

   public operator fun component4(): StreakState {
      return this.state;
   }

   public operator fun component5(): Int {
      return this.todayMinutes;
   }

   public operator fun component6(): Int {
      return this.recoveriesLeft;
   }

   public operator fun component7(): Long? {
      return this.missedDay;
   }

   public operator fun component8(): Boolean {
      return this.canRecoverNow;
   }

   public operator fun component9(): Boolean {
      return this.recoveredToday;
   }

   public operator fun component10(): Boolean {
      return this.recoveryBlocked;
   }

   public fun copy(
      current: Int = this.current,
      longest: Int = this.longest,
      totalDays: Int = this.totalDays,
      state: StreakState = this.state,
      todayMinutes: Int = this.todayMinutes,
      recoveriesLeft: Int = this.recoveriesLeft,
      missedDay: Long? = this.missedDay,
      canRecoverNow: Boolean = this.canRecoverNow,
      recoveredToday: Boolean = this.recoveredToday,
      recoveryBlocked: Boolean = this.recoveryBlocked
   ): ListeningStreak {
      return new ListeningStreak(current, longest, totalDays, state, todayMinutes, recoveriesLeft, missedDay, canRecoverNow, recoveredToday, recoveryBlocked);
   }

   public override fun toString(): String {
      return "ListeningStreak(current=${this.current}, longest=${this.longest}, totalDays=${this.totalDays}, state=${this.state}, todayMinutes=${this.todayMinutes}, recoveriesLeft=${this.recoveriesLeft}, missedDay=${this.missedDay}, canRecoverNow=${this.canRecoverNow}, recoveredToday=${this.recoveredToday}, recoveryBlocked=${this.recoveryBlocked})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (Integer.hashCode(this.current) * 31 + Integer.hashCode(this.longest)) * 31
                                                                        + Integer.hashCode(this.totalDays)
                                                                  )
                                                                  * 31
                                                               + this.state.hashCode()
                                                         )
                                                         * 31
                                                      + Integer.hashCode(this.todayMinutes)
                                                )
                                                * 31
                                             + Integer.hashCode(this.recoveriesLeft)
                                       )
                                       * 31
                                    + (if (this.missedDay == null) 0 else this.missedDay.hashCode())
                              )
                              * 31
                           + java.lang.Boolean.hashCode(this.canRecoverNow)
                     )
                     * 31
                  + java.lang.Boolean.hashCode(this.recoveredToday)
            )
            * 31
         + java.lang.Boolean.hashCode(this.recoveryBlocked);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ListeningStreak) {
         return false;
      } else {
         val var2: ListeningStreak = other as ListeningStreak;
         if (this.current != (other as ListeningStreak).current) {
            return false;
         } else if (this.longest != var2.longest) {
            return false;
         } else if (this.totalDays != var2.totalDays) {
            return false;
         } else if (this.state != var2.state) {
            return false;
         } else if (this.todayMinutes != var2.todayMinutes) {
            return false;
         } else if (this.recoveriesLeft != var2.recoveriesLeft) {
            return false;
         } else if (!(this.missedDay == var2.missedDay)) {
            return false;
         } else if (this.canRecoverNow != var2.canRecoverNow) {
            return false;
         } else if (this.recoveredToday != var2.recoveredToday) {
            return false;
         } else {
            return this.recoveryBlocked == var2.recoveryBlocked;
         }
      }
   }

   @JvmStatic
   fun {
      var `$this$filter$iv`: java.lang.Iterable = StreakTiers.INSTANCE.getAll();
      var `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$filter$iv`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add((`element$iv$iv` as StreakTier).getMinDays());
      }

      `$this$filter$iv` = `destination$iv$iv` as java.util.List;
      `destination$iv$iv` = new ArrayList();

      for (Object element$iv$iv : $this$map$iv) {
         if ((var15 as java.lang.Number).intValue() > 0) {
            `destination$iv$iv`.add(var15);
         }
      }

      MILESTONES = `destination$iv$iv` as MutableList<Int>;
      EMPTY = new ListeningStreak(0, 0, 0, StreakState.NONE, 0, 0, null, false, false, false, 1008, null);
   }

   @SourceDebugExtension(["SMAP\nStreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/ListeningStreak$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,614:1\n777#2:615\n873#2,2:616\n777#2:618\n873#2,2:619\n*S KotlinDebug\n*F\n+ 1 Streak.kt\ncom/auralys/desktop/ListeningStreak$Companion\n*L\n110#1:615\n110#1:616,2\n111#1:618\n111#1:619,2\n*E\n"])
   public companion object {
      public const val RECOVERY_MINUTES: Int
      public const val MAX_RECOVERIES: Int
      public final val MILESTONES: List<Int>
      public final val EMPTY: ListeningStreak

      public fun from(days: Collection<Long>, restored: Collection<Long>, today: Long, todayPlayMillis: Long, recoveriesLeft: Int, recoveredToday: Boolean): ListeningStreak {
         val minutes: Int = RangesKt.coerceAtLeast((int)(todayPlayMillis / 60000L), 0);
         val played: java.lang.Iterable = days;
         val run: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if ((playedToday as java.lang.Number).longValue() <= today) {
               run.add(playedToday);
            }
         }

         val playedDays: java.util.Set = CollectionsKt.toSet(run as java.util.List);
         val var24: java.lang.Iterable = restored;
         val `destination$iv$ivx`: java.util.Collection = new ArrayList();

         for (Object element$iv$ivx : var24) {
            if ((`element$iv$ivx` as java.lang.Number).longValue() <= today) {
               `destination$iv$ivx`.add(`element$iv$ivx`);
            }
         }

         val var23: SortedSet = CollectionsKt.toSortedSet(SetsKt.plus(playedDays, `destination$iv$ivx` as java.util.List));
         val var25: ListeningStreak = ListeningStreak.copy$default(
            this.getEMPTY(), 0, 0, 0, null, minutes, recoveriesLeft, null, false, recoveredToday, false, 719, null
         );
         if (var23.isEmpty()) {
            return var25;
         } else {
            var var26: Int = 0;
            var var27: Int = 0;
            var var29: Long = java.lang.Long.MIN_VALUE;

            for (java.lang.Long day : played) {
               var var10000: Int;
               label81: {
                  if (var29 != java.lang.Long.MIN_VALUE) {
                     val var37: Long = var29 + 1L;
                     if (var35 != null) {
                        if (var35 == var37) {
                           var10000 = var27 + 1;
                           break label81;
                        }
                     }
                  }

                  var10000 = 1;
               }

               var27 = var10000;
               if (var10000 > var26) {
                  var26 = var10000;
               }

               var29 = var35;
            }

            val var33: Boolean = playedDays.contains(today);
            val var36: Boolean = !var23.contains(today - 1L) && var23.contains(today - (long)2);
            if (var36 && recoveriesLeft > 0) {
               return ListeningStreak.copy$default(
                  var25,
                  from$runEndingAt(var23, today - (long)2),
                  var26,
                  var23.size(),
                  StreakState.RECOVERABLE,
                  0,
                  0,
                  today - 1L,
                  minutes >= 10,
                  false,
                  false,
                  816,
                  null
               );
            } else {
               val var38: Int = from$runEndingAt(var23, if (var33) today else today - 1L);
               return ListeningStreak.copy$default(
                  var25,
                  var38,
                  var26,
                  var23.size(),
                  if (var38 == 0) StreakState.NONE else (if (var33) StreakState.ACTIVE else StreakState.WAITING),
                  0,
                  0,
                  null,
                  false,
                  false,
                  var36,
                  496,
                  null
               );
            }
         }
      }

      @JvmStatic
      fun `from$runEndingAt`(played: SortedSet<java.lang.Long>, day: Long): Int {
         var cursor: Long = day;

         var count: Int;
         for (count = 0; played.contains(cursor); cursor += -1L) {
            count++;
         }

         return count;
      }
   }
}
