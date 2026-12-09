package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class SnapLiked(id: String, at: Long? = null) {
   public final val id: String
   public final val at: Long?

   init {
      this.id = id;
      this.at = at;
   }

   public operator fun component1(): String {
      return this.id;
   }

   public operator fun component2(): Long? {
      return this.at;
   }

   public fun copy(id: String = this.id, at: Long? = this.at): SnapLiked {
      return new SnapLiked(id, at);
   }

   public override fun toString(): String {
      return "SnapLiked(id=${this.id}, at=${this.at})";
   }

   public override fun hashCode(): Int {
      return this.id.hashCode() * 31 + (if (this.at == null) 0 else this.at.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SnapLiked) {
         return false;
      } else {
         val var2: SnapLiked = other as SnapLiked;
         if (!(this.id == (other as SnapLiked).id)) {
            return false;
         } else {
            return this.at == var2.at;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<SnapLiked> {
         return SnapLiked.$serializer.INSTANCE as KSerializer<SnapLiked>;
      }
   }
}
