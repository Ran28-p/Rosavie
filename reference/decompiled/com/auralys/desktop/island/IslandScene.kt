package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SkiaBackedCanvas_skikoKt
import androidx.compose.ui.input.pointer.PointerButton
import androidx.compose.ui.input.pointer.PointerButtons
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt
import androidx.compose.ui.platform.FrameRecomposer
import androidx.compose.ui.platform.PlatformContext
import androidx.compose.ui.platform.PlatformContext.Empty
import androidx.compose.ui.scene.CanvasLayersComposeScene_skikoKt
import androidx.compose.ui.scene.ComposeScene
import androidx.compose.ui.scene.ComposeScene_skikoKt
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineDispatcher
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorInfo
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.ImageInfo
import org.jetbrains.skia.Surface

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nIslandCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandCore.kt\ncom/auralys/desktop/island/IslandScene\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,987:1\n30#2:988\n30#2:991\n80#3:989\n80#3:992\n53#3,3:994\n53#3,3:998\n1#4:990\n30#5:993\n30#5:997\n*S KotlinDebug\n*F\n+ 1 IslandCore.kt\ncom/auralys/desktop/island/IslandScene\n*L\n133#1:988\n149#1:991\n133#1:989\n149#1:992\n174#1:994,3\n175#1:998,3\n174#1:993\n175#1:997\n*E\n"])
public class IslandScene(density: Float, w: Int, h: Int, wake: () -> Unit, dispatcher: CoroutineDispatcher, content: () -> Unit) {
   private final val wake: () -> Unit
   private final val recomposer: FrameRecomposer
   private final val scene: ComposeScene
   private final var surface: Surface?
   private final var closed: Boolean

   public final var binds: Int
      private set

   init {
      this.wake = wake;
      this.recomposer = new FrameRecomposer(dispatcher as CoroutineContext, IslandScene::recomposer$lambda$0);
      val `width$iv`: ComposeScene = CanvasLayersComposeScene_skikoKt.CanvasLayersComposeScene-QZifGB8(
         this.recomposer,
         DensityKt.Density$default(density, 0.0F, 2, null),
         LayoutDirection.Ltr,
         IntSize.box-impl(IntSize.constructor-impl((long)w shl 32 or (long)h and 4294967295L)),
         (new Empty()) as PlatformContext,
         IslandScene::scene$lambda$0,
         IslandScene::scene$lambda$1
      );
      ComposeScene.setContent$default(`width$iv`, null, content, 1, null);
      this.scene = `width$iv`;
   }

   public fun bind(p: IslandPixels, w: Int, h: Int) {
      if (this.surface != null) {
         this.surface.close();
      }

      this.surface = Surface.Companion
         .makeRasterDirect(new ImageInfo(new ColorInfo(ColorType.BGRA_8888, ColorAlphaType.PREMUL, null), w, h), p.getAddr(), p.getRowBytes());
      val `width$iv`: Int = this.binds++;
      this.scene.setSize-fhxjrPA(IntSize.box-impl(IntSize.constructor-impl((long)w shl 32 or (long)h and 4294967295L)));
   }

   public fun setDensity(d: Float) {
      if (this.scene.getDensity().getDensity() != d) {
         this.scene.setDensity(DensityKt.Density$default(d, 0.0F, 2, null));
      }
   }

   public fun render(nanos: Long) {
      if (this.surface != null) {
         val s: Surface = this.surface;
         this.surface.getCanvas().clear(0);
         this.recomposer.performFrame(nanos);
         this.scene.measureAndLayout();
         this.scene.draw(SkiaBackedCanvas_skikoKt.asComposeCanvas(s.getCanvas()));
      }
   }

   public fun hasInvalidations(): Boolean {
      return this.recomposer.hasPendingWork() || ComposeScene_skikoKt.hasInvalidations(this.scene);
   }

   internal fun breakForTest() {
      this.recomposer.close();
   }

   public fun pointer(type: PointerEventType, x: Float, y: Float, button: PointerButton? = ..., pressed: Boolean = ..., scrollY: Float = ...) {
      ComposeScene.sendPointerEvent-r7NapbU$default(
         this.scene,
         type,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(x) shl 32 or (long)java.lang.Float.floatToRawIntBits(y) and 4294967295L),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(scrollY) and 4294967295L),
         0L,
         0,
         PointerButtons.box-impl(
            PointerEvent_skikoKt.PointerButtons$default(
               pressed && button != null && PointerButton.equals-impl0(button.unbox-impl(), PointerButton.Companion.getPrimary-UOkNmuc()),
               false,
               false,
               false,
               false,
               30,
               null
            )
         ),
         null,
         null,
         button,
         0.0F,
         0L,
         1752,
         null
      );
   }

   public fun close() {
      if (!this.closed) {
         this.closed = true;
         var var1: IslandScene = this;

         try {
            var1.scene.close();
            val var8: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$close_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }

         var1 = this;

         try {
            var1.recomposer.close();
            val var11: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var4: java.lang.Throwable) {
            val var9: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }

         if (this.surface != null) {
            this.surface.close();
         }

         this.surface = null;
      }
   }

   @JvmStatic
   fun `recomposer$lambda$0`(`this$0`: IslandScene): Unit {
      `this$0`.wake.invoke();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `scene$lambda$0`(`this$0`: IslandScene): Unit {
      `this$0`.wake.invoke();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `scene$lambda$1`(`this$0`: IslandScene): Unit {
      `this$0`.wake.invoke();
      return Unit.INSTANCE;
   }
}
