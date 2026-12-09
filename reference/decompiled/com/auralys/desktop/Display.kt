package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.awt.GraphicsEnvironment
import java.awt.Rectangle
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nDisplay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Display.kt\ncom/auralys/desktop/Display\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"])
public object Display {
   public final val workArea: Rectangle by LazyKt.lazy(Display::workArea_delegate$lambda$0)
      public final get() {
         return workArea$delegate.getValue() as Rectangle;
      }


   public final val zoom: Float
      public final get() {
         val var1: Int = Store.INSTANCE.getSettings().getZoom();
         val it: Int = var1.intValue();
         return if ((if (it > 0) var1 else null) != null) (if (it > 0) var1 else null).intValue() / 100.0F else this.autoZoom();
      }


   public fun autoZoom(): Float {
      return (float)RangesKt.coerceIn(Math.min(1.0, Math.min((double)this.getWorkArea().width / 1060.0, (double)this.getWorkArea().height / 700.0)), 0.7, 1.0);
   }

   public fun stepZoom(direction: Int?) {
      if (direction == null) {
         Store.INSTANCE.update(Display::stepZoom$lambda$0);
      } else {
         Store.INSTANCE.update(Display::stepZoom$lambda$1);
      }
   }

   @JvmStatic
   fun `workArea_delegate$lambda$0`(): Rectangle {
      val var1: Display = INSTANCE;

      var `$this$workArea_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$workArea_delegate_u24lambda_u240_u240` = Result.constructor-impl(GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds());
      } catch (var5: java.lang.Throwable) {
         `$this$workArea_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      val var0: Rectangle = (if (Result.isFailure-impl(`$this$workArea_delegate_u24lambda_u240_u240`)) null else `$this$workArea_delegate_u24lambda_u240_u240`) as Rectangle;
      if (var0 != null) {
         val var6: Rectangle = if (var0.width > 300 && var0.height > 300) var0 else null;
         if ((if (var0.width > 300 && var0.height > 300) var0 else null) != null) {
            return var6;
         }
      }

      return new Rectangle(0, 0, 1280, 720);
   }

   @JvmStatic
   fun `stepZoom$lambda$0`(it: Settings): Settings {
      return Settings.copy$default(
         it,
         null,
         null,
         0.0F,
         null,
         false,
         false,
         false,
         false,
         0.0F,
         null,
         0.0F,
         false,
         false,
         null,
         null,
         0,
         false,
         false,
         null,
         null,
         false,
         null,
         null,
         0,
         false,
         null,
         false,
         false,
         false,
         0,
         false,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         false,
         0,
         null,
         null,
         false,
         0,
         false,
         false,
         0,
         0,
         false,
         false,
         0,
         0,
         0,
         false,
         false,
         0,
         false,
         false,
         0,
         false,
         false,
         false,
         0,
         false,
         false,
         0,
         null,
         0,
         false,
         0,
         0,
         false,
         false,
         null,
         null,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         null,
         null,
         0,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         Integer.MAX_VALUE,
         -1,
         -1,
         1023,
         null
      );
   }

   @JvmStatic
   fun `stepZoom$lambda$1`(`$next`: Int, it: Settings): Settings {
      return Settings.copy$default(
         it,
         null,
         null,
         0.0F,
         null,
         false,
         false,
         false,
         false,
         0.0F,
         null,
         0.0F,
         false,
         false,
         null,
         null,
         0,
         false,
         false,
         null,
         null,
         false,
         null,
         null,
         0,
         false,
         null,
         false,
         false,
         false,
         0,
         false,
         RangesKt.coerceIn(`$next`, 70, 130),
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         false,
         0,
         null,
         null,
         false,
         0,
         false,
         false,
         0,
         0,
         false,
         false,
         0,
         0,
         0,
         false,
         false,
         0,
         false,
         false,
         0,
         false,
         false,
         false,
         0,
         false,
         false,
         0,
         null,
         0,
         false,
         0,
         0,
         false,
         false,
         null,
         null,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         null,
         null,
         0,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         Integer.MAX_VALUE,
         -1,
         -1,
         1023,
         null
      );
   }
}
