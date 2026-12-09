package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class Stats(totalMinutes: Long,
   plays: Int,
   uniqueSongs: Int,
   topSongs: List<Ranked>,
   topArtists: List<Ranked>,
   streak: Int,
   longestStreak: Int,
   activeToday: Boolean,
   last14: List<Int>,
   activeDays: Int = 0,
   uniqueArtists: Int = 0
) {
   public final val totalMinutes: Long
   public final val plays: Int
   public final val uniqueSongs: Int
   public final val topSongs: List<Ranked>
   public final val topArtists: List<Ranked>
   public final val streak: Int
   public final val longestStreak: Int
   public final val activeToday: Boolean
   public final val last14: List<Int>
   public final val activeDays: Int
   public final val uniqueArtists: Int

   init {
      this.totalMinutes = totalMinutes;
      this.plays = plays;
      this.uniqueSongs = uniqueSongs;
      this.topSongs = topSongs;
      this.topArtists = topArtists;
      this.streak = streak;
      this.longestStreak = longestStreak;
      this.activeToday = activeToday;
      this.last14 = last14;
      this.activeDays = activeDays;
      this.uniqueArtists = uniqueArtists;
   }

   public operator fun component1(): Long {
      return this.totalMinutes;
   }

   public operator fun component2(): Int {
      return this.plays;
   }

   public operator fun component3(): Int {
      return this.uniqueSongs;
   }

   public operator fun component4(): List<Ranked> {
      return this.topSongs;
   }

   public operator fun component5(): List<Ranked> {
      return this.topArtists;
   }

   public operator fun component6(): Int {
      return this.streak;
   }

   public operator fun component7(): Int {
      return this.longestStreak;
   }

   public operator fun component8(): Boolean {
      return this.activeToday;
   }

   public operator fun component9(): List<Int> {
      return this.last14;
   }

   public operator fun component10(): Int {
      return this.activeDays;
   }

   public operator fun component11(): Int {
      return this.uniqueArtists;
   }

   public fun copy(
      totalMinutes: Long = this.totalMinutes,
      plays: Int = this.plays,
      uniqueSongs: Int = this.uniqueSongs,
      topSongs: List<Ranked> = this.topSongs,
      topArtists: List<Ranked> = this.topArtists,
      streak: Int = this.streak,
      longestStreak: Int = this.longestStreak,
      activeToday: Boolean = this.activeToday,
      last14: List<Int> = this.last14,
      activeDays: Int = this.activeDays,
      uniqueArtists: Int = this.uniqueArtists
   ): Stats {
      return new Stats(totalMinutes, plays, uniqueSongs, topSongs, topArtists, streak, longestStreak, activeToday, last14, activeDays, uniqueArtists);
   }

   public override fun toString(): String {
      return "Stats(totalMinutes=${this.totalMinutes}, plays=${this.plays}, uniqueSongs=${this.uniqueSongs}, topSongs=${this.topSongs}, topArtists=${this.topArtists}, streak=${this.streak}, longestStreak=${this.longestStreak}, activeToday=${this.activeToday}, last14=${this.last14}, activeDays=${this.activeDays}, uniqueArtists=${this.uniqueArtists})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (
                                                                              (java.lang.Long.hashCode(this.totalMinutes) * 31 + Integer.hashCode(this.plays))
                                                                                    * 31
                                                                                 + Integer.hashCode(this.uniqueSongs)
                                                                           )
                                                                           * 31
                                                                        + this.topSongs.hashCode()
                                                                  )
                                                                  * 31
                                                               + this.topArtists.hashCode()
                                                         )
                                                         * 31
                                                      + Integer.hashCode(this.streak)
                                                )
                                                * 31
                                             + Integer.hashCode(this.longestStreak)
                                       )
                                       * 31
                                    + java.lang.Boolean.hashCode(this.activeToday)
                              )
                              * 31
                           + this.last14.hashCode()
                     )
                     * 31
                  + Integer.hashCode(this.activeDays)
            )
            * 31
         + Integer.hashCode(this.uniqueArtists);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is Stats) {
         return false;
      } else {
         val var2: Stats = other as Stats;
         if (this.totalMinutes != (other as Stats).totalMinutes) {
            return false;
         } else if (this.plays != var2.plays) {
            return false;
         } else if (this.uniqueSongs != var2.uniqueSongs) {
            return false;
         } else if (!(this.topSongs == var2.topSongs)) {
            return false;
         } else if (!(this.topArtists == var2.topArtists)) {
            return false;
         } else if (this.streak != var2.streak) {
            return false;
         } else if (this.longestStreak != var2.longestStreak) {
            return false;
         } else if (this.activeToday != var2.activeToday) {
            return false;
         } else if (!(this.last14 == var2.last14)) {
            return false;
         } else if (this.activeDays != var2.activeDays) {
            return false;
         } else {
            return this.uniqueArtists == var2.uniqueArtists;
         }
      }
   }
}
