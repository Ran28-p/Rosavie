package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class HotkeySpec(id: Int, group: HotGroup, action: HotAction, label: String, modifiers: Int, vk: Int, repeats: Boolean) {
   public final val id: Int
   public final val group: HotGroup
   public final val action: HotAction
   public final val label: String
   public final val modifiers: Int
   public final val vk: Int
   public final val repeats: Boolean

   init {
      this.id = id;
      this.group = group;
      this.action = action;
      this.label = label;
      this.modifiers = modifiers;
      this.vk = vk;
      this.repeats = repeats;
   }
}
