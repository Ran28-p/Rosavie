package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import java.net.URI
import java.net.http.HttpClient
import java.net.http.WebSocket
import java.net.http.WebSocket.Listener
import java.time.Duration
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionStage
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.future.FutureKt
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonElementBuildersKt
import kotlinx.serialization.json.JsonElementKt
import kotlinx.serialization.json.JsonKt
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonObjectBuilder
import kotlinx.serialization.json.JsonPrimitive
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSpotifyWeb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpotifyWeb.kt\ncom/auralys/desktop/SpotifyWeb\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,301:1\n1#2:302\n296#3,2:303\n29#4,3:305\n*S KotlinDebug\n*F\n+ 1 SpotifyWeb.kt\ncom/auralys/desktop/SpotifyWeb\n*L\n210#1:303,2\n222#1:305,3\n*E\n"])
internal object SpotifyWeb {
   private const val DESKTOP_USER_AGENT: String =
      "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"
      private const val TIMEOUT_MS: Long = 100000L
   private const val POLL_MS: Long = 400L
   private const val CALL_TIMEOUT_MS: Long = 15000L
   private final val json: Json = JsonKt.Json$default(null, SpotifyWeb::json$lambda$0, 1, null)
   private final val http: HttpClient
   private const val STATE_JS: String = "(function(){var s=window.__aur;return s?JSON.stringify({stage:s.stage,count:s.count,total:s.total}):null;})()"
   private const val ROWS_JS: String =
      "(function(){var s=window.__aur;if(!s)return null;var a=[];for(var k in s.rows){a.push(s.rows[k]);}a.sort(function(x,y){return x.n-y.n;});return JSON.stringify(a);})()"

   private final val readerScript: String by LazyKt.lazy(SpotifyWeb::readerScript_delegate$lambda$0)
      private final get() {
         return readerScript$delegate.getValue() as java.lang.String;
      }


   private final var live: Process?

   public fun killLive() {
      if (live != null) {
         val p: Process = live;
         var var3: SpotifyWeb = INSTANCE;

         try {
            p.descendants().forEach(SpotifyWeb::killLive$lambda$0$0$1);
            val var9: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var7: java.lang.Throwable) {
            val `$this$killLive_u24lambda_u240_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         var3 = INSTANCE;

         var var10: Any;
         try {
            var10 = Result.constructor-impl(p.destroyForcibly());
         } catch (var6: java.lang.Throwable) {
            var10 = Result.constructor-impl(ResultKt.createFailure(var6));
         }

         Result.box-impl(var10);
      }
   }

   internal fun findBrowser(): File? {
      val roots: java.util.List = CollectionsKt.listOfNotNull(
         new java.lang.String[]{System.getenv("ProgramFiles(x86)"), System.getenv("ProgramFiles"), System.getenv("LOCALAPPDATA")}
      );

      for (java.lang.String rel : CollectionsKt.listOf(
         new java.lang.String[]{
            "Microsoft\\Edge\\Application\\msedge.exe", "Google\\Chrome\\Application\\chrome.exe", "BraveSoftware\\Brave-Browser\\Application\\brave.exe"
         }
      )) {
         for (java.lang.String root : roots) {
            val var8: File = new File(root, rel);
            val var7: File = if (var8.isFile()) var8 else null;
            if (var7 != null) {
               return var7;
            }
         }
      }

      return null;
   }

   public suspend fun read(playlistId: String, onProgress: (Int, Int) -> Unit): SpotifyWebResult {
      return BuildersKt.withContext(
         Dispatchers.getIO() as CoroutineContext,
         (
            new Function2<CoroutineScope, Continuation<? super SpotifyWebResult>, Object>(onProgress, playlistId, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
         ) as Function2,
         `$completion`
      );
   }

   private suspend fun awaitPageSocket(profile: File, process: Process): String {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 3
      // 001: instanceof com/auralys/desktop/SpotifyWeb$awaitPageSocket$1
      // 004: ifeq 027
      // 007: aload 3
      // 008: checkcast com/auralys/desktop/SpotifyWeb$awaitPageSocket$1
      // 00b: astore 21
      // 00d: aload 21
      // 00f: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 21
      // 01a: dup
      // 01b: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.label I
      // 024: goto 032
      // 027: new com/auralys/desktop/SpotifyWeb$awaitPageSocket$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 3
      // 02d: invokespecial com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.<init> (Lcom/auralys/desktop/SpotifyWeb;Lkotlin/coroutines/Continuation;)V
      // 030: astore 21
      // 032: aload 21
      // 034: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.result Ljava/lang/Object;
      // 037: astore 20
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 22
      // 03e: aload 21
      // 040: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.label I
      // 043: tableswitch 768 0 1 21 701
      // 058: aload 20
      // 05a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 05d: new java/io/File
      // 060: dup
      // 061: aload 1
      // 062: ldc "DevToolsActivePort"
      // 064: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 067: astore 4
      // 069: invokestatic java/lang/System.currentTimeMillis ()J
      // 06c: sipush 20000
      // 06f: i2l
      // 070: ladd
      // 071: lstore 5
      // 073: invokestatic java/lang/System.currentTimeMillis ()J
      // 076: lload 5
      // 078: lcmp
      // 079: ifge 338
      // 07c: aload 2
      // 07d: invokevirtual java/lang/Process.isAlive ()Z
      // 080: ifne 08d
      // 083: new com/auralys/desktop/SpotifyWebException
      // 086: dup
      // 087: ldc "browser tersembunyi langsung tertutup"
      // 089: invokespecial com/auralys/desktop/SpotifyWebException.<init> (Ljava/lang/String;)V
      // 08c: athrow
      // 08d: aload 0
      // 08e: astore 8
      // 090: nop
      // 091: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 094: pop
      // 095: aload 8
      // 097: checkcast com/auralys/desktop/SpotifyWeb
      // 09a: astore 9
      // 09c: bipush 0
      // 09d: istore 10
      // 09f: aload 4
      // 0a1: aconst_null
      // 0a2: bipush 1
      // 0a3: aconst_null
      // 0a4: invokestatic kotlin/io/FilesKt.readLines$default (Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/util/List;
      // 0a7: invokestatic kotlin/collections/CollectionsKt.firstOrNull (Ljava/util/List;)Ljava/lang/Object;
      // 0aa: checkcast java/lang/String
      // 0ad: dup
      // 0ae: ifnull 0c7
      // 0b1: checkcast java/lang/CharSequence
      // 0b4: invokestatic kotlin/text/StringsKt.trim (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
      // 0b7: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0ba: dup
      // 0bb: ifnull 0c7
      // 0be: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 0c1: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxInt (I)Ljava/lang/Integer;
      // 0c4: goto 0c9
      // 0c7: pop
      // 0c8: aconst_null
      // 0c9: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0cc: astore 9
      // 0ce: goto 0e1
      // 0d1: astore 10
      // 0d3: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 0d6: pop
      // 0d7: aload 10
      // 0d9: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 0dc: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 0df: astore 9
      // 0e1: aload 9
      // 0e3: astore 8
      // 0e5: aload 8
      // 0e7: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 0ea: ifeq 0f1
      // 0ed: aconst_null
      // 0ee: goto 0f3
      // 0f1: aload 8
      // 0f3: checkcast java/lang/Integer
      // 0f6: astore 7
      // 0f8: aload 7
      // 0fa: ifnull 2c2
      // 0fd: new java/net/URI
      // 100: dup
      // 101: aload 7
      // 103: invokedynamic makeConcatWithConstants (Ljava/lang/Integer;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "http://127.0.0.1:\u0001/json/list" ]
      // 108: invokespecial java/net/URI.<init> (Ljava/lang/String;)V
      // 10b: invokestatic java/net/http/HttpRequest.newBuilder (Ljava/net/URI;)Ljava/net/http/HttpRequest$Builder;
      // 10e: ldc2_w 5
      // 111: invokestatic java/time/Duration.ofSeconds (J)Ljava/time/Duration;
      // 114: invokeinterface java/net/http/HttpRequest$Builder.timeout (Ljava/time/Duration;)Ljava/net/http/HttpRequest$Builder; 2
      // 119: invokeinterface java/net/http/HttpRequest$Builder.GET ()Ljava/net/http/HttpRequest$Builder; 1
      // 11e: invokeinterface java/net/http/HttpRequest$Builder.build ()Ljava/net/http/HttpRequest; 1
      // 123: astore 8
      // 125: aload 0
      // 126: astore 10
      // 128: nop
      // 129: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 12c: pop
      // 12d: aload 10
      // 12f: checkcast com/auralys/desktop/SpotifyWeb
      // 132: astore 11
      // 134: bipush 0
      // 135: istore 12
      // 137: getstatic com/auralys/desktop/SpotifyWeb.http Ljava/net/http/HttpClient;
      // 13a: aload 8
      // 13c: invokestatic java/net/http/HttpResponse$BodyHandlers.ofString ()Ljava/net/http/HttpResponse$BodyHandler;
      // 13f: invokevirtual java/net/http/HttpClient.send (Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
      // 142: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 147: checkcast java/lang/String
      // 14a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 14d: astore 11
      // 14f: goto 162
      // 152: astore 12
      // 154: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 157: pop
      // 158: aload 12
      // 15a: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 15d: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 160: astore 11
      // 162: aload 11
      // 164: astore 10
      // 166: aload 10
      // 168: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 16b: ifeq 172
      // 16e: aconst_null
      // 16f: goto 174
      // 172: aload 10
      // 174: checkcast java/lang/String
      // 177: astore 9
      // 179: aload 9
      // 17b: ifnull 26f
      // 17e: aload 9
      // 180: astore 14
      // 182: bipush 0
      // 183: istore 15
      // 185: getstatic com/auralys/desktop/SpotifyWeb.INSTANCE Lcom/auralys/desktop/SpotifyWeb;
      // 188: astore 16
      // 18a: nop
      // 18b: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 18e: pop
      // 18f: aload 16
      // 191: astore 17
      // 193: bipush 0
      // 194: istore 18
      // 196: getstatic com/auralys/desktop/SpotifyWeb.json Lkotlinx/serialization/json/Json;
      // 199: aload 14
      // 19b: invokevirtual kotlinx/serialization/json/Json.parseToJsonElement (Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
      // 19e: astore 19
      // 1a0: aload 19
      // 1a2: instanceof kotlinx/serialization/json/JsonArray
      // 1a5: ifeq 1b0
      // 1a8: aload 19
      // 1aa: checkcast kotlinx/serialization/json/JsonArray
      // 1ad: goto 1b1
      // 1b0: aconst_null
      // 1b1: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1b4: astore 17
      // 1b6: goto 1c9
      // 1b9: astore 18
      // 1bb: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 1be: pop
      // 1bf: aload 18
      // 1c1: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 1c4: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1c7: astore 17
      // 1c9: aload 17
      // 1cb: astore 16
      // 1cd: aload 16
      // 1cf: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 1d2: ifeq 1d9
      // 1d5: aconst_null
      // 1d6: goto 1db
      // 1d9: aload 16
      // 1db: checkcast kotlinx/serialization/json/JsonArray
      // 1de: nop
      // 1df: nop
      // 1e0: astore 12
      // 1e2: aload 12
      // 1e4: ifnull 26f
      // 1e7: aload 12
      // 1e9: checkcast java/lang/Iterable
      // 1ec: astore 13
      // 1ee: nop
      // 1ef: bipush 0
      // 1f0: istore 14
      // 1f2: aload 13
      // 1f4: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1f9: astore 15
      // 1fb: aload 15
      // 1fd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 202: ifeq 268
      // 205: aload 15
      // 207: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 20c: astore 16
      // 20e: aload 16
      // 210: checkcast kotlinx/serialization/json/JsonElement
      // 213: astore 17
      // 215: bipush 0
      // 216: istore 18
      // 218: aload 17
      // 21a: instanceof kotlinx/serialization/json/JsonObject
      // 21d: ifeq 228
      // 220: aload 17
      // 222: checkcast kotlinx/serialization/json/JsonObject
      // 225: goto 229
      // 228: aconst_null
      // 229: dup
      // 22a: ifnull 239
      // 22d: ldc_w "type"
      // 230: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 233: checkcast kotlinx/serialization/json/JsonElement
      // 236: goto 23b
      // 239: pop
      // 23a: aconst_null
      // 23b: astore 19
      // 23d: aload 19
      // 23f: instanceof kotlinx/serialization/json/JsonPrimitive
      // 242: ifeq 24d
      // 245: aload 19
      // 247: checkcast kotlinx/serialization/json/JsonPrimitive
      // 24a: goto 24e
      // 24d: aconst_null
      // 24e: dup
      // 24f: ifnull 258
      // 252: invokestatic kotlinx/serialization/json/JsonElementKt.getContentOrNull (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
      // 255: goto 25a
      // 258: pop
      // 259: aconst_null
      // 25a: ldc_w "page"
      // 25d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 260: ifeq 1fb
      // 263: aload 16
      // 265: goto 269
      // 268: aconst_null
      // 269: checkcast kotlinx/serialization/json/JsonElement
      // 26c: goto 270
      // 26f: aconst_null
      // 270: astore 11
      // 272: aload 11
      // 274: instanceof kotlinx/serialization/json/JsonObject
      // 277: ifeq 282
      // 27a: aload 11
      // 27c: checkcast kotlinx/serialization/json/JsonObject
      // 27f: goto 283
      // 282: aconst_null
      // 283: astore 10
      // 285: aload 10
      // 287: dup
      // 288: ifnull 297
      // 28b: ldc_w "webSocketDebuggerUrl"
      // 28e: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 291: checkcast kotlinx/serialization/json/JsonElement
      // 294: goto 299
      // 297: pop
      // 298: aconst_null
      // 299: astore 13
      // 29b: aload 13
      // 29d: instanceof kotlinx/serialization/json/JsonPrimitive
      // 2a0: ifeq 2ab
      // 2a3: aload 13
      // 2a5: checkcast kotlinx/serialization/json/JsonPrimitive
      // 2a8: goto 2ac
      // 2ab: aconst_null
      // 2ac: dup
      // 2ad: ifnull 2b6
      // 2b0: invokestatic kotlinx/serialization/json/JsonElementKt.getContentOrNull (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
      // 2b3: goto 2b8
      // 2b6: pop
      // 2b7: aconst_null
      // 2b8: astore 11
      // 2ba: aload 11
      // 2bc: ifnull 2c2
      // 2bf: aload 11
      // 2c1: areturn
      // 2c2: ldc2_w 150
      // 2c5: aload 21
      // 2c7: aload 21
      // 2c9: aload 1
      // 2ca: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 2cd: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$0 Ljava/lang/Object;
      // 2d0: aload 21
      // 2d2: aload 2
      // 2d3: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$1 Ljava/lang/Object;
      // 2d6: aload 21
      // 2d8: aload 4
      // 2da: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$2 Ljava/lang/Object;
      // 2dd: aload 21
      // 2df: aload 7
      // 2e1: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 2e4: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$3 Ljava/lang/Object;
      // 2e7: aload 21
      // 2e9: lload 5
      // 2eb: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.J$0 J
      // 2ee: aload 21
      // 2f0: bipush 1
      // 2f1: putfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.label I
      // 2f4: invokestatic kotlinx/coroutines/DelayKt.delay (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 2f7: dup
      // 2f8: aload 22
      // 2fa: if_acmpne 334
      // 2fd: aload 22
      // 2ff: areturn
      // 300: aload 21
      // 302: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.J$0 J
      // 305: lstore 5
      // 307: aload 21
      // 309: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$3 Ljava/lang/Object;
      // 30c: checkcast java/lang/Integer
      // 30f: astore 7
      // 311: aload 21
      // 313: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$2 Ljava/lang/Object;
      // 316: checkcast java/io/File
      // 319: astore 4
      // 31b: aload 21
      // 31d: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$1 Ljava/lang/Object;
      // 320: checkcast java/lang/Process
      // 323: astore 2
      // 324: aload 21
      // 326: getfield com/auralys/desktop/SpotifyWeb$awaitPageSocket$1.L$0 Ljava/lang/Object;
      // 329: checkcast java/io/File
      // 32c: astore 1
      // 32d: aload 20
      // 32f: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 332: aload 20
      // 334: pop
      // 335: goto 073
      // 338: new com/auralys/desktop/SpotifyWebException
      // 33b: dup
      // 33c: ldc_w "browser tersembunyi tidak mau menyala"
      // 33f: invokespecial com/auralys/desktop/SpotifyWebException.<init> (Ljava/lang/String;)V
      // 342: athrow
      // 343: new java/lang/IllegalStateException
      // 346: dup
      // 347: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 34a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 34d: athrow
   }

   private suspend fun com.auralys.desktop.SpotifyWeb.Cdp.eval(js: String): String? {
      var `$continuation`: Continuation;
      label72: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label72;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return SpotifyWeb.access$eval(this.this$0, null, null, this as Continuation);
            }
         };
      }

      var var24: SpotifyWeb.Cdp;
      label66: {
         val `$result`: Any = `$continuation`.result;
         val var17: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var5: SpotifyWeb.Cdp = `$this$eval`;

               try {
                  val `builder$iv`: JsonObjectBuilder = new JsonObjectBuilder();
                  JsonElementBuildersKt.put(`builder$iv`, "expression", js);
                  JsonElementBuildersKt.put(`builder$iv`, "returnByValue", Boxing.boxBoolean(true));
                  val var10002: JsonObject = `builder$iv`.build();
                  `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(`$this$eval`);
                  `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(js);
                  `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(var5);
                  `$continuation`.label = 1;
                  var10000 = var5.call("Runtime.evaluate", var10002, `$continuation`);
               } catch (var19: java.lang.Throwable) {
                  var24 = (SpotifyWeb.Cdp)Result.constructor-impl(ResultKt.createFailure(var19));
                  break label66;
               }

               if (var10000 === var17) {
                  return var17;
               }
               break;
            case 1:
               var24 = `$continuation`.L$2 as SpotifyWeb.Cdp;
               js = `$continuation`.L$1 as java.lang.String;
               `$this$eval` = `$continuation`.L$0 as SpotifyWeb.Cdp;

               try {
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = `$result`;
                  break;
               } catch (var20: java.lang.Throwable) {
                  var24 = (SpotifyWeb.Cdp)Result.constructor-impl(ResultKt.createFailure(var20));
                  break label66;
               }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            var24 = (SpotifyWeb.Cdp)Result.constructor-impl(var10000 as JsonObject);
         } catch (var18: java.lang.Throwable) {
            var24 = (SpotifyWeb.Cdp)Result.constructor-impl(ResultKt.createFailure(var18));
         }
      }

      val var27: JsonObject = (if (Result.isFailure-impl(var24)) null else var24) as JsonObject;
      if (var27 == null) {
         return null;
      } else {
         val var26: Any = var27.get("result");
         val var23: JsonElement = if ((var26 as? JsonObject) != null) (var26 as? JsonObject).get("value") as JsonElement else null;
         return if ((var23 as? JsonPrimitive) != null) JsonElementKt.getContentOrNull(var23 as? JsonPrimitive) else null;
      }
   }

   @JvmStatic
   fun JsonBuilder.`json$lambda$0`(): Unit {
      `$this$Json`.setIgnoreUnknownKeys(true);
      `$this$Json`.setLenient(true);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `killLive$lambda$0$0$0`(it: ProcessHandle): Unit {
      it.destroyForcibly();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `killLive$lambda$0$0$1`(`$tmp0`: Function1, p0: Any) {
      `$tmp0`.invoke(p0);
   }

   @JvmStatic
   fun {
      val var10000: HttpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
      http = var10000;
   }

   @SourceDebugExtension(["SMAP\nSpotifyWeb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpotifyWeb.kt\ncom/auralys/desktop/SpotifyWeb$Cdp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,301:1\n1#2:302\n2199#3,2:303\n29#4,3:305\n*S KotlinDebug\n*F\n+ 1 SpotifyWeb.kt\ncom/auralys/desktop/SpotifyWeb$Cdp\n*L\n276#1:303,2\n285#1:305,3\n*E\n"])
   private class Cdp(url: String) : AutoCloseable {
      private final val nextId: AtomicInteger = new AtomicInteger(1)
      private final val pending: ConcurrentHashMap<Int, CompletableFuture<JsonObject>> = new ConcurrentHashMap()
      private final val text: StringBuilder = new StringBuilder()
      private final var failure: Throwable?
      private final val socket: WebSocket

      init {
         val var10001: Any = HttpClient.newHttpClient().newWebSocketBuilder().buildAsync(new URI(url), new Listener(this) {
            {
               this.this$0 = `$receiver`;
            }

            @Override
            public CompletionStage<?> onText(WebSocket webSocket, java.lang.CharSequence data, boolean last) {
               SpotifyWeb.Cdp.access$getText$p(this.this$0).append(data);
               if (last) {
                  val var10000: java.lang.String = SpotifyWeb.Cdp.access$getText$p(this.this$0).toString();
                  SpotifyWeb.Cdp.access$getText$p(this.this$0).setLength(0);
                  SpotifyWeb.Cdp.access$handle(this.this$0, var10000);
               }

               webSocket.request(1L);
               return null;
            }

            @Override
            public void onError(WebSocket webSocket, java.lang.Throwable error) {
               SpotifyWeb.Cdp.access$fail(this.this$0, error);
            }

            @Override
            public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, java.lang.String reason) {
               SpotifyWeb.Cdp.access$fail(this.this$0, new IllegalStateException("closed"));
               return null;
            }
         }).get(10L, TimeUnit.SECONDS);
         this.socket = var10001 as WebSocket;
      }

      private fun handle(message: String) {
         val future: SpotifyWeb.Cdp = this;

         var `$this$handle_u24lambda_u240`: SpotifyWeb.Cdp;
         try {
            `$this$handle_u24lambda_u240` = future;
            val var7: JsonElement = SpotifyWeb.access$getJson$p().parseToJsonElement(message);
            `$this$handle_u24lambda_u240` = (SpotifyWeb.Cdp)Result.constructor-impl(var7 as? JsonObject);
         } catch (var8: java.lang.Throwable) {
            `$this$handle_u24lambda_u240` = (SpotifyWeb.Cdp)Result.constructor-impl(ResultKt.createFailure(var8));
         }

         val var10000: JsonObject = (if (Result.isFailure-impl(`$this$handle_u24lambda_u240`)) null else `$this$handle_u24lambda_u240`) as JsonObject;
         if (var10000 != null) {
            `$this$handle_u24lambda_u240` = (SpotifyWeb.Cdp)var10000.get("id");
            val var13: JsonPrimitive = `$this$handle_u24lambda_u240` as? JsonPrimitive;
            if ((`$this$handle_u24lambda_u240` as? JsonPrimitive) != null) {
               val var14: Int = JsonElementKt.getIntOrNull(var13);
               if (var14 != null) {
                  val var15: CompletableFuture = this.pending.remove(var14);
                  if (var15 == null) {
                     return;
                  }

                  if (var10000.get("error") != null) {
                     var15.completeExceptionally(new SpotifyWebException("perintah browser ditolak"));
                  } else {
                     val var12: Any = var10000.get("result");
                     var var10001: JsonObject = var12 as? JsonObject;
                     if ((var12 as? JsonObject) == null) {
                        var10001 = new JsonObject(MapsKt.emptyMap());
                     }

                     var15.complete(var10001);
                  }

                  return;
               }
            }
         }
      }

      private fun fail(error: Throwable) {
         this.failure = error;

         val `$this$forEach$iv`: java.lang.Iterable;
         for (Object element$iv : $this$forEach$iv) {
            (`element$iv` as CompletableFuture).completeExceptionally(error);
         }

         this.pending.clear();
      }

      public suspend fun call(method: String, params: JsonObject = ...): JsonObject {
         var `$continuation`: Continuation;
         label31: {
            if (`$completion` is <unrepresentable>) {
               `$continuation` = `$completion` as <unrepresentable>;
               if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                  `$continuation`.label -= Integer.MIN_VALUE;
                  break label31;
               }
            }

            `$continuation` = new ContinuationImpl(this, `$completion`) {
               Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               int I$0;
               int label;

               {
                  super(`$completion`);
                  this.this$0 = `this$0`;
               }

               @Nullable
               public final Object invokeSuspend(@NotNull Object $result) {
                  this.result = `$result`;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.call(null, null, this as Continuation<? super JsonObject>);
               }
            };
         }

         var var10000: Any;
         label26: {
            val `$result`: Any = `$continuation`.result;
            val var13: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var16: Int;
            var var17: CompletableFuture;
            var var18: java.lang.String;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  if (this.failure != null) {
                     throw this.failure;
                  }

                  var16 = this.nextId.getAndIncrement();
                  var17 = new CompletableFuture();
                  this.pending.put(Boxing.boxInt(var16), var17);
                  val `builder$iv`: JsonObjectBuilder = new JsonObjectBuilder();
                  JsonElementBuildersKt.put(`builder$iv`, "id", Boxing.boxInt(var16));
                  JsonElementBuildersKt.put(`builder$iv`, "method", method);
                  `builder$iv`.put("params", params as JsonElement);
                  var18 = `builder$iv`.build().toString();
                  var10000 = this.socket.sendText(var18, true);
                  var10000 = var10000 as CompletionStage;
                  `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(method);
                  `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(params);
                  `$continuation`.L$2 = var17;
                  `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var18);
                  `$continuation`.I$0 = var16;
                  `$continuation`.label = 1;
                  if (FutureKt.await((CompletionStage)var10000, `$continuation`) === var13) {
                     return var13;
                  }
                  break;
               case 1:
                  var16 = `$continuation`.I$0;
                  var18 = `$continuation`.L$3 as java.lang.String;
                  var17 = `$continuation`.L$2 as CompletableFuture;
                  params = `$continuation`.L$1 as JsonObject;
                  method = `$continuation`.L$0 as java.lang.String;
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 2:
                  var16 = `$continuation`.I$0;
                  var18 = `$continuation`.L$3 as java.lang.String;
                  var17 = `$continuation`.L$2 as CompletableFuture;
                  params = `$continuation`.L$1 as JsonObject;
                  method = `$continuation`.L$0 as java.lang.String;
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = `$result`;
                  break label26;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            val var10002: Function2 = (new Function2<CoroutineScope, Continuation<? super JsonObject>, Object>(var17, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$future = `$future`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var10000: Any;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = this.$future;
                        val var10001: Continuation = this as Continuation;
                        this.label = 1;
                        var10000 = FutureKt.await((CompletionStage)var10000, var10001);
                        if (var10000 === var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = `$result`;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$future, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super JsonObject> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2;
            `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(method);
            `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(params);
            `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(var17);
            `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var18);
            `$continuation`.I$0 = var16;
            `$continuation`.label = 2;
            var10000 = ErrorsKt.withLimit(15000L, "browser tersembunyi tidak menjawab", var10002, `$continuation`);
            if (var10000 === var13) {
               return var13;
            }
         }

         return var10000;
      }

      public override fun close() {
         val var1: SpotifyWeb.Cdp = this;

         try {
            val var6: Any = Result.constructor-impl(var1.socket.sendClose(1000, "").get(2L, TimeUnit.SECONDS));
         } catch (var4: java.lang.Throwable) {
            val `$this$close_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }

         this.socket.abort();
      }
   }
}
