package com.auralys.desktop

public interface WindowSubclass {
   public abstract fun install(hwnd: Long): Boolean {
   }

   public abstract fun setEnabled(on: Boolean) {
   }

   public abstract fun uninstall() {
   }
}
