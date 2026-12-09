package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

private sealed interface Found {
   @StabilityInferred(parameters = 1)
   public data class Text(source: String, text: String) : Found {
      public final val source: String
      public final val text: String

      init {
         this.source = source;
         this.text = text;
      }

      public operator fun component1(): String {
         return this.source;
      }

      public operator fun component2(): String {
         return this.text;
      }

      public fun copy(source: String = this.source, text: String = this.text): com.auralys.desktop.Found.Text {
         return new Found.Text(source, text);
      }

      public override fun toString(): String {
         return "Text(source=${this.source}, text=${this.text})";
      }

      public override fun hashCode(): Int {
         return this.source.hashCode() * 31 + this.text.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Found.Text) {
            return false;
         } else {
            val var2: Found.Text = other as Found.Text;
            if (!(this.source == (other as Found.Text).source)) {
               return false;
            } else {
               return this.text == var2.text;
            }
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public data class Timed(source: String, lines: List<LyricLine>) : Found {
      public final val source: String
      public final val lines: List<LyricLine>

      init {
         this.source = source;
         this.lines = lines;
      }

      public operator fun component1(): String {
         return this.source;
      }

      public operator fun component2(): List<LyricLine> {
         return this.lines;
      }

      public fun copy(source: String = this.source, lines: List<LyricLine> = this.lines): com.auralys.desktop.Found.Timed {
         return new Found.Timed(source, lines);
      }

      public override fun toString(): String {
         return "Timed(source=${this.source}, lines=${this.lines})";
      }

      public override fun hashCode(): Int {
         return this.source.hashCode() * 31 + this.lines.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is Found.Timed) {
            return false;
         } else {
            val var2: Found.Timed = other as Found.Timed;
            if (!(this.source == (other as Found.Timed).source)) {
               return false;
            } else {
               return this.lines == var2.lines;
            }
         }
      }
   }
}
