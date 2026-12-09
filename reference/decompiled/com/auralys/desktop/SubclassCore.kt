package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/SubclassCore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,516:1\n1#2:517\n*E\n"])
public class SubclassCore(listener: SubclassListener, log: (String) -> Unit, onFatal: () -> Unit = SubclassCore::_init_$lambda$0) {
   private final val listener: SubclassListener
   private final val log: (String) -> Unit
   private final val onFatal: () -> Unit

   public final var taskbarCreatedMsg: Int
      internal set

   public final var enabled: Boolean
      internal set

   public final var errors: Int
      private set

   init {
      this.listener = listener;
      this.log = log;
      this.onFatal = onFatal;
      this.enabled = true;
   }

   public fun process(msg: Int, wParam: Long, forward: () -> Long): Long {
      if (msg == 273 || msg == this.taskbarCreatedMsg && msg != 0) {
         try {
            if (msg == 273) {
               if (this.enabled && (wParam ushr 16 and 65535L) == 6144L) {
                  val t: Int = (int)(wParam and 65535L);
                  if (ThumbIds.INSTANCE.getAll().contains((int)(wParam and 65535L))) {
                     this.listener.onClick(t);
                     return 0L;
                  }
               }
            } else {
               this.listener.onTaskbarButtonCreated();
            }
         } catch (var11: java.lang.Throwable) {
            val var6: Int = this.errors++;
            if (this.errors == 1) {
               this.log.invoke("thumbbar: the window procedure hit ${var11.getClass().getSimpleName()}: ${var11.getMessage()}");
            }

            if (this.errors >= 3) {
               val var13: SubclassCore = this;

               try {
                  var13.onFatal.invoke();
                  val var14: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var10: java.lang.Throwable) {
                  val t: Any = Result.constructor-impl(ResultKt.createFailure(var10));
               }
            }
         }
      }

      var var12: Long;
      try {
         var12 = (forward.invoke() as java.lang.Number).longValue();
      } catch (var9: java.lang.Throwable) {
         var12 = 0L;
      }

      return var12;
   }

   @JvmStatic
   fun `_init_$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   public companion object {
      public const val WM_COMMAND: Int
      public const val THBN_CLICKED: Int
   }
}
