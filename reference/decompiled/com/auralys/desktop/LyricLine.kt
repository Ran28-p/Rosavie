package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class LyricLine(ms: Long, text: String, endMs: Long = 0L) {
   public final val ms: Long
   public final val text: String
   public final val endMs: Long

   init {
      this.ms = ms;
      this.text = text;
      this.endMs = endMs;
   }

   public operator fun component1(): Long {
      return this.ms;
   }

   public operator fun component2(): String {
      return this.text;
   }

   public operator fun component3(): Long {
      return this.endMs;
   }

   public fun copy(ms: Long = this.ms, text: String = this.text, endMs: Long = this.endMs): LyricLine {
      return new LyricLine(ms, text, endMs);
   }

   public override fun toString(): String {
      return "LyricLine(ms=${this.ms}, text=${this.text}, endMs=${this.endMs})";
   }

   public override fun hashCode(): Int {
      return (java.lang.Long.hashCode(this.ms) * 31 + this.text.hashCode()) * 31 + java.lang.Long.hashCode(this.endMs);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is LyricLine) {
         return false;
      } else {
         val var2: LyricLine = other as LyricLine;
         if (this.ms != (other as LyricLine).ms) {
            return false;
         } else if (!(this.text == var2.text)) {
            return false;
         } else {
            return this.endMs == var2.endMs;
         }
      }
   }
}
