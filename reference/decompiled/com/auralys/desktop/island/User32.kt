package com.auralys.desktop.island

import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.WString

private interface User32 : Library {
   public abstract fun RegisterClassExW(wc: Pointer): Short {
   }

   public abstract fun UnregisterClassW(name: WString, inst: Pointer?): Boolean {
   }

   public abstract fun CreateWindowExW(
      exStyle: Int,
      cls: WString,
      title: WString,
      style: Int,
      x: Int,
      y: Int,
      w: Int,
      h: Int,
      parent: Pointer?,
      menu: Pointer?,
      inst: Pointer?,
      param: Pointer?
   ): Pointer? {
   }

   public abstract fun DestroyWindow(h: Pointer): Boolean {
   }

   public abstract fun DefWindowProcW(h: Pointer?, msg: Int, w: Long, l: Long): Long {
   }

   public abstract fun ShowWindow(h: Pointer, cmd: Int): Boolean {
   }

   public abstract fun IsWindowVisible(h: Pointer): Boolean {
   }

   public abstract fun GetWindowLongW(h: Pointer, index: Int): Int {
   }

   public abstract fun GetWindowRect(h: Pointer, rect: Pointer): Boolean {
   }

   public abstract fun SetWindowPos(h: Pointer, after: Pointer?, x: Int, y: Int, cx: Int, cy: Int, flags: Int): Boolean {
   }

   public abstract fun UpdateLayeredWindow(
      h: Pointer,
      dst: Pointer?,
      pptDst: Pointer?,
      size: Pointer?,
      src: Pointer?,
      pptSrc: Pointer?,
      key: Int,
      blend: Pointer?,
      flags: Int
   ): Boolean {
   }

   public abstract fun PeekMessageW(msg: Pointer, h: Pointer?, min: Int, max: Int, remove: Int): Boolean {
   }

   public abstract fun TranslateMessage(msg: Pointer): Boolean {
   }

   public abstract fun DispatchMessageW(msg: Pointer): Long {
   }

   public abstract fun PostMessageW(h: Pointer?, msg: Int, w: Long, l: Long): Boolean {
   }

   public abstract fun MsgWaitForMultipleObjectsEx(count: Int, handles: Pointer?, ms: Int, mask: Int, flags: Int): Int {
   }

   public abstract fun TrackMouseEvent(tme: Pointer): Boolean {
   }

   public abstract fun GetCursorPos(pt: Pointer): Boolean {
   }

   public abstract fun MonitorFromPoint(pt: Long, flags: Int): Pointer? {
   }

   public abstract fun GetMonitorInfoW(mon: Pointer, info: Pointer): Boolean {
   }

   public abstract fun SetCursor(c: Pointer?): Pointer? {
   }

   public abstract fun LoadCursorW(inst: Pointer?, name: Pointer): Pointer? {
   }

   public abstract fun SetCapture(h: Pointer): Pointer? {
   }

   public abstract fun ReleaseCapture(): Boolean {
   }

   public abstract fun SetThreadDpiAwarenessContext(ctx: Pointer): Pointer? {
   }

   public abstract fun GetDpiForSystem(): Int {
   }

   public abstract fun GetGuiResources(process: Pointer, flags: Int): Int {
   }
}
