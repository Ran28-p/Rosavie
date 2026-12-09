
package com.auralys.desktop

import java.io.File
import java.util.ArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlin.jvm.internal.Ref.LongRef
import kotlinx.serialization.json.JsonBuilder

public fun systemTest() {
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
   // 0000: new java/io/File
   // 0003: dup
   // 0004: ldc "java.io.tmpdir"
   // 0006: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 0009: invokestatic java/lang/System.nanoTime ()J
   // 000c: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "auralys-systemtest-\u0001" ]
   // 0011: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 0014: astore 0
   // 0015: aload 0
   // 0016: invokevirtual java/io/File.mkdirs ()Z
   // 0019: pop
   // 001a: ldc "auralys.data"
   // 001c: new java/io/File
   // 001f: dup
   // 0020: aload 0
   // 0021: ldc "data"
   // 0023: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 0026: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 0029: invokestatic java/lang/System.setProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 002c: pop
   // 002d: new java/io/File
   // 0030: dup
   // 0031: aload 0
   // 0032: ldc "data"
   // 0034: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 0037: invokevirtual java/io/File.mkdirs ()Z
   // 003a: pop
   // 003b: new java/io/File
   // 003e: dup
   // 003f: new java/io/File
   // 0042: dup
   // 0043: aload 0
   // 0044: ldc "data"
   // 0046: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 0049: ldc "settings.json"
   // 004b: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 004e: ldc "{\"skin\":\"PAPER\",\"appearance\":\"LIGHT\",\"volume\":0.4,\"zoom\":110,\"somethingFromTheFuture\":1}"
   // 0050: aconst_null
   // 0051: bipush 2
   // 0052: aconst_null
   // 0053: invokestatic kotlin/io/FilesKt.writeText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
   // 0056: ldc "AURALYS SYSTEM TEST: global keys, tray, autostart, keep awake, settings (fake OS layers, fake clock, throw-away registry key; no hotkey, tray icon or window is created)"
   // 0058: astore 1
   // 0059: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 005c: aload 1
   // 005d: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 0060: new kotlin/jvm/internal/Ref$IntRef
   // 0063: dup
   // 0064: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 0067: astore 1
   // 0068: nop
   // 0069: ldc "hotkey table"
   // 006b: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 006e: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 0071: invokevirtual com/auralys/desktop/HotkeyTable.getAll ()Ljava/util/List;
   // 0074: astore 2
   // 0075: aload 1
   // 0076: ldc "ids are unique"
   // 0078: aload 2
   // 0079: checkcast java/lang/Iterable
   // 007c: astore 3
   // 007d: astore 24
   // 007f: astore 23
   // 0081: bipush 0
   // 0082: istore 4
   // 0084: aload 3
   // 0085: astore 5
   // 0087: new java/util/ArrayList
   // 008a: dup
   // 008b: aload 3
   // 008c: bipush 10
   // 008e: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0091: invokespecial java/util/ArrayList.<init> (I)V
   // 0094: checkcast java/util/Collection
   // 0097: astore 6
   // 0099: bipush 0
   // 009a: istore 7
   // 009c: aload 5
   // 009e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 00a3: astore 8
   // 00a5: aload 8
   // 00a7: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 00ac: ifeq 00dd
   // 00af: aload 8
   // 00b1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 00b6: astore 9
   // 00b8: aload 6
   // 00ba: aload 9
   // 00bc: checkcast com/auralys/desktop/HotkeySpec
   // 00bf: astore 10
   // 00c1: astore 25
   // 00c3: bipush 0
   // 00c4: istore 11
   // 00c6: aload 10
   // 00c8: invokevirtual com/auralys/desktop/HotkeySpec.getId ()I
   // 00cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 00ce: astore 26
   // 00d0: aload 25
   // 00d2: aload 26
   // 00d4: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 00d9: pop
   // 00da: goto 00a5
   // 00dd: aload 6
   // 00df: checkcast java/util/List
   // 00e2: nop
   // 00e3: astore 25
   // 00e5: aload 23
   // 00e7: aload 24
   // 00e9: aload 25
   // 00eb: checkcast java/lang/Iterable
   // 00ee: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 00f1: invokeinterface java/util/Set.size ()I 1
   // 00f6: aload 2
   // 00f7: invokeinterface java/util/List.size ()I 1
   // 00fc: if_icmpne 0103
   // 00ff: bipush 1
   // 0100: goto 0104
   // 0103: bipush 0
   // 0104: aconst_null
   // 0105: bipush 8
   // 0107: aconst_null
   // 0108: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 010b: aload 1
   // 010c: ldc "media keys: play/pause 0xB3, next 0xB0, previous 0xB1, stop 0xB2"
   // 010e: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 0111: bipush 1
   // 0112: invokevirtual com/auralys/desktop/HotkeyTable.byId (I)Lcom/auralys/desktop/HotkeySpec;
   // 0115: astore 3
   // 0116: aload 3
   // 0117: dup
   // 0118: ifnull 012c
   // 011b: invokevirtual com/auralys/desktop/HotkeySpec.getVk ()I
   // 011e: sipush 179
   // 0121: if_icmpne 0128
   // 0124: bipush 1
   // 0125: goto 012e
   // 0128: bipush 0
   // 0129: goto 012e
   // 012c: pop
   // 012d: bipush 0
   // 012e: ifeq 019e
   // 0131: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 0134: bipush 2
   // 0135: invokevirtual com/auralys/desktop/HotkeyTable.byId (I)Lcom/auralys/desktop/HotkeySpec;
   // 0138: astore 3
   // 0139: aload 3
   // 013a: dup
   // 013b: ifnull 014f
   // 013e: invokevirtual com/auralys/desktop/HotkeySpec.getVk ()I
   // 0141: sipush 176
   // 0144: if_icmpne 014b
   // 0147: bipush 1
   // 0148: goto 0151
   // 014b: bipush 0
   // 014c: goto 0151
   // 014f: pop
   // 0150: bipush 0
   // 0151: ifeq 019e
   // 0154: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 0157: bipush 3
   // 0158: invokevirtual com/auralys/desktop/HotkeyTable.byId (I)Lcom/auralys/desktop/HotkeySpec;
   // 015b: astore 3
   // 015c: aload 3
   // 015d: dup
   // 015e: ifnull 0172
   // 0161: invokevirtual com/auralys/desktop/HotkeySpec.getVk ()I
   // 0164: sipush 177
   // 0167: if_icmpne 016e
   // 016a: bipush 1
   // 016b: goto 0174
   // 016e: bipush 0
   // 016f: goto 0174
   // 0172: pop
   // 0173: bipush 0
   // 0174: ifeq 019e
   // 0177: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 017a: bipush 4
   // 017b: invokevirtual com/auralys/desktop/HotkeyTable.byId (I)Lcom/auralys/desktop/HotkeySpec;
   // 017e: astore 3
   // 017f: aload 3
   // 0180: dup
   // 0181: ifnull 0195
   // 0184: invokevirtual com/auralys/desktop/HotkeySpec.getVk ()I
   // 0187: sipush 178
   // 018a: if_icmpne 0191
   // 018d: bipush 1
   // 018e: goto 0197
   // 0191: bipush 0
   // 0192: goto 0197
   // 0195: pop
   // 0196: bipush 0
   // 0197: ifeq 019e
   // 019a: bipush 1
   // 019b: goto 019f
   // 019e: bipush 0
   // 019f: aconst_null
   // 01a0: bipush 8
   // 01a2: aconst_null
   // 01a3: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 01a6: aload 1
   // 01a7: ldc "media keys have no modifier except NOREPEAT"
   // 01a9: aload 2
   // 01aa: checkcast java/lang/Iterable
   // 01ad: astore 3
   // 01ae: astore 24
   // 01b0: astore 23
   // 01b2: bipush 0
   // 01b3: istore 4
   // 01b5: aload 3
   // 01b6: astore 5
   // 01b8: new java/util/ArrayList
   // 01bb: dup
   // 01bc: invokespecial java/util/ArrayList.<init> ()V
   // 01bf: checkcast java/util/Collection
   // 01c2: astore 6
   // 01c4: bipush 0
   // 01c5: istore 7
   // 01c7: aload 5
   // 01c9: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 01ce: astore 8
   // 01d0: aload 8
   // 01d2: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 01d7: ifeq 020d
   // 01da: aload 8
   // 01dc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 01e1: astore 9
   // 01e3: aload 9
   // 01e5: checkcast com/auralys/desktop/HotkeySpec
   // 01e8: astore 10
   // 01ea: bipush 0
   // 01eb: istore 11
   // 01ed: aload 10
   // 01ef: invokevirtual com/auralys/desktop/HotkeySpec.getGroup ()Lcom/auralys/desktop/HotGroup;
   // 01f2: getstatic com/auralys/desktop/HotGroup.MEDIA Lcom/auralys/desktop/HotGroup;
   // 01f5: if_acmpne 01fc
   // 01f8: bipush 1
   // 01f9: goto 01fd
   // 01fc: bipush 0
   // 01fd: ifeq 01d0
   // 0200: aload 6
   // 0202: aload 9
   // 0204: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0209: pop
   // 020a: goto 01d0
   // 020d: aload 6
   // 020f: checkcast java/util/List
   // 0212: nop
   // 0213: astore 25
   // 0215: aload 23
   // 0217: aload 24
   // 0219: aload 25
   // 021b: checkcast java/lang/Iterable
   // 021e: astore 3
   // 021f: astore 24
   // 0221: astore 23
   // 0223: bipush 0
   // 0224: istore 4
   // 0226: aload 3
   // 0227: instanceof java/util/Collection
   // 022a: ifeq 023d
   // 022d: aload 3
   // 022e: checkcast java/util/Collection
   // 0231: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0236: ifeq 023d
   // 0239: bipush 1
   // 023a: goto 027a
   // 023d: aload 3
   // 023e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0243: astore 5
   // 0245: aload 5
   // 0247: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 024c: ifeq 0279
   // 024f: aload 5
   // 0251: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0256: astore 6
   // 0258: aload 6
   // 025a: checkcast com/auralys/desktop/HotkeySpec
   // 025d: astore 7
   // 025f: bipush 0
   // 0260: istore 8
   // 0262: aload 7
   // 0264: invokevirtual com/auralys/desktop/HotkeySpec.getModifiers ()I
   // 0267: sipush 16384
   // 026a: if_icmpne 0271
   // 026d: bipush 1
   // 026e: goto 0272
   // 0271: bipush 0
   // 0272: ifne 0245
   // 0275: bipush 0
   // 0276: goto 027a
   // 0279: bipush 1
   // 027a: istore 25
   // 027c: aload 23
   // 027e: aload 24
   // 0280: iload 25
   // 0282: aconst_null
   // 0283: bipush 8
   // 0285: aconst_null
   // 0286: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0289: aload 1
   // 028a: ldc "global keys are Ctrl+Alt+Space/Right/Left/Up/Down"
   // 028c: aload 2
   // 028d: checkcast java/lang/Iterable
   // 0290: astore 3
   // 0291: astore 24
   // 0293: astore 23
   // 0295: bipush 0
   // 0296: istore 4
   // 0298: aload 3
   // 0299: astore 5
   // 029b: new java/util/ArrayList
   // 029e: dup
   // 029f: invokespecial java/util/ArrayList.<init> ()V
   // 02a2: checkcast java/util/Collection
   // 02a5: astore 6
   // 02a7: bipush 0
   // 02a8: istore 7
   // 02aa: aload 5
   // 02ac: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 02b1: astore 8
   // 02b3: aload 8
   // 02b5: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 02ba: ifeq 02f0
   // 02bd: aload 8
   // 02bf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 02c4: astore 9
   // 02c6: aload 9
   // 02c8: checkcast com/auralys/desktop/HotkeySpec
   // 02cb: astore 10
   // 02cd: bipush 0
   // 02ce: istore 11
   // 02d0: aload 10
   // 02d2: invokevirtual com/auralys/desktop/HotkeySpec.getGroup ()Lcom/auralys/desktop/HotGroup;
   // 02d5: getstatic com/auralys/desktop/HotGroup.GLOBAL Lcom/auralys/desktop/HotGroup;
   // 02d8: if_acmpne 02df
   // 02db: bipush 1
   // 02dc: goto 02e0
   // 02df: bipush 0
   // 02e0: ifeq 02b3
   // 02e3: aload 6
   // 02e5: aload 9
   // 02e7: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 02ec: pop
   // 02ed: goto 02b3
   // 02f0: aload 6
   // 02f2: checkcast java/util/List
   // 02f5: nop
   // 02f6: astore 25
   // 02f8: aload 23
   // 02fa: aload 24
   // 02fc: aload 25
   // 02fe: checkcast java/lang/Iterable
   // 0301: astore 3
   // 0302: astore 24
   // 0304: astore 23
   // 0306: bipush 0
   // 0307: istore 4
   // 0309: aload 3
   // 030a: astore 5
   // 030c: new java/util/ArrayList
   // 030f: dup
   // 0310: aload 3
   // 0311: bipush 10
   // 0313: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0316: invokespecial java/util/ArrayList.<init> (I)V
   // 0319: checkcast java/util/Collection
   // 031c: astore 6
   // 031e: bipush 0
   // 031f: istore 7
   // 0321: aload 5
   // 0323: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0328: astore 8
   // 032a: aload 8
   // 032c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0331: ifeq 0362
   // 0334: aload 8
   // 0336: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 033b: astore 9
   // 033d: aload 6
   // 033f: aload 9
   // 0341: checkcast com/auralys/desktop/HotkeySpec
   // 0344: astore 10
   // 0346: astore 25
   // 0348: bipush 0
   // 0349: istore 11
   // 034b: aload 10
   // 034d: invokevirtual com/auralys/desktop/HotkeySpec.getVk ()I
   // 0350: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0353: astore 26
   // 0355: aload 25
   // 0357: aload 26
   // 0359: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 035e: pop
   // 035f: goto 032a
   // 0362: aload 6
   // 0364: checkcast java/util/List
   // 0367: nop
   // 0368: astore 25
   // 036a: aload 23
   // 036c: aload 24
   // 036e: aload 25
   // 0370: bipush 5
   // 0371: anewarray 137
   // 0374: astore 3
   // 0375: aload 3
   // 0376: bipush 0
   // 0377: bipush 32
   // 0379: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 037c: aastore
   // 037d: aload 3
   // 037e: bipush 1
   // 037f: bipush 39
   // 0381: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0384: aastore
   // 0385: aload 3
   // 0386: bipush 2
   // 0387: bipush 37
   // 0389: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 038c: aastore
   // 038d: aload 3
   // 038e: bipush 3
   // 038f: bipush 38
   // 0391: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0394: aastore
   // 0395: aload 3
   // 0396: bipush 4
   // 0397: bipush 40
   // 0399: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 039c: aastore
   // 039d: aload 3
   // 039e: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 03a1: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 03a4: ifeq 0487
   // 03a7: aload 2
   // 03a8: checkcast java/lang/Iterable
   // 03ab: astore 3
   // 03ac: astore 24
   // 03ae: astore 23
   // 03b0: bipush 0
   // 03b1: istore 4
   // 03b3: aload 3
   // 03b4: astore 5
   // 03b6: new java/util/ArrayList
   // 03b9: dup
   // 03ba: invokespecial java/util/ArrayList.<init> ()V
   // 03bd: checkcast java/util/Collection
   // 03c0: astore 6
   // 03c2: bipush 0
   // 03c3: istore 7
   // 03c5: aload 5
   // 03c7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 03cc: astore 8
   // 03ce: aload 8
   // 03d0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 03d5: ifeq 040b
   // 03d8: aload 8
   // 03da: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 03df: astore 9
   // 03e1: aload 9
   // 03e3: checkcast com/auralys/desktop/HotkeySpec
   // 03e6: astore 10
   // 03e8: bipush 0
   // 03e9: istore 11
   // 03eb: aload 10
   // 03ed: invokevirtual com/auralys/desktop/HotkeySpec.getGroup ()Lcom/auralys/desktop/HotGroup;
   // 03f0: getstatic com/auralys/desktop/HotGroup.GLOBAL Lcom/auralys/desktop/HotGroup;
   // 03f3: if_acmpne 03fa
   // 03f6: bipush 1
   // 03f7: goto 03fb
   // 03fa: bipush 0
   // 03fb: ifeq 03ce
   // 03fe: aload 6
   // 0400: aload 9
   // 0402: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0407: pop
   // 0408: goto 03ce
   // 040b: aload 6
   // 040d: checkcast java/util/List
   // 0410: nop
   // 0411: astore 25
   // 0413: aload 23
   // 0415: aload 24
   // 0417: aload 25
   // 0419: checkcast java/lang/Iterable
   // 041c: astore 3
   // 041d: astore 24
   // 041f: astore 23
   // 0421: bipush 0
   // 0422: istore 4
   // 0424: aload 3
   // 0425: instanceof java/util/Collection
   // 0428: ifeq 043b
   // 042b: aload 3
   // 042c: checkcast java/util/Collection
   // 042f: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0434: ifeq 043b
   // 0437: bipush 1
   // 0438: goto 0478
   // 043b: aload 3
   // 043c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0441: astore 5
   // 0443: aload 5
   // 0445: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 044a: ifeq 0477
   // 044d: aload 5
   // 044f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0454: astore 6
   // 0456: aload 6
   // 0458: checkcast com/auralys/desktop/HotkeySpec
   // 045b: astore 7
   // 045d: bipush 0
   // 045e: istore 8
   // 0460: aload 7
   // 0462: invokevirtual com/auralys/desktop/HotkeySpec.getModifiers ()I
   // 0465: bipush 3
   // 0466: iand
   // 0467: bipush 3
   // 0468: if_icmpne 046f
   // 046b: bipush 1
   // 046c: goto 0470
   // 046f: bipush 0
   // 0470: ifne 0443
   // 0473: bipush 0
   // 0474: goto 0478
   // 0477: bipush 1
   // 0478: istore 25
   // 047a: aload 23
   // 047c: aload 24
   // 047e: iload 25
   // 0480: ifeq 0487
   // 0483: bipush 1
   // 0484: goto 0488
   // 0487: bipush 0
   // 0488: aconst_null
   // 0489: bipush 8
   // 048b: aconst_null
   // 048c: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 048f: aload 1
   // 0490: ldc "only the volume keys repeat (no NOREPEAT flag)"
   // 0492: aload 2
   // 0493: checkcast java/lang/Iterable
   // 0496: astore 3
   // 0497: astore 24
   // 0499: astore 23
   // 049b: bipush 0
   // 049c: istore 4
   // 049e: aload 3
   // 049f: astore 5
   // 04a1: new java/util/ArrayList
   // 04a4: dup
   // 04a5: invokespecial java/util/ArrayList.<init> ()V
   // 04a8: checkcast java/util/Collection
   // 04ab: astore 6
   // 04ad: bipush 0
   // 04ae: istore 7
   // 04b0: aload 5
   // 04b2: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 04b7: astore 8
   // 04b9: aload 8
   // 04bb: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 04c0: ifeq 04eb
   // 04c3: aload 8
   // 04c5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 04ca: astore 9
   // 04cc: aload 9
   // 04ce: checkcast com/auralys/desktop/HotkeySpec
   // 04d1: astore 10
   // 04d3: bipush 0
   // 04d4: istore 11
   // 04d6: aload 10
   // 04d8: invokevirtual com/auralys/desktop/HotkeySpec.getRepeats ()Z
   // 04db: ifeq 04b9
   // 04de: aload 6
   // 04e0: aload 9
   // 04e2: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 04e7: pop
   // 04e8: goto 04b9
   // 04eb: aload 6
   // 04ed: checkcast java/util/List
   // 04f0: nop
   // 04f1: astore 25
   // 04f3: aload 23
   // 04f5: aload 24
   // 04f7: aload 25
   // 04f9: checkcast java/lang/Iterable
   // 04fc: astore 3
   // 04fd: astore 24
   // 04ff: astore 23
   // 0501: bipush 0
   // 0502: istore 4
   // 0504: aload 3
   // 0505: astore 5
   // 0507: new java/util/ArrayList
   // 050a: dup
   // 050b: aload 3
   // 050c: bipush 10
   // 050e: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0511: invokespecial java/util/ArrayList.<init> (I)V
   // 0514: checkcast java/util/Collection
   // 0517: astore 6
   // 0519: bipush 0
   // 051a: istore 7
   // 051c: aload 5
   // 051e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0523: astore 8
   // 0525: aload 8
   // 0527: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 052c: ifeq 055a
   // 052f: aload 8
   // 0531: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0536: astore 9
   // 0538: aload 6
   // 053a: aload 9
   // 053c: checkcast com/auralys/desktop/HotkeySpec
   // 053f: astore 10
   // 0541: astore 25
   // 0543: bipush 0
   // 0544: istore 11
   // 0546: aload 10
   // 0548: invokevirtual com/auralys/desktop/HotkeySpec.getAction ()Lcom/auralys/desktop/HotAction;
   // 054b: astore 26
   // 054d: aload 25
   // 054f: aload 26
   // 0551: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0556: pop
   // 0557: goto 0525
   // 055a: aload 6
   // 055c: checkcast java/util/List
   // 055f: nop
   // 0560: astore 25
   // 0562: aload 23
   // 0564: aload 24
   // 0566: aload 25
   // 0568: checkcast java/lang/Iterable
   // 056b: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 056e: bipush 2
   // 056f: anewarray 215
   // 0572: astore 3
   // 0573: aload 3
   // 0574: bipush 0
   // 0575: getstatic com/auralys/desktop/HotAction.VOLUME_UP Lcom/auralys/desktop/HotAction;
   // 0578: aastore
   // 0579: aload 3
   // 057a: bipush 1
   // 057b: getstatic com/auralys/desktop/HotAction.VOLUME_DOWN Lcom/auralys/desktop/HotAction;
   // 057e: aastore
   // 057f: aload 3
   // 0580: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 0583: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0586: ifeq 065f
   // 0589: aload 2
   // 058a: checkcast java/lang/Iterable
   // 058d: astore 3
   // 058e: astore 24
   // 0590: astore 23
   // 0592: bipush 0
   // 0593: istore 4
   // 0595: aload 3
   // 0596: astore 5
   // 0598: new java/util/ArrayList
   // 059b: dup
   // 059c: invokespecial java/util/ArrayList.<init> ()V
   // 059f: checkcast java/util/Collection
   // 05a2: astore 6
   // 05a4: bipush 0
   // 05a5: istore 7
   // 05a7: aload 5
   // 05a9: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 05ae: astore 8
   // 05b0: aload 8
   // 05b2: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 05b7: ifeq 05e2
   // 05ba: aload 8
   // 05bc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 05c1: astore 9
   // 05c3: aload 9
   // 05c5: checkcast com/auralys/desktop/HotkeySpec
   // 05c8: astore 10
   // 05ca: bipush 0
   // 05cb: istore 11
   // 05cd: aload 10
   // 05cf: invokevirtual com/auralys/desktop/HotkeySpec.getRepeats ()Z
   // 05d2: ifeq 05b0
   // 05d5: aload 6
   // 05d7: aload 9
   // 05d9: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 05de: pop
   // 05df: goto 05b0
   // 05e2: aload 6
   // 05e4: checkcast java/util/List
   // 05e7: nop
   // 05e8: astore 25
   // 05ea: aload 23
   // 05ec: aload 24
   // 05ee: aload 25
   // 05f0: checkcast java/lang/Iterable
   // 05f3: astore 3
   // 05f4: astore 24
   // 05f6: astore 23
   // 05f8: bipush 0
   // 05f9: istore 4
   // 05fb: aload 3
   // 05fc: instanceof java/util/Collection
   // 05ff: ifeq 0612
   // 0602: aload 3
   // 0603: checkcast java/util/Collection
   // 0606: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 060b: ifeq 0612
   // 060e: bipush 1
   // 060f: goto 0650
   // 0612: aload 3
   // 0613: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0618: astore 5
   // 061a: aload 5
   // 061c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0621: ifeq 064f
   // 0624: aload 5
   // 0626: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 062b: astore 6
   // 062d: aload 6
   // 062f: checkcast com/auralys/desktop/HotkeySpec
   // 0632: astore 7
   // 0634: bipush 0
   // 0635: istore 8
   // 0637: aload 7
   // 0639: invokevirtual com/auralys/desktop/HotkeySpec.getModifiers ()I
   // 063c: sipush 16384
   // 063f: iand
   // 0640: ifne 0647
   // 0643: bipush 1
   // 0644: goto 0648
   // 0647: bipush 0
   // 0648: ifne 061a
   // 064b: bipush 0
   // 064c: goto 0650
   // 064f: bipush 1
   // 0650: istore 25
   // 0652: aload 23
   // 0654: aload 24
   // 0656: iload 25
   // 0658: ifeq 065f
   // 065b: bipush 1
   // 065c: goto 0660
   // 065f: bipush 0
   // 0660: aconst_null
   // 0661: bipush 8
   // 0663: aconst_null
   // 0664: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0667: aload 1
   // 0668: ldc "wanted(): media only = 4, global only = 5, both = 9, none = 0"
   // 066a: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 066d: bipush 1
   // 066e: bipush 0
   // 066f: invokevirtual com/auralys/desktop/HotkeyTable.wanted (ZZ)Ljava/util/List;
   // 0672: invokeinterface java/util/List.size ()I 1
   // 0677: bipush 4
   // 0678: if_icmpne 06b2
   // 067b: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 067e: bipush 0
   // 067f: bipush 1
   // 0680: invokevirtual com/auralys/desktop/HotkeyTable.wanted (ZZ)Ljava/util/List;
   // 0683: invokeinterface java/util/List.size ()I 1
   // 0688: bipush 5
   // 0689: if_icmpne 06b2
   // 068c: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 068f: bipush 1
   // 0690: bipush 1
   // 0691: invokevirtual com/auralys/desktop/HotkeyTable.wanted (ZZ)Ljava/util/List;
   // 0694: invokeinterface java/util/List.size ()I 1
   // 0699: bipush 9
   // 069b: if_icmpne 06b2
   // 069e: getstatic com/auralys/desktop/HotkeyTable.INSTANCE Lcom/auralys/desktop/HotkeyTable;
   // 06a1: bipush 0
   // 06a2: bipush 0
   // 06a3: invokevirtual com/auralys/desktop/HotkeyTable.wanted (ZZ)Ljava/util/List;
   // 06a6: invokeinterface java/util/List.isEmpty ()Z 1
   // 06ab: ifeq 06b2
   // 06ae: bipush 1
   // 06af: goto 06b3
   // 06b2: bipush 0
   // 06b3: aconst_null
   // 06b4: bipush 8
   // 06b6: aconst_null
   // 06b7: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 06ba: ldc "hotkey service"
   // 06bc: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 06bf: bipush 0
   // 06c0: istore 3
   // 06c1: new com/auralys/desktop/FakeHotkeyApi
   // 06c4: dup
   // 06c5: invokespecial com/auralys/desktop/FakeHotkeyApi.<init> ()V
   // 06c8: astore 4
   // 06ca: new com/auralys/desktop/FakeActions
   // 06cd: dup
   // 06ce: invokespecial com/auralys/desktop/FakeActions.<init> ()V
   // 06d1: astore 5
   // 06d3: new kotlin/jvm/internal/Ref$LongRef
   // 06d6: dup
   // 06d7: invokespecial kotlin/jvm/internal/Ref$LongRef.<init> ()V
   // 06da: astore 6
   // 06dc: new java/util/ArrayList
   // 06df: dup
   // 06e0: invokespecial java/util/ArrayList.<init> ()V
   // 06e3: astore 7
   // 06e5: new java/util/ArrayList
   // 06e8: dup
   // 06e9: invokespecial java/util/ArrayList.<init> ()V
   // 06ec: astore 8
   // 06ee: new com/auralys/desktop/HotkeyService
   // 06f1: dup
   // 06f2: aload 4
   // 06f4: checkcast com/auralys/desktop/HotkeyApi
   // 06f7: aload 5
   // 06f9: checkcast com/auralys/desktop/PlayerActions
   // 06fc: aload 6
   // 06fe: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$0 (Lkotlin/jvm/internal/Ref$LongRef;)J, ()Ljava/lang/Long; ]
   // 0703: aload 7
   // 0705: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$1 (Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;, (Lkotlin/jvm/functions/Function0;)Lkotlin/Unit; ]
   // 070a: aload 8
   // 070c: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$2 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 0711: lconst_0
   // 0712: lconst_0
   // 0713: bipush 96
   // 0715: aconst_null
   // 0716: invokespecial com/auralys/desktop/HotkeyService.<init> (Lcom/auralys/desktop/HotkeyApi;Lcom/auralys/desktop/PlayerActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0719: astore 9
   // 071b: aload 9
   // 071d: bipush 1
   // 071e: bipush 0
   // 071f: bipush 0
   // 0720: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0723: aload 1
   // 0724: ldc_w "nothing wanted, nothing started: an idle Auralys leaves the media keys to other players"
   // 0727: aload 4
   // 0729: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStartCalls ()I
   // 072c: ifne 073e
   // 072f: aload 4
   // 0731: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0734: invokevirtual java/util/HashSet.isEmpty ()Z
   // 0737: ifeq 073e
   // 073a: bipush 1
   // 073b: goto 073f
   // 073e: bipush 0
   // 073f: aconst_null
   // 0740: bipush 8
   // 0742: aconst_null
   // 0743: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0746: aload 9
   // 0748: bipush 1
   // 0749: bipush 0
   // 074a: bipush 1
   // 074b: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 074e: aload 1
   // 074f: ldc_w "with a song in the queue the loop starts and the 4 media keys are registered"
   // 0752: aload 4
   // 0754: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStartCalls ()I
   // 0757: bipush 1
   // 0758: if_icmpne 0795
   // 075b: aload 4
   // 075d: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0760: bipush 4
   // 0761: anewarray 137
   // 0764: astore 10
   // 0766: aload 10
   // 0768: bipush 0
   // 0769: bipush 1
   // 076a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 076d: aastore
   // 076e: aload 10
   // 0770: bipush 1
   // 0771: bipush 2
   // 0772: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0775: aastore
   // 0776: aload 10
   // 0778: bipush 2
   // 0779: bipush 3
   // 077a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 077d: aastore
   // 077e: aload 10
   // 0780: bipush 3
   // 0781: bipush 4
   // 0782: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0785: aastore
   // 0786: aload 10
   // 0788: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 078b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 078e: ifeq 0795
   // 0791: bipush 1
   // 0792: goto 0796
   // 0795: bipush 0
   // 0796: aload 4
   // 0798: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 079b: invokevirtual java/util/HashSet.toString ()Ljava/lang/String;
   // 079e: dup
   // 079f: ldc_w "toString(...)"
   // 07a2: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 07a5: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 07a8: aload 9
   // 07aa: bipush 1
   // 07ab: bipush 1
   // 07ac: bipush 1
   // 07ad: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 07b0: aload 1
   // 07b1: ldc_w "global keys switched on: 9 registered, the loop is not started again"
   // 07b4: aload 4
   // 07b6: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 07b9: invokevirtual java/util/HashSet.size ()I
   // 07bc: bipush 9
   // 07be: if_icmpne 07ce
   // 07c1: aload 4
   // 07c3: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStartCalls ()I
   // 07c6: bipush 1
   // 07c7: if_icmpne 07ce
   // 07ca: bipush 1
   // 07cb: goto 07cf
   // 07ce: bipush 0
   // 07cf: aconst_null
   // 07d0: bipush 8
   // 07d2: aconst_null
   // 07d3: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 07d6: aload 9
   // 07d8: bipush 0
   // 07d9: bipush 0
   // 07da: bipush 1
   // 07db: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 07de: aload 1
   // 07df: ldc_w "everything switched off: keys given back, loop kept for later"
   // 07e2: aload 4
   // 07e4: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 07e7: invokevirtual java/util/HashSet.isEmpty ()Z
   // 07ea: ifeq 07f9
   // 07ed: aload 4
   // 07ef: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStarted ()Z
   // 07f2: ifeq 07f9
   // 07f5: bipush 1
   // 07f6: goto 07fa
   // 07f9: bipush 0
   // 07fa: aconst_null
   // 07fb: bipush 8
   // 07fd: aconst_null
   // 07fe: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0801: aload 9
   // 0803: bipush 1
   // 0804: bipush 0
   // 0805: bipush 0
   // 0806: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0809: aload 1
   // 080a: ldc_w "queue emptied: media keys given back"
   // 080d: aload 4
   // 080f: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0812: invokevirtual java/util/HashSet.isEmpty ()Z
   // 0815: aconst_null
   // 0816: bipush 8
   // 0818: aconst_null
   // 0819: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 081c: aload 9
   // 081e: bipush 1
   // 081f: bipush 0
   // 0820: bipush 1
   // 0821: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0824: aload 6
   // 0826: lconst_0
   // 0827: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 082a: aload 4
   // 082c: bipush 1
   // 082d: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0830: pop
   // 0831: aload 1
   // 0832: ldc_w "the loop thread only queues the work (nothing runs until the UI thread drains it)"
   // 0835: aload 5
   // 0837: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 083a: invokevirtual java/util/ArrayList.isEmpty ()Z
   // 083d: ifeq 084d
   // 0840: aload 7
   // 0842: invokevirtual java/util/ArrayList.size ()I
   // 0845: bipush 1
   // 0846: if_icmpne 084d
   // 0849: bipush 1
   // 084a: goto 084e
   // 084d: bipush 0
   // 084e: aconst_null
   // 084f: bipush 8
   // 0851: aconst_null
   // 0852: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0855: aload 7
   // 0857: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 085a: aload 1
   // 085b: ldc_w "play/pause key -> player.toggle"
   // 085e: aload 5
   // 0860: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0863: ldc_w "playPause"
   // 0866: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0869: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 086c: aconst_null
   // 086d: bipush 8
   // 086f: aconst_null
   // 0870: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0873: aload 6
   // 0875: ldc2_w 100
   // 0878: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 087b: aload 4
   // 087d: bipush 1
   // 087e: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0881: pop
   // 0882: aload 7
   // 0884: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 0887: aload 1
   // 0888: ldc_w "the same key again after 100 ms is ignored (debounce 150 ms)"
   // 088b: aload 5
   // 088d: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0890: invokevirtual java/util/ArrayList.size ()I
   // 0893: bipush 1
   // 0894: if_icmpne 089b
   // 0897: bipush 1
   // 0898: goto 089c
   // 089b: bipush 0
   // 089c: aconst_null
   // 089d: bipush 8
   // 089f: aconst_null
   // 08a0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 08a3: aload 4
   // 08a5: bipush 10
   // 08a7: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 08aa: pop
   // 08ab: aload 7
   // 08ad: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 08b0: aload 1
   // 08b1: ldc_w "another key for the same action within 150 ms is ignored too"
   // 08b4: aload 5
   // 08b6: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 08b9: invokevirtual java/util/ArrayList.size ()I
   // 08bc: bipush 1
   // 08bd: if_icmpne 08c4
   // 08c0: bipush 1
   // 08c1: goto 08c5
   // 08c4: bipush 0
   // 08c5: aconst_null
   // 08c6: bipush 8
   // 08c8: aconst_null
   // 08c9: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 08cc: aload 6
   // 08ce: ldc2_w 151
   // 08d1: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 08d4: aload 4
   // 08d6: bipush 1
   // 08d7: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 08da: pop
   // 08db: aload 7
   // 08dd: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 08e0: aload 1
   // 08e1: ldc_w "after 150 ms a new press counts"
   // 08e4: aload 5
   // 08e6: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 08e9: invokevirtual java/util/ArrayList.size ()I
   // 08ec: bipush 2
   // 08ed: if_icmpne 08f4
   // 08f0: bipush 1
   // 08f1: goto 08f5
   // 08f4: bipush 0
   // 08f5: aconst_null
   // 08f6: bipush 8
   // 08f8: aconst_null
   // 08f9: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 08fc: aload 6
   // 08fe: ldc2_w 300
   // 0901: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 0904: aload 4
   // 0906: bipush 2
   // 0907: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 090a: pop
   // 090b: aload 6
   // 090d: ldc2_w 310
   // 0910: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 0913: aload 4
   // 0915: bipush 2
   // 0916: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0919: pop
   // 091a: aload 6
   // 091c: ldc2_w 460
   // 091f: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 0922: aload 4
   // 0924: bipush 2
   // 0925: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0928: pop
   // 0929: aload 7
   // 092b: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 092e: aload 1
   // 092f: ldc_w "next: 300 ok, 310 ignored, 460 ok"
   // 0932: aload 5
   // 0934: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0937: checkcast java/lang/Iterable
   // 093a: bipush 2
   // 093b: invokestatic kotlin/collections/CollectionsKt.drop (Ljava/lang/Iterable;I)Ljava/util/List;
   // 093e: bipush 2
   // 093f: anewarray 386
   // 0942: astore 10
   // 0944: aload 10
   // 0946: bipush 0
   // 0947: ldc_w "next"
   // 094a: aastore
   // 094b: aload 10
   // 094d: bipush 1
   // 094e: ldc_w "next"
   // 0951: aastore
   // 0952: aload 10
   // 0954: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0957: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 095a: aload 5
   // 095c: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 095f: invokevirtual java/util/ArrayList.toString ()Ljava/lang/String;
   // 0962: dup
   // 0963: ldc_w "toString(...)"
   // 0966: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0969: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 096c: aload 6
   // 096e: ldc2_w 1000
   // 0971: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 0974: aload 4
   // 0976: bipush 3
   // 0977: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 097a: pop
   // 097b: aload 4
   // 097d: bipush 4
   // 097e: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0981: pop
   // 0982: aload 7
   // 0984: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 0987: aload 1
   // 0988: ldc_w "previous and stop are separate actions and not blocked by each other"
   // 098b: aload 5
   // 098d: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0990: checkcast java/util/List
   // 0993: bipush 2
   // 0994: invokestatic kotlin/collections/CollectionsKt.takeLast (Ljava/util/List;I)Ljava/util/List;
   // 0997: bipush 2
   // 0998: anewarray 386
   // 099b: astore 10
   // 099d: aload 10
   // 099f: bipush 0
   // 09a0: ldc_w "previous"
   // 09a3: aastore
   // 09a4: aload 10
   // 09a6: bipush 1
   // 09a7: ldc_w "stop"
   // 09aa: aastore
   // 09ab: aload 10
   // 09ad: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 09b0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 09b3: aconst_null
   // 09b4: bipush 8
   // 09b6: aconst_null
   // 09b7: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 09ba: aload 5
   // 09bc: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 09bf: invokevirtual java/util/ArrayList.size ()I
   // 09c2: istore 10
   // 09c4: aload 6
   // 09c6: ldc2_w 2000
   // 09c9: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 09cc: aload 4
   // 09ce: bipush 13
   // 09d0: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 09d3: pop
   // 09d4: aload 6
   // 09d6: ldc2_w 2020
   // 09d9: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 09dc: aload 4
   // 09de: bipush 13
   // 09e0: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 09e3: pop
   // 09e4: aload 6
   // 09e6: ldc2_w 2050
   // 09e9: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 09ec: aload 4
   // 09ee: bipush 13
   // 09f0: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 09f3: pop
   // 09f4: aload 6
   // 09f6: ldc2_w 2100
   // 09f9: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 09fc: aload 4
   // 09fe: bipush 14
   // 0a00: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0a03: pop
   // 0a04: aload 7
   // 0a06: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 0a09: aload 1
   // 0a0a: ldc_w "volume keys repeat (40 ms gap): 2000 ok, 2020 ignored, 2050 ok, down at 2100 ok"
   // 0a0d: aload 5
   // 0a0f: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0a12: checkcast java/lang/Iterable
   // 0a15: iload 10
   // 0a17: invokestatic kotlin/collections/CollectionsKt.drop (Ljava/lang/Iterable;I)Ljava/util/List;
   // 0a1a: bipush 3
   // 0a1b: anewarray 386
   // 0a1e: astore 11
   // 0a20: aload 11
   // 0a22: bipush 0
   // 0a23: ldc_w "volumeUp"
   // 0a26: aastore
   // 0a27: aload 11
   // 0a29: bipush 1
   // 0a2a: ldc_w "volumeUp"
   // 0a2d: aastore
   // 0a2e: aload 11
   // 0a30: bipush 2
   // 0a31: ldc_w "volumeDown"
   // 0a34: aastore
   // 0a35: aload 11
   // 0a37: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0a3a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0a3d: aload 5
   // 0a3f: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0a42: checkcast java/lang/Iterable
   // 0a45: iload 10
   // 0a47: invokestatic kotlin/collections/CollectionsKt.drop (Ljava/lang/Iterable;I)Ljava/util/List;
   // 0a4a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
   // 0a4d: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0a50: aload 5
   // 0a52: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0a55: invokevirtual java/util/ArrayList.size ()I
   // 0a58: istore 11
   // 0a5a: aload 4
   // 0a5c: sipush 999
   // 0a5f: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0a62: pop
   // 0a63: aload 7
   // 0a65: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 0a68: aload 1
   // 0a69: ldc_w "an unknown id is ignored"
   // 0a6c: aload 5
   // 0a6e: invokevirtual com/auralys/desktop/FakeActions.getCalls ()Ljava/util/ArrayList;
   // 0a71: invokevirtual java/util/ArrayList.size ()I
   // 0a74: iload 11
   // 0a76: if_icmpne 0a7d
   // 0a79: bipush 1
   // 0a7a: goto 0a7e
   // 0a7d: bipush 0
   // 0a7e: aconst_null
   // 0a7f: bipush 8
   // 0a81: aconst_null
   // 0a82: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a85: aload 5
   // 0a87: bipush 1
   // 0a88: invokevirtual com/auralys/desktop/FakeActions.setFailNext (Z)V
   // 0a8b: aload 6
   // 0a8d: ldc2_w 5000
   // 0a90: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 0a93: aload 4
   // 0a95: bipush 2
   // 0a96: invokevirtual com/auralys/desktop/FakeHotkeyApi.fire (I)Lkotlin/Unit;
   // 0a99: pop
   // 0a9a: bipush 0
   // 0a9b: istore 12
   // 0a9d: nop
   // 0a9e: aload 7
   // 0aa0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$lambda$11$drain (Ljava/util/ArrayList;)V
   // 0aa3: goto 0aab
   // 0aa6: astore 13
   // 0aa8: bipush 1
   // 0aa9: istore 12
   // 0aab: aload 1
   // 0aac: ldc_w "an action that throws is logged and never escapes"
   // 0aaf: iload 12
   // 0ab1: ifne 0b29
   // 0ab4: aload 8
   // 0ab6: checkcast java/lang/Iterable
   // 0ab9: astore 13
   // 0abb: astore 14
   // 0abd: astore 15
   // 0abf: bipush 0
   // 0ac0: istore 16
   // 0ac2: aload 13
   // 0ac4: instanceof java/util/Collection
   // 0ac7: ifeq 0adb
   // 0aca: aload 13
   // 0acc: checkcast java/util/Collection
   // 0acf: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0ad4: ifeq 0adb
   // 0ad7: bipush 0
   // 0ad8: goto 0b1a
   // 0adb: aload 13
   // 0add: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0ae2: astore 17
   // 0ae4: aload 17
   // 0ae6: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0aeb: ifeq 0b19
   // 0aee: aload 17
   // 0af0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0af5: astore 18
   // 0af7: aload 18
   // 0af9: checkcast java/lang/String
   // 0afc: astore 19
   // 0afe: bipush 0
   // 0aff: istore 20
   // 0b01: aload 19
   // 0b03: checkcast java/lang/CharSequence
   // 0b06: ldc_w "boom"
   // 0b09: checkcast java/lang/CharSequence
   // 0b0c: bipush 0
   // 0b0d: bipush 2
   // 0b0e: aconst_null
   // 0b0f: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0b12: ifeq 0ae4
   // 0b15: bipush 1
   // 0b16: goto 0b1a
   // 0b19: bipush 0
   // 0b1a: istore 21
   // 0b1c: aload 15
   // 0b1e: aload 14
   // 0b20: iload 21
   // 0b22: ifeq 0b29
   // 0b25: bipush 1
   // 0b26: goto 0b2a
   // 0b29: bipush 0
   // 0b2a: aload 8
   // 0b2c: checkcast java/util/List
   // 0b2f: invokestatic kotlin/collections/CollectionsKt.lastOrNull (Ljava/util/List;)Ljava/lang/Object;
   // 0b32: checkcast java/lang/String
   // 0b35: dup
   // 0b36: ifnonnull 0b3d
   // 0b39: pop
   // 0b3a: ldc_w ""
   // 0b3d: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0b40: aload 8
   // 0b42: invokevirtual java/util/ArrayList.clear ()V
   // 0b45: aload 4
   // 0b47: invokevirtual com/auralys/desktop/FakeHotkeyApi.getOwned ()Ljava/util/HashSet;
   // 0b4a: bipush 2
   // 0b4b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0b4e: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
   // 0b51: pop
   // 0b52: aload 9
   // 0b54: bipush 0
   // 0b55: bipush 0
   // 0b56: bipush 1
   // 0b57: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0b5a: aload 9
   // 0b5c: bipush 1
   // 0b5d: bipush 0
   // 0b5e: bipush 1
   // 0b5f: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0b62: aload 1
   // 0b63: ldc_w "a key owned by another program is reported (label) and the others still work"
   // 0b66: aload 9
   // 0b68: invokevirtual com/auralys/desktop/HotkeyService.getConflicts ()Ljava/util/List;
   // 0b6b: ldc_w "Berikutnya"
   // 0b6e: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0b71: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0b74: ifeq 0ba9
   // 0b77: aload 4
   // 0b79: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0b7c: bipush 3
   // 0b7d: anewarray 137
   // 0b80: astore 13
   // 0b82: aload 13
   // 0b84: bipush 0
   // 0b85: bipush 1
   // 0b86: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0b89: aastore
   // 0b8a: aload 13
   // 0b8c: bipush 1
   // 0b8d: bipush 3
   // 0b8e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0b91: aastore
   // 0b92: aload 13
   // 0b94: bipush 2
   // 0b95: bipush 4
   // 0b96: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0b99: aastore
   // 0b9a: aload 13
   // 0b9c: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 0b9f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0ba2: ifeq 0ba9
   // 0ba5: bipush 1
   // 0ba6: goto 0baa
   // 0ba9: bipush 0
   // 0baa: aload 9
   // 0bac: invokevirtual com/auralys/desktop/HotkeyService.getConflicts ()Ljava/util/List;
   // 0baf: aload 4
   // 0bb1: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0bb4: invokedynamic makeConcatWithConstants (Ljava/util/List;Ljava/util/HashSet;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
   // 0bb9: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0bbc: aload 1
   // 0bbd: ldc_w "the failure is logged once"
   // 0bc0: aload 8
   // 0bc2: checkcast java/lang/Iterable
   // 0bc5: astore 13
   // 0bc7: astore 14
   // 0bc9: astore 15
   // 0bcb: bipush 0
   // 0bcc: istore 16
   // 0bce: aload 13
   // 0bd0: instanceof java/util/Collection
   // 0bd3: ifeq 0be7
   // 0bd6: aload 13
   // 0bd8: checkcast java/util/Collection
   // 0bdb: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0be0: ifeq 0be7
   // 0be3: bipush 0
   // 0be4: goto 0c34
   // 0be7: bipush 0
   // 0be8: istore 17
   // 0bea: aload 13
   // 0bec: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0bf1: astore 18
   // 0bf3: aload 18
   // 0bf5: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0bfa: ifeq 0c32
   // 0bfd: aload 18
   // 0bff: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0c04: astore 19
   // 0c06: aload 19
   // 0c08: checkcast java/lang/String
   // 0c0b: astore 20
   // 0c0d: bipush 0
   // 0c0e: istore 22
   // 0c10: aload 20
   // 0c12: checkcast java/lang/CharSequence
   // 0c15: ldc_w "Berikutnya"
   // 0c18: checkcast java/lang/CharSequence
   // 0c1b: bipush 0
   // 0c1c: bipush 2
   // 0c1d: aconst_null
   // 0c1e: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0c21: ifeq 0bf3
   // 0c24: iinc 17 1
   // 0c27: iload 17
   // 0c29: ifge 0bf3
   // 0c2c: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 0c2f: goto 0bf3
   // 0c32: iload 17
   // 0c34: istore 21
   // 0c36: aload 15
   // 0c38: aload 14
   // 0c3a: iload 21
   // 0c3c: bipush 1
   // 0c3d: if_icmpne 0cb5
   // 0c40: aload 8
   // 0c42: checkcast java/lang/Iterable
   // 0c45: astore 13
   // 0c47: astore 14
   // 0c49: astore 15
   // 0c4b: bipush 0
   // 0c4c: istore 16
   // 0c4e: aload 13
   // 0c50: instanceof java/util/Collection
   // 0c53: ifeq 0c67
   // 0c56: aload 13
   // 0c58: checkcast java/util/Collection
   // 0c5b: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0c60: ifeq 0c67
   // 0c63: bipush 0
   // 0c64: goto 0ca6
   // 0c67: aload 13
   // 0c69: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0c6e: astore 17
   // 0c70: aload 17
   // 0c72: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0c77: ifeq 0ca5
   // 0c7a: aload 17
   // 0c7c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0c81: astore 18
   // 0c83: aload 18
   // 0c85: checkcast java/lang/String
   // 0c88: astore 19
   // 0c8a: bipush 0
   // 0c8b: istore 20
   // 0c8d: aload 19
   // 0c8f: checkcast java/lang/CharSequence
   // 0c92: ldc_w "1409"
   // 0c95: checkcast java/lang/CharSequence
   // 0c98: bipush 0
   // 0c99: bipush 2
   // 0c9a: aconst_null
   // 0c9b: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0c9e: ifeq 0c70
   // 0ca1: bipush 1
   // 0ca2: goto 0ca6
   // 0ca5: bipush 0
   // 0ca6: istore 21
   // 0ca8: aload 15
   // 0caa: aload 14
   // 0cac: iload 21
   // 0cae: ifeq 0cb5
   // 0cb1: bipush 1
   // 0cb2: goto 0cb6
   // 0cb5: bipush 0
   // 0cb6: aload 8
   // 0cb8: invokevirtual java/util/ArrayList.toString ()Ljava/lang/String;
   // 0cbb: dup
   // 0cbc: ldc_w "toString(...)"
   // 0cbf: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0cc2: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0cc5: aload 9
   // 0cc7: bipush 1
   // 0cc8: bipush 0
   // 0cc9: bipush 1
   // 0cca: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0ccd: aload 9
   // 0ccf: invokevirtual com/auralys/desktop/HotkeyService.retryFailed ()V
   // 0cd2: aload 9
   // 0cd4: invokevirtual com/auralys/desktop/HotkeyService.retryFailed ()V
   // 0cd7: aload 1
   // 0cd8: ldc_w "retries do not repeat the log line"
   // 0cdb: aload 8
   // 0cdd: checkcast java/lang/Iterable
   // 0ce0: astore 13
   // 0ce2: astore 14
   // 0ce4: astore 15
   // 0ce6: bipush 0
   // 0ce7: istore 16
   // 0ce9: aload 13
   // 0ceb: instanceof java/util/Collection
   // 0cee: ifeq 0d02
   // 0cf1: aload 13
   // 0cf3: checkcast java/util/Collection
   // 0cf6: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0cfb: ifeq 0d02
   // 0cfe: bipush 0
   // 0cff: goto 0d4f
   // 0d02: bipush 0
   // 0d03: istore 17
   // 0d05: aload 13
   // 0d07: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0d0c: astore 18
   // 0d0e: aload 18
   // 0d10: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0d15: ifeq 0d4d
   // 0d18: aload 18
   // 0d1a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0d1f: astore 19
   // 0d21: aload 19
   // 0d23: checkcast java/lang/String
   // 0d26: astore 20
   // 0d28: bipush 0
   // 0d29: istore 22
   // 0d2b: aload 20
   // 0d2d: checkcast java/lang/CharSequence
   // 0d30: ldc_w "Berikutnya"
   // 0d33: checkcast java/lang/CharSequence
   // 0d36: bipush 0
   // 0d37: bipush 2
   // 0d38: aconst_null
   // 0d39: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0d3c: ifeq 0d0e
   // 0d3f: iinc 17 1
   // 0d42: iload 17
   // 0d44: ifge 0d0e
   // 0d47: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 0d4a: goto 0d0e
   // 0d4d: iload 17
   // 0d4f: istore 21
   // 0d51: aload 15
   // 0d53: aload 14
   // 0d55: iload 21
   // 0d57: bipush 1
   // 0d58: if_icmpne 0d5f
   // 0d5b: bipush 1
   // 0d5c: goto 0d60
   // 0d5f: bipush 0
   // 0d60: aconst_null
   // 0d61: bipush 8
   // 0d63: aconst_null
   // 0d64: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0d67: aload 4
   // 0d69: invokevirtual com/auralys/desktop/FakeHotkeyApi.getOwned ()Ljava/util/HashSet;
   // 0d6c: invokevirtual java/util/HashSet.clear ()V
   // 0d6f: aload 9
   // 0d71: invokevirtual com/auralys/desktop/HotkeyService.retryFailed ()V
   // 0d74: aload 1
   // 0d75: ldc_w "when the other program lets go, the retry gets the key and the conflict clears"
   // 0d78: aload 9
   // 0d7a: invokevirtual com/auralys/desktop/HotkeyService.getConflicts ()Ljava/util/List;
   // 0d7d: invokeinterface java/util/List.isEmpty ()Z 1
   // 0d82: ifeq 0d98
   // 0d85: aload 4
   // 0d87: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0d8a: bipush 2
   // 0d8b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0d8e: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
   // 0d91: ifeq 0d98
   // 0d94: bipush 1
   // 0d95: goto 0d99
   // 0d98: bipush 0
   // 0d99: aconst_null
   // 0d9a: bipush 8
   // 0d9c: aconst_null
   // 0d9d: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0da0: aload 4
   // 0da2: invokevirtual com/auralys/desktop/FakeHotkeyApi.getOwned ()Ljava/util/HashSet;
   // 0da5: bipush 2
   // 0da6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0da9: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
   // 0dac: pop
   // 0dad: aload 9
   // 0daf: bipush 1
   // 0db0: bipush 0
   // 0db1: bipush 0
   // 0db2: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0db5: aload 9
   // 0db7: bipush 1
   // 0db8: bipush 0
   // 0db9: bipush 1
   // 0dba: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0dbd: aload 1
   // 0dbe: ldc_w "a new conflict after a success is logged again"
   // 0dc1: aload 8
   // 0dc3: checkcast java/lang/Iterable
   // 0dc6: astore 13
   // 0dc8: astore 14
   // 0dca: astore 15
   // 0dcc: bipush 0
   // 0dcd: istore 16
   // 0dcf: aload 13
   // 0dd1: instanceof java/util/Collection
   // 0dd4: ifeq 0de8
   // 0dd7: aload 13
   // 0dd9: checkcast java/util/Collection
   // 0ddc: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0de1: ifeq 0de8
   // 0de4: bipush 0
   // 0de5: goto 0e35
   // 0de8: bipush 0
   // 0de9: istore 17
   // 0deb: aload 13
   // 0ded: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0df2: astore 18
   // 0df4: aload 18
   // 0df6: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0dfb: ifeq 0e33
   // 0dfe: aload 18
   // 0e00: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0e05: astore 19
   // 0e07: aload 19
   // 0e09: checkcast java/lang/String
   // 0e0c: astore 20
   // 0e0e: bipush 0
   // 0e0f: istore 22
   // 0e11: aload 20
   // 0e13: checkcast java/lang/CharSequence
   // 0e16: ldc_w "Berikutnya"
   // 0e19: checkcast java/lang/CharSequence
   // 0e1c: bipush 0
   // 0e1d: bipush 2
   // 0e1e: aconst_null
   // 0e1f: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0e22: ifeq 0df4
   // 0e25: iinc 17 1
   // 0e28: iload 17
   // 0e2a: ifge 0df4
   // 0e2d: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 0e30: goto 0df4
   // 0e33: iload 17
   // 0e35: istore 21
   // 0e37: aload 15
   // 0e39: aload 14
   // 0e3b: iload 21
   // 0e3d: bipush 2
   // 0e3e: if_icmpne 0e45
   // 0e41: bipush 1
   // 0e42: goto 0e46
   // 0e45: bipush 0
   // 0e46: aconst_null
   // 0e47: bipush 8
   // 0e49: aconst_null
   // 0e4a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0e4d: aload 9
   // 0e4f: invokevirtual com/auralys/desktop/HotkeyService.stop ()V
   // 0e52: aload 1
   // 0e53: ldc_w "stop() ends the loop and gives the keys back"
   // 0e56: aload 4
   // 0e58: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStarted ()Z
   // 0e5b: ifne 0e6d
   // 0e5e: aload 4
   // 0e60: invokevirtual com/auralys/desktop/FakeHotkeyApi.getRegistered ()Ljava/util/HashSet;
   // 0e63: invokevirtual java/util/HashSet.isEmpty ()Z
   // 0e66: ifeq 0e6d
   // 0e69: bipush 1
   // 0e6a: goto 0e6e
   // 0e6d: bipush 0
   // 0e6e: aconst_null
   // 0e6f: bipush 8
   // 0e71: aconst_null
   // 0e72: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0e75: aload 9
   // 0e77: bipush 0
   // 0e78: bipush 0
   // 0e79: bipush 1
   // 0e7a: invokevirtual com/auralys/desktop/HotkeyService.sync (ZZZ)V
   // 0e7d: aload 1
   // 0e7e: ldc_w "after stop with nothing wanted, nothing restarts"
   // 0e81: aload 4
   // 0e83: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStartCalls ()I
   // 0e86: bipush 1
   // 0e87: if_icmpne 0e8e
   // 0e8a: bipush 1
   // 0e8b: goto 0e8f
   // 0e8e: bipush 0
   // 0e8f: aload 4
   // 0e91: invokevirtual com/auralys/desktop/FakeHotkeyApi.getStartCalls ()I
   // 0e94: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "startCalls=\u0001" ]
   // 0e99: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0e9c: nop
   // 0e9d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0ea0: pop
   // 0ea1: ldc_w "real message loop (Windows; posts to its own thread only)"
   // 0ea4: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 0ea7: bipush 0
   // 0ea8: istore 3
   // 0ea9: nop
   // 0eaa: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0ead: pop
   // 0eae: bipush 0
   // 0eaf: istore 4
   // 0eb1: ldc_w "user32"
   // 0eb4: invokestatic com/sun/jna/NativeLibrary.getInstance (Ljava/lang/String;)Lcom/sun/jna/NativeLibrary;
   // 0eb7: ldc_w "RegisterHotKey"
   // 0eba: invokevirtual com/sun/jna/NativeLibrary.getFunction (Ljava/lang/String;)Lcom/sun/jna/Function;
   // 0ebd: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 0ec0: astore 4
   // 0ec2: goto 0ed5
   // 0ec5: astore 5
   // 0ec7: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0eca: pop
   // 0ecb: aload 5
   // 0ecd: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 0ed0: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 0ed3: astore 4
   // 0ed5: aload 4
   // 0ed7: astore 6
   // 0ed9: aload 1
   // 0eda: ldc_w "user32 exports RegisterHotKey (the symbol resolves; it is NOT called)"
   // 0edd: aload 6
   // 0edf: invokestatic kotlin/Result.isSuccess-impl (Ljava/lang/Object;)Z
   // 0ee2: aload 6
   // 0ee4: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 0ee7: dup
   // 0ee8: ifnull 0ef1
   // 0eeb: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
   // 0eee: goto 0ef3
   // 0ef1: pop
   // 0ef2: aconst_null
   // 0ef3: dup
   // 0ef4: ifnonnull 0efb
   // 0ef7: pop
   // 0ef8: ldc_w ""
   // 0efb: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0efe: new com/auralys/desktop/Win32HotkeyApi
   // 0f01: dup
   // 0f02: invokespecial com/auralys/desktop/Win32HotkeyApi.<init> ()V
   // 0f05: astore 4
   // 0f07: new java/util/concurrent/LinkedBlockingQueue
   // 0f0a: dup
   // 0f0b: invokespecial java/util/concurrent/LinkedBlockingQueue.<init> ()V
   // 0f0e: astore 5
   // 0f10: aload 4
   // 0f12: new com/auralys/desktop/DevSystemTestKt$systemTest$13$started$1
   // 0f15: dup
   // 0f16: aload 5
   // 0f18: invokespecial com/auralys/desktop/DevSystemTestKt$systemTest$13$started$1.<init> (Ljava/util/concurrent/LinkedBlockingQueue;)V
   // 0f1b: checkcast com/auralys/desktop/HotkeyApi$Listener
   // 0f1e: invokevirtual com/auralys/desktop/Win32HotkeyApi.start (Lcom/auralys/desktop/HotkeyApi$Listener;)Z
   // 0f21: istore 7
   // 0f23: aload 1
   // 0f24: ldc_w "the hotkey thread starts and owns a message queue"
   // 0f27: iload 7
   // 0f29: aconst_null
   // 0f2a: bipush 8
   // 0f2c: aconst_null
   // 0f2d: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0f30: iload 7
   // 0f32: ifeq 107d
   // 0f35: aload 4
   // 0f37: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugThread$AuralysDesktop_app ()Ljava/lang/Thread;
   // 0f3a: astore 8
   // 0f3c: aload 1
   // 0f3d: ldc_w "a message posted to the loop reaches the listener with the right wParam (MSG offsets)"
   // 0f40: aload 4
   // 0f42: sipush 4660
   // 0f45: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugPostHotkey$AuralysDesktop_app (I)Z
   // 0f48: ifeq 0f72
   // 0f4b: aload 5
   // 0f4d: ldc2_w 2
   // 0f50: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
   // 0f53: invokevirtual java/util/concurrent/LinkedBlockingQueue.poll (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
   // 0f56: checkcast java/lang/Integer
   // 0f59: sipush 4660
   // 0f5c: istore 9
   // 0f5e: dup
   // 0f5f: ifnonnull 0f66
   // 0f62: pop
   // 0f63: goto 0f72
   // 0f66: invokevirtual java/lang/Integer.intValue ()I
   // 0f69: iload 9
   // 0f6b: if_icmpne 0f72
   // 0f6e: bipush 1
   // 0f6f: goto 0f73
   // 0f72: bipush 0
   // 0f73: aconst_null
   // 0f74: bipush 8
   // 0f76: aconst_null
   // 0f77: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0f7a: aload 4
   // 0f7c: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugErrorProbe$AuralysDesktop_app ()I
   // 0f7f: istore 9
   // 0f81: aload 1
   // 0f82: ldc_w "GetLastError reaches Kotlin: UnregisterHotKey of an unknown id = 1419"
   // 0f85: iload 9
   // 0f87: sipush 1419
   // 0f8a: if_icmpne 0f91
   // 0f8d: bipush 1
   // 0f8e: goto 0f92
   // 0f91: bipush 0
   // 0f92: iload 9
   // 0f94: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "code=\u0001" ]
   // 0f99: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0f9c: aload 1
   // 0f9d: ldc_w "a later successful call does not throw a stale error"
   // 0fa0: aload 4
   // 0fa2: bipush 7
   // 0fa4: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugPostHotkey$AuralysDesktop_app (I)Z
   // 0fa7: ifeq 0fd0
   // 0faa: aload 5
   // 0fac: ldc2_w 2
   // 0faf: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
   // 0fb2: invokevirtual java/util/concurrent/LinkedBlockingQueue.poll (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
   // 0fb5: checkcast java/lang/Integer
   // 0fb8: bipush 7
   // 0fba: istore 10
   // 0fbc: dup
   // 0fbd: ifnonnull 0fc4
   // 0fc0: pop
   // 0fc1: goto 0fd0
   // 0fc4: invokevirtual java/lang/Integer.intValue ()I
   // 0fc7: iload 10
   // 0fc9: if_icmpne 0fd0
   // 0fcc: bipush 1
   // 0fcd: goto 0fd1
   // 0fd0: bipush 0
   // 0fd1: aconst_null
   // 0fd2: bipush 8
   // 0fd4: aconst_null
   // 0fd5: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0fd8: aload 4
   // 0fda: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0fdd: invokevirtual com/auralys/desktop/Win32HotkeyApi.setWanted (Ljava/util/List;)V
   // 0fe0: aload 1
   // 0fe1: ldc_w "applying an empty list is harmless"
   // 0fe4: aload 4
   // 0fe6: bipush 8
   // 0fe8: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugPostHotkey$AuralysDesktop_app (I)Z
   // 0feb: ifeq 1014
   // 0fee: aload 5
   // 0ff0: ldc2_w 2
   // 0ff3: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
   // 0ff6: invokevirtual java/util/concurrent/LinkedBlockingQueue.poll (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
   // 0ff9: checkcast java/lang/Integer
   // 0ffc: bipush 8
   // 0ffe: istore 10
   // 1000: dup
   // 1001: ifnonnull 1008
   // 1004: pop
   // 1005: goto 1014
   // 1008: invokevirtual java/lang/Integer.intValue ()I
   // 100b: iload 10
   // 100d: if_icmpne 1014
   // 1010: bipush 1
   // 1011: goto 1015
   // 1014: bipush 0
   // 1015: aconst_null
   // 1016: bipush 8
   // 1018: aconst_null
   // 1019: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 101c: aload 4
   // 101e: invokevirtual com/auralys/desktop/Win32HotkeyApi.stop ()V
   // 1021: aload 1
   // 1022: ldc_w "stop() ends the thread cleanly"
   // 1025: aload 8
   // 1027: ifnull 103e
   // 102a: aload 8
   // 102c: invokevirtual java/lang/Thread.isAlive ()Z
   // 102f: ifne 103e
   // 1032: aload 4
   // 1034: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugThreadAlive$AuralysDesktop_app ()Z
   // 1037: ifne 103e
   // 103a: bipush 1
   // 103b: goto 103f
   // 103e: bipush 0
   // 103f: aconst_null
   // 1040: bipush 8
   // 1042: aconst_null
   // 1043: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1046: aload 1
   // 1047: ldc_w "after stop, posting reports false and stopping twice is harmless"
   // 104a: aload 4
   // 104c: bipush 9
   // 104e: invokevirtual com/auralys/desktop/Win32HotkeyApi.debugPostHotkey$AuralysDesktop_app (I)Z
   // 1051: istore 10
   // 1053: iload 10
   // 1055: istore 11
   // 1057: astore 12
   // 1059: astore 13
   // 105b: bipush 0
   // 105c: istore 14
   // 105e: aload 4
   // 1060: invokevirtual com/auralys/desktop/Win32HotkeyApi.stop ()V
   // 1063: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1066: astore 15
   // 1068: aload 13
   // 106a: aload 12
   // 106c: iload 10
   // 106e: ifne 1075
   // 1071: bipush 1
   // 1072: goto 1076
   // 1075: bipush 0
   // 1076: aconst_null
   // 1077: bipush 8
   // 1079: aconst_null
   // 107a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 107d: nop
   // 107e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1081: pop
   // 1082: ldc_w "tray menu model"
   // 1085: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 1088: bipush 0
   // 1089: istore 3
   // 108a: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 108d: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 1090: invokevirtual com/auralys/desktop/TrayMenuModel.getIdle ()Lcom/auralys/desktop/TrayState;
   // 1093: invokevirtual com/auralys/desktop/TrayMenuModel.items (Lcom/auralys/desktop/TrayState;)Ljava/util/List;
   // 1096: astore 4
   // 1098: aload 4
   // 109a: checkcast java/lang/Iterable
   // 109d: astore 5
   // 109f: bipush 0
   // 10a0: istore 6
   // 10a2: aload 5
   // 10a4: astore 7
   // 10a6: new java/util/ArrayList
   // 10a9: dup
   // 10aa: invokespecial java/util/ArrayList.<init> ()V
   // 10ad: checkcast java/util/Collection
   // 10b0: astore 8
   // 10b2: bipush 0
   // 10b3: istore 9
   // 10b5: aload 7
   // 10b7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 10bc: astore 10
   // 10be: aload 10
   // 10c0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 10c5: ifeq 10f0
   // 10c8: aload 10
   // 10ca: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 10cf: astore 11
   // 10d1: aload 11
   // 10d3: checkcast com/auralys/desktop/TrayItem
   // 10d6: astore 12
   // 10d8: bipush 0
   // 10d9: istore 13
   // 10db: aload 12
   // 10dd: invokevirtual com/auralys/desktop/TrayItem.getSeparator ()Z
   // 10e0: ifne 10be
   // 10e3: aload 8
   // 10e5: aload 11
   // 10e7: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 10ec: pop
   // 10ed: goto 10be
   // 10f0: aload 8
   // 10f2: checkcast java/util/List
   // 10f5: nop
   // 10f6: checkcast java/lang/Iterable
   // 10f9: astore 5
   // 10fb: nop
   // 10fc: bipush 0
   // 10fd: istore 6
   // 10ff: aload 5
   // 1101: astore 7
   // 1103: new java/util/ArrayList
   // 1106: dup
   // 1107: aload 5
   // 1109: bipush 10
   // 110b: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 110e: invokespecial java/util/ArrayList.<init> (I)V
   // 1111: checkcast java/util/Collection
   // 1114: astore 8
   // 1116: bipush 0
   // 1117: istore 9
   // 1119: aload 7
   // 111b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1120: astore 10
   // 1122: aload 10
   // 1124: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1129: ifeq 1154
   // 112c: aload 10
   // 112e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1133: astore 11
   // 1135: aload 8
   // 1137: aload 11
   // 1139: checkcast com/auralys/desktop/TrayItem
   // 113c: astore 12
   // 113e: astore 14
   // 1140: bipush 0
   // 1141: istore 13
   // 1143: aload 12
   // 1145: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 1148: aload 14
   // 114a: swap
   // 114b: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1150: pop
   // 1151: goto 1122
   // 1154: aload 8
   // 1156: checkcast java/util/List
   // 1159: nop
   // 115a: astore 15
   // 115c: aload 1
   // 115d: ldc_w "idle menu: Putar, Sebelumnya, Berikutnya, Belum ada lagu, Buka Auralys, Keluar"
   // 1160: aload 15
   // 1162: bipush 6
   // 1164: anewarray 386
   // 1167: astore 5
   // 1169: aload 5
   // 116b: bipush 0
   // 116c: ldc_w "Putar"
   // 116f: aastore
   // 1170: aload 5
   // 1172: bipush 1
   // 1173: ldc_w "Sebelumnya"
   // 1176: aastore
   // 1177: aload 5
   // 1179: bipush 2
   // 117a: ldc_w "Berikutnya"
   // 117d: aastore
   // 117e: aload 5
   // 1180: bipush 3
   // 1181: ldc_w "Belum ada lagu"
   // 1184: aastore
   // 1185: aload 5
   // 1187: bipush 4
   // 1188: ldc_w "Buka Auralys"
   // 118b: aastore
   // 118c: aload 5
   // 118e: bipush 5
   // 118f: ldc_w "Keluar"
   // 1192: aastore
   // 1193: aload 5
   // 1195: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1198: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 119b: aload 15
   // 119d: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
   // 11a0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 11a3: aload 1
   // 11a4: ldc_w "idle: transport items disabled, Buka and Keluar enabled"
   // 11a7: aload 4
   // 11a9: checkcast java/lang/Iterable
   // 11ac: astore 5
   // 11ae: astore 16
   // 11b0: astore 14
   // 11b2: bipush 0
   // 11b3: istore 6
   // 11b5: aload 5
   // 11b7: astore 7
   // 11b9: new java/util/ArrayList
   // 11bc: dup
   // 11bd: invokespecial java/util/ArrayList.<init> ()V
   // 11c0: checkcast java/util/Collection
   // 11c3: astore 8
   // 11c5: bipush 0
   // 11c6: istore 9
   // 11c8: aload 7
   // 11ca: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 11cf: astore 10
   // 11d1: aload 10
   // 11d3: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 11d8: ifeq 1229
   // 11db: aload 10
   // 11dd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 11e2: astore 11
   // 11e4: aload 11
   // 11e6: checkcast com/auralys/desktop/TrayItem
   // 11e9: astore 12
   // 11eb: bipush 0
   // 11ec: istore 13
   // 11ee: bipush 3
   // 11ef: anewarray 654
   // 11f2: astore 17
   // 11f4: aload 17
   // 11f6: bipush 0
   // 11f7: getstatic com/auralys/desktop/TrayCommand.PLAY_PAUSE Lcom/auralys/desktop/TrayCommand;
   // 11fa: aastore
   // 11fb: aload 17
   // 11fd: bipush 1
   // 11fe: getstatic com/auralys/desktop/TrayCommand.PREVIOUS Lcom/auralys/desktop/TrayCommand;
   // 1201: aastore
   // 1202: aload 17
   // 1204: bipush 2
   // 1205: getstatic com/auralys/desktop/TrayCommand.NEXT Lcom/auralys/desktop/TrayCommand;
   // 1208: aastore
   // 1209: aload 17
   // 120b: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 120e: checkcast java/lang/Iterable
   // 1211: aload 12
   // 1213: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 1216: invokestatic kotlin/collections/CollectionsKt.contains (Ljava/lang/Iterable;Ljava/lang/Object;)Z
   // 1219: ifeq 11d1
   // 121c: aload 8
   // 121e: aload 11
   // 1220: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1225: pop
   // 1226: goto 11d1
   // 1229: aload 8
   // 122b: checkcast java/util/List
   // 122e: nop
   // 122f: astore 18
   // 1231: aload 14
   // 1233: aload 16
   // 1235: aload 18
   // 1237: checkcast java/lang/Iterable
   // 123a: astore 5
   // 123c: astore 16
   // 123e: astore 14
   // 1240: bipush 0
   // 1241: istore 6
   // 1243: aload 5
   // 1245: instanceof java/util/Collection
   // 1248: ifeq 125c
   // 124b: aload 5
   // 124d: checkcast java/util/Collection
   // 1250: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1255: ifeq 125c
   // 1258: bipush 1
   // 1259: goto 1297
   // 125c: aload 5
   // 125e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1263: astore 7
   // 1265: aload 7
   // 1267: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 126c: ifeq 1296
   // 126f: aload 7
   // 1271: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1276: astore 8
   // 1278: aload 8
   // 127a: checkcast com/auralys/desktop/TrayItem
   // 127d: astore 9
   // 127f: bipush 0
   // 1280: istore 10
   // 1282: aload 9
   // 1284: invokevirtual com/auralys/desktop/TrayItem.getEnabled ()Z
   // 1287: ifne 128e
   // 128a: bipush 1
   // 128b: goto 128f
   // 128e: bipush 0
   // 128f: ifne 1265
   // 1292: bipush 0
   // 1293: goto 1297
   // 1296: bipush 1
   // 1297: istore 18
   // 1299: aload 14
   // 129b: aload 16
   // 129d: iload 18
   // 129f: ifeq 1392
   // 12a2: aload 4
   // 12a4: checkcast java/lang/Iterable
   // 12a7: astore 5
   // 12a9: astore 16
   // 12ab: astore 14
   // 12ad: bipush 0
   // 12ae: istore 6
   // 12b0: aload 5
   // 12b2: astore 7
   // 12b4: new java/util/ArrayList
   // 12b7: dup
   // 12b8: invokespecial java/util/ArrayList.<init> ()V
   // 12bb: checkcast java/util/Collection
   // 12be: astore 8
   // 12c0: bipush 0
   // 12c1: istore 9
   // 12c3: aload 7
   // 12c5: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 12ca: astore 10
   // 12cc: aload 10
   // 12ce: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 12d3: ifeq 131d
   // 12d6: aload 10
   // 12d8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 12dd: astore 11
   // 12df: aload 11
   // 12e1: checkcast com/auralys/desktop/TrayItem
   // 12e4: astore 12
   // 12e6: bipush 0
   // 12e7: istore 13
   // 12e9: bipush 2
   // 12ea: anewarray 654
   // 12ed: astore 17
   // 12ef: aload 17
   // 12f1: bipush 0
   // 12f2: getstatic com/auralys/desktop/TrayCommand.OPEN Lcom/auralys/desktop/TrayCommand;
   // 12f5: aastore
   // 12f6: aload 17
   // 12f8: bipush 1
   // 12f9: getstatic com/auralys/desktop/TrayCommand.QUIT Lcom/auralys/desktop/TrayCommand;
   // 12fc: aastore
   // 12fd: aload 17
   // 12ff: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 1302: checkcast java/lang/Iterable
   // 1305: aload 12
   // 1307: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 130a: invokestatic kotlin/collections/CollectionsKt.contains (Ljava/lang/Iterable;Ljava/lang/Object;)Z
   // 130d: ifeq 12cc
   // 1310: aload 8
   // 1312: aload 11
   // 1314: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1319: pop
   // 131a: goto 12cc
   // 131d: aload 8
   // 131f: checkcast java/util/List
   // 1322: nop
   // 1323: astore 18
   // 1325: aload 14
   // 1327: aload 16
   // 1329: aload 18
   // 132b: checkcast java/lang/Iterable
   // 132e: astore 5
   // 1330: astore 16
   // 1332: astore 14
   // 1334: bipush 0
   // 1335: istore 6
   // 1337: aload 5
   // 1339: instanceof java/util/Collection
   // 133c: ifeq 1350
   // 133f: aload 5
   // 1341: checkcast java/util/Collection
   // 1344: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1349: ifeq 1350
   // 134c: bipush 1
   // 134d: goto 1383
   // 1350: aload 5
   // 1352: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1357: astore 7
   // 1359: aload 7
   // 135b: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1360: ifeq 1382
   // 1363: aload 7
   // 1365: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 136a: astore 8
   // 136c: aload 8
   // 136e: checkcast com/auralys/desktop/TrayItem
   // 1371: astore 9
   // 1373: bipush 0
   // 1374: istore 10
   // 1376: aload 9
   // 1378: invokevirtual com/auralys/desktop/TrayItem.getEnabled ()Z
   // 137b: ifne 1359
   // 137e: bipush 0
   // 137f: goto 1383
   // 1382: bipush 1
   // 1383: istore 18
   // 1385: aload 14
   // 1387: aload 16
   // 1389: iload 18
   // 138b: ifeq 1392
   // 138e: bipush 1
   // 138f: goto 1393
   // 1392: bipush 0
   // 1393: aconst_null
   // 1394: bipush 8
   // 1396: aconst_null
   // 1397: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 139a: aload 1
   // 139b: ldc_w "idle: no island item when the island does not exist"
   // 139e: aload 4
   // 13a0: checkcast java/lang/Iterable
   // 13a3: astore 5
   // 13a5: astore 16
   // 13a7: astore 14
   // 13a9: bipush 0
   // 13aa: istore 6
   // 13ac: aload 5
   // 13ae: instanceof java/util/Collection
   // 13b1: ifeq 13c5
   // 13b4: aload 5
   // 13b6: checkcast java/util/Collection
   // 13b9: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 13be: ifeq 13c5
   // 13c1: bipush 1
   // 13c2: goto 1403
   // 13c5: aload 5
   // 13c7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 13cc: astore 7
   // 13ce: aload 7
   // 13d0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 13d5: ifeq 1402
   // 13d8: aload 7
   // 13da: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 13df: astore 8
   // 13e1: aload 8
   // 13e3: checkcast com/auralys/desktop/TrayItem
   // 13e6: astore 9
   // 13e8: bipush 0
   // 13e9: istore 10
   // 13eb: aload 9
   // 13ed: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 13f0: getstatic com/auralys/desktop/TrayCommand.ISLAND Lcom/auralys/desktop/TrayCommand;
   // 13f3: if_acmpne 13fa
   // 13f6: bipush 1
   // 13f7: goto 13fb
   // 13fa: bipush 0
   // 13fb: ifeq 13ce
   // 13fe: bipush 0
   // 13ff: goto 1403
   // 1402: bipush 1
   // 1403: istore 18
   // 1405: aload 14
   // 1407: aload 16
   // 1409: iload 18
   // 140b: aconst_null
   // 140c: bipush 8
   // 140e: aconst_null
   // 140f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1412: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 1415: new com/auralys/desktop/TrayState
   // 1418: dup
   // 1419: bipush 1
   // 141a: bipush 1
   // 141b: ldc_w "Lagu Uji"
   // 141e: ldc_w "Artis Uji"
   // 1421: bipush 1
   // 1422: bipush 1
   // 1423: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 1426: invokevirtual com/auralys/desktop/TrayMenuModel.items (Lcom/auralys/desktop/TrayState;)Ljava/util/List;
   // 1429: astore 5
   // 142b: aload 1
   // 142c: ldc_w "playing: the first item says Jeda and everything is enabled"
   // 142f: aload 5
   // 1431: bipush 0
   // 1432: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1437: checkcast com/auralys/desktop/TrayItem
   // 143a: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 143d: ldc_w "Jeda"
   // 1440: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1443: ifeq 147d
   // 1446: aload 5
   // 1448: bipush 0
   // 1449: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 144e: checkcast com/auralys/desktop/TrayItem
   // 1451: invokevirtual com/auralys/desktop/TrayItem.getEnabled ()Z
   // 1454: ifeq 147d
   // 1457: aload 5
   // 1459: bipush 1
   // 145a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 145f: checkcast com/auralys/desktop/TrayItem
   // 1462: invokevirtual com/auralys/desktop/TrayItem.getEnabled ()Z
   // 1465: ifeq 147d
   // 1468: aload 5
   // 146a: bipush 2
   // 146b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1470: checkcast com/auralys/desktop/TrayItem
   // 1473: invokevirtual com/auralys/desktop/TrayItem.getEnabled ()Z
   // 1476: ifeq 147d
   // 1479: bipush 1
   // 147a: goto 147e
   // 147d: bipush 0
   // 147e: aconst_null
   // 147f: bipush 8
   // 1481: aconst_null
   // 1482: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1485: aload 5
   // 1487: checkcast java/lang/Iterable
   // 148a: astore 7
   // 148c: bipush 0
   // 148d: istore 8
   // 148f: aload 7
   // 1491: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1496: astore 9
   // 1498: aload 9
   // 149a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 149f: ifeq 14d2
   // 14a2: aload 9
   // 14a4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 14a9: astore 10
   // 14ab: aload 10
   // 14ad: checkcast com/auralys/desktop/TrayItem
   // 14b0: astore 11
   // 14b2: bipush 0
   // 14b3: istore 12
   // 14b5: aload 11
   // 14b7: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 14ba: ifnonnull 14c9
   // 14bd: aload 11
   // 14bf: invokevirtual com/auralys/desktop/TrayItem.getSeparator ()Z
   // 14c2: ifne 14c9
   // 14c5: bipush 1
   // 14c6: goto 14ca
   // 14c9: bipush 0
   // 14ca: ifeq 1498
   // 14cd: aload 10
   // 14cf: goto 14dd
   // 14d2: new java/util/NoSuchElementException
   // 14d5: dup
   // 14d6: ldc_w "Collection contains no element matching the predicate."
   // 14d9: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
   // 14dc: athrow
   // 14dd: checkcast com/auralys/desktop/TrayItem
   // 14e0: astore 6
   // 14e2: aload 1
   // 14e3: ldc_w "the song line is a disabled item: 'Lagu Uji · Artis Uji'"
   // 14e6: aload 6
   // 14e8: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 14eb: ldc_w "Lagu Uji · Artis Uji"
   // 14ee: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 14f1: ifeq 1500
   // 14f4: aload 6
   // 14f6: invokevirtual com/auralys/desktop/TrayItem.getEnabled ()Z
   // 14f9: ifne 1500
   // 14fc: bipush 1
   // 14fd: goto 1501
   // 1500: bipush 0
   // 1501: aload 6
   // 1503: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 1506: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1509: aload 5
   // 150b: checkcast java/lang/Iterable
   // 150e: astore 8
   // 1510: bipush 0
   // 1511: istore 9
   // 1513: aload 8
   // 1515: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 151a: astore 10
   // 151c: aload 10
   // 151e: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1523: ifeq 1551
   // 1526: aload 10
   // 1528: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 152d: astore 11
   // 152f: aload 11
   // 1531: checkcast com/auralys/desktop/TrayItem
   // 1534: astore 12
   // 1536: bipush 0
   // 1537: istore 13
   // 1539: aload 12
   // 153b: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 153e: getstatic com/auralys/desktop/TrayCommand.ISLAND Lcom/auralys/desktop/TrayCommand;
   // 1541: if_acmpne 1548
   // 1544: bipush 1
   // 1545: goto 1549
   // 1548: bipush 0
   // 1549: ifeq 151c
   // 154c: aload 11
   // 154e: goto 155c
   // 1551: new java/util/NoSuchElementException
   // 1554: dup
   // 1555: ldc_w "Collection contains no element matching the predicate."
   // 1558: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
   // 155b: athrow
   // 155c: checkcast com/auralys/desktop/TrayItem
   // 155f: astore 7
   // 1561: aload 1
   // 1562: ldc_w "island item is a check item and shows the setting"
   // 1565: aload 7
   // 1567: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 156a: ldc_w "Dynamic Island"
   // 156d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1570: ifeq 1586
   // 1573: aload 7
   // 1575: invokevirtual com/auralys/desktop/TrayItem.getChecked ()Ljava/lang/Boolean;
   // 1578: bipush 1
   // 1579: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 157c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 157f: ifeq 1586
   // 1582: bipush 1
   // 1583: goto 1587
   // 1586: bipush 0
   // 1587: aconst_null
   // 1588: bipush 8
   // 158a: aconst_null
   // 158b: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 158e: aload 1
   // 158f: ldc_w "island off -> unchecked"
   // 1592: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 1595: new com/auralys/desktop/TrayState
   // 1598: dup
   // 1599: bipush 1
   // 159a: bipush 0
   // 159b: ldc_w "A"
   // 159e: aconst_null
   // 159f: bipush 1
   // 15a0: bipush 0
   // 15a1: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 15a4: invokevirtual com/auralys/desktop/TrayMenuModel.items (Lcom/auralys/desktop/TrayState;)Ljava/util/List;
   // 15a7: checkcast java/lang/Iterable
   // 15aa: astore 8
   // 15ac: astore 16
   // 15ae: astore 14
   // 15b0: bipush 0
   // 15b1: istore 9
   // 15b3: aload 8
   // 15b5: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 15ba: astore 10
   // 15bc: aload 10
   // 15be: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 15c3: ifeq 15f1
   // 15c6: aload 10
   // 15c8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 15cd: astore 11
   // 15cf: aload 11
   // 15d1: checkcast com/auralys/desktop/TrayItem
   // 15d4: astore 12
   // 15d6: bipush 0
   // 15d7: istore 13
   // 15d9: aload 12
   // 15db: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 15de: getstatic com/auralys/desktop/TrayCommand.ISLAND Lcom/auralys/desktop/TrayCommand;
   // 15e1: if_acmpne 15e8
   // 15e4: bipush 1
   // 15e5: goto 15e9
   // 15e8: bipush 0
   // 15e9: ifeq 15bc
   // 15ec: aload 11
   // 15ee: goto 15fc
   // 15f1: new java/util/NoSuchElementException
   // 15f4: dup
   // 15f5: ldc_w "Collection contains no element matching the predicate."
   // 15f8: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
   // 15fb: athrow
   // 15fc: astore 18
   // 15fe: aload 14
   // 1600: aload 16
   // 1602: aload 18
   // 1604: checkcast com/auralys/desktop/TrayItem
   // 1607: invokevirtual com/auralys/desktop/TrayItem.getChecked ()Ljava/lang/Boolean;
   // 160a: bipush 0
   // 160b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 160e: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1611: aconst_null
   // 1612: bipush 8
   // 1614: aconst_null
   // 1615: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1618: aload 1
   // 1619: ldc_w "paused: first item says Putar"
   // 161c: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 161f: new com/auralys/desktop/TrayState
   // 1622: dup
   // 1623: bipush 1
   // 1624: bipush 0
   // 1625: ldc_w "A"
   // 1628: ldc_w "B"
   // 162b: bipush 0
   // 162c: bipush 0
   // 162d: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 1630: invokevirtual com/auralys/desktop/TrayMenuModel.items (Lcom/auralys/desktop/TrayState;)Ljava/util/List;
   // 1633: bipush 0
   // 1634: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1639: checkcast com/auralys/desktop/TrayItem
   // 163c: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 163f: ldc_w "Putar"
   // 1642: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1645: aconst_null
   // 1646: bipush 8
   // 1648: aconst_null
   // 1649: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 164c: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 164f: new com/auralys/desktop/TrayState
   // 1652: dup
   // 1653: bipush 1
   // 1654: bipush 1
   // 1655: ldc_w "x"
   // 1658: checkcast java/lang/CharSequence
   // 165b: sipush 200
   // 165e: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 1661: ldc_w "y"
   // 1664: checkcast java/lang/CharSequence
   // 1667: sipush 200
   // 166a: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 166d: bipush 0
   // 166e: bipush 0
   // 166f: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 1672: invokevirtual com/auralys/desktop/TrayMenuModel.items (Lcom/auralys/desktop/TrayState;)Ljava/util/List;
   // 1675: checkcast java/lang/Iterable
   // 1678: astore 9
   // 167a: bipush 0
   // 167b: istore 10
   // 167d: aload 9
   // 167f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1684: astore 11
   // 1686: aload 11
   // 1688: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 168d: ifeq 16c0
   // 1690: aload 11
   // 1692: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1697: astore 12
   // 1699: aload 12
   // 169b: checkcast com/auralys/desktop/TrayItem
   // 169e: astore 13
   // 16a0: bipush 0
   // 16a1: istore 17
   // 16a3: aload 13
   // 16a5: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 16a8: ifnonnull 16b7
   // 16ab: aload 13
   // 16ad: invokevirtual com/auralys/desktop/TrayItem.getSeparator ()Z
   // 16b0: ifne 16b7
   // 16b3: bipush 1
   // 16b4: goto 16b8
   // 16b7: bipush 0
   // 16b8: ifeq 1686
   // 16bb: aload 12
   // 16bd: goto 16cb
   // 16c0: new java/util/NoSuchElementException
   // 16c3: dup
   // 16c4: ldc_w "Collection contains no element matching the predicate."
   // 16c7: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
   // 16ca: athrow
   // 16cb: checkcast com/auralys/desktop/TrayItem
   // 16ce: astore 8
   // 16d0: aload 1
   // 16d1: ldc_w "a very long title is clipped to 48 characters with an ellipsis"
   // 16d4: aload 8
   // 16d6: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 16d9: invokevirtual java/lang/String.length ()I
   // 16dc: bipush 48
   // 16de: if_icmpgt 16f6
   // 16e1: aload 8
   // 16e3: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 16e6: ldc_w "…"
   // 16e9: bipush 0
   // 16ea: bipush 2
   // 16eb: aconst_null
   // 16ec: invokestatic kotlin/text/StringsKt.endsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 16ef: ifeq 16f6
   // 16f2: bipush 1
   // 16f3: goto 16f7
   // 16f6: bipush 0
   // 16f7: aload 8
   // 16f9: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 16fc: invokevirtual java/lang/String.length ()I
   // 16ff: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
   // 1702: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1705: aload 1
   // 1706: ldc_w "the tooltip never exceeds 127 characters"
   // 1709: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 170c: new com/auralys/desktop/TrayState
   // 170f: dup
   // 1710: bipush 1
   // 1711: bipush 1
   // 1712: ldc_w "x"
   // 1715: checkcast java/lang/CharSequence
   // 1718: sipush 300
   // 171b: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 171e: ldc_w "y"
   // 1721: checkcast java/lang/CharSequence
   // 1724: sipush 300
   // 1727: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 172a: bipush 0
   // 172b: bipush 0
   // 172c: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 172f: invokevirtual com/auralys/desktop/TrayMenuModel.tooltip (Lcom/auralys/desktop/TrayState;)Ljava/lang/String;
   // 1732: invokevirtual java/lang/String.length ()I
   // 1735: bipush 127
   // 1737: if_icmpgt 173e
   // 173a: bipush 1
   // 173b: goto 173f
   // 173e: bipush 0
   // 173f: aconst_null
   // 1740: bipush 8
   // 1742: aconst_null
   // 1743: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1746: aload 1
   // 1747: ldc_w "tooltip: idle = Auralys, paused marks 'dijeda'"
   // 174a: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 174d: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 1750: invokevirtual com/auralys/desktop/TrayMenuModel.getIdle ()Lcom/auralys/desktop/TrayState;
   // 1753: invokevirtual com/auralys/desktop/TrayMenuModel.tooltip (Lcom/auralys/desktop/TrayState;)Ljava/lang/String;
   // 1756: ldc_w "Auralys"
   // 1759: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 175c: ifeq 178c
   // 175f: getstatic com/auralys/desktop/TrayMenuModel.INSTANCE Lcom/auralys/desktop/TrayMenuModel;
   // 1762: new com/auralys/desktop/TrayState
   // 1765: dup
   // 1766: bipush 1
   // 1767: bipush 0
   // 1768: ldc_w "A"
   // 176b: ldc_w "B"
   // 176e: bipush 0
   // 176f: bipush 0
   // 1770: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 1773: invokevirtual com/auralys/desktop/TrayMenuModel.tooltip (Lcom/auralys/desktop/TrayState;)Ljava/lang/String;
   // 1776: checkcast java/lang/CharSequence
   // 1779: ldc_w "dijeda"
   // 177c: checkcast java/lang/CharSequence
   // 177f: bipush 0
   // 1780: bipush 2
   // 1781: aconst_null
   // 1782: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 1785: ifeq 178c
   // 1788: bipush 1
   // 1789: goto 178d
   // 178c: bipush 0
   // 178d: aconst_null
   // 178e: bipush 8
   // 1790: aconst_null
   // 1791: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1794: aload 1
   // 1795: ldc_w "the last item is Keluar"
   // 1798: aload 4
   // 179a: invokestatic kotlin/collections/CollectionsKt.last (Ljava/util/List;)Ljava/lang/Object;
   // 179d: checkcast com/auralys/desktop/TrayItem
   // 17a0: invokevirtual com/auralys/desktop/TrayItem.getCommand ()Lcom/auralys/desktop/TrayCommand;
   // 17a3: getstatic com/auralys/desktop/TrayCommand.QUIT Lcom/auralys/desktop/TrayCommand;
   // 17a6: if_acmpne 17ad
   // 17a9: bipush 1
   // 17aa: goto 17ae
   // 17ad: bipush 0
   // 17ae: aconst_null
   // 17af: bipush 8
   // 17b1: aconst_null
   // 17b2: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 17b5: nop
   // 17b6: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 17b9: pop
   // 17ba: ldc_w "tray controller"
   // 17bd: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 17c0: bipush 0
   // 17c1: istore 3
   // 17c2: new com/auralys/desktop/FakeTrayApi
   // 17c5: dup
   // 17c6: invokespecial com/auralys/desktop/FakeTrayApi.<init> ()V
   // 17c9: astore 4
   // 17cb: new kotlin/jvm/internal/Ref$LongRef
   // 17ce: dup
   // 17cf: invokespecial kotlin/jvm/internal/Ref$LongRef.<init> ()V
   // 17d2: astore 5
   // 17d4: new java/util/ArrayList
   // 17d7: dup
   // 17d8: invokespecial java/util/ArrayList.<init> ()V
   // 17db: astore 6
   // 17dd: new kotlin/jvm/internal/Ref$IntRef
   // 17e0: dup
   // 17e1: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 17e4: astore 7
   // 17e6: new java/util/ArrayList
   // 17e9: dup
   // 17ea: invokespecial java/util/ArrayList.<init> ()V
   // 17ed: astore 8
   // 17ef: new com/auralys/desktop/TrayController
   // 17f2: dup
   // 17f3: aload 4
   // 17f5: checkcast com/auralys/desktop/TrayApi
   // 17f8: aload 6
   // 17fa: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$0 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 17ff: aload 5
   // 1801: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$1 (Lkotlin/jvm/internal/Ref$LongRef;)J, ()Ljava/lang/Long; ]
   // 1806: aload 7
   // 1808: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$2 (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 180d: aload 8
   // 180f: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$3 (Ljava/util/ArrayList;Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit;, (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit; ]
   // 1814: lconst_0
   // 1815: bipush 32
   // 1817: aconst_null
   // 1818: invokespecial com/auralys/desktop/TrayController.<init> (Lcom/auralys/desktop/TrayApi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 181b: astore 9
   // 181d: aload 1
   // 181e: ldc_w "not wanted: nothing is added"
   // 1821: aload 4
   // 1823: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1826: ifne 1835
   // 1829: aload 9
   // 182b: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 182e: ifne 1835
   // 1831: bipush 1
   // 1832: goto 1836
   // 1835: bipush 0
   // 1836: aconst_null
   // 1837: bipush 8
   // 1839: aconst_null
   // 183a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 183d: aload 9
   // 183f: bipush 1
   // 1840: invokevirtual com/auralys/desktop/TrayController.setWanted (Z)V
   // 1843: aload 1
   // 1844: ldc_w "wanted: the icon is added once"
   // 1847: aload 4
   // 1849: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 184c: bipush 1
   // 184d: if_icmpne 185c
   // 1850: aload 9
   // 1852: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1855: ifeq 185c
   // 1858: bipush 1
   // 1859: goto 185d
   // 185c: bipush 0
   // 185d: aconst_null
   // 185e: bipush 8
   // 1860: aconst_null
   // 1861: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1864: aload 9
   // 1866: new com/auralys/desktop/TrayState
   // 1869: dup
   // 186a: bipush 1
   // 186b: bipush 1
   // 186c: ldc_w "Lagu"
   // 186f: ldc_w "Artis"
   // 1872: bipush 0
   // 1873: bipush 0
   // 1874: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 1877: invokevirtual com/auralys/desktop/TrayController.update (Lcom/auralys/desktop/TrayState;)V
   // 187a: aload 1
   // 187b: ldc_w "a new state updates the menu"
   // 187e: aload 4
   // 1880: invokevirtual com/auralys/desktop/FakeTrayApi.getUpdates ()I
   // 1883: bipush 1
   // 1884: if_icmpne 18a9
   // 1887: aload 4
   // 1889: invokevirtual com/auralys/desktop/FakeTrayApi.getItems ()Ljava/util/List;
   // 188c: dup
   // 188d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1890: bipush 0
   // 1891: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1896: checkcast com/auralys/desktop/TrayItem
   // 1899: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 189c: ldc_w "Jeda"
   // 189f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 18a2: ifeq 18a9
   // 18a5: bipush 1
   // 18a6: goto 18aa
   // 18a9: bipush 0
   // 18aa: aconst_null
   // 18ab: bipush 8
   // 18ad: aconst_null
   // 18ae: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 18b1: aload 9
   // 18b3: new com/auralys/desktop/TrayState
   // 18b6: dup
   // 18b7: bipush 1
   // 18b8: bipush 1
   // 18b9: ldc_w "Lagu"
   // 18bc: ldc_w "Artis"
   // 18bf: bipush 0
   // 18c0: bipush 0
   // 18c1: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 18c4: invokevirtual com/auralys/desktop/TrayController.update (Lcom/auralys/desktop/TrayState;)V
   // 18c7: aload 1
   // 18c8: ldc_w "the same state does nothing"
   // 18cb: aload 4
   // 18cd: invokevirtual com/auralys/desktop/FakeTrayApi.getUpdates ()I
   // 18d0: bipush 1
   // 18d1: if_icmpne 18d8
   // 18d4: bipush 1
   // 18d5: goto 18d9
   // 18d8: bipush 0
   // 18d9: aconst_null
   // 18da: bipush 8
   // 18dc: aconst_null
   // 18dd: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 18e0: aload 9
   // 18e2: new com/auralys/desktop/TrayState
   // 18e5: dup
   // 18e6: bipush 1
   // 18e7: bipush 0
   // 18e8: ldc_w "Lagu"
   // 18eb: ldc_w "Artis"
   // 18ee: bipush 0
   // 18ef: bipush 0
   // 18f0: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 18f3: invokevirtual com/auralys/desktop/TrayController.update (Lcom/auralys/desktop/TrayState;)V
   // 18f6: aload 1
   // 18f7: ldc_w "after pause the first item is Putar again"
   // 18fa: aload 4
   // 18fc: invokevirtual com/auralys/desktop/FakeTrayApi.getItems ()Ljava/util/List;
   // 18ff: dup
   // 1900: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1903: bipush 0
   // 1904: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1909: checkcast com/auralys/desktop/TrayItem
   // 190c: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 190f: ldc_w "Putar"
   // 1912: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1915: ifeq 1925
   // 1918: aload 4
   // 191a: invokevirtual com/auralys/desktop/FakeTrayApi.getUpdates ()I
   // 191d: bipush 2
   // 191e: if_icmpne 1925
   // 1921: bipush 1
   // 1922: goto 1926
   // 1925: bipush 0
   // 1926: aconst_null
   // 1927: bipush 8
   // 1929: aconst_null
   // 192a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 192d: aload 9
   // 192f: new com/auralys/desktop/TrayState
   // 1932: dup
   // 1933: bipush 1
   // 1934: bipush 0
   // 1935: ldc_w "Lagu 2"
   // 1938: ldc_w "Artis"
   // 193b: bipush 0
   // 193c: bipush 0
   // 193d: invokespecial com/auralys/desktop/TrayState.<init> (ZZLjava/lang/String;Ljava/lang/String;ZZ)V
   // 1940: invokevirtual com/auralys/desktop/TrayController.update (Lcom/auralys/desktop/TrayState;)V
   // 1943: aload 1
   // 1944: ldc_w "after skipping the song line follows"
   // 1947: aload 4
   // 1949: invokevirtual com/auralys/desktop/FakeTrayApi.getItems ()Ljava/util/List;
   // 194c: dup
   // 194d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1950: checkcast java/lang/Iterable
   // 1953: astore 10
   // 1955: astore 11
   // 1957: astore 12
   // 1959: bipush 0
   // 195a: istore 13
   // 195c: aload 10
   // 195e: instanceof java/util/Collection
   // 1961: ifeq 1975
   // 1964: aload 10
   // 1966: checkcast java/util/Collection
   // 1969: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 196e: ifeq 1975
   // 1971: bipush 0
   // 1972: goto 19ae
   // 1975: aload 10
   // 1977: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 197c: astore 14
   // 197e: aload 14
   // 1980: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1985: ifeq 19ad
   // 1988: aload 14
   // 198a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 198f: astore 15
   // 1991: aload 15
   // 1993: checkcast com/auralys/desktop/TrayItem
   // 1996: astore 16
   // 1998: bipush 0
   // 1999: istore 17
   // 199b: aload 16
   // 199d: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 19a0: ldc_w "Lagu 2 · Artis"
   // 19a3: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 19a6: ifeq 197e
   // 19a9: bipush 1
   // 19aa: goto 19ae
   // 19ad: bipush 0
   // 19ae: istore 18
   // 19b0: aload 12
   // 19b2: aload 11
   // 19b4: iload 18
   // 19b6: aconst_null
   // 19b7: bipush 8
   // 19b9: aconst_null
   // 19ba: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 19bd: aload 5
   // 19bf: ldc2_w 1000
   // 19c2: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 19c5: aload 9
   // 19c7: invokevirtual com/auralys/desktop/TrayController.onIconClick ()V
   // 19ca: aload 5
   // 19cc: ldc2_w 1100
   // 19cf: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 19d2: aload 9
   // 19d4: invokevirtual com/auralys/desktop/TrayController.onIconClick ()V
   // 19d7: aload 5
   // 19d9: ldc2_w 1500
   // 19dc: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 19df: aload 9
   // 19e1: invokevirtual com/auralys/desktop/TrayController.onIconClick ()V
   // 19e4: aload 1
   // 19e5: ldc_w "click toggles the window; the second click of a double click is ignored"
   // 19e8: aload 7
   // 19ea: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 19ed: bipush 2
   // 19ee: if_icmpne 19f5
   // 19f1: bipush 1
   // 19f2: goto 19f6
   // 19f5: bipush 0
   // 19f6: aload 7
   // 19f8: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 19fb: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "toggles=\u0001" ]
   // 1a00: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1a03: aload 9
   // 1a05: getstatic com/auralys/desktop/TrayCommand.QUIT Lcom/auralys/desktop/TrayCommand;
   // 1a08: invokevirtual com/auralys/desktop/TrayController.onCommand (Lcom/auralys/desktop/TrayCommand;)V
   // 1a0b: aload 9
   // 1a0d: getstatic com/auralys/desktop/TrayCommand.ISLAND Lcom/auralys/desktop/TrayCommand;
   // 1a10: invokevirtual com/auralys/desktop/TrayController.onCommand (Lcom/auralys/desktop/TrayCommand;)V
   // 1a13: aload 1
   // 1a14: ldc_w "menu commands reach the app"
   // 1a17: aload 8
   // 1a19: bipush 2
   // 1a1a: anewarray 654
   // 1a1d: astore 10
   // 1a1f: aload 10
   // 1a21: bipush 0
   // 1a22: getstatic com/auralys/desktop/TrayCommand.QUIT Lcom/auralys/desktop/TrayCommand;
   // 1a25: aastore
   // 1a26: aload 10
   // 1a28: bipush 1
   // 1a29: getstatic com/auralys/desktop/TrayCommand.ISLAND Lcom/auralys/desktop/TrayCommand;
   // 1a2c: aastore
   // 1a2d: aload 10
   // 1a2f: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1a32: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1a35: aconst_null
   // 1a36: bipush 8
   // 1a38: aconst_null
   // 1a39: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1a3c: aload 9
   // 1a3e: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1a41: aload 1
   // 1a42: ldc_w "same taskbar: nothing happens"
   // 1a45: aload 4
   // 1a47: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1a4a: bipush 1
   // 1a4b: if_icmpne 1a5a
   // 1a4e: aload 4
   // 1a50: invokevirtual com/auralys/desktop/FakeTrayApi.getRemoves ()I
   // 1a53: ifne 1a5a
   // 1a56: bipush 1
   // 1a57: goto 1a5b
   // 1a5a: bipush 0
   // 1a5b: aconst_null
   // 1a5c: bipush 8
   // 1a5e: aconst_null
   // 1a5f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1a62: aload 4
   // 1a64: lconst_0
   // 1a65: invokevirtual com/auralys/desktop/FakeTrayApi.setHandle (J)V
   // 1a68: aload 9
   // 1a6a: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1a6d: aload 1
   // 1a6e: ldc_w "Explorer gone for a moment (no taskbar yet): nothing happens"
   // 1a71: aload 4
   // 1a73: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1a76: bipush 1
   // 1a77: if_icmpne 1a8e
   // 1a7a: aload 4
   // 1a7c: invokevirtual com/auralys/desktop/FakeTrayApi.getRemoves ()I
   // 1a7f: ifne 1a8e
   // 1a82: aload 9
   // 1a84: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1a87: ifeq 1a8e
   // 1a8a: bipush 1
   // 1a8b: goto 1a8f
   // 1a8e: bipush 0
   // 1a8f: aconst_null
   // 1a90: bipush 8
   // 1a92: aconst_null
   // 1a93: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1a96: aload 4
   // 1a98: ldc2_w 200
   // 1a9b: invokevirtual com/auralys/desktop/FakeTrayApi.setHandle (J)V
   // 1a9e: aload 9
   // 1aa0: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1aa3: aload 1
   // 1aa4: ldc_w "Explorer restarted (new taskbar): the icon is removed and added again, with the current menu"
   // 1aa7: aload 4
   // 1aa9: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1aac: bipush 2
   // 1aad: if_icmpne 1b37
   // 1ab0: aload 4
   // 1ab2: invokevirtual com/auralys/desktop/FakeTrayApi.getRemoves ()I
   // 1ab5: bipush 1
   // 1ab6: if_icmpne 1b37
   // 1ab9: aload 9
   // 1abb: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1abe: ifeq 1b37
   // 1ac1: aload 4
   // 1ac3: invokevirtual com/auralys/desktop/FakeTrayApi.getItems ()Ljava/util/List;
   // 1ac6: dup
   // 1ac7: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1aca: checkcast java/lang/Iterable
   // 1acd: astore 10
   // 1acf: astore 11
   // 1ad1: astore 12
   // 1ad3: bipush 0
   // 1ad4: istore 13
   // 1ad6: aload 10
   // 1ad8: instanceof java/util/Collection
   // 1adb: ifeq 1aef
   // 1ade: aload 10
   // 1ae0: checkcast java/util/Collection
   // 1ae3: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1ae8: ifeq 1aef
   // 1aeb: bipush 0
   // 1aec: goto 1b28
   // 1aef: aload 10
   // 1af1: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1af6: astore 14
   // 1af8: aload 14
   // 1afa: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1aff: ifeq 1b27
   // 1b02: aload 14
   // 1b04: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1b09: astore 15
   // 1b0b: aload 15
   // 1b0d: checkcast com/auralys/desktop/TrayItem
   // 1b10: astore 16
   // 1b12: bipush 0
   // 1b13: istore 17
   // 1b15: aload 16
   // 1b17: invokevirtual com/auralys/desktop/TrayItem.getLabel ()Ljava/lang/String;
   // 1b1a: ldc_w "Lagu 2 · Artis"
   // 1b1d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1b20: ifeq 1af8
   // 1b23: bipush 1
   // 1b24: goto 1b28
   // 1b27: bipush 0
   // 1b28: istore 18
   // 1b2a: aload 12
   // 1b2c: aload 11
   // 1b2e: iload 18
   // 1b30: ifeq 1b37
   // 1b33: bipush 1
   // 1b34: goto 1b38
   // 1b37: bipush 0
   // 1b38: aload 4
   // 1b3a: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1b3d: aload 4
   // 1b3f: invokevirtual com/auralys/desktop/FakeTrayApi.getRemoves ()I
   // 1b42: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "adds=\u0001 removes=\u0001" ]
   // 1b47: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1b4a: aload 9
   // 1b4c: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1b4f: aload 1
   // 1b50: ldc_w "no repeat after that"
   // 1b53: aload 4
   // 1b55: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1b58: bipush 2
   // 1b59: if_icmpne 1b60
   // 1b5c: bipush 1
   // 1b5d: goto 1b61
   // 1b60: bipush 0
   // 1b61: aconst_null
   // 1b62: bipush 8
   // 1b64: aconst_null
   // 1b65: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1b68: aload 9
   // 1b6a: bipush 0
   // 1b6b: invokevirtual com/auralys/desktop/TrayController.setWanted (Z)V
   // 1b6e: aload 1
   // 1b6f: ldc_w "switched off: the icon is removed"
   // 1b72: aload 4
   // 1b74: invokevirtual com/auralys/desktop/FakeTrayApi.getRemoves ()I
   // 1b77: bipush 2
   // 1b78: if_icmpne 1b87
   // 1b7b: aload 9
   // 1b7d: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1b80: ifne 1b87
   // 1b83: bipush 1
   // 1b84: goto 1b88
   // 1b87: bipush 0
   // 1b88: aconst_null
   // 1b89: bipush 8
   // 1b8b: aconst_null
   // 1b8c: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1b8f: aload 9
   // 1b91: invokevirtual com/auralys/desktop/TrayController.stop ()V
   // 1b94: aload 1
   // 1b95: ldc_w "stop() twice is harmless"
   // 1b98: aload 4
   // 1b9a: invokevirtual com/auralys/desktop/FakeTrayApi.getRemoves ()I
   // 1b9d: bipush 2
   // 1b9e: if_icmpne 1ba5
   // 1ba1: bipush 1
   // 1ba2: goto 1ba6
   // 1ba5: bipush 0
   // 1ba6: aconst_null
   // 1ba7: bipush 8
   // 1ba9: aconst_null
   // 1baa: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1bad: new com/auralys/desktop/FakeTrayApi
   // 1bb0: dup
   // 1bb1: invokespecial com/auralys/desktop/FakeTrayApi.<init> ()V
   // 1bb4: astore 13
   // 1bb6: aload 13
   // 1bb8: astore 14
   // 1bba: bipush 0
   // 1bbb: istore 15
   // 1bbd: aload 14
   // 1bbf: bipush 3
   // 1bc0: invokevirtual com/auralys/desktop/FakeTrayApi.setFailAdds (I)V
   // 1bc3: aload 13
   // 1bc5: astore 10
   // 1bc7: aload 5
   // 1bc9: lconst_0
   // 1bca: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1bcd: new java/util/ArrayList
   // 1bd0: dup
   // 1bd1: invokespecial java/util/ArrayList.<init> ()V
   // 1bd4: astore 13
   // 1bd6: new com/auralys/desktop/TrayController
   // 1bd9: dup
   // 1bda: aload 10
   // 1bdc: checkcast com/auralys/desktop/TrayApi
   // 1bdf: aload 13
   // 1be1: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$7 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1be6: aload 5
   // 1be8: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$8 (Lkotlin/jvm/internal/Ref$LongRef;)J, ()Ljava/lang/Long; ]
   // 1bed: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$9 ()Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1bf2: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$10 (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit;, (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit; ]
   // 1bf7: lconst_0
   // 1bf8: bipush 32
   // 1bfa: aconst_null
   // 1bfb: invokespecial com/auralys/desktop/TrayController.<init> (Lcom/auralys/desktop/TrayApi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1bfe: astore 14
   // 1c00: aload 14
   // 1c02: bipush 1
   // 1c03: invokevirtual com/auralys/desktop/TrayController.setWanted (Z)V
   // 1c06: aload 1
   // 1c07: ldc_w "first add fails: not active, one log line"
   // 1c0a: aload 14
   // 1c0c: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1c0f: ifne 1c1f
   // 1c12: aload 13
   // 1c14: invokevirtual java/util/ArrayList.size ()I
   // 1c17: bipush 1
   // 1c18: if_icmpne 1c1f
   // 1c1b: bipush 1
   // 1c1c: goto 1c20
   // 1c1f: bipush 0
   // 1c20: aconst_null
   // 1c21: bipush 8
   // 1c23: aconst_null
   // 1c24: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1c27: aload 5
   // 1c29: ldc2_w 1000
   // 1c2c: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1c2f: aload 14
   // 1c31: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1c34: aload 1
   // 1c35: ldc_w "no retry before 4 s"
   // 1c38: aload 10
   // 1c3a: invokevirtual com/auralys/desktop/FakeTrayApi.getFailAdds ()I
   // 1c3d: bipush 2
   // 1c3e: if_icmpne 1c45
   // 1c41: bipush 1
   // 1c42: goto 1c46
   // 1c45: bipush 0
   // 1c46: aconst_null
   // 1c47: bipush 8
   // 1c49: aconst_null
   // 1c4a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1c4d: aload 5
   // 1c4f: ldc2_w 4000
   // 1c52: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1c55: aload 14
   // 1c57: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1c5a: aload 5
   // 1c5c: ldc2_w 8000
   // 1c5f: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1c62: aload 14
   // 1c64: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1c67: aload 1
   // 1c68: ldc_w "retries every 4 s"
   // 1c6b: aload 10
   // 1c6d: invokevirtual com/auralys/desktop/FakeTrayApi.getFailAdds ()I
   // 1c70: ifne 1c7f
   // 1c73: aload 14
   // 1c75: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1c78: ifne 1c7f
   // 1c7b: bipush 1
   // 1c7c: goto 1c80
   // 1c7f: bipush 0
   // 1c80: aconst_null
   // 1c81: bipush 8
   // 1c83: aconst_null
   // 1c84: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1c87: aload 5
   // 1c89: ldc2_w 12000
   // 1c8c: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1c8f: aload 14
   // 1c91: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1c94: aload 1
   // 1c95: ldc_w "the fourth try succeeds"
   // 1c98: aload 14
   // 1c9a: invokevirtual com/auralys/desktop/TrayController.getActive ()Z
   // 1c9d: ifeq 1cad
   // 1ca0: aload 10
   // 1ca2: invokevirtual com/auralys/desktop/FakeTrayApi.getAdds ()I
   // 1ca5: bipush 1
   // 1ca6: if_icmpne 1cad
   // 1ca9: bipush 1
   // 1caa: goto 1cae
   // 1cad: bipush 0
   // 1cae: aconst_null
   // 1caf: bipush 8
   // 1cb1: aconst_null
   // 1cb2: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1cb5: new com/auralys/desktop/FakeTrayApi
   // 1cb8: dup
   // 1cb9: invokespecial com/auralys/desktop/FakeTrayApi.<init> ()V
   // 1cbc: astore 16
   // 1cbe: aload 16
   // 1cc0: astore 17
   // 1cc2: bipush 0
   // 1cc3: istore 19
   // 1cc5: aload 17
   // 1cc7: bipush 100
   // 1cc9: invokevirtual com/auralys/desktop/FakeTrayApi.setFailAdds (I)V
   // 1ccc: aload 16
   // 1cce: astore 15
   // 1cd0: aload 5
   // 1cd2: lconst_0
   // 1cd3: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1cd6: new com/auralys/desktop/TrayController
   // 1cd9: dup
   // 1cda: aload 15
   // 1cdc: checkcast com/auralys/desktop/TrayApi
   // 1cdf: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$12 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1ce4: aload 5
   // 1ce6: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$13 (Lkotlin/jvm/internal/Ref$LongRef;)J, ()Ljava/lang/Long; ]
   // 1ceb: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$14 ()Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1cf0: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$15 (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit;, (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit; ]
   // 1cf5: lconst_0
   // 1cf6: bipush 32
   // 1cf8: aconst_null
   // 1cf9: invokespecial com/auralys/desktop/TrayController.<init> (Lcom/auralys/desktop/TrayApi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1cfc: astore 16
   // 1cfe: aload 16
   // 1d00: bipush 1
   // 1d01: invokevirtual com/auralys/desktop/TrayController.setWanted (Z)V
   // 1d04: bipush 1
   // 1d05: istore 17
   // 1d07: iload 17
   // 1d09: bipush 7
   // 1d0b: if_icmpge 1d28
   // 1d0e: aload 5
   // 1d10: aload 5
   // 1d12: getfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1d15: sipush 4000
   // 1d18: i2l
   // 1d19: ladd
   // 1d1a: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1d1d: aload 16
   // 1d1f: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1d22: iinc 17 1
   // 1d25: goto 1d07
   // 1d28: aload 15
   // 1d2a: invokevirtual com/auralys/desktop/FakeTrayApi.getFailAdds ()I
   // 1d2d: istore 17
   // 1d2f: aload 5
   // 1d31: aload 5
   // 1d33: getfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1d36: sipush 5000
   // 1d39: i2l
   // 1d3a: ladd
   // 1d3b: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1d3e: aload 16
   // 1d40: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1d43: aload 1
   // 1d44: ldc_w "after 6 failures the retry backs off to 30 s"
   // 1d47: aload 15
   // 1d49: invokevirtual com/auralys/desktop/FakeTrayApi.getFailAdds ()I
   // 1d4c: iload 17
   // 1d4e: if_icmpne 1d55
   // 1d51: bipush 1
   // 1d52: goto 1d56
   // 1d55: bipush 0
   // 1d56: aconst_null
   // 1d57: bipush 8
   // 1d59: aconst_null
   // 1d5a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1d5d: aload 5
   // 1d5f: aload 5
   // 1d61: getfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1d64: sipush 30000
   // 1d67: i2l
   // 1d68: ladd
   // 1d69: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 1d6c: aload 16
   // 1d6e: invokevirtual com/auralys/desktop/TrayController.tick ()V
   // 1d71: aload 1
   // 1d72: ldc_w "and tries again after 30 s"
   // 1d75: aload 15
   // 1d77: invokevirtual com/auralys/desktop/FakeTrayApi.getFailAdds ()I
   // 1d7a: iload 17
   // 1d7c: bipush 1
   // 1d7d: isub
   // 1d7e: if_icmpne 1d85
   // 1d81: bipush 1
   // 1d82: goto 1d86
   // 1d85: bipush 0
   // 1d86: aconst_null
   // 1d87: bipush 8
   // 1d89: aconst_null
   // 1d8a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1d8d: new com/auralys/desktop/FakeTrayApi
   // 1d90: dup
   // 1d91: invokespecial com/auralys/desktop/FakeTrayApi.<init> ()V
   // 1d94: astore 20
   // 1d96: aload 20
   // 1d98: astore 21
   // 1d9a: bipush 0
   // 1d9b: istore 22
   // 1d9d: aload 21
   // 1d9f: bipush 0
   // 1da0: invokevirtual com/auralys/desktop/FakeTrayApi.setSupported (Z)V
   // 1da3: aload 20
   // 1da5: astore 19
   // 1da7: aload 1
   // 1da8: ldc_w "an unsupported tray is reported"
   // 1dab: new com/auralys/desktop/TrayController
   // 1dae: dup
   // 1daf: aload 19
   // 1db1: checkcast com/auralys/desktop/TrayApi
   // 1db4: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$17 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1db9: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$18 ()J, ()Ljava/lang/Long; ]
   // 1dbe: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$19 ()Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1dc3: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$14$20 (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit;, (Lcom/auralys/desktop/TrayCommand;)Lkotlin/Unit; ]
   // 1dc8: lconst_0
   // 1dc9: bipush 32
   // 1dcb: aconst_null
   // 1dcc: invokespecial com/auralys/desktop/TrayController.<init> (Lcom/auralys/desktop/TrayApi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1dcf: invokevirtual com/auralys/desktop/TrayController.getSupported ()Z
   // 1dd2: ifne 1dd9
   // 1dd5: bipush 1
   // 1dd6: goto 1dda
   // 1dd9: bipush 0
   // 1dda: aconst_null
   // 1ddb: bipush 8
   // 1ddd: aconst_null
   // 1dde: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1de1: nop
   // 1de2: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1de5: pop
   // 1de6: ldc_w "window control"
   // 1de9: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 1dec: bipush 0
   // 1ded: istore 3
   // 1dee: new kotlin/jvm/internal/Ref$IntRef
   // 1df1: dup
   // 1df2: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 1df5: astore 4
   // 1df7: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1dfa: aload 4
   // 1dfc: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$15$0 (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1e01: invokevirtual com/auralys/desktop/WindowControl.setReleaseUiMemory (Lkotlin/jvm/functions/Function0;)V
   // 1e04: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e07: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$15$1 ()Z, ()Ljava/lang/Boolean; ]
   // 1e0c: invokevirtual com/auralys/desktop/WindowControl.setTrayActive (Lkotlin/jvm/functions/Function0;)V
   // 1e0f: aload 1
   // 1e10: ldc_w "no tray icon: the window refuses to hide (the app must not vanish)"
   // 1e13: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e16: lconst_0
   // 1e17: bipush 1
   // 1e18: aconst_null
   // 1e19: invokestatic com/auralys/desktop/WindowControl.hide$default (Lcom/auralys/desktop/WindowControl;JILjava/lang/Object;)Z
   // 1e1c: ifne 1e2c
   // 1e1f: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e22: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1e25: ifne 1e2c
   // 1e28: bipush 1
   // 1e29: goto 1e2d
   // 1e2c: bipush 0
   // 1e2d: aconst_null
   // 1e2e: bipush 8
   // 1e30: aconst_null
   // 1e31: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e34: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e37: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$15$2 ()Z, ()Ljava/lang/Boolean; ]
   // 1e3c: invokevirtual com/auralys/desktop/WindowControl.setTrayActive (Lkotlin/jvm/functions/Function0;)V
   // 1e3f: aload 1
   // 1e40: ldc_w "tray icon there: hide works and lets go of UI memory once"
   // 1e43: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e46: ldc2_w 1000
   // 1e49: invokevirtual com/auralys/desktop/WindowControl.hide (J)Z
   // 1e4c: ifeq 1e65
   // 1e4f: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e52: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1e55: ifeq 1e65
   // 1e58: aload 4
   // 1e5a: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 1e5d: bipush 1
   // 1e5e: if_icmpne 1e65
   // 1e61: bipush 1
   // 1e62: goto 1e66
   // 1e65: bipush 0
   // 1e66: aconst_null
   // 1e67: bipush 8
   // 1e69: aconst_null
   // 1e6a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e6d: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e70: ldc2_w 1500
   // 1e73: invokevirtual com/auralys/desktop/WindowControl.hide (J)Z
   // 1e76: pop
   // 1e77: aload 1
   // 1e78: ldc_w "hiding twice releases once"
   // 1e7b: aload 4
   // 1e7d: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 1e80: bipush 1
   // 1e81: if_icmpne 1e88
   // 1e84: bipush 1
   // 1e85: goto 1e89
   // 1e88: bipush 0
   // 1e89: aconst_null
   // 1e8a: bipush 8
   // 1e8c: aconst_null
   // 1e8d: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e90: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1e93: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$15$3 ()Z, ()Ljava/lang/Boolean; ]
   // 1e98: invokevirtual com/auralys/desktop/WindowControl.setTrayActive (Lkotlin/jvm/functions/Function0;)V
   // 1e9b: aload 1
   // 1e9c: ldc_w "hidden, then the icon is lost: nothing for 12 s..."
   // 1e9f: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1ea2: ldc2_w 6000
   // 1ea5: lconst_0
   // 1ea6: bipush 2
   // 1ea7: aconst_null
   // 1ea8: invokestatic com/auralys/desktop/WindowControl.guard$default (Lcom/auralys/desktop/WindowControl;JJILjava/lang/Object;)Z
   // 1eab: ifne 1ebb
   // 1eae: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1eb1: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1eb4: ifeq 1ebb
   // 1eb7: bipush 1
   // 1eb8: goto 1ebc
   // 1ebb: bipush 0
   // 1ebc: aconst_null
   // 1ebd: bipush 8
   // 1ebf: aconst_null
   // 1ec0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1ec3: aload 1
   // 1ec4: ldc_w "...then the window comes back by itself"
   // 1ec7: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1eca: ldc2_w 13000
   // 1ecd: lconst_0
   // 1ece: bipush 2
   // 1ecf: aconst_null
   // 1ed0: invokestatic com/auralys/desktop/WindowControl.guard$default (Lcom/auralys/desktop/WindowControl;JJILjava/lang/Object;)Z
   // 1ed3: ifeq 1ee3
   // 1ed6: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1ed9: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1edc: ifne 1ee3
   // 1edf: bipush 1
   // 1ee0: goto 1ee4
   // 1ee3: bipush 0
   // 1ee4: aconst_null
   // 1ee5: bipush 8
   // 1ee7: aconst_null
   // 1ee8: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1eeb: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1eee: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$15$4 ()Z, ()Ljava/lang/Boolean; ]
   // 1ef3: invokevirtual com/auralys/desktop/WindowControl.setTrayActive (Lkotlin/jvm/functions/Function0;)V
   // 1ef6: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1ef9: invokevirtual com/auralys/desktop/WindowControl.toggle ()V
   // 1efc: aload 1
   // 1efd: ldc_w "toggle hides a showing window"
   // 1f00: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f03: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1f06: aconst_null
   // 1f07: bipush 8
   // 1f09: aconst_null
   // 1f0a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1f0d: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f10: invokevirtual com/auralys/desktop/WindowControl.toggle ()V
   // 1f13: aload 1
   // 1f14: ldc_w "toggle shows a hidden window"
   // 1f17: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f1a: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1f1d: ifne 1f24
   // 1f20: bipush 1
   // 1f21: goto 1f25
   // 1f24: bipush 0
   // 1f25: aconst_null
   // 1f26: bipush 8
   // 1f28: aconst_null
   // 1f29: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1f2c: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f2f: lconst_0
   // 1f30: invokevirtual com/auralys/desktop/WindowControl.startHidden (J)V
   // 1f33: aload 1
   // 1f34: ldc_w "start hidden"
   // 1f37: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f3a: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1f3d: aconst_null
   // 1f3e: bipush 8
   // 1f40: aconst_null
   // 1f41: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1f44: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f47: invokevirtual com/auralys/desktop/WindowControl.show ()V
   // 1f4a: aload 1
   // 1f4b: ldc_w "show"
   // 1f4e: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f51: invokevirtual com/auralys/desktop/WindowControl.getHidden ()Z
   // 1f54: ifne 1f5b
   // 1f57: bipush 1
   // 1f58: goto 1f5c
   // 1f5b: bipush 0
   // 1f5c: aconst_null
   // 1f5d: bipush 8
   // 1f5f: aconst_null
   // 1f60: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1f63: getstatic com/auralys/desktop/WindowControl.INSTANCE Lcom/auralys/desktop/WindowControl;
   // 1f66: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$15$5 ()Z, ()Ljava/lang/Boolean; ]
   // 1f6b: invokevirtual com/auralys/desktop/WindowControl.setTrayActive (Lkotlin/jvm/functions/Function0;)V
   // 1f6e: nop
   // 1f6f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1f72: pop
   // 1f73: ldc_w "tray image"
   // 1f76: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 1f79: bipush 0
   // 1f7a: istore 3
   // 1f7b: getstatic com/auralys/desktop/TrayImage.INSTANCE Lcom/auralys/desktop/TrayImage;
   // 1f7e: bipush 16
   // 1f80: invokevirtual com/auralys/desktop/TrayImage.render (I)Ljava/awt/image/BufferedImage;
   // 1f83: astore 4
   // 1f85: getstatic com/auralys/desktop/TrayImage.INSTANCE Lcom/auralys/desktop/TrayImage;
   // 1f88: bipush 32
   // 1f8a: invokevirtual com/auralys/desktop/TrayImage.render (I)Ljava/awt/image/BufferedImage;
   // 1f8d: astore 5
   // 1f8f: getstatic com/auralys/desktop/TrayImage.INSTANCE Lcom/auralys/desktop/TrayImage;
   // 1f92: sipush 1000
   // 1f95: invokevirtual com/auralys/desktop/TrayImage.render (I)Ljava/awt/image/BufferedImage;
   // 1f98: astore 6
   // 1f9a: aload 1
   // 1f9b: ldc_w "the app icon is scaled to the requested size"
   // 1f9e: aload 4
   // 1fa0: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fa3: bipush 16
   // 1fa5: if_icmpne 1fcb
   // 1fa8: aload 4
   // 1faa: invokevirtual java/awt/image/BufferedImage.getHeight ()I
   // 1fad: bipush 16
   // 1faf: if_icmpne 1fcb
   // 1fb2: aload 5
   // 1fb4: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fb7: bipush 32
   // 1fb9: if_icmpne 1fcb
   // 1fbc: aload 6
   // 1fbe: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fc1: sipush 128
   // 1fc4: if_icmpne 1fcb
   // 1fc7: bipush 1
   // 1fc8: goto 1fcc
   // 1fcb: bipush 0
   // 1fcc: aload 4
   // 1fce: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fd1: aload 5
   // 1fd3: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fd6: aload 6
   // 1fd8: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fdb: invokedynamic makeConcatWithConstants (III)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001 \u0001" ]
   // 1fe0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1fe3: bipush 0
   // 1fe4: istore 7
   // 1fe6: bipush 0
   // 1fe7: istore 8
   // 1fe9: aload 4
   // 1feb: invokevirtual java/awt/image/BufferedImage.getHeight ()I
   // 1fee: istore 9
   // 1ff0: iload 8
   // 1ff2: iload 9
   // 1ff4: if_icmpge 202c
   // 1ff7: bipush 0
   // 1ff8: istore 10
   // 1ffa: aload 4
   // 1ffc: invokevirtual java/awt/image/BufferedImage.getWidth ()I
   // 1fff: istore 11
   // 2001: iload 10
   // 2003: iload 11
   // 2005: if_icmpge 2026
   // 2008: aload 4
   // 200a: iload 10
   // 200c: iload 8
   // 200e: invokevirtual java/awt/image/BufferedImage.getRGB (II)I
   // 2011: bipush 24
   // 2013: iushr
   // 2014: sipush 200
   // 2017: if_icmple 2020
   // 201a: iload 7
   // 201c: iinc 7 1
   // 201f: pop
   // 2020: iinc 10 1
   // 2023: goto 2001
   // 2026: iinc 8 1
   // 2029: goto 1ff0
   // 202c: aload 1
   // 202d: ldc_w "the scaled icon has visible pixels"
   // 2030: iload 7
   // 2032: bipush 40
   // 2034: if_icmple 203b
   // 2037: bipush 1
   // 2038: goto 203c
   // 203b: bipush 0
   // 203c: iload 7
   // 203e: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "opaque=\u0001" ]
   // 2043: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 2046: new com/auralys/desktop/AwtTrayApi
   // 2049: dup
   // 204a: invokespecial com/auralys/desktop/AwtTrayApi.<init> ()V
   // 204d: invokevirtual com/auralys/desktop/AwtTrayApi.taskbarHandle ()J
   // 2050: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "info  taskbar handle seen through FindWindowW(Shell_TrayWnd): \u0001 (0 = no taskbar in this session)" ]
   // 2055: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 2058: swap
   // 2059: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 205c: nop
   // 205d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2060: pop
   // 2061: ldc_w "start with Windows"
   // 2064: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 2067: aload 1
   // 2068: ldc_w "value with minimized flag"
   // 206b: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 206e: ldc_w "C:\\Program Files\\Auralys\\Auralys.exe"
   // 2071: bipush 1
   // 2072: invokevirtual com/auralys/desktop/AutostartValue.build (Ljava/lang/String;Z)Ljava/lang/String;
   // 2075: ldc_w "\"C:\\Program Files\\Auralys\\Auralys.exe\" --minimized"
   // 2078: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 207b: aconst_null
   // 207c: bipush 8
   // 207e: aconst_null
   // 207f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2082: aload 1
   // 2083: ldc_w "value without the flag"
   // 2086: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 2089: ldc_w "C:\\a\\Auralys.exe"
   // 208c: bipush 0
   // 208d: invokevirtual com/auralys/desktop/AutostartValue.build (Ljava/lang/String;Z)Ljava/lang/String;
   // 2090: ldc_w "\"C:\\a\\Auralys.exe\""
   // 2093: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2096: aconst_null
   // 2097: bipush 8
   // 2099: aconst_null
   // 209a: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 209d: bipush 0
   // 209e: istore 3
   // 209f: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 20a2: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 20a5: ldc_w "C:\\Users\\テスト 名\\AppData\\Local\\Auralys\\Auralys.exe"
   // 20a8: bipush 1
   // 20a9: invokevirtual com/auralys/desktop/AutostartValue.build (Ljava/lang/String;Z)Ljava/lang/String;
   // 20ac: invokevirtual com/auralys/desktop/AutostartValue.parse (Ljava/lang/String;)Lcom/auralys/desktop/AutostartValue$Parsed;
   // 20af: astore 4
   // 20b1: aload 1
   // 20b2: ldc_w "parse round trip (spaces, Japanese letters, flag)"
   // 20b5: aload 4
   // 20b7: ifnull 20d4
   // 20ba: aload 4
   // 20bc: invokevirtual com/auralys/desktop/AutostartValue$Parsed.getExe ()Ljava/lang/String;
   // 20bf: ldc_w "C:\\Users\\テスト 名\\AppData\\Local\\Auralys\\Auralys.exe"
   // 20c2: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 20c5: ifeq 20d4
   // 20c8: aload 4
   // 20ca: invokevirtual com/auralys/desktop/AutostartValue$Parsed.getMinimized ()Z
   // 20cd: ifeq 20d4
   // 20d0: bipush 1
   // 20d1: goto 20d5
   // 20d4: bipush 0
   // 20d5: aconst_null
   // 20d6: bipush 8
   // 20d8: aconst_null
   // 20d9: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 20dc: aload 1
   // 20dd: ldc_w "parse: no flag"
   // 20e0: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 20e3: ldc_w "\"C:\\x\\Auralys.exe\""
   // 20e6: invokevirtual com/auralys/desktop/AutostartValue.parse (Ljava/lang/String;)Lcom/auralys/desktop/AutostartValue$Parsed;
   // 20e9: dup
   // 20ea: ifnull 20fb
   // 20ed: invokevirtual com/auralys/desktop/AutostartValue$Parsed.getMinimized ()Z
   // 20f0: ifne 20f7
   // 20f3: bipush 1
   // 20f4: goto 20fd
   // 20f7: bipush 0
   // 20f8: goto 20fd
   // 20fb: pop
   // 20fc: bipush 0
   // 20fd: aconst_null
   // 20fe: bipush 8
   // 2100: aconst_null
   // 2101: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2104: aload 1
   // 2105: ldc_w "parse: unquoted hand-written value"
   // 2108: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 210b: ldc_w "C:\\x\\Auralys.exe --minimized"
   // 210e: invokevirtual com/auralys/desktop/AutostartValue.parse (Ljava/lang/String;)Lcom/auralys/desktop/AutostartValue$Parsed;
   // 2111: dup
   // 2112: ifnull 214e
   // 2115: astore 5
   // 2117: astore 6
   // 2119: astore 7
   // 211b: bipush 0
   // 211c: istore 8
   // 211e: aload 5
   // 2120: invokevirtual com/auralys/desktop/AutostartValue$Parsed.getExe ()Ljava/lang/String;
   // 2123: ldc_w "C:\\x\\Auralys.exe"
   // 2126: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2129: ifeq 2138
   // 212c: aload 5
   // 212e: invokevirtual com/auralys/desktop/AutostartValue$Parsed.getMinimized ()Z
   // 2131: ifeq 2138
   // 2134: bipush 1
   // 2135: goto 2139
   // 2138: bipush 0
   // 2139: istore 9
   // 213b: aload 7
   // 213d: aload 6
   // 213f: iload 9
   // 2141: nop
   // 2142: bipush 1
   // 2143: if_icmpne 214a
   // 2146: bipush 1
   // 2147: goto 2150
   // 214a: bipush 0
   // 214b: goto 2150
   // 214e: pop
   // 214f: bipush 0
   // 2150: aconst_null
   // 2151: bipush 8
   // 2153: aconst_null
   // 2154: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2157: aload 1
   // 2158: ldc_w "parse: empty / unterminated / empty path are damaged"
   // 215b: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 215e: ldc_w ""
   // 2161: invokevirtual com/auralys/desktop/AutostartValue.parse (Ljava/lang/String;)Lcom/auralys/desktop/AutostartValue$Parsed;
   // 2164: ifnonnull 2183
   // 2167: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 216a: ldc_w "\"C:\\x"
   // 216d: invokevirtual com/auralys/desktop/AutostartValue.parse (Ljava/lang/String;)Lcom/auralys/desktop/AutostartValue$Parsed;
   // 2170: ifnonnull 2183
   // 2173: getstatic com/auralys/desktop/AutostartValue.INSTANCE Lcom/auralys/desktop/AutostartValue;
   // 2176: ldc_w "\"\" --minimized"
   // 2179: invokevirtual com/auralys/desktop/AutostartValue.parse (Ljava/lang/String;)Lcom/auralys/desktop/AutostartValue$Parsed;
   // 217c: ifnonnull 2183
   // 217f: bipush 1
   // 2180: goto 2184
   // 2183: bipush 0
   // 2184: aconst_null
   // 2185: bipush 8
   // 2187: aconst_null
   // 2188: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 218b: nop
   // 218c: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 218f: pop
   // 2190: aload 1
   // 2191: ldc_w "--minimized with a working tray: hidden start, no splash"
   // 2194: getstatic com/auralys/desktop/LaunchArgs.INSTANCE Lcom/auralys/desktop/LaunchArgs;
   // 2197: bipush 1
   // 2198: anewarray 386
   // 219b: astore 3
   // 219c: aload 3
   // 219d: bipush 0
   // 219e: ldc_w "--minimized"
   // 21a1: aastore
   // 21a2: aload 3
   // 21a3: bipush 1
   // 21a4: invokevirtual com/auralys/desktop/LaunchArgs.plan ([Ljava/lang/String;Z)Lcom/auralys/desktop/LaunchArgs$Plan;
   // 21a7: astore 3
   // 21a8: aload 3
   // 21a9: astore 4
   // 21ab: astore 24
   // 21ad: astore 23
   // 21af: bipush 0
   // 21b0: istore 5
   // 21b2: aload 4
   // 21b4: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getStartHidden ()Z
   // 21b7: ifeq 21c6
   // 21ba: aload 4
   // 21bc: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getSplash ()Z
   // 21bf: ifne 21c6
   // 21c2: bipush 1
   // 21c3: goto 21c7
   // 21c6: bipush 0
   // 21c7: istore 25
   // 21c9: aload 23
   // 21cb: aload 24
   // 21cd: iload 25
   // 21cf: nop
   // 21d0: aconst_null
   // 21d1: bipush 8
   // 21d3: aconst_null
   // 21d4: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 21d7: aload 1
   // 21d8: ldc_w "--MINIMIZED is accepted in any case"
   // 21db: getstatic com/auralys/desktop/LaunchArgs.INSTANCE Lcom/auralys/desktop/LaunchArgs;
   // 21de: bipush 1
   // 21df: anewarray 386
   // 21e2: astore 3
   // 21e3: aload 3
   // 21e4: bipush 0
   // 21e5: ldc_w "--MINIMIZED"
   // 21e8: aastore
   // 21e9: aload 3
   // 21ea: bipush 1
   // 21eb: invokevirtual com/auralys/desktop/LaunchArgs.plan ([Ljava/lang/String;Z)Lcom/auralys/desktop/LaunchArgs$Plan;
   // 21ee: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getStartHidden ()Z
   // 21f1: aconst_null
   // 21f2: bipush 8
   // 21f4: aconst_null
   // 21f5: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 21f8: aload 1
   // 21f9: ldc_w "--minimized without a tray: a normal start with the splash"
   // 21fc: getstatic com/auralys/desktop/LaunchArgs.INSTANCE Lcom/auralys/desktop/LaunchArgs;
   // 21ff: bipush 1
   // 2200: anewarray 386
   // 2203: astore 3
   // 2204: aload 3
   // 2205: bipush 0
   // 2206: ldc_w "--minimized"
   // 2209: aastore
   // 220a: aload 3
   // 220b: bipush 0
   // 220c: invokevirtual com/auralys/desktop/LaunchArgs.plan ([Ljava/lang/String;Z)Lcom/auralys/desktop/LaunchArgs$Plan;
   // 220f: astore 3
   // 2210: aload 3
   // 2211: astore 4
   // 2213: astore 24
   // 2215: astore 23
   // 2217: bipush 0
   // 2218: istore 5
   // 221a: aload 4
   // 221c: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getStartHidden ()Z
   // 221f: ifne 222e
   // 2222: aload 4
   // 2224: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getSplash ()Z
   // 2227: ifeq 222e
   // 222a: bipush 1
   // 222b: goto 222f
   // 222e: bipush 0
   // 222f: istore 25
   // 2231: aload 23
   // 2233: aload 24
   // 2235: iload 25
   // 2237: nop
   // 2238: aconst_null
   // 2239: bipush 8
   // 223b: aconst_null
   // 223c: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 223f: aload 1
   // 2240: ldc_w "no arguments: normal start"
   // 2243: getstatic com/auralys/desktop/LaunchArgs.INSTANCE Lcom/auralys/desktop/LaunchArgs;
   // 2246: bipush 0
   // 2247: anewarray 386
   // 224a: bipush 1
   // 224b: invokevirtual com/auralys/desktop/LaunchArgs.plan ([Ljava/lang/String;Z)Lcom/auralys/desktop/LaunchArgs$Plan;
   // 224e: astore 3
   // 224f: aload 3
   // 2250: astore 4
   // 2252: astore 24
   // 2254: astore 23
   // 2256: bipush 0
   // 2257: istore 5
   // 2259: aload 4
   // 225b: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getStartHidden ()Z
   // 225e: ifne 226d
   // 2261: aload 4
   // 2263: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getSplash ()Z
   // 2266: ifeq 226d
   // 2269: bipush 1
   // 226a: goto 226e
   // 226d: bipush 0
   // 226e: istore 25
   // 2270: aload 23
   // 2272: aload 24
   // 2274: iload 25
   // 2276: nop
   // 2277: aconst_null
   // 2278: bipush 8
   // 227a: aconst_null
   // 227b: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 227e: aload 1
   // 227f: ldc_w "--no-splash alone: no splash, visible"
   // 2282: getstatic com/auralys/desktop/LaunchArgs.INSTANCE Lcom/auralys/desktop/LaunchArgs;
   // 2285: bipush 1
   // 2286: anewarray 386
   // 2289: astore 3
   // 228a: aload 3
   // 228b: bipush 0
   // 228c: ldc_w "--no-splash"
   // 228f: aastore
   // 2290: aload 3
   // 2291: bipush 1
   // 2292: invokevirtual com/auralys/desktop/LaunchArgs.plan ([Ljava/lang/String;Z)Lcom/auralys/desktop/LaunchArgs$Plan;
   // 2295: astore 3
   // 2296: aload 3
   // 2297: astore 4
   // 2299: astore 24
   // 229b: astore 23
   // 229d: bipush 0
   // 229e: istore 5
   // 22a0: aload 4
   // 22a2: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getStartHidden ()Z
   // 22a5: ifne 22b4
   // 22a8: aload 4
   // 22aa: invokevirtual com/auralys/desktop/LaunchArgs$Plan.getSplash ()Z
   // 22ad: ifne 22b4
   // 22b0: bipush 1
   // 22b1: goto 22b5
   // 22b4: bipush 0
   // 22b5: istore 25
   // 22b7: aload 23
   // 22b9: aload 24
   // 22bb: iload 25
   // 22bd: nop
   // 22be: aconst_null
   // 22bf: bipush 8
   // 22c1: aconst_null
   // 22c2: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 22c5: new com/auralys/desktop/JnaRegistry
   // 22c8: dup
   // 22c9: invokespecial com/auralys/desktop/JnaRegistry.<init> ()V
   // 22cc: astore 3
   // 22cd: invokestatic java/lang/System.nanoTime ()J
   // 22d0: invokestatic java/lang/Long.toHexString (J)Ljava/lang/String;
   // 22d3: invokestatic java/lang/Math.random ()D
   // 22d6: ldc_w 65535
   // 22d9: i2d
   // 22da: dmul
   // 22db: d2i
   // 22dc: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
   // 22df: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
   // 22e4: astore 4
   // 22e6: aload 4
   // 22e8: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Software\\AuralysTest-\u0001" ]
   // 22ed: astore 5
   // 22ef: aload 5
   // 22f1: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\\Run" ]
   // 22f6: astore 6
   // 22f8: nop
   // 22f9: aload 1
   // 22fa: ldc_w "throw-away key does not exist yet"
   // 22fd: aload 3
   // 22fe: aload 6
   // 2300: invokevirtual com/auralys/desktop/JnaRegistry.keyExists$AuralysDesktop_app (Ljava/lang/String;)Z
   // 2303: ifne 230a
   // 2306: bipush 1
   // 2307: goto 230b
   // 230a: bipush 0
   // 230b: aconst_null
   // 230c: bipush 8
   // 230e: aconst_null
   // 230f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2312: aload 1
   // 2313: ldc_w "missing value reads as null"
   // 2316: aload 3
   // 2317: aload 6
   // 2319: ldc_w "Auralys"
   // 231c: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 231f: ifnonnull 2326
   // 2322: bipush 1
   // 2323: goto 2327
   // 2326: bipush 0
   // 2327: aconst_null
   // 2328: bipush 8
   // 232a: aconst_null
   // 232b: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 232e: aload 1
   // 232f: ldc_w "delete of a missing value is fine"
   // 2332: aload 3
   // 2333: aload 6
   // 2335: ldc_w "Auralys"
   // 2338: invokevirtual com/auralys/desktop/JnaRegistry.deleteValue (Ljava/lang/String;Ljava/lang/String;)Z
   // 233b: aconst_null
   // 233c: bipush 8
   // 233e: aconst_null
   // 233f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2342: aload 1
   // 2343: ldc_w "write creates the key and the value"
   // 2346: aload 3
   // 2347: aload 6
   // 2349: ldc_w "Auralys"
   // 234c: ldc_w "\"C:\\a b\\テスト\\x.exe\" --minimized"
   // 234f: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 2352: aconst_null
   // 2353: bipush 8
   // 2355: aconst_null
   // 2356: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2359: aload 1
   // 235a: ldc_w "value reads back exactly"
   // 235d: aload 3
   // 235e: aload 6
   // 2360: ldc_w "Auralys"
   // 2363: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 2366: ldc_w "\"C:\\a b\\テスト\\x.exe\" --minimized"
   // 2369: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 236c: aconst_null
   // 236d: bipush 8
   // 236f: aconst_null
   // 2370: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2373: aload 3
   // 2374: aload 6
   // 2376: ldc_w "Auralys"
   // 2379: ldc_w "second"
   // 237c: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 237f: pop
   // 2380: aload 1
   // 2381: ldc_w "overwrite"
   // 2384: aload 3
   // 2385: aload 6
   // 2387: ldc_w "Auralys"
   // 238a: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 238d: ldc_w "second"
   // 2390: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2393: aconst_null
   // 2394: bipush 8
   // 2396: aconst_null
   // 2397: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 239a: ldc_w "d"
   // 239d: checkcast java/lang/CharSequence
   // 23a0: sipush 600
   // 23a3: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 23a6: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\"C:\\\u0001\\Auralys.exe\"" ]
   // 23ab: astore 7
   // 23ad: aload 3
   // 23ae: aload 6
   // 23b0: ldc_w "Auralys"
   // 23b3: aload 7
   // 23b5: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 23b8: pop
   // 23b9: aload 1
   // 23ba: ldc_w "a long value (600+ characters) round trips"
   // 23bd: aload 3
   // 23be: aload 6
   // 23c0: ldc_w "Auralys"
   // 23c3: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 23c6: aload 7
   // 23c8: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 23cb: aconst_null
   // 23cc: bipush 8
   // 23ce: aconst_null
   // 23cf: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 23d2: aload 1
   // 23d3: ldc_w "delete removes the value"
   // 23d6: aload 3
   // 23d7: aload 6
   // 23d9: ldc_w "Auralys"
   // 23dc: invokevirtual com/auralys/desktop/JnaRegistry.deleteValue (Ljava/lang/String;Ljava/lang/String;)Z
   // 23df: ifeq 23f2
   // 23e2: aload 3
   // 23e3: aload 6
   // 23e5: ldc_w "Auralys"
   // 23e8: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 23eb: ifnonnull 23f2
   // 23ee: bipush 1
   // 23ef: goto 23f3
   // 23f2: bipush 0
   // 23f3: aconst_null
   // 23f4: bipush 8
   // 23f6: aconst_null
   // 23f7: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 23fa: nop
   // 23fb: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 23fe: pop
   // 23ff: bipush 0
   // 2400: istore 9
   // 2402: aload 3
   // 2403: ldc_w "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer"
   // 2406: ldc_w "x"
   // 2409: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 240c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 240f: astore 9
   // 2411: goto 2424
   // 2414: astore 10
   // 2416: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2419: pop
   // 241a: aload 10
   // 241c: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 241f: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 2422: astore 9
   // 2424: aload 9
   // 2426: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 2429: instanceof java/lang/IllegalArgumentException
   // 242c: ifeq 24a3
   // 242f: nop
   // 2430: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2433: pop
   // 2434: bipush 0
   // 2435: istore 9
   // 2437: aload 3
   // 2438: ldc_w "Software\\Classes"
   // 243b: ldc_w "x"
   // 243e: ldc_w "y"
   // 2441: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 2444: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 2447: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 244a: astore 9
   // 244c: goto 245f
   // 244f: astore 10
   // 2451: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2454: pop
   // 2455: aload 10
   // 2457: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 245a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 245d: astore 9
   // 245f: aload 9
   // 2461: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 2464: instanceof java/lang/IllegalArgumentException
   // 2467: ifeq 24a3
   // 246a: nop
   // 246b: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 246e: pop
   // 246f: bipush 0
   // 2470: istore 9
   // 2472: aload 3
   // 2473: ldc_w "Software\\Microsoft"
   // 2476: invokevirtual com/auralys/desktop/JnaRegistry.deleteTestKeys$AuralysDesktop_app (Ljava/lang/String;)V
   // 2479: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 247c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 247f: astore 9
   // 2481: goto 2494
   // 2484: astore 10
   // 2486: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2489: pop
   // 248a: aload 10
   // 248c: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 248f: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 2492: astore 9
   // 2494: aload 9
   // 2496: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 2499: instanceof java/lang/IllegalArgumentException
   // 249c: ifeq 24a3
   // 249f: bipush 1
   // 24a0: goto 24a4
   // 24a3: bipush 0
   // 24a4: istore 8
   // 24a6: aload 1
   // 24a7: ldc_w "the registry wrapper refuses every key except the Run key and the self-test keys"
   // 24aa: iload 8
   // 24ac: aconst_null
   // 24ad: bipush 8
   // 24af: aconst_null
   // 24b0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 24b3: new java/io/File
   // 24b6: dup
   // 24b7: aload 0
   // 24b8: ldc_w "テスト フォルダ"
   // 24bb: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 24be: astore 9
   // 24c0: aload 9
   // 24c2: invokevirtual java/io/File.mkdirs ()Z
   // 24c5: pop
   // 24c6: new java/io/File
   // 24c9: dup
   // 24ca: aload 9
   // 24cc: ldc_w "Auralys.exe"
   // 24cf: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 24d2: astore 11
   // 24d4: aload 11
   // 24d6: astore 12
   // 24d8: bipush 0
   // 24d9: istore 13
   // 24db: aload 12
   // 24dd: ldc_w "x"
   // 24e0: aconst_null
   // 24e1: bipush 2
   // 24e2: aconst_null
   // 24e3: invokestatic kotlin/io/FilesKt.writeText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
   // 24e6: aload 11
   // 24e8: astore 10
   // 24ea: new java/util/ArrayList
   // 24ed: dup
   // 24ee: invokespecial java/util/ArrayList.<init> ()V
   // 24f1: astore 11
   // 24f3: new com/auralys/desktop/Autostart
   // 24f6: dup
   // 24f7: aload 3
   // 24f8: checkcast com/auralys/desktop/RegistryApi
   // 24fb: aload 10
   // 24fd: invokedynamic invoke (Ljava/io/File;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$26 (Ljava/io/File;)Ljava/io/File;, ()Ljava/io/File; ]
   // 2502: aload 6
   // 2504: aconst_null
   // 2505: aload 11
   // 2507: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$27 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 250c: bipush 8
   // 250e: aconst_null
   // 250f: invokespecial com/auralys/desktop/Autostart.<init> (Lcom/auralys/desktop/RegistryApi;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2512: astore 12
   // 2514: aload 1
   // 2515: ldc_w "no entry: state OFF"
   // 2518: aload 12
   // 251a: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 251d: getstatic com/auralys/desktop/AutostartState.OFF Lcom/auralys/desktop/AutostartState;
   // 2520: if_acmpne 2527
   // 2523: bipush 1
   // 2524: goto 2528
   // 2527: bipush 0
   // 2528: aconst_null
   // 2529: bipush 8
   // 252b: aconst_null
   // 252c: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 252f: aload 1
   // 2530: ldc_w "repair with no entry creates nothing (the user did not ask for one)"
   // 2533: aload 12
   // 2535: bipush 1
   // 2536: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 2539: ifne 254c
   // 253c: aload 3
   // 253d: aload 6
   // 253f: ldc_w "Auralys"
   // 2542: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 2545: ifnonnull 254c
   // 2548: bipush 1
   // 2549: goto 254d
   // 254c: bipush 0
   // 254d: aconst_null
   // 254e: bipush 8
   // 2550: aconst_null
   // 2551: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2554: aload 1
   // 2555: ldc_w "enable writes the entry"
   // 2558: aload 12
   // 255a: bipush 1
   // 255b: invokevirtual com/auralys/desktop/Autostart.enable (Z)Z
   // 255e: ifeq 2570
   // 2561: aload 12
   // 2563: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 2566: getstatic com/auralys/desktop/AutostartState.ON Lcom/auralys/desktop/AutostartState;
   // 2569: if_acmpne 2570
   // 256c: bipush 1
   // 256d: goto 2571
   // 2570: bipush 0
   // 2571: aconst_null
   // 2572: bipush 8
   // 2574: aconst_null
   // 2575: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2578: aload 1
   // 2579: ldc_w "the stored value is the quoted exe path plus --minimized"
   // 257c: aload 3
   // 257d: aload 6
   // 257f: ldc_w "Auralys"
   // 2582: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 2585: aload 10
   // 2587: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 258a: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\"\u0001\" --minimized" ]
   // 258f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2592: aload 3
   // 2593: aload 6
   // 2595: ldc_w "Auralys"
   // 2598: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 259b: dup
   // 259c: ifnonnull 25a3
   // 259f: pop
   // 25a0: ldc_w ""
   // 25a3: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 25a6: aload 1
   // 25a7: ldc_w "a correct entry needs no repair"
   // 25aa: aload 12
   // 25ac: bipush 1
   // 25ad: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 25b0: ifne 25b7
   // 25b3: bipush 1
   // 25b4: goto 25b8
   // 25b7: bipush 0
   // 25b8: aconst_null
   // 25b9: bipush 8
   // 25bb: aconst_null
   // 25bc: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 25bf: aload 1
   // 25c0: ldc_w "flag out of step with the setting is repaired"
   // 25c3: aload 12
   // 25c5: bipush 0
   // 25c6: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 25c9: ifeq 25f4
   // 25cc: aload 3
   // 25cd: aload 6
   // 25cf: ldc_w "Auralys"
   // 25d2: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 25d5: aload 10
   // 25d7: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 25da: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\"\u0001\"" ]
   // 25df: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 25e2: ifeq 25f4
   // 25e5: aload 12
   // 25e7: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 25ea: getstatic com/auralys/desktop/AutostartState.ON Lcom/auralys/desktop/AutostartState;
   // 25ed: if_acmpne 25f4
   // 25f0: bipush 1
   // 25f1: goto 25f5
   // 25f4: bipush 0
   // 25f5: aconst_null
   // 25f6: bipush 8
   // 25f8: aconst_null
   // 25f9: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 25fc: aload 3
   // 25fd: aload 6
   // 25ff: ldc_w "Auralys"
   // 2602: ldc_w "\"C:\\Gone\\Folder\\Auralys.exe\" --minimized"
   // 2605: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 2608: pop
   // 2609: aload 1
   // 260a: ldc_w "an entry pointing at a folder that is gone is STALE"
   // 260d: aload 12
   // 260f: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 2612: getstatic com/auralys/desktop/AutostartState.STALE Lcom/auralys/desktop/AutostartState;
   // 2615: if_acmpne 261c
   // 2618: bipush 1
   // 2619: goto 261d
   // 261c: bipush 0
   // 261d: aconst_null
   // 261e: bipush 8
   // 2620: aconst_null
   // 2621: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2624: aload 1
   // 2625: ldc_w "...and the next start repairs it"
   // 2628: aload 12
   // 262a: bipush 1
   // 262b: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 262e: ifeq 265a
   // 2631: aload 12
   // 2633: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 2636: getstatic com/auralys/desktop/AutostartState.ON Lcom/auralys/desktop/AutostartState;
   // 2639: if_acmpne 265a
   // 263c: aload 11
   // 263e: checkcast java/util/List
   // 2641: invokestatic kotlin/collections/CollectionsKt.last (Ljava/util/List;)Ljava/lang/Object;
   // 2644: checkcast java/lang/CharSequence
   // 2647: ldc_w "repaired"
   // 264a: checkcast java/lang/CharSequence
   // 264d: bipush 0
   // 264e: bipush 2
   // 264f: aconst_null
   // 2650: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 2653: ifeq 265a
   // 2656: bipush 1
   // 2657: goto 265b
   // 265a: bipush 0
   // 265b: aconst_null
   // 265c: bipush 8
   // 265e: aconst_null
   // 265f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2662: aload 3
   // 2663: aload 6
   // 2665: ldc_w "Auralys"
   // 2668: aload 10
   // 266a: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 266d: astore 13
   // 266f: aload 13
   // 2671: ldc_w "getPath(...)"
   // 2674: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 2677: aload 13
   // 2679: astore 13
   // 267b: aload 13
   // 267d: getstatic java/util/Locale.ROOT Ljava/util/Locale;
   // 2680: invokevirtual java/lang/String.toUpperCase (Ljava/util/Locale;)Ljava/lang/String;
   // 2683: dup
   // 2684: ldc_w "toUpperCase(...)"
   // 2687: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 268a: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\"\u0001\" --minimized" ]
   // 268f: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 2692: pop
   // 2693: aload 1
   // 2694: ldc_w "upper/lower case of the path does not matter"
   // 2697: aload 12
   // 2699: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 269c: getstatic com/auralys/desktop/AutostartState.ON Lcom/auralys/desktop/AutostartState;
   // 269f: if_acmpne 26af
   // 26a2: aload 12
   // 26a4: bipush 1
   // 26a5: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 26a8: ifne 26af
   // 26ab: bipush 1
   // 26ac: goto 26b0
   // 26af: bipush 0
   // 26b0: aconst_null
   // 26b1: bipush 8
   // 26b3: aconst_null
   // 26b4: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 26b7: aload 3
   // 26b8: aload 6
   // 26ba: ldc_w "Auralys"
   // 26bd: ldc_w "\"unterminated"
   // 26c0: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 26c3: pop
   // 26c4: aload 1
   // 26c5: ldc_w "a damaged value is STALE and gets repaired"
   // 26c8: aload 12
   // 26ca: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 26cd: getstatic com/auralys/desktop/AutostartState.STALE Lcom/auralys/desktop/AutostartState;
   // 26d0: if_acmpne 26eb
   // 26d3: aload 12
   // 26d5: bipush 1
   // 26d6: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 26d9: ifeq 26eb
   // 26dc: aload 12
   // 26de: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 26e1: getstatic com/auralys/desktop/AutostartState.ON Lcom/auralys/desktop/AutostartState;
   // 26e4: if_acmpne 26eb
   // 26e7: bipush 1
   // 26e8: goto 26ec
   // 26eb: bipush 0
   // 26ec: aconst_null
   // 26ed: bipush 8
   // 26ef: aconst_null
   // 26f0: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 26f3: aload 1
   // 26f4: ldc_w "disable removes the entry"
   // 26f7: aload 12
   // 26f9: invokevirtual com/auralys/desktop/Autostart.disable ()Z
   // 26fc: ifeq 271a
   // 26ff: aload 12
   // 2701: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 2704: getstatic com/auralys/desktop/AutostartState.OFF Lcom/auralys/desktop/AutostartState;
   // 2707: if_acmpne 271a
   // 270a: aload 3
   // 270b: aload 6
   // 270d: ldc_w "Auralys"
   // 2710: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 2713: ifnonnull 271a
   // 2716: bipush 1
   // 2717: goto 271b
   // 271a: bipush 0
   // 271b: aconst_null
   // 271c: bipush 8
   // 271e: aconst_null
   // 271f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2722: aload 1
   // 2723: ldc_w "disable twice is fine"
   // 2726: aload 12
   // 2728: invokevirtual com/auralys/desktop/Autostart.disable ()Z
   // 272b: aconst_null
   // 272c: bipush 8
   // 272e: aconst_null
   // 272f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2732: new com/auralys/desktop/Autostart
   // 2735: dup
   // 2736: aload 3
   // 2737: checkcast com/auralys/desktop/RegistryApi
   // 273a: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$28 ()Ljava/io/File;, ()Ljava/io/File; ]
   // 273f: aload 6
   // 2741: aconst_null
   // 2742: aconst_null
   // 2743: bipush 24
   // 2745: aconst_null
   // 2746: invokespecial com/auralys/desktop/Autostart.<init> (Lcom/auralys/desktop/RegistryApi;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2749: astore 13
   // 274b: aload 3
   // 274c: aload 6
   // 274e: ldc_w "Auralys"
   // 2751: ldc_w "\"C:\\Other\\Auralys.exe\""
   // 2754: invokevirtual com/auralys/desktop/JnaRegistry.setString (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
   // 2757: pop
   // 2758: aload 1
   // 2759: ldc_w "developer run (not an installed Auralys.exe): UNAVAILABLE, enable refused, repair leaves the entry alone"
   // 275c: aload 13
   // 275e: invokevirtual com/auralys/desktop/Autostart.state ()Lcom/auralys/desktop/AutostartState;
   // 2761: getstatic com/auralys/desktop/AutostartState.UNAVAILABLE Lcom/auralys/desktop/AutostartState;
   // 2764: if_acmpne 278f
   // 2767: aload 13
   // 2769: bipush 1
   // 276a: invokevirtual com/auralys/desktop/Autostart.enable (Z)Z
   // 276d: ifne 278f
   // 2770: aload 13
   // 2772: bipush 1
   // 2773: invokevirtual com/auralys/desktop/Autostart.repair (Z)Z
   // 2776: ifne 278f
   // 2779: aload 3
   // 277a: aload 6
   // 277c: ldc_w "Auralys"
   // 277f: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 2782: ldc_w "\"C:\\Other\\Auralys.exe\""
   // 2785: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2788: ifeq 278f
   // 278b: bipush 1
   // 278c: goto 2790
   // 278f: bipush 0
   // 2790: aconst_null
   // 2791: bipush 8
   // 2793: aconst_null
   // 2794: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2797: aload 3
   // 2798: aload 6
   // 279a: ldc_w "Auralys"
   // 279d: invokevirtual com/auralys/desktop/JnaRegistry.deleteValue (Ljava/lang/String;Ljava/lang/String;)Z
   // 27a0: pop
   // 27a1: new com/auralys/desktop/Autostart
   // 27a4: dup
   // 27a5: aload 3
   // 27a6: checkcast com/auralys/desktop/RegistryApi
   // 27a9: aload 9
   // 27ab: invokedynamic invoke (Ljava/io/File;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$29 (Ljava/io/File;)Ljava/io/File;, ()Ljava/io/File; ]
   // 27b0: aload 6
   // 27b2: aconst_null
   // 27b3: aconst_null
   // 27b4: bipush 24
   // 27b6: aconst_null
   // 27b7: invokespecial com/auralys/desktop/Autostart.<init> (Lcom/auralys/desktop/RegistryApi;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 27ba: astore 14
   // 27bc: aload 1
   // 27bd: ldc_w "an exe that does not exist is never written"
   // 27c0: aload 14
   // 27c2: bipush 1
   // 27c3: invokevirtual com/auralys/desktop/Autostart.enable (Z)Z
   // 27c6: ifne 27d9
   // 27c9: aload 3
   // 27ca: aload 6
   // 27cc: ldc_w "Auralys"
   // 27cf: invokevirtual com/auralys/desktop/JnaRegistry.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 27d2: ifnonnull 27d9
   // 27d5: bipush 1
   // 27d6: goto 27da
   // 27d9: bipush 0
   // 27da: aconst_null
   // 27db: bipush 8
   // 27dd: aconst_null
   // 27de: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 27e1: getstatic com/auralys/desktop/Autostart.Companion Lcom/auralys/desktop/Autostart$Companion;
   // 27e4: invokevirtual com/auralys/desktop/Autostart$Companion.installedExe ()Ljava/io/File;
   // 27e7: invokedynamic makeConcatWithConstants (Ljava/io/File;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "info  Autostart.installedExe() in this run: \u0001 (null in a developer run, as it must be)" ]
   // 27ec: astore 15
   // 27ee: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 27f1: aload 15
   // 27f3: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 27f6: aload 3
   // 27f7: aload 6
   // 27f9: invokevirtual com/auralys/desktop/JnaRegistry.deleteTestKeys$AuralysDesktop_app (Ljava/lang/String;)V
   // 27fc: aload 1
   // 27fd: ldc_w "the throw-away registry key is deleted again"
   // 2800: aload 3
   // 2801: aload 6
   // 2803: invokevirtual com/auralys/desktop/JnaRegistry.keyExists$AuralysDesktop_app (Ljava/lang/String;)Z
   // 2806: ifne 2816
   // 2809: aload 3
   // 280a: aload 5
   // 280c: invokevirtual com/auralys/desktop/JnaRegistry.keyExists$AuralysDesktop_app (Ljava/lang/String;)Z
   // 280f: ifne 2816
   // 2812: bipush 1
   // 2813: goto 2817
   // 2816: bipush 0
   // 2817: aconst_null
   // 2818: bipush 8
   // 281a: aconst_null
   // 281b: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 281e: goto 284e
   // 2821: astore 7
   // 2823: aload 3
   // 2824: aload 6
   // 2826: invokevirtual com/auralys/desktop/JnaRegistry.deleteTestKeys$AuralysDesktop_app (Ljava/lang/String;)V
   // 2829: aload 1
   // 282a: ldc_w "the throw-away registry key is deleted again"
   // 282d: aload 3
   // 282e: aload 6
   // 2830: invokevirtual com/auralys/desktop/JnaRegistry.keyExists$AuralysDesktop_app (Ljava/lang/String;)Z
   // 2833: ifne 2843
   // 2836: aload 3
   // 2837: aload 5
   // 2839: invokevirtual com/auralys/desktop/JnaRegistry.keyExists$AuralysDesktop_app (Ljava/lang/String;)Z
   // 283c: ifne 2843
   // 283f: bipush 1
   // 2840: goto 2844
   // 2843: bipush 0
   // 2844: aconst_null
   // 2845: bipush 8
   // 2847: aconst_null
   // 2848: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 284b: aload 7
   // 284d: athrow
   // 284e: ldc_w "keep awake"
   // 2851: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 2854: bipush 0
   // 2855: istore 7
   // 2857: new com/auralys/desktop/FakePower
   // 285a: dup
   // 285b: invokespecial com/auralys/desktop/FakePower.<init> ()V
   // 285e: astore 8
   // 2860: new com/auralys/desktop/KeepAwake
   // 2863: dup
   // 2864: aload 8
   // 2866: checkcast com/auralys/desktop/PowerApi
   // 2869: invokespecial com/auralys/desktop/KeepAwake.<init> (Lcom/auralys/desktop/PowerApi;)V
   // 286c: astore 9
   // 286e: aload 9
   // 2870: bipush 0
   // 2871: invokevirtual com/auralys/desktop/KeepAwake.update (Z)V
   // 2874: aload 1
   // 2875: ldc_w "not wanted: no call"
   // 2878: aload 8
   // 287a: invokevirtual com/auralys/desktop/FakePower.getCalls ()Ljava/util/ArrayList;
   // 287d: invokevirtual java/util/ArrayList.isEmpty ()Z
   // 2880: aconst_null
   // 2881: bipush 8
   // 2883: aconst_null
   // 2884: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2887: aload 9
   // 2889: bipush 1
   // 288a: invokevirtual com/auralys/desktop/KeepAwake.update (Z)V
   // 288d: aload 9
   // 288f: bipush 1
   // 2890: invokevirtual com/auralys/desktop/KeepAwake.update (Z)V
   // 2893: aload 1
   // 2894: ldc_w "playing with the setting on: one call"
   // 2897: aload 8
   // 2899: invokevirtual com/auralys/desktop/FakePower.getCalls ()Ljava/util/ArrayList;
   // 289c: bipush 1
   // 289d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 28a0: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 28a3: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 28a6: aconst_null
   // 28a7: bipush 8
   // 28a9: aconst_null
   // 28aa: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 28ad: aload 9
   // 28af: bipush 0
   // 28b0: invokevirtual com/auralys/desktop/KeepAwake.update (Z)V
   // 28b3: aload 9
   // 28b5: bipush 0
   // 28b6: invokevirtual com/auralys/desktop/KeepAwake.update (Z)V
   // 28b9: aload 1
   // 28ba: ldc_w "paused: released once"
   // 28bd: aload 8
   // 28bf: invokevirtual com/auralys/desktop/FakePower.getCalls ()Ljava/util/ArrayList;
   // 28c2: bipush 2
   // 28c3: anewarray 722
   // 28c6: astore 10
   // 28c8: aload 10
   // 28ca: bipush 0
   // 28cb: bipush 1
   // 28cc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 28cf: aastore
   // 28d0: aload 10
   // 28d2: bipush 1
   // 28d3: bipush 0
   // 28d4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 28d7: aastore
   // 28d8: aload 10
   // 28da: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 28dd: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 28e0: aconst_null
   // 28e1: bipush 8
   // 28e3: aconst_null
   // 28e4: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 28e7: aload 9
   // 28e9: bipush 1
   // 28ea: invokevirtual com/auralys/desktop/KeepAwake.update (Z)V
   // 28ed: aload 9
   // 28ef: invokevirtual com/auralys/desktop/KeepAwake.stop ()V
   // 28f2: aload 1
   // 28f3: ldc_w "stop() releases and closes"
   // 28f6: aload 8
   // 28f8: invokevirtual com/auralys/desktop/FakePower.getCalls ()Ljava/util/ArrayList;
   // 28fb: bipush 4
   // 28fc: anewarray 722
   // 28ff: astore 10
   // 2901: aload 10
   // 2903: bipush 0
   // 2904: bipush 1
   // 2905: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 2908: aastore
   // 2909: aload 10
   // 290b: bipush 1
   // 290c: bipush 0
   // 290d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 2910: aastore
   // 2911: aload 10
   // 2913: bipush 2
   // 2914: bipush 1
   // 2915: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 2918: aastore
   // 2919: aload 10
   // 291b: bipush 3
   // 291c: bipush 0
   // 291d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 2920: aastore
   // 2921: aload 10
   // 2923: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 2926: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2929: ifeq 2938
   // 292c: aload 8
   // 292e: invokevirtual com/auralys/desktop/FakePower.getClosed ()Z
   // 2931: ifeq 2938
   // 2934: bipush 1
   // 2935: goto 2939
   // 2938: bipush 0
   // 2939: aconst_null
   // 293a: bipush 8
   // 293c: aconst_null
   // 293d: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2940: new com/auralys/desktop/Win32Power
   // 2943: dup
   // 2944: invokespecial com/auralys/desktop/Win32Power.<init> ()V
   // 2947: astore 10
   // 2949: bipush 1
   // 294a: istore 11
   // 294c: nop
   // 294d: aload 10
   // 294f: bipush 1
   // 2950: invokevirtual com/auralys/desktop/Win32Power.hold (Z)V
   // 2953: aload 10
   // 2955: bipush 0
   // 2956: invokevirtual com/auralys/desktop/Win32Power.hold (Z)V
   // 2959: aload 10
   // 295b: invokevirtual com/auralys/desktop/Win32Power.close ()V
   // 295e: aload 10
   // 2960: invokevirtual com/auralys/desktop/Win32Power.close ()V
   // 2963: goto 296b
   // 2966: astore 12
   // 2968: bipush 0
   // 2969: istore 11
   // 296b: aload 1
   // 296c: ldc_w "the real SetThreadExecutionState thread starts, releases and ends without error"
   // 296f: iload 11
   // 2971: aconst_null
   // 2972: bipush 8
   // 2974: aconst_null
   // 2975: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2978: nop
   // 2979: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 297c: pop
   // 297d: aload 1
   // 297e: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function3; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$31 (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lkotlin/Unit; ]
   // 2983: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$32 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 2988: aload 0
   // 2989: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests (Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Ljava/io/File;)V
   // 298c: ldc_w "settings (real Store on a temp folder)"
   // 298f: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$section (Ljava/lang/String;)V
   // 2992: bipush 0
   // 2993: istore 7
   // 2995: new java/io/File
   // 2998: dup
   // 2999: aload 0
   // 299a: ldc "data"
   // 299c: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 299f: astore 8
   // 29a1: aload 8
   // 29a3: invokevirtual java/io/File.mkdirs ()Z
   // 29a6: pop
   // 29a7: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 29aa: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 29ad: astore 9
   // 29af: aload 1
   // 29b0: ldc_w "the data folder is the temp one, not %APPDATA%\\Auralys"
   // 29b3: getstatic com/auralys/desktop/AppDirs.INSTANCE Lcom/auralys/desktop/AppDirs;
   // 29b6: invokevirtual com/auralys/desktop/AppDirs.getData ()Ljava/io/File;
   // 29b9: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 29bc: dup
   // 29bd: ldc_w "getPath(...)"
   // 29c0: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 29c3: aload 0
   // 29c4: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 29c7: dup
   // 29c8: ldc_w "getPath(...)"
   // 29cb: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 29ce: bipush 0
   // 29cf: bipush 2
   // 29d0: aconst_null
   // 29d1: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 29d4: getstatic com/auralys/desktop/AppDirs.INSTANCE Lcom/auralys/desktop/AppDirs;
   // 29d7: invokevirtual com/auralys/desktop/AppDirs.getData ()Ljava/io/File;
   // 29da: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 29dd: dup
   // 29de: ldc_w "getPath(...)"
   // 29e1: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 29e4: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 29e7: aload 1
   // 29e8: ldc_w "an old file without the new keys keeps its values"
   // 29eb: aload 9
   // 29ed: invokevirtual com/auralys/desktop/Settings.getVolume ()F
   // 29f0: ldc_w 0.4
   // 29f3: fcmpg
   // 29f4: ifne 29fb
   // 29f7: bipush 1
   // 29f8: goto 29fc
   // 29fb: bipush 0
   // 29fc: ifeq 2a1b
   // 29ff: aload 9
   // 2a01: invokevirtual com/auralys/desktop/Settings.getZoom ()I
   // 2a04: bipush 110
   // 2a06: if_icmpne 2a1b
   // 2a09: aload 9
   // 2a0b: invokevirtual com/auralys/desktop/Settings.getAppearance ()Ljava/lang/String;
   // 2a0e: ldc_w "LIGHT"
   // 2a11: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2a14: ifeq 2a1b
   // 2a17: bipush 1
   // 2a18: goto 2a1c
   // 2a1b: bipush 0
   // 2a1c: aconst_null
   // 2a1d: bipush 8
   // 2a1f: aconst_null
   // 2a20: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2a23: aload 1
   // 2a24: ldc_w "...and gets the defaults: media keys ON, tray icon ON, start minimized ON, everything else OFF"
   // 2a27: aload 9
   // 2a29: invokevirtual com/auralys/desktop/Settings.getMediaKeys ()Z
   // 2a2c: ifeq 2a63
   // 2a2f: aload 9
   // 2a31: invokevirtual com/auralys/desktop/Settings.getTrayIcon ()Z
   // 2a34: ifeq 2a63
   // 2a37: aload 9
   // 2a39: invokevirtual com/auralys/desktop/Settings.getStartMinimized ()Z
   // 2a3c: ifeq 2a63
   // 2a3f: aload 9
   // 2a41: invokevirtual com/auralys/desktop/Settings.getThumbBar ()Z
   // 2a44: ifeq 2a63
   // 2a47: aload 9
   // 2a49: invokevirtual com/auralys/desktop/Settings.getGlobalHotkeys ()Z
   // 2a4c: ifne 2a63
   // 2a4f: aload 9
   // 2a51: invokevirtual com/auralys/desktop/Settings.getCloseToTray ()Z
   // 2a54: ifne 2a63
   // 2a57: aload 9
   // 2a59: invokevirtual com/auralys/desktop/Settings.getKeepAwake ()Z
   // 2a5c: ifne 2a63
   // 2a5f: bipush 1
   // 2a60: goto 2a64
   // 2a63: bipush 0
   // 2a64: aconst_null
   // 2a65: bipush 8
   // 2a67: aconst_null
   // 2a68: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2a6b: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2a6e: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$33$0 (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;, (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings; ]
   // 2a73: invokevirtual com/auralys/desktop/Store.update (Lkotlin/jvm/functions/Function1;)V
   // 2a76: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2a79: invokevirtual com/auralys/desktop/Store.flush ()V
   // 2a7c: new java/io/File
   // 2a7f: dup
   // 2a80: aload 8
   // 2a82: ldc "settings.json"
   // 2a84: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 2a87: aconst_null
   // 2a88: bipush 1
   // 2a89: aconst_null
   // 2a8a: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 2a8d: astore 10
   // 2a8f: getstatic kotlinx/serialization/json/Json.Default Lkotlinx/serialization/json/Json$Default;
   // 2a92: aload 10
   // 2a94: invokevirtual kotlinx/serialization/json/Json$Default.parseToJsonElement (Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
   // 2a97: dup
   // 2a98: ldc_w "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject"
   // 2a9b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 2a9e: checkcast kotlinx/serialization/json/JsonObject
   // 2aa1: astore 11
   // 2aa3: aload 1
   // 2aa4: ldc_w "the file holds the new keys with the new values"
   // 2aa7: aload 11
   // 2aa9: ldc_w "mediaKeys"
   // 2aac: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2aaf: astore 12
   // 2ab1: aload 12
   // 2ab3: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2ab6: ifeq 2ac1
   // 2ab9: aload 12
   // 2abb: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2abe: goto 2ac2
   // 2ac1: aconst_null
   // 2ac2: dup
   // 2ac3: ifnull 2acc
   // 2ac6: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2ac9: goto 2ace
   // 2acc: pop
   // 2acd: aconst_null
   // 2ace: ldc_w "false"
   // 2ad1: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2ad4: ifeq 2bfb
   // 2ad7: aload 11
   // 2ad9: ldc_w "globalHotkeys"
   // 2adc: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2adf: astore 12
   // 2ae1: aload 12
   // 2ae3: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2ae6: ifeq 2af1
   // 2ae9: aload 12
   // 2aeb: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2aee: goto 2af2
   // 2af1: aconst_null
   // 2af2: dup
   // 2af3: ifnull 2afc
   // 2af6: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2af9: goto 2afe
   // 2afc: pop
   // 2afd: aconst_null
   // 2afe: ldc_w "true"
   // 2b01: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b04: ifeq 2bfb
   // 2b07: aload 11
   // 2b09: ldc_w "trayIcon"
   // 2b0c: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2b0f: astore 12
   // 2b11: aload 12
   // 2b13: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2b16: ifeq 2b21
   // 2b19: aload 12
   // 2b1b: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2b1e: goto 2b22
   // 2b21: aconst_null
   // 2b22: dup
   // 2b23: ifnull 2b2c
   // 2b26: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2b29: goto 2b2e
   // 2b2c: pop
   // 2b2d: aconst_null
   // 2b2e: ldc_w "false"
   // 2b31: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b34: ifeq 2bfb
   // 2b37: aload 11
   // 2b39: ldc_w "closeToTray"
   // 2b3c: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2b3f: astore 12
   // 2b41: aload 12
   // 2b43: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2b46: ifeq 2b51
   // 2b49: aload 12
   // 2b4b: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2b4e: goto 2b52
   // 2b51: aconst_null
   // 2b52: dup
   // 2b53: ifnull 2b5c
   // 2b56: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2b59: goto 2b5e
   // 2b5c: pop
   // 2b5d: aconst_null
   // 2b5e: ldc_w "true"
   // 2b61: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b64: ifeq 2bfb
   // 2b67: aload 11
   // 2b69: ldc_w "startMinimized"
   // 2b6c: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2b6f: astore 12
   // 2b71: aload 12
   // 2b73: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2b76: ifeq 2b81
   // 2b79: aload 12
   // 2b7b: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2b7e: goto 2b82
   // 2b81: aconst_null
   // 2b82: dup
   // 2b83: ifnull 2b8c
   // 2b86: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2b89: goto 2b8e
   // 2b8c: pop
   // 2b8d: aconst_null
   // 2b8e: ldc_w "false"
   // 2b91: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b94: ifeq 2bfb
   // 2b97: aload 11
   // 2b99: ldc_w "keepAwake"
   // 2b9c: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2b9f: astore 12
   // 2ba1: aload 12
   // 2ba3: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2ba6: ifeq 2bb1
   // 2ba9: aload 12
   // 2bab: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2bae: goto 2bb2
   // 2bb1: aconst_null
   // 2bb2: dup
   // 2bb3: ifnull 2bbc
   // 2bb6: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2bb9: goto 2bbe
   // 2bbc: pop
   // 2bbd: aconst_null
   // 2bbe: ldc_w "true"
   // 2bc1: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2bc4: ifeq 2bfb
   // 2bc7: aload 11
   // 2bc9: ldc_w "thumbBar"
   // 2bcc: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2bcf: astore 12
   // 2bd1: aload 12
   // 2bd3: instanceof kotlinx/serialization/json/JsonPrimitive
   // 2bd6: ifeq 2be1
   // 2bd9: aload 12
   // 2bdb: checkcast kotlinx/serialization/json/JsonPrimitive
   // 2bde: goto 2be2
   // 2be1: aconst_null
   // 2be2: dup
   // 2be3: ifnull 2bec
   // 2be6: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2be9: goto 2bee
   // 2bec: pop
   // 2bed: aconst_null
   // 2bee: ldc_w "false"
   // 2bf1: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2bf4: ifeq 2bfb
   // 2bf7: bipush 1
   // 2bf8: goto 2bfc
   // 2bfb: bipush 0
   // 2bfc: aconst_null
   // 2bfd: bipush 8
   // 2bff: aconst_null
   // 2c00: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c03: aload 1
   // 2c04: ldc_w "the old keys are still there (the previous version reads the same file)"
   // 2c07: aload 11
   // 2c09: ldc_w "skin"
   // 2c0c: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2c0f: ifnull 2c37
   // 2c12: aload 11
   // 2c14: ldc_w "volume"
   // 2c17: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2c1a: ifnull 2c37
   // 2c1d: aload 11
   // 2c1f: ldc_w "zoom"
   // 2c22: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2c25: ifnull 2c37
   // 2c28: aload 11
   // 2c2a: ldc_w "perf"
   // 2c2d: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2c30: ifnull 2c37
   // 2c33: bipush 1
   // 2c34: goto 2c38
   // 2c37: bipush 0
   // 2c38: aconst_null
   // 2c39: bipush 8
   // 2c3b: aconst_null
   // 2c3c: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c3f: aconst_null
   // 2c40: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevSystemTestKt.systemTest$lambda$33$1 (Lkotlinx/serialization/json/JsonBuilder;)Lkotlin/Unit;, (Lkotlinx/serialization/json/JsonBuilder;)Lkotlin/Unit; ]
   // 2c45: bipush 1
   // 2c46: aconst_null
   // 2c47: invokestatic kotlinx/serialization/json/JsonKt.Json$default (Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/serialization/json/Json;
   // 2c4a: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 2c4d: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 2c50: checkcast kotlinx/serialization/DeserializationStrategy
   // 2c53: aload 10
   // 2c55: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 2c58: checkcast com/auralys/desktop/Settings
   // 2c5b: astore 13
   // 2c5d: aload 1
   // 2c5e: ldc_w "round trip: reading the file back gives the same settings"
   // 2c61: aload 13
   // 2c63: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2c66: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 2c69: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2c6c: aconst_null
   // 2c6d: bipush 8
   // 2c6f: aconst_null
   // 2c70: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c73: new java/io/File
   // 2c76: dup
   // 2c77: aload 0
   // 2c78: ldc_w "backup.json"
   // 2c7b: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 2c7e: astore 12
   // 2c80: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2c83: aload 12
   // 2c85: invokevirtual com/auralys/desktop/Store.exportTo (Ljava/io/File;)V
   // 2c88: aload 12
   // 2c8a: aload 12
   // 2c8c: aconst_null
   // 2c8d: bipush 1
   // 2c8e: aconst_null
   // 2c8f: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 2c92: ldc_w "\"closeToTray\":true"
   // 2c95: ldc_w "\"closeToTray\":false"
   // 2c98: bipush 0
   // 2c99: bipush 4
   // 2c9a: aconst_null
   // 2c9b: invokestatic kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
   // 2c9e: ldc_w "\"mediaKeys\":false"
   // 2ca1: ldc_w "\"mediaKeys\":true"
   // 2ca4: bipush 0
   // 2ca5: bipush 4
   // 2ca6: aconst_null
   // 2ca7: invokestatic kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
   // 2caa: ldc_w "\"trayIcon\":false"
   // 2cad: ldc_w "\"trayIcon\":true"
   // 2cb0: bipush 0
   // 2cb1: bipush 4
   // 2cb2: aconst_null
   // 2cb3: invokestatic kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
   // 2cb6: ldc_w "\"keepAwake\":true"
   // 2cb9: ldc_w "\"keepAwake\":false"
   // 2cbc: bipush 0
   // 2cbd: bipush 4
   // 2cbe: aconst_null
   // 2cbf: invokestatic kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
   // 2cc2: ldc_w "\"thumbBar\":false"
   // 2cc5: ldc_w "\"thumbBar\":true"
   // 2cc8: bipush 0
   // 2cc9: bipush 4
   // 2cca: aconst_null
   // 2ccb: invokestatic kotlin/text/StringsKt.replace$default (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
   // 2cce: aconst_null
   // 2ccf: bipush 2
   // 2cd0: aconst_null
   // 2cd1: invokestatic kotlin/io/FilesKt.writeText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
   // 2cd4: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2cd7: aload 12
   // 2cd9: invokevirtual com/auralys/desktop/Store.importFrom (Ljava/io/File;)V
   // 2cdc: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2cdf: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 2ce2: astore 14
   // 2ce4: aload 1
   // 2ce5: ldc_w "importing a backup keeps this PC's system settings"
   // 2ce8: aload 14
   // 2cea: invokevirtual com/auralys/desktop/Settings.getMediaKeys ()Z
   // 2ced: ifne 2d24
   // 2cf0: aload 14
   // 2cf2: invokevirtual com/auralys/desktop/Settings.getGlobalHotkeys ()Z
   // 2cf5: ifeq 2d24
   // 2cf8: aload 14
   // 2cfa: invokevirtual com/auralys/desktop/Settings.getTrayIcon ()Z
   // 2cfd: ifne 2d24
   // 2d00: aload 14
   // 2d02: invokevirtual com/auralys/desktop/Settings.getCloseToTray ()Z
   // 2d05: ifeq 2d24
   // 2d08: aload 14
   // 2d0a: invokevirtual com/auralys/desktop/Settings.getStartMinimized ()Z
   // 2d0d: ifne 2d24
   // 2d10: aload 14
   // 2d12: invokevirtual com/auralys/desktop/Settings.getKeepAwake ()Z
   // 2d15: ifeq 2d24
   // 2d18: aload 14
   // 2d1a: invokevirtual com/auralys/desktop/Settings.getThumbBar ()Z
   // 2d1d: ifne 2d24
   // 2d20: bipush 1
   // 2d21: goto 2d25
   // 2d24: bipush 0
   // 2d25: aload 14
   // 2d27: invokevirtual com/auralys/desktop/Settings.toString ()Ljava/lang/String;
   // 2d2a: sipush 200
   // 2d2d: invokestatic kotlin/text/StringsKt.take (Ljava/lang/String;I)Ljava/lang/String;
   // 2d30: invokestatic com/auralys/desktop/DevSystemTestKt.systemTest$check (Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 2d33: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2d36: invokevirtual com/auralys/desktop/Store.flush ()V
   // 2d39: nop
   // 2d3a: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2d3d: pop
   // 2d3e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2d41: astore 2
   // 2d42: goto 2d6e
   // 2d45: astore 3
   // 2d46: aload 3
   // 2d47: invokedynamic makeConcatWithConstants (Ljava/lang/Throwable;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "FAIL the test itself crashed: \u0001" ]
   // 2d4c: astore 4
   // 2d4e: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 2d51: aload 4
   // 2d53: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 2d56: aload 3
   // 2d57: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 2d5a: invokevirtual java/lang/Throwable.printStackTrace (Ljava/io/PrintStream;)V
   // 2d5d: aload 1
   // 2d5e: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 2d61: istore 4
   // 2d63: aload 1
   // 2d64: iload 4
   // 2d66: bipush 1
   // 2d67: iadd
   // 2d68: putfield kotlin/jvm/internal/Ref$IntRef.element I
   // 2d6b: iload 4
   // 2d6d: istore 2
   // 2d6e: nop
   // 2d6f: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2d72: pop
   // 2d73: bipush 0
   // 2d74: istore 2
   // 2d75: aload 0
   // 2d76: invokestatic kotlin/io/FilesKt.deleteRecursively (Ljava/io/File;)Z
   // 2d79: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 2d7c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 2d7f: astore 2
   // 2d80: goto 2d90
   // 2d83: astore 3
   // 2d84: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2d87: pop
   // 2d88: aload 3
   // 2d89: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 2d8c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 2d8f: astore 2
   // 2d90: aload 2
   // 2d91: pop
   // 2d92: aload 1
   // 2d93: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 2d96: ifne 2d9f
   // 2d99: ldc_w "SYSTEM TEST: ALL PASS"
   // 2d9c: goto 2da8
   // 2d9f: aload 1
   // 2da0: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 2da3: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "SYSTEM TEST: \u0001 FAILED" ]
   // 2da8: astore 2
   // 2da9: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 2dac: aload 2
   // 2dad: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 2db0: aload 1
   // 2db1: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 2db4: ifne 2dbb
   // 2db7: bipush 0
   // 2db8: goto 2dbc
   // 2dbb: bipush 1
   // 2dbc: invokestatic java/lang/System.exit (I)V
   // 2dbf: new java/lang/RuntimeException
   // 2dc2: dup
   // 2dc3: ldc_w "System.exit returned normally, while it was supposed to halt JVM."
   // 2dc6: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
   // 2dc9: athrow
}

fun `systemTest$lambda$11$drain`(queue: ArrayList<() -> Unit>) {
   val q: java.util.List = CollectionsKt.toList(queue);
   queue.clear();

   val `$this$forEach$iv`: java.lang.Iterable;
   for (Object element$iv : $this$forEach$iv) {
      (`element$iv` as Function0).invoke();
   }
}

fun `systemTest$check`(failures: IntRef, name: java.lang.String, ok: Boolean, detail: java.lang.String) {
   System.out.println("${if (ok) "PASS " else "FAIL "}$name${if (detail.length() > 0) "  [$detail]" else ""}");
   if (!ok) {
      val var4: Int = failures.element++;
   }
}

@JvmSynthetic
fun `systemTest$check$default`(var0: IntRef, var1: java.lang.String, var2: Boolean, var3: java.lang.String, var4: Int, var5: Any) {
   if ((var4 and 8) != 0) {
      var3 = "";
   }

   systemTest$check(var0, var1, var2, var3);
}

fun `systemTest$section`(title: java.lang.String) {
   System.out.println("--- $title");
}

fun `systemTest$lambda$11$0`(`$now`: LongRef): Long {
   return `$now`.element;
}

fun `systemTest$lambda$11$1`(`$queue`: ArrayList, it: Function0): Unit {
   `$queue`.add(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$11$2`(`$log`: ArrayList, it: java.lang.String): Unit {
   `$log`.add(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$0`(`$log`: ArrayList, it: java.lang.String): Unit {
   `$log`.add(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$1`(`$now`: LongRef): Long {
   return `$now`.element;
}

fun `systemTest$lambda$14$2`(`$toggles`: IntRef): Unit {
   val var1: Int = `$toggles`.element++;
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$3`(`$cmds`: ArrayList, it: TrayCommand): Unit {
   `$cmds`.add(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$7`(`$log2`: ArrayList, it: java.lang.String): Unit {
   `$log2`.add(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$8`(`$now`: LongRef): Long {
   return `$now`.element;
}

fun `systemTest$lambda$14$9`(): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$10`(it: TrayCommand): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$12`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$13`(`$now`: LongRef): Long {
   return `$now`.element;
}

fun `systemTest$lambda$14$14`(): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$15`(it: TrayCommand): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$17`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$18`(): Long {
   return 0L;
}

fun `systemTest$lambda$14$19`(): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$14$20`(it: TrayCommand): Unit {
   return Unit.INSTANCE;
}

fun `systemTest$lambda$15$0`(`$released`: IntRef): Unit {
   val var1: Int = `$released`.element++;
   return Unit.INSTANCE;
}

fun `systemTest$lambda$15$1`(): Boolean {
   return false;
}

fun `systemTest$lambda$15$2`(): Boolean {
   return true;
}

fun `systemTest$lambda$15$3`(): Boolean {
   return false;
}

fun `systemTest$lambda$15$4`(): Boolean {
   return true;
}

fun `systemTest$lambda$15$5`(): Boolean {
   return false;
}

fun `systemTest$lambda$26`(`$exe`: File): File {
   return `$exe`;
}

fun `systemTest$lambda$27`(`$logA`: ArrayList, it: java.lang.String): Unit {
   `$logA`.add(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$28`(): File {
   return null;
}

fun `systemTest$lambda$29`(`$exeDir`: File): File {
   return new File(`$exeDir`, "Nope.exe");
}

fun `systemTest$lambda$31`(`$failures`: IntRef, n: java.lang.String, ok: Boolean, d: java.lang.String): Unit {
   systemTest$check(`$failures`, n, ok, d);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$32`(it: java.lang.String): Unit {
   systemTest$section(it);
   return Unit.INSTANCE;
}

fun `systemTest$lambda$33$0`(it: Settings): Settings {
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
      true,
      false,
      true,
      false,
      true,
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
      -128,
      -1,
      1023,
      null
   );
}

fun JsonBuilder.`systemTest$lambda$33$1`(): Unit {
   `$this$Json`.setIgnoreUnknownKeys(true);
   return Unit.INSTANCE;
}
