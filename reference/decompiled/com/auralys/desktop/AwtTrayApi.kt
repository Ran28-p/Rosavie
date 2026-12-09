package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import java.awt.CheckboxMenuItem
import java.awt.MenuItem
import java.awt.PopupMenu
import java.awt.SystemTray
import java.awt.TrayIcon
import java.awt.event.ActionEvent
import java.awt.event.ItemEvent
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTrayIntegration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrayIntegration.kt\ncom/auralys/desktop/AwtTrayApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"])
public class AwtTrayApi : TrayApi {
   private final val user32: com.auralys.desktop.AwtTrayApi.User32? by LazyKt.lazy(AwtTrayApi::user32_delegate$lambda$0)
      private final get() {
         return this.user32$delegate.getValue() as AwtTrayApi.User32;
      }


   private final var icon: TrayIcon?
   private final var shownItems: List<TrayItem>?
   private final var shownTip: String?
   private final var handler: TrayHandler?

   public open val supported: Boolean
      public open get() {
         val var1: AwtTrayApi = this;

         var `$this$_get_supported__u24lambda_u240`: AwtTrayApi;
         try {
            `$this$_get_supported__u24lambda_u240` = var1;
            `$this$_get_supported__u24lambda_u240` = (AwtTrayApi)Result.constructor-impl(SystemTray.isSupported());
         } catch (var4: java.lang.Throwable) {
            `$this$_get_supported__u24lambda_u240` = (AwtTrayApi)Result.constructor-impl(ResultKt.createFailure(var4));
         }

         return (if (Result.isFailure-impl(`$this$_get_supported__u24lambda_u240`)) false else `$this$_get_supported__u24lambda_u240`) as java.lang.Boolean;
      }


   public override fun add(items: List<TrayItem>, tooltip: String, handler: TrayHandler): Boolean {
      this.remove();
      this.handler = handler;
      val tray: SystemTray = SystemTray.getSystemTray();
      val ti: TrayIcon = new TrayIcon(
         TrayImage.INSTANCE.render(RangesKt.coerceAtLeast(tray.getTrayIconSize().width, 16)), tooltip, this.buildMenu(items, handler)
      );
      ti.setImageAutoSize(true);
      ti.addMouseListener(new MouseAdapter(handler) {
         {
            this.$handler = `$handler`;
         }

         @Override
         public void mouseClicked(MouseEvent e) {
            if (e.getButton() == 1) {
               this.$handler.onIconClick();
            }
         }
      });
      ti.addActionListener(AwtTrayApi::add$lambda$0);
      tray.add(ti);
      this.icon = ti;
      this.shownItems = items;
      this.shownTip = tooltip;
      return true;
   }

   public override fun update(items: List<TrayItem>, tooltip: String) {
      if (this.icon != null) {
         val ti: TrayIcon = this.icon;
         if (!(items == this.shownItems)) {
            if (this.handler == null) {
               return;
            }

            ti.setPopupMenu(this.buildMenu(items, this.handler));
            this.shownItems = items;
         }

         if (!(tooltip == this.shownTip)) {
            ti.setToolTip(tooltip);
            this.shownTip = tooltip;
         }
      }
   }

   public override fun remove() {
      if (this.icon != null) {
         val ti: TrayIcon = this.icon;
         this.icon = null;
         this.shownItems = null;
         this.shownTip = null;
         val var2: AwtTrayApi = this;

         try {
            var var6: AwtTrayApi = var2;
            SystemTray.getSystemTray().remove(ti);
            var6 = (AwtTrayApi)Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$remove_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   public override fun taskbarHandle(): Long {
      val var1: AwtTrayApi = this;

      var `$this$taskbarHandle_u24lambda_u240`: Any;
      try {
         val var10000: AwtTrayApi.User32 = var1.getUser32();
         `$this$taskbarHandle_u24lambda_u240` = Result.constructor-impl(
            Pointer.nativeValue(if (var10000 != null) var10000.FindWindowW(new WString("Shell_TrayWnd"), null) else null)
         );
      } catch (var4: java.lang.Throwable) {
         `$this$taskbarHandle_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return ((if (Result.isFailure-impl(`$this$taskbarHandle_u24lambda_u240`)) 0L else `$this$taskbarHandle_u24lambda_u240`) as java.lang.Number).longValue();
   }

   private fun buildMenu(items: List<TrayItem>, handler: TrayHandler): PopupMenu {
      val menu: PopupMenu = new PopupMenu();

      for (TrayItem item : items) {
         if (item.getSeparator()) {
            menu.addSeparator();
         } else {
            val command: TrayCommand = item.getCommand();
            val var10000: MenuItem;
            if (item.getChecked() != null) {
               val var8: CheckboxMenuItem = new CheckboxMenuItem(item.getLabel(), item.getChecked());
               var8.addItemListener(AwtTrayApi::buildMenu$lambda$0$0);
               var10000 = var8;
            } else {
               val var11: MenuItem = new MenuItem(item.getLabel());
               var11.addActionListener(AwtTrayApi::buildMenu$lambda$1$0);
               var10000 = var11;
            }

            var10000.setEnabled(item.getEnabled());
            menu.add(var10000);
         }
      }

      return menu;
   }

   @JvmStatic
   fun `user32_delegate$lambda$0`(`this$0`: AwtTrayApi): AwtTrayApi.User32 {
      var `$this$user32_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$user32_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("user32", AwtTrayApi.User32.class) as AwtTrayApi.User32);
      } catch (var4: java.lang.Throwable) {
         `$this$user32_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$user32_delegate_u24lambda_u240_u240`)) null else `$this$user32_delegate_u24lambda_u240_u240`) as AwtTrayApi.User32;
   }

   @JvmStatic
   fun `add$lambda$0`(`$handler`: TrayHandler, it: ActionEvent) {
      `$handler`.onCommand(TrayCommand.OPEN);
   }

   @JvmStatic
   fun `buildMenu$lambda$0$0`(`$command`: TrayCommand, `$handler`: TrayHandler, it: ItemEvent) {
      if (`$command` != null) {
         `$handler`.onCommand(`$command`);
      }
   }

   @JvmStatic
   fun `buildMenu$lambda$1$0`(`$command`: TrayCommand, `$handler`: TrayHandler, it: ActionEvent) {
      if (`$command` != null) {
         `$handler`.onCommand(`$command`);
      }
   }

   private interface User32 : Library {
      public abstract fun FindWindowW(cls: WString, title: WString?): Pointer? {
      }
   }
}
