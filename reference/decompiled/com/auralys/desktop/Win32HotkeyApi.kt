package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.HotkeyApi.Listener
import com.sun.jna.LastErrorException
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import java.util.HashMap
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nSystemKeys.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemKeys.kt\ncom/auralys/desktop/Win32HotkeyApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1#2:385\n2199#3,2:386\n2199#3:388\n3076#3,3:389\n2200#3:392\n*S KotlinDebug\n*F\n+ 1 SystemKeys.kt\ncom/auralys/desktop/Win32HotkeyApi\n*L\n324#1:386,2\n333#1:388\n334#1:389,3\n333#1:392\n*E\n"])
public class Win32HotkeyApi : HotkeyApi {
   private final val windows: Boolean

   private final val user32: com.auralys.desktop.Win32HotkeyApi.User32?
      private final get() {
         return this.user32$delegate.getValue() as Win32HotkeyApi.User32;
      }


   private final val kernel: com.auralys.desktop.Win32HotkeyApi.Kernel32?
      private final get() {
         return this.kernel$delegate.getValue() as Win32HotkeyApi.Kernel32;
      }


   private final val ps: Int
   private final var threadId: Int
   private final var wanted: List<HotkeySpec>
   private final var thread: Thread?

   public override fun start(listener: Listener): Boolean {
      if (this.windows && this.thread == null) {
         val var10000: Win32HotkeyApi.User32 = this.getUser32();
         if (var10000 == null) {
            return false;
         } else {
            val var10: Win32HotkeyApi.Kernel32 = this.getKernel();
            if (var10 == null) {
               return false;
            } else {
               val ready: CountDownLatch = new CountDownLatch(1);
               val ok: Thread = new Thread(Win32HotkeyApi::start$lambda$0, "auralys-hotkeys");
               ok.setDaemon(true);
               this.thread = ok;
               ok.start();
               val var9: Boolean = ready.await(3L, TimeUnit.SECONDS) && this.threadId != 0;
               if (!var9) {
                  this.stop();
               }

               return var9;
            }
         }
      } else {
         return false;
      }
   }

   public override fun setWanted(specs: List<HotkeySpec>) {
      this.wanted = specs;
      this.post(32769, 0L);
   }

   public override fun stop() {
      this.post(32770, 0L);
      val t: Thread = this.thread;
      this.thread = null;
      val var2: Win32HotkeyApi = this;

      try {
         var var6: Win32HotkeyApi = var2;
         val var10000: Unit;
         if (t != null) {
            t.join(600L);
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         var6 = (Win32HotkeyApi)Result.constructor-impl(var10000);
      } catch (var5: java.lang.Throwable) {
         val `$this$stop_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      this.threadId = 0;
   }

   private fun post(message: Int, wParam: Long): Boolean {
      val id: Int = this.threadId;
      if (this.threadId == 0) {
         return false;
      } else {
         var var5: Boolean;
         try {
            val var10000: Win32HotkeyApi.User32 = this.getUser32();
            var5 = var10000 != null && var10000.PostThreadMessageW(id, message, wParam, 0L);
         } catch (var7: LastErrorException) {
            var5 = false;
         } catch (var8: java.lang.Throwable) {
            var5 = false;
         }

         return var5;
      }
   }

   private fun loop(listener: Listener, u: com.auralys.desktop.Win32HotkeyApi.User32, k: com.auralys.desktop.Win32HotkeyApi.Kernel32, ready: CountDownLatch) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Inconsistent idom sequence discovered or node not found in dom graph!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.GenericDominatorEngine.isDominator(GenericDominatorEngine.java:128)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsGraph.isDominatorSet(VarVersionsGraph.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.isVersionToBeReplaced(StackVarsProcessor.java:868)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.iterateExprent(StackVarsProcessor.java:464)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.iterateStatements(StackVarsProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:72)
      //
      // Bytecode:
      // 000: new java/util/HashMap
      // 003: dup
      // 004: invokespecial java/util/HashMap.<init> ()V
      // 007: astore 5
      // 009: nop
      // 00a: new com/sun/jna/Memory
      // 00d: dup
      // 00e: ldc2_w 64
      // 011: invokespecial com/sun/jna/Memory.<init> (J)V
      // 014: astore 6
      // 016: aload 2
      // 017: aload 6
      // 019: checkcast com/sun/jna/Pointer
      // 01c: aconst_null
      // 01d: sipush 1024
      // 020: sipush 1024
      // 023: bipush 0
      // 024: invokeinterface com/auralys/desktop/Win32HotkeyApi$User32.PeekMessageW (Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;III)Z 6
      // 029: pop
      // 02a: aload 0
      // 02b: aload 3
      // 02c: invokeinterface com/auralys/desktop/Win32HotkeyApi$Kernel32.GetCurrentThreadId ()I 1
      // 031: putfield com/auralys/desktop/Win32HotkeyApi.threadId I
      // 034: aload 4
      // 036: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 039: nop
      // 03a: aload 2
      // 03b: aload 6
      // 03d: checkcast com/sun/jna/Pointer
      // 040: aconst_null
      // 041: bipush 0
      // 042: bipush 0
      // 043: invokeinterface com/auralys/desktop/Win32HotkeyApi$User32.GetMessageW (Lcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;II)I 5
      // 048: istore 7
      // 04a: iload 7
      // 04c: ifle 124
      // 04f: aload 6
      // 051: aload 0
      // 052: getfield com/auralys/desktop/Win32HotkeyApi.ps I
      // 055: i2l
      // 056: invokevirtual com/sun/jna/Memory.getInt (J)I
      // 059: istore 8
      // 05b: aload 0
      // 05c: getfield com/auralys/desktop/Win32HotkeyApi.ps I
      // 05f: bipush 8
      // 061: if_icmpne 075
      // 064: aload 6
      // 066: ldc2_w 2
      // 069: aload 0
      // 06a: getfield com/auralys/desktop/Win32HotkeyApi.ps I
      // 06d: i2l
      // 06e: lmul
      // 06f: invokevirtual com/sun/jna/Memory.getLong (J)J
      // 072: goto 084
      // 075: aload 6
      // 077: ldc2_w 2
      // 07a: aload 0
      // 07b: getfield com/auralys/desktop/Win32HotkeyApi.ps I
      // 07e: i2l
      // 07f: lmul
      // 080: invokevirtual com/sun/jna/Memory.getInt (J)I
      // 083: i2l
      // 084: lstore 9
      // 086: iload 8
      // 088: lookupswitch 153 3 786 36 32769 93 32770 150
      // 0ac: aload 0
      // 0ad: astore 12
      // 0af: nop
      // 0b0: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0b3: pop
      // 0b4: aload 12
      // 0b6: checkcast com/auralys/desktop/Win32HotkeyApi
      // 0b9: astore 13
      // 0bb: bipush 0
      // 0bc: istore 14
      // 0be: aload 1
      // 0bf: lload 9
      // 0c1: l2i
      // 0c2: invokeinterface com/auralys/desktop/HotkeyApi$Listener.onHotkey (I)V 2
      // 0c7: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 0ca: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0cd: astore 13
      // 0cf: goto 039
      // 0d2: astore 14
      // 0d4: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0d7: pop
      // 0d8: aload 14
      // 0da: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 0dd: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e0: astore 13
      // 0e2: goto 039
      // 0e5: aload 0
      // 0e6: astore 12
      // 0e8: nop
      // 0e9: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0ec: pop
      // 0ed: aload 12
      // 0ef: checkcast com/auralys/desktop/Win32HotkeyApi
      // 0f2: astore 13
      // 0f4: bipush 0
      // 0f5: istore 14
      // 0f7: aload 13
      // 0f9: aload 2
      // 0fa: aload 1
      // 0fb: aload 5
      // 0fd: invokespecial com/auralys/desktop/Win32HotkeyApi.apply (Lcom/auralys/desktop/Win32HotkeyApi$User32;Lcom/auralys/desktop/HotkeyApi$Listener;Ljava/util/HashMap;)V
      // 100: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 103: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 106: astore 13
      // 108: goto 039
      // 10b: astore 14
      // 10d: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 110: pop
      // 111: aload 14
      // 113: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 116: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 119: astore 13
      // 11b: goto 039
      // 11e: goto 124
      // 121: goto 039
      // 124: aload 5
      // 126: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 129: dup
      // 12a: ldc_w "<get-keys>(...)"
      // 12d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 130: checkcast java/lang/Iterable
      // 133: invokestatic kotlin/collections/CollectionsKt.toList (Ljava/lang/Iterable;)Ljava/util/List;
      // 136: checkcast java/lang/Iterable
      // 139: astore 6
      // 13b: bipush 0
      // 13c: istore 7
      // 13e: aload 6
      // 140: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 145: astore 8
      // 147: aload 8
      // 149: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 14e: ifeq 1a7
      // 151: aload 8
      // 153: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 158: astore 9
      // 15a: aload 9
      // 15c: checkcast java/lang/Integer
      // 15f: astore 10
      // 161: bipush 0
      // 162: istore 11
      // 164: aload 0
      // 165: astore 12
      // 167: nop
      // 168: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 16b: pop
      // 16c: aload 12
      // 16e: checkcast com/auralys/desktop/Win32HotkeyApi
      // 171: astore 13
      // 173: bipush 0
      // 174: istore 14
      // 176: aload 2
      // 177: aconst_null
      // 178: aload 10
      // 17a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 17d: aload 10
      // 17f: invokevirtual java/lang/Integer.intValue ()I
      // 182: invokeinterface com/auralys/desktop/Win32HotkeyApi$User32.UnregisterHotKey (Lcom/sun/jna/Pointer;I)Z 3
      // 187: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 18a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 18d: astore 13
      // 18f: goto 1a2
      // 192: astore 14
      // 194: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 197: pop
      // 198: aload 14
      // 19a: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 19d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1a0: astore 13
      // 1a2: nop
      // 1a3: nop
      // 1a4: goto 147
      // 1a7: nop
      // 1a8: aload 5
      // 1aa: invokevirtual java/util/HashMap.clear ()V
      // 1ad: aload 0
      // 1ae: bipush 0
      // 1af: putfield com/auralys/desktop/Win32HotkeyApi.threadId I
      // 1b2: aload 4
      // 1b4: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 1b7: goto 2fa
      // 1ba: astore 6
      // 1bc: getstatic com/auralys/desktop/Diag.INSTANCE Lcom/auralys/desktop/Diag;
      // 1bf: aload 6
      // 1c1: invokestatic kotlin/ExceptionsKt.stackTraceToString (Ljava/lang/Throwable;)Ljava/lang/String;
      // 1c4: sipush 400
      // 1c7: invokestatic kotlin/text/StringsKt.take (Ljava/lang/String;I)Ljava/lang/String;
      // 1ca: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "hotkey thread ended: \u0001" ]
      // 1cf: invokevirtual com/auralys/desktop/Diag.log (Ljava/lang/String;)V
      // 1d2: aload 5
      // 1d4: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 1d7: dup
      // 1d8: ldc_w "<get-keys>(...)"
      // 1db: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 1de: checkcast java/lang/Iterable
      // 1e1: invokestatic kotlin/collections/CollectionsKt.toList (Ljava/lang/Iterable;)Ljava/util/List;
      // 1e4: checkcast java/lang/Iterable
      // 1e7: astore 6
      // 1e9: bipush 0
      // 1ea: istore 7
      // 1ec: aload 6
      // 1ee: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1f3: astore 8
      // 1f5: aload 8
      // 1f7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1fc: ifeq 252
      // 1ff: aload 8
      // 201: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 206: astore 9
      // 208: aload 9
      // 20a: checkcast java/lang/Integer
      // 20d: astore 10
      // 20f: bipush 0
      // 210: istore 11
      // 212: aload 0
      // 213: astore 12
      // 215: nop
      // 216: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 219: pop
      // 21a: aload 12
      // 21c: astore 13
      // 21e: bipush 0
      // 21f: istore 14
      // 221: aload 2
      // 222: aconst_null
      // 223: aload 10
      // 225: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 228: aload 10
      // 22a: invokevirtual java/lang/Integer.intValue ()I
      // 22d: invokeinterface com/auralys/desktop/Win32HotkeyApi$User32.UnregisterHotKey (Lcom/sun/jna/Pointer;I)Z 3
      // 232: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 235: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 238: astore 13
      // 23a: goto 24d
      // 23d: astore 14
      // 23f: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 242: pop
      // 243: aload 14
      // 245: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 248: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 24b: astore 13
      // 24d: nop
      // 24e: nop
      // 24f: goto 1f5
      // 252: nop
      // 253: aload 5
      // 255: invokevirtual java/util/HashMap.clear ()V
      // 258: aload 0
      // 259: bipush 0
      // 25a: putfield com/auralys/desktop/Win32HotkeyApi.threadId I
      // 25d: aload 4
      // 25f: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 262: goto 2fa
      // 265: astore 6
      // 267: aload 5
      // 269: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 26c: dup
      // 26d: ldc_w "<get-keys>(...)"
      // 270: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 273: checkcast java/lang/Iterable
      // 276: invokestatic kotlin/collections/CollectionsKt.toList (Ljava/lang/Iterable;)Ljava/util/List;
      // 279: checkcast java/lang/Iterable
      // 27c: astore 7
      // 27e: bipush 0
      // 27f: istore 8
      // 281: aload 7
      // 283: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 288: astore 9
      // 28a: aload 9
      // 28c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 291: ifeq 2e7
      // 294: aload 9
      // 296: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 29b: astore 10
      // 29d: aload 10
      // 29f: checkcast java/lang/Integer
      // 2a2: astore 11
      // 2a4: bipush 0
      // 2a5: istore 12
      // 2a7: aload 0
      // 2a8: astore 13
      // 2aa: nop
      // 2ab: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 2ae: pop
      // 2af: aload 13
      // 2b1: astore 14
      // 2b3: bipush 0
      // 2b4: istore 15
      // 2b6: aload 2
      // 2b7: aconst_null
      // 2b8: aload 11
      // 2ba: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 2bd: aload 11
      // 2bf: invokevirtual java/lang/Integer.intValue ()I
      // 2c2: invokeinterface com/auralys/desktop/Win32HotkeyApi$User32.UnregisterHotKey (Lcom/sun/jna/Pointer;I)Z 3
      // 2c7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2ca: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 2cd: astore 14
      // 2cf: goto 2e2
      // 2d2: astore 15
      // 2d4: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 2d7: pop
      // 2d8: aload 15
      // 2da: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 2dd: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 2e0: astore 14
      // 2e2: nop
      // 2e3: nop
      // 2e4: goto 28a
      // 2e7: nop
      // 2e8: aload 5
      // 2ea: invokevirtual java/util/HashMap.clear ()V
      // 2ed: aload 0
      // 2ee: bipush 0
      // 2ef: putfield com/auralys/desktop/Win32HotkeyApi.threadId I
      // 2f2: aload 4
      // 2f4: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // 2f7: aload 6
      // 2f9: athrow
      // 2fa: return
   }

   private fun apply(u: com.auralys.desktop.Win32HotkeyApi.User32, listener: Listener, registered: HashMap<Int, HotkeySpec>) {
      val want: java.util.List = this.wanted;

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val id: Int = `element$iv` as Int;
         val `$this$none$iv`: java.lang.Iterable = want;
         var var28: Boolean;
         if (want is java.util.Collection && (want as java.util.Collection).isEmpty()) {
            var28 = 1;
         } else {
            val var13: java.util.Iterator = `$this$none$iv`.iterator();

            while (true) {
               if (!var13.hasNext()) {
                  var28 = 1;
                  break;
               }

               label59: {
                  var28 = (var13.next() as HotkeySpec).getId();
                  if (id != null) {
                     if (var28 == id) {
                        var28 = (boolean)1;
                        break label59;
                     }
                  }

                  var28 = (boolean)0;
               }

               if (var28) {
                  var28 = 0;
                  break;
               }
            }
         }

         if (var28) {
            val var21: Win32HotkeyApi = this;

            try {
               var var23: Win32HotkeyApi = var21;
               var23 = (Win32HotkeyApi)Result.constructor-impl(u.UnregisterHotKey(null, id));
            } catch (var17: java.lang.Throwable) {
               val var22: Any = Result.constructor-impl(ResultKt.createFailure(var17));
            }

            registered.remove(id);
         }
      }

      for (HotkeySpec spec : want) {
         if (!registered.containsKey(var19.getId())) {
            val var20: Int = this.register(u, var19);
            if (var20 == 0) {
               registered.put(var19.getId(), var19);
            }

            listener.onRegistered(var19, var20);
         }
      }
   }

   private fun register(u: com.auralys.desktop.Win32HotkeyApi.User32, spec: HotkeySpec): Int {
      var var3: Int;
      try {
         var3 = if (u.RegisterHotKey(null, spec.getId(), spec.getModifiers(), spec.getVk())) 0 else 1;
      } catch (var8: LastErrorException) {
         val var5: Int = var8.getErrorCode();
         val it: Int = var5.intValue();
         var3 = if ((if (it != 0) var5 else null) != null) if (it != 0) var5 else null else 1;
      } catch (var9: java.lang.Throwable) {
         var3 = -1;
      }

      return var3;
   }

   internal fun debugPostHotkey(id: Int): Boolean {
      return this.post(786, (long)id);
   }

   internal fun debugErrorProbe(): Int {
      val var10000: Win32HotkeyApi.User32 = this.getUser32();
      if (var10000 == null) {
         return -1;
      } else {
         val u: Win32HotkeyApi.User32 = var10000;

         var var2: Int;
         try {
            u.UnregisterHotKey(null, 32766);
            var2 = 0;
         } catch (var4: LastErrorException) {
            var2 = var4.getErrorCode();
         }

         return var2;
      }
   }

   internal fun debugThreadAlive(): Boolean {
      return this.thread != null && this.thread.isAlive();
   }

   internal fun debugThread(): Thread? {
      return this.thread;
   }

   @JvmStatic
   fun `user32_delegate$lambda$0`(`this$0`: Win32HotkeyApi): Win32HotkeyApi.User32 {
      var `$this$user32_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$user32_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("user32", Win32HotkeyApi.User32.class) as Win32HotkeyApi.User32);
      } catch (var4: java.lang.Throwable) {
         `$this$user32_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$user32_delegate_u24lambda_u240_u240`)) null else `$this$user32_delegate_u24lambda_u240_u240`) as Win32HotkeyApi.User32;
   }

   @JvmStatic
   fun `kernel_delegate$lambda$0`(`this$0`: Win32HotkeyApi): Win32HotkeyApi.Kernel32 {
      var `$this$kernel_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(
            Native.load("kernel32", Win32HotkeyApi.Kernel32.class) as Win32HotkeyApi.Kernel32
         );
      } catch (var4: java.lang.Throwable) {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$kernel_delegate_u24lambda_u240_u240`)) null else `$this$kernel_delegate_u24lambda_u240_u240`) as Win32HotkeyApi.Kernel32;
   }

   @JvmStatic
   fun `start$lambda$0`(
      `this$0`: Win32HotkeyApi, `$listener`: HotkeyApi.Listener, `$u`: Win32HotkeyApi.User32, `$k`: Win32HotkeyApi.Kernel32, `$ready`: CountDownLatch
   ) {
      `this$0`.loop(`$listener`, `$u`, `$k`, `$ready`);
   }

   public companion object {
      private const val WM_USER: Int
      private const val WM_HOTKEY: Int
      private const val WM_APP_APPLY: Int
      private const val WM_APP_QUIT: Int
      private const val PM_NOREMOVE: Int
   }

   private interface Kernel32 : Library {
      public abstract fun GetCurrentThreadId(): Int {
      }
   }

   private interface User32 : Library {
      @Throws(com/sun/jna/LastErrorException::class)
      public abstract fun RegisterHotKey(hWnd: Pointer?, id: Int, fsModifiers: Int, vk: Int): Boolean {
      }

      @Throws(com/sun/jna/LastErrorException::class)
      public abstract fun UnregisterHotKey(hWnd: Pointer?, id: Int): Boolean {
      }

      public abstract fun GetMessageW(msg: Pointer, hWnd: Pointer?, min: Int, max: Int): Int {
      }

      public abstract fun PeekMessageW(msg: Pointer, hWnd: Pointer?, min: Int, max: Int, remove: Int): Boolean {
      }

      @Throws(com/sun/jna/LastErrorException::class)
      public abstract fun PostThreadMessageW(threadId: Int, msg: Int, wParam: Long, lParam: Long): Boolean {
      }
   }
}
