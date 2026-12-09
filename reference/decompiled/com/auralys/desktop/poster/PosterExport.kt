package com.auralys.desktop.poster

import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.DensityKt
import java.io.File
import java.io.IOException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.jvm.functions.Function2
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

@StabilityInferred(parameters = 1)
public object PosterExport {
   public fun renderPng(state: PosterState): ByteArray {
      return renderPng$AuralysDesktop_app$default(this, state, 1080, 1920, true, 0, false, 0, 64, null);
   }

   internal fun renderPng(state: PosterState, w: Int, h: Int, export: Boolean, level: Int, showHandles: Boolean, frames: Int = ...): ByteArray {
      label32: {
         val scene: ImageComposeScene = new ImageComposeScene(
            w,
            h,
            DensityKt.Density$default(1.0F, 0.0F, 2, null),
            null,
            ComposableLambdaKt.composableLambdaInstance(988863635, true, PosterExport::renderPng$lambda$0) as Function2,
            8,
            null
         );

         try {
            var image: Image = scene.render(0L);

            for (int k = 1; k < frames; k++) {
               Thread.sleep(250L);
               image = scene.render((long)k * 250000000L);
            }

            val var10000: Data = Image.encodeToData$default(image, EncodedImageFormat.PNG, 0, 0, 6, null);
            if (var10000 == null || var10000.getBytes() == null) {
               throw new IllegalStateException("PNG could not be encoded");
            }
         } catch (var11: java.lang.Throwable) {
            scene.close();
         }

         scene.close();
      }
   }

   public fun defaultFileName(): String {
      return "Auralys-Poster-${LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))}.png";
   }

   public fun save(state: PosterState, file: File): File {
      val var10000: File = file.getParentFile();
      if (var10000 != null) {
         var10000.mkdirs();
      }

      val part: File = new File("${file.getPath()}.part");
      FilesKt.writeBytes(part, this.renderPng(state));

      try {
         val var8: java.lang.Comparable = Files.move(part.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
      } catch (var6: IOException) {
         FilesKt.writeBytes(file, FilesKt.readBytes(part));
         part.delete();
      }

      return file;
   }

   @Composable
   @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
   @FunctionKeyMeta(key = 988863635, startOffset = 1436, endOffset = 1546)
   @JvmStatic
   fun `renderPng$lambda$0`(`$state`: PosterState, `$showHandles`: Boolean, `$export`: Boolean, `$level`: Int, `$composer`: Composer, `$changed`: Int): Unit {
      ComposerKt.sourceInformation(`$composer`, "C24@1438L106:PosterExport.kt#jtpkeh");
      if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(988863635, `$changed`, -1, "com.auralys.desktop.poster.PosterExport.renderPng.<anonymous> (PosterExport.kt:24)");
         }

         PosterCanvasKt.PosterCanvasImpl(
            `$state`,
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            `$showHandles`,
            `$export`,
            `$level`,
            `$composer`,
            48 or PosterState.$stable,
            0
         );
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      } else {
         `$composer`.skipToGroupEnd();
      }

      return Unit.INSTANCE;
   }
}
