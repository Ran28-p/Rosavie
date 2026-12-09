package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

public sealed interface LyricsState {
   @StabilityInferred(parameters = 1)
   public data object Loading : LyricsState {
      public override fun toString(): String {
         return "Loading";
      }

      public override fun hashCode(): Int {
         return -912050399;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is LyricsState.Loading;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object None : LyricsState {
      public override fun toString(): String {
         return "None";
      }

      public override fun hashCode(): Int {
         return -1249203341;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is LyricsState.None;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Plain(text: String, source: String = "") : LyricsState {
      public final val text: String
      public final val source: String

      init {
         this.text = text;
         this.source = source;
      }

      public operator fun component1(): String {
         return this.text;
      }

      public operator fun component2(): String {
         return this.source;
      }

      public fun copy(text: String = this.text, source: String = this.source): com.auralys.desktop.LyricsState.Plain {
         return new LyricsState.Plain(text, source);
      }

      public override fun toString(): String {
         return "Plain(text=${this.text}, source=${this.source})";
      }

      public override fun hashCode(): Int {
         return this.text.hashCode() * 31 + this.source.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is LyricsState.Plain) {
            return false;
         } else {
            val var2: LyricsState.Plain = other as LyricsState.Plain;
            if (!(this.text == (other as LyricsState.Plain).text)) {
               return false;
            } else {
               return this.source == var2.source;
            }
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public data class Synced(lines: List<LyricLine>, source: String = "") : LyricsState {
      public final val lines: List<LyricLine>
      public final val source: String

      init {
         this.lines = lines;
         this.source = source;
      }

      public operator fun component1(): List<LyricLine> {
         return this.lines;
      }

      public operator fun component2(): String {
         return this.source;
      }

      public fun copy(lines: List<LyricLine> = this.lines, source: String = this.source): com.auralys.desktop.LyricsState.Synced {
         return new LyricsState.Synced(lines, source);
      }

      public override fun toString(): String {
         return "Synced(lines=${this.lines}, source=${this.source})";
      }

      public override fun hashCode(): Int {
         return this.lines.hashCode() * 31 + this.source.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is LyricsState.Synced) {
            return false;
         } else {
            val var2: LyricsState.Synced = other as LyricsState.Synced;
            if (!(this.lines == (other as LyricsState.Synced).lines)) {
               return false;
            } else {
               return this.source == var2.source;
            }
         }
      }
   }
}
