
package com.auralys.desktop.sync

import com.auralys.desktop.PlayEvent
import com.auralys.desktop.SavedItem
import com.auralys.desktop.SavedSong
import com.auralys.desktop.Settings
import com.auralys.desktop.Store
import com.auralys.desktop.Streaks
import com.auralys.desktop.UserPlaylist
import java.io.File
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef

public fun syncTest(goldenPath: String? = null) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.OutOfMemoryError: Java heap space
   //   at org.jetbrains.java.decompiler.util.collections.FastSparseSetFactory$FastSparseSet.getCopy(FastSparseSetFactory.java:95)
   //   at org.jetbrains.java.decompiler.util.collections.SFormsFastMapDirect.getCopy(SFormsFastMapDirect.java:67)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.updateLiveMap(SSAUConstructorSparseEx.java:269)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.onAssignment(SSAUConstructorSparseEx.java:262)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.updateVarExprent(SFormsConstructor.java:214)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.processSforms(AssignmentExprent.java:306)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.ssaStatements(SFormsConstructor.java:126)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.splitVariables(SSAUConstructorSparseEx.java:45)
   //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:147)
   //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:84)
   //
   // Bytecode:
   // 0000: new java/io/File
   // 0003: dup
   // 0004: ldc "java.io.tmpdir"
   // 0006: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 0009: invokestatic java/lang/System.nanoTime ()J
   // 000c: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "auralys-synctest-\u0001" ]
   // 0011: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 0014: astore 1
   // 0015: aload 1
   // 0016: invokevirtual java/io/File.mkdirs ()Z
   // 0019: pop
   // 001a: ldc "auralys.data"
   // 001c: aload 1
   // 001d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 0020: invokestatic java/lang/System.setProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 0023: pop
   // 0024: aload 1
   // 0025: invokedynamic makeConcatWithConstants (Ljava/io/File;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "SYNC-TEST start, scratch data folder: \u0001" ]
   // 002a: astore 2
   // 002b: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 002e: aload 2
   // 002f: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 0032: new kotlin/jvm/internal/Ref$IntRef
   // 0035: dup
   // 0036: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 0039: astore 2
   // 003a: new kotlin/jvm/internal/Ref$IntRef
   // 003d: dup
   // 003e: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 0041: astore 3
   // 0042: aload 0
   // 0043: invokestatic com/auralys/desktop/sync/DevSyncTestKt.findGolden (Ljava/lang/String;)Ljava/io/File;
   // 0046: astore 4
   // 0048: aload 4
   // 004a: ifnonnull 0067
   // 004d: ldc "FAIL golden snapshot file not found (pass the path after --sync-test, or run from the Metrolist-work tree)"
   // 004f: astore 5
   // 0051: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 0054: aload 5
   // 0056: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 0059: bipush 2
   // 005a: invokestatic java/lang/System.exit (I)V
   // 005d: new java/lang/RuntimeException
   // 0060: dup
   // 0061: ldc "System.exit returned normally, while it was supposed to halt JVM."
   // 0063: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
   // 0066: athrow
   // 0067: aload 4
   // 0069: aconst_null
   // 006a: bipush 1
   // 006b: aconst_null
   // 006c: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 006f: astore 5
   // 0071: aload 4
   // 0073: aload 5
   // 0075: invokevirtual java/lang/String.length ()I
   // 0078: invokedynamic makeConcatWithConstants (Ljava/io/File;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "golden snapshot: \u0001 (\u0001 chars)" ]
   // 007d: astore 6
   // 007f: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 0082: aload 6
   // 0084: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 0087: getstatic com/auralys/desktop/sync/SyncJson.INSTANCE Lcom/auralys/desktop/sync/SyncJson;
   // 008a: invokevirtual com/auralys/desktop/sync/SyncJson.getJson ()Lkotlinx/serialization/json/Json;
   // 008d: astore 6
   // 008f: aload 6
   // 0091: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 0094: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 0097: checkcast kotlinx/serialization/DeserializationStrategy
   // 009a: aload 5
   // 009c: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 009f: checkcast com/auralys/desktop/sync/Snapshot
   // 00a2: astore 7
   // 00a4: aload 3
   // 00a5: aload 2
   // 00a6: ldc "golden parses (unknown field ignored, null thumb ok)"
   // 00a8: aload 7
   // 00aa: invokevirtual com/auralys/desktop/sync/Snapshot.getSongs ()Ljava/util/List;
   // 00ad: invokeinterface java/util/List.size ()I 1
   // 00b2: bipush 3
   // 00b3: if_icmpne 010e
   // 00b6: aload 7
   // 00b8: invokevirtual com/auralys/desktop/sync/Snapshot.getLiked ()Ljava/util/List;
   // 00bb: invokeinterface java/util/List.size ()I 1
   // 00c0: bipush 2
   // 00c1: if_icmpne 010e
   // 00c4: aload 7
   // 00c6: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 00c9: invokeinterface java/util/List.size ()I 1
   // 00ce: bipush 3
   // 00cf: if_icmpne 010e
   // 00d2: aload 7
   // 00d4: invokevirtual com/auralys/desktop/sync/Snapshot.getSaved ()Ljava/util/List;
   // 00d7: invokeinterface java/util/List.size ()I 1
   // 00dc: bipush 3
   // 00dd: if_icmpne 010e
   // 00e0: aload 7
   // 00e2: invokevirtual com/auralys/desktop/sync/Snapshot.getEvents ()Ljava/util/List;
   // 00e5: invokeinterface java/util/List.size ()I 1
   // 00ea: bipush 3
   // 00eb: if_icmpne 010e
   // 00ee: aload 7
   // 00f0: invokevirtual com/auralys/desktop/sync/Snapshot.getSearches ()Ljava/util/List;
   // 00f3: invokeinterface java/util/List.size ()I 1
   // 00f8: bipush 3
   // 00f9: if_icmpne 010e
   // 00fc: aload 7
   // 00fe: invokevirtual com/auralys/desktop/sync/Snapshot.getDays ()Ljava/util/List;
   // 0101: invokeinterface java/util/List.size ()I 1
   // 0106: bipush 3
   // 0107: if_icmpne 010e
   // 010a: bipush 1
   // 010b: goto 010f
   // 010e: bipush 0
   // 010f: aconst_null
   // 0110: bipush 16
   // 0112: aconst_null
   // 0113: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0116: aload 6
   // 0118: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 011b: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 011e: checkcast kotlinx/serialization/DeserializationStrategy
   // 0121: aload 6
   // 0123: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 0126: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 0129: checkcast kotlinx/serialization/SerializationStrategy
   // 012c: aload 7
   // 012e: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 0131: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 0134: checkcast com/auralys/desktop/sync/Snapshot
   // 0137: astore 8
   // 0139: aload 3
   // 013a: aload 2
   // 013b: ldc "golden re-serialises to the same data"
   // 013d: aload 8
   // 013f: aload 7
   // 0141: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0144: aconst_null
   // 0145: bipush 16
   // 0147: aconst_null
   // 0148: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 014b: aload 3
   // 014c: aload 2
   // 014d: ldc "golden song with quotes/CJK/emoji survives"
   // 014f: aload 7
   // 0151: invokevirtual com/auralys/desktop/sync/Snapshot.getSongs ()Ljava/util/List;
   // 0154: bipush 2
   // 0155: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 015a: checkcast com/auralys/desktop/sync/SnapSong
   // 015d: invokevirtual com/auralys/desktop/sync/SnapSong.getTitle ()Ljava/lang/String;
   // 0160: ldc "Lagu \"Tes\" — dengan karakter 日本語 & emoji \ud83c\udfb5"
   // 0162: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0165: aconst_null
   // 0166: bipush 16
   // 0168: aconst_null
   // 0169: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 016c: aload 3
   // 016d: aload 2
   // 016e: ldc "re-serialised JSON has no null fields"
   // 0170: aload 6
   // 0172: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 0175: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 0178: checkcast kotlinx/serialization/SerializationStrategy
   // 017b: aload 7
   // 017d: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 0180: checkcast java/lang/CharSequence
   // 0183: ldc "null"
   // 0185: checkcast java/lang/CharSequence
   // 0188: bipush 0
   // 0189: bipush 2
   // 018a: aconst_null
   // 018b: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 018e: ifne 0195
   // 0191: bipush 1
   // 0192: goto 0196
   // 0195: bipush 0
   // 0196: aconst_null
   // 0197: bipush 16
   // 0199: aconst_null
   // 019a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 019d: bipush 0
   // 019e: istore 9
   // 01a0: new javax/crypto/spec/SecretKeySpec
   // 01a3: dup
   // 01a4: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 01a7: invokevirtual com/auralys/desktop/sync/SyncWire.newKey ()[B
   // 01aa: ldc "AES"
   // 01ac: invokespecial javax/crypto/spec/SecretKeySpec.<init> ([BLjava/lang/String;)V
   // 01af: astore 10
   // 01b1: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 01b4: aload 10
   // 01b6: bipush 1
   // 01b7: lconst_0
   // 01b8: ldc "{\"t\":\"hello\"}"
   // 01ba: invokevirtual com/auralys/desktop/sync/SyncWire.seal (Ljavax/crypto/spec/SecretKeySpec;IJLjava/lang/String;)[B
   // 01bd: astore 11
   // 01bf: aload 3
   // 01c0: aload 2
   // 01c1: ldc "frame round trip"
   // 01c3: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 01c6: aload 10
   // 01c8: bipush 1
   // 01c9: lconst_0
   // 01ca: aload 11
   // 01cc: invokevirtual com/auralys/desktop/sync/SyncWire.open (Ljavax/crypto/spec/SecretKeySpec;IJ[B)Ljava/lang/String;
   // 01cf: ldc "{\"t\":\"hello\"}"
   // 01d1: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 01d4: aconst_null
   // 01d5: bipush 16
   // 01d7: aconst_null
   // 01d8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 01db: aload 3
   // 01dc: aload 2
   // 01dd: ldc "wrong counter fails"
   // 01df: astore 12
   // 01e1: astore 13
   // 01e3: astore 14
   // 01e5: nop
   // 01e6: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 01e9: pop
   // 01ea: bipush 0
   // 01eb: istore 15
   // 01ed: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 01f0: aload 10
   // 01f2: bipush 1
   // 01f3: lconst_1
   // 01f4: aload 11
   // 01f6: invokevirtual com/auralys/desktop/sync/SyncWire.open (Ljavax/crypto/spec/SecretKeySpec;IJ[B)Ljava/lang/String;
   // 01f9: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 01fc: astore 15
   // 01fe: goto 0211
   // 0201: astore 16
   // 0203: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0206: pop
   // 0207: aload 16
   // 0209: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 020c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 020f: astore 15
   // 0211: aload 15
   // 0213: astore 17
   // 0215: aload 14
   // 0217: aload 13
   // 0219: aload 12
   // 021b: aload 17
   // 021d: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 0220: instanceof com/auralys/desktop/sync/SyncAuthException
   // 0223: aconst_null
   // 0224: bipush 16
   // 0226: aconst_null
   // 0227: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 022a: aload 3
   // 022b: aload 2
   // 022c: ldc_w "wrong direction fails"
   // 022f: astore 18
   // 0231: astore 19
   // 0233: astore 17
   // 0235: nop
   // 0236: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0239: pop
   // 023a: bipush 0
   // 023b: istore 15
   // 023d: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 0240: aload 10
   // 0242: bipush 2
   // 0243: lconst_0
   // 0244: aload 11
   // 0246: invokevirtual com/auralys/desktop/sync/SyncWire.open (Ljavax/crypto/spec/SecretKeySpec;IJ[B)Ljava/lang/String;
   // 0249: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 024c: astore 15
   // 024e: goto 0261
   // 0251: astore 16
   // 0253: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0256: pop
   // 0257: aload 16
   // 0259: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 025c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 025f: astore 15
   // 0261: aload 15
   // 0263: astore 20
   // 0265: aload 17
   // 0267: aload 19
   // 0269: aload 18
   // 026b: aload 20
   // 026d: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 0270: instanceof com/auralys/desktop/sync/SyncAuthException
   // 0273: aconst_null
   // 0274: bipush 16
   // 0276: aconst_null
   // 0277: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 027a: aload 11
   // 027c: invokevirtual java/lang/Object.clone ()Ljava/lang/Object;
   // 027f: astore 16
   // 0281: aload 16
   // 0283: checkcast [B
   // 0286: astore 21
   // 0288: bipush 0
   // 0289: istore 22
   // 028b: aload 21
   // 028d: bipush 20
   // 028f: aload 21
   // 0291: bipush 20
   // 0293: baload
   // 0294: bipush 1
   // 0295: ixor
   // 0296: i2b
   // 0297: bastore
   // 0298: aload 16
   // 029a: checkcast [B
   // 029d: astore 15
   // 029f: aload 3
   // 02a0: aload 2
   // 02a1: ldc_w "a flipped bit fails"
   // 02a4: astore 23
   // 02a6: astore 24
   // 02a8: astore 20
   // 02aa: nop
   // 02ab: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 02ae: pop
   // 02af: bipush 0
   // 02b0: istore 16
   // 02b2: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 02b5: aload 10
   // 02b7: bipush 1
   // 02b8: lconst_0
   // 02b9: aload 15
   // 02bb: invokevirtual com/auralys/desktop/sync/SyncWire.open (Ljavax/crypto/spec/SecretKeySpec;IJ[B)Ljava/lang/String;
   // 02be: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 02c1: astore 16
   // 02c3: goto 02d6
   // 02c6: astore 21
   // 02c8: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 02cb: pop
   // 02cc: aload 21
   // 02ce: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 02d1: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 02d4: astore 16
   // 02d6: aload 16
   // 02d8: astore 25
   // 02da: aload 20
   // 02dc: aload 24
   // 02de: aload 23
   // 02e0: aload 25
   // 02e2: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 02e5: instanceof com/auralys/desktop/sync/SyncAuthException
   // 02e8: aconst_null
   // 02e9: bipush 16
   // 02eb: aconst_null
   // 02ec: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 02ef: aload 3
   // 02f0: aload 2
   // 02f1: ldc_w "another key fails"
   // 02f4: astore 26
   // 02f6: astore 27
   // 02f8: astore 25
   // 02fa: nop
   // 02fb: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 02fe: pop
   // 02ff: bipush 0
   // 0300: istore 16
   // 0302: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 0305: new javax/crypto/spec/SecretKeySpec
   // 0308: dup
   // 0309: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 030c: invokevirtual com/auralys/desktop/sync/SyncWire.newKey ()[B
   // 030f: ldc "AES"
   // 0311: invokespecial javax/crypto/spec/SecretKeySpec.<init> ([BLjava/lang/String;)V
   // 0314: bipush 1
   // 0315: lconst_0
   // 0316: aload 11
   // 0318: invokevirtual com/auralys/desktop/sync/SyncWire.open (Ljavax/crypto/spec/SecretKeySpec;IJ[B)Ljava/lang/String;
   // 031b: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 031e: astore 16
   // 0320: goto 0333
   // 0323: astore 21
   // 0325: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 0328: pop
   // 0329: aload 21
   // 032b: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 032e: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 0331: astore 16
   // 0333: aload 16
   // 0335: astore 28
   // 0337: aload 25
   // 0339: aload 27
   // 033b: aload 26
   // 033d: aload 28
   // 033f: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 0342: instanceof com/auralys/desktop/sync/SyncAuthException
   // 0345: aconst_null
   // 0346: bipush 16
   // 0348: aconst_null
   // 0349: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 034c: nop
   // 034d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0350: pop
   // 0351: new com/auralys/desktop/sync/Opts
   // 0354: dup
   // 0355: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$1 (J)J, (Ljava/lang/Long;)Ljava/lang/Long; ]
   // 035a: sipush 15000
   // 035d: bipush 12
   // 035f: ldc2_w 1800000000000
   // 0362: aconst_null
   // 0363: bipush 16
   // 0365: aconst_null
   // 0366: invokespecial com/auralys/desktop/sync/Opts.<init> (Lkotlin/jvm/functions/Function1;IIJLkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0369: astore 9
   // 036b: new com/auralys/desktop/sync/SyncLocal
   // 036e: dup
   // 036f: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0372: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0375: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0378: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 037b: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 037e: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0381: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 0384: astore 10
   // 0386: bipush 0
   // 0387: istore 11
   // 0389: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 038c: aload 10
   // 038e: new com/auralys/desktop/sync/SyncStateData
   // 0391: dup
   // 0392: aconst_null
   // 0393: aconst_null
   // 0394: lconst_0
   // 0395: bipush 7
   // 0397: aconst_null
   // 0398: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 039b: aload 7
   // 039d: aload 9
   // 039f: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 03a2: astore 12
   // 03a4: aload 12
   // 03a6: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 03a9: astore 13
   // 03ab: aload 3
   // 03ac: aload 2
   // 03ad: ldc_w "golden into an empty PC: counts"
   // 03b0: aload 13
   // 03b2: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 03b5: bipush 3
   // 03b6: if_icmpne 03fb
   // 03b9: aload 13
   // 03bb: invokevirtual com/auralys/desktop/sync/SyncCounts.getSongsAddedToPlaylists ()I
   // 03be: bipush 4
   // 03bf: if_icmpne 03fb
   // 03c2: aload 13
   // 03c4: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewLiked ()I
   // 03c7: bipush 2
   // 03c8: if_icmpne 03fb
   // 03cb: aload 13
   // 03cd: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSaved ()I
   // 03d0: bipush 3
   // 03d1: if_icmpne 03fb
   // 03d4: aload 13
   // 03d6: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 03d9: bipush 3
   // 03da: if_icmpne 03fb
   // 03dd: aload 13
   // 03df: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSearches ()I
   // 03e2: bipush 3
   // 03e3: if_icmpne 03fb
   // 03e6: aload 13
   // 03e8: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewDays ()I
   // 03eb: bipush 4
   // 03ec: if_icmpne 03fb
   // 03ef: aload 13
   // 03f1: invokevirtual com/auralys/desktop/sync/SyncCounts.getSkipped ()I
   // 03f4: ifne 03fb
   // 03f7: bipush 1
   // 03f8: goto 03fc
   // 03fb: bipush 0
   // 03fc: aload 13
   // 03fe: invokevirtual com/auralys/desktop/sync/SyncCounts.toString ()Ljava/lang/String;
   // 0401: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 0404: aload 3
   // 0405: aload 2
   // 0406: ldc_w "liked order: the one with a time first"
   // 0409: aload 12
   // 040b: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 040e: invokevirtual com/auralys/desktop/sync/SyncLocal.getLiked ()Ljava/util/List;
   // 0411: checkcast java/lang/Iterable
   // 0414: astore 14
   // 0416: astore 15
   // 0418: astore 16
   // 041a: astore 17
   // 041c: bipush 0
   // 041d: istore 18
   // 041f: aload 14
   // 0421: astore 19
   // 0423: new java/util/ArrayList
   // 0426: dup
   // 0427: aload 14
   // 0429: bipush 10
   // 042b: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 042e: invokespecial java/util/ArrayList.<init> (I)V
   // 0431: checkcast java/util/Collection
   // 0434: astore 20
   // 0436: bipush 0
   // 0437: istore 21
   // 0439: aload 19
   // 043b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0440: astore 22
   // 0442: aload 22
   // 0444: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0449: ifeq 0474
   // 044c: aload 22
   // 044e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0453: astore 23
   // 0455: aload 20
   // 0457: aload 23
   // 0459: checkcast com/auralys/desktop/SavedSong
   // 045c: astore 24
   // 045e: astore 25
   // 0460: bipush 0
   // 0461: istore 26
   // 0463: aload 24
   // 0465: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 0468: aload 25
   // 046a: swap
   // 046b: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0470: pop
   // 0471: goto 0442
   // 0474: aload 20
   // 0476: checkcast java/util/List
   // 0479: nop
   // 047a: astore 25
   // 047c: aload 17
   // 047e: aload 16
   // 0480: aload 15
   // 0482: aload 25
   // 0484: bipush 2
   // 0485: anewarray 97
   // 0488: astore 14
   // 048a: aload 14
   // 048c: bipush 0
   // 048d: ldc_w "dQw4w9WgXcQ"
   // 0490: aastore
   // 0491: aload 14
   // 0493: bipush 1
   // 0494: ldc_w "kJQP7kiw5Fk"
   // 0497: aastore
   // 0498: aload 14
   // 049a: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 049d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 04a0: aconst_null
   // 04a1: bipush 16
   // 04a3: aconst_null
   // 04a4: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 04a7: aload 3
   // 04a8: aload 2
   // 04a9: ldc_w "new playlists keep foreign name, order and createdAt"
   // 04ac: aload 12
   // 04ae: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 04b1: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 04b4: bipush 0
   // 04b5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 04ba: checkcast com/auralys/desktop/UserPlaylist
   // 04bd: invokevirtual com/auralys/desktop/UserPlaylist.getName ()Ljava/lang/String;
   // 04c0: ldc_w "Santai Sore"
   // 04c3: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 04c6: ifeq 0595
   // 04c9: aload 12
   // 04cb: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 04ce: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 04d1: bipush 0
   // 04d2: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 04d7: checkcast com/auralys/desktop/UserPlaylist
   // 04da: invokevirtual com/auralys/desktop/UserPlaylist.getSongs ()Ljava/util/List;
   // 04dd: checkcast java/lang/Iterable
   // 04e0: astore 14
   // 04e2: astore 15
   // 04e4: astore 16
   // 04e6: astore 17
   // 04e8: bipush 0
   // 04e9: istore 18
   // 04eb: aload 14
   // 04ed: astore 19
   // 04ef: new java/util/ArrayList
   // 04f2: dup
   // 04f3: aload 14
   // 04f5: bipush 10
   // 04f7: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 04fa: invokespecial java/util/ArrayList.<init> (I)V
   // 04fd: checkcast java/util/Collection
   // 0500: astore 20
   // 0502: bipush 0
   // 0503: istore 21
   // 0505: aload 19
   // 0507: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 050c: astore 22
   // 050e: aload 22
   // 0510: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0515: ifeq 0540
   // 0518: aload 22
   // 051a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 051f: astore 23
   // 0521: aload 20
   // 0523: aload 23
   // 0525: checkcast com/auralys/desktop/SavedSong
   // 0528: astore 24
   // 052a: astore 25
   // 052c: bipush 0
   // 052d: istore 26
   // 052f: aload 24
   // 0531: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 0534: aload 25
   // 0536: swap
   // 0537: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 053c: pop
   // 053d: goto 050e
   // 0540: aload 20
   // 0542: checkcast java/util/List
   // 0545: nop
   // 0546: astore 25
   // 0548: aload 17
   // 054a: aload 16
   // 054c: aload 15
   // 054e: aload 25
   // 0550: bipush 3
   // 0551: anewarray 97
   // 0554: astore 14
   // 0556: aload 14
   // 0558: bipush 0
   // 0559: ldc_w "dQw4w9WgXcQ"
   // 055c: aastore
   // 055d: aload 14
   // 055f: bipush 1
   // 0560: ldc_w "kJQP7kiw5Fk"
   // 0563: aastore
   // 0564: aload 14
   // 0566: bipush 2
   // 0567: ldc_w "9bZkp7q19f0"
   // 056a: aastore
   // 056b: aload 14
   // 056d: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0570: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0573: ifeq 0595
   // 0576: aload 12
   // 0578: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 057b: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 057e: bipush 0
   // 057f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0584: checkcast com/auralys/desktop/UserPlaylist
   // 0587: invokevirtual com/auralys/desktop/UserPlaylist.getCreatedAt ()J
   // 058a: ldc2_w 1793000000000
   // 058d: lcmp
   // 058e: ifne 0595
   // 0591: bipush 1
   // 0592: goto 0596
   // 0595: bipush 0
   // 0596: aconst_null
   // 0597: bipush 16
   // 0599: aconst_null
   // 059a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 059d: aload 3
   // 059e: aload 2
   // 059f: ldc_w "events newest first"
   // 05a2: aload 12
   // 05a4: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 05a7: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 05aa: checkcast java/lang/Iterable
   // 05ad: astore 14
   // 05af: astore 15
   // 05b1: astore 16
   // 05b3: astore 17
   // 05b5: bipush 0
   // 05b6: istore 18
   // 05b8: aload 14
   // 05ba: astore 19
   // 05bc: new java/util/ArrayList
   // 05bf: dup
   // 05c0: aload 14
   // 05c2: bipush 10
   // 05c4: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 05c7: invokespecial java/util/ArrayList.<init> (I)V
   // 05ca: checkcast java/util/Collection
   // 05cd: astore 20
   // 05cf: bipush 0
   // 05d0: istore 21
   // 05d2: aload 19
   // 05d4: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 05d9: astore 22
   // 05db: aload 22
   // 05dd: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 05e2: ifeq 0610
   // 05e5: aload 22
   // 05e7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 05ec: astore 23
   // 05ee: aload 20
   // 05f0: aload 23
   // 05f2: checkcast com/auralys/desktop/PlayEvent
   // 05f5: astore 24
   // 05f7: astore 25
   // 05f9: bipush 0
   // 05fa: istore 26
   // 05fc: aload 24
   // 05fe: invokevirtual com/auralys/desktop/PlayEvent.getAt ()J
   // 0601: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 0604: aload 25
   // 0606: swap
   // 0607: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 060c: pop
   // 060d: goto 05db
   // 0610: aload 20
   // 0612: checkcast java/util/List
   // 0615: nop
   // 0616: astore 25
   // 0618: aload 17
   // 061a: aload 16
   // 061c: aload 15
   // 061e: aload 25
   // 0620: bipush 3
   // 0621: anewarray 443
   // 0624: astore 14
   // 0626: aload 14
   // 0628: bipush 0
   // 0629: ldc2_w 1793875000000
   // 062c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 062f: aastore
   // 0630: aload 14
   // 0632: bipush 1
   // 0633: ldc2_w 1793873000123
   // 0636: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 0639: aastore
   // 063a: aload 14
   // 063c: bipush 2
   // 063d: ldc2_w 1793870000000
   // 0640: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 0643: aastore
   // 0644: aload 14
   // 0646: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0649: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 064c: aconst_null
   // 064d: bipush 16
   // 064f: aconst_null
   // 0650: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0653: aload 3
   // 0654: aload 2
   // 0655: ldc_w "event meta comes from the song list"
   // 0658: aload 12
   // 065a: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 065d: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 0660: bipush 0
   // 0661: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0666: checkcast com/auralys/desktop/PlayEvent
   // 0669: invokevirtual com/auralys/desktop/PlayEvent.getTitle ()Ljava/lang/String;
   // 066c: ldc_w "Despacito (feat. Daddy Yankee)"
   // 066f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0672: ifeq 0696
   // 0675: aload 12
   // 0677: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 067a: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 067d: bipush 2
   // 067e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0683: checkcast com/auralys/desktop/PlayEvent
   // 0686: invokevirtual com/auralys/desktop/PlayEvent.getArtistId ()Ljava/lang/String;
   // 0689: ldc_w "UCuAXFkgsw1L7xaCfnd5JJOw"
   // 068c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 068f: ifeq 0696
   // 0692: bipush 1
   // 0693: goto 0697
   // 0696: bipush 0
   // 0697: aconst_null
   // 0698: bipush 16
   // 069a: aconst_null
   // 069b: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 069e: aload 3
   // 069f: aload 2
   // 06a0: ldc_w "link map holds the three sids + browseId"
   // 06a3: aload 12
   // 06a5: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 06a8: invokevirtual com/auralys/desktop/sync/SyncStateData.getLinks ()Ljava/util/List;
   // 06ab: checkcast java/lang/Iterable
   // 06ae: astore 14
   // 06b0: astore 15
   // 06b2: astore 16
   // 06b4: astore 17
   // 06b6: bipush 0
   // 06b7: istore 18
   // 06b9: aload 14
   // 06bb: astore 19
   // 06bd: new java/util/ArrayList
   // 06c0: dup
   // 06c1: aload 14
   // 06c3: bipush 10
   // 06c5: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 06c8: invokespecial java/util/ArrayList.<init> (I)V
   // 06cb: checkcast java/util/Collection
   // 06ce: astore 20
   // 06d0: bipush 0
   // 06d1: istore 21
   // 06d3: aload 19
   // 06d5: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 06da: astore 22
   // 06dc: aload 22
   // 06de: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 06e3: ifeq 070e
   // 06e6: aload 22
   // 06e8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 06ed: astore 23
   // 06ef: aload 20
   // 06f1: aload 23
   // 06f3: checkcast com/auralys/desktop/sync/PlaylistLink
   // 06f6: astore 24
   // 06f8: astore 25
   // 06fa: bipush 0
   // 06fb: istore 26
   // 06fd: aload 24
   // 06ff: invokevirtual com/auralys/desktop/sync/PlaylistLink.getSid ()Ljava/lang/String;
   // 0702: aload 25
   // 0704: swap
   // 0705: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 070a: pop
   // 070b: goto 06dc
   // 070e: aload 20
   // 0710: checkcast java/util/List
   // 0713: nop
   // 0714: astore 25
   // 0716: aload 17
   // 0718: aload 16
   // 071a: aload 15
   // 071c: aload 25
   // 071e: checkcast java/lang/Iterable
   // 0721: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 0724: bipush 3
   // 0725: anewarray 97
   // 0728: astore 14
   // 072a: aload 14
   // 072c: bipush 0
   // 072d: ldc_w "LPabcdefgh"
   // 0730: aastore
   // 0731: aload 14
   // 0733: bipush 1
   // 0734: ldc_w "pl-1793100000000"
   // 0737: aastore
   // 0738: aload 14
   // 073a: bipush 2
   // 073b: ldc_w "LPonline01"
   // 073e: aastore
   // 073f: aload 14
   // 0741: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 0744: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0747: ifeq 07c3
   // 074a: aload 12
   // 074c: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 074f: invokevirtual com/auralys/desktop/sync/SyncStateData.getLinks ()Ljava/util/List;
   // 0752: checkcast java/lang/Iterable
   // 0755: astore 14
   // 0757: astore 15
   // 0759: astore 16
   // 075b: astore 17
   // 075d: bipush 0
   // 075e: istore 18
   // 0760: aload 14
   // 0762: instanceof java/util/Collection
   // 0765: ifeq 0779
   // 0768: aload 14
   // 076a: checkcast java/util/Collection
   // 076d: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0772: ifeq 0779
   // 0775: bipush 0
   // 0776: goto 07b2
   // 0779: aload 14
   // 077b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0780: astore 19
   // 0782: aload 19
   // 0784: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0789: ifeq 07b1
   // 078c: aload 19
   // 078e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0793: astore 20
   // 0795: aload 20
   // 0797: checkcast com/auralys/desktop/sync/PlaylistLink
   // 079a: astore 21
   // 079c: bipush 0
   // 079d: istore 22
   // 079f: aload 21
   // 07a1: invokevirtual com/auralys/desktop/sync/PlaylistLink.getBrowseId ()Ljava/lang/String;
   // 07a4: ldc_w "VLPLabcdefghijklmnop"
   // 07a7: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 07aa: ifeq 0782
   // 07ad: bipush 1
   // 07ae: goto 07b2
   // 07b1: bipush 0
   // 07b2: istore 25
   // 07b4: aload 17
   // 07b6: aload 16
   // 07b8: aload 15
   // 07ba: iload 25
   // 07bc: ifeq 07c3
   // 07bf: bipush 1
   // 07c0: goto 07c4
   // 07c3: bipush 0
   // 07c4: aconst_null
   // 07c5: bipush 16
   // 07c7: aconst_null
   // 07c8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 07cb: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 07ce: aload 12
   // 07d0: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 07d3: aload 12
   // 07d5: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 07d8: aload 7
   // 07da: aload 9
   // 07dc: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 07df: astore 14
   // 07e1: aload 3
   // 07e2: aload 2
   // 07e3: ldc_w "second run of the same merge: nothing new (idempotent)"
   // 07e6: aload 14
   // 07e8: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 07eb: invokevirtual com/auralys/desktop/sync/SyncCounts.getNothingNew ()Z
   // 07ee: ifeq 0800
   // 07f1: aload 14
   // 07f3: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 07f6: invokevirtual com/auralys/desktop/sync/SyncCounts.getSkipped ()I
   // 07f9: ifne 0800
   // 07fc: bipush 1
   // 07fd: goto 0801
   // 0800: bipush 0
   // 0801: aload 14
   // 0803: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0806: invokevirtual com/auralys/desktop/sync/SyncCounts.toString ()Ljava/lang/String;
   // 0809: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 080c: aload 3
   // 080d: aload 2
   // 080e: ldc_w "second run changes no data"
   // 0811: aload 14
   // 0813: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0816: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0819: aload 12
   // 081b: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 081e: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0821: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0824: ifeq 0867
   // 0827: aload 14
   // 0829: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 082c: invokevirtual com/auralys/desktop/sync/SyncLocal.getLiked ()Ljava/util/List;
   // 082f: aload 12
   // 0831: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0834: invokevirtual com/auralys/desktop/sync/SyncLocal.getLiked ()Ljava/util/List;
   // 0837: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 083a: ifeq 0867
   // 083d: aload 14
   // 083f: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0842: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 0845: aload 12
   // 0847: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 084a: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 084d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0850: ifeq 0867
   // 0853: aload 14
   // 0855: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 0858: aload 12
   // 085a: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 085d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0860: ifeq 0867
   // 0863: bipush 1
   // 0864: goto 0868
   // 0867: bipush 0
   // 0868: aconst_null
   // 0869: bipush 16
   // 086b: aconst_null
   // 086c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 086f: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0872: aload 12
   // 0874: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0877: aload 12
   // 0879: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 087c: lconst_1
   // 087d: invokevirtual com/auralys/desktop/sync/SyncMerge.buildSnapshot (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;J)Lcom/auralys/desktop/sync/Snapshot;
   // 0880: astore 18
   // 0882: aload 3
   // 0883: aload 2
   // 0884: ldc_w "snapshot back: platform, songs, sids, browseId"
   // 0887: aload 18
   // 0889: invokevirtual com/auralys/desktop/sync/Snapshot.getPlatform ()Ljava/lang/String;
   // 088c: ldc_w "windows"
   // 088f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0892: ifeq 095f
   // 0895: aload 18
   // 0897: invokevirtual com/auralys/desktop/sync/Snapshot.getSongs ()Ljava/util/List;
   // 089a: invokeinterface java/util/List.size ()I 1
   // 089f: bipush 3
   // 08a0: if_icmpne 095f
   // 08a3: aload 18
   // 08a5: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 08a8: checkcast java/lang/Iterable
   // 08ab: astore 19
   // 08ad: astore 15
   // 08af: astore 16
   // 08b1: astore 17
   // 08b3: bipush 0
   // 08b4: istore 20
   // 08b6: aload 19
   // 08b8: astore 21
   // 08ba: new java/util/ArrayList
   // 08bd: dup
   // 08be: aload 19
   // 08c0: bipush 10
   // 08c2: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 08c5: invokespecial java/util/ArrayList.<init> (I)V
   // 08c8: checkcast java/util/Collection
   // 08cb: astore 22
   // 08cd: bipush 0
   // 08ce: istore 23
   // 08d0: aload 21
   // 08d2: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 08d7: astore 24
   // 08d9: aload 24
   // 08db: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 08e0: ifeq 090b
   // 08e3: aload 24
   // 08e5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 08ea: astore 26
   // 08ec: aload 22
   // 08ee: aload 26
   // 08f0: checkcast com/auralys/desktop/sync/SnapPlaylist
   // 08f3: astore 27
   // 08f5: astore 25
   // 08f7: bipush 0
   // 08f8: istore 28
   // 08fa: aload 27
   // 08fc: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getSid ()Ljava/lang/String;
   // 08ff: aload 25
   // 0901: swap
   // 0902: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0907: pop
   // 0908: goto 08d9
   // 090b: aload 22
   // 090d: checkcast java/util/List
   // 0910: nop
   // 0911: astore 25
   // 0913: aload 17
   // 0915: aload 16
   // 0917: aload 15
   // 0919: aload 25
   // 091b: bipush 3
   // 091c: anewarray 97
   // 091f: astore 19
   // 0921: aload 19
   // 0923: bipush 0
   // 0924: ldc_w "LPabcdefgh"
   // 0927: aastore
   // 0928: aload 19
   // 092a: bipush 1
   // 092b: ldc_w "pl-1793100000000"
   // 092e: aastore
   // 092f: aload 19
   // 0931: bipush 2
   // 0932: ldc_w "LPonline01"
   // 0935: aastore
   // 0936: aload 19
   // 0938: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 093b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 093e: ifeq 095f
   // 0941: aload 18
   // 0943: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 0946: bipush 2
   // 0947: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 094c: checkcast com/auralys/desktop/sync/SnapPlaylist
   // 094f: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getBrowseId ()Ljava/lang/String;
   // 0952: ldc_w "VLPLabcdefghijklmnop"
   // 0955: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0958: ifeq 095f
   // 095b: bipush 1
   // 095c: goto 0960
   // 095f: bipush 0
   // 0960: aconst_null
   // 0961: bipush 16
   // 0963: aconst_null
   // 0964: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0967: aload 3
   // 0968: aload 2
   // 0969: ldc_w "snapshot back: liked time echoed, events, searches, days"
   // 096c: aload 18
   // 096e: invokevirtual com/auralys/desktop/sync/Snapshot.getLiked ()Ljava/util/List;
   // 0971: bipush 0
   // 0972: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0977: checkcast com/auralys/desktop/sync/SnapLiked
   // 097a: invokevirtual com/auralys/desktop/sync/SnapLiked.getAt ()Ljava/lang/Long;
   // 097d: ldc2_w 1793800000000
   // 0980: lstore 29
   // 0982: dup
   // 0983: ifnonnull 098a
   // 0986: pop
   // 0987: goto 09d7
   // 098a: invokevirtual java/lang/Long.longValue ()J
   // 098d: lload 29
   // 098f: lcmp
   // 0990: ifne 09d7
   // 0993: aload 18
   // 0995: invokevirtual com/auralys/desktop/sync/Snapshot.getLiked ()Ljava/util/List;
   // 0998: bipush 1
   // 0999: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 099e: checkcast com/auralys/desktop/sync/SnapLiked
   // 09a1: invokevirtual com/auralys/desktop/sync/SnapLiked.getAt ()Ljava/lang/Long;
   // 09a4: ifnonnull 09d7
   // 09a7: aload 18
   // 09a9: invokevirtual com/auralys/desktop/sync/Snapshot.getEvents ()Ljava/util/List;
   // 09ac: invokeinterface java/util/List.size ()I 1
   // 09b1: bipush 3
   // 09b2: if_icmpne 09d7
   // 09b5: aload 18
   // 09b7: invokevirtual com/auralys/desktop/sync/Snapshot.getSearches ()Ljava/util/List;
   // 09ba: aload 7
   // 09bc: invokevirtual com/auralys/desktop/sync/Snapshot.getSearches ()Ljava/util/List;
   // 09bf: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 09c2: ifeq 09d7
   // 09c5: aload 18
   // 09c7: invokevirtual com/auralys/desktop/sync/Snapshot.getDays ()Ljava/util/List;
   // 09ca: invokeinterface java/util/List.size ()I 1
   // 09cf: bipush 4
   // 09d0: if_icmpne 09d7
   // 09d3: bipush 1
   // 09d4: goto 09d8
   // 09d7: bipush 0
   // 09d8: aconst_null
   // 09d9: bipush 16
   // 09db: aconst_null
   // 09dc: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 09df: aload 6
   // 09e1: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 09e4: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 09e7: checkcast kotlinx/serialization/SerializationStrategy
   // 09ea: aload 18
   // 09ec: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 09ef: astore 19
   // 09f1: aload 3
   // 09f2: aload 2
   // 09f3: ldc_w "snapshot back parses again and has no nulls"
   // 09f6: aload 6
   // 09f8: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 09fb: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 09fe: checkcast kotlinx/serialization/DeserializationStrategy
   // 0a01: aload 19
   // 0a03: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 0a06: aload 18
   // 0a08: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0a0b: ifeq 0a25
   // 0a0e: aload 19
   // 0a10: checkcast java/lang/CharSequence
   // 0a13: ldc "null"
   // 0a15: checkcast java/lang/CharSequence
   // 0a18: bipush 0
   // 0a19: bipush 2
   // 0a1a: aconst_null
   // 0a1b: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 0a1e: ifne 0a25
   // 0a21: bipush 1
   // 0a22: goto 0a26
   // 0a25: bipush 0
   // 0a26: aconst_null
   // 0a27: bipush 16
   // 0a29: aconst_null
   // 0a2a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a2d: nop
   // 0a2e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0a31: pop
   // 0a32: bipush 0
   // 0a33: istore 11
   // 0a35: new com/auralys/desktop/sync/SyncLocal
   // 0a38: dup
   // 0a39: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0a3c: new com/auralys/desktop/UserPlaylist
   // 0a3f: dup
   // 0a40: ldc_w "pl-9"
   // 0a43: ldc_w "Mix Lama"
   // 0a46: ldc_w "A1"
   // 0a49: aconst_null
   // 0a4a: bipush 2
   // 0a4b: aconst_null
   // 0a4c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$song$default (Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/auralys/desktop/SavedSong;
   // 0a4f: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0a52: ldc2_w 5
   // 0a55: invokespecial com/auralys/desktop/UserPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/util/List;J)V
   // 0a58: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0a5b: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0a5e: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0a61: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0a64: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0a67: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 0a6a: astore 12
   // 0a6c: new com/auralys/desktop/sync/SyncStateData
   // 0a6f: dup
   // 0a70: new com/auralys/desktop/sync/PlaylistLink
   // 0a73: dup
   // 0a74: ldc_w "pl-9"
   // 0a77: ldc_w "LPabcdefgh"
   // 0a7a: aconst_null
   // 0a7b: bipush 4
   // 0a7c: aconst_null
   // 0a7d: invokespecial com/auralys/desktop/sync/PlaylistLink.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0a80: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0a83: aconst_null
   // 0a84: lconst_0
   // 0a85: bipush 6
   // 0a87: aconst_null
   // 0a88: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0a8b: astore 13
   // 0a8d: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0a90: aload 12
   // 0a92: aload 13
   // 0a94: aload 7
   // 0a96: aload 7
   // 0a98: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 0a9b: bipush 0
   // 0a9c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0aa1: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0aa4: aconst_null
   // 0aa5: aconst_null
   // 0aa6: aconst_null
   // 0aa7: aconst_null
   // 0aa8: aconst_null
   // 0aa9: aconst_null
   // 0aaa: sipush 252
   // 0aad: aconst_null
   // 0aae: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 0ab1: aload 9
   // 0ab3: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 0ab6: astore 14
   // 0ab8: aload 14
   // 0aba: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0abd: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0ac0: invokestatic kotlin/collections/CollectionsKt.single (Ljava/util/List;)Ljava/lang/Object;
   // 0ac3: checkcast com/auralys/desktop/UserPlaylist
   // 0ac6: astore 15
   // 0ac8: aload 3
   // 0ac9: aload 2
   // 0aca: ldc_w "match by sid: no new playlist, local name kept, local songs first then foreign"
   // 0acd: aload 14
   // 0acf: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0ad2: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 0ad5: ifne 0b9b
   // 0ad8: aload 14
   // 0ada: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0add: invokevirtual com/auralys/desktop/sync/SyncCounts.getPlaylistsExtended ()I
   // 0ae0: bipush 1
   // 0ae1: if_icmpne 0b9b
   // 0ae4: aload 15
   // 0ae6: invokevirtual com/auralys/desktop/UserPlaylist.getName ()Ljava/lang/String;
   // 0ae9: ldc_w "Mix Lama"
   // 0aec: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0aef: ifeq 0b9b
   // 0af2: aload 15
   // 0af4: invokevirtual com/auralys/desktop/UserPlaylist.getSongs ()Ljava/util/List;
   // 0af7: checkcast java/lang/Iterable
   // 0afa: astore 16
   // 0afc: astore 17
   // 0afe: astore 18
   // 0b00: astore 19
   // 0b02: bipush 0
   // 0b03: istore 20
   // 0b05: aload 16
   // 0b07: astore 21
   // 0b09: new java/util/ArrayList
   // 0b0c: dup
   // 0b0d: aload 16
   // 0b0f: bipush 10
   // 0b11: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0b14: invokespecial java/util/ArrayList.<init> (I)V
   // 0b17: checkcast java/util/Collection
   // 0b1a: astore 22
   // 0b1c: bipush 0
   // 0b1d: istore 23
   // 0b1f: aload 21
   // 0b21: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0b26: astore 24
   // 0b28: aload 24
   // 0b2a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0b2f: ifeq 0b5a
   // 0b32: aload 24
   // 0b34: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0b39: astore 25
   // 0b3b: aload 22
   // 0b3d: aload 25
   // 0b3f: checkcast com/auralys/desktop/SavedSong
   // 0b42: astore 26
   // 0b44: astore 27
   // 0b46: bipush 0
   // 0b47: istore 28
   // 0b49: aload 26
   // 0b4b: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 0b4e: aload 27
   // 0b50: swap
   // 0b51: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0b56: pop
   // 0b57: goto 0b28
   // 0b5a: aload 22
   // 0b5c: checkcast java/util/List
   // 0b5f: nop
   // 0b60: astore 27
   // 0b62: aload 19
   // 0b64: aload 18
   // 0b66: aload 17
   // 0b68: aload 27
   // 0b6a: bipush 4
   // 0b6b: anewarray 97
   // 0b6e: astore 16
   // 0b70: aload 16
   // 0b72: bipush 0
   // 0b73: ldc_w "A1"
   // 0b76: aastore
   // 0b77: aload 16
   // 0b79: bipush 1
   // 0b7a: ldc_w "dQw4w9WgXcQ"
   // 0b7d: aastore
   // 0b7e: aload 16
   // 0b80: bipush 2
   // 0b81: ldc_w "kJQP7kiw5Fk"
   // 0b84: aastore
   // 0b85: aload 16
   // 0b87: bipush 3
   // 0b88: ldc_w "9bZkp7q19f0"
   // 0b8b: aastore
   // 0b8c: aload 16
   // 0b8e: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0b91: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0b94: ifeq 0b9b
   // 0b97: bipush 1
   // 0b98: goto 0b9c
   // 0b9b: bipush 0
   // 0b9c: aconst_null
   // 0b9d: bipush 16
   // 0b9f: aconst_null
   // 0ba0: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0ba3: nop
   // 0ba4: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0ba7: pop
   // 0ba8: bipush 0
   // 0ba9: istore 11
   // 0bab: new com/auralys/desktop/sync/SyncLocal
   // 0bae: dup
   // 0baf: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0bb2: new com/auralys/desktop/UserPlaylist
   // 0bb5: dup
   // 0bb6: ldc_w "pl-5"
   // 0bb9: ldc_w "  santai SORE "
   // 0bbc: ldc_w "kJQP7kiw5Fk"
   // 0bbf: ldc_w "Despacito (feat. Daddy Yankee)"
   // 0bc2: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$song (Ljava/lang/String;Ljava/lang/String;)Lcom/auralys/desktop/SavedSong;
   // 0bc5: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0bc8: ldc2_w 5
   // 0bcb: invokespecial com/auralys/desktop/UserPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/util/List;J)V
   // 0bce: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0bd1: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0bd4: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0bd7: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0bda: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0bdd: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 0be0: astore 12
   // 0be2: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0be5: aload 12
   // 0be7: new com/auralys/desktop/sync/SyncStateData
   // 0bea: dup
   // 0beb: aconst_null
   // 0bec: aconst_null
   // 0bed: lconst_0
   // 0bee: bipush 7
   // 0bf0: aconst_null
   // 0bf1: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0bf4: aload 7
   // 0bf6: aload 7
   // 0bf8: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 0bfb: bipush 0
   // 0bfc: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0c01: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0c04: aconst_null
   // 0c05: aconst_null
   // 0c06: aconst_null
   // 0c07: aconst_null
   // 0c08: aconst_null
   // 0c09: aconst_null
   // 0c0a: sipush 252
   // 0c0d: aconst_null
   // 0c0e: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 0c11: aload 9
   // 0c13: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 0c16: astore 13
   // 0c18: aload 13
   // 0c1a: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0c1d: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0c20: invokestatic kotlin/collections/CollectionsKt.single (Ljava/util/List;)Ljava/lang/Object;
   // 0c23: checkcast com/auralys/desktop/UserPlaylist
   // 0c26: astore 14
   // 0c28: aload 3
   // 0c29: aload 2
   // 0c2a: ldc_w "match by name: merged, missing foreign songs appended in foreign order"
   // 0c2d: aload 13
   // 0c2f: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0c32: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 0c35: ifne 0cda
   // 0c38: aload 14
   // 0c3a: invokevirtual com/auralys/desktop/UserPlaylist.getSongs ()Ljava/util/List;
   // 0c3d: checkcast java/lang/Iterable
   // 0c40: astore 15
   // 0c42: astore 16
   // 0c44: astore 17
   // 0c46: astore 18
   // 0c48: bipush 0
   // 0c49: istore 19
   // 0c4b: aload 15
   // 0c4d: astore 20
   // 0c4f: new java/util/ArrayList
   // 0c52: dup
   // 0c53: aload 15
   // 0c55: bipush 10
   // 0c57: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0c5a: invokespecial java/util/ArrayList.<init> (I)V
   // 0c5d: checkcast java/util/Collection
   // 0c60: astore 21
   // 0c62: bipush 0
   // 0c63: istore 22
   // 0c65: aload 20
   // 0c67: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0c6c: astore 23
   // 0c6e: aload 23
   // 0c70: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0c75: ifeq 0ca0
   // 0c78: aload 23
   // 0c7a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0c7f: astore 24
   // 0c81: aload 21
   // 0c83: aload 24
   // 0c85: checkcast com/auralys/desktop/SavedSong
   // 0c88: astore 25
   // 0c8a: astore 26
   // 0c8c: bipush 0
   // 0c8d: istore 27
   // 0c8f: aload 25
   // 0c91: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 0c94: aload 26
   // 0c96: swap
   // 0c97: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0c9c: pop
   // 0c9d: goto 0c6e
   // 0ca0: aload 21
   // 0ca2: checkcast java/util/List
   // 0ca5: nop
   // 0ca6: astore 26
   // 0ca8: aload 18
   // 0caa: aload 17
   // 0cac: aload 16
   // 0cae: aload 26
   // 0cb0: bipush 3
   // 0cb1: anewarray 97
   // 0cb4: astore 15
   // 0cb6: aload 15
   // 0cb8: bipush 0
   // 0cb9: ldc_w "kJQP7kiw5Fk"
   // 0cbc: aastore
   // 0cbd: aload 15
   // 0cbf: bipush 1
   // 0cc0: ldc_w "dQw4w9WgXcQ"
   // 0cc3: aastore
   // 0cc4: aload 15
   // 0cc6: bipush 2
   // 0cc7: ldc_w "9bZkp7q19f0"
   // 0cca: aastore
   // 0ccb: aload 15
   // 0ccd: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0cd0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0cd3: ifeq 0cda
   // 0cd6: bipush 1
   // 0cd7: goto 0cdb
   // 0cda: bipush 0
   // 0cdb: aconst_null
   // 0cdc: bipush 16
   // 0cde: aconst_null
   // 0cdf: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0ce2: aload 3
   // 0ce3: aload 2
   // 0ce4: ldc_w "match by name creates the map entry"
   // 0ce7: aload 13
   // 0ce9: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 0cec: invokevirtual com/auralys/desktop/sync/SyncStateData.getLinks ()Ljava/util/List;
   // 0cef: invokestatic kotlin/collections/CollectionsKt.single (Ljava/util/List;)Ljava/lang/Object;
   // 0cf2: checkcast com/auralys/desktop/sync/PlaylistLink
   // 0cf5: astore 19
   // 0cf7: astore 16
   // 0cf9: astore 17
   // 0cfb: astore 18
   // 0cfd: bipush 0
   // 0cfe: istore 20
   // 0d00: aload 19
   // 0d02: invokevirtual com/auralys/desktop/sync/PlaylistLink.getLocal ()Ljava/lang/String;
   // 0d05: ldc_w "pl-5"
   // 0d08: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0d0b: ifeq 0d20
   // 0d0e: aload 19
   // 0d10: invokevirtual com/auralys/desktop/sync/PlaylistLink.getSid ()Ljava/lang/String;
   // 0d13: ldc_w "LPabcdefgh"
   // 0d16: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0d19: ifeq 0d20
   // 0d1c: bipush 1
   // 0d1d: goto 0d21
   // 0d20: bipush 0
   // 0d21: istore 26
   // 0d23: aload 18
   // 0d25: aload 17
   // 0d27: aload 16
   // 0d29: iload 26
   // 0d2b: nop
   // 0d2c: aconst_null
   // 0d2d: bipush 16
   // 0d2f: aconst_null
   // 0d30: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0d33: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0d36: aload 13
   // 0d38: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0d3b: aload 13
   // 0d3d: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 0d40: aload 7
   // 0d42: aload 7
   // 0d44: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 0d47: bipush 0
   // 0d48: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0d4d: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0d50: aconst_null
   // 0d51: aconst_null
   // 0d52: aconst_null
   // 0d53: aconst_null
   // 0d54: aconst_null
   // 0d55: aconst_null
   // 0d56: sipush 252
   // 0d59: aconst_null
   // 0d5a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 0d5d: aload 9
   // 0d5f: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 0d62: astore 15
   // 0d64: aload 3
   // 0d65: aload 2
   // 0d66: ldc_w "after the name match the next run is idempotent"
   // 0d69: aload 15
   // 0d6b: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0d6e: invokevirtual com/auralys/desktop/sync/SyncCounts.getNothingNew ()Z
   // 0d71: aconst_null
   // 0d72: bipush 16
   // 0d74: aconst_null
   // 0d75: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0d78: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0d7b: aload 12
   // 0d7d: new com/auralys/desktop/sync/SyncStateData
   // 0d80: dup
   // 0d81: new com/auralys/desktop/sync/PlaylistLink
   // 0d84: dup
   // 0d85: ldc_w "pl-5"
   // 0d88: ldc_w "OTHER"
   // 0d8b: aconst_null
   // 0d8c: bipush 4
   // 0d8d: aconst_null
   // 0d8e: invokespecial com/auralys/desktop/sync/PlaylistLink.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0d91: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0d94: aconst_null
   // 0d95: lconst_0
   // 0d96: bipush 6
   // 0d98: aconst_null
   // 0d99: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0d9c: aload 7
   // 0d9e: aload 7
   // 0da0: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 0da3: bipush 0
   // 0da4: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0da9: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0dac: aconst_null
   // 0dad: aconst_null
   // 0dae: aconst_null
   // 0daf: aconst_null
   // 0db0: aconst_null
   // 0db1: aconst_null
   // 0db2: sipush 252
   // 0db5: aconst_null
   // 0db6: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 0db9: aload 9
   // 0dbb: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 0dbe: astore 19
   // 0dc0: aload 3
   // 0dc1: aload 2
   // 0dc2: ldc_w "a mapped local playlist is not taken by name"
   // 0dc5: aload 19
   // 0dc7: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0dca: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 0dcd: bipush 1
   // 0dce: if_icmpne 0de6
   // 0dd1: aload 19
   // 0dd3: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0dd6: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0dd9: invokeinterface java/util/List.size ()I 1
   // 0dde: bipush 2
   // 0ddf: if_icmpne 0de6
   // 0de2: bipush 1
   // 0de3: goto 0de7
   // 0de6: bipush 0
   // 0de7: aconst_null
   // 0de8: bipush 16
   // 0dea: aconst_null
   // 0deb: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0dee: nop
   // 0def: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0df2: pop
   // 0df3: bipush 0
   // 0df4: istore 11
   // 0df6: new com/auralys/desktop/sync/SyncLocal
   // 0df9: dup
   // 0dfa: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0dfd: new com/auralys/desktop/UserPlaylist
   // 0e00: dup
   // 0e01: ldc_w "pl-7"
   // 0e04: ldc_w "Beda Nama"
   // 0e07: ldc_w "A1"
   // 0e0a: aconst_null
   // 0e0b: bipush 2
   // 0e0c: aconst_null
   // 0e0d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$song$default (Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/auralys/desktop/SavedSong;
   // 0e10: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0e13: ldc2_w 5
   // 0e16: invokespecial com/auralys/desktop/UserPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/util/List;J)V
   // 0e19: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0e1c: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0e1f: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0e22: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0e25: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0e28: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 0e2b: astore 12
   // 0e2d: new com/auralys/desktop/sync/SyncStateData
   // 0e30: dup
   // 0e31: new com/auralys/desktop/sync/PlaylistLink
   // 0e34: dup
   // 0e35: ldc_w "pl-7"
   // 0e38: ldc_w "LPold"
   // 0e3b: ldc_w "PLabcdefghijklmnop"
   // 0e3e: invokespecial com/auralys/desktop/sync/PlaylistLink.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
   // 0e41: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0e44: aconst_null
   // 0e45: lconst_0
   // 0e46: bipush 6
   // 0e48: aconst_null
   // 0e49: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0e4c: astore 13
   // 0e4e: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0e51: aload 12
   // 0e53: aload 13
   // 0e55: aload 7
   // 0e57: aload 7
   // 0e59: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 0e5c: bipush 2
   // 0e5d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0e62: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0e65: aconst_null
   // 0e66: aconst_null
   // 0e67: aconst_null
   // 0e68: aconst_null
   // 0e69: aconst_null
   // 0e6a: aconst_null
   // 0e6b: sipush 252
   // 0e6e: aconst_null
   // 0e6f: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 0e72: aload 9
   // 0e74: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 0e77: astore 14
   // 0e79: aload 3
   // 0e7a: aload 2
   // 0e7b: ldc_w "match by browseId (VL prefix ignored): no second copy"
   // 0e7e: aload 14
   // 0e80: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0e83: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 0e86: ifne 0f50
   // 0e89: aload 14
   // 0e8b: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 0e8e: invokevirtual com/auralys/desktop/sync/SyncCounts.getPlaylistsExtended ()I
   // 0e91: bipush 1
   // 0e92: if_icmpne 0f50
   // 0e95: aload 14
   // 0e97: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0e9a: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0e9d: invokeinterface java/util/List.size ()I 1
   // 0ea2: bipush 1
   // 0ea3: if_icmpne 0f50
   // 0ea6: aload 14
   // 0ea8: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 0eab: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 0eae: bipush 0
   // 0eaf: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
   // 0eb4: checkcast com/auralys/desktop/UserPlaylist
   // 0eb7: invokevirtual com/auralys/desktop/UserPlaylist.getSongs ()Ljava/util/List;
   // 0eba: checkcast java/lang/Iterable
   // 0ebd: astore 15
   // 0ebf: astore 16
   // 0ec1: astore 17
   // 0ec3: astore 18
   // 0ec5: bipush 0
   // 0ec6: istore 19
   // 0ec8: aload 15
   // 0eca: astore 20
   // 0ecc: new java/util/ArrayList
   // 0ecf: dup
   // 0ed0: aload 15
   // 0ed2: bipush 10
   // 0ed4: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 0ed7: invokespecial java/util/ArrayList.<init> (I)V
   // 0eda: checkcast java/util/Collection
   // 0edd: astore 21
   // 0edf: bipush 0
   // 0ee0: istore 22
   // 0ee2: aload 20
   // 0ee4: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0ee9: astore 23
   // 0eeb: aload 23
   // 0eed: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0ef2: ifeq 0f1d
   // 0ef5: aload 23
   // 0ef7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0efc: astore 24
   // 0efe: aload 21
   // 0f00: aload 24
   // 0f02: checkcast com/auralys/desktop/SavedSong
   // 0f05: astore 25
   // 0f07: astore 26
   // 0f09: bipush 0
   // 0f0a: istore 27
   // 0f0c: aload 25
   // 0f0e: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 0f11: aload 26
   // 0f13: swap
   // 0f14: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0f19: pop
   // 0f1a: goto 0eeb
   // 0f1d: aload 21
   // 0f1f: checkcast java/util/List
   // 0f22: nop
   // 0f23: astore 26
   // 0f25: aload 18
   // 0f27: aload 17
   // 0f29: aload 16
   // 0f2b: aload 26
   // 0f2d: bipush 2
   // 0f2e: anewarray 97
   // 0f31: astore 15
   // 0f33: aload 15
   // 0f35: bipush 0
   // 0f36: ldc_w "A1"
   // 0f39: aastore
   // 0f3a: aload 15
   // 0f3c: bipush 1
   // 0f3d: ldc_w "kJQP7kiw5Fk"
   // 0f40: aastore
   // 0f41: aload 15
   // 0f43: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0f46: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0f49: ifeq 0f50
   // 0f4c: bipush 1
   // 0f4d: goto 0f51
   // 0f50: bipush 0
   // 0f51: aconst_null
   // 0f52: bipush 16
   // 0f54: aconst_null
   // 0f55: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0f58: nop
   // 0f59: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0f5c: pop
   // 0f5d: bipush 0
   // 0f5e: istore 11
   // 0f60: new com/auralys/desktop/sync/SyncLocal
   // 0f63: dup
   // 0f64: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0f67: new com/auralys/desktop/UserPlaylist
   // 0f6a: dup
   // 0f6b: ldc_w "pl-1"
   // 0f6e: ldc_w "Dua"
   // 0f71: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0f74: ldc2_w 5
   // 0f77: invokespecial com/auralys/desktop/UserPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/util/List;J)V
   // 0f7a: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0f7d: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0f80: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0f83: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0f86: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 0f89: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 0f8c: astore 12
   // 0f8e: bipush 2
   // 0f8f: anewarray 521
   // 0f92: astore 13
   // 0f94: aload 13
   // 0f96: bipush 0
   // 0f97: new com/auralys/desktop/sync/SnapPlaylist
   // 0f9a: dup
   // 0f9b: ldc_w "S1"
   // 0f9e: ldc_w "dua"
   // 0fa1: lconst_1
   // 0fa2: ldc_w "dQw4w9WgXcQ"
   // 0fa5: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0fa8: aconst_null
   // 0fa9: bipush 16
   // 0fab: aconst_null
   // 0fac: invokespecial com/auralys/desktop/sync/SnapPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0faf: aastore
   // 0fb0: aload 13
   // 0fb2: bipush 1
   // 0fb3: new com/auralys/desktop/sync/SnapPlaylist
   // 0fb6: dup
   // 0fb7: ldc_w "S2"
   // 0fba: ldc_w "Dua"
   // 0fbd: ldc2_w 2
   // 0fc0: ldc_w "kJQP7kiw5Fk"
   // 0fc3: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 0fc6: aconst_null
   // 0fc7: bipush 16
   // 0fc9: aconst_null
   // 0fca: invokespecial com/auralys/desktop/sync/SnapPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0fcd: aastore
   // 0fce: aload 13
   // 0fd0: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 0fd3: astore 14
   // 0fd5: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 0fd8: aload 12
   // 0fda: new com/auralys/desktop/sync/SyncStateData
   // 0fdd: dup
   // 0fde: aconst_null
   // 0fdf: aconst_null
   // 0fe0: lconst_0
   // 0fe1: bipush 7
   // 0fe3: aconst_null
   // 0fe4: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0fe7: aload 7
   // 0fe9: aload 14
   // 0feb: aconst_null
   // 0fec: aconst_null
   // 0fed: aconst_null
   // 0fee: aconst_null
   // 0fef: aconst_null
   // 0ff0: aconst_null
   // 0ff1: sipush 252
   // 0ff4: aconst_null
   // 0ff5: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 0ff8: aload 9
   // 0ffa: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 0ffd: astore 13
   // 0fff: aload 3
   // 1000: aload 2
   // 1001: ldc_w "one local candidate is matched once, the other foreign playlist becomes a new one"
   // 1004: aload 13
   // 1006: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1009: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 100c: bipush 1
   // 100d: if_icmpne 1025
   // 1010: aload 13
   // 1012: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1015: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 1018: invokeinterface java/util/List.size ()I 1
   // 101d: bipush 2
   // 101e: if_icmpne 1025
   // 1021: bipush 1
   // 1022: goto 1026
   // 1025: bipush 0
   // 1026: aconst_null
   // 1027: bipush 16
   // 1029: aconst_null
   // 102a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 102d: aload 3
   // 102e: aload 2
   // 102f: ldc_w "and the next run is idempotent"
   // 1032: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1035: aload 13
   // 1037: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 103a: aload 13
   // 103c: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 103f: aload 7
   // 1041: aload 14
   // 1043: aconst_null
   // 1044: aconst_null
   // 1045: aconst_null
   // 1046: aconst_null
   // 1047: aconst_null
   // 1048: aconst_null
   // 1049: sipush 252
   // 104c: aconst_null
   // 104d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 1050: aload 9
   // 1052: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1055: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1058: invokevirtual com/auralys/desktop/sync/SyncCounts.getNothingNew ()Z
   // 105b: aconst_null
   // 105c: bipush 16
   // 105e: aconst_null
   // 105f: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1062: nop
   // 1063: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1066: pop
   // 1067: bipush 0
   // 1068: istore 11
   // 106a: new com/auralys/desktop/PlayEvent
   // 106d: dup
   // 106e: ldc_w "dQw4w9WgXcQ"
   // 1071: ldc_w "Never Gonna Give You Up"
   // 1074: ldc_w "Rick Astley"
   // 1077: ldc_w ""
   // 107a: ldc2_w 1793870000000
   // 107d: ldc2_w 212000
   // 1080: aconst_null
   // 1081: invokespecial com/auralys/desktop/PlayEvent.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V
   // 1084: astore 12
   // 1086: new com/auralys/desktop/sync/SyncLocal
   // 1089: dup
   // 108a: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 108d: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1090: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1093: aload 12
   // 1095: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1098: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 109b: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 109e: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 10a1: astore 13
   // 10a3: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 10a6: aload 13
   // 10a8: new com/auralys/desktop/sync/SyncStateData
   // 10ab: dup
   // 10ac: aconst_null
   // 10ad: aconst_null
   // 10ae: lconst_0
   // 10af: bipush 7
   // 10b1: aconst_null
   // 10b2: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 10b5: aload 7
   // 10b7: aload 9
   // 10b9: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 10bc: astore 14
   // 10be: aload 3
   // 10bf: aload 2
   // 10c0: ldc_w "events dedup by (song, time)"
   // 10c3: aload 14
   // 10c5: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 10c8: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 10cb: bipush 2
   // 10cc: if_icmpne 116e
   // 10cf: aload 14
   // 10d1: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 10d4: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 10d7: invokeinterface java/util/List.size ()I 1
   // 10dc: bipush 3
   // 10dd: if_icmpne 116e
   // 10e0: aload 14
   // 10e2: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 10e5: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 10e8: checkcast java/lang/Iterable
   // 10eb: astore 15
   // 10ed: astore 16
   // 10ef: astore 17
   // 10f1: astore 18
   // 10f3: bipush 0
   // 10f4: istore 19
   // 10f6: aload 15
   // 10f8: instanceof java/util/Collection
   // 10fb: ifeq 110f
   // 10fe: aload 15
   // 1100: checkcast java/util/Collection
   // 1103: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 1108: ifeq 110f
   // 110b: bipush 0
   // 110c: goto 115c
   // 110f: bipush 0
   // 1110: istore 20
   // 1112: aload 15
   // 1114: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1119: astore 21
   // 111b: aload 21
   // 111d: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1122: ifeq 115a
   // 1125: aload 21
   // 1127: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 112c: astore 22
   // 112e: aload 22
   // 1130: checkcast com/auralys/desktop/PlayEvent
   // 1133: astore 23
   // 1135: bipush 0
   // 1136: istore 24
   // 1138: aload 23
   // 113a: invokevirtual com/auralys/desktop/PlayEvent.getAt ()J
   // 113d: ldc2_w 1793870000000
   // 1140: lcmp
   // 1141: ifne 1148
   // 1144: bipush 1
   // 1145: goto 1149
   // 1148: bipush 0
   // 1149: ifeq 111b
   // 114c: iinc 20 1
   // 114f: iload 20
   // 1151: ifge 111b
   // 1154: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 1157: goto 111b
   // 115a: iload 20
   // 115c: istore 25
   // 115e: aload 18
   // 1160: aload 17
   // 1162: aload 16
   // 1164: iload 25
   // 1166: bipush 1
   // 1167: if_icmpne 116e
   // 116a: bipush 1
   // 116b: goto 116f
   // 116e: bipush 0
   // 116f: aconst_null
   // 1170: bipush 16
   // 1172: aconst_null
   // 1173: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1176: aload 3
   // 1177: aload 2
   // 1178: ldc_w "the existing local event is left as it was"
   // 117b: aload 14
   // 117d: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1180: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 1183: invokestatic kotlin/collections/CollectionsKt.last (Ljava/util/List;)Ljava/lang/Object;
   // 1186: aload 12
   // 1188: if_acmpne 118f
   // 118b: bipush 1
   // 118c: goto 1190
   // 118f: bipush 0
   // 1190: aconst_null
   // 1191: bipush 16
   // 1193: aconst_null
   // 1194: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1197: new com/auralys/desktop/sync/Opts
   // 119a: dup
   // 119b: aload 9
   // 119d: invokevirtual com/auralys/desktop/sync/Opts.getDayOf ()Lkotlin/jvm/functions/Function1;
   // 11a0: bipush 2
   // 11a1: bipush 12
   // 11a3: aload 9
   // 11a5: invokevirtual com/auralys/desktop/sync/Opts.getNow ()J
   // 11a8: aconst_null
   // 11a9: bipush 16
   // 11ab: aconst_null
   // 11ac: invokespecial com/auralys/desktop/sync/Opts.<init> (Lkotlin/jvm/functions/Function1;IIJLkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 11af: astore 15
   // 11b1: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 11b4: aload 10
   // 11b6: new com/auralys/desktop/sync/SyncStateData
   // 11b9: dup
   // 11ba: aconst_null
   // 11bb: aconst_null
   // 11bc: lconst_0
   // 11bd: bipush 7
   // 11bf: aconst_null
   // 11c0: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 11c3: aload 7
   // 11c5: aload 15
   // 11c7: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 11ca: astore 19
   // 11cc: aload 3
   // 11cd: aload 2
   // 11ce: ldc_w "history cap: newest kept, the rest counted as trimmed"
   // 11d1: aload 19
   // 11d3: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 11d6: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 11d9: bipush 2
   // 11da: if_icmpne 1290
   // 11dd: aload 19
   // 11df: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 11e2: invokevirtual com/auralys/desktop/sync/SyncCounts.getTrimmedEvents ()I
   // 11e5: bipush 1
   // 11e6: if_icmpne 1290
   // 11e9: aload 19
   // 11eb: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 11ee: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 11f1: checkcast java/lang/Iterable
   // 11f4: astore 20
   // 11f6: astore 16
   // 11f8: astore 17
   // 11fa: astore 18
   // 11fc: bipush 0
   // 11fd: istore 21
   // 11ff: aload 20
   // 1201: astore 22
   // 1203: new java/util/ArrayList
   // 1206: dup
   // 1207: aload 20
   // 1209: bipush 10
   // 120b: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 120e: invokespecial java/util/ArrayList.<init> (I)V
   // 1211: checkcast java/util/Collection
   // 1214: astore 23
   // 1216: bipush 0
   // 1217: istore 24
   // 1219: aload 22
   // 121b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1220: astore 26
   // 1222: aload 26
   // 1224: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1229: ifeq 1257
   // 122c: aload 26
   // 122e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1233: astore 27
   // 1235: aload 23
   // 1237: aload 27
   // 1239: checkcast com/auralys/desktop/PlayEvent
   // 123c: astore 28
   // 123e: astore 25
   // 1240: bipush 0
   // 1241: istore 29
   // 1243: aload 28
   // 1245: invokevirtual com/auralys/desktop/PlayEvent.getAt ()J
   // 1248: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 124b: aload 25
   // 124d: swap
   // 124e: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1253: pop
   // 1254: goto 1222
   // 1257: aload 23
   // 1259: checkcast java/util/List
   // 125c: nop
   // 125d: astore 25
   // 125f: aload 18
   // 1261: aload 17
   // 1263: aload 16
   // 1265: aload 25
   // 1267: bipush 2
   // 1268: anewarray 443
   // 126b: astore 20
   // 126d: aload 20
   // 126f: bipush 0
   // 1270: ldc2_w 1793875000000
   // 1273: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1276: aastore
   // 1277: aload 20
   // 1279: bipush 1
   // 127a: ldc2_w 1793873000123
   // 127d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1280: aastore
   // 1281: aload 20
   // 1283: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1286: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1289: ifeq 1290
   // 128c: bipush 1
   // 128d: goto 1291
   // 1290: bipush 0
   // 1291: aconst_null
   // 1292: bipush 16
   // 1294: aconst_null
   // 1295: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1298: aload 3
   // 1299: aload 2
   // 129a: ldc_w "history cap: second run adds nothing (idempotent)"
   // 129d: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 12a0: aload 19
   // 12a2: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 12a5: aload 19
   // 12a7: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 12aa: aload 7
   // 12ac: aload 15
   // 12ae: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 12b1: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 12b4: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 12b7: ifne 12be
   // 12ba: bipush 1
   // 12bb: goto 12bf
   // 12be: bipush 0
   // 12bf: aconst_null
   // 12c0: bipush 16
   // 12c2: aconst_null
   // 12c3: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 12c6: aload 3
   // 12c7: aload 2
   // 12c8: ldc_w "days follow the plays that were kept"
   // 12cb: aload 19
   // 12cd: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 12d0: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewDays ()I
   // 12d3: bipush 4
   // 12d4: if_icmpne 12db
   // 12d7: bipush 1
   // 12d8: goto 12dc
   // 12db: bipush 0
   // 12dc: aconst_null
   // 12dd: bipush 16
   // 12df: aconst_null
   // 12e0: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 12e3: nop
   // 12e4: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 12e7: pop
   // 12e8: bipush 0
   // 12e9: istore 11
   // 12eb: new com/auralys/desktop/sync/SyncLocal
   // 12ee: dup
   // 12ef: ldc_w "dQw4w9WgXcQ"
   // 12f2: aconst_null
   // 12f3: bipush 2
   // 12f4: aconst_null
   // 12f5: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$song$default (Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/auralys/desktop/SavedSong;
   // 12f8: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 12fb: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 12fe: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1301: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1304: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1307: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 130a: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 130d: astore 12
   // 130f: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1312: aload 12
   // 1314: new com/auralys/desktop/sync/SyncStateData
   // 1317: dup
   // 1318: aconst_null
   // 1319: aconst_null
   // 131a: lconst_0
   // 131b: bipush 7
   // 131d: aconst_null
   // 131e: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1321: aload 7
   // 1323: aconst_null
   // 1324: aconst_null
   // 1325: bipush 2
   // 1326: anewarray 527
   // 1329: astore 13
   // 132b: aload 13
   // 132d: bipush 0
   // 132e: new com/auralys/desktop/sync/SnapLiked
   // 1331: dup
   // 1332: ldc_w "dQw4w9WgXcQ"
   // 1335: ldc2_w 50
   // 1338: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 133b: invokespecial com/auralys/desktop/sync/SnapLiked.<init> (Ljava/lang/String;Ljava/lang/Long;)V
   // 133e: aastore
   // 133f: aload 13
   // 1341: bipush 1
   // 1342: new com/auralys/desktop/sync/SnapLiked
   // 1345: dup
   // 1346: ldc_w "kJQP7kiw5Fk"
   // 1349: ldc2_w 70
   // 134c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 134f: invokespecial com/auralys/desktop/sync/SnapLiked.<init> (Ljava/lang/String;Ljava/lang/Long;)V
   // 1352: aastore
   // 1353: aload 13
   // 1355: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1358: aconst_null
   // 1359: aconst_null
   // 135a: aconst_null
   // 135b: aconst_null
   // 135c: sipush 246
   // 135f: aconst_null
   // 1360: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 1363: aload 9
   // 1365: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1368: astore 14
   // 136a: aload 3
   // 136b: aload 2
   // 136c: ldc_w "liked: union, existing song not duplicated, earlier time kept"
   // 136f: aload 14
   // 1371: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1374: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewLiked ()I
   // 1377: bipush 1
   // 1378: if_icmpne 13b9
   // 137b: aload 14
   // 137d: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1380: invokevirtual com/auralys/desktop/sync/SyncLocal.getLiked ()Ljava/util/List;
   // 1383: invokeinterface java/util/List.size ()I 1
   // 1388: bipush 2
   // 1389: if_icmpne 13b9
   // 138c: aload 14
   // 138e: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 1391: invokevirtual com/auralys/desktop/sync/SyncStateData.getLikedAt ()Ljava/util/Map;
   // 1394: ldc_w "dQw4w9WgXcQ"
   // 1397: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 139c: checkcast java/lang/Long
   // 139f: ldc2_w 50
   // 13a2: lstore 15
   // 13a4: dup
   // 13a5: ifnonnull 13ac
   // 13a8: pop
   // 13a9: goto 13b9
   // 13ac: invokevirtual java/lang/Long.longValue ()J
   // 13af: lload 15
   // 13b1: lcmp
   // 13b2: ifne 13b9
   // 13b5: bipush 1
   // 13b6: goto 13ba
   // 13b9: bipush 0
   // 13ba: aconst_null
   // 13bb: bipush 16
   // 13bd: aconst_null
   // 13be: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 13c1: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 13c4: aload 14
   // 13c6: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 13c9: aload 14
   // 13cb: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 13ce: aload 7
   // 13d0: aconst_null
   // 13d1: aconst_null
   // 13d2: new com/auralys/desktop/sync/SnapLiked
   // 13d5: dup
   // 13d6: ldc_w "dQw4w9WgXcQ"
   // 13d9: ldc2_w 900
   // 13dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 13df: invokespecial com/auralys/desktop/sync/SnapLiked.<init> (Ljava/lang/String;Ljava/lang/Long;)V
   // 13e2: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 13e5: aconst_null
   // 13e6: aconst_null
   // 13e7: aconst_null
   // 13e8: aconst_null
   // 13e9: sipush 246
   // 13ec: aconst_null
   // 13ed: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 13f0: aload 9
   // 13f2: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 13f5: astore 13
   // 13f7: aload 3
   // 13f8: aload 2
   // 13f9: ldc_w "liked: a later foreign time never replaces the earlier one"
   // 13fc: aload 13
   // 13fe: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 1401: invokevirtual com/auralys/desktop/sync/SyncStateData.getLikedAt ()Ljava/util/Map;
   // 1404: ldc_w "dQw4w9WgXcQ"
   // 1407: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 140c: checkcast java/lang/Long
   // 140f: ldc2_w 50
   // 1412: lstore 17
   // 1414: dup
   // 1415: ifnonnull 141c
   // 1418: pop
   // 1419: goto 1429
   // 141c: invokevirtual java/lang/Long.longValue ()J
   // 141f: lload 17
   // 1421: lcmp
   // 1422: ifne 1429
   // 1425: bipush 1
   // 1426: goto 142a
   // 1429: bipush 0
   // 142a: aconst_null
   // 142b: bipush 16
   // 142d: aconst_null
   // 142e: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1431: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1434: aload 10
   // 1436: new com/auralys/desktop/sync/SyncStateData
   // 1439: dup
   // 143a: aconst_null
   // 143b: aconst_null
   // 143c: lconst_0
   // 143d: bipush 7
   // 143f: aconst_null
   // 1440: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1443: aload 7
   // 1445: new com/auralys/desktop/sync/SnapPlaylist
   // 1448: dup
   // 1449: ldc_w "X"
   // 144c: ldc_w "Misteri"
   // 144f: lconst_1
   // 1450: bipush 2
   // 1451: anewarray 97
   // 1454: astore 19
   // 1456: aload 19
   // 1458: bipush 0
   // 1459: ldc_w "ZZZZ"
   // 145c: aastore
   // 145d: aload 19
   // 145f: bipush 1
   // 1460: ldc_w "dQw4w9WgXcQ"
   // 1463: aastore
   // 1464: aload 19
   // 1466: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1469: aconst_null
   // 146a: bipush 16
   // 146c: aconst_null
   // 146d: invokespecial com/auralys/desktop/sync/SnapPlaylist.<init> (Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1470: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1473: aconst_null
   // 1474: new com/auralys/desktop/sync/SnapLiked
   // 1477: dup
   // 1478: ldc_w "QQQQ"
   // 147b: aconst_null
   // 147c: bipush 2
   // 147d: aconst_null
   // 147e: invokespecial com/auralys/desktop/sync/SnapLiked.<init> (Ljava/lang/String;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1481: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1484: aconst_null
   // 1485: aconst_null
   // 1486: aconst_null
   // 1487: aconst_null
   // 1488: sipush 244
   // 148b: aconst_null
   // 148c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 148f: aload 9
   // 1491: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1494: astore 20
   // 1496: aload 3
   // 1497: aload 2
   // 1498: ldc_w "songs without any data are skipped and counted, not invented"
   // 149b: aload 20
   // 149d: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 14a0: invokevirtual com/auralys/desktop/sync/SyncCounts.getSkipped ()I
   // 14a3: bipush 2
   // 14a4: if_icmpne 154b
   // 14a7: aload 20
   // 14a9: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 14ac: invokevirtual com/auralys/desktop/sync/SyncLocal.getPlaylists ()Ljava/util/List;
   // 14af: invokestatic kotlin/collections/CollectionsKt.single (Ljava/util/List;)Ljava/lang/Object;
   // 14b2: checkcast com/auralys/desktop/UserPlaylist
   // 14b5: invokevirtual com/auralys/desktop/UserPlaylist.getSongs ()Ljava/util/List;
   // 14b8: checkcast java/lang/Iterable
   // 14bb: astore 19
   // 14bd: astore 21
   // 14bf: astore 22
   // 14c1: astore 23
   // 14c3: bipush 0
   // 14c4: istore 24
   // 14c6: aload 19
   // 14c8: astore 25
   // 14ca: new java/util/ArrayList
   // 14cd: dup
   // 14ce: aload 19
   // 14d0: bipush 10
   // 14d2: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 14d5: invokespecial java/util/ArrayList.<init> (I)V
   // 14d8: checkcast java/util/Collection
   // 14db: astore 26
   // 14dd: bipush 0
   // 14de: istore 27
   // 14e0: aload 25
   // 14e2: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 14e7: astore 28
   // 14e9: aload 28
   // 14eb: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 14f0: ifeq 151b
   // 14f3: aload 28
   // 14f5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 14fa: astore 29
   // 14fc: aload 26
   // 14fe: aload 29
   // 1500: checkcast com/auralys/desktop/SavedSong
   // 1503: astore 30
   // 1505: astore 31
   // 1507: bipush 0
   // 1508: istore 32
   // 150a: aload 30
   // 150c: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 150f: aload 31
   // 1511: swap
   // 1512: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1517: pop
   // 1518: goto 14e9
   // 151b: aload 26
   // 151d: checkcast java/util/List
   // 1520: nop
   // 1521: astore 31
   // 1523: aload 23
   // 1525: aload 22
   // 1527: aload 21
   // 1529: aload 31
   // 152b: ldc_w "dQw4w9WgXcQ"
   // 152e: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1531: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1534: ifeq 154b
   // 1537: aload 20
   // 1539: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 153c: invokevirtual com/auralys/desktop/sync/SyncLocal.getLiked ()Ljava/util/List;
   // 153f: invokeinterface java/util/List.isEmpty ()Z 1
   // 1544: ifeq 154b
   // 1547: bipush 1
   // 1548: goto 154c
   // 154b: bipush 0
   // 154c: aconst_null
   // 154d: bipush 16
   // 154f: aconst_null
   // 1550: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1553: new kotlin/ranges/IntRange
   // 1556: dup
   // 1557: bipush 1
   // 1558: bipush 11
   // 155a: invokespecial kotlin/ranges/IntRange.<init> (II)V
   // 155d: checkcast java/lang/Iterable
   // 1560: astore 24
   // 1562: bipush 0
   // 1563: istore 25
   // 1565: aload 24
   // 1567: astore 26
   // 1569: new java/util/ArrayList
   // 156c: dup
   // 156d: aload 24
   // 156f: bipush 10
   // 1571: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 1574: invokespecial java/util/ArrayList.<init> (I)V
   // 1577: checkcast java/util/Collection
   // 157a: astore 27
   // 157c: bipush 0
   // 157d: istore 28
   // 157f: aload 26
   // 1581: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1586: astore 29
   // 1588: aload 29
   // 158a: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 158f: ifeq 15ba
   // 1592: aload 29
   // 1594: checkcast kotlin/collections/IntIterator
   // 1597: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 159a: istore 30
   // 159c: aload 27
   // 159e: iload 30
   // 15a0: istore 32
   // 15a2: astore 23
   // 15a4: bipush 0
   // 15a5: istore 33
   // 15a7: iload 32
   // 15a9: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "q\u0001" ]
   // 15ae: aload 23
   // 15b0: swap
   // 15b1: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 15b6: pop
   // 15b7: goto 1588
   // 15ba: aload 27
   // 15bc: checkcast java/util/List
   // 15bf: nop
   // 15c0: astore 19
   // 15c2: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 15c5: new com/auralys/desktop/sync/SyncLocal
   // 15c8: dup
   // 15c9: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 15cc: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 15cf: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 15d2: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 15d5: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 15d8: aload 19
   // 15da: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 15dd: new com/auralys/desktop/sync/SyncStateData
   // 15e0: dup
   // 15e1: aconst_null
   // 15e2: aconst_null
   // 15e3: lconst_0
   // 15e4: bipush 7
   // 15e6: aconst_null
   // 15e7: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 15ea: aload 7
   // 15ec: aconst_null
   // 15ed: aconst_null
   // 15ee: aconst_null
   // 15ef: aconst_null
   // 15f0: aconst_null
   // 15f1: bipush 4
   // 15f2: anewarray 97
   // 15f5: astore 25
   // 15f7: aload 25
   // 15f9: bipush 0
   // 15fa: ldc_w " a "
   // 15fd: aastore
   // 15fe: aload 25
   // 1600: bipush 1
   // 1601: ldc_w "b"
   // 1604: aastore
   // 1605: aload 25
   // 1607: bipush 2
   // 1608: ldc_w "q3"
   // 160b: aastore
   // 160c: aload 25
   // 160e: bipush 3
   // 160f: ldc_w "c"
   // 1612: aastore
   // 1613: aload 25
   // 1615: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1618: aconst_null
   // 1619: sipush 190
   // 161c: aconst_null
   // 161d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 1620: aload 9
   // 1622: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1625: astore 24
   // 1627: aload 3
   // 1628: aload 2
   // 1629: ldc_w "searches: local first, missing added, cap respected, trim"
   // 162c: aload 24
   // 162e: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1631: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSearches ()I
   // 1634: bipush 1
   // 1635: if_icmpne 1655
   // 1638: aload 24
   // 163a: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 163d: invokevirtual com/auralys/desktop/sync/SyncLocal.getSearches ()Ljava/util/List;
   // 1640: aload 19
   // 1642: checkcast java/util/Collection
   // 1645: ldc_w "a"
   // 1648: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
   // 164b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 164e: ifeq 1655
   // 1651: bipush 1
   // 1652: goto 1656
   // 1655: bipush 0
   // 1656: aconst_null
   // 1657: bipush 16
   // 1659: aconst_null
   // 165a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 165d: aload 3
   // 165e: aload 2
   // 165f: ldc_w "searches: second run adds nothing"
   // 1662: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1665: aload 24
   // 1667: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 166a: aload 24
   // 166c: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 166f: aload 7
   // 1671: aconst_null
   // 1672: aconst_null
   // 1673: aconst_null
   // 1674: aconst_null
   // 1675: aconst_null
   // 1676: bipush 4
   // 1677: anewarray 97
   // 167a: astore 25
   // 167c: aload 25
   // 167e: bipush 0
   // 167f: ldc_w " a "
   // 1682: aastore
   // 1683: aload 25
   // 1685: bipush 1
   // 1686: ldc_w "b"
   // 1689: aastore
   // 168a: aload 25
   // 168c: bipush 2
   // 168d: ldc_w "q3"
   // 1690: aastore
   // 1691: aload 25
   // 1693: bipush 3
   // 1694: ldc_w "c"
   // 1697: aastore
   // 1698: aload 25
   // 169a: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 169d: aconst_null
   // 169e: sipush 190
   // 16a1: aconst_null
   // 16a2: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 16a5: aload 9
   // 16a7: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 16aa: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 16ad: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSearches ()I
   // 16b0: ifne 16b7
   // 16b3: bipush 1
   // 16b4: goto 16b8
   // 16b7: bipush 0
   // 16b8: aconst_null
   // 16b9: bipush 16
   // 16bb: aconst_null
   // 16bc: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 16bf: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 16c2: new com/auralys/desktop/sync/SyncLocal
   // 16c5: dup
   // 16c6: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 16c9: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 16cc: new com/auralys/desktop/SavedItem
   // 16cf: dup
   // 16d0: ldc_w "playlist"
   // 16d3: ldc_w "PLabcdefghijklmnop"
   // 16d6: ldc_w "x"
   // 16d9: aconst_null
   // 16da: aconst_null
   // 16db: bipush 24
   // 16dd: aconst_null
   // 16de: invokespecial com/auralys/desktop/SavedItem.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 16e1: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 16e4: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 16e7: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 16ea: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 16ed: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 16f0: new com/auralys/desktop/sync/SyncStateData
   // 16f3: dup
   // 16f4: aconst_null
   // 16f5: aconst_null
   // 16f6: lconst_0
   // 16f7: bipush 7
   // 16f9: aconst_null
   // 16fa: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 16fd: aload 7
   // 16ff: aconst_null
   // 1700: aconst_null
   // 1701: aconst_null
   // 1702: aconst_null
   // 1703: aload 7
   // 1705: invokevirtual com/auralys/desktop/sync/Snapshot.getSaved ()Ljava/util/List;
   // 1708: checkcast java/util/Collection
   // 170b: new com/auralys/desktop/sync/SnapSaved
   // 170e: dup
   // 170f: ldc_w "podcast"
   // 1712: ldc_w "p1"
   // 1715: ldc_w "Pod"
   // 1718: aconst_null
   // 1719: aconst_null
   // 171a: bipush 24
   // 171c: aconst_null
   // 171d: invokespecial com/auralys/desktop/sync/SnapSaved.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1720: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
   // 1723: aconst_null
   // 1724: aconst_null
   // 1725: sipush 222
   // 1728: aconst_null
   // 1729: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 172c: aload 9
   // 172e: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1731: astore 25
   // 1733: aload 3
   // 1734: aload 2
   // 1735: ldc_w "saved: union by (kind,id), playlist ids with/without VL are the same, unknown kind skipped"
   // 1738: aload 25
   // 173a: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 173d: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSaved ()I
   // 1740: bipush 2
   // 1741: if_icmpne 1765
   // 1744: aload 25
   // 1746: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1749: invokevirtual com/auralys/desktop/sync/SyncCounts.getSkipped ()I
   // 174c: bipush 1
   // 174d: if_icmpne 1765
   // 1750: aload 25
   // 1752: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1755: invokevirtual com/auralys/desktop/sync/SyncLocal.getSaved ()Ljava/util/List;
   // 1758: invokeinterface java/util/List.size ()I 1
   // 175d: bipush 3
   // 175e: if_icmpne 1765
   // 1761: bipush 1
   // 1762: goto 1766
   // 1765: bipush 0
   // 1766: aconst_null
   // 1767: bipush 16
   // 1769: aconst_null
   // 176a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 176d: nop
   // 176e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1771: pop
   // 1772: bipush 0
   // 1773: istore 11
   // 1775: ldc2_w 1790000000000
   // 1778: lstore 12
   // 177a: bipush 0
   // 177b: sipush 15000
   // 177e: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 1781: checkcast java/lang/Iterable
   // 1784: astore 14
   // 1786: bipush 0
   // 1787: istore 15
   // 1789: aload 14
   // 178b: astore 16
   // 178d: new java/util/ArrayList
   // 1790: dup
   // 1791: aload 14
   // 1793: bipush 10
   // 1795: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 1798: invokespecial java/util/ArrayList.<init> (I)V
   // 179b: checkcast java/util/Collection
   // 179e: astore 17
   // 17a0: bipush 0
   // 17a1: istore 18
   // 17a3: aload 16
   // 17a5: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 17aa: astore 19
   // 17ac: aload 19
   // 17ae: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 17b3: ifeq 1800
   // 17b6: aload 19
   // 17b8: checkcast kotlin/collections/IntIterator
   // 17bb: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 17be: istore 20
   // 17c0: aload 17
   // 17c2: iload 20
   // 17c4: istore 21
   // 17c6: astore 22
   // 17c8: bipush 0
   // 17c9: istore 23
   // 17cb: new com/auralys/desktop/PlayEvent
   // 17ce: dup
   // 17cf: iload 21
   // 17d1: sipush 500
   // 17d4: irem
   // 17d5: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 17da: ldc_w "t"
   // 17dd: ldc_w "a"
   // 17e0: ldc_w ""
   // 17e3: lload 12
   // 17e5: iload 21
   // 17e7: i2l
   // 17e8: ldc2_w 60000
   // 17eb: lmul
   // 17ec: lsub
   // 17ed: ldc2_w 1000
   // 17f0: aconst_null
   // 17f1: invokespecial com/auralys/desktop/PlayEvent.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V
   // 17f4: aload 22
   // 17f6: swap
   // 17f7: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 17fc: pop
   // 17fd: goto 17ac
   // 1800: aload 17
   // 1802: checkcast java/util/List
   // 1805: nop
   // 1806: astore 24
   // 1808: bipush 0
   // 1809: ldc_w 50000
   // 180c: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 180f: checkcast java/lang/Iterable
   // 1812: astore 15
   // 1814: bipush 0
   // 1815: istore 16
   // 1817: aload 15
   // 1819: astore 17
   // 181b: new java/util/ArrayList
   // 181e: dup
   // 181f: aload 15
   // 1821: bipush 10
   // 1823: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 1826: invokespecial java/util/ArrayList.<init> (I)V
   // 1829: checkcast java/util/Collection
   // 182c: astore 18
   // 182e: bipush 0
   // 182f: istore 19
   // 1831: aload 17
   // 1833: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1838: astore 20
   // 183a: aload 20
   // 183c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1841: ifeq 18b7
   // 1844: aload 20
   // 1846: checkcast kotlin/collections/IntIterator
   // 1849: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 184c: istore 21
   // 184e: aload 18
   // 1850: iload 21
   // 1852: istore 23
   // 1854: astore 22
   // 1856: bipush 0
   // 1857: istore 25
   // 1859: iload 23
   // 185b: bipush 2
   // 185c: irem
   // 185d: ifne 1886
   // 1860: new com/auralys/desktop/sync/SnapEvent
   // 1863: dup
   // 1864: iload 23
   // 1866: bipush 2
   // 1867: idiv
   // 1868: sipush 500
   // 186b: irem
   // 186c: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 1871: lload 12
   // 1873: iload 23
   // 1875: bipush 2
   // 1876: idiv
   // 1877: i2l
   // 1878: ldc2_w 60000
   // 187b: lmul
   // 187c: lsub
   // 187d: ldc2_w 1000
   // 1880: invokespecial com/auralys/desktop/sync/SnapEvent.<init> (Ljava/lang/String;JJ)V
   // 1883: goto 18ab
   // 1886: new com/auralys/desktop/sync/SnapEvent
   // 1889: dup
   // 188a: iload 23
   // 188c: sipush 500
   // 188f: irem
   // 1890: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 1895: lload 12
   // 1897: iload 23
   // 1899: bipush 2
   // 189a: idiv
   // 189b: i2l
   // 189c: ldc2_w 60000
   // 189f: lmul
   // 18a0: lsub
   // 18a1: ldc2_w 30000
   // 18a4: lsub
   // 18a5: ldc2_w 1000
   // 18a8: invokespecial com/auralys/desktop/sync/SnapEvent.<init> (Ljava/lang/String;JJ)V
   // 18ab: aload 22
   // 18ad: swap
   // 18ae: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 18b3: pop
   // 18b4: goto 183a
   // 18b7: aload 18
   // 18b9: checkcast java/util/List
   // 18bc: nop
   // 18bd: astore 14
   // 18bf: bipush 0
   // 18c0: sipush 500
   // 18c3: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 18c6: checkcast java/lang/Iterable
   // 18c9: astore 16
   // 18cb: bipush 0
   // 18cc: istore 17
   // 18ce: aload 16
   // 18d0: astore 18
   // 18d2: new java/util/ArrayList
   // 18d5: dup
   // 18d6: aload 16
   // 18d8: bipush 10
   // 18da: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 18dd: invokespecial java/util/ArrayList.<init> (I)V
   // 18e0: checkcast java/util/Collection
   // 18e3: astore 19
   // 18e5: bipush 0
   // 18e6: istore 20
   // 18e8: aload 18
   // 18ea: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 18ef: astore 21
   // 18f1: aload 21
   // 18f3: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 18f8: ifeq 193d
   // 18fb: aload 21
   // 18fd: checkcast kotlin/collections/IntIterator
   // 1900: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 1903: istore 23
   // 1905: aload 19
   // 1907: iload 23
   // 1909: istore 25
   // 190b: astore 22
   // 190d: bipush 0
   // 190e: istore 26
   // 1910: new com/auralys/desktop/sync/SnapSong
   // 1913: dup
   // 1914: iload 25
   // 1916: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 191b: iload 25
   // 191d: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Song \u0001" ]
   // 1922: ldc_w "Artist"
   // 1925: aconst_null
   // 1926: aconst_null
   // 1927: aconst_null
   // 1928: aconst_null
   // 1929: aconst_null
   // 192a: sipush 248
   // 192d: aconst_null
   // 192e: invokespecial com/auralys/desktop/sync/SnapSong.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1931: aload 22
   // 1933: swap
   // 1934: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1939: pop
   // 193a: goto 18f1
   // 193d: aload 19
   // 193f: checkcast java/util/List
   // 1942: nop
   // 1943: astore 15
   // 1945: new com/auralys/desktop/sync/SyncLocal
   // 1948: dup
   // 1949: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 194c: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 194f: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1952: aload 24
   // 1954: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 1957: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
   // 195a: invokespecial com/auralys/desktop/sync/SyncLocal.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
   // 195d: astore 16
   // 195f: invokestatic java/lang/System.nanoTime ()J
   // 1962: lstore 27
   // 1964: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1967: aload 16
   // 1969: new com/auralys/desktop/sync/SyncStateData
   // 196c: dup
   // 196d: aconst_null
   // 196e: aconst_null
   // 196f: lconst_0
   // 1970: bipush 7
   // 1972: aconst_null
   // 1973: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1976: aload 7
   // 1978: aconst_null
   // 1979: aload 15
   // 197b: aconst_null
   // 197c: aload 14
   // 197e: aconst_null
   // 197f: aconst_null
   // 1980: aconst_null
   // 1981: sipush 234
   // 1984: aconst_null
   // 1985: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 1988: aload 9
   // 198a: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 198d: astore 19
   // 198f: invokestatic java/lang/System.nanoTime ()J
   // 1992: lload 27
   // 1994: lsub
   // 1995: ldc_w 1000000
   // 1998: i2l
   // 1999: ldiv
   // 199a: lstore 29
   // 199c: aload 3
   // 199d: aload 2
   // 199e: ldc_w "50,000 foreign plays vs 15,000 local merge fast"
   // 19a1: lload 29
   // 19a3: ldc2_w 3000
   // 19a6: lcmp
   // 19a7: ifge 19b9
   // 19aa: aload 19
   // 19ac: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 19af: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 19b2: ifle 19b9
   // 19b5: bipush 1
   // 19b6: goto 19ba
   // 19b9: bipush 0
   // 19ba: lload 29
   // 19bc: aload 19
   // 19be: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 19c1: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 19c4: aload 19
   // 19c6: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 19c9: invokevirtual com/auralys/desktop/sync/SyncCounts.getTrimmedEvents ()I
   // 19cc: aload 19
   // 19ce: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 19d1: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 19d4: invokeinterface java/util/List.size ()I 1
   // 19d9: invokedynamic makeConcatWithConstants (JIII)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 ms, new=\u0001, trimmed=\u0001, kept=\u0001" ]
   // 19de: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 19e1: aload 3
   // 19e2: aload 2
   // 19e3: ldc_w "the history never exceeds the app's cap"
   // 19e6: aload 19
   // 19e8: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 19eb: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 19ee: invokeinterface java/util/List.size ()I 1
   // 19f3: sipush 15000
   // 19f6: if_icmpne 19fd
   // 19f9: bipush 1
   // 19fa: goto 19fe
   // 19fd: bipush 0
   // 19fe: aconst_null
   // 19ff: bipush 16
   // 1a01: aconst_null
   // 1a02: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1a05: invokestatic java/lang/System.nanoTime ()J
   // 1a08: lstore 31
   // 1a0a: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1a0d: aload 19
   // 1a0f: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1a12: aload 19
   // 1a14: invokevirtual com/auralys/desktop/sync/MergeResult.getState ()Lcom/auralys/desktop/sync/SyncStateData;
   // 1a17: aload 7
   // 1a19: aconst_null
   // 1a1a: aload 15
   // 1a1c: aconst_null
   // 1a1d: aload 14
   // 1a1f: aconst_null
   // 1a20: aconst_null
   // 1a21: aconst_null
   // 1a22: sipush 234
   // 1a25: aconst_null
   // 1a26: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 1a29: aload 9
   // 1a2b: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1a2e: astore 26
   // 1a30: aload 3
   // 1a31: aload 2
   // 1a32: ldc_w "and again: nothing new"
   // 1a35: aload 26
   // 1a37: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1a3a: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 1a3d: ifne 1a4f
   // 1a40: aload 26
   // 1a42: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1a45: invokevirtual com/auralys/desktop/sync/SyncCounts.getNothingNew ()Z
   // 1a48: ifeq 1a4f
   // 1a4b: bipush 1
   // 1a4c: goto 1a50
   // 1a4f: bipush 0
   // 1a50: invokestatic java/lang/System.nanoTime ()J
   // 1a53: lload 31
   // 1a55: lsub
   // 1a56: ldc_w 1000000
   // 1a59: i2l
   // 1a5a: ldiv
   // 1a5b: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 ms" ]
   // 1a60: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1a63: new com/auralys/desktop/sync/Opts
   // 1a66: dup
   // 1a67: aload 9
   // 1a69: invokevirtual com/auralys/desktop/sync/Opts.getDayOf ()Lkotlin/jvm/functions/Function1;
   // 1a6c: ldc_w 200000
   // 1a6f: bipush 12
   // 1a71: aload 9
   // 1a73: invokevirtual com/auralys/desktop/sync/Opts.getNow ()J
   // 1a76: aconst_null
   // 1a77: bipush 16
   // 1a79: aconst_null
   // 1a7a: invokespecial com/auralys/desktop/sync/Opts.<init> (Lkotlin/jvm/functions/Function1;IIJLkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1a7d: astore 33
   // 1a7f: invokestatic java/lang/System.nanoTime ()J
   // 1a82: lstore 34
   // 1a84: getstatic com/auralys/desktop/sync/SyncMerge.INSTANCE Lcom/auralys/desktop/sync/SyncMerge;
   // 1a87: aload 10
   // 1a89: new com/auralys/desktop/sync/SyncStateData
   // 1a8c: dup
   // 1a8d: aconst_null
   // 1a8e: aconst_null
   // 1a8f: lconst_0
   // 1a90: bipush 7
   // 1a92: aconst_null
   // 1a93: invokespecial com/auralys/desktop/sync/SyncStateData.<init> (Ljava/util/List;Ljava/util/Map;JILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1a96: aload 7
   // 1a98: aconst_null
   // 1a99: aload 15
   // 1a9b: aconst_null
   // 1a9c: aload 14
   // 1a9e: aconst_null
   // 1a9f: aconst_null
   // 1aa0: aconst_null
   // 1aa1: sipush 234
   // 1aa4: aconst_null
   // 1aa5: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 1aa8: aload 33
   // 1aaa: invokevirtual com/auralys/desktop/sync/SyncMerge.merge (Lcom/auralys/desktop/sync/SyncLocal;Lcom/auralys/desktop/sync/SyncStateData;Lcom/auralys/desktop/sync/Snapshot;Lcom/auralys/desktop/sync/Opts;)Lcom/auralys/desktop/sync/MergeResult;
   // 1aad: astore 36
   // 1aaf: aload 3
   // 1ab0: aload 2
   // 1ab1: ldc_w "50,000 plays into an empty PC"
   // 1ab4: aload 36
   // 1ab6: invokevirtual com/auralys/desktop/sync/MergeResult.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1ab9: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 1abc: ldc_w 50000
   // 1abf: if_icmpne 1ad9
   // 1ac2: aload 36
   // 1ac4: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1ac7: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 1aca: invokeinterface java/util/List.size ()I 1
   // 1acf: ldc_w 50000
   // 1ad2: if_icmpne 1ad9
   // 1ad5: bipush 1
   // 1ad6: goto 1ada
   // 1ad9: bipush 0
   // 1ada: invokestatic java/lang/System.nanoTime ()J
   // 1add: lload 34
   // 1adf: lsub
   // 1ae0: ldc_w 1000000
   // 1ae3: i2l
   // 1ae4: ldiv
   // 1ae5: aload 36
   // 1ae7: invokevirtual com/auralys/desktop/sync/MergeResult.getLocal ()Lcom/auralys/desktop/sync/SyncLocal;
   // 1aea: invokevirtual com/auralys/desktop/sync/SyncLocal.getEvents ()Ljava/util/List;
   // 1aed: invokeinterface java/util/List.size ()I 1
   // 1af2: invokedynamic makeConcatWithConstants (JI)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 ms, kept=\u0001" ]
   // 1af7: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1afa: nop
   // 1afb: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1afe: pop
   // 1aff: aload 1
   // 1b00: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$seedPc (Ljava/io/File;)V
   // 1b03: new java/io/File
   // 1b06: dup
   // 1b07: aload 1
   // 1b08: ldc_w "liked.json"
   // 1b0b: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 1b0e: aconst_null
   // 1b0f: bipush 1
   // 1b10: aconst_null
   // 1b11: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 1b14: astore 11
   // 1b16: bipush 0
   // 1b17: istore 12
   // 1b19: lconst_0
   // 1b1a: lconst_0
   // 1b1b: bipush 0
   // 1b1c: bipush 7
   // 1b1e: aconst_null
   // 1b1f: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 1b22: astore 13
   // 1b24: getstatic com/auralys/desktop/sync/SyncNet.INSTANCE Lcom/auralys/desktop/sync/SyncNet;
   // 1b27: aload 13
   // 1b29: invokevirtual com/auralys/desktop/sync/SyncSession.qrForTest$AuralysDesktop_app ()Ljava/lang/String;
   // 1b2c: invokevirtual com/auralys/desktop/sync/SyncNet.parse (Ljava/lang/String;)Lcom/auralys/desktop/sync/SyncNet$Parsed;
   // 1b2f: astore 14
   // 1b31: aload 3
   // 1b32: aload 2
   // 1b33: ldc_w "QR text: hosts, port, 32-byte key, name"
   // 1b36: aload 14
   // 1b38: invokevirtual com/auralys/desktop/sync/SyncNet$Parsed.getHosts ()Ljava/util/List;
   // 1b3b: ldc_w "127.0.0.1"
   // 1b3e: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 1b41: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1b44: ifeq 1b81
   // 1b47: aload 14
   // 1b49: invokevirtual com/auralys/desktop/sync/SyncNet$Parsed.getPort ()I
   // 1b4c: aload 13
   // 1b4e: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 1b51: if_icmpne 1b81
   // 1b54: aload 14
   // 1b56: invokevirtual com/auralys/desktop/sync/SyncNet$Parsed.getKey ()[B
   // 1b59: arraylength
   // 1b5a: bipush 32
   // 1b5c: if_icmpne 1b81
   // 1b5f: aload 14
   // 1b61: invokevirtual com/auralys/desktop/sync/SyncNet$Parsed.getKey ()[B
   // 1b64: aload 13
   // 1b66: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 1b69: invokestatic java/util/Arrays.equals ([B[B)Z
   // 1b6c: ifeq 1b81
   // 1b6f: aload 14
   // 1b71: invokevirtual com/auralys/desktop/sync/SyncNet$Parsed.getName ()Ljava/lang/String;
   // 1b74: ldc_w "TEST-PC"
   // 1b77: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1b7a: ifeq 1b81
   // 1b7d: bipush 1
   // 1b7e: goto 1b82
   // 1b81: bipush 0
   // 1b82: aload 13
   // 1b84: invokevirtual com/auralys/desktop/sync/SyncSession.qrForTest$AuralysDesktop_app ()Ljava/lang/String;
   // 1b87: checkcast java/lang/CharSequence
   // 1b8a: astore 15
   // 1b8c: new kotlin/text/Regex
   // 1b8f: dup
   // 1b90: ldc_w "k=[^&]+"
   // 1b93: invokespecial kotlin/text/Regex.<init> (Ljava/lang/String;)V
   // 1b96: astore 16
   // 1b98: ldc_w "k=<hidden>"
   // 1b9b: astore 17
   // 1b9d: aload 16
   // 1b9f: aload 15
   // 1ba1: aload 17
   // 1ba3: invokevirtual kotlin/text/Regex.replace (Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;
   // 1ba6: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1ba9: aload 3
   // 1baa: aload 2
   // 1bab: ldc_w "listener is open and the state is Waiting"
   // 1bae: aload 13
   // 1bb0: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 1bb3: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 1bb8: instanceof com/auralys/desktop/sync/SyncUi$Waiting
   // 1bbb: ifeq 1bcd
   // 1bbe: aload 13
   // 1bc0: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 1bc3: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$portOpen (I)Z
   // 1bc6: ifeq 1bcd
   // 1bc9: bipush 1
   // 1bca: goto 1bce
   // 1bcd: bipush 0
   // 1bce: aconst_null
   // 1bcf: bipush 16
   // 1bd1: aconst_null
   // 1bd2: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1bd5: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 1bd8: dup
   // 1bd9: aload 6
   // 1bdb: aload 13
   // 1bdd: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 1be0: aload 14
   // 1be2: invokevirtual com/auralys/desktop/sync/SyncNet$Parsed.getKey ()[B
   // 1be5: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 1be8: astore 15
   // 1bea: aload 15
   // 1bec: bipush 0
   // 1bed: bipush 1
   // 1bee: aconst_null
   // 1bef: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 1bf2: aload 15
   // 1bf4: bipush 0
   // 1bf5: bipush 1
   // 1bf6: aconst_null
   // 1bf7: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 1bfa: astore 16
   // 1bfc: aload 3
   // 1bfd: aload 2
   // 1bfe: ldc_w "hello_ok from windows with name and version"
   // 1c01: aload 16
   // 1c03: ldc_w "t"
   // 1c06: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 1c09: checkcast kotlinx/serialization/json/JsonElement
   // 1c0c: dup
   // 1c0d: ifnull 1c1d
   // 1c10: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 1c13: dup
   // 1c14: ifnull 1c1d
   // 1c17: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 1c1a: goto 1c1f
   // 1c1d: pop
   // 1c1e: aconst_null
   // 1c1f: ldc_w "hello_ok"
   // 1c22: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1c25: ifeq 1ca1
   // 1c28: aload 16
   // 1c2a: ldc_w "platform"
   // 1c2d: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 1c30: checkcast kotlinx/serialization/json/JsonElement
   // 1c33: dup
   // 1c34: ifnull 1c44
   // 1c37: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 1c3a: dup
   // 1c3b: ifnull 1c44
   // 1c3e: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 1c41: goto 1c46
   // 1c44: pop
   // 1c45: aconst_null
   // 1c46: ldc_w "windows"
   // 1c49: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1c4c: ifeq 1ca1
   // 1c4f: aload 16
   // 1c51: ldc_w "device"
   // 1c54: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 1c57: checkcast kotlinx/serialization/json/JsonElement
   // 1c5a: dup
   // 1c5b: ifnull 1c6b
   // 1c5e: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 1c61: dup
   // 1c62: ifnull 1c6b
   // 1c65: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 1c68: goto 1c6d
   // 1c6b: pop
   // 1c6c: aconst_null
   // 1c6d: ldc_w "TEST-PC"
   // 1c70: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1c73: ifeq 1ca1
   // 1c76: aload 16
   // 1c78: ldc_w "v"
   // 1c7b: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 1c7e: checkcast kotlinx/serialization/json/JsonElement
   // 1c81: dup
   // 1c82: ifnull 1c92
   // 1c85: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 1c88: dup
   // 1c89: ifnull 1c92
   // 1c8c: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 1c8f: goto 1c94
   // 1c92: pop
   // 1c93: aconst_null
   // 1c94: ldc_w "1"
   // 1c97: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1c9a: ifeq 1ca1
   // 1c9d: bipush 1
   // 1c9e: goto 1ca2
   // 1ca1: bipush 0
   // 1ca2: aconst_null
   // 1ca3: bipush 16
   // 1ca5: aconst_null
   // 1ca6: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1ca9: aload 3
   // 1caa: aload 2
   // 1cab: ldc_w "state: phone connected"
   // 1cae: ldc2_w 2000
   // 1cb1: aload 13
   // 1cb3: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$14$0 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 1cb8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 1cbb: aconst_null
   // 1cbc: bipush 16
   // 1cbe: aconst_null
   // 1cbf: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1cc2: aload 15
   // 1cc4: aload 5
   // 1cc6: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.snapshot (Ljava/lang/String;)V
   // 1cc9: aload 3
   // 1cca: aload 2
   // 1ccb: ldc_w "state: preview"
   // 1cce: ldc2_w 5000
   // 1cd1: aload 13
   // 1cd3: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$14$1 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 1cd8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 1cdb: aconst_null
   // 1cdc: bipush 16
   // 1cde: aconst_null
   // 1cdf: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1ce2: aload 13
   // 1ce4: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 1ce7: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 1cec: dup
   // 1ced: ldc_w "null cannot be cast to non-null type com.auralys.desktop.sync.SyncUi.Preview"
   // 1cf0: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 1cf3: checkcast com/auralys/desktop/sync/SyncUi$Preview
   // 1cf6: invokevirtual com/auralys/desktop/sync/SyncUi$Preview.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 1cf9: astore 17
   // 1cfb: aload 7
   // 1cfd: invokevirtual com/auralys/desktop/sync/Snapshot.getDays ()Ljava/util/List;
   // 1d00: checkcast java/util/Collection
   // 1d03: aload 7
   // 1d05: invokevirtual com/auralys/desktop/sync/Snapshot.getEvents ()Ljava/util/List;
   // 1d08: checkcast java/lang/Iterable
   // 1d0b: astore 18
   // 1d0d: astore 19
   // 1d0f: bipush 0
   // 1d10: istore 20
   // 1d12: aload 18
   // 1d14: astore 21
   // 1d16: new java/util/ArrayList
   // 1d19: dup
   // 1d1a: aload 18
   // 1d1c: bipush 10
   // 1d1e: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 1d21: invokespecial java/util/ArrayList.<init> (I)V
   // 1d24: checkcast java/util/Collection
   // 1d27: astore 22
   // 1d29: bipush 0
   // 1d2a: istore 23
   // 1d2c: aload 21
   // 1d2e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1d33: astore 24
   // 1d35: aload 24
   // 1d37: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1d3c: ifeq 1d70
   // 1d3f: aload 24
   // 1d41: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1d46: astore 25
   // 1d48: aload 22
   // 1d4a: aload 25
   // 1d4c: checkcast com/auralys/desktop/sync/SnapEvent
   // 1d4f: astore 26
   // 1d51: astore 27
   // 1d53: bipush 0
   // 1d54: istore 28
   // 1d56: getstatic com/auralys/desktop/Streaks.INSTANCE Lcom/auralys/desktop/Streaks;
   // 1d59: aload 26
   // 1d5b: invokevirtual com/auralys/desktop/sync/SnapEvent.getAt ()J
   // 1d5e: invokevirtual com/auralys/desktop/Streaks.dayOf (J)J
   // 1d61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1d64: aload 27
   // 1d66: swap
   // 1d67: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1d6c: pop
   // 1d6d: goto 1d35
   // 1d70: aload 22
   // 1d72: checkcast java/util/List
   // 1d75: nop
   // 1d76: aload 19
   // 1d78: swap
   // 1d79: checkcast java/lang/Iterable
   // 1d7c: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
   // 1d7f: checkcast java/lang/Iterable
   // 1d82: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 1d85: astore 29
   // 1d87: aload 29
   // 1d89: getstatic com/auralys/desktop/Streaks.INSTANCE Lcom/auralys/desktop/Streaks;
   // 1d8c: ldc2_w 1793860000000
   // 1d8f: invokevirtual com/auralys/desktop/Streaks.dayOf (J)J
   // 1d92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 1d95: invokestatic kotlin/collections/SetsKt.setOf (Ljava/lang/Object;)Ljava/util/Set;
   // 1d98: checkcast java/lang/Iterable
   // 1d9b: invokestatic kotlin/collections/SetsKt.minus (Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
   // 1d9e: invokeinterface java/util/Set.size ()I 1
   // 1da3: istore 18
   // 1da5: aload 3
   // 1da6: aload 2
   // 1da7: ldc_w "preview counts (Favorit is matched by name, so only 2 new playlists)"
   // 1daa: aload 17
   // 1dac: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewPlaylists ()I
   // 1daf: bipush 2
   // 1db0: if_icmpne 1dfe
   // 1db3: aload 17
   // 1db5: invokevirtual com/auralys/desktop/sync/SyncCounts.getPlaylistsExtended ()I
   // 1db8: ifne 1dfe
   // 1dbb: aload 17
   // 1dbd: invokevirtual com/auralys/desktop/sync/SyncCounts.getSongsAddedToPlaylists ()I
   // 1dc0: bipush 4
   // 1dc1: if_icmpne 1dfe
   // 1dc4: aload 17
   // 1dc6: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewLiked ()I
   // 1dc9: bipush 2
   // 1dca: if_icmpne 1dfe
   // 1dcd: aload 17
   // 1dcf: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSaved ()I
   // 1dd2: bipush 3
   // 1dd3: if_icmpne 1dfe
   // 1dd6: aload 17
   // 1dd8: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 1ddb: bipush 3
   // 1ddc: if_icmpne 1dfe
   // 1ddf: aload 17
   // 1de1: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewSearches ()I
   // 1de4: bipush 3
   // 1de5: if_icmpne 1dfe
   // 1de8: aload 17
   // 1dea: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewDays ()I
   // 1ded: iload 18
   // 1def: if_icmpne 1dfe
   // 1df2: aload 17
   // 1df4: invokevirtual com/auralys/desktop/sync/SyncCounts.getSkipped ()I
   // 1df7: ifne 1dfe
   // 1dfa: bipush 1
   // 1dfb: goto 1dff
   // 1dfe: bipush 0
   // 1dff: aload 17
   // 1e01: invokevirtual com/auralys/desktop/sync/SyncCounts.toString ()Ljava/lang/String;
   // 1e04: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1e07: aload 3
   // 1e08: aload 2
   // 1e09: ldc_w "preview applied NOTHING"
   // 1e0c: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1e0f: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 1e12: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 1e15: bipush 1
   // 1e16: if_icmpne 1e67
   // 1e19: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1e1c: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 1e1f: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 1e22: bipush 1
   // 1e23: if_icmpne 1e67
   // 1e26: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1e29: invokevirtual com/auralys/desktop/Store.getSaved ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 1e2c: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 1e2f: bipush 1
   // 1e30: if_icmpne 1e67
   // 1e33: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1e36: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 1e39: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 1e3c: bipush 1
   // 1e3d: if_icmpne 1e67
   // 1e40: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 1e43: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 1e46: invokevirtual com/auralys/desktop/Settings.getRecentSearches ()Ljava/util/List;
   // 1e49: invokeinterface java/util/List.size ()I 1
   // 1e4e: bipush 1
   // 1e4f: if_icmpne 1e67
   // 1e52: new java/io/File
   // 1e55: dup
   // 1e56: aload 1
   // 1e57: ldc_w "sync-backup"
   // 1e5a: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 1e5d: invokevirtual java/io/File.exists ()Z
   // 1e60: ifne 1e67
   // 1e63: bipush 1
   // 1e64: goto 1e68
   // 1e67: bipush 0
   // 1e68: aconst_null
   // 1e69: bipush 16
   // 1e6b: aconst_null
   // 1e6c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e6f: aload 13
   // 1e71: bipush 1
   // 1e72: invokevirtual com/auralys/desktop/sync/SyncSession.decide (Z)V
   // 1e75: aload 15
   // 1e77: sipush 15000
   // 1e7a: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read (I)Lkotlinx/serialization/json/JsonObject;
   // 1e7d: astore 20
   // 1e7f: aload 3
   // 1e80: aload 2
   // 1e81: ldc_w "PC sends its snapshot after the merge"
   // 1e84: aload 20
   // 1e86: ldc_w "t"
   // 1e89: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 1e8c: checkcast kotlinx/serialization/json/JsonElement
   // 1e8f: dup
   // 1e90: ifnull 1ea0
   // 1e93: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 1e96: dup
   // 1e97: ifnull 1ea0
   // 1e9a: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 1e9d: goto 1ea2
   // 1ea0: pop
   // 1ea1: aconst_null
   // 1ea2: ldc_w "snapshot"
   // 1ea5: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1ea8: aconst_null
   // 1ea9: bipush 16
   // 1eab: aconst_null
   // 1eac: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1eaf: aload 6
   // 1eb1: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 1eb4: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 1eb7: checkcast kotlinx/serialization/DeserializationStrategy
   // 1eba: aload 20
   // 1ebc: ldc_w "data"
   // 1ebf: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 1ec2: dup
   // 1ec3: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1ec6: checkcast kotlinx/serialization/json/JsonElement
   // 1ec9: invokevirtual kotlinx/serialization/json/Json.decodeFromJsonElement (Lkotlinx/serialization/DeserializationStrategy;Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Object;
   // 1ecc: checkcast com/auralys/desktop/sync/Snapshot
   // 1ecf: astore 21
   // 1ed1: aload 3
   // 1ed2: aload 2
   // 1ed3: ldc_w "returned snapshot is the union"
   // 1ed6: aload 21
   // 1ed8: invokevirtual com/auralys/desktop/sync/Snapshot.getPlatform ()Ljava/lang/String;
   // 1edb: ldc_w "windows"
   // 1ede: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1ee1: ifeq 1fc4
   // 1ee4: aload 21
   // 1ee6: invokevirtual com/auralys/desktop/sync/Snapshot.getLiked ()Ljava/util/List;
   // 1ee9: checkcast java/lang/Iterable
   // 1eec: astore 22
   // 1eee: astore 30
   // 1ef0: astore 27
   // 1ef2: astore 19
   // 1ef4: bipush 0
   // 1ef5: istore 23
   // 1ef7: aload 22
   // 1ef9: astore 24
   // 1efb: new java/util/ArrayList
   // 1efe: dup
   // 1eff: aload 22
   // 1f01: bipush 10
   // 1f03: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 1f06: invokespecial java/util/ArrayList.<init> (I)V
   // 1f09: checkcast java/util/Collection
   // 1f0c: astore 25
   // 1f0e: bipush 0
   // 1f0f: istore 26
   // 1f11: aload 24
   // 1f13: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 1f18: astore 28
   // 1f1a: aload 28
   // 1f1c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1f21: ifeq 1f4c
   // 1f24: aload 28
   // 1f26: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1f2b: astore 31
   // 1f2d: aload 25
   // 1f2f: aload 31
   // 1f31: checkcast com/auralys/desktop/sync/SnapLiked
   // 1f34: astore 32
   // 1f36: astore 33
   // 1f38: bipush 0
   // 1f39: istore 34
   // 1f3b: aload 32
   // 1f3d: invokevirtual com/auralys/desktop/sync/SnapLiked.getId ()Ljava/lang/String;
   // 1f40: aload 33
   // 1f42: swap
   // 1f43: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 1f48: pop
   // 1f49: goto 1f1a
   // 1f4c: aload 25
   // 1f4e: checkcast java/util/List
   // 1f51: nop
   // 1f52: astore 33
   // 1f54: aload 19
   // 1f56: aload 27
   // 1f58: aload 30
   // 1f5a: aload 33
   // 1f5c: checkcast java/lang/Iterable
   // 1f5f: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 1f62: bipush 3
   // 1f63: anewarray 97
   // 1f66: astore 22
   // 1f68: aload 22
   // 1f6a: bipush 0
   // 1f6b: ldc_w "pcOnly1"
   // 1f6e: aastore
   // 1f6f: aload 22
   // 1f71: bipush 1
   // 1f72: ldc_w "dQw4w9WgXcQ"
   // 1f75: aastore
   // 1f76: aload 22
   // 1f78: bipush 2
   // 1f79: ldc_w "kJQP7kiw5Fk"
   // 1f7c: aastore
   // 1f7d: aload 22
   // 1f7f: invokestatic kotlin/collections/SetsKt.setOf ([Ljava/lang/Object;)Ljava/util/Set;
   // 1f82: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 1f85: ifeq 1fc4
   // 1f88: aload 21
   // 1f8a: invokevirtual com/auralys/desktop/sync/Snapshot.getEvents ()Ljava/util/List;
   // 1f8d: invokeinterface java/util/List.size ()I 1
   // 1f92: bipush 4
   // 1f93: if_icmpne 1fc4
   // 1f96: aload 21
   // 1f98: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 1f9b: invokeinterface java/util/List.size ()I 1
   // 1fa0: bipush 3
   // 1fa1: if_icmpne 1fc4
   // 1fa4: aload 21
   // 1fa6: invokevirtual com/auralys/desktop/sync/Snapshot.getSaved ()Ljava/util/List;
   // 1fa9: invokeinterface java/util/List.size ()I 1
   // 1fae: bipush 4
   // 1faf: if_icmpne 1fc4
   // 1fb2: aload 21
   // 1fb4: invokevirtual com/auralys/desktop/sync/Snapshot.getSearches ()Ljava/util/List;
   // 1fb7: invokeinterface java/util/List.size ()I 1
   // 1fbc: bipush 4
   // 1fbd: if_icmpne 1fc4
   // 1fc0: bipush 1
   // 1fc1: goto 1fc5
   // 1fc4: bipush 0
   // 1fc5: aload 21
   // 1fc7: invokevirtual com/auralys/desktop/sync/Snapshot.getLiked ()Ljava/util/List;
   // 1fca: invokeinterface java/util/List.size ()I 1
   // 1fcf: aload 21
   // 1fd1: invokevirtual com/auralys/desktop/sync/Snapshot.getEvents ()Ljava/util/List;
   // 1fd4: invokeinterface java/util/List.size ()I 1
   // 1fd9: aload 21
   // 1fdb: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 1fde: invokeinterface java/util/List.size ()I 1
   // 1fe3: aload 21
   // 1fe5: invokevirtual com/auralys/desktop/sync/Snapshot.getSaved ()Ljava/util/List;
   // 1fe8: invokeinterface java/util/List.size ()I 1
   // 1fed: aload 21
   // 1fef: invokevirtual com/auralys/desktop/sync/Snapshot.getSearches ()Ljava/util/List;
   // 1ff2: invokeinterface java/util/List.size ()I 1
   // 1ff7: invokedynamic makeConcatWithConstants (IIIII)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "liked=\u0001 events=\u0001 playlists=\u0001 saved=\u0001 searches=\u0001" ]
   // 1ffc: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 1fff: aload 3
   // 2000: aload 2
   // 2001: ldc_w "returned snapshot: Favorit keeps the phone's sid, the PC's own song joined it"
   // 2004: aload 21
   // 2006: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 2009: checkcast java/lang/Iterable
   // 200c: astore 22
   // 200e: astore 30
   // 2010: astore 27
   // 2012: astore 19
   // 2014: bipush 0
   // 2015: istore 23
   // 2017: aload 22
   // 2019: instanceof java/util/Collection
   // 201c: ifeq 2030
   // 201f: aload 22
   // 2021: checkcast java/util/Collection
   // 2024: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 2029: ifeq 2030
   // 202c: bipush 0
   // 202d: goto 2090
   // 2030: aload 22
   // 2032: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2037: astore 24
   // 2039: aload 24
   // 203b: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2040: ifeq 208f
   // 2043: aload 24
   // 2045: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 204a: astore 25
   // 204c: aload 25
   // 204e: checkcast com/auralys/desktop/sync/SnapPlaylist
   // 2051: astore 26
   // 2053: bipush 0
   // 2054: istore 28
   // 2056: aload 26
   // 2058: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getName ()Ljava/lang/String;
   // 205b: ldc_w "Favorit"
   // 205e: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2061: ifeq 2087
   // 2064: aload 26
   // 2066: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getSid ()Ljava/lang/String;
   // 2069: ldc_w "pl-1793100000000"
   // 206c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 206f: ifeq 2087
   // 2072: aload 26
   // 2074: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getSongs ()Ljava/util/List;
   // 2077: ldc_w "pcOnly1"
   // 207a: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 207d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2080: ifeq 2087
   // 2083: bipush 1
   // 2084: goto 2088
   // 2087: bipush 0
   // 2088: ifeq 2039
   // 208b: bipush 1
   // 208c: goto 2090
   // 208f: bipush 0
   // 2090: istore 33
   // 2092: aload 19
   // 2094: aload 27
   // 2096: aload 30
   // 2098: iload 33
   // 209a: ifeq 2129
   // 209d: aload 21
   // 209f: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 20a2: checkcast java/lang/Iterable
   // 20a5: astore 22
   // 20a7: astore 30
   // 20a9: astore 27
   // 20ab: astore 19
   // 20ad: bipush 0
   // 20ae: istore 23
   // 20b0: aload 22
   // 20b2: instanceof java/util/Collection
   // 20b5: ifeq 20c9
   // 20b8: aload 22
   // 20ba: checkcast java/util/Collection
   // 20bd: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 20c2: ifeq 20c9
   // 20c5: bipush 0
   // 20c6: goto 2118
   // 20c9: aload 22
   // 20cb: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 20d0: astore 24
   // 20d2: aload 24
   // 20d4: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 20d9: ifeq 2117
   // 20dc: aload 24
   // 20de: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 20e3: astore 25
   // 20e5: aload 25
   // 20e7: checkcast com/auralys/desktop/sync/SnapPlaylist
   // 20ea: astore 26
   // 20ec: bipush 0
   // 20ed: istore 28
   // 20ef: aload 26
   // 20f1: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getSid ()Ljava/lang/String;
   // 20f4: ldc_w "LPonline01"
   // 20f7: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 20fa: ifeq 210f
   // 20fd: aload 26
   // 20ff: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getBrowseId ()Ljava/lang/String;
   // 2102: ldc_w "VLPLabcdefghijklmnop"
   // 2105: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2108: ifeq 210f
   // 210b: bipush 1
   // 210c: goto 2110
   // 210f: bipush 0
   // 2110: ifeq 20d2
   // 2113: bipush 1
   // 2114: goto 2118
   // 2117: bipush 0
   // 2118: istore 33
   // 211a: aload 19
   // 211c: aload 27
   // 211e: aload 30
   // 2120: iload 33
   // 2122: ifeq 2129
   // 2125: bipush 1
   // 2126: goto 212a
   // 2129: bipush 0
   // 212a: aconst_null
   // 212b: bipush 16
   // 212d: aconst_null
   // 212e: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2131: aload 3
   // 2132: aload 2
   // 2133: ldc_w "returned snapshot carries every referenced song"
   // 2136: aload 21
   // 2138: invokevirtual com/auralys/desktop/sync/Snapshot.getLiked ()Ljava/util/List;
   // 213b: checkcast java/lang/Iterable
   // 213e: astore 22
   // 2140: astore 30
   // 2142: astore 27
   // 2144: astore 19
   // 2146: bipush 0
   // 2147: istore 23
   // 2149: aload 22
   // 214b: astore 24
   // 214d: new java/util/ArrayList
   // 2150: dup
   // 2151: aload 22
   // 2153: bipush 10
   // 2155: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 2158: invokespecial java/util/ArrayList.<init> (I)V
   // 215b: checkcast java/util/Collection
   // 215e: astore 25
   // 2160: bipush 0
   // 2161: istore 26
   // 2163: aload 24
   // 2165: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 216a: astore 28
   // 216c: aload 28
   // 216e: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2173: ifeq 219e
   // 2176: aload 28
   // 2178: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 217d: astore 31
   // 217f: aload 25
   // 2181: aload 31
   // 2183: checkcast com/auralys/desktop/sync/SnapLiked
   // 2186: astore 32
   // 2188: astore 33
   // 218a: bipush 0
   // 218b: istore 34
   // 218d: aload 32
   // 218f: invokevirtual com/auralys/desktop/sync/SnapLiked.getId ()Ljava/lang/String;
   // 2192: aload 33
   // 2194: swap
   // 2195: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 219a: pop
   // 219b: goto 216c
   // 219e: aload 25
   // 21a0: checkcast java/util/List
   // 21a3: nop
   // 21a4: astore 33
   // 21a6: aload 19
   // 21a8: aload 27
   // 21aa: aload 30
   // 21ac: aload 33
   // 21ae: checkcast java/util/Collection
   // 21b1: aload 21
   // 21b3: invokevirtual com/auralys/desktop/sync/Snapshot.getEvents ()Ljava/util/List;
   // 21b6: checkcast java/lang/Iterable
   // 21b9: astore 22
   // 21bb: astore 33
   // 21bd: astore 30
   // 21bf: astore 27
   // 21c1: astore 19
   // 21c3: bipush 0
   // 21c4: istore 23
   // 21c6: aload 22
   // 21c8: astore 24
   // 21ca: new java/util/ArrayList
   // 21cd: dup
   // 21ce: aload 22
   // 21d0: bipush 10
   // 21d2: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 21d5: invokespecial java/util/ArrayList.<init> (I)V
   // 21d8: checkcast java/util/Collection
   // 21db: astore 25
   // 21dd: bipush 0
   // 21de: istore 26
   // 21e0: aload 24
   // 21e2: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 21e7: astore 28
   // 21e9: aload 28
   // 21eb: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 21f0: ifeq 221b
   // 21f3: aload 28
   // 21f5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 21fa: astore 31
   // 21fc: aload 25
   // 21fe: aload 31
   // 2200: checkcast com/auralys/desktop/sync/SnapEvent
   // 2203: astore 32
   // 2205: astore 35
   // 2207: bipush 0
   // 2208: istore 34
   // 220a: aload 32
   // 220c: invokevirtual com/auralys/desktop/sync/SnapEvent.getId ()Ljava/lang/String;
   // 220f: aload 35
   // 2211: swap
   // 2212: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 2217: pop
   // 2218: goto 21e9
   // 221b: aload 25
   // 221d: checkcast java/util/List
   // 2220: nop
   // 2221: astore 35
   // 2223: aload 19
   // 2225: aload 27
   // 2227: aload 30
   // 2229: aload 33
   // 222b: aload 35
   // 222d: checkcast java/lang/Iterable
   // 2230: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
   // 2233: checkcast java/util/Collection
   // 2236: aload 21
   // 2238: invokevirtual com/auralys/desktop/sync/Snapshot.getPlaylists ()Ljava/util/List;
   // 223b: checkcast java/lang/Iterable
   // 223e: astore 22
   // 2240: astore 33
   // 2242: astore 30
   // 2244: astore 27
   // 2246: astore 19
   // 2248: bipush 0
   // 2249: istore 23
   // 224b: aload 22
   // 224d: astore 24
   // 224f: new java/util/ArrayList
   // 2252: dup
   // 2253: invokespecial java/util/ArrayList.<init> ()V
   // 2256: checkcast java/util/Collection
   // 2259: astore 25
   // 225b: bipush 0
   // 225c: istore 26
   // 225e: aload 24
   // 2260: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2265: astore 28
   // 2267: aload 28
   // 2269: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 226e: ifeq 2299
   // 2271: aload 28
   // 2273: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 2278: astore 31
   // 227a: aload 31
   // 227c: checkcast com/auralys/desktop/sync/SnapPlaylist
   // 227f: astore 32
   // 2281: bipush 0
   // 2282: istore 34
   // 2284: aload 32
   // 2286: invokevirtual com/auralys/desktop/sync/SnapPlaylist.getSongs ()Ljava/util/List;
   // 2289: checkcast java/lang/Iterable
   // 228c: astore 32
   // 228e: aload 25
   // 2290: aload 32
   // 2292: invokestatic kotlin/collections/CollectionsKt.addAll (Ljava/util/Collection;Ljava/lang/Iterable;)Z
   // 2295: pop
   // 2296: goto 2267
   // 2299: aload 25
   // 229b: checkcast java/util/List
   // 229e: nop
   // 229f: astore 35
   // 22a1: aload 19
   // 22a3: aload 27
   // 22a5: aload 30
   // 22a7: aload 33
   // 22a9: aload 35
   // 22ab: checkcast java/lang/Iterable
   // 22ae: invokestatic kotlin/collections/CollectionsKt.plus (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
   // 22b1: checkcast java/lang/Iterable
   // 22b4: invokestatic kotlin/collections/CollectionsKt.toSet (Ljava/lang/Iterable;)Ljava/util/Set;
   // 22b7: checkcast java/lang/Iterable
   // 22ba: astore 22
   // 22bc: astore 30
   // 22be: astore 27
   // 22c0: astore 19
   // 22c2: bipush 0
   // 22c3: istore 23
   // 22c5: aload 22
   // 22c7: instanceof java/util/Collection
   // 22ca: ifeq 22de
   // 22cd: aload 22
   // 22cf: checkcast java/util/Collection
   // 22d2: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 22d7: ifeq 22de
   // 22da: bipush 1
   // 22db: goto 236b
   // 22de: aload 22
   // 22e0: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 22e5: astore 24
   // 22e7: aload 24
   // 22e9: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 22ee: ifeq 236a
   // 22f1: aload 24
   // 22f3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 22f8: astore 25
   // 22fa: aload 25
   // 22fc: checkcast java/lang/String
   // 22ff: astore 26
   // 2301: bipush 0
   // 2302: istore 28
   // 2304: aload 21
   // 2306: invokevirtual com/auralys/desktop/sync/Snapshot.getSongs ()Ljava/util/List;
   // 2309: checkcast java/lang/Iterable
   // 230c: astore 31
   // 230e: bipush 0
   // 230f: istore 32
   // 2311: aload 31
   // 2313: instanceof java/util/Collection
   // 2316: ifeq 232a
   // 2319: aload 31
   // 231b: checkcast java/util/Collection
   // 231e: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 2323: ifeq 232a
   // 2326: bipush 0
   // 2327: goto 2362
   // 232a: aload 31
   // 232c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2331: astore 34
   // 2333: aload 34
   // 2335: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 233a: ifeq 2361
   // 233d: aload 34
   // 233f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 2344: astore 36
   // 2346: aload 36
   // 2348: checkcast com/auralys/desktop/sync/SnapSong
   // 234b: astore 37
   // 234d: bipush 0
   // 234e: istore 38
   // 2350: aload 37
   // 2352: invokevirtual com/auralys/desktop/sync/SnapSong.getId ()Ljava/lang/String;
   // 2355: aload 26
   // 2357: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 235a: ifeq 2333
   // 235d: bipush 1
   // 235e: goto 2362
   // 2361: bipush 0
   // 2362: nop
   // 2363: ifne 22e7
   // 2366: bipush 0
   // 2367: goto 236b
   // 236a: bipush 1
   // 236b: istore 33
   // 236d: aload 19
   // 236f: aload 27
   // 2371: aload 30
   // 2373: iload 33
   // 2375: aconst_null
   // 2376: bipush 16
   // 2378: aconst_null
   // 2379: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 237c: aload 15
   // 237e: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.getChan ()Lcom/auralys/desktop/sync/FramedChannel;
   // 2381: ldc_w "{\"t\":\"done\",\"summary\":{\"liked\":1,\"playlists\":2}}"
   // 2384: invokevirtual com/auralys/desktop/sync/FramedChannel.send (Ljava/lang/String;)V
   // 2387: aload 3
   // 2388: aload 2
   // 2389: ldc_w "state: done"
   // 238c: ldc2_w 5000
   // 238f: aload 13
   // 2391: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$14$10 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2396: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2399: aconst_null
   // 239a: bipush 16
   // 239c: aconst_null
   // 239d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 23a0: aload 13
   // 23a2: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 23a5: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 23aa: dup
   // 23ab: ldc_w "null cannot be cast to non-null type com.auralys.desktop.sync.SyncUi.Done"
   // 23ae: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 23b1: checkcast com/auralys/desktop/sync/SyncUi$Done
   // 23b4: astore 22
   // 23b6: aload 3
   // 23b7: aload 2
   // 23b8: ldc_w "done carries the counts, the backup folder and the phone's summary"
   // 23bb: aload 22
   // 23bd: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 23c0: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewLiked ()I
   // 23c3: bipush 2
   // 23c4: if_icmpne 240e
   // 23c7: new java/io/File
   // 23ca: dup
   // 23cb: aload 22
   // 23cd: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getBackup ()Ljava/lang/String;
   // 23d0: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 23d3: invokevirtual java/io/File.isDirectory ()Z
   // 23d6: ifeq 240e
   // 23d9: aload 22
   // 23db: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getPhoneSummary ()Ljava/lang/String;
   // 23de: dup
   // 23df: ifnull 23fd
   // 23e2: checkcast java/lang/CharSequence
   // 23e5: ldc_w "playlists"
   // 23e8: checkcast java/lang/CharSequence
   // 23eb: bipush 0
   // 23ec: bipush 2
   // 23ed: aconst_null
   // 23ee: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 23f1: bipush 1
   // 23f2: if_icmpne 23f9
   // 23f5: bipush 1
   // 23f6: goto 23ff
   // 23f9: bipush 0
   // 23fa: goto 23ff
   // 23fd: pop
   // 23fe: bipush 0
   // 23ff: ifeq 240e
   // 2402: aload 22
   // 2404: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getWarning ()Ljava/lang/String;
   // 2407: ifnonnull 240e
   // 240a: bipush 1
   // 240b: goto 240f
   // 240e: bipush 0
   // 240f: aload 22
   // 2411: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getBackup ()Ljava/lang/String;
   // 2414: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 2417: aload 3
   // 2418: aload 2
   // 2419: ldc_w "safety backup holds the OLD files"
   // 241c: new java/io/File
   // 241f: dup
   // 2420: aload 22
   // 2422: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getBackup ()Ljava/lang/String;
   // 2425: ldc_w "liked.json"
   // 2428: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 242b: aconst_null
   // 242c: bipush 1
   // 242d: aconst_null
   // 242e: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 2431: aload 11
   // 2433: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2436: ifeq 2467
   // 2439: new java/io/File
   // 243c: dup
   // 243d: aload 22
   // 243f: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getBackup ()Ljava/lang/String;
   // 2442: ldc_w "playlists.json"
   // 2445: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 2448: invokevirtual java/io/File.isFile ()Z
   // 244b: ifeq 2467
   // 244e: new java/io/File
   // 2451: dup
   // 2452: aload 22
   // 2454: invokevirtual com/auralys/desktop/sync/SyncUi$Done.getBackup ()Ljava/lang/String;
   // 2457: ldc_w "events.json"
   // 245a: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 245d: invokevirtual java/io/File.isFile ()Z
   // 2460: ifeq 2467
   // 2463: bipush 1
   // 2464: goto 2468
   // 2467: bipush 0
   // 2468: aconst_null
   // 2469: bipush 16
   // 246b: aconst_null
   // 246c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 246f: aload 3
   // 2470: aload 2
   // 2471: ldc_w "PC data now holds the union"
   // 2474: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2477: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 247a: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 247d: bipush 3
   // 247e: if_icmpne 24be
   // 2481: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2484: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2487: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 248a: bipush 3
   // 248b: if_icmpne 24be
   // 248e: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2491: invokevirtual com/auralys/desktop/Store.getSaved ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2494: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2497: bipush 4
   // 2498: if_icmpne 24be
   // 249b: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 249e: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 24a1: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 24a4: bipush 4
   // 24a5: if_icmpne 24be
   // 24a8: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 24ab: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 24ae: invokevirtual com/auralys/desktop/Settings.getRecentSearches ()Ljava/util/List;
   // 24b1: invokeinterface java/util/List.size ()I 1
   // 24b6: bipush 4
   // 24b7: if_icmpne 24be
   // 24ba: bipush 1
   // 24bb: goto 24bf
   // 24be: bipush 0
   // 24bf: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 24c2: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 24c5: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 24c8: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 24cb: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 24ce: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 24d1: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 24d4: invokevirtual com/auralys/desktop/Store.getSaved ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 24d7: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 24da: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 24dd: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 24e0: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 24e3: invokedynamic makeConcatWithConstants (IIII)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "liked=\u0001 pl=\u0001 saved=\u0001 ev=\u0001" ]
   // 24e8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 24eb: aload 3
   // 24ec: aload 2
   // 24ed: ldc_w "Favorit on the PC gained no duplicate and kept local songs"
   // 24f0: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 24f3: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 24f6: checkcast java/lang/Iterable
   // 24f9: astore 23
   // 24fb: astore 30
   // 24fd: astore 27
   // 24ff: astore 19
   // 2501: bipush 0
   // 2502: istore 24
   // 2504: aload 23
   // 2506: instanceof java/util/Collection
   // 2509: ifeq 251d
   // 250c: aload 23
   // 250e: checkcast java/util/Collection
   // 2511: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 2516: ifeq 251d
   // 2519: bipush 0
   // 251a: goto 2564
   // 251d: bipush 0
   // 251e: istore 25
   // 2520: aload 23
   // 2522: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2527: astore 26
   // 2529: aload 26
   // 252b: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2530: ifeq 2562
   // 2533: aload 26
   // 2535: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 253a: astore 28
   // 253c: aload 28
   // 253e: checkcast com/auralys/desktop/UserPlaylist
   // 2541: astore 31
   // 2543: bipush 0
   // 2544: istore 32
   // 2546: aload 31
   // 2548: invokevirtual com/auralys/desktop/UserPlaylist.getName ()Ljava/lang/String;
   // 254b: ldc_w "Favorit"
   // 254e: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2551: ifeq 2529
   // 2554: iinc 25 1
   // 2557: iload 25
   // 2559: ifge 2529
   // 255c: invokestatic kotlin/collections/CollectionsKt.throwCountOverflow ()V
   // 255f: goto 2529
   // 2562: iload 25
   // 2564: istore 33
   // 2566: aload 19
   // 2568: aload 27
   // 256a: aload 30
   // 256c: iload 33
   // 256e: bipush 1
   // 256f: if_icmpne 265d
   // 2572: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2575: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2578: checkcast java/lang/Iterable
   // 257b: astore 23
   // 257d: astore 30
   // 257f: astore 27
   // 2581: astore 19
   // 2583: bipush 0
   // 2584: istore 24
   // 2586: aload 23
   // 2588: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 258d: astore 25
   // 258f: aload 25
   // 2591: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2596: ifeq 25bf
   // 2599: aload 25
   // 259b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 25a0: astore 26
   // 25a2: aload 26
   // 25a4: checkcast com/auralys/desktop/UserPlaylist
   // 25a7: astore 28
   // 25a9: bipush 0
   // 25aa: istore 31
   // 25ac: aload 28
   // 25ae: invokevirtual com/auralys/desktop/UserPlaylist.getName ()Ljava/lang/String;
   // 25b1: ldc_w "Favorit"
   // 25b4: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 25b7: ifeq 258f
   // 25ba: aload 26
   // 25bc: goto 25ca
   // 25bf: new java/util/NoSuchElementException
   // 25c2: dup
   // 25c3: ldc_w "Collection contains no element matching the predicate."
   // 25c6: invokespecial java/util/NoSuchElementException.<init> (Ljava/lang/String;)V
   // 25c9: athrow
   // 25ca: astore 33
   // 25cc: aload 19
   // 25ce: aload 27
   // 25d0: aload 30
   // 25d2: aload 33
   // 25d4: checkcast com/auralys/desktop/UserPlaylist
   // 25d7: invokevirtual com/auralys/desktop/UserPlaylist.getSongs ()Ljava/util/List;
   // 25da: checkcast java/lang/Iterable
   // 25dd: astore 23
   // 25df: astore 30
   // 25e1: astore 27
   // 25e3: astore 19
   // 25e5: bipush 0
   // 25e6: istore 24
   // 25e8: aload 23
   // 25ea: astore 25
   // 25ec: new java/util/ArrayList
   // 25ef: dup
   // 25f0: aload 23
   // 25f2: bipush 10
   // 25f4: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 25f7: invokespecial java/util/ArrayList.<init> (I)V
   // 25fa: checkcast java/util/Collection
   // 25fd: astore 26
   // 25ff: bipush 0
   // 2600: istore 28
   // 2602: aload 25
   // 2604: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2609: astore 31
   // 260b: aload 31
   // 260d: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2612: ifeq 263d
   // 2615: aload 31
   // 2617: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 261c: astore 32
   // 261e: aload 26
   // 2620: aload 32
   // 2622: checkcast com/auralys/desktop/SavedSong
   // 2625: astore 34
   // 2627: astore 33
   // 2629: bipush 0
   // 262a: istore 36
   // 262c: aload 34
   // 262e: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 2631: aload 33
   // 2633: swap
   // 2634: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 2639: pop
   // 263a: goto 260b
   // 263d: aload 26
   // 263f: checkcast java/util/List
   // 2642: nop
   // 2643: astore 33
   // 2645: aload 19
   // 2647: aload 27
   // 2649: aload 30
   // 264b: aload 33
   // 264d: ldc_w "pcOnly1"
   // 2650: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 2653: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2656: ifeq 265d
   // 2659: bipush 1
   // 265a: goto 265e
   // 265d: bipush 0
   // 265e: aconst_null
   // 265f: bipush 16
   // 2661: aconst_null
   // 2662: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2665: aload 3
   // 2666: aload 2
   // 2667: ldc_w "new liked songs are in front, the PC's old one stays"
   // 266a: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 266d: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2670: checkcast java/lang/Iterable
   // 2673: astore 23
   // 2675: astore 30
   // 2677: astore 27
   // 2679: astore 19
   // 267b: bipush 0
   // 267c: istore 24
   // 267e: aload 23
   // 2680: astore 25
   // 2682: new java/util/ArrayList
   // 2685: dup
   // 2686: aload 23
   // 2688: bipush 10
   // 268a: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 268d: invokespecial java/util/ArrayList.<init> (I)V
   // 2690: checkcast java/util/Collection
   // 2693: astore 26
   // 2695: bipush 0
   // 2696: istore 28
   // 2698: aload 25
   // 269a: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 269f: astore 31
   // 26a1: aload 31
   // 26a3: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 26a8: ifeq 26d3
   // 26ab: aload 31
   // 26ad: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 26b2: astore 32
   // 26b4: aload 26
   // 26b6: aload 32
   // 26b8: checkcast com/auralys/desktop/SavedSong
   // 26bb: astore 34
   // 26bd: astore 33
   // 26bf: bipush 0
   // 26c0: istore 36
   // 26c2: aload 34
   // 26c4: invokevirtual com/auralys/desktop/SavedSong.getId ()Ljava/lang/String;
   // 26c7: aload 33
   // 26c9: swap
   // 26ca: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 26cf: pop
   // 26d0: goto 26a1
   // 26d3: aload 26
   // 26d5: checkcast java/util/List
   // 26d8: nop
   // 26d9: astore 33
   // 26db: aload 19
   // 26dd: aload 27
   // 26df: aload 30
   // 26e1: aload 33
   // 26e3: bipush 3
   // 26e4: anewarray 97
   // 26e7: astore 23
   // 26e9: aload 23
   // 26eb: bipush 0
   // 26ec: ldc_w "dQw4w9WgXcQ"
   // 26ef: aastore
   // 26f0: aload 23
   // 26f2: bipush 1
   // 26f3: ldc_w "kJQP7kiw5Fk"
   // 26f6: aastore
   // 26f7: aload 23
   // 26f9: bipush 2
   // 26fa: ldc_w "pcOnly1"
   // 26fd: aastore
   // 26fe: aload 23
   // 2700: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 2703: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2706: aconst_null
   // 2707: bipush 16
   // 2709: aconst_null
   // 270a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 270d: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2710: invokevirtual com/auralys/desktop/Store.flush ()V
   // 2713: aload 3
   // 2714: aload 2
   // 2715: ldc_w "files were written atomically (no .tmp) and hold the new data"
   // 2718: aload 1
   // 2719: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
   // 271c: astore 23
   // 271e: bipush 0
   // 271f: istore 24
   // 2721: aload 23
   // 2723: dup
   // 2724: ifnonnull 272c
   // 2727: pop
   // 2728: bipush 0
   // 2729: anewarray 11
   // 272c: astore 23
   // 272e: astore 30
   // 2730: astore 27
   // 2732: astore 19
   // 2734: bipush 0
   // 2735: istore 24
   // 2737: bipush 0
   // 2738: istore 25
   // 273a: aload 23
   // 273c: arraylength
   // 273d: istore 26
   // 273f: iload 25
   // 2741: iload 26
   // 2743: if_icmpge 2776
   // 2746: aload 23
   // 2748: iload 25
   // 274a: aaload
   // 274b: astore 28
   // 274d: aload 28
   // 274f: astore 31
   // 2751: bipush 0
   // 2752: istore 32
   // 2754: aload 31
   // 2756: invokevirtual java/io/File.getName ()Ljava/lang/String;
   // 2759: dup
   // 275a: ldc_w "getName(...)"
   // 275d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 2760: ldc_w ".tmp"
   // 2763: bipush 0
   // 2764: bipush 2
   // 2765: aconst_null
   // 2766: invokestatic kotlin/text/StringsKt.endsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 2769: ifeq 2770
   // 276c: bipush 0
   // 276d: goto 2777
   // 2770: iinc 25 1
   // 2773: goto 273f
   // 2776: bipush 1
   // 2777: istore 33
   // 2779: aload 19
   // 277b: aload 27
   // 277d: aload 30
   // 277f: iload 33
   // 2781: ifeq 27f1
   // 2784: new java/io/File
   // 2787: dup
   // 2788: aload 1
   // 2789: ldc_w "liked.json"
   // 278c: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 278f: aconst_null
   // 2790: bipush 1
   // 2791: aconst_null
   // 2792: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 2795: checkcast java/lang/CharSequence
   // 2798: ldc_w "dQw4w9WgXcQ"
   // 279b: checkcast java/lang/CharSequence
   // 279e: bipush 0
   // 279f: bipush 2
   // 27a0: aconst_null
   // 27a1: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 27a4: ifeq 27f1
   // 27a7: new java/io/File
   // 27aa: dup
   // 27ab: aload 1
   // 27ac: ldc_w "events.json"
   // 27af: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 27b2: aconst_null
   // 27b3: bipush 1
   // 27b4: aconst_null
   // 27b5: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 27b8: checkcast java/lang/CharSequence
   // 27bb: ldc_w "1793875000000"
   // 27be: checkcast java/lang/CharSequence
   // 27c1: bipush 0
   // 27c2: bipush 2
   // 27c3: aconst_null
   // 27c4: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 27c7: ifeq 27f1
   // 27ca: new java/io/File
   // 27cd: dup
   // 27ce: aload 1
   // 27cf: ldc_w "sync-state.json"
   // 27d2: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 27d5: aconst_null
   // 27d6: bipush 1
   // 27d7: aconst_null
   // 27d8: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 27db: checkcast java/lang/CharSequence
   // 27de: ldc_w "LPabcdefgh"
   // 27e1: checkcast java/lang/CharSequence
   // 27e4: bipush 0
   // 27e5: bipush 2
   // 27e6: aconst_null
   // 27e7: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 27ea: ifeq 27f1
   // 27ed: bipush 1
   // 27ee: goto 27f2
   // 27f1: bipush 0
   // 27f2: aconst_null
   // 27f3: bipush 16
   // 27f5: aconst_null
   // 27f6: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 27f9: aload 3
   // 27fa: aload 2
   // 27fb: ldc_w "sync-state.json is a separate file; store files keep their format"
   // 27fe: new java/io/File
   // 2801: dup
   // 2802: aload 1
   // 2803: ldc_w "playlists.json"
   // 2806: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 2809: aconst_null
   // 280a: bipush 1
   // 280b: aconst_null
   // 280c: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 280f: astore 24
   // 2811: astore 30
   // 2813: astore 27
   // 2815: astore 19
   // 2817: bipush 0
   // 2818: istore 25
   // 281a: aload 24
   // 281c: checkcast java/lang/CharSequence
   // 281f: invokestatic kotlin/text/StringsKt.trim (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
   // 2822: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
   // 2825: ldc_w "["
   // 2828: bipush 0
   // 2829: bipush 2
   // 282a: aconst_null
   // 282b: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 282e: ifeq 2849
   // 2831: aload 24
   // 2833: checkcast java/lang/CharSequence
   // 2836: ldc_w "\"sid\""
   // 2839: checkcast java/lang/CharSequence
   // 283c: bipush 0
   // 283d: bipush 2
   // 283e: aconst_null
   // 283f: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
   // 2842: ifne 2849
   // 2845: bipush 1
   // 2846: goto 284a
   // 2849: bipush 0
   // 284a: istore 33
   // 284c: aload 19
   // 284e: aload 27
   // 2850: aload 30
   // 2852: iload 33
   // 2854: nop
   // 2855: aconst_null
   // 2856: bipush 16
   // 2858: aconst_null
   // 2859: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 285c: aload 3
   // 285d: aload 2
   // 285e: ldc_w "listener closed after the sync"
   // 2861: ldc2_w 3000
   // 2864: aload 13
   // 2866: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$14$17 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 286b: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 286e: aconst_null
   // 286f: bipush 16
   // 2871: aconst_null
   // 2872: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2875: aload 3
   // 2876: aload 2
   // 2877: ldc_w "the key is forgotten after the session"
   // 287a: astore 30
   // 287c: astore 27
   // 287e: astore 19
   // 2880: nop
   // 2881: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 2884: pop
   // 2885: bipush 0
   // 2886: istore 23
   // 2888: aload 13
   // 288a: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 288d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 2890: astore 23
   // 2892: goto 28a5
   // 2895: astore 24
   // 2897: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 289a: pop
   // 289b: aload 24
   // 289d: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 28a0: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 28a3: astore 23
   // 28a5: aload 23
   // 28a7: astore 33
   // 28a9: aload 19
   // 28ab: aload 27
   // 28ad: aload 30
   // 28af: aload 33
   // 28b1: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
   // 28b4: aconst_null
   // 28b5: bipush 16
   // 28b7: aconst_null
   // 28b8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 28bb: aload 15
   // 28bd: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 28c0: pop
   // 28c1: bipush 0
   // 28c2: istore 12
   // 28c4: lconst_0
   // 28c5: lconst_0
   // 28c6: bipush 0
   // 28c7: bipush 7
   // 28c9: aconst_null
   // 28ca: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 28cd: astore 13
   // 28cf: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 28d2: dup
   // 28d3: aload 6
   // 28d5: aload 13
   // 28d7: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 28da: aload 13
   // 28dc: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 28df: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 28e2: astore 14
   // 28e4: aload 14
   // 28e6: bipush 0
   // 28e7: bipush 1
   // 28e8: aconst_null
   // 28e9: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 28ec: aload 14
   // 28ee: bipush 0
   // 28ef: bipush 1
   // 28f0: aconst_null
   // 28f1: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 28f4: pop
   // 28f5: aload 14
   // 28f7: aload 5
   // 28f9: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.snapshot (Ljava/lang/String;)V
   // 28fc: aload 3
   // 28fd: aload 2
   // 28fe: ldc_w "second run: preview says nothing new"
   // 2901: ldc2_w 5000
   // 2904: aload 13
   // 2906: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$15$0 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 290b: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 290e: aload 13
   // 2910: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 2913: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 2918: astore 15
   // 291a: aload 15
   // 291c: instanceof com/auralys/desktop/sync/SyncUi$Preview
   // 291f: ifeq 292a
   // 2922: aload 15
   // 2924: checkcast com/auralys/desktop/sync/SyncUi$Preview
   // 2927: goto 292b
   // 292a: aconst_null
   // 292b: dup
   // 292c: ifnull 2935
   // 292f: invokevirtual com/auralys/desktop/sync/SyncUi$Preview.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 2932: goto 2937
   // 2935: pop
   // 2936: aconst_null
   // 2937: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
   // 293a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 293d: bipush 6
   // 293f: anewarray 1204
   // 2942: astore 15
   // 2944: aload 15
   // 2946: bipush 0
   // 2947: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 294a: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 294d: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2950: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2953: aastore
   // 2954: aload 15
   // 2956: bipush 1
   // 2957: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 295a: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 295d: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2960: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2963: aastore
   // 2964: aload 15
   // 2966: bipush 2
   // 2967: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 296a: invokevirtual com/auralys/desktop/Store.getSaved ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 296d: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2970: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2973: aastore
   // 2974: aload 15
   // 2976: bipush 3
   // 2977: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 297a: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 297d: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2980: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2983: aastore
   // 2984: aload 15
   // 2986: bipush 4
   // 2987: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 298a: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 298d: invokevirtual com/auralys/desktop/Settings.getRecentSearches ()Ljava/util/List;
   // 2990: invokeinterface java/util/List.size ()I 1
   // 2995: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2998: aastore
   // 2999: aload 15
   // 299b: bipush 5
   // 299c: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 299f: invokevirtual com/auralys/desktop/Store.getListeningDays ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 29a2: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 29a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 29a8: aastore
   // 29a9: aload 15
   // 29ab: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 29ae: astore 16
   // 29b0: aload 13
   // 29b2: bipush 1
   // 29b3: invokevirtual com/auralys/desktop/sync/SyncSession.decide (Z)V
   // 29b6: aload 14
   // 29b8: sipush 15000
   // 29bb: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read (I)Lkotlinx/serialization/json/JsonObject;
   // 29be: astore 15
   // 29c0: aload 14
   // 29c2: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.getChan ()Lcom/auralys/desktop/sync/FramedChannel;
   // 29c5: ldc_w "{\"t\":\"done\",\"summary\":{}}"
   // 29c8: invokevirtual com/auralys/desktop/sync/FramedChannel.send (Ljava/lang/String;)V
   // 29cb: aload 3
   // 29cc: aload 2
   // 29cd: ldc_w "second run: done, data unchanged"
   // 29d0: ldc2_w 5000
   // 29d3: aload 13
   // 29d5: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$15$1 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 29da: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 29dd: ifeq 2a5d
   // 29e0: aload 16
   // 29e2: bipush 6
   // 29e4: anewarray 1204
   // 29e7: astore 17
   // 29e9: aload 17
   // 29eb: bipush 0
   // 29ec: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 29ef: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 29f2: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 29f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 29f8: aastore
   // 29f9: aload 17
   // 29fb: bipush 1
   // 29fc: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 29ff: invokevirtual com/auralys/desktop/Store.getPlaylists ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2a02: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2a05: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2a08: aastore
   // 2a09: aload 17
   // 2a0b: bipush 2
   // 2a0c: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2a0f: invokevirtual com/auralys/desktop/Store.getSaved ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2a12: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2a15: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2a18: aastore
   // 2a19: aload 17
   // 2a1b: bipush 3
   // 2a1c: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2a1f: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2a22: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2a25: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2a28: aastore
   // 2a29: aload 17
   // 2a2b: bipush 4
   // 2a2c: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2a2f: invokevirtual com/auralys/desktop/Store.getSettings ()Lcom/auralys/desktop/Settings;
   // 2a32: invokevirtual com/auralys/desktop/Settings.getRecentSearches ()Ljava/util/List;
   // 2a35: invokeinterface java/util/List.size ()I 1
   // 2a3a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2a3d: aastore
   // 2a3e: aload 17
   // 2a40: bipush 5
   // 2a41: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2a44: invokevirtual com/auralys/desktop/Store.getListeningDays ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2a47: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2a4a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2a4d: aastore
   // 2a4e: aload 17
   // 2a50: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 2a53: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2a56: ifeq 2a5d
   // 2a59: bipush 1
   // 2a5a: goto 2a5e
   // 2a5d: bipush 0
   // 2a5e: aconst_null
   // 2a5f: bipush 16
   // 2a61: aconst_null
   // 2a62: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2a65: aload 3
   // 2a66: aload 2
   // 2a67: ldc_w "second run: still returns a snapshot"
   // 2a6a: aload 15
   // 2a6c: ldc_w "t"
   // 2a6f: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2a72: checkcast kotlinx/serialization/json/JsonElement
   // 2a75: dup
   // 2a76: ifnull 2a86
   // 2a79: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 2a7c: dup
   // 2a7d: ifnull 2a86
   // 2a80: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2a83: goto 2a88
   // 2a86: pop
   // 2a87: aconst_null
   // 2a88: ldc_w "snapshot"
   // 2a8b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2a8e: aconst_null
   // 2a8f: bipush 16
   // 2a91: aconst_null
   // 2a92: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2a95: aload 3
   // 2a96: aload 2
   // 2a97: ldc_w "backups: the newest three stay"
   // 2a9a: new java/io/File
   // 2a9d: dup
   // 2a9e: aload 1
   // 2a9f: ldc_w "sync-backup"
   // 2aa2: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 2aa5: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
   // 2aa8: dup
   // 2aa9: ifnull 2ab0
   // 2aac: arraylength
   // 2aad: goto 2ab2
   // 2ab0: pop
   // 2ab1: bipush 0
   // 2ab2: istore 17
   // 2ab4: bipush 1
   // 2ab5: iload 17
   // 2ab7: if_icmpgt 2ac8
   // 2aba: iload 17
   // 2abc: bipush 4
   // 2abd: if_icmpge 2ac4
   // 2ac0: bipush 1
   // 2ac1: goto 2ac9
   // 2ac4: bipush 0
   // 2ac5: goto 2ac9
   // 2ac8: bipush 0
   // 2ac9: aconst_null
   // 2aca: bipush 16
   // 2acc: aconst_null
   // 2acd: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2ad0: aload 14
   // 2ad2: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2ad5: pop
   // 2ad6: bipush 0
   // 2ad7: istore 12
   // 2ad9: lconst_0
   // 2ada: lconst_0
   // 2adb: bipush 0
   // 2adc: bipush 7
   // 2ade: aconst_null
   // 2adf: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 2ae2: astore 13
   // 2ae4: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2ae7: dup
   // 2ae8: aload 6
   // 2aea: aload 13
   // 2aec: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2aef: aload 13
   // 2af1: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 2af4: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2af7: astore 14
   // 2af9: aload 14
   // 2afb: bipush 0
   // 2afc: bipush 1
   // 2afd: aconst_null
   // 2afe: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2b01: aload 14
   // 2b03: bipush 0
   // 2b04: bipush 1
   // 2b05: aconst_null
   // 2b06: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 2b09: pop
   // 2b0a: aload 14
   // 2b0c: aload 6
   // 2b0e: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 2b11: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 2b14: checkcast kotlinx/serialization/SerializationStrategy
   // 2b17: aload 7
   // 2b19: aconst_null
   // 2b1a: aconst_null
   // 2b1b: new com/auralys/desktop/sync/SnapLiked
   // 2b1e: dup
   // 2b1f: ldc_w "9bZkp7q19f0"
   // 2b22: aconst_null
   // 2b23: bipush 2
   // 2b24: aconst_null
   // 2b25: invokespecial com/auralys/desktop/sync/SnapLiked.<init> (Ljava/lang/String;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2b28: invokestatic kotlin/collections/CollectionsKt.listOf (Ljava/lang/Object;)Ljava/util/List;
   // 2b2b: aconst_null
   // 2b2c: aconst_null
   // 2b2d: aconst_null
   // 2b2e: aconst_null
   // 2b2f: sipush 246
   // 2b32: aconst_null
   // 2b33: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 2b36: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 2b39: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.snapshot (Ljava/lang/String;)V
   // 2b3c: aload 3
   // 2b3d: aload 2
   // 2b3e: ldc_w "declined: preview shows 1 new liked"
   // 2b41: ldc2_w 5000
   // 2b44: aload 13
   // 2b46: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$16$0 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2b4b: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2b4e: aconst_null
   // 2b4f: bipush 16
   // 2b51: aconst_null
   // 2b52: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2b55: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2b58: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2b5b: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2b5e: istore 15
   // 2b60: aload 13
   // 2b62: bipush 0
   // 2b63: invokevirtual com/auralys/desktop/sync/SyncSession.decide (Z)V
   // 2b66: aload 3
   // 2b67: aload 2
   // 2b68: ldc_w "declined: the phone gets 'declined'"
   // 2b6b: aload 14
   // 2b6d: bipush 0
   // 2b6e: bipush 1
   // 2b6f: aconst_null
   // 2b70: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 2b73: ldc_w "t"
   // 2b76: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2b79: checkcast kotlinx/serialization/json/JsonElement
   // 2b7c: dup
   // 2b7d: ifnull 2b8d
   // 2b80: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 2b83: dup
   // 2b84: ifnull 2b8d
   // 2b87: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2b8a: goto 2b8f
   // 2b8d: pop
   // 2b8e: aconst_null
   // 2b8f: ldc_w "declined"
   // 2b92: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b95: aconst_null
   // 2b96: bipush 16
   // 2b98: aconst_null
   // 2b99: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2b9c: aload 3
   // 2b9d: aload 2
   // 2b9e: ldc_w "declined: state Declined and nothing changed"
   // 2ba1: ldc2_w 3000
   // 2ba4: aload 13
   // 2ba6: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$16$1 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2bab: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2bae: ifeq 2bc3
   // 2bb1: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 2bb4: invokevirtual com/auralys/desktop/Store.getLiked ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 2bb7: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 2bba: iload 15
   // 2bbc: if_icmpne 2bc3
   // 2bbf: bipush 1
   // 2bc0: goto 2bc4
   // 2bc3: bipush 0
   // 2bc4: aconst_null
   // 2bc5: bipush 16
   // 2bc7: aconst_null
   // 2bc8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2bcb: aload 14
   // 2bcd: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2bd0: pop
   // 2bd1: bipush 0
   // 2bd2: istore 12
   // 2bd4: lconst_0
   // 2bd5: lconst_0
   // 2bd6: bipush 0
   // 2bd7: bipush 7
   // 2bd9: aconst_null
   // 2bda: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 2bdd: astore 13
   // 2bdf: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2be2: dup
   // 2be3: aload 6
   // 2be5: aload 13
   // 2be7: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2bea: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 2bed: invokevirtual com/auralys/desktop/sync/SyncWire.newKey ()[B
   // 2bf0: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2bf3: astore 14
   // 2bf5: aload 14
   // 2bf7: bipush 0
   // 2bf8: bipush 1
   // 2bf9: aconst_null
   // 2bfa: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2bfd: aload 3
   // 2bfe: aload 2
   // 2bff: ldc_w "wrong key: the PC closes silently (no reply bytes)"
   // 2c02: aload 14
   // 2c04: bipush 0
   // 2c05: bipush 1
   // 2c06: aconst_null
   // 2c07: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.closed$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Z
   // 2c0a: aconst_null
   // 2c0b: bipush 16
   // 2c0d: aconst_null
   // 2c0e: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c11: aload 3
   // 2c12: aload 2
   // 2c13: ldc_w "wrong key: the session is still waiting"
   // 2c16: aload 13
   // 2c18: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 2c1b: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 2c20: instanceof com/auralys/desktop/sync/SyncUi$Waiting
   // 2c23: aconst_null
   // 2c24: bipush 16
   // 2c26: aconst_null
   // 2c27: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c2a: aload 14
   // 2c2c: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2c2f: pop
   // 2c30: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2c33: dup
   // 2c34: aload 6
   // 2c36: aload 13
   // 2c38: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2c3b: aload 13
   // 2c3d: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 2c40: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2c43: astore 15
   // 2c45: aload 15
   // 2c47: bipush 0
   // 2c48: bipush 1
   // 2c49: aconst_null
   // 2c4a: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2c4d: aload 3
   // 2c4e: aload 2
   // 2c4f: ldc_w "after a wrong key the right key still works"
   // 2c52: aload 15
   // 2c54: bipush 0
   // 2c55: bipush 1
   // 2c56: aconst_null
   // 2c57: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 2c5a: ldc_w "t"
   // 2c5d: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2c60: checkcast kotlinx/serialization/json/JsonElement
   // 2c63: dup
   // 2c64: ifnull 2c74
   // 2c67: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 2c6a: dup
   // 2c6b: ifnull 2c74
   // 2c6e: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2c71: goto 2c76
   // 2c74: pop
   // 2c75: aconst_null
   // 2c76: ldc_w "hello_ok"
   // 2c79: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2c7c: aconst_null
   // 2c7d: bipush 16
   // 2c7f: aconst_null
   // 2c80: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c83: aload 15
   // 2c85: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2c88: pop
   // 2c89: aload 3
   // 2c8a: aload 2
   // 2c8b: ldc_w "a phone that vanishes mid-way sends the PC back to the QR with a note"
   // 2c8e: ldc2_w 4000
   // 2c91: aload 13
   // 2c93: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$17$0 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2c98: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2c9b: aconst_null
   // 2c9c: bipush 16
   // 2c9e: aconst_null
   // 2c9f: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2ca2: aload 13
   // 2ca4: invokevirtual com/auralys/desktop/sync/SyncSession.stop ()V
   // 2ca7: aload 3
   // 2ca8: aload 2
   // 2ca9: ldc_w "stop() leaves no listener"
   // 2cac: aload 13
   // 2cae: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2cb1: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$portOpen (I)Z
   // 2cb4: ifne 2cbb
   // 2cb7: bipush 1
   // 2cb8: goto 2cbc
   // 2cbb: bipush 0
   // 2cbc: aconst_null
   // 2cbd: bipush 16
   // 2cbf: aconst_null
   // 2cc0: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2cc3: nop
   // 2cc4: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2cc7: pop
   // 2cc8: bipush 0
   // 2cc9: istore 12
   // 2ccb: lconst_0
   // 2ccc: lconst_0
   // 2ccd: bipush 0
   // 2cce: bipush 7
   // 2cd0: aconst_null
   // 2cd1: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 2cd4: astore 13
   // 2cd6: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2cd9: dup
   // 2cda: aload 6
   // 2cdc: aload 13
   // 2cde: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2ce1: aload 13
   // 2ce3: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 2ce6: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2ce9: astore 14
   // 2ceb: aload 14
   // 2ced: bipush 0
   // 2cee: bipush 1
   // 2cef: aconst_null
   // 2cf0: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2cf3: aload 14
   // 2cf5: bipush 0
   // 2cf6: bipush 1
   // 2cf7: aconst_null
   // 2cf8: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 2cfb: pop
   // 2cfc: aload 14
   // 2cfe: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.getChan ()Lcom/auralys/desktop/sync/FramedChannel;
   // 2d01: aload 14
   // 2d03: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.getSentFrames ()Ljava/util/ArrayList;
   // 2d06: bipush 0
   // 2d07: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
   // 2d0a: dup
   // 2d0b: ldc_w "get(...)"
   // 2d0e: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 2d11: checkcast [B
   // 2d14: invokevirtual com/auralys/desktop/sync/FramedChannel.writeFrame ([B)V
   // 2d17: aload 3
   // 2d18: aload 2
   // 2d19: ldc_w "replayed frame: connection is closed"
   // 2d1c: aload 14
   // 2d1e: bipush 0
   // 2d1f: bipush 1
   // 2d20: aconst_null
   // 2d21: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.closed$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Z
   // 2d24: aconst_null
   // 2d25: bipush 16
   // 2d27: aconst_null
   // 2d28: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2d2b: aload 3
   // 2d2c: aload 2
   // 2d2d: ldc_w "replayed frame: back to the QR with a note, nothing applied"
   // 2d30: ldc2_w 4000
   // 2d33: aload 13
   // 2d35: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$18$0 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2d3a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2d3d: aconst_null
   // 2d3e: bipush 16
   // 2d40: aconst_null
   // 2d41: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2d44: aload 14
   // 2d46: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2d49: pop
   // 2d4a: aload 13
   // 2d4c: invokevirtual com/auralys/desktop/sync/SyncSession.stop ()V
   // 2d4f: nop
   // 2d50: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2d53: pop
   // 2d54: bipush 0
   // 2d55: istore 12
   // 2d57: lconst_0
   // 2d58: lconst_0
   // 2d59: bipush 0
   // 2d5a: bipush 7
   // 2d5c: aconst_null
   // 2d5d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 2d60: astore 13
   // 2d62: bipush 5
   // 2d63: istore 14
   // 2d65: bipush 0
   // 2d66: istore 15
   // 2d68: iload 15
   // 2d6a: iload 14
   // 2d6c: if_icmpge 2da9
   // 2d6f: iload 15
   // 2d71: istore 16
   // 2d73: bipush 0
   // 2d74: istore 17
   // 2d76: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2d79: dup
   // 2d7a: aload 6
   // 2d7c: aload 13
   // 2d7e: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2d81: getstatic com/auralys/desktop/sync/SyncWire.INSTANCE Lcom/auralys/desktop/sync/SyncWire;
   // 2d84: invokevirtual com/auralys/desktop/sync/SyncWire.newKey ()[B
   // 2d87: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2d8a: astore 18
   // 2d8c: aload 18
   // 2d8e: bipush 0
   // 2d8f: bipush 1
   // 2d90: aconst_null
   // 2d91: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2d94: aload 18
   // 2d96: sipush 1500
   // 2d99: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.closed (I)Z
   // 2d9c: pop
   // 2d9d: aload 18
   // 2d9f: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2da2: pop
   // 2da3: iinc 15 1
   // 2da6: goto 2d68
   // 2da9: aload 3
   // 2daa: aload 2
   // 2dab: ldc_w "5 failed authentications end the session"
   // 2dae: ldc2_w 3000
   // 2db1: aload 13
   // 2db3: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$19$1 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2db8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2dbb: aconst_null
   // 2dbc: bipush 16
   // 2dbe: aconst_null
   // 2dbf: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2dc2: aload 3
   // 2dc3: aload 2
   // 2dc4: ldc_w "and the listener is closed"
   // 2dc7: ldc2_w 3000
   // 2dca: aload 13
   // 2dcc: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$19$2 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2dd1: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2dd4: aconst_null
   // 2dd5: bipush 16
   // 2dd7: aconst_null
   // 2dd8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2ddb: lconst_0
   // 2ddc: lconst_0
   // 2ddd: bipush 2
   // 2dde: bipush 3
   // 2ddf: aconst_null
   // 2de0: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 2de3: astore 14
   // 2de5: bipush 2
   // 2de6: istore 15
   // 2de8: bipush 0
   // 2de9: istore 16
   // 2deb: iload 16
   // 2ded: iload 15
   // 2def: if_icmpge 2e7c
   // 2df2: iload 16
   // 2df4: istore 17
   // 2df6: bipush 0
   // 2df7: istore 18
   // 2df9: new java/net/Socket
   // 2dfc: dup
   // 2dfd: ldc_w "127.0.0.1"
   // 2e00: aload 14
   // 2e02: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2e05: invokespecial java/net/Socket.<init> (Ljava/lang/String;I)V
   // 2e08: checkcast java/io/Closeable
   // 2e0b: astore 19
   // 2e0d: aconst_null
   // 2e0e: astore 20
   // 2e10: nop
   // 2e11: aload 19
   // 2e13: checkcast java/net/Socket
   // 2e16: astore 21
   // 2e18: bipush 0
   // 2e19: istore 22
   // 2e1b: aload 21
   // 2e1d: invokevirtual java/net/Socket.getOutputStream ()Ljava/io/OutputStream;
   // 2e20: astore 23
   // 2e22: aload 23
   // 2e24: astore 24
   // 2e26: bipush 0
   // 2e27: istore 25
   // 2e29: aload 24
   // 2e2b: ldc_w "GET / HTTP/1.1\r\nHost: x\r\n\r\n"
   // 2e2e: getstatic kotlin/text/Charsets.UTF_8 Ljava/nio/charset/Charset;
   // 2e31: swap
   // 2e32: swap
   // 2e33: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
   // 2e36: dup
   // 2e37: ldc_w "getBytes(...)"
   // 2e3a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 2e3d: invokevirtual java/io/OutputStream.write ([B)V
   // 2e40: aload 24
   // 2e42: invokevirtual java/io/OutputStream.flush ()V
   // 2e45: aload 23
   // 2e47: pop
   // 2e48: ldc2_w 150
   // 2e4b: invokestatic java/lang/Thread.sleep (J)V
   // 2e4e: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2e51: astore 21
   // 2e53: aload 19
   // 2e55: aload 20
   // 2e57: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
   // 2e5a: aload 21
   // 2e5c: goto 2e74
   // 2e5f: astore 22
   // 2e61: aload 22
   // 2e63: astore 20
   // 2e65: aload 22
   // 2e67: athrow
   // 2e68: astore 22
   // 2e6a: aload 19
   // 2e6c: aload 20
   // 2e6e: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
   // 2e71: aload 22
   // 2e73: athrow
   // 2e74: pop
   // 2e75: nop
   // 2e76: iinc 16 1
   // 2e79: goto 2deb
   // 2e7c: aload 3
   // 2e7d: aload 2
   // 2e7e: ldc_w "HTTP junk counts as failed authentication"
   // 2e81: ldc2_w 3000
   // 2e84: aload 14
   // 2e86: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$19$4 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2e8b: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2e8e: aconst_null
   // 2e8f: bipush 16
   // 2e91: aconst_null
   // 2e92: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2e95: nop
   // 2e96: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2e99: pop
   // 2e9a: bipush 0
   // 2e9b: istore 12
   // 2e9d: lconst_0
   // 2e9e: lconst_0
   // 2e9f: bipush 0
   // 2ea0: bipush 7
   // 2ea2: aconst_null
   // 2ea3: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 2ea6: astore 13
   // 2ea8: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2eab: dup
   // 2eac: aload 6
   // 2eae: aload 13
   // 2eb0: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2eb3: aload 13
   // 2eb5: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 2eb8: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2ebb: astore 14
   // 2ebd: aload 14
   // 2ebf: bipush 2
   // 2ec0: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello (I)V
   // 2ec3: aload 14
   // 2ec5: bipush 0
   // 2ec6: bipush 1
   // 2ec7: aconst_null
   // 2ec8: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 2ecb: astore 15
   // 2ecd: aload 3
   // 2ece: aload 2
   // 2ecf: ldc_w "version mismatch: error code 'version'"
   // 2ed2: aload 15
   // 2ed4: ldc_w "t"
   // 2ed7: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2eda: checkcast kotlinx/serialization/json/JsonElement
   // 2edd: dup
   // 2ede: ifnull 2eee
   // 2ee1: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 2ee4: dup
   // 2ee5: ifnull 2eee
   // 2ee8: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2eeb: goto 2ef0
   // 2eee: pop
   // 2eef: aconst_null
   // 2ef0: ldc_w "error"
   // 2ef3: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2ef6: ifeq 2f24
   // 2ef9: aload 15
   // 2efb: ldc_w "code"
   // 2efe: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 2f01: checkcast kotlinx/serialization/json/JsonElement
   // 2f04: dup
   // 2f05: ifnull 2f15
   // 2f08: invokestatic kotlinx/serialization/json/JsonElementKt.getJsonPrimitive (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
   // 2f0b: dup
   // 2f0c: ifnull 2f15
   // 2f0f: invokevirtual kotlinx/serialization/json/JsonPrimitive.getContent ()Ljava/lang/String;
   // 2f12: goto 2f17
   // 2f15: pop
   // 2f16: aconst_null
   // 2f17: ldc_w "version"
   // 2f1a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2f1d: ifeq 2f24
   // 2f20: bipush 1
   // 2f21: goto 2f25
   // 2f24: bipush 0
   // 2f25: aconst_null
   // 2f26: bipush 16
   // 2f28: aconst_null
   // 2f29: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2f2c: aload 3
   // 2f2d: aload 2
   // 2f2e: ldc_w "version mismatch is not an authentication failure (still waiting)"
   // 2f31: aload 13
   // 2f33: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 2f36: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 2f3b: instanceof com/auralys/desktop/sync/SyncUi$Waiting
   // 2f3e: aconst_null
   // 2f3f: bipush 16
   // 2f41: aconst_null
   // 2f42: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2f45: aload 14
   // 2f47: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2f4a: pop
   // 2f4b: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2f4e: dup
   // 2f4f: aload 6
   // 2f51: aload 13
   // 2f53: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2f56: aload 13
   // 2f58: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 2f5b: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2f5e: astore 16
   // 2f60: aload 16
   // 2f62: bipush 0
   // 2f63: bipush 1
   // 2f64: aconst_null
   // 2f65: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2f68: aload 16
   // 2f6a: bipush 0
   // 2f6b: bipush 1
   // 2f6c: aconst_null
   // 2f6d: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 2f70: pop
   // 2f71: aload 16
   // 2f73: aload 6
   // 2f75: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 2f78: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 2f7b: checkcast kotlinx/serialization/SerializationStrategy
   // 2f7e: aload 7
   // 2f80: aconst_null
   // 2f81: aconst_null
   // 2f82: aconst_null
   // 2f83: aconst_null
   // 2f84: aconst_null
   // 2f85: aconst_null
   // 2f86: aconst_null
   // 2f87: sipush 254
   // 2f8a: aconst_null
   // 2f8b: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 2f8e: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 2f91: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.snapshot (Ljava/lang/String;)V
   // 2f94: aload 3
   // 2f95: aload 2
   // 2f96: ldc_w "one phone at a time: A reaches the preview"
   // 2f99: ldc2_w 5000
   // 2f9c: aload 13
   // 2f9e: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$20$0 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 2fa3: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 2fa6: aconst_null
   // 2fa7: bipush 16
   // 2fa9: aconst_null
   // 2faa: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2fad: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 2fb0: dup
   // 2fb1: aload 6
   // 2fb3: aload 13
   // 2fb5: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 2fb8: aload 13
   // 2fba: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 2fbd: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 2fc0: astore 17
   // 2fc2: aload 17
   // 2fc4: bipush 0
   // 2fc5: bipush 1
   // 2fc6: aconst_null
   // 2fc7: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 2fca: aload 3
   // 2fcb: aload 2
   // 2fcc: ldc_w "one phone at a time: B is dropped"
   // 2fcf: aload 17
   // 2fd1: bipush 0
   // 2fd2: bipush 1
   // 2fd3: aconst_null
   // 2fd4: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.closed$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Z
   // 2fd7: aconst_null
   // 2fd8: bipush 16
   // 2fda: aconst_null
   // 2fdb: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2fde: aload 3
   // 2fdf: aload 2
   // 2fe0: ldc_w "and A is undisturbed"
   // 2fe3: aload 13
   // 2fe5: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 2fe8: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 2fed: instanceof com/auralys/desktop/sync/SyncUi$Preview
   // 2ff0: aconst_null
   // 2ff1: bipush 16
   // 2ff3: aconst_null
   // 2ff4: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2ff7: aload 16
   // 2ff9: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 2ffc: pop
   // 2ffd: aload 17
   // 2fff: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 3002: pop
   // 3003: aload 3
   // 3004: aload 2
   // 3005: ldc_w "A vanishing during the preview returns to the QR"
   // 3008: ldc2_w 4000
   // 300b: aload 13
   // 300d: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$20$1 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 3012: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 3015: aconst_null
   // 3016: bipush 16
   // 3018: aconst_null
   // 3019: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 301c: aload 13
   // 301e: invokevirtual com/auralys/desktop/sync/SyncSession.stop ()V
   // 3021: ldc2_w 600
   // 3024: lconst_0
   // 3025: bipush 0
   // 3026: bipush 6
   // 3028: aconst_null
   // 3029: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 302c: astore 18
   // 302e: aload 3
   // 302f: aload 2
   // 3030: ldc_w "an unused session expires and closes"
   // 3033: ldc2_w 4000
   // 3036: aload 18
   // 3038: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$20$2 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 303d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 3040: ifeq 3057
   // 3043: ldc2_w 2000
   // 3046: aload 18
   // 3048: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$20$3 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 304d: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 3050: ifeq 3057
   // 3053: bipush 1
   // 3054: goto 3058
   // 3057: bipush 0
   // 3058: aconst_null
   // 3059: bipush 16
   // 305b: aconst_null
   // 305c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 305f: nop
   // 3060: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 3063: pop
   // 3064: bipush 0
   // 3065: istore 12
   // 3067: aload 1
   // 3068: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$seedPc (Ljava/io/File;)V
   // 306b: ldc2_w 1790000000000
   // 306e: lstore 13
   // 3070: bipush 0
   // 3071: istore 15
   // 3073: iload 15
   // 3075: sipush 15000
   // 3078: if_icmpge 30b4
   // 307b: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 307e: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 3081: new com/auralys/desktop/PlayEvent
   // 3084: dup
   // 3085: iload 15
   // 3087: sipush 500
   // 308a: irem
   // 308b: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 3090: ldc_w "t"
   // 3093: ldc_w "a"
   // 3096: ldc_w ""
   // 3099: lload 13
   // 309b: iload 15
   // 309d: i2l
   // 309e: ldc2_w 60000
   // 30a1: lmul
   // 30a2: lsub
   // 30a3: ldc2_w 1000
   // 30a6: aconst_null
   // 30a7: invokespecial com/auralys/desktop/PlayEvent.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V
   // 30aa: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.add (Ljava/lang/Object;)Z
   // 30ad: pop
   // 30ae: iinc 15 1
   // 30b1: goto 3073
   // 30b4: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 30b7: bipush 0
   // 30b8: bipush 0
   // 30b9: bipush 0
   // 30ba: bipush 1
   // 30bb: bipush 0
   // 30bc: invokevirtual com/auralys/desktop/Store.syncCommit (ZZZZZ)V
   // 30bf: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 30c2: invokevirtual com/auralys/desktop/Store.flush ()V
   // 30c5: bipush 0
   // 30c6: sipush 500
   // 30c9: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 30cc: checkcast java/lang/Iterable
   // 30cf: astore 16
   // 30d1: bipush 0
   // 30d2: istore 17
   // 30d4: aload 16
   // 30d6: astore 18
   // 30d8: new java/util/ArrayList
   // 30db: dup
   // 30dc: aload 16
   // 30de: bipush 10
   // 30e0: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 30e3: invokespecial java/util/ArrayList.<init> (I)V
   // 30e6: checkcast java/util/Collection
   // 30e9: astore 19
   // 30eb: bipush 0
   // 30ec: istore 20
   // 30ee: aload 18
   // 30f0: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 30f5: astore 21
   // 30f7: aload 21
   // 30f9: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 30fe: ifeq 3143
   // 3101: aload 21
   // 3103: checkcast kotlin/collections/IntIterator
   // 3106: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 3109: istore 22
   // 310b: aload 19
   // 310d: iload 22
   // 310f: istore 23
   // 3111: astore 24
   // 3113: bipush 0
   // 3114: istore 25
   // 3116: new com/auralys/desktop/sync/SnapSong
   // 3119: dup
   // 311a: iload 23
   // 311c: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 3121: iload 23
   // 3123: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Song \u0001" ]
   // 3128: ldc_w "Artist"
   // 312b: aconst_null
   // 312c: aconst_null
   // 312d: aconst_null
   // 312e: aconst_null
   // 312f: aconst_null
   // 3130: sipush 248
   // 3133: aconst_null
   // 3134: invokespecial com/auralys/desktop/sync/SnapSong.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3137: aload 24
   // 3139: swap
   // 313a: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 313f: pop
   // 3140: goto 30f7
   // 3143: aload 19
   // 3145: checkcast java/util/List
   // 3148: nop
   // 3149: astore 15
   // 314b: bipush 0
   // 314c: ldc_w 50000
   // 314f: invokestatic kotlin/ranges/RangesKt.until (II)Lkotlin/ranges/IntRange;
   // 3152: checkcast java/lang/Iterable
   // 3155: astore 17
   // 3157: bipush 0
   // 3158: istore 18
   // 315a: aload 17
   // 315c: astore 19
   // 315e: new java/util/ArrayList
   // 3161: dup
   // 3162: aload 17
   // 3164: bipush 10
   // 3166: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 3169: invokespecial java/util/ArrayList.<init> (I)V
   // 316c: checkcast java/util/Collection
   // 316f: astore 20
   // 3171: bipush 0
   // 3172: istore 21
   // 3174: aload 19
   // 3176: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 317b: astore 22
   // 317d: aload 22
   // 317f: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 3184: ifeq 31fa
   // 3187: aload 22
   // 3189: checkcast kotlin/collections/IntIterator
   // 318c: invokevirtual kotlin/collections/IntIterator.nextInt ()I
   // 318f: istore 23
   // 3191: aload 20
   // 3193: iload 23
   // 3195: istore 25
   // 3197: astore 24
   // 3199: bipush 0
   // 319a: istore 26
   // 319c: iload 25
   // 319e: bipush 2
   // 319f: irem
   // 31a0: ifne 31c9
   // 31a3: new com/auralys/desktop/sync/SnapEvent
   // 31a6: dup
   // 31a7: iload 25
   // 31a9: bipush 2
   // 31aa: idiv
   // 31ab: sipush 500
   // 31ae: irem
   // 31af: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 31b4: lload 13
   // 31b6: iload 25
   // 31b8: bipush 2
   // 31b9: idiv
   // 31ba: i2l
   // 31bb: ldc2_w 60000
   // 31be: lmul
   // 31bf: lsub
   // 31c0: ldc2_w 1000
   // 31c3: invokespecial com/auralys/desktop/sync/SnapEvent.<init> (Ljava/lang/String;JJ)V
   // 31c6: goto 31ee
   // 31c9: new com/auralys/desktop/sync/SnapEvent
   // 31cc: dup
   // 31cd: iload 25
   // 31cf: sipush 500
   // 31d2: irem
   // 31d3: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "s\u0001" ]
   // 31d8: lload 13
   // 31da: iload 25
   // 31dc: bipush 2
   // 31dd: idiv
   // 31de: i2l
   // 31df: ldc2_w 60000
   // 31e2: lmul
   // 31e3: lsub
   // 31e4: ldc2_w 30000
   // 31e7: lsub
   // 31e8: ldc2_w 1000
   // 31eb: invokespecial com/auralys/desktop/sync/SnapEvent.<init> (Ljava/lang/String;JJ)V
   // 31ee: aload 24
   // 31f0: swap
   // 31f1: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 31f6: pop
   // 31f7: goto 317d
   // 31fa: aload 20
   // 31fc: checkcast java/util/List
   // 31ff: nop
   // 3200: astore 16
   // 3202: aload 6
   // 3204: getstatic com/auralys/desktop/sync/Snapshot.Companion Lcom/auralys/desktop/sync/Snapshot$Companion;
   // 3207: invokevirtual com/auralys/desktop/sync/Snapshot$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 320a: checkcast kotlinx/serialization/SerializationStrategy
   // 320d: aload 7
   // 320f: aconst_null
   // 3210: aload 15
   // 3212: aconst_null
   // 3213: aload 16
   // 3215: aconst_null
   // 3216: aconst_null
   // 3217: aconst_null
   // 3218: sipush 234
   // 321b: aconst_null
   // 321c: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$snapOf$default (Lcom/auralys/desktop/sync/Snapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/auralys/desktop/sync/Snapshot;
   // 321f: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 3222: astore 17
   // 3224: lconst_0
   // 3225: lconst_0
   // 3226: bipush 0
   // 3227: bipush 7
   // 3229: aconst_null
   // 322a: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$newSession$default (JJIILjava/lang/Object;)Lcom/auralys/desktop/sync/SyncSession;
   // 322d: astore 18
   // 322f: new com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone
   // 3232: dup
   // 3233: aload 6
   // 3235: aload 18
   // 3237: invokevirtual com/auralys/desktop/sync/SyncSession.getPort ()I
   // 323a: aload 18
   // 323c: invokevirtual com/auralys/desktop/sync/SyncSession.keyForTest$AuralysDesktop_app ()[B
   // 323f: invokespecial com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.<init> (Lkotlinx/serialization/json/Json;I[B)V
   // 3242: astore 19
   // 3244: aload 19
   // 3246: bipush 0
   // 3247: bipush 1
   // 3248: aconst_null
   // 3249: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.hello$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)V
   // 324c: aload 19
   // 324e: bipush 0
   // 324f: bipush 1
   // 3250: aconst_null
   // 3251: invokestatic com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read$default (Lcom/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone;IILjava/lang/Object;)Lkotlinx/serialization/json/JsonObject;
   // 3254: pop
   // 3255: invokestatic java/lang/System.nanoTime ()J
   // 3258: lstore 27
   // 325a: aload 19
   // 325c: aload 17
   // 325e: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.snapshot (Ljava/lang/String;)V
   // 3261: aload 3
   // 3262: aload 2
   // 3263: ldc_w "big snapshot: preview"
   // 3266: ldc2_w 15000
   // 3269: aload 18
   // 326b: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$21$2 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 3270: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 3273: aconst_null
   // 3274: bipush 16
   // 3276: aconst_null
   // 3277: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 327a: invokestatic java/lang/System.nanoTime ()J
   // 327d: lload 27
   // 327f: lsub
   // 3280: ldc_w 1000000
   // 3283: i2l
   // 3284: ldiv
   // 3285: lstore 29
   // 3287: aload 18
   // 3289: invokevirtual com/auralys/desktop/sync/SyncSession.getState ()Lkotlinx/coroutines/flow/StateFlow;
   // 328c: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
   // 3291: dup
   // 3292: ldc_w "null cannot be cast to non-null type com.auralys.desktop.sync.SyncUi.Preview"
   // 3295: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 3298: checkcast com/auralys/desktop/sync/SyncUi$Preview
   // 329b: invokevirtual com/auralys/desktop/sync/SyncUi$Preview.getCounts ()Lcom/auralys/desktop/sync/SyncCounts;
   // 329e: invokevirtual com/auralys/desktop/sync/SyncCounts.getNewEvents ()I
   // 32a1: istore 25
   // 32a3: invokestatic java/lang/System.nanoTime ()J
   // 32a6: lstore 31
   // 32a8: aload 18
   // 32aa: bipush 1
   // 32ab: invokevirtual com/auralys/desktop/sync/SyncSession.decide (Z)V
   // 32ae: aload 19
   // 32b0: sipush 30000
   // 32b3: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.read (I)Lkotlinx/serialization/json/JsonObject;
   // 32b6: pop
   // 32b7: aload 19
   // 32b9: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.getChan ()Lcom/auralys/desktop/sync/FramedChannel;
   // 32bc: ldc_w "{\"t\":\"done\",\"summary\":{}}"
   // 32bf: invokevirtual com/auralys/desktop/sync/FramedChannel.send (Ljava/lang/String;)V
   // 32c2: aload 3
   // 32c3: aload 2
   // 32c4: ldc_w "big snapshot: applied"
   // 32c7: ldc2_w 15000
   // 32ca: aload 18
   // 32cc: invokedynamic invoke (Lcom/auralys/desktop/sync/SyncSession;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/auralys/desktop/sync/DevSyncTestKt.syncTest$lambda$21$3 (Lcom/auralys/desktop/sync/SyncSession;)Z, ()Ljava/lang/Boolean; ]
   // 32d1: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$waitFor (JLkotlin/jvm/functions/Function0;)Z
   // 32d4: aconst_null
   // 32d5: bipush 16
   // 32d7: aconst_null
   // 32d8: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 32db: invokestatic java/lang/System.nanoTime ()J
   // 32de: lload 31
   // 32e0: lsub
   // 32e1: ldc_w 1000000
   // 32e4: i2l
   // 32e5: ldiv
   // 32e6: lstore 33
   // 32e8: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 32eb: invokevirtual com/auralys/desktop/Store.flush ()V
   // 32ee: aload 3
   // 32ef: aload 2
   // 32f0: ldc_w "big snapshot: history capped at 15000"
   // 32f3: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 32f6: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 32f9: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.size ()I
   // 32fc: sipush 15000
   // 32ff: if_icmpne 330b
   // 3302: iload 25
   // 3304: ifle 330b
   // 3307: bipush 1
   // 3308: goto 330c
   // 330b: bipush 0
   // 330c: aload 17
   // 330e: invokevirtual java/lang/String.length ()I
   // 3311: sipush 1024
   // 3314: idiv
   // 3315: lload 29
   // 3317: lload 33
   // 3319: iload 25
   // 331b: invokedynamic makeConcatWithConstants (IJJI)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "snapshot \u0001 KB, preview \u0001 ms, apply+backup+send \u0001 ms, new=\u0001" ]
   // 3320: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;)V
   // 3323: aload 3
   // 3324: aload 2
   // 3325: ldc_w "big snapshot: events.json is complete and parseable"
   // 3328: new java/io/File
   // 332b: dup
   // 332c: aload 1
   // 332d: ldc_w "events.json"
   // 3330: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
   // 3333: aconst_null
   // 3334: bipush 1
   // 3335: aconst_null
   // 3336: invokestatic kotlin/io/FilesKt.readText$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;
   // 3339: astore 35
   // 333b: astore 36
   // 333d: astore 37
   // 333f: astore 24
   // 3341: bipush 0
   // 3342: istore 38
   // 3344: nop
   // 3345: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 3348: pop
   // 3349: bipush 0
   // 334a: istore 39
   // 334c: aload 6
   // 334e: getstatic com/auralys/desktop/PlayEvent.Companion Lcom/auralys/desktop/PlayEvent$Companion;
   // 3351: invokevirtual com/auralys/desktop/PlayEvent$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 3354: invokestatic kotlinx/serialization/builtins/BuiltinSerializersKt.ListSerializer (Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;
   // 3357: checkcast kotlinx/serialization/DeserializationStrategy
   // 335a: aload 35
   // 335c: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 335f: checkcast java/util/List
   // 3362: invokeinterface java/util/List.size ()I 1
   // 3367: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 336a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 336d: astore 39
   // 336f: goto 3382
   // 3372: astore 40
   // 3374: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 3377: pop
   // 3378: aload 40
   // 337a: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 337d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 3380: astore 39
   // 3382: aload 39
   // 3384: astore 39
   // 3386: bipush -1
   // 3387: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 338a: astore 40
   // 338c: aload 39
   // 338e: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
   // 3391: ifeq 3399
   // 3394: aload 40
   // 3396: goto 339b
   // 3399: aload 39
   // 339b: checkcast java/lang/Number
   // 339e: invokevirtual java/lang/Number.intValue ()I
   // 33a1: nop
   // 33a2: istore 41
   // 33a4: aload 24
   // 33a6: aload 37
   // 33a8: aload 36
   // 33aa: iload 41
   // 33ac: nop
   // 33ad: sipush 15000
   // 33b0: if_icmpne 33b7
   // 33b3: bipush 1
   // 33b4: goto 33b8
   // 33b7: bipush 0
   // 33b8: aconst_null
   // 33b9: bipush 16
   // 33bb: aconst_null
   // 33bc: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 33bf: getstatic com/auralys/desktop/Store.INSTANCE Lcom/auralys/desktop/Store;
   // 33c2: invokevirtual com/auralys/desktop/Store.getEvents ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 33c5: checkcast java/lang/Iterable
   // 33c8: invokestatic kotlin/collections/CollectionsKt.zipWithNext (Ljava/lang/Iterable;)Ljava/util/List;
   // 33cb: checkcast java/lang/Iterable
   // 33ce: astore 35
   // 33d0: bipush 0
   // 33d1: istore 38
   // 33d3: aload 35
   // 33d5: instanceof java/util/Collection
   // 33d8: ifeq 33ec
   // 33db: aload 35
   // 33dd: checkcast java/util/Collection
   // 33e0: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 33e5: ifeq 33ec
   // 33e8: bipush 1
   // 33e9: goto 3441
   // 33ec: aload 35
   // 33ee: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 33f3: astore 39
   // 33f5: aload 39
   // 33f7: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 33fc: ifeq 3440
   // 33ff: aload 39
   // 3401: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 3406: astore 40
   // 3408: aload 40
   // 340a: checkcast kotlin/Pair
   // 340d: astore 42
   // 340f: bipush 0
   // 3410: istore 43
   // 3412: aload 42
   // 3414: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 3417: checkcast com/auralys/desktop/PlayEvent
   // 341a: astore 44
   // 341c: aload 42
   // 341e: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 3421: checkcast com/auralys/desktop/PlayEvent
   // 3424: astore 45
   // 3426: aload 44
   // 3428: invokevirtual com/auralys/desktop/PlayEvent.getAt ()J
   // 342b: aload 45
   // 342d: invokevirtual com/auralys/desktop/PlayEvent.getAt ()J
   // 3430: lcmp
   // 3431: iflt 3438
   // 3434: bipush 1
   // 3435: goto 3439
   // 3438: bipush 0
   // 3439: ifne 33f5
   // 343c: bipush 0
   // 343d: goto 3441
   // 3440: bipush 1
   // 3441: istore 46
   // 3443: aload 3
   // 3444: aload 2
   // 3445: ldc_w "history stays newest first"
   // 3448: iload 46
   // 344a: aconst_null
   // 344b: bipush 16
   // 344d: aconst_null
   // 344e: invokestatic com/auralys/desktop/sync/DevSyncTestKt.syncTest$check$default (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3451: aload 19
   // 3453: invokevirtual com/auralys/desktop/sync/DevSyncTestKt$syncTest$Phone.close ()Ljava/lang/Object;
   // 3456: pop
   // 3457: aload 2
   // 3458: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 345b: ifne 346a
   // 345e: aload 3
   // 345f: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3462: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "ALL PASS (\u0001 checks)" ]
   // 3467: goto 3477
   // 346a: aload 2
   // 346b: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 346e: aload 3
   // 346f: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3472: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 FAILED of \u0001" ]
   // 3477: astore 12
   // 3479: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 347c: aload 12
   // 347e: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 3481: nop
   // 3482: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 3485: pop
   // 3486: bipush 0
   // 3487: istore 12
   // 3489: aload 1
   // 348a: invokestatic kotlin/io/FilesKt.deleteRecursively (Ljava/io/File;)Z
   // 348d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 3490: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 3493: astore 12
   // 3495: goto 34a8
   // 3498: astore 13
   // 349a: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 349d: pop
   // 349e: aload 13
   // 34a0: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 34a3: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 34a6: astore 12
   // 34a8: aload 12
   // 34aa: pop
   // 34ab: aload 2
   // 34ac: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 34af: ifne 34b6
   // 34b2: bipush 0
   // 34b3: goto 34b7
   // 34b6: bipush 1
   // 34b7: invokestatic java/lang/System.exit (I)V
   // 34ba: new java/lang/RuntimeException
   // 34bd: dup
   // 34be: ldc "System.exit returned normally, while it was supposed to halt JVM."
   // 34c0: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
   // 34c3: athrow
}

@JvmSynthetic
fun `syncTest$default`(var0: java.lang.String, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = null;
   }

   syncTest(var0);
}

private fun findGolden(override: String?): File? {
   if (override != null) {
      val it: File = new File(override);
      val roots: File = if (it.isFile()) it else null;
      if (roots != null) {
         return roots;
      }
   }

   for (File r : CollectionsKt.listOfNotNull(
      new File[]{
         new File(System.getProperty("user.dir")),
         new File(System.getProperty("user.dir")).getParentFile(),
         new File(new File(System.getProperty("user.home")), "OneDrive")
      }
   )) {
      val var8: java.util.Iterator = SequencesKt.map(
            SequencesKt.take(SequencesKt.generateSequence(var19, DevSyncTestKt::findGolden$lambda$3), 6), DevSyncTestKt::findGolden$lambda$4
         )
         .iterator();

      var var10000: Any;
      while (true) {
         if (!var8.hasNext()) {
            var10000 = null;
            break;
         }

         val `element$iv`: Any = var8.next();
         if ((`element$iv` as File).isFile()) {
            var10000 = (File)`element$iv`;
            break;
         }
      }

      val var20: File = var10000;
      if (var10000 != null) {
         return var20;
      }

      if (var19.listFiles(DevSyncTestKt::findGolden$lambda$7) != null) {
         val var22: Any;
         for (Object element$iv : var22) {
            val var13: File = new File((File)var27, "Metrolist-work/sync-golden-snapshot.json");
            var10000 = if (var13.isFile()) var13 else null;
            if (var10000 != null) {
               return var10000;
            }
         }
      }
   }

   return null;
}

fun `syncTest$check`(checks: IntRef, failures: IntRef, name: java.lang.String, ok: Boolean, detail: java.lang.String) {
   var var5: Int = checks.element++;
   System.out.println("${if (ok) "PASS " else "FAIL "}$name${if (detail.length() > 0) "  [$detail]" else ""}");
   if (!ok) {
      var5 = failures.element++;
   }
}

@JvmSynthetic
fun `syncTest$check$default`(var0: IntRef, var1: IntRef, var2: java.lang.String, var3: Boolean, var4: java.lang.String, var5: Int, var6: Any) {
   if ((var5 and 16) != 0) {
      var4 = "";
   }

   syncTest$check(var0, var1, var2, var3, var4);
}

fun `syncTest$song`(id: java.lang.String, title: java.lang.String): SavedSong {
   return new SavedSong(id, title, "Artis", "", 100, null, null, null, 224, null);
}

@JvmSynthetic
fun `syncTest$song$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: Any): SavedSong {
   if ((var2 and 2) != 0) {
      var1 = "T $var0";
   }

   return syncTest$song(var0, var1);
}

fun `syncTest$snapOf`(
   golden: Snapshot,
   playlists: MutableList<SnapPlaylist>,
   songs: MutableList<SnapSong>,
   liked: MutableList<SnapLiked>,
   events: MutableList<SnapEvent>,
   saved: MutableList<SnapSaved>,
   searches: MutableList<java.lang.String>,
   days: MutableList<java.lang.Long>
): Snapshot {
   return new Snapshot(1, "android", 0L, songs, liked, playlists, saved, events, searches, days);
}

@JvmSynthetic
fun `syncTest$snapOf$default`(
   var0: Snapshot,
   var1: java.util.List,
   var2: java.util.List,
   var3: java.util.List,
   var4: java.util.List,
   var5: java.util.List,
   var6: java.util.List,
   var7: java.util.List,
   var8: Int,
   var9: Any
): Snapshot {
   if ((var8 and 2) != 0) {
      var1 = CollectionsKt.emptyList();
   }

   if ((var8 and 4) != 0) {
      var2 = var0.getSongs();
   }

   if ((var8 and 8) != 0) {
      var3 = CollectionsKt.emptyList();
   }

   if ((var8 and 16) != 0) {
      var4 = CollectionsKt.emptyList();
   }

   if ((var8 and 32) != 0) {
      var5 = CollectionsKt.emptyList();
   }

   if ((var8 and 64) != 0) {
      var6 = CollectionsKt.emptyList();
   }

   if ((var8 and 128) != 0) {
      var7 = CollectionsKt.emptyList();
   }

   return syncTest$snapOf(var0, var1, var2, var3, var4, var5, var6, var7);
}

fun `syncTest$waitFor`(ms: Long, cond: () -> java.lang.Boolean): Boolean {
   val end: Long = System.currentTimeMillis() + ms;

   while (System.currentTimeMillis() < end) {
      if (cond.invoke() as java.lang.Boolean) {
         return true;
      }

      Thread.sleep(20L);
   }

   return cond.invoke() as java.lang.Boolean;
}

fun `syncTest$newSession`(waitMs: Long, previewMs: Long, maxFailures: Int): SyncSession {
   val var5: SyncSession = new SyncSession("TEST-PC", CollectionsKt.listOf("127.0.0.1"), waitMs, previewMs, maxFailures);
   var5.start();
   return var5;
}

@JvmSynthetic
fun `syncTest$newSession$default`(var0: Long, var2: Long, var4: Int, var5: Int, var6: Any): SyncSession {
   if ((var5 and 1) != 0) {
      var0 = 60000L;
   }

   if ((var5 and 2) != 0) {
      var2 = 20000L;
   }

   if ((var5 and 4) != 0) {
      var4 = 5;
   }

   return syncTest$newSession(var0, var2, var4);
}

fun `syncTest$resetStore`(dir: File) {
   Store.INSTANCE.getLiked().clear();
   Store.INSTANCE.getPlaylists().clear();
   Store.INSTANCE.getSaved().clear();
   Store.INSTANCE.getEvents().clear();
   Store.INSTANCE.getListeningDays().clear();
   Store.INSTANCE.update(DevSyncTestKt::syncTest$resetStore$lambda$12);
   new File(dir, "sync-state.json").delete();
   FilesKt.deleteRecursively(new File(dir, "sync-backup"));
}

fun `syncTest$seedPc`(dir: File) {
   syncTest$resetStore(dir);
   val pcSong: SavedSong = new SavedSong("pcOnly1", "Lagu PC Satu", "Artis PC", "", 200, null, null, null, 224, null);
   Store.INSTANCE.getLiked().add(pcSong);
   Store.INSTANCE.getPlaylists().add(new UserPlaylist("pl-100", "Favorit", CollectionsKt.listOf(pcSong), 1793050000000L));
   Store.INSTANCE.getSaved().add(new SavedItem("artist", "UCpc", "Artis PC", null, null, 24, null));
   Store.INSTANCE.getEvents().add(new PlayEvent("pcOnly1", "Lagu PC Satu", "Artis PC", "", 1793860000000L, 100000L, null));
   Store.INSTANCE.getListeningDays().add(Streaks.INSTANCE.dayOf(1793860000000L));
   Store.INSTANCE.update(DevSyncTestKt::syncTest$seedPc$lambda$13);
   Store.INSTANCE.syncCommit(true, true, true, true, true);
   Store.INSTANCE.flush();
}

fun `syncTest$lambda$1`(it: Long): Long {
   return it / 86400000L;
}

fun `syncTest$lambda$14$0`(`$s`: SyncSession): Boolean {
   val var1: Any = `$s`.getState().getValue();
   return (if ((var1 as? SyncUi.Connected) != null) (var1 as? SyncUi.Connected).getDevice() else null) == "Fake Phone";
}

fun `syncTest$lambda$14$1`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Preview;
}

fun `syncTest$lambda$14$10`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Done;
}

fun `syncTest$lambda$14$17`(`$s`: SyncSession): Boolean {
   return !syncTest$portOpen(`$s`.getPort());
}

fun `syncTest$lambda$15$0`(`$s`: SyncSession): Boolean {
   val var1: Any = `$s`.getState().getValue();
   val var10000: SyncUi.Preview = var1 as? SyncUi.Preview;
   if ((var1 as? SyncUi.Preview) != null) {
      val var2: SyncCounts = var10000.getCounts();
      if (var2 != null) {
         return var2.getNothingNew();
      }
   }

   return false;
}

fun `syncTest$lambda$15$1`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Done;
}

fun `syncTest$lambda$16$0`(`$s`: SyncSession): Boolean {
   val var1: Any = `$s`.getState().getValue();
   val var10000: SyncUi.Preview = var1 as? SyncUi.Preview;
   if ((var1 as? SyncUi.Preview) != null) {
      val var2: SyncCounts = var10000.getCounts();
      if (var2 != null) {
         return var2.getNewLiked() == 1;
      }
   }

   return false;
}

fun `syncTest$lambda$16$1`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Declined;
}

fun `syncTest$lambda$17$0`(`$s`: SyncSession): Boolean {
   val var1: Any = `$s`.getState().getValue();
   return (if ((var1 as? SyncUi.Waiting) != null) (var1 as? SyncUi.Waiting).getNote() else null) != null;
}

fun `syncTest$lambda$18$0`(`$s`: SyncSession): Boolean {
   val var1: Any = `$s`.getState().getValue();
   return (if ((var1 as? SyncUi.Waiting) != null) (var1 as? SyncUi.Waiting).getNote() else null) != null;
}

fun `syncTest$lambda$19$1`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Failed;
}

fun `syncTest$lambda$19$2`(`$s`: SyncSession): Boolean {
   return !syncTest$portOpen(`$s`.getPort());
}

fun `syncTest$lambda$19$4`(`$j`: SyncSession): Boolean {
   return `$j`.getState().getValue() is SyncUi.Failed;
}

fun `syncTest$lambda$20$0`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Preview;
}

fun `syncTest$lambda$20$1`(`$s`: SyncSession): Boolean {
   val var1: Any = `$s`.getState().getValue();
   return (if ((var1 as? SyncUi.Waiting) != null) (var1 as? SyncUi.Waiting).getNote() else null) != null;
}

fun `syncTest$lambda$20$2`(`$x`: SyncSession): Boolean {
   return `$x`.getState().getValue() is SyncUi.Failed;
}

fun `syncTest$lambda$20$3`(`$x`: SyncSession): Boolean {
   return !syncTest$portOpen(`$x`.getPort());
}

fun `syncTest$lambda$21$2`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Preview;
}

fun `syncTest$lambda$21$3`(`$s`: SyncSession): Boolean {
   return `$s`.getState().getValue() is SyncUi.Done;
}

fun `findGolden$lambda$3`(it: File): File {
   return it.getParentFile();
}

fun `findGolden$lambda$4`(it: File): File {
   return new File(it, "sync-golden-snapshot.json");
}

fun `findGolden$lambda$7`(f: File): Boolean {
   return f.isDirectory();
}

fun `syncTest$resetStore$lambda$12`(it: Settings): Settings {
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
      CollectionsKt.emptyList(),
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
      -2097153,
      -1,
      -1,
      1023,
      null
   );
}

fun `syncTest$seedPc$lambda$13`(it: Settings): Settings {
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
      CollectionsKt.listOf("lagu pc"),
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
      -2097153,
      -1,
      -1,
      1023,
      null
   );
}
