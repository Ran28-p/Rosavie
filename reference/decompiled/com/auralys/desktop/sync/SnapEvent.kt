package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class SnapEvent(id: String, at: Long, ms: Long = 0L) {
   public final val id: String
   public final val at: Long
   public final val ms: Long

   init {
      this.id = id;
      this.at = at;
      this.ms = ms;
   }

   public operator fun component1(): String {
      return this.id;
   }

   public operator fun component2(): Long {
      return this.at;
   }

   public operator fun component3(): Long {
      return this.ms;
   }

   public fun copy(id: String = this.id, at: Long = this.at, ms: Long = this.ms): SnapEvent {
      return new SnapEvent(id, at, ms);
   }

   public override fun toString(): String {
      return "SnapEvent(id=${this.id}, at=${this.at}, ms=${this.ms})";
   }

   public override fun hashCode(): Int {
      return (this.id.hashCode() * 31 + java.lang.Long.hashCode(this.at)) * 31 + java.lang.Long.hashCode(this.ms);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SnapEvent) {
         return false;
      } else {
         val var2: SnapEvent = other as SnapEvent;
         if (!(this.id == (other as SnapEvent).id)) {
            return false;
         } else if (this.at != var2.at) {
            return false;
         } else {
            return this.ms == var2.ms;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<SnapEvent> {
         return SnapEvent.$serializer.INSTANCE as KSerializer<SnapEvent>;
      }
   }
}
