package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.PointerIcon_desktopKt
import java.awt.Component
import java.awt.Container
import java.awt.Cursor
import java.awt.Point
import java.awt.Toolkit
import java.awt.Window
import java.awt.image.BufferedImage
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nAmbientMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/AmbientCursor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,564:1\n1#2:565\n16144#3,2:566\n16144#3,2:568\n*S KotlinDebug\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/AmbientCursor\n*L\n211#1:566,2\n216#1:568,2\n*E\n"])
public object AmbientCursor {
   public final val blank: PointerIcon? by LazyKt.lazy(AmbientCursor::blank_delegate$lambda$0)
      public final get() {
         return blank$delegate.getValue() as PointerIcon;
      }


   public fun restore() {
      val var1: AmbientCursor = this;

      try {
         val var12: AmbientCursor = var1;

         val `$this$forEach$iv`: Array<Any>;
         for (Object element$iv : $this$forEach$iv) {
            val it: Window = `element$iv` as Window;
            var12.reset(it);
         }

         val var13: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var11: java.lang.Throwable) {
         val `$this$restore_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var11));
      }
   }

   private fun reset(c: Component) {
      c.setCursor(Cursor.getDefaultCursor());
      if (c is Container) {
         val `$this$forEach$iv`: Array<Any>;
         for (Object element$iv : $this$forEach$iv) {
            val it: Component = `element$iv` as Component;
            val var9: AmbientCursor = INSTANCE;
            var9.reset(it);
         }
      }
   }

   @JvmStatic
   fun `blank_delegate$lambda$0`(): PointerIcon {
      val var0: AmbientCursor = INSTANCE;

      var `$this$blank_delegate_u24lambda_u240_u240`: Any;
      try {
         val var10000: Cursor = Toolkit.getDefaultToolkit().createCustomCursor(new BufferedImage(16, 16, 2), new Point(0, 0), "auralys-blank");
         `$this$blank_delegate_u24lambda_u240_u240` = Result.constructor-impl(PointerIcon_desktopKt.PointerIcon(var10000));
      } catch (var3: java.lang.Throwable) {
         `$this$blank_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return (if (Result.isFailure-impl(`$this$blank_delegate_u24lambda_u240_u240`)) null else `$this$blank_delegate_u24lambda_u240_u240`) as PointerIcon;
   }
}
