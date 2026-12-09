package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.CanvasKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapKt
import androidx.compose.ui.graphics.SkiaBackedCanvas_skikoKt
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnitKt
import com.auralys.desktop.SkinKt
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.FilterMipmap
import org.jetbrains.skia.FilterMode
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageFilter
import org.jetbrains.skia.MipmapMode
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Rect
import org.jetbrains.skia.SamplingMode

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPosterCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterCanvas.kt\ncom/auralys/desktop/poster/PosterPainter\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,427:1\n57#2:428\n61#2:431\n60#3:429\n70#3:432\n53#3,3:450\n53#3,3:505\n53#3,3:542\n53#3,3:547\n23#4:430\n23#4:433\n1801#5,10:434\n2199#5:444\n2200#5:446\n1811#5:447\n1745#5:472\n1820#5,3:473\n1#6:445\n1#6:448\n33#7:449\n33#7:504\n33#7:541\n33#7:546\n536#8,9:453\n545#8,8:480\n536#8,9:508\n545#8,8:532\n172#9:462\n249#9,9:463\n259#9,4:476\n249#9,14:488\n233#9:502\n233#9:503\n172#9:517\n249#9,14:518\n233#9:540\n233#9:545\n*S KotlinDebug\n*F\n+ 1 PosterCanvas.kt\ncom/auralys/desktop/poster/PosterPainter\n*L\n146#1:428\n147#1:431\n146#1:429\n147#1:432\n221#1:450,3\n323#1:505,3\n356#1:542,3\n380#1:547,3\n146#1:430\n147#1:433\n162#1:434,10\n162#1:444\n162#1:446\n162#1:447\n238#1:472\n238#1:473,3\n162#1:445\n221#1:449\n323#1:504\n356#1:541\n380#1:546\n221#1:453,9\n221#1:480,8\n323#1:508,9\n323#1:532,8\n223#1:462\n223#1:463,9\n223#1:476,4\n263#1:488,14\n291#1:502\n306#1:503\n324#1:517\n324#1:518,14\n347#1:540\n358#1:545\n*E\n"])
internal class PosterPainter(measurer: TextMeasurer, export: Boolean) : AutoCloseable {
   private final val measurer: TextMeasurer
   private final val export: Boolean
   private final val cards: CardPainter
   private final val stickerCache: StickerImageCache
   private final val wordStyle: TextStyle
   private final var baseKey: com.auralys.desktop.poster.PosterPainter.BaseKey?
   private final var base: ImageBitmap?
   private final var backdrop: ImageBitmap?
   private final var backdropFrost: Float
   private final var scene: ImageBitmap?
   private final var meanOf: Photo?
   private final var mean: Color?

   public final var baseBuilds: Int
      private set

   private final val logo: ImageBitmap?
      private final get() {
         return Companion.getLogoBitmap();
      }


   init {
      this.measurer = measurer;
      this.export = export;
      this.cards = new CardPainter(this.measurer);
      this.stickerCache = new StickerImageCache();
      this.wordStyle = new TextStyle(
         0L,
         TextUnitKt.getSp(44),
         FontWeight.Companion.getExtraBold(),
         null,
         null,
         SkinKt.getJakarta(),
         null,
         TextUnitKt.getSp(-0.2),
         null,
         null,
         null,
         0L,
         null,
         null,
         null,
         0,
         0,
         0L,
         null,
         null,
         null,
         0,
         0,
         null,
         16777049,
         null
      );
      this.backdropFrost = -1.0F;
   }

   public fun draw(scope: DrawScope, state: PosterState, assets: PosterAssets?, showHandles: Boolean, level: Int, letterbox: Color?) {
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
      // 000: aload 1
      // 001: ldc "scope"
      // 003: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 006: aload 2
      // 007: ldc "state"
      // 009: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 00c: aload 1
      // 00d: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getSize-NH-jbRc ()J 1
      // 012: lstore 8
      // 014: bipush 0
      // 015: istore 10
      // 017: lload 8
      // 019: lstore 11
      // 01b: bipush 0
      // 01c: istore 13
      // 01e: lload 11
      // 020: bipush 32
      // 022: lshr
      // 023: l2i
      // 024: istore 14
      // 026: bipush 0
      // 027: istore 15
      // 029: iload 14
      // 02b: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 02e: nop
      // 02f: nop
      // 030: fstore 7
      // 032: aload 1
      // 033: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getSize-NH-jbRc ()J 1
      // 038: lstore 9
      // 03a: bipush 0
      // 03b: istore 11
      // 03d: lload 9
      // 03f: lstore 12
      // 041: bipush 0
      // 042: istore 14
      // 044: lload 12
      // 046: ldc2_w 4294967295
      // 049: land
      // 04a: l2i
      // 04b: istore 15
      // 04d: bipush 0
      // 04e: istore 16
      // 050: iload 15
      // 052: invokestatic java/lang/Float.intBitsToFloat (I)F
      // 055: nop
      // 056: nop
      // 057: fstore 8
      // 059: fload 7
      // 05b: fconst_2
      // 05c: fcmpg
      // 05d: iflt 067
      // 060: fload 8
      // 062: fconst_2
      // 063: fcmpg
      // 064: ifge 068
      // 067: return
      // 068: aload 6
      // 06a: ifnull 07f
      // 06d: aload 1
      // 06e: aload 6
      // 070: invokevirtual androidx/compose/ui/graphics/Color.unbox-impl ()J
      // 073: lconst_0
      // 074: lconst_0
      // 075: fconst_0
      // 076: aconst_null
      // 077: aconst_null
      // 078: bipush 0
      // 079: bipush 126
      // 07b: aconst_null
      // 07c: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRect-n-J9OG0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 07f: bipush 1
      // 080: fload 7
      // 082: sipush 1080
      // 085: i2f
      // 086: fdiv
      // 087: fload 8
      // 089: sipush 1920
      // 08c: i2f
      // 08d: fdiv
      // 08e: invokestatic java/lang/Math.min (FF)F
      // 091: sipush 1080
      // 094: i2f
      // 095: fmul
      // 096: invokestatic kotlin/math/MathKt.roundToInt (F)I
      // 099: invokestatic java/lang/Math.max (II)I
      // 09c: istore 9
      // 09e: iload 9
      // 0a0: i2f
      // 0a1: ldc 1080.0
      // 0a3: fdiv
      // 0a4: fstore 10
      // 0a6: bipush 1
      // 0a7: sipush 1920
      // 0aa: i2f
      // 0ab: fload 10
      // 0ad: fmul
      // 0ae: invokestatic kotlin/math/MathKt.roundToInt (F)I
      // 0b1: invokestatic java/lang/Math.max (II)I
      // 0b4: istore 11
      // 0b6: fload 7
      // 0b8: iload 9
      // 0ba: i2f
      // 0bb: fsub
      // 0bc: fconst_2
      // 0bd: fdiv
      // 0be: invokestatic kotlin/math/MathKt.roundToInt (F)I
      // 0c1: i2f
      // 0c2: fstore 12
      // 0c4: fload 8
      // 0c6: iload 11
      // 0c8: i2f
      // 0c9: fsub
      // 0ca: fconst_2
      // 0cb: fdiv
      // 0cc: invokestatic kotlin/math/MathKt.roundToInt (F)I
      // 0cf: i2f
      // 0d0: fstore 13
      // 0d2: aload 2
      // 0d3: invokevirtual com/auralys/desktop/poster/PosterState.getSongs ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
      // 0d6: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.toList ()Ljava/util/List;
      // 0d9: astore 14
      // 0db: aload 2
      // 0dc: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
      // 0df: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.toList ()Ljava/util/List;
      // 0e2: astore 15
      // 0e4: aload 2
      // 0e5: invokevirtual com/auralys/desktop/poster/PosterState.getSelected ()I
      // 0e8: istore 16
      // 0ea: aload 14
      // 0ec: checkcast java/lang/Iterable
      // 0ef: astore 18
      // 0f1: bipush 0
      // 0f2: istore 19
      // 0f4: aload 18
      // 0f6: astore 20
      // 0f8: new java/util/ArrayList
      // 0fb: dup
      // 0fc: invokespecial java/util/ArrayList.<init> ()V
      // 0ff: checkcast java/util/Collection
      // 102: astore 21
      // 104: bipush 0
      // 105: istore 22
      // 107: aload 20
      // 109: astore 23
      // 10b: bipush 0
      // 10c: istore 24
      // 10e: aload 23
      // 110: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 115: astore 25
      // 117: aload 25
      // 119: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 11e: ifeq 165
      // 121: aload 25
      // 123: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 128: astore 26
      // 12a: aload 26
      // 12c: astore 27
      // 12e: bipush 0
      // 12f: istore 28
      // 131: aload 27
      // 133: checkcast com/auralys/desktop/poster/PosterSong
      // 136: astore 29
      // 138: bipush 0
      // 139: istore 30
      // 13b: aload 2
      // 13c: invokevirtual com/auralys/desktop/poster/PosterState.getTints ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
      // 13f: aload 29
      // 141: invokevirtual com/auralys/desktop/poster/PosterSong.getId ()Ljava/lang/String;
      // 144: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 147: checkcast androidx/compose/ui/graphics/Color
      // 14a: dup
      // 14b: ifnull 160
      // 14e: astore 31
      // 150: bipush 0
      // 151: istore 32
      // 153: aload 21
      // 155: aload 31
      // 157: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 15c: pop
      // 15d: goto 161
      // 160: pop
      // 161: nop
      // 162: goto 117
      // 165: nop
      // 166: aload 21
      // 168: checkcast java/util/List
      // 16b: nop
      // 16c: astore 17
      // 16e: aload 2
      // 16f: invokevirtual com/auralys/desktop/poster/PosterState.getGrade ()Lcom/auralys/desktop/poster/PosterGrade;
      // 172: astore 18
      // 174: aload 2
      // 175: invokevirtual com/auralys/desktop/poster/PosterState.getFxBloom ()F
      // 178: fstore 19
      // 17a: aload 2
      // 17b: invokevirtual com/auralys/desktop/poster/PosterState.getFxLeak ()F
      // 17e: fstore 20
      // 180: aload 2
      // 181: invokevirtual com/auralys/desktop/poster/PosterState.getFxStreak ()F
      // 184: fstore 21
      // 186: aload 2
      // 187: invokevirtual com/auralys/desktop/poster/PosterState.getFxSparkle ()F
      // 18a: fstore 22
      // 18c: aload 2
      // 18d: invokevirtual com/auralys/desktop/poster/PosterState.getFxGrain ()F
      // 190: fstore 23
      // 192: aload 2
      // 193: invokevirtual com/auralys/desktop/poster/PosterState.getFxRim ()F
      // 196: fstore 24
      // 198: aload 2
      // 199: invokevirtual com/auralys/desktop/poster/PosterState.getStickers ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
      // 19c: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.toList ()Ljava/util/List;
      // 19f: astore 25
      // 1a1: aload 2
      // 1a2: invokevirtual com/auralys/desktop/poster/PosterState.getSelectedSticker ()I
      // 1a5: istore 26
      // 1a7: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 1aa: aload 2
      // 1ab: invokevirtual com/auralys/desktop/poster/PosterState.getCardPerspective ()F
      // 1ae: invokevirtual com/auralys/desktop/poster/PosterGeometry.cameraFor (F)F
      // 1b1: fstore 27
      // 1b3: aload 2
      // 1b4: invokevirtual com/auralys/desktop/poster/PosterState.getCardFrost ()F
      // 1b7: fstore 28
      // 1b9: new com/auralys/desktop/poster/CardStyle
      // 1bc: dup
      // 1bd: fload 27
      // 1bf: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 1c2: aload 2
      // 1c3: invokevirtual com/auralys/desktop/poster/PosterState.getCardCorner ()F
      // 1c6: invokevirtual com/auralys/desktop/poster/PosterGeometry.cornerFor (F)F
      // 1c9: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 1cc: aload 2
      // 1cd: invokevirtual com/auralys/desktop/poster/PosterState.getCardThickness ()F
      // 1d0: invokevirtual com/auralys/desktop/poster/PosterGeometry.thicknessFor (F)F
      // 1d3: aload 2
      // 1d4: invokevirtual com/auralys/desktop/poster/PosterState.getCardOpacity ()F
      // 1d7: aload 2
      // 1d8: invokevirtual com/auralys/desktop/poster/PosterState.getCardFrost ()F
      // 1db: aload 2
      // 1dc: invokevirtual com/auralys/desktop/poster/PosterState.getCardGloss ()F
      // 1df: aload 2
      // 1e0: invokevirtual com/auralys/desktop/poster/PosterState.getCardDof ()F
      // 1e3: aload 2
      // 1e4: invokevirtual com/auralys/desktop/poster/PosterState.getShadowStrength ()F
      // 1e7: aload 2
      // 1e8: invokevirtual com/auralys/desktop/poster/PosterState.getShadowBlur ()F
      // 1eb: aload 2
      // 1ec: invokevirtual com/auralys/desktop/poster/PosterState.getShadowDistance ()F
      // 1ef: aload 2
      // 1f0: invokevirtual com/auralys/desktop/poster/PosterState.getShadowAngle ()F
      // 1f3: aload 2
      // 1f4: invokevirtual com/auralys/desktop/poster/PosterState.getShadowTone ()Lcom/auralys/desktop/poster/ShadowTone;
      // 1f7: fload 24
      // 1f9: iload 5
      // 1fb: invokespecial com/auralys/desktop/poster/CardStyle.<init> (FFFFFFFFFFFLcom/auralys/desktop/poster/ShadowTone;FI)V
      // 1fe: astore 29
      // 200: aload 3
      // 201: dup
      // 202: ifnull 20b
      // 205: invokevirtual com/auralys/desktop/poster/PosterAssets.getPhotoImage ()Lorg/jetbrains/skia/Image;
      // 208: goto 20d
      // 20b: pop
      // 20c: aconst_null
      // 20d: astore 30
      // 20f: aload 3
      // 210: dup
      // 211: ifnull 24c
      // 214: invokevirtual com/auralys/desktop/poster/PosterAssets.getPoster ()Lcom/auralys/desktop/poster/PosterPhoto;
      // 217: dup
      // 218: ifnull 24c
      // 21b: invokevirtual com/auralys/desktop/poster/PosterPhoto.getPhoto ()Lcom/auralys/desktop/poster/Photo;
      // 21e: dup
      // 21f: ifnull 24c
      // 222: astore 35
      // 224: bipush 0
      // 225: istore 36
      // 227: aload 0
      // 228: getfield com/auralys/desktop/poster/PosterPainter.meanOf Lcom/auralys/desktop/poster/Photo;
      // 22b: aload 35
      // 22d: if_acmpeq 245
      // 230: aload 0
      // 231: aload 35
      // 233: putfield com/auralys/desktop/poster/PosterPainter.meanOf Lcom/auralys/desktop/poster/Photo;
      // 236: aload 0
      // 237: getstatic com/auralys/desktop/poster/PosterFx.INSTANCE Lcom/auralys/desktop/poster/PosterFx;
      // 23a: aload 35
      // 23c: invokevirtual com/auralys/desktop/poster/PosterFx.meanColor-vNxB06k (Lcom/auralys/desktop/poster/Photo;)J
      // 23f: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
      // 242: putfield com/auralys/desktop/poster/PosterPainter.mean Landroidx/compose/ui/graphics/Color;
      // 245: aload 0
      // 246: getfield com/auralys/desktop/poster/PosterPainter.mean Landroidx/compose/ui/graphics/Color;
      // 249: goto 24e
      // 24c: pop
      // 24d: aconst_null
      // 24e: astore 31
      // 250: getstatic com/auralys/desktop/poster/PosterFx.INSTANCE Lcom/auralys/desktop/poster/PosterFx;
      // 253: aload 2
      // 254: invokevirtual com/auralys/desktop/poster/PosterState.getGlowTint-QN2ZGVo ()Landroidx/compose/ui/graphics/Color;
      // 257: aload 17
      // 259: aload 31
      // 25b: invokevirtual com/auralys/desktop/poster/PosterFx.lightColors-JpMI1is (Landroidx/compose/ui/graphics/Color;Ljava/util/List;Landroidx/compose/ui/graphics/Color;)Ljava/util/List;
      // 25e: astore 32
      // 260: new com/auralys/desktop/poster/PosterPainter$BaseKey
      // 263: dup
      // 264: iload 9
      // 266: iload 11
      // 268: aload 30
      // 26a: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 26d: aload 2
      // 26e: invokevirtual com/auralys/desktop/poster/PosterState.getPhotoZoom ()F
      // 271: aload 2
      // 272: invokevirtual com/auralys/desktop/poster/PosterState.getPhotoPanX ()F
      // 275: aload 2
      // 276: invokevirtual com/auralys/desktop/poster/PosterState.getPhotoPanY ()F
      // 279: aload 2
      // 27a: invokevirtual com/auralys/desktop/poster/PosterState.getDim ()F
      // 27d: aload 2
      // 27e: invokevirtual com/auralys/desktop/poster/PosterState.getBlur ()F
      // 281: aload 2
      // 282: invokevirtual com/auralys/desktop/poster/PosterState.getGlow ()F
      // 285: aload 32
      // 287: iload 5
      // 289: invokespecial com/auralys/desktop/poster/PosterPainter$BaseKey.<init> (IIIFFFFFFLjava/util/List;I)V
      // 28c: astore 33
      // 28e: aload 33
      // 290: aload 0
      // 291: getfield com/auralys/desktop/poster/PosterPainter.baseKey Lcom/auralys/desktop/poster/PosterPainter$BaseKey;
      // 294: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 297: ifeq 2a1
      // 29a: aload 0
      // 29b: getfield com/auralys/desktop/poster/PosterPainter.base Landroidx/compose/ui/graphics/ImageBitmap;
      // 29e: ifnonnull 2f4
      // 2a1: aload 0
      // 2a2: aload 33
      // 2a4: fload 10
      // 2a6: aload 30
      // 2a8: aload 3
      // 2a9: dup
      // 2aa: ifnull 2ba
      // 2ad: invokevirtual com/auralys/desktop/poster/PosterAssets.getPoster ()Lcom/auralys/desktop/poster/PosterPhoto;
      // 2b0: dup
      // 2b1: ifnull 2ba
      // 2b4: invokevirtual com/auralys/desktop/poster/PosterPhoto.getW ()I
      // 2b7: goto 2bc
      // 2ba: pop
      // 2bb: bipush 0
      // 2bc: aload 3
      // 2bd: dup
      // 2be: ifnull 2ce
      // 2c1: invokevirtual com/auralys/desktop/poster/PosterAssets.getPoster ()Lcom/auralys/desktop/poster/PosterPhoto;
      // 2c4: dup
      // 2c5: ifnull 2ce
      // 2c8: invokevirtual com/auralys/desktop/poster/PosterPhoto.getH ()I
      // 2cb: goto 2d0
      // 2ce: pop
      // 2cf: bipush 0
      // 2d0: invokespecial com/auralys/desktop/poster/PosterPainter.renderBase (Lcom/auralys/desktop/poster/PosterPainter$BaseKey;FLorg/jetbrains/skia/Image;II)Landroidx/compose/ui/graphics/ImageBitmap;
      // 2d3: astore 34
      // 2d5: aload 0
      // 2d6: aload 34
      // 2d8: putfield com/auralys/desktop/poster/PosterPainter.base Landroidx/compose/ui/graphics/ImageBitmap;
      // 2db: aload 0
      // 2dc: aconst_null
      // 2dd: putfield com/auralys/desktop/poster/PosterPainter.backdrop Landroidx/compose/ui/graphics/ImageBitmap;
      // 2e0: aload 0
      // 2e1: aload 33
      // 2e3: putfield com/auralys/desktop/poster/PosterPainter.baseKey Lcom/auralys/desktop/poster/PosterPainter$BaseKey;
      // 2e6: aload 0
      // 2e7: getfield com/auralys/desktop/poster/PosterPainter.baseBuilds I
      // 2ea: istore 35
      // 2ec: aload 0
      // 2ed: iload 35
      // 2ef: bipush 1
      // 2f0: iadd
      // 2f1: putfield com/auralys/desktop/poster/PosterPainter.baseBuilds I
      // 2f4: iload 5
      // 2f6: bipush 2
      // 2f7: if_icmpge 33e
      // 2fa: aload 0
      // 2fb: getfield com/auralys/desktop/poster/PosterPainter.backdrop Landroidx/compose/ui/graphics/ImageBitmap;
      // 2fe: ifnull 313
      // 301: aload 0
      // 302: getfield com/auralys/desktop/poster/PosterPainter.backdropFrost F
      // 305: fload 28
      // 307: fcmpg
      // 308: ifne 30f
      // 30b: bipush 1
      // 30c: goto 310
      // 30f: bipush 0
      // 310: ifne 33e
      // 313: aload 0
      // 314: aload 0
      // 315: getfield com/auralys/desktop/poster/PosterPainter.base Landroidx/compose/ui/graphics/ImageBitmap;
      // 318: dup
      // 319: ifnull 333
      // 31c: astore 36
      // 31e: astore 86
      // 320: bipush 0
      // 321: istore 37
      // 323: aload 0
      // 324: aload 36
      // 326: iload 5
      // 328: fload 28
      // 32a: invokespecial com/auralys/desktop/poster/PosterPainter.renderBackdrop (Landroidx/compose/ui/graphics/ImageBitmap;IF)Landroidx/compose/ui/graphics/ImageBitmap;
      // 32d: aload 86
      // 32f: swap
      // 330: goto 335
      // 333: pop
      // 334: aconst_null
      // 335: putfield com/auralys/desktop/poster/PosterPainter.backdrop Landroidx/compose/ui/graphics/ImageBitmap;
      // 338: aload 0
      // 339: fload 28
      // 33b: putfield com/auralys/desktop/poster/PosterPainter.backdropFrost F
      // 33e: aload 0
      // 33f: getfield com/auralys/desktop/poster/PosterPainter.base Landroidx/compose/ui/graphics/ImageBitmap;
      // 342: dup
      // 343: ifnonnull 348
      // 346: pop
      // 347: return
      // 348: astore 34
      // 34a: aload 0
      // 34b: getfield com/auralys/desktop/poster/PosterPainter.scene Landroidx/compose/ui/graphics/ImageBitmap;
      // 34e: dup
      // 34f: ifnull 385
      // 352: astore 38
      // 354: aload 38
      // 356: astore 39
      // 358: bipush 0
      // 359: istore 40
      // 35b: aload 39
      // 35d: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getWidth ()I 1
      // 362: iload 9
      // 364: if_icmpne 377
      // 367: aload 39
      // 369: invokeinterface androidx/compose/ui/graphics/ImageBitmap.getHeight ()I 1
      // 36e: iload 11
      // 370: if_icmpne 377
      // 373: bipush 1
      // 374: goto 378
      // 377: bipush 0
      // 378: ifeq 380
      // 37b: aload 38
      // 37d: goto 381
      // 380: aconst_null
      // 381: dup
      // 382: ifnonnull 3a4
      // 385: pop
      // 386: iload 9
      // 388: iload 11
      // 38a: bipush 0
      // 38b: bipush 0
      // 38c: aconst_null
      // 38d: bipush 28
      // 38f: aconst_null
      // 390: invokestatic androidx/compose/ui/graphics/ImageBitmapKt.ImageBitmap-x__-hDU$default (IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;ILjava/lang/Object;)Landroidx/compose/ui/graphics/ImageBitmap;
      // 393: astore 38
      // 395: aload 38
      // 397: astore 39
      // 399: bipush 0
      // 39a: istore 40
      // 39c: aload 0
      // 39d: aload 39
      // 39f: putfield com/auralys/desktop/poster/PosterPainter.scene Landroidx/compose/ui/graphics/ImageBitmap;
      // 3a2: aload 38
      // 3a4: astore 35
      // 3a6: aload 35
      // 3a8: invokestatic androidx/compose/ui/graphics/CanvasKt.Canvas (Landroidx/compose/ui/graphics/ImageBitmap;)Landroidx/compose/ui/graphics/Canvas;
      // 3ab: astore 36
      // 3ad: new androidx/compose/ui/graphics/drawscope/CanvasDrawScope
      // 3b0: dup
      // 3b1: invokespecial androidx/compose/ui/graphics/drawscope/CanvasDrawScope.<init> ()V
      // 3b4: astore 37
      // 3b6: fconst_1
      // 3b7: fconst_0
      // 3b8: bipush 2
      // 3b9: aconst_null
      // 3ba: invokestatic androidx/compose/ui/unit/DensityKt.Density$default (FFILjava/lang/Object;)Landroidx/compose/ui/unit/Density;
      // 3bd: astore 38
      // 3bf: getstatic androidx/compose/ui/unit/LayoutDirection.Ltr Landroidx/compose/ui/unit/LayoutDirection;
      // 3c2: astore 39
      // 3c4: aload 36
      // 3c6: astore 40
      // 3c8: iload 9
      // 3ca: i2f
      // 3cb: fstore 41
      // 3cd: iload 11
      // 3cf: i2f
      // 3d0: fstore 42
      // 3d2: bipush 0
      // 3d3: istore 43
      // 3d5: fload 41
      // 3d7: fstore 44
      // 3d9: fload 42
      // 3db: fstore 45
      // 3dd: bipush 0
      // 3de: istore 46
      // 3e0: fload 44
      // 3e2: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 3e5: i2l
      // 3e6: lstore 47
      // 3e8: fload 45
      // 3ea: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 3ed: i2l
      // 3ee: lstore 49
      // 3f0: lload 47
      // 3f2: bipush 32
      // 3f4: lshl
      // 3f5: lload 49
      // 3f7: ldc2_w 4294967295
      // 3fa: land
      // 3fb: lor
      // 3fc: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
      // 3ff: lstore 41
      // 401: nop
      // 402: bipush 0
      // 403: istore 43
      // 405: aload 37
      // 407: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope.getDrawParams ()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;
      // 40a: astore 44
      // 40c: aload 44
      // 40e: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.component1 ()Landroidx/compose/ui/unit/Density;
      // 411: astore 45
      // 413: aload 44
      // 415: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.component2 ()Landroidx/compose/ui/unit/LayoutDirection;
      // 418: astore 46
      // 41a: aload 44
      // 41c: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.component3 ()Landroidx/compose/ui/graphics/Canvas;
      // 41f: astore 47
      // 421: aload 44
      // 423: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.component4-NH-jbRc ()J
      // 426: lstore 48
      // 428: aload 37
      // 42a: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope.getDrawParams ()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;
      // 42d: astore 50
      // 42f: bipush 0
      // 430: istore 51
      // 432: aload 50
      // 434: aload 38
      // 436: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setDensity (Landroidx/compose/ui/unit/Density;)V
      // 439: aload 50
      // 43b: aload 39
      // 43d: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setLayoutDirection (Landroidx/compose/ui/unit/LayoutDirection;)V
      // 440: aload 50
      // 442: aload 40
      // 444: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setCanvas (Landroidx/compose/ui/graphics/Canvas;)V
      // 447: aload 50
      // 449: lload 41
      // 44b: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setSize-uvyYCjk (J)V
      // 44e: nop
      // 44f: nop
      // 450: aload 40
      // 452: invokeinterface androidx/compose/ui/graphics/Canvas.save ()V 1
      // 457: aload 37
      // 459: checkcast androidx/compose/ui/graphics/drawscope/DrawScope
      // 45c: astore 52
      // 45e: bipush 0
      // 45f: istore 53
      // 461: aload 52
      // 463: aload 34
      // 465: lconst_0
      // 466: fconst_0
      // 467: aconst_null
      // 468: aconst_null
      // 469: getstatic androidx/compose/ui/graphics/BlendMode.Companion Landroidx/compose/ui/graphics/BlendMode$Companion;
      // 46c: invokevirtual androidx/compose/ui/graphics/BlendMode$Companion.getSrc-0nO6VwU ()I
      // 46f: bipush 30
      // 471: aconst_null
      // 472: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawImage-gbVJVH8$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 475: aload 52
      // 477: astore 54
      // 479: fload 10
      // 47b: fstore 55
      // 47d: fload 10
      // 47f: fstore 56
      // 481: getstatic androidx/compose/ui/geometry/Offset.Companion Landroidx/compose/ui/geometry/Offset$Companion;
      // 484: invokevirtual androidx/compose/ui/geometry/Offset$Companion.getZero-F1C5BW0 ()J
      // 487: lstore 57
      // 489: bipush 0
      // 48a: istore 59
      // 48c: aload 54
      // 48e: astore 60
      // 490: bipush 0
      // 491: istore 61
      // 493: aload 60
      // 495: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
      // 49a: astore 62
      // 49c: bipush 0
      // 49d: istore 63
      // 49f: aload 62
      // 4a1: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getSize-NH-jbRc ()J 1
      // 4a6: lstore 64
      // 4a8: aload 62
      // 4aa: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 4af: invokeinterface androidx/compose/ui/graphics/Canvas.save ()V 1
      // 4b4: nop
      // 4b5: aload 62
      // 4b7: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getTransform ()Landroidx/compose/ui/graphics/drawscope/DrawTransform; 1
      // 4bc: astore 66
      // 4be: bipush 0
      // 4bf: istore 67
      // 4c1: aload 66
      // 4c3: fload 55
      // 4c5: fload 56
      // 4c7: lload 57
      // 4c9: invokeinterface androidx/compose/ui/graphics/drawscope/DrawTransform.scale-0AR0LA0 (FFJ)V 5
      // 4ce: nop
      // 4cf: aload 60
      // 4d1: astore 68
      // 4d3: bipush 0
      // 4d4: istore 69
      // 4d6: aload 14
      // 4d8: checkcast java/lang/Iterable
      // 4db: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 4e0: astore 70
      // 4e2: bipush 0
      // 4e3: istore 71
      // 4e5: aload 70
      // 4e7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4ec: ifeq 555
      // 4ef: iload 71
      // 4f1: istore 72
      // 4f3: iload 71
      // 4f5: bipush 1
      // 4f6: iadd
      // 4f7: istore 71
      // 4f9: aload 70
      // 4fb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 500: checkcast com/auralys/desktop/poster/PosterSong
      // 503: astore 73
      // 505: aload 15
      // 507: iload 72
      // 509: invokestatic kotlin/collections/CollectionsKt.getOrNull (Ljava/util/List;I)Ljava/lang/Object;
      // 50c: checkcast com/auralys/desktop/poster/CardPose
      // 50f: dup
      // 510: ifnonnull 517
      // 513: pop
      // 514: goto 4e5
      // 517: astore 74
      // 519: aload 0
      // 51a: getfield com/auralys/desktop/poster/PosterPainter.cards Lcom/auralys/desktop/poster/CardPainter;
      // 51d: aload 68
      // 51f: new com/auralys/desktop/poster/CardArgs
      // 522: dup
      // 523: aload 73
      // 525: aload 2
      // 526: invokevirtual com/auralys/desktop/poster/PosterState.getCovers ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
      // 529: aload 73
      // 52b: invokevirtual com/auralys/desktop/poster/PosterSong.getId ()Ljava/lang/String;
      // 52e: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 531: checkcast androidx/compose/ui/graphics/ImageBitmap
      // 534: aload 2
      // 535: invokevirtual com/auralys/desktop/poster/PosterState.getTints ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
      // 538: aload 73
      // 53a: invokevirtual com/auralys/desktop/poster/PosterSong.getId ()Ljava/lang/String;
      // 53d: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 540: checkcast androidx/compose/ui/graphics/Color
      // 543: aload 74
      // 545: aload 0
      // 546: getfield com/auralys/desktop/poster/PosterPainter.backdrop Landroidx/compose/ui/graphics/ImageBitmap;
      // 549: aload 29
      // 54b: aconst_null
      // 54c: invokespecial com/auralys/desktop/poster/CardArgs.<init> (Lcom/auralys/desktop/poster/PosterSong;Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/graphics/Color;Lcom/auralys/desktop/poster/CardPose;Landroidx/compose/ui/graphics/ImageBitmap;Lcom/auralys/desktop/poster/CardStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 54f: invokevirtual com/auralys/desktop/poster/CardPainter.draw (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/CardArgs;)V
      // 552: goto 4e5
      // 555: fload 22
      // 557: ldc_w 0.05
      // 55a: fcmpl
      // 55b: ifle 5d5
      // 55e: aload 14
      // 560: checkcast java/util/Collection
      // 563: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 568: ifne 56f
      // 56b: bipush 1
      // 56c: goto 570
      // 56f: bipush 0
      // 570: ifeq 5d5
      // 573: aload 15
      // 575: checkcast java/util/Collection
      // 578: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 57d: ifne 584
      // 580: bipush 1
      // 581: goto 585
      // 584: bipush 0
      // 585: ifeq 5d5
      // 588: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 58b: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 58e: aload 15
      // 590: bipush 0
      // 591: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 596: checkcast com/auralys/desktop/poster/CardPose
      // 599: fload 27
      // 59b: fconst_0
      // 59c: bipush 4
      // 59d: aconst_null
      // 59e: invokestatic com/auralys/desktop/poster/PosterGeometry.cardMatrix$default (Lcom/auralys/desktop/poster/PosterGeometry;Lcom/auralys/desktop/poster/CardPose;FFILjava/lang/Object;)[F
      // 5a1: ldc_w -180.0
      // 5a4: ldc_w -296.0
      // 5a7: invokevirtual com/auralys/desktop/poster/PosterGeometry.map ([FFF)Lkotlin/Pair;
      // 5aa: astore 70
      // 5ac: aload 70
      // 5ae: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
      // 5b1: checkcast java/lang/Number
      // 5b4: invokevirtual java/lang/Number.floatValue ()F
      // 5b7: fstore 71
      // 5b9: aload 70
      // 5bb: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 5be: checkcast java/lang/Number
      // 5c1: invokevirtual java/lang/Number.floatValue ()F
      // 5c4: fstore 72
      // 5c6: getstatic com/auralys/desktop/poster/PosterFx.INSTANCE Lcom/auralys/desktop/poster/PosterFx;
      // 5c9: aload 68
      // 5cb: fload 71
      // 5cd: fload 72
      // 5cf: ldc_w 22.0
      // 5d2: invokevirtual com/auralys/desktop/poster/PosterFx.sparkle (Landroidx/compose/ui/graphics/drawscope/DrawScope;FFF)V
      // 5d5: aload 3
      // 5d6: ifnull 5e3
      // 5d9: aload 0
      // 5da: aload 68
      // 5dc: aload 3
      // 5dd: aload 2
      // 5de: iload 5
      // 5e0: invokespecial com/auralys/desktop/poster/PosterPainter.drawSubject (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/PosterAssets;Lcom/auralys/desktop/poster/PosterState;I)V
      // 5e3: aload 25
      // 5e5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5ea: astore 70
      // 5ec: aload 70
      // 5ee: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5f3: ifeq 61b
      // 5f6: aload 70
      // 5f8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5fd: checkcast com/auralys/desktop/poster/PosterSticker
      // 600: astore 71
      // 602: aload 68
      // 604: aload 71
      // 606: aload 2
      // 607: invokevirtual com/auralys/desktop/poster/PosterState.getShadowAngle ()F
      // 60a: aload 2
      // 60b: invokevirtual com/auralys/desktop/poster/PosterState.getStickerImages ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
      // 60e: checkcast java/util/Map
      // 611: aload 0
      // 612: getfield com/auralys/desktop/poster/PosterPainter.stickerCache Lcom/auralys/desktop/poster/StickerImageCache;
      // 615: invokestatic com/auralys/desktop/poster/PosterStickersKt.drawSticker (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/PosterSticker;FLjava/util/Map;Lcom/auralys/desktop/poster/StickerImageCache;)V
      // 618: goto 5ec
      // 61b: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 61e: aload 68
      // 620: aload 18
      // 622: fload 20
      // 624: aload 17
      // 626: checkcast java/lang/Iterable
      // 629: astore 70
      // 62b: fstore 75
      // 62d: astore 76
      // 62f: astore 77
      // 631: astore 78
      // 633: bipush 0
      // 634: istore 71
      // 636: aload 70
      // 638: astore 72
      // 63a: new java/util/ArrayList
      // 63d: dup
      // 63e: aload 70
      // 640: bipush 10
      // 642: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
      // 645: invokespecial java/util/ArrayList.<init> (I)V
      // 648: checkcast java/util/Collection
      // 64b: astore 73
      // 64d: bipush 0
      // 64e: istore 74
      // 650: aload 72
      // 652: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 657: astore 79
      // 659: aload 79
      // 65b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 660: ifeq 694
      // 663: aload 79
      // 665: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 66a: astore 80
      // 66c: aload 73
      // 66e: aload 80
      // 670: checkcast androidx/compose/ui/graphics/Color
      // 673: invokevirtual androidx/compose/ui/graphics/Color.unbox-impl ()J
      // 676: lstore 81
      // 678: astore 83
      // 67a: bipush 0
      // 67b: istore 84
      // 67d: getstatic com/auralys/desktop/poster/PosterFx.INSTANCE Lcom/auralys/desktop/poster/PosterFx;
      // 680: lload 81
      // 682: invokevirtual com/auralys/desktop/poster/PosterFx.glowColor-l2rxGTc (J)J
      // 685: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
      // 688: aload 83
      // 68a: swap
      // 68b: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 690: pop
      // 691: goto 659
      // 694: aload 73
      // 696: checkcast java/util/List
      // 699: nop
      // 69a: astore 83
      // 69c: aload 78
      // 69e: aload 77
      // 6a0: aload 76
      // 6a2: fload 75
      // 6a4: aload 83
      // 6a6: iload 5
      // 6a8: invokevirtual com/auralys/desktop/poster/PosterLook.leaks (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/PosterGrade;FLjava/util/List;I)V
      // 6ab: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 6ae: aload 68
      // 6b0: aload 18
      // 6b2: fload 21
      // 6b4: iload 5
      // 6b6: invokevirtual com/auralys/desktop/poster/PosterLook.streak (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/PosterGrade;FI)V
      // 6b9: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 6bc: aload 68
      // 6be: fload 22
      // 6c0: aload 15
      // 6c2: iload 5
      // 6c4: invokevirtual com/auralys/desktop/poster/PosterLook.sparkles (Landroidx/compose/ui/graphics/drawscope/DrawScope;FLjava/util/List;I)V
      // 6c7: getstatic com/auralys/desktop/poster/PosterFx.INSTANCE Lcom/auralys/desktop/poster/PosterFx;
      // 6ca: aload 68
      // 6cc: invokevirtual com/auralys/desktop/poster/PosterFx.vignette (Landroidx/compose/ui/graphics/drawscope/DrawScope;)V
      // 6cf: nop
      // 6d0: nop
      // 6d1: aload 62
      // 6d3: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 6d8: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 6dd: aload 62
      // 6df: lload 64
      // 6e1: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
      // 6e6: goto 703
      // 6e9: astore 85
      // 6eb: aload 62
      // 6ed: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 6f2: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 6f7: aload 62
      // 6f9: lload 64
      // 6fb: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
      // 700: aload 85
      // 702: athrow
      // 703: nop
      // 704: nop
      // 705: nop
      // 706: nop
      // 707: nop
      // 708: nop
      // 709: aload 40
      // 70b: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 710: aload 37
      // 712: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope.getDrawParams ()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;
      // 715: astore 50
      // 717: bipush 0
      // 718: istore 51
      // 71a: aload 50
      // 71c: aload 45
      // 71e: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setDensity (Landroidx/compose/ui/unit/Density;)V
      // 721: aload 50
      // 723: aload 46
      // 725: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setLayoutDirection (Landroidx/compose/ui/unit/LayoutDirection;)V
      // 728: aload 50
      // 72a: aload 47
      // 72c: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setCanvas (Landroidx/compose/ui/graphics/Canvas;)V
      // 72f: aload 50
      // 731: lload 48
      // 733: invokevirtual androidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams.setSize-uvyYCjk (J)V
      // 736: nop
      // 737: nop
      // 738: nop
      // 739: aload 1
      // 73a: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
      // 73f: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 744: invokestatic androidx/compose/ui/graphics/SkiaBackedCanvas_skikoKt.getSkiaCanvas (Landroidx/compose/ui/graphics/Canvas;)Lorg/jetbrains/skia/Canvas;
      // 747: astore 37
      // 749: getstatic org/jetbrains/skia/Image.Companion Lorg/jetbrains/skia/Image$Companion;
      // 74c: aload 35
      // 74e: invokestatic androidx/compose/ui/graphics/SkiaImageAsset_skikoKt.asSkiaBitmap (Landroidx/compose/ui/graphics/ImageBitmap;)Lorg/jetbrains/skia/Bitmap;
      // 751: invokevirtual org/jetbrains/skia/Image$Companion.makeFromBitmap (Lorg/jetbrains/skia/Bitmap;)Lorg/jetbrains/skia/Image;
      // 754: astore 38
      // 756: aload 37
      // 758: invokevirtual org/jetbrains/skia/Canvas.save ()I
      // 75b: pop
      // 75c: aload 37
      // 75e: fload 12
      // 760: fload 13
      // 762: invokevirtual org/jetbrains/skia/Canvas.translate (FF)Lorg/jetbrains/skia/Canvas;
      // 765: pop
      // 766: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 769: aload 18
      // 76b: invokevirtual com/auralys/desktop/poster/PosterLook.gradeFilter (Lcom/auralys/desktop/poster/PosterGrade;)Lorg/jetbrains/skia/ColorFilter;
      // 76e: astore 39
      // 770: new org/jetbrains/skia/Paint
      // 773: dup
      // 774: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 777: checkcast java/lang/AutoCloseable
      // 77a: astore 40
      // 77c: aconst_null
      // 77d: astore 41
      // 77f: nop
      // 780: aload 40
      // 782: checkcast org/jetbrains/skia/Paint
      // 785: astore 42
      // 787: bipush 0
      // 788: istore 43
      // 78a: aload 42
      // 78c: aload 39
      // 78e: invokevirtual org/jetbrains/skia/Paint.setColorFilter (Lorg/jetbrains/skia/ColorFilter;)V
      // 791: aload 37
      // 793: aload 38
      // 795: fconst_0
      // 796: fconst_0
      // 797: aload 42
      // 799: invokevirtual org/jetbrains/skia/Canvas.drawImage (Lorg/jetbrains/skia/Image;FFLorg/jetbrains/skia/Paint;)Lorg/jetbrains/skia/Canvas;
      // 79c: astore 42
      // 79e: aload 40
      // 7a0: aload 41
      // 7a2: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 7a5: aload 42
      // 7a7: goto 7bf
      // 7aa: astore 43
      // 7ac: aload 43
      // 7ae: astore 41
      // 7b0: aload 43
      // 7b2: athrow
      // 7b3: astore 43
      // 7b5: aload 40
      // 7b7: aload 41
      // 7b9: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 7bc: aload 43
      // 7be: athrow
      // 7bf: pop
      // 7c0: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 7c3: aload 37
      // 7c5: aload 18
      // 7c7: iload 9
      // 7c9: iload 11
      // 7cb: invokevirtual com/auralys/desktop/poster/PosterLook.gradeWash (Lorg/jetbrains/skia/Canvas;Lcom/auralys/desktop/poster/PosterGrade;II)V
      // 7ce: iload 5
      // 7d0: bipush 2
      // 7d1: if_icmpge 7e8
      // 7d4: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 7d7: aload 37
      // 7d9: aload 38
      // 7db: iload 9
      // 7dd: iload 11
      // 7df: fload 19
      // 7e1: iload 5
      // 7e3: aload 39
      // 7e5: invokevirtual com/auralys/desktop/poster/PosterLook.bloom (Lorg/jetbrains/skia/Canvas;Lorg/jetbrains/skia/Image;IIFILorg/jetbrains/skia/ColorFilter;)V
      // 7e8: iload 5
      // 7ea: bipush 2
      // 7eb: if_icmpge 7fc
      // 7ee: getstatic com/auralys/desktop/poster/PosterLook.INSTANCE Lcom/auralys/desktop/poster/PosterLook;
      // 7f1: aload 37
      // 7f3: iload 9
      // 7f5: iload 11
      // 7f7: fload 23
      // 7f9: invokevirtual com/auralys/desktop/poster/PosterLook.grain (Lorg/jetbrains/skia/Canvas;IIF)V
      // 7fc: aload 37
      // 7fe: invokevirtual org/jetbrains/skia/Canvas.restore ()Lorg/jetbrains/skia/Canvas;
      // 801: pop
      // 802: aload 38
      // 804: invokevirtual org/jetbrains/skia/Image.close ()V
      // 807: aload 0
      // 808: getfield com/auralys/desktop/poster/PosterPainter.stickerCache Lcom/auralys/desktop/poster/StickerImageCache;
      // 80b: aload 2
      // 80c: invokevirtual com/auralys/desktop/poster/PosterState.getStickerImages ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
      // 80f: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateMap.values ()Ljava/util/Collection;
      // 812: invokevirtual com/auralys/desktop/poster/StickerImageCache.retainOnly (Ljava/util/Collection;)V
      // 815: aload 1
      // 816: astore 40
      // 818: bipush 0
      // 819: istore 41
      // 81b: aload 40
      // 81d: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
      // 822: astore 42
      // 824: bipush 0
      // 825: istore 43
      // 827: aload 42
      // 829: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getSize-NH-jbRc ()J 1
      // 82e: lstore 44
      // 830: aload 42
      // 832: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 837: invokeinterface androidx/compose/ui/graphics/Canvas.save ()V 1
      // 83c: nop
      // 83d: aload 42
      // 83f: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getTransform ()Landroidx/compose/ui/graphics/drawscope/DrawTransform; 1
      // 844: astore 46
      // 846: bipush 0
      // 847: istore 47
      // 849: aload 46
      // 84b: fload 12
      // 84d: fload 13
      // 84f: invokeinterface androidx/compose/ui/graphics/drawscope/DrawTransform.translate (FF)V 3
      // 854: aload 46
      // 856: fload 10
      // 858: fload 10
      // 85a: getstatic androidx/compose/ui/geometry/Offset.Companion Landroidx/compose/ui/geometry/Offset$Companion;
      // 85d: invokevirtual androidx/compose/ui/geometry/Offset$Companion.getZero-F1C5BW0 ()J
      // 860: invokeinterface androidx/compose/ui/graphics/drawscope/DrawTransform.scale-0AR0LA0 (FFJ)V 5
      // 865: aload 46
      // 867: fconst_0
      // 868: fconst_0
      // 869: ldc 1080.0
      // 86b: ldc_w 1920.0
      // 86e: bipush 0
      // 86f: bipush 16
      // 871: aconst_null
      // 872: invokestatic androidx/compose/ui/graphics/drawscope/DrawTransform.clipRect-N_I0leg$default (Landroidx/compose/ui/graphics/drawscope/DrawTransform;FFFFIILjava/lang/Object;)V
      // 875: nop
      // 876: nop
      // 877: aload 40
      // 879: astore 46
      // 87b: bipush 0
      // 87c: istore 47
      // 87e: getstatic com/auralys/desktop/poster/PosterFx.INSTANCE Lcom/auralys/desktop/poster/PosterFx;
      // 881: aload 46
      // 883: aload 0
      // 884: invokespecial com/auralys/desktop/poster/PosterPainter.getLogo ()Landroidx/compose/ui/graphics/ImageBitmap;
      // 887: aload 0
      // 888: getfield com/auralys/desktop/poster/PosterPainter.measurer Landroidx/compose/ui/text/TextMeasurer;
      // 88b: ldc_w "Auralys"
      // 88e: aload 0
      // 88f: getfield com/auralys/desktop/poster/PosterPainter.wordStyle Landroidx/compose/ui/text/TextStyle;
      // 892: bipush 0
      // 893: bipush 0
      // 894: bipush 0
      // 895: lconst_0
      // 896: aconst_null
      // 897: aconst_null
      // 898: aconst_null
      // 899: bipush 0
      // 89a: sipush 1020
      // 89d: aconst_null
      // 89e: invokestatic androidx/compose/ui/text/TextMeasurer.measure-wNUYSr0$default (Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;IZIJLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;ZILjava/lang/Object;)Landroidx/compose/ui/text/TextLayoutResult;
      // 8a1: invokevirtual com/auralys/desktop/poster/PosterFx.mark (Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/text/TextLayoutResult;)V
      // 8a4: iload 4
      // 8a6: ifeq 8e1
      // 8a9: bipush 0
      // 8aa: iload 16
      // 8ac: if_icmpgt 8c6
      // 8af: iload 16
      // 8b1: aload 15
      // 8b3: checkcast java/util/Collection
      // 8b6: invokeinterface java/util/Collection.size ()I 1
      // 8bb: if_icmpge 8c2
      // 8be: bipush 1
      // 8bf: goto 8c7
      // 8c2: bipush 0
      // 8c3: goto 8c7
      // 8c6: bipush 0
      // 8c7: ifeq 8e1
      // 8ca: aload 0
      // 8cb: getfield com/auralys/desktop/poster/PosterPainter.cards Lcom/auralys/desktop/poster/CardPainter;
      // 8ce: aload 46
      // 8d0: aload 15
      // 8d2: iload 16
      // 8d4: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 8d9: checkcast com/auralys/desktop/poster/CardPose
      // 8dc: aload 29
      // 8de: invokevirtual com/auralys/desktop/poster/CardPainter.drawHandles (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/CardPose;Lcom/auralys/desktop/poster/CardStyle;)V
      // 8e1: iload 4
      // 8e3: ifeq 931
      // 8e6: bipush 0
      // 8e7: iload 26
      // 8e9: if_icmpgt 903
      // 8ec: iload 26
      // 8ee: aload 25
      // 8f0: checkcast java/util/Collection
      // 8f3: invokeinterface java/util/Collection.size ()I 1
      // 8f8: if_icmpge 8ff
      // 8fb: bipush 1
      // 8fc: goto 904
      // 8ff: bipush 0
      // 900: goto 904
      // 903: bipush 0
      // 904: ifeq 931
      // 907: aload 46
      // 909: aload 25
      // 90b: iload 26
      // 90d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 912: checkcast com/auralys/desktop/poster/PosterSticker
      // 915: getstatic com/auralys/desktop/poster/PosterGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterGeometry;
      // 918: aload 25
      // 91a: iload 26
      // 91c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 921: checkcast com/auralys/desktop/poster/PosterSticker
      // 924: aload 2
      // 925: invokevirtual com/auralys/desktop/poster/PosterState.getStickerImages ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
      // 928: checkcast java/util/Map
      // 92b: invokevirtual com/auralys/desktop/poster/PosterGeometry.stickerAspect (Lcom/auralys/desktop/poster/PosterSticker;Ljava/util/Map;)F
      // 92e: invokestatic com/auralys/desktop/poster/PosterStickersKt.drawStickerHandles (Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/auralys/desktop/poster/PosterSticker;F)V
      // 931: nop
      // 932: nop
      // 933: aload 42
      // 935: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 93a: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 93f: aload 42
      // 941: lload 44
      // 943: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
      // 948: goto 965
      // 94b: astore 48
      // 94d: aload 42
      // 94f: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 954: invokeinterface androidx/compose/ui/graphics/Canvas.restore ()V 1
      // 959: aload 42
      // 95b: lload 44
      // 95d: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.setSize-uvyYCjk (J)V 3
      // 962: aload 48
      // 964: athrow
      // 965: nop
      // 966: nop
      // 967: nop
      // 968: return
   }

   private fun DrawScope.drawSubject(assets: PosterAssets, state: PosterState, level: Int) {
      val var10000: Image = assets.getCutout().sync();
      if (var10000 != null) {
         label59: {
            val poster: PosterPhoto = assets.getPoster();
            val f: Float = PosterPhotoGeometry.INSTANCE.scale(poster.getW(), poster.getH(), state.getPhotoZoom());
            val pw: Float = poster.getW() * f;
            val ph: Float = poster.getH() * f;
            val left: Float = 540.0F + state.getPhotoPanX() - pw / 2.0F;
            val top: Float = 960.0F + state.getPhotoPanY() - ph / 2.0F;
            val shadowDx: Float = (float)Math.cos(Math.toRadians((double)state.getShadowAngle())) * 26.0F;
            val shadowDy: Float = (float)Math.sin(Math.toRadians((double)state.getShadowAngle())) * 26.0F;
            if (level < 2) {
               val `$this$drawIntoCanvas$iv`: Int = if (level == 0) 6 else 12;
               val `$i$f$drawIntoCanvas`: Image = assets.getShadow()
                  .get(poster, state.getPhotoZoom(), state.getPhotoPanX(), state.getPhotoPanY(), if (level == 0) 6 else 12);
               if (`$i$f$drawIntoCanvas` != null) {
                  val c: Canvas = `$this$drawSubject`.getDrawContext().getCanvas();
                  val var20: AutoCloseable = (new Paint()) as AutoCloseable;
                  var var21: java.lang.Throwable = null;

                  try {
                     try {
                        val p: Paint = var20 as Paint;
                        (var20 as Paint).setAlphaf(0.62F);
                        SkiaBackedCanvas_skikoKt.getSkiaCanvas(c)
                           .drawImageRect(
                              `$i$f$drawIntoCanvas`,
                              Rect.Companion.makeWH((float)`$i$f$drawIntoCanvas`.getWidth(), (float)`$i$f$drawIntoCanvas`.getHeight()),
                              Rect.Companion
                                 .makeXYWH(
                                    shadowDx,
                                    shadowDy,
                                    (float)`$i$f$drawIntoCanvas`.getWidth() * (float)`$this$drawIntoCanvas$iv`,
                                    (float)`$i$f$drawIntoCanvas`.getHeight() * (float)`$this$drawIntoCanvas$iv`
                                 ),
                              (new FilterMipmap(FilterMode.LINEAR, MipmapMode.NONE)) as SamplingMode,
                              p,
                              true
                           );
                     } catch (var24: java.lang.Throwable) {
                        var21 = var24;
                        throw var24;
                     }
                  } catch (var25: java.lang.Throwable) {
                     AutoCloseableKt.closeFinally(var20, var21);
                  }

                  AutoCloseableKt.closeFinally(var20, null);
               }
            }

            SkiaBackedCanvas_skikoKt.getSkiaCanvas(`$this$drawSubject`.getDrawContext().getCanvas())
               .drawImageRect(
                  var10000,
                  Rect.Companion.makeWH((float)poster.getW(), (float)poster.getH()),
                  Rect.Companion.makeXYWH(left, top, pw, ph),
                  (new FilterMipmap(FilterMode.LINEAR, if (this.export) MipmapMode.LINEAR else MipmapMode.NONE)) as SamplingMode,
                  null,
                  false
               );
         }
      }
   }

   private fun renderBase(k: com.auralys.desktop.poster.PosterPainter.BaseKey, s: Float, photo: Image?, photoW: Int, photoH: Int): ImageBitmap {
      label26: {
         val canvas: Canvas = CanvasKt.Canvas(ImageBitmapKt.ImageBitmap-x__-hDU$default(k.getBw(), k.getBh(), 0, false, null, 28, null));
         val `this_$iv`: CanvasDrawScope = new CanvasDrawScope();
         val `density$iv`: Density = DensityKt.Density$default(1.0F, 0.0F, 2, null);
         val `layoutDirection$iv`: LayoutDirection = LayoutDirection.Ltr;
         val var44: Long = Size.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits((float)k.getBw()) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)k.getBh()) and 4294967295L
         );
         val `val1$iv$iv`: DrawParams = `this_$iv`.getDrawParams();
         val `prevDensity$iv`: Density = `val1$iv$iv`.component1();
         val var46: LayoutDirection = `val1$iv$iv`.component2();
         val var47: Canvas = `val1$iv$iv`.component3();
         val `prevSize$iv`: Long = `val1$iv$iv`.component4-NH-jbRc();
         val `$this$draw_yzxVdVo_u24lambda_u241$iv`: DrawParams = `this_$iv`.getDrawParams();
         `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`density$iv`);
         `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(`layoutDirection$iv`);
         `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(canvas);
         `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(var44);
         canvas.save();
         val `$this$renderBase_u24lambda_u240`: DrawScope = `this_$iv` as DrawScope;
         val `scaleX$iv`: Float = s;
         val `scaleY$iv`: Float = s;
         val `pivot$iv`: Long = Offset.Companion.getZero-F1C5BW0();
         val `$this$withTransform$iv$iv`: DrawScope = `$this$renderBase_u24lambda_u240`;
         val `$this$withTransform_u24lambda_u240$iv$iv`: DrawContext = `$this$renderBase_u24lambda_u240`.getDrawContext();
         val `previousSize$iv$iv`: Long = `$this$withTransform_u24lambda_u240$iv$iv`.getSize-NH-jbRc();
         `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().save();

         try {
            `$this$withTransform_u24lambda_u240$iv$iv`.getTransform().scale-0AR0LA0(`scaleX$iv`, `scaleY$iv`, `pivot$iv`);
            PosterFx.INSTANCE.calmGround(`$this$withTransform$iv$iv`, photo == null);
            if (photo != null) {
               this.drawPhoto(`$this$withTransform$iv$iv`, photo, photoW, photoH, k);
            }

            PosterFx.INSTANCE.glow(`$this$withTransform$iv$iv`, k.getColors(), k.getGlow(), k.getLevel());
         } catch (var42: java.lang.Throwable) {
            `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
         }

         `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
      }
   }

   private fun DrawScope.drawPhoto(img: Image, pw: Int, ph: Int, k: com.auralys.desktop.poster.PosterPainter.BaseKey) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.ClassCastException: class org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent cannot be cast to class org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent (org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent and org.jetbrains.java.decompiler.modules.decompiler.exps.IfExprent are in unnamed module of loader 'app')
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.initExprents(IfStatement.java:276)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:189)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.initStatementExprents(ExprProcessor.java:192)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:148)
      //
      // Bytecode:
      // 000: getstatic com/auralys/desktop/poster/PosterPhotoGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterPhotoGeometry;
      // 003: iload 3
      // 004: iload 4
      // 006: aload 5
      // 008: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getZoom ()F
      // 00b: invokevirtual com/auralys/desktop/poster/PosterPhotoGeometry.scale (IIF)F
      // 00e: fstore 6
      // 010: iload 3
      // 011: i2f
      // 012: fload 6
      // 014: fmul
      // 015: fstore 7
      // 017: iload 4
      // 019: i2f
      // 01a: fload 6
      // 01c: fmul
      // 01d: fstore 8
      // 01f: ldc_w 540.0
      // 022: aload 5
      // 024: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getPanX ()F
      // 027: fadd
      // 028: fload 7
      // 02a: fconst_2
      // 02b: fdiv
      // 02c: fsub
      // 02d: fstore 9
      // 02f: ldc_w 960.0
      // 032: aload 5
      // 034: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getPanY ()F
      // 037: fadd
      // 038: fload 8
      // 03a: fconst_2
      // 03b: fdiv
      // 03c: fsub
      // 03d: fstore 10
      // 03f: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 042: iload 3
      // 043: i2f
      // 044: iload 4
      // 046: i2f
      // 047: invokevirtual org/jetbrains/skia/Rect$Companion.makeWH (FF)Lorg/jetbrains/skia/Rect;
      // 04a: astore 11
      // 04c: new org/jetbrains/skia/FilterMipmap
      // 04f: dup
      // 050: getstatic org/jetbrains/skia/FilterMode.LINEAR Lorg/jetbrains/skia/FilterMode;
      // 053: getstatic org/jetbrains/skia/MipmapMode.LINEAR Lorg/jetbrains/skia/MipmapMode;
      // 056: invokespecial org/jetbrains/skia/FilterMipmap.<init> (Lorg/jetbrains/skia/FilterMode;Lorg/jetbrains/skia/MipmapMode;)V
      // 059: astore 12
      // 05b: fload 9
      // 05d: ldc_w 0.5
      // 060: fcmpl
      // 061: ifgt 085
      // 064: fload 10
      // 066: ldc_w 0.5
      // 069: fcmpl
      // 06a: ifgt 085
      // 06d: fload 9
      // 06f: fload 7
      // 071: fadd
      // 072: ldc_w 1079.5
      // 075: fcmpg
      // 076: iflt 085
      // 079: fload 10
      // 07b: fload 8
      // 07d: fadd
      // 07e: ldc_w 1919.5
      // 081: fcmpg
      // 082: ifge 089
      // 085: bipush 1
      // 086: goto 08a
      // 089: bipush 0
      // 08a: istore 13
      // 08c: iload 13
      // 08e: ifeq 1bf
      // 091: getstatic com/auralys/desktop/poster/PosterPhotoGeometry.INSTANCE Lcom/auralys/desktop/poster/PosterPhotoGeometry;
      // 094: iload 3
      // 095: iload 4
      // 097: fconst_1
      // 098: invokevirtual com/auralys/desktop/poster/PosterPhotoGeometry.scale (IIF)F
      // 09b: ldc_w 1.3
      // 09e: fmul
      // 09f: fstore 14
      // 0a1: iload 3
      // 0a2: i2f
      // 0a3: fload 14
      // 0a5: fmul
      // 0a6: fstore 15
      // 0a8: iload 4
      // 0aa: i2f
      // 0ab: fload 14
      // 0ad: fmul
      // 0ae: fstore 16
      // 0b0: aload 1
      // 0b1: astore 17
      // 0b3: bipush 0
      // 0b4: istore 18
      // 0b6: aload 17
      // 0b8: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
      // 0bd: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 0c2: astore 19
      // 0c4: bipush 0
      // 0c5: istore 20
      // 0c7: new org/jetbrains/skia/Paint
      // 0ca: dup
      // 0cb: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 0ce: checkcast java/lang/AutoCloseable
      // 0d1: astore 21
      // 0d3: aconst_null
      // 0d4: astore 22
      // 0d6: nop
      // 0d7: aload 21
      // 0d9: checkcast org/jetbrains/skia/Paint
      // 0dc: astore 23
      // 0de: bipush 0
      // 0df: istore 24
      // 0e1: aload 5
      // 0e3: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getLevel ()I
      // 0e6: bipush 2
      // 0e7: if_icmpge 114
      // 0ea: aload 5
      // 0ec: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getLevel ()I
      // 0ef: ifne 0f8
      // 0f2: ldc_w 38.0
      // 0f5: goto 0fb
      // 0f8: ldc_w 20.0
      // 0fb: fstore 25
      // 0fd: aload 23
      // 0ff: getstatic org/jetbrains/skia/ImageFilter.Companion Lorg/jetbrains/skia/ImageFilter$Companion;
      // 102: fload 25
      // 104: fload 25
      // 106: getstatic org/jetbrains/skia/FilterTileMode.CLAMP Lorg/jetbrains/skia/FilterTileMode;
      // 109: aconst_null
      // 10a: aconst_null
      // 10b: bipush 24
      // 10d: aconst_null
      // 10e: invokestatic org/jetbrains/skia/ImageFilter$Companion.makeBlur$default (Lorg/jetbrains/skia/ImageFilter$Companion;FFLorg/jetbrains/skia/FilterTileMode;Lorg/jetbrains/skia/ImageFilter;Lorg/jetbrains/skia/IRect;ILjava/lang/Object;)Lorg/jetbrains/skia/ImageFilter;
      // 111: invokevirtual org/jetbrains/skia/Paint.setImageFilter (Lorg/jetbrains/skia/ImageFilter;)V
      // 114: aload 19
      // 116: invokestatic androidx/compose/ui/graphics/SkiaBackedCanvas_skikoKt.getSkiaCanvas (Landroidx/compose/ui/graphics/Canvas;)Lorg/jetbrains/skia/Canvas;
      // 119: aload 2
      // 11a: aload 11
      // 11c: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 11f: sipush 1080
      // 122: i2f
      // 123: fload 15
      // 125: fsub
      // 126: fconst_2
      // 127: fdiv
      // 128: sipush 1920
      // 12b: i2f
      // 12c: fload 16
      // 12e: fsub
      // 12f: fconst_2
      // 130: fdiv
      // 131: fload 15
      // 133: fload 16
      // 135: invokevirtual org/jetbrains/skia/Rect$Companion.makeXYWH (FFFF)Lorg/jetbrains/skia/Rect;
      // 138: aload 12
      // 13a: checkcast org/jetbrains/skia/SamplingMode
      // 13d: aload 23
      // 13f: bipush 0
      // 140: invokevirtual org/jetbrains/skia/Canvas.drawImageRect (Lorg/jetbrains/skia/Image;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/SamplingMode;Lorg/jetbrains/skia/Paint;Z)Lorg/jetbrains/skia/Canvas;
      // 143: pop
      // 144: nop
      // 145: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 148: astore 23
      // 14a: aload 21
      // 14c: aload 22
      // 14e: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 151: goto 169
      // 154: astore 24
      // 156: aload 24
      // 158: astore 22
      // 15a: aload 24
      // 15c: athrow
      // 15d: astore 24
      // 15f: aload 21
      // 161: aload 22
      // 163: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 166: aload 24
      // 168: athrow
      // 169: nop
      // 16a: nop
      // 16b: aload 1
      // 16c: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 16f: invokevirtual androidx/compose/ui/graphics/Color$Companion.getBlack-0d7_KjU ()J
      // 172: ldc_w 0.42
      // 175: fconst_0
      // 176: fconst_0
      // 177: fconst_0
      // 178: bipush 14
      // 17a: aconst_null
      // 17b: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 17e: lconst_0
      // 17f: ldc 1080.0
      // 181: fstore 17
      // 183: ldc_w 1920.0
      // 186: fstore 18
      // 188: bipush 0
      // 189: istore 19
      // 18b: fload 17
      // 18d: fstore 20
      // 18f: fload 18
      // 191: fstore 21
      // 193: bipush 0
      // 194: istore 22
      // 196: fload 20
      // 198: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 19b: i2l
      // 19c: lstore 23
      // 19e: fload 21
      // 1a0: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 1a3: i2l
      // 1a4: lstore 25
      // 1a6: lload 23
      // 1a8: bipush 32
      // 1aa: lshl
      // 1ab: lload 25
      // 1ad: ldc2_w 4294967295
      // 1b0: land
      // 1b1: lor
      // 1b2: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
      // 1b5: fconst_0
      // 1b6: aconst_null
      // 1b7: aconst_null
      // 1b8: bipush 0
      // 1b9: bipush 122
      // 1bb: aconst_null
      // 1bc: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRect-n-J9OG0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 1bf: aload 1
      // 1c0: astore 14
      // 1c2: bipush 0
      // 1c3: istore 15
      // 1c5: aload 14
      // 1c7: invokeinterface androidx/compose/ui/graphics/drawscope/DrawScope.getDrawContext ()Landroidx/compose/ui/graphics/drawscope/DrawContext; 1
      // 1cc: invokeinterface androidx/compose/ui/graphics/drawscope/DrawContext.getCanvas ()Landroidx/compose/ui/graphics/Canvas; 1
      // 1d1: astore 16
      // 1d3: bipush 0
      // 1d4: istore 17
      // 1d6: aload 16
      // 1d8: invokestatic androidx/compose/ui/graphics/SkiaBackedCanvas_skikoKt.getSkiaCanvas (Landroidx/compose/ui/graphics/Canvas;)Lorg/jetbrains/skia/Canvas;
      // 1db: astore 18
      // 1dd: getstatic org/jetbrains/skia/RRect.Companion Lorg/jetbrains/skia/RRect$Companion;
      // 1e0: fload 9
      // 1e2: fload 10
      // 1e4: fload 7
      // 1e6: fload 8
      // 1e8: iload 13
      // 1ea: ifeq 1f3
      // 1ed: ldc_w 34.0
      // 1f0: goto 1f4
      // 1f3: fconst_0
      // 1f4: invokevirtual org/jetbrains/skia/RRect$Companion.makeXYWH (FFFFF)Lorg/jetbrains/skia/RRect;
      // 1f7: astore 19
      // 1f9: iload 13
      // 1fb: ifeq 2a5
      // 1fe: new org/jetbrains/skia/Paint
      // 201: dup
      // 202: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 205: checkcast java/lang/AutoCloseable
      // 208: astore 20
      // 20a: aconst_null
      // 20b: astore 21
      // 20d: nop
      // 20e: aload 20
      // 210: checkcast org/jetbrains/skia/Paint
      // 213: astore 22
      // 215: bipush 0
      // 216: istore 23
      // 218: aload 22
      // 21a: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 21d: invokevirtual androidx/compose/ui/graphics/Color$Companion.getBlack-0d7_KjU ()J
      // 220: ldc_w 0.55
      // 223: fconst_0
      // 224: fconst_0
      // 225: fconst_0
      // 226: bipush 14
      // 228: aconst_null
      // 229: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 22c: invokestatic androidx/compose/ui/graphics/ColorKt.toArgb-8_81llA (J)I
      // 22f: invokevirtual org/jetbrains/skia/Paint.setColor (I)V
      // 232: aload 5
      // 234: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getLevel ()I
      // 237: bipush 2
      // 238: if_icmpge 24d
      // 23b: aload 22
      // 23d: getstatic org/jetbrains/skia/MaskFilter.Companion Lorg/jetbrains/skia/MaskFilter$Companion;
      // 240: getstatic org/jetbrains/skia/FilterBlurMode.NORMAL Lorg/jetbrains/skia/FilterBlurMode;
      // 243: ldc_w 26.0
      // 246: bipush 1
      // 247: invokevirtual org/jetbrains/skia/MaskFilter$Companion.makeBlur (Lorg/jetbrains/skia/FilterBlurMode;FZ)Lorg/jetbrains/skia/MaskFilter;
      // 24a: invokevirtual org/jetbrains/skia/Paint.setMaskFilter (Lorg/jetbrains/skia/MaskFilter;)V
      // 24d: aload 18
      // 24f: getstatic org/jetbrains/skia/RRect.Companion Lorg/jetbrains/skia/RRect$Companion;
      // 252: fload 9
      // 254: ldc_w 4.0
      // 257: fadd
      // 258: fload 10
      // 25a: ldc_w 18.0
      // 25d: fadd
      // 25e: fload 7
      // 260: ldc_w 8.0
      // 263: fsub
      // 264: fload 8
      // 266: ldc_w 8.0
      // 269: fsub
      // 26a: ldc_w 34.0
      // 26d: invokevirtual org/jetbrains/skia/RRect$Companion.makeXYWH (FFFFF)Lorg/jetbrains/skia/RRect;
      // 270: aload 22
      // 272: invokevirtual org/jetbrains/skia/Canvas.drawRRect (Lorg/jetbrains/skia/RRect;Lorg/jetbrains/skia/Paint;)Lorg/jetbrains/skia/Canvas;
      // 275: astore 22
      // 277: aload 20
      // 279: aload 21
      // 27b: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 27e: goto 296
      // 281: astore 23
      // 283: aload 23
      // 285: astore 21
      // 287: aload 23
      // 289: athrow
      // 28a: astore 23
      // 28c: aload 20
      // 28e: aload 21
      // 290: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 293: aload 23
      // 295: athrow
      // 296: aload 18
      // 298: invokevirtual org/jetbrains/skia/Canvas.save ()I
      // 29b: pop
      // 29c: aload 18
      // 29e: aload 19
      // 2a0: bipush 1
      // 2a1: invokevirtual org/jetbrains/skia/Canvas.clipRRect (Lorg/jetbrains/skia/RRect;Z)Lorg/jetbrains/skia/Canvas;
      // 2a4: pop
      // 2a5: new org/jetbrains/skia/Paint
      // 2a8: dup
      // 2a9: invokespecial org/jetbrains/skia/Paint.<init> ()V
      // 2ac: checkcast java/lang/AutoCloseable
      // 2af: astore 20
      // 2b1: aconst_null
      // 2b2: astore 21
      // 2b4: nop
      // 2b5: aload 20
      // 2b7: checkcast org/jetbrains/skia/Paint
      // 2ba: astore 22
      // 2bc: bipush 0
      // 2bd: istore 23
      // 2bf: aload 5
      // 2c1: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getBlur ()F
      // 2c4: ldc_w 0.01
      // 2c7: fcmpl
      // 2c8: ifle 2f6
      // 2cb: aload 5
      // 2cd: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getLevel ()I
      // 2d0: bipush 2
      // 2d1: if_icmpge 2f6
      // 2d4: aload 5
      // 2d6: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getBlur ()F
      // 2d9: ldc_w 36.0
      // 2dc: fmul
      // 2dd: fstore 24
      // 2df: aload 22
      // 2e1: getstatic org/jetbrains/skia/ImageFilter.Companion Lorg/jetbrains/skia/ImageFilter$Companion;
      // 2e4: fload 24
      // 2e6: fload 24
      // 2e8: getstatic org/jetbrains/skia/FilterTileMode.CLAMP Lorg/jetbrains/skia/FilterTileMode;
      // 2eb: aconst_null
      // 2ec: aconst_null
      // 2ed: bipush 24
      // 2ef: aconst_null
      // 2f0: invokestatic org/jetbrains/skia/ImageFilter$Companion.makeBlur$default (Lorg/jetbrains/skia/ImageFilter$Companion;FFLorg/jetbrains/skia/FilterTileMode;Lorg/jetbrains/skia/ImageFilter;Lorg/jetbrains/skia/IRect;ILjava/lang/Object;)Lorg/jetbrains/skia/ImageFilter;
      // 2f3: invokevirtual org/jetbrains/skia/Paint.setImageFilter (Lorg/jetbrains/skia/ImageFilter;)V
      // 2f6: aload 18
      // 2f8: aload 2
      // 2f9: aload 11
      // 2fb: getstatic org/jetbrains/skia/Rect.Companion Lorg/jetbrains/skia/Rect$Companion;
      // 2fe: fload 9
      // 300: fload 10
      // 302: fload 7
      // 304: fload 8
      // 306: invokevirtual org/jetbrains/skia/Rect$Companion.makeXYWH (FFFF)Lorg/jetbrains/skia/Rect;
      // 309: aload 12
      // 30b: checkcast org/jetbrains/skia/SamplingMode
      // 30e: aload 22
      // 310: bipush 0
      // 311: invokevirtual org/jetbrains/skia/Canvas.drawImageRect (Lorg/jetbrains/skia/Image;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/Rect;Lorg/jetbrains/skia/SamplingMode;Lorg/jetbrains/skia/Paint;Z)Lorg/jetbrains/skia/Canvas;
      // 314: astore 22
      // 316: aload 20
      // 318: aload 21
      // 31a: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 31d: goto 335
      // 320: astore 23
      // 322: aload 23
      // 324: astore 21
      // 326: aload 23
      // 328: athrow
      // 329: astore 23
      // 32b: aload 20
      // 32d: aload 21
      // 32f: invokestatic kotlin/jdk7/AutoCloseableKt.closeFinally (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
      // 332: aload 23
      // 334: athrow
      // 335: iload 13
      // 337: ifeq 340
      // 33a: aload 18
      // 33c: invokevirtual org/jetbrains/skia/Canvas.restore ()Lorg/jetbrains/skia/Canvas;
      // 33f: pop
      // 340: nop
      // 341: nop
      // 342: aload 5
      // 344: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getDim ()F
      // 347: ldc_w 0.001
      // 34a: fcmpl
      // 34b: ifle 3ab
      // 34e: aload 1
      // 34f: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
      // 352: invokevirtual androidx/compose/ui/graphics/Color$Companion.getBlack-0d7_KjU ()J
      // 355: aload 5
      // 357: invokevirtual com/auralys/desktop/poster/PosterPainter$BaseKey.getDim ()F
      // 35a: fconst_0
      // 35b: ldc_w 0.7
      // 35e: invokestatic kotlin/ranges/RangesKt.coerceIn (FFF)F
      // 361: fconst_0
      // 362: fconst_0
      // 363: fconst_0
      // 364: bipush 14
      // 366: aconst_null
      // 367: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
      // 36a: lconst_0
      // 36b: ldc 1080.0
      // 36d: fstore 14
      // 36f: ldc_w 1920.0
      // 372: fstore 15
      // 374: bipush 0
      // 375: istore 16
      // 377: fload 14
      // 379: fstore 17
      // 37b: fload 15
      // 37d: fstore 18
      // 37f: bipush 0
      // 380: istore 19
      // 382: fload 17
      // 384: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 387: i2l
      // 388: lstore 20
      // 38a: fload 18
      // 38c: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 38f: i2l
      // 390: lstore 22
      // 392: lload 20
      // 394: bipush 32
      // 396: lshl
      // 397: lload 22
      // 399: ldc2_w 4294967295
      // 39c: land
      // 39d: lor
      // 39e: invokestatic androidx/compose/ui/geometry/Size.constructor-impl (J)J
      // 3a1: fconst_0
      // 3a2: aconst_null
      // 3a3: aconst_null
      // 3a4: bipush 0
      // 3a5: bipush 122
      // 3a7: aconst_null
      // 3a8: invokestatic androidx/compose/ui/graphics/drawscope/DrawScope.drawRect-n-J9OG0$default (Landroidx/compose/ui/graphics/drawscope/DrawScope;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;IILjava/lang/Object;)V
      // 3ab: return
   }

   private fun renderBackdrop(src: ImageBitmap, level: Int, frost: Float): ImageBitmap {
      label25: {
         val dw: Int = Math.max(8, src.getWidth() / 8);
         val dh: Int = Math.max(8, src.getHeight() / 8);
         val canvas: Canvas = CanvasKt.Canvas(ImageBitmapKt.ImageBitmap-x__-hDU$default(dw, dh, 0, false, null, 28, null));
         val srcImage: Image = Image.Companion.makeFromBitmap(SkiaImageAsset_skikoKt.asSkiaBitmap(src));
         val var9: AutoCloseable = (new Paint()) as AutoCloseable;
         var var10: java.lang.Throwable = null;

         try {
            try {
               val paint: Paint = var9 as Paint;
               val sigma: Float = 0.3F + 2.9F * RangesKt.coerceIn(frost, 0.0F, 1.0F);
               if (level == 0) {
                  paint.setImageFilter(
                     org.jetbrains.skia.ImageFilter.Companion.makeBlur$default(ImageFilter.Companion, sigma, sigma, FilterTileMode.CLAMP, null, null, 24, null)
                  );
               }

               val var18: org.jetbrains.skia.Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(canvas)
                  .drawImageRect(
                     srcImage,
                     Rect.Companion.makeWH((float)src.getWidth(), (float)src.getHeight()),
                     Rect.Companion.makeWH((float)dw, (float)dh),
                     (new FilterMipmap(FilterMode.LINEAR, MipmapMode.LINEAR)) as SamplingMode,
                     paint,
                     false
                  );
            } catch (var14: java.lang.Throwable) {
               var10 = var14;
               throw var14;
            }
         } catch (var15: java.lang.Throwable) {
            AutoCloseableKt.closeFinally(var9, var10);
         }

         AutoCloseableKt.closeFinally(var9, null);
      }
   }

   public override fun close() {
      this.cards.close();
      this.stickerCache.close();
      this.base = null;
      this.backdrop = null;
      this.scene = null;
      this.baseKey = null;
   }

   private data class BaseKey(bw: Int,
      bh: Int,
      photo: Int,
      zoom: Float,
      panX: Float,
      panY: Float,
      dim: Float,
      blur: Float,
      glow: Float,
      colors: List<Color>,
      level: Int
   ) {
      public final val bw: Int
      public final val bh: Int
      public final val photo: Int
      public final val zoom: Float
      public final val panX: Float
      public final val panY: Float
      public final val dim: Float
      public final val blur: Float
      public final val glow: Float
      public final val colors: List<Color>
      public final val level: Int

      init {
         this.bw = bw;
         this.bh = bh;
         this.photo = photo;
         this.zoom = zoom;
         this.panX = panX;
         this.panY = panY;
         this.dim = dim;
         this.blur = blur;
         this.glow = glow;
         this.colors = colors;
         this.level = level;
      }

      public operator fun component1(): Int {
         return this.bw;
      }

      public operator fun component2(): Int {
         return this.bh;
      }

      public operator fun component3(): Int {
         return this.photo;
      }

      public operator fun component4(): Float {
         return this.zoom;
      }

      public operator fun component5(): Float {
         return this.panX;
      }

      public operator fun component6(): Float {
         return this.panY;
      }

      public operator fun component7(): Float {
         return this.dim;
      }

      public operator fun component8(): Float {
         return this.blur;
      }

      public operator fun component9(): Float {
         return this.glow;
      }

      public operator fun component10(): List<Color> {
         return this.colors;
      }

      public operator fun component11(): Int {
         return this.level;
      }

      public fun copy(
         bw: Int = this.bw,
         bh: Int = this.bh,
         photo: Int = this.photo,
         zoom: Float = this.zoom,
         panX: Float = this.panX,
         panY: Float = this.panY,
         dim: Float = this.dim,
         blur: Float = this.blur,
         glow: Float = this.glow,
         colors: List<Color> = this.colors,
         level: Int = this.level
      ): com.auralys.desktop.poster.PosterPainter.BaseKey {
         return new PosterPainter.BaseKey(bw, bh, photo, zoom, panX, panY, dim, blur, glow, colors, level);
      }

      public override fun toString(): String {
         return "BaseKey(bw=${this.bw}, bh=${this.bh}, photo=${this.photo}, zoom=${this.zoom}, panX=${this.panX}, panY=${this.panY}, dim=${this.dim}, blur=${this.blur}, glow=${this.glow}, colors=${this.colors}, level=${this.level})";
      }

      public override fun hashCode(): Int {
         return (
                  (
                           (
                                    (
                                             (
                                                      (
                                                               (
                                                                        (
                                                                                 (Integer.hashCode(this.bw) * 31 + Integer.hashCode(this.bh)) * 31
                                                                                    + Integer.hashCode(this.photo)
                                                                              )
                                                                              * 31
                                                                           + java.lang.Float.hashCode(this.zoom)
                                                                     )
                                                                     * 31
                                                                  + java.lang.Float.hashCode(this.panX)
                                                            )
                                                            * 31
                                                         + java.lang.Float.hashCode(this.panY)
                                                   )
                                                   * 31
                                                + java.lang.Float.hashCode(this.dim)
                                          )
                                          * 31
                                       + java.lang.Float.hashCode(this.blur)
                                 )
                                 * 31
                              + java.lang.Float.hashCode(this.glow)
                        )
                        * 31
                     + this.colors.hashCode()
               )
               * 31
            + Integer.hashCode(this.level);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is PosterPainter.BaseKey) {
            return false;
         } else {
            val var2: PosterPainter.BaseKey = other as PosterPainter.BaseKey;
            if (this.bw != (other as PosterPainter.BaseKey).bw) {
               return false;
            } else if (this.bh != var2.bh) {
               return false;
            } else if (this.photo != var2.photo) {
               return false;
            } else if (java.lang.Float.compare(this.zoom, var2.zoom) != 0) {
               return false;
            } else if (java.lang.Float.compare(this.panX, var2.panX) != 0) {
               return false;
            } else if (java.lang.Float.compare(this.panY, var2.panY) != 0) {
               return false;
            } else if (java.lang.Float.compare(this.dim, var2.dim) != 0) {
               return false;
            } else if (java.lang.Float.compare(this.blur, var2.blur) != 0) {
               return false;
            } else if (java.lang.Float.compare(this.glow, var2.glow) != 0) {
               return false;
            } else if (!(this.colors == var2.colors)) {
               return false;
            } else {
               return this.level == var2.level;
            }
         }
      }
   }

   private companion object {
      public final val logoBitmap: ImageBitmap?
         public final get() {
            return PosterPainter.access$getLogoBitmap$delegate$cp().getValue() as ImageBitmap;
         }

   }
}
