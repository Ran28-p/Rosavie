
package com.auralys.desktop.poster

import androidx.compose.foundation.draganddrop.DragAndDropTargetKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.draganddrop.DragAndDropEvent
import androidx.compose.ui.draganddrop.DragAndDropTarget
import androidx.compose.ui.draganddrop.DragAndDrop_desktopKt
import java.io.File
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

public fun Modifier.fileDropTarget(enabled: Boolean, onHover: (Boolean) -> Unit, onFiles: (List<File>) -> Unit): Modifier {
   return if (!enabled)
      `$this$fileDropTarget`
      else
      DragAndDropTargetKt.dragAndDropTarget(`$this$fileDropTarget`, PosterDropKt::fileDropTarget$lambda$0, new DragAndDropTarget(onHover, onFiles) {
         {
            this.$onHover = `$onHover`;
            this.$onFiles = `$onFiles`;
         }

         public void onEntered(DragAndDropEvent event) {
            this.$onHover.invoke(true);
         }

         public void onExited(DragAndDropEvent event) {
            this.$onHover.invoke(false);
         }

         public void onEnded(DragAndDropEvent event) {
            this.$onHover.invoke(false);
         }

         public boolean onDrop(DragAndDropEvent event) {
            this.$onHover.invoke(false);
            val var2: <unrepresentable> = this;
            val var3: Function1 = this.$onFiles;

            var `$this$onDrop_u24lambda_u240`: <unrepresentable>;
            try {
               `$this$onDrop_u24lambda_u240` = var2 as <unrepresentable>;
               var3.invoke(PosterDrop.INSTANCE.filesOf(DragAndDrop_desktopKt.getAwtTransferable(event)));
               `$this$onDrop_u24lambda_u240` = Result.constructor-impl(true);
            } catch (var7: java.lang.Throwable) {
               `$this$onDrop_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var7));
            }

            return (if (Result.isFailure-impl(`$this$onDrop_u24lambda_u240`)) false else `$this$onDrop_u24lambda_u240`) as java.lang.Boolean;
         }
      });
}

fun `fileDropTarget$lambda$0`(`$this_fileDropTarget`: Modifier, event: DragAndDropEvent): Boolean {
   var `$this$fileDropTarget_u24lambda_u240_u240`: Any;
   try {
      `$this$fileDropTarget_u24lambda_u240_u240` = Result.constructor-impl(PosterDrop.INSTANCE.carriesFiles(DragAndDrop_desktopKt.getAwtTransferable(event)));
   } catch (var5: java.lang.Throwable) {
      `$this$fileDropTarget_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var5));
   }

   return (if (Result.isFailure-impl(`$this$fileDropTarget_u24lambda_u240_u240`)) false else `$this$fileDropTarget_u24lambda_u240_u240`) as java.lang.Boolean;
}
