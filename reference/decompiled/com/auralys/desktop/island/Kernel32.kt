package com.auralys.desktop.island

import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference

private interface Kernel32 : Library {
   public abstract fun CreateEventW(attrs: Pointer?, manual: Boolean, initial: Boolean, name: WString?): Pointer? {
   }

   public abstract fun SetEvent(h: Pointer): Boolean {
   }

   public abstract fun CloseHandle(h: Pointer): Boolean {
   }

   public abstract fun GetModuleHandleW(name: WString?): Pointer? {
   }

   public abstract fun GetLastError(): Int {
   }

   public abstract fun GetCurrentProcess(): Pointer {
   }

   public abstract fun GetProcessHandleCount(process: Pointer, count: IntByReference): Boolean {
   }
}
