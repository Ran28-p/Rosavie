package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nDiag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Diag.kt\ncom/auralys/desktop/RenderMode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n85#2:127\n117#2,2:128\n1#3:130\n*S KotlinDebug\n*F\n+ 1 Diag.kt\ncom/auralys/desktop/RenderMode\n*L\n96#1:127\n96#1:128,2\n*E\n"])
public object RenderMode {
   public final val names: List<String> = CollectionsKt.listOf(new java.lang.String[]{"AUTO", "OPENGL", "SOFTWARE_COMPAT"})

   private final val file: File by LazyKt.lazy(RenderMode::file_delegate$lambda$0)
      private final get() {
         return file$delegate.getValue() as File;
      }


   public final var raisedThisRun: Boolean
      private set

   private final var shown: Int by SnapshotStateKt.mutableStateOf$default(-1, null, 2, null)
      private final get() {
         return ((shown$delegate as State).getValue() as java.lang.Number).intValue();
      }

      private final set(<set-?>) {
         shown$delegate.setValue(var1);
      }


   public final val level: Int
      public final get() {
         if (this.getShown() < 0) {
            val var1: RenderMode = this;

            var `$this$_get_level__u24lambda_u240`: Any;
            try {
               `$this$_get_level__u24lambda_u240` = Result.constructor-impl(
                  names.indexOf(StringsKt.trim(FilesKt.readText$default(var1.getFile(), null, 1, null)).toString())
               );
            } catch (var5: java.lang.Throwable) {
               `$this$_get_level__u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var5));
            }

            this.setShown(
               RangesKt.coerceAtLeast(
                  ((if (Result.isFailure-impl(`$this$_get_level__u24lambda_u240`)) 0 else `$this$_get_level__u24lambda_u240`) as java.lang.Number).intValue(),
                  0
               )
            );
         }

         return this.getShown();
      }


   public final val name: String
      public final get() {
         return names.get(this.getLevel());
      }


   public fun choose(level: Int) {
      val clamped: Int = RangesKt.coerceIn(level, 0, CollectionsKt.getLastIndex(names));
      this.setShown(clamped);
      val var3: RenderMode = this;

      try {
         FilesKt.writeText$default(var3.getFile(), names.get(clamped), null, 2, null);
         val var8: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var6: java.lang.Throwable) {
         val `$this$choose_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
      }
   }

   public fun apply(lastRunWentWrong: Boolean) {
      var current: Int = this.getLevel();
      if (lastRunWentWrong && current < CollectionsKt.getLastIndex(names)) {
         this.choose(++current);
         raisedThisRun = true;
         Diag.INSTANCE.log("Graphics mode raised to ${names.get(current)} because the last run ended abnormally soon after it started.");
         if (current == CollectionsKt.getLastIndex(names)) {
            Store.INSTANCE.update(RenderMode::apply$lambda$0);
         }
      }

      if (current > 0) {
         System.setProperty("skiko.renderApi", names.get(current));
      }
   }

   @JvmStatic
   fun `file_delegate$lambda$0`(): File {
      return new File(Store.INSTANCE.getDir(), "render.txt");
   }

   @JvmStatic
   fun `apply$lambda$0`(it: Settings): Settings {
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
         2,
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
         -536870913,
         -1,
         -1,
         1023,
         null
      );
   }
}
