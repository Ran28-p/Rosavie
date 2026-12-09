package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.awt.image.BufferedImage
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTrayIntegration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrayIntegration.kt\ncom/auralys/desktop/TrayImage\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"])
public object TrayImage {
   public fun render(size: Int): BufferedImage {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.util.collections.ListStack.pop(ListStack.java:31)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.<init>(InvocationExprent.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processBlock(ExprProcessor.java:490)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:134)
      //
      // Bytecode:
      // 000: iload 1
      // 001: bipush 16
      // 003: sipush 128
      // 006: invokestatic kotlin/ranges/RangesKt.coerceIn (III)I
      // 009: istore 2
      // 00a: aload 0
      // 00b: astore 4
      // 00d: nop
      // 00e: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 011: pop
      // 012: aload 4
      // 014: checkcast com/auralys/desktop/TrayImage
      // 017: astore 5
      // 019: bipush 0
      // 01a: istore 6
      // 01c: ldc com/auralys/desktop/TrayImage
      // 01e: ldc "/icon.png"
      // 020: invokevirtual java/lang/Class.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 023: dup
      // 024: ifnull 062
      // 027: checkcast java/io/Closeable
      // 02a: astore 7
      // 02c: aconst_null
      // 02d: astore 8
      // 02f: nop
      // 030: aload 7
      // 032: checkcast java/io/InputStream
      // 035: astore 9
      // 037: bipush 0
      // 038: istore 10
      // 03a: aload 9
      // 03c: invokestatic javax/imageio/ImageIO.read (Ljava/io/InputStream;)Ljava/awt/image/BufferedImage;
      // 03f: astore 9
      // 041: aload 7
      // 043: aload 8
      // 045: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 048: aload 9
      // 04a: goto 064
      // 04d: astore 10
      // 04f: aload 10
      // 051: astore 8
      // 053: aload 10
      // 055: athrow
      // 056: astore 10
      // 058: aload 7
      // 05a: aload 8
      // 05c: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 05f: aload 10
      // 061: athrow
      // 062: pop
      // 063: aconst_null
      // 064: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 067: astore 5
      // 069: goto 07c
      // 06c: astore 6
      // 06e: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 071: pop
      // 072: aload 6
      // 074: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 077: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 07a: astore 5
      // 07c: aload 5
      // 07e: astore 4
      // 080: aload 4
      // 082: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 085: ifeq 08c
      // 088: aconst_null
      // 089: goto 08e
      // 08c: aload 4
      // 08e: checkcast java/awt/image/BufferedImage
      // 091: astore 3
      // 092: aload 3
      // 093: ifnonnull 0d9
      // 096: new java/awt/image/BufferedImage
      // 099: dup
      // 09a: iload 2
      // 09b: iload 2
      // 09c: bipush 2
      // 09d: invokespecial java/awt/image/BufferedImage.<init> (III)V
      // 0a0: astore 4
      // 0a2: aload 4
      // 0a4: astore 5
      // 0a6: bipush 0
      // 0a7: istore 6
      // 0a9: aload 5
      // 0ab: invokevirtual java/awt/image/BufferedImage.createGraphics ()Ljava/awt/Graphics2D;
      // 0ae: astore 7
      // 0b0: aload 7
      // 0b2: new java/awt/Color
      // 0b5: dup
      // 0b6: bipush 109
      // 0b8: bipush 91
      // 0ba: sipush 255
      // 0bd: invokespecial java/awt/Color.<init> (III)V
      // 0c0: invokevirtual java/awt/Graphics2D.setColor (Ljava/awt/Color;)V
      // 0c3: aload 7
      // 0c5: bipush 1
      // 0c6: bipush 1
      // 0c7: iload 2
      // 0c8: bipush 2
      // 0c9: isub
      // 0ca: iload 2
      // 0cb: bipush 2
      // 0cc: isub
      // 0cd: invokevirtual java/awt/Graphics2D.fillOval (IIII)V
      // 0d0: aload 7
      // 0d2: invokevirtual java/awt/Graphics2D.dispose ()V
      // 0d5: nop
      // 0d6: aload 4
      // 0d8: areturn
      // 0d9: new java/awt/image/BufferedImage
      // 0dc: dup
      // 0dd: aload 3
      // 0de: invokevirtual java/awt/image/BufferedImage.getWidth ()I
      // 0e1: aload 3
      // 0e2: invokevirtual java/awt/image/BufferedImage.getHeight ()I
      // 0e5: bipush 2
      // 0e6: invokespecial java/awt/image/BufferedImage.<init> (III)V
      // 0e9: astore 5
      // 0eb: aload 5
      // 0ed: astore 6
      // 0ef: bipush 0
      // 0f0: istore 7
      // 0f2: aload 6
      // 0f4: invokevirtual java/awt/image/BufferedImage.createGraphics ()Ljava/awt/Graphics2D;
      // 0f7: astore 8
      // 0f9: aload 8
      // 0fb: astore 9
      // 0fd: bipush 0
      // 0fe: istore 10
      // 100: aload 9
      // 102: aload 3
      // 103: checkcast java/awt/Image
      // 106: bipush 0
      // 107: bipush 0
      // 108: aconst_null
      // 109: invokevirtual java/awt/Graphics2D.drawImage (Ljava/awt/Image;IILjava/awt/image/ImageObserver;)Z
      // 10c: pop
      // 10d: aload 9
      // 10f: invokevirtual java/awt/Graphics2D.dispose ()V
      // 112: nop
      // 113: nop
      // 114: aload 5
      // 116: astore 4
      // 118: aload 4
      // 11a: invokevirtual java/awt/image/BufferedImage.getWidth ()I
      // 11d: iload 2
      // 11e: if_icmple 177
      // 121: iload 2
      // 122: aload 4
      // 124: invokevirtual java/awt/image/BufferedImage.getWidth ()I
      // 127: bipush 2
      // 128: idiv
      // 129: invokestatic java/lang/Math.max (II)I
      // 12c: istore 5
      // 12e: new java/awt/image/BufferedImage
      // 131: dup
      // 132: iload 5
      // 134: iload 5
      // 136: bipush 2
      // 137: invokespecial java/awt/image/BufferedImage.<init> (III)V
      // 13a: astore 6
      // 13c: aload 6
      // 13e: invokevirtual java/awt/image/BufferedImage.createGraphics ()Ljava/awt/Graphics2D;
      // 141: astore 7
      // 143: aload 7
      // 145: getstatic java/awt/RenderingHints.KEY_INTERPOLATION Ljava/awt/RenderingHints$Key;
      // 148: getstatic java/awt/RenderingHints.VALUE_INTERPOLATION_BICUBIC Ljava/lang/Object;
      // 14b: invokevirtual java/awt/Graphics2D.setRenderingHint (Ljava/awt/RenderingHints$Key;Ljava/lang/Object;)V
      // 14e: aload 7
      // 150: getstatic java/awt/RenderingHints.KEY_RENDERING Ljava/awt/RenderingHints$Key;
      // 153: getstatic java/awt/RenderingHints.VALUE_RENDER_QUALITY Ljava/lang/Object;
      // 156: invokevirtual java/awt/Graphics2D.setRenderingHint (Ljava/awt/RenderingHints$Key;Ljava/lang/Object;)V
      // 159: aload 7
      // 15b: aload 4
      // 15d: checkcast java/awt/Image
      // 160: bipush 0
      // 161: bipush 0
      // 162: iload 5
      // 164: iload 5
      // 166: aconst_null
      // 167: invokevirtual java/awt/Graphics2D.drawImage (Ljava/awt/Image;IIIILjava/awt/image/ImageObserver;)Z
      // 16a: pop
      // 16b: aload 7
      // 16d: invokevirtual java/awt/Graphics2D.dispose ()V
      // 170: aload 6
      // 172: astore 4
      // 174: goto 118
      // 177: aload 4
      // 179: areturn
   }
}
