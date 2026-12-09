package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTrayIntegration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrayIntegration.kt\ncom/auralys/desktop/TrayController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"])
public class TrayController(api: TrayApi,
      log: (String) -> Unit,
      clock: () -> Long,
      onToggleWindow: () -> Unit,
      perform: (TrayCommand) -> Unit,
      clickGapMs: Long = 400L
   ) :
   TrayHandler {
   private final val api: TrayApi
   private final val log: (String) -> Unit
   private final val clock: () -> Long
   private final val onToggleWindow: () -> Unit
   private final val perform: (TrayCommand) -> Unit
   private final val clickGapMs: Long

   public final var active: Boolean
      private set

   public final val supported: Boolean
      public final get() {
         return this.api.getSupported();
      }


   private final var wanted: Boolean
   private final var state: TrayState
   private final var items: List<TrayItem>
   private final var tip: String
   private final var lastHandle: Long
   private final var failures: Int
   private final var nextTryAt: Long
   private final var lastClickAt: Long

   init {
      this.api = api;
      this.log = log;
      this.clock = clock;
      this.onToggleWindow = onToggleWindow;
      this.perform = perform;
      this.clickGapMs = clickGapMs;
      this.state = TrayMenuModel.INSTANCE.getIdle();
      this.items = TrayMenuModel.INSTANCE.items(this.state);
      this.tip = TrayMenuModel.INSTANCE.tooltip(this.state);
      this.lastClickAt = java.lang.Long.MIN_VALUE;
   }

   public fun setWanted(on: Boolean) {
      if (on != this.wanted) {
         this.wanted = on;
         if (on) {
            this.failures = 0;
            this.tryAdd();
         } else {
            this.removeNow();
         }
      }
   }

   public fun update(s: TrayState) {
      if (!(s == this.state)) {
         this.state = s;
         this.items = TrayMenuModel.INSTANCE.items(s);
         this.tip = TrayMenuModel.INSTANCE.tooltip(s);
         if (this.active) {
            val var2: TrayController = this;

            try {
               var2.api.update(var2.items, var2.tip);
               val var7: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var5: java.lang.Throwable) {
               val `$this$update_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
            }
         }
      }
   }

   public fun tick() {
      if (this.wanted) {
         var var3: TrayController = this;

         var `$this$tick_u24lambda_u241`: Any;
         try {
            `$this$tick_u24lambda_u241` = Result.constructor-impl(var3.api.taskbarHandle());
         } catch (var7: java.lang.Throwable) {
            `$this$tick_u24lambda_u241` = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         val handle: Long = ((if (Result.isFailure-impl(`$this$tick_u24lambda_u241`)) 0L else `$this$tick_u24lambda_u241`) as java.lang.Number).longValue();
         if (this.active) {
            if (handle != 0L && this.lastHandle != 0L && handle != this.lastHandle) {
               this.log.invoke("tray: the taskbar was recreated, adding the icon again");
               var3 = this;

               try {
                  var3.api.remove();
                  `$this$tick_u24lambda_u241` = Result.constructor-impl(Unit.INSTANCE);
               } catch (var6: java.lang.Throwable) {
                  `$this$tick_u24lambda_u241` = Result.constructor-impl(ResultKt.createFailure(var6));
               }

               this.active = false;
               this.failures = 0;
               this.nextTryAt = 0L;
               this.lastHandle = handle;
               this.tryAdd();
               return;
            }

            if (handle != 0L) {
               this.lastHandle = handle;
            }
         } else if ((this.clock.invoke() as java.lang.Number).longValue() >= this.nextTryAt) {
            this.tryAdd();
         }
      }
   }

   public fun stop() {
      this.wanted = false;
      this.removeNow();
   }

   private fun removeNow() {
      if (this.active) {
         val var1: TrayController = this;

         try {
            var1.api.remove();
            val var6: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var4: java.lang.Throwable) {
            val `$this$removeNow_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }
      }

      this.active = false;
   }

   private fun tryAdd() {
      val var2: TrayController = this;

      var `$this$tryAdd_u24lambda_u240`: Any;
      try {
         `$this$tryAdd_u24lambda_u240` = Result.constructor-impl(var2.api.add(var2.items, var2.tip, var2));
      } catch (var8: java.lang.Throwable) {
         `$this$tryAdd_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var8));
      }

      if ((if (Result.isFailure-impl(`$this$tryAdd_u24lambda_u240`)) false else `$this$tryAdd_u24lambda_u240`) as java.lang.Boolean) {
         this.active = true;
         this.failures = 0;
         `$this$tryAdd_u24lambda_u240` = this;

         var var16: Any;
         try {
            var16 = Result.constructor-impl((`$this$tryAdd_u24lambda_u240` as TrayController).api.taskbarHandle());
         } catch (var7: java.lang.Throwable) {
            var16 = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         `$this$tryAdd_u24lambda_u240` = if (Result.isFailure-impl(var16)) 0L else var16;
         val var19: Long = (`$this$tryAdd_u24lambda_u240` as java.lang.Number).longValue();
         val var10000: java.lang.Long = (if (var19 != 0L) `$this$tryAdd_u24lambda_u240` else null) as java.lang.Long;
         if ((if (var19 != 0L) `$this$tryAdd_u24lambda_u240` else null) as java.lang.Long != null) {
            this.lastHandle = var10000.longValue();
         }
      } else {
         val var10: Int = this.failures++;
         this.nextTryAt = (this.clock.invoke() as java.lang.Number).longValue() + (if (this.failures < 6) 4000L else 30000L);
         if (this.failures == 1) {
            this.log.invoke("tray: the icon could not be added, trying again");
         }
      }
   }

   public override fun onCommand(command: TrayCommand) {
      this.perform.invoke(command);
   }

   public override fun onIconClick() {
      val now: Long = (this.clock.invoke() as java.lang.Number).longValue();
      if (this.lastClickAt == java.lang.Long.MIN_VALUE || now - this.lastClickAt >= this.clickGapMs) {
         this.lastClickAt = now;
         this.onToggleWindow.invoke();
      }
   }
}
