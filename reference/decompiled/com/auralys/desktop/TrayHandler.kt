package com.auralys.desktop

public interface TrayHandler {
   public abstract fun onCommand(command: TrayCommand) {
   }

   public abstract fun onIconClick() {
   }
}
