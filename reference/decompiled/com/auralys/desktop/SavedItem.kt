package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class SavedItem(kind: String, id: String, title: String, subtitle: String = "", thumb: String? = null) {
   public final val kind: String
   public final val id: String
   public final val title: String
   public final val subtitle: String
   public final val thumb: String?

   init {
      this.kind = kind;
      this.id = id;
      this.title = title;
      this.subtitle = subtitle;
      this.thumb = thumb;
   }

   public operator fun component1(): String {
      return this.kind;
   }

   public operator fun component2(): String {
      return this.id;
   }

   public operator fun component3(): String {
      return this.title;
   }

   public operator fun component4(): String {
      return this.subtitle;
   }

   public operator fun component5(): String? {
      return this.thumb;
   }

   public fun copy(kind: String = this.kind, id: String = this.id, title: String = this.title, subtitle: String = this.subtitle, thumb: String? = this.thumb): SavedItem {
      return new SavedItem(kind, id, title, subtitle, thumb);
   }

   public override fun toString(): String {
      return "SavedItem(kind=${this.kind}, id=${this.id}, title=${this.title}, subtitle=${this.subtitle}, thumb=${this.thumb})";
   }

   public override fun hashCode(): Int {
      return (((this.kind.hashCode() * 31 + this.id.hashCode()) * 31 + this.title.hashCode()) * 31 + this.subtitle.hashCode()) * 31
         + (if (this.thumb == null) 0 else this.thumb.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SavedItem) {
         return false;
      } else {
         val var2: SavedItem = other as SavedItem;
         if (!(this.kind == (other as SavedItem).kind)) {
            return false;
         } else if (!(this.id == var2.id)) {
            return false;
         } else if (!(this.title == var2.title)) {
            return false;
         } else if (!(this.subtitle == var2.subtitle)) {
            return false;
         } else {
            return this.thumb == var2.thumb;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<SavedItem> {
         return SavedItem.$serializer.INSTANCE as KSerializer<SavedItem>;
      }
   }
}
