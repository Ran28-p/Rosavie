
package com.auralys.desktop

import java.util.ArrayList
import java.util.Arrays
import java.util.Random
import java.util.concurrent.TimeUnit
import javax.sound.sampled.AudioFormat
import javax.sound.sampled.SourceDataLine
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Intrinsics.Kotlin

private const val SR: Int = 44100

private fun tone(hz: Double, amp: Double, from: Long = 0L): (Long) -> Float {
   return DevGaplessTestKt::tone$lambda$0;
}

@JvmSynthetic
fun `tone$default`(var0: Double, var2: Double, var4: Long, var6: Int, var7: Any): Function1 {
   if ((var6 and 4) != 0) {
      var4 = 0L;
   }

   return tone(var0, var2, var4);
}

private fun asPcm(x: Float): Int {
   return (int)(Reverb.Companion.softLimit(x) * 32767.0F);
}

private fun pcmOf(bytes: ByteArray): Pair<IntArray, IntArray> {
   val n: Int = bytes.length / 4;
   val l: IntArray = new int[bytes.length / 4];
   val r: IntArray = new int[bytes.length / 4];

   for (int i = 0; i < n; i++) {
      l[i] = (short)(bytes[i * 4] and 255 or bytes[i * 4 + 1] shl 8);
      r[i] = (short)(bytes[i * 4 + 2] and 255 or bytes[i * 4 + 3] shl 8);
   }

   return TuplesKt.to(l, r);
}

private fun playQueue(
   first: SynthSource,
   second: SynthSource?,
   ev: Events,
   fx: Fx = new Fx(0.0F, 0.0F, false, false, 15, null),
   measuredA: Double? = null,
   measuredB: Double? = null,
   trimHead: Boolean = false,
   acceptNext: () -> Boolean = DevGaplessTestKt::playQueue$lambda$0,
   interfere: ((PcmSession) -> Unit)? = null,
   speedFactor: Double = 20.0
): Triple<ByteArray, PcmSession, PcmTrack?> {
   val line: FakeLine = new FakeLine(speedFactor);
   val var10000: PcmSource = first;
   val track: Byte = 10;
   val var14: ArrayList = new ArrayList(10);

   for (int var15 = 0; var15 < track; var15++) {
      var14.add(0.0F);
   }

   val session: PcmSession = new PcmSession(
      var10000, fx, 1.0, 1.0, var14, Events.callbacks$default(ev, "A", null, 2, null), measuredA, trimHead, DevGaplessTestKt::playQueue$lambda$2
   );
   var var37: PcmTrack = null;
   if (second != null) {
      var37 = session.newTrack$AuralysDesktop_app(second, Events.callbacks$default(ev, "B", null, 2, null), measuredB, trimHead);
      var37.setAccept(acceptNext);
      if (!session.offerNext$AuralysDesktop_app(var37)) {
         throw new IllegalStateException("Check failed.");
      }
   }

   session.start();
   if (interfere != null) {
      interfere.invoke(session);
   }

   ev.getEnded().await(60L, TimeUnit.SECONDS);
   session.join(5000L);
   return new Triple(line.bytes(), session, var37);
}

@JvmSynthetic
fun `playQueue$default`(
   var0: SynthSource,
   var1: SynthSource,
   var2: Events,
   var3: Fx,
   var4: java.lang.Double,
   var5: java.lang.Double,
   var6: Boolean,
   var7: Function0,
   var8: Function1,
   var9: Double,
   var11: Int,
   var12: Any
): Triple {
   if ((var11 and 8) != 0) {
      var3 = new Fx(0.0F, 0.0F, false, false, 15, null);
   }

   if ((var11 and 16) != 0) {
      var4 = null;
   }

   if ((var11 and 32) != 0) {
      var5 = null;
   }

   if ((var11 and 64) != 0) {
      var6 = false;
   }

   if ((var11 and 128) != 0) {
      var7 = DevGaplessTestKt::playQueue$lambda$0;
   }

   if ((var11 and 256) != 0) {
      var8 = null;
   }

   if ((var11 and 512) != 0) {
      var9 = 20.0;
   }

   return playQueue(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
}

public fun gaplessTest() {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.UnsupportedOperationException
   //   at java.base/java.lang.Thread.stop(Thread.java:1667)
   //   at org.jetbrains.java.decompiler.main.rels.ClassWrapper.killThread(ClassWrapper.java:216)
   //   at org.jetbrains.java.decompiler.main.rels.ClassWrapper.init(ClassWrapper.java:101)
   //   at org.jetbrains.java.decompiler.main.ClassesProcessor.initWrappers(ClassesProcessor.java:558)
   //   at org.jetbrains.java.decompiler.main.ClassesProcessor.processClass(ClassesProcessor.java:453)
   //   at org.jetbrains.java.decompiler.main.Fernflower.processClass(Fernflower.java:188)
   //   at org.jetbrains.java.decompiler.struct.ContextUnit.lambda$save$2(ContextUnit.java:171)
   //
   // Bytecode:
   // 0000: ldc "auralys.data"
   // 0002: new java/io/File
   // 0005: dup
   // 0006: ldc "java.io.tmpdir"
   // 0008: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 000b: invokestatic java/lang/System.nanoTime ()J
   // 000e: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "auralys-gapless-\u0001" ]
   // 0013: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 0016: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 0019: invokestatic java/lang/System.setProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 001c: pop
   // 001d: ldc_w "=== Auralys gapless test (synthetic songs through the real PcmSession on a fake sound card) ==="
   // 0020: astore 0
   // 0021: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 0024: aload 0
   // 0025: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 0028: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 002b: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$0 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 0030: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 0033: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 0036: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 0039: new com/auralys/desktop/Checks2
   // 003c: dup
   // 003d: invokespecial com/auralys/desktop/Checks2.<init> ()V
   // 0040: astore 0
   // 0041: new com/auralys/desktop/LoudnessEngine
   // 0044: dup
   // 0045: ldc_w 44100
   // 0048: dconst_0
   // 0049: dconst_0
   // 004a: dconst_0
   // 004b: bipush 14
   // 004d: aconst_null
   // 004e: invokespecial com/auralys/desktop/LoudnessEngine.<init> (IDDDILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0051: invokevirtual com/auralys/desktop/LoudnessEngine.getLookaheadFrames ()I
   // 0054: istore 1
   // 0055: bipush 0
   // 0056: istore 2
   // 0057: new com/auralys/desktop/SynthSource
   // 005a: dup
   // 005b: ldc_w 44100
   // 005e: ldc2_w 88557
   // 0061: ldc2_w 440.0
   // 0064: ldc2_w 0.5
   // 0067: lconst_0
   // 0068: bipush 4
   // 0069: aconst_null
   // 006a: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 006d: ldc2_w 330.0
   // 0070: ldc2_w 0.4
   // 0073: lconst_0
   // 0074: bipush 4
   // 0075: aconst_null
   // 0076: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0079: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 007c: astore 3
   // 007d: new com/auralys/desktop/SynthSource
   // 0080: dup
   // 0081: ldc_w 44100
   // 0084: ldc2_w 89111
   // 0087: ldc2_w 660.0
   // 008a: ldc2_w 0.4
   // 008d: lconst_0
   // 008e: bipush 4
   // 008f: aconst_null
   // 0090: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0093: ldc2_w 550.0
   // 0096: ldc2_w 0.3
   // 0099: lconst_0
   // 009a: bipush 4
   // 009b: aconst_null
   // 009c: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 009f: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 00a2: astore 4
   // 00a4: new com/auralys/desktop/Events
   // 00a7: dup
   // 00a8: invokespecial com/auralys/desktop/Events.<init> ()V
   // 00ab: astore 5
   // 00ad: aload 3
   // 00ae: aload 4
   // 00b0: aload 5
   // 00b2: aconst_null
   // 00b3: aconst_null
   // 00b4: aconst_null
   // 00b5: bipush 0
   // 00b6: aconst_null
   // 00b7: aconst_null
   // 00b8: dconst_0
   // 00b9: sipush 1016
   // 00bc: aconst_null
   // 00bd: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 00c0: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 00c3: checkcast [B
   // 00c6: astore 6
   // 00c8: aload 6
   // 00ca: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 00cd: astore 7
   // 00cf: aload 7
   // 00d1: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 00d4: checkcast [I
   // 00d7: astore 8
   // 00d9: aload 7
   // 00db: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 00de: checkcast [I
   // 00e1: astore 9
   // 00e3: aload 3
   // 00e4: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 00e7: aload 4
   // 00e9: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 00ec: ladd
   // 00ed: lstore 10
   // 00ef: ldc2_w 440.0
   // 00f2: ldc2_w 0.5
   // 00f5: lconst_0
   // 00f6: bipush 4
   // 00f7: aconst_null
   // 00f8: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 00fb: astore 12
   // 00fd: ldc2_w 330.0
   // 0100: ldc2_w 0.4
   // 0103: lconst_0
   // 0104: bipush 4
   // 0105: aconst_null
   // 0106: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0109: astore 13
   // 010b: ldc2_w 660.0
   // 010e: ldc2_w 0.4
   // 0111: lconst_0
   // 0112: bipush 4
   // 0113: aconst_null
   // 0114: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0117: astore 14
   // 0119: ldc2_w 550.0
   // 011c: ldc2_w 0.3
   // 011f: lconst_0
   // 0120: bipush 4
   // 0121: aconst_null
   // 0122: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0125: astore 15
   // 0127: bipush 0
   // 0128: istore 16
   // 012a: ldc2_w -1
   // 012d: lstore 17
   // 012f: lconst_0
   // 0130: lstore 19
   // 0132: lload 19
   // 0134: lload 10
   // 0136: lcmp
   // 0137: ifge 01ee
   // 013a: lload 19
   // 013c: aload 3
   // 013d: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 0140: lcmp
   // 0141: ifge 0159
   // 0144: aload 12
   // 0146: lload 19
   // 0148: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 014b: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0150: checkcast java/lang/Number
   // 0153: invokevirtual java/lang/Number.floatValue ()F
   // 0156: goto 0170
   // 0159: aload 14
   // 015b: lload 19
   // 015d: aload 3
   // 015e: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 0161: lsub
   // 0162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 0165: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 016a: checkcast java/lang/Number
   // 016d: invokevirtual java/lang/Number.floatValue ()F
   // 0170: invokestatic com/auralys/desktop/DevGaplessTestKt.asPcm (F)I
   // 0173: istore 21
   // 0175: lload 19
   // 0177: aload 3
   // 0178: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 017b: lcmp
   // 017c: ifge 0194
   // 017f: aload 13
   // 0181: lload 19
   // 0183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 0186: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 018b: checkcast java/lang/Number
   // 018e: invokevirtual java/lang/Number.floatValue ()F
   // 0191: goto 01ab
   // 0194: aload 15
   // 0196: lload 19
   // 0198: aload 3
   // 0199: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 019c: lsub
   // 019d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 01a0: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 01a5: checkcast java/lang/Number
   // 01a8: invokevirtual java/lang/Number.floatValue ()F
   // 01ab: invokestatic com/auralys/desktop/DevGaplessTestKt.asPcm (F)I
   // 01ae: istore 22
   // 01b0: lload 19
   // 01b2: iload 1
   // 01b3: i2l
   // 01b4: ladd
   // 01b5: l2i
   // 01b6: istore 23
   // 01b8: iload 23
   // 01ba: aload 8
   // 01bc: arraylength
   // 01bd: if_icmpge 01d4
   // 01c0: aload 8
   // 01c2: iload 23
   // 01c4: iaload
   // 01c5: iload 21
   // 01c7: if_icmpne 01d4
   // 01ca: aload 9
   // 01cc: iload 23
   // 01ce: iaload
   // 01cf: iload 22
   // 01d1: if_icmpeq 01e5
   // 01d4: iload 16
   // 01d6: iinc 16 1
   // 01d9: pop
   // 01da: lload 17
   // 01dc: lconst_0
   // 01dd: lcmp
   // 01de: ifge 01e5
   // 01e1: lload 19
   // 01e3: lstore 17
   // 01e5: lload 19
   // 01e7: lconst_1
   // 01e8: ladd
   // 01e9: lstore 19
   // 01eb: goto 0132
   // 01ee: aload 0
   // 01ef: ldc_w "join: every sample equals the reference (no gap, no click, no repeat)"
   // 01f2: iload 16
   // 01f4: ifne 01fb
   // 01f7: bipush 1
   // 01f8: goto 01fc
   // 01fb: bipush 0
   // 01fc: iload 16
   // 01fe: lload 17
   // 0200: aload 8
   // 0202: arraylength
   // 0203: lload 10
   // 0205: iload 1
   // 0206: i2l
   // 0207: ladd
   // 0208: invokedynamic makeConcatWithConstants (IJIJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "mismatches \u0001 first at \u0001, out \u0001 expected \u0001" ]
   // 020d: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0210: aload 0
   // 0211: ldc_w "join: total length = both songs + 5 ms limiter delay"
   // 0214: aload 8
   // 0216: arraylength
   // 0217: i2l
   // 0218: lload 10
   // 021a: iload 1
   // 021b: i2l
   // 021c: ladd
   // 021d: lcmp
   // 021e: ifne 0225
   // 0221: bipush 1
   // 0222: goto 0226
   // 0225: bipush 0
   // 0226: aload 8
   // 0228: arraylength
   // 0229: lload 10
   // 022b: iload 1
   // 022c: i2l
   // 022d: ladd
   // 022e: invokedynamic makeConcatWithConstants (IJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "out \u0001 expected \u0001" ]
   // 0233: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0236: aload 0
   // 0237: ldc_w "join: onReady once, onStart once (with B), onEnd once, no error"
   // 023a: aload 5
   // 023c: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 023f: dup
   // 0240: ldc_w "<get-log>(...)"
   // 0243: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0246: checkcast java/lang/Iterable
   // 0249: astore 24
   // 024b: astore 25
   // 024d: astore 26
   // 024f: bipush 0
   // 0250: istore 27
   // 0252: aload 24
   // 0254: instanceof java/util/Collection
   // 0257: ifeq 026b
   // 025a: aload 24
   // 025c: checkcast java/util/Collection
   // 025f: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0264: ifeq 026b
   // 0267: bipush 0
   // 0268: goto 02af
   // 026b: bipush 0
   // 026c: istore 21
   // 026e: aload 24
   // 0270: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0275: astore 22
   // 0277: aload 22
   // 0279: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 027e: ifeq 02ad
   // 0281: aload 22
   // 0283: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0288: astore 23
   // 028a: aload 23
   // 028c: checkcast java/lang/String
   // 028f: astore 28
   // 0291: bipush 0
   // 0292: istore 29
   // 0294: aload 28
   // 0296: ldc_w "A:ready"
   // 0299: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 029c: ifeq 0277
   // 029f: iinc 21 1
   // 02a2: iload 21
   // 02a4: ifge 0277
   // 02a7: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 02aa: goto 0277
   // 02ad: iload 21
   // 02af: istore 30
   // 02b1: aload 26
   // 02b3: aload 25
   // 02b5: iload 30
   // 02b7: bipush 1
   // 02b8: if_icmpne 035c
   // 02bb: aload 5
   // 02bd: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 02c0: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 02c3: bipush 1
   // 02c4: if_icmpne 035c
   // 02c7: aload 5
   // 02c9: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 02cc: dup
   // 02cd: ldc_w "<get-log>(...)"
   // 02d0: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 02d3: checkcast java/lang/Iterable
   // 02d6: astore 24
   // 02d8: astore 25
   // 02da: astore 26
   // 02dc: bipush 0
   // 02dd: istore 27
   // 02df: aload 24
   // 02e1: instanceof java/util/Collection
   // 02e4: ifeq 02f8
   // 02e7: aload 24
   // 02e9: checkcast java/util/Collection
   // 02ec: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 02f1: ifeq 02f8
   // 02f4: bipush 0
   // 02f5: goto 0336
   // 02f8: aload 24
   // 02fa: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 02ff: astore 21
   // 0301: aload 21
   // 0303: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0308: ifeq 0335
   // 030b: aload 21
   // 030d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0312: astore 22
   // 0314: aload 22
   // 0316: checkcast java/lang/String
   // 0319: astore 23
   // 031b: bipush 0
   // 031c: istore 28
   // 031e: aload 23
   // 0320: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 0323: aload 23
   // 0325: ldc_w "B:start"
   // 0328: bipush 0
   // 0329: bipush 2
   // 032a: aconst_null
   // 032b: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 032e: ifeq 0301
   // 0331: bipush 1
   // 0332: goto 0336
   // 0335: bipush 0
   // 0336: istore 30
   // 0338: aload 26
   // 033a: aload 25
   // 033c: iload 30
   // 033e: ifeq 035c
   // 0341: aload 5
   // 0343: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 0346: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 0349: bipush 1
   // 034a: if_icmpne 035c
   // 034d: aload 5
   // 034f: invokevirtual com/auralys/desktop/Events.getErrors ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 0352: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 0355: ifne 035c
   // 0358: bipush 1
   // 0359: goto 035d
   // 035c: bipush 0
   // 035d: aload 5
   // 035f: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 0362: dup
   // 0363: ldc_w "<get-log>(...)"
   // 0366: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0369: checkcast java/lang/Iterable
   // 036c: astore 24
   // 036e: istore 30
   // 0370: astore 25
   // 0372: astore 26
   // 0374: bipush 0
   // 0375: istore 27
   // 0377: aload 24
   // 0379: astore 21
   // 037b: new java/util/ArrayList
   // 037e: dup
   // 037f: invokespecial java/util/ArrayList.<init> ()V
   // 0382: checkcast java/util/Collection
   // 0385: astore 22
   // 0387: bipush 0
   // 0388: istore 23
   // 038a: aload 21
   // 038c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0391: astore 28
   // 0393: aload 28
   // 0395: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 039a: ifeq 03d8
   // 039d: aload 28
   // 039f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 03a4: astore 29
   // 03a6: aload 29
   // 03a8: checkcast java/lang/String
   // 03ab: astore 31
   // 03ad: bipush 0
   // 03ae: istore 32
   // 03b0: aload 31
   // 03b2: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 03b5: aload 31
   // 03b7: ldc_w ":time"
   // 03ba: bipush 0
   // 03bb: bipush 2
   // 03bc: aconst_null
   // 03bd: invokestatic kotlin/text/StringsKt.endsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 03c0: ifne 03c7
   // 03c3: bipush 1
   // 03c4: goto 03c8
   // 03c7: bipush 0
   // 03c8: ifeq 0393
   // 03cb: aload 22
   // 03cd: aload 29
   // 03cf: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 03d4: pop
   // 03d5: goto 0393
   // 03d8: aload 22
   // 03da: checkcast java/util/List
   // 03dd: nop
   // 03de: astore 33
   // 03e0: aload 26
   // 03e2: aload 25
   // 03e4: iload 30
   // 03e6: aload 33
   // 03e8: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
   // 03eb: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 03ee: aload 0
   // 03ef: ldc_w "join: the end belongs to B (the second song's callbacks)"
   // 03f2: aload 5
   // 03f4: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 03f7: ldc_w "B:end"
   // 03fa: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 03ff: ifeq 0416
   // 0402: aload 5
   // 0404: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 0407: ldc_w "A:end"
   // 040a: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 040f: ifne 0416
   // 0412: bipush 1
   // 0413: goto 0417
   // 0416: bipush 0
   // 0417: aconst_null
   // 0418: bipush 4
   // 0419: aconst_null
   // 041a: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 041d: aload 5
   // 041f: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 0422: dup
   // 0423: ldc_w "<get-log>(...)"
   // 0426: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0429: astore 27
   // 042b: bipush 0
   // 042c: istore 21
   // 042e: bipush 0
   // 042f: istore 22
   // 0431: aload 27
   // 0433: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 0438: astore 23
   // 043a: aload 23
   // 043c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0441: ifeq 0475
   // 0444: aload 23
   // 0446: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 044b: astore 28
   // 044d: aload 28
   // 044f: checkcast java/lang/String
   // 0452: astore 29
   // 0454: bipush 0
   // 0455: istore 31
   // 0457: aload 29
   // 0459: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 045c: aload 29
   // 045e: ldc_w "B:start"
   // 0461: bipush 0
   // 0462: bipush 2
   // 0463: aconst_null
   // 0464: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 0467: ifeq 046f
   // 046a: iload 22
   // 046c: goto 0476
   // 046f: iinc 22 1
   // 0472: goto 043a
   // 0475: bipush -1
   // 0476: istore 24
   // 0478: aload 0
   // 0479: ldc_w "join: no report for A after B started, none for B before"
   // 047c: aload 5
   // 047e: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 0481: dup
   // 0482: ldc_w "<get-log>(...)"
   // 0485: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0488: checkcast java/lang/Iterable
   // 048b: iload 24
   // 048d: invokestatic kotlin/collections/CollectionsKt.drop (Ljava/lang/Iterable;I)Ljava/util/List;
   // 0490: checkcast java/lang/Iterable
   // 0493: astore 27
   // 0495: astore 25
   // 0497: astore 26
   // 0499: bipush 0
   // 049a: istore 21
   // 049c: aload 27
   // 049e: instanceof java/util/Collection
   // 04a1: ifeq 04b5
   // 04a4: aload 27
   // 04a6: checkcast java/util/Collection
   // 04a9: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 04ae: ifeq 04b5
   // 04b1: bipush 1
   // 04b2: goto 04eb
   // 04b5: aload 27
   // 04b7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 04bc: astore 22
   // 04be: aload 22
   // 04c0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 04c5: ifeq 04ea
   // 04c8: aload 22
   // 04ca: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 04cf: astore 23
   // 04d1: aload 23
   // 04d3: checkcast java/lang/String
   // 04d6: astore 28
   // 04d8: bipush 0
   // 04d9: istore 29
   // 04db: aload 28
   // 04dd: ldc_w "A:time"
   // 04e0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 04e3: ifeq 04be
   // 04e6: bipush 0
   // 04e7: goto 04eb
   // 04ea: bipush 1
   // 04eb: istore 30
   // 04ed: aload 26
   // 04ef: aload 25
   // 04f1: iload 30
   // 04f3: ifeq 0574
   // 04f6: aload 5
   // 04f8: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 04fb: dup
   // 04fc: ldc_w "<get-log>(...)"
   // 04ff: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0502: checkcast java/lang/Iterable
   // 0505: iload 24
   // 0507: invokestatic kotlin/collections/CollectionsKt.take (Ljava/lang/Iterable;I)Ljava/util/List;
   // 050a: checkcast java/lang/Iterable
   // 050d: astore 27
   // 050f: astore 25
   // 0511: astore 26
   // 0513: bipush 0
   // 0514: istore 21
   // 0516: aload 27
   // 0518: instanceof java/util/Collection
   // 051b: ifeq 052f
   // 051e: aload 27
   // 0520: checkcast java/util/Collection
   // 0523: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0528: ifeq 052f
   // 052b: bipush 1
   // 052c: goto 0565
   // 052f: aload 27
   // 0531: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0536: astore 22
   // 0538: aload 22
   // 053a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 053f: ifeq 0564
   // 0542: aload 22
   // 0544: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0549: astore 23
   // 054b: aload 23
   // 054d: checkcast java/lang/String
   // 0550: astore 28
   // 0552: bipush 0
   // 0553: istore 29
   // 0555: aload 28
   // 0557: ldc_w "B:time"
   // 055a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 055d: ifeq 0538
   // 0560: bipush 0
   // 0561: goto 0565
   // 0564: bipush 1
   // 0565: istore 30
   // 0567: aload 26
   // 0569: aload 25
   // 056b: iload 30
   // 056d: ifeq 0574
   // 0570: bipush 1
   // 0571: goto 0575
   // 0574: bipush 0
   // 0575: aconst_null
   // 0576: bipush 4
   // 0577: aconst_null
   // 0578: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 057b: nop
   // 057c: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 057f: pop
   // 0580: bipush 0
   // 0581: istore 2
   // 0582: new com/auralys/desktop/SynthSource
   // 0585: dup
   // 0586: ldc_w 44100
   // 0589: ldc2_w 44200
   // 058c: ldc2_w 440.0
   // 058f: ldc2_w 0.5
   // 0592: lconst_0
   // 0593: bipush 4
   // 0594: aconst_null
   // 0595: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0598: aconst_null
   // 0599: bipush 8
   // 059b: aconst_null
   // 059c: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 059f: astore 3
   // 05a0: new com/auralys/desktop/SynthSource
   // 05a3: dup
   // 05a4: ldc_w 44100
   // 05a7: ldc2_w 44100
   // 05aa: ldc2_w 660.0
   // 05ad: ldc2_w 0.4
   // 05b0: lconst_0
   // 05b1: bipush 4
   // 05b2: aconst_null
   // 05b3: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 05b6: aconst_null
   // 05b7: bipush 8
   // 05b9: aconst_null
   // 05ba: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 05bd: astore 4
   // 05bf: new com/auralys/desktop/Events
   // 05c2: dup
   // 05c3: invokespecial com/auralys/desktop/Events.<init> ()V
   // 05c6: astore 5
   // 05c8: aload 3
   // 05c9: aload 4
   // 05cb: aload 5
   // 05cd: aconst_null
   // 05ce: aconst_null
   // 05cf: aconst_null
   // 05d0: bipush 0
   // 05d1: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$2$0 ()Z, ()Ljava/lang/Boolean; ]
   // 05d6: aconst_null
   // 05d7: dconst_0
   // 05d8: sipush 888
   // 05db: aconst_null
   // 05dc: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 05df: astore 6
   // 05e1: aload 6
   // 05e3: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 05e6: checkcast [B
   // 05e9: astore 7
   // 05eb: aload 6
   // 05ed: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
   // 05f0: checkcast com/auralys/desktop/PcmTrack
   // 05f3: astore 8
   // 05f5: aload 0
   // 05f6: ldc_w "refused: the first song ends the usual way (onEnd of A), B never starts and is closed"
   // 05f9: aload 5
   // 05fb: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 05fe: ldc_w "A:end"
   // 0601: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 0606: ifeq 0650
   // 0609: aload 5
   // 060b: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 060e: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 0611: ifne 0650
   // 0614: aload 4
   // 0616: invokevirtual com/auralys/desktop/SynthSource.getClosed ()Z
   // 0619: ifeq 0650
   // 061c: aload 8
   // 061e: dup
   // 061f: ifnull 0631
   // 0622: invokevirtual com/auralys/desktop/PcmTrack.getClosed ()Z
   // 0625: bipush 1
   // 0626: if_icmpne 062d
   // 0629: bipush 1
   // 062a: goto 0633
   // 062d: bipush 0
   // 062e: goto 0633
   // 0631: pop
   // 0632: bipush 0
   // 0633: ifeq 0650
   // 0636: aload 7
   // 0638: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 063b: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
   // 063e: checkcast [I
   // 0641: arraylength
   // 0642: aload 3
   // 0643: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 0646: l2i
   // 0647: iload 1
   // 0648: iadd
   // 0649: if_icmpne 0650
   // 064c: bipush 1
   // 064d: goto 0651
   // 0650: bipush 0
   // 0651: aconst_null
   // 0652: bipush 4
   // 0653: aconst_null
   // 0654: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0657: nop
   // 0658: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 065b: pop
   // 065c: bipush 0
   // 065d: istore 2
   // 065e: new com/auralys/desktop/SynthSource
   // 0661: dup
   // 0662: ldc_w 44100
   // 0665: ldc2_w 44200
   // 0668: ldc2_w 440.0
   // 066b: ldc2_w 0.5
   // 066e: lconst_0
   // 066f: bipush 4
   // 0670: aconst_null
   // 0671: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0674: aconst_null
   // 0675: bipush 8
   // 0677: aconst_null
   // 0678: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 067b: astore 3
   // 067c: new com/auralys/desktop/Events
   // 067f: dup
   // 0680: invokespecial com/auralys/desktop/Events.<init> ()V
   // 0683: astore 4
   // 0685: aload 3
   // 0686: aconst_null
   // 0687: aload 4
   // 0689: aconst_null
   // 068a: aconst_null
   // 068b: aconst_null
   // 068c: bipush 0
   // 068d: aconst_null
   // 068e: aconst_null
   // 068f: dconst_0
   // 0690: sipush 1016
   // 0693: aconst_null
   // 0694: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 0697: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 069a: checkcast [B
   // 069d: astore 5
   // 069f: aload 0
   // 06a0: ldc_w "no next song: plain end, length = song + 5 ms"
   // 06a3: aload 4
   // 06a5: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 06a8: ldc_w "A:end"
   // 06ab: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 06b0: ifeq 06cd
   // 06b3: aload 5
   // 06b5: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 06b8: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
   // 06bb: checkcast [I
   // 06be: arraylength
   // 06bf: aload 3
   // 06c0: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 06c3: l2i
   // 06c4: iload 1
   // 06c5: iadd
   // 06c6: if_icmpne 06cd
   // 06c9: bipush 1
   // 06ca: goto 06ce
   // 06cd: bipush 0
   // 06ce: aconst_null
   // 06cf: bipush 4
   // 06d0: aconst_null
   // 06d1: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 06d4: new com/auralys/desktop/SynthSource
   // 06d7: dup
   // 06d8: ldc_w 48000
   // 06db: ldc2_w 48000
   // 06de: ldc2_w 440.0
   // 06e1: ldc2_w 0.5
   // 06e4: lconst_0
   // 06e5: bipush 4
   // 06e6: aconst_null
   // 06e7: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 06ea: aconst_null
   // 06eb: bipush 8
   // 06ed: aconst_null
   // 06ee: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 06f1: checkcast com/auralys/desktop/PcmSource
   // 06f4: new com/auralys/desktop/Fx
   // 06f7: dup
   // 06f8: fconst_0
   // 06f9: fconst_0
   // 06fa: bipush 0
   // 06fb: bipush 0
   // 06fc: bipush 15
   // 06fe: aconst_null
   // 06ff: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0702: dconst_1
   // 0703: dconst_1
   // 0704: bipush 10
   // 0706: istore 6
   // 0708: dstore 7
   // 070a: dstore 9
   // 070c: astore 11
   // 070e: astore 12
   // 0710: new java/util/ArrayList
   // 0713: dup
   // 0714: iload 6
   // 0716: invokespecial java/util/ArrayList.<init> (I)V
   // 0719: astore 15
   // 071b: bipush 0
   // 071c: istore 16
   // 071e: iload 16
   // 0720: iload 6
   // 0722: if_icmpge 0745
   // 0725: iload 16
   // 0727: istore 17
   // 0729: aload 15
   // 072b: iload 17
   // 072d: istore 18
   // 072f: astore 19
   // 0731: bipush 0
   // 0732: istore 20
   // 0734: fconst_0
   // 0735: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 0738: aload 19
   // 073a: swap
   // 073b: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 073e: pop
   // 073f: iinc 16 1
   // 0742: goto 071e
   // 0745: aload 15
   // 0747: checkcast java/util/List
   // 074a: astore 19
   // 074c: aload 12
   // 074e: aload 11
   // 0750: dload 9
   // 0752: dload 7
   // 0754: aload 19
   // 0756: new com/auralys/desktop/Events
   // 0759: dup
   // 075a: invokespecial com/auralys/desktop/Events.<init> ()V
   // 075d: ldc_w "X"
   // 0760: aconst_null
   // 0761: bipush 2
   // 0762: aconst_null
   // 0763: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 0766: aconst_null
   // 0767: bipush 0
   // 0768: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$3$1 (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine;, (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine; ]
   // 076d: sipush 192
   // 0770: aconst_null
   // 0771: astore 54
   // 0773: istore 55
   // 0775: astore 56
   // 0777: istore 57
   // 0779: astore 58
   // 077b: astore 59
   // 077d: astore 60
   // 077f: dstore 61
   // 0781: dstore 63
   // 0783: astore 65
   // 0785: astore 66
   // 0787: new com/auralys/desktop/PcmSession
   // 078a: dup
   // 078b: aload 66
   // 078d: aload 65
   // 078f: dload 63
   // 0791: dload 61
   // 0793: aload 60
   // 0795: aload 59
   // 0797: aload 58
   // 0799: iload 57
   // 079b: aload 56
   // 079d: iload 55
   // 079f: aload 54
   // 07a1: invokespecial com/auralys/desktop/PcmSession.<init> (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Fx;DDLjava/util/List;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;ZLkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 07a4: astore 21
   // 07a6: aload 21
   // 07a8: new com/auralys/desktop/SynthSource
   // 07ab: dup
   // 07ac: ldc_w 44100
   // 07af: ldc2_w 44100
   // 07b2: ldc2_w 440.0
   // 07b5: ldc2_w 0.5
   // 07b8: lconst_0
   // 07b9: bipush 4
   // 07ba: aconst_null
   // 07bb: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 07be: aconst_null
   // 07bf: bipush 8
   // 07c1: aconst_null
   // 07c2: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 07c5: checkcast com/auralys/desktop/PcmSource
   // 07c8: new com/auralys/desktop/Events
   // 07cb: dup
   // 07cc: invokespecial com/auralys/desktop/Events.<init> ()V
   // 07cf: ldc_w "Y"
   // 07d2: aconst_null
   // 07d3: bipush 2
   // 07d4: aconst_null
   // 07d5: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 07d8: aconst_null
   // 07d9: bipush 0
   // 07da: invokevirtual com/auralys/desktop/PcmSession.newTrack$AuralysDesktop_app (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;Z)Lcom/auralys/desktop/PcmTrack;
   // 07dd: astore 6
   // 07df: aload 0
   // 07e0: ldc_w "a song with another sample rate cannot be joined"
   // 07e3: aload 21
   // 07e5: aload 6
   // 07e7: invokevirtual com/auralys/desktop/PcmSession.offerNext$AuralysDesktop_app (Lcom/auralys/desktop/PcmTrack;)Z
   // 07ea: ifne 07f1
   // 07ed: bipush 1
   // 07ee: goto 07f2
   // 07f1: bipush 0
   // 07f2: aconst_null
   // 07f3: bipush 4
   // 07f4: aconst_null
   // 07f5: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 07f8: aload 6
   // 07fa: invokevirtual com/auralys/desktop/PcmTrack.close ()V
   // 07fd: aload 21
   // 07ff: invokevirtual com/auralys/desktop/PcmSession.shutdown ()V
   // 0802: nop
   // 0803: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0806: pop
   // 0807: bipush 3
   // 0808: anewarray 89
   // 080b: astore 3
   // 080c: aload 3
   // 080d: bipush 0
   // 080e: ldc_w 1.25
   // 0811: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 0814: aastore
   // 0815: aload 3
   // 0816: bipush 1
   // 0817: ldc_w 0.85
   // 081a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 081d: aastore
   // 081e: aload 3
   // 081f: bipush 2
   // 0820: ldc_w 1.4
   // 0823: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 0826: aastore
   // 0827: aload 3
   // 0828: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 082b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 0830: astore 2
   // 0831: aload 2
   // 0832: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0837: ifeq 09de
   // 083a: aload 2
   // 083b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0840: checkcast java/lang/Number
   // 0843: invokevirtual java/lang/Number.floatValue ()F
   // 0846: fstore 3
   // 0847: new com/auralys/desktop/SynthSource
   // 084a: dup
   // 084b: ldc_w 44100
   // 084e: ldc2_w 88200
   // 0851: ldc2_w 440.0
   // 0854: ldc2_w 0.5
   // 0857: lconst_0
   // 0858: bipush 4
   // 0859: aconst_null
   // 085a: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 085d: aconst_null
   // 085e: bipush 8
   // 0860: aconst_null
   // 0861: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0864: astore 4
   // 0866: new com/auralys/desktop/SynthSource
   // 0869: dup
   // 086a: ldc_w 44100
   // 086d: ldc2_w 88200
   // 0870: ldc2_w 440.0
   // 0873: ldc2_w 0.5
   // 0876: ldc2_w 88200
   // 0879: invokestatic com/auralys/desktop/DevGaplessTestKt.tone (DDJ)Lkotlin/jvm/functions/Function1;
   // 087c: aconst_null
   // 087d: bipush 8
   // 087f: aconst_null
   // 0880: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0883: astore 5
   // 0885: new com/auralys/desktop/Events
   // 0888: dup
   // 0889: invokespecial com/auralys/desktop/Events.<init> ()V
   // 088c: astore 6
   // 088e: aload 4
   // 0890: aload 5
   // 0892: aload 6
   // 0894: new com/auralys/desktop/Fx
   // 0897: dup
   // 0898: fload 3
   // 0899: fconst_0
   // 089a: bipush 0
   // 089b: bipush 0
   // 089c: bipush 14
   // 089e: aconst_null
   // 089f: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 08a2: aconst_null
   // 08a3: aconst_null
   // 08a4: bipush 0
   // 08a5: aconst_null
   // 08a6: aconst_null
   // 08a7: dconst_0
   // 08a8: sipush 1008
   // 08ab: aconst_null
   // 08ac: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 08af: astore 7
   // 08b1: aload 7
   // 08b3: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 08b6: checkcast [B
   // 08b9: astore 8
   // 08bb: aload 8
   // 08bd: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 08c0: astore 9
   // 08c2: aload 9
   // 08c4: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 08c7: checkcast [I
   // 08ca: astore 10
   // 08cc: ldc2_w 176400.0
   // 08cf: fload 3
   // 08d0: f2d
   // 08d1: ddiv
   // 08d2: d2i
   // 08d3: iload 1
   // 08d4: iadd
   // 08d5: istore 11
   // 08d7: aload 0
   // 08d8: fload 3
   // 08d9: invokedynamic makeConcatWithConstants (F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "speed \u0001: length matches both songs at that speed" ]
   // 08de: aload 10
   // 08e0: arraylength
   // 08e1: iload 11
   // 08e3: isub
   // 08e4: invokestatic java/lang/Math.abs (I)I
   // 08e7: bipush 4
   // 08e8: if_icmpgt 08ef
   // 08eb: bipush 1
   // 08ec: goto 08f0
   // 08ef: bipush 0
   // 08f0: aload 10
   // 08f2: arraylength
   // 08f3: iload 11
   // 08f5: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "out \u0001 expected \u0001" ]
   // 08fa: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 08fd: bipush 1
   // 08fe: aload 10
   // 0900: arraylength
   // 0901: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 0904: checkcast java/lang/Iterable
   // 0907: astore 13
   // 0909: aload 13
   // 090b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0910: astore 14
   // 0912: aload 14
   // 0914: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0919: ifne 0924
   // 091c: new java/util/NoSuchElementException
   // 091f: dup
   // 0920: invokespecial java/util/NoSuchElementException.<init> ()V
   // 0923: athrow
   // 0924: aload 14
   // 0926: checkcast kotlin/collections/IntIterator
   // 0929: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 092c: istore 15
   // 092e: bipush 0
   // 092f: istore 16
   // 0931: aload 10
   // 0933: iload 15
   // 0935: iaload
   // 0936: aload 10
   // 0938: iload 15
   // 093a: bipush 1
   // 093b: isub
   // 093c: iaload
   // 093d: isub
   // 093e: invokestatic java/lang/Math.abs (I)I
   // 0941: nop
   // 0942: istore 15
   // 0944: aload 14
   // 0946: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 094b: ifeq 097c
   // 094e: aload 14
   // 0950: checkcast kotlin/collections/IntIterator
   // 0953: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 0956: istore 16
   // 0958: bipush 0
   // 0959: istore 17
   // 095b: aload 10
   // 095d: iload 16
   // 095f: iaload
   // 0960: aload 10
   // 0962: iload 16
   // 0964: bipush 1
   // 0965: isub
   // 0966: iaload
   // 0967: isub
   // 0968: invokestatic java/lang/Math.abs (I)I
   // 096b: nop
   // 096c: istore 16
   // 096e: iload 15
   // 0970: iload 16
   // 0972: if_icmpge 0944
   // 0975: iload 16
   // 0977: istore 15
   // 0979: goto 0944
   // 097c: iload 15
   // 097e: istore 12
   // 0980: ldc2_w 4.5293849251277775E7
   // 0983: fload 3
   // 0984: f2d
   // 0985: dmul
   // 0986: ldc_w 44100
   // 0989: i2d
   // 098a: ddiv
   // 098b: ldc2_w 1.1
   // 098e: dmul
   // 098f: d2i
   // 0990: istore 13
   // 0992: aload 0
   // 0993: fload 3
   // 0994: invokedynamic makeConcatWithConstants (F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "speed \u0001: no click at the join" ]
   // 0999: iload 12
   // 099b: iload 13
   // 099d: if_icmpgt 09a4
   // 09a0: bipush 1
   // 09a1: goto 09a5
   // 09a4: bipush 0
   // 09a5: iload 12
   // 09a7: iload 13
   // 09a9: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "max step \u0001 bound \u0001" ]
   // 09ae: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 09b1: aload 0
   // 09b2: fload 3
   // 09b3: invokedynamic makeConcatWithConstants (F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "speed \u0001: one start, one end" ]
   // 09b8: aload 6
   // 09ba: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 09bd: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 09c0: bipush 1
   // 09c1: if_icmpne 09d4
   // 09c4: aload 6
   // 09c6: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 09c9: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 09cc: bipush 1
   // 09cd: if_icmpne 09d4
   // 09d0: bipush 1
   // 09d1: goto 09d5
   // 09d4: bipush 0
   // 09d5: aconst_null
   // 09d6: bipush 4
   // 09d7: aconst_null
   // 09d8: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 09db: goto 0831
   // 09de: bipush 0
   // 09df: istore 2
   // 09e0: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 09e3: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$5$0 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 09e8: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 09eb: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 09ee: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 09f1: new com/auralys/desktop/SynthSource
   // 09f4: dup
   // 09f5: ldc_w 44100
   // 09f8: ldc2_w 88200
   // 09fb: ldc2_w 220.0
   // 09fe: ldc2_w 0.3
   // 0a01: lconst_0
   // 0a02: bipush 4
   // 0a03: aconst_null
   // 0a04: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 0a07: aconst_null
   // 0a08: bipush 8
   // 0a0a: aconst_null
   // 0a0b: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0a0e: astore 3
   // 0a0f: new com/auralys/desktop/SynthSource
   // 0a12: dup
   // 0a13: ldc_w 44100
   // 0a16: ldc2_w 88200
   // 0a19: ldc2_w 220.0
   // 0a1c: ldc2_w 0.3
   // 0a1f: ldc2_w 88200
   // 0a22: invokestatic com/auralys/desktop/DevGaplessTestKt.tone (DDJ)Lkotlin/jvm/functions/Function1;
   // 0a25: aconst_null
   // 0a26: bipush 8
   // 0a28: aconst_null
   // 0a29: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0a2c: astore 4
   // 0a2e: new com/auralys/desktop/Events
   // 0a31: dup
   // 0a32: invokespecial com/auralys/desktop/Events.<init> ()V
   // 0a35: astore 5
   // 0a37: aload 3
   // 0a38: aload 4
   // 0a3a: aload 5
   // 0a3c: aconst_null
   // 0a3d: ldc2_w -7.0
   // 0a40: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 0a43: ldc2_w -13.0
   // 0a46: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 0a49: bipush 0
   // 0a4a: aconst_null
   // 0a4b: aconst_null
   // 0a4c: dconst_0
   // 0a4d: sipush 968
   // 0a50: aconst_null
   // 0a51: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 0a54: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 0a57: checkcast [B
   // 0a5a: astore 6
   // 0a5c: aload 6
   // 0a5e: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 0a61: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 0a64: checkcast [I
   // 0a67: astore 7
   // 0a69: bipush 1
   // 0a6a: aload 7
   // 0a6c: arraylength
   // 0a6d: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 0a70: checkcast java/lang/Iterable
   // 0a73: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0a78: astore 8
   // 0a7a: aload 8
   // 0a7c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0a81: ifne 0a8c
   // 0a84: new java/util/NoSuchElementException
   // 0a87: dup
   // 0a88: invokespecial java/util/NoSuchElementException.<init> ()V
   // 0a8b: athrow
   // 0a8c: aload 8
   // 0a8e: checkcast kotlin/collections/IntIterator
   // 0a91: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 0a94: istore 9
   // 0a96: bipush 0
   // 0a97: istore 10
   // 0a99: aload 7
   // 0a9b: iload 9
   // 0a9d: iaload
   // 0a9e: aload 7
   // 0aa0: iload 9
   // 0aa2: bipush 1
   // 0aa3: isub
   // 0aa4: iaload
   // 0aa5: isub
   // 0aa6: invokestatic java/lang/Math.abs (I)I
   // 0aa9: nop
   // 0aaa: istore 9
   // 0aac: aload 8
   // 0aae: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0ab3: ifeq 0ae4
   // 0ab6: aload 8
   // 0ab8: checkcast kotlin/collections/IntIterator
   // 0abb: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 0abe: istore 10
   // 0ac0: bipush 0
   // 0ac1: istore 11
   // 0ac3: aload 7
   // 0ac5: iload 10
   // 0ac7: iaload
   // 0ac8: aload 7
   // 0aca: iload 10
   // 0acc: bipush 1
   // 0acd: isub
   // 0ace: iaload
   // 0acf: isub
   // 0ad0: invokestatic java/lang/Math.abs (I)I
   // 0ad3: nop
   // 0ad4: istore 10
   // 0ad6: iload 9
   // 0ad8: iload 10
   // 0ada: if_icmpge 0aac
   // 0add: iload 10
   // 0adf: istore 9
   // 0ae1: goto 0aac
   // 0ae4: iload 9
   // 0ae6: istore 12
   // 0ae8: sipush 739
   // 0aeb: istore 13
   // 0aed: aload 7
   // 0aef: arraylength
   // 0af0: sipush 20000
   // 0af3: isub
   // 0af4: aload 7
   // 0af6: arraylength
   // 0af7: bipush 2
   // 0af8: iload 1
   // 0af9: imul
   // 0afa: isub
   // 0afb: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 0afe: checkcast java/lang/Iterable
   // 0b01: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0b06: astore 11
   // 0b08: aload 11
   // 0b0a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0b0f: ifne 0b1a
   // 0b12: new java/util/NoSuchElementException
   // 0b15: dup
   // 0b16: invokespecial java/util/NoSuchElementException.<init> ()V
   // 0b19: athrow
   // 0b1a: aload 11
   // 0b1c: checkcast kotlin/collections/IntIterator
   // 0b1f: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 0b22: istore 14
   // 0b24: bipush 0
   // 0b25: istore 15
   // 0b27: aload 7
   // 0b29: iload 14
   // 0b2b: iaload
   // 0b2c: invokestatic java/lang/Math.abs (I)I
   // 0b2f: nop
   // 0b30: istore 14
   // 0b32: aload 11
   // 0b34: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0b39: ifeq 0b62
   // 0b3c: aload 11
   // 0b3e: checkcast kotlin/collections/IntIterator
   // 0b41: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 0b44: istore 15
   // 0b46: bipush 0
   // 0b47: istore 16
   // 0b49: aload 7
   // 0b4b: iload 15
   // 0b4d: iaload
   // 0b4e: invokestatic java/lang/Math.abs (I)I
   // 0b51: nop
   // 0b52: istore 15
   // 0b54: iload 14
   // 0b56: iload 15
   // 0b58: if_icmpge 0b32
   // 0b5b: iload 15
   // 0b5d: istore 14
   // 0b5f: goto 0b32
   // 0b62: iload 14
   // 0b64: i2d
   // 0b65: ldc2_w 32767.0
   // 0b68: ddiv
   // 0b69: dstore 17
   // 0b6b: aload 0
   // 0b6c: ldc_w "gain: 0 dB then +6 dB across a join is a ramp (no step)"
   // 0b6f: iload 12
   // 0b71: iload 13
   // 0b73: if_icmpgt 0b7a
   // 0b76: bipush 1
   // 0b77: goto 0b7b
   // 0b7a: bipush 0
   // 0b7b: iload 12
   // 0b7d: iload 13
   // 0b7f: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "max step \u0001 bound \u0001" ]
   // 0b84: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0b87: aload 0
   // 0b88: ldc_w "gain: the second song really got +6 dB"
   // 0b8b: dload 17
   // 0b8d: ldc2_w 0.6
   // 0b90: dsub
   // 0b91: invokestatic java/lang/Math.abs (D)D
   // 0b94: ldc2_w 0.02
   // 0b97: dcmpg
   // 0b98: ifge 0b9f
   // 0b9b: bipush 1
   // 0b9c: goto 0ba0
   // 0b9f: bipush 0
   // 0ba0: dload 17
   // 0ba2: invokedynamic makeConcatWithConstants (D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "peak \u0001" ]
   // 0ba7: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0baa: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 0bad: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$5$3 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 0bb2: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 0bb5: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 0bb8: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 0bbb: nop
   // 0bbc: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0bbf: pop
   // 0bc0: bipush 0
   // 0bc1: istore 2
   // 0bc2: ldc2_w 52920
   // 0bc5: lstore 3
   // 0bc6: ldc2_w 396900
   // 0bc9: lstore 5
   // 0bcb: ldc2_w 79380
   // 0bce: lstore 7
   // 0bd0: lload 3
   // 0bd1: lload 5
   // 0bd3: lload 7
   // 0bd5: invokedynamic invoke (JJJ)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$6$0 (JJJ)Lcom/auralys/desktop/SynthSource;, ()Lcom/auralys/desktop/SynthSource; ]
   // 0bda: astore 9
   // 0bdc: aload 9
   // 0bde: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 0be3: checkcast com/auralys/desktop/SynthSource
   // 0be6: astore 10
   // 0be8: getstatic com/auralys/desktop/SilenceScan.INSTANCE Lcom/auralys/desktop/SilenceScan;
   // 0beb: aload 9
   // 0bed: invokevirtual com/auralys/desktop/SilenceScan.tailEnd (Lkotlin/jvm/functions/Function0;)J
   // 0bf0: lstore 11
   // 0bf2: lload 3
   // 0bf3: lload 5
   // 0bf5: ladd
   // 0bf6: sipush 1764
   // 0bf9: i2l
   // 0bfa: ladd
   // 0bfb: lstore 13
   // 0bfd: aload 0
   // 0bfe: ldc_w "skip silence: the tail scan finds the end of the sound (plus 40 ms)"
   // 0c01: lload 11
   // 0c03: lload 13
   // 0c05: lsub
   // 0c06: invokestatic java/lang/Math.abs (J)J
   // 0c09: ldc2_w 2048
   // 0c0c: lcmp
   // 0c0d: ifgt 0c14
   // 0c10: bipush 1
   // 0c11: goto 0c15
   // 0c14: bipush 0
   // 0c15: lload 11
   // 0c17: lload 13
   // 0c19: invokedynamic makeConcatWithConstants (JJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "end \u0001 expected about \u0001" ]
   // 0c1e: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0c21: new com/auralys/desktop/Events
   // 0c24: dup
   // 0c25: invokespecial com/auralys/desktop/Events.<init> ()V
   // 0c28: astore 15
   // 0c2a: new com/auralys/desktop/FakeLine
   // 0c2d: dup
   // 0c2e: dconst_0
   // 0c2f: bipush 1
   // 0c30: aconst_null
   // 0c31: invokespecial com/auralys/desktop/FakeLine.<init> (DILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0c34: astore 16
   // 0c36: aload 10
   // 0c38: checkcast com/auralys/desktop/PcmSource
   // 0c3b: new com/auralys/desktop/Fx
   // 0c3e: dup
   // 0c3f: fconst_0
   // 0c40: fconst_0
   // 0c41: bipush 0
   // 0c42: bipush 0
   // 0c43: bipush 15
   // 0c45: aconst_null
   // 0c46: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0c49: dconst_1
   // 0c4a: dconst_1
   // 0c4b: bipush 10
   // 0c4d: istore 17
   // 0c4f: dstore 18
   // 0c51: dstore 20
   // 0c53: astore 22
   // 0c55: astore 23
   // 0c57: new java/util/ArrayList
   // 0c5a: dup
   // 0c5b: iload 17
   // 0c5d: invokespecial java/util/ArrayList.<init> (I)V
   // 0c60: astore 26
   // 0c62: bipush 0
   // 0c63: istore 27
   // 0c65: iload 27
   // 0c67: iload 17
   // 0c69: if_icmpge 0c8c
   // 0c6c: iload 27
   // 0c6e: istore 28
   // 0c70: aload 26
   // 0c72: iload 28
   // 0c74: istore 29
   // 0c76: astore 30
   // 0c78: bipush 0
   // 0c79: istore 31
   // 0c7b: fconst_0
   // 0c7c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 0c7f: aload 30
   // 0c81: swap
   // 0c82: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 0c85: pop
   // 0c86: iinc 27 1
   // 0c89: goto 0c65
   // 0c8c: aload 26
   // 0c8e: checkcast java/util/List
   // 0c91: astore 30
   // 0c93: aload 23
   // 0c95: aload 22
   // 0c97: dload 20
   // 0c99: dload 18
   // 0c9b: aload 30
   // 0c9d: aload 15
   // 0c9f: ldc "A"
   // 0ca1: aconst_null
   // 0ca2: bipush 2
   // 0ca3: aconst_null
   // 0ca4: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 0ca7: aconst_null
   // 0ca8: bipush 1
   // 0ca9: aload 16
   // 0cab: invokedynamic invoke (Lcom/auralys/desktop/FakeLine;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$6$2 (Lcom/auralys/desktop/FakeLine;Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine;, (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine; ]
   // 0cb0: astore 67
   // 0cb2: istore 68
   // 0cb4: astore 69
   // 0cb6: astore 70
   // 0cb8: astore 71
   // 0cba: dstore 72
   // 0cbc: dstore 74
   // 0cbe: astore 76
   // 0cc0: astore 77
   // 0cc2: new com/auralys/desktop/PcmSession
   // 0cc5: dup
   // 0cc6: aload 77
   // 0cc8: aload 76
   // 0cca: dload 74
   // 0ccc: dload 72
   // 0cce: aload 71
   // 0cd0: aload 70
   // 0cd2: aload 69
   // 0cd4: iload 68
   // 0cd6: aload 67
   // 0cd8: invokespecial com/auralys/desktop/PcmSession.<init> (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Fx;DDLjava/util/List;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;ZLkotlin/jvm/functions/Function1;)V
   // 0cdb: astore 32
   // 0cdd: aload 32
   // 0cdf: invokevirtual com/auralys/desktop/PcmSession.firstTrack$AuralysDesktop_app ()Lcom/auralys/desktop/PcmTrack;
   // 0ce2: invokevirtual com/auralys/desktop/PcmTrack.getFeeder ()Lcom/auralys/desktop/BlockFeeder;
   // 0ce5: lload 11
   // 0ce7: invokevirtual com/auralys/desktop/BlockFeeder.setEndAtFrame (J)V
   // 0cea: aload 32
   // 0cec: invokevirtual com/auralys/desktop/PcmSession.start ()V
   // 0cef: aload 15
   // 0cf1: invokevirtual com/auralys/desktop/Events.getEnded ()Ljava/util/concurrent/CountDownLatch;
   // 0cf4: ldc2_w 30
   // 0cf7: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
   // 0cfa: invokevirtual java/util/concurrent/CountDownLatch.await (JLjava/util/concurrent/TimeUnit;)Z
   // 0cfd: pop
   // 0cfe: aload 32
   // 0d00: ldc2_w 5000
   // 0d03: invokevirtual com/auralys/desktop/PcmSession.join (J)V
   // 0d06: aload 16
   // 0d08: invokevirtual com/auralys/desktop/FakeLine.bytes ()[B
   // 0d0b: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 0d0e: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 0d11: checkcast [I
   // 0d14: astore 26
   // 0d16: aload 26
   // 0d18: astore 28
   // 0d1a: bipush 0
   // 0d1b: istore 29
   // 0d1d: bipush 0
   // 0d1e: istore 31
   // 0d20: aload 28
   // 0d22: arraylength
   // 0d23: istore 33
   // 0d25: iload 31
   // 0d27: iload 33
   // 0d29: if_icmpge 0d4e
   // 0d2c: aload 28
   // 0d2e: iload 31
   // 0d30: iaload
   // 0d31: istore 34
   // 0d33: bipush 0
   // 0d34: istore 35
   // 0d36: iload 34
   // 0d38: ifeq 0d3f
   // 0d3b: bipush 1
   // 0d3c: goto 0d40
   // 0d3f: bipush 0
   // 0d40: ifeq 0d48
   // 0d43: iload 31
   // 0d45: goto 0d4f
   // 0d48: iinc 31 1
   // 0d4b: goto 0d25
   // 0d4e: bipush -1
   // 0d4f: iload 1
   // 0d50: isub
   // 0d51: istore 27
   // 0d53: aload 32
   // 0d55: invokevirtual com/auralys/desktop/PcmSession.firstTrack$AuralysDesktop_app ()Lcom/auralys/desktop/PcmTrack;
   // 0d58: invokevirtual com/auralys/desktop/PcmTrack.getFeeder ()Lcom/auralys/desktop/BlockFeeder;
   // 0d5b: invokevirtual com/auralys/desktop/BlockFeeder.getLeadMs ()J
   // 0d5e: lstore 36
   // 0d60: aload 0
   // 0d61: ldc_w "skip silence: the start is cut to about 10 ms before the sound"
   // 0d64: ldc2_w 1180
   // 0d67: lload 36
   // 0d69: lcmp
   // 0d6a: ifgt 0d7e
   // 0d6d: lload 36
   // 0d6f: ldc2_w 1201
   // 0d72: lcmp
   // 0d73: ifge 0d7a
   // 0d76: bipush 1
   // 0d77: goto 0d7f
   // 0d7a: bipush 0
   // 0d7b: goto 0d7f
   // 0d7e: bipush 0
   // 0d7f: ifeq 0da0
   // 0d82: bipush 0
   // 0d83: iload 27
   // 0d85: if_icmpgt 0d98
   // 0d88: iload 27
   // 0d8a: sipush 883
   // 0d8d: if_icmpge 0d94
   // 0d90: bipush 1
   // 0d91: goto 0d99
   // 0d94: bipush 0
   // 0d95: goto 0d99
   // 0d98: bipush 0
   // 0d99: ifeq 0da0
   // 0d9c: bipush 1
   // 0d9d: goto 0da1
   // 0da0: bipush 0
   // 0da1: lload 36
   // 0da3: iload 27
   // 0da5: invokedynamic makeConcatWithConstants (JI)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "lead \u0001 ms first sound at frame \u0001" ]
   // 0daa: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0dad: aload 26
   // 0daf: astore 33
   // 0db1: bipush 0
   // 0db2: istore 34
   // 0db4: aload 33
   // 0db6: arraylength
   // 0db7: bipush -1
   // 0db8: iadd
   // 0db9: istore 35
   // 0dbb: bipush 0
   // 0dbc: iload 35
   // 0dbe: if_icmpgt 0dea
   // 0dc1: iload 35
   // 0dc3: istore 38
   // 0dc5: iinc 35 -1
   // 0dc8: aload 33
   // 0dca: iload 38
   // 0dcc: iaload
   // 0dcd: istore 39
   // 0dcf: bipush 0
   // 0dd0: istore 40
   // 0dd2: iload 39
   // 0dd4: ifeq 0ddb
   // 0dd7: bipush 1
   // 0dd8: goto 0ddc
   // 0ddb: bipush 0
   // 0ddc: ifeq 0de4
   // 0ddf: iload 38
   // 0de1: goto 0deb
   // 0de4: bipush 0
   // 0de5: iload 35
   // 0de7: if_icmple 0dc1
   // 0dea: bipush -1
   // 0deb: istore 31
   // 0ded: aload 0
   // 0dee: ldc_w "skip silence: the output ends shortly after the sound (the 1.8 s tail is gone)"
   // 0df1: aload 26
   // 0df3: arraylength
   // 0df4: lload 5
   // 0df6: l2d
   // 0df7: ldc2_w 5292.0
   // 0dfa: dadd
   // 0dfb: d2i
   // 0dfc: iload 1
   // 0dfd: iadd
   // 0dfe: sipush 4410
   // 0e01: iadd
   // 0e02: if_icmpge 0e17
   // 0e05: iload 31
   // 0e07: i2d
   // 0e08: lload 5
   // 0e0a: l2d
   // 0e0b: ldc2_w 0.9
   // 0e0e: dmul
   // 0e0f: dcmpl
   // 0e10: ifle 0e17
   // 0e13: bipush 1
   // 0e14: goto 0e18
   // 0e17: bipush 0
   // 0e18: aload 26
   // 0e1a: arraylength
   // 0e1b: iload 31
   // 0e1d: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "size \u0001 last sound \u0001" ]
   // 0e22: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0e25: aload 0
   // 0e26: ldc_w "skip silence: the song clock starts where the music starts (lyrics stay in sync)"
   // 0e29: aload 15
   // 0e2b: invokevirtual com/auralys/desktop/Events.getFirstTime ()J
   // 0e2e: lstore 41
   // 0e30: ldc2_w 1100
   // 0e33: lload 41
   // 0e35: lcmp
   // 0e36: ifgt 0e4a
   // 0e39: lload 41
   // 0e3b: ldc2_w 1401
   // 0e3e: lcmp
   // 0e3f: ifge 0e46
   // 0e42: bipush 1
   // 0e43: goto 0e4b
   // 0e46: bipush 0
   // 0e47: goto 0e4b
   // 0e4a: bipush 0
   // 0e4b: aload 15
   // 0e4d: invokevirtual com/auralys/desktop/Events.getFirstTime ()J
   // 0e50: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "first report \u0001 ms" ]
   // 0e55: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0e58: nop
   // 0e59: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0e5c: pop
   // 0e5d: bipush 0
   // 0e5e: istore 2
   // 0e5f: ldc2_w 176400
   // 0e62: lstore 3
   // 0e63: new com/auralys/desktop/SynthSource
   // 0e66: dup
   // 0e67: ldc_w 44100
   // 0e6a: lload 3
   // 0e6b: ldc_w 44100
   // 0e6e: i2l
   // 0e6f: ladd
   // 0e70: lload 3
   // 0e71: invokedynamic invoke (J)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$7$0 (JJ)F, (Ljava/lang/Long;)Ljava/lang/Float; ]
   // 0e76: aconst_null
   // 0e77: bipush 8
   // 0e79: aconst_null
   // 0e7a: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0e7d: astore 5
   // 0e7f: new com/auralys/desktop/Events
   // 0e82: dup
   // 0e83: invokespecial com/auralys/desktop/Events.<init> ()V
   // 0e86: astore 6
   // 0e88: new com/auralys/desktop/FakeLine
   // 0e8b: dup
   // 0e8c: dconst_0
   // 0e8d: bipush 1
   // 0e8e: aconst_null
   // 0e8f: invokespecial com/auralys/desktop/FakeLine.<init> (DILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0e92: astore 7
   // 0e94: aload 5
   // 0e96: checkcast com/auralys/desktop/PcmSource
   // 0e99: new com/auralys/desktop/Fx
   // 0e9c: dup
   // 0e9d: fconst_0
   // 0e9e: fconst_0
   // 0e9f: bipush 0
   // 0ea0: bipush 0
   // 0ea1: bipush 15
   // 0ea3: aconst_null
   // 0ea4: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0ea7: dconst_1
   // 0ea8: dconst_1
   // 0ea9: bipush 10
   // 0eab: istore 8
   // 0ead: dstore 9
   // 0eaf: dstore 11
   // 0eb1: astore 13
   // 0eb3: astore 14
   // 0eb5: new java/util/ArrayList
   // 0eb8: dup
   // 0eb9: iload 8
   // 0ebb: invokespecial java/util/ArrayList.<init> (I)V
   // 0ebe: astore 17
   // 0ec0: bipush 0
   // 0ec1: istore 18
   // 0ec3: iload 18
   // 0ec5: iload 8
   // 0ec7: if_icmpge 0eea
   // 0eca: iload 18
   // 0ecc: istore 19
   // 0ece: aload 17
   // 0ed0: iload 19
   // 0ed2: istore 20
   // 0ed4: astore 21
   // 0ed6: bipush 0
   // 0ed7: istore 22
   // 0ed9: fconst_0
   // 0eda: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 0edd: aload 21
   // 0edf: swap
   // 0ee0: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 0ee3: pop
   // 0ee4: iinc 18 1
   // 0ee7: goto 0ec3
   // 0eea: aload 17
   // 0eec: checkcast java/util/List
   // 0eef: astore 21
   // 0ef1: aload 14
   // 0ef3: aload 13
   // 0ef5: dload 11
   // 0ef7: dload 9
   // 0ef9: aload 21
   // 0efb: aload 6
   // 0efd: ldc "A"
   // 0eff: aconst_null
   // 0f00: bipush 2
   // 0f01: aconst_null
   // 0f02: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 0f05: aconst_null
   // 0f06: bipush 1
   // 0f07: aload 7
   // 0f09: invokedynamic invoke (Lcom/auralys/desktop/FakeLine;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$7$2 (Lcom/auralys/desktop/FakeLine;Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine;, (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine; ]
   // 0f0e: astore 78
   // 0f10: istore 79
   // 0f12: astore 80
   // 0f14: astore 81
   // 0f16: astore 82
   // 0f18: dstore 83
   // 0f1a: dstore 85
   // 0f1c: astore 87
   // 0f1e: astore 88
   // 0f20: new com/auralys/desktop/PcmSession
   // 0f23: dup
   // 0f24: aload 88
   // 0f26: aload 87
   // 0f28: dload 85
   // 0f2a: dload 83
   // 0f2c: aload 82
   // 0f2e: aload 81
   // 0f30: aload 80
   // 0f32: iload 79
   // 0f34: aload 78
   // 0f36: invokespecial com/auralys/desktop/PcmSession.<init> (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Fx;DDLjava/util/List;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;ZLkotlin/jvm/functions/Function1;)V
   // 0f39: astore 23
   // 0f3b: aload 23
   // 0f3d: invokevirtual com/auralys/desktop/PcmSession.start ()V
   // 0f40: aload 6
   // 0f42: invokevirtual com/auralys/desktop/Events.getEnded ()Ljava/util/concurrent/CountDownLatch;
   // 0f45: ldc2_w 30
   // 0f48: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
   // 0f4b: invokevirtual java/util/concurrent/CountDownLatch.await (JLjava/util/concurrent/TimeUnit;)Z
   // 0f4e: pop
   // 0f4f: aload 23
   // 0f51: ldc2_w 5000
   // 0f54: invokevirtual com/auralys/desktop/PcmSession.join (J)V
   // 0f57: aload 7
   // 0f59: invokevirtual com/auralys/desktop/FakeLine.bytes ()[B
   // 0f5c: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 0f5f: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 0f62: checkcast [I
   // 0f65: astore 17
   // 0f67: lload 3
   // 0f68: ldc_w 44100
   // 0f6b: i2l
   // 0f6c: ladd
   // 0f6d: iload 1
   // 0f6e: i2l
   // 0f6f: ladd
   // 0f70: aload 17
   // 0f72: arraylength
   // 0f73: i2l
   // 0f74: lsub
   // 0f75: lstore 24
   // 0f77: aload 0
   // 0f78: ldc_w "skip silence: never more than 2.5 s from the start"
   // 0f7b: ldc2_w 105840
   // 0f7e: lload 24
   // 0f80: lcmp
   // 0f81: ifgt 0f95
   // 0f84: lload 24
   // 0f86: ldc2_w 111275
   // 0f89: lcmp
   // 0f8a: ifge 0f91
   // 0f8d: bipush 1
   // 0f8e: goto 0f96
   // 0f91: bipush 0
   // 0f92: goto 0f96
   // 0f95: bipush 0
   // 0f96: lload 24
   // 0f98: lload 24
   // 0f9a: sipush 1000
   // 0f9d: i2l
   // 0f9e: lmul
   // 0f9f: ldc_w 44100
   // 0fa2: i2l
   // 0fa3: ldiv
   // 0fa4: invokedynamic makeConcatWithConstants (JJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "cut \u0001 frames = \u0001 ms" ]
   // 0fa9: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0fac: new com/auralys/desktop/SynthSource
   // 0faf: dup
   // 0fb0: ldc_w 44100
   // 0fb3: ldc2_w 132300
   // 0fb6: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$7$3 (J)F, (Ljava/lang/Long;)Ljava/lang/Float; ]
   // 0fbb: aconst_null
   // 0fbc: bipush 8
   // 0fbe: aconst_null
   // 0fbf: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0fc2: astore 20
   // 0fc4: new com/auralys/desktop/Events
   // 0fc7: dup
   // 0fc8: invokespecial com/auralys/desktop/Events.<init> ()V
   // 0fcb: astore 22
   // 0fcd: new com/auralys/desktop/FakeLine
   // 0fd0: dup
   // 0fd1: dconst_0
   // 0fd2: bipush 1
   // 0fd3: aconst_null
   // 0fd4: invokespecial com/auralys/desktop/FakeLine.<init> (DILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0fd7: astore 26
   // 0fd9: aload 20
   // 0fdb: checkcast com/auralys/desktop/PcmSource
   // 0fde: new com/auralys/desktop/Fx
   // 0fe1: dup
   // 0fe2: fconst_0
   // 0fe3: fconst_0
   // 0fe4: bipush 0
   // 0fe5: bipush 0
   // 0fe6: bipush 15
   // 0fe8: aconst_null
   // 0fe9: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0fec: dconst_1
   // 0fed: dconst_1
   // 0fee: bipush 10
   // 0ff0: istore 27
   // 0ff2: dstore 9
   // 0ff4: dstore 11
   // 0ff6: astore 13
   // 0ff8: astore 14
   // 0ffa: new java/util/ArrayList
   // 0ffd: dup
   // 0ffe: iload 27
   // 1000: invokespecial java/util/ArrayList.<init> (I)V
   // 1003: astore 28
   // 1005: bipush 0
   // 1006: istore 29
   // 1008: iload 29
   // 100a: iload 27
   // 100c: if_icmpge 102f
   // 100f: iload 29
   // 1011: istore 30
   // 1013: aload 28
   // 1015: iload 30
   // 1017: istore 31
   // 1019: astore 21
   // 101b: bipush 0
   // 101c: istore 32
   // 101e: fconst_0
   // 101f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 1022: aload 21
   // 1024: swap
   // 1025: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 1028: pop
   // 1029: iinc 29 1
   // 102c: goto 1008
   // 102f: aload 28
   // 1031: checkcast java/util/List
   // 1034: astore 21
   // 1036: aload 14
   // 1038: aload 13
   // 103a: dload 11
   // 103c: dload 9
   // 103e: aload 21
   // 1040: aload 22
   // 1042: ldc "A"
   // 1044: aconst_null
   // 1045: bipush 2
   // 1046: aconst_null
   // 1047: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 104a: aconst_null
   // 104b: bipush 1
   // 104c: aload 26
   // 104e: invokedynamic invoke (Lcom/auralys/desktop/FakeLine;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$7$5 (Lcom/auralys/desktop/FakeLine;Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine;, (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine; ]
   // 1053: astore 89
   // 1055: istore 90
   // 1057: astore 91
   // 1059: astore 92
   // 105b: astore 93
   // 105d: dstore 94
   // 105f: dstore 96
   // 1061: astore 98
   // 1063: astore 99
   // 1065: new com/auralys/desktop/PcmSession
   // 1068: dup
   // 1069: aload 99
   // 106b: aload 98
   // 106d: dload 96
   // 106f: dload 94
   // 1071: aload 93
   // 1073: aload 92
   // 1075: aload 91
   // 1077: iload 90
   // 1079: aload 89
   // 107b: invokespecial com/auralys/desktop/PcmSession.<init> (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Fx;DDLjava/util/List;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;ZLkotlin/jvm/functions/Function1;)V
   // 107e: astore 33
   // 1080: aload 33
   // 1082: invokevirtual com/auralys/desktop/PcmSession.start ()V
   // 1085: aload 22
   // 1087: invokevirtual com/auralys/desktop/Events.getEnded ()Ljava/util/concurrent/CountDownLatch;
   // 108a: ldc2_w 30
   // 108d: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
   // 1090: invokevirtual java/util/concurrent/CountDownLatch.await (JLjava/util/concurrent/TimeUnit;)Z
   // 1093: pop
   // 1094: aload 33
   // 1096: ldc2_w 5000
   // 1099: invokevirtual com/auralys/desktop/PcmSession.join (J)V
   // 109c: aload 0
   // 109d: ldc_w "skip silence: a quiet but audible song is not cut at all"
   // 10a0: aload 26
   // 10a2: invokevirtual com/auralys/desktop/FakeLine.bytes ()[B
   // 10a5: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 10a8: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
   // 10ab: checkcast [I
   // 10ae: arraylength
   // 10af: ldc_w 132300
   // 10b2: iload 1
   // 10b3: iadd
   // 10b4: if_icmpne 10bb
   // 10b7: bipush 1
   // 10b8: goto 10bc
   // 10bb: bipush 0
   // 10bc: aconst_null
   // 10bd: bipush 4
   // 10be: aconst_null
   // 10bf: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 10c2: aload 0
   // 10c3: ldc_w "skip silence: an audible tail is kept by the scan"
   // 10c6: getstatic com/auralys/desktop/SilenceScan.INSTANCE Lcom/auralys/desktop/SilenceScan;
   // 10c9: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$7$6 ()Lcom/auralys/desktop/PcmSource;, ()Lcom/auralys/desktop/PcmSource; ]
   // 10ce: invokevirtual com/auralys/desktop/SilenceScan.tailEnd (Lkotlin/jvm/functions/Function0;)J
   // 10d1: ldc2_w 9223372036854775807
   // 10d4: lcmp
   // 10d5: ifne 10dc
   // 10d8: bipush 1
   // 10d9: goto 10dd
   // 10dc: bipush 0
   // 10dd: aconst_null
   // 10de: bipush 4
   // 10df: aconst_null
   // 10e0: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 10e3: getstatic com/auralys/desktop/SilenceScan.INSTANCE Lcom/auralys/desktop/SilenceScan;
   // 10e6: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$7$7 ()Lcom/auralys/desktop/PcmSource;, ()Lcom/auralys/desktop/PcmSource; ]
   // 10eb: invokevirtual com/auralys/desktop/SilenceScan.tailEnd (Lkotlin/jvm/functions/Function0;)J
   // 10ee: lstore 34
   // 10f0: aload 0
   // 10f1: ldc_w "skip silence: all-silent song: the scan cuts at most 2.5 s"
   // 10f4: lload 34
   // 10f6: ldc2_w 771750
   // 10f9: lcmp
   // 10fa: ifeq 110d
   // 10fd: lload 34
   // 10ff: ldc2_w 771750
   // 1102: lsub
   // 1103: invokestatic java/lang/Math.abs (J)J
   // 1106: ldc2_w 1024
   // 1109: lcmp
   // 110a: ifgt 1111
   // 110d: bipush 1
   // 110e: goto 1112
   // 1111: bipush 0
   // 1112: lload 34
   // 1114: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "end \u0001" ]
   // 1119: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 111c: nop
   // 111d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1120: pop
   // 1121: bipush 0
   // 1122: istore 2
   // 1123: new java/util/Random
   // 1126: dup
   // 1127: ldc2_w 3
   // 112a: invokespecial java/util/Random.<init> (J)V
   // 112d: astore 3
   // 112e: bipush 0
   // 112f: istore 4
   // 1131: bipush 12
   // 1133: istore 5
   // 1135: bipush 0
   // 1136: istore 6
   // 1138: iload 6
   // 113a: iload 5
   // 113c: if_icmpge 128a
   // 113f: iload 6
   // 1141: istore 7
   // 1143: bipush 0
   // 1144: istore 8
   // 1146: new com/auralys/desktop/SynthSource
   // 1149: dup
   // 114a: ldc_w 44100
   // 114d: ldc2_w 44600
   // 1150: ldc2_w 440.0
   // 1153: ldc2_w 0.5
   // 1156: lconst_0
   // 1157: bipush 4
   // 1158: aconst_null
   // 1159: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 115c: ldc2_w 330.0
   // 115f: ldc2_w 0.4
   // 1162: lconst_0
   // 1163: bipush 4
   // 1164: aconst_null
   // 1165: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1168: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 116b: astore 9
   // 116d: new com/auralys/desktop/SynthSource
   // 1170: dup
   // 1171: ldc_w 44100
   // 1174: ldc2_w 44400
   // 1177: ldc2_w 660.0
   // 117a: ldc2_w 0.4
   // 117d: lconst_0
   // 117e: bipush 4
   // 117f: aconst_null
   // 1180: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1183: ldc2_w 550.0
   // 1186: ldc2_w 0.3
   // 1189: lconst_0
   // 118a: bipush 4
   // 118b: aconst_null
   // 118c: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 118f: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 1192: astore 10
   // 1194: new com/auralys/desktop/Events
   // 1197: dup
   // 1198: invokespecial com/auralys/desktop/Events.<init> ()V
   // 119b: astore 11
   // 119d: aload 9
   // 119f: aload 10
   // 11a1: aload 11
   // 11a3: aconst_null
   // 11a4: aconst_null
   // 11a5: aconst_null
   // 11a6: bipush 0
   // 11a7: aconst_null
   // 11a8: aload 3
   // 11a9: invokedynamic invoke (Ljava/util/Random;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$8$0$0 (Ljava/util/Random;Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit;, (Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit; ]
   // 11ae: dconst_0
   // 11af: sipush 760
   // 11b2: aconst_null
   // 11b3: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 11b6: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 11b9: checkcast [B
   // 11bc: astore 12
   // 11be: aload 12
   // 11c0: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 11c3: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 11c6: checkcast [I
   // 11c9: astore 13
   // 11cb: ldc2_w 440.0
   // 11ce: ldc2_w 0.5
   // 11d1: lconst_0
   // 11d2: bipush 4
   // 11d3: aconst_null
   // 11d4: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 11d7: astore 14
   // 11d9: ldc2_w 660.0
   // 11dc: ldc2_w 0.4
   // 11df: lconst_0
   // 11e0: bipush 4
   // 11e1: aconst_null
   // 11e2: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 11e5: astore 15
   // 11e7: bipush 0
   // 11e8: istore 16
   // 11ea: lconst_0
   // 11eb: lstore 17
   // 11ed: aload 9
   // 11ef: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 11f2: aload 10
   // 11f4: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 11f7: ladd
   // 11f8: lstore 19
   // 11fa: lload 17
   // 11fc: lload 19
   // 11fe: lcmp
   // 11ff: ifge 1268
   // 1202: lload 17
   // 1204: aload 9
   // 1206: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1209: lcmp
   // 120a: ifge 1222
   // 120d: aload 14
   // 120f: lload 17
   // 1211: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1214: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 1219: checkcast java/lang/Number
   // 121c: invokevirtual java/lang/Number.floatValue ()F
   // 121f: goto 123a
   // 1222: aload 15
   // 1224: lload 17
   // 1226: aload 9
   // 1228: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 122b: lsub
   // 122c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 122f: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 1234: checkcast java/lang/Number
   // 1237: invokevirtual java/lang/Number.floatValue ()F
   // 123a: invokestatic com/auralys/desktop/DevGaplessTestKt.asPcm (F)I
   // 123d: istore 21
   // 123f: lload 17
   // 1241: iload 1
   // 1242: i2l
   // 1243: ladd
   // 1244: l2i
   // 1245: istore 22
   // 1247: iload 22
   // 1249: aload 13
   // 124b: arraylength
   // 124c: if_icmpge 1259
   // 124f: aload 13
   // 1251: iload 22
   // 1253: iaload
   // 1254: iload 21
   // 1256: if_icmpeq 125f
   // 1259: iload 16
   // 125b: iinc 16 1
   // 125e: pop
   // 125f: lload 17
   // 1261: lconst_1
   // 1262: ladd
   // 1263: lstore 17
   // 1265: goto 11fa
   // 1268: iload 16
   // 126a: ifne 1279
   // 126d: aload 11
   // 126f: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1272: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1275: bipush 1
   // 1276: if_icmpeq 1283
   // 1279: iload 4
   // 127b: istore 23
   // 127d: iload 23
   // 127f: bipush 1
   // 1280: iadd
   // 1281: istore 4
   // 1283: nop
   // 1284: iinc 6 1
   // 1287: goto 1138
   // 128a: aload 0
   // 128b: ldc_w "pause and resume around the join: still sample exact, one end, 12 rounds"
   // 128e: iload 4
   // 1290: ifne 1297
   // 1293: bipush 1
   // 1294: goto 1298
   // 1297: bipush 0
   // 1298: iload 4
   // 129a: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "bad rounds \u0001" ]
   // 129f: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 12a2: nop
   // 12a3: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 12a6: pop
   // 12a7: bipush 0
   // 12a8: istore 2
   // 12a9: new java/util/Random
   // 12ac: dup
   // 12ad: ldc2_w 9
   // 12b0: invokespecial java/util/Random.<init> (J)V
   // 12b3: astore 3
   // 12b4: bipush 0
   // 12b5: istore 4
   // 12b7: bipush 12
   // 12b9: istore 5
   // 12bb: bipush 0
   // 12bc: istore 6
   // 12be: iload 6
   // 12c0: iload 5
   // 12c2: if_icmpge 1363
   // 12c5: iload 6
   // 12c7: istore 7
   // 12c9: bipush 0
   // 12ca: istore 8
   // 12cc: new com/auralys/desktop/SynthSource
   // 12cf: dup
   // 12d0: ldc_w 44100
   // 12d3: ldc2_w 88200
   // 12d6: ldc2_w 440.0
   // 12d9: ldc2_w 0.5
   // 12dc: lconst_0
   // 12dd: bipush 4
   // 12de: aconst_null
   // 12df: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 12e2: aconst_null
   // 12e3: bipush 8
   // 12e5: aconst_null
   // 12e6: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 12e9: astore 9
   // 12eb: new com/auralys/desktop/SynthSource
   // 12ee: dup
   // 12ef: ldc_w 44100
   // 12f2: ldc2_w 44100
   // 12f5: ldc2_w 660.0
   // 12f8: ldc2_w 0.4
   // 12fb: lconst_0
   // 12fc: bipush 4
   // 12fd: aconst_null
   // 12fe: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1301: aconst_null
   // 1302: bipush 8
   // 1304: aconst_null
   // 1305: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1308: astore 10
   // 130a: new com/auralys/desktop/Events
   // 130d: dup
   // 130e: invokespecial com/auralys/desktop/Events.<init> ()V
   // 1311: astore 11
   // 1313: aload 9
   // 1315: aload 10
   // 1317: aload 11
   // 1319: aconst_null
   // 131a: aconst_null
   // 131b: aconst_null
   // 131c: bipush 0
   // 131d: aconst_null
   // 131e: aload 3
   // 131f: invokedynamic invoke (Ljava/util/Random;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$9$0$0 (Ljava/util/Random;Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit;, (Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit; ]
   // 1324: ldc2_w 4.0
   // 1327: sipush 248
   // 132a: aconst_null
   // 132b: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 132e: pop
   // 132f: aload 11
   // 1331: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1334: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1337: bipush 1
   // 1338: if_icmpne 1352
   // 133b: aload 11
   // 133d: invokevirtual com/auralys/desktop/Events.getErrors ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1340: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1343: ifne 1352
   // 1346: aload 11
   // 1348: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 134b: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 134e: bipush 1
   // 134f: if_icmple 135c
   // 1352: iload 4
   // 1354: istore 12
   // 1356: iload 12
   // 1358: bipush 1
   // 1359: iadd
   // 135a: istore 4
   // 135c: nop
   // 135d: iinc 6 1
   // 1360: goto 12be
   // 1363: aload 0
   // 1364: ldc_w "seek right around the end of A: the queue still ends once without errors, 12 rounds"
   // 1367: iload 4
   // 1369: ifne 1370
   // 136c: bipush 1
   // 136d: goto 1371
   // 1370: bipush 0
   // 1371: iload 4
   // 1373: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "bad rounds \u0001" ]
   // 1378: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 137b: nop
   // 137c: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 137f: pop
   // 1380: bipush 0
   // 1381: istore 2
   // 1382: new java/util/Random
   // 1385: dup
   // 1386: ldc2_w 5
   // 1389: invokespecial java/util/Random.<init> (J)V
   // 138c: astore 3
   // 138d: bipush 0
   // 138e: istore 4
   // 1390: bipush 80
   // 1392: istore 5
   // 1394: bipush 0
   // 1395: istore 6
   // 1397: iload 6
   // 1399: iload 5
   // 139b: if_icmpge 14f2
   // 139e: iload 6
   // 13a0: istore 7
   // 13a2: bipush 0
   // 13a3: istore 8
   // 13a5: new com/auralys/desktop/SynthSource
   // 13a8: dup
   // 13a9: ldc_w 44100
   // 13ac: ldc2_w 3772
   // 13af: ldc2_w 440.0
   // 13b2: ldc2_w 0.5
   // 13b5: lconst_0
   // 13b6: bipush 4
   // 13b7: aconst_null
   // 13b8: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 13bb: aconst_null
   // 13bc: bipush 8
   // 13be: aconst_null
   // 13bf: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 13c2: astore 9
   // 13c4: new com/auralys/desktop/SynthSource
   // 13c7: dup
   // 13c8: ldc_w 44100
   // 13cb: ldc2_w 3172
   // 13ce: ldc2_w 660.0
   // 13d1: ldc2_w 0.4
   // 13d4: lconst_0
   // 13d5: bipush 4
   // 13d6: aconst_null
   // 13d7: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 13da: aconst_null
   // 13db: bipush 8
   // 13dd: aconst_null
   // 13de: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 13e1: astore 10
   // 13e3: new com/auralys/desktop/Events
   // 13e6: dup
   // 13e7: invokespecial com/auralys/desktop/Events.<init> ()V
   // 13ea: astore 11
   // 13ec: new com/auralys/desktop/FakeLine
   // 13ef: dup
   // 13f0: dconst_1
   // 13f1: invokespecial com/auralys/desktop/FakeLine.<init> (D)V
   // 13f4: astore 12
   // 13f6: aload 9
   // 13f8: checkcast com/auralys/desktop/PcmSource
   // 13fb: new com/auralys/desktop/Fx
   // 13fe: dup
   // 13ff: fconst_0
   // 1400: fconst_0
   // 1401: bipush 0
   // 1402: bipush 0
   // 1403: bipush 15
   // 1405: aconst_null
   // 1406: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1409: dconst_1
   // 140a: dconst_1
   // 140b: bipush 10
   // 140d: istore 13
   // 140f: dstore 14
   // 1411: dstore 16
   // 1413: astore 18
   // 1415: astore 19
   // 1417: new java/util/ArrayList
   // 141a: dup
   // 141b: iload 13
   // 141d: invokespecial java/util/ArrayList.<init> (I)V
   // 1420: astore 22
   // 1422: bipush 0
   // 1423: istore 23
   // 1425: iload 23
   // 1427: iload 13
   // 1429: if_icmpge 144c
   // 142c: iload 23
   // 142e: istore 24
   // 1430: aload 22
   // 1432: iload 24
   // 1434: istore 25
   // 1436: astore 26
   // 1438: bipush 0
   // 1439: istore 27
   // 143b: fconst_0
   // 143c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 143f: aload 26
   // 1441: swap
   // 1442: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 1445: pop
   // 1446: iinc 23 1
   // 1449: goto 1425
   // 144c: aload 22
   // 144e: checkcast java/util/List
   // 1451: astore 26
   // 1453: aload 19
   // 1455: aload 18
   // 1457: dload 16
   // 1459: dload 14
   // 145b: aload 26
   // 145d: aload 11
   // 145f: ldc "A"
   // 1461: aconst_null
   // 1462: bipush 2
   // 1463: aconst_null
   // 1464: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 1467: aconst_null
   // 1468: bipush 0
   // 1469: aload 12
   // 146b: invokedynamic invoke (Lcom/auralys/desktop/FakeLine;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$10$0$1 (Lcom/auralys/desktop/FakeLine;Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine;, (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine; ]
   // 1470: astore 100
   // 1472: istore 101
   // 1474: astore 102
   // 1476: astore 103
   // 1478: astore 104
   // 147a: dstore 105
   // 147c: dstore 107
   // 147e: astore 109
   // 1480: astore 110
   // 1482: new com/auralys/desktop/PcmSession
   // 1485: dup
   // 1486: aload 110
   // 1488: aload 109
   // 148a: dload 107
   // 148c: dload 105
   // 148e: aload 104
   // 1490: aload 103
   // 1492: aload 102
   // 1494: iload 101
   // 1496: aload 100
   // 1498: invokespecial com/auralys/desktop/PcmSession.<init> (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Fx;DDLjava/util/List;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;ZLkotlin/jvm/functions/Function1;)V
   // 149b: astore 28
   // 149d: aload 28
   // 149f: aload 10
   // 14a1: checkcast com/auralys/desktop/PcmSource
   // 14a4: aload 11
   // 14a6: ldc "B"
   // 14a8: aconst_null
   // 14a9: bipush 2
   // 14aa: aconst_null
   // 14ab: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 14ae: aconst_null
   // 14af: bipush 0
   // 14b0: invokevirtual com/auralys/desktop/PcmSession.newTrack$AuralysDesktop_app (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;Z)Lcom/auralys/desktop/PcmTrack;
   // 14b3: astore 13
   // 14b5: aload 28
   // 14b7: aload 13
   // 14b9: invokevirtual com/auralys/desktop/PcmSession.offerNext$AuralysDesktop_app (Lcom/auralys/desktop/PcmTrack;)Z
   // 14bc: pop
   // 14bd: aload 28
   // 14bf: invokevirtual com/auralys/desktop/PcmSession.start ()V
   // 14c2: aload 3
   // 14c3: bipush 60
   // 14c5: invokevirtual java/util/Random.nextInt (I)I
   // 14c8: i2l
   // 14c9: invokestatic java/lang/Thread.sleep (J)V
   // 14cc: aload 28
   // 14ce: invokevirtual com/auralys/desktop/PcmSession.shutdown ()V
   // 14d1: aload 28
   // 14d3: ldc2_w 3000
   // 14d6: invokevirtual com/auralys/desktop/PcmSession.join (J)V
   // 14d9: aload 28
   // 14db: invokevirtual com/auralys/desktop/PcmSession.isAlive ()Z
   // 14de: ifeq 14eb
   // 14e1: iload 4
   // 14e3: istore 22
   // 14e5: iload 22
   // 14e7: bipush 1
   // 14e8: iadd
   // 14e9: istore 4
   // 14eb: nop
   // 14ec: iinc 6 1
   // 14ef: goto 1397
   // 14f2: ldc2_w 500
   // 14f5: invokestatic java/lang/Thread.sleep (J)V
   // 14f8: invokestatic java/lang/Thread.getAllStackTraces ()Ljava/util/Map;
   // 14fb: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
   // 1500: checkcast java/lang/Iterable
   // 1503: astore 6
   // 1505: bipush 0
   // 1506: istore 7
   // 1508: aload 6
   // 150a: instanceof java/util/Collection
   // 150d: ifeq 1521
   // 1510: aload 6
   // 1512: checkcast java/util/Collection
   // 1515: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 151a: ifeq 1521
   // 151d: bipush 0
   // 151e: goto 1586
   // 1521: bipush 0
   // 1522: istore 8
   // 1524: aload 6
   // 1526: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 152b: astore 9
   // 152d: aload 9
   // 152f: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1534: ifeq 1584
   // 1537: aload 9
   // 1539: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 153e: astore 10
   // 1540: aload 10
   // 1542: checkcast java/lang/Thread
   // 1545: astore 11
   // 1547: bipush 0
   // 1548: istore 12
   // 154a: aload 11
   // 154c: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
   // 154f: ldc_w "auralys-audio"
   // 1552: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1555: ifne 1566
   // 1558: aload 11
   // 155a: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
   // 155d: ldc_w "auralys-decode"
   // 1560: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1563: ifeq 1572
   // 1566: aload 11
   // 1568: invokevirtual java/lang/Thread.isAlive ()Z
   // 156b: ifeq 1572
   // 156e: bipush 1
   // 156f: goto 1573
   // 1572: bipush 0
   // 1573: ifeq 152d
   // 1576: iinc 8 1
   // 1579: iload 8
   // 157b: ifge 152d
   // 157e: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 1581: goto 152d
   // 1584: iload 8
   // 1586: istore 5
   // 1588: aload 0
   // 1589: ldc_w "stopping at random moments around a join leaves no audio or decode thread behind (80 rounds)"
   // 158c: iload 4
   // 158e: ifne 159a
   // 1591: iload 5
   // 1593: ifne 159a
   // 1596: bipush 1
   // 1597: goto 159b
   // 159a: bipush 0
   // 159b: iload 4
   // 159d: iload 5
   // 159f: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "leaked \u0001 stray threads \u0001" ]
   // 15a4: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 15a7: nop
   // 15a8: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 15ab: pop
   // 15ac: bipush 0
   // 15ad: istore 2
   // 15ae: ldc_w 176400
   // 15b1: istore 3
   // 15b2: dconst_0
   // 15b3: dstore 4
   // 15b5: bipush 1
   // 15b6: istore 6
   // 15b8: ldc2_w 2.0
   // 15bb: dstore 7
   // 15bd: bipush 0
   // 15be: istore 9
   // 15c0: iload 9
   // 15c2: iload 3
   // 15c3: if_icmpgt 1620
   // 15c6: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 15c9: iload 9
   // 15cb: iload 3
   // 15cc: invokevirtual com/auralys/desktop/Crossfade.weights (II)Lkotlin/Pair;
   // 15cf: astore 10
   // 15d1: aload 10
   // 15d3: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 15d6: checkcast java/lang/Number
   // 15d9: invokevirtual java/lang/Number.doubleValue ()D
   // 15dc: dstore 11
   // 15de: aload 10
   // 15e0: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 15e3: checkcast java/lang/Number
   // 15e6: invokevirtual java/lang/Number.doubleValue ()D
   // 15e9: dstore 13
   // 15eb: dload 4
   // 15ed: dload 11
   // 15ef: dload 11
   // 15f1: dmul
   // 15f2: dload 13
   // 15f4: dload 13
   // 15f6: dmul
   // 15f7: dadd
   // 15f8: dconst_1
   // 15f9: dsub
   // 15fa: invokestatic java/lang/Math.abs (D)D
   // 15fd: invokestatic java/lang/Math.max (DD)D
   // 1600: dstore 4
   // 1602: dload 11
   // 1604: dload 7
   // 1606: ldc2_w 1.0E-12
   // 1609: dadd
   // 160a: dcmpl
   // 160b: ifle 1611
   // 160e: bipush 0
   // 160f: istore 6
   // 1611: dload 11
   // 1613: dstore 7
   // 1615: iload 9
   // 1617: sipush 997
   // 161a: iadd
   // 161b: istore 9
   // 161d: goto 15c0
   // 1620: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 1623: bipush 0
   // 1624: iload 3
   // 1625: invokevirtual com/auralys/desktop/Crossfade.weights (II)Lkotlin/Pair;
   // 1628: astore 10
   // 162a: aload 10
   // 162c: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 162f: checkcast java/lang/Number
   // 1632: invokevirtual java/lang/Number.doubleValue ()D
   // 1635: dstore 11
   // 1637: aload 10
   // 1639: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 163c: checkcast java/lang/Number
   // 163f: invokevirtual java/lang/Number.doubleValue ()D
   // 1642: dstore 13
   // 1644: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 1647: iload 3
   // 1648: iload 3
   // 1649: invokevirtual com/auralys/desktop/Crossfade.weights (II)Lkotlin/Pair;
   // 164c: astore 15
   // 164e: aload 15
   // 1650: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 1653: checkcast java/lang/Number
   // 1656: invokevirtual java/lang/Number.doubleValue ()D
   // 1659: dstore 16
   // 165b: aload 15
   // 165d: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 1660: checkcast java/lang/Number
   // 1663: invokevirtual java/lang/Number.doubleValue ()D
   // 1666: dstore 18
   // 1668: aload 0
   // 1669: ldc_w "crossfade weights: cos^2 + sin^2 = 1 everywhere, fade-out only falls, 1/0 at the start and 0/1 at the end"
   // 166c: dload 4
   // 166e: ldc2_w 1.0E-12
   // 1671: dcmpg
   // 1672: ifge 16b6
   // 1675: iload 6
   // 1677: ifeq 16b6
   // 167a: dload 11
   // 167c: dconst_1
   // 167d: dcmpg
   // 167e: ifne 1685
   // 1681: bipush 1
   // 1682: goto 1686
   // 1685: bipush 0
   // 1686: ifeq 16b6
   // 1689: dload 13
   // 168b: dconst_0
   // 168c: dcmpg
   // 168d: ifne 1694
   // 1690: bipush 1
   // 1691: goto 1695
   // 1694: bipush 0
   // 1695: ifeq 16b6
   // 1698: dload 16
   // 169a: invokestatic java/lang/Math.abs (D)D
   // 169d: ldc2_w 1.0E-12
   // 16a0: dcmpg
   // 16a1: ifge 16b6
   // 16a4: dload 18
   // 16a6: dconst_1
   // 16a7: dsub
   // 16a8: invokestatic java/lang/Math.abs (D)D
   // 16ab: ldc2_w 1.0E-12
   // 16ae: dcmpg
   // 16af: ifge 16b6
   // 16b2: bipush 1
   // 16b3: goto 16b7
   // 16b6: bipush 0
   // 16b7: aconst_null
   // 16b8: bipush 4
   // 16b9: aconst_null
   // 16ba: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 16bd: dconst_0
   // 16be: dstore 20
   // 16c0: dconst_0
   // 16c1: dstore 22
   // 16c3: bipush 0
   // 16c4: istore 24
   // 16c6: iload 24
   // 16c8: iload 3
   // 16c9: sipush 4096
   // 16cc: iadd
   // 16cd: if_icmpge 1822
   // 16d0: sipush 1024
   // 16d3: istore 25
   // 16d5: bipush 0
   // 16d6: istore 26
   // 16d8: iload 25
   // 16da: newarray 6
   // 16dc: astore 27
   // 16de: iload 26
   // 16e0: iload 25
   // 16e2: if_icmpge 16f5
   // 16e5: iload 26
   // 16e7: istore 28
   // 16e9: aload 27
   // 16eb: iload 28
   // 16ed: fconst_1
   // 16ee: fastore
   // 16ef: iinc 26 1
   // 16f2: goto 16de
   // 16f5: aload 27
   // 16f7: astore 29
   // 16f9: bipush 0
   // 16fa: istore 27
   // 16fc: iload 25
   // 16fe: newarray 6
   // 1700: astore 28
   // 1702: iload 27
   // 1704: iload 25
   // 1706: if_icmpge 1719
   // 1709: iload 27
   // 170b: istore 30
   // 170d: aload 28
   // 170f: iload 30
   // 1711: fconst_1
   // 1712: fastore
   // 1713: iinc 27 1
   // 1716: goto 1702
   // 1719: aload 28
   // 171b: astore 26
   // 171d: iload 25
   // 171f: newarray 6
   // 1721: astore 27
   // 1723: iload 25
   // 1725: newarray 6
   // 1727: astore 28
   // 1729: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 172c: aload 29
   // 172e: aload 26
   // 1730: aload 27
   // 1732: aload 28
   // 1734: iload 25
   // 1736: iload 24
   // 1738: iload 3
   // 1739: invokevirtual com/auralys/desktop/Crossfade.mixInto ([F[F[F[FIII)V
   // 173c: bipush 0
   // 173d: istore 31
   // 173f: iload 25
   // 1741: newarray 6
   // 1743: astore 32
   // 1745: iload 31
   // 1747: iload 25
   // 1749: if_icmpge 175c
   // 174c: iload 31
   // 174e: istore 33
   // 1750: aload 32
   // 1752: iload 33
   // 1754: fconst_1
   // 1755: fastore
   // 1756: iinc 31 1
   // 1759: goto 1745
   // 175c: aload 32
   // 175e: astore 30
   // 1760: bipush 0
   // 1761: istore 32
   // 1763: iload 25
   // 1765: newarray 6
   // 1767: astore 33
   // 1769: iload 32
   // 176b: iload 25
   // 176d: if_icmpge 1780
   // 1770: iload 32
   // 1772: istore 34
   // 1774: aload 33
   // 1776: iload 34
   // 1778: fconst_1
   // 1779: fastore
   // 177a: iinc 32 1
   // 177d: goto 1769
   // 1780: aload 33
   // 1782: astore 31
   // 1784: iload 25
   // 1786: newarray 6
   // 1788: astore 32
   // 178a: iload 25
   // 178c: newarray 6
   // 178e: astore 33
   // 1790: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 1793: aload 32
   // 1795: aload 33
   // 1797: aload 30
   // 1799: aload 31
   // 179b: iload 25
   // 179d: iload 24
   // 179f: iload 3
   // 17a0: invokevirtual com/auralys/desktop/Crossfade.mixInto ([F[F[F[FIII)V
   // 17a3: bipush 0
   // 17a4: istore 34
   // 17a6: iload 34
   // 17a8: iload 25
   // 17aa: if_icmpge 1818
   // 17ad: iload 24
   // 17af: iload 34
   // 17b1: iadd
   // 17b2: iload 3
   // 17b3: if_icmpge 17c5
   // 17b6: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 17b9: iload 24
   // 17bb: iload 34
   // 17bd: iadd
   // 17be: iload 3
   // 17bf: invokevirtual com/auralys/desktop/Crossfade.weights (II)Lkotlin/Pair;
   // 17c2: goto 17d0
   // 17c5: dconst_0
   // 17c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 17c9: dconst_1
   // 17ca: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 17cd: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 17d0: astore 35
   // 17d2: aload 35
   // 17d4: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 17d7: checkcast java/lang/Number
   // 17da: invokevirtual java/lang/Number.doubleValue ()D
   // 17dd: dstore 36
   // 17df: aload 35
   // 17e1: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 17e4: checkcast java/lang/Number
   // 17e7: invokevirtual java/lang/Number.doubleValue ()D
   // 17ea: dstore 38
   // 17ec: dload 20
   // 17ee: aload 29
   // 17f0: iload 34
   // 17f2: faload
   // 17f3: f2d
   // 17f4: dload 36
   // 17f6: dsub
   // 17f7: invokestatic java/lang/Math.abs (D)D
   // 17fa: invokestatic java/lang/Math.max (DD)D
   // 17fd: dstore 20
   // 17ff: dload 22
   // 1801: aload 32
   // 1803: iload 34
   // 1805: faload
   // 1806: f2d
   // 1807: dload 38
   // 1809: dsub
   // 180a: invokestatic java/lang/Math.abs (D)D
   // 180d: invokestatic java/lang/Math.max (DD)D
   // 1810: dstore 22
   // 1812: iinc 34 1
   // 1815: goto 17a6
   // 1818: iload 24
   // 181a: iload 25
   // 181c: iadd
   // 181d: istore 24
   // 181f: goto 16c6
   // 1822: aload 0
   // 1823: ldc_w "crossfade mixer: matches cos/sin to 2e-6 over a 4 s fade, and is only the second song after it"
   // 1826: dload 20
   // 1828: ldc2_w 2.0E-6
   // 182b: dcmpg
   // 182c: ifge 183c
   // 182f: dload 22
   // 1831: ldc2_w 2.0E-6
   // 1834: dcmpg
   // 1835: ifge 183c
   // 1838: bipush 1
   // 1839: goto 183d
   // 183c: bipush 0
   // 183d: dload 20
   // 183f: dload 22
   // 1841: invokedynamic makeConcatWithConstants (DD)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "out \u0001 in \u0001" ]
   // 1846: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1849: new java/util/Random
   // 184c: dup
   // 184d: ldc2_w 21
   // 1850: invokespecial java/util/Random.<init> (J)V
   // 1853: astore 25
   // 1855: iload 3
   // 1856: istore 29
   // 1858: bipush 0
   // 1859: istore 27
   // 185b: iload 29
   // 185d: newarray 6
   // 185f: astore 28
   // 1861: iload 27
   // 1863: iload 29
   // 1865: if_icmpge 1881
   // 1868: iload 27
   // 186a: istore 30
   // 186c: aload 28
   // 186e: iload 30
   // 1870: aload 25
   // 1872: invokevirtual java/util/Random.nextGaussian ()D
   // 1875: ldc2_w 0.1
   // 1878: dmul
   // 1879: d2f
   // 187a: fastore
   // 187b: iinc 27 1
   // 187e: goto 1861
   // 1881: aload 28
   // 1883: astore 26
   // 1885: bipush 0
   // 1886: istore 28
   // 1888: iload 29
   // 188a: newarray 6
   // 188c: astore 30
   // 188e: iload 28
   // 1890: iload 29
   // 1892: if_icmpge 18ae
   // 1895: iload 28
   // 1897: istore 31
   // 1899: aload 30
   // 189b: iload 31
   // 189d: aload 25
   // 189f: invokevirtual java/util/Random.nextGaussian ()D
   // 18a2: ldc2_w 0.1
   // 18a5: dmul
   // 18a6: d2f
   // 18a7: fastore
   // 18a8: iinc 28 1
   // 18ab: goto 188e
   // 18ae: aload 30
   // 18b0: astore 27
   // 18b2: aload 26
   // 18b4: astore 31
   // 18b6: dconst_0
   // 18b7: dstore 40
   // 18b9: bipush 0
   // 18ba: istore 34
   // 18bc: aload 31
   // 18be: arraylength
   // 18bf: istore 35
   // 18c1: iload 34
   // 18c3: iload 35
   // 18c5: if_icmpge 18f0
   // 18c8: aload 31
   // 18ca: iload 34
   // 18cc: faload
   // 18cd: fstore 42
   // 18cf: dload 40
   // 18d1: fload 42
   // 18d3: fstore 43
   // 18d5: dstore 44
   // 18d7: bipush 0
   // 18d8: istore 46
   // 18da: fload 43
   // 18dc: f2d
   // 18dd: fload 43
   // 18df: f2d
   // 18e0: dmul
   // 18e1: dstore 47
   // 18e3: dload 44
   // 18e5: dload 47
   // 18e7: dadd
   // 18e8: dstore 40
   // 18ea: iinc 34 1
   // 18ed: goto 18c1
   // 18f0: dload 40
   // 18f2: iload 29
   // 18f4: i2d
   // 18f5: ddiv
   // 18f6: invokestatic java/lang/Math.sqrt (D)D
   // 18f9: dstore 49
   // 18fb: aload 26
   // 18fd: dup
   // 18fe: arraylength
   // 18ff: invokestatic java/util/Arrays.copyOf ([FI)[F
   // 1902: dup
   // 1903: ldc_w "copyOf(...)"
   // 1906: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1909: astore 31
   // 190b: aload 26
   // 190d: dup
   // 190e: arraylength
   // 190f: invokestatic java/util/Arrays.copyOf ([FI)[F
   // 1912: dup
   // 1913: ldc_w "copyOf(...)"
   // 1916: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1919: astore 32
   // 191b: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 191e: aload 31
   // 1920: aload 32
   // 1922: aload 27
   // 1924: aload 27
   // 1926: dup
   // 1927: arraylength
   // 1928: invokestatic java/util/Arrays.copyOf ([FI)[F
   // 192b: dup
   // 192c: ldc_w "copyOf(...)"
   // 192f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1932: iload 29
   // 1934: bipush 0
   // 1935: iload 3
   // 1936: invokevirtual com/auralys/desktop/Crossfade.mixInto ([F[F[F[FIII)V
   // 1939: dconst_0
   // 193a: dstore 51
   // 193c: bipush 0
   // 193d: istore 35
   // 193f: iload 35
   // 1941: bipush 10
   // 1943: if_icmpge 19a8
   // 1946: dconst_0
   // 1947: dstore 36
   // 1949: iload 35
   // 194b: iload 29
   // 194d: imul
   // 194e: bipush 10
   // 1950: idiv
   // 1951: istore 46
   // 1953: iload 35
   // 1955: bipush 1
   // 1956: iadd
   // 1957: iload 29
   // 1959: imul
   // 195a: bipush 10
   // 195c: idiv
   // 195d: istore 53
   // 195f: iload 46
   // 1961: iload 53
   // 1963: if_icmpge 197e
   // 1966: dload 36
   // 1968: aload 31
   // 196a: iload 46
   // 196c: faload
   // 196d: f2d
   // 196e: aload 31
   // 1970: iload 46
   // 1972: faload
   // 1973: f2d
   // 1974: dmul
   // 1975: dadd
   // 1976: dstore 36
   // 1978: iinc 46 1
   // 197b: goto 195f
   // 197e: bipush 20
   // 1980: i2d
   // 1981: dload 36
   // 1983: iload 29
   // 1985: bipush 10
   // 1987: idiv
   // 1988: i2d
   // 1989: ddiv
   // 198a: invokestatic java/lang/Math.sqrt (D)D
   // 198d: dload 49
   // 198f: ddiv
   // 1990: invokestatic java/lang/Math.log10 (D)D
   // 1993: dmul
   // 1994: dstore 38
   // 1996: dload 51
   // 1998: dload 38
   // 199a: invokestatic java/lang/Math.abs (D)D
   // 199d: invokestatic java/lang/Math.max (DD)D
   // 19a0: dstore 51
   // 19a2: iinc 35 1
   // 19a5: goto 193f
   // 19a8: aload 0
   // 19a9: ldc_w "crossfade: two unrelated signals keep their power through the overlap (within 0.4 dB)"
   // 19ac: dload 51
   // 19ae: ldc2_w 0.4
   // 19b1: dcmpg
   // 19b2: ifge 19b9
   // 19b5: bipush 1
   // 19b6: goto 19ba
   // 19b9: bipush 0
   // 19ba: dload 51
   // 19bc: invokedynamic makeConcatWithConstants (D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "worst \u0001 dB" ]
   // 19c1: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 19c4: aload 0
   // 19c5: ldc_w "crossfade clamp: a 12 s fade between a 3 s song and a long one is at most half the short one"
   // 19c8: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 19cb: ldc2_w 529200
   // 19ce: ldc2_w 4410000
   // 19d1: ldc2_w 132300
   // 19d4: ldc2_w 8820000
   // 19d7: dconst_1
   // 19d8: ldc_w 44100
   // 19db: invokevirtual com/auralys/desktop/Crossfade.length (JJJJDI)I
   // 19de: ldc_w 66150
   // 19e1: if_icmpne 1a04
   // 19e4: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 19e7: ldc2_w 529200
   // 19ea: ldc2_w 4410000
   // 19ed: ldc2_w 8820000
   // 19f0: ldc2_w 176400
   // 19f3: dconst_1
   // 19f4: ldc_w 44100
   // 19f7: invokevirtual com/auralys/desktop/Crossfade.length (JJJJDI)I
   // 19fa: ldc_w 88200
   // 19fd: if_icmpne 1a04
   // 1a00: bipush 1
   // 1a01: goto 1a05
   // 1a04: bipush 0
   // 1a05: aconst_null
   // 1a06: bipush 4
   // 1a07: aconst_null
   // 1a08: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1a0b: aload 0
   // 1a0c: ldc_w "crossfade clamp: never longer than what is left, too short = no fade, speed counts"
   // 1a0f: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 1a12: ldc2_w 529200
   // 1a15: ldc2_w 220500
   // 1a18: ldc2_w 8820000
   // 1a1b: ldc2_w 8820000
   // 1a1e: dconst_1
   // 1a1f: ldc_w 44100
   // 1a22: invokevirtual com/auralys/desktop/Crossfade.length (JJJJDI)I
   // 1a25: ldc_w 220500
   // 1a28: if_icmpne 1a66
   // 1a2b: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 1a2e: ldc2_w 529200
   // 1a31: ldc2_w 441
   // 1a34: ldc2_w 8820000
   // 1a37: ldc2_w 8820000
   // 1a3a: dconst_1
   // 1a3b: ldc_w 44100
   // 1a3e: invokevirtual com/auralys/desktop/Crossfade.length (JJJJDI)I
   // 1a41: ifne 1a66
   // 1a44: getstatic com/auralys/desktop/Crossfade.INSTANCE Lcom/auralys/desktop/Crossfade;
   // 1a47: ldc2_w 529200
   // 1a4a: ldc2_w 4410000
   // 1a4d: ldc2_w 132300
   // 1a50: ldc2_w 8820000
   // 1a53: ldc2_w 2.0
   // 1a56: ldc_w 44100
   // 1a59: invokevirtual com/auralys/desktop/Crossfade.length (JJJJDI)I
   // 1a5c: ldc_w 33075
   // 1a5f: if_icmpne 1a66
   // 1a62: bipush 1
   // 1a63: goto 1a67
   // 1a66: bipush 0
   // 1a67: aconst_null
   // 1a68: bipush 4
   // 1a69: aconst_null
   // 1a6a: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1a6d: nop
   // 1a6e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1a71: pop
   // 1a72: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1a75: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$12 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 1a7a: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 1a7d: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 1a80: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 1a83: bipush 0
   // 1a84: istore 2
   // 1a85: new com/auralys/desktop/SynthSource
   // 1a88: dup
   // 1a89: ldc_w 44100
   // 1a8c: ldc2_w 352923
   // 1a8f: ldc2_w 440.0
   // 1a92: ldc2_w 0.5
   // 1a95: lconst_0
   // 1a96: bipush 4
   // 1a97: aconst_null
   // 1a98: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1a9b: ldc2_w 330.0
   // 1a9e: ldc2_w 0.4
   // 1aa1: lconst_0
   // 1aa2: bipush 4
   // 1aa3: aconst_null
   // 1aa4: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1aa7: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 1aaa: astore 3
   // 1aab: new com/auralys/desktop/SynthSource
   // 1aae: dup
   // 1aaf: ldc_w 44100
   // 1ab2: ldc2_w 353577
   // 1ab5: ldc2_w 660.0
   // 1ab8: ldc2_w 0.4
   // 1abb: lconst_0
   // 1abc: bipush 4
   // 1abd: aconst_null
   // 1abe: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1ac1: ldc2_w 550.0
   // 1ac4: ldc2_w 0.3
   // 1ac7: lconst_0
   // 1ac8: bipush 4
   // 1ac9: aconst_null
   // 1aca: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1acd: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 1ad0: astore 4
   // 1ad2: new com/auralys/desktop/Events
   // 1ad5: dup
   // 1ad6: invokespecial com/auralys/desktop/Events.<init> ()V
   // 1ad9: astore 5
   // 1adb: aload 3
   // 1adc: aload 4
   // 1ade: aload 5
   // 1ae0: aconst_null
   // 1ae1: aconst_null
   // 1ae2: aconst_null
   // 1ae3: bipush 0
   // 1ae4: aconst_null
   // 1ae5: aconst_null
   // 1ae6: dconst_0
   // 1ae7: sipush 1016
   // 1aea: aconst_null
   // 1aeb: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 1aee: astore 6
   // 1af0: aload 6
   // 1af2: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 1af5: checkcast [B
   // 1af8: astore 7
   // 1afa: aload 6
   // 1afc: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 1aff: checkcast com/auralys/desktop/PcmSession
   // 1b02: astore 8
   // 1b04: aload 8
   // 1b06: invokevirtual com/auralys/desktop/PcmSession.getLastFade$AuralysDesktop_app ()[I
   // 1b09: astore 9
   // 1b0b: aload 7
   // 1b0d: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 1b10: astore 10
   // 1b12: aload 10
   // 1b14: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 1b17: checkcast [I
   // 1b1a: astore 11
   // 1b1c: aload 10
   // 1b1e: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 1b21: checkcast [I
   // 1b24: astore 12
   // 1b26: aload 9
   // 1b28: ifnonnull 1b39
   // 1b2b: aload 0
   // 1b2c: ldc_w "crossfade: the session made a crossfade"
   // 1b2f: bipush 0
   // 1b30: aconst_null
   // 1b31: bipush 4
   // 1b32: aconst_null
   // 1b33: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1b36: goto 1c79
   // 1b39: ldc2_w 440.0
   // 1b3c: ldc2_w 0.5
   // 1b3f: lconst_0
   // 1b40: bipush 4
   // 1b41: aconst_null
   // 1b42: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1b45: ldc2_w 660.0
   // 1b48: ldc2_w 0.4
   // 1b4b: lconst_0
   // 1b4c: bipush 4
   // 1b4d: aconst_null
   // 1b4e: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1b51: aload 9
   // 1b53: bipush 0
   // 1b54: iaload
   // 1b55: aload 9
   // 1b57: bipush 1
   // 1b58: iaload
   // 1b59: aload 4
   // 1b5b: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1b5e: invokestatic com/auralys/desktop/DevGaplessTestKt.gaplessTest$refMix (Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IIJ)[F
   // 1b61: astore 13
   // 1b63: ldc2_w 330.0
   // 1b66: ldc2_w 0.4
   // 1b69: lconst_0
   // 1b6a: bipush 4
   // 1b6b: aconst_null
   // 1b6c: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1b6f: ldc2_w 550.0
   // 1b72: ldc2_w 0.3
   // 1b75: lconst_0
   // 1b76: bipush 4
   // 1b77: aconst_null
   // 1b78: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1b7b: aload 9
   // 1b7d: bipush 0
   // 1b7e: iaload
   // 1b7f: aload 9
   // 1b81: bipush 1
   // 1b82: iaload
   // 1b83: aload 4
   // 1b85: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1b88: invokestatic com/auralys/desktop/DevGaplessTestKt.gaplessTest$refMix (Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IIJ)[F
   // 1b8b: astore 14
   // 1b8d: bipush 0
   // 1b8e: istore 15
   // 1b90: bipush 0
   // 1b91: istore 16
   // 1b93: aload 13
   // 1b95: arraylength
   // 1b96: istore 17
   // 1b98: iload 16
   // 1b9a: iload 17
   // 1b9c: if_icmpge 1bd9
   // 1b9f: iload 16
   // 1ba1: iload 1
   // 1ba2: iadd
   // 1ba3: aload 11
   // 1ba5: arraylength
   // 1ba6: if_icmpge 1bcd
   // 1ba9: aload 11
   // 1bab: iload 16
   // 1bad: iload 1
   // 1bae: iadd
   // 1baf: iaload
   // 1bb0: aload 13
   // 1bb2: iload 16
   // 1bb4: faload
   // 1bb5: invokestatic com/auralys/desktop/DevGaplessTestKt.asPcm (F)I
   // 1bb8: if_icmpne 1bcd
   // 1bbb: aload 12
   // 1bbd: iload 16
   // 1bbf: iload 1
   // 1bc0: iadd
   // 1bc1: iaload
   // 1bc2: aload 14
   // 1bc4: iload 16
   // 1bc6: faload
   // 1bc7: invokestatic com/auralys/desktop/DevGaplessTestKt.asPcm (F)I
   // 1bca: if_icmpeq 1bd3
   // 1bcd: iload 15
   // 1bcf: iinc 15 1
   // 1bd2: pop
   // 1bd3: iinc 16 1
   // 1bd6: goto 1b98
   // 1bd9: aload 0
   // 1bda: ldc_w "crossfade: every sample equals the reference mix (A, equal-power overlap, B)"
   // 1bdd: iload 15
   // 1bdf: ifne 1be6
   // 1be2: bipush 1
   // 1be3: goto 1be7
   // 1be6: bipush 0
   // 1be7: iload 15
   // 1be9: aload 13
   // 1beb: arraylength
   // 1bec: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "mismatches \u0001 of \u0001" ]
   // 1bf1: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1bf4: aload 0
   // 1bf5: ldc_w "crossfade: the overlap is 2 s and starts 2 s before the end of A"
   // 1bf8: aload 9
   // 1bfa: bipush 1
   // 1bfb: iaload
   // 1bfc: ldc_w 88200
   // 1bff: isub
   // 1c00: invokestatic java/lang/Math.abs (I)I
   // 1c03: sipush 1024
   // 1c06: if_icmpge 1c3a
   // 1c09: aload 3
   // 1c0a: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1c0d: aload 9
   // 1c0f: bipush 0
   // 1c10: iaload
   // 1c11: aload 9
   // 1c13: bipush 1
   // 1c14: iaload
   // 1c15: iadd
   // 1c16: i2l
   // 1c17: lsub
   // 1c18: lstore 18
   // 1c1a: lconst_0
   // 1c1b: lload 18
   // 1c1d: lcmp
   // 1c1e: ifgt 1c32
   // 1c21: lload 18
   // 1c23: ldc2_w 2049
   // 1c26: lcmp
   // 1c27: ifge 1c2e
   // 1c2a: bipush 1
   // 1c2b: goto 1c33
   // 1c2e: bipush 0
   // 1c2f: goto 1c33
   // 1c32: bipush 0
   // 1c33: ifeq 1c3a
   // 1c36: bipush 1
   // 1c37: goto 1c3b
   // 1c3a: bipush 0
   // 1c3b: aload 9
   // 1c3d: bipush 0
   // 1c3e: iaload
   // 1c3f: aload 9
   // 1c41: bipush 1
   // 1c42: iaload
   // 1c43: aload 3
   // 1c44: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1c47: invokedynamic makeConcatWithConstants (IIJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "start \u0001 length \u0001 A has \u0001" ]
   // 1c4c: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1c4f: aload 0
   // 1c50: ldc_w "crossfade: output = start of fade + all of B + 5 ms"
   // 1c53: aload 11
   // 1c55: arraylength
   // 1c56: i2l
   // 1c57: aload 9
   // 1c59: bipush 0
   // 1c5a: iaload
   // 1c5b: i2l
   // 1c5c: aload 4
   // 1c5e: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1c61: ladd
   // 1c62: iload 1
   // 1c63: i2l
   // 1c64: ladd
   // 1c65: lcmp
   // 1c66: ifne 1c6d
   // 1c69: bipush 1
   // 1c6a: goto 1c6e
   // 1c6d: bipush 0
   // 1c6e: aload 11
   // 1c70: arraylength
   // 1c71: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "out \u0001" ]
   // 1c76: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1c79: aload 0
   // 1c7a: ldc_w "crossfade: one start (B, at the beginning of the overlap), one end, no error"
   // 1c7d: aload 5
   // 1c7f: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1c82: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1c85: bipush 1
   // 1c86: if_icmpne 1cb4
   // 1c89: aload 5
   // 1c8b: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1c8e: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1c91: bipush 1
   // 1c92: if_icmpne 1cb4
   // 1c95: aload 5
   // 1c97: invokevirtual com/auralys/desktop/Events.getErrors ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1c9a: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1c9d: ifne 1cb4
   // 1ca0: aload 5
   // 1ca2: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 1ca5: ldc_w "B:end"
   // 1ca8: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 1cad: ifeq 1cb4
   // 1cb0: bipush 1
   // 1cb1: goto 1cb5
   // 1cb4: bipush 0
   // 1cb5: aconst_null
   // 1cb6: bipush 4
   // 1cb7: aconst_null
   // 1cb8: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1cbb: nop
   // 1cbc: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1cbf: pop
   // 1cc0: bipush 0
   // 1cc1: istore 2
   // 1cc2: new com/auralys/desktop/SynthSource
   // 1cc5: dup
   // 1cc6: ldc_w 44100
   // 1cc9: ldc2_w 132300
   // 1ccc: ldc2_w 440.0
   // 1ccf: ldc2_w 0.5
   // 1cd2: lconst_0
   // 1cd3: bipush 4
   // 1cd4: aconst_null
   // 1cd5: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1cd8: aconst_null
   // 1cd9: bipush 8
   // 1cdb: aconst_null
   // 1cdc: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1cdf: astore 3
   // 1ce0: new com/auralys/desktop/SynthSource
   // 1ce3: dup
   // 1ce4: ldc_w 44100
   // 1ce7: ldc2_w 352800
   // 1cea: ldc2_w 660.0
   // 1ced: ldc2_w 0.4
   // 1cf0: lconst_0
   // 1cf1: bipush 4
   // 1cf2: aconst_null
   // 1cf3: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1cf6: aconst_null
   // 1cf7: bipush 8
   // 1cf9: aconst_null
   // 1cfa: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1cfd: astore 4
   // 1cff: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1d02: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$14$0 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 1d07: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 1d0a: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 1d0d: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 1d10: new com/auralys/desktop/Events
   // 1d13: dup
   // 1d14: invokespecial com/auralys/desktop/Events.<init> ()V
   // 1d17: astore 5
   // 1d19: aload 3
   // 1d1a: aload 4
   // 1d1c: aload 5
   // 1d1e: aconst_null
   // 1d1f: aconst_null
   // 1d20: aconst_null
   // 1d21: bipush 0
   // 1d22: aconst_null
   // 1d23: aconst_null
   // 1d24: dconst_0
   // 1d25: sipush 1016
   // 1d28: aconst_null
   // 1d29: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 1d2c: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 1d2f: checkcast com/auralys/desktop/PcmSession
   // 1d32: astore 6
   // 1d34: aload 6
   // 1d36: invokevirtual com/auralys/desktop/PcmSession.getLastFade$AuralysDesktop_app ()[I
   // 1d39: astore 7
   // 1d3b: aload 0
   // 1d3c: ldc_w "crossfade: 12 s asked between a 3 s song and an 8 s one: the fade is at most 1.5 s and ends with the first song"
   // 1d3f: aload 7
   // 1d41: ifnull 1d89
   // 1d44: aload 7
   // 1d46: bipush 1
   // 1d47: iaload
   // 1d48: ldc_w 66150
   // 1d4b: if_icmpgt 1d89
   // 1d4e: aload 7
   // 1d50: bipush 1
   // 1d51: iaload
   // 1d52: ldc_w 44100
   // 1d55: if_icmplt 1d89
   // 1d58: aload 3
   // 1d59: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1d5c: aload 7
   // 1d5e: bipush 0
   // 1d5f: iaload
   // 1d60: aload 7
   // 1d62: bipush 1
   // 1d63: iaload
   // 1d64: iadd
   // 1d65: i2l
   // 1d66: lsub
   // 1d67: lstore 8
   // 1d69: lconst_0
   // 1d6a: lload 8
   // 1d6c: lcmp
   // 1d6d: ifgt 1d81
   // 1d70: lload 8
   // 1d72: ldc2_w 2049
   // 1d75: lcmp
   // 1d76: ifge 1d7d
   // 1d79: bipush 1
   // 1d7a: goto 1d82
   // 1d7d: bipush 0
   // 1d7e: goto 1d82
   // 1d81: bipush 0
   // 1d82: ifeq 1d89
   // 1d85: bipush 1
   // 1d86: goto 1d8a
   // 1d89: bipush 0
   // 1d8a: aload 7
   // 1d8c: dup
   // 1d8d: ifnull 1d96
   // 1d90: invokestatic kotlin/collections/ArraysKt.toList ([I)Ljava/util/List;
   // 1d93: goto 1d98
   // 1d96: pop
   // 1d97: aconst_null
   // 1d98: invokedynamic makeConcatWithConstants (Ljava/util/List;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "fade \u0001" ]
   // 1d9d: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1da0: aload 0
   // 1da1: ldc_w "crossfade: ... and the queue still ends once"
   // 1da4: aload 5
   // 1da6: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1da9: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1dac: bipush 1
   // 1dad: if_icmpne 1dbf
   // 1db0: aload 5
   // 1db2: invokevirtual com/auralys/desktop/Events.getErrors ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1db5: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1db8: ifne 1dbf
   // 1dbb: bipush 1
   // 1dbc: goto 1dc0
   // 1dbf: bipush 0
   // 1dc0: aconst_null
   // 1dc1: bipush 4
   // 1dc2: aconst_null
   // 1dc3: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1dc6: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1dc9: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$14$1 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 1dce: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 1dd1: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 1dd4: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 1dd7: nop
   // 1dd8: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1ddb: pop
   // 1ddc: bipush 0
   // 1ddd: istore 2
   // 1dde: new com/auralys/desktop/SynthSource
   // 1de1: dup
   // 1de2: ldc_w 44100
   // 1de5: ldc2_w 176400
   // 1de8: ldc2_w 440.0
   // 1deb: ldc2_w 0.5
   // 1dee: lconst_0
   // 1def: bipush 4
   // 1df0: aconst_null
   // 1df1: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1df4: aconst_null
   // 1df5: bipush 8
   // 1df7: aconst_null
   // 1df8: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1dfb: astore 3
   // 1dfc: new com/auralys/desktop/SynthSource
   // 1dff: dup
   // 1e00: ldc_w 44100
   // 1e03: ldc2_w 176400
   // 1e06: ldc2_w 660.0
   // 1e09: ldc2_w 0.4
   // 1e0c: lconst_0
   // 1e0d: bipush 4
   // 1e0e: aconst_null
   // 1e0f: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1e12: aconst_null
   // 1e13: bipush 8
   // 1e15: aconst_null
   // 1e16: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1e19: astore 4
   // 1e1b: new com/auralys/desktop/Events
   // 1e1e: dup
   // 1e1f: invokespecial com/auralys/desktop/Events.<init> ()V
   // 1e22: astore 5
   // 1e24: aload 3
   // 1e25: aload 4
   // 1e27: aload 5
   // 1e29: aconst_null
   // 1e2a: aconst_null
   // 1e2b: aconst_null
   // 1e2c: bipush 0
   // 1e2d: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$15$0 ()Z, ()Ljava/lang/Boolean; ]
   // 1e32: aconst_null
   // 1e33: dconst_0
   // 1e34: sipush 888
   // 1e37: aconst_null
   // 1e38: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 1e3b: astore 6
   // 1e3d: aload 6
   // 1e3f: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 1e42: checkcast [B
   // 1e45: astore 7
   // 1e47: aload 6
   // 1e49: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 1e4c: checkcast com/auralys/desktop/PcmSession
   // 1e4f: astore 8
   // 1e51: aload 6
   // 1e53: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
   // 1e56: checkcast com/auralys/desktop/PcmTrack
   // 1e59: astore 9
   // 1e5b: aload 0
   // 1e5c: ldc_w "crossfade: a refused next song means no fade, A ends the usual way and B is closed"
   // 1e5f: aload 8
   // 1e61: invokevirtual com/auralys/desktop/PcmSession.getLastFade$AuralysDesktop_app ()[I
   // 1e64: ifnonnull 1eb6
   // 1e67: aload 5
   // 1e69: invokevirtual com/auralys/desktop/Events.getLog ()Ljava/util/List;
   // 1e6c: ldc_w "A:end"
   // 1e6f: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 1e74: ifeq 1eb6
   // 1e77: aload 5
   // 1e79: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 1e7c: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 1e7f: ifne 1eb6
   // 1e82: aload 9
   // 1e84: dup
   // 1e85: ifnull 1e97
   // 1e88: invokevirtual com/auralys/desktop/PcmTrack.getClosed ()Z
   // 1e8b: bipush 1
   // 1e8c: if_icmpne 1e93
   // 1e8f: bipush 1
   // 1e90: goto 1e99
   // 1e93: bipush 0
   // 1e94: goto 1e99
   // 1e97: pop
   // 1e98: bipush 0
   // 1e99: ifeq 1eb6
   // 1e9c: aload 7
   // 1e9e: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 1ea1: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
   // 1ea4: checkcast [I
   // 1ea7: arraylength
   // 1ea8: aload 3
   // 1ea9: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1eac: l2i
   // 1ead: iload 1
   // 1eae: iadd
   // 1eaf: if_icmpne 1eb6
   // 1eb2: bipush 1
   // 1eb3: goto 1eb7
   // 1eb6: bipush 0
   // 1eb7: aconst_null
   // 1eb8: bipush 4
   // 1eb9: aconst_null
   // 1eba: invokestatic com/auralys/desktop/Checks2.check$default (Lcom/auralys/desktop/Checks2;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1ebd: nop
   // 1ebe: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1ec1: pop
   // 1ec2: bipush 0
   // 1ec3: istore 2
   // 1ec4: new java/util/Random
   // 1ec7: dup
   // 1ec8: ldc2_w 4
   // 1ecb: invokespecial java/util/Random.<init> (J)V
   // 1ece: astore 3
   // 1ecf: bipush 0
   // 1ed0: istore 4
   // 1ed2: bipush 8
   // 1ed4: istore 5
   // 1ed6: bipush 0
   // 1ed7: istore 6
   // 1ed9: iload 6
   // 1edb: iload 5
   // 1edd: if_icmpge 201b
   // 1ee0: iload 6
   // 1ee2: istore 7
   // 1ee4: bipush 0
   // 1ee5: istore 8
   // 1ee7: new com/auralys/desktop/SynthSource
   // 1eea: dup
   // 1eeb: ldc_w 44100
   // 1eee: ldc2_w 264650
   // 1ef1: ldc2_w 440.0
   // 1ef4: ldc2_w 0.5
   // 1ef7: lconst_0
   // 1ef8: bipush 4
   // 1ef9: aconst_null
   // 1efa: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1efd: ldc2_w 330.0
   // 1f00: ldc2_w 0.4
   // 1f03: lconst_0
   // 1f04: bipush 4
   // 1f05: aconst_null
   // 1f06: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1f09: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 1f0c: astore 9
   // 1f0e: new com/auralys/desktop/SynthSource
   // 1f11: dup
   // 1f12: ldc_w 44100
   // 1f15: ldc2_w 264690
   // 1f18: ldc2_w 660.0
   // 1f1b: ldc2_w 0.4
   // 1f1e: lconst_0
   // 1f1f: bipush 4
   // 1f20: aconst_null
   // 1f21: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1f24: ldc2_w 550.0
   // 1f27: ldc2_w 0.3
   // 1f2a: lconst_0
   // 1f2b: bipush 4
   // 1f2c: aconst_null
   // 1f2d: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1f30: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
   // 1f33: astore 10
   // 1f35: new com/auralys/desktop/Events
   // 1f38: dup
   // 1f39: invokespecial com/auralys/desktop/Events.<init> ()V
   // 1f3c: astore 11
   // 1f3e: aload 9
   // 1f40: aload 10
   // 1f42: aload 11
   // 1f44: aconst_null
   // 1f45: aconst_null
   // 1f46: aconst_null
   // 1f47: bipush 0
   // 1f48: aconst_null
   // 1f49: aload 3
   // 1f4a: invokedynamic invoke (Ljava/util/Random;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$16$0$0 (Ljava/util/Random;Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit;, (Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit; ]
   // 1f4f: ldc2_w 10.0
   // 1f52: sipush 248
   // 1f55: aconst_null
   // 1f56: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 1f59: astore 12
   // 1f5b: aload 12
   // 1f5d: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 1f60: checkcast [B
   // 1f63: astore 13
   // 1f65: aload 12
   // 1f67: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 1f6a: checkcast com/auralys/desktop/PcmSession
   // 1f6d: astore 14
   // 1f6f: aload 14
   // 1f71: invokevirtual com/auralys/desktop/PcmSession.getLastFade$AuralysDesktop_app ()[I
   // 1f74: astore 15
   // 1f76: aload 13
   // 1f78: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 1f7b: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 1f7e: checkcast [I
   // 1f81: astore 16
   // 1f83: aload 15
   // 1f85: ifnonnull 1f95
   // 1f88: iload 4
   // 1f8a: istore 17
   // 1f8c: iload 17
   // 1f8e: bipush 1
   // 1f8f: iadd
   // 1f90: istore 4
   // 1f92: goto 2015
   // 1f95: ldc2_w 440.0
   // 1f98: ldc2_w 0.5
   // 1f9b: lconst_0
   // 1f9c: bipush 4
   // 1f9d: aconst_null
   // 1f9e: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1fa1: ldc2_w 660.0
   // 1fa4: ldc2_w 0.4
   // 1fa7: lconst_0
   // 1fa8: bipush 4
   // 1fa9: aconst_null
   // 1faa: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 1fad: aload 15
   // 1faf: bipush 0
   // 1fb0: iaload
   // 1fb1: aload 15
   // 1fb3: bipush 1
   // 1fb4: iaload
   // 1fb5: aload 10
   // 1fb7: invokevirtual com/auralys/desktop/SynthSource.getFrames ()J
   // 1fba: invokestatic com/auralys/desktop/DevGaplessTestKt.gaplessTest$refMix (Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IIJ)[F
   // 1fbd: astore 17
   // 1fbf: bipush 0
   // 1fc0: istore 18
   // 1fc2: bipush 0
   // 1fc3: istore 19
   // 1fc5: aload 17
   // 1fc7: arraylength
   // 1fc8: istore 20
   // 1fca: iload 19
   // 1fcc: iload 20
   // 1fce: if_icmpge 1ff9
   // 1fd1: iload 19
   // 1fd3: iload 1
   // 1fd4: iadd
   // 1fd5: aload 16
   // 1fd7: arraylength
   // 1fd8: if_icmpge 1fed
   // 1fdb: aload 16
   // 1fdd: iload 19
   // 1fdf: iload 1
   // 1fe0: iadd
   // 1fe1: iaload
   // 1fe2: aload 17
   // 1fe4: iload 19
   // 1fe6: faload
   // 1fe7: invokestatic com/auralys/desktop/DevGaplessTestKt.asPcm (F)I
   // 1fea: if_icmpeq 1ff3
   // 1fed: iload 18
   // 1fef: iinc 18 1
   // 1ff2: pop
   // 1ff3: iinc 19 1
   // 1ff6: goto 1fca
   // 1ff9: iload 18
   // 1ffb: ifne 200a
   // 1ffe: aload 11
   // 2000: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 2003: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 2006: bipush 1
   // 2007: if_icmpeq 2014
   // 200a: iload 4
   // 200c: istore 19
   // 200e: iload 19
   // 2010: bipush 1
   // 2011: iadd
   // 2012: istore 4
   // 2014: nop
   // 2015: iinc 6 1
   // 2018: goto 1ed9
   // 201b: aload 0
   // 201c: ldc_w "crossfade: pause and resume in the middle of the overlap keep every sample exact (8 rounds)"
   // 201f: iload 4
   // 2021: ifne 2028
   // 2024: bipush 1
   // 2025: goto 2029
   // 2028: bipush 0
   // 2029: iload 4
   // 202b: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "bad rounds \u0001" ]
   // 2030: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 2033: nop
   // 2034: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2037: pop
   // 2038: bipush 0
   // 2039: istore 2
   // 203a: new java/util/Random
   // 203d: dup
   // 203e: ldc2_w 8
   // 2041: invokespecial java/util/Random.<init> (J)V
   // 2044: astore 3
   // 2045: bipush 0
   // 2046: istore 4
   // 2048: bipush 10
   // 204a: istore 5
   // 204c: bipush 0
   // 204d: istore 6
   // 204f: iload 6
   // 2051: iload 5
   // 2053: if_icmpge 20f4
   // 2056: iload 6
   // 2058: istore 7
   // 205a: bipush 0
   // 205b: istore 8
   // 205d: new com/auralys/desktop/SynthSource
   // 2060: dup
   // 2061: ldc_w 44100
   // 2064: ldc2_w 264600
   // 2067: ldc2_w 440.0
   // 206a: ldc2_w 0.5
   // 206d: lconst_0
   // 206e: bipush 4
   // 206f: aconst_null
   // 2070: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 2073: aconst_null
   // 2074: bipush 8
   // 2076: aconst_null
   // 2077: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 207a: astore 9
   // 207c: new com/auralys/desktop/SynthSource
   // 207f: dup
   // 2080: ldc_w 44100
   // 2083: ldc2_w 220500
   // 2086: ldc2_w 660.0
   // 2089: ldc2_w 0.4
   // 208c: lconst_0
   // 208d: bipush 4
   // 208e: aconst_null
   // 208f: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 2092: aconst_null
   // 2093: bipush 8
   // 2095: aconst_null
   // 2096: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2099: astore 10
   // 209b: new com/auralys/desktop/Events
   // 209e: dup
   // 209f: invokespecial com/auralys/desktop/Events.<init> ()V
   // 20a2: astore 11
   // 20a4: aload 9
   // 20a6: aload 10
   // 20a8: aload 11
   // 20aa: aconst_null
   // 20ab: aconst_null
   // 20ac: aconst_null
   // 20ad: bipush 0
   // 20ae: aconst_null
   // 20af: aload 3
   // 20b0: invokedynamic invoke (Ljava/util/Random;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$17$0$0 (Ljava/util/Random;Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit;, (Lcom/auralys/desktop/PcmSession;)Lkotlin/Unit; ]
   // 20b5: ldc2_w 6.0
   // 20b8: sipush 248
   // 20bb: aconst_null
   // 20bc: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 20bf: pop
   // 20c0: aload 11
   // 20c2: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 20c5: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 20c8: bipush 1
   // 20c9: if_icmpne 20e3
   // 20cc: aload 11
   // 20ce: invokevirtual com/auralys/desktop/Events.getErrors ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 20d1: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 20d4: ifne 20e3
   // 20d7: aload 11
   // 20d9: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 20dc: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 20df: bipush 1
   // 20e0: if_icmpeq 20ed
   // 20e3: iload 4
   // 20e5: istore 12
   // 20e7: iload 12
   // 20e9: bipush 1
   // 20ea: iadd
   // 20eb: istore 4
   // 20ed: nop
   // 20ee: iinc 6 1
   // 20f1: goto 204f
   // 20f4: aload 0
   // 20f5: ldc_w "crossfade: a seek in the middle of the overlap finishes it; one start, one end, no error (10 rounds)"
   // 20f8: iload 4
   // 20fa: ifne 2101
   // 20fd: bipush 1
   // 20fe: goto 2102
   // 2101: bipush 0
   // 2102: iload 4
   // 2104: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "bad rounds \u0001" ]
   // 2109: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 210c: nop
   // 210d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2110: pop
   // 2111: bipush 2
   // 2112: anewarray 89
   // 2115: astore 3
   // 2116: aload 3
   // 2117: bipush 0
   // 2118: ldc_w 1.25
   // 211b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 211e: aastore
   // 211f: aload 3
   // 2120: bipush 1
   // 2121: ldc_w 0.85
   // 2124: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 2127: aastore
   // 2128: aload 3
   // 2129: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 212c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 2131: astore 2
   // 2132: aload 2
   // 2133: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2138: ifeq 22ab
   // 213b: aload 2
   // 213c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 2141: checkcast java/lang/Number
   // 2144: invokevirtual java/lang/Number.floatValue ()F
   // 2147: fstore 3
   // 2148: new com/auralys/desktop/SynthSource
   // 214b: dup
   // 214c: ldc_w 44100
   // 214f: ldc2_w 352800
   // 2152: ldc2_w 440.0
   // 2155: ldc2_w 0.4
   // 2158: lconst_0
   // 2159: bipush 4
   // 215a: aconst_null
   // 215b: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 215e: aconst_null
   // 215f: bipush 8
   // 2161: aconst_null
   // 2162: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2165: astore 4
   // 2167: new com/auralys/desktop/SynthSource
   // 216a: dup
   // 216b: ldc_w 44100
   // 216e: ldc2_w 352800
   // 2171: ldc2_w 440.0
   // 2174: ldc2_w 0.4
   // 2177: ldc2_w 352800
   // 217a: invokestatic com/auralys/desktop/DevGaplessTestKt.tone (DDJ)Lkotlin/jvm/functions/Function1;
   // 217d: aconst_null
   // 217e: bipush 8
   // 2180: aconst_null
   // 2181: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2184: astore 5
   // 2186: new com/auralys/desktop/Events
   // 2189: dup
   // 218a: invokespecial com/auralys/desktop/Events.<init> ()V
   // 218d: astore 6
   // 218f: aload 4
   // 2191: aload 5
   // 2193: aload 6
   // 2195: new com/auralys/desktop/Fx
   // 2198: dup
   // 2199: fload 3
   // 219a: fconst_0
   // 219b: bipush 0
   // 219c: bipush 0
   // 219d: bipush 14
   // 219f: aconst_null
   // 21a0: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 21a3: aconst_null
   // 21a4: aconst_null
   // 21a5: bipush 0
   // 21a6: aconst_null
   // 21a7: aconst_null
   // 21a8: dconst_0
   // 21a9: sipush 1008
   // 21ac: aconst_null
   // 21ad: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 21b0: astore 7
   // 21b2: aload 7
   // 21b4: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 21b7: checkcast [B
   // 21ba: astore 8
   // 21bc: aload 8
   // 21be: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 21c1: astore 9
   // 21c3: aload 9
   // 21c5: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 21c8: checkcast [I
   // 21cb: astore 10
   // 21cd: bipush 1
   // 21ce: aload 10
   // 21d0: arraylength
   // 21d1: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 21d4: checkcast java/lang/Iterable
   // 21d7: astore 12
   // 21d9: aload 12
   // 21db: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 21e0: astore 13
   // 21e2: aload 13
   // 21e4: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 21e9: ifne 21f4
   // 21ec: new java/util/NoSuchElementException
   // 21ef: dup
   // 21f0: invokespecial java/util/NoSuchElementException.<init> ()V
   // 21f3: athrow
   // 21f4: aload 13
   // 21f6: checkcast kotlin/collections/IntIterator
   // 21f9: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 21fc: istore 14
   // 21fe: bipush 0
   // 21ff: istore 15
   // 2201: aload 10
   // 2203: iload 14
   // 2205: iaload
   // 2206: aload 10
   // 2208: iload 14
   // 220a: bipush 1
   // 220b: isub
   // 220c: iaload
   // 220d: isub
   // 220e: invokestatic java/lang/Math.abs (I)I
   // 2211: nop
   // 2212: istore 14
   // 2214: aload 13
   // 2216: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 221b: ifeq 224c
   // 221e: aload 13
   // 2220: checkcast kotlin/collections/IntIterator
   // 2223: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 2226: istore 15
   // 2228: bipush 0
   // 2229: istore 16
   // 222b: aload 10
   // 222d: iload 15
   // 222f: iaload
   // 2230: aload 10
   // 2232: iload 15
   // 2234: bipush 1
   // 2235: isub
   // 2236: iaload
   // 2237: isub
   // 2238: invokestatic java/lang/Math.abs (I)I
   // 223b: nop
   // 223c: istore 15
   // 223e: iload 14
   // 2240: iload 15
   // 2242: if_icmpge 2214
   // 2245: iload 15
   // 2247: istore 14
   // 2249: goto 2214
   // 224c: iload 14
   // 224e: istore 11
   // 2250: ldc2_w 3.6235079401022226E7
   // 2253: fload 3
   // 2254: f2d
   // 2255: dmul
   // 2256: ldc_w 44100
   // 2259: i2d
   // 225a: ddiv
   // 225b: ldc2_w 1.5
   // 225e: dmul
   // 225f: d2i
   // 2260: istore 12
   // 2262: aload 0
   // 2263: fload 3
   // 2264: iload 11
   // 2266: iload 12
   // 2268: invokedynamic makeConcatWithConstants (FII)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "crossfade at speed \u0001: smooth (largest step \u0001 <= \u0001), one start, one end" ]
   // 226d: iload 11
   // 226f: iload 12
   // 2271: if_icmpgt 229b
   // 2274: aload 6
   // 2276: invokevirtual com/auralys/desktop/Events.getStarts ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 2279: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 227c: bipush 1
   // 227d: if_icmpne 229b
   // 2280: aload 6
   // 2282: invokevirtual com/auralys/desktop/Events.getEnds ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 2285: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 2288: bipush 1
   // 2289: if_icmpne 229b
   // 228c: aload 6
   // 228e: invokevirtual com/auralys/desktop/Events.getErrors ()Ljava/util/concurrent/atomic/AtomicInteger;
   // 2291: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
   // 2294: ifne 229b
   // 2297: bipush 1
   // 2298: goto 229c
   // 229b: bipush 0
   // 229c: iload 11
   // 229e: iload 12
   // 22a0: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "max step \u0001 bound \u0001" ]
   // 22a5: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 22a8: goto 2132
   // 22ab: bipush 0
   // 22ac: istore 2
   // 22ad: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 22b0: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$19$0 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 22b5: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 22b8: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 22bb: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 22be: new com/auralys/desktop/SynthSource
   // 22c1: dup
   // 22c2: ldc_w 44100
   // 22c5: ldc2_w 264600
   // 22c8: ldc2_w 440.0
   // 22cb: ldc2_w 0.8
   // 22ce: lconst_0
   // 22cf: bipush 4
   // 22d0: aconst_null
   // 22d1: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 22d4: aconst_null
   // 22d5: bipush 8
   // 22d7: aconst_null
   // 22d8: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 22db: astore 3
   // 22dc: new com/auralys/desktop/SynthSource
   // 22df: dup
   // 22e0: ldc_w 44100
   // 22e3: ldc2_w 264600
   // 22e6: ldc2_w 440.0
   // 22e9: ldc2_w 0.8
   // 22ec: lconst_0
   // 22ed: bipush 4
   // 22ee: aconst_null
   // 22ef: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 22f2: aconst_null
   // 22f3: bipush 8
   // 22f5: aconst_null
   // 22f6: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 22f9: astore 4
   // 22fb: new com/auralys/desktop/Events
   // 22fe: dup
   // 22ff: invokespecial com/auralys/desktop/Events.<init> ()V
   // 2302: astore 5
   // 2304: aload 3
   // 2305: aload 4
   // 2307: aload 5
   // 2309: aconst_null
   // 230a: ldc2_w -7.0
   // 230d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 2310: ldc2_w -7.0
   // 2313: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 2316: bipush 0
   // 2317: aconst_null
   // 2318: aconst_null
   // 2319: dconst_0
   // 231a: sipush 968
   // 231d: aconst_null
   // 231e: invokestatic com/auralys/desktop/DevGaplessTestKt.playQueue$default (Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/SynthSource;Lcom/auralys/desktop/Events;Lcom/auralys/desktop/Fx;Ljava/lang/Double;Ljava/lang/Double;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;DILjava/lang/Object;)Lkotlin/Triple;
   // 2321: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 2324: checkcast [B
   // 2327: astore 6
   // 2329: aload 6
   // 232b: invokestatic com/auralys/desktop/DevGaplessTestKt.pcmOf ([B)Lkotlin/Pair;
   // 232e: astore 7
   // 2330: aload 7
   // 2332: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 2335: checkcast [I
   // 2338: astore 8
   // 233a: aload 7
   // 233c: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 233f: checkcast [I
   // 2342: astore 9
   // 2344: aload 8
   // 2346: astore 10
   // 2348: aload 10
   // 234a: arraylength
   // 234b: ifne 2352
   // 234e: bipush 1
   // 234f: goto 2353
   // 2352: bipush 0
   // 2353: ifeq 235e
   // 2356: new java/util/NoSuchElementException
   // 2359: dup
   // 235a: invokespecial java/util/NoSuchElementException.<init> ()V
   // 235d: athrow
   // 235e: aload 10
   // 2360: bipush 0
   // 2361: iaload
   // 2362: istore 11
   // 2364: bipush 0
   // 2365: istore 12
   // 2367: iload 11
   // 2369: invokestatic java/lang/Math.abs (I)I
   // 236c: nop
   // 236d: istore 11
   // 236f: bipush 1
   // 2370: istore 12
   // 2372: aload 10
   // 2374: invokestatic kotlin/collections/ArraysKt.getLastIndex ([I)I
   // 2377: istore 13
   // 2379: iload 12
   // 237b: iload 13
   // 237d: if_icmpgt 23aa
   // 2380: aload 10
   // 2382: iload 12
   // 2384: iaload
   // 2385: istore 14
   // 2387: bipush 0
   // 2388: istore 15
   // 238a: iload 14
   // 238c: invokestatic java/lang/Math.abs (I)I
   // 238f: nop
   // 2390: istore 14
   // 2392: iload 11
   // 2394: iload 14
   // 2396: if_icmpge 239d
   // 2399: iload 14
   // 239b: istore 11
   // 239d: iload 12
   // 239f: iload 13
   // 23a1: if_icmpeq 23aa
   // 23a4: iinc 12 1
   // 23a7: goto 2380
   // 23aa: iload 11
   // 23ac: istore 10
   // 23ae: aload 9
   // 23b0: astore 11
   // 23b2: aload 11
   // 23b4: arraylength
   // 23b5: ifne 23bc
   // 23b8: bipush 1
   // 23b9: goto 23bd
   // 23bc: bipush 0
   // 23bd: ifeq 23c8
   // 23c0: new java/util/NoSuchElementException
   // 23c3: dup
   // 23c4: invokespecial java/util/NoSuchElementException.<init> ()V
   // 23c7: athrow
   // 23c8: aload 11
   // 23ca: bipush 0
   // 23cb: iaload
   // 23cc: istore 12
   // 23ce: bipush 0
   // 23cf: istore 13
   // 23d1: iload 12
   // 23d3: invokestatic java/lang/Math.abs (I)I
   // 23d6: nop
   // 23d7: istore 12
   // 23d9: bipush 1
   // 23da: istore 13
   // 23dc: aload 11
   // 23de: invokestatic kotlin/collections/ArraysKt.getLastIndex ([I)I
   // 23e1: istore 14
   // 23e3: iload 13
   // 23e5: iload 14
   // 23e7: if_icmpgt 2414
   // 23ea: aload 11
   // 23ec: iload 13
   // 23ee: iaload
   // 23ef: istore 15
   // 23f1: bipush 0
   // 23f2: istore 16
   // 23f4: iload 15
   // 23f6: invokestatic java/lang/Math.abs (I)I
   // 23f9: nop
   // 23fa: istore 15
   // 23fc: iload 12
   // 23fe: iload 15
   // 2400: if_icmpge 2407
   // 2403: iload 15
   // 2405: istore 12
   // 2407: iload 13
   // 2409: iload 14
   // 240b: if_icmpeq 2414
   // 240e: iinc 13 1
   // 2411: goto 23ea
   // 2414: iload 12
   // 2416: istore 11
   // 2418: iload 10
   // 241a: iload 11
   // 241c: invokestatic java/lang/Math.max (II)I
   // 241f: i2d
   // 2420: ldc2_w 32767.0
   // 2423: ddiv
   // 2424: dstore 17
   // 2426: aload 0
   // 2427: ldc_w "crossfade with normalisation: the overlap of two loud songs never passes -0.5 dBFS"
   // 242a: dload 17
   // 242c: ldc2_w 0.9441600275993347
   // 242f: dcmpg
   // 2430: ifgt 2437
   // 2433: bipush 1
   // 2434: goto 2438
   // 2437: bipush 0
   // 2438: dload 17
   // 243a: invokedynamic makeConcatWithConstants (D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "peak \u0001" ]
   // 243f: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 2442: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2445: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$19$3 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 244a: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 244d: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 2450: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 2453: nop
   // 2454: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2457: pop
   // 2458: bipush 0
   // 2459: istore 2
   // 245a: new java/util/Random
   // 245d: dup
   // 245e: ldc2_w 6
   // 2461: invokespecial java/util/Random.<init> (J)V
   // 2464: astore 3
   // 2465: bipush 0
   // 2466: istore 4
   // 2468: bipush 60
   // 246a: istore 5
   // 246c: bipush 0
   // 246d: istore 6
   // 246f: iload 6
   // 2471: iload 5
   // 2473: if_icmpge 25d1
   // 2476: iload 6
   // 2478: istore 7
   // 247a: bipush 0
   // 247b: istore 8
   // 247d: new com/auralys/desktop/SynthSource
   // 2480: dup
   // 2481: ldc_w 44100
   // 2484: ldc2_w 132300
   // 2487: ldc2_w 440.0
   // 248a: ldc2_w 0.5
   // 248d: lconst_0
   // 248e: bipush 4
   // 248f: aconst_null
   // 2490: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 2493: aconst_null
   // 2494: bipush 8
   // 2496: aconst_null
   // 2497: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 249a: astore 9
   // 249c: new com/auralys/desktop/SynthSource
   // 249f: dup
   // 24a0: ldc_w 44100
   // 24a3: ldc2_w 132300
   // 24a6: ldc2_w 660.0
   // 24a9: ldc2_w 0.4
   // 24ac: lconst_0
   // 24ad: bipush 4
   // 24ae: aconst_null
   // 24af: invokestatic com/auralys/desktop/DevGaplessTestKt.tone$default (DDJILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
   // 24b2: aconst_null
   // 24b3: bipush 8
   // 24b5: aconst_null
   // 24b6: invokespecial com/auralys/desktop/SynthSource.<init> (IJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 24b9: astore 10
   // 24bb: new com/auralys/desktop/Events
   // 24be: dup
   // 24bf: invokespecial com/auralys/desktop/Events.<init> ()V
   // 24c2: astore 11
   // 24c4: new com/auralys/desktop/FakeLine
   // 24c7: dup
   // 24c8: ldc2_w 2.0
   // 24cb: invokespecial com/auralys/desktop/FakeLine.<init> (D)V
   // 24ce: astore 12
   // 24d0: aload 9
   // 24d2: checkcast com/auralys/desktop/PcmSource
   // 24d5: new com/auralys/desktop/Fx
   // 24d8: dup
   // 24d9: fconst_0
   // 24da: fconst_0
   // 24db: bipush 0
   // 24dc: bipush 0
   // 24dd: bipush 15
   // 24df: aconst_null
   // 24e0: invokespecial com/auralys/desktop/Fx.<init> (FFZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 24e3: dconst_1
   // 24e4: dconst_1
   // 24e5: bipush 10
   // 24e7: istore 13
   // 24e9: dstore 14
   // 24eb: dstore 16
   // 24ed: astore 18
   // 24ef: astore 19
   // 24f1: new java/util/ArrayList
   // 24f4: dup
   // 24f5: iload 13
   // 24f7: invokespecial java/util/ArrayList.<init> (I)V
   // 24fa: astore 22
   // 24fc: bipush 0
   // 24fd: istore 23
   // 24ff: iload 23
   // 2501: iload 13
   // 2503: if_icmpge 2526
   // 2506: iload 23
   // 2508: istore 24
   // 250a: aload 22
   // 250c: iload 24
   // 250e: istore 25
   // 2510: astore 26
   // 2512: bipush 0
   // 2513: istore 27
   // 2515: fconst_0
   // 2516: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 2519: aload 26
   // 251b: swap
   // 251c: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 251f: pop
   // 2520: iinc 23 1
   // 2523: goto 24ff
   // 2526: aload 22
   // 2528: checkcast java/util/List
   // 252b: astore 26
   // 252d: aload 19
   // 252f: aload 18
   // 2531: dload 16
   // 2533: dload 14
   // 2535: aload 26
   // 2537: aload 11
   // 2539: ldc "A"
   // 253b: aconst_null
   // 253c: bipush 2
   // 253d: aconst_null
   // 253e: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 2541: aconst_null
   // 2542: bipush 0
   // 2543: aload 12
   // 2545: invokedynamic invoke (Lcom/auralys/desktop/FakeLine;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$20$0$1 (Lcom/auralys/desktop/FakeLine;Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine;, (Ljavax/sound/sampled/AudioFormat;)Ljavax/sound/sampled/SourceDataLine; ]
   // 254a: astore 111
   // 254c: istore 112
   // 254e: astore 113
   // 2550: astore 114
   // 2552: astore 115
   // 2554: dstore 116
   // 2556: dstore 118
   // 2558: astore 120
   // 255a: astore 121
   // 255c: new com/auralys/desktop/PcmSession
   // 255f: dup
   // 2560: aload 121
   // 2562: aload 120
   // 2564: dload 118
   // 2566: dload 116
   // 2568: aload 115
   // 256a: aload 114
   // 256c: aload 113
   // 256e: iload 112
   // 2570: aload 111
   // 2572: invokespecial com/auralys/desktop/PcmSession.<init> (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Fx;DDLjava/util/List;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;ZLkotlin/jvm/functions/Function1;)V
   // 2575: astore 28
   // 2577: aload 28
   // 2579: aload 10
   // 257b: checkcast com/auralys/desktop/PcmSource
   // 257e: aload 11
   // 2580: ldc "B"
   // 2582: aconst_null
   // 2583: bipush 2
   // 2584: aconst_null
   // 2585: invokestatic com/auralys/desktop/Events.callbacks$default (Lcom/auralys/desktop/Events;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Lcom/auralys/desktop/Engine$Callbacks;
   // 2588: aconst_null
   // 2589: bipush 0
   // 258a: invokevirtual com/auralys/desktop/PcmSession.newTrack$AuralysDesktop_app (Lcom/auralys/desktop/PcmSource;Lcom/auralys/desktop/Engine$Callbacks;Ljava/lang/Double;Z)Lcom/auralys/desktop/PcmTrack;
   // 258d: astore 13
   // 258f: aload 28
   // 2591: aload 13
   // 2593: invokevirtual com/auralys/desktop/PcmSession.offerNext$AuralysDesktop_app (Lcom/auralys/desktop/PcmTrack;)Z
   // 2596: pop
   // 2597: aload 28
   // 2599: invokevirtual com/auralys/desktop/PcmSession.start ()V
   // 259c: ldc2_w 300
   // 259f: aload 3
   // 25a0: sipush 900
   // 25a3: invokevirtual java/util/Random.nextInt (I)I
   // 25a6: i2l
   // 25a7: ladd
   // 25a8: invokestatic java/lang/Thread.sleep (J)V
   // 25ab: aload 28
   // 25ad: invokevirtual com/auralys/desktop/PcmSession.shutdown ()V
   // 25b0: aload 28
   // 25b2: ldc2_w 3000
   // 25b5: invokevirtual com/auralys/desktop/PcmSession.join (J)V
   // 25b8: aload 28
   // 25ba: invokevirtual com/auralys/desktop/PcmSession.isAlive ()Z
   // 25bd: ifeq 25ca
   // 25c0: iload 4
   // 25c2: istore 22
   // 25c4: iload 22
   // 25c6: bipush 1
   // 25c7: iadd
   // 25c8: istore 4
   // 25ca: nop
   // 25cb: iinc 6 1
   // 25ce: goto 246f
   // 25d1: ldc2_w 500
   // 25d4: invokestatic java/lang/Thread.sleep (J)V
   // 25d7: invokestatic java/lang/Thread.getAllStackTraces ()Ljava/util/Map;
   // 25da: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
   // 25df: checkcast java/lang/Iterable
   // 25e2: astore 6
   // 25e4: bipush 0
   // 25e5: istore 7
   // 25e7: aload 6
   // 25e9: instanceof java/util/Collection
   // 25ec: ifeq 2600
   // 25ef: aload 6
   // 25f1: checkcast java/util/Collection
   // 25f4: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 25f9: ifeq 2600
   // 25fc: bipush 0
   // 25fd: goto 2665
   // 2600: bipush 0
   // 2601: istore 8
   // 2603: aload 6
   // 2605: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 260a: astore 9
   // 260c: aload 9
   // 260e: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2613: ifeq 2663
   // 2616: aload 9
   // 2618: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 261d: astore 10
   // 261f: aload 10
   // 2621: checkcast java/lang/Thread
   // 2624: astore 11
   // 2626: bipush 0
   // 2627: istore 12
   // 2629: aload 11
   // 262b: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
   // 262e: ldc_w "auralys-audio"
   // 2631: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2634: ifne 2645
   // 2637: aload 11
   // 2639: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
   // 263c: ldc_w "auralys-decode"
   // 263f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2642: ifeq 2651
   // 2645: aload 11
   // 2647: invokevirtual java/lang/Thread.isAlive ()Z
   // 264a: ifeq 2651
   // 264d: bipush 1
   // 264e: goto 2652
   // 2651: bipush 0
   // 2652: ifeq 260c
   // 2655: iinc 8 1
   // 2658: iload 8
   // 265a: ifge 260c
   // 265d: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 2660: goto 260c
   // 2663: iload 8
   // 2665: istore 5
   // 2667: aload 0
   // 2668: ldc_w "crossfade: stopping at random moments around an overlap leaves no audio or decode thread behind (60 rounds)"
   // 266b: iload 4
   // 266d: ifne 2679
   // 2670: iload 5
   // 2672: ifne 2679
   // 2675: bipush 1
   // 2676: goto 267a
   // 2679: bipush 0
   // 267a: iload 4
   // 267c: iload 5
   // 267e: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "leaked \u0001 stray threads \u0001" ]
   // 2683: invokevirtual com/auralys/desktop/Checks2.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 2686: nop
   // 2687: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 268a: pop
   // 268b: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 268e: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevGaplessTestKt.gaplessTest$lambda$21 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 2693: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 2696: getstatic com/auralys/desktop/Engine.INSTANCE Lcom/auralys/desktop/Engine;
   // 2699: invokevirtual com/auralys/desktop/Engine.syncPrefs ()V
   // 269c: aload 0
   // 269d: invokevirtual com/auralys/desktop/Checks2.getFails ()I
   // 26a0: ifne 26af
   // 26a3: aload 0
   // 26a4: invokevirtual com/auralys/desktop/Checks2.getTotal ()I
   // 26a7: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "GAPLESS TEST PASS (\u0001 checks)" ]
   // 26ac: goto 26bc
   // 26af: aload 0
   // 26b0: invokevirtual com/auralys/desktop/Checks2.getFails ()I
   // 26b3: aload 0
   // 26b4: invokevirtual com/auralys/desktop/Checks2.getTotal ()I
   // 26b7: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "GAPLESS TEST FAIL (\u0001 of \u0001 checks)" ]
   // 26bc: astore 2
   // 26bd: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 26c0: aload 2
   // 26c1: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 26c4: aload 0
   // 26c5: invokevirtual com/auralys/desktop/Checks2.getFails ()I
   // 26c8: ifne 26cf
   // 26cb: bipush 0
   // 26cc: goto 26d0
   // 26cf: bipush 1
   // 26d0: invokestatic java/lang/System.exit (I)V
   // 26d3: new java/lang/RuntimeException
   // 26d6: dup
   // 26d7: ldc_w "System.exit returned normally, while it was supposed to halt JVM."
   // 26da: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
   // 26dd: athrow
}

fun `gaplessTest$lambda$6$shape`(lead: Long, body: Long, n: Long): Float {
   return if (n < lead)
      0.0F
      else
      (if (n < lead + body) (float)(Math.min(1.0, (double)(n - lead) / 441.0) * 0.5 * Math.sin(2764.601535159018 * (double)(n - lead) / (double)'걄')) else 0.0F);
}

fun `gaplessTest$refMix`(a: (java.lang.Long?) -> java.lang.Float, b: (java.lang.Long?) -> java.lang.Float, startA: Int, total: Int, bFrames: Long): FloatArray {
   val blocks: Int = (total + 1023) / 1024;
   val out: FloatArray = new float[(int)(startA + bFrames)];

   for (int k = 0; k < startA; k++) {
      out[k] = (a.invoke((long)k) as java.lang.Number).floatValue();
   }

   for (int j = 0; j < blocks; j++) {
      var bL: Int = 0;

      val i: FloatArray;
      for (i = new float[1024]; bL < 1024; bL++) {
         i[bL] = (a.invoke((long)startA + (long)var14 * 1024L + (long)bL) as java.lang.Number).floatValue();
      }

      val aL: FloatArray = i;
      var var17: Int = 0;

      val at: FloatArray;
      for (at = new float[1024]; var17 < 1024; var17++) {
         at[var17] = (b.invoke((long)var14 * 1024L + (long)var17) as java.lang.Number).floatValue();
      }

      val var10000: Crossfade = Crossfade.INSTANCE;
      val var10002: FloatArray = Arrays.copyOf(i, i.length);
      val var10004: FloatArray = Arrays.copyOf(at, at.length);
      var10000.mixInto(i, var10002, at, var10004, 1024, var14 * 1024, total);

      for (int ix = 0; ix < 1024; ix++) {
         val var19: Int = startA + var14 * 1024 + ix;
         if (startA + var14 * 1024 + ix < out.length) {
            out[var19] = aL[ix];
         }
      }
   }

   var var15: Int = startA + blocks * 1024;

   for (int var16 = out.length; k < var16; k++) {
      out[var15] = (b.invoke((long)(var15 - startA)) as java.lang.Number).floatValue();
   }

   return out;
}

fun `tone$lambda$0`(`$amp`: Double, `$hz`: Double, `$from`: Long, n: Long): Float {
   return (float)(`$amp` * Math.sin((Math.PI * 2) * `$hz` * (double)(n + `$from`) / (double)'걄'));
}

fun `playQueue$lambda$2`(`$line`: FakeLine, it: AudioFormat): SourceDataLine {
   return `$line`;
}

fun `playQueue$lambda$0`(): Boolean {
   return true;
}

fun `gaplessTest$lambda$0`(it: Settings): Settings {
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
      -129,
      -1537,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$2$0`(): Boolean {
   return false;
}

fun `gaplessTest$lambda$3$1`(it: AudioFormat): SourceDataLine {
   return new FakeLine(0.0, 1, null);
}

fun `gaplessTest$lambda$5$0`(it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      true,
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
      -129,
      -1,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$5$3`(it: Settings): Settings {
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
      -129,
      -1,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$6$0`(`$lead`: Long, `$body`: Long, `$tail`: Long): SynthSource {
   return new SynthSource(44100, `$lead` + `$body` + `$tail`, (new Function1<java.lang.Long, java.lang.Float>(`$lead`, `$body`) {
      {
         super(1, Kotlin::class.java, "shape", "gaplessTest$lambda$6$shape(JJJ)F", 0);
         this.$lead = `$lead`;
         this.$body = `$body`;
      }

      public final java.lang.Float invoke(long p0) {
         return DevGaplessTestKt.access$gaplessTest$lambda$6$shape(this.$lead, this.$body, p0);
      }
   }) as Function1, null, 8, null);
}

fun `gaplessTest$lambda$6$2`(`$line`: FakeLine, it: AudioFormat): SourceDataLine {
   return `$line`;
}

fun `gaplessTest$lambda$7$0`(`$lead`: Long, n: Long): Float {
   return if (n < `$lead`) 0.0F else 0.1F * (float)Math.sin(1884.9555921538758 * (double)n / (double)'걄');
}

fun `gaplessTest$lambda$7$2`(`$line`: FakeLine, it: AudioFormat): SourceDataLine {
   return `$line`;
}

fun `gaplessTest$lambda$7$3`(n: Long): Float {
   return (float)(0.0105 * Math.sin(1884.9555921538758 * (double)n / (double)'걄'));
}

fun `gaplessTest$lambda$7$5`(`$line2`: FakeLine, it: AudioFormat): SourceDataLine {
   return `$line2`;
}

fun `gaplessTest$lambda$7$6$0`(n: Long): Float {
   return (float)(0.0105 * Math.sin(1884.9555921538758 * (double)n / (double)'걄'));
}

fun `gaplessTest$lambda$7$6`(): PcmSource {
   return new SynthSource(44100, 882000L, DevGaplessTestKt::gaplessTest$lambda$7$6$0, null, 8, null);
}

fun `gaplessTest$lambda$7$7$0`(it: Long): Float {
   return 0.0F;
}

fun `gaplessTest$lambda$7$7`(): PcmSource {
   return new SynthSource(44100, 882000L, DevGaplessTestKt::gaplessTest$lambda$7$7$0, null, 8, null);
}

fun `gaplessTest$lambda$8$0$0`(`$rnd`: Random, s: PcmSession): Unit {
   Thread.sleep(5L + (long)`$rnd`.nextInt(60));
   s.setPaused(true);
   Thread.sleep(20L);
   s.setPaused(false);
   return Unit.INSTANCE;
}

fun `gaplessTest$lambda$9$0$0`(`$rnd`: Random, s: PcmSession): Unit {
   Thread.sleep(300L + (long)`$rnd`.nextInt(200));
   s.requestSeek(if (`$rnd`.nextBoolean()) 1700L else 0L);
   return Unit.INSTANCE;
}

fun `gaplessTest$lambda$10$0$1`(`$line`: FakeLine, it: AudioFormat): SourceDataLine {
   return `$line`;
}

fun `gaplessTest$lambda$12`(it: Settings): Settings {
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
      2,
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
      -129,
      -1025,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$14$0`(it: Settings): Settings {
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
      12,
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
      -1,
      -1025,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$14$1`(it: Settings): Settings {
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
      2,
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
      -1,
      -1025,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$15$0`(): Boolean {
   return false;
}

fun `gaplessTest$lambda$16$0$0`(`$rnd`: Random, s: PcmSession): Unit {
   while (s.getLastFade$AuralysDesktop_app() == null && s.isAlive()) {
      Thread.sleep(1L);
   }

   Thread.sleep((long)`$rnd`.nextInt(60));
   s.setPaused(true);
   Thread.sleep(25L);
   s.setPaused(false);
   return Unit.INSTANCE;
}

fun `gaplessTest$lambda$17$0$0`(`$rnd`: Random, s: PcmSession): Unit {
   while (s.getLastFade$AuralysDesktop_app() == null && s.isAlive()) {
      Thread.sleep(1L);
   }

   Thread.sleep((long)`$rnd`.nextInt(80));
   s.requestSeek(if (`$rnd`.nextBoolean()) 0L else 3000L);
   return Unit.INSTANCE;
}

fun `gaplessTest$lambda$19$0`(it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      true,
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
      -129,
      -1,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$19$3`(it: Settings): Settings {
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
      -129,
      -1,
      -1,
      1023,
      null
   );
}

fun `gaplessTest$lambda$20$0$1`(`$line`: FakeLine, it: AudioFormat): SourceDataLine {
   return `$line`;
}

fun `gaplessTest$lambda$21`(it: Settings): Settings {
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
      -1,
      -1025,
      -1,
      1023,
      null
   );
}

@JvmSynthetic
fun `access$gaplessTest$lambda$6$shape`(lead: Long, body: Long, n: Long): Float {
   return gaplessTest$lambda$6$shape(lead, body, n);
}
