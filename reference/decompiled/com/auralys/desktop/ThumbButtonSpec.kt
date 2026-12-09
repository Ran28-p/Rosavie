package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class ThumbButtonSpec(id: Int, tooltip: String, icon: ThumbIcon, enabled: Boolean, hidden: Boolean) {
   public final val id: Int
   public final val tooltip: String
   public final val icon: ThumbIcon
   public final val enabled: Boolean
   public final val hidden: Boolean

   init {
      this.id = id;
      this.tooltip = tooltip;
      this.icon = icon;
      this.enabled = enabled;
      this.hidden = hidden;
   }

   public operator fun component1(): Int {
      return this.id;
   }

   public operator fun component2(): String {
      return this.tooltip;
   }

   public operator fun component3(): ThumbIcon {
      return this.icon;
   }

   public operator fun component4(): Boolean {
      return this.enabled;
   }

   public operator fun component5(): Boolean {
      return this.hidden;
   }

   public fun copy(
      id: Int = this.id,
      tooltip: String = this.tooltip,
      icon: ThumbIcon = this.icon,
      enabled: Boolean = this.enabled,
      hidden: Boolean = this.hidden
   ): ThumbButtonSpec {
      return new ThumbButtonSpec(id, tooltip, icon, enabled, hidden);
   }

   public override fun toString(): String {
      return "ThumbButtonSpec(id=${this.id}, tooltip=${this.tooltip}, icon=${this.icon}, enabled=${this.enabled}, hidden=${this.hidden})";
   }

   public override fun hashCode(): Int {
      return (((Integer.hashCode(this.id) * 31 + this.tooltip.hashCode()) * 31 + this.icon.hashCode()) * 31 + java.lang.Boolean.hashCode(this.enabled)) * 31
         + java.lang.Boolean.hashCode(this.hidden);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ThumbButtonSpec) {
         return false;
      } else {
         val var2: ThumbButtonSpec = other as ThumbButtonSpec;
         if (this.id != (other as ThumbButtonSpec).id) {
            return false;
         } else if (!(this.tooltip == var2.tooltip)) {
            return false;
         } else if (this.icon != var2.icon) {
            return false;
         } else if (this.enabled != var2.enabled) {
            return false;
         } else {
            return this.hidden == var2.hidden;
         }
      }
   }
}
