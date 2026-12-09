package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.memory.MemoryCache
import java.awt.Frame
import java.awt.Window
import javax.swing.SwingUtilities
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTrayIntegration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrayIntegration.kt\ncom/auralys/desktop/WindowControl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n85#2:394\n117#2,2:395\n1#3:397\n*S KotlinDebug\n*F\n+ 1 TrayIntegration.kt\ncom/auralys/desktop/WindowControl\n*L\n330#1:394\n330#1:395,2\n*E\n"])
public object WindowControl {
   public final var hidden: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (hidden$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         hidden$delegate.setValue(var1);
      }


   public final var window: Window?
      internal set

   public final var trayActive: () -> Boolean = WindowControl::trayActive$lambda$0
      internal set

   public final var releaseUiMemory: () -> Unit = WindowControl::releaseUiMemory$lambda$0
      internal set

   private final var hiddenSince: Long

   public fun startHidden(now: Long = System.currentTimeMillis()) {
      this.setHidden(true);
      hiddenSince = now;
   }

   public fun hide(now: Long = System.currentTimeMillis()): Boolean {
      if (!trayActive.invoke() as java.lang.Boolean) {
         return false;
      } else {
         if (!this.getHidden()) {
            this.setHidden(true);
            hiddenSince = now;
            val var3: WindowControl = this;

            try {
               var var7: WindowControl = var3;
               releaseUiMemory.invoke();
               var7 = (WindowControl)Result.constructor-impl(Unit.INSTANCE);
            } catch (var6: java.lang.Throwable) {
               val `$this$hide_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
            }
         }

         return true;
      }
   }

   public fun show() {
      this.setHidden(false);
      if (window != null) {
         SwingUtilities.invokeLater(WindowControl::show$lambda$0);
      }
   }

   public fun toggle() {
      val w: Window = window;
      val var5: Boolean = (window as? Frame) != null && ((window as? Frame).getExtendedState() and 1) != 0;
      if (!this.getHidden() && !var5) {
         hide$default(this, 0L, 1, null);
      } else {
         this.show();
      }
   }

   public fun guard(now: Long, graceMs: Long = 12000L): Boolean {
      if (this.getHidden() && !trayActive.invoke() as java.lang.Boolean && now - hiddenSince >= graceMs) {
         this.show();
         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   fun `trayActive$lambda$0`(): Boolean {
      return false;
   }

   @JvmStatic
   fun `releaseUiMemory$lambda$0`(): Unit {
      val var0: WindowControl = INSTANCE;

      try {
         val var10000: MemoryCache = SingletonImageLoader.get(PlatformContext.INSTANCE).getMemoryCache();
         val var5: Unit;
         if (var10000 != null) {
            var10000.clear();
            var5 = Unit.INSTANCE;
         } else {
            var5 = null;
         }

         val var4: Any = Result.constructor-impl(var5);
      } catch (var3: java.lang.Throwable) {
         val `$this$releaseUiMemory_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `show$lambda$0`(`$w`: Window) {
      val var1: WindowControl = INSTANCE;

      try {
         val var10000: Frame = `$w` as? Frame;
         if ((`$w` as? Frame) != null) {
            var10000.setExtendedState(var10000.getExtendedState() and -2);
         }

         `$w`.toFront();
         `$w`.requestFocus();
         val var7: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var6: java.lang.Throwable) {
         val `$this$show_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
      }
   }
}
