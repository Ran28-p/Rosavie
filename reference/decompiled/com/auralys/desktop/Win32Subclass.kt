package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Callback
import com.sun.jna.CallbackReference
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbsWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/Win32Subclass\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,553:1\n1#2:554\n*E\n"])
public class Win32Subclass(listener: SubclassListener, log: (String) -> Unit, onFatal: () -> Unit = Win32Subclass::_init_$lambda$0) : WindowSubclass {
   private final val api: WinProcApi by LazyKt.lazy(Win32Subclass::api_delegate$lambda$0)
      private final get() {
         return this.api$delegate.getValue() as WinProcApi;
      }


   private final val core: SubclassCore
   private final var prev: Pointer?
   private final var hwnd: Pointer?
   private final var ours: Boolean
   private final val proc: <unrepresentable>

   init {
      this.core = new SubclassCore(listener, log, onFatal);
      this.proc = new WndProcCallback(this) {
         {
            this.this$0 = `$receiver`;
         }

         @Override
         public long callback(Pointer hwnd, int msg, long wParam, long lParam) {
            return Win32Subclass.access$getCore$p(this.this$0).process(msg, wParam, <unrepresentable>::callback$lambda$0);
         }

         private static final long callback$lambda$0(Win32Subclass this$0, Pointer $hwnd, int $msg, long $wParam, long $lParam) {
            return Win32Subclass.access$forward(`this$0`, `$hwnd`, `$msg`, `$wParam`, `$lParam`);
         }
      };
   }

   private fun forward(h: Pointer?, msg: Int, wParam: Long, lParam: Long): Long {
      val p: Pointer = this.prev;
      return if (this.prev != null) this.getApi().CallWindowProcW(p, h, msg, wParam, lParam) else this.getApi().DefWindowProcW(h, msg, wParam, lParam);
   }

   public override fun install(hwnd: Long): Boolean {
      if (this.ours) {
         return true;
      } else {
         val h: Pointer = new Pointer(hwnd);
         this.core.setTaskbarCreatedMsg(this.getApi().RegisterWindowMessageW(new WString("TaskbarButtonCreated")));
         synchronized (keep) {
            val var10: Boolean = keep.add(this.proc);
         }

         val var10000: Pointer = this.getApi().GetWindowLongPtrW(h, -4);
         if (var10000 == null) {
            return false;
         } else {
            this.prev = var10000;
            this.hwnd = h;
            val var11: WinProcApi = this.getApi();
            val var10003: <unrepresentable> = this.proc;
            val var9: Pointer = var11.SetWindowLongPtrW(h, -4, var10003 as Callback);
            if (var9 == null) {
               this.prev = null;
               return false;
            } else {
               if (Pointer.nativeValue(var9) != Pointer.nativeValue(var10000)) {
                  this.prev = var9;
               }

               this.ours = true;
               return true;
            }
         }
      }
   }

   public override fun setEnabled(on: Boolean) {
      this.core.setEnabled(on);
   }

   internal fun debugThunk(): Pointer {
      val var10000: <unrepresentable> = this.proc;
      val var1: Pointer = CallbackReference.getFunctionPointer(var10000 as Callback);
      return var1;
   }

   public override fun uninstall() {
      this.core.setEnabled(false);
      if (this.hwnd != null) {
         val h: Pointer = this.hwnd;
         if (this.prev != null) {
            val p: Pointer = this.prev;
            if (this.ours) {
               val top: Win32Subclass = this;

               var `$this$uninstall_u24lambda_u240`: Any;
               try {
                  val var10000: <unrepresentable> = top.proc;
                  `$this$uninstall_u24lambda_u240` = Result.constructor-impl(Pointer.nativeValue(CallbackReference.getFunctionPointer(var10000 as Callback)));
               } catch (var11: java.lang.Throwable) {
                  `$this$uninstall_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var11));
               }

               val mine: Long = ((if (Result.isFailure-impl(`$this$uninstall_u24lambda_u240`)) 0L else `$this$uninstall_u24lambda_u240`) as java.lang.Number)
                  .longValue();
               `$this$uninstall_u24lambda_u240` = this;

               var var18: Any;
               try {
                  var18 = Result.constructor-impl((`$this$uninstall_u24lambda_u240` as Win32Subclass).getApi().GetWindowLongPtrW(h, -4));
               } catch (var10: java.lang.Throwable) {
                  var18 = Result.constructor-impl(ResultKt.createFailure(var10));
               }

               val var13: Pointer = (if (Result.isFailure-impl(var18)) null else var18) as Pointer;
               if (var13 != null && mine != 0L && Pointer.nativeValue(var13) == mine) {
                  `$this$uninstall_u24lambda_u240` = this;

                  try {
                     var18 = Result.constructor-impl((`$this$uninstall_u24lambda_u240` as Win32Subclass).getApi().SetWindowLongPtrW(h, -4, p));
                  } catch (var9: java.lang.Throwable) {
                     var18 = Result.constructor-impl(ResultKt.createFailure(var9));
                  }

                  this.ours = false;
               }
            }
         }
      }
   }

   @JvmStatic
   fun `_init_$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `api_delegate$lambda$0`(): WinProcApi {
      return Native.load("user32", WinProcApi.class) as WinProcApi;
   }

   public companion object {
      private final val keep: ArrayList<Any>
   }
}
