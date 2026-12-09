package com.auralys.desktop

import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier

@Stable
public class Touch(modifier: Modifier, hovered: Boolean, pressed: Boolean) {
   public final val modifier: Modifier
   public final val hovered: Boolean
   public final val pressed: Boolean

   init {
      this.modifier = modifier;
      this.hovered = hovered;
      this.pressed = pressed;
   }
}
