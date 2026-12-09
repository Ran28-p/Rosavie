package com.auralys.desktop

import com.sun.jna.Callback
import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.WString

private interface WinProcApi : Library {
   public abstract fun RegisterWindowMessageW(name: WString): Int {
   }

   public abstract fun SetWindowLongPtrW(hWnd: Pointer, index: Int, proc: Callback): Pointer? {
   }

   public abstract fun SetWindowLongPtrW(hWnd: Pointer, index: Int, proc: Pointer?): Pointer? {
   }

   public abstract fun GetWindowLongPtrW(hWnd: Pointer, index: Int): Pointer? {
   }

   public abstract fun CallWindowProcW(prev: Pointer, hWnd: Pointer?, msg: Int, wParam: Long, lParam: Long): Long {
   }

   public abstract fun DefWindowProcW(hWnd: Pointer?, msg: Int, wParam: Long, lParam: Long): Long {
   }
}
