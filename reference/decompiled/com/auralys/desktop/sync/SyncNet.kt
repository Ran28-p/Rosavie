package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import java.net.InetAddress
import java.net.URLDecoder
import java.net.URLEncoder
import java.util.ArrayList
import java.util.Base64
import java.util.LinkedHashMap
import java.util.Base64.Decoder
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSyncNet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncNet.kt\ncom/auralys/desktop/sync/SyncNet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1#2:73\n2091#3,3:74\n2091#3,3:77\n1227#3:80\n1745#3:81\n1820#3,3:82\n1364#3,2:85\n1441#3,4:87\n777#3:91\n873#3,2:92\n*S KotlinDebug\n*F\n+ 1 SyncNet.kt\ncom/auralys/desktop/sync/SyncNet\n*L\n28#1:74,3\n29#1:77,3\n44#1:80\n44#1:81\n44#1:82,3\n62#1:85,2\n62#1:87,4\n65#1:91\n65#1:92,2\n*E\n"])
public object SyncNet {
   private final val virtualHints: List<String> =
      CollectionsKt.listOf(
         new java.lang.String[]{
            "vethernet",
            "virtualbox",
            "vmware",
            "vmnet",
            "hyper-v",
            "docker",
            "wsl",
            "hamachi",
            "zerotier",
            "tailscale",
            "tap-",
            "tap ",
            "tun",
            "vpn",
            "wireguard",
            "loopback",
            "pseudo",
            "bluetooth",
            "npcap",
            "teredo",
            "isatap",
            "miniport",
            "virtual"
         }
      )

   public fun hosts(): List<String> {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "bytecode" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.getInstance()" is null
      //   at org.vineflower.kotlin.pass.KMergePass.matchForEach(KMergePass.java:165)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoop(KMergePass.java:52)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:39)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:34)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:34)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:34)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:34)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:34)
      //   at org.vineflower.kotlin.pass.KMergePass.enhanceLoopsRec(KMergePass.java:34)
      //   at org.vineflower.kotlin.pass.KMergePass.run(KMergePass.java:23)
      //   at org.jetbrains.java.decompiler.api.plugin.pass.NamedPass.run(NamedPass.java:18)
      //   at org.jetbrains.java.decompiler.api.plugin.pass.LoopingPassBuilder$CompiledPass.run(LoopingPassBuilder.java:43)
      //   at org.jetbrains.java.decompiler.api.plugin.pass.NamedPass.run(NamedPass.java:18)
      //   at org.jetbrains.java.decompiler.api.plugin.pass.LoopingPassBuilder$CompiledPass.run(LoopingPassBuilder.java:43)
      //   at org.jetbrains.java.decompiler.api.plugin.pass.NamedPass.run(NamedPass.java:18)
      //   at org.jetbrains.java.decompiler.api.plugin.pass.MainPassBuilder$CompiledPass.run(MainPassBuilder.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:160)
      //
      // Bytecode:
      // 000: new java/util/ArrayList
      // 003: dup
      // 004: invokespecial java/util/ArrayList.<init> ()V
      // 007: astore 1
      // 008: aload 0
      // 009: astore 3
      // 00a: nop
      // 00b: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 00e: pop
      // 00f: aload 3
      // 010: checkcast com/auralys/desktop/sync/SyncNet
      // 013: astore 4
      // 015: bipush 0
      // 016: istore 5
      // 018: invokestatic java/net/NetworkInterface.getNetworkInterfaces ()Ljava/util/Enumeration;
      // 01b: dup
      // 01c: ifnull 02e
      // 01f: invokestatic java/util/Collections.list (Ljava/util/Enumeration;)Ljava/util/ArrayList;
      // 022: dup
      // 023: ldc "list(...)"
      // 025: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 028: checkcast java/util/List
      // 02b: goto 030
      // 02e: pop
      // 02f: aconst_null
      // 030: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 033: astore 4
      // 035: goto 048
      // 038: astore 5
      // 03a: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 03d: pop
      // 03e: aload 5
      // 040: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 043: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 046: astore 4
      // 048: aload 4
      // 04a: astore 3
      // 04b: aload 3
      // 04c: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 04f: ifeq 056
      // 052: aconst_null
      // 053: goto 057
      // 056: aload 3
      // 057: checkcast java/util/List
      // 05a: dup
      // 05b: ifnonnull 062
      // 05e: pop
      // 05f: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
      // 062: astore 2
      // 063: aload 2
      // 064: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 069: astore 3
      // 06a: aload 3
      // 06b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 070: ifeq 334
      // 073: aload 3
      // 074: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 079: checkcast java/net/NetworkInterface
      // 07c: astore 4
      // 07e: aload 0
      // 07f: astore 6
      // 081: nop
      // 082: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 085: pop
      // 086: aload 6
      // 088: checkcast com/auralys/desktop/sync/SyncNet
      // 08b: astore 7
      // 08d: bipush 0
      // 08e: istore 8
      // 090: aload 4
      // 092: invokevirtual java/net/NetworkInterface.isUp ()Z
      // 095: ifeq 0a4
      // 098: aload 4
      // 09a: invokevirtual java/net/NetworkInterface.isLoopback ()Z
      // 09d: ifne 0a4
      // 0a0: bipush 1
      // 0a1: goto 0a5
      // 0a4: bipush 0
      // 0a5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a8: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ab: astore 7
      // 0ad: goto 0c0
      // 0b0: astore 8
      // 0b2: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0b5: pop
      // 0b6: aload 8
      // 0b8: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 0bb: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0be: astore 7
      // 0c0: aload 7
      // 0c2: astore 6
      // 0c4: bipush 0
      // 0c5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c8: astore 7
      // 0ca: aload 6
      // 0cc: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 0cf: ifeq 0d7
      // 0d2: aload 7
      // 0d4: goto 0d9
      // 0d7: aload 6
      // 0d9: checkcast java/lang/Boolean
      // 0dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0df: istore 5
      // 0e1: iload 5
      // 0e3: ifeq 06a
      // 0e6: nop
      // 0e7: aload 4
      // 0e9: invokevirtual java/net/NetworkInterface.getDisplayName ()Ljava/lang/String;
      // 0ec: dup
      // 0ed: ifnonnull 0f3
      // 0f0: pop
      // 0f1: ldc ""
      // 0f3: aload 4
      // 0f5: invokevirtual java/net/NetworkInterface.getName ()Ljava/lang/String;
      // 0f8: dup
      // 0f9: ifnonnull 0ff
      // 0fc: pop
      // 0fd: ldc ""
      // 0ff: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 104: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 107: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 10a: dup
      // 10b: ldc "toLowerCase(...)"
      // 10d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 110: astore 6
      // 112: aload 0
      // 113: astore 8
      // 115: nop
      // 116: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 119: pop
      // 11a: aload 8
      // 11c: checkcast com/auralys/desktop/sync/SyncNet
      // 11f: astore 9
      // 121: bipush 0
      // 122: istore 10
      // 124: aload 4
      // 126: invokevirtual java/net/NetworkInterface.isVirtual ()Z
      // 129: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 12c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 12f: astore 9
      // 131: goto 144
      // 134: astore 10
      // 136: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 139: pop
      // 13a: aload 10
      // 13c: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 13f: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 142: astore 9
      // 144: aload 9
      // 146: astore 8
      // 148: bipush 0
      // 149: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 14c: astore 9
      // 14e: aload 8
      // 150: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 153: ifeq 15b
      // 156: aload 9
      // 158: goto 15d
      // 15b: aload 8
      // 15d: checkcast java/lang/Boolean
      // 160: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 163: ifne 1cb
      // 166: getstatic com/auralys/desktop/sync/SyncNet.virtualHints Ljava/util/List;
      // 169: checkcast java/lang/Iterable
      // 16c: astore 8
      // 16e: bipush 0
      // 16f: istore 9
      // 171: aload 8
      // 173: instanceof java/util/Collection
      // 176: ifeq 18a
      // 179: aload 8
      // 17b: checkcast java/util/Collection
      // 17e: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 183: ifeq 18a
      // 186: bipush 0
      // 187: goto 1c8
      // 18a: aload 8
      // 18c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 191: astore 10
      // 193: aload 10
      // 195: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 19a: ifeq 1c7
      // 19d: aload 10
      // 19f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a4: astore 11
      // 1a6: aload 11
      // 1a8: checkcast java/lang/String
      // 1ab: astore 12
      // 1ad: bipush 0
      // 1ae: istore 13
      // 1b0: aload 6
      // 1b2: checkcast java/lang/CharSequence
      // 1b5: aload 12
      // 1b7: checkcast java/lang/CharSequence
      // 1ba: bipush 0
      // 1bb: bipush 2
      // 1bc: aconst_null
      // 1bd: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
      // 1c0: ifeq 193
      // 1c3: bipush 1
      // 1c4: goto 1c8
      // 1c7: bipush 0
      // 1c8: ifeq 1cf
      // 1cb: bipush 1
      // 1cc: goto 1d0
      // 1cf: bipush 0
      // 1d0: istore 7
      // 1d2: bipush 12
      // 1d4: anewarray 124
      // 1d7: astore 9
      // 1d9: aload 9
      // 1db: bipush 0
      // 1dc: ldc "wi-fi"
      // 1de: aastore
      // 1df: aload 9
      // 1e1: bipush 1
      // 1e2: ldc "wifi"
      // 1e4: aastore
      // 1e5: aload 9
      // 1e7: bipush 2
      // 1e8: ldc "wireless"
      // 1ea: aastore
      // 1eb: aload 9
      // 1ed: bipush 3
      // 1ee: ldc "wlan"
      // 1f0: aastore
      // 1f1: aload 9
      // 1f3: bipush 4
      // 1f4: ldc "ethernet"
      // 1f6: aastore
      // 1f7: aload 9
      // 1f9: bipush 5
      // 1fa: ldc "realtek"
      // 1fc: aastore
      // 1fd: aload 9
      // 1ff: bipush 6
      // 201: ldc "intel"
      // 203: aastore
      // 204: aload 9
      // 206: bipush 7
      // 208: ldc "qualcomm"
      // 20a: aastore
      // 20b: aload 9
      // 20d: bipush 8
      // 20f: ldc "broadcom"
      // 211: aastore
      // 212: aload 9
      // 214: bipush 9
      // 216: ldc "atheros"
      // 218: aastore
      // 219: aload 9
      // 21b: bipush 10
      // 21d: ldc "mediatek"
      // 21f: aastore
      // 220: aload 9
      // 222: bipush 11
      // 224: ldc "killer"
      // 226: aastore
      // 227: aload 9
      // 229: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
      // 22c: checkcast java/lang/Iterable
      // 22f: astore 9
      // 231: bipush 0
      // 232: istore 10
      // 234: aload 9
      // 236: instanceof java/util/Collection
      // 239: ifeq 24d
      // 23c: aload 9
      // 23e: checkcast java/util/Collection
      // 241: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 246: ifeq 24d
      // 249: bipush 0
      // 24a: goto 28b
      // 24d: aload 9
      // 24f: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 254: astore 11
      // 256: aload 11
      // 258: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25d: ifeq 28a
      // 260: aload 11
      // 262: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 267: astore 12
      // 269: aload 12
      // 26b: checkcast java/lang/String
      // 26e: astore 13
      // 270: bipush 0
      // 271: istore 14
      // 273: aload 6
      // 275: checkcast java/lang/CharSequence
      // 278: aload 13
      // 27a: checkcast java/lang/CharSequence
      // 27d: bipush 0
      // 27e: bipush 2
      // 27f: aconst_null
      // 280: invokestatic kotlin/text/StringsKt.contains$default (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
      // 283: ifeq 256
      // 286: bipush 1
      // 287: goto 28b
      // 28a: bipush 0
      // 28b: istore 8
      // 28d: aload 4
      // 28f: invokevirtual java/net/NetworkInterface.getInetAddresses ()Ljava/util/Enumeration;
      // 292: dup
      // 293: ldc "getInetAddresses(...)"
      // 295: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 298: invokestatic kotlin/collections/CollectionsKt.iterator (Ljava/util/Enumeration;)Ljava/util/Iterator;
      // 29b: astore 9
      // 29d: aload 9
      // 29f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2a4: ifeq 06a
      // 2a7: aload 9
      // 2a9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2ae: checkcast java/net/InetAddress
      // 2b1: astore 10
      // 2b3: aload 10
      // 2b5: instanceof java/net/Inet4Address
      // 2b8: ifeq 29d
      // 2bb: aload 10
      // 2bd: checkcast java/net/Inet4Address
      // 2c0: invokevirtual java/net/Inet4Address.isSiteLocalAddress ()Z
      // 2c3: ifeq 29d
      // 2c6: aload 10
      // 2c8: checkcast java/net/Inet4Address
      // 2cb: invokevirtual java/net/Inet4Address.isLoopbackAddress ()Z
      // 2ce: ifeq 2d4
      // 2d1: goto 29d
      // 2d4: aload 10
      // 2d6: checkcast java/net/Inet4Address
      // 2d9: invokevirtual java/net/Inet4Address.getHostAddress ()Ljava/lang/String;
      // 2dc: dup
      // 2dd: ifnonnull 2e4
      // 2e0: pop
      // 2e1: goto 29d
      // 2e4: astore 11
      // 2e6: bipush 0
      // 2e7: istore 12
      // 2e9: iload 7
      // 2eb: ifeq 2f1
      // 2ee: iinc 12 100
      // 2f1: iload 8
      // 2f3: ifeq 2f9
      // 2f6: iinc 12 -10
      // 2f9: iload 12
      // 2fb: aload 11
      // 2fd: ldc "192.168."
      // 2ff: bipush 0
      // 300: bipush 2
      // 301: aconst_null
      // 302: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
      // 305: ifeq 30c
      // 308: bipush 0
      // 309: goto 31e
      // 30c: aload 11
      // 30e: ldc "10."
      // 310: bipush 0
      // 311: bipush 2
      // 312: aconst_null
      // 313: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
      // 316: ifeq 31d
      // 319: bipush 1
      // 31a: goto 31e
      // 31d: bipush 2
      // 31e: iadd
      // 31f: istore 12
      // 321: aload 1
      // 322: new com/auralys/desktop/sync/SyncNet$Candidate
      // 325: dup
      // 326: aload 11
      // 328: iload 12
      // 32a: invokespecial com/auralys/desktop/sync/SyncNet$Candidate.<init> (Ljava/lang/String;I)V
      // 32d: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 330: pop
      // 331: goto 29d
      // 334: aload 1
      // 335: checkcast java/lang/Iterable
      // 338: astore 3
      // 339: bipush 0
      // 33a: istore 4
      // 33c: aload 3
      // 33d: new com/auralys/desktop/sync/SyncNet$hosts$$inlined$sortedBy$1
      // 340: dup
      // 341: invokespecial com/auralys/desktop/sync/SyncNet$hosts$$inlined$sortedBy$1.<init> ()V
      // 344: checkcast java/util/Comparator
      // 347: invokestatic kotlin/collections/CollectionsKt.sortedWith (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
      // 34a: checkcast java/lang/Iterable
      // 34d: astore 3
      // 34e: nop
      // 34f: bipush 0
      // 350: istore 4
      // 352: aload 3
      // 353: astore 5
      // 355: new java/util/ArrayList
      // 358: dup
      // 359: aload 3
      // 35a: bipush 10
      // 35c: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // 35f: invokespecial java/util/ArrayList.<init> (I)V
      // 362: checkcast java/util/Collection
      // 365: astore 6
      // 367: bipush 0
      // 368: istore 7
      // 36a: aload 5
      // 36c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 371: astore 8
      // 373: aload 8
      // 375: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 37a: ifeq 3a5
      // 37d: aload 8
      // 37f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 384: astore 9
      // 386: aload 6
      // 388: aload 9
      // 38a: checkcast com/auralys/desktop/sync/SyncNet$Candidate
      // 38d: astore 10
      // 38f: astore 15
      // 391: bipush 0
      // 392: istore 11
      // 394: aload 10
      // 396: invokevirtual com/auralys/desktop/sync/SyncNet$Candidate.getIp ()Ljava/lang/String;
      // 399: aload 15
      // 39b: swap
      // 39c: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 3a1: pop
      // 3a2: goto 373
      // 3a5: aload 6
      // 3a7: checkcast java/util/List
      // 3aa: nop
      // 3ab: checkcast java/lang/Iterable
      // 3ae: invokestatic kotlin/collections/CollectionsKt.distinct (Ljava/lang/Iterable;)Ljava/util/List;
      // 3b1: areturn
   }

   public fun pcName(): String {
      var var10000: java.lang.String = System.getenv("COMPUTERNAME");
      if (var10000 == null) {
         val var3: SyncNet = this;

         var `$this$pcName_u24lambda_u240`: SyncNet;
         try {
            `$this$pcName_u24lambda_u240` = var3;
            `$this$pcName_u24lambda_u240` = (SyncNet)Result.constructor-impl(InetAddress.getLocalHost().getHostName());
         } catch (var6: java.lang.Throwable) {
            `$this$pcName_u24lambda_u240` = (SyncNet)Result.constructor-impl(ResultKt.createFailure(var6));
         }

         var10000 = (if (Result.isFailure-impl(`$this$pcName_u24lambda_u240`)) null else `$this$pcName_u24lambda_u240`) as java.lang.String;
         if (var10000 == null) {
            var10000 = "PC";
         }
      }

      val var1: java.lang.CharSequence = StringsKt.trim(var10000).toString();
      return StringsKt.take((if (StringsKt.isBlank(var1)) "PC" else var1) as java.lang.String, 40);
   }

   public fun qrUrl(hosts: List<String>, port: Int, key: ByteArray, pcName: String): String {
      val k: java.lang.String = Base64.getUrlEncoder().withoutPadding().encodeToString(key);
      val var10000: java.lang.String = URLEncoder.encode(pcName, "UTF-8");
      return "auralys://sync?v=1&h=${CollectionsKt.joinToString$default(hosts, ",", null, null, 0, null, null, 62, null)}&p=$port&k=$k&n=${StringsKt.replace$default(
         var10000, "+", "%20", false, 4, null
      )}";
   }

   public fun parse(url: String): com.auralys.desktop.sync.SyncNet.Parsed {
      if (!StringsKt.startsWith$default(url, "auralys://sync?", false, 2, null)) {
         throw new IllegalArgumentException("not a sync link".toString());
      } else {
         var var18: java.lang.Iterable = StringsKt.split$default(StringsKt.substringAfter$default(url, '?', null, 2, null), new char[]{'&'}, false, 0, 6, null);
         val `$i$f$filterTo`: java.util.Map = new LinkedHashMap(
            RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var18, 10)), 16)
         );

         for (Object element$iv$iv : $this$associate$iv) {
            val var30: Pair = TuplesKt.to(
               StringsKt.substringBefore$default(it as java.lang.String, '=', null, 2, null), StringsKt.substringAfter(it as java.lang.String, '=', "")
            );
            `$i$f$filterTo`.put(var30.getFirst(), var30.getSecond());
         }

         if (!(`$i$f$filterTo`.get("v") == "1")) {
            throw new IllegalArgumentException("version".toString());
         } else {
            var var31: java.lang.String = `$i$f$filterTo`.get("h") as java.lang.String;
            if (var31 == null) {
               var31 = "";
            }

            var18 = StringsKt.split$default(var31, new char[]{','}, false, 0, 6, null);
            val `destination$iv$ivx`: java.util.Collection = new ArrayList();

            for (Object element$iv$iv : $this$associate$iv) {
               if (!StringsKt.isBlank(var28 as java.lang.String)) {
                  `destination$iv$ivx`.add(var28);
               }
            }

            val var33: java.util.List = `destination$iv$ivx` as java.util.List;
            val var10001: Any = `$i$f$filterTo`.get("p");
            val var34: Int = Integer.parseInt(var10001 as java.lang.String);
            val var10002: Decoder = Base64.getUrlDecoder();
            var var10003: Any = `$i$f$filterTo`.get("k");
            val var35: ByteArray = var10002.decode(var10003 as java.lang.String);
            var10003 = `$i$f$filterTo`.get("n") as java.lang.String;
            if (var10003 == null) {
               var10003 = "";
            }

            var10003 = URLDecoder.decode(StringsKt.replace$default((java.lang.String)var10003, "+", "%2B", false, 4, null), "UTF-8");
            return new SyncNet.Parsed(var33, var34, var35, (java.lang.String)var10003);
         }
      }
   }

   private class Candidate(ip: String, score: Int) {
      public final val ip: String
      public final val score: Int

      init {
         this.ip = ip;
         this.score = score;
      }
   }

   @StabilityInferred(parameters = 0)
   public class Parsed(hosts: List<String>, port: Int, key: ByteArray, name: String) {
      public final val hosts: List<String>
      public final val port: Int
      public final val key: ByteArray
      public final val name: String

      init {
         this.hosts = hosts;
         this.port = port;
         this.key = key;
         this.name = name;
      }
   }
}
