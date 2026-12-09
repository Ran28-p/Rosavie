package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.vector.ImageVector

@StabilityInferred(parameters = 1)
public class MenuEntry(label: String, icon: ImageVector? = null, danger: Boolean = false, keepOpen: Boolean = false, action: () -> Unit) {
   public final val label: String
   public final val icon: ImageVector?
   public final val danger: Boolean
   public final val keepOpen: Boolean
   public final val action: () -> Unit

   init {
      this.label = label;
      this.icon = icon;
      this.danger = danger;
      this.keepOpen = keepOpen;
      this.action = action;
   }
}
