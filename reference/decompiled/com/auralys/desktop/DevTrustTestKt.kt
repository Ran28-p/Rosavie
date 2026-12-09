
package com.auralys.desktop

import kotlin.jvm.internal.SourceDebugExtension

public fun trustTest() {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.ClassCastException: class org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent cannot be cast to class org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent (org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent and org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent are in unnamed module of loader 'app')
   //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:276)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
   //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
   //
   // Bytecode:
   // 000: new java/io/File
   // 003: dup
   // 004: ldc "java.io.tmpdir"
   // 006: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 009: invokestatic java/lang/System.nanoTime ()J
   // 00c: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "auralys-trusttest-\u0001" ]
   // 011: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
   // 014: astore 0
   // 015: aload 0
   // 016: invokevirtual java/io/File.mkdirs ()Z
   // 019: pop
   // 01a: ldc "auralys.data"
   // 01c: aload 0
   // 01d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 020: invokestatic java/lang/System.setProperty (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
   // 023: pop
   // 024: invokestatic java/lang/System.nanoTime ()J
   // 027: lstore 1
   // 028: getstatic com/auralys/desktop/TrustSetup.INSTANCE Lcom/auralys/desktop/TrustSetup;
   // 02b: invokevirtual com/auralys/desktop/TrustSetup.apply ()V
   // 02e: invokestatic java/lang/System.nanoTime ()J
   // 031: lload 1
   // 032: lsub
   // 033: ldc 1000000
   // 035: i2l
   // 036: ldiv
   // 037: lstore 3
   // 038: ldc "javax.net.ssl.trustStore"
   // 03a: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 03d: astore 5
   // 03f: aload 5
   // 041: lload 3
   // 042: invokedynamic makeConcatWithConstants (Ljava/lang/String;J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "trustStore property: \u0001 (built in \u0001 ms)" ]
   // 047: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 04a: swap
   // 04b: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 04e: bipush 0
   // 04f: istore 6
   // 051: aload 5
   // 053: ifnull 05a
   // 056: bipush 1
   // 057: goto 05b
   // 05a: bipush 0
   // 05b: istore 6
   // 05d: aload 5
   // 05f: ifnull 101
   // 062: ldc "JKS"
   // 064: invokestatic java/security/KeyStore.getInstance (Ljava/lang/String;)Ljava/security/KeyStore;
   // 067: astore 8
   // 069: aload 8
   // 06b: astore 9
   // 06d: bipush 0
   // 06e: istore 10
   // 070: new java/io/FileInputStream
   // 073: dup
   // 074: new java/io/File
   // 077: dup
   // 078: aload 5
   // 07a: invokespecial java/io/File.<init> (Ljava/lang/String;)V
   // 07d: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
   // 080: checkcast java/io/Closeable
   // 083: astore 11
   // 085: aconst_null
   // 086: astore 12
   // 088: nop
   // 089: aload 11
   // 08b: checkcast java/io/FileInputStream
   // 08e: astore 13
   // 090: bipush 0
   // 091: istore 14
   // 093: aload 9
   // 095: aload 13
   // 097: checkcast java/io/InputStream
   // 09a: ldc "javax.net.ssl.trustStorePassword"
   // 09c: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
   // 09f: dup
   // 0a0: ldc "getProperty(...)"
   // 0a2: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0a5: invokevirtual java/lang/String.toCharArray ()[C
   // 0a8: dup
   // 0a9: ldc "toCharArray(...)"
   // 0ab: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0ae: invokevirtual java/security/KeyStore.load (Ljava/io/InputStream;[C)V
   // 0b1: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0b4: astore 13
   // 0b6: aload 11
   // 0b8: aload 12
   // 0ba: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
   // 0bd: goto 0d5
   // 0c0: astore 14
   // 0c2: aload 14
   // 0c4: astore 12
   // 0c6: aload 14
   // 0c8: athrow
   // 0c9: astore 14
   // 0cb: aload 11
   // 0cd: aload 12
   // 0cf: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
   // 0d2: aload 14
   // 0d4: athrow
   // 0d5: nop
   // 0d6: aload 8
   // 0d8: astore 7
   // 0da: aload 7
   // 0dc: invokevirtual java/security/KeyStore.size ()I
   // 0df: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "certificates in the merged list: \u0001" ]
   // 0e4: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 0e7: swap
   // 0e8: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 0eb: iload 6
   // 0ed: ifeq 0fe
   // 0f0: aload 7
   // 0f2: invokevirtual java/security/KeyStore.size ()I
   // 0f5: bipush 50
   // 0f7: if_icmple 0fe
   // 0fa: bipush 1
   // 0fb: goto 0ff
   // 0fe: bipush 0
   // 0ff: istore 6
   // 101: invokestatic java/net/http/HttpClient.newBuilder ()Ljava/net/http/HttpClient$Builder;
   // 104: ldc2_w 10
   // 107: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
   // 10a: invokeinterface java/net/http/HttpClient$Builder.connectTimeout (Ljava/time/Duration;)Ljava/net/http/HttpClient$Builder; 2
   // 10f: invokeinterface java/net/http/HttpClient$Builder.build ()Ljava/net/http/HttpClient; 1
   // 114: astore 7
   // 116: bipush 4
   // 117: anewarray 111
   // 11a: astore 9
   // 11c: aload 9
   // 11e: bipush 0
   // 11f: ldc "https://music.youtube.com/"
   // 121: aastore
   // 122: aload 9
   // 124: bipush 1
   // 125: ldc "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/README.md"
   // 127: aastore
   // 128: aload 9
   // 12a: bipush 2
   // 12b: ldc "https://lrclib.net/"
   // 12d: aastore
   // 12e: aload 9
   // 130: bipush 3
   // 131: ldc "https://auralys.my.id/"
   // 133: aastore
   // 134: aload 9
   // 136: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 139: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 13e: astore 8
   // 140: aload 8
   // 142: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 147: ifeq 1f8
   // 14a: aload 8
   // 14c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 151: checkcast java/lang/String
   // 154: astore 9
   // 156: nop
   // 157: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 15a: pop
   // 15b: bipush 0
   // 15c: istore 11
   // 15e: aload 7
   // 160: new java/net/URI
   // 163: dup
   // 164: aload 9
   // 166: invokespecial java/net/URI.<init> (Ljava/lang/String;)V
   // 169: invokestatic java/net/http/HttpRequest.newBuilder (Ljava/net/URI;)Ljava/net/http/HttpRequest$Builder;
   // 16c: ldc2_w 15
   // 16f: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
   // 172: invokeinterface java/net/http/HttpRequest$Builder.timeout (Ljava/time/Duration;)Ljava/net/http/HttpRequest$Builder; 2
   // 177: invokeinterface java/net/http/HttpRequest$Builder.GET ()Ljava/net/http/HttpRequest$Builder; 1
   // 17c: invokeinterface java/net/http/HttpRequest$Builder.build ()Ljava/net/http/HttpRequest; 1
   // 181: invokestatic java/net/http/HttpResponse$BodyHandlers.discarding ()Ljava/net/http/HttpResponse$BodyHandler;
   // 184: invokevirtual java/net/http/HttpClient.send (Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
   // 187: astore 12
   // 189: aload 12
   // 18b: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
   // 190: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "HTTP \u0001" ]
   // 195: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 198: astore 11
   // 19a: goto 1ad
   // 19d: astore 12
   // 19f: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 1a2: pop
   // 1a3: aload 12
   // 1a5: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 1a8: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 1ab: astore 11
   // 1ad: aload 11
   // 1af: astore 11
   // 1b1: aload 11
   // 1b3: invokestatic kotlin/Result.exceptionOrNull-impl (Ljava/lang/Object;)Ljava/lang/Throwable;
   // 1b6: dup
   // 1b7: ifnonnull 1c0
   // 1ba: pop
   // 1bb: aload 11
   // 1bd: goto 1e0
   // 1c0: astore 12
   // 1c2: bipush 0
   // 1c3: istore 13
   // 1c5: bipush 0
   // 1c6: istore 6
   // 1c8: aload 12
   // 1ca: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
   // 1cd: invokestatic kotlin/jvm/internal/Reflection.getOrCreateKotlinClass (Ljava/lang/Class;)Lkotlin/reflect/KClass;
   // 1d0: invokeinterface kotlin/reflect/KClass.getSimpleName ()Ljava/lang/String; 1
   // 1d5: aload 12
   // 1d7: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
   // 1da: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "FAILED \u0001: \u0001" ]
   // 1df: nop
   // 1e0: checkcast java/lang/String
   // 1e3: astore 10
   // 1e5: aload 9
   // 1e7: aload 10
   // 1e9: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 -> \u0001" ]
   // 1ee: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 1f1: swap
   // 1f2: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 1f5: goto 140
   // 1f8: invokestatic java/lang/System.nanoTime ()J
   // 1fb: lstore 8
   // 1fd: ldc "javax.net.ssl.trustStore"
   // 1ff: invokestatic java/lang/System.clearProperty (Ljava/lang/String;)Ljava/lang/String;
   // 202: pop
   // 203: getstatic com/auralys/desktop/TrustSetup.INSTANCE Lcom/auralys/desktop/TrustSetup;
   // 206: invokevirtual com/auralys/desktop/TrustSetup.apply ()V
   // 209: invokestatic java/lang/System.nanoTime ()J
   // 20c: lload 8
   // 20e: lsub
   // 20f: ldc 1000000
   // 211: i2l
   // 212: ldiv
   // 213: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "second apply: \u0001 ms (reuses the file)" ]
   // 218: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 21b: swap
   // 21c: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 21f: iload 6
   // 221: ifeq 22a
   // 224: ldc_w "TRUST OK"
   // 227: goto 22d
   // 22a: ldc_w "TRUST PROBLEM"
   // 22d: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 230: swap
   // 231: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 234: iload 6
   // 236: ifeq 23d
   // 239: bipush 0
   // 23a: goto 23e
   // 23d: bipush 1
   // 23e: invokestatic java/lang/System.exit (I)V
   // 241: new java/lang/RuntimeException
   // 244: dup
   // 245: ldc_w "System.exit returned normally, while it was supposed to halt JVM."
   // 248: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
   // 24b: athrow
}
