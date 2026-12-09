package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class TrayItem(command: TrayCommand?, label: String, enabled: Boolean = true, checked: Boolean? = null) {
   public final val command: TrayCommand?
   public final val label: String
   public final val enabled: Boolean
   public final val checked: Boolean?

   public final val separator: Boolean
      public final get() {
         return this.command == null && this.label.length() == 0;
      }


   init {
      this.command = command;
      this.label = label;
      this.enabled = enabled;
      this.checked = checked;
   }

   public operator fun component1(): TrayCommand? {
      return this.command;
   }

   public operator fun component2(): String {
      return this.label;
   }

   public operator fun component3(): Boolean {
      return this.enabled;
   }

   public operator fun component4(): Boolean? {
      return this.checked;
   }

   public fun copy(command: TrayCommand? = this.command, label: String = this.label, enabled: Boolean = this.enabled, checked: Boolean? = this.checked): TrayItem {
      return new TrayItem(command, label, enabled, checked);
   }

   public override fun toString(): String {
      return "TrayItem(command=${this.command}, label=${this.label}, enabled=${this.enabled}, checked=${this.checked})";
   }

   public override fun hashCode(): Int {
      return (((if (this.command == null) 0 else this.command.hashCode()) * 31 + this.label.hashCode()) * 31 + java.lang.Boolean.hashCode(this.enabled)) * 31
         + (if (this.checked == null) 0 else this.checked.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is TrayItem) {
         return false;
      } else {
         val var2: TrayItem = other as TrayItem;
         if (this.command != (other as TrayItem).command) {
            return false;
         } else if (!(this.label == var2.label)) {
            return false;
         } else if (this.enabled != var2.enabled) {
            return false;
         } else {
            return this.checked == var2.checked;
         }
      }
   }

   public companion object {
      public final val SEPARATOR: TrayItem
   }
}
