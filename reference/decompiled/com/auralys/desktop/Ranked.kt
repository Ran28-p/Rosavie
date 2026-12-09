package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class Ranked(key: String, title: String, subtitle: String, thumb: String?, count: Int, minutes: Long) {
   public final val key: String
   public final val title: String
   public final val subtitle: String
   public final val thumb: String?
   public final val count: Int
   public final val minutes: Long

   init {
      this.key = key;
      this.title = title;
      this.subtitle = subtitle;
      this.thumb = thumb;
      this.count = count;
      this.minutes = minutes;
   }

   public operator fun component1(): String {
      return this.key;
   }

   public operator fun component2(): String {
      return this.title;
   }

   public operator fun component3(): String {
      return this.subtitle;
   }

   public operator fun component4(): String? {
      return this.thumb;
   }

   public operator fun component5(): Int {
      return this.count;
   }

   public operator fun component6(): Long {
      return this.minutes;
   }

   public fun copy(
      key: String = this.key,
      title: String = this.title,
      subtitle: String = this.subtitle,
      thumb: String? = this.thumb,
      count: Int = this.count,
      minutes: Long = this.minutes
   ): Ranked {
      return new Ranked(key, title, subtitle, thumb, count, minutes);
   }

   public override fun toString(): String {
      return "Ranked(key=${this.key}, title=${this.title}, subtitle=${this.subtitle}, thumb=${this.thumb}, count=${this.count}, minutes=${this.minutes})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        ((this.key.hashCode() * 31 + this.title.hashCode()) * 31 + this.subtitle.hashCode()) * 31
                           + (if (this.thumb == null) 0 else this.thumb.hashCode())
                     )
                     * 31
                  + Integer.hashCode(this.count)
            )
            * 31
         + java.lang.Long.hashCode(this.minutes);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is Ranked) {
         return false;
      } else {
         val var2: Ranked = other as Ranked;
         if (!(this.key == (other as Ranked).key)) {
            return false;
         } else if (!(this.title == var2.title)) {
            return false;
         } else if (!(this.subtitle == var2.subtitle)) {
            return false;
         } else if (!(this.thumb == var2.thumb)) {
            return false;
         } else if (this.count != var2.count) {
            return false;
         } else {
            return this.minutes == var2.minutes;
         }
      }
   }
}
