package com.auralys.desktop.sync

private data class EvKey(id: String, at: Long) {
   public final val id: String
   public final val at: Long

   init {
      this.id = id;
      this.at = at;
   }

   public operator fun component1(): String {
      return this.id;
   }

   public operator fun component2(): Long {
      return this.at;
   }

   public fun copy(id: String = this.id, at: Long = this.at): EvKey {
      return new EvKey(id, at);
   }

   public override fun toString(): String {
      return "EvKey(id=${this.id}, at=${this.at})";
   }

   public override fun hashCode(): Int {
      return this.id.hashCode() * 31 + java.lang.Long.hashCode(this.at);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is EvKey) {
         return false;
      } else {
         val var2: EvKey = other as EvKey;
         if (!(this.id == (other as EvKey).id)) {
            return false;
         } else {
            return this.at == var2.at;
         }
      }
   }
}
