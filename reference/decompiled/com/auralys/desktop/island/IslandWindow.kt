package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.CallbackReference
import com.sun.jna.Library
import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference
import com.sun.jna.ptr.PointerByReference
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nIslandWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandWin32.kt\ncom/auralys/desktop/island/IslandWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,519:1\n1#2:520\n*E\n"])
public class IslandWindow(listener: IslandWindowListener) : IslandSink, IslandEnv {
   private final val listener: IslandWindowListener
   private final val user: User32
   private final val gdi: Gdi32
   private final val kernel: Kernel32
   private final val shell: Shell32?
   private final val shcore: Shcore?
   private final val dwm: Dwmapi?
   private final val gate: FrameGate
   private final var lastBox: BoxPx?

   public final var ulwCalls: Int
      private set

   public final var geometryCalls: Int
      private set

   private final val className: WString
   private final val instance: Pointer?
   private final var hwnd: Pointer?
   private final var wakeEvent: Pointer?
   private final var classRegistered: Boolean
   private final var memDc: Pointer?
   private final var dib: Pointer?
   private final var oldBitmap: Pointer?
   private final var visible: Boolean
   private final var pixAddr: Long
   private final var pixW: Int
   private final var wheelAcc: Int
   private final var leaveTracked: Boolean
   private final var perMonitor: Boolean

   public final var trackLeave: Boolean
      internal set

   private final val cursorArrow: Pointer?
      private final get() {
         return this.cursorArrow$delegate.getValue() as Pointer;
      }


   private final val cursorHand: Pointer?
      private final get() {
         return this.cursorHand$delegate.getValue() as Pointer;
      }


   private final val msg: Memory
   private final val pt: Memory
   private final val sizeMem: Memory
   private final val srcMem: Memory
   private final val blend: Memory
   private final val tme: Memory
   private final val monInfo: Memory
   private final val waitHandles: Memory
   private final val proc: WndProc

   public final var fault: Throwable?
      private set

   public final val hwndValue: Long
      public final get() {
         return Pointer.nativeValue(this.hwnd);
      }


   public final val isVisible: Boolean
      public final get() {
         return this.visible;
      }


   init {
      this.listener = listener;
      var var10001: Library = Native.load("user32", User32.class);
      this.user = var10001 as User32;
      var10001 = Native.load("gdi32", Gdi32.class);
      this.gdi = var10001 as Gdi32;
      var10001 = Native.load("kernel32", Kernel32.class);
      this.kernel = var10001 as Kernel32;
      var var2: IslandWindow = this;

      var `$this$dwm_u24lambda_u240`: IslandWindow;
      try {
         `$this$dwm_u24lambda_u240` = var2;
         `$this$dwm_u24lambda_u240` = (IslandWindow)Result.constructor-impl(Native.load("shell32", Shell32.class) as Shell32);
      } catch (var10: java.lang.Throwable) {
         `$this$dwm_u24lambda_u240` = (IslandWindow)Result.constructor-impl(ResultKt.createFailure(var10));
      }

      this.shell = (if (Result.isFailure-impl(`$this$dwm_u24lambda_u240`)) null else `$this$dwm_u24lambda_u240`) as Shell32;
      var2 = this;

      try {
         `$this$dwm_u24lambda_u240` = var2;
         `$this$dwm_u24lambda_u240` = (IslandWindow)Result.constructor-impl(Native.load("shcore", Shcore.class) as Shcore);
      } catch (var9: java.lang.Throwable) {
         `$this$dwm_u24lambda_u240` = (IslandWindow)Result.constructor-impl(ResultKt.createFailure(var9));
      }

      this.shcore = (if (Result.isFailure-impl(`$this$dwm_u24lambda_u240`)) null else `$this$dwm_u24lambda_u240`) as Shcore;
      var2 = this;

      try {
         `$this$dwm_u24lambda_u240` = var2;
         `$this$dwm_u24lambda_u240` = (IslandWindow)Result.constructor-impl(Native.load("dwmapi", Dwmapi.class) as Dwmapi);
      } catch (var8: java.lang.Throwable) {
         `$this$dwm_u24lambda_u240` = (IslandWindow)Result.constructor-impl(ResultKt.createFailure(var8));
      }

      this.dwm = (if (Result.isFailure-impl(`$this$dwm_u24lambda_u240`)) null else `$this$dwm_u24lambda_u240`) as Dwmapi;
      this.gate = new FrameGate();
      this.className = new WString("AuralysIsland${ProcessHandle.current().pid()}x${System.nanoTime() and 1048575L}");
      this.instance = this.kernel.GetModuleHandleW(null);
      this.trackLeave = true;
      this.cursorArrow$delegate = LazyKt.lazy(IslandWindow::cursorArrow_delegate$lambda$0);
      this.cursorHand$delegate = LazyKt.lazy(IslandWindow::cursorHand_delegate$lambda$0);
      this.msg = new Memory(48L);
      this.pt = new Memory(8L);
      this.sizeMem = new Memory(8L);
      this.srcMem = new Memory(8L);
      this.blend = new Memory(4L);
      this.tme = new Memory(24L);
      this.monInfo = new Memory(40L);
      this.waitHandles = new Memory(8L);
      this.proc = new WndProc(this) {
         {
            this.this$0 = `$receiver`;
         }

         @Override
         public long callback(Pointer hwnd, int msg, long wParam, long lParam) {
            var var7: Long;
            try {
               var7 = IslandWindow.access$handle(this.this$0, hwnd, msg, wParam, lParam);
            } catch (var10: java.lang.Throwable) {
               IslandWindow.access$setFault$p(this.this$0, var10);
               var7 = IslandWindow.access$getUser$p(this.this$0).DefWindowProcW(hwnd, msg, wParam, lParam);
            }

            return var7;
         }
      };
   }

   public fun create() {
      if (!windows) {
         throw new IslandFault("not Windows");
      } else {
         var wc: IslandWindow = this;

         var `$this$create_u24lambda_u241`: Any;
         try {
            val var10000: User32 = wc.user;
            val var10001: Pointer = Pointer.createConstant(-4L);
            `$this$create_u24lambda_u241` = (Memory)Result.constructor-impl(var10000.SetThreadDpiAwarenessContext(var10001) != null);
         } catch (var12: java.lang.Throwable) {
            `$this$create_u24lambda_u241` = (Memory)Result.constructor-impl(ResultKt.createFailure(var12));
         }

         var var24: IslandWindow;
         var var27: Boolean;
         label66: {
            var24 = this;
            if (!(if (Result.isFailure-impl(`$this$create_u24lambda_u241`)) false else `$this$create_u24lambda_u241`) as java.lang.Boolean) {
               wc = this;

               try {
                  val var25: User32 = wc.user;
                  val var26: Pointer = Pointer.createConstant(-3L);
                  `$this$create_u24lambda_u241` = Result.constructor-impl(var25.SetThreadDpiAwarenessContext(var26) != null);
               } catch (var11: java.lang.Throwable) {
                  `$this$create_u24lambda_u241` = Result.constructor-impl(ResultKt.createFailure(var11));
               }

               var24 = this;
               if (!(if (Result.isFailure-impl(`$this$create_u24lambda_u241`)) false else `$this$create_u24lambda_u241`) as java.lang.Boolean) {
                  var27 = false;
                  break label66;
               }
            }

            var27 = true;
         }

         var24.perMonitor = var27;
         val var16: Memory = new Memory(80L);
         var16.clear();
         var16.setInt(0L, 80);
         var16.setPointer(8L, CallbackReference.getFunctionPointer(this.proc));
         var16.setPointer(24L, this.instance);
         var16.setPointer(40L, this.getCursorArrow());
         `$this$create_u24lambda_u241` = new Memory((this.className.toString().length() + 1) * 2);
         `$this$create_u24lambda_u241`.setWideString(0L, this.className.toString());
         var16.setPointer(64L, `$this$create_u24lambda_u241` as Pointer);
         if (this.user.RegisterClassExW(var16 as Pointer) == 0) {
            throw new IslandFault("RegisterClassExW failed (${this.kernel.GetLastError()})");
         } else {
            this.classRegistered = true;
            val var28: Pointer = this.user
               .CreateWindowExW(
                  134742152, this.className, new WString("Auralys island"), Integer.MIN_VALUE, -32000, -32000, 1, 1, null, null, this.instance, null
               );
            if (var28 == null) {
               throw new IslandFault("CreateWindowExW failed (${this.kernel.GetLastError()})");
            } else {
               this.hwnd = var28;
               val var29: Pointer = this.kernel.CreateEventW(null, false, false, null);
               if (var29 == null) {
                  throw new IslandFault("CreateEventW failed (${this.kernel.GetLastError()})");
               } else {
                  this.wakeEvent = var29;
                  this.waitHandles.setPointer(0L, this.wakeEvent);
                  val var30: Pointer = this.gdi.CreateCompatibleDC(null);
                  if (var30 == null) {
                     throw new IslandFault("CreateCompatibleDC failed");
                  } else {
                     this.memDc = var30;
                     this.blend.setByte(0L, (byte)0);
                     this.blend.setByte(1L, (byte)0);
                     this.blend.setByte(2L, (byte)-1);
                     this.blend.setByte(3L, (byte)1);
                  }
               }
            }
         }
      }
   }

   public fun wake() {
      if (this.wakeEvent != null) {
         this.kernel.SetEvent(this.wakeEvent);
      }
   }

   public fun waitForWork(timeoutMs: Long) {
      this.user
         .MsgWaitForMultipleObjectsEx(1, this.waitHandles as Pointer, if (timeoutMs < 0L) -1 else (int)RangesKt.coerceIn(timeoutMs, 0L, 2147483632L), 1279, 4);
   }

   public fun pump() {
      while (this.user.PeekMessageW((Pointer)this.msg, null, 0, 0, 1)) {
         this.user.TranslateMessage(this.msg as Pointer);
         this.user.DispatchMessageW(this.msg as Pointer);
      }

      if (this.fault != null) {
         throw new IslandFault("window procedure: ${this.fault}");
      }
   }

   public fun postForTest(message: Int, wParam: Long, lParam: Long) {
      if (this.hwnd != null) {
         this.user.PostMessageW(this.hwnd, message, wParam, lParam);
      }
   }

   public fun makeLParam(x: Int, y: Int): Long {
      return (long)y shl 16 or x and 65535L;
   }

   private fun handle(h: Pointer?, m: Int, w: Long, l: Long): Long {
      switch (m) {
         case 32:
            if ((l and 65535L) == 1L) {
               this.user.SetCursor(if (this.listener.overButton()) this.getCursorHand() else this.getCursorArrow());
               return 1L;
            }
         default:
            return this.user.DefWindowProcW(h, m, w, l);
         case 33:
            return 3L;
         case 126:
            this.listener.display();
            return 0L;
         case 512:
            if (!this.leaveTracked && this.trackLeave) {
               this.tme.setInt(0L, 24);
               this.tme.setInt(4L, 2);
               this.tme.setPointer(8L, this.hwnd);
               this.tme.setInt(16L, 0);
               this.user.TrackMouseEvent(this.tme as Pointer);
               this.leaveTracked = true;
            }

            this.listener.move((float)IslandWindow.Companion.access$lo(Companion, l), (float)IslandWindow.Companion.access$hi(Companion, l));
            return 0L;
         case 513:
            if (this.hwnd != null) {
               this.user.SetCapture(this.hwnd);
            }

            this.listener.leftDown((float)IslandWindow.Companion.access$lo(Companion, l), (float)IslandWindow.Companion.access$hi(Companion, l));
            return 0L;
         case 514:
            this.user.ReleaseCapture();
            this.listener.leftUp((float)IslandWindow.Companion.access$lo(Companion, l), (float)IslandWindow.Companion.access$hi(Companion, l));
            return 0L;
         case 516:
            this.listener.right();
            return 0L;
         case 519:
            this.listener.middle();
            return 0L;
         case 522:
            this.wheelAcc += (short)(w shr 16 and 65535L);
            val steps: Int = this.wheelAcc / 120;
            if (this.wheelAcc / 120 != 0) {
               this.wheelAcc -= steps * 120;
               this.listener.wheel(steps);
            }

            return 0L;
         case 675:
            this.leaveTracked = false;
            this.listener.leave();
            return 0L;
      }
   }

   public override fun prepare(w: Int, h: Int): IslandPixels {
      if (this.memDc == null) {
         throw new IslandFault("no device context");
      } else {
         val dc: Pointer = this.memDc;
         val old: Pointer = this.dib;
         val bmi: Memory = new Memory(44L);
         bmi.clear();
         bmi.setInt(0L, 40);
         bmi.setInt(4L, w);
         bmi.setInt(8L, -h);
         bmi.setShort(12L, (short)1);
         bmi.setShort(14L, (short)32);
         bmi.setInt(16L, 0);
         val bits: PointerByReference = new PointerByReference();
         val bmp: Pointer = this.gdi.CreateDIBSection(dc, bmi as Pointer, 0, bits, null, 0);
         val p: Pointer = bits.getValue();
         if (bmp != null && p != null) {
            val before: Pointer = this.gdi.SelectObject(dc, bmp);
            if (this.oldBitmap == null) {
               this.oldBitmap = before;
            }

            this.dib = bmp;
            if (old != null) {
               this.gdi.DeleteObject(old);
            }

            this.pixAddr = Pointer.nativeValue(p);
            this.pixW = w;
            this.gate.reset(this.pixAddr, w * h * 4);
            return new IslandPixels(this.pixAddr, w * 4);
         } else {
            throw new IslandFault("CreateDIBSection failed $wx$h (${this.kernel.GetLastError()})");
         }
      }
   }

   public fun nativeVisible(): Boolean {
      return this.hwnd != null && this.user.IsWindowVisible(this.hwnd);
   }

   public fun nativeExStyle(): Int {
      return if (this.hwnd != null) this.user.GetWindowLongW(this.hwnd, -20) else 0;
   }

   public fun nativeRect(): IntArray? {
      if (this.hwnd == null) {
         return null;
      } else {
         val h: Pointer = this.hwnd;
         val r: Memory = new Memory(16L);
         return if (!this.user.GetWindowRect(h, r as Pointer)) null else new int[]{r.getInt(0L), r.getInt(4L), r.getInt(8L), r.getInt(12L)};
      }
   }

   public fun readPixel(x: Int, y: Int): Int {
      return if (this.pixAddr == 0L) 0 else new Pointer(this.pixAddr).getInt(((long)y * (long)this.pixW + (long)x) * (long)4);
   }

   public override fun present(box: BoxPx): Boolean {
      if (this.hwnd == null) {
         throw new IslandFault("no window");
      } else {
         val h: Pointer = this.hwnd;
         val geometry: Boolean = !(this.lastBox == box) || !this.visible;
         if (!geometry && !this.gate.changed()) {
            return false;
         } else {
            this.pt.setInt(0L, box.getX());
            this.pt.setInt(4L, box.getY());
            this.sizeMem.setInt(0L, box.getW());
            this.sizeMem.setInt(4L, box.getH());
            this.srcMem.setInt(0L, 0);
            this.srcMem.setInt(4L, 0);
            if (!this.user
               .UpdateLayeredWindow(h, null, this.pt as Pointer, this.sizeMem as Pointer, this.memDc, this.srcMem as Pointer, 0, this.blend as Pointer, 2)) {
               throw new IslandFault("UpdateLayeredWindow failed (${this.kernel.GetLastError()})");
            } else {
               var var5: Int = this.ulwCalls++;
               if (geometry) {
                  var5 = this.geometryCalls++;
               }

               this.lastBox = box;
               if (!this.visible) {
                  this.user.ShowWindow(h, 4);
                  this.user.SetWindowPos(h, Pointer.createConstant(-1L), 0, 0, 0, 0, 19);
                  this.visible = true;
               }

               return true;
            }
         }
      }
   }

   public fun vsync(): Boolean {
      if (this.dwm == null) {
         return false;
      } else {
         val d: Dwmapi = this.dwm;
         val var2: IslandWindow = this;

         var `$this$vsync_u24lambda_u240`: IslandWindow;
         try {
            `$this$vsync_u24lambda_u240` = var2;
            `$this$vsync_u24lambda_u240` = (IslandWindow)Result.constructor-impl(d.DwmFlush() == 0);
         } catch (var5: java.lang.Throwable) {
            `$this$vsync_u24lambda_u240` = (IslandWindow)Result.constructor-impl(ResultKt.createFailure(var5));
         }

         return (if (Result.isFailure-impl(`$this$vsync_u24lambda_u240`)) false else `$this$vsync_u24lambda_u240`) as java.lang.Boolean;
      }
   }

   public override fun hide() {
      if (this.hwnd != null) {
         if (this.visible) {
            this.user.ShowWindow(this.hwnd, 0);
         }

         this.visible = false;
         this.gate.forceNext();
         this.leaveTracked = false;
      }
   }

   public override fun monitor(cursorScreen: Boolean): MonitorPx {
      var x: Int = 0;
      var y: Int = 0;
      if (cursorScreen && this.user.GetCursorPos(this.pt as Pointer)) {
         x = this.pt.getInt(0L);
         y = this.pt.getInt(4L);
      }

      val var10000: Pointer = this.user.MonitorFromPoint((long)y shl 32 or (long)x and 4294967295L, if (cursorScreen) 2 else 1);
      if (var10000 == null) {
         throw new IslandFault("MonitorFromPoint returned nothing");
      } else {
         val mon: Pointer = var10000;
         this.monInfo.clear();
         this.monInfo.setInt(0L, 40);
         if (!this.user.GetMonitorInfoW(var10000, this.monInfo as Pointer)) {
            throw new IslandFault("GetMonitorInfoW failed");
         } else {
            var dpi: Int = 96;
            val sh: Shcore = this.shcore;
            if (this.perMonitor && this.shcore != null) {
               val dx: IntByReference = new IntByReference(96);
               val var18: IntByReference = new IntByReference(96);
               val var22: IslandWindow = this;

               var var25: IslandWindow;
               try {
                  var25 = var22;
                  var25 = (IslandWindow)Result.constructor-impl(sh.GetDpiForMonitor(mon, 0, dx, var18));
               } catch (var15: java.lang.Throwable) {
                  var25 = (IslandWindow)Result.constructor-impl(ResultKt.createFailure(var15));
               }

               if (((if (Result.isFailure-impl(var25)) -1 else var25) as java.lang.Number).intValue() == 0 && dx.getValue() > 0) {
                  dpi = dx.getValue();
               }
            } else {
               var dy: IslandWindow = this;

               var it: Any;
               try {
                  it = Result.constructor-impl(dy.user.GetDpiForSystem());
               } catch (var14: java.lang.Throwable) {
                  it = Result.constructor-impl(ResultKt.createFailure(var14));
               }

               dy = (IslandWindow)(if (Result.isFailure-impl(it)) 96 else it);
               val var21: Int = (dy as java.lang.Number).intValue();
               dpi = if ((if (var21 > 0) dy else null) as Int != null) (if (var21 > 0) dy else null) as Int else 96;
            }

            return new MonitorPx(this.monInfo.getInt(4L), this.monInfo.getInt(8L), this.monInfo.getInt(12L), this.monInfo.getInt(16L), dpi);
         }
      }
   }

   public override fun cursor(): IntArray? {
      return if (!this.user.GetCursorPos(this.pt as Pointer)) null else new int[]{this.pt.getInt(0L), this.pt.getInt(4L)};
   }

   public override fun fullscreen(): Boolean {
      if (this.shell == null) {
         return false;
      } else {
         val s: Shell32 = this.shell;
         val st: IntByReference = new IntByReference(5);
         return s.SHQueryUserNotificationState(st) == 0 && IslandBusy.INSTANCE.isFullscreenState(st.getValue());
      }
   }

   public fun destroy() {
      if (this.hwnd != null) {
         val var3: Pointer = this.hwnd;
         val var5: IslandWindow = this;

         var `$this$destroy_u24lambda_u240_u240`: Any;
         try {
            `$this$destroy_u24lambda_u240_u240` = Result.constructor-impl(var5.user.DestroyWindow(var3));
         } catch (var9: java.lang.Throwable) {
            `$this$destroy_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var9));
         }

         Result.box-impl(`$this$destroy_u24lambda_u240_u240`);
      }

      this.hwnd = null;
      val dc: IslandWindow = this;

      try {
         dc.pump0();
         val var12: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var8: java.lang.Throwable) {
         val `$this$destroy_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var8));
      }

      val var10: Pointer = this.memDc;
      if (this.memDc != null) {
         if (this.oldBitmap != null) {
            this.gdi.SelectObject(this.memDc, this.oldBitmap);
         }

         if (this.dib != null) {
            this.gdi.DeleteObject(this.dib);
         }

         this.gdi.DeleteDC(this.memDc);
      }

      this.memDc = null;
      this.dib = null;
      this.oldBitmap = null;
      if (this.wakeEvent != null) {
         this.kernel.CloseHandle(this.wakeEvent);
      }

      this.wakeEvent = null;
      if (this.classRegistered) {
         this.user.UnregisterClassW(this.className, this.instance);
         this.classRegistered = false;
      }

      this.visible = false;
   }

   private fun pump0() {
      while (this.user.PeekMessageW((Pointer)this.msg, null, 0, 0, 1)) {
         this.user.TranslateMessage(this.msg as Pointer);
         this.user.DispatchMessageW(this.msg as Pointer);
      }
   }

   @JvmStatic
   fun `cursorArrow_delegate$lambda$0`(`this$0`: IslandWindow): Pointer {
      val var10000: User32 = `this$0`.user;
      val var10002: Pointer = Pointer.createConstant(32512L);
      return var10000.LoadCursorW(null, var10002);
   }

   @JvmStatic
   fun `cursorHand_delegate$lambda$0`(`this$0`: IslandWindow): Pointer {
      val var10000: User32 = `this$0`.user;
      val var10002: Pointer = Pointer.createConstant(32649L);
      return var10000.LoadCursorW(null, var10002);
   }

   @JvmStatic
   fun {
      var var10000: java.lang.String = System.getProperty("os.name");
      if (var10000 == null) {
         var10000 = "";
      }

      windows = StringsKt.startsWith$default(var10000, "Windows", false, 2, null);
   }

   public companion object {
      public const val WM_DESTROY: Int
      public const val WM_SETCURSOR: Int
      public const val WM_MOUSEACTIVATE: Int
      public const val WM_NCHITTEST: Int
      public const val WM_DISPLAYCHANGE: Int
      public const val WM_MOUSEMOVE: Int
      public const val WM_LBUTTONDOWN: Int
      public const val WM_LBUTTONUP: Int
      public const val WM_RBUTTONDOWN: Int
      public const val WM_MBUTTONDOWN: Int
      public const val WM_MOUSEWHEEL: Int
      public const val WM_MOUSELEAVE: Int
      private const val WS_POPUP: Int
      private const val EX_STYLE: Int
      private const val SW_HIDE: Int
      private const val SW_SHOWNOACTIVATE: Int
      private const val ULW_ALPHA: Int
      private const val QS_ALLINPUT: Int
      private const val MWMO_INPUTAVAILABLE: Int
      private const val PM_REMOVE: Int
      private const val IDC_ARROW: Int
      private const val IDC_HAND: Int
      private final val windows: Boolean

      public fun resourceCounts(): Triple<Int, Int, Int> {
         val k: Kernel32 = Native.load("kernel32", Kernel32.class) as Kernel32;
         val u: User32 = Native.load("user32", User32.class) as User32;
         val me: Pointer = k.GetCurrentProcess();
         val h: IntByReference = new IntByReference();
         k.GetProcessHandleCount(me, h);
         return new Triple(h.getValue(), u.GetGuiResources(me, 0), u.GetGuiResources(me, 1));
      }

      private fun lo(l: Long): Int {
         return (short)(l and 65535L);
      }

      private fun hi(l: Long): Int {
         return (short)(l shr 16 and 65535L);
      }
   }
}
