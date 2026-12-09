package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import coil3.ImageLoader
import coil3.Image_nonAndroidKt
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.ImageRequest.Builder
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.MutexKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nCoverTint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoverTint.kt\ncom/auralys/desktop/CoverTints\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,260:1\n1#2:261\n117#3,10:262\n*S KotlinDebug\n*F\n+ 1 CoverTint.kt\ncom/auralys/desktop/CoverTints\n*L\n56#1:262,10\n*E\n"])
public object CoverTints {
   private final val cache: <unrepresentable> = new LinkedHashMap<java.lang.String, Color>() {
      {
         super(96, 0.75F, true);
      }

      @Override
      protected boolean removeEldestEntry(Entry<java.lang.String, Color> eldest) {
         return this.size() > 96;
      }
   }

   private final val rawCache: <unrepresentable> = new LinkedHashMap<java.lang.String, Color>() {
      {
         super(96, 0.75F, true);
      }

      @Override
      protected boolean removeEldestEntry(Entry<java.lang.String, Color> eldest) {
         return this.size() > 96;
      }
   }

   private final val lock: Mutex = MutexKt.Mutex$default(false, 1, null)

   @Synchronized
   public fun peek(url: String): Color? {
      return cache.get(url) as Color;
   }

   @Synchronized
   public fun peekRaw(url: String): Color? {
      return rawCache.get(url) as Color;
   }

   public suspend fun of(url: String): Color? {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/auralys/desktop/CoverTints$of$1
      // 004: ifeq 027
      // 007: aload 2
      // 008: checkcast com/auralys/desktop/CoverTints$of$1
      // 00b: astore 14
      // 00d: aload 14
      // 00f: getfield com/auralys/desktop/CoverTints$of$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 14
      // 01a: dup
      // 01b: getfield com/auralys/desktop/CoverTints$of$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/auralys/desktop/CoverTints$of$1.label I
      // 024: goto 032
      // 027: new com/auralys/desktop/CoverTints$of$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 2
      // 02d: invokespecial com/auralys/desktop/CoverTints$of$1.<init> (Lcom/auralys/desktop/CoverTints;Lkotlin/coroutines/Continuation;)V
      // 030: astore 14
      // 032: aload 14
      // 034: getfield com/auralys/desktop/CoverTints$of$1.result Ljava/lang/Object;
      // 037: astore 13
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 15
      // 03e: aload 14
      // 040: getfield com/auralys/desktop/CoverTints$of$1.label I
      // 043: tableswitch 452 0 2 25 126 273
      // 05c: aload 13
      // 05e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 061: aload 0
      // 062: astore 3
      // 063: aload 3
      // 064: monitorenter
      // 065: nop
      // 066: bipush 0
      // 067: istore 4
      // 069: getstatic com/auralys/desktop/CoverTints.cache Lcom/auralys/desktop/CoverTints$cache$1;
      // 06c: aload 1
      // 06d: invokevirtual com/auralys/desktop/CoverTints$cache$1.containsKey (Ljava/lang/Object;)Z
      // 070: ifeq 081
      // 073: getstatic com/auralys/desktop/CoverTints.cache Lcom/auralys/desktop/CoverTints$cache$1;
      // 076: aload 1
      // 077: invokevirtual com/auralys/desktop/CoverTints$cache$1.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 07a: astore 6
      // 07c: aload 3
      // 07d: monitorexit
      // 07e: aload 6
      // 080: areturn
      // 081: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 084: astore 4
      // 086: aload 3
      // 087: monitorexit
      // 088: goto 092
      // 08b: astore 5
      // 08d: aload 3
      // 08e: monitorexit
      // 08f: aload 5
      // 091: athrow
      // 092: getstatic com/auralys/desktop/CoverTints.lock Lkotlinx/coroutines/sync/Mutex;
      // 095: astore 3
      // 096: aconst_null
      // 097: astore 4
      // 099: bipush 0
      // 09a: istore 5
      // 09c: aload 3
      // 09d: aload 4
      // 09f: aload 14
      // 0a1: aload 14
      // 0a3: aload 1
      // 0a4: putfield com/auralys/desktop/CoverTints$of$1.L$0 Ljava/lang/Object;
      // 0a7: aload 14
      // 0a9: aload 3
      // 0aa: putfield com/auralys/desktop/CoverTints$of$1.L$1 Ljava/lang/Object;
      // 0ad: aload 14
      // 0af: bipush 1
      // 0b0: putfield com/auralys/desktop/CoverTints$of$1.label I
      // 0b3: invokeinterface kotlinx/coroutines/sync/Mutex.lock (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 0b8: dup
      // 0b9: aload 15
      // 0bb: if_acmpne 0e0
      // 0be: aload 15
      // 0c0: areturn
      // 0c1: bipush 0
      // 0c2: istore 5
      // 0c4: aconst_null
      // 0c5: astore 4
      // 0c7: aload 14
      // 0c9: getfield com/auralys/desktop/CoverTints$of$1.L$1 Ljava/lang/Object;
      // 0cc: checkcast kotlinx/coroutines/sync/Mutex
      // 0cf: astore 3
      // 0d0: aload 14
      // 0d2: getfield com/auralys/desktop/CoverTints$of$1.L$0 Ljava/lang/Object;
      // 0d5: checkcast java/lang/String
      // 0d8: astore 1
      // 0d9: aload 13
      // 0db: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0de: aload 13
      // 0e0: pop
      // 0e1: nop
      // 0e2: bipush 0
      // 0e3: istore 6
      // 0e5: getstatic com/auralys/desktop/CoverTints.INSTANCE Lcom/auralys/desktop/CoverTints;
      // 0e8: astore 8
      // 0ea: aload 8
      // 0ec: monitorenter
      // 0ed: nop
      // 0ee: bipush 0
      // 0ef: istore 9
      // 0f1: getstatic com/auralys/desktop/CoverTints.cache Lcom/auralys/desktop/CoverTints$cache$1;
      // 0f4: aload 1
      // 0f5: invokevirtual com/auralys/desktop/CoverTints$cache$1.containsKey (Ljava/lang/Object;)Z
      // 0f8: ifeq 10f
      // 0fb: getstatic com/auralys/desktop/CoverTints.cache Lcom/auralys/desktop/CoverTints$cache$1;
      // 0fe: aload 1
      // 0ff: invokevirtual com/auralys/desktop/CoverTints$cache$1.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 102: checkcast androidx/compose/ui/graphics/Color
      // 105: astore 10
      // 107: aload 8
      // 109: monitorexit
      // 10a: aload 10
      // 10c: goto 1e9
      // 10f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 112: astore 9
      // 114: aload 8
      // 116: monitorexit
      // 117: goto 122
      // 11a: astore 11
      // 11c: aload 8
      // 11e: monitorexit
      // 11f: aload 11
      // 121: athrow
      // 122: invokestatic kotlinx/coroutines/Dispatchers.getDefault ()Lkotlinx/coroutines/CoroutineDispatcher;
      // 125: checkcast kotlin/coroutines/CoroutineContext
      // 128: new com/auralys/desktop/CoverTints$of$3$pair$1
      // 12b: dup
      // 12c: aload 1
      // 12d: aconst_null
      // 12e: invokespecial com/auralys/desktop/CoverTints$of$3$pair$1.<init> (Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
      // 131: checkcast kotlin/jvm/functions/Function2
      // 134: aload 14
      // 136: aload 14
      // 138: aload 1
      // 139: putfield com/auralys/desktop/CoverTints$of$1.L$0 Ljava/lang/Object;
      // 13c: aload 14
      // 13e: aload 3
      // 13f: putfield com/auralys/desktop/CoverTints$of$1.L$1 Ljava/lang/Object;
      // 142: aload 14
      // 144: bipush 2
      // 145: putfield com/auralys/desktop/CoverTints$of$1.label I
      // 148: invokestatic kotlinx/coroutines/BuildersKt.withContext (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 14b: dup
      // 14c: aload 15
      // 14e: if_acmpne 177
      // 151: aload 15
      // 153: areturn
      // 154: bipush 0
      // 155: istore 5
      // 157: bipush 0
      // 158: istore 6
      // 15a: aconst_null
      // 15b: astore 4
      // 15d: aload 14
      // 15f: getfield com/auralys/desktop/CoverTints$of$1.L$1 Ljava/lang/Object;
      // 162: checkcast kotlinx/coroutines/sync/Mutex
      // 165: astore 3
      // 166: aload 14
      // 168: getfield com/auralys/desktop/CoverTints$of$1.L$0 Ljava/lang/Object;
      // 16b: checkcast java/lang/String
      // 16e: astore 1
      // 16f: nop
      // 170: aload 13
      // 172: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 175: aload 13
      // 177: checkcast kotlin/Pair
      // 17a: astore 7
      // 17c: getstatic com/auralys/desktop/CoverTints.INSTANCE Lcom/auralys/desktop/CoverTints;
      // 17f: astore 9
      // 181: aload 9
      // 183: monitorenter
      // 184: nop
      // 185: bipush 0
      // 186: istore 11
      // 188: getstatic com/auralys/desktop/CoverTints.cache Lcom/auralys/desktop/CoverTints$cache$1;
      // 18b: checkcast java/util/Map
      // 18e: aload 1
      // 18f: aload 7
      // 191: dup
      // 192: ifnull 19e
      // 195: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 198: checkcast androidx/compose/ui/graphics/Color
      // 19b: goto 1a0
      // 19e: pop
      // 19f: aconst_null
      // 1a0: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1a5: pop
      // 1a6: getstatic com/auralys/desktop/CoverTints.rawCache Lcom/auralys/desktop/CoverTints$rawCache$1;
      // 1a9: checkcast java/util/Map
      // 1ac: aload 1
      // 1ad: aload 7
      // 1af: dup
      // 1b0: ifnull 1bc
      // 1b3: invokevirtual kotlin/Pair.getSecond ()Ljava/lang/Object;
      // 1b6: checkcast androidx/compose/ui/graphics/Color
      // 1b9: goto 1be
      // 1bc: pop
      // 1bd: aconst_null
      // 1be: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1c3: pop
      // 1c4: nop
      // 1c5: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 1c8: astore 11
      // 1ca: aload 9
      // 1cc: monitorexit
      // 1cd: goto 1d8
      // 1d0: astore 10
      // 1d2: aload 9
      // 1d4: monitorexit
      // 1d5: aload 10
      // 1d7: athrow
      // 1d8: aload 7
      // 1da: dup
      // 1db: ifnull 1e7
      // 1de: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
      // 1e1: checkcast androidx/compose/ui/graphics/Color
      // 1e4: goto 1e9
      // 1e7: pop
      // 1e8: aconst_null
      // 1e9: astore 12
      // 1eb: aload 3
      // 1ec: aload 4
      // 1ee: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 1f3: goto 203
      // 1f6: astore 6
      // 1f8: aload 3
      // 1f9: aload 4
      // 1fb: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 200: aload 6
      // 202: athrow
      // 203: aload 12
      // 205: nop
      // 206: areturn
      // 207: new java/lang/IllegalStateException
      // 20a: dup
      // 20b: ldc "call to 'resume' before 'invoke' with coroutine"
      // 20d: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 210: athrow
   }

   @Synchronized
   public fun seed(url: String, tint: Color?, raw: Color?) {
      cache.put(url, tint);
      rawCache.put(url, raw);
   }

   public suspend fun rawOf(url: String): Color? {
      var `$continuation`: Continuation;
      label20: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.rawOf-6MYuD4A(null, this as Continuation<? super Color>);
            }
         };
      }

      val `$result`: Any = `$continuation`.result;
      val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure(`$result`);
            `$continuation`.L$0 = url;
            `$continuation`.label = 1;
            if (this.of-6MYuD4A(url, `$continuation`) === var5) {
               return var5;
            }
            break;
         case 1:
            url = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return this.peekRaw-ijrfgN4(url);
   }

   private suspend fun compute(url: String): Pair<Color?, Color?>? {
      var `$continuation`: Continuation;
      label39: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return CoverTints.access$compute(this.this$0, null, this as Continuation);
            }
         };
      }

      val `$result`: Any = `$continuation`.result;
      val var13: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var10000: Any;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure(`$result`);
            val var15: PlatformContext = PlatformContext.INSTANCE;
            val var16: ImageLoader = SingletonImageLoader.get(PlatformContext.INSTANCE);
            var10000 = new Builder(var15);
            var var10001: java.lang.String = ComponentsKt.sized(url, 64);
            if (var10001 == null) {
               var10001 = url;
            }

            val var17: ImageRequest = var10000.data(var10001).size(64, 64).build();
            `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(url);
            `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(var15);
            `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(var16);
            `$continuation`.L$3 = SpillingKt.nullOutSpilledVariable(var17);
            `$continuation`.label = 1;
            var10000 = var16.execute(var17, `$continuation`);
            if (var10000 === var13) {
               return var13;
            }
            break;
         }
         case 1: {
            val request: ImageRequest = `$continuation`.L$3 as ImageRequest;
            val loader: ImageLoader = `$continuation`.L$2 as ImageLoader;
            val context: PlatformContext = `$continuation`.L$1 as PlatformContext;
            url = `$continuation`.L$0 as java.lang.String;
            ResultKt.throwOnFailure(`$result`);
            var10000 = `$result`;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var10000 = var10000 as? SuccessResult;
      if ((var10000 as? SuccessResult) == null) {
         return null;
      } else {
         val bitmap: ImageBitmap = SkiaImageAsset_skikoKt.asComposeImageBitmap(Image_nonAndroidKt.toBitmap$default(var10000.getImage(), 0, 0, 3, null));
         val var18: Int = RangesKt.coerceAtMost(bitmap.getWidth(), 64);
         val h: Int = RangesKt.coerceAtMost(bitmap.getHeight(), 64);
         if (var18 >= 2 && h >= 2) {
            val pixels: IntArray = new int[var18 * h];
            ImageBitmap.readPixels$default(bitmap, pixels, 0, 0, var18, h, 0, 0, 96, null);
            return TuplesKt.to(this.dominant-ijrfgN4(pixels), this.raw-ijrfgN4(pixels));
         } else {
            return null;
         }
      }
   }

   public fun dominant(pixels: IntArray): Color? {
      val var10000: Triple = this.bucket(pixels);
      return if (var10000 != null)
         Color.box-impl(
            INSTANCE.clamp-XeAY9LY(
               (var10000.getFirst() as java.lang.Number).doubleValue(),
               (var10000.getSecond() as java.lang.Number).doubleValue(),
               (var10000.getThird() as java.lang.Number).doubleValue()
            )
         )
         else
         null;
   }

   public fun raw(pixels: IntArray): Color? {
      val n: Triple = this.bucket(pixels);
      if (n != null) {
         return Color.box-impl(
            ColorKt.Color$default(
               (float)(n.getFirst() as java.lang.Number).doubleValue(),
               (float)(n.getSecond() as java.lang.Number).doubleValue(),
               (float)(n.getThird() as java.lang.Number).doubleValue(),
               1.0F,
               null,
               16,
               null
            )
         );
      } else {
         var var12: Int = 0;
         var r: Double = 0.0;
         var g: Double = 0.0;
         var b: Double = 0.0;

         for (int p : pixels) {
            if (p ushr 24 >= 128) {
               var12++;
               r += p shr 16 and 255;
               g += p shr 8 and 255;
               b += p and 255;
            }
         }

         return if (var12 == 0)
            null
            else
            Color.box-impl(
               ColorKt.Color$default(
                  (float)(r / (double)var12 / 255.0), (float)(g / (double)var12 / 255.0), (float)(b / (double)var12 / 255.0), 1.0F, null, 16, null
               )
            );
      }
   }

   private fun bucket(pixels: IntArray): Triple<Double, Double, Double>? {
      val weight: DoubleArray = new double[12];
      val sumR: DoubleArray = new double[12];
      val sumG: DoubleArray = new double[12];
      val sumB: DoubleArray = new double[12];

      for (int p : pixels) {
         if (p ushr 24 >= 128) {
            val r: Int = p shr 16 and 255;
            val g: Int = p shr 8 and 255;
            val b: Int = p and 255;
            val hi: Int = Math.max(r, Math.max(g, p and 255));
            val lo: Int = Math.min(r, Math.min(g, p and 255));
            if (hi != 0) {
               val v: Double = hi / 255.0;
               val s: Double = (double)(hi - lo) / hi;
               if (!(v < 0.18) && !((double)(hi - lo) / hi < 0.1)) {
                  val bucket: Int = (int)(this.hueOf(r, g, b, hi, lo) / 30.0) % 12;
                  val wgt: Double = s * (0.35 + 0.65 * v);
                  weight[bucket] += s * (0.35 + 0.65 * v);
                  sumR[bucket] += r * (s * (0.35 + 0.65 * v));
                  sumG[bucket] += g * wgt;
                  sumB[bucket] += b * wgt;
               }
            }
         }
      }

      var var23: Int = 0;

      for (int i = 1; i < 12; i++) {
         if (weight[var24] > weight[var23]) {
            var23 = var24;
         }
      }

      return if (weight[var23] < pixels.length * 0.02)
         null
         else
         new Triple(sumR[var23] / weight[var23] / 255.0, sumG[var23] / weight[var23] / 255.0, sumB[var23] / weight[var23] / 255.0);
   }

   private fun hueOf(r: Int, g: Int, b: Int, hi: Int, lo: Int): Double {
      return if ((if (hi == r) (double)(g - b) / (hi - lo) % 6.0 else (if (hi == g) (double)(b - r) / (hi - lo) + 2.0 else (double)(r - g) / (hi - lo) + 4.0))
               * 60.0
            < 0.0)
         (if (hi == r) (double)(g - b) / (hi - lo) % 6.0 else (if (hi == g) (double)(b - r) / (hi - lo) + 2.0 else (double)(r - g) / (hi - lo) + 4.0)) * 60.0
            + 360.0
         else
         (if (hi == r) (double)(g - b) / (hi - lo) % 6.0 else (if (hi == g) (double)(b - r) / (hi - lo) + 2.0 else (double)(r - g) / (hi - lo) + 4.0)) * 60.0;
   }

   private fun clamp(r: Double, g: Double, b: Double): Color {
      val hi: Double = Math.max(r, Math.max(g, b));
      val lo: Double = Math.min(r, Math.min(g, b));
      var l: Double = (hi + lo) / 2;
      val d: Double = hi - lo;
      val s: Double = if (hi - lo == 0.0) 0.0 else (hi - lo) / (1 - Math.abs((double)2 * l - (double)1));
      var h: Double = if (hi - lo == 0.0)
         0.0
         else
         (if (hi == r) (g - b) / (hi - lo) % 6.0 else (if (hi == g) (b - r) / (hi - lo) + 2.0 else (r - g) / (hi - lo) + 4.0)) * 60.0;
      if ((if (d == 0.0) 0.0 else (if (hi == r) (g - b) / d % 6.0 else (if (hi == g) (b - r) / d + 2.0 else (r - g) / d + 4.0)) * 60.0) < 0.0) {
         h += 360.0;
      }

      l = RangesKt.coerceIn(l, 0.35, 0.55);
      val c: Double = (1 - Math.abs((double)2 * l - (double)1)) * RangesKt.coerceAtMost(s, 0.55);
      val x: Double = c * (1 - Math.abs(h / 60.0 % (double)2 - (double)1));
      val m: Double = l - c / 2;
      var var10000: Triple;
      switch ((int)(h / 60.0)) {
         case 0:
            var10000 = new Triple(c, x, 0.0);
            break;
         case 1:
            var10000 = new Triple(x, c, 0.0);
            break;
         case 2:
            var10000 = new Triple(0.0, c, x);
            break;
         case 3:
            var10000 = new Triple(0.0, x, c);
            break;
         case 4:
            var10000 = new Triple(x, 0.0, c);
            break;
         default:
            var10000 = new Triple(c, 0.0, x);
      }

      return ColorKt.Color$default(
         (float)((var10000.component1() as java.lang.Number).doubleValue() + m),
         (float)((var10000.component2() as java.lang.Number).doubleValue() + m),
         (float)((var10000.component3() as java.lang.Number).doubleValue() + m),
         1.0F,
         null,
         16,
         null
      );
   }
}
