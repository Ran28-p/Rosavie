package com.auralys.desktop

public interface TrayApi {
   public val supported: Boolean

   public abstract fun add(items: List<TrayItem>, tooltip: String, handler: TrayHandler): Boolean {
   }

   public abstract fun update(items: List<TrayItem>, tooltip: String) {
   }

   public abstract fun remove() {
   }

   public abstract fun taskbarHandle(): Long {
   }
}
