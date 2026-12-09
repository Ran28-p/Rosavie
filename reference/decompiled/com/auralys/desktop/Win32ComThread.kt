package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Native
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbsWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/Win32ComThread\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,553:1\n1#2:554\n*E\n"])
public class Win32ComThread {
   private final val pump: PumpApi by LazyKt.lazy(Win32ComThread::pump_delegate$lambda$0)
      private final get() {
         return this.pump$delegate.getValue() as PumpApi;
      }


   private final val kernel: Kernel32x by LazyKt.lazy(Win32ComThread::kernel_delegate$lambda$0)
      private final get() {
         return this.kernel$delegate.getValue() as Kernel32x;
      }


   private final val ole: Ole32 by LazyKt.lazy(Win32ComThread::ole_delegate$lambda$0)
      private final get() {
         return this.ole$delegate.getValue() as Ole32;
      }


   private final val queue: ConcurrentLinkedQueue<() -> Unit> = new ConcurrentLinkedQueue()
   private final var threadId: Int
   private final var thread: Thread?

   public fun start(): Boolean {
      if (this.thread != null) {
         return false;
      } else {
         val ready: CountDownLatch = new CountDownLatch(1);
         val ok: Thread = new Thread(Win32ComThread::start$lambda$0, "auralys-taskbar-com");
         ok.setDaemon(true);
         this.thread = ok;
         ok.start();
         val var6: Boolean = ready.await(3L, TimeUnit.SECONDS) && this.threadId != 0;
         if (!var6) {
            this.thread = null;
         }

         return var6;
      }
   }

   public fun post(task: () -> Unit) {
      this.queue.add(task);
      this.wake(32785);
   }

   public fun stop(last: () -> Unit) {
      if (this.thread != null) {
         val t: Thread = this.thread;
         this.thread = null;
         this.queue.add(last);
         this.wake(32786);
         val var3: Win32ComThread = this;

         try {
            var var7: Win32ComThread = var3;
            t.join(800L);
            var7 = (Win32ComThread)Result.constructor-impl(Unit.INSTANCE);
         } catch (var6: java.lang.Throwable) {
            val `$this$stop_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
         }
      }
   }

   private fun wake(message: Int) {
      val id: Int = this.threadId;
      if (this.threadId != 0) {
         val var3: Win32ComThread = this;

         try {
            val var8: Any = Result.constructor-impl(var3.getPump().PostThreadMessageW(id, message, 0L, 0L));
         } catch (var6: java.lang.Throwable) {
            val `$this$wake_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
         }
      }
   }

   private fun drain() {
      while (true) {
         val var10000: Function0 = this.queue.poll();
         if (var10000 == null) {
            return;
         }

         val task: Function0 = var10000;

         try {
            task.invoke();
         } catch (var3: java.lang.Throwable) {
            Diag.INSTANCE.log("thumbbar: a task on the COM thread failed: ${var3.getClass().getSimpleName()}: ${var3.getMessage()}");
         }
      }
   }

   private fun loop(ready: CountDownLatch) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:276)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 2
      // 002: nop
      // 003: aload 0
      // 004: invokespecial com/auralys/desktop/Win32ComThread.getOle ()Lcom/auralys/desktop/Ole32;
      // 007: aconst_null
      // 008: bipush 2
      // 009: invokeinterface com/auralys/desktop/Ole32.CoInitializeEx (Lcom/sun/jna/Pointer;I)I 3
      // 00e: istore 3
      // 00f: iload 3
      // 010: ifge 032
      // 013: getstatic com/auralys/desktop/Diag.INSTANCE Lcom/auralys/desktop/Diag;
      // 016: iload 3
      // 017: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 01a: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "thumbbar: CoInitializeEx failed (0x\u0001)" ]
      // 01f: invokevirtual com/auralys/desktop/Diag.log (Ljava/lang/String;)V
      // 022: nop
      // 023: aload 0
      // 024: invokespecial com/auralys/desktop/Win32ComThread.drain ()V
      // 027: nop
      // 028: aload 0
      // 029: bipush 0
      // 02a: putfield com/auralys/desktop/Win32ComThread.threadId I
      // 02d: aload 1
      // 02e: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 031: return
      // 032: bipush 1
      // 033: istore 2
      // 034: new com/sun/jna/Memory
      // 037: dup
      // 038: ldc2_w 64
      // 03b: invokespecial com/sun/jna/Memory.<init> (J)V
      // 03e: astore 4
      // 040: aload 0
      // 041: invokespecial com/auralys/desktop/Win32ComThread.getPump ()Lcom/auralys/desktop/PumpApi;
      // 044: aload 4
      // 046: checkcast com/sun/jna/Pointer
      // 049: aconst_null
      // 04a: sipush 1024
      // 04d: sipush 1024
      // 050: bipush 0
      // 051: invokeinterface com/auralys/desktop/PumpApi.PeekMessageW (Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;III)Z 6
      // 056: pop
      // 057: aload 0
      // 058: aload 0
      // 059: invokespecial com/auralys/desktop/Win32ComThread.getKernel ()Lcom/auralys/desktop/Kernel32x;
      // 05c: invokeinterface com/auralys/desktop/Kernel32x.GetCurrentThreadId ()I 1
      // 061: putfield com/auralys/desktop/Win32ComThread.threadId I
      // 064: aload 1
      // 065: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 068: nop
      // 069: aload 0
      // 06a: invokespecial com/auralys/desktop/Win32ComThread.getPump ()Lcom/auralys/desktop/PumpApi;
      // 06d: aload 4
      // 06f: checkcast com/sun/jna/Pointer
      // 072: aconst_null
      // 073: bipush 0
      // 074: bipush 0
      // 075: invokeinterface com/auralys/desktop/PumpApi.GetMessageW (Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;II)I 5
      // 07a: istore 5
      // 07c: iload 5
      // 07e: ifle 0cf
      // 081: aload 4
      // 083: getstatic com/sun/jna/Native.POINTER_SIZE I
      // 086: i2l
      // 087: invokevirtual com/sun/jna/Memory.getInt (J)I
      // 08a: tableswitch 36 32785 32786 22 29
      // 0a0: aload 0
      // 0a1: invokespecial com/auralys/desktop/Win32ComThread.drain ()V
      // 0a4: goto 068
      // 0a7: aload 0
      // 0a8: invokespecial com/auralys/desktop/Win32ComThread.drain ()V
      // 0ab: goto 0cf
      // 0ae: aload 0
      // 0af: invokespecial com/auralys/desktop/Win32ComThread.getPump ()Lcom/auralys/desktop/PumpApi;
      // 0b2: aload 4
      // 0b4: checkcast com/sun/jna/Pointer
      // 0b7: invokeinterface com/auralys/desktop/PumpApi.TranslateMessage (Lcom/sun/jna/Pointer;)Z 2
      // 0bc: pop
      // 0bd: aload 0
      // 0be: invokespecial com/auralys/desktop/Win32ComThread.getPump ()Lcom/auralys/desktop/PumpApi;
      // 0c1: aload 4
      // 0c3: checkcast com/sun/jna/Pointer
      // 0c6: invokeinterface com/auralys/desktop/PumpApi.DispatchMessageW (Lcom/sun/jna/Pointer;)J 2
      // 0cb: pop2
      // 0cc: goto 068
      // 0cf: aload 0
      // 0d0: invokespecial com/auralys/desktop/Win32ComThread.drain ()V
      // 0d3: aload 0
      // 0d4: astore 3
      // 0d5: nop
      // 0d6: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0d9: pop
      // 0da: aload 3
      // 0db: checkcast com/auralys/desktop/Win32ComThread
      // 0de: astore 4
      // 0e0: bipush 0
      // 0e1: istore 5
      // 0e3: aload 4
      // 0e5: invokespecial com/auralys/desktop/Win32ComThread.getOle ()Lcom/auralys/desktop/Ole32;
      // 0e8: invokeinterface com/auralys/desktop/Ole32.CoUninitialize ()V 1
      // 0ed: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 0f0: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f3: astore 4
      // 0f5: goto 108
      // 0f8: astore 5
      // 0fa: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0fd: pop
      // 0fe: aload 5
      // 100: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 103: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 106: astore 4
      // 108: aload 0
      // 109: bipush 0
      // 10a: putfield com/auralys/desktop/Win32ComThread.threadId I
      // 10d: aload 1
      // 10e: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 111: goto 1b9
      // 114: astore 3
      // 115: getstatic com/auralys/desktop/Diag.INSTANCE Lcom/auralys/desktop/Diag;
      // 118: aload 3
      // 119: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 11c: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 11f: aload 3
      // 120: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 123: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "thumbbar: the COM thread ended: \u0001: \u0001" ]
      // 128: invokevirtual com/auralys/desktop/Diag.log (Ljava/lang/String;)V
      // 12b: aload 0
      // 12c: invokespecial com/auralys/desktop/Win32ComThread.drain ()V
      // 12f: iload 2
      // 130: ifeq 165
      // 133: aload 0
      // 134: astore 3
      // 135: nop
      // 136: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 139: pop
      // 13a: aload 3
      // 13b: astore 4
      // 13d: bipush 0
      // 13e: istore 5
      // 140: aload 4
      // 142: invokespecial com/auralys/desktop/Win32ComThread.getOle ()Lcom/auralys/desktop/Ole32;
      // 145: invokeinterface com/auralys/desktop/Ole32.CoUninitialize ()V 1
      // 14a: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 14d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 150: astore 4
      // 152: goto 165
      // 155: astore 5
      // 157: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 15a: pop
      // 15b: aload 5
      // 15d: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 160: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 163: astore 4
      // 165: aload 0
      // 166: bipush 0
      // 167: putfield com/auralys/desktop/Win32ComThread.threadId I
      // 16a: aload 1
      // 16b: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 16e: goto 1b9
      // 171: astore 3
      // 172: aload 0
      // 173: invokespecial com/auralys/desktop/Win32ComThread.drain ()V
      // 176: iload 2
      // 177: ifeq 1ae
      // 17a: aload 0
      // 17b: astore 4
      // 17d: nop
      // 17e: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 181: pop
      // 182: aload 4
      // 184: astore 5
      // 186: bipush 0
      // 187: istore 6
      // 189: aload 5
      // 18b: invokespecial com/auralys/desktop/Win32ComThread.getOle ()Lcom/auralys/desktop/Ole32;
      // 18e: invokeinterface com/auralys/desktop/Ole32.CoUninitialize ()V 1
      // 193: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 196: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 199: astore 5
      // 19b: goto 1ae
      // 19e: astore 6
      // 1a0: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 1a3: pop
      // 1a4: aload 6
      // 1a6: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 1a9: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ac: astore 5
      // 1ae: aload 0
      // 1af: bipush 0
      // 1b0: putfield com/auralys/desktop/Win32ComThread.threadId I
      // 1b3: aload 1
      // 1b4: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 1b7: aload 3
      // 1b8: athrow
      // 1b9: return
   }

   @JvmStatic
   fun `pump_delegate$lambda$0`(): PumpApi {
      return Native.load("user32", PumpApi.class) as PumpApi;
   }

   @JvmStatic
   fun `kernel_delegate$lambda$0`(): Kernel32x {
      return Native.load("kernel32", Kernel32x.class) as Kernel32x;
   }

   @JvmStatic
   fun `ole_delegate$lambda$0`(): Ole32 {
      return Native.load("ole32", Ole32.class) as Ole32;
   }

   @JvmStatic
   fun `start$lambda$0`(`this$0`: Win32ComThread, `$ready`: CountDownLatch) {
      `this$0`.loop(`$ready`);
   }

   public companion object {
      private const val WM_APP_RUN: Int
      private const val WM_APP_QUIT: Int
   }
}
