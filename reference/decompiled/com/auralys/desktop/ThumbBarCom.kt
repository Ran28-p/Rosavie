package com.auralys.desktop

public interface ThumbBarCom {
   public abstract fun create(): Int {
   }

   public abstract fun add(hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
   }

   public abstract fun update(hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
   }

   public abstract fun release() {
   }

   public abstract fun dispose() {
   }
}
