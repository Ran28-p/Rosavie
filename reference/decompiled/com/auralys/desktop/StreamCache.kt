package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertubex.extraction.ExtractedStream
import java.io.File
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpClient.Redirect
import java.net.http.HttpRequest.Builder
import java.net.http.HttpResponse.BodyHandler
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.time.Duration
import java.util.ArrayList
import java.util.Map.Entry
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentMap
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.MutexKt

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nAudio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Audio.kt\ncom/auralys/desktop/StreamCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,480:1\n113#2,2:481\n1#3:483\n1#3:484\n16144#4,2:485\n3938#4:487\n4474#4,2:488\n3938#4:492\n4474#4,2:493\n3938#4:499\n4474#4,2:500\n2199#5,2:490\n1239#5:495\n2208#5,3:496\n2199#5,2:502\n*S KotlinDebug\n*F\n+ 1 Audio.kt\ncom/auralys/desktop/StreamCache\n*L\n50#1:481,2\n50#1:483\n59#1:485,2\n66#1:487\n66#1:488,2\n68#1:492\n68#1:493,2\n76#1:499\n76#1:500,2\n66#1:490,2\n68#1:495\n69#1:496,3\n76#1:502,2\n*E\n"])
public object StreamCache {
   private final val http: HttpClient
   private const val DEFAULT_UA: String = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36"
   private const val CHUNK: Long = 524288L
   private const val CHUNK_TIMEOUT_MS: Long = 45000L
   private const val MIN_VALID: Long = 20000L
   private const val MAX_SONG_BYTES: Long = 262144000L
   private const val MAX_CACHE_BYTES: Long = 1073741824L
   public final val dir: File
   private final val locks: ConcurrentHashMap<String, Mutex> = new ConcurrentHashMap()

   private fun lockFor(id: String): Mutex {
      val `$this$getOrPut$iv`: ConcurrentMap = locks;
      var var10000: Any = locks.get(id);
      if (var10000 == null) {
         val `default$iv`: Any = MutexKt.Mutex$default(false, 1, null);
         var10000 = `$this$getOrPut$iv`.putIfAbsent(id, `default$iv`);
         if (var10000 == null) {
            var10000 = `default$iv`;
         }
      }

      return var10000 as Mutex;
   }

   private fun songFile(id: String): File {
      return new File(dir, "$id.m4a");
   }

   private fun loudnessFile(id: String): File {
      return new File(dir, "$id.db");
   }

   public fun sizeBytes(): Long {
      val var13: Long;
      if (dir.listFiles() != null) {
         var var2: Long = 0L;

         val var1: Array<File>;
         for (File var6 : var1) {
            var2 += var6.length();
         }

         var13 = var2;
      } else {
         var13 = 0L;
      }

      return var13;
   }

   public fun clear() {
      if (dir.listFiles() != null) {
         val `$this$forEach$iv`: Any;
         for (Object element$iv : $this$forEach$iv) {
            val it: File = (File)`element$iv`;
            val var8: StreamCache = INSTANCE;

            try {
               val var12: Any = Result.constructor-impl(it.delete());
            } catch (var11: java.lang.Throwable) {
               val `$this$clear_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var11));
            }
         }
      }
   }

   public fun trim(keep: Int = Store.INSTANCE.getSettings().getCacheLimit()) {
      if (dir.listFiles() != null) {
         val now: Long = System.currentTimeMillis();
         val `$i$f$forEach`: java.util.Collection = new ArrayList();

         val files: Array<File>;
         for (Object element$iv$iv : files) {
            val var74: java.lang.String = var12.getName();
            if (StringsKt.endsWith$default(var74, ".part", false, 2, null) && now - var12.lastModified() > 600000L) {
               `$i$f$forEach`.add(var12);
            }
         }

         val `$this$forEach$iv`: java.lang.Iterable;
         for (Object element$iv : $this$forEach$iv) {
            val var37: File = var31 as File;
            val var47: StreamCache = INSTANCE;

            try {
               val var53: Any = Result.constructor-impl(var37.delete());
            } catch (var24: java.lang.Throwable) {
               val var52: Any = Result.constructor-impl(ResultKt.createFailure(var24));
            }
         }

         var bytes: Long = 0L;
         var `destination$iv$ivx`: java.util.Collection = new ArrayList();

         for (Object element$iv$ivx : files) {
            val var75: java.lang.String = `element$iv$ivx`.getName();
            if (StringsKt.endsWith$default(var75, ".m4a", false, 2, null)) {
               `destination$iv$ivx`.add(`element$iv$ivx`);
            }
         }

         val var29: java.lang.Iterable = CollectionsKt.sortedWith(`destination$iv$ivx` as java.util.List, new StreamCache$trim$$inlined$sortedByDescending$1());
         var var39: Int = 0;

         for (Object item$iv : $this$forEachIndexed$iv) {
            val var55: Int = var39++;
            if (var55 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            val var59: File = var49 as File;
            bytes += (var49 as File).length();
            if (var55 >= RangesKt.coerceAtLeast(keep, 1) || bytes > 1073741824L) {
               var var67: StreamCache = INSTANCE;

               try {
                  val var70: Any = Result.constructor-impl(var59.delete());
               } catch (var23: java.lang.Throwable) {
                  val `$this$trim_u24lambda_u244_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var23));
               }

               var67 = INSTANCE;

               try {
                  val var72: Any = Result.constructor-impl(var67.loudnessFile(FilesKt.getNameWithoutExtension(var59)).delete());
               } catch (var22: java.lang.Throwable) {
                  val var71: Any = Result.constructor-impl(ResultKt.createFailure(var22));
               }
            }
         }

         `destination$iv$ivx` = new ArrayList();

         for (Object element$iv$ivxx : files) {
            var var79: Boolean;
            label95: {
               val var77: java.lang.String = `element$iv$ivxx`.getName();
               if (StringsKt.endsWith$default(var77, ".db", false, 2, null)) {
                  val var78: StreamCache = INSTANCE;
                  if (!var78.songFile(FilesKt.getNameWithoutExtension((File)`element$iv$ivxx`)).exists()) {
                     var79 = true;
                     break label95;
                  }
               }

               var79 = false;
            }

            if (var79) {
               `destination$iv$ivx`.add(`element$iv$ivxx`);
            }
         }

         for (Object element$iv : $this$forEachIndexed$iv) {
            val var51: File = var46 as File;
            val var61: StreamCache = INSTANCE;

            try {
               val var65: Any = Result.constructor-impl(var51.delete());
            } catch (var21: java.lang.Throwable) {
               val var64: Any = Result.constructor-impl(ResultKt.createFailure(var21));
            }
         }
      }
   }

   public fun downloadsDir(): File {
      val var10000: java.lang.String = Store.INSTANCE.getSettings().getDownloadDir();
      val var7: File = if (var10000 != null) new File(var10000) else null;
      if (var7 != null && (var7.isDirectory() || var7.mkdirs()) && var7.canWrite()) {
         return var7;
      } else {
         val legacy: File = new File(System.getProperty("user.home"), "Music/Auralys");
         if (legacy.isDirectory()) {
            val var8: Array<File> = legacy.listFiles();
            if (var8 != null && var8.length != 0) {
               return legacy;
            }
         }

         val var3: File = new File(KnownFolders.INSTANCE.music(), "Auralys");
         var3.mkdirs();
         return var3;
      }
   }

   public fun cached(videoId: String): Cached? {
      val file: File = this.songFile(videoId);
      label49:
      if (file.isFile() && file.length() >= 20000L) {
         var var4: AutoCloseable;
         try {
            var4 = Mp4Demux.Companion.open(file);
            var `$this$cached_u24lambda_u242`: java.lang.Throwable = null;

            try {
               try {
                  val var6: Mp4Demux = var4 as Mp4Demux;
               } catch (var10: java.lang.Throwable) {
                  `$this$cached_u24lambda_u242` = var10;
                  throw var10;
               }
            } catch (var11: java.lang.Throwable) {
               AutoCloseableKt.closeFinally(var4, `$this$cached_u24lambda_u242`);
            }

            AutoCloseableKt.closeFinally(var4, null);
         } catch (var12: java.lang.Throwable) {
            var4 = false;
         }

         if (var4 == false) {
            val var18: StreamCache = this;

            try {
               var var21: StreamCache = var18;
               var21 = (StreamCache)Result.constructor-impl(file.delete());
            } catch (var9: java.lang.Throwable) {
               val var20: Any = Result.constructor-impl(ResultKt.createFailure(var9));
            }

            val var19: StreamCache = this;

            try {
               val var25: Any = Result.constructor-impl(var19.loudnessFile(videoId).delete());
            } catch (var8: java.lang.Throwable) {
               val var23: Any = Result.constructor-impl(ResultKt.createFailure(var8));
            }

            return null;
         } else {
            file.setLastModified(System.currentTimeMillis());
            return new Cached(file, this.loudness(videoId), this.loudnessInfo(videoId));
         }
      } else {
         return null;
      }
   }

   public fun loudness(videoId: String): Double {
      var var2: StreamCache = this;

      var it: Any;
      try {
         it = Result.constructor-impl(
            java.lang.Double.parseDouble(
               SequencesKt.first(StringsKt.lineSequence(StringsKt.trim(FilesKt.readText$default(var2.loudnessFile(videoId), null, 1, null)).toString())) as java.lang.String
            )
         );
      } catch (var6: java.lang.Throwable) {
         it = Result.constructor-impl(ResultKt.createFailure(var6));
      }

      var2 = (StreamCache)(if (Result.isFailure-impl(it)) 0.0 else it);
      val var10000: java.lang.Double = (if (Math.abs((var2 as java.lang.Number).doubleValue()) <= java.lang.Double.MAX_VALUE) var2 else null) as java.lang.Double;
      return var10000 ?: 0.0;
   }

   public fun loudnessInfo(videoId: String): TrackLoudness {
      val var2: StreamCache = this;

      var `$this$loudnessInfo_u24lambda_u240`: Any;
      try {
         var lines: java.util.List;
         var var23: java.lang.Double;
         label61: {
            lines = StringsKt.lines(StringsKt.trim(FilesKt.readText$default(var2.loudnessFile(videoId), null, 1, null)).toString());
            val var10000: java.lang.String = CollectionsKt.firstOrNull(lines) as java.lang.String;
            if (var10000 != null) {
               val var21: java.lang.String = StringsKt.trim(var10000).toString();
               if (var21 != null) {
                  var23 = StringsKt.toDoubleOrNull(var21);
                  if (var23 != null) {
                     var23 = if (Math.abs(var23.doubleValue()) <= java.lang.Double.MAX_VALUE) var23 else null;
                     break label61;
                  }
               }
            }

            var23 = null;
         }

         label55: {
            val var24: java.lang.String = CollectionsKt.getOrNull(lines, 1) as java.lang.String;
            if (var24 != null) {
               val var25: java.lang.String = StringsKt.trim(var24).toString();
               if (var25 != null) {
                  var23 = StringsKt.toDoubleOrNull(var25);
                  if (var23 != null) {
                     var23 = if (Math.abs(var23.doubleValue()) <= java.lang.Double.MAX_VALUE) var23 else null;
                     break label55;
                  }
               }
            }

            var23 = null;
         }

         `$this$loudnessInfo_u24lambda_u240` = Result.constructor-impl(new TrackLoudness(if (lines.size() < 2 && var23 == 0.0) null else var23, var23));
      } catch (var17: java.lang.Throwable) {
         `$this$loudnessInfo_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var17));
      }

      return (if (Result.isFailure-impl(`$this$loudnessInfo_u24lambda_u240`)) TrackLoudness.Companion.getUNKNOWN() else `$this$loudnessInfo_u24lambda_u240`) as TrackLoudness;
   }

   private fun request(stream: ExtractedStream, range: String?): HttpRequest {
      val b: Builder = HttpRequest.newBuilder(new URI(stream.getAudioUrl())).GET().timeout(Duration.ofSeconds(30L));
      var hasUa: Boolean = false;

      for (Entry var6 : stream.getHeaders().entrySet()) {
         val k: java.lang.String = var6.getKey() as java.lang.String;
         val v: java.lang.String = var6.getValue() as java.lang.String;
         if (!StringsKt.equals(k, "host", true) && !StringsKt.equals(k, "content-length", true)) {
            if (StringsKt.equals(k, "user-agent", true)) {
               hasUa = true;
            }

            b.header(k, v);
         }
      }

      if (!hasUa) {
         b.header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Safari/537.36");
      }

      if (range != null) {
         b.header("Range", range);
      }

      val var10000: HttpRequest = b.build();
      return var10000;
   }

   private suspend fun <T> send(stream: ExtractedStream, range: String?, handler: BodyHandler<T>, limitMs: Long): HttpResponse<T> {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 6
      // 002: instanceof com/auralys/desktop/StreamCache$send$1
      // 005: ifeq 02b
      // 008: aload 6
      // 00a: checkcast com/auralys/desktop/StreamCache$send$1
      // 00d: astore 15
      // 00f: aload 15
      // 011: getfield com/auralys/desktop/StreamCache$send$1.label I
      // 014: ldc_w -2147483648
      // 017: iand
      // 018: ifeq 02b
      // 01b: aload 15
      // 01d: dup
      // 01e: getfield com/auralys/desktop/StreamCache$send$1.label I
      // 021: ldc_w -2147483648
      // 024: isub
      // 025: putfield com/auralys/desktop/StreamCache$send$1.label I
      // 028: goto 037
      // 02b: new com/auralys/desktop/StreamCache$send$1
      // 02e: dup
      // 02f: aload 0
      // 030: aload 6
      // 032: invokespecial com/auralys/desktop/StreamCache$send$1.<init> (Lcom/auralys/desktop/StreamCache;Lkotlin/coroutines/Continuation;)V
      // 035: astore 15
      // 037: aload 15
      // 039: getfield com/auralys/desktop/StreamCache$send$1.result Ljava/lang/Object;
      // 03c: astore 14
      // 03e: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 041: astore 16
      // 043: aload 15
      // 045: getfield com/auralys/desktop/StreamCache$send$1.label I
      // 048: tableswitch 578 0 2 28 161 453
      // 064: aload 14
      // 066: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 069: new kotlin/jvm/internal/Ref$ObjectRef
      // 06c: dup
      // 06d: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 070: astore 7
      // 072: bipush 3
      // 073: istore 8
      // 075: bipush 0
      // 076: istore 9
      // 078: iload 9
      // 07a: iload 8
      // 07c: if_icmpge 269
      // 07f: iload 9
      // 081: istore 10
      // 083: bipush 0
      // 084: istore 11
      // 086: nop
      // 087: lload 4
      // 089: ldc_w "Koneksi terlalu lambat"
      // 08c: new com/auralys/desktop/StreamCache$send$2$res$1
      // 08f: dup
      // 090: aload 1
      // 091: aload 2
      // 092: aload 3
      // 093: aconst_null
      // 094: invokespecial com/auralys/desktop/StreamCache$send$2$res$1.<init> (Lcom/metrolist/innertubex/extraction/ExtractedStream;Ljava/lang/String;Ljava/net/http/HttpResponse$BodyHandler;Lkotlin/coroutines/Continuation;)V
      // 097: checkcast kotlin/jvm/functions/Function2
      // 09a: aload 15
      // 09c: aload 15
      // 09e: aload 1
      // 09f: putfield com/auralys/desktop/StreamCache$send$1.L$0 Ljava/lang/Object;
      // 0a2: aload 15
      // 0a4: aload 2
      // 0a5: putfield com/auralys/desktop/StreamCache$send$1.L$1 Ljava/lang/Object;
      // 0a8: aload 15
      // 0aa: aload 3
      // 0ab: putfield com/auralys/desktop/StreamCache$send$1.L$2 Ljava/lang/Object;
      // 0ae: aload 15
      // 0b0: aload 7
      // 0b2: putfield com/auralys/desktop/StreamCache$send$1.L$3 Ljava/lang/Object;
      // 0b5: aload 15
      // 0b7: aconst_null
      // 0b8: putfield com/auralys/desktop/StreamCache$send$1.L$4 Ljava/lang/Object;
      // 0bb: aload 15
      // 0bd: lload 4
      // 0bf: putfield com/auralys/desktop/StreamCache$send$1.J$0 J
      // 0c2: aload 15
      // 0c4: iload 8
      // 0c6: putfield com/auralys/desktop/StreamCache$send$1.I$0 I
      // 0c9: aload 15
      // 0cb: iload 9
      // 0cd: putfield com/auralys/desktop/StreamCache$send$1.I$1 I
      // 0d0: aload 15
      // 0d2: iload 10
      // 0d4: putfield com/auralys/desktop/StreamCache$send$1.I$2 I
      // 0d7: aload 15
      // 0d9: bipush 1
      // 0da: putfield com/auralys/desktop/StreamCache$send$1.label I
      // 0dd: invokestatic com/auralys/desktop/ErrorsKt.withLimit (JLjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0e0: dup
      // 0e1: aload 16
      // 0e3: if_acmpne 135
      // 0e6: aload 16
      // 0e8: areturn
      // 0e9: bipush 0
      // 0ea: istore 11
      // 0ec: aload 15
      // 0ee: getfield com/auralys/desktop/StreamCache$send$1.I$2 I
      // 0f1: istore 10
      // 0f3: aload 15
      // 0f5: getfield com/auralys/desktop/StreamCache$send$1.I$1 I
      // 0f8: istore 9
      // 0fa: aload 15
      // 0fc: getfield com/auralys/desktop/StreamCache$send$1.I$0 I
      // 0ff: istore 8
      // 101: aload 15
      // 103: getfield com/auralys/desktop/StreamCache$send$1.J$0 J
      // 106: lstore 4
      // 108: aload 15
      // 10a: getfield com/auralys/desktop/StreamCache$send$1.L$3 Ljava/lang/Object;
      // 10d: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 110: astore 7
      // 112: aload 15
      // 114: getfield com/auralys/desktop/StreamCache$send$1.L$2 Ljava/lang/Object;
      // 117: checkcast java/net/http/HttpResponse$BodyHandler
      // 11a: astore 3
      // 11b: aload 15
      // 11d: getfield com/auralys/desktop/StreamCache$send$1.L$1 Ljava/lang/Object;
      // 120: checkcast java/lang/String
      // 123: astore 2
      // 124: aload 15
      // 126: getfield com/auralys/desktop/StreamCache$send$1.L$0 Ljava/lang/Object;
      // 129: checkcast com/metrolist/innertubex/extraction/ExtractedStream
      // 12c: astore 1
      // 12d: nop
      // 12e: aload 14
      // 130: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 133: aload 14
      // 135: checkcast java/net/http/HttpResponse
      // 138: astore 12
      // 13a: aload 12
      // 13c: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 141: istore 13
      // 143: sipush 200
      // 146: iload 13
      // 148: if_icmpgt 15b
      // 14b: iload 13
      // 14d: sipush 300
      // 150: if_icmpge 157
      // 153: bipush 1
      // 154: goto 15c
      // 157: bipush 0
      // 158: goto 15c
      // 15b: bipush 0
      // 15c: ifeq 167
      // 15f: aload 12
      // 161: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 164: aload 12
      // 166: areturn
      // 167: new com/auralys/desktop/HttpFailure
      // 16a: dup
      // 16b: aload 12
      // 16d: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 172: invokespecial com/auralys/desktop/HttpFailure.<init> (I)V
      // 175: athrow
      // 176: astore 12
      // 178: aload 12
      // 17a: athrow
      // 17b: astore 12
      // 17d: aload 7
      // 17f: aload 12
      // 181: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 184: aload 12
      // 186: instanceof com/auralys/desktop/HttpFailure
      // 189: ifeq 1ab
      // 18c: aload 12
      // 18e: checkcast com/auralys/desktop/HttpFailure
      // 191: invokevirtual com/auralys/desktop/HttpFailure.getCode ()I
      // 194: sipush 429
      // 197: if_icmpeq 1ab
      // 19a: aload 12
      // 19c: checkcast com/auralys/desktop/HttpFailure
      // 19f: invokevirtual com/auralys/desktop/HttpFailure.getCode ()I
      // 1a2: sipush 500
      // 1a5: if_icmpge 1ab
      // 1a8: aload 12
      // 1aa: athrow
      // 1ab: iload 10
      // 1ad: bipush 2
      // 1ae: if_icmpge 263
      // 1b1: ldc2_w 500
      // 1b4: iload 10
      // 1b6: bipush 1
      // 1b7: iadd
      // 1b8: i2l
      // 1b9: lmul
      // 1ba: aload 15
      // 1bc: aload 15
      // 1be: aload 1
      // 1bf: putfield com/auralys/desktop/StreamCache$send$1.L$0 Ljava/lang/Object;
      // 1c2: aload 15
      // 1c4: aload 2
      // 1c5: putfield com/auralys/desktop/StreamCache$send$1.L$1 Ljava/lang/Object;
      // 1c8: aload 15
      // 1ca: aload 3
      // 1cb: putfield com/auralys/desktop/StreamCache$send$1.L$2 Ljava/lang/Object;
      // 1ce: aload 15
      // 1d0: aload 7
      // 1d2: putfield com/auralys/desktop/StreamCache$send$1.L$3 Ljava/lang/Object;
      // 1d5: aload 15
      // 1d7: aload 12
      // 1d9: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 1dc: putfield com/auralys/desktop/StreamCache$send$1.L$4 Ljava/lang/Object;
      // 1df: aload 15
      // 1e1: lload 4
      // 1e3: putfield com/auralys/desktop/StreamCache$send$1.J$0 J
      // 1e6: aload 15
      // 1e8: iload 8
      // 1ea: putfield com/auralys/desktop/StreamCache$send$1.I$0 I
      // 1ed: aload 15
      // 1ef: iload 9
      // 1f1: putfield com/auralys/desktop/StreamCache$send$1.I$1 I
      // 1f4: aload 15
      // 1f6: iload 10
      // 1f8: putfield com/auralys/desktop/StreamCache$send$1.I$2 I
      // 1fb: aload 15
      // 1fd: bipush 2
      // 1fe: putfield com/auralys/desktop/StreamCache$send$1.label I
      // 201: invokestatic kotlinx/coroutines/DelayKt.delay (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 204: dup
      // 205: aload 16
      // 207: if_acmpne 262
      // 20a: aload 16
      // 20c: areturn
      // 20d: bipush 0
      // 20e: istore 11
      // 210: aload 15
      // 212: getfield com/auralys/desktop/StreamCache$send$1.I$2 I
      // 215: istore 10
      // 217: aload 15
      // 219: getfield com/auralys/desktop/StreamCache$send$1.I$1 I
      // 21c: istore 9
      // 21e: aload 15
      // 220: getfield com/auralys/desktop/StreamCache$send$1.I$0 I
      // 223: istore 8
      // 225: aload 15
      // 227: getfield com/auralys/desktop/StreamCache$send$1.J$0 J
      // 22a: lstore 4
      // 22c: aload 15
      // 22e: getfield com/auralys/desktop/StreamCache$send$1.L$4 Ljava/lang/Object;
      // 231: checkcast java/lang/Exception
      // 234: astore 12
      // 236: aload 15
      // 238: getfield com/auralys/desktop/StreamCache$send$1.L$3 Ljava/lang/Object;
      // 23b: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 23e: astore 7
      // 240: aload 15
      // 242: getfield com/auralys/desktop/StreamCache$send$1.L$2 Ljava/lang/Object;
      // 245: checkcast java/net/http/HttpResponse$BodyHandler
      // 248: astore 3
      // 249: aload 15
      // 24b: getfield com/auralys/desktop/StreamCache$send$1.L$1 Ljava/lang/Object;
      // 24e: checkcast java/lang/String
      // 251: astore 2
      // 252: aload 15
      // 254: getfield com/auralys/desktop/StreamCache$send$1.L$0 Ljava/lang/Object;
      // 257: checkcast com/metrolist/innertubex/extraction/ExtractedStream
      // 25a: astore 1
      // 25b: aload 14
      // 25d: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 260: aload 14
      // 262: pop
      // 263: iinc 9 1
      // 266: goto 078
      // 269: aload 7
      // 26b: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 26e: checkcast java/lang/Exception
      // 271: dup
      // 272: ifnull 27b
      // 275: checkcast java/lang/Throwable
      // 278: goto 289
      // 27b: pop
      // 27c: new java/io/IOException
      // 27f: dup
      // 280: ldc_w "Unduhan gagal"
      // 283: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 286: checkcast java/lang/Throwable
      // 289: athrow
      // 28a: new java/lang/IllegalStateException
      // 28d: dup
      // 28e: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 291: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 294: athrow
   }

   public suspend fun fetch(stream: ExtractedStream, videoId: String, onProgress: ((Float) -> Unit)? = ...): File {
      return BuildersKt.withContext(
         Dispatchers.getIO() as CoroutineContext,
         (
            new Function2<CoroutineScope, Continuation<? super File>, Object>(videoId, stream, onProgress, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
         ) as Function2,
         `$completion`
      );
   }

   private suspend fun download(stream: ExtractedStream, videoId: String, onProgress: ((Float) -> Unit)?): File {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 4
      // 002: instanceof com/auralys/desktop/StreamCache$download$1
      // 005: ifeq 02b
      // 008: aload 4
      // 00a: checkcast com/auralys/desktop/StreamCache$download$1
      // 00d: astore 22
      // 00f: aload 22
      // 011: getfield com/auralys/desktop/StreamCache$download$1.label I
      // 014: ldc_w -2147483648
      // 017: iand
      // 018: ifeq 02b
      // 01b: aload 22
      // 01d: dup
      // 01e: getfield com/auralys/desktop/StreamCache$download$1.label I
      // 021: ldc_w -2147483648
      // 024: isub
      // 025: putfield com/auralys/desktop/StreamCache$download$1.label I
      // 028: goto 037
      // 02b: new com/auralys/desktop/StreamCache$download$1
      // 02e: dup
      // 02f: aload 0
      // 030: aload 4
      // 032: invokespecial com/auralys/desktop/StreamCache$download$1.<init> (Lcom/auralys/desktop/StreamCache;Lkotlin/coroutines/Continuation;)V
      // 035: astore 22
      // 037: aload 22
      // 039: getfield com/auralys/desktop/StreamCache$download$1.result Ljava/lang/Object;
      // 03c: astore 21
      // 03e: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 041: astore 23
      // 043: aload 22
      // 045: getfield com/auralys/desktop/StreamCache$download$1.label I
      // 048: tableswitch 1186 0 2 28 433 946
      // 064: aload 21
      // 066: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 069: aload 1
      // 06a: invokevirtual com/metrolist/innertubex/extraction/ExtractedStream.getMimeType ()Ljava/lang/String;
      // 06d: astore 5
      // 06f: aload 5
      // 071: ifnull 095
      // 074: aload 5
      // 076: checkcast java/lang/CharSequence
      // 079: ldc_w "mp4"
      // 07c: checkcast java/lang/CharSequence
      // 07f: bipush 1
      // 080: invokestatic kotlin/text/StringsKt.contains (Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z
      // 083: ifne 095
      // 086: new java/lang/IllegalStateException
      // 089: dup
      // 08a: aload 5
      // 08c: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Format audio ini belum didukung (\u0001)" ]
      // 091: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 094: athrow
      // 095: aload 0
      // 096: aload 2
      // 097: invokespecial com/auralys/desktop/StreamCache.songFile (Ljava/lang/String;)Ljava/io/File;
      // 09a: astore 6
      // 09c: new java/io/File
      // 09f: dup
      // 0a0: getstatic com/auralys/desktop/StreamCache.dir Ljava/io/File;
      // 0a3: aload 2
      // 0a4: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001.m4a.part" ]
      // 0a9: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0ac: astore 7
      // 0ae: aload 1
      // 0af: invokevirtual com/metrolist/innertubex/extraction/ExtractedStream.getContentLengthBytes ()Ljava/lang/Long;
      // 0b2: dup
      // 0b3: ifnull 0dd
      // 0b6: astore 10
      // 0b8: aload 10
      // 0ba: checkcast java/lang/Number
      // 0bd: invokevirtual java/lang/Number.longValue ()J
      // 0c0: lstore 11
      // 0c2: bipush 0
      // 0c3: istore 13
      // 0c5: lload 11
      // 0c7: lconst_0
      // 0c8: lcmp
      // 0c9: ifle 0d0
      // 0cc: bipush 1
      // 0cd: goto 0d1
      // 0d0: bipush 0
      // 0d1: ifeq 0d9
      // 0d4: aload 10
      // 0d6: goto 0df
      // 0d9: aconst_null
      // 0da: goto 0df
      // 0dd: pop
      // 0de: aconst_null
      // 0df: astore 8
      // 0e1: aload 8
      // 0e3: ifnull 0fd
      // 0e6: aload 8
      // 0e8: invokevirtual java/lang/Long.longValue ()J
      // 0eb: ldc2_w 262144000
      // 0ee: lcmp
      // 0ef: ifle 0fd
      // 0f2: new java/lang/IllegalStateException
      // 0f5: dup
      // 0f6: ldc_w "File lagu terlalu besar"
      // 0f9: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0fc: athrow
      // 0fd: aload 0
      // 0fe: astore 9
      // 100: nop
      // 101: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 104: pop
      // 105: aload 9
      // 107: checkcast com/auralys/desktop/StreamCache
      // 10a: astore 10
      // 10c: bipush 0
      // 10d: istore 11
      // 10f: aload 7
      // 111: invokevirtual java/io/File.delete ()Z
      // 114: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxBoolean (Z)Ljava/lang/Boolean;
      // 117: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 11a: astore 10
      // 11c: goto 12f
      // 11f: astore 11
      // 121: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 124: pop
      // 125: aload 11
      // 127: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 12a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 12d: astore 10
      // 12f: bipush 0
      // 130: istore 9
      // 132: nop
      // 133: aload 8
      // 135: ifnull 390
      // 138: new java/io/FileOutputStream
      // 13b: dup
      // 13c: aload 7
      // 13e: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 141: checkcast java/io/Closeable
      // 144: astore 10
      // 146: aconst_null
      // 147: astore 11
      // 149: nop
      // 14a: aload 10
      // 14c: checkcast java/io/FileOutputStream
      // 14f: astore 12
      // 151: bipush 0
      // 152: istore 13
      // 154: lconst_0
      // 155: lstore 14
      // 157: lload 14
      // 159: aload 8
      // 15b: invokevirtual java/lang/Long.longValue ()J
      // 15e: lcmp
      // 15f: ifge 32e
      // 162: lload 14
      // 164: ldc2_w 524288
      // 167: ladd
      // 168: aload 8
      // 16a: invokevirtual java/lang/Long.longValue ()J
      // 16d: invokestatic java/lang/Math.min (JJ)J
      // 170: lconst_1
      // 171: lsub
      // 172: lstore 16
      // 174: getstatic com/auralys/desktop/StreamCache.INSTANCE Lcom/auralys/desktop/StreamCache;
      // 177: aload 1
      // 178: lload 14
      // 17a: lload 16
      // 17c: invokedynamic makeConcatWithConstants (JJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "bytes=\u0001-\u0001" ]
      // 181: invokestatic java/net/http/HttpResponse$BodyHandlers.ofByteArray ()Ljava/net/http/HttpResponse$BodyHandler;
      // 184: dup
      // 185: ldc_w "ofByteArray(...)"
      // 188: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 18b: ldc2_w 45000
      // 18e: aload 22
      // 190: aload 22
      // 192: aload 1
      // 193: putfield com/auralys/desktop/StreamCache$download$1.L$0 Ljava/lang/Object;
      // 196: aload 22
      // 198: aload 2
      // 199: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 19c: putfield com/auralys/desktop/StreamCache$download$1.L$1 Ljava/lang/Object;
      // 19f: aload 22
      // 1a1: aload 3
      // 1a2: putfield com/auralys/desktop/StreamCache$download$1.L$2 Ljava/lang/Object;
      // 1a5: aload 22
      // 1a7: aload 5
      // 1a9: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ac: putfield com/auralys/desktop/StreamCache$download$1.L$3 Ljava/lang/Object;
      // 1af: aload 22
      // 1b1: aload 6
      // 1b3: putfield com/auralys/desktop/StreamCache$download$1.L$4 Ljava/lang/Object;
      // 1b6: aload 22
      // 1b8: aload 7
      // 1ba: putfield com/auralys/desktop/StreamCache$download$1.L$5 Ljava/lang/Object;
      // 1bd: aload 22
      // 1bf: aload 8
      // 1c1: putfield com/auralys/desktop/StreamCache$download$1.L$6 Ljava/lang/Object;
      // 1c4: aload 22
      // 1c6: aload 10
      // 1c8: putfield com/auralys/desktop/StreamCache$download$1.L$7 Ljava/lang/Object;
      // 1cb: aload 22
      // 1cd: aload 12
      // 1cf: putfield com/auralys/desktop/StreamCache$download$1.L$8 Ljava/lang/Object;
      // 1d2: aload 22
      // 1d4: iload 9
      // 1d6: putfield com/auralys/desktop/StreamCache$download$1.I$0 I
      // 1d9: aload 22
      // 1db: lload 14
      // 1dd: putfield com/auralys/desktop/StreamCache$download$1.J$0 J
      // 1e0: aload 22
      // 1e2: lload 16
      // 1e4: putfield com/auralys/desktop/StreamCache$download$1.J$1 J
      // 1e7: aload 22
      // 1e9: bipush 1
      // 1ea: putfield com/auralys/desktop/StreamCache$download$1.label I
      // 1ed: invokespecial com/auralys/desktop/StreamCache.send (Lcom/metrolist/innertubex/extraction/ExtractedStream;Ljava/lang/String;Ljava/net/http/HttpResponse$BodyHandler;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 1f0: dup
      // 1f1: aload 23
      // 1f3: if_acmpne 273
      // 1f6: aload 23
      // 1f8: areturn
      // 1f9: bipush 0
      // 1fa: istore 13
      // 1fc: aload 22
      // 1fe: getfield com/auralys/desktop/StreamCache$download$1.J$1 J
      // 201: lstore 16
      // 203: aload 22
      // 205: getfield com/auralys/desktop/StreamCache$download$1.J$0 J
      // 208: lstore 14
      // 20a: aload 22
      // 20c: getfield com/auralys/desktop/StreamCache$download$1.I$0 I
      // 20f: istore 9
      // 211: aload 22
      // 213: getfield com/auralys/desktop/StreamCache$download$1.L$8 Ljava/lang/Object;
      // 216: checkcast java/io/FileOutputStream
      // 219: astore 12
      // 21b: aconst_null
      // 21c: astore 11
      // 21e: aload 22
      // 220: getfield com/auralys/desktop/StreamCache$download$1.L$7 Ljava/lang/Object;
      // 223: checkcast java/io/Closeable
      // 226: astore 10
      // 228: aload 22
      // 22a: getfield com/auralys/desktop/StreamCache$download$1.L$6 Ljava/lang/Object;
      // 22d: checkcast java/lang/Long
      // 230: astore 8
      // 232: aload 22
      // 234: getfield com/auralys/desktop/StreamCache$download$1.L$5 Ljava/lang/Object;
      // 237: checkcast java/io/File
      // 23a: astore 7
      // 23c: aload 22
      // 23e: getfield com/auralys/desktop/StreamCache$download$1.L$4 Ljava/lang/Object;
      // 241: checkcast java/io/File
      // 244: astore 6
      // 246: aload 22
      // 248: getfield com/auralys/desktop/StreamCache$download$1.L$3 Ljava/lang/Object;
      // 24b: checkcast java/lang/String
      // 24e: astore 5
      // 250: aload 22
      // 252: getfield com/auralys/desktop/StreamCache$download$1.L$2 Ljava/lang/Object;
      // 255: checkcast kotlin/jvm/functions/Function1
      // 258: astore 3
      // 259: aload 22
      // 25b: getfield com/auralys/desktop/StreamCache$download$1.L$1 Ljava/lang/Object;
      // 25e: checkcast java/lang/String
      // 261: astore 2
      // 262: aload 22
      // 264: getfield com/auralys/desktop/StreamCache$download$1.L$0 Ljava/lang/Object;
      // 267: checkcast com/metrolist/innertubex/extraction/ExtractedStream
      // 26a: astore 1
      // 26b: nop
      // 26c: aload 21
      // 26e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 271: aload 21
      // 273: checkcast java/net/http/HttpResponse
      // 276: astore 19
      // 278: aload 19
      // 27a: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 27f: checkcast [B
      // 282: astore 18
      // 284: aload 19
      // 286: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 28b: sipush 200
      // 28e: if_icmpne 2cb
      // 291: lload 14
      // 293: lconst_0
      // 294: lcmp
      // 295: ifne 2b2
      // 298: aload 18
      // 29a: arraylength
      // 29b: i2l
      // 29c: aload 8
      // 29e: dup
      // 29f: ifnonnull 2a7
      // 2a2: pop
      // 2a3: pop2
      // 2a4: goto 2b2
      // 2a7: invokevirtual java/lang/Long.longValue ()J
      // 2aa: lcmp
      // 2ab: ifne 2b2
      // 2ae: bipush 1
      // 2af: goto 2b3
      // 2b2: bipush 0
      // 2b3: ifne 2fb
      // 2b6: bipush 0
      // 2b7: istore 20
      // 2b9: ldc_w "Server tidak mendukung unduhan bertahap"
      // 2bc: astore 20
      // 2be: new java/lang/IllegalStateException
      // 2c1: dup
      // 2c2: aload 20
      // 2c4: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 2c7: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2ca: athrow
      // 2cb: aload 18
      // 2cd: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 2d0: aload 18
      // 2d2: arraylength
      // 2d3: ifne 2da
      // 2d6: bipush 1
      // 2d7: goto 2db
      // 2da: bipush 0
      // 2db: ifne 2e2
      // 2de: bipush 1
      // 2df: goto 2e3
      // 2e2: bipush 0
      // 2e3: ifne 2fb
      // 2e6: bipush 0
      // 2e7: istore 20
      // 2e9: ldc_w "Unduhan terputus"
      // 2ec: astore 20
      // 2ee: new java/lang/IllegalStateException
      // 2f1: dup
      // 2f2: aload 20
      // 2f4: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 2f7: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2fa: athrow
      // 2fb: aload 12
      // 2fd: aload 18
      // 2ff: invokevirtual java/io/FileOutputStream.write ([B)V
      // 302: lload 14
      // 304: aload 18
      // 306: arraylength
      // 307: i2l
      // 308: ladd
      // 309: lstore 14
      // 30b: aload 3
      // 30c: dup
      // 30d: ifnull 32a
      // 310: lload 14
      // 312: l2f
      // 313: aload 8
      // 315: invokevirtual java/lang/Long.longValue ()J
      // 318: l2f
      // 319: fdiv
      // 31a: fconst_1
      // 31b: invokestatic kotlin/ranges/RangesKt.coerceAtMost (FF)F
      // 31e: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxFloat (F)Ljava/lang/Float;
      // 321: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 326: pop
      // 327: goto 157
      // 32a: pop
      // 32b: goto 157
      // 32e: nop
      // 32f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 332: astore 12
      // 334: aload 10
      // 336: aload 11
      // 338: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 33b: goto 353
      // 33e: astore 13
      // 340: aload 13
      // 342: astore 11
      // 344: aload 13
      // 346: athrow
      // 347: astore 13
      // 349: aload 10
      // 34b: aload 11
      // 34d: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 350: aload 13
      // 352: athrow
      // 353: aload 7
      // 355: invokevirtual java/io/File.length ()J
      // 358: aload 8
      // 35a: dup
      // 35b: ifnonnull 363
      // 35e: pop
      // 35f: pop2
      // 360: goto 36e
      // 363: invokevirtual java/lang/Long.longValue ()J
      // 366: lcmp
      // 367: ifne 36e
      // 36a: bipush 1
      // 36b: goto 36f
      // 36e: bipush 0
      // 36f: ifne 476
      // 372: bipush 0
      // 373: istore 11
      // 375: aload 7
      // 377: invokevirtual java/io/File.length ()J
      // 37a: aload 8
      // 37c: invokedynamic makeConcatWithConstants (JLjava/lang/Long;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Unduhan tidak lengkap (\u0001 dari \u0001 byte)" ]
      // 381: astore 11
      // 383: new java/lang/IllegalStateException
      // 386: dup
      // 387: aload 11
      // 389: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 38c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 38f: athrow
      // 390: aload 0
      // 391: aload 1
      // 392: aconst_null
      // 393: aload 7
      // 395: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 398: invokestatic java/net/http/HttpResponse$BodyHandlers.ofFile (Ljava/nio/file/Path;)Ljava/net/http/HttpResponse$BodyHandler;
      // 39b: dup
      // 39c: ldc_w "ofFile(...)"
      // 39f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 3a2: ldc2_w 180000
      // 3a5: aload 22
      // 3a7: aload 22
      // 3a9: aload 1
      // 3aa: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 3ad: putfield com/auralys/desktop/StreamCache$download$1.L$0 Ljava/lang/Object;
      // 3b0: aload 22
      // 3b2: aload 2
      // 3b3: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 3b6: putfield com/auralys/desktop/StreamCache$download$1.L$1 Ljava/lang/Object;
      // 3b9: aload 22
      // 3bb: aload 3
      // 3bc: putfield com/auralys/desktop/StreamCache$download$1.L$2 Ljava/lang/Object;
      // 3bf: aload 22
      // 3c1: aload 5
      // 3c3: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 3c6: putfield com/auralys/desktop/StreamCache$download$1.L$3 Ljava/lang/Object;
      // 3c9: aload 22
      // 3cb: aload 6
      // 3cd: putfield com/auralys/desktop/StreamCache$download$1.L$4 Ljava/lang/Object;
      // 3d0: aload 22
      // 3d2: aload 7
      // 3d4: putfield com/auralys/desktop/StreamCache$download$1.L$5 Ljava/lang/Object;
      // 3d7: aload 22
      // 3d9: aload 8
      // 3db: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 3de: putfield com/auralys/desktop/StreamCache$download$1.L$6 Ljava/lang/Object;
      // 3e1: aload 22
      // 3e3: iload 9
      // 3e5: putfield com/auralys/desktop/StreamCache$download$1.I$0 I
      // 3e8: aload 22
      // 3ea: bipush 2
      // 3eb: putfield com/auralys/desktop/StreamCache$download$1.label I
      // 3ee: invokespecial com/auralys/desktop/StreamCache.send (Lcom/metrolist/innertubex/extraction/ExtractedStream;Ljava/lang/String;Ljava/net/http/HttpResponse$BodyHandler;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 3f1: dup
      // 3f2: aload 23
      // 3f4: if_acmpne 44c
      // 3f7: aload 23
      // 3f9: areturn
      // 3fa: aload 22
      // 3fc: getfield com/auralys/desktop/StreamCache$download$1.I$0 I
      // 3ff: istore 9
      // 401: aload 22
      // 403: getfield com/auralys/desktop/StreamCache$download$1.L$6 Ljava/lang/Object;
      // 406: checkcast java/lang/Long
      // 409: astore 8
      // 40b: aload 22
      // 40d: getfield com/auralys/desktop/StreamCache$download$1.L$5 Ljava/lang/Object;
      // 410: checkcast java/io/File
      // 413: astore 7
      // 415: aload 22
      // 417: getfield com/auralys/desktop/StreamCache$download$1.L$4 Ljava/lang/Object;
      // 41a: checkcast java/io/File
      // 41d: astore 6
      // 41f: aload 22
      // 421: getfield com/auralys/desktop/StreamCache$download$1.L$3 Ljava/lang/Object;
      // 424: checkcast java/lang/String
      // 427: astore 5
      // 429: aload 22
      // 42b: getfield com/auralys/desktop/StreamCache$download$1.L$2 Ljava/lang/Object;
      // 42e: checkcast kotlin/jvm/functions/Function1
      // 431: astore 3
      // 432: aload 22
      // 434: getfield com/auralys/desktop/StreamCache$download$1.L$1 Ljava/lang/Object;
      // 437: checkcast java/lang/String
      // 43a: astore 2
      // 43b: aload 22
      // 43d: getfield com/auralys/desktop/StreamCache$download$1.L$0 Ljava/lang/Object;
      // 440: checkcast com/metrolist/innertubex/extraction/ExtractedStream
      // 443: astore 1
      // 444: nop
      // 445: aload 21
      // 447: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 44a: aload 21
      // 44c: pop
      // 44d: aload 7
      // 44f: invokevirtual java/io/File.length ()J
      // 452: ldc2_w 20000
      // 455: lcmp
      // 456: iflt 45d
      // 459: bipush 1
      // 45a: goto 45e
      // 45d: bipush 0
      // 45e: ifne 476
      // 461: bipush 0
      // 462: istore 11
      // 464: ldc_w "Unduhan kosong"
      // 467: astore 11
      // 469: new java/lang/IllegalStateException
      // 46c: dup
      // 46d: aload 11
      // 46f: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 472: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 475: athrow
      // 476: aload 7
      // 478: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 47b: aload 6
      // 47d: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 480: bipush 1
      // 481: anewarray 879
      // 484: astore 10
      // 486: aload 10
      // 488: bipush 0
      // 489: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING Ljava/nio/file/StandardCopyOption;
      // 48c: aastore
      // 48d: aload 10
      // 48f: invokestatic java/nio/file/Files.move (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
      // 492: pop
      // 493: bipush 1
      // 494: istore 9
      // 496: aload 3
      // 497: dup
      // 498: ifnull 4a8
      // 49b: fconst_1
      // 49c: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxFloat (F)Ljava/lang/Float;
      // 49f: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4a4: pop
      // 4a5: goto 4a9
      // 4a8: pop
      // 4a9: aload 6
      // 4ab: astore 10
      // 4ad: nop
      // 4ae: aload 10
      // 4b0: areturn
      // 4b1: astore 11
      // 4b3: iload 9
      // 4b5: ifne 4e7
      // 4b8: aload 0
      // 4b9: astore 12
      // 4bb: nop
      // 4bc: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 4bf: pop
      // 4c0: aload 12
      // 4c2: astore 13
      // 4c4: bipush 0
      // 4c5: istore 14
      // 4c7: aload 7
      // 4c9: invokevirtual java/io/File.delete ()Z
      // 4cc: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxBoolean (Z)Ljava/lang/Boolean;
      // 4cf: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 4d2: astore 13
      // 4d4: goto 4e7
      // 4d7: astore 14
      // 4d9: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 4dc: pop
      // 4dd: aload 14
      // 4df: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 4e2: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 4e5: astore 13
      // 4e7: aload 11
      // 4e9: athrow
      // 4ea: new java/lang/IllegalStateException
      // 4ed: dup
      // 4ee: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 4f1: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4f4: athrow
   }

   public suspend fun export(cached: File, song: SavedSong): File {
      return BuildersKt.withContext(
         Dispatchers.getIO() as CoroutineContext,
         (
            new Function2<CoroutineScope, Continuation<? super File>, Object>(cached, song, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$cached = `$cached`;
                  this.$song = `$song`;
               }

               public final Object invokeSuspend(Object $result) {
                  val `$this$withContext`: CoroutineScope = this.L$0 as CoroutineScope;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val folder: File = StreamCache.INSTANCE.downloadsDir();
                        if (folder.getUsableSpace() < this.$cached.length() + 20971520L) {
                           throw new IOException("There is not enough space on the disk");
                        } else {
                           val var17: java.lang.CharSequence = StringsKt.take(
                              StringsKt.trim(new Regex("[\\\\/:*?\"<>|]").replace("${this.$song.getArtist()} - ${this.$song.getTitle()}", "_")).toString(), 120
                           );
                           val safe: java.lang.String = (if (StringsKt.isBlank(var17)) "lagu" else var17) as java.lang.String;
                           val var18: File = new File(folder, "$safe.${FilesKt.getExtension(this.$cached)}");
                           val var20: File = new File(folder, "$safe.${FilesKt.getExtension(this.$cached)}.tmp");

                           try {
                              FilesKt.copyTo$default(this.$cached, var20, true, 0, 4, null);
                              Files.move(var20.toPath(), var18.toPath(), StandardCopyOption.REPLACE_EXISTING);
                           } catch (var14: java.lang.Throwable) {
                              try {
                                 val var23: Any = Result.constructor-impl(Boxing.boxBoolean(var20.delete()));
                              } catch (var12: java.lang.Throwable) {
                                 val `$this$invokeSuspend_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var12));
                              }
                           }

                           try {
                              val var22: Any = Result.constructor-impl(Boxing.boxBoolean(var20.delete()));
                           } catch (var13: java.lang.Throwable) {
                              val `$this$invokeSuspend_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var13));
                           }
                        }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(this.$cached, this.$song, `$completion`);
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super File> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2,
         `$completion`
      );
   }

   @JvmStatic
   fun {
      val var10000: HttpClient = HttpClient.newBuilder().followRedirects(Redirect.NORMAL).connectTimeout(Duration.ofSeconds(15L)).build();
      http = var10000;
      val var0: File = new File(System.getProperty("java.io.tmpdir"), "auralys-cache");
      var0.mkdirs();
      dir = var0;
   }
}
