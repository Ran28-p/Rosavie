
package com.auralys.desktop

import java.io.File
import java.util.ArrayList
import java.util.Arrays
import java.util.concurrent.atomic.AtomicReference
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlin.jvm.internal.Ref.LongRef

public fun thumbTests(check: (String, Boolean, String) -> Unit, section: (String) -> Unit, work: File) {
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
   // 0000: aload 0
   // 0001: ldc "check"
   // 0003: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 0006: aload 1
   // 0007: ldc "section"
   // 0009: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 000c: aload 2
   // 000d: ldc "work"
   // 000f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 0012: aload 1
   // 0013: ldc "taskbar thumbnail buttons: tables"
   // 0015: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 001a: pop
   // 001b: getstatic com/auralys/desktop/ThumbVtable.INSTANCE Lcom/auralys/desktop/ThumbVtable;
   // 001e: invokevirtual com/auralys/desktop/ThumbVtable.getORDER ()Ljava/util/List;
   // 0021: astore 3
   // 0022: aload 0
   // 0023: ldc "the ITaskbarList3 vtable table has the 21 slots of the SDK header, all different"
   // 0025: aload 3
   // 0026: invokeinterface java/util/List.size ()I 1
   // 002b: bipush 21
   // 002d: if_icmpne 0045
   // 0030: aload 3
   // 0031: checkcast java/lang/Iterable
   // 0034: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 0037: invokeinterface java/util/Set.size ()I 1
   // 003c: bipush 21
   // 003e: if_icmpne 0045
   // 0041: bipush 1
   // 0042: goto 0046
   // 0045: bipush 0
   // 0046: aload 3
   // 0047: invokeinterface java/util/List.size ()I 1
   // 004c: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
   // 004f: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 0052: aload 0
   // 0053: ldc "IUnknown 0-2: QueryInterface, AddRef, Release"
   // 0055: aload 3
   // 0056: bipush 0
   // 0057: bipush 3
   // 0058: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
   // 005d: bipush 3
   // 005e: anewarray 59
   // 0061: astore 4
   // 0063: aload 4
   // 0065: bipush 0
   // 0066: ldc "QueryInterface"
   // 0068: aastore
   // 0069: aload 4
   // 006b: bipush 1
   // 006c: ldc "AddRef"
   // 006e: aastore
   // 006f: aload 4
   // 0071: bipush 2
   // 0072: ldc "Release"
   // 0074: aastore
   // 0075: aload 4
   // 0077: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 007a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 007d: ifeq 008e
   // 0080: getstatic com/auralys/desktop/ThumbVtable.INSTANCE Lcom/auralys/desktop/ThumbVtable;
   // 0083: invokevirtual com/auralys/desktop/ThumbVtable.getRELEASE ()I
   // 0086: bipush 2
   // 0087: if_icmpne 008e
   // 008a: bipush 1
   // 008b: goto 008f
   // 008e: bipush 0
   // 008f: aconst_null
   // 0090: bipush 8
   // 0092: aconst_null
   // 0093: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0096: aload 0
   // 0097: ldc "ITaskbarList 3-7: HrInit, AddTab, DeleteTab, ActivateTab, SetActiveAlt"
   // 0099: aload 3
   // 009a: bipush 3
   // 009b: bipush 8
   // 009d: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
   // 00a2: bipush 5
   // 00a3: anewarray 59
   // 00a6: astore 4
   // 00a8: aload 4
   // 00aa: bipush 0
   // 00ab: ldc "HrInit"
   // 00ad: aastore
   // 00ae: aload 4
   // 00b0: bipush 1
   // 00b1: ldc "AddTab"
   // 00b3: aastore
   // 00b4: aload 4
   // 00b6: bipush 2
   // 00b7: ldc "DeleteTab"
   // 00b9: aastore
   // 00ba: aload 4
   // 00bc: bipush 3
   // 00bd: ldc "ActivateTab"
   // 00bf: aastore
   // 00c0: aload 4
   // 00c2: bipush 4
   // 00c3: ldc "SetActiveAlt"
   // 00c5: aastore
   // 00c6: aload 4
   // 00c8: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 00cb: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 00ce: ifeq 00df
   // 00d1: getstatic com/auralys/desktop/ThumbVtable.INSTANCE Lcom/auralys/desktop/ThumbVtable;
   // 00d4: invokevirtual com/auralys/desktop/ThumbVtable.getHR_INIT ()I
   // 00d7: bipush 3
   // 00d8: if_icmpne 00df
   // 00db: bipush 1
   // 00dc: goto 00e0
   // 00df: bipush 0
   // 00e0: aconst_null
   // 00e1: bipush 8
   // 00e3: aconst_null
   // 00e4: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 00e7: aload 0
   // 00e8: ldc "ITaskbarList2 8: MarkFullscreenWindow"
   // 00ea: aload 3
   // 00eb: bipush 8
   // 00ed: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 00f2: ldc "MarkFullscreenWindow"
   // 00f4: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 00f7: aconst_null
   // 00f8: bipush 8
   // 00fa: aconst_null
   // 00fb: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 00fe: aload 0
   // 00ff: ldc "ITaskbarList3 9-14: SetProgressValue, SetProgressState, RegisterTab, UnregisterTab, SetTabOrder, SetTabActive"
   // 0101: aload 3
   // 0102: bipush 9
   // 0104: bipush 15
   // 0106: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
   // 010b: bipush 6
   // 010d: anewarray 59
   // 0110: astore 4
   // 0112: aload 4
   // 0114: bipush 0
   // 0115: ldc "SetProgressValue"
   // 0117: aastore
   // 0118: aload 4
   // 011a: bipush 1
   // 011b: ldc "SetProgressState"
   // 011d: aastore
   // 011e: aload 4
   // 0120: bipush 2
   // 0121: ldc "RegisterTab"
   // 0123: aastore
   // 0124: aload 4
   // 0126: bipush 3
   // 0127: ldc "UnregisterTab"
   // 0129: aastore
   // 012a: aload 4
   // 012c: bipush 4
   // 012d: ldc "SetTabOrder"
   // 012f: aastore
   // 0130: aload 4
   // 0132: bipush 5
   // 0133: ldc "SetTabActive"
   // 0135: aastore
   // 0136: aload 4
   // 0138: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 013b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 013e: aconst_null
   // 013f: bipush 8
   // 0141: aconst_null
   // 0142: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0145: aload 0
   // 0146: ldc "the slots we call: ThumbBarAddButtons 15, ThumbBarUpdateButtons 16 (then ThumbBarSetImageList 17, SetOverlayIcon 18, SetThumbnailTooltip 19, SetThumbnailClip 20)"
   // 0148: getstatic com/auralys/desktop/ThumbVtable.INSTANCE Lcom/auralys/desktop/ThumbVtable;
   // 014b: invokevirtual com/auralys/desktop/ThumbVtable.getADD_BUTTONS ()I
   // 014e: bipush 15
   // 0150: if_icmpne 0195
   // 0153: getstatic com/auralys/desktop/ThumbVtable.INSTANCE Lcom/auralys/desktop/ThumbVtable;
   // 0156: invokevirtual com/auralys/desktop/ThumbVtable.getUPDATE_BUTTONS ()I
   // 0159: bipush 16
   // 015b: if_icmpne 0195
   // 015e: aload 3
   // 015f: bipush 17
   // 0161: bipush 21
   // 0163: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
   // 0168: bipush 4
   // 0169: anewarray 59
   // 016c: astore 4
   // 016e: aload 4
   // 0170: bipush 0
   // 0171: ldc "ThumbBarSetImageList"
   // 0173: aastore
   // 0174: aload 4
   // 0176: bipush 1
   // 0177: ldc "SetOverlayIcon"
   // 0179: aastore
   // 017a: aload 4
   // 017c: bipush 2
   // 017d: ldc "SetThumbnailTooltip"
   // 017f: aastore
   // 0180: aload 4
   // 0182: bipush 3
   // 0183: ldc "SetThumbnailClip"
   // 0185: aastore
   // 0186: aload 4
   // 0188: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 018b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 018e: ifeq 0195
   // 0191: bipush 1
   // 0192: goto 0196
   // 0195: bipush 0
   // 0196: aconst_null
   // 0197: bipush 8
   // 0199: aconst_null
   // 019a: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 019d: getstatic com/auralys/desktop/ThumbConst.INSTANCE Lcom/auralys/desktop/ThumbConst;
   // 01a0: ldc "56FDF344-FD6D-11d0-958A-006097C9A090"
   // 01a2: invokevirtual com/auralys/desktop/ThumbConst.guid (Ljava/lang/String;)[B
   // 01a5: ldc ""
   // 01a7: checkcast java/lang/CharSequence
   // 01aa: aconst_null
   // 01ab: aconst_null
   // 01ac: bipush 0
   // 01ad: aconst_null
   // 01ae: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$0 (B)Ljava/lang/CharSequence;, (Ljava/lang/Byte;)Ljava/lang/CharSequence; ]
   // 01b3: bipush 30
   // 01b5: aconst_null
   // 01b6: invokestatic kotlin/collections/ArraysKt.joinToString$default ([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
   // 01b9: astore 4
   // 01bb: getstatic com/auralys/desktop/ThumbConst.INSTANCE Lcom/auralys/desktop/ThumbConst;
   // 01be: ldc "EA1AFB91-9E28-4B86-90E9-9E9F8A5EEFAF"
   // 01c0: invokevirtual com/auralys/desktop/ThumbConst.guid (Ljava/lang/String;)[B
   // 01c3: ldc ""
   // 01c5: checkcast java/lang/CharSequence
   // 01c8: aconst_null
   // 01c9: aconst_null
   // 01ca: bipush 0
   // 01cb: aconst_null
   // 01cc: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$1 (B)Ljava/lang/CharSequence;, (Ljava/lang/Byte;)Ljava/lang/CharSequence; ]
   // 01d1: bipush 30
   // 01d3: aconst_null
   // 01d4: invokestatic kotlin/collections/ArraysKt.joinToString$default ([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
   // 01d7: astore 5
   // 01d9: aload 0
   // 01da: ldc "CLSID_TaskbarList {56FDF344-FD6D-11d0-958A-006097C9A090} as COM bytes"
   // 01dc: aload 4
   // 01de: ldc "44F3FD566DFDD011958A006097C9A090"
   // 01e0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 01e3: aload 4
   // 01e5: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 01e8: aload 0
   // 01e9: ldc "IID_ITaskbarList3 {EA1AFB91-9E28-4B86-90E9-9E9F8A5EEFAF} as COM bytes"
   // 01eb: aload 5
   // 01ed: ldc "91FB1AEA289E864B90E99E9F8A5EEFAF"
   // 01ef: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 01f2: aload 5
   // 01f4: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 01f7: getstatic com/sun/jna/Native.POINTER_SIZE I
   // 01fa: bipush 8
   // 01fc: if_icmpne 0203
   // 01ff: bipush 1
   // 0200: goto 0204
   // 0203: bipush 0
   // 0204: istore 6
   // 0206: new com/auralys/desktop/ThumbButtonStruct
   // 0209: dup
   // 020a: invokespecial com/auralys/desktop/ThumbButtonStruct.<init> ()V
   // 020d: astore 7
   // 020f: aload 0
   // 0210: iload 6
   // 0212: ifeq 021b
   // 0215: sipush 552
   // 0218: goto 021e
   // 021b: sipush 540
   // 021e: iload 6
   // 0220: ifeq 0228
   // 0223: bipush 16
   // 0225: goto 022a
   // 0228: bipush 12
   // 022a: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "THUMBBUTTON is \u0001 bytes (dwMask 0, iId 4, iBitmap 8, hIcon \u0001, szTip[260] after it, dwFlags last)" ]
   // 022f: aload 7
   // 0231: invokevirtual com/auralys/desktop/ThumbButtonStruct.size ()I
   // 0234: iload 6
   // 0236: ifeq 023f
   // 0239: sipush 552
   // 023c: goto 0242
   // 023f: sipush 540
   // 0242: if_icmpne 02ae
   // 0245: aload 7
   // 0247: ldc "dwMask"
   // 0249: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 024c: ifne 02ae
   // 024f: aload 7
   // 0251: ldc "iId"
   // 0253: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 0256: bipush 4
   // 0257: if_icmpne 02ae
   // 025a: aload 7
   // 025c: ldc "iBitmap"
   // 025e: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 0261: bipush 8
   // 0263: if_icmpne 02ae
   // 0266: aload 7
   // 0268: ldc "hIcon"
   // 026a: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 026d: iload 6
   // 026f: ifeq 0277
   // 0272: bipush 16
   // 0274: goto 0279
   // 0277: bipush 12
   // 0279: if_icmpne 02ae
   // 027c: aload 7
   // 027e: ldc "szTip"
   // 0280: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 0283: iload 6
   // 0285: ifeq 028d
   // 0288: bipush 24
   // 028a: goto 028f
   // 028d: bipush 16
   // 028f: if_icmpne 02ae
   // 0292: aload 7
   // 0294: ldc "dwFlags"
   // 0296: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 0299: iload 6
   // 029b: ifeq 02a4
   // 029e: sipush 544
   // 02a1: goto 02a7
   // 02a4: sipush 536
   // 02a7: if_icmpne 02ae
   // 02aa: bipush 1
   // 02ab: goto 02af
   // 02ae: bipush 0
   // 02af: aload 7
   // 02b1: invokevirtual com/auralys/desktop/ThumbButtonStruct.size ()I
   // 02b4: aload 7
   // 02b6: ldc "szTip"
   // 02b8: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 02bb: aload 7
   // 02bd: ldc "dwFlags"
   // 02bf: invokevirtual com/auralys/desktop/ThumbButtonStruct.offsetOf (Ljava/lang/String;)I
   // 02c2: invokedynamic makeConcatWithConstants (III)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "size=\u0001 szTip=\u0001 dwFlags=\u0001" ]
   // 02c7: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 02ca: new com/auralys/desktop/ThumbButtonStruct
   // 02cd: dup
   // 02ce: invokespecial com/auralys/desktop/ThumbButtonStruct.<init> ()V
   // 02d1: bipush 4
   // 02d2: invokevirtual com/auralys/desktop/ThumbButtonStruct.toArray (I)[Lcom/sun/jna/Structure;
   // 02d5: astore 8
   // 02d7: aload 0
   // 02d8: ldc "an array of THUMBBUTTON is contiguous with that stride"
   // 02da: aload 8
   // 02dc: bipush 1
   // 02dd: aaload
   // 02de: invokevirtual com/sun/jna/Structure.getPointer ()Lcom/sun/jna/Pointer;
   // 02e1: invokestatic com/sun/jna/Pointer.nativeValue (Lcom/sun/jna/Pointer;)J
   // 02e4: aload 8
   // 02e6: bipush 0
   // 02e7: aaload
   // 02e8: invokevirtual com/sun/jna/Structure.getPointer ()Lcom/sun/jna/Pointer;
   // 02eb: invokestatic com/sun/jna/Pointer.nativeValue (Lcom/sun/jna/Pointer;)J
   // 02ee: lsub
   // 02ef: aload 7
   // 02f1: invokevirtual com/auralys/desktop/ThumbButtonStruct.size ()I
   // 02f4: i2l
   // 02f5: lcmp
   // 02f6: ifne 02fd
   // 02f9: bipush 1
   // 02fa: goto 02fe
   // 02fd: bipush 0
   // 02fe: aconst_null
   // 02ff: bipush 8
   // 0301: aconst_null
   // 0302: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0305: new com/auralys/desktop/IconInfoStruct
   // 0308: dup
   // 0309: invokespecial com/auralys/desktop/IconInfoStruct.<init> ()V
   // 030c: astore 9
   // 030e: aload 0
   // 030f: iload 6
   // 0311: ifeq 0319
   // 0314: bipush 32
   // 0316: goto 031b
   // 0319: bipush 20
   // 031b: iload 6
   // 031d: ifeq 0325
   // 0320: bipush 16
   // 0322: goto 0327
   // 0325: bipush 12
   // 0327: iload 6
   // 0329: ifeq 0331
   // 032c: bipush 24
   // 032e: goto 0333
   // 0331: bipush 16
   // 0333: invokedynamic makeConcatWithConstants (III)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "ICONINFO is \u0001 bytes (hbmMask \u0001, hbmColor \u0001)" ]
   // 0338: aload 9
   // 033a: invokevirtual com/auralys/desktop/IconInfoStruct.size ()I
   // 033d: iload 6
   // 033f: ifeq 0347
   // 0342: bipush 32
   // 0344: goto 0349
   // 0347: bipush 20
   // 0349: if_icmpne 037e
   // 034c: aload 9
   // 034e: ldc_w "hbmMask"
   // 0351: invokevirtual com/auralys/desktop/IconInfoStruct.offsetOf (Ljava/lang/String;)I
   // 0354: iload 6
   // 0356: ifeq 035e
   // 0359: bipush 16
   // 035b: goto 0360
   // 035e: bipush 12
   // 0360: if_icmpne 037e
   // 0363: aload 9
   // 0365: ldc_w "hbmColor"
   // 0368: invokevirtual com/auralys/desktop/IconInfoStruct.offsetOf (Ljava/lang/String;)I
   // 036b: iload 6
   // 036d: ifeq 0375
   // 0370: bipush 24
   // 0372: goto 0377
   // 0375: bipush 16
   // 0377: if_icmpne 037e
   // 037a: bipush 1
   // 037b: goto 037f
   // 037e: bipush 0
   // 037f: aload 9
   // 0381: invokevirtual com/auralys/desktop/IconInfoStruct.size ()I
   // 0384: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "size=\u0001" ]
   // 0389: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 038c: aload 0
   // 038d: ldc_w "THUMBBUTTON mask/flag values: THB_ICON 2, THB_TOOLTIP 4, THB_FLAGS 8, THBF_DISABLED 1, THBF_HIDDEN 8"
   // 0390: bipush 1
   // 0391: aconst_null
   // 0392: bipush 8
   // 0394: aconst_null
   // 0395: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0398: aload 0
   // 0399: ldc_w "button ids fit the low word of WM_COMMAND and are different"
   // 039c: getstatic com/auralys/desktop/ThumbIds.INSTANCE Lcom/auralys/desktop/ThumbIds;
   // 039f: invokevirtual com/auralys/desktop/ThumbIds.getAll ()Ljava/util/List;
   // 03a2: invokeinterface java/util/List.size ()I 1
   // 03a7: bipush 4
   // 03a8: if_icmpne 0442
   // 03ab: getstatic com/auralys/desktop/ThumbIds.INSTANCE Lcom/auralys/desktop/ThumbIds;
   // 03ae: invokevirtual com/auralys/desktop/ThumbIds.getAll ()Ljava/util/List;
   // 03b1: checkcast java/lang/Iterable
   // 03b4: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 03b7: invokeinterface java/util/Set.size ()I 1
   // 03bc: bipush 4
   // 03bd: if_icmpne 0442
   // 03c0: getstatic com/auralys/desktop/ThumbIds.INSTANCE Lcom/auralys/desktop/ThumbIds;
   // 03c3: invokevirtual com/auralys/desktop/ThumbIds.getAll ()Ljava/util/List;
   // 03c6: checkcast java/lang/Iterable
   // 03c9: astore 10
   // 03cb: astore 36
   // 03cd: astore 35
   // 03cf: bipush 0
   // 03d0: istore 11
   // 03d2: aload 10
   // 03d4: instanceof java/util/Collection
   // 03d7: ifeq 03eb
   // 03da: aload 10
   // 03dc: checkcast java/util/Collection
   // 03df: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 03e4: ifeq 03eb
   // 03e7: bipush 1
   // 03e8: goto 0433
   // 03eb: aload 10
   // 03ed: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 03f2: astore 12
   // 03f4: aload 12
   // 03f6: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 03fb: ifeq 0432
   // 03fe: aload 12
   // 0400: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0405: astore 13
   // 0407: aload 13
   // 0409: checkcast java/lang/Number
   // 040c: invokevirtual java/lang/Number.intValue ()I
   // 040f: istore 14
   // 0411: bipush 0
   // 0412: istore 15
   // 0414: bipush 1
   // 0415: iload 14
   // 0417: if_icmpgt 042a
   // 041a: iload 14
   // 041c: ldc_w 65536
   // 041f: if_icmpge 0426
   // 0422: bipush 1
   // 0423: goto 042b
   // 0426: bipush 0
   // 0427: goto 042b
   // 042a: bipush 0
   // 042b: ifne 03f4
   // 042e: bipush 0
   // 042f: goto 0433
   // 0432: bipush 1
   // 0433: istore 37
   // 0435: aload 35
   // 0437: aload 36
   // 0439: iload 37
   // 043b: ifeq 0442
   // 043e: bipush 1
   // 043f: goto 0443
   // 0442: bipush 0
   // 0443: aconst_null
   // 0444: bipush 8
   // 0446: aconst_null
   // 0447: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 044a: aload 0
   // 044b: ldc_w "THBN_CLICKED is 0x1800 and WM_COMMAND 0x111"
   // 044e: bipush 1
   // 044f: aconst_null
   // 0450: bipush 8
   // 0452: aconst_null
   // 0453: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0456: aload 1
   // 0457: ldc_w "taskbar thumbnail buttons: model, router, title"
   // 045a: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 045f: pop
   // 0460: getstatic com/auralys/desktop/ThumbButtonModel.INSTANCE Lcom/auralys/desktop/ThumbButtonModel;
   // 0463: new com/auralys/desktop/ThumbState
   // 0466: dup
   // 0467: bipush 1
   // 0468: bipush 0
   // 0469: bipush 0
   // 046a: bipush 0
   // 046b: invokespecial com/auralys/desktop/ThumbState.<init> (ZZZZ)V
   // 046e: invokevirtual com/auralys/desktop/ThumbButtonModel.build (Lcom/auralys/desktop/ThumbState;)Ljava/util/List;
   // 0471: astore 10
   // 0473: aload 0
   // 0474: ldc_w "nothing playing: four buttons in the order Suka, Sebelumnya, Putar, Berikutnya, all disabled and visible"
   // 0477: aload 10
   // 0479: checkcast java/lang/Iterable
   // 047c: astore 11
   // 047e: astore 36
   // 0480: astore 35
   // 0482: bipush 0
   // 0483: istore 12
   // 0485: aload 11
   // 0487: astore 13
   // 0489: new java/util/ArrayList
   // 048c: dup
   // 048d: aload 11
   // 048f: bipush 10
   // 0491: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0494: invokespecial java/util/ArrayList.<init> (I)V
   // 0497: checkcast java/util/Collection
   // 049a: astore 14
   // 049c: bipush 0
   // 049d: istore 15
   // 049f: aload 13
   // 04a1: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 04a6: astore 16
   // 04a8: aload 16
   // 04aa: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 04af: ifeq 04e0
   // 04b2: aload 16
   // 04b4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 04b9: astore 17
   // 04bb: aload 14
   // 04bd: aload 17
   // 04bf: checkcast com/auralys/desktop/ThumbButtonSpec
   // 04c2: astore 18
   // 04c4: astore 37
   // 04c6: bipush 0
   // 04c7: istore 19
   // 04c9: aload 18
   // 04cb: invokevirtual com/auralys/desktop/ThumbButtonSpec.getId ()I
   // 04ce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 04d1: astore 38
   // 04d3: aload 37
   // 04d5: aload 38
   // 04d7: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 04dc: pop
   // 04dd: goto 04a8
   // 04e0: aload 14
   // 04e2: checkcast java/util/List
   // 04e5: nop
   // 04e6: astore 37
   // 04e8: aload 35
   // 04ea: aload 36
   // 04ec: aload 37
   // 04ee: getstatic com/auralys/desktop/ThumbIds.INSTANCE Lcom/auralys/desktop/ThumbIds;
   // 04f1: invokevirtual com/auralys/desktop/ThumbIds.getAll ()Ljava/util/List;
   // 04f4: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 04f7: ifeq 0614
   // 04fa: aload 10
   // 04fc: checkcast java/lang/Iterable
   // 04ff: astore 11
   // 0501: astore 36
   // 0503: astore 35
   // 0505: bipush 0
   // 0506: istore 12
   // 0508: aload 11
   // 050a: instanceof java/util/Collection
   // 050d: ifeq 0521
   // 0510: aload 11
   // 0512: checkcast java/util/Collection
   // 0515: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 051a: ifeq 0521
   // 051d: bipush 1
   // 051e: goto 0564
   // 0521: aload 11
   // 0523: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0528: astore 13
   // 052a: aload 13
   // 052c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0531: ifeq 0563
   // 0534: aload 13
   // 0536: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 053b: astore 14
   // 053d: aload 14
   // 053f: checkcast com/auralys/desktop/ThumbButtonSpec
   // 0542: astore 15
   // 0544: bipush 0
   // 0545: istore 16
   // 0547: aload 15
   // 0549: invokevirtual com/auralys/desktop/ThumbButtonSpec.getEnabled ()Z
   // 054c: ifne 055b
   // 054f: aload 15
   // 0551: invokevirtual com/auralys/desktop/ThumbButtonSpec.getHidden ()Z
   // 0554: ifne 055b
   // 0557: bipush 1
   // 0558: goto 055c
   // 055b: bipush 0
   // 055c: ifne 052a
   // 055f: bipush 0
   // 0560: goto 0564
   // 0563: bipush 1
   // 0564: istore 37
   // 0566: aload 35
   // 0568: aload 36
   // 056a: iload 37
   // 056c: ifeq 0614
   // 056f: aload 10
   // 0571: checkcast java/lang/Iterable
   // 0574: astore 11
   // 0576: astore 36
   // 0578: astore 35
   // 057a: bipush 0
   // 057b: istore 12
   // 057d: aload 11
   // 057f: astore 13
   // 0581: new java/util/ArrayList
   // 0584: dup
   // 0585: aload 11
   // 0587: bipush 10
   // 0589: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 058c: invokespecial java/util/ArrayList.<init> (I)V
   // 058f: checkcast java/util/Collection
   // 0592: astore 14
   // 0594: bipush 0
   // 0595: istore 15
   // 0597: aload 13
   // 0599: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 059e: astore 16
   // 05a0: aload 16
   // 05a2: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 05a7: ifeq 05d5
   // 05aa: aload 16
   // 05ac: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 05b1: astore 17
   // 05b3: aload 14
   // 05b5: aload 17
   // 05b7: checkcast com/auralys/desktop/ThumbButtonSpec
   // 05ba: astore 18
   // 05bc: astore 37
   // 05be: bipush 0
   // 05bf: istore 19
   // 05c1: aload 18
   // 05c3: invokevirtual com/auralys/desktop/ThumbButtonSpec.getTooltip ()Ljava/lang/String;
   // 05c6: astore 38
   // 05c8: aload 37
   // 05ca: aload 38
   // 05cc: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 05d1: pop
   // 05d2: goto 05a0
   // 05d5: aload 14
   // 05d7: checkcast java/util/List
   // 05da: nop
   // 05db: astore 37
   // 05dd: aload 35
   // 05df: aload 36
   // 05e1: aload 37
   // 05e3: bipush 4
   // 05e4: anewarray 59
   // 05e7: astore 11
   // 05e9: aload 11
   // 05eb: bipush 0
   // 05ec: ldc_w "Suka"
   // 05ef: aastore
   // 05f0: aload 11
   // 05f2: bipush 1
   // 05f3: ldc_w "Sebelumnya"
   // 05f6: aastore
   // 05f7: aload 11
   // 05f9: bipush 2
   // 05fa: ldc_w "Putar"
   // 05fd: aastore
   // 05fe: aload 11
   // 0600: bipush 3
   // 0601: ldc_w "Berikutnya"
   // 0604: aastore
   // 0605: aload 11
   // 0607: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 060a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 060d: ifeq 0614
   // 0610: bipush 1
   // 0611: goto 0615
   // 0614: bipush 0
   // 0615: aload 10
   // 0617: checkcast java/lang/Iterable
   // 061a: astore 11
   // 061c: istore 37
   // 061e: astore 36
   // 0620: astore 35
   // 0622: bipush 0
   // 0623: istore 12
   // 0625: aload 11
   // 0627: astore 13
   // 0629: new java/util/ArrayList
   // 062c: dup
   // 062d: aload 11
   // 062f: bipush 10
   // 0631: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0634: invokespecial java/util/ArrayList.<init> (I)V
   // 0637: checkcast java/util/Collection
   // 063a: astore 14
   // 063c: bipush 0
   // 063d: istore 15
   // 063f: aload 13
   // 0641: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0646: astore 16
   // 0648: aload 16
   // 064a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 064f: ifeq 067d
   // 0652: aload 16
   // 0654: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0659: astore 17
   // 065b: aload 14
   // 065d: aload 17
   // 065f: checkcast com/auralys/desktop/ThumbButtonSpec
   // 0662: astore 18
   // 0664: astore 38
   // 0666: bipush 0
   // 0667: istore 19
   // 0669: aload 18
   // 066b: invokevirtual com/auralys/desktop/ThumbButtonSpec.getTooltip ()Ljava/lang/String;
   // 066e: astore 39
   // 0670: aload 38
   // 0672: aload 39
   // 0674: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0679: pop
   // 067a: goto 0648
   // 067d: aload 14
   // 067f: checkcast java/util/List
   // 0682: nop
   // 0683: astore 38
   // 0685: aload 35
   // 0687: aload 36
   // 0689: iload 37
   // 068b: aload 38
   // 068d: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
   // 0690: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 0693: aload 0
   // 0694: ldc_w "nothing playing: outlined heart, play icon"
   // 0697: aload 10
   // 0699: bipush 0
   // 069a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 069f: checkcast com/auralys/desktop/ThumbButtonSpec
   // 06a2: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 06a5: getstatic com/auralys/desktop/ThumbIcon.HEART_OUTLINE Lcom/auralys/desktop/ThumbIcon;
   // 06a8: if_acmpne 06c3
   // 06ab: aload 10
   // 06ad: bipush 2
   // 06ae: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 06b3: checkcast com/auralys/desktop/ThumbButtonSpec
   // 06b6: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 06b9: getstatic com/auralys/desktop/ThumbIcon.PLAY Lcom/auralys/desktop/ThumbIcon;
   // 06bc: if_acmpne 06c3
   // 06bf: bipush 1
   // 06c0: goto 06c4
   // 06c3: bipush 0
   // 06c4: aconst_null
   // 06c5: bipush 8
   // 06c7: aconst_null
   // 06c8: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 06cb: getstatic com/auralys/desktop/ThumbButtonModel.INSTANCE Lcom/auralys/desktop/ThumbButtonModel;
   // 06ce: new com/auralys/desktop/ThumbState
   // 06d1: dup
   // 06d2: bipush 1
   // 06d3: bipush 1
   // 06d4: bipush 1
   // 06d5: bipush 1
   // 06d6: invokespecial com/auralys/desktop/ThumbState.<init> (ZZZZ)V
   // 06d9: invokevirtual com/auralys/desktop/ThumbButtonModel.build (Lcom/auralys/desktop/ThumbState;)Ljava/util/List;
   // 06dc: astore 11
   // 06de: aload 0
   // 06df: ldc_w "playing a liked song: filled heart 'Hapus dari Disukai', pause icon 'Jeda', everything enabled"
   // 06e2: aload 11
   // 06e4: bipush 0
   // 06e5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 06ea: checkcast com/auralys/desktop/ThumbButtonSpec
   // 06ed: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 06f0: getstatic com/auralys/desktop/ThumbIcon.HEART_FILLED Lcom/auralys/desktop/ThumbIcon;
   // 06f3: if_acmpne 07a1
   // 06f6: aload 11
   // 06f8: bipush 0
   // 06f9: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 06fe: checkcast com/auralys/desktop/ThumbButtonSpec
   // 0701: invokevirtual com/auralys/desktop/ThumbButtonSpec.getTooltip ()Ljava/lang/String;
   // 0704: ldc_w "Hapus dari Disukai"
   // 0707: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 070a: ifeq 07a1
   // 070d: aload 11
   // 070f: bipush 2
   // 0710: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0715: checkcast com/auralys/desktop/ThumbButtonSpec
   // 0718: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 071b: getstatic com/auralys/desktop/ThumbIcon.PAUSE Lcom/auralys/desktop/ThumbIcon;
   // 071e: if_acmpne 07a1
   // 0721: aload 11
   // 0723: bipush 2
   // 0724: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0729: checkcast com/auralys/desktop/ThumbButtonSpec
   // 072c: invokevirtual com/auralys/desktop/ThumbButtonSpec.getTooltip ()Ljava/lang/String;
   // 072f: ldc_w "Jeda"
   // 0732: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0735: ifeq 07a1
   // 0738: aload 11
   // 073a: checkcast java/lang/Iterable
   // 073d: astore 12
   // 073f: astore 36
   // 0741: astore 35
   // 0743: bipush 0
   // 0744: istore 13
   // 0746: aload 12
   // 0748: instanceof java/util/Collection
   // 074b: ifeq 075f
   // 074e: aload 12
   // 0750: checkcast java/util/Collection
   // 0753: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0758: ifeq 075f
   // 075b: bipush 1
   // 075c: goto 0792
   // 075f: aload 12
   // 0761: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0766: astore 14
   // 0768: aload 14
   // 076a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 076f: ifeq 0791
   // 0772: aload 14
   // 0774: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0779: astore 15
   // 077b: aload 15
   // 077d: checkcast com/auralys/desktop/ThumbButtonSpec
   // 0780: astore 16
   // 0782: bipush 0
   // 0783: istore 17
   // 0785: aload 16
   // 0787: invokevirtual com/auralys/desktop/ThumbButtonSpec.getEnabled ()Z
   // 078a: ifne 0768
   // 078d: bipush 0
   // 078e: goto 0792
   // 0791: bipush 1
   // 0792: istore 37
   // 0794: aload 35
   // 0796: aload 36
   // 0798: iload 37
   // 079a: ifeq 07a1
   // 079d: bipush 1
   // 079e: goto 07a2
   // 07a1: bipush 0
   // 07a2: aconst_null
   // 07a3: bipush 8
   // 07a5: aconst_null
   // 07a6: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 07a9: getstatic com/auralys/desktop/ThumbButtonModel.INSTANCE Lcom/auralys/desktop/ThumbButtonModel;
   // 07ac: new com/auralys/desktop/ThumbState
   // 07af: dup
   // 07b0: bipush 1
   // 07b1: bipush 1
   // 07b2: bipush 0
   // 07b3: bipush 0
   // 07b4: invokespecial com/auralys/desktop/ThumbState.<init> (ZZZZ)V
   // 07b7: invokevirtual com/auralys/desktop/ThumbButtonModel.build (Lcom/auralys/desktop/ThumbState;)Ljava/util/List;
   // 07ba: astore 12
   // 07bc: aload 0
   // 07bd: ldc_w "paused, not liked: outlined heart 'Suka', play icon 'Putar'"
   // 07c0: aload 12
   // 07c2: bipush 0
   // 07c3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 07c8: checkcast com/auralys/desktop/ThumbButtonSpec
   // 07cb: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 07ce: getstatic com/auralys/desktop/ThumbIcon.HEART_OUTLINE Lcom/auralys/desktop/ThumbIcon;
   // 07d1: if_acmpne 087f
   // 07d4: aload 12
   // 07d6: bipush 0
   // 07d7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 07dc: checkcast com/auralys/desktop/ThumbButtonSpec
   // 07df: invokevirtual com/auralys/desktop/ThumbButtonSpec.getTooltip ()Ljava/lang/String;
   // 07e2: ldc_w "Suka"
   // 07e5: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 07e8: ifeq 087f
   // 07eb: aload 12
   // 07ed: bipush 2
   // 07ee: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 07f3: checkcast com/auralys/desktop/ThumbButtonSpec
   // 07f6: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 07f9: getstatic com/auralys/desktop/ThumbIcon.PLAY Lcom/auralys/desktop/ThumbIcon;
   // 07fc: if_acmpne 087f
   // 07ff: aload 12
   // 0801: bipush 2
   // 0802: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0807: checkcast com/auralys/desktop/ThumbButtonSpec
   // 080a: invokevirtual com/auralys/desktop/ThumbButtonSpec.getTooltip ()Ljava/lang/String;
   // 080d: ldc_w "Putar"
   // 0810: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0813: ifeq 087f
   // 0816: aload 12
   // 0818: checkcast java/lang/Iterable
   // 081b: astore 13
   // 081d: astore 36
   // 081f: astore 35
   // 0821: bipush 0
   // 0822: istore 14
   // 0824: aload 13
   // 0826: instanceof java/util/Collection
   // 0829: ifeq 083d
   // 082c: aload 13
   // 082e: checkcast java/util/Collection
   // 0831: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0836: ifeq 083d
   // 0839: bipush 1
   // 083a: goto 0870
   // 083d: aload 13
   // 083f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0844: astore 15
   // 0846: aload 15
   // 0848: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 084d: ifeq 086f
   // 0850: aload 15
   // 0852: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0857: astore 16
   // 0859: aload 16
   // 085b: checkcast com/auralys/desktop/ThumbButtonSpec
   // 085e: astore 17
   // 0860: bipush 0
   // 0861: istore 18
   // 0863: aload 17
   // 0865: invokevirtual com/auralys/desktop/ThumbButtonSpec.getEnabled ()Z
   // 0868: ifne 0846
   // 086b: bipush 0
   // 086c: goto 0870
   // 086f: bipush 1
   // 0870: istore 37
   // 0872: aload 35
   // 0874: aload 36
   // 0876: iload 37
   // 0878: ifeq 087f
   // 087b: bipush 1
   // 087c: goto 0880
   // 087f: bipush 0
   // 0880: aconst_null
   // 0881: bipush 8
   // 0883: aconst_null
   // 0884: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0887: aload 0
   // 0888: ldc_w "liked flag without a song never shows a filled heart"
   // 088b: getstatic com/auralys/desktop/ThumbButtonModel.INSTANCE Lcom/auralys/desktop/ThumbButtonModel;
   // 088e: new com/auralys/desktop/ThumbState
   // 0891: dup
   // 0892: bipush 1
   // 0893: bipush 0
   // 0894: bipush 0
   // 0895: bipush 1
   // 0896: invokespecial com/auralys/desktop/ThumbState.<init> (ZZZZ)V
   // 0899: invokevirtual com/auralys/desktop/ThumbButtonModel.build (Lcom/auralys/desktop/ThumbState;)Ljava/util/List;
   // 089c: bipush 0
   // 089d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 08a2: checkcast com/auralys/desktop/ThumbButtonSpec
   // 08a5: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 08a8: getstatic com/auralys/desktop/ThumbIcon.HEART_OUTLINE Lcom/auralys/desktop/ThumbIcon;
   // 08ab: if_acmpne 08b2
   // 08ae: bipush 1
   // 08af: goto 08b3
   // 08b2: bipush 0
   // 08b3: aconst_null
   // 08b4: bipush 8
   // 08b6: aconst_null
   // 08b7: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 08ba: aload 0
   // 08bb: ldc_w "setting off: all four hidden"
   // 08be: getstatic com/auralys/desktop/ThumbButtonModel.INSTANCE Lcom/auralys/desktop/ThumbButtonModel;
   // 08c1: new com/auralys/desktop/ThumbState
   // 08c4: dup
   // 08c5: bipush 0
   // 08c6: bipush 1
   // 08c7: bipush 1
   // 08c8: bipush 1
   // 08c9: invokespecial com/auralys/desktop/ThumbState.<init> (ZZZZ)V
   // 08cc: invokevirtual com/auralys/desktop/ThumbButtonModel.build (Lcom/auralys/desktop/ThumbState;)Ljava/util/List;
   // 08cf: checkcast java/lang/Iterable
   // 08d2: astore 13
   // 08d4: astore 36
   // 08d6: astore 35
   // 08d8: bipush 0
   // 08d9: istore 14
   // 08db: aload 13
   // 08dd: instanceof java/util/Collection
   // 08e0: ifeq 08f4
   // 08e3: aload 13
   // 08e5: checkcast java/util/Collection
   // 08e8: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 08ed: ifeq 08f4
   // 08f0: bipush 1
   // 08f1: goto 0927
   // 08f4: aload 13
   // 08f6: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 08fb: astore 15
   // 08fd: aload 15
   // 08ff: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0904: ifeq 0926
   // 0907: aload 15
   // 0909: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 090e: astore 16
   // 0910: aload 16
   // 0912: checkcast com/auralys/desktop/ThumbButtonSpec
   // 0915: astore 17
   // 0917: bipush 0
   // 0918: istore 18
   // 091a: aload 17
   // 091c: invokevirtual com/auralys/desktop/ThumbButtonSpec.getHidden ()Z
   // 091f: ifne 08fd
   // 0922: bipush 0
   // 0923: goto 0927
   // 0926: bipush 1
   // 0927: istore 37
   // 0929: aload 35
   // 092b: aload 36
   // 092d: iload 37
   // 092f: aconst_null
   // 0930: bipush 8
   // 0932: aconst_null
   // 0933: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0936: bipush 0
   // 0937: istore 13
   // 0939: new com/auralys/desktop/FakeThumbActions
   // 093c: dup
   // 093d: invokespecial com/auralys/desktop/FakeThumbActions.<init> ()V
   // 0940: astore 14
   // 0942: new kotlin/jvm/internal/Ref$LongRef
   // 0945: dup
   // 0946: invokespecial kotlin/jvm/internal/Ref$LongRef.<init> ()V
   // 0949: astore 15
   // 094b: new com/auralys/desktop/ThumbClickRouter
   // 094e: dup
   // 094f: aload 14
   // 0951: checkcast com/auralys/desktop/ThumbActions
   // 0954: aload 15
   // 0956: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$10$0 (Lkotlin/jvm/internal/Ref$LongRef;)J, ()Ljava/lang/Long; ]
   // 095b: lconst_0
   // 095c: bipush 4
   // 095d: aconst_null
   // 095e: invokespecial com/auralys/desktop/ThumbClickRouter.<init> (Lcom/auralys/desktop/ThumbActions;Lkotlin/jvm/functions/Function0;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0961: astore 16
   // 0963: aload 0
   // 0964: ldc_w "click ids reach the right functions"
   // 0967: aload 16
   // 0969: sipush 23041
   // 096c: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 096f: ifeq 09c9
   // 0972: aload 16
   // 0974: sipush 23042
   // 0977: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 097a: ifeq 09c9
   // 097d: aload 16
   // 097f: sipush 23043
   // 0982: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 0985: ifeq 09c9
   // 0988: aload 16
   // 098a: sipush 23044
   // 098d: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 0990: ifeq 09c9
   // 0993: aload 14
   // 0995: invokevirtual com/auralys/desktop/FakeThumbActions.getCalls ()Ljava/util/ArrayList;
   // 0998: bipush 4
   // 0999: anewarray 59
   // 099c: astore 17
   // 099e: aload 17
   // 09a0: bipush 0
   // 09a1: ldc_w "like"
   // 09a4: aastore
   // 09a5: aload 17
   // 09a7: bipush 1
   // 09a8: ldc_w "previous"
   // 09ab: aastore
   // 09ac: aload 17
   // 09ae: bipush 2
   // 09af: ldc_w "playPause"
   // 09b2: aastore
   // 09b3: aload 17
   // 09b5: bipush 3
   // 09b6: ldc_w "next"
   // 09b9: aastore
   // 09ba: aload 17
   // 09bc: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 09bf: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 09c2: ifeq 09c9
   // 09c5: bipush 1
   // 09c6: goto 09ca
   // 09c9: bipush 0
   // 09ca: aload 14
   // 09cc: invokevirtual com/auralys/desktop/FakeThumbActions.getCalls ()Ljava/util/ArrayList;
   // 09cf: invokevirtual java/util/ArrayList.toString ()Ljava/lang/String;
   // 09d2: dup
   // 09d3: ldc_w "toString(...)"
   // 09d6: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 09d9: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 09dc: aload 15
   // 09de: ldc2_w 100
   // 09e1: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 09e4: aload 0
   // 09e5: ldc_w "the same button again after 100 ms is ignored (debounce 200 ms)"
   // 09e8: aload 16
   // 09ea: sipush 23043
   // 09ed: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 09f0: ifne 0a03
   // 09f3: aload 14
   // 09f5: invokevirtual com/auralys/desktop/FakeThumbActions.getCalls ()Ljava/util/ArrayList;
   // 09f8: invokevirtual java/util/ArrayList.size ()I
   // 09fb: bipush 4
   // 09fc: if_icmpne 0a03
   // 09ff: bipush 1
   // 0a00: goto 0a04
   // 0a03: bipush 0
   // 0a04: aconst_null
   // 0a05: bipush 8
   // 0a07: aconst_null
   // 0a08: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a0b: aload 15
   // 0a0d: ldc2_w 250
   // 0a10: putfield kotlin/jvm/internal/Ref$LongRef.element J
   // 0a13: aload 0
   // 0a14: ldc_w "after 200 ms it counts again"
   // 0a17: aload 16
   // 0a19: sipush 23043
   // 0a1c: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 0a1f: ifeq 0a32
   // 0a22: aload 14
   // 0a24: invokevirtual com/auralys/desktop/FakeThumbActions.getCalls ()Ljava/util/ArrayList;
   // 0a27: invokevirtual java/util/ArrayList.size ()I
   // 0a2a: bipush 5
   // 0a2b: if_icmpne 0a32
   // 0a2e: bipush 1
   // 0a2f: goto 0a33
   // 0a32: bipush 0
   // 0a33: aconst_null
   // 0a34: bipush 8
   // 0a36: aconst_null
   // 0a37: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a3a: aload 0
   // 0a3b: ldc_w "an unknown id does nothing"
   // 0a3e: aload 16
   // 0a40: sipush 4660
   // 0a43: invokevirtual com/auralys/desktop/ThumbClickRouter.click (I)Z
   // 0a46: ifne 0a59
   // 0a49: aload 14
   // 0a4b: invokevirtual com/auralys/desktop/FakeThumbActions.getCalls ()Ljava/util/ArrayList;
   // 0a4e: invokevirtual java/util/ArrayList.size ()I
   // 0a51: bipush 5
   // 0a52: if_icmpne 0a59
   // 0a55: bipush 1
   // 0a56: goto 0a5a
   // 0a59: bipush 0
   // 0a5a: aconst_null
   // 0a5b: bipush 8
   // 0a5d: aconst_null
   // 0a5e: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a61: nop
   // 0a62: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0a65: pop
   // 0a66: aload 0
   // 0a67: ldc_w "title while playing: 'Judul - Artis'"
   // 0a6a: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0a6d: ldc_w "Sabar"
   // 0a70: ldc_w "Sadewok"
   // 0a73: bipush 1
   // 0a74: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0a77: ldc_w "Sabar - Sadewok"
   // 0a7a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0a7d: aconst_null
   // 0a7e: bipush 8
   // 0a80: aconst_null
   // 0a81: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a84: aload 0
   // 0a85: ldc_w "title while paused or stopped: Auralys"
   // 0a88: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0a8b: ldc_w "Sabar"
   // 0a8e: ldc_w "Sadewok"
   // 0a91: bipush 0
   // 0a92: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0a95: ldc_w "Auralys"
   // 0a98: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0a9b: ifeq 0aca
   // 0a9e: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0aa1: aconst_null
   // 0aa2: aconst_null
   // 0aa3: bipush 1
   // 0aa4: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0aa7: ldc_w "Auralys"
   // 0aaa: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0aad: ifeq 0aca
   // 0ab0: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0ab3: ldc_w "  "
   // 0ab6: ldc_w "x"
   // 0ab9: bipush 1
   // 0aba: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0abd: ldc_w "Auralys"
   // 0ac0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0ac3: ifeq 0aca
   // 0ac6: bipush 1
   // 0ac7: goto 0acb
   // 0aca: bipush 0
   // 0acb: aconst_null
   // 0acc: bipush 8
   // 0ace: aconst_null
   // 0acf: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0ad2: aload 0
   // 0ad3: ldc_w "title without an artist: just the song"
   // 0ad6: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0ad9: ldc_w "Sabar"
   // 0adc: aconst_null
   // 0add: bipush 1
   // 0ade: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0ae1: ldc_w "Sabar"
   // 0ae4: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0ae7: ifeq 0b04
   // 0aea: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0aed: ldc_w "Sabar"
   // 0af0: ldc_w "  "
   // 0af3: bipush 1
   // 0af4: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0af7: ldc_w "Sabar"
   // 0afa: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0afd: ifeq 0b04
   // 0b00: bipush 1
   // 0b01: goto 0b05
   // 0b04: bipush 0
   // 0b05: aconst_null
   // 0b06: bipush 8
   // 0b08: aconst_null
   // 0b09: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0b0c: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0b0f: ldc_w "x"
   // 0b12: checkcast java/lang/CharSequence
   // 0b15: sipush 200
   // 0b18: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 0b1b: ldc_w "y"
   // 0b1e: checkcast java/lang/CharSequence
   // 0b21: bipush 50
   // 0b23: invokestatic kotlin/text/StringsKt.repeat (Ljava/lang/CharSequence;I)Ljava/lang/String;
   // 0b26: bipush 1
   // 0b27: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0b2a: astore 13
   // 0b2c: aload 0
   // 0b2d: ldc_w "a long title is clipped to 80 characters with an ellipsis"
   // 0b30: aload 13
   // 0b32: invokevirtual java/lang/String.length ()I
   // 0b35: bipush 80
   // 0b37: if_icmpne 0b4c
   // 0b3a: aload 13
   // 0b3c: ldc_w "…"
   // 0b3f: bipush 0
   // 0b40: bipush 2
   // 0b41: aconst_null
   // 0b42: invokestatic kotlin/text/StringsKt.endsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 0b45: ifeq 0b4c
   // 0b48: bipush 1
   // 0b49: goto 0b4d
   // 0b4c: bipush 0
   // 0b4d: aload 13
   // 0b4f: invokevirtual java/lang/String.length ()I
   // 0b52: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
   // 0b55: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 0b58: aload 0
   // 0b59: ldc_w "line breaks and tabs in a title become single spaces"
   // 0b5c: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0b5f: ldc_w "Satu\nDua\t\tTiga"
   // 0b62: ldc_w "A\r\nB"
   // 0b65: bipush 1
   // 0b66: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0b69: ldc_w "Satu Dua Tiga - A B"
   // 0b6c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0b6f: getstatic com/auralys/desktop/ThumbTitle.INSTANCE Lcom/auralys/desktop/ThumbTitle;
   // 0b72: ldc_w "Satu\nDua\t\tTiga"
   // 0b75: ldc_w "A\r\nB"
   // 0b78: bipush 1
   // 0b79: invokevirtual com/auralys/desktop/ThumbTitle.format (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 0b7c: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 0b7f: aload 1
   // 0b80: ldc_w "taskbar thumbnail buttons: window procedure (fake original procedure)"
   // 0b83: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0b88: pop
   // 0b89: bipush 0
   // 0b8a: istore 14
   // 0b8c: new java/util/ArrayList
   // 0b8f: dup
   // 0b90: invokespecial java/util/ArrayList.<init> ()V
   // 0b93: astore 15
   // 0b95: new kotlin/jvm/internal/Ref$IntRef
   // 0b98: dup
   // 0b99: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 0b9c: astore 16
   // 0b9e: new kotlin/jvm/internal/Ref$BooleanRef
   // 0ba1: dup
   // 0ba2: invokespecial kotlin/jvm/internal/Ref$BooleanRef.<init> ()V
   // 0ba5: astore 17
   // 0ba7: new com/auralys/desktop/DevThumbTestKt$thumbTests$10$listener$1
   // 0baa: dup
   // 0bab: aload 17
   // 0bad: aload 15
   // 0baf: aload 16
   // 0bb1: invokespecial com/auralys/desktop/DevThumbTestKt$thumbTests$10$listener$1.<init> (Lkotlin/jvm/internal/Ref$BooleanRef;Ljava/util/ArrayList;Lkotlin/jvm/internal/Ref$IntRef;)V
   // 0bb4: astore 18
   // 0bb6: new java/util/ArrayList
   // 0bb9: dup
   // 0bba: invokespecial java/util/ArrayList.<init> ()V
   // 0bbd: astore 19
   // 0bbf: new kotlin/jvm/internal/Ref$IntRef
   // 0bc2: dup
   // 0bc3: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 0bc6: astore 20
   // 0bc8: new com/auralys/desktop/SubclassCore
   // 0bcb: dup
   // 0bcc: aload 18
   // 0bce: checkcast com/auralys/desktop/SubclassListener
   // 0bd1: aload 19
   // 0bd3: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$0 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 0bd8: aload 20
   // 0bda: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$1 (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 0bdf: invokespecial com/auralys/desktop/SubclassCore.<init> (Lcom/auralys/desktop/SubclassListener;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
   // 0be2: astore 21
   // 0be4: aload 21
   // 0be6: ldc_w 49443
   // 0be9: invokevirtual com/auralys/desktop/SubclassCore.setTaskbarCreatedMsg (I)V
   // 0bec: new kotlin/jvm/internal/Ref$IntRef
   // 0bef: dup
   // 0bf0: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 0bf3: astore 22
   // 0bf5: aload 0
   // 0bf6: ldc_w "a thumbnail click is handled (result 0) and not passed on"
   // 0bf9: aload 21
   // 0bfb: sipush 273
   // 0bfe: sipush 23044
   // 0c01: bipush 0
   // 0c02: bipush 2
   // 0c03: aconst_null
   // 0c04: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$click$default (IIILjava/lang/Object;)J
   // 0c07: aload 22
   // 0c09: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$2 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0c0e: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0c11: lconst_0
   // 0c12: lcmp
   // 0c13: ifne 0c33
   // 0c16: aload 15
   // 0c18: sipush 23044
   // 0c1b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0c1e: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0c21: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0c24: ifeq 0c33
   // 0c27: aload 22
   // 0c29: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0c2c: ifne 0c33
   // 0c2f: bipush 1
   // 0c30: goto 0c34
   // 0c33: bipush 0
   // 0c34: aconst_null
   // 0c35: bipush 8
   // 0c37: aconst_null
   // 0c38: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0c3b: aload 0
   // 0c3c: ldc_w "a menu command with the same id (notify code 0) is passed on"
   // 0c3f: aload 21
   // 0c41: sipush 273
   // 0c44: sipush 23044
   // 0c47: bipush 0
   // 0c48: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$click (II)J
   // 0c4b: aload 22
   // 0c4d: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$3 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0c52: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0c55: ldc2_w 77
   // 0c58: lcmp
   // 0c59: ifne 0c72
   // 0c5c: aload 15
   // 0c5e: invokevirtual java/util/ArrayList.size ()I
   // 0c61: bipush 1
   // 0c62: if_icmpne 0c72
   // 0c65: aload 22
   // 0c67: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0c6a: bipush 1
   // 0c6b: if_icmpne 0c72
   // 0c6e: bipush 1
   // 0c6f: goto 0c73
   // 0c72: bipush 0
   // 0c73: aconst_null
   // 0c74: bipush 8
   // 0c76: aconst_null
   // 0c77: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0c7a: aload 0
   // 0c7b: ldc_w "a thumbnail click with an id that is not ours is passed on"
   // 0c7e: aload 21
   // 0c80: sipush 273
   // 0c83: bipush 66
   // 0c85: bipush 0
   // 0c86: bipush 2
   // 0c87: aconst_null
   // 0c88: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$click$default (IIILjava/lang/Object;)J
   // 0c8b: aload 22
   // 0c8d: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$4 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0c92: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0c95: ldc2_w 77
   // 0c98: lcmp
   // 0c99: ifne 0ca9
   // 0c9c: aload 15
   // 0c9e: invokevirtual java/util/ArrayList.size ()I
   // 0ca1: bipush 1
   // 0ca2: if_icmpne 0ca9
   // 0ca5: bipush 1
   // 0ca6: goto 0caa
   // 0ca9: bipush 0
   // 0caa: aconst_null
   // 0cab: bipush 8
   // 0cad: aconst_null
   // 0cae: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0cb1: aload 0
   // 0cb2: ldc_w "TaskbarButtonCreated is announced and still passed on"
   // 0cb5: aload 21
   // 0cb7: ldc_w 49443
   // 0cba: lconst_0
   // 0cbb: aload 22
   // 0cbd: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$5 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0cc2: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0cc5: ldc2_w 77
   // 0cc8: lcmp
   // 0cc9: ifne 0cd9
   // 0ccc: aload 16
   // 0cce: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0cd1: bipush 1
   // 0cd2: if_icmpne 0cd9
   // 0cd5: bipush 1
   // 0cd6: goto 0cda
   // 0cd9: bipush 0
   // 0cda: aconst_null
   // 0cdb: bipush 8
   // 0cdd: aconst_null
   // 0cde: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0ce1: aload 22
   // 0ce3: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0ce6: istore 23
   // 0ce8: aload 0
   // 0ce9: ldc_w "every other message is only passed on"
   // 0cec: bipush 5
   // 0ced: anewarray 354
   // 0cf0: astore 24
   // 0cf2: aload 24
   // 0cf4: bipush 0
   // 0cf5: bipush 1
   // 0cf6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0cf9: aastore
   // 0cfa: aload 24
   // 0cfc: bipush 1
   // 0cfd: bipush 5
   // 0cfe: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0d01: aastore
   // 0d02: aload 24
   // 0d04: bipush 2
   // 0d05: bipush 70
   // 0d07: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0d0a: aastore
   // 0d0b: aload 24
   // 0d0d: bipush 3
   // 0d0e: sipush 512
   // 0d11: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0d14: aastore
   // 0d15: aload 24
   // 0d17: bipush 4
   // 0d18: bipush 0
   // 0d19: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0d1c: aastore
   // 0d1d: aload 24
   // 0d1f: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0d22: checkcast java/lang/Iterable
   // 0d25: astore 24
   // 0d27: astore 25
   // 0d29: astore 26
   // 0d2b: bipush 0
   // 0d2c: istore 27
   // 0d2e: aload 24
   // 0d30: instanceof java/util/Collection
   // 0d33: ifeq 0d47
   // 0d36: aload 24
   // 0d38: checkcast java/util/Collection
   // 0d3b: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0d40: ifeq 0d47
   // 0d43: bipush 1
   // 0d44: goto 0d93
   // 0d47: aload 24
   // 0d49: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0d4e: astore 28
   // 0d50: aload 28
   // 0d52: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0d57: ifeq 0d92
   // 0d5a: aload 28
   // 0d5c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0d61: astore 29
   // 0d63: aload 29
   // 0d65: checkcast java/lang/Number
   // 0d68: invokevirtual java/lang/Number.intValue ()I
   // 0d6b: istore 30
   // 0d6d: bipush 0
   // 0d6e: istore 31
   // 0d70: aload 21
   // 0d72: iload 30
   // 0d74: lconst_0
   // 0d75: aload 22
   // 0d77: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$6$0 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0d7c: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0d7f: ldc2_w 77
   // 0d82: lcmp
   // 0d83: ifne 0d8a
   // 0d86: bipush 1
   // 0d87: goto 0d8b
   // 0d8a: bipush 0
   // 0d8b: ifne 0d50
   // 0d8e: bipush 0
   // 0d8f: goto 0d93
   // 0d92: bipush 1
   // 0d93: istore 32
   // 0d95: aload 26
   // 0d97: aload 25
   // 0d99: iload 32
   // 0d9b: ifeq 0dc0
   // 0d9e: aload 22
   // 0da0: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0da3: iload 23
   // 0da5: bipush 5
   // 0da6: iadd
   // 0da7: if_icmpne 0dc0
   // 0daa: aload 15
   // 0dac: invokevirtual java/util/ArrayList.size ()I
   // 0daf: bipush 1
   // 0db0: if_icmpne 0dc0
   // 0db3: aload 16
   // 0db5: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0db8: bipush 1
   // 0db9: if_icmpne 0dc0
   // 0dbc: bipush 1
   // 0dbd: goto 0dc1
   // 0dc0: bipush 0
   // 0dc1: aconst_null
   // 0dc2: bipush 8
   // 0dc4: aconst_null
   // 0dc5: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0dc8: aload 21
   // 0dca: bipush 0
   // 0dcb: invokevirtual com/auralys/desktop/SubclassCore.setEnabled (Z)V
   // 0dce: aload 0
   // 0dcf: ldc_w "disabled: a thumbnail click is passed on untouched, TaskbarButtonCreated is still announced"
   // 0dd2: aload 21
   // 0dd4: sipush 273
   // 0dd7: sipush 23041
   // 0dda: bipush 0
   // 0ddb: bipush 2
   // 0ddc: aconst_null
   // 0ddd: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$click$default (IIILjava/lang/Object;)J
   // 0de0: aload 22
   // 0de2: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$7 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0de7: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0dea: ldc2_w 77
   // 0ded: lcmp
   // 0dee: ifne 0e1e
   // 0df1: aload 15
   // 0df3: invokevirtual java/util/ArrayList.size ()I
   // 0df6: bipush 1
   // 0df7: if_icmpne 0e1e
   // 0dfa: aload 21
   // 0dfc: ldc_w 49443
   // 0dff: lconst_0
   // 0e00: aload 22
   // 0e02: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$8 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0e07: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0e0a: ldc2_w 77
   // 0e0d: lcmp
   // 0e0e: ifne 0e1e
   // 0e11: aload 16
   // 0e13: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0e16: bipush 2
   // 0e17: if_icmpne 0e1e
   // 0e1a: bipush 1
   // 0e1b: goto 0e1f
   // 0e1e: bipush 0
   // 0e1f: aconst_null
   // 0e20: bipush 8
   // 0e22: aconst_null
   // 0e23: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0e26: aload 21
   // 0e28: bipush 1
   // 0e29: invokevirtual com/auralys/desktop/SubclassCore.setEnabled (Z)V
   // 0e2c: aload 17
   // 0e2e: bipush 1
   // 0e2f: putfield kotlin/jvm/internal/Ref$BooleanRef.element Z
   // 0e32: aload 0
   // 0e33: ldc_w "a listener that throws never reaches native code: the message still goes on"
   // 0e36: aload 21
   // 0e38: ldc_w 49443
   // 0e3b: lconst_0
   // 0e3c: aload 22
   // 0e3e: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$9 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0e43: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0e46: ldc2_w 77
   // 0e49: lcmp
   // 0e4a: ifne 0e6b
   // 0e4d: aload 21
   // 0e4f: invokevirtual com/auralys/desktop/SubclassCore.getErrors ()I
   // 0e52: bipush 1
   // 0e53: if_icmpne 0e6b
   // 0e56: aload 19
   // 0e58: invokevirtual java/util/ArrayList.size ()I
   // 0e5b: bipush 1
   // 0e5c: if_icmpne 0e6b
   // 0e5f: aload 20
   // 0e61: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0e64: ifne 0e6b
   // 0e67: bipush 1
   // 0e68: goto 0e6c
   // 0e6b: bipush 0
   // 0e6c: aconst_null
   // 0e6d: bipush 8
   // 0e6f: aconst_null
   // 0e70: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0e73: aload 21
   // 0e75: ldc_w 49443
   // 0e78: lconst_0
   // 0e79: aload 22
   // 0e7b: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$10 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0e80: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0e83: pop2
   // 0e84: aload 21
   // 0e86: ldc_w 49443
   // 0e89: lconst_0
   // 0e8a: aload 22
   // 0e8c: invokedynamic invoke (Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$11 (Lkotlin/jvm/internal/Ref$IntRef;)J, ()Ljava/lang/Long; ]
   // 0e91: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0e94: pop2
   // 0e95: aload 0
   // 0e96: ldc_w "three errors raise the fatal flag (the feature stops itself); the log has one line"
   // 0e99: aload 20
   // 0e9b: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0e9e: bipush 1
   // 0e9f: if_icmplt 0eb8
   // 0ea2: aload 21
   // 0ea4: invokevirtual com/auralys/desktop/SubclassCore.getErrors ()I
   // 0ea7: bipush 3
   // 0ea8: if_icmpne 0eb8
   // 0eab: aload 19
   // 0ead: invokevirtual java/util/ArrayList.size ()I
   // 0eb0: bipush 1
   // 0eb1: if_icmpne 0eb8
   // 0eb4: bipush 1
   // 0eb5: goto 0eb9
   // 0eb8: bipush 0
   // 0eb9: aload 21
   // 0ebb: invokevirtual com/auralys/desktop/SubclassCore.getErrors ()I
   // 0ebe: aload 20
   // 0ec0: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0ec3: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "errors=\u0001 fatal=\u0001" ]
   // 0ec8: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 0ecb: aload 0
   // 0ecc: ldc_w "an original procedure that throws gives 0 and nothing escapes"
   // 0ecf: aload 21
   // 0ed1: bipush 1
   // 0ed2: lconst_0
   // 0ed3: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$12 ()J, ()Ljava/lang/Long; ]
   // 0ed8: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0edb: lconst_0
   // 0edc: lcmp
   // 0edd: ifne 0ee4
   // 0ee0: bipush 1
   // 0ee1: goto 0ee5
   // 0ee4: bipush 0
   // 0ee5: aconst_null
   // 0ee6: bipush 8
   // 0ee8: aconst_null
   // 0ee9: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0eec: new com/auralys/desktop/SubclassCore
   // 0eef: dup
   // 0ef0: aload 18
   // 0ef2: checkcast com/auralys/desktop/SubclassListener
   // 0ef5: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$13 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 0efa: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$14 ()Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 0eff: invokespecial com/auralys/desktop/SubclassCore.<init> (Lcom/auralys/desktop/SubclassListener;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
   // 0f02: astore 24
   // 0f04: aload 0
   // 0f05: ldc_w "while no TaskbarButtonCreated message is registered (id 0), message 0 is not mistaken for it"
   // 0f08: astore 25
   // 0f0a: astore 26
   // 0f0c: bipush 0
   // 0f0d: istore 27
   // 0f0f: aload 16
   // 0f11: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0f14: istore 28
   // 0f16: aload 24
   // 0f18: bipush 0
   // 0f19: lconst_0
   // 0f1a: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$11$15$0 ()J, ()Ljava/lang/Long; ]
   // 0f1f: invokevirtual com/auralys/desktop/SubclassCore.process (IJLkotlin/jvm/functions/Function0;)J
   // 0f22: pop2
   // 0f23: aload 16
   // 0f25: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 0f28: iload 28
   // 0f2a: if_icmpne 0f31
   // 0f2d: bipush 1
   // 0f2e: goto 0f32
   // 0f31: bipush 0
   // 0f32: istore 32
   // 0f34: aload 26
   // 0f36: aload 25
   // 0f38: iload 32
   // 0f3a: nop
   // 0f3b: aconst_null
   // 0f3c: bipush 8
   // 0f3e: aconst_null
   // 0f3f: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0f42: nop
   // 0f43: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0f46: pop
   // 0f47: aload 1
   // 0f48: ldc_w "taskbar thumbnail buttons: crash guard"
   // 0f4b: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 0f50: pop
   // 0f51: bipush 0
   // 0f52: istore 14
   // 0f54: new java/io/File
   // 0f57: dup
   // 0f58: aload 2
   // 0f59: ldc_w "guard1"
   // 0f5c: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 0f5f: astore 15
   // 0f61: aload 15
   // 0f63: astore 16
   // 0f65: bipush 0
   // 0f66: istore 17
   // 0f68: aload 16
   // 0f6a: invokevirtual java/io/File.mkdirs ()Z
   // 0f6d: pop
   // 0f6e: aload 15
   // 0f70: astore 18
   // 0f72: new java/util/ArrayList
   // 0f75: dup
   // 0f76: invokespecial java/util/ArrayList.<init> ()V
   // 0f79: astore 15
   // 0f7b: new com/auralys/desktop/ThumbGuard
   // 0f7e: dup
   // 0f7f: aload 18
   // 0f81: aload 15
   // 0f83: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$12$1 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 0f88: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 0f8b: astore 16
   // 0f8d: aload 0
   // 0f8e: ldc_w "a clean start: GO"
   // 0f91: aload 16
   // 0f93: invokevirtual com/auralys/desktop/ThumbGuard.begin ()Lcom/auralys/desktop/ThumbGuard$Start;
   // 0f96: getstatic com/auralys/desktop/ThumbGuard$Start.GO Lcom/auralys/desktop/ThumbGuard$Start;
   // 0f99: if_acmpne 0fa8
   // 0f9c: aload 16
   // 0f9e: invokevirtual com/auralys/desktop/ThumbGuard.isOff ()Z
   // 0fa1: ifne 0fa8
   // 0fa4: bipush 1
   // 0fa5: goto 0fa9
   // 0fa8: bipush 0
   // 0fa9: aconst_null
   // 0faa: bipush 8
   // 0fac: aconst_null
   // 0fad: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0fb0: aload 0
   // 0fb1: ldc_w "enter() writes the marker file before native code"
   // 0fb4: aload 16
   // 0fb6: invokevirtual com/auralys/desktop/ThumbGuard.enter ()Z
   // 0fb9: ifeq 0fd2
   // 0fbc: new java/io/File
   // 0fbf: dup
   // 0fc0: aload 18
   // 0fc2: ldc_w "thumbbar.start"
   // 0fc5: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 0fc8: invokevirtual java/io/File.exists ()Z
   // 0fcb: ifeq 0fd2
   // 0fce: bipush 1
   // 0fcf: goto 0fd3
   // 0fd2: bipush 0
   // 0fd3: aconst_null
   // 0fd4: bipush 8
   // 0fd6: aconst_null
   // 0fd7: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0fda: aload 16
   // 0fdc: invokevirtual com/auralys/desktop/ThumbGuard.leave ()V
   // 0fdf: aload 0
   // 0fe0: ldc_w "leave() removes it"
   // 0fe3: new java/io/File
   // 0fe6: dup
   // 0fe7: aload 18
   // 0fe9: ldc_w "thumbbar.start"
   // 0fec: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 0fef: invokevirtual java/io/File.exists ()Z
   // 0ff2: ifne 0ff9
   // 0ff5: bipush 1
   // 0ff6: goto 0ffa
   // 0ff9: bipush 0
   // 0ffa: aconst_null
   // 0ffb: bipush 8
   // 0ffd: aconst_null
   // 0ffe: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1001: aload 16
   // 1003: invokevirtual com/auralys/desktop/ThumbGuard.enter ()Z
   // 1006: pop
   // 1007: new com/auralys/desktop/ThumbGuard
   // 100a: dup
   // 100b: aload 18
   // 100d: aload 15
   // 100f: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$12$2 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1014: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 1017: astore 17
   // 1019: aload 0
   // 101a: ldc_w "a marker found at the next start = the last run died inside: DIED, the feature is off for good, the marker is gone"
   // 101d: aload 17
   // 101f: invokevirtual com/auralys/desktop/ThumbGuard.begin ()Lcom/auralys/desktop/ThumbGuard$Start;
   // 1022: getstatic com/auralys/desktop/ThumbGuard$Start.DIED Lcom/auralys/desktop/ThumbGuard$Start;
   // 1025: if_acmpne 10c9
   // 1028: aload 17
   // 102a: invokevirtual com/auralys/desktop/ThumbGuard.isOff ()Z
   // 102d: ifeq 10c9
   // 1030: new java/io/File
   // 1033: dup
   // 1034: aload 18
   // 1036: ldc_w "thumbbar.off"
   // 1039: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 103c: invokevirtual java/io/File.exists ()Z
   // 103f: ifeq 10c9
   // 1042: new java/io/File
   // 1045: dup
   // 1046: aload 18
   // 1048: ldc_w "thumbbar.start"
   // 104b: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 104e: invokevirtual java/io/File.exists ()Z
   // 1051: ifne 10c9
   // 1054: aload 15
   // 1056: checkcast java/lang/Iterable
   // 1059: astore 19
   // 105b: astore 20
   // 105d: astore 21
   // 105f: bipush 0
   // 1060: istore 22
   // 1062: aload 19
   // 1064: instanceof java/util/Collection
   // 1067: ifeq 107b
   // 106a: aload 19
   // 106c: checkcast java/util/Collection
   // 106f: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1074: ifeq 107b
   // 1077: bipush 0
   // 1078: goto 10ba
   // 107b: aload 19
   // 107d: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1082: astore 23
   // 1084: aload 23
   // 1086: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 108b: ifeq 10b9
   // 108e: aload 23
   // 1090: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1095: astore 24
   // 1097: aload 24
   // 1099: checkcast java/lang/String
   // 109c: astore 25
   // 109e: bipush 0
   // 109f: istore 26
   // 10a1: aload 25
   // 10a3: checkcast java/lang/CharSequence
   // 10a6: ldc_w "died"
   // 10a9: checkcast java/lang/CharSequence
   // 10ac: bipush 0
   // 10ad: bipush 2
   // 10ae: aconst_null
   // 10af: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 10b2: ifeq 1084
   // 10b5: bipush 1
   // 10b6: goto 10ba
   // 10b9: bipush 0
   // 10ba: istore 27
   // 10bc: aload 21
   // 10be: aload 20
   // 10c0: iload 27
   // 10c2: ifeq 10c9
   // 10c5: bipush 1
   // 10c6: goto 10ca
   // 10c9: bipush 0
   // 10ca: aconst_null
   // 10cb: bipush 8
   // 10cd: aconst_null
   // 10ce: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 10d1: aload 0
   // 10d2: ldc_w "and from then on every start says OFF"
   // 10d5: new com/auralys/desktop/ThumbGuard
   // 10d8: dup
   // 10d9: aload 18
   // 10db: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$12$4 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 10e0: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 10e3: invokevirtual com/auralys/desktop/ThumbGuard.begin ()Lcom/auralys/desktop/ThumbGuard$Start;
   // 10e6: getstatic com/auralys/desktop/ThumbGuard$Start.OFF Lcom/auralys/desktop/ThumbGuard$Start;
   // 10e9: if_acmpne 10f0
   // 10ec: bipush 1
   // 10ed: goto 10f1
   // 10f0: bipush 0
   // 10f1: aconst_null
   // 10f2: bipush 8
   // 10f4: aconst_null
   // 10f5: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 10f8: aload 17
   // 10fa: invokevirtual com/auralys/desktop/ThumbGuard.clearOff ()V
   // 10fd: aload 0
   // 10fe: ldc_w "'Coba lagi' (clearOff) allows a new try"
   // 1101: new com/auralys/desktop/ThumbGuard
   // 1104: dup
   // 1105: aload 18
   // 1107: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$12$5 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 110c: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 110f: invokevirtual com/auralys/desktop/ThumbGuard.begin ()Lcom/auralys/desktop/ThumbGuard$Start;
   // 1112: getstatic com/auralys/desktop/ThumbGuard$Start.GO Lcom/auralys/desktop/ThumbGuard$Start;
   // 1115: if_acmpne 111c
   // 1118: bipush 1
   // 1119: goto 111d
   // 111c: bipush 0
   // 111d: aconst_null
   // 111e: bipush 8
   // 1120: aconst_null
   // 1121: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1124: aload 0
   // 1125: ldc_w "a folder that cannot be written: enter() says no (so no native call is made)"
   // 1128: new com/auralys/desktop/ThumbGuard
   // 112b: dup
   // 112c: new java/io/File
   // 112f: dup
   // 1130: aload 2
   // 1131: ldc_w "does-not-exist"
   // 1134: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 1137: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$12$6 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 113c: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 113f: invokevirtual com/auralys/desktop/ThumbGuard.enter ()Z
   // 1142: ifne 1149
   // 1145: bipush 1
   // 1146: goto 114a
   // 1149: bipush 0
   // 114a: aconst_null
   // 114b: bipush 8
   // 114d: aconst_null
   // 114e: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1151: nop
   // 1152: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1155: pop
   // 1156: aload 1
   // 1157: ldc_w "taskbar thumbnail buttons: engine (fake COM, fake subclass)"
   // 115a: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 115f: pop
   // 1160: new com/auralys/desktop/ThumbState
   // 1163: dup
   // 1164: bipush 1
   // 1165: bipush 1
   // 1166: bipush 1
   // 1167: bipush 0
   // 1168: invokespecial com/auralys/desktop/ThumbState.<init> (ZZZZ)V
   // 116b: astore 14
   // 116d: bipush 0
   // 116e: istore 15
   // 1170: aload 2
   // 1171: ldc_w "eng1"
   // 1174: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$fresh (Ljava/io/File;Ljava/lang/String;)Lkotlin/Triple;
   // 1177: astore 16
   // 1179: aload 16
   // 117b: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 117e: checkcast java/io/File
   // 1181: astore 17
   // 1183: aload 16
   // 1185: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 1188: checkcast com/auralys/desktop/ThumbGuard
   // 118b: astore 18
   // 118d: aload 16
   // 118f: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
   // 1192: checkcast java/util/ArrayList
   // 1195: astore 19
   // 1197: new com/auralys/desktop/FakeCom
   // 119a: dup
   // 119b: aload 18
   // 119d: invokespecial com/auralys/desktop/FakeCom.<init> (Lcom/auralys/desktop/ThumbGuard;)V
   // 11a0: astore 20
   // 11a2: new com/auralys/desktop/FakeSubclass
   // 11a5: dup
   // 11a6: invokespecial com/auralys/desktop/FakeSubclass.<init> ()V
   // 11a9: astore 21
   // 11ab: new java/util/ArrayList
   // 11ae: dup
   // 11af: invokespecial java/util/ArrayList.<init> ()V
   // 11b2: astore 22
   // 11b4: new com/auralys/desktop/ThumbBarEngine
   // 11b7: dup
   // 11b8: aload 20
   // 11ba: checkcast com/auralys/desktop/ThumbBarCom
   // 11bd: aload 21
   // 11bf: checkcast com/auralys/desktop/WindowSubclass
   // 11c2: aload 18
   // 11c4: aload 19
   // 11c6: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$15$0 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 11cb: aload 22
   // 11cd: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$15$1 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 11d2: aconst_null
   // 11d3: bipush 32
   // 11d5: aconst_null
   // 11d6: invokespecial com/auralys/desktop/ThumbBarEngine.<init> (Lcom/auralys/desktop/ThumbBarCom;Lcom/auralys/desktop/WindowSubclass;Lcom/auralys/desktop/ThumbGuard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 11d9: astore 23
   // 11db: aload 23
   // 11dd: ldc2_w 4660
   // 11e0: aload 14
   // 11e2: invokevirtual com/auralys/desktop/ThumbBarEngine.start (JLcom/auralys/desktop/ThumbState;)V
   // 11e5: aload 0
   // 11e6: ldc_w "start: subclass installed, object created, four buttons added, phase ACTIVE, no toast"
   // 11e9: aload 23
   // 11eb: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 11ee: getstatic com/auralys/desktop/ThumbBarEngine$Phase.ACTIVE Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 11f1: if_acmpne 1240
   // 11f4: aload 21
   // 11f6: invokevirtual com/auralys/desktop/FakeSubclass.getLog ()Ljava/util/ArrayList;
   // 11f9: ldc_w "install"
   // 11fc: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
   // 11ff: ifeq 1240
   // 1202: aload 20
   // 1204: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 1207: bipush 2
   // 1208: anewarray 59
   // 120b: astore 24
   // 120d: aload 24
   // 120f: bipush 0
   // 1210: ldc_w "create"
   // 1213: aastore
   // 1214: aload 24
   // 1216: bipush 1
   // 1217: ldc_w "add"
   // 121a: aastore
   // 121b: aload 24
   // 121d: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1220: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1223: ifeq 1240
   // 1226: aload 20
   // 1228: invokevirtual com/auralys/desktop/FakeCom.getLastButtons ()Ljava/util/List;
   // 122b: invokeinterface java/util/List.size ()I 1
   // 1230: bipush 4
   // 1231: if_icmpne 1240
   // 1234: aload 22
   // 1236: invokevirtual java/util/ArrayList.isEmpty ()Z
   // 1239: ifeq 1240
   // 123c: bipush 1
   // 123d: goto 1241
   // 1240: bipush 0
   // 1241: aload 23
   // 1243: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1246: aload 20
   // 1248: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 124b: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/ThumbBarEngine$Phase;Ljava/util/ArrayList;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
   // 1250: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1253: aload 0
   // 1254: ldc_w "the marker existed during the first native calls and is gone after the buttons were added"
   // 1257: aload 20
   // 1259: invokevirtual com/auralys/desktop/FakeCom.getMarkerDuringCreate ()Z
   // 125c: ifeq 1273
   // 125f: aload 20
   // 1261: invokevirtual com/auralys/desktop/FakeCom.getMarkerDuringAdd ()Z
   // 1264: ifeq 1273
   // 1267: aload 18
   // 1269: invokevirtual com/auralys/desktop/ThumbGuard.markerPresent ()Z
   // 126c: ifne 1273
   // 126f: bipush 1
   // 1270: goto 1274
   // 1273: bipush 0
   // 1274: aconst_null
   // 1275: bipush 8
   // 1277: aconst_null
   // 1278: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 127b: aload 0
   // 127c: ldc_w "the initial buttons follow the state (pause icon while playing)"
   // 127f: aload 20
   // 1281: invokevirtual com/auralys/desktop/FakeCom.getLastButtons ()Ljava/util/List;
   // 1284: bipush 2
   // 1285: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 128a: checkcast com/auralys/desktop/ThumbButtonSpec
   // 128d: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 1290: getstatic com/auralys/desktop/ThumbIcon.PAUSE Lcom/auralys/desktop/ThumbIcon;
   // 1293: if_acmpne 129a
   // 1296: bipush 1
   // 1297: goto 129b
   // 129a: bipush 0
   // 129b: aconst_null
   // 129c: bipush 8
   // 129e: aconst_null
   // 129f: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 12a2: aload 23
   // 12a4: aload 14
   // 12a6: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 12a9: aload 0
   // 12aa: ldc_w "the same state: no call"
   // 12ad: aload 20
   // 12af: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 12b2: bipush 2
   // 12b3: anewarray 59
   // 12b6: astore 24
   // 12b8: aload 24
   // 12ba: bipush 0
   // 12bb: ldc_w "create"
   // 12be: aastore
   // 12bf: aload 24
   // 12c1: bipush 1
   // 12c2: ldc_w "add"
   // 12c5: aastore
   // 12c6: aload 24
   // 12c8: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 12cb: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 12ce: aconst_null
   // 12cf: bipush 8
   // 12d1: aconst_null
   // 12d2: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 12d5: aload 23
   // 12d7: aload 14
   // 12d9: bipush 0
   // 12da: bipush 0
   // 12db: bipush 0
   // 12dc: bipush 0
   // 12dd: bipush 11
   // 12df: aconst_null
   // 12e0: invokestatic com/auralys/desktop/ThumbState.copy$default (Lcom/auralys/desktop/ThumbState;ZZZZILjava/lang/Object;)Lcom/auralys/desktop/ThumbState;
   // 12e3: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 12e6: aload 0
   // 12e7: ldc_w "pause: one update, icon becomes play, marker around it"
   // 12ea: aload 20
   // 12ec: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 12ef: checkcast java/util/List
   // 12f2: invokestatic kotlin/collections/CollectionsKt.last (Ljava/util/List;)Ljava/lang/Object;
   // 12f5: ldc_w "update"
   // 12f8: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 12fb: ifeq 1329
   // 12fe: aload 20
   // 1300: invokevirtual com/auralys/desktop/FakeCom.getLastButtons ()Ljava/util/List;
   // 1303: bipush 2
   // 1304: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1309: checkcast com/auralys/desktop/ThumbButtonSpec
   // 130c: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 130f: getstatic com/auralys/desktop/ThumbIcon.PLAY Lcom/auralys/desktop/ThumbIcon;
   // 1312: if_acmpne 1329
   // 1315: aload 20
   // 1317: invokevirtual com/auralys/desktop/FakeCom.getMarkerDuringUpdate ()Z
   // 131a: ifeq 1329
   // 131d: aload 18
   // 131f: invokevirtual com/auralys/desktop/ThumbGuard.markerPresent ()Z
   // 1322: ifne 1329
   // 1325: bipush 1
   // 1326: goto 132a
   // 1329: bipush 0
   // 132a: aconst_null
   // 132b: bipush 8
   // 132d: aconst_null
   // 132e: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1331: aload 23
   // 1333: aload 14
   // 1335: bipush 0
   // 1336: bipush 0
   // 1337: bipush 0
   // 1338: bipush 1
   // 1339: bipush 3
   // 133a: aconst_null
   // 133b: invokestatic com/auralys/desktop/ThumbState.copy$default (Lcom/auralys/desktop/ThumbState;ZZZZILjava/lang/Object;)Lcom/auralys/desktop/ThumbState;
   // 133e: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 1341: aload 0
   // 1342: ldc_w "liked: filled heart"
   // 1345: aload 20
   // 1347: invokevirtual com/auralys/desktop/FakeCom.getLastButtons ()Ljava/util/List;
   // 134a: bipush 0
   // 134b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 1350: checkcast com/auralys/desktop/ThumbButtonSpec
   // 1353: invokevirtual com/auralys/desktop/ThumbButtonSpec.getIcon ()Lcom/auralys/desktop/ThumbIcon;
   // 1356: getstatic com/auralys/desktop/ThumbIcon.HEART_FILLED Lcom/auralys/desktop/ThumbIcon;
   // 1359: if_acmpne 1360
   // 135c: bipush 1
   // 135d: goto 1361
   // 1360: bipush 0
   // 1361: aconst_null
   // 1362: bipush 8
   // 1364: aconst_null
   // 1365: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1368: aload 23
   // 136a: aload 14
   // 136c: bipush 0
   // 136d: bipush 0
   // 136e: bipush 0
   // 136f: bipush 0
   // 1370: bipush 14
   // 1372: aconst_null
   // 1373: invokestatic com/auralys/desktop/ThumbState.copy$default (Lcom/auralys/desktop/ThumbState;ZZZZILjava/lang/Object;)Lcom/auralys/desktop/ThumbState;
   // 1376: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 1379: aload 0
   // 137a: ldc_w "setting switched off: buttons hidden and the subclass disabled"
   // 137d: aload 20
   // 137f: invokevirtual com/auralys/desktop/FakeCom.getLastButtons ()Ljava/util/List;
   // 1382: checkcast java/lang/Iterable
   // 1385: astore 24
   // 1387: astore 25
   // 1389: astore 26
   // 138b: bipush 0
   // 138c: istore 27
   // 138e: aload 24
   // 1390: instanceof java/util/Collection
   // 1393: ifeq 13a7
   // 1396: aload 24
   // 1398: checkcast java/util/Collection
   // 139b: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 13a0: ifeq 13a7
   // 13a3: bipush 1
   // 13a4: goto 13da
   // 13a7: aload 24
   // 13a9: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 13ae: astore 28
   // 13b0: aload 28
   // 13b2: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 13b7: ifeq 13d9
   // 13ba: aload 28
   // 13bc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 13c1: astore 29
   // 13c3: aload 29
   // 13c5: checkcast com/auralys/desktop/ThumbButtonSpec
   // 13c8: astore 30
   // 13ca: bipush 0
   // 13cb: istore 31
   // 13cd: aload 30
   // 13cf: invokevirtual com/auralys/desktop/ThumbButtonSpec.getHidden ()Z
   // 13d2: ifne 13b0
   // 13d5: bipush 0
   // 13d6: goto 13da
   // 13d9: bipush 1
   // 13da: istore 32
   // 13dc: aload 26
   // 13de: aload 25
   // 13e0: iload 32
   // 13e2: ifeq 13f1
   // 13e5: aload 21
   // 13e7: invokevirtual com/auralys/desktop/FakeSubclass.isOn ()Z
   // 13ea: ifne 13f1
   // 13ed: bipush 1
   // 13ee: goto 13f2
   // 13f1: bipush 0
   // 13f2: aconst_null
   // 13f3: bipush 8
   // 13f5: aconst_null
   // 13f6: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 13f9: aload 20
   // 13fb: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 13fe: invokevirtual java/util/ArrayList.size ()I
   // 1401: istore 24
   // 1403: aload 23
   // 1405: invokevirtual com/auralys/desktop/ThumbBarEngine.onTaskbarButtonCreated ()V
   // 1408: aload 0
   // 1409: ldc_w "the taskbar button is recreated while the feature is off: no native call yet"
   // 140c: aload 20
   // 140e: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 1411: invokevirtual java/util/ArrayList.size ()I
   // 1414: iload 24
   // 1416: if_icmpne 141d
   // 1419: bipush 1
   // 141a: goto 141e
   // 141d: bipush 0
   // 141e: aconst_null
   // 141f: bipush 8
   // 1421: aconst_null
   // 1422: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1425: aload 23
   // 1427: aload 14
   // 1429: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 142c: aload 0
   // 142d: ldc_w "switched on again: the buttons are added anew, the subclass enabled"
   // 1430: aload 20
   // 1432: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 1435: checkcast java/util/List
   // 1438: bipush 3
   // 1439: invokestatic kotlin/collections/CollectionsKt.takeLast (Ljava/util/List;I)Ljava/util/List;
   // 143c: bipush 3
   // 143d: anewarray 59
   // 1440: astore 27
   // 1442: aload 27
   // 1444: bipush 0
   // 1445: ldc_w "release"
   // 1448: aastore
   // 1449: aload 27
   // 144b: bipush 1
   // 144c: ldc_w "create"
   // 144f: aastore
   // 1450: aload 27
   // 1452: bipush 2
   // 1453: ldc_w "add"
   // 1456: aastore
   // 1457: aload 27
   // 1459: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 145c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 145f: ifeq 14d6
   // 1462: aload 21
   // 1464: invokevirtual com/auralys/desktop/FakeSubclass.isOn ()Z
   // 1467: ifeq 14d6
   // 146a: aload 20
   // 146c: invokevirtual com/auralys/desktop/FakeCom.getLastButtons ()Ljava/util/List;
   // 146f: checkcast java/lang/Iterable
   // 1472: astore 27
   // 1474: astore 25
   // 1476: astore 26
   // 1478: bipush 0
   // 1479: istore 28
   // 147b: aload 27
   // 147d: instanceof java/util/Collection
   // 1480: ifeq 1494
   // 1483: aload 27
   // 1485: checkcast java/util/Collection
   // 1488: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 148d: ifeq 1494
   // 1490: bipush 1
   // 1491: goto 14c7
   // 1494: aload 27
   // 1496: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 149b: astore 29
   // 149d: aload 29
   // 149f: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 14a4: ifeq 14c6
   // 14a7: aload 29
   // 14a9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 14ae: astore 30
   // 14b0: aload 30
   // 14b2: checkcast com/auralys/desktop/ThumbButtonSpec
   // 14b5: astore 31
   // 14b7: bipush 0
   // 14b8: istore 33
   // 14ba: aload 31
   // 14bc: invokevirtual com/auralys/desktop/ThumbButtonSpec.getHidden ()Z
   // 14bf: ifeq 149d
   // 14c2: bipush 0
   // 14c3: goto 14c7
   // 14c6: bipush 1
   // 14c7: istore 32
   // 14c9: aload 26
   // 14cb: aload 25
   // 14cd: iload 32
   // 14cf: ifeq 14d6
   // 14d2: bipush 1
   // 14d3: goto 14d7
   // 14d6: bipush 0
   // 14d7: aconst_null
   // 14d8: bipush 8
   // 14da: aconst_null
   // 14db: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 14de: aload 23
   // 14e0: invokevirtual com/auralys/desktop/ThumbBarEngine.onTaskbarButtonCreated ()V
   // 14e3: aload 0
   // 14e4: ldc_w "Explorer restarted / window back from the tray (TaskbarButtonCreated): the object is created again and the buttons re-added"
   // 14e7: aload 20
   // 14e9: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 14ec: checkcast java/util/List
   // 14ef: bipush 3
   // 14f0: invokestatic kotlin/collections/CollectionsKt.takeLast (Ljava/util/List;I)Ljava/util/List;
   // 14f3: bipush 3
   // 14f4: anewarray 59
   // 14f7: astore 27
   // 14f9: aload 27
   // 14fb: bipush 0
   // 14fc: ldc_w "release"
   // 14ff: aastore
   // 1500: aload 27
   // 1502: bipush 1
   // 1503: ldc_w "create"
   // 1506: aastore
   // 1507: aload 27
   // 1509: bipush 2
   // 150a: ldc_w "add"
   // 150d: aastore
   // 150e: aload 27
   // 1510: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1513: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1516: ifeq 1528
   // 1519: aload 23
   // 151b: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 151e: getstatic com/auralys/desktop/ThumbBarEngine$Phase.ACTIVE Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1521: if_acmpne 1528
   // 1524: bipush 1
   // 1525: goto 1529
   // 1528: bipush 0
   // 1529: aconst_null
   // 152a: bipush 8
   // 152c: aconst_null
   // 152d: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1530: aload 23
   // 1532: invokevirtual com/auralys/desktop/ThumbBarEngine.stop ()V
   // 1535: aload 0
   // 1536: ldc_w "stop() (exit): the original procedure comes back, everything is released"
   // 1539: aload 21
   // 153b: invokevirtual com/auralys/desktop/FakeSubclass.getLog ()Ljava/util/ArrayList;
   // 153e: ldc_w "uninstall"
   // 1541: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
   // 1544: ifeq 156a
   // 1547: aload 20
   // 1549: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 154c: checkcast java/util/List
   // 154f: invokestatic kotlin/collections/CollectionsKt.last (Ljava/util/List;)Ljava/lang/Object;
   // 1552: ldc_w "dispose"
   // 1555: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1558: ifeq 156a
   // 155b: aload 23
   // 155d: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1560: getstatic com/auralys/desktop/ThumbBarEngine$Phase.STOPPED Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1563: if_acmpne 156a
   // 1566: bipush 1
   // 1567: goto 156b
   // 156a: bipush 0
   // 156b: aconst_null
   // 156c: bipush 8
   // 156e: aconst_null
   // 156f: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1572: aload 20
   // 1574: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 1577: invokevirtual java/util/ArrayList.size ()I
   // 157a: istore 27
   // 157c: aload 23
   // 157e: aload 14
   // 1580: bipush 0
   // 1581: bipush 0
   // 1582: bipush 0
   // 1583: bipush 0
   // 1584: bipush 11
   // 1586: aconst_null
   // 1587: invokestatic com/auralys/desktop/ThumbState.copy$default (Lcom/auralys/desktop/ThumbState;ZZZZILjava/lang/Object;)Lcom/auralys/desktop/ThumbState;
   // 158a: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 158d: aload 23
   // 158f: invokevirtual com/auralys/desktop/ThumbBarEngine.onTaskbarButtonCreated ()V
   // 1592: aload 0
   // 1593: ldc_w "after the stop nothing is called any more"
   // 1596: aload 20
   // 1598: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 159b: invokevirtual java/util/ArrayList.size ()I
   // 159e: iload 27
   // 15a0: if_icmpne 15a7
   // 15a3: bipush 1
   // 15a4: goto 15a8
   // 15a7: bipush 0
   // 15a8: aconst_null
   // 15a9: bipush 8
   // 15ab: aconst_null
   // 15ac: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 15af: aload 0
   // 15b0: ldc_w "no log line for a normal run"
   // 15b3: aload 19
   // 15b5: checkcast java/lang/Iterable
   // 15b8: astore 28
   // 15ba: astore 25
   // 15bc: astore 26
   // 15be: bipush 0
   // 15bf: istore 29
   // 15c1: aload 28
   // 15c3: instanceof java/util/Collection
   // 15c6: ifeq 15da
   // 15c9: aload 28
   // 15cb: checkcast java/util/Collection
   // 15ce: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 15d3: ifeq 15da
   // 15d6: bipush 1
   // 15d7: goto 1619
   // 15da: aload 28
   // 15dc: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 15e1: astore 30
   // 15e3: aload 30
   // 15e5: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 15ea: ifeq 1618
   // 15ed: aload 30
   // 15ef: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 15f4: astore 31
   // 15f6: aload 31
   // 15f8: checkcast java/lang/String
   // 15fb: astore 33
   // 15fd: bipush 0
   // 15fe: istore 34
   // 1600: aload 33
   // 1602: checkcast java/lang/CharSequence
   // 1605: ldc_w "stopped for this session"
   // 1608: checkcast java/lang/CharSequence
   // 160b: bipush 0
   // 160c: bipush 2
   // 160d: aconst_null
   // 160e: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 1611: ifeq 15e3
   // 1614: bipush 0
   // 1615: goto 1619
   // 1618: bipush 1
   // 1619: istore 32
   // 161b: aload 26
   // 161d: aload 25
   // 161f: iload 32
   // 1621: aconst_null
   // 1622: bipush 8
   // 1624: aconst_null
   // 1625: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1628: aload 0
   // 1629: ldc_w "the data folder holds no marker and no off file after a clean run"
   // 162c: new java/io/File
   // 162f: dup
   // 1630: aload 17
   // 1632: ldc_w "thumbbar.start"
   // 1635: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 1638: invokevirtual java/io/File.exists ()Z
   // 163b: ifne 1654
   // 163e: new java/io/File
   // 1641: dup
   // 1642: aload 17
   // 1644: ldc_w "thumbbar.off"
   // 1647: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 164a: invokevirtual java/io/File.exists ()Z
   // 164d: ifne 1654
   // 1650: bipush 1
   // 1651: goto 1655
   // 1654: bipush 0
   // 1655: aconst_null
   // 1656: bipush 8
   // 1658: aconst_null
   // 1659: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 165c: nop
   // 165d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1660: pop
   // 1661: aload 14
   // 1663: aload 2
   // 1664: aload 0
   // 1665: ldc_w "create fails"
   // 1668: invokedynamic invoke ()Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$21 (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit;, (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit; ]
   // 166d: bipush 0
   // 166e: ldc_w "0x80004005"
   // 1671: bipush 32
   // 1673: aconst_null
   // 1674: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$failCase$default (Lcom/auralys/desktop/ThumbState;Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1677: aload 14
   // 1679: aload 2
   // 167a: aload 0
   // 167b: ldc_w "add fails"
   // 167e: invokedynamic invoke ()Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$22 (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit;, (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit; ]
   // 1683: bipush 0
   // 1684: ldc_w "0x80070057"
   // 1687: bipush 32
   // 1689: aconst_null
   // 168a: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$failCase$default (Lcom/auralys/desktop/ThumbState;Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLjava/lang/String;ILjava/lang/Object;)V
   // 168d: aload 14
   // 168f: aload 2
   // 1690: aload 0
   // 1691: ldc_w "add throws"
   // 1694: invokedynamic invoke ()Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$23 (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit;, (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit; ]
   // 1699: bipush 0
   // 169a: ldc_w "boom"
   // 169d: bipush 32
   // 169f: aconst_null
   // 16a0: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$failCase$default (Lcom/auralys/desktop/ThumbState;Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLjava/lang/String;ILjava/lang/Object;)V
   // 16a3: aload 14
   // 16a5: aload 2
   // 16a6: aload 0
   // 16a7: ldc_w "subclass fails"
   // 16aa: invokedynamic invoke ()Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$24 (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit;, (Lcom/auralys/desktop/FakeCom;Lcom/auralys/desktop/FakeSubclass;)Lkotlin/Unit; ]
   // 16af: bipush 0
   // 16b0: ldc_w "window procedure"
   // 16b3: bipush 32
   // 16b5: aconst_null
   // 16b6: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$failCase$default (Lcom/auralys/desktop/ThumbState;Ljava/io/File;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLjava/lang/String;ILjava/lang/Object;)V
   // 16b9: bipush 0
   // 16ba: istore 15
   // 16bc: aload 2
   // 16bd: ldc_w "eng-update-fails"
   // 16c0: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$fresh (Ljava/io/File;Ljava/lang/String;)Lkotlin/Triple;
   // 16c3: astore 16
   // 16c5: aload 16
   // 16c7: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 16ca: checkcast com/auralys/desktop/ThumbGuard
   // 16cd: astore 17
   // 16cf: aload 16
   // 16d1: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
   // 16d4: checkcast java/util/ArrayList
   // 16d7: astore 18
   // 16d9: new com/auralys/desktop/FakeCom
   // 16dc: dup
   // 16dd: aload 17
   // 16df: invokespecial com/auralys/desktop/FakeCom.<init> (Lcom/auralys/desktop/ThumbGuard;)V
   // 16e2: astore 19
   // 16e4: new com/auralys/desktop/ThumbBarEngine
   // 16e7: dup
   // 16e8: aload 19
   // 16ea: checkcast com/auralys/desktop/ThumbBarCom
   // 16ed: new com/auralys/desktop/FakeSubclass
   // 16f0: dup
   // 16f1: invokespecial com/auralys/desktop/FakeSubclass.<init> ()V
   // 16f4: checkcast com/auralys/desktop/WindowSubclass
   // 16f7: aload 17
   // 16f9: aload 18
   // 16fb: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$25$0 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1700: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$25$1 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1705: aconst_null
   // 1706: bipush 32
   // 1708: aconst_null
   // 1709: invokespecial com/auralys/desktop/ThumbBarEngine.<init> (Lcom/auralys/desktop/ThumbBarCom;Lcom/auralys/desktop/WindowSubclass;Lcom/auralys/desktop/ThumbGuard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 170c: astore 20
   // 170e: aload 20
   // 1710: lconst_1
   // 1711: aload 14
   // 1713: invokevirtual com/auralys/desktop/ThumbBarEngine.start (JLcom/auralys/desktop/ThumbState;)V
   // 1716: aload 19
   // 1718: ldc_w -2147024882
   // 171b: invokevirtual com/auralys/desktop/FakeCom.setUpdateHr (I)V
   // 171e: aload 20
   // 1720: aload 14
   // 1722: bipush 0
   // 1723: bipush 0
   // 1724: bipush 0
   // 1725: bipush 0
   // 1726: bipush 11
   // 1728: aconst_null
   // 1729: invokestatic com/auralys/desktop/ThumbState.copy$default (Lcom/auralys/desktop/ThumbState;ZZZZILjava/lang/Object;)Lcom/auralys/desktop/ThumbState;
   // 172c: invokevirtual com/auralys/desktop/ThumbBarEngine.update (Lcom/auralys/desktop/ThumbState;)V
   // 172f: aload 0
   // 1730: ldc_w "a failing update stops the feature, logs once, removes the marker"
   // 1733: aload 20
   // 1735: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1738: getstatic com/auralys/desktop/ThumbBarEngine$Phase.STOPPED Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 173b: if_acmpne 17ca
   // 173e: aload 18
   // 1740: checkcast java/lang/Iterable
   // 1743: astore 21
   // 1745: astore 22
   // 1747: astore 23
   // 1749: bipush 0
   // 174a: istore 24
   // 174c: aload 21
   // 174e: instanceof java/util/Collection
   // 1751: ifeq 1765
   // 1754: aload 21
   // 1756: checkcast java/util/Collection
   // 1759: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 175e: ifeq 1765
   // 1761: bipush 0
   // 1762: goto 17b2
   // 1765: bipush 0
   // 1766: istore 25
   // 1768: aload 21
   // 176a: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 176f: astore 26
   // 1771: aload 26
   // 1773: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1778: ifeq 17b0
   // 177b: aload 26
   // 177d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1782: astore 27
   // 1784: aload 27
   // 1786: checkcast java/lang/String
   // 1789: astore 28
   // 178b: bipush 0
   // 178c: istore 29
   // 178e: aload 28
   // 1790: checkcast java/lang/CharSequence
   // 1793: ldc_w "stopped for this session"
   // 1796: checkcast java/lang/CharSequence
   // 1799: bipush 0
   // 179a: bipush 2
   // 179b: aconst_null
   // 179c: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 179f: ifeq 1771
   // 17a2: iinc 25 1
   // 17a5: iload 25
   // 17a7: ifge 1771
   // 17aa: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 17ad: goto 1771
   // 17b0: iload 25
   // 17b2: istore 30
   // 17b4: aload 23
   // 17b6: aload 22
   // 17b8: iload 30
   // 17ba: bipush 1
   // 17bb: if_icmpne 17ca
   // 17be: aload 17
   // 17c0: invokevirtual com/auralys/desktop/ThumbGuard.markerPresent ()Z
   // 17c3: ifne 17ca
   // 17c6: bipush 1
   // 17c7: goto 17cb
   // 17ca: bipush 0
   // 17cb: aconst_null
   // 17cc: bipush 8
   // 17ce: aconst_null
   // 17cf: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 17d2: nop
   // 17d3: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 17d6: pop
   // 17d7: bipush 0
   // 17d8: istore 15
   // 17da: new java/io/File
   // 17dd: dup
   // 17de: aload 2
   // 17df: ldc_w "eng-nomarker"
   // 17e2: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 17e5: astore 16
   // 17e7: aload 16
   // 17e9: astore 17
   // 17eb: bipush 0
   // 17ec: istore 18
   // 17ee: aload 17
   // 17f0: invokestatic kotlin/io/FilesKt.deleteRecursively (Ljava/io/File;)Z
   // 17f3: pop
   // 17f4: aload 16
   // 17f6: astore 19
   // 17f8: new java/util/ArrayList
   // 17fb: dup
   // 17fc: invokespecial java/util/ArrayList.<init> ()V
   // 17ff: astore 16
   // 1801: new com/auralys/desktop/ThumbGuard
   // 1804: dup
   // 1805: aload 19
   // 1807: aload 16
   // 1809: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$26$1 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 180e: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 1811: astore 17
   // 1813: new com/auralys/desktop/FakeCom
   // 1816: dup
   // 1817: aload 17
   // 1819: invokespecial com/auralys/desktop/FakeCom.<init> (Lcom/auralys/desktop/ThumbGuard;)V
   // 181c: astore 18
   // 181e: new com/auralys/desktop/FakeSubclass
   // 1821: dup
   // 1822: invokespecial com/auralys/desktop/FakeSubclass.<init> ()V
   // 1825: astore 20
   // 1827: new com/auralys/desktop/ThumbBarEngine
   // 182a: dup
   // 182b: aload 18
   // 182d: checkcast com/auralys/desktop/ThumbBarCom
   // 1830: aload 20
   // 1832: checkcast com/auralys/desktop/WindowSubclass
   // 1835: aload 17
   // 1837: aload 16
   // 1839: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$26$2 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 183e: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$26$3 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1843: aconst_null
   // 1844: bipush 32
   // 1846: aconst_null
   // 1847: invokespecial com/auralys/desktop/ThumbBarEngine.<init> (Lcom/auralys/desktop/ThumbBarCom;Lcom/auralys/desktop/WindowSubclass;Lcom/auralys/desktop/ThumbGuard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 184a: astore 21
   // 184c: aload 21
   // 184e: lconst_1
   // 184f: aload 14
   // 1851: invokevirtual com/auralys/desktop/ThumbBarEngine.start (JLcom/auralys/desktop/ThumbState;)V
   // 1854: aload 0
   // 1855: ldc_w "when the guard marker cannot be written no native call is made at all"
   // 1858: aload 21
   // 185a: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 185d: getstatic com/auralys/desktop/ThumbBarEngine$Phase.STOPPED Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1860: if_acmpne 18f3
   // 1863: aload 18
   // 1865: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 1868: checkcast java/lang/Iterable
   // 186b: astore 22
   // 186d: astore 23
   // 186f: astore 24
   // 1871: bipush 0
   // 1872: istore 25
   // 1874: aload 22
   // 1876: instanceof java/util/Collection
   // 1879: ifeq 188d
   // 187c: aload 22
   // 187e: checkcast java/util/Collection
   // 1881: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1886: ifeq 188d
   // 1889: bipush 1
   // 188a: goto 18d6
   // 188d: aload 22
   // 188f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1894: astore 26
   // 1896: aload 26
   // 1898: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 189d: ifeq 18d5
   // 18a0: aload 26
   // 18a2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 18a7: astore 27
   // 18a9: aload 27
   // 18ab: checkcast java/lang/String
   // 18ae: astore 28
   // 18b0: bipush 0
   // 18b1: istore 29
   // 18b3: aload 28
   // 18b5: ldc_w "create"
   // 18b8: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 18bb: ifne 18c9
   // 18be: aload 28
   // 18c0: ldc_w "add"
   // 18c3: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 18c6: ifeq 18cd
   // 18c9: bipush 1
   // 18ca: goto 18ce
   // 18cd: bipush 0
   // 18ce: ifeq 1896
   // 18d1: bipush 0
   // 18d2: goto 18d6
   // 18d5: bipush 1
   // 18d6: istore 30
   // 18d8: aload 24
   // 18da: aload 23
   // 18dc: iload 30
   // 18de: ifeq 18f3
   // 18e1: aload 20
   // 18e3: invokevirtual com/auralys/desktop/FakeSubclass.getLog ()Ljava/util/ArrayList;
   // 18e6: ldc_w "install"
   // 18e9: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
   // 18ec: ifne 18f3
   // 18ef: bipush 1
   // 18f0: goto 18f4
   // 18f3: bipush 0
   // 18f4: aconst_null
   // 18f5: bipush 8
   // 18f7: aconst_null
   // 18f8: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 18fb: nop
   // 18fc: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 18ff: pop
   // 1900: bipush 0
   // 1901: istore 15
   // 1903: aload 2
   // 1904: ldc_w "eng-died"
   // 1907: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$fresh (Ljava/io/File;Ljava/lang/String;)Lkotlin/Triple;
   // 190a: astore 16
   // 190c: aload 16
   // 190e: invokevirtual kotlin/Triple.component1 ()Ljava/lang/Object;
   // 1911: checkcast java/io/File
   // 1914: astore 17
   // 1916: aload 16
   // 1918: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 191b: checkcast com/auralys/desktop/ThumbGuard
   // 191e: astore 18
   // 1920: aload 16
   // 1922: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
   // 1925: checkcast java/util/ArrayList
   // 1928: astore 19
   // 192a: aload 18
   // 192c: invokevirtual com/auralys/desktop/ThumbGuard.enter ()Z
   // 192f: pop
   // 1930: new com/auralys/desktop/FakeCom
   // 1933: dup
   // 1934: aload 18
   // 1936: invokespecial com/auralys/desktop/FakeCom.<init> (Lcom/auralys/desktop/ThumbGuard;)V
   // 1939: astore 20
   // 193b: new com/auralys/desktop/FakeSubclass
   // 193e: dup
   // 193f: invokespecial com/auralys/desktop/FakeSubclass.<init> ()V
   // 1942: astore 21
   // 1944: new java/util/ArrayList
   // 1947: dup
   // 1948: invokespecial java/util/ArrayList.<init> ()V
   // 194b: astore 22
   // 194d: new com/auralys/desktop/ThumbBarEngine
   // 1950: dup
   // 1951: aload 20
   // 1953: checkcast com/auralys/desktop/ThumbBarCom
   // 1956: aload 21
   // 1958: checkcast com/auralys/desktop/WindowSubclass
   // 195b: aload 18
   // 195d: aload 19
   // 195f: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$27$0 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1964: aload 22
   // 1966: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$27$1 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 196b: aconst_null
   // 196c: bipush 32
   // 196e: aconst_null
   // 196f: invokespecial com/auralys/desktop/ThumbBarEngine.<init> (Lcom/auralys/desktop/ThumbBarCom;Lcom/auralys/desktop/WindowSubclass;Lcom/auralys/desktop/ThumbGuard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1972: astore 23
   // 1974: aload 23
   // 1976: lconst_1
   // 1977: aload 14
   // 1979: invokevirtual com/auralys/desktop/ThumbBarEngine.start (JLcom/auralys/desktop/ThumbState;)V
   // 197c: aload 0
   // 197d: ldc_w "a marker at start: no native call, no subclass, ONE toast with the agreed text, the feature is off for good"
   // 1980: aload 23
   // 1982: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1985: getstatic com/auralys/desktop/ThumbBarEngine$Phase.STOPPED Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1988: if_acmpne 1a28
   // 198b: aload 20
   // 198d: invokevirtual com/auralys/desktop/FakeCom.getLog ()Ljava/util/ArrayList;
   // 1990: checkcast java/lang/Iterable
   // 1993: astore 24
   // 1995: astore 25
   // 1997: astore 26
   // 1999: bipush 0
   // 199a: istore 27
   // 199c: aload 24
   // 199e: instanceof java/util/Collection
   // 19a1: ifeq 19b5
   // 19a4: aload 24
   // 19a6: checkcast java/util/Collection
   // 19a9: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 19ae: ifeq 19b5
   // 19b1: bipush 1
   // 19b2: goto 19eb
   // 19b5: aload 24
   // 19b7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 19bc: astore 28
   // 19be: aload 28
   // 19c0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 19c5: ifeq 19ea
   // 19c8: aload 28
   // 19ca: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 19cf: astore 29
   // 19d1: aload 29
   // 19d3: checkcast java/lang/String
   // 19d6: astore 30
   // 19d8: bipush 0
   // 19d9: istore 31
   // 19db: aload 30
   // 19dd: ldc_w "create"
   // 19e0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 19e3: ifeq 19be
   // 19e6: bipush 0
   // 19e7: goto 19eb
   // 19ea: bipush 1
   // 19eb: istore 32
   // 19ed: aload 26
   // 19ef: aload 25
   // 19f1: iload 32
   // 19f3: ifeq 1a28
   // 19f6: aload 21
   // 19f8: invokevirtual com/auralys/desktop/FakeSubclass.getLog ()Ljava/util/ArrayList;
   // 19fb: ldc_w "install"
   // 19fe: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
   // 1a01: ifne 1a28
   // 1a04: aload 22
   // 1a06: ldc_w "Tombol di pratinjau taskbar dimatikan karena ada masalah"
   // 1a09: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1a0c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1a0f: ifeq 1a28
   // 1a12: new java/io/File
   // 1a15: dup
   // 1a16: aload 17
   // 1a18: ldc_w "thumbbar.off"
   // 1a1b: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 1a1e: invokevirtual java/io/File.exists ()Z
   // 1a21: ifeq 1a28
   // 1a24: bipush 1
   // 1a25: goto 1a29
   // 1a28: bipush 0
   // 1a29: aload 22
   // 1a2b: invokevirtual java/util/ArrayList.toString ()Ljava/lang/String;
   // 1a2e: dup
   // 1a2f: ldc_w "toString(...)"
   // 1a32: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1a35: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1a38: new com/auralys/desktop/ThumbBarEngine
   // 1a3b: dup
   // 1a3c: new com/auralys/desktop/FakeCom
   // 1a3f: dup
   // 1a40: aload 18
   // 1a42: invokespecial com/auralys/desktop/FakeCom.<init> (Lcom/auralys/desktop/ThumbGuard;)V
   // 1a45: checkcast com/auralys/desktop/ThumbBarCom
   // 1a48: new com/auralys/desktop/FakeSubclass
   // 1a4b: dup
   // 1a4c: invokespecial com/auralys/desktop/FakeSubclass.<init> ()V
   // 1a4f: checkcast com/auralys/desktop/WindowSubclass
   // 1a52: new com/auralys/desktop/ThumbGuard
   // 1a55: dup
   // 1a56: aload 17
   // 1a58: aload 19
   // 1a5a: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$27$3 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1a5f: invokespecial com/auralys/desktop/ThumbGuard.<init> (Ljava/io/File;Lkotlin/jvm/functions/Function1;)V
   // 1a62: aload 19
   // 1a64: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$27$4 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1a69: aload 22
   // 1a6b: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$27$5 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1a70: aconst_null
   // 1a71: bipush 32
   // 1a73: aconst_null
   // 1a74: invokespecial com/auralys/desktop/ThumbBarEngine.<init> (Lcom/auralys/desktop/ThumbBarCom;Lcom/auralys/desktop/WindowSubclass;Lcom/auralys/desktop/ThumbGuard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1a77: astore 24
   // 1a79: aload 24
   // 1a7b: lconst_1
   // 1a7c: aload 14
   // 1a7e: invokevirtual com/auralys/desktop/ThumbBarEngine.start (JLcom/auralys/desktop/ThumbState;)V
   // 1a81: aload 0
   // 1a82: ldc_w "the next start: silently off, no second toast"
   // 1a85: aload 24
   // 1a87: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1a8a: getstatic com/auralys/desktop/ThumbBarEngine$Phase.STOPPED Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1a8d: if_acmpne 1a9d
   // 1a90: aload 22
   // 1a92: invokevirtual java/util/ArrayList.size ()I
   // 1a95: bipush 1
   // 1a96: if_icmpne 1a9d
   // 1a99: bipush 1
   // 1a9a: goto 1a9e
   // 1a9d: bipush 0
   // 1a9e: aconst_null
   // 1a9f: bipush 8
   // 1aa1: aconst_null
   // 1aa2: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1aa5: nop
   // 1aa6: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1aa9: pop
   // 1aaa: bipush 0
   // 1aab: istore 15
   // 1aad: aload 2
   // 1aae: ldc_w "eng-slow"
   // 1ab1: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$fresh (Ljava/io/File;Ljava/lang/String;)Lkotlin/Triple;
   // 1ab4: astore 16
   // 1ab6: aload 16
   // 1ab8: invokevirtual kotlin/Triple.component2 ()Ljava/lang/Object;
   // 1abb: checkcast com/auralys/desktop/ThumbGuard
   // 1abe: astore 17
   // 1ac0: aload 16
   // 1ac2: invokevirtual kotlin/Triple.component3 ()Ljava/lang/Object;
   // 1ac5: checkcast java/util/ArrayList
   // 1ac8: astore 18
   // 1aca: new com/auralys/desktop/FakeCom
   // 1acd: dup
   // 1ace: aload 17
   // 1ad0: invokespecial com/auralys/desktop/FakeCom.<init> (Lcom/auralys/desktop/ThumbGuard;)V
   // 1ad3: astore 19
   // 1ad5: new kotlin/jvm/internal/Ref$LongRef
   // 1ad8: dup
   // 1ad9: invokespecial kotlin/jvm/internal/Ref$LongRef.<init> ()V
   // 1adc: astore 20
   // 1ade: aload 19
   // 1ae0: aload 20
   // 1ae2: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$28$0 (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1ae7: invokevirtual com/auralys/desktop/FakeCom.setOnAdd (Lkotlin/jvm/functions/Function0;)V
   // 1aea: new com/auralys/desktop/ThumbBarEngine
   // 1aed: dup
   // 1aee: aload 19
   // 1af0: checkcast com/auralys/desktop/ThumbBarCom
   // 1af3: new com/auralys/desktop/FakeSubclass
   // 1af6: dup
   // 1af7: invokespecial com/auralys/desktop/FakeSubclass.<init> ()V
   // 1afa: checkcast com/auralys/desktop/WindowSubclass
   // 1afd: aload 17
   // 1aff: aload 18
   // 1b01: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$28$1 (Ljava/util/ArrayList;Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1b06: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$28$2 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1b0b: aload 20
   // 1b0d: invokedynamic invoke (Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$28$3 (Lkotlin/jvm/internal/Ref$LongRef;)J, ()Ljava/lang/Long; ]
   // 1b12: invokespecial com/auralys/desktop/ThumbBarEngine.<init> (Lcom/auralys/desktop/ThumbBarCom;Lcom/auralys/desktop/WindowSubclass;Lcom/auralys/desktop/ThumbGuard;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
   // 1b15: astore 21
   // 1b17: aload 21
   // 1b19: lconst_1
   // 1b1a: aload 14
   // 1b1c: invokevirtual com/auralys/desktop/ThumbBarEngine.start (JLcom/auralys/desktop/ThumbState;)V
   // 1b1f: aload 0
   // 1b20: ldc_w "the watchdog logs a native call that took more than 50 ms, once"
   // 1b23: aload 18
   // 1b25: checkcast java/lang/Iterable
   // 1b28: astore 22
   // 1b2a: astore 23
   // 1b2c: astore 24
   // 1b2e: bipush 0
   // 1b2f: istore 25
   // 1b31: aload 22
   // 1b33: instanceof java/util/Collection
   // 1b36: ifeq 1b4a
   // 1b39: aload 22
   // 1b3b: checkcast java/util/Collection
   // 1b3e: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1b43: ifeq 1b4a
   // 1b46: bipush 0
   // 1b47: goto 1b97
   // 1b4a: bipush 0
   // 1b4b: istore 26
   // 1b4d: aload 22
   // 1b4f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1b54: astore 27
   // 1b56: aload 27
   // 1b58: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1b5d: ifeq 1b95
   // 1b60: aload 27
   // 1b62: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1b67: astore 28
   // 1b69: aload 28
   // 1b6b: checkcast java/lang/String
   // 1b6e: astore 29
   // 1b70: bipush 0
   // 1b71: istore 30
   // 1b73: aload 29
   // 1b75: checkcast java/lang/CharSequence
   // 1b78: ldc_w "took 60 ms"
   // 1b7b: checkcast java/lang/CharSequence
   // 1b7e: bipush 0
   // 1b7f: bipush 2
   // 1b80: aconst_null
   // 1b81: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 1b84: ifeq 1b56
   // 1b87: iinc 26 1
   // 1b8a: iload 26
   // 1b8c: ifge 1b56
   // 1b8f: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 1b92: goto 1b56
   // 1b95: iload 26
   // 1b97: istore 31
   // 1b99: aload 24
   // 1b9b: aload 23
   // 1b9d: iload 31
   // 1b9f: bipush 1
   // 1ba0: if_icmpne 1bb2
   // 1ba3: aload 21
   // 1ba5: invokevirtual com/auralys/desktop/ThumbBarEngine.getPhase ()Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1ba8: getstatic com/auralys/desktop/ThumbBarEngine$Phase.ACTIVE Lcom/auralys/desktop/ThumbBarEngine$Phase;
   // 1bab: if_acmpne 1bb2
   // 1bae: bipush 1
   // 1baf: goto 1bb3
   // 1bb2: bipush 0
   // 1bb3: aload 18
   // 1bb5: invokevirtual java/util/ArrayList.toString ()Ljava/lang/String;
   // 1bb8: dup
   // 1bb9: ldc_w "toString(...)"
   // 1bbc: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1bbf: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1bc2: nop
   // 1bc3: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1bc6: pop
   // 1bc7: aload 1
   // 1bc8: ldc_w "taskbar thumbnail buttons: glyphs, GDI, JNA callback, apartment thread"
   // 1bcb: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 1bd0: pop
   // 1bd1: bipush 0
   // 1bd2: istore 15
   // 1bd4: bipush 1
   // 1bd5: istore 16
   // 1bd7: invokestatic com/auralys/desktop/ThumbIcon.getEntries ()Lkotlin/enums/EnumEntries;
   // 1bda: invokeinterface kotlin/enums/EnumEntries.iterator ()Ljava/util/Iterator; 1
   // 1bdf: astore 17
   // 1be1: aload 17
   // 1be3: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1be8: ifeq 1d02
   // 1beb: aload 17
   // 1bed: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1bf2: checkcast com/auralys/desktop/ThumbIcon
   // 1bf5: astore 18
   // 1bf7: bipush 4
   // 1bf8: anewarray 354
   // 1bfb: astore 19
   // 1bfd: aload 19
   // 1bff: bipush 0
   // 1c00: bipush 16
   // 1c02: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1c05: aastore
   // 1c06: aload 19
   // 1c08: bipush 1
   // 1c09: bipush 20
   // 1c0b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1c0e: aastore
   // 1c0f: aload 19
   // 1c11: bipush 2
   // 1c12: bipush 24
   // 1c14: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1c17: aastore
   // 1c18: aload 19
   // 1c1a: bipush 3
   // 1c1b: bipush 32
   // 1c1d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1c20: aastore
   // 1c21: aload 19
   // 1c23: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1c26: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 1c2b: astore 20
   // 1c2d: aload 20
   // 1c2f: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1c34: ifeq 1be1
   // 1c37: aload 20
   // 1c39: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1c3e: checkcast java/lang/Number
   // 1c41: invokevirtual java/lang/Number.intValue ()I
   // 1c44: istore 19
   // 1c46: bipush 2
   // 1c47: anewarray 1137
   // 1c4a: astore 21
   // 1c4c: aload 21
   // 1c4e: bipush 0
   // 1c4f: bipush 0
   // 1c50: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 1c53: aastore
   // 1c54: aload 21
   // 1c56: bipush 1
   // 1c57: bipush 1
   // 1c58: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 1c5b: aastore
   // 1c5c: aload 21
   // 1c5e: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1c61: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 1c66: astore 22
   // 1c68: aload 22
   // 1c6a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1c6f: ifeq 1c2d
   // 1c72: aload 22
   // 1c74: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1c79: checkcast java/lang/Boolean
   // 1c7c: invokevirtual java/lang/Boolean.booleanValue ()Z
   // 1c7f: istore 21
   // 1c81: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1c84: aload 18
   // 1c86: iload 19
   // 1c88: iload 21
   // 1c8a: invokevirtual com/auralys/desktop/ThumbGlyphs.render (Lcom/auralys/desktop/ThumbIcon;IZ)[I
   // 1c8d: astore 23
   // 1c8f: aload 23
   // 1c91: astore 24
   // 1c93: bipush 0
   // 1c94: istore 25
   // 1c96: bipush 0
   // 1c97: istore 26
   // 1c99: bipush 0
   // 1c9a: istore 27
   // 1c9c: aload 24
   // 1c9e: arraylength
   // 1c9f: istore 28
   // 1ca1: iload 27
   // 1ca3: iload 28
   // 1ca5: if_icmpge 1cd2
   // 1ca8: aload 24
   // 1caa: iload 27
   // 1cac: iaload
   // 1cad: istore 29
   // 1caf: iload 29
   // 1cb1: istore 30
   // 1cb3: bipush 0
   // 1cb4: istore 31
   // 1cb6: iload 30
   // 1cb8: bipush 24
   // 1cba: iushr
   // 1cbb: sipush 128
   // 1cbe: if_icmple 1cc5
   // 1cc1: bipush 1
   // 1cc2: goto 1cc6
   // 1cc5: bipush 0
   // 1cc6: ifeq 1ccc
   // 1cc9: iinc 26 1
   // 1ccc: iinc 27 1
   // 1ccf: goto 1ca1
   // 1cd2: iload 26
   // 1cd4: istore 32
   // 1cd6: aload 23
   // 1cd8: arraylength
   // 1cd9: iload 19
   // 1cdb: iload 19
   // 1cdd: imul
   // 1cde: if_icmpne 1cfc
   // 1ce1: iload 32
   // 1ce3: iload 19
   // 1ce5: iload 19
   // 1ce7: imul
   // 1ce8: bipush 12
   // 1cea: idiv
   // 1ceb: if_icmplt 1cfc
   // 1cee: iload 32
   // 1cf0: iload 19
   // 1cf2: iload 19
   // 1cf4: imul
   // 1cf5: bipush 3
   // 1cf6: imul
   // 1cf7: bipush 4
   // 1cf8: idiv
   // 1cf9: if_icmple 1c68
   // 1cfc: bipush 0
   // 1cfd: istore 16
   // 1cff: goto 1c68
   // 1d02: aload 0
   // 1d03: ldc_w "every glyph (6 icons, 4 sizes, light and dark) has a sensible amount of visible pixels"
   // 1d06: iload 16
   // 1d08: aconst_null
   // 1d09: bipush 8
   // 1d0b: aconst_null
   // 1d0c: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1d0f: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1d12: getstatic com/auralys/desktop/ThumbIcon.HEART_FILLED Lcom/auralys/desktop/ThumbIcon;
   // 1d15: bipush 32
   // 1d17: bipush 0
   // 1d18: invokevirtual com/auralys/desktop/ThumbGlyphs.render (Lcom/auralys/desktop/ThumbIcon;IZ)[I
   // 1d1b: astore 18
   // 1d1d: bipush 0
   // 1d1e: istore 20
   // 1d20: bipush 0
   // 1d21: istore 19
   // 1d23: bipush 0
   // 1d24: istore 22
   // 1d26: aload 18
   // 1d28: arraylength
   // 1d29: istore 21
   // 1d2b: iload 22
   // 1d2d: iload 21
   // 1d2f: if_icmpge 1d5c
   // 1d32: aload 18
   // 1d34: iload 22
   // 1d36: iaload
   // 1d37: istore 23
   // 1d39: iload 23
   // 1d3b: istore 32
   // 1d3d: bipush 0
   // 1d3e: istore 24
   // 1d40: iload 32
   // 1d42: bipush 24
   // 1d44: iushr
   // 1d45: sipush 128
   // 1d48: if_icmple 1d4f
   // 1d4b: bipush 1
   // 1d4c: goto 1d50
   // 1d4f: bipush 0
   // 1d50: ifeq 1d56
   // 1d53: iinc 19 1
   // 1d56: iinc 22 1
   // 1d59: goto 1d2b
   // 1d5c: iload 19
   // 1d5e: istore 17
   // 1d60: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1d63: getstatic com/auralys/desktop/ThumbIcon.HEART_OUTLINE Lcom/auralys/desktop/ThumbIcon;
   // 1d66: bipush 32
   // 1d68: bipush 0
   // 1d69: invokevirtual com/auralys/desktop/ThumbGlyphs.render (Lcom/auralys/desktop/ThumbIcon;IZ)[I
   // 1d6c: astore 20
   // 1d6e: bipush 0
   // 1d6f: istore 19
   // 1d71: bipush 0
   // 1d72: istore 22
   // 1d74: bipush 0
   // 1d75: istore 21
   // 1d77: aload 20
   // 1d79: arraylength
   // 1d7a: istore 23
   // 1d7c: iload 21
   // 1d7e: iload 23
   // 1d80: if_icmpge 1dad
   // 1d83: aload 20
   // 1d85: iload 21
   // 1d87: iaload
   // 1d88: istore 32
   // 1d8a: iload 32
   // 1d8c: istore 24
   // 1d8e: bipush 0
   // 1d8f: istore 25
   // 1d91: iload 24
   // 1d93: bipush 24
   // 1d95: iushr
   // 1d96: sipush 128
   // 1d99: if_icmple 1da0
   // 1d9c: bipush 1
   // 1d9d: goto 1da1
   // 1da0: bipush 0
   // 1da1: ifeq 1da7
   // 1da4: iinc 22 1
   // 1da7: iinc 21 1
   // 1daa: goto 1d7c
   // 1dad: iload 22
   // 1daf: istore 18
   // 1db1: aload 0
   // 1db2: ldc_w "the filled heart has clearly more ink than the outline"
   // 1db5: iload 17
   // 1db7: iload 18
   // 1db9: bipush 3
   // 1dba: imul
   // 1dbb: bipush 2
   // 1dbc: idiv
   // 1dbd: if_icmple 1dc4
   // 1dc0: bipush 1
   // 1dc1: goto 1dc5
   // 1dc4: bipush 0
   // 1dc5: iload 17
   // 1dc7: iload 18
   // 1dc9: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "filled=\u0001 outline=\u0001" ]
   // 1dce: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1dd1: aload 0
   // 1dd2: ldc_w "premultiply: opaque stays, half-transparent white becomes 0x80808080, transparent becomes 0"
   // 1dd5: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1dd8: bipush -1
   // 1dd9: invokevirtual com/auralys/desktop/ThumbGlyphs.premultiply (I)I
   // 1ddc: bipush -1
   // 1ddd: if_icmpne 1dff
   // 1de0: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1de3: ldc_w -2130706433
   // 1de6: invokevirtual com/auralys/desktop/ThumbGlyphs.premultiply (I)I
   // 1de9: ldc_w -2139062144
   // 1dec: if_icmpne 1dff
   // 1def: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1df2: ldc_w 16777215
   // 1df5: invokevirtual com/auralys/desktop/ThumbGlyphs.premultiply (I)I
   // 1df8: ifne 1dff
   // 1dfb: bipush 1
   // 1dfc: goto 1e00
   // 1dff: bipush 0
   // 1e00: aconst_null
   // 1e01: bipush 8
   // 1e03: aconst_null
   // 1e04: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e07: new java/io/File
   // 1e0a: dup
   // 1e0b: aload 2
   // 1e0c: ldc_w "thumb-sheet.png"
   // 1e0f: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 1e12: astore 20
   // 1e14: getstatic com/auralys/desktop/ThumbGlyphs.INSTANCE Lcom/auralys/desktop/ThumbGlyphs;
   // 1e17: aload 20
   // 1e19: invokevirtual com/auralys/desktop/ThumbGlyphs.sheet (Ljava/io/File;)V
   // 1e1c: aload 0
   // 1e1d: ldc_w "the glyph sheet PNG is written (for --shot system-thumb)"
   // 1e20: aload 20
   // 1e22: invokevirtual java/io/File.length ()J
   // 1e25: ldc2_w 1000
   // 1e28: lcmp
   // 1e29: ifle 1e30
   // 1e2c: bipush 1
   // 1e2d: goto 1e31
   // 1e30: bipush 0
   // 1e31: aconst_null
   // 1e32: bipush 8
   // 1e34: aconst_null
   // 1e35: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk$default (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e38: nop
   // 1e39: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1e3c: pop
   // 1e3d: bipush 0
   // 1e3e: istore 15
   // 1e40: new com/auralys/desktop/Win32ThumbBarCom
   // 1e43: dup
   // 1e44: invokespecial com/auralys/desktop/Win32ThumbBarCom.<init> ()V
   // 1e47: invokevirtual com/auralys/desktop/Win32ThumbBarCom.debugBuildIcons$AuralysDesktop_app ()I
   // 1e4a: istore 16
   // 1e4c: aload 0
   // 1e4d: ldc_w "GDI builds an HICON for each of the 6 glyphs (ICONINFO layout accepted by Windows) and they are destroyed again"
   // 1e50: iload 16
   // 1e52: bipush 6
   // 1e54: if_icmpne 1e5b
   // 1e57: bipush 1
   // 1e58: goto 1e5c
   // 1e5b: bipush 0
   // 1e5c: iload 16
   // 1e5e: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "icons=\u0001" ]
   // 1e63: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1e66: nop
   // 1e67: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1e6a: pop
   // 1e6b: bipush 0
   // 1e6c: istore 15
   // 1e6e: new java/util/ArrayList
   // 1e71: dup
   // 1e72: invokespecial java/util/ArrayList.<init> ()V
   // 1e75: astore 16
   // 1e77: new com/auralys/desktop/Win32Subclass
   // 1e7a: dup
   // 1e7b: new com/auralys/desktop/DevThumbTestKt$thumbTests$23$sub$1
   // 1e7e: dup
   // 1e7f: aload 16
   // 1e81: invokespecial com/auralys/desktop/DevThumbTestKt$thumbTests$23$sub$1.<init> (Ljava/util/ArrayList;)V
   // 1e84: checkcast com/auralys/desktop/SubclassListener
   // 1e87: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$31$0 (Ljava/lang/String;)Lkotlin/Unit;, (Ljava/lang/String;)Lkotlin/Unit; ]
   // 1e8c: aconst_null
   // 1e8d: bipush 4
   // 1e8e: aconst_null
   // 1e8f: invokespecial com/auralys/desktop/Win32Subclass.<init> (Lcom/auralys/desktop/SubclassListener;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1e92: astore 17
   // 1e94: aload 17
   // 1e96: invokevirtual com/auralys/desktop/Win32Subclass.debugThunk$AuralysDesktop_app ()Lcom/sun/jna/Pointer;
   // 1e99: astore 18
   // 1e9b: aload 18
   // 1e9d: bipush 63
   // 1e9f: invokestatic com/sun/jna/Function.getFunction (Lcom/sun/jna/Pointer;I)Lcom/sun/jna/Function;
   // 1ea2: bipush 4
   // 1ea3: anewarray 1217
   // 1ea6: astore 19
   // 1ea8: aload 19
   // 1eaa: bipush 0
   // 1eab: aconst_null
   // 1eac: aastore
   // 1ead: aload 19
   // 1eaf: bipush 1
   // 1eb0: ldc2_w 273
   // 1eb3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1eb6: aastore
   // 1eb7: aload 19
   // 1eb9: bipush 2
   // 1eba: ldc2_w 402676226
   // 1ebd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1ec0: aastore
   // 1ec1: aload 19
   // 1ec3: bipush 3
   // 1ec4: lconst_0
   // 1ec5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1ec8: aastore
   // 1ec9: aload 19
   // 1ecb: invokevirtual com/sun/jna/Function.invokeLong ([Ljava/lang/Object;)J
   // 1ece: lstore 20
   // 1ed0: aload 0
   // 1ed1: ldc_w "the real JNA callback thunk, called natively with a made-up THBN_CLICKED (64-bit wParam), reaches the listener and returns 0"
   // 1ed4: aload 16
   // 1ed6: sipush 23042
   // 1ed9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1edc: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1edf: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1ee2: ifeq 1ef0
   // 1ee5: lload 20
   // 1ee7: lconst_0
   // 1ee8: lcmp
   // 1ee9: ifne 1ef0
   // 1eec: bipush 1
   // 1eed: goto 1ef1
   // 1ef0: bipush 0
   // 1ef1: aload 16
   // 1ef3: lload 20
   // 1ef5: invokedynamic makeConcatWithConstants (Ljava/util/ArrayList;J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "got=\u0001 r=\u0001" ]
   // 1efa: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1efd: nop
   // 1efe: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1f01: pop
   // 1f02: bipush 0
   // 1f03: istore 15
   // 1f05: new com/auralys/desktop/Win32ComThread
   // 1f08: dup
   // 1f09: invokespecial com/auralys/desktop/Win32ComThread.<init> ()V
   // 1f0c: astore 16
   // 1f0e: aload 16
   // 1f10: invokevirtual com/auralys/desktop/Win32ComThread.start ()Z
   // 1f13: istore 17
   // 1f15: new java/util/concurrent/atomic/AtomicReference
   // 1f18: dup
   // 1f19: invokespecial java/util/concurrent/atomic/AtomicReference.<init> ()V
   // 1f1c: astore 18
   // 1f1e: new java/util/ArrayList
   // 1f21: dup
   // 1f22: invokespecial java/util/ArrayList.<init> ()V
   // 1f25: astore 19
   // 1f27: iload 17
   // 1f29: ifeq 1f5c
   // 1f2c: aload 16
   // 1f2e: aload 18
   // 1f30: aload 19
   // 1f32: invokedynamic invoke (Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$32$0 (Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/ArrayList;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1f37: invokevirtual com/auralys/desktop/Win32ComThread.post (Lkotlin/jvm/functions/Function0;)V
   // 1f3a: aload 16
   // 1f3c: invokedynamic invoke ()Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$32$1 ()Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1f41: invokevirtual com/auralys/desktop/Win32ComThread.post (Lkotlin/jvm/functions/Function0;)V
   // 1f44: aload 16
   // 1f46: aload 19
   // 1f48: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$32$2 (Ljava/util/ArrayList;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1f4d: invokevirtual com/auralys/desktop/Win32ComThread.post (Lkotlin/jvm/functions/Function0;)V
   // 1f50: aload 16
   // 1f52: aload 19
   // 1f54: invokedynamic invoke (Ljava/util/ArrayList;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/DevThumbTestKt.thumbTests$lambda$32$3 (Ljava/util/ArrayList;)Lkotlin/Unit;, ()Lkotlin/Unit; ]
   // 1f59: invokevirtual com/auralys/desktop/Win32ComThread.stop (Lkotlin/jvm/functions/Function0;)V
   // 1f5c: aload 0
   // 1f5d: ldc_w "the private apartment (STA) thread starts, runs queued tasks in order on its own thread, survives a failing task, runs the last task and ends"
   // 1f60: iload 17
   // 1f62: ifeq 1fa2
   // 1f65: aload 18
   // 1f67: invokevirtual java/util/concurrent/atomic/AtomicReference.get ()Ljava/lang/Object;
   // 1f6a: ldc_w "auralys-taskbar-com"
   // 1f6d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1f70: ifeq 1fa2
   // 1f73: aload 19
   // 1f75: bipush 3
   // 1f76: anewarray 354
   // 1f79: astore 20
   // 1f7b: aload 20
   // 1f7d: bipush 0
   // 1f7e: bipush 1
   // 1f7f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1f82: aastore
   // 1f83: aload 20
   // 1f85: bipush 1
   // 1f86: bipush 2
   // 1f87: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1f8a: aastore
   // 1f8b: aload 20
   // 1f8d: bipush 2
   // 1f8e: bipush 3
   // 1f8f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 1f92: aastore
   // 1f93: aload 20
   // 1f95: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1f98: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1f9b: ifeq 1fa2
   // 1f9e: bipush 1
   // 1f9f: goto 1fa3
   // 1fa2: bipush 0
   // 1fa3: iload 17
   // 1fa5: aload 18
   // 1fa7: invokevirtual java/util/concurrent/atomic/AtomicReference.get ()Ljava/lang/Object;
   // 1faa: aload 19
   // 1fac: invokedynamic makeConcatWithConstants (ZLjava/lang/Object;Ljava/util/ArrayList;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "ok=\u0001 name=\u0001 order=\u0001" ]
   // 1fb1: invokestatic com/auralys/desktop/DevThumbTestKt.thumbTests$chk (Lkotlin/jvm/functions/Function3;Ljava/lang/String;ZLjava/lang/String;)V
   // 1fb4: nop
   // 1fb5: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1fb8: pop
   // 1fb9: return
}

fun `thumbTests$lambda$11$fwd`(forwarded: IntRef): Long {
   val var1: Int = forwarded.element++;
   return 77L;
}

fun `thumbTests$lambda$11$click`(id: Int, notify: Int): Long {
   return (long)notify shl 16 or id;
}

@JvmSynthetic
fun `thumbTests$lambda$11$click$default`(var0: Int, var1: Int, var2: Int, var3: Any): Long {
   if ((var2 and 2) != 0) {
      var1 = 6144;
   }

   return thumbTests$lambda$11$click(var0, var1);
}

fun `thumbTests$chk`(
   `$check`: (java.lang.String?, java.lang.Boolean?, java.lang.String?) -> Unit, name: java.lang.String, ok: Boolean, detail: java.lang.String
) {
   `$check`.invoke(name, ok, detail);
}

@JvmSynthetic
fun `thumbTests$chk$default`(var0: Function3, var1: java.lang.String, var2: Boolean, var3: java.lang.String, var4: Int, var5: Any) {
   if ((var4 and 8) != 0) {
      var3 = "";
   }

   thumbTests$chk(var0, var1, var2, var3);
}

fun `thumbTests$fresh`(`$work`: File, name: java.lang.String): Triple<File, ThumbGuard, ArrayList<java.lang.String>> {
   val logs: File = new File(`$work`, name);
   FilesKt.deleteRecursively(logs);
   logs.mkdirs();
   val var6: ArrayList = new ArrayList();
   return new Triple(logs, new ThumbGuard(logs, DevThumbTestKt::thumbTests$fresh$lambda$14), var6);
}

fun `thumbTests$failCase`(
   playingState: ThumbState,
   `$work`: File,
   `$check`: (java.lang.String?, java.lang.Boolean?, java.lang.String?) -> Unit,
   name: java.lang.String,
   setup: (FakeCom?, FakeSubclass?) -> Unit,
   expectInCreate: Boolean,
   expectText: java.lang.String
) {
   val var7: Triple = thumbTests$fresh(`$work`, "eng-$name");
   val dir: File = var7.component1() as File;
   val guard: ThumbGuard = var7.component2() as ThumbGuard;
   val logs: ArrayList = var7.component3() as ArrayList;
   val com: FakeCom = new FakeCom(guard);
   val sub: FakeSubclass = new FakeSubclass();
   setup.invoke(com, sub);
   val toasts: ArrayList = new ArrayList();
   val e: ThumbBarEngine = new ThumbBarEngine(
      com, sub, guard, DevThumbTestKt::thumbTests$failCase$lambda$16, DevThumbTestKt::thumbTests$failCase$lambda$17, null, 32, null
   );
   e.start(1L, playingState);
   val `count$iv`: java.util.Iterator = logs.iterator();

   var var10000: Any;
   while (true) {
      if (`count$iv`.hasNext()) {
         val `element$iv`: Any = `count$iv`.next();
         if (!StringsKt.contains$default(`element$iv` as java.lang.String, "stopped for this session", false, 2, null)) {
            continue;
         }

         var10000 = `element$iv`;
         break;
      }

      var10000 = null;
      break;
   }

   var10000 = var10000 as java.lang.String;
   if (var10000 as java.lang.String == null) {
      var10000 = "";
   }

   var var10001: java.lang.String;
   var var10002: Boolean;
   label79: {
      var10000 = `$check`;
      var10001 = "failure '$name': the feature stops for the session, one log line ($expectText), marker removed (handled failure), nothing permanent, no toast";
      if (e.getPhase() === ThumbBarEngine.Phase.STOPPED) {
         val var26: java.lang.Iterable = logs;
         val var43: Int;
         if (logs is java.util.Collection && (logs as java.util.Collection).isEmpty()) {
            var43 = 0;
         } else {
            val var30: Int = 0;

            for (Object element$iv : var26) {
               if (StringsKt.contains$default(var34 as java.lang.String, "stopped for this session", false, 2, null)) {
                  if (++var30 < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            var43 = var30;
         }

         var10000 = `$check`;
         if (var43 == 1
            && StringsKt.contains$default(var10000 as java.lang.CharSequence, expectText, false, 2, null)
            && !guard.markerPresent()
            && !new File(dir, "thumbbar.off").exists()
            && toasts.isEmpty()
            && com.getLog().contains("dispose")) {
            var10002 = true;
            break label79;
         }
      }

      var10002 = false;
   }

   thumbTests$chk(
      (Function3<? super java.lang.String, ? super java.lang.Boolean, ? super java.lang.String, Unit>)var10000, var10001, var10002, (java.lang.String)var10000
   );
   e.update(ThumbState.copy$default(playingState, false, false, false, false, 11, null));
   var10001 = "failure '$name': later updates do nothing";
   val var27: java.lang.Iterable = com.getLog();
   val var44: Int;
   if (var27 is java.util.Collection && (var27 as java.util.Collection).isEmpty()) {
      var44 = 0;
   } else {
      val var31: Int = 0;

      for (Object element$ivx : var27) {
         if (`element$ivx` as java.lang.String == "update") {
            if (++var31 < 0) {
               CollectionsKt.throwCountOverflow();
            }
         }
      }

      var44 = var31;
   }

   thumbTests$chk$default(`$check`, var10001, var44 == 0, null, 8, null);
}

@JvmSynthetic
fun `thumbTests$failCase$default`(
   var0: ThumbState, var1: File, var2: Function3, var3: java.lang.String, var4: Function2, var5: Boolean, var6: java.lang.String, var7: Int, var8: Any
) {
   if ((var7 and 32) != 0) {
      var5 = true;
   }

   thumbTests$failCase(var0, var1, var2, var3, var4, var5, var6);
}

fun `thumbTests$lambda$0`(it: Byte): java.lang.CharSequence {
   val var2: Array<Any> = new Object[]{it};
   val var10000: java.lang.String = java.lang.String.format("%02X", Arrays.copyOf(var2, var2.length));
   return var10000;
}

fun `thumbTests$lambda$1`(it: Byte): java.lang.CharSequence {
   val var2: Array<Any> = new Object[]{it};
   val var10000: java.lang.String = java.lang.String.format("%02X", Arrays.copyOf(var2, var2.length));
   return var10000;
}

fun `thumbTests$lambda$10$0`(`$now`: LongRef): Long {
   return `$now`.element;
}

fun `thumbTests$lambda$11$0`(`$log`: ArrayList, it: java.lang.String): Unit {
   `$log`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$11$1`(`$fatal`: IntRef): Unit {
   val var1: Int = `$fatal`.element++;
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$11$2`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$3`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$4`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$5`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$6$0`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$7`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$8`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$9`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$10`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$11`(`$forwarded`: IntRef): Long {
   return thumbTests$lambda$11$fwd(`$forwarded`);
}

fun `thumbTests$lambda$11$12`(): Long {
   throw new IllegalStateException("native");
}

fun `thumbTests$lambda$11$13`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$11$14`(): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$11$15$0`(): Long {
   return 1L;
}

fun `thumbTests$lambda$12$1`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$12$2`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$12$4`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$12$5`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$12$6`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$15$0`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$15$1`(`$toasts`: ArrayList, it: java.lang.String): Unit {
   `$toasts`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$21`(c: FakeCom, var1: FakeSubclass): Unit {
   c.setCreateHr(-2147467259);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$22`(c: FakeCom, var1: FakeSubclass): Unit {
   c.setAddHr(-2147024809);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$23`(c: FakeCom, var1: FakeSubclass): Unit {
   c.setThrowOnAdd(true);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$24`(var0: FakeCom, s: FakeSubclass): Unit {
   s.setInstallOk(false);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$25$0`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$25$1`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$26$1`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$26$2`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$26$3`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$27$0`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$27$1`(`$toasts`: ArrayList, it: java.lang.String): Unit {
   `$toasts`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$27$3`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$27$4`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$27$5`(`$toasts`: ArrayList, it: java.lang.String): Unit {
   `$toasts`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$28$0`(`$t`: LongRef): Unit {
   `$t`.element += 60000000L;
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$28$1`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$28$2`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$28$3`(`$t`: LongRef): Long {
   return `$t`.element;
}

fun `thumbTests$lambda$31$0`(it: java.lang.String): Unit {
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$32$0`(`$name`: AtomicReference, `$order`: ArrayList): Unit {
   `$name`.set(Thread.currentThread().getName());
   `$order`.add(1);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$32$1`(): Unit {
   throw new IllegalStateException("a failing task");
}

fun `thumbTests$lambda$32$2`(`$order`: ArrayList): Unit {
   `$order`.add(2);
   return Unit.INSTANCE;
}

fun `thumbTests$lambda$32$3`(`$order`: ArrayList): Unit {
   `$order`.add(3);
   return Unit.INSTANCE;
}

fun `thumbTests$fresh$lambda$14`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$failCase$lambda$16`(`$logs`: ArrayList, it: java.lang.String): Unit {
   `$logs`.add(it);
   return Unit.INSTANCE;
}

fun `thumbTests$failCase$lambda$17`(`$toasts`: ArrayList, it: java.lang.String): Unit {
   `$toasts`.add(it);
   return Unit.INSTANCE;
}
