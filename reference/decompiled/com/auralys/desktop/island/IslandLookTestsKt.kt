
package com.auralys.desktop.island

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import com.auralys.desktop.LyricsState
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlinx.serialization.json.JsonBuilder

private final val base: IslandConfig =
   new IslandConfig(
      false,
      null,
      false,
      false,
      0,
      false,
      false,
      false,
      null,
      false,
      false,
      null,
      0,
      0,
      0,
      0,
      0,
      0L,
      0L,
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
      -193,
      255,
      null
   )

private fun over(fg: Color, bg: Color): Color {
   val a: Float = Color.getAlpha-impl(fg);
   return ColorKt.Color$default(
      Color.getRed-impl(fg) * a + Color.getRed-impl(bg) * ((float)1 - a),
      Color.getGreen-impl(fg) * a + Color.getGreen-impl(bg) * ((float)1 - a),
      Color.getBlue-impl(fg) * a + Color.getBlue-impl(bg) * ((float)1 - a),
      1.0F,
      null,
      16,
      null
   );
}

private fun shown(c: Color, body: Color): Color {
   return over--OWjLjI(c, body);
}

private fun worstOf(p: IslandPalette): Worst {
   var ink: Double = 99.0;
   var dim: Double = 99.0;
   var unsung: Double = 99.0;
   var button: Double = 99.0;
   val var9: java.util.Iterator = CollectionsKt.listOf(new Color[]{Color.box-impl(p.getBodyTop-0d7_KjU()), Color.box-impl(p.getBodyBottom-0d7_KjU())})
      .iterator();

   while (var9.hasNext()) {
      val var12: Long = (var9.next() as Color).unbox-impl();
      ink = Math.min(ink, IslandInk.INSTANCE.contrast--OWjLjI(p.getInk-0d7_KjU(), var12));
      dim = Math.min(dim, IslandInk.INSTANCE.contrast--OWjLjI(shown--OWjLjI(p.getDim-0d7_KjU(), var12), var12));
      unsung = Math.min(unsung, IslandInk.INSTANCE.contrast--OWjLjI(shown--OWjLjI(p.getUnsung-0d7_KjU(), var12), var12));
      button = Math.min(button, IslandInk.INSTANCE.contrast--OWjLjI(p.getPlayInk-0d7_KjU(), shown--OWjLjI(p.getPlayDisc-0d7_KjU(), var12)));
   }

   return new Worst(ink, dim, unsung, button);
}

private fun boxesFor(cfg: IslandConfig, perf: Int = 0): Boxes {
   val sim: IslandSim = new IslandSim(96, perf, cfg, 1400, 500);
   sim.getSource().setLyr(new LyricsState.Synced(IslandDevKt.getDemoLyricLines(), null, 2, null));
   sim.getSource().seek(5000L);
   sim.getCore().sourceChanged();
   sim.runFor(5500L);
   val compact: BoxPx = sim.getCore().getBox();
   sim.hover(17.0F + (if (cfg.getFloating()) 8.0F + (float)cfg.getTopOffsetDp() else 0.0F));
   sim.runFor(1800L);
   val music: BoxPx = sim.getCore().getBox();
   sim.getAct().getToggleLyrics().invoke();
   sim.runFor(1500L);
   return new Boxes(compact, music, sim.getCore().getBox(), sim.getCore().getGeometryChanges());
}

@JvmSynthetic
fun `boxesFor$default`(var0: IslandConfig, var1: Int, var2: Int, var3: Any): Boxes {
   if ((var2 and 2) != 0) {
      var1 = 0;
   }

   return boxesFor(var0, var1);
}

private fun coverPixels(sim: IslandSim): IntArray {
   val x0: Int = (sim.getSink().getW() - 132) / 2 + 6;
   val out: IntArray = new int[484];
   var i: Int = 0;

   for (int y = 6; y < 28; y++) {
      var x: Int = x0;

      for (int var7 = x0 + 22; x < var7; x++) {
         out[i++] = sim.getSink().pixel(x, y);
      }
   }

   return out;
}

private fun differing(a: IntArray, b: IntArray): Int {
   val `$this$count$iv`: java.lang.Iterable = ArraysKt.getIndices(a) as java.lang.Iterable;
   val var10000: Int;
   if (`$this$count$iv` is java.util.Collection && (`$this$count$iv` as java.util.Collection).isEmpty()) {
      var10000 = 0;
   } else {
      val `count$iv`: Int = 0;
      val var5: java.util.Iterator = `$this$count$iv`.iterator();

      while (var5.hasNext()) {
         val `element$iv`: Int = (var5 as IntIterator).nextInt();
         if (a[`element$iv`] != b[`element$iv`]) {
            if (++`count$iv` < 0) {
               CollectionsKt.throwCountOverflow();
            }
         }
      }

      var10000 = `count$iv`;
   }

   return var10000;
}

internal fun lookChecks(c: Checks) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.OutOfMemoryError: Java heap space
   //   at org.jetbrains.java.decompiler.util.collections.FastSparseSetFactory$FastSparseSet.getCopy(FastSparseSetFactory.java:95)
   //   at org.jetbrains.java.decompiler.util.collections.SFormsFastMapDirect.getCopy(SFormsFastMapDirect.java:67)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.updateLiveMap(SSAUConstructorSparseEx.java:269)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.varReadSingleVersion(SSAUConstructorSparseEx.java:110)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.varRead(SFormsConstructor.java:167)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.VarExprent.processSforms(VarExprent.java:516)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.processSforms(Exprent.java:317)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.processSforms(InvocationExprent.java:1866)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.processSforms(AssignmentExprent.java:305)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.ssaStatements(SFormsConstructor.java:126)
   //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SSAUConstructorSparseEx.splitVariables(SSAUConstructorSparseEx.java:45)
   //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:65)
   //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
   //
   // Bytecode:
   // 0000: aload 0
   // 0001: ldc_w "c"
   // 0004: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
   // 0007: new java/util/Random
   // 000a: dup
   // 000b: ldc2_w 195
   // 000e: invokespecial java/util/Random.<init> (J)V
   // 0011: astore 1
   // 0012: invokestatic com/auralys/desktop/island/IslandDevKt.demoCover ()Lkotlin/Pair;
   // 0015: astore 2
   // 0016: aload 2
   // 0017: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 001a: checkcast androidx/compose/ui/graphics/ImageBitmap
   // 001d: astore 3
   // 001e: aload 2
   // 001f: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 0022: checkcast androidx/compose/ui/graphics/Color
   // 0025: astore 4
   // 0027: aconst_null
   // 0028: invokedynamic invoke ()Lkotlin/jvm/functions/Function1; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$0 (Lkotlinx/serialization/json/JsonBuilder;)Lkotlin/Unit;, (Lkotlinx/serialization/json/JsonBuilder;)Lkotlin/Unit; ]
   // 002d: bipush 1
   // 002e: aconst_null
   // 002f: invokestatic kotlinx/serialization/json/JsonKt.Json$default (Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/serialization/json/Json;
   // 0032: astore 5
   // 0034: bipush 0
   // 0035: istore 6
   // 0037: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 003a: new com/auralys/desktop/Settings
   // 003d: dup
   // 003e: aconst_null
   // 003f: aconst_null
   // 0040: fconst_0
   // 0041: aconst_null
   // 0042: bipush 0
   // 0043: bipush 0
   // 0044: bipush 0
   // 0045: bipush 0
   // 0046: fconst_0
   // 0047: aconst_null
   // 0048: fconst_0
   // 0049: bipush 0
   // 004a: bipush 0
   // 004b: aconst_null
   // 004c: aconst_null
   // 004d: bipush 0
   // 004e: bipush 0
   // 004f: bipush 0
   // 0050: aconst_null
   // 0051: aconst_null
   // 0052: bipush 0
   // 0053: aconst_null
   // 0054: aconst_null
   // 0055: bipush 0
   // 0056: bipush 0
   // 0057: aconst_null
   // 0058: bipush 0
   // 0059: bipush 0
   // 005a: bipush 0
   // 005b: bipush 0
   // 005c: bipush 0
   // 005d: bipush 0
   // 005e: bipush 0
   // 005f: bipush 0
   // 0060: bipush 0
   // 0061: bipush 0
   // 0062: bipush 0
   // 0063: bipush 0
   // 0064: bipush 0
   // 0065: bipush 0
   // 0066: aconst_null
   // 0067: bipush 0
   // 0068: bipush 0
   // 0069: aconst_null
   // 006a: aconst_null
   // 006b: bipush 0
   // 006c: bipush 0
   // 006d: bipush 0
   // 006e: bipush 0
   // 006f: bipush 0
   // 0070: bipush 0
   // 0071: bipush 0
   // 0072: bipush 0
   // 0073: bipush 0
   // 0074: bipush 0
   // 0075: bipush 0
   // 0076: bipush 0
   // 0077: bipush 0
   // 0078: bipush 0
   // 0079: bipush 0
   // 007a: bipush 0
   // 007b: bipush 0
   // 007c: bipush 0
   // 007d: bipush 0
   // 007e: bipush 0
   // 007f: bipush 0
   // 0080: bipush 0
   // 0081: bipush 0
   // 0082: bipush 0
   // 0083: aconst_null
   // 0084: bipush 0
   // 0085: bipush 0
   // 0086: bipush 0
   // 0087: bipush 0
   // 0088: bipush 0
   // 0089: bipush 0
   // 008a: aconst_null
   // 008b: aconst_null
   // 008c: bipush 0
   // 008d: bipush 0
   // 008e: bipush 0
   // 008f: bipush 0
   // 0090: bipush 0
   // 0091: bipush 0
   // 0092: bipush 0
   // 0093: bipush 0
   // 0094: bipush 0
   // 0095: bipush 0
   // 0096: bipush 0
   // 0097: bipush 0
   // 0098: bipush 0
   // 0099: bipush 0
   // 009a: bipush 0
   // 009b: aconst_null
   // 009c: aconst_null
   // 009d: aconst_null
   // 009e: bipush 0
   // 009f: bipush 0
   // 00a0: bipush 0
   // 00a1: bipush 0
   // 00a2: bipush 0
   // 00a3: bipush 0
   // 00a4: bipush 0
   // 00a5: bipush 0
   // 00a6: bipush 0
   // 00a7: bipush 0
   // 00a8: bipush -1
   // 00a9: bipush -1
   // 00aa: bipush -1
   // 00ab: sipush 1023
   // 00ae: aconst_null
   // 00af: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 00b2: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 00b5: astore 7
   // 00b7: aload 0
   // 00b8: ldc_w "look: the defaults are today's look (dark, rounded square, flare 2, 100 percent, normal motion, everything shown)"
   // 00bb: aload 7
   // 00bd: invokevirtual com/auralys/desktop/island/IslandConfig.getTheme ()Lcom/auralys/desktop/island/IslandThemeMode;
   // 00c0: getstatic com/auralys/desktop/island/IslandThemeMode.GELAP Lcom/auralys/desktop/island/IslandThemeMode;
   // 00c3: if_acmpne 0188
   // 00c6: aload 7
   // 00c8: invokevirtual com/auralys/desktop/island/IslandConfig.getCover ()Lcom/auralys/desktop/island/IslandCoverShape;
   // 00cb: getstatic com/auralys/desktop/island/IslandCoverShape.BULAT Lcom/auralys/desktop/island/IslandCoverShape;
   // 00ce: if_acmpne 0188
   // 00d1: aload 7
   // 00d3: invokevirtual com/auralys/desktop/island/IslandConfig.getFlare ()I
   // 00d6: bipush 2
   // 00d7: if_icmpne 0188
   // 00da: aload 7
   // 00dc: invokevirtual com/auralys/desktop/island/IslandConfig.getFlareFactor ()F
   // 00df: fconst_1
   // 00e0: fcmpg
   // 00e1: ifne 00e8
   // 00e4: bipush 1
   // 00e5: goto 00e9
   // 00e8: bipush 0
   // 00e9: ifeq 0188
   // 00ec: aload 7
   // 00ee: invokevirtual com/auralys/desktop/island/IslandConfig.getOpacityPct ()I
   // 00f1: bipush 100
   // 00f3: if_icmpne 0188
   // 00f6: aload 7
   // 00f8: invokevirtual com/auralys/desktop/island/IslandConfig.getAnim ()I
   // 00fb: bipush 2
   // 00fc: if_icmpne 0188
   // 00ff: aload 7
   // 0101: invokevirtual com/auralys/desktop/island/IslandConfig.getAnimStiffnessFactor ()F
   // 0104: fconst_1
   // 0105: fcmpg
   // 0106: ifne 010d
   // 0109: bipush 1
   // 010a: goto 010e
   // 010d: bipush 0
   // 010e: ifeq 0188
   // 0111: aload 7
   // 0113: invokevirtual com/auralys/desktop/island/IslandConfig.getShowCover ()Z
   // 0116: ifeq 0188
   // 0119: aload 7
   // 011b: invokevirtual com/auralys/desktop/island/IslandConfig.getShowArtist ()Z
   // 011e: ifeq 0188
   // 0121: aload 7
   // 0123: invokevirtual com/auralys/desktop/island/IslandConfig.getShowProgress ()Z
   // 0126: ifeq 0188
   // 0129: aload 7
   // 012b: invokevirtual com/auralys/desktop/island/IslandConfig.getShowLyric ()Z
   // 012e: ifeq 0188
   // 0131: aload 7
   // 0133: invokevirtual com/auralys/desktop/island/IslandConfig.getShowHeart ()Z
   // 0136: ifeq 0188
   // 0139: aload 7
   // 013b: invokevirtual com/auralys/desktop/island/IslandConfig.getShowBars ()Z
   // 013e: ifeq 0188
   // 0141: aload 7
   // 0143: invokevirtual com/auralys/desktop/island/IslandConfig.getShowDots ()Z
   // 0146: ifeq 0188
   // 0149: aload 7
   // 014b: invokevirtual com/auralys/desktop/island/IslandConfig.getBars ()Lcom/auralys/desktop/island/IslandBarsStyle;
   // 014e: getstatic com/auralys/desktop/island/IslandBarsStyle.BATANG Lcom/auralys/desktop/island/IslandBarsStyle;
   // 0151: if_acmpne 0188
   // 0154: aload 7
   // 0156: invokevirtual com/auralys/desktop/island/IslandConfig.getProgress ()Lcom/auralys/desktop/island/IslandProgressStyle;
   // 0159: getstatic com/auralys/desktop/island/IslandProgressStyle.TIPIS Lcom/auralys/desktop/island/IslandProgressStyle;
   // 015c: if_acmpne 0188
   // 015f: aload 7
   // 0161: invokevirtual com/auralys/desktop/island/IslandConfig.getAccent ()Lcom/auralys/desktop/island/IslandAccent;
   // 0164: getstatic com/auralys/desktop/island/IslandAccent.PUTIH Lcom/auralys/desktop/island/IslandAccent;
   // 0167: if_acmpne 0188
   // 016a: aload 7
   // 016c: invokevirtual com/auralys/desktop/island/IslandConfig.getScale ()F
   // 016f: fconst_1
   // 0170: fcmpg
   // 0171: ifne 0178
   // 0174: bipush 1
   // 0175: goto 0179
   // 0178: bipush 0
   // 0179: ifeq 0188
   // 017c: aload 7
   // 017e: invokevirtual com/auralys/desktop/island/IslandConfig.getTopOffsetDp ()I
   // 0181: ifne 0188
   // 0184: bipush 1
   // 0185: goto 0189
   // 0188: bipush 0
   // 0189: aload 7
   // 018b: invokevirtual com/auralys/desktop/island/IslandConfig.toString ()Ljava/lang/String;
   // 018e: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0191: aload 0
   // 0192: ldc_w "look: the defaults of habits are today's (120 ms / 600 ms, never hides on pause, all toasts, left click pins, middle toggles, wheel is the volume)"
   // 0195: aload 7
   // 0197: invokevirtual com/auralys/desktop/island/IslandConfig.getOpenMs ()J
   // 019a: ldc2_w 120
   // 019d: lcmp
   // 019e: ifne 020a
   // 01a1: aload 7
   // 01a3: invokevirtual com/auralys/desktop/island/IslandConfig.getCloseMs ()J
   // 01a6: ldc2_w 600
   // 01a9: lcmp
   // 01aa: ifne 020a
   // 01ad: aload 7
   // 01af: invokevirtual com/auralys/desktop/island/IslandConfig.getPauseHideSec ()I
   // 01b2: ifne 020a
   // 01b5: aload 7
   // 01b7: invokevirtual com/auralys/desktop/island/IslandConfig.getOnlyPlaying ()Z
   // 01ba: ifne 020a
   // 01bd: aload 7
   // 01bf: invokevirtual com/auralys/desktop/island/IslandConfig.getToastSong ()Z
   // 01c2: ifeq 020a
   // 01c5: aload 7
   // 01c7: invokevirtual com/auralys/desktop/island/IslandConfig.getToastVolume ()Z
   // 01ca: ifeq 020a
   // 01cd: aload 7
   // 01cf: invokevirtual com/auralys/desktop/island/IslandConfig.getToastSync ()Z
   // 01d2: ifeq 020a
   // 01d5: aload 7
   // 01d7: invokevirtual com/auralys/desktop/island/IslandConfig.getToastDownload ()Z
   // 01da: ifeq 020a
   // 01dd: aload 7
   // 01df: invokevirtual com/auralys/desktop/island/IslandConfig.getToastSleep ()Z
   // 01e2: ifeq 020a
   // 01e5: aload 7
   // 01e7: invokevirtual com/auralys/desktop/island/IslandConfig.getClickLeft ()I
   // 01ea: ifne 020a
   // 01ed: aload 7
   // 01ef: invokevirtual com/auralys/desktop/island/IslandConfig.getClickMid ()I
   // 01f2: ifne 020a
   // 01f5: aload 7
   // 01f7: invokevirtual com/auralys/desktop/island/IslandConfig.getWheel ()I
   // 01fa: ifne 020a
   // 01fd: aload 7
   // 01ff: invokevirtual com/auralys/desktop/island/IslandConfig.getSpinSpeed ()I
   // 0202: bipush 1
   // 0203: if_icmpne 020a
   // 0206: bipush 1
   // 0207: goto 020b
   // 020a: bipush 0
   // 020b: aconst_null
   // 020c: bipush 4
   // 020d: aconst_null
   // 020e: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0211: aload 0
   // 0212: ldc_w "look: the old presets are still 85 / 100 / 120 percent and the exact size wins over them"
   // 0215: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 0218: new com/auralys/desktop/Settings
   // 021b: dup
   // 021c: aconst_null
   // 021d: aconst_null
   // 021e: fconst_0
   // 021f: aconst_null
   // 0220: bipush 0
   // 0221: bipush 0
   // 0222: bipush 0
   // 0223: bipush 0
   // 0224: fconst_0
   // 0225: aconst_null
   // 0226: fconst_0
   // 0227: bipush 0
   // 0228: bipush 0
   // 0229: aconst_null
   // 022a: aconst_null
   // 022b: bipush 0
   // 022c: bipush 0
   // 022d: bipush 0
   // 022e: aconst_null
   // 022f: aconst_null
   // 0230: bipush 0
   // 0231: aconst_null
   // 0232: aconst_null
   // 0233: bipush 0
   // 0234: bipush 0
   // 0235: aconst_null
   // 0236: bipush 0
   // 0237: bipush 0
   // 0238: bipush 0
   // 0239: bipush 0
   // 023a: bipush 0
   // 023b: bipush 0
   // 023c: bipush 0
   // 023d: bipush 0
   // 023e: bipush 0
   // 023f: bipush 0
   // 0240: bipush 0
   // 0241: bipush 0
   // 0242: bipush 0
   // 0243: bipush 0
   // 0244: aconst_null
   // 0245: bipush 0
   // 0246: bipush 0
   // 0247: aconst_null
   // 0248: aconst_null
   // 0249: bipush 0
   // 024a: bipush 0
   // 024b: bipush 0
   // 024c: bipush 0
   // 024d: bipush 0
   // 024e: bipush 0
   // 024f: bipush 0
   // 0250: bipush 0
   // 0251: bipush 0
   // 0252: bipush 0
   // 0253: bipush 0
   // 0254: bipush 0
   // 0255: bipush 0
   // 0256: bipush 0
   // 0257: bipush 0
   // 0258: bipush 0
   // 0259: bipush 0
   // 025a: bipush 0
   // 025b: bipush 0
   // 025c: bipush 0
   // 025d: bipush 0
   // 025e: bipush 0
   // 025f: bipush 0
   // 0260: bipush 0
   // 0261: aconst_null
   // 0262: bipush 0
   // 0263: bipush 0
   // 0264: bipush 0
   // 0265: bipush 0
   // 0266: bipush 0
   // 0267: bipush 0
   // 0268: aconst_null
   // 0269: aconst_null
   // 026a: bipush 0
   // 026b: bipush 0
   // 026c: bipush 0
   // 026d: bipush 0
   // 026e: bipush 0
   // 026f: bipush 0
   // 0270: bipush 0
   // 0271: bipush 0
   // 0272: bipush 0
   // 0273: bipush 0
   // 0274: bipush 0
   // 0275: bipush 0
   // 0276: bipush 0
   // 0277: bipush 0
   // 0278: bipush 0
   // 0279: aconst_null
   // 027a: aconst_null
   // 027b: aconst_null
   // 027c: bipush 0
   // 027d: bipush 0
   // 027e: bipush 0
   // 027f: bipush 0
   // 0280: bipush 0
   // 0281: bipush 0
   // 0282: bipush 0
   // 0283: bipush 0
   // 0284: bipush 0
   // 0285: bipush 0
   // 0286: bipush -1
   // 0287: bipush -1
   // 0288: sipush -257
   // 028b: sipush 1023
   // 028e: aconst_null
   // 028f: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0292: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 0295: invokevirtual com/auralys/desktop/island/IslandConfig.getScale ()F
   // 0298: ldc_w 0.85
   // 029b: fcmpg
   // 029c: ifne 02a3
   // 029f: bipush 1
   // 02a0: goto 02a4
   // 02a3: bipush 0
   // 02a4: ifeq 066d
   // 02a7: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 02aa: new com/auralys/desktop/Settings
   // 02ad: dup
   // 02ae: aconst_null
   // 02af: aconst_null
   // 02b0: fconst_0
   // 02b1: aconst_null
   // 02b2: bipush 0
   // 02b3: bipush 0
   // 02b4: bipush 0
   // 02b5: bipush 0
   // 02b6: fconst_0
   // 02b7: aconst_null
   // 02b8: fconst_0
   // 02b9: bipush 0
   // 02ba: bipush 0
   // 02bb: aconst_null
   // 02bc: aconst_null
   // 02bd: bipush 0
   // 02be: bipush 0
   // 02bf: bipush 0
   // 02c0: aconst_null
   // 02c1: aconst_null
   // 02c2: bipush 0
   // 02c3: aconst_null
   // 02c4: aconst_null
   // 02c5: bipush 0
   // 02c6: bipush 0
   // 02c7: aconst_null
   // 02c8: bipush 0
   // 02c9: bipush 0
   // 02ca: bipush 0
   // 02cb: bipush 0
   // 02cc: bipush 0
   // 02cd: bipush 0
   // 02ce: bipush 0
   // 02cf: bipush 0
   // 02d0: bipush 0
   // 02d1: bipush 0
   // 02d2: bipush 0
   // 02d3: bipush 0
   // 02d4: bipush 0
   // 02d5: bipush 0
   // 02d6: aconst_null
   // 02d7: bipush 0
   // 02d8: bipush 0
   // 02d9: aconst_null
   // 02da: aconst_null
   // 02db: bipush 0
   // 02dc: bipush 0
   // 02dd: bipush 0
   // 02de: bipush 0
   // 02df: bipush 0
   // 02e0: bipush 0
   // 02e1: bipush 0
   // 02e2: bipush 0
   // 02e3: bipush 0
   // 02e4: bipush 0
   // 02e5: bipush 0
   // 02e6: bipush 0
   // 02e7: bipush 0
   // 02e8: bipush 0
   // 02e9: bipush 0
   // 02ea: bipush 0
   // 02eb: bipush 0
   // 02ec: bipush 0
   // 02ed: bipush 0
   // 02ee: bipush 0
   // 02ef: bipush 0
   // 02f0: bipush 0
   // 02f1: bipush 0
   // 02f2: bipush 0
   // 02f3: aconst_null
   // 02f4: bipush 0
   // 02f5: bipush 0
   // 02f6: bipush 2
   // 02f7: bipush 0
   // 02f8: bipush 0
   // 02f9: bipush 0
   // 02fa: aconst_null
   // 02fb: aconst_null
   // 02fc: bipush 0
   // 02fd: bipush 0
   // 02fe: bipush 0
   // 02ff: bipush 0
   // 0300: bipush 0
   // 0301: bipush 0
   // 0302: bipush 0
   // 0303: bipush 0
   // 0304: bipush 0
   // 0305: bipush 0
   // 0306: bipush 0
   // 0307: bipush 0
   // 0308: bipush 0
   // 0309: bipush 0
   // 030a: bipush 0
   // 030b: aconst_null
   // 030c: aconst_null
   // 030d: aconst_null
   // 030e: bipush 0
   // 030f: bipush 0
   // 0310: bipush 0
   // 0311: bipush 0
   // 0312: bipush 0
   // 0313: bipush 0
   // 0314: bipush 0
   // 0315: bipush 0
   // 0316: bipush 0
   // 0317: bipush 0
   // 0318: bipush -1
   // 0319: bipush -1
   // 031a: sipush -257
   // 031d: sipush 1023
   // 0320: aconst_null
   // 0321: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0324: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 0327: invokevirtual com/auralys/desktop/island/IslandConfig.getScale ()F
   // 032a: ldc_w 1.2
   // 032d: fcmpg
   // 032e: ifne 0335
   // 0331: bipush 1
   // 0332: goto 0336
   // 0335: bipush 0
   // 0336: ifeq 066d
   // 0339: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 033c: new com/auralys/desktop/Settings
   // 033f: dup
   // 0340: aconst_null
   // 0341: aconst_null
   // 0342: fconst_0
   // 0343: aconst_null
   // 0344: bipush 0
   // 0345: bipush 0
   // 0346: bipush 0
   // 0347: bipush 0
   // 0348: fconst_0
   // 0349: aconst_null
   // 034a: fconst_0
   // 034b: bipush 0
   // 034c: bipush 0
   // 034d: aconst_null
   // 034e: aconst_null
   // 034f: bipush 0
   // 0350: bipush 0
   // 0351: bipush 0
   // 0352: aconst_null
   // 0353: aconst_null
   // 0354: bipush 0
   // 0355: aconst_null
   // 0356: aconst_null
   // 0357: bipush 0
   // 0358: bipush 0
   // 0359: aconst_null
   // 035a: bipush 0
   // 035b: bipush 0
   // 035c: bipush 0
   // 035d: bipush 0
   // 035e: bipush 0
   // 035f: bipush 0
   // 0360: bipush 0
   // 0361: bipush 0
   // 0362: bipush 0
   // 0363: bipush 0
   // 0364: bipush 0
   // 0365: bipush 0
   // 0366: bipush 0
   // 0367: bipush 0
   // 0368: aconst_null
   // 0369: bipush 0
   // 036a: bipush 0
   // 036b: aconst_null
   // 036c: aconst_null
   // 036d: bipush 0
   // 036e: bipush 0
   // 036f: bipush 0
   // 0370: bipush 0
   // 0371: bipush 0
   // 0372: bipush 0
   // 0373: bipush 0
   // 0374: bipush 0
   // 0375: bipush 0
   // 0376: bipush 0
   // 0377: bipush 0
   // 0378: bipush 0
   // 0379: bipush 0
   // 037a: bipush 0
   // 037b: bipush 0
   // 037c: bipush 0
   // 037d: bipush 0
   // 037e: bipush 0
   // 037f: bipush 0
   // 0380: bipush 0
   // 0381: bipush 0
   // 0382: bipush 0
   // 0383: bipush 0
   // 0384: bipush 0
   // 0385: aconst_null
   // 0386: bipush 0
   // 0387: bipush 0
   // 0388: bipush 2
   // 0389: bipush 0
   // 038a: bipush 0
   // 038b: bipush 0
   // 038c: aconst_null
   // 038d: aconst_null
   // 038e: bipush 0
   // 038f: bipush 70
   // 0391: bipush 0
   // 0392: bipush 0
   // 0393: bipush 0
   // 0394: bipush 0
   // 0395: bipush 0
   // 0396: bipush 0
   // 0397: bipush 0
   // 0398: bipush 0
   // 0399: bipush 0
   // 039a: bipush 0
   // 039b: bipush 0
   // 039c: bipush 0
   // 039d: bipush 0
   // 039e: aconst_null
   // 039f: aconst_null
   // 03a0: aconst_null
   // 03a1: bipush 0
   // 03a2: bipush 0
   // 03a3: bipush 0
   // 03a4: bipush 0
   // 03a5: bipush 0
   // 03a6: bipush 0
   // 03a7: bipush 0
   // 03a8: bipush 0
   // 03a9: bipush 0
   // 03aa: bipush 0
   // 03ab: bipush -1
   // 03ac: bipush -1
   // 03ad: ldc_w -33025
   // 03b0: sipush 1023
   // 03b3: aconst_null
   // 03b4: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 03b7: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 03ba: invokevirtual com/auralys/desktop/island/IslandConfig.getScale ()F
   // 03bd: ldc_w 0.7
   // 03c0: fcmpg
   // 03c1: ifne 03c8
   // 03c4: bipush 1
   // 03c5: goto 03c9
   // 03c8: bipush 0
   // 03c9: ifeq 066d
   // 03cc: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 03cf: new com/auralys/desktop/Settings
   // 03d2: dup
   // 03d3: aconst_null
   // 03d4: aconst_null
   // 03d5: fconst_0
   // 03d6: aconst_null
   // 03d7: bipush 0
   // 03d8: bipush 0
   // 03d9: bipush 0
   // 03da: bipush 0
   // 03db: fconst_0
   // 03dc: aconst_null
   // 03dd: fconst_0
   // 03de: bipush 0
   // 03df: bipush 0
   // 03e0: aconst_null
   // 03e1: aconst_null
   // 03e2: bipush 0
   // 03e3: bipush 0
   // 03e4: bipush 0
   // 03e5: aconst_null
   // 03e6: aconst_null
   // 03e7: bipush 0
   // 03e8: aconst_null
   // 03e9: aconst_null
   // 03ea: bipush 0
   // 03eb: bipush 0
   // 03ec: aconst_null
   // 03ed: bipush 0
   // 03ee: bipush 0
   // 03ef: bipush 0
   // 03f0: bipush 0
   // 03f1: bipush 0
   // 03f2: bipush 0
   // 03f3: bipush 0
   // 03f4: bipush 0
   // 03f5: bipush 0
   // 03f6: bipush 0
   // 03f7: bipush 0
   // 03f8: bipush 0
   // 03f9: bipush 0
   // 03fa: bipush 0
   // 03fb: aconst_null
   // 03fc: bipush 0
   // 03fd: bipush 0
   // 03fe: aconst_null
   // 03ff: aconst_null
   // 0400: bipush 0
   // 0401: bipush 0
   // 0402: bipush 0
   // 0403: bipush 0
   // 0404: bipush 0
   // 0405: bipush 0
   // 0406: bipush 0
   // 0407: bipush 0
   // 0408: bipush 0
   // 0409: bipush 0
   // 040a: bipush 0
   // 040b: bipush 0
   // 040c: bipush 0
   // 040d: bipush 0
   // 040e: bipush 0
   // 040f: bipush 0
   // 0410: bipush 0
   // 0411: bipush 0
   // 0412: bipush 0
   // 0413: bipush 0
   // 0414: bipush 0
   // 0415: bipush 0
   // 0416: bipush 0
   // 0417: bipush 0
   // 0418: aconst_null
   // 0419: bipush 0
   // 041a: bipush 0
   // 041b: bipush 0
   // 041c: bipush 0
   // 041d: bipush 0
   // 041e: bipush 0
   // 041f: aconst_null
   // 0420: aconst_null
   // 0421: bipush 0
   // 0422: sipush 140
   // 0425: bipush 0
   // 0426: bipush 0
   // 0427: bipush 0
   // 0428: bipush 0
   // 0429: bipush 0
   // 042a: bipush 0
   // 042b: bipush 0
   // 042c: bipush 0
   // 042d: bipush 0
   // 042e: bipush 0
   // 042f: bipush 0
   // 0430: bipush 0
   // 0431: bipush 0
   // 0432: aconst_null
   // 0433: aconst_null
   // 0434: aconst_null
   // 0435: bipush 0
   // 0436: bipush 0
   // 0437: bipush 0
   // 0438: bipush 0
   // 0439: bipush 0
   // 043a: bipush 0
   // 043b: bipush 0
   // 043c: bipush 0
   // 043d: bipush 0
   // 043e: bipush 0
   // 043f: bipush -1
   // 0440: bipush -1
   // 0441: ldc_w -32769
   // 0444: sipush 1023
   // 0447: aconst_null
   // 0448: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 044b: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 044e: invokevirtual com/auralys/desktop/island/IslandConfig.getScale ()F
   // 0451: ldc_w 1.4
   // 0454: fcmpg
   // 0455: ifne 045c
   // 0458: bipush 1
   // 0459: goto 045d
   // 045c: bipush 0
   // 045d: ifeq 066d
   // 0460: new com/auralys/desktop/Settings
   // 0463: dup
   // 0464: aconst_null
   // 0465: aconst_null
   // 0466: fconst_0
   // 0467: aconst_null
   // 0468: bipush 0
   // 0469: bipush 0
   // 046a: bipush 0
   // 046b: bipush 0
   // 046c: fconst_0
   // 046d: aconst_null
   // 046e: fconst_0
   // 046f: bipush 0
   // 0470: bipush 0
   // 0471: aconst_null
   // 0472: aconst_null
   // 0473: bipush 0
   // 0474: bipush 0
   // 0475: bipush 0
   // 0476: aconst_null
   // 0477: aconst_null
   // 0478: bipush 0
   // 0479: aconst_null
   // 047a: aconst_null
   // 047b: bipush 0
   // 047c: bipush 0
   // 047d: aconst_null
   // 047e: bipush 0
   // 047f: bipush 0
   // 0480: bipush 0
   // 0481: bipush 0
   // 0482: bipush 0
   // 0483: bipush 0
   // 0484: bipush 0
   // 0485: bipush 0
   // 0486: bipush 0
   // 0487: bipush 0
   // 0488: bipush 0
   // 0489: bipush 0
   // 048a: bipush 0
   // 048b: bipush 0
   // 048c: aconst_null
   // 048d: bipush 0
   // 048e: bipush 0
   // 048f: aconst_null
   // 0490: aconst_null
   // 0491: bipush 0
   // 0492: bipush 0
   // 0493: bipush 0
   // 0494: bipush 0
   // 0495: bipush 0
   // 0496: bipush 0
   // 0497: bipush 0
   // 0498: bipush 0
   // 0499: bipush 0
   // 049a: bipush 0
   // 049b: bipush 0
   // 049c: bipush 0
   // 049d: bipush 0
   // 049e: bipush 0
   // 049f: bipush 0
   // 04a0: bipush 0
   // 04a1: bipush 0
   // 04a2: bipush 0
   // 04a3: bipush 0
   // 04a4: bipush 0
   // 04a5: bipush 0
   // 04a6: bipush 0
   // 04a7: bipush 0
   // 04a8: bipush 0
   // 04a9: aconst_null
   // 04aa: bipush 0
   // 04ab: bipush 0
   // 04ac: bipush 0
   // 04ad: bipush 0
   // 04ae: bipush 0
   // 04af: bipush 0
   // 04b0: aconst_null
   // 04b1: aconst_null
   // 04b2: bipush 0
   // 04b3: bipush 0
   // 04b4: bipush 0
   // 04b5: bipush 0
   // 04b6: bipush 0
   // 04b7: bipush 0
   // 04b8: bipush 0
   // 04b9: bipush 0
   // 04ba: bipush 0
   // 04bb: bipush 0
   // 04bc: bipush 0
   // 04bd: bipush 0
   // 04be: bipush 0
   // 04bf: bipush 0
   // 04c0: bipush 0
   // 04c1: aconst_null
   // 04c2: aconst_null
   // 04c3: aconst_null
   // 04c4: bipush 0
   // 04c5: bipush 0
   // 04c6: bipush 0
   // 04c7: bipush 0
   // 04c8: bipush 0
   // 04c9: bipush 0
   // 04ca: bipush 0
   // 04cb: bipush 0
   // 04cc: bipush 0
   // 04cd: bipush 0
   // 04ce: bipush -1
   // 04cf: bipush -1
   // 04d0: sipush -257
   // 04d3: sipush 1023
   // 04d6: aconst_null
   // 04d7: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 04da: invokestatic com/auralys/desktop/island/IslandSettingsKt.islandSizePercentOf (Lcom/auralys/desktop/Settings;)I
   // 04dd: bipush 85
   // 04df: if_icmpne 066d
   // 04e2: new com/auralys/desktop/Settings
   // 04e5: dup
   // 04e6: aconst_null
   // 04e7: aconst_null
   // 04e8: fconst_0
   // 04e9: aconst_null
   // 04ea: bipush 0
   // 04eb: bipush 0
   // 04ec: bipush 0
   // 04ed: bipush 0
   // 04ee: fconst_0
   // 04ef: aconst_null
   // 04f0: fconst_0
   // 04f1: bipush 0
   // 04f2: bipush 0
   // 04f3: aconst_null
   // 04f4: aconst_null
   // 04f5: bipush 0
   // 04f6: bipush 0
   // 04f7: bipush 0
   // 04f8: aconst_null
   // 04f9: aconst_null
   // 04fa: bipush 0
   // 04fb: aconst_null
   // 04fc: aconst_null
   // 04fd: bipush 0
   // 04fe: bipush 0
   // 04ff: aconst_null
   // 0500: bipush 0
   // 0501: bipush 0
   // 0502: bipush 0
   // 0503: bipush 0
   // 0504: bipush 0
   // 0505: bipush 0
   // 0506: bipush 0
   // 0507: bipush 0
   // 0508: bipush 0
   // 0509: bipush 0
   // 050a: bipush 0
   // 050b: bipush 0
   // 050c: bipush 0
   // 050d: bipush 0
   // 050e: aconst_null
   // 050f: bipush 0
   // 0510: bipush 0
   // 0511: aconst_null
   // 0512: aconst_null
   // 0513: bipush 0
   // 0514: bipush 0
   // 0515: bipush 0
   // 0516: bipush 0
   // 0517: bipush 0
   // 0518: bipush 0
   // 0519: bipush 0
   // 051a: bipush 0
   // 051b: bipush 0
   // 051c: bipush 0
   // 051d: bipush 0
   // 051e: bipush 0
   // 051f: bipush 0
   // 0520: bipush 0
   // 0521: bipush 0
   // 0522: bipush 0
   // 0523: bipush 0
   // 0524: bipush 0
   // 0525: bipush 0
   // 0526: bipush 0
   // 0527: bipush 0
   // 0528: bipush 0
   // 0529: bipush 0
   // 052a: bipush 0
   // 052b: aconst_null
   // 052c: bipush 0
   // 052d: bipush 0
   // 052e: bipush 1
   // 052f: bipush 0
   // 0530: bipush 0
   // 0531: bipush 0
   // 0532: aconst_null
   // 0533: aconst_null
   // 0534: bipush 0
   // 0535: bipush 0
   // 0536: bipush 0
   // 0537: bipush 0
   // 0538: bipush 0
   // 0539: bipush 0
   // 053a: bipush 0
   // 053b: bipush 0
   // 053c: bipush 0
   // 053d: bipush 0
   // 053e: bipush 0
   // 053f: bipush 0
   // 0540: bipush 0
   // 0541: bipush 0
   // 0542: bipush 0
   // 0543: aconst_null
   // 0544: aconst_null
   // 0545: aconst_null
   // 0546: bipush 0
   // 0547: bipush 0
   // 0548: bipush 0
   // 0549: bipush 0
   // 054a: bipush 0
   // 054b: bipush 0
   // 054c: bipush 0
   // 054d: bipush 0
   // 054e: bipush 0
   // 054f: bipush 0
   // 0550: bipush -1
   // 0551: bipush -1
   // 0552: sipush -257
   // 0555: sipush 1023
   // 0558: aconst_null
   // 0559: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 055c: invokestatic com/auralys/desktop/island/IslandSettingsKt.islandSizePercentOf (Lcom/auralys/desktop/Settings;)I
   // 055f: bipush 100
   // 0561: if_icmpne 066d
   // 0564: new com/auralys/desktop/Settings
   // 0567: dup
   // 0568: aconst_null
   // 0569: aconst_null
   // 056a: fconst_0
   // 056b: aconst_null
   // 056c: bipush 0
   // 056d: bipush 0
   // 056e: bipush 0
   // 056f: bipush 0
   // 0570: fconst_0
   // 0571: aconst_null
   // 0572: fconst_0
   // 0573: bipush 0
   // 0574: bipush 0
   // 0575: aconst_null
   // 0576: aconst_null
   // 0577: bipush 0
   // 0578: bipush 0
   // 0579: bipush 0
   // 057a: aconst_null
   // 057b: aconst_null
   // 057c: bipush 0
   // 057d: aconst_null
   // 057e: aconst_null
   // 057f: bipush 0
   // 0580: bipush 0
   // 0581: aconst_null
   // 0582: bipush 0
   // 0583: bipush 0
   // 0584: bipush 0
   // 0585: bipush 0
   // 0586: bipush 0
   // 0587: bipush 0
   // 0588: bipush 0
   // 0589: bipush 0
   // 058a: bipush 0
   // 058b: bipush 0
   // 058c: bipush 0
   // 058d: bipush 0
   // 058e: bipush 0
   // 058f: bipush 0
   // 0590: aconst_null
   // 0591: bipush 0
   // 0592: bipush 0
   // 0593: aconst_null
   // 0594: aconst_null
   // 0595: bipush 0
   // 0596: bipush 0
   // 0597: bipush 0
   // 0598: bipush 0
   // 0599: bipush 0
   // 059a: bipush 0
   // 059b: bipush 0
   // 059c: bipush 0
   // 059d: bipush 0
   // 059e: bipush 0
   // 059f: bipush 0
   // 05a0: bipush 0
   // 05a1: bipush 0
   // 05a2: bipush 0
   // 05a3: bipush 0
   // 05a4: bipush 0
   // 05a5: bipush 0
   // 05a6: bipush 0
   // 05a7: bipush 0
   // 05a8: bipush 0
   // 05a9: bipush 0
   // 05aa: bipush 0
   // 05ab: bipush 0
   // 05ac: bipush 0
   // 05ad: aconst_null
   // 05ae: bipush 0
   // 05af: bipush 0
   // 05b0: bipush 2
   // 05b1: bipush 0
   // 05b2: bipush 0
   // 05b3: bipush 0
   // 05b4: aconst_null
   // 05b5: aconst_null
   // 05b6: bipush 0
   // 05b7: bipush 0
   // 05b8: bipush 0
   // 05b9: bipush 0
   // 05ba: bipush 0
   // 05bb: bipush 0
   // 05bc: bipush 0
   // 05bd: bipush 0
   // 05be: bipush 0
   // 05bf: bipush 0
   // 05c0: bipush 0
   // 05c1: bipush 0
   // 05c2: bipush 0
   // 05c3: bipush 0
   // 05c4: bipush 0
   // 05c5: aconst_null
   // 05c6: aconst_null
   // 05c7: aconst_null
   // 05c8: bipush 0
   // 05c9: bipush 0
   // 05ca: bipush 0
   // 05cb: bipush 0
   // 05cc: bipush 0
   // 05cd: bipush 0
   // 05ce: bipush 0
   // 05cf: bipush 0
   // 05d0: bipush 0
   // 05d1: bipush 0
   // 05d2: bipush -1
   // 05d3: bipush -1
   // 05d4: sipush -257
   // 05d7: sipush 1023
   // 05da: aconst_null
   // 05db: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 05de: invokestatic com/auralys/desktop/island/IslandSettingsKt.islandSizePercentOf (Lcom/auralys/desktop/Settings;)I
   // 05e1: bipush 120
   // 05e3: if_icmpne 066d
   // 05e6: new com/auralys/desktop/Settings
   // 05e9: dup
   // 05ea: aconst_null
   // 05eb: aconst_null
   // 05ec: fconst_0
   // 05ed: aconst_null
   // 05ee: bipush 0
   // 05ef: bipush 0
   // 05f0: bipush 0
   // 05f1: bipush 0
   // 05f2: fconst_0
   // 05f3: aconst_null
   // 05f4: fconst_0
   // 05f5: bipush 0
   // 05f6: bipush 0
   // 05f7: aconst_null
   // 05f8: aconst_null
   // 05f9: bipush 0
   // 05fa: bipush 0
   // 05fb: bipush 0
   // 05fc: aconst_null
   // 05fd: aconst_null
   // 05fe: bipush 0
   // 05ff: aconst_null
   // 0600: aconst_null
   // 0601: bipush 0
   // 0602: bipush 0
   // 0603: aconst_null
   // 0604: bipush 0
   // 0605: bipush 0
   // 0606: bipush 0
   // 0607: bipush 0
   // 0608: bipush 0
   // 0609: bipush 0
   // 060a: bipush 0
   // 060b: bipush 0
   // 060c: bipush 0
   // 060d: bipush 0
   // 060e: bipush 0
   // 060f: bipush 0
   // 0610: bipush 0
   // 0611: bipush 0
   // 0612: aconst_null
   // 0613: bipush 0
   // 0614: bipush 0
   // 0615: aconst_null
   // 0616: aconst_null
   // 0617: bipush 0
   // 0618: bipush 0
   // 0619: bipush 0
   // 061a: bipush 0
   // 061b: bipush 0
   // 061c: bipush 0
   // 061d: bipush 0
   // 061e: bipush 0
   // 061f: bipush 0
   // 0620: bipush 0
   // 0621: bipush 0
   // 0622: bipush 0
   // 0623: bipush 0
   // 0624: bipush 0
   // 0625: bipush 0
   // 0626: bipush 0
   // 0627: bipush 0
   // 0628: bipush 0
   // 0629: bipush 0
   // 062a: bipush 0
   // 062b: bipush 0
   // 062c: bipush 0
   // 062d: bipush 0
   // 062e: bipush 0
   // 062f: aconst_null
   // 0630: bipush 0
   // 0631: bipush 0
   // 0632: bipush 0
   // 0633: bipush 0
   // 0634: bipush 0
   // 0635: bipush 0
   // 0636: aconst_null
   // 0637: aconst_null
   // 0638: bipush 0
   // 0639: bipush 95
   // 063b: bipush 0
   // 063c: bipush 0
   // 063d: bipush 0
   // 063e: bipush 0
   // 063f: bipush 0
   // 0640: bipush 0
   // 0641: bipush 0
   // 0642: bipush 0
   // 0643: bipush 0
   // 0644: bipush 0
   // 0645: bipush 0
   // 0646: bipush 0
   // 0647: bipush 0
   // 0648: aconst_null
   // 0649: aconst_null
   // 064a: aconst_null
   // 064b: bipush 0
   // 064c: bipush 0
   // 064d: bipush 0
   // 064e: bipush 0
   // 064f: bipush 0
   // 0650: bipush 0
   // 0651: bipush 0
   // 0652: bipush 0
   // 0653: bipush 0
   // 0654: bipush 0
   // 0655: bipush -1
   // 0656: bipush -1
   // 0657: ldc_w -32769
   // 065a: sipush 1023
   // 065d: aconst_null
   // 065e: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0661: invokestatic com/auralys/desktop/island/IslandSettingsKt.islandSizePercentOf (Lcom/auralys/desktop/Settings;)I
   // 0664: bipush 95
   // 0666: if_icmpne 066d
   // 0669: bipush 1
   // 066a: goto 066e
   // 066d: bipush 0
   // 066e: aconst_null
   // 066f: bipush 4
   // 0670: aconst_null
   // 0671: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0674: nop
   // 0675: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0678: pop
   // 0679: bipush 0
   // 067a: istore 6
   // 067c: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 067f: new com/auralys/desktop/Settings
   // 0682: dup
   // 0683: aconst_null
   // 0684: aconst_null
   // 0685: fconst_0
   // 0686: aconst_null
   // 0687: bipush 0
   // 0688: bipush 0
   // 0689: bipush 0
   // 068a: bipush 0
   // 068b: fconst_0
   // 068c: aconst_null
   // 068d: fconst_0
   // 068e: bipush 0
   // 068f: bipush 0
   // 0690: aconst_null
   // 0691: aconst_null
   // 0692: bipush 0
   // 0693: bipush 0
   // 0694: bipush 0
   // 0695: aconst_null
   // 0696: aconst_null
   // 0697: bipush 0
   // 0698: aconst_null
   // 0699: aconst_null
   // 069a: bipush 0
   // 069b: bipush 0
   // 069c: aconst_null
   // 069d: bipush 0
   // 069e: bipush 0
   // 069f: bipush 0
   // 06a0: bipush 0
   // 06a1: bipush 0
   // 06a2: bipush 0
   // 06a3: bipush 0
   // 06a4: bipush 0
   // 06a5: bipush 0
   // 06a6: bipush 0
   // 06a7: bipush 0
   // 06a8: bipush 0
   // 06a9: bipush 0
   // 06aa: bipush 0
   // 06ab: aconst_null
   // 06ac: bipush 0
   // 06ad: bipush 0
   // 06ae: aconst_null
   // 06af: aconst_null
   // 06b0: bipush 0
   // 06b1: bipush 0
   // 06b2: bipush 0
   // 06b3: bipush 0
   // 06b4: bipush 0
   // 06b5: bipush 0
   // 06b6: bipush 0
   // 06b7: bipush 0
   // 06b8: bipush 0
   // 06b9: bipush 0
   // 06ba: bipush 0
   // 06bb: bipush 0
   // 06bc: bipush 0
   // 06bd: bipush 0
   // 06be: bipush 0
   // 06bf: bipush 0
   // 06c0: bipush 0
   // 06c1: bipush 0
   // 06c2: bipush 0
   // 06c3: bipush 0
   // 06c4: bipush 0
   // 06c5: bipush 0
   // 06c6: bipush 0
   // 06c7: bipush 0
   // 06c8: aconst_null
   // 06c9: bipush 0
   // 06ca: bipush 0
   // 06cb: bipush 0
   // 06cc: bipush 0
   // 06cd: bipush 0
   // 06ce: bipush 0
   // 06cf: ldc_w "xyz"
   // 06d2: ldc_w "???"
   // 06d5: bipush 7
   // 06d7: sipush 999
   // 06da: bipush 99
   // 06dc: bipush 9
   // 06de: bipush 10
   // 06e0: bipush 1
   // 06e1: ldc_w 99999
   // 06e4: bipush -4
   // 06e6: bipush 0
   // 06e7: bipush 0
   // 06e8: bipush 0
   // 06e9: bipush 0
   // 06ea: bipush 0
   // 06eb: bipush 0
   // 06ec: bipush 0
   // 06ed: ldc_w ""
   // 06f0: ldc_w "no"
   // 06f3: ldc_w "no"
   // 06f6: bipush 9
   // 06f8: bipush 0
   // 06f9: bipush 0
   // 06fa: bipush 0
   // 06fb: bipush 0
   // 06fc: bipush 0
   // 06fd: bipush 9
   // 06ff: bipush -2
   // 0701: bipush 12
   // 0703: bipush 0
   // 0704: bipush -1
   // 0705: bipush -1
   // 0706: ldc_w 532680703
   // 0709: sipush 574
   // 070c: aconst_null
   // 070d: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0710: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 0713: astore 7
   // 0715: aload 0
   // 0716: ldc_w "look: wild numbers are held in range (size falls back to the preset, top 40, flare 2, opacity 80, open 40 ms, close 3000 ms, pause 0, motion 3, spin 2, clicks 0..2)"
   // 0719: aload 7
   // 071b: invokevirtual com/auralys/desktop/island/IslandConfig.getSizePct ()I
   // 071e: ifne 078e
   // 0721: aload 7
   // 0723: invokevirtual com/auralys/desktop/island/IslandConfig.getTopOffsetDp ()I
   // 0726: bipush 40
   // 0728: if_icmpne 078e
   // 072b: aload 7
   // 072d: invokevirtual com/auralys/desktop/island/IslandConfig.getFlare ()I
   // 0730: bipush 2
   // 0731: if_icmpne 078e
   // 0734: aload 7
   // 0736: invokevirtual com/auralys/desktop/island/IslandConfig.getOpacityPct ()I
   // 0739: bipush 80
   // 073b: if_icmpne 078e
   // 073e: aload 7
   // 0740: invokevirtual com/auralys/desktop/island/IslandConfig.getOpenMs ()J
   // 0743: ldc2_w 40
   // 0746: lcmp
   // 0747: ifne 078e
   // 074a: aload 7
   // 074c: invokevirtual com/auralys/desktop/island/IslandConfig.getCloseMs ()J
   // 074f: ldc2_w 3000
   // 0752: lcmp
   // 0753: ifne 078e
   // 0756: aload 7
   // 0758: invokevirtual com/auralys/desktop/island/IslandConfig.getPauseHideSec ()I
   // 075b: ifne 078e
   // 075e: aload 7
   // 0760: invokevirtual com/auralys/desktop/island/IslandConfig.getAnim ()I
   // 0763: bipush 3
   // 0764: if_icmpne 078e
   // 0767: aload 7
   // 0769: invokevirtual com/auralys/desktop/island/IslandConfig.getSpinSpeed ()I
   // 076c: bipush 2
   // 076d: if_icmpne 078e
   // 0770: aload 7
   // 0772: invokevirtual com/auralys/desktop/island/IslandConfig.getClickLeft ()I
   // 0775: bipush 2
   // 0776: if_icmpne 078e
   // 0779: aload 7
   // 077b: invokevirtual com/auralys/desktop/island/IslandConfig.getClickMid ()I
   // 077e: ifne 078e
   // 0781: aload 7
   // 0783: invokevirtual com/auralys/desktop/island/IslandConfig.getWheel ()I
   // 0786: bipush 2
   // 0787: if_icmpne 078e
   // 078a: bipush 1
   // 078b: goto 078f
   // 078e: bipush 0
   // 078f: aload 7
   // 0791: invokevirtual com/auralys/desktop/island/IslandConfig.toString ()Ljava/lang/String;
   // 0794: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 0797: aload 0
   // 0798: ldc_w "look: unknown words fall back to the default look"
   // 079b: aload 7
   // 079d: invokevirtual com/auralys/desktop/island/IslandConfig.getTheme ()Lcom/auralys/desktop/island/IslandThemeMode;
   // 07a0: getstatic com/auralys/desktop/island/IslandThemeMode.GELAP Lcom/auralys/desktop/island/IslandThemeMode;
   // 07a3: if_acmpne 07d6
   // 07a6: aload 7
   // 07a8: invokevirtual com/auralys/desktop/island/IslandConfig.getCover ()Lcom/auralys/desktop/island/IslandCoverShape;
   // 07ab: getstatic com/auralys/desktop/island/IslandCoverShape.BULAT Lcom/auralys/desktop/island/IslandCoverShape;
   // 07ae: if_acmpne 07d6
   // 07b1: aload 7
   // 07b3: invokevirtual com/auralys/desktop/island/IslandConfig.getBars ()Lcom/auralys/desktop/island/IslandBarsStyle;
   // 07b6: getstatic com/auralys/desktop/island/IslandBarsStyle.BATANG Lcom/auralys/desktop/island/IslandBarsStyle;
   // 07b9: if_acmpne 07d6
   // 07bc: aload 7
   // 07be: invokevirtual com/auralys/desktop/island/IslandConfig.getProgress ()Lcom/auralys/desktop/island/IslandProgressStyle;
   // 07c1: getstatic com/auralys/desktop/island/IslandProgressStyle.TIPIS Lcom/auralys/desktop/island/IslandProgressStyle;
   // 07c4: if_acmpne 07d6
   // 07c7: aload 7
   // 07c9: invokevirtual com/auralys/desktop/island/IslandConfig.getAccent ()Lcom/auralys/desktop/island/IslandAccent;
   // 07cc: getstatic com/auralys/desktop/island/IslandAccent.PUTIH Lcom/auralys/desktop/island/IslandAccent;
   // 07cf: if_acmpne 07d6
   // 07d2: bipush 1
   // 07d3: goto 07d7
   // 07d6: bipush 0
   // 07d7: aconst_null
   // 07d8: bipush 4
   // 07d9: aconst_null
   // 07da: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 07dd: aload 5
   // 07df: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 07e2: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 07e5: checkcast kotlinx/serialization/DeserializationStrategy
   // 07e8: aload 5
   // 07ea: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 07ed: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 07f0: checkcast kotlinx/serialization/SerializationStrategy
   // 07f3: new com/auralys/desktop/Settings
   // 07f6: dup
   // 07f7: aconst_null
   // 07f8: aconst_null
   // 07f9: fconst_0
   // 07fa: aconst_null
   // 07fb: bipush 0
   // 07fc: bipush 0
   // 07fd: bipush 0
   // 07fe: bipush 0
   // 07ff: fconst_0
   // 0800: aconst_null
   // 0801: fconst_0
   // 0802: bipush 0
   // 0803: bipush 0
   // 0804: aconst_null
   // 0805: aconst_null
   // 0806: bipush 0
   // 0807: bipush 0
   // 0808: bipush 0
   // 0809: aconst_null
   // 080a: aconst_null
   // 080b: bipush 0
   // 080c: aconst_null
   // 080d: aconst_null
   // 080e: bipush 0
   // 080f: bipush 0
   // 0810: aconst_null
   // 0811: bipush 0
   // 0812: bipush 0
   // 0813: bipush 0
   // 0814: bipush 0
   // 0815: bipush 0
   // 0816: bipush 0
   // 0817: bipush 0
   // 0818: bipush 0
   // 0819: bipush 0
   // 081a: bipush 0
   // 081b: bipush 0
   // 081c: bipush 0
   // 081d: bipush 0
   // 081e: bipush 0
   // 081f: aconst_null
   // 0820: bipush 0
   // 0821: bipush 0
   // 0822: aconst_null
   // 0823: aconst_null
   // 0824: bipush 0
   // 0825: bipush 0
   // 0826: bipush 0
   // 0827: bipush 0
   // 0828: bipush 0
   // 0829: bipush 0
   // 082a: bipush 0
   // 082b: bipush 0
   // 082c: bipush 0
   // 082d: bipush 0
   // 082e: bipush 0
   // 082f: bipush 0
   // 0830: bipush 0
   // 0831: bipush 0
   // 0832: bipush 0
   // 0833: bipush 0
   // 0834: bipush 0
   // 0835: bipush 0
   // 0836: bipush 0
   // 0837: bipush 0
   // 0838: bipush 0
   // 0839: bipush 0
   // 083a: bipush 0
   // 083b: bipush 0
   // 083c: aconst_null
   // 083d: bipush 0
   // 083e: bipush 0
   // 083f: bipush 0
   // 0840: bipush 0
   // 0841: bipush 0
   // 0842: bipush 0
   // 0843: ldc_w "SAMPUL"
   // 0846: ldc_w "PIRINGAN"
   // 0849: bipush 0
   // 084a: sipush 130
   // 084d: bipush 12
   // 084f: bipush 0
   // 0850: bipush 90
   // 0852: bipush 0
   // 0853: bipush 0
   // 0854: bipush 0
   // 0855: bipush 0
   // 0856: bipush 0
   // 0857: bipush 0
   // 0858: bipush 0
   // 0859: bipush 0
   // 085a: bipush 0
   // 085b: bipush 0
   // 085c: aconst_null
   // 085d: aconst_null
   // 085e: aconst_null
   // 085f: bipush 0
   // 0860: bipush 0
   // 0861: bipush 0
   // 0862: bipush 0
   // 0863: bipush 0
   // 0864: bipush 0
   // 0865: bipush 2
   // 0866: bipush 0
   // 0867: bipush 1
   // 0868: bipush 1
   // 0869: bipush -1
   // 086a: bipush -1
   // 086b: ldc_w -372737
   // 086e: sipush 191
   // 0871: aconst_null
   // 0872: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0875: invokevirtual kotlinx/serialization/json/Json.encodeToString (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
   // 0878: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 087b: checkcast com/auralys/desktop/Settings
   // 087e: astore 8
   // 0880: aload 0
   // 0881: ldc_w "look: the new keys survive a write and a read"
   // 0884: aload 8
   // 0886: invokevirtual com/auralys/desktop/Settings.getIslandTheme ()Ljava/lang/String;
   // 0889: ldc_w "SAMPUL"
   // 088c: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 088f: ifeq 08dd
   // 0892: aload 8
   // 0894: invokevirtual com/auralys/desktop/Settings.getIslandCover ()Ljava/lang/String;
   // 0897: ldc_w "PIRINGAN"
   // 089a: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 089d: ifeq 08dd
   // 08a0: aload 8
   // 08a2: invokevirtual com/auralys/desktop/Settings.getIslandSizePct ()I
   // 08a5: sipush 130
   // 08a8: if_icmpne 08dd
   // 08ab: aload 8
   // 08ad: invokevirtual com/auralys/desktop/Settings.getIslandTop ()I
   // 08b0: bipush 12
   // 08b2: if_icmpne 08dd
   // 08b5: aload 8
   // 08b7: invokevirtual com/auralys/desktop/Settings.getIslandOpacity ()I
   // 08ba: bipush 90
   // 08bc: if_icmpne 08dd
   // 08bf: aload 8
   // 08c1: invokevirtual com/auralys/desktop/Settings.getIslandClickLeft ()I
   // 08c4: bipush 2
   // 08c5: if_icmpne 08dd
   // 08c8: aload 8
   // 08ca: invokevirtual com/auralys/desktop/Settings.getIslandWheel ()I
   // 08cd: bipush 1
   // 08ce: if_icmpne 08dd
   // 08d1: aload 8
   // 08d3: invokevirtual com/auralys/desktop/Settings.getIslandOnlyPlaying ()Z
   // 08d6: ifeq 08dd
   // 08d9: bipush 1
   // 08da: goto 08de
   // 08dd: bipush 0
   // 08de: aconst_null
   // 08df: bipush 4
   // 08e0: aconst_null
   // 08e1: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 08e4: aload 5
   // 08e6: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 08e9: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 08ec: checkcast kotlinx/serialization/DeserializationStrategy
   // 08ef: ldc_w "{\"island\":1,\"islandStyle\":\"SATU_BARIS\"}"
   // 08f2: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
   // 08f5: checkcast com/auralys/desktop/Settings
   // 08f8: astore 9
   // 08fa: aload 0
   // 08fb: ldc_w "look: a settings file from before 1.9.5 gets the old look for every new key"
   // 08fe: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 0901: aload 9
   // 0903: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 0906: astore 10
   // 0908: astore 11
   // 090a: astore 12
   // 090c: bipush 0
   // 090d: istore 13
   // 090f: aload 10
   // 0911: invokevirtual com/auralys/desktop/island/IslandConfig.getTheme ()Lcom/auralys/desktop/island/IslandThemeMode;
   // 0914: getstatic com/auralys/desktop/island/IslandThemeMode.GELAP Lcom/auralys/desktop/island/IslandThemeMode;
   // 0917: if_acmpne 0944
   // 091a: aload 10
   // 091c: invokevirtual com/auralys/desktop/island/IslandConfig.getCover ()Lcom/auralys/desktop/island/IslandCoverShape;
   // 091f: getstatic com/auralys/desktop/island/IslandCoverShape.BULAT Lcom/auralys/desktop/island/IslandCoverShape;
   // 0922: if_acmpne 0944
   // 0925: aload 10
   // 0927: invokevirtual com/auralys/desktop/island/IslandConfig.getFlare ()I
   // 092a: bipush 2
   // 092b: if_icmpne 0944
   // 092e: aload 10
   // 0930: invokevirtual com/auralys/desktop/island/IslandConfig.getOpacityPct ()I
   // 0933: bipush 100
   // 0935: if_icmpne 0944
   // 0938: aload 10
   // 093a: invokevirtual com/auralys/desktop/island/IslandConfig.getShowBars ()Z
   // 093d: ifeq 0944
   // 0940: bipush 1
   // 0941: goto 0945
   // 0944: bipush 0
   // 0945: istore 14
   // 0947: aload 12
   // 0949: aload 11
   // 094b: iload 14
   // 094d: nop
   // 094e: ifeq 095f
   // 0951: aload 9
   // 0953: invokevirtual com/auralys/desktop/Settings.getIslandOpacity ()I
   // 0956: bipush 100
   // 0958: if_icmpne 095f
   // 095b: bipush 1
   // 095c: goto 0960
   // 095f: bipush 0
   // 0960: aconst_null
   // 0961: bipush 4
   // 0962: aconst_null
   // 0963: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0966: aload 0
   // 0967: ldc_w "look: the cover-and-app theme follows the app's own theme (dark app -> appDark, light app -> not)"
   // 096a: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 096d: new com/auralys/desktop/Settings
   // 0970: dup
   // 0971: aconst_null
   // 0972: ldc_w "DARK"
   // 0975: fconst_0
   // 0976: aconst_null
   // 0977: bipush 0
   // 0978: bipush 0
   // 0979: bipush 0
   // 097a: bipush 0
   // 097b: fconst_0
   // 097c: aconst_null
   // 097d: fconst_0
   // 097e: bipush 0
   // 097f: bipush 0
   // 0980: aconst_null
   // 0981: aconst_null
   // 0982: bipush 0
   // 0983: bipush 0
   // 0984: bipush 0
   // 0985: aconst_null
   // 0986: aconst_null
   // 0987: bipush 0
   // 0988: aconst_null
   // 0989: aconst_null
   // 098a: bipush 0
   // 098b: bipush 0
   // 098c: aconst_null
   // 098d: bipush 0
   // 098e: bipush 0
   // 098f: bipush 0
   // 0990: bipush 0
   // 0991: bipush 0
   // 0992: bipush 0
   // 0993: bipush 0
   // 0994: bipush 0
   // 0995: bipush 0
   // 0996: bipush 0
   // 0997: bipush 0
   // 0998: bipush 0
   // 0999: bipush 0
   // 099a: bipush 0
   // 099b: aconst_null
   // 099c: bipush 0
   // 099d: bipush 0
   // 099e: aconst_null
   // 099f: aconst_null
   // 09a0: bipush 0
   // 09a1: bipush 0
   // 09a2: bipush 0
   // 09a3: bipush 0
   // 09a4: bipush 0
   // 09a5: bipush 0
   // 09a6: bipush 0
   // 09a7: bipush 0
   // 09a8: bipush 0
   // 09a9: bipush 0
   // 09aa: bipush 0
   // 09ab: bipush 0
   // 09ac: bipush 0
   // 09ad: bipush 0
   // 09ae: bipush 0
   // 09af: bipush 0
   // 09b0: bipush 0
   // 09b1: bipush 0
   // 09b2: bipush 0
   // 09b3: bipush 0
   // 09b4: bipush 0
   // 09b5: bipush 0
   // 09b6: bipush 0
   // 09b7: bipush 0
   // 09b8: aconst_null
   // 09b9: bipush 0
   // 09ba: bipush 0
   // 09bb: bipush 0
   // 09bc: bipush 0
   // 09bd: bipush 0
   // 09be: bipush 0
   // 09bf: ldc_w "SISTEM"
   // 09c2: aconst_null
   // 09c3: bipush 0
   // 09c4: bipush 0
   // 09c5: bipush 0
   // 09c6: bipush 0
   // 09c7: bipush 0
   // 09c8: bipush 0
   // 09c9: bipush 0
   // 09ca: bipush 0
   // 09cb: bipush 0
   // 09cc: bipush 0
   // 09cd: bipush 0
   // 09ce: bipush 0
   // 09cf: bipush 0
   // 09d0: bipush 0
   // 09d1: bipush 0
   // 09d2: aconst_null
   // 09d3: aconst_null
   // 09d4: aconst_null
   // 09d5: bipush 0
   // 09d6: bipush 0
   // 09d7: bipush 0
   // 09d8: bipush 0
   // 09d9: bipush 0
   // 09da: bipush 0
   // 09db: bipush 0
   // 09dc: bipush 0
   // 09dd: bipush 0
   // 09de: bipush 0
   // 09df: bipush -3
   // 09e1: bipush -1
   // 09e2: sipush -4097
   // 09e5: sipush 1023
   // 09e8: aconst_null
   // 09e9: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 09ec: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 09ef: invokevirtual com/auralys/desktop/island/IslandConfig.getAppDark ()Z
   // 09f2: ifeq 0a84
   // 09f5: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 09f8: new com/auralys/desktop/Settings
   // 09fb: dup
   // 09fc: aconst_null
   // 09fd: ldc_w "LIGHT"
   // 0a00: fconst_0
   // 0a01: aconst_null
   // 0a02: bipush 0
   // 0a03: bipush 0
   // 0a04: bipush 0
   // 0a05: bipush 0
   // 0a06: fconst_0
   // 0a07: aconst_null
   // 0a08: fconst_0
   // 0a09: bipush 0
   // 0a0a: bipush 0
   // 0a0b: aconst_null
   // 0a0c: aconst_null
   // 0a0d: bipush 0
   // 0a0e: bipush 0
   // 0a0f: bipush 0
   // 0a10: aconst_null
   // 0a11: aconst_null
   // 0a12: bipush 0
   // 0a13: aconst_null
   // 0a14: aconst_null
   // 0a15: bipush 0
   // 0a16: bipush 0
   // 0a17: aconst_null
   // 0a18: bipush 0
   // 0a19: bipush 0
   // 0a1a: bipush 0
   // 0a1b: bipush 0
   // 0a1c: bipush 0
   // 0a1d: bipush 0
   // 0a1e: bipush 0
   // 0a1f: bipush 0
   // 0a20: bipush 0
   // 0a21: bipush 0
   // 0a22: bipush 0
   // 0a23: bipush 0
   // 0a24: bipush 0
   // 0a25: bipush 0
   // 0a26: aconst_null
   // 0a27: bipush 0
   // 0a28: bipush 0
   // 0a29: aconst_null
   // 0a2a: aconst_null
   // 0a2b: bipush 0
   // 0a2c: bipush 0
   // 0a2d: bipush 0
   // 0a2e: bipush 0
   // 0a2f: bipush 0
   // 0a30: bipush 0
   // 0a31: bipush 0
   // 0a32: bipush 0
   // 0a33: bipush 0
   // 0a34: bipush 0
   // 0a35: bipush 0
   // 0a36: bipush 0
   // 0a37: bipush 0
   // 0a38: bipush 0
   // 0a39: bipush 0
   // 0a3a: bipush 0
   // 0a3b: bipush 0
   // 0a3c: bipush 0
   // 0a3d: bipush 0
   // 0a3e: bipush 0
   // 0a3f: bipush 0
   // 0a40: bipush 0
   // 0a41: bipush 0
   // 0a42: bipush 0
   // 0a43: aconst_null
   // 0a44: bipush 0
   // 0a45: bipush 0
   // 0a46: bipush 0
   // 0a47: bipush 0
   // 0a48: bipush 0
   // 0a49: bipush 0
   // 0a4a: ldc_w "SISTEM"
   // 0a4d: aconst_null
   // 0a4e: bipush 0
   // 0a4f: bipush 0
   // 0a50: bipush 0
   // 0a51: bipush 0
   // 0a52: bipush 0
   // 0a53: bipush 0
   // 0a54: bipush 0
   // 0a55: bipush 0
   // 0a56: bipush 0
   // 0a57: bipush 0
   // 0a58: bipush 0
   // 0a59: bipush 0
   // 0a5a: bipush 0
   // 0a5b: bipush 0
   // 0a5c: bipush 0
   // 0a5d: aconst_null
   // 0a5e: aconst_null
   // 0a5f: aconst_null
   // 0a60: bipush 0
   // 0a61: bipush 0
   // 0a62: bipush 0
   // 0a63: bipush 0
   // 0a64: bipush 0
   // 0a65: bipush 0
   // 0a66: bipush 0
   // 0a67: bipush 0
   // 0a68: bipush 0
   // 0a69: bipush 0
   // 0a6a: bipush -3
   // 0a6c: bipush -1
   // 0a6d: sipush -4097
   // 0a70: sipush 1023
   // 0a73: aconst_null
   // 0a74: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0a77: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 0a7a: invokevirtual com/auralys/desktop/island/IslandConfig.getAppDark ()Z
   // 0a7d: ifne 0a84
   // 0a80: bipush 1
   // 0a81: goto 0a85
   // 0a84: bipush 0
   // 0a85: aconst_null
   // 0a86: bipush 4
   // 0a87: aconst_null
   // 0a88: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0a8b: nop
   // 0a8c: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0a8f: pop
   // 0a90: bipush 0
   // 0a91: istore 6
   // 0a93: aload 5
   // 0a95: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 0a98: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 0a9b: checkcast kotlinx/serialization/SerializationStrategy
   // 0a9e: new com/auralys/desktop/Settings
   // 0aa1: dup
   // 0aa2: aconst_null
   // 0aa3: aconst_null
   // 0aa4: fconst_0
   // 0aa5: aconst_null
   // 0aa6: bipush 0
   // 0aa7: bipush 0
   // 0aa8: bipush 0
   // 0aa9: bipush 0
   // 0aaa: fconst_0
   // 0aab: aconst_null
   // 0aac: fconst_0
   // 0aad: bipush 0
   // 0aae: bipush 0
   // 0aaf: aconst_null
   // 0ab0: aconst_null
   // 0ab1: bipush 0
   // 0ab2: bipush 0
   // 0ab3: bipush 0
   // 0ab4: aconst_null
   // 0ab5: aconst_null
   // 0ab6: bipush 0
   // 0ab7: aconst_null
   // 0ab8: aconst_null
   // 0ab9: bipush 0
   // 0aba: bipush 0
   // 0abb: aconst_null
   // 0abc: bipush 0
   // 0abd: bipush 0
   // 0abe: bipush 0
   // 0abf: bipush 0
   // 0ac0: bipush 0
   // 0ac1: bipush 0
   // 0ac2: bipush 0
   // 0ac3: bipush 0
   // 0ac4: bipush 0
   // 0ac5: bipush 0
   // 0ac6: bipush 0
   // 0ac7: bipush 0
   // 0ac8: bipush 0
   // 0ac9: bipush 0
   // 0aca: aconst_null
   // 0acb: bipush 0
   // 0acc: bipush 0
   // 0acd: aconst_null
   // 0ace: aconst_null
   // 0acf: bipush 0
   // 0ad0: bipush 0
   // 0ad1: bipush 0
   // 0ad2: bipush 0
   // 0ad3: bipush 0
   // 0ad4: bipush 0
   // 0ad5: bipush 0
   // 0ad6: bipush 0
   // 0ad7: bipush 0
   // 0ad8: bipush 0
   // 0ad9: bipush 0
   // 0ada: bipush 0
   // 0adb: bipush 0
   // 0adc: bipush 0
   // 0add: bipush 0
   // 0ade: bipush 0
   // 0adf: bipush 0
   // 0ae0: bipush 0
   // 0ae1: bipush 0
   // 0ae2: bipush 0
   // 0ae3: bipush 0
   // 0ae4: bipush 0
   // 0ae5: bipush 0
   // 0ae6: bipush 0
   // 0ae7: aconst_null
   // 0ae8: bipush 0
   // 0ae9: bipush 0
   // 0aea: bipush 0
   // 0aeb: bipush 0
   // 0aec: bipush 0
   // 0aed: bipush 0
   // 0aee: aconst_null
   // 0aef: aconst_null
   // 0af0: bipush 0
   // 0af1: bipush 0
   // 0af2: bipush 0
   // 0af3: bipush 0
   // 0af4: bipush 0
   // 0af5: bipush 0
   // 0af6: bipush 0
   // 0af7: bipush 0
   // 0af8: bipush 0
   // 0af9: bipush 0
   // 0afa: bipush 0
   // 0afb: bipush 0
   // 0afc: bipush 0
   // 0afd: bipush 0
   // 0afe: bipush 0
   // 0aff: aconst_null
   // 0b00: aconst_null
   // 0b01: aconst_null
   // 0b02: bipush 0
   // 0b03: bipush 0
   // 0b04: bipush 0
   // 0b05: bipush 0
   // 0b06: bipush 0
   // 0b07: bipush 0
   // 0b08: bipush 0
   // 0b09: bipush 0
   // 0b0a: bipush 0
   // 0b0b: bipush 0
   // 0b0c: bipush -1
   // 0b0d: bipush -1
   // 0b0e: bipush -1
   // 0b0f: sipush 1023
   // 0b12: aconst_null
   // 0b13: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 0b16: invokevirtual kotlinx/serialization/json/Json.encodeToJsonElement (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Lkotlinx/serialization/json/JsonElement;
   // 0b19: dup
   // 0b1a: ldc_w "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject"
   // 0b1d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 0b20: checkcast kotlinx/serialization/json/JsonObject
   // 0b23: astore 7
   // 0b25: aload 7
   // 0b27: invokevirtual kotlinx/serialization/json/JsonObject.keySet ()Ljava/util/Set;
   // 0b2a: checkcast java/lang/Iterable
   // 0b2d: astore 8
   // 0b2f: bipush 0
   // 0b30: istore 9
   // 0b32: aload 8
   // 0b34: astore 10
   // 0b36: new java/util/ArrayList
   // 0b39: dup
   // 0b3a: invokespecial java/util/ArrayList.<init> ()V
   // 0b3d: checkcast java/util/Collection
   // 0b40: astore 11
   // 0b42: bipush 0
   // 0b43: istore 12
   // 0b45: aload 10
   // 0b47: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0b4c: astore 13
   // 0b4e: aload 13
   // 0b50: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0b55: ifeq 0b99
   // 0b58: aload 13
   // 0b5a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0b5f: astore 14
   // 0b61: aload 14
   // 0b63: checkcast java/lang/String
   // 0b66: astore 15
   // 0b68: bipush 0
   // 0b69: istore 16
   // 0b6b: aload 15
   // 0b6d: ldc_w "island"
   // 0b70: bipush 0
   // 0b71: bipush 2
   // 0b72: aconst_null
   // 0b73: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 0b76: ifeq 0b88
   // 0b79: aload 15
   // 0b7b: ldc_w "island"
   // 0b7e: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0b81: ifne 0b88
   // 0b84: bipush 1
   // 0b85: goto 0b89
   // 0b88: bipush 0
   // 0b89: ifeq 0b4e
   // 0b8c: aload 11
   // 0b8e: aload 14
   // 0b90: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0b95: pop
   // 0b96: goto 0b4e
   // 0b99: aload 11
   // 0b9b: checkcast java/util/List
   // 0b9e: nop
   // 0b9f: astore 17
   // 0ba1: aload 7
   // 0ba3: checkcast java/util/Map
   // 0ba6: astore 9
   // 0ba8: bipush 0
   // 0ba9: istore 10
   // 0bab: aload 9
   // 0bad: astore 11
   // 0baf: new java/util/LinkedHashMap
   // 0bb2: dup
   // 0bb3: aload 9
   // 0bb5: invokeinterface java/util/Map.size ()I 1
   // 0bba: invokestatic kotlin/collections/MapsKt.mapCapacity (I)I
   // 0bbd: invokespecial java/util/LinkedHashMap.<init> (I)V
   // 0bc0: checkcast java/util/Map
   // 0bc3: astore 12
   // 0bc5: bipush 0
   // 0bc6: istore 13
   // 0bc8: aload 11
   // 0bca: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
   // 0bcf: checkcast java/lang/Iterable
   // 0bd2: astore 14
   // 0bd4: aload 12
   // 0bd6: astore 15
   // 0bd8: bipush 0
   // 0bd9: istore 16
   // 0bdb: aload 14
   // 0bdd: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0be2: astore 20
   // 0be4: aload 20
   // 0be6: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0beb: ifeq 0cbd
   // 0bee: aload 20
   // 0bf0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0bf5: astore 21
   // 0bf7: aload 15
   // 0bf9: aload 21
   // 0bfb: checkcast java/util/Map$Entry
   // 0bfe: astore 22
   // 0c00: astore 23
   // 0c02: bipush 0
   // 0c03: istore 24
   // 0c05: aload 22
   // 0c07: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
   // 0c0c: aload 23
   // 0c0e: swap
   // 0c0f: aload 21
   // 0c11: checkcast java/util/Map$Entry
   // 0c14: astore 25
   // 0c16: astore 26
   // 0c18: astore 27
   // 0c1a: bipush 0
   // 0c1b: istore 28
   // 0c1d: aload 25
   // 0c1f: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
   // 0c24: checkcast java/lang/String
   // 0c27: astore 29
   // 0c29: aload 25
   // 0c2b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
   // 0c30: checkcast kotlinx/serialization/json/JsonElement
   // 0c33: astore 30
   // 0c35: aload 17
   // 0c37: aload 29
   // 0c39: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
   // 0c3e: ifne 0c46
   // 0c41: aload 30
   // 0c43: goto 0cab
   // 0c46: aload 30
   // 0c48: ldc_w "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive"
   // 0c4b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 0c4e: aload 30
   // 0c50: checkcast kotlinx/serialization/json/JsonPrimitive
   // 0c53: astore 31
   // 0c55: nop
   // 0c56: aload 31
   // 0c58: invokevirtual kotlinx/serialization/json/JsonPrimitive.isString ()Z
   // 0c5b: ifeq 0c67
   // 0c5e: ldc_w "ZZ"
   // 0c61: invokestatic kotlinx/serialization/json/JsonElementKt.JsonPrimitive (Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;
   // 0c64: goto 0ca8
   // 0c67: aload 31
   // 0c69: invokestatic kotlinx/serialization/json/JsonElementKt.getBooleanOrNull (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Boolean;
   // 0c6c: ifnull 0c8c
   // 0c6f: aload 31
   // 0c71: invokestatic kotlinx/serialization/json/JsonElementKt.getBooleanOrNull (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Boolean;
   // 0c74: dup
   // 0c75: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 0c78: invokevirtual java/lang/Boolean.booleanValue ()Z
   // 0c7b: ifne 0c82
   // 0c7e: bipush 1
   // 0c7f: goto 0c83
   // 0c82: bipush 0
   // 0c83: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
   // 0c86: invokestatic kotlinx/serialization/json/JsonElementKt.JsonPrimitive (Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonPrimitive;
   // 0c89: goto 0ca8
   // 0c8c: aload 31
   // 0c8e: invokestatic kotlinx/serialization/json/JsonElementKt.getIntOrNull (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/Integer;
   // 0c91: dup
   // 0c92: ifnull 0c9b
   // 0c95: invokevirtual java/lang/Integer.intValue ()I
   // 0c98: goto 0c9d
   // 0c9b: pop
   // 0c9c: bipush 0
   // 0c9d: bipush 1
   // 0c9e: iadd
   // 0c9f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0ca2: checkcast java/lang/Number
   // 0ca5: invokestatic kotlinx/serialization/json/JsonElementKt.JsonPrimitive (Ljava/lang/Number;)Lkotlinx/serialization/json/JsonPrimitive;
   // 0ca8: checkcast kotlinx/serialization/json/JsonElement
   // 0cab: nop
   // 0cac: astore 32
   // 0cae: aload 27
   // 0cb0: aload 26
   // 0cb2: aload 32
   // 0cb4: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
   // 0cb9: pop
   // 0cba: goto 0be4
   // 0cbd: aload 15
   // 0cbf: nop
   // 0cc0: nop
   // 0cc1: astore 27
   // 0cc3: aload 27
   // 0cc5: ldc_w "island"
   // 0cc8: bipush 1
   // 0cc9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0ccc: checkcast java/lang/Number
   // 0ccf: invokestatic kotlinx/serialization/json/JsonElementKt.JsonPrimitive (Ljava/lang/Number;)Lkotlinx/serialization/json/JsonPrimitive;
   // 0cd2: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 0cd5: invokestatic kotlin/collections/MapsKt.plus (Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;
   // 0cd8: astore 33
   // 0cda: new kotlinx/serialization/json/JsonObject
   // 0cdd: dup
   // 0cde: aload 33
   // 0ce0: invokespecial kotlinx/serialization/json/JsonObject.<init> (Ljava/util/Map;)V
   // 0ce3: astore 8
   // 0ce5: aload 5
   // 0ce7: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 0cea: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 0ced: checkcast kotlinx/serialization/DeserializationStrategy
   // 0cf0: aload 8
   // 0cf2: checkcast kotlinx/serialization/json/JsonElement
   // 0cf5: invokevirtual kotlinx/serialization/json/Json.decodeFromJsonElement (Lkotlinx/serialization/DeserializationStrategy;Lkotlinx/serialization/json/JsonElement;)Ljava/lang/Object;
   // 0cf8: checkcast com/auralys/desktop/Settings
   // 0cfb: astore 9
   // 0cfd: aload 5
   // 0cff: getstatic com/auralys/desktop/Settings.Companion Lcom/auralys/desktop/Settings$Companion;
   // 0d02: invokevirtual com/auralys/desktop/Settings$Companion.serializer ()Lkotlinx/serialization/KSerializer;
   // 0d05: checkcast kotlinx/serialization/SerializationStrategy
   // 0d08: aload 9
   // 0d0a: invokestatic com/auralys/desktop/island/IslandSettingsKt.resetIslandSettings (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/Settings;
   // 0d0d: invokevirtual kotlinx/serialization/json/Json.encodeToJsonElement (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Lkotlinx/serialization/json/JsonElement;
   // 0d10: dup
   // 0d11: ldc_w "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject"
   // 0d14: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;Ljava/lang/String;)V
   // 0d17: checkcast kotlinx/serialization/json/JsonObject
   // 0d1a: astore 10
   // 0d1c: aload 17
   // 0d1e: checkcast java/lang/Iterable
   // 0d21: astore 12
   // 0d23: bipush 0
   // 0d24: istore 13
   // 0d26: aload 12
   // 0d28: astore 14
   // 0d2a: new java/util/ArrayList
   // 0d2d: dup
   // 0d2e: invokespecial java/util/ArrayList.<init> ()V
   // 0d31: checkcast java/util/Collection
   // 0d34: astore 15
   // 0d36: bipush 0
   // 0d37: istore 16
   // 0d39: aload 14
   // 0d3b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0d40: astore 20
   // 0d42: aload 20
   // 0d44: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0d49: ifeq 0d88
   // 0d4c: aload 20
   // 0d4e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0d53: astore 21
   // 0d55: aload 21
   // 0d57: checkcast java/lang/String
   // 0d5a: astore 22
   // 0d5c: bipush 0
   // 0d5d: istore 23
   // 0d5f: aload 10
   // 0d61: aload 22
   // 0d63: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 0d66: aload 7
   // 0d68: aload 22
   // 0d6a: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 0d6d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0d70: ifne 0d77
   // 0d73: bipush 1
   // 0d74: goto 0d78
   // 0d77: bipush 0
   // 0d78: ifeq 0d42
   // 0d7b: aload 15
   // 0d7d: aload 21
   // 0d7f: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0d84: pop
   // 0d85: goto 0d42
   // 0d88: aload 15
   // 0d8a: checkcast java/util/List
   // 0d8d: nop
   // 0d8e: astore 11
   // 0d90: aload 0
   // 0d91: aload 17
   // 0d93: invokeinterface java/util/List.size ()I 1
   // 0d98: aload 11
   // 0d9a: invokedynamic makeConcatWithConstants (ILjava/util/List;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "reset: the reset puts all \u0001 island options back to their defaults (not reset: \u0001)" ]
   // 0d9f: aload 17
   // 0da1: invokeinterface java/util/List.size ()I 1
   // 0da6: bipush 37
   // 0da8: if_icmplt 0db9
   // 0dab: aload 11
   // 0dad: invokeinterface java/util/List.isEmpty ()Z 1
   // 0db2: ifeq 0db9
   // 0db5: bipush 1
   // 0db6: goto 0dba
   // 0db9: bipush 0
   // 0dba: aconst_null
   // 0dbb: bipush 4
   // 0dbc: aconst_null
   // 0dbd: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0dc0: aload 0
   // 0dc1: ldc_w "reset: the on/off switch stays as it was, and so does everything that is not the island"
   // 0dc4: aload 10
   // 0dc6: ldc_w "island"
   // 0dc9: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 0dcc: bipush 1
   // 0dcd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 0dd0: checkcast java/lang/Number
   // 0dd3: invokestatic kotlinx/serialization/json/JsonElementKt.JsonPrimitive (Ljava/lang/Number;)Lkotlinx/serialization/json/JsonPrimitive;
   // 0dd6: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0dd9: ifeq 0eca
   // 0ddc: aload 7
   // 0dde: invokevirtual kotlinx/serialization/json/JsonObject.keySet ()Ljava/util/Set;
   // 0de1: checkcast java/lang/Iterable
   // 0de4: astore 12
   // 0de6: astore 18
   // 0de8: astore 19
   // 0dea: bipush 0
   // 0deb: istore 13
   // 0ded: aload 12
   // 0def: astore 14
   // 0df1: new java/util/ArrayList
   // 0df4: dup
   // 0df5: invokespecial java/util/ArrayList.<init> ()V
   // 0df8: checkcast java/util/Collection
   // 0dfb: astore 15
   // 0dfd: bipush 0
   // 0dfe: istore 16
   // 0e00: aload 14
   // 0e02: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0e07: astore 20
   // 0e09: aload 20
   // 0e0b: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0e10: ifeq 0e49
   // 0e13: aload 20
   // 0e15: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0e1a: astore 21
   // 0e1c: aload 21
   // 0e1e: checkcast java/lang/String
   // 0e21: astore 22
   // 0e23: bipush 0
   // 0e24: istore 23
   // 0e26: aload 22
   // 0e28: ldc_w "island"
   // 0e2b: bipush 0
   // 0e2c: bipush 2
   // 0e2d: aconst_null
   // 0e2e: invokestatic kotlin/text/StringsKt.startsWith$default (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
   // 0e31: ifne 0e38
   // 0e34: bipush 1
   // 0e35: goto 0e39
   // 0e38: bipush 0
   // 0e39: ifeq 0e09
   // 0e3c: aload 15
   // 0e3e: aload 21
   // 0e40: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 0e45: pop
   // 0e46: goto 0e09
   // 0e49: aload 15
   // 0e4b: checkcast java/util/List
   // 0e4e: nop
   // 0e4f: astore 27
   // 0e51: aload 19
   // 0e53: aload 18
   // 0e55: aload 27
   // 0e57: checkcast java/lang/Iterable
   // 0e5a: astore 12
   // 0e5c: astore 18
   // 0e5e: astore 19
   // 0e60: bipush 0
   // 0e61: istore 13
   // 0e63: aload 12
   // 0e65: instanceof java/util/Collection
   // 0e68: ifeq 0e7c
   // 0e6b: aload 12
   // 0e6d: checkcast java/util/Collection
   // 0e70: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 0e75: ifeq 0e7c
   // 0e78: bipush 1
   // 0e79: goto 0ebb
   // 0e7c: aload 12
   // 0e7e: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 0e83: astore 14
   // 0e85: aload 14
   // 0e87: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 0e8c: ifeq 0eba
   // 0e8f: aload 14
   // 0e91: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 0e96: astore 15
   // 0e98: aload 15
   // 0e9a: checkcast java/lang/String
   // 0e9d: astore 16
   // 0e9f: bipush 0
   // 0ea0: istore 20
   // 0ea2: aload 10
   // 0ea4: aload 16
   // 0ea6: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 0ea9: aload 8
   // 0eab: aload 16
   // 0ead: invokevirtual kotlinx/serialization/json/JsonObject.get (Ljava/lang/Object;)Ljava/lang/Object;
   // 0eb0: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 0eb3: ifne 0e85
   // 0eb6: bipush 0
   // 0eb7: goto 0ebb
   // 0eba: bipush 1
   // 0ebb: istore 27
   // 0ebd: aload 19
   // 0ebf: aload 18
   // 0ec1: iload 27
   // 0ec3: ifeq 0eca
   // 0ec6: bipush 1
   // 0ec7: goto 0ecb
   // 0eca: bipush 0
   // 0ecb: aconst_null
   // 0ecc: bipush 4
   // 0ecd: aconst_null
   // 0ece: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0ed1: nop
   // 0ed2: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 0ed5: pop
   // 0ed6: bipush 0
   // 0ed7: istore 6
   // 0ed9: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 0edc: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 0edf: invokestatic com/auralys/desktop/island/IslandLookTestsKt.worstOf (Lcom/auralys/desktop/island/IslandPalette;)Lcom/auralys/desktop/island/Worst;
   // 0ee2: astore 7
   // 0ee4: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 0ee7: invokevirtual com/auralys/desktop/island/IslandPalettes.getLIGHT ()Lcom/auralys/desktop/island/IslandPalette;
   // 0eea: invokestatic com/auralys/desktop/island/IslandLookTestsKt.worstOf (Lcom/auralys/desktop/island/IslandPalette;)Lcom/auralys/desktop/island/Worst;
   // 0eed: astore 8
   // 0eef: aload 0
   // 0ef0: ldc_w "%.1f"
   // 0ef3: astore 9
   // 0ef5: bipush 1
   // 0ef6: anewarray 4
   // 0ef9: astore 10
   // 0efb: aload 10
   // 0efd: bipush 0
   // 0efe: aload 7
   // 0f00: invokevirtual com/auralys/desktop/island/Worst.getInk ()D
   // 0f03: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 0f06: aastore
   // 0f07: aload 10
   // 0f09: astore 10
   // 0f0b: aload 9
   // 0f0d: aload 10
   // 0f0f: aload 10
   // 0f11: arraylength
   // 0f12: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 0f15: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 0f18: dup
   // 0f19: ldc_w "format(...)"
   // 0f1c: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0f1f: ldc_w "%.1f"
   // 0f22: astore 9
   // 0f24: bipush 1
   // 0f25: anewarray 4
   // 0f28: astore 10
   // 0f2a: aload 10
   // 0f2c: bipush 0
   // 0f2d: aload 7
   // 0f2f: invokevirtual com/auralys/desktop/island/Worst.getDim ()D
   // 0f32: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 0f35: aastore
   // 0f36: aload 10
   // 0f38: astore 10
   // 0f3a: aload 9
   // 0f3c: aload 10
   // 0f3e: aload 10
   // 0f40: arraylength
   // 0f41: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 0f44: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 0f47: dup
   // 0f48: ldc_w "format(...)"
   // 0f4b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0f4e: ldc_w "%.1f"
   // 0f51: astore 9
   // 0f53: bipush 1
   // 0f54: anewarray 4
   // 0f57: astore 10
   // 0f59: aload 10
   // 0f5b: bipush 0
   // 0f5c: aload 7
   // 0f5e: invokevirtual com/auralys/desktop/island/Worst.getUnsung ()D
   // 0f61: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 0f64: aastore
   // 0f65: aload 10
   // 0f67: astore 10
   // 0f69: aload 9
   // 0f6b: aload 10
   // 0f6d: aload 10
   // 0f6f: arraylength
   // 0f70: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 0f73: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 0f76: dup
   // 0f77: ldc_w "format(...)"
   // 0f7a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0f7d: ldc_w "%.1f"
   // 0f80: astore 9
   // 0f82: bipush 1
   // 0f83: anewarray 4
   // 0f86: astore 10
   // 0f88: aload 10
   // 0f8a: bipush 0
   // 0f8b: aload 7
   // 0f8d: invokevirtual com/auralys/desktop/island/Worst.getButton ()D
   // 0f90: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 0f93: aastore
   // 0f94: aload 10
   // 0f96: astore 10
   // 0f98: aload 9
   // 0f9a: aload 10
   // 0f9c: aload 10
   // 0f9e: arraylength
   // 0f9f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 0fa2: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 0fa5: dup
   // 0fa6: ldc_w "format(...)"
   // 0fa9: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 0fac: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: the dark island keeps white on black (ink \u0001:1, dim \u0001:1, unsung \u0001:1, play button \u0001:1)" ]
   // 0fb1: aload 7
   // 0fb3: invokevirtual com/auralys/desktop/island/Worst.getInk ()D
   // 0fb6: ldc2_w 15.0
   // 0fb9: dcmpl
   // 0fba: iflt 0fe5
   // 0fbd: aload 7
   // 0fbf: invokevirtual com/auralys/desktop/island/Worst.getDim ()D
   // 0fc2: ldc2_w 4.5
   // 0fc5: dcmpl
   // 0fc6: iflt 0fe5
   // 0fc9: aload 7
   // 0fcb: invokevirtual com/auralys/desktop/island/Worst.getUnsung ()D
   // 0fce: ldc2_w 4.5
   // 0fd1: dcmpl
   // 0fd2: iflt 0fe5
   // 0fd5: aload 7
   // 0fd7: invokevirtual com/auralys/desktop/island/Worst.getButton ()D
   // 0fda: ldc2_w 7.0
   // 0fdd: dcmpl
   // 0fde: iflt 0fe5
   // 0fe1: bipush 1
   // 0fe2: goto 0fe6
   // 0fe5: bipush 0
   // 0fe6: aconst_null
   // 0fe7: bipush 4
   // 0fe8: aconst_null
   // 0fe9: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 0fec: aload 0
   // 0fed: ldc_w "%.1f"
   // 0ff0: astore 9
   // 0ff2: bipush 1
   // 0ff3: anewarray 4
   // 0ff6: astore 10
   // 0ff8: aload 10
   // 0ffa: bipush 0
   // 0ffb: aload 8
   // 0ffd: invokevirtual com/auralys/desktop/island/Worst.getInk ()D
   // 1000: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1003: aastore
   // 1004: aload 10
   // 1006: astore 10
   // 1008: aload 9
   // 100a: aload 10
   // 100c: aload 10
   // 100e: arraylength
   // 100f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1012: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1015: dup
   // 1016: ldc_w "format(...)"
   // 1019: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 101c: ldc_w "%.1f"
   // 101f: astore 9
   // 1021: bipush 1
   // 1022: anewarray 4
   // 1025: astore 10
   // 1027: aload 10
   // 1029: bipush 0
   // 102a: aload 8
   // 102c: invokevirtual com/auralys/desktop/island/Worst.getDim ()D
   // 102f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1032: aastore
   // 1033: aload 10
   // 1035: astore 10
   // 1037: aload 9
   // 1039: aload 10
   // 103b: aload 10
   // 103d: arraylength
   // 103e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1041: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1044: dup
   // 1045: ldc_w "format(...)"
   // 1048: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 104b: ldc_w "%.1f"
   // 104e: astore 9
   // 1050: bipush 1
   // 1051: anewarray 4
   // 1054: astore 10
   // 1056: aload 10
   // 1058: bipush 0
   // 1059: aload 8
   // 105b: invokevirtual com/auralys/desktop/island/Worst.getUnsung ()D
   // 105e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1061: aastore
   // 1062: aload 10
   // 1064: astore 10
   // 1066: aload 9
   // 1068: aload 10
   // 106a: aload 10
   // 106c: arraylength
   // 106d: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1070: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1073: dup
   // 1074: ldc_w "format(...)"
   // 1077: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 107a: ldc_w "%.1f"
   // 107d: astore 9
   // 107f: bipush 1
   // 1080: anewarray 4
   // 1083: astore 10
   // 1085: aload 10
   // 1087: bipush 0
   // 1088: aload 8
   // 108a: invokevirtual com/auralys/desktop/island/Worst.getButton ()D
   // 108d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1090: aastore
   // 1091: aload 10
   // 1093: astore 10
   // 1095: aload 9
   // 1097: aload 10
   // 1099: aload 10
   // 109b: arraylength
   // 109c: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 109f: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 10a2: dup
   // 10a3: ldc_w "format(...)"
   // 10a6: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 10a9: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: the light island keeps 4.5:1 for dim lines and the unsung lyric (ink \u0001:1, dim \u0001:1, unsung \u0001:1, play button \u0001:1)" ]
   // 10ae: aload 8
   // 10b0: invokevirtual com/auralys/desktop/island/Worst.getInk ()D
   // 10b3: ldc2_w 12.0
   // 10b6: dcmpl
   // 10b7: iflt 10e2
   // 10ba: aload 8
   // 10bc: invokevirtual com/auralys/desktop/island/Worst.getDim ()D
   // 10bf: ldc2_w 4.5
   // 10c2: dcmpl
   // 10c3: iflt 10e2
   // 10c6: aload 8
   // 10c8: invokevirtual com/auralys/desktop/island/Worst.getUnsung ()D
   // 10cb: ldc2_w 4.5
   // 10ce: dcmpl
   // 10cf: iflt 10e2
   // 10d2: aload 8
   // 10d4: invokevirtual com/auralys/desktop/island/Worst.getButton ()D
   // 10d7: ldc2_w 7.0
   // 10da: dcmpl
   // 10db: iflt 10e2
   // 10de: bipush 1
   // 10df: goto 10e3
   // 10e2: bipush 0
   // 10e3: aconst_null
   // 10e4: bipush 4
   // 10e5: aconst_null
   // 10e6: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 10e9: aload 0
   // 10ea: ldc_w "theme: the four modes pick the palettes"
   // 10ed: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 10f0: getstatic com/auralys/desktop/island/IslandThemeMode.GELAP Lcom/auralys/desktop/island/IslandThemeMode;
   // 10f3: bipush 0
   // 10f4: aconst_null
   // 10f5: invokevirtual com/auralys/desktop/island/IslandPalettes.resolve-t9lfQc4 (Lcom/auralys/desktop/island/IslandThemeMode;ZLandroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandPalette;
   // 10f8: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 10fb: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 10fe: if_acmpne 1155
   // 1101: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1104: getstatic com/auralys/desktop/island/IslandThemeMode.TERANG Lcom/auralys/desktop/island/IslandThemeMode;
   // 1107: bipush 1
   // 1108: aconst_null
   // 1109: invokevirtual com/auralys/desktop/island/IslandPalettes.resolve-t9lfQc4 (Lcom/auralys/desktop/island/IslandThemeMode;ZLandroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandPalette;
   // 110c: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 110f: invokevirtual com/auralys/desktop/island/IslandPalettes.getLIGHT ()Lcom/auralys/desktop/island/IslandPalette;
   // 1112: if_acmpne 1155
   // 1115: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1118: getstatic com/auralys/desktop/island/IslandThemeMode.SISTEM Lcom/auralys/desktop/island/IslandThemeMode;
   // 111b: bipush 1
   // 111c: aconst_null
   // 111d: invokevirtual com/auralys/desktop/island/IslandPalettes.resolve-t9lfQc4 (Lcom/auralys/desktop/island/IslandThemeMode;ZLandroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandPalette;
   // 1120: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1123: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 1126: if_acmpne 1155
   // 1129: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 112c: getstatic com/auralys/desktop/island/IslandThemeMode.SISTEM Lcom/auralys/desktop/island/IslandThemeMode;
   // 112f: bipush 0
   // 1130: aconst_null
   // 1131: invokevirtual com/auralys/desktop/island/IslandPalettes.resolve-t9lfQc4 (Lcom/auralys/desktop/island/IslandThemeMode;ZLandroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandPalette;
   // 1134: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1137: invokevirtual com/auralys/desktop/island/IslandPalettes.getLIGHT ()Lcom/auralys/desktop/island/IslandPalette;
   // 113a: if_acmpne 1155
   // 113d: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1140: getstatic com/auralys/desktop/island/IslandThemeMode.SAMPUL Lcom/auralys/desktop/island/IslandThemeMode;
   // 1143: bipush 0
   // 1144: aconst_null
   // 1145: invokevirtual com/auralys/desktop/island/IslandPalettes.resolve-t9lfQc4 (Lcom/auralys/desktop/island/IslandThemeMode;ZLandroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandPalette;
   // 1148: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 114b: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 114e: if_acmpne 1155
   // 1151: bipush 1
   // 1152: goto 1156
   // 1155: bipush 0
   // 1156: aconst_null
   // 1157: bipush 4
   // 1158: aconst_null
   // 1159: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 115c: dconst_0
   // 115d: dstore 34
   // 115f: ldc2_w 99.0
   // 1162: dstore 34
   // 1164: dconst_0
   // 1165: dstore 36
   // 1167: ldc2_w 99.0
   // 116a: dstore 36
   // 116c: dconst_0
   // 116d: dstore 38
   // 116f: ldc2_w 99.0
   // 1172: dstore 38
   // 1174: dconst_0
   // 1175: dstore 40
   // 1177: ldc2_w 99.0
   // 117a: dstore 40
   // 117c: bipush 0
   // 117d: istore 13
   // 117f: bipush 0
   // 1180: istore 14
   // 1182: dconst_0
   // 1183: dstore 42
   // 1185: ldc2_w 99.0
   // 1188: dstore 42
   // 118a: sipush 600
   // 118d: istore 16
   // 118f: bipush 0
   // 1190: istore 17
   // 1192: iload 17
   // 1194: iload 16
   // 1196: if_icmpge 12a9
   // 1199: iload 17
   // 119b: istore 18
   // 119d: bipush 0
   // 119e: istore 19
   // 11a0: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
   // 11a3: aload 1
   // 11a4: invokevirtual java/util/Random.nextFloat ()F
   // 11a7: ldc_w 360.0
   // 11aa: fmul
   // 11ab: ldc_w 0.05
   // 11ae: aload 1
   // 11af: invokevirtual java/util/Random.nextFloat ()F
   // 11b2: ldc_w 0.9
   // 11b5: fmul
   // 11b6: fadd
   // 11b7: ldc_w 0.08
   // 11ba: aload 1
   // 11bb: invokevirtual java/util/Random.nextFloat ()F
   // 11be: ldc_w 0.87
   // 11c1: fmul
   // 11c2: fadd
   // 11c3: fconst_0
   // 11c4: aconst_null
   // 11c5: bipush 24
   // 11c7: aconst_null
   // 11c8: invokestatic androidx/compose/ui/graphics/Color$Companion.hsl-JlNiLsg$default (Landroidx/compose/ui/graphics/Color$Companion;FFFFLandroidx/compose/ui/graphics/colorspace/Rgb;ILjava/lang/Object;)J
   // 11cb: lstore 20
   // 11cd: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 11d0: getstatic com/auralys/desktop/island/IslandThemeMode.SAMPUL Lcom/auralys/desktop/island/IslandThemeMode;
   // 11d3: bipush 1
   // 11d4: lload 20
   // 11d6: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 11d9: invokevirtual com/auralys/desktop/island/IslandPalettes.resolve-t9lfQc4 (Lcom/auralys/desktop/island/IslandThemeMode;ZLandroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandPalette;
   // 11dc: astore 22
   // 11de: aload 22
   // 11e0: invokevirtual com/auralys/desktop/island/IslandPalette.getLight ()Z
   // 11e3: ifeq 11f5
   // 11e6: iload 14
   // 11e8: istore 23
   // 11ea: iload 23
   // 11ec: bipush 1
   // 11ed: iadd
   // 11ee: istore 14
   // 11f0: iload 23
   // 11f2: goto 1201
   // 11f5: iload 13
   // 11f7: istore 23
   // 11f9: iload 23
   // 11fb: bipush 1
   // 11fc: iadd
   // 11fd: istore 13
   // 11ff: iload 23
   // 1201: pop
   // 1202: aload 22
   // 1204: invokestatic com/auralys/desktop/island/IslandLookTestsKt.worstOf (Lcom/auralys/desktop/island/IslandPalette;)Lcom/auralys/desktop/island/Worst;
   // 1207: astore 23
   // 1209: dload 34
   // 120b: aload 23
   // 120d: invokevirtual com/auralys/desktop/island/Worst.getInk ()D
   // 1210: invokestatic java/lang/Math.min (DD)D
   // 1213: dstore 34
   // 1215: dload 36
   // 1217: aload 23
   // 1219: invokevirtual com/auralys/desktop/island/Worst.getDim ()D
   // 121c: invokestatic java/lang/Math.min (DD)D
   // 121f: dstore 36
   // 1221: dload 38
   // 1223: aload 23
   // 1225: invokevirtual com/auralys/desktop/island/Worst.getUnsung ()D
   // 1228: invokestatic java/lang/Math.min (DD)D
   // 122b: dstore 38
   // 122d: dload 40
   // 122f: aload 23
   // 1231: invokevirtual com/auralys/desktop/island/Worst.getButton ()D
   // 1234: invokestatic java/lang/Math.min (DD)D
   // 1237: dstore 40
   // 1239: invokestatic com/auralys/desktop/island/IslandAccent.getEntries ()Lkotlin/enums/EnumEntries;
   // 123c: invokeinterface kotlin/enums/EnumEntries.iterator ()Ljava/util/Iterator; 1
   // 1241: astore 24
   // 1243: aload 24
   // 1245: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 124a: ifeq 12a2
   // 124d: aload 24
   // 124f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 1254: checkcast com/auralys/desktop/island/IslandAccent
   // 1257: astore 25
   // 1259: dload 42
   // 125b: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 125e: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1261: aload 25
   // 1263: aload 22
   // 1265: lload 20
   // 1267: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 126a: bipush 0
   // 126b: bipush 8
   // 126d: aconst_null
   // 126e: invokestatic com/auralys/desktop/island/IslandPalettes.accent-HVXsYX8$default (Lcom/auralys/desktop/island/IslandPalettes;Lcom/auralys/desktop/island/IslandAccent;Lcom/auralys/desktop/island/IslandPalette;Landroidx/compose/ui/graphics/Color;IILjava/lang/Object;)J
   // 1271: aload 22
   // 1273: invokevirtual com/auralys/desktop/island/IslandPalette.getBodyBottom-0d7_KjU ()J
   // 1276: invokevirtual com/auralys/desktop/island/IslandInk.contrast--OWjLjI (JJ)D
   // 1279: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 127c: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 127f: aload 25
   // 1281: aload 22
   // 1283: lload 20
   // 1285: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 1288: bipush 0
   // 1289: bipush 8
   // 128b: aconst_null
   // 128c: invokestatic com/auralys/desktop/island/IslandPalettes.accent-HVXsYX8$default (Lcom/auralys/desktop/island/IslandPalettes;Lcom/auralys/desktop/island/IslandAccent;Lcom/auralys/desktop/island/IslandPalette;Landroidx/compose/ui/graphics/Color;IILjava/lang/Object;)J
   // 128f: aload 22
   // 1291: invokevirtual com/auralys/desktop/island/IslandPalette.getBodyTop-0d7_KjU ()J
   // 1294: invokevirtual com/auralys/desktop/island/IslandInk.contrast--OWjLjI (JJ)D
   // 1297: invokestatic java/lang/Math.min (DD)D
   // 129a: invokestatic java/lang/Math.min (DD)D
   // 129d: dstore 42
   // 129f: goto 1243
   // 12a2: nop
   // 12a3: iinc 17 1
   // 12a6: goto 1192
   // 12a9: aload 0
   // 12aa: ldc_w "%.1f"
   // 12ad: astore 16
   // 12af: bipush 1
   // 12b0: anewarray 4
   // 12b3: astore 17
   // 12b5: aload 17
   // 12b7: bipush 0
   // 12b8: dload 34
   // 12ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 12bd: aastore
   // 12be: aload 17
   // 12c0: astore 17
   // 12c2: aload 16
   // 12c4: aload 17
   // 12c6: aload 17
   // 12c8: arraylength
   // 12c9: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 12cc: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 12cf: dup
   // 12d0: ldc_w "format(...)"
   // 12d3: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 12d6: ldc_w "%.1f"
   // 12d9: astore 16
   // 12db: bipush 1
   // 12dc: anewarray 4
   // 12df: astore 17
   // 12e1: aload 17
   // 12e3: bipush 0
   // 12e4: dload 36
   // 12e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 12e9: aastore
   // 12ea: aload 17
   // 12ec: astore 17
   // 12ee: aload 16
   // 12f0: aload 17
   // 12f2: aload 17
   // 12f4: arraylength
   // 12f5: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 12f8: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 12fb: dup
   // 12fc: ldc_w "format(...)"
   // 12ff: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1302: ldc_w "%.1f"
   // 1305: astore 16
   // 1307: bipush 1
   // 1308: anewarray 4
   // 130b: astore 17
   // 130d: aload 17
   // 130f: bipush 0
   // 1310: dload 38
   // 1312: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1315: aastore
   // 1316: aload 17
   // 1318: astore 17
   // 131a: aload 16
   // 131c: aload 17
   // 131e: aload 17
   // 1320: arraylength
   // 1321: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1324: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1327: dup
   // 1328: ldc_w "format(...)"
   // 132b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 132e: ldc_w "%.1f"
   // 1331: astore 16
   // 1333: bipush 1
   // 1334: anewarray 4
   // 1337: astore 17
   // 1339: aload 17
   // 133b: bipush 0
   // 133c: dload 40
   // 133e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1341: aastore
   // 1342: aload 17
   // 1344: astore 17
   // 1346: aload 16
   // 1348: aload 17
   // 134a: aload 17
   // 134c: arraylength
   // 134d: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1350: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1353: dup
   // 1354: ldc_w "format(...)"
   // 1357: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 135a: iload 13
   // 135c: iload 14
   // 135e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: the cover theme keeps its contrast for 600 random cover colours (ink \u0001, dim \u0001, unsung \u0001, play button \u0001; \u0001 dark and \u0001 light ones)" ]
   // 1363: dload 34
   // 1365: ldc2_w 7.0
   // 1368: dcmpl
   // 1369: iflt 1399
   // 136c: dload 36
   // 136e: ldc2_w 4.5
   // 1371: dcmpl
   // 1372: iflt 1399
   // 1375: dload 38
   // 1377: ldc2_w 4.5
   // 137a: dcmpl
   // 137b: iflt 1399
   // 137e: dload 40
   // 1380: ldc2_w 7.0
   // 1383: dcmpl
   // 1384: iflt 1399
   // 1387: iload 13
   // 1389: bipush 50
   // 138b: if_icmple 1399
   // 138e: iload 14
   // 1390: bipush 50
   // 1392: if_icmple 1399
   // 1395: bipush 1
   // 1396: goto 139a
   // 1399: bipush 0
   // 139a: aconst_null
   // 139b: bipush 4
   // 139c: aconst_null
   // 139d: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 13a0: aload 0
   // 13a1: ldc_w "%.2f"
   // 13a4: astore 16
   // 13a6: bipush 1
   // 13a7: anewarray 4
   // 13aa: astore 17
   // 13ac: aload 17
   // 13ae: bipush 0
   // 13af: dload 42
   // 13b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 13b4: aastore
   // 13b5: aload 17
   // 13b7: astore 17
   // 13b9: aload 16
   // 13bb: aload 17
   // 13bd: aload 17
   // 13bf: arraylength
   // 13c0: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 13c3: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 13c6: dup
   // 13c7: ldc_w "format(...)"
   // 13ca: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 13cd: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: every accent is readable (3:1) on every palette, white and dark ink included (worst \u0001:1)" ]
   // 13d2: dload 42
   // 13d4: ldc2_w 3.0
   // 13d7: dcmpl
   // 13d8: iflt 13df
   // 13db: bipush 1
   // 13dc: goto 13e0
   // 13df: bipush 0
   // 13e0: aconst_null
   // 13e1: bipush 4
   // 13e2: aconst_null
   // 13e3: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 13e6: bipush 2
   // 13e7: anewarray 43
   // 13ea: astore 17
   // 13ec: aload 17
   // 13ee: bipush 0
   // 13ef: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 13f2: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 13f5: aastore
   // 13f6: aload 17
   // 13f8: bipush 1
   // 13f9: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 13fc: invokevirtual com/auralys/desktop/island/IslandPalettes.getLIGHT ()Lcom/auralys/desktop/island/IslandPalette;
   // 13ff: aastore
   // 1400: aload 17
   // 1402: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 1405: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 140a: astore 16
   // 140c: aload 16
   // 140e: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1413: ifeq 1492
   // 1416: aload 16
   // 1418: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 141d: checkcast com/auralys/desktop/island/IslandPalette
   // 1420: astore 17
   // 1422: invokestatic com/auralys/desktop/island/IslandAccent.getEntries ()Lkotlin/enums/EnumEntries;
   // 1425: invokeinterface kotlin/enums/EnumEntries.iterator ()Ljava/util/Iterator; 1
   // 142a: astore 18
   // 142c: aload 18
   // 142e: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 1433: ifeq 140c
   // 1436: aload 18
   // 1438: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 143d: checkcast com/auralys/desktop/island/IslandAccent
   // 1440: astore 19
   // 1442: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 1445: aload 19
   // 1447: aload 17
   // 1449: ldc2_w 4294166603
   // 144c: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 144f: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 1452: bipush 0
   // 1453: bipush 8
   // 1455: aconst_null
   // 1456: invokestatic com/auralys/desktop/island/IslandPalettes.accent-HVXsYX8$default (Lcom/auralys/desktop/island/IslandPalettes;Lcom/auralys/desktop/island/IslandAccent;Lcom/auralys/desktop/island/IslandPalette;Landroidx/compose/ui/graphics/Color;IILjava/lang/Object;)J
   // 1459: lstore 20
   // 145b: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 145e: lload 20
   // 1460: aload 17
   // 1462: invokevirtual com/auralys/desktop/island/IslandPalette.getBodyBottom-0d7_KjU ()J
   // 1465: invokevirtual com/auralys/desktop/island/IslandInk.contrast--OWjLjI (JJ)D
   // 1468: ldc2_w 3.0
   // 146b: dcmpg
   // 146c: ifge 142c
   // 146f: aload 0
   // 1470: aload 19
   // 1472: aload 17
   // 1474: invokevirtual com/auralys/desktop/island/IslandPalette.getLight ()Z
   // 1477: ifeq 1480
   // 147a: ldc_w "light"
   // 147d: goto 1483
   // 1480: ldc_w "dark"
   // 1483: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandAccent;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: accent \u0001 on \u0001 is readable" ]
   // 1488: bipush 0
   // 1489: aconst_null
   // 148a: bipush 4
   // 148b: aconst_null
   // 148c: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 148f: goto 142c
   // 1492: dconst_0
   // 1493: dstore 44
   // 1495: ldc2_w 99.0
   // 1498: dstore 44
   // 149a: dconst_0
   // 149b: dstore 46
   // 149d: ldc2_w 99.0
   // 14a0: dstore 46
   // 14a2: ldc2_w 4279309080
   // 14a5: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 14a8: lstore 26
   // 14aa: sipush 600
   // 14ad: istore 28
   // 14af: bipush 0
   // 14b0: istore 29
   // 14b2: iload 29
   // 14b4: iload 28
   // 14b6: if_icmpge 1541
   // 14b9: iload 29
   // 14bb: istore 22
   // 14bd: bipush 0
   // 14be: istore 23
   // 14c0: getstatic androidx/compose/ui/graphics/Color.Companion Landroidx/compose/ui/graphics/Color$Companion;
   // 14c3: aload 1
   // 14c4: invokevirtual java/util/Random.nextFloat ()F
   // 14c7: ldc_w 360.0
   // 14ca: fmul
   // 14cb: ldc_w 0.05
   // 14ce: aload 1
   // 14cf: invokevirtual java/util/Random.nextFloat ()F
   // 14d2: ldc_w 0.9
   // 14d5: fmul
   // 14d6: fadd
   // 14d7: ldc_w 0.1
   // 14da: aload 1
   // 14db: invokevirtual java/util/Random.nextFloat ()F
   // 14de: ldc_w 0.85
   // 14e1: fmul
   // 14e2: fadd
   // 14e3: fconst_0
   // 14e4: aconst_null
   // 14e5: bipush 24
   // 14e7: aconst_null
   // 14e8: invokestatic androidx/compose/ui/graphics/Color$Companion.hsl-JlNiLsg$default (Landroidx/compose/ui/graphics/Color$Companion;FFFFLandroidx/compose/ui/graphics/colorspace/Rgb;ILjava/lang/Object;)J
   // 14eb: lstore 30
   // 14ed: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 14f0: lload 30
   // 14f2: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 14f5: invokevirtual com/auralys/desktop/island/IslandInk.lightWash-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandInk$Wash;
   // 14f8: dup
   // 14f9: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 14fc: astore 32
   // 14fe: dload 44
   // 1500: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 1503: lload 26
   // 1505: aload 32
   // 1507: invokevirtual com/auralys/desktop/island/IslandInk$Wash.getLeft-0d7_KjU ()J
   // 150a: invokevirtual com/auralys/desktop/island/IslandInk.contrast--OWjLjI (JJ)D
   // 150d: invokestatic java/lang/Math.min (DD)D
   // 1510: dstore 44
   // 1512: dload 46
   // 1514: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 1517: lload 26
   // 1519: ldc_w 0.64
   // 151c: fconst_0
   // 151d: fconst_0
   // 151e: fconst_0
   // 151f: bipush 14
   // 1521: aconst_null
   // 1522: invokestatic androidx/compose/ui/graphics/Color.copy-wmQWz5c$default (JFFFFILjava/lang/Object;)J
   // 1525: aload 32
   // 1527: invokevirtual com/auralys/desktop/island/IslandInk$Wash.getRight-0d7_KjU ()J
   // 152a: invokestatic com/auralys/desktop/island/IslandLookTestsKt.over--OWjLjI (JJ)J
   // 152d: aload 32
   // 152f: invokevirtual com/auralys/desktop/island/IslandInk$Wash.getRight-0d7_KjU ()J
   // 1532: invokevirtual com/auralys/desktop/island/IslandInk.contrast--OWjLjI (JJ)D
   // 1535: invokestatic java/lang/Math.min (DD)D
   // 1538: dstore 46
   // 153a: nop
   // 153b: iinc 29 1
   // 153e: goto 14b2
   // 1541: aload 0
   // 1542: ldc_w "%.2f"
   // 1545: astore 28
   // 1547: bipush 1
   // 1548: anewarray 4
   // 154b: astore 29
   // 154d: aload 29
   // 154f: bipush 0
   // 1550: dload 44
   // 1552: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1555: aastore
   // 1556: aload 29
   // 1558: astore 29
   // 155a: aload 28
   // 155c: aload 29
   // 155e: aload 29
   // 1560: arraylength
   // 1561: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1564: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1567: dup
   // 1568: ldc_w "format(...)"
   // 156b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 156e: ldc_w "%.2f"
   // 1571: astore 28
   // 1573: bipush 1
   // 1574: anewarray 4
   // 1577: astore 29
   // 1579: aload 29
   // 157b: bipush 0
   // 157c: dload 46
   // 157e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
   // 1581: aastore
   // 1582: aload 29
   // 1584: astore 29
   // 1586: aload 28
   // 1588: aload 29
   // 158a: aload 29
   // 158c: arraylength
   // 158d: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1590: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1593: dup
   // 1594: ldc_w "format(...)"
   // 1597: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 159a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "wash: the light wash keeps 4.5:1 for the ink on its left side and the dim lines on its right, 600 random covers (worst \u0001 and \u0001)" ]
   // 159f: dload 44
   // 15a1: ldc2_w 4.5
   // 15a4: dcmpl
   // 15a5: iflt 15b5
   // 15a8: dload 46
   // 15aa: ldc2_w 4.5
   // 15ad: dcmpl
   // 15ae: iflt 15b5
   // 15b1: bipush 1
   // 15b2: goto 15b6
   // 15b5: bipush 0
   // 15b6: aconst_null
   // 15b7: bipush 4
   // 15b8: aconst_null
   // 15b9: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 15bc: aload 0
   // 15bd: ldc_w "wash: no cover colour = no light wash, and the dark wash is marked dark"
   // 15c0: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 15c3: aconst_null
   // 15c4: invokevirtual com/auralys/desktop/island/IslandInk.lightWash-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandInk$Wash;
   // 15c7: ifnonnull 161b
   // 15ca: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 15cd: ldc2_w 4289353011
   // 15d0: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 15d3: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 15d6: invokevirtual com/auralys/desktop/island/IslandInk.wash-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandInk$Wash;
   // 15d9: dup
   // 15da: ifnull 15eb
   // 15dd: invokevirtual com/auralys/desktop/island/IslandInk$Wash.getLight ()Z
   // 15e0: ifne 15e7
   // 15e3: bipush 1
   // 15e4: goto 15ed
   // 15e7: bipush 0
   // 15e8: goto 15ed
   // 15eb: pop
   // 15ec: bipush 0
   // 15ed: ifeq 161b
   // 15f0: getstatic com/auralys/desktop/island/IslandInk.INSTANCE Lcom/auralys/desktop/island/IslandInk;
   // 15f3: ldc2_w 4289353011
   // 15f6: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 15f9: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 15fc: invokevirtual com/auralys/desktop/island/IslandInk.lightWash-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)Lcom/auralys/desktop/island/IslandInk$Wash;
   // 15ff: dup
   // 1600: ifnull 1612
   // 1603: invokevirtual com/auralys/desktop/island/IslandInk$Wash.getLight ()Z
   // 1606: bipush 1
   // 1607: if_icmpne 160e
   // 160a: bipush 1
   // 160b: goto 1614
   // 160e: bipush 0
   // 160f: goto 1614
   // 1612: pop
   // 1613: bipush 0
   // 1614: ifeq 161b
   // 1617: bipush 1
   // 1618: goto 161c
   // 161b: bipush 0
   // 161c: aconst_null
   // 161d: bipush 4
   // 161e: aconst_null
   // 161f: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1622: nop
   // 1623: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1626: pop
   // 1627: bipush 0
   // 1628: istore 6
   // 162a: aload 0
   // 162b: ldc_w "record: one turn takes 20 / 14 / 8 s for slow / normal / quick"
   // 162e: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 1631: bipush 0
   // 1632: invokevirtual com/auralys/desktop/island/IslandSpin.periodMs (I)J
   // 1635: ldc2_w 20000
   // 1638: lcmp
   // 1639: ifne 165c
   // 163c: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 163f: bipush 1
   // 1640: invokevirtual com/auralys/desktop/island/IslandSpin.periodMs (I)J
   // 1643: ldc2_w 14000
   // 1646: lcmp
   // 1647: ifne 165c
   // 164a: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 164d: bipush 2
   // 164e: invokevirtual com/auralys/desktop/island/IslandSpin.periodMs (I)J
   // 1651: ldc2_w 8000
   // 1654: lcmp
   // 1655: ifne 165c
   // 1658: bipush 1
   // 1659: goto 165d
   // 165c: bipush 0
   // 165d: aconst_null
   // 165e: bipush 4
   // 165f: aconst_null
   // 1660: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1663: fconst_0
   // 1664: fstore 7
   // 1666: bipush 1
   // 1667: istore 8
   // 1669: lconst_0
   // 166a: lstore 9
   // 166c: lload 9
   // 166e: ldc2_w 7000
   // 1671: lcmp
   // 1672: ifge 169d
   // 1675: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 1678: fload 7
   // 167a: ldc2_w 33
   // 167d: bipush 1
   // 167e: invokevirtual com/auralys/desktop/island/IslandSpin.advance (FJI)F
   // 1681: fstore 11
   // 1683: fload 11
   // 1685: fload 7
   // 1687: fcmpg
   // 1688: ifge 168e
   // 168b: bipush 0
   // 168c: istore 8
   // 168e: fload 11
   // 1690: fstore 7
   // 1692: lload 9
   // 1694: bipush 33
   // 1696: i2l
   // 1697: ladd
   // 1698: lstore 9
   // 169a: goto 166c
   // 169d: aload 0
   // 169e: ldc_w "%.1f"
   // 16a1: astore 11
   // 16a3: bipush 1
   // 16a4: anewarray 4
   // 16a7: astore 12
   // 16a9: aload 12
   // 16ab: bipush 0
   // 16ac: fload 7
   // 16ae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 16b1: aastore
   // 16b2: aload 12
   // 16b4: astore 12
   // 16b6: aload 11
   // 16b8: aload 12
   // 16ba: aload 12
   // 16bc: arraylength
   // 16bd: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 16c0: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 16c3: dup
   // 16c4: ldc_w "format(...)"
   // 16c7: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 16ca: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: 7 s at the normal speed is half a turn (\u0001 degrees) and the angle only grows until the turn is complete" ]
   // 16cf: fload 7
   // 16d1: lload 9
   // 16d3: l2f
   // 16d4: ldc_w 360.0
   // 16d7: fmul
   // 16d8: ldc_w 14000.0
   // 16db: fdiv
   // 16dc: fsub
   // 16dd: invokestatic java/lang/Math.abs (F)F
   // 16e0: ldc_w 0.5
   // 16e3: fcmpg
   // 16e4: ifge 16f0
   // 16e7: iload 8
   // 16e9: ifeq 16f0
   // 16ec: bipush 1
   // 16ed: goto 16f1
   // 16f0: bipush 0
   // 16f1: fload 7
   // 16f3: invokestatic java/lang/String.valueOf (F)Ljava/lang/String;
   // 16f6: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 16f9: fconst_0
   // 16fa: fstore 11
   // 16fc: bipush 0
   // 16fd: istore 12
   // 16ff: iload 12
   // 1701: sipush 424
   // 1704: if_icmpge 171b
   // 1707: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 170a: fload 11
   // 170c: ldc2_w 33
   // 170f: bipush 1
   // 1710: invokevirtual com/auralys/desktop/island/IslandSpin.advance (FJI)F
   // 1713: fstore 11
   // 1715: iinc 12 1
   // 1718: goto 16ff
   // 171b: aload 0
   // 171c: ldc_w "%.1f"
   // 171f: astore 12
   // 1721: bipush 1
   // 1722: anewarray 4
   // 1725: astore 13
   // 1727: aload 13
   // 1729: bipush 0
   // 172a: fload 11
   // 172c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 172f: aastore
   // 1730: aload 13
   // 1732: astore 13
   // 1734: aload 12
   // 1736: aload 13
   // 1738: aload 13
   // 173a: arraylength
   // 173b: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 173e: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1741: dup
   // 1742: ldc_w "format(...)"
   // 1745: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1748: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: 14 s of steps is one full turn (\u0001 degrees, mod 360)" ]
   // 174d: fload 11
   // 174f: ldc_w 4.0
   // 1752: fcmpg
   // 1753: iflt 175f
   // 1756: fload 11
   // 1758: ldc_w 356.0
   // 175b: fcmpl
   // 175c: ifle 1763
   // 175f: bipush 1
   // 1760: goto 1764
   // 1763: bipush 0
   // 1764: fload 11
   // 1766: invokestatic java/lang/String.valueOf (F)Ljava/lang/String;
   // 1769: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 176c: aload 0
   // 176d: ldc_w "record: a step of zero or less time does not move it"
   // 1770: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 1773: ldc_w 100.0
   // 1776: lconst_0
   // 1777: bipush 1
   // 1778: invokevirtual com/auralys/desktop/island/IslandSpin.advance (FJI)F
   // 177b: ldc_w 100.0
   // 177e: fcmpg
   // 177f: ifne 1786
   // 1782: bipush 1
   // 1783: goto 1787
   // 1786: bipush 0
   // 1787: ifeq 17aa
   // 178a: getstatic com/auralys/desktop/island/IslandSpin.INSTANCE Lcom/auralys/desktop/island/IslandSpin;
   // 178d: ldc_w 100.0
   // 1790: ldc2_w -50
   // 1793: bipush 1
   // 1794: invokevirtual com/auralys/desktop/island/IslandSpin.advance (FJI)F
   // 1797: ldc_w 100.0
   // 179a: fcmpg
   // 179b: ifne 17a2
   // 179e: bipush 1
   // 179f: goto 17a3
   // 17a2: bipush 0
   // 17a3: ifeq 17aa
   // 17a6: bipush 1
   // 17a7: goto 17ab
   // 17aa: bipush 0
   // 17ab: aconst_null
   // 17ac: bipush 4
   // 17ad: aconst_null
   // 17ae: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 17b1: nop
   // 17b2: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 17b5: pop
   // 17b6: bipush 0
   // 17b7: istore 6
   // 17b9: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 17bc: bipush 0
   // 17bd: aconst_null
   // 17be: bipush 0
   // 17bf: bipush 0
   // 17c0: bipush 0
   // 17c1: bipush 0
   // 17c2: bipush 0
   // 17c3: bipush 0
   // 17c4: aconst_null
   // 17c5: bipush 0
   // 17c6: bipush 0
   // 17c7: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 17ca: bipush 0
   // 17cb: bipush 0
   // 17cc: bipush 0
   // 17cd: bipush 0
   // 17ce: bipush 0
   // 17cf: lconst_0
   // 17d0: lconst_0
   // 17d1: bipush 0
   // 17d2: bipush 0
   // 17d3: bipush 0
   // 17d4: bipush 0
   // 17d5: bipush 0
   // 17d6: bipush 0
   // 17d7: bipush 0
   // 17d8: bipush 0
   // 17d9: aconst_null
   // 17da: aconst_null
   // 17db: aconst_null
   // 17dc: bipush 0
   // 17dd: bipush 0
   // 17de: bipush 0
   // 17df: bipush 0
   // 17e0: bipush 0
   // 17e1: bipush 0
   // 17e2: bipush 0
   // 17e3: bipush 0
   // 17e4: bipush 0
   // 17e5: bipush 0
   // 17e6: sipush -2049
   // 17e9: sipush 255
   // 17ec: aconst_null
   // 17ed: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 17f0: astore 7
   // 17f2: new com/auralys/desktop/island/IslandSim
   // 17f5: dup
   // 17f6: bipush 96
   // 17f8: bipush 0
   // 17f9: aload 7
   // 17fb: bipush 0
   // 17fc: bipush 0
   // 17fd: bipush 24
   // 17ff: aconst_null
   // 1800: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1803: astore 8
   // 1805: aload 8
   // 1807: aload 3
   // 1808: invokevirtual com/auralys/desktop/island/IslandSim.setCover (Landroidx/compose/ui/graphics/ImageBitmap;)V
   // 180b: aload 8
   // 180d: aload 4
   // 180f: invokevirtual com/auralys/desktop/island/IslandSim.setTint-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)V
   // 1812: aload 8
   // 1814: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 1817: ldc_w "demo://cover"
   // 181a: invokevirtual com/auralys/desktop/island/FakeSource.setUrl (Ljava/lang/String;)V
   // 181d: aload 8
   // 181f: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1822: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1825: aload 8
   // 1827: ldc2_w 5600
   // 182a: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 182d: pop
   // 182e: aload 8
   // 1830: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1833: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1836: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1839: fstore 9
   // 183b: aload 8
   // 183d: ldc2_w 5000
   // 1840: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1843: istore 10
   // 1845: aload 8
   // 1847: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 184a: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 184d: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1850: fstore 11
   // 1852: fload 11
   // 1854: fload 9
   // 1856: fsub
   // 1857: ldc_w 360.0
   // 185a: fadd
   // 185b: ldc_w 360.0
   // 185e: frem
   // 185f: fstore 12
   // 1861: aload 0
   // 1862: ldc_w "%.0f"
   // 1865: astore 13
   // 1867: bipush 1
   // 1868: anewarray 4
   // 186b: astore 14
   // 186d: aload 14
   // 186f: bipush 0
   // 1870: fload 12
   // 1872: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 1875: aastore
   // 1876: aload 14
   // 1878: astore 14
   // 187a: aload 13
   // 187c: aload 14
   // 187e: aload 14
   // 1880: arraylength
   // 1881: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1884: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1887: dup
   // 1888: ldc_w "format(...)"
   // 188b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 188e: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: it turns while the song plays (\u0001 degrees in 5 s, about 129 expected)" ]
   // 1893: fload 12
   // 1895: ldc_w 128.6
   // 1898: fsub
   // 1899: invokestatic java/lang/Math.abs (F)F
   // 189c: ldc 8.0
   // 189e: fcmpg
   // 189f: ifge 18a6
   // 18a2: bipush 1
   // 18a3: goto 18a7
   // 18a6: bipush 0
   // 18a7: fload 12
   // 18a9: invokestatic java/lang/String.valueOf (F)Ljava/lang/String;
   // 18ac: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 18af: aload 0
   // 18b0: iload 10
   // 18b2: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: it draws at most 30 frames a second at the full level (\u0001 frames in 5 s)" ]
   // 18b7: bipush 100
   // 18b9: iload 10
   // 18bb: if_icmpgt 18ce
   // 18be: iload 10
   // 18c0: sipush 171
   // 18c3: if_icmpge 18ca
   // 18c6: bipush 1
   // 18c7: goto 18cf
   // 18ca: bipush 0
   // 18cb: goto 18cf
   // 18ce: bipush 0
   // 18cf: iload 10
   // 18d1: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
   // 18d4: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 18d7: aload 8
   // 18d9: invokestatic com/auralys/desktop/island/IslandLookTestsKt.coverPixels (Lcom/auralys/desktop/island/IslandSim;)[I
   // 18dc: astore 13
   // 18de: aload 8
   // 18e0: ldc2_w 1500
   // 18e3: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 18e6: pop
   // 18e7: aload 8
   // 18e9: invokestatic com/auralys/desktop/island/IslandLookTestsKt.coverPixels (Lcom/auralys/desktop/island/IslandSim;)[I
   // 18ec: astore 14
   // 18ee: aload 0
   // 18ef: aload 13
   // 18f1: aload 14
   // 18f3: invokestatic com/auralys/desktop/island/IslandLookTestsKt.differing ([I[I)I
   // 18f6: aload 13
   // 18f8: arraylength
   // 18f9: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: the picture really changes as it turns (\u0001 of \u0001 cover pixels differ)" ]
   // 18fe: aload 13
   // 1900: aload 14
   // 1902: invokestatic com/auralys/desktop/island/IslandLookTestsKt.differing ([I[I)I
   // 1905: bipush 20
   // 1907: if_icmple 190e
   // 190a: bipush 1
   // 190b: goto 190f
   // 190e: bipush 0
   // 190f: aconst_null
   // 1910: bipush 4
   // 1911: aconst_null
   // 1912: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1915: aload 8
   // 1917: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 191a: bipush 0
   // 191b: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 191e: aload 8
   // 1920: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1923: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1926: aload 8
   // 1928: ldc2_w 300
   // 192b: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 192e: pop
   // 192f: aload 8
   // 1931: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1934: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1937: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 193a: fstore 15
   // 193c: aload 8
   // 193e: ldc2_w 60000
   // 1941: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1944: istore 16
   // 1946: aload 0
   // 1947: ldc_w "%.1f"
   // 194a: astore 17
   // 194c: bipush 1
   // 194d: anewarray 4
   // 1950: astore 18
   // 1952: aload 18
   // 1954: bipush 0
   // 1955: fload 15
   // 1957: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 195a: aastore
   // 195b: aload 18
   // 195d: astore 18
   // 195f: aload 17
   // 1961: aload 18
   // 1963: aload 18
   // 1965: arraylength
   // 1966: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1969: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 196c: dup
   // 196d: ldc_w "format(...)"
   // 1970: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1973: ldc_w "%.1f"
   // 1976: astore 17
   // 1978: bipush 1
   // 1979: anewarray 4
   // 197c: astore 18
   // 197e: aload 18
   // 1980: bipush 0
   // 1981: aload 8
   // 1983: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1986: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1989: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 198c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 198f: aastore
   // 1990: aload 18
   // 1992: astore 18
   // 1994: aload 17
   // 1996: aload 18
   // 1998: aload 18
   // 199a: arraylength
   // 199b: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 199e: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 19a1: dup
   // 19a2: ldc_w "format(...)"
   // 19a5: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 19a8: iload 16
   // 19aa: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: paused, it stays where it stopped and the island draws 0 frames in 60 s (angle \u0001 then \u0001, \u0001 frames)" ]
   // 19af: aload 8
   // 19b1: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 19b4: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 19b7: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 19ba: fload 15
   // 19bc: fcmpg
   // 19bd: ifne 19c4
   // 19c0: bipush 1
   // 19c1: goto 19c5
   // 19c4: bipush 0
   // 19c5: ifeq 19d1
   // 19c8: iload 16
   // 19ca: ifne 19d1
   // 19cd: bipush 1
   // 19ce: goto 19d2
   // 19d1: bipush 0
   // 19d2: aconst_null
   // 19d3: bipush 4
   // 19d4: aconst_null
   // 19d5: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 19d8: aload 8
   // 19da: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 19dd: bipush 1
   // 19de: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 19e1: aload 8
   // 19e3: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 19e6: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 19e9: aload 8
   // 19eb: ldc2_w 120
   // 19ee: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 19f1: pop
   // 19f2: aload 8
   // 19f4: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 19f7: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 19fa: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 19fd: fstore 17
   // 19ff: fload 17
   // 1a01: fload 15
   // 1a03: fsub
   // 1a04: ldc_w 360.0
   // 1a07: fadd
   // 1a08: ldc_w 360.0
   // 1a0b: frem
   // 1a0c: fstore 18
   // 1a0e: aload 0
   // 1a0f: ldc_w "%.1f"
   // 1a12: astore 19
   // 1a14: bipush 1
   // 1a15: anewarray 4
   // 1a18: astore 20
   // 1a1a: aload 20
   // 1a1c: bipush 0
   // 1a1d: fload 18
   // 1a1f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 1a22: aastore
   // 1a23: aload 20
   // 1a25: astore 20
   // 1a27: aload 19
   // 1a29: aload 20
   // 1a2b: aload 20
   // 1a2d: arraylength
   // 1a2e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1a31: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1a34: dup
   // 1a35: ldc_w "format(...)"
   // 1a38: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1a3b: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: on resume it goes on from there, no jump back to the start and none forward (\u0001 degrees in 120 ms)" ]
   // 1a40: fconst_0
   // 1a41: fload 18
   // 1a43: fcmpg
   // 1a44: ifgt 1a58
   // 1a47: fload 18
   // 1a49: ldc_w 12.0
   // 1a4c: fcmpg
   // 1a4d: ifgt 1a54
   // 1a50: bipush 1
   // 1a51: goto 1a59
   // 1a54: bipush 0
   // 1a55: goto 1a59
   // 1a58: bipush 0
   // 1a59: fload 18
   // 1a5b: invokestatic java/lang/String.valueOf (F)Ljava/lang/String;
   // 1a5e: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1a61: new com/auralys/desktop/island/IslandSim
   // 1a64: dup
   // 1a65: bipush 96
   // 1a67: bipush 0
   // 1a68: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 1a6b: bipush 0
   // 1a6c: bipush 0
   // 1a6d: bipush 24
   // 1a6f: aconst_null
   // 1a70: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1a73: astore 19
   // 1a75: aload 19
   // 1a77: aload 3
   // 1a78: invokevirtual com/auralys/desktop/island/IslandSim.setCover (Landroidx/compose/ui/graphics/ImageBitmap;)V
   // 1a7b: aload 19
   // 1a7d: aload 4
   // 1a7f: invokevirtual com/auralys/desktop/island/IslandSim.setTint-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)V
   // 1a82: aload 19
   // 1a84: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 1a87: ldc_w "demo://cover"
   // 1a8a: invokevirtual com/auralys/desktop/island/FakeSource.setUrl (Ljava/lang/String;)V
   // 1a8d: aload 19
   // 1a8f: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1a92: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1a95: aload 19
   // 1a97: ldc2_w 5600
   // 1a9a: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1a9d: pop
   // 1a9e: aload 19
   // 1aa0: invokestatic com/auralys/desktop/island/IslandLookTestsKt.coverPixels (Lcom/auralys/desktop/island/IslandSim;)[I
   // 1aa3: astore 20
   // 1aa5: aload 19
   // 1aa7: ldc2_w 1500
   // 1aaa: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1aad: pop
   // 1aae: aload 0
   // 1aaf: aload 20
   // 1ab1: aload 19
   // 1ab3: invokestatic com/auralys/desktop/island/IslandLookTestsKt.coverPixels (Lcom/auralys/desktop/island/IslandSim;)[I
   // 1ab6: invokestatic com/auralys/desktop/island/IslandLookTestsKt.differing ([I[I)I
   // 1ab9: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: the rounded-square cover does not move (\u0001 pixels differ)" ]
   // 1abe: aload 20
   // 1ac0: aload 19
   // 1ac2: invokestatic com/auralys/desktop/island/IslandLookTestsKt.coverPixels (Lcom/auralys/desktop/island/IslandSim;)[I
   // 1ac5: invokestatic com/auralys/desktop/island/IslandLookTestsKt.differing ([I[I)I
   // 1ac8: ifne 1ae7
   // 1acb: aload 19
   // 1acd: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1ad0: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1ad3: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1ad6: fconst_0
   // 1ad7: fcmpg
   // 1ad8: ifne 1adf
   // 1adb: bipush 1
   // 1adc: goto 1ae0
   // 1adf: bipush 0
   // 1ae0: ifeq 1ae7
   // 1ae3: bipush 1
   // 1ae4: goto 1ae8
   // 1ae7: bipush 0
   // 1ae8: aconst_null
   // 1ae9: bipush 4
   // 1aea: aconst_null
   // 1aeb: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1aee: nop
   // 1aef: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1af2: pop
   // 1af3: bipush 0
   // 1af4: istore 6
   // 1af6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 1af9: bipush 0
   // 1afa: aconst_null
   // 1afb: bipush 0
   // 1afc: bipush 0
   // 1afd: bipush 0
   // 1afe: bipush 0
   // 1aff: bipush 0
   // 1b00: bipush 0
   // 1b01: aconst_null
   // 1b02: bipush 0
   // 1b03: bipush 0
   // 1b04: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 1b07: bipush 0
   // 1b08: bipush 0
   // 1b09: bipush 0
   // 1b0a: bipush 0
   // 1b0b: bipush 0
   // 1b0c: lconst_0
   // 1b0d: lconst_0
   // 1b0e: bipush 0
   // 1b0f: bipush 0
   // 1b10: bipush 0
   // 1b11: bipush 0
   // 1b12: bipush 0
   // 1b13: bipush 0
   // 1b14: bipush 0
   // 1b15: bipush 0
   // 1b16: aconst_null
   // 1b17: aconst_null
   // 1b18: aconst_null
   // 1b19: bipush 0
   // 1b1a: bipush 0
   // 1b1b: bipush 0
   // 1b1c: bipush 0
   // 1b1d: bipush 0
   // 1b1e: bipush 0
   // 1b1f: bipush 0
   // 1b20: bipush 0
   // 1b21: bipush 0
   // 1b22: bipush 0
   // 1b23: sipush -2049
   // 1b26: sipush 255
   // 1b29: aconst_null
   // 1b2a: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 1b2d: astore 7
   // 1b2f: new com/auralys/desktop/island/IslandSim
   // 1b32: dup
   // 1b33: bipush 96
   // 1b35: bipush 1
   // 1b36: aload 7
   // 1b38: bipush 0
   // 1b39: bipush 0
   // 1b3a: bipush 24
   // 1b3c: aconst_null
   // 1b3d: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1b40: astore 8
   // 1b42: aload 8
   // 1b44: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1b47: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1b4a: aload 8
   // 1b4c: ldc2_w 5600
   // 1b4f: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1b52: pop
   // 1b53: aload 8
   // 1b55: ldc2_w 5000
   // 1b58: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1b5b: istore 9
   // 1b5d: aload 0
   // 1b5e: iload 9
   // 1b60: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: at the middle level it draws at most 20 frames a second (\u0001 frames in 5 s)" ]
   // 1b65: bipush 60
   // 1b67: iload 9
   // 1b69: if_icmpgt 1b7b
   // 1b6c: iload 9
   // 1b6e: bipush 116
   // 1b70: if_icmpge 1b77
   // 1b73: bipush 1
   // 1b74: goto 1b7c
   // 1b77: bipush 0
   // 1b78: goto 1b7c
   // 1b7b: bipush 0
   // 1b7c: iload 9
   // 1b7e: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
   // 1b81: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 1b84: new com/auralys/desktop/island/IslandSim
   // 1b87: dup
   // 1b88: bipush 96
   // 1b8a: bipush 2
   // 1b8b: aload 7
   // 1b8d: bipush 0
   // 1b8e: bipush 0
   // 1b8f: bipush 24
   // 1b91: aconst_null
   // 1b92: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1b95: astore 10
   // 1b97: aload 10
   // 1b99: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1b9c: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1b9f: aload 10
   // 1ba1: ldc2_w 5600
   // 1ba4: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1ba7: pop
   // 1ba8: aload 10
   // 1baa: ldc2_w 10000
   // 1bad: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1bb0: istore 11
   // 1bb2: aload 0
   // 1bb3: iload 11
   // 1bb5: aload 10
   // 1bb7: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1bba: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1bbd: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1bc0: invokedynamic makeConcatWithConstants (IF)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: at the lightest level it is still (0 frames in 10 s, drew \u0001, angle \u0001)" ]
   // 1bc5: iload 11
   // 1bc7: ifne 1be6
   // 1bca: aload 10
   // 1bcc: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1bcf: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1bd2: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1bd5: fconst_0
   // 1bd6: fcmpg
   // 1bd7: ifne 1bde
   // 1bda: bipush 1
   // 1bdb: goto 1bdf
   // 1bde: bipush 0
   // 1bdf: ifeq 1be6
   // 1be2: bipush 1
   // 1be3: goto 1be7
   // 1be6: bipush 0
   // 1be7: aconst_null
   // 1be8: bipush 4
   // 1be9: aconst_null
   // 1bea: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1bed: new com/auralys/desktop/island/IslandSim
   // 1bf0: dup
   // 1bf1: bipush 96
   // 1bf3: bipush 0
   // 1bf4: aload 7
   // 1bf6: bipush 0
   // 1bf7: aconst_null
   // 1bf8: bipush 0
   // 1bf9: bipush 0
   // 1bfa: bipush 0
   // 1bfb: bipush 0
   // 1bfc: bipush 0
   // 1bfd: bipush 0
   // 1bfe: aconst_null
   // 1bff: bipush 0
   // 1c00: bipush 0
   // 1c01: aconst_null
   // 1c02: bipush 0
   // 1c03: bipush 0
   // 1c04: bipush 0
   // 1c05: bipush 0
   // 1c06: bipush 0
   // 1c07: lconst_0
   // 1c08: lconst_0
   // 1c09: bipush 0
   // 1c0a: bipush 0
   // 1c0b: bipush 0
   // 1c0c: bipush 0
   // 1c0d: bipush 0
   // 1c0e: bipush 0
   // 1c0f: bipush 0
   // 1c10: bipush 0
   // 1c11: aconst_null
   // 1c12: aconst_null
   // 1c13: aconst_null
   // 1c14: bipush 0
   // 1c15: bipush 0
   // 1c16: bipush 0
   // 1c17: bipush 0
   // 1c18: bipush 0
   // 1c19: bipush 0
   // 1c1a: bipush 0
   // 1c1b: bipush 0
   // 1c1c: bipush 0
   // 1c1d: bipush 0
   // 1c1e: ldc_w -1073741825
   // 1c21: sipush 255
   // 1c24: aconst_null
   // 1c25: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 1c28: bipush 0
   // 1c29: bipush 0
   // 1c2a: bipush 24
   // 1c2c: aconst_null
   // 1c2d: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1c30: astore 12
   // 1c32: aload 12
   // 1c34: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1c37: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1c3a: aload 12
   // 1c3c: ldc2_w 5600
   // 1c3f: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1c42: pop
   // 1c43: aload 12
   // 1c45: ldc2_w 5000
   // 1c48: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1c4b: pop
   // 1c4c: aload 0
   // 1c4d: aload 12
   // 1c4f: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1c52: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1c55: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1c58: invokedynamic makeConcatWithConstants (F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: with the motion switched off it does not turn (angle \u0001)" ]
   // 1c5d: aload 12
   // 1c5f: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1c62: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1c65: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1c68: fconst_0
   // 1c69: fcmpg
   // 1c6a: ifne 1c71
   // 1c6d: bipush 1
   // 1c6e: goto 1c72
   // 1c71: bipush 0
   // 1c72: aconst_null
   // 1c73: bipush 4
   // 1c74: aconst_null
   // 1c75: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1c78: new com/auralys/desktop/island/IslandSim
   // 1c7b: dup
   // 1c7c: bipush 96
   // 1c7e: bipush 0
   // 1c7f: aload 7
   // 1c81: bipush 0
   // 1c82: aconst_null
   // 1c83: bipush 0
   // 1c84: bipush 0
   // 1c85: bipush 0
   // 1c86: bipush 0
   // 1c87: bipush 0
   // 1c88: bipush 0
   // 1c89: aconst_null
   // 1c8a: bipush 0
   // 1c8b: bipush 0
   // 1c8c: aconst_null
   // 1c8d: bipush 0
   // 1c8e: bipush 0
   // 1c8f: bipush 0
   // 1c90: bipush 0
   // 1c91: bipush 0
   // 1c92: lconst_0
   // 1c93: lconst_0
   // 1c94: bipush 0
   // 1c95: bipush 0
   // 1c96: bipush 0
   // 1c97: bipush 0
   // 1c98: bipush 0
   // 1c99: bipush 0
   // 1c9a: bipush 0
   // 1c9b: bipush 0
   // 1c9c: aconst_null
   // 1c9d: aconst_null
   // 1c9e: aconst_null
   // 1c9f: bipush 0
   // 1ca0: bipush 0
   // 1ca1: bipush 0
   // 1ca2: bipush 0
   // 1ca3: bipush 0
   // 1ca4: bipush 0
   // 1ca5: bipush 0
   // 1ca6: bipush 0
   // 1ca7: bipush 0
   // 1ca8: bipush 0
   // 1ca9: sipush -1025
   // 1cac: sipush 255
   // 1caf: aconst_null
   // 1cb0: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 1cb3: bipush 0
   // 1cb4: bipush 0
   // 1cb5: bipush 24
   // 1cb7: aconst_null
   // 1cb8: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1cbb: astore 13
   // 1cbd: aload 13
   // 1cbf: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1cc2: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1cc5: aload 13
   // 1cc7: ldc2_w 5600
   // 1cca: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1ccd: pop
   // 1cce: aload 13
   // 1cd0: ldc2_w 5000
   // 1cd3: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1cd6: pop
   // 1cd7: aload 0
   // 1cd8: aload 13
   // 1cda: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1cdd: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1ce0: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1ce3: invokedynamic makeConcatWithConstants (F)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: with the app's 'Animasi halus' switched off it does not turn either (angle \u0001), and the setting reaches the island's configuration" ]
   // 1ce8: aload 13
   // 1cea: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1ced: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1cf0: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1cf3: fconst_0
   // 1cf4: fcmpg
   // 1cf5: ifne 1cfc
   // 1cf8: bipush 1
   // 1cf9: goto 1cfd
   // 1cfc: bipush 0
   // 1cfd: ifeq 1e0d
   // 1d00: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 1d03: new com/auralys/desktop/Settings
   // 1d06: dup
   // 1d07: aconst_null
   // 1d08: aconst_null
   // 1d09: fconst_0
   // 1d0a: aconst_null
   // 1d0b: bipush 0
   // 1d0c: bipush 0
   // 1d0d: bipush 0
   // 1d0e: bipush 0
   // 1d0f: fconst_0
   // 1d10: aconst_null
   // 1d11: fconst_0
   // 1d12: bipush 0
   // 1d13: bipush 0
   // 1d14: aconst_null
   // 1d15: aconst_null
   // 1d16: bipush 0
   // 1d17: bipush 0
   // 1d18: bipush 0
   // 1d19: aconst_null
   // 1d1a: aconst_null
   // 1d1b: bipush 0
   // 1d1c: aconst_null
   // 1d1d: aconst_null
   // 1d1e: bipush 0
   // 1d1f: bipush 0
   // 1d20: aconst_null
   // 1d21: bipush 0
   // 1d22: bipush 0
   // 1d23: bipush 0
   // 1d24: bipush 0
   // 1d25: bipush 0
   // 1d26: bipush 0
   // 1d27: bipush 0
   // 1d28: bipush 0
   // 1d29: bipush 0
   // 1d2a: bipush 0
   // 1d2b: bipush 0
   // 1d2c: bipush 0
   // 1d2d: bipush 0
   // 1d2e: bipush 0
   // 1d2f: aconst_null
   // 1d30: bipush 0
   // 1d31: bipush 0
   // 1d32: aconst_null
   // 1d33: aconst_null
   // 1d34: bipush 0
   // 1d35: bipush 0
   // 1d36: bipush 0
   // 1d37: bipush 0
   // 1d38: bipush 0
   // 1d39: bipush 0
   // 1d3a: bipush 0
   // 1d3b: bipush 0
   // 1d3c: bipush 0
   // 1d3d: bipush 0
   // 1d3e: bipush 0
   // 1d3f: bipush 0
   // 1d40: bipush 0
   // 1d41: bipush 0
   // 1d42: bipush 0
   // 1d43: bipush 0
   // 1d44: bipush 0
   // 1d45: bipush 0
   // 1d46: bipush 0
   // 1d47: bipush 0
   // 1d48: bipush 0
   // 1d49: bipush 0
   // 1d4a: bipush 0
   // 1d4b: bipush 0
   // 1d4c: aconst_null
   // 1d4d: bipush 0
   // 1d4e: bipush 0
   // 1d4f: bipush 0
   // 1d50: bipush 0
   // 1d51: bipush 0
   // 1d52: bipush 0
   // 1d53: aconst_null
   // 1d54: aconst_null
   // 1d55: bipush 0
   // 1d56: bipush 0
   // 1d57: bipush 0
   // 1d58: bipush 0
   // 1d59: bipush 0
   // 1d5a: bipush 0
   // 1d5b: bipush 0
   // 1d5c: bipush 0
   // 1d5d: bipush 0
   // 1d5e: bipush 0
   // 1d5f: bipush 0
   // 1d60: bipush 0
   // 1d61: bipush 0
   // 1d62: bipush 0
   // 1d63: bipush 0
   // 1d64: aconst_null
   // 1d65: aconst_null
   // 1d66: aconst_null
   // 1d67: bipush 0
   // 1d68: bipush 0
   // 1d69: bipush 0
   // 1d6a: bipush 0
   // 1d6b: bipush 0
   // 1d6c: bipush 0
   // 1d6d: bipush 0
   // 1d6e: bipush 0
   // 1d6f: bipush 0
   // 1d70: bipush 0
   // 1d71: bipush -17
   // 1d73: bipush -1
   // 1d74: bipush -1
   // 1d75: sipush 1023
   // 1d78: aconst_null
   // 1d79: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1d7c: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 1d7f: invokevirtual com/auralys/desktop/island/IslandConfig.getAppAnimations ()Z
   // 1d82: ifne 1e0d
   // 1d85: getstatic com/auralys/desktop/island/IslandSettingsMap.INSTANCE Lcom/auralys/desktop/island/IslandSettingsMap;
   // 1d88: new com/auralys/desktop/Settings
   // 1d8b: dup
   // 1d8c: aconst_null
   // 1d8d: aconst_null
   // 1d8e: fconst_0
   // 1d8f: aconst_null
   // 1d90: bipush 0
   // 1d91: bipush 0
   // 1d92: bipush 0
   // 1d93: bipush 0
   // 1d94: fconst_0
   // 1d95: aconst_null
   // 1d96: fconst_0
   // 1d97: bipush 0
   // 1d98: bipush 0
   // 1d99: aconst_null
   // 1d9a: aconst_null
   // 1d9b: bipush 0
   // 1d9c: bipush 0
   // 1d9d: bipush 0
   // 1d9e: aconst_null
   // 1d9f: aconst_null
   // 1da0: bipush 0
   // 1da1: aconst_null
   // 1da2: aconst_null
   // 1da3: bipush 0
   // 1da4: bipush 0
   // 1da5: aconst_null
   // 1da6: bipush 0
   // 1da7: bipush 0
   // 1da8: bipush 0
   // 1da9: bipush 0
   // 1daa: bipush 0
   // 1dab: bipush 0
   // 1dac: bipush 0
   // 1dad: bipush 0
   // 1dae: bipush 0
   // 1daf: bipush 0
   // 1db0: bipush 0
   // 1db1: bipush 0
   // 1db2: bipush 0
   // 1db3: bipush 0
   // 1db4: aconst_null
   // 1db5: bipush 0
   // 1db6: bipush 0
   // 1db7: aconst_null
   // 1db8: aconst_null
   // 1db9: bipush 0
   // 1dba: bipush 0
   // 1dbb: bipush 0
   // 1dbc: bipush 0
   // 1dbd: bipush 0
   // 1dbe: bipush 0
   // 1dbf: bipush 0
   // 1dc0: bipush 0
   // 1dc1: bipush 0
   // 1dc2: bipush 0
   // 1dc3: bipush 0
   // 1dc4: bipush 0
   // 1dc5: bipush 0
   // 1dc6: bipush 0
   // 1dc7: bipush 0
   // 1dc8: bipush 0
   // 1dc9: bipush 0
   // 1dca: bipush 0
   // 1dcb: bipush 0
   // 1dcc: bipush 0
   // 1dcd: bipush 0
   // 1dce: bipush 0
   // 1dcf: bipush 0
   // 1dd0: bipush 0
   // 1dd1: aconst_null
   // 1dd2: bipush 0
   // 1dd3: bipush 0
   // 1dd4: bipush 0
   // 1dd5: bipush 0
   // 1dd6: bipush 0
   // 1dd7: bipush 0
   // 1dd8: aconst_null
   // 1dd9: aconst_null
   // 1dda: bipush 0
   // 1ddb: bipush 0
   // 1ddc: bipush 0
   // 1ddd: bipush 0
   // 1dde: bipush 0
   // 1ddf: bipush 0
   // 1de0: bipush 0
   // 1de1: bipush 0
   // 1de2: bipush 0
   // 1de3: bipush 0
   // 1de4: bipush 0
   // 1de5: bipush 0
   // 1de6: bipush 0
   // 1de7: bipush 0
   // 1de8: bipush 0
   // 1de9: aconst_null
   // 1dea: aconst_null
   // 1deb: aconst_null
   // 1dec: bipush 0
   // 1ded: bipush 0
   // 1dee: bipush 0
   // 1def: bipush 0
   // 1df0: bipush 0
   // 1df1: bipush 0
   // 1df2: bipush 0
   // 1df3: bipush 0
   // 1df4: bipush 0
   // 1df5: bipush 0
   // 1df6: bipush -1
   // 1df7: bipush -1
   // 1df8: bipush -1
   // 1df9: sipush 1023
   // 1dfc: aconst_null
   // 1dfd: invokespecial com/auralys/desktop/Settings.<init> (Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZZFLjava/lang/String;FZZLjava/lang/String;Ljava/util/List;IZZLjava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;IZLjava/lang/String;ZZZIZIZZZZZZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZIZZIIZZIIIZZIZZIZZZIZZILjava/lang/String;IZIIZZLjava/lang/String;Ljava/lang/String;IIIIIIIIZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZZIIIZIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1e00: invokevirtual com/auralys/desktop/island/IslandSettingsMap.configOf (Lcom/auralys/desktop/Settings;)Lcom/auralys/desktop/island/IslandConfig;
   // 1e03: invokevirtual com/auralys/desktop/island/IslandConfig.getAppAnimations ()Z
   // 1e06: ifeq 1e0d
   // 1e09: bipush 1
   // 1e0a: goto 1e0e
   // 1e0d: bipush 0
   // 1e0e: aconst_null
   // 1e0f: bipush 4
   // 1e10: aconst_null
   // 1e11: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1e14: new com/auralys/desktop/island/IslandSim
   // 1e17: dup
   // 1e18: bipush 96
   // 1e1a: bipush 0
   // 1e1b: aload 7
   // 1e1d: bipush 0
   // 1e1e: aconst_null
   // 1e1f: bipush 0
   // 1e20: bipush 0
   // 1e21: bipush 0
   // 1e22: bipush 0
   // 1e23: bipush 0
   // 1e24: bipush 0
   // 1e25: aconst_null
   // 1e26: bipush 0
   // 1e27: bipush 0
   // 1e28: aconst_null
   // 1e29: bipush 0
   // 1e2a: bipush 0
   // 1e2b: bipush 0
   // 1e2c: bipush 0
   // 1e2d: bipush 0
   // 1e2e: lconst_0
   // 1e2f: lconst_0
   // 1e30: bipush 0
   // 1e31: bipush 0
   // 1e32: bipush 0
   // 1e33: bipush 0
   // 1e34: bipush 0
   // 1e35: bipush 0
   // 1e36: bipush 0
   // 1e37: bipush 0
   // 1e38: aconst_null
   // 1e39: aconst_null
   // 1e3a: aconst_null
   // 1e3b: bipush 0
   // 1e3c: bipush 0
   // 1e3d: bipush 0
   // 1e3e: bipush 0
   // 1e3f: bipush 0
   // 1e40: bipush 0
   // 1e41: bipush 0
   // 1e42: bipush 0
   // 1e43: bipush 0
   // 1e44: bipush 0
   // 1e45: ldc_w -34603009
   // 1e48: sipush 255
   // 1e4b: aconst_null
   // 1e4c: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 1e4f: bipush 0
   // 1e50: bipush 0
   // 1e51: bipush 24
   // 1e53: aconst_null
   // 1e54: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1e57: astore 14
   // 1e59: aload 14
   // 1e5b: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1e5e: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1e61: aload 14
   // 1e63: ldc2_w 5600
   // 1e66: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1e69: pop
   // 1e6a: aload 14
   // 1e6c: ldc2_w 10000
   // 1e6f: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1e72: istore 15
   // 1e74: aload 0
   // 1e75: iload 15
   // 1e77: aload 14
   // 1e79: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1e7c: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1e7f: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1e82: invokedynamic makeConcatWithConstants (IF)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: with the cover switched off nothing turns and nothing draws (drew \u0001 frames in 10 s, angle \u0001)" ]
   // 1e87: iload 15
   // 1e89: ifne 1ea8
   // 1e8c: aload 14
   // 1e8e: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1e91: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1e94: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1e97: fconst_0
   // 1e98: fcmpg
   // 1e99: ifne 1ea0
   // 1e9c: bipush 1
   // 1e9d: goto 1ea1
   // 1ea0: bipush 0
   // 1ea1: ifeq 1ea8
   // 1ea4: bipush 1
   // 1ea5: goto 1ea9
   // 1ea8: bipush 0
   // 1ea9: aconst_null
   // 1eaa: bipush 4
   // 1eab: aconst_null
   // 1eac: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1eaf: new com/auralys/desktop/island/IslandSim
   // 1eb2: dup
   // 1eb3: bipush 96
   // 1eb5: bipush 0
   // 1eb6: aload 7
   // 1eb8: bipush 0
   // 1eb9: bipush 0
   // 1eba: bipush 24
   // 1ebc: aconst_null
   // 1ebd: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1ec0: astore 16
   // 1ec2: aload 16
   // 1ec4: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1ec7: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1eca: aload 16
   // 1ecc: ldc2_w 5600
   // 1ecf: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1ed2: pop
   // 1ed3: aload 16
   // 1ed5: ldc 17.0
   // 1ed7: invokevirtual com/auralys/desktop/island/IslandSim.hover (F)V
   // 1eda: aload 16
   // 1edc: ldc2_w 1800
   // 1edf: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1ee2: pop
   // 1ee3: aload 16
   // 1ee5: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1ee8: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1eeb: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1eee: fstore 17
   // 1ef0: aload 16
   // 1ef2: ldc2_w 2000
   // 1ef5: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1ef8: pop
   // 1ef9: aload 0
   // 1efa: ldc_w "%.0f"
   // 1efd: astore 18
   // 1eff: bipush 1
   // 1f00: anewarray 4
   // 1f03: astore 19
   // 1f05: aload 19
   // 1f07: bipush 0
   // 1f08: aload 16
   // 1f0a: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1f0d: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1f10: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1f13: fload 17
   // 1f15: fsub
   // 1f16: ldc_w 360.0
   // 1f19: fadd
   // 1f1a: ldc_w 360.0
   // 1f1d: frem
   // 1f1e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 1f21: aastore
   // 1f22: aload 19
   // 1f24: astore 19
   // 1f26: aload 18
   // 1f28: aload 19
   // 1f2a: aload 19
   // 1f2c: arraylength
   // 1f2d: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 1f30: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 1f33: dup
   // 1f34: ldc_w "format(...)"
   // 1f37: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 1f3a: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: it also turns in the open music view (\u0001 degrees in 2 s)" ]
   // 1f3f: aload 16
   // 1f41: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1f44: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1f47: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1f4a: fload 17
   // 1f4c: fsub
   // 1f4d: ldc_w 360.0
   // 1f50: fadd
   // 1f51: ldc_w 360.0
   // 1f54: frem
   // 1f55: ldc_w 51.4
   // 1f58: fsub
   // 1f59: invokestatic java/lang/Math.abs (F)F
   // 1f5c: ldc_w 6.0
   // 1f5f: fcmpg
   // 1f60: ifge 1f67
   // 1f63: bipush 1
   // 1f64: goto 1f68
   // 1f67: bipush 0
   // 1f68: aconst_null
   // 1f69: bipush 4
   // 1f6a: aconst_null
   // 1f6b: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1f6e: new com/auralys/desktop/island/IslandSim
   // 1f71: dup
   // 1f72: bipush 96
   // 1f74: bipush 0
   // 1f75: aload 7
   // 1f77: bipush 0
   // 1f78: bipush 0
   // 1f79: bipush 24
   // 1f7b: aconst_null
   // 1f7c: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1f7f: astore 18
   // 1f81: aload 18
   // 1f83: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1f86: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 1f89: aload 18
   // 1f8b: ldc2_w 1500
   // 1f8e: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 1f91: pop
   // 1f92: aload 0
   // 1f93: aload 18
   // 1f95: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1f98: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1f9b: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1f9e: aload 18
   // 1fa0: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1fa3: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 1fa6: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 1fa9: invokedynamic makeConcatWithConstants (FLcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "record: it does not turn behind a toast (angle \u0001, surface \u0001)" ]
   // 1fae: aload 18
   // 1fb0: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1fb3: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 1fb6: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 1fb9: getstatic com/auralys/desktop/island/IslandSurface.TOAST Lcom/auralys/desktop/island/IslandSurface;
   // 1fbc: if_acmpne 1fdb
   // 1fbf: aload 18
   // 1fc1: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 1fc4: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 1fc7: invokevirtual com/auralys/desktop/island/IslandUiState.getSpin ()F
   // 1fca: fconst_0
   // 1fcb: fcmpg
   // 1fcc: ifne 1fd3
   // 1fcf: bipush 1
   // 1fd0: goto 1fd4
   // 1fd3: bipush 0
   // 1fd4: ifeq 1fdb
   // 1fd7: bipush 1
   // 1fd8: goto 1fdc
   // 1fdb: bipush 0
   // 1fdc: aconst_null
   // 1fdd: bipush 4
   // 1fde: aconst_null
   // 1fdf: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1fe2: nop
   // 1fe3: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 1fe6: pop
   // 1fe7: bipush 0
   // 1fe8: istore 6
   // 1fea: new com/auralys/desktop/island/IslandSim
   // 1fed: dup
   // 1fee: bipush 96
   // 1ff0: bipush 0
   // 1ff1: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 1ff4: bipush 0
   // 1ff5: bipush 0
   // 1ff6: bipush 24
   // 1ff8: aconst_null
   // 1ff9: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 1ffc: astore 7
   // 1ffe: aload 7
   // 2000: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 2003: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 2006: aload 7
   // 2008: ldc2_w 5600
   // 200b: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 200e: pop
   // 200f: aload 7
   // 2011: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$8$mid (Lcom/auralys/desktop/island/IslandSim;)I
   // 2014: istore 8
   // 2016: aload 7
   // 2018: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 201b: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 201e: bipush 0
   // 201f: aconst_null
   // 2020: bipush 0
   // 2021: bipush 0
   // 2022: bipush 0
   // 2023: bipush 0
   // 2024: bipush 0
   // 2025: bipush 0
   // 2026: getstatic com/auralys/desktop/island/IslandThemeMode.TERANG Lcom/auralys/desktop/island/IslandThemeMode;
   // 2029: bipush 0
   // 202a: bipush 0
   // 202b: aconst_null
   // 202c: bipush 0
   // 202d: bipush 0
   // 202e: bipush 0
   // 202f: bipush 0
   // 2030: bipush 0
   // 2031: lconst_0
   // 2032: lconst_0
   // 2033: bipush 0
   // 2034: bipush 0
   // 2035: bipush 0
   // 2036: bipush 0
   // 2037: bipush 0
   // 2038: bipush 0
   // 2039: bipush 0
   // 203a: bipush 0
   // 203b: aconst_null
   // 203c: aconst_null
   // 203d: aconst_null
   // 203e: bipush 0
   // 203f: bipush 0
   // 2040: bipush 0
   // 2041: bipush 0
   // 2042: bipush 0
   // 2043: bipush 0
   // 2044: bipush 0
   // 2045: bipush 0
   // 2046: bipush 0
   // 2047: bipush 0
   // 2048: sipush -257
   // 204b: sipush 255
   // 204e: aconst_null
   // 204f: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2052: invokevirtual com/auralys/desktop/island/IslandCore.setConfig (Lcom/auralys/desktop/island/IslandConfig;)V
   // 2055: aload 7
   // 2057: ldc2_w 600
   // 205a: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 205d: pop
   // 205e: aload 7
   // 2060: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$8$mid (Lcom/auralys/desktop/island/IslandSim;)I
   // 2063: istore 9
   // 2065: aload 0
   // 2066: iload 8
   // 2068: invokestatic kotlin/UInt.constructor-impl (I)I
   // 206b: bipush 16
   // 206d: invokestatic kotlin/text/UStringsKt.toString-V7xB4Y4 (II)Ljava/lang/String;
   // 2070: iload 9
   // 2072: invokestatic kotlin/UInt.constructor-impl (I)I
   // 2075: bipush 16
   // 2077: invokestatic kotlin/text/UStringsKt.toString-V7xB4Y4 (II)Ljava/lang/String;
   // 207a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: switching to the light theme redraws a light body (pixel \u0001 -> \u0001)" ]
   // 207f: iload 8
   // 2081: bipush 16
   // 2083: ishr
   // 2084: sipush 255
   // 2087: iand
   // 2088: bipush 48
   // 208a: if_icmpge 20ab
   // 208d: iload 9
   // 208f: bipush 16
   // 2091: ishr
   // 2092: sipush 255
   // 2095: iand
   // 2096: sipush 208
   // 2099: if_icmple 20ab
   // 209c: iload 9
   // 209e: bipush 24
   // 20a0: iushr
   // 20a1: sipush 255
   // 20a4: if_icmpne 20ab
   // 20a7: bipush 1
   // 20a8: goto 20ac
   // 20ab: bipush 0
   // 20ac: aconst_null
   // 20ad: bipush 4
   // 20ae: aconst_null
   // 20af: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 20b2: aload 7
   // 20b4: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 20b7: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 20ba: bipush 0
   // 20bb: aconst_null
   // 20bc: bipush 0
   // 20bd: bipush 0
   // 20be: bipush 0
   // 20bf: bipush 0
   // 20c0: bipush 0
   // 20c1: bipush 0
   // 20c2: getstatic com/auralys/desktop/island/IslandThemeMode.TERANG Lcom/auralys/desktop/island/IslandThemeMode;
   // 20c5: bipush 0
   // 20c6: bipush 0
   // 20c7: aconst_null
   // 20c8: bipush 0
   // 20c9: bipush 0
   // 20ca: bipush 0
   // 20cb: bipush 0
   // 20cc: bipush 80
   // 20ce: lconst_0
   // 20cf: lconst_0
   // 20d0: bipush 0
   // 20d1: bipush 0
   // 20d2: bipush 0
   // 20d3: bipush 0
   // 20d4: bipush 0
   // 20d5: bipush 0
   // 20d6: bipush 0
   // 20d7: bipush 0
   // 20d8: aconst_null
   // 20d9: aconst_null
   // 20da: aconst_null
   // 20db: bipush 0
   // 20dc: bipush 0
   // 20dd: bipush 0
   // 20de: bipush 0
   // 20df: bipush 0
   // 20e0: bipush 0
   // 20e1: bipush 0
   // 20e2: bipush 0
   // 20e3: bipush 0
   // 20e4: bipush 0
   // 20e5: ldc_w -65793
   // 20e8: sipush 255
   // 20eb: aconst_null
   // 20ec: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 20ef: invokevirtual com/auralys/desktop/island/IslandCore.setConfig (Lcom/auralys/desktop/island/IslandConfig;)V
   // 20f2: aload 7
   // 20f4: ldc2_w 600
   // 20f7: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 20fa: pop
   // 20fb: aload 7
   // 20fd: invokevirtual com/auralys/desktop/island/IslandSim.getSink ()Lcom/auralys/desktop/island/FakeSink;
   // 2100: aload 7
   // 2102: invokevirtual com/auralys/desktop/island/IslandSim.getSink ()Lcom/auralys/desktop/island/FakeSink;
   // 2105: invokevirtual com/auralys/desktop/island/FakeSink.getW ()I
   // 2108: bipush 2
   // 2109: idiv
   // 210a: bipush 17
   // 210c: invokevirtual com/auralys/desktop/island/FakeSink.pixel (II)I
   // 210f: bipush 24
   // 2111: iushr
   // 2112: istore 10
   // 2114: aload 0
   // 2115: iload 10
   // 2117: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "opacity: 80 percent makes the body 80 percent covering (alpha \u0001 of 255, 204 expected)" ]
   // 211c: iload 10
   // 211e: sipush 204
   // 2121: isub
   // 2122: invokestatic java/lang/Math.abs (I)I
   // 2125: bipush 3
   // 2126: if_icmpgt 212d
   // 2129: bipush 1
   // 212a: goto 212e
   // 212d: bipush 0
   // 212e: aconst_null
   // 212f: bipush 4
   // 2130: aconst_null
   // 2131: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2134: aload 7
   // 2136: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 2139: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 213c: invokevirtual com/auralys/desktop/island/IslandCore.setConfig (Lcom/auralys/desktop/island/IslandConfig;)V
   // 213f: aload 7
   // 2141: ldc2_w 600
   // 2144: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 2147: pop
   // 2148: aload 0
   // 2149: aload 7
   // 214b: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$8$mid (Lcom/auralys/desktop/island/IslandSim;)I
   // 214e: invokestatic kotlin/UInt.constructor-impl (I)I
   // 2151: bipush 16
   // 2153: invokestatic kotlin/text/UStringsKt.toString-V7xB4Y4 (II)Ljava/lang/String;
   // 2156: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: back to the default gives the old dark body again (\u0001)" ]
   // 215b: aload 7
   // 215d: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$8$mid (Lcom/auralys/desktop/island/IslandSim;)I
   // 2160: bipush 16
   // 2162: ishr
   // 2163: sipush 255
   // 2166: iand
   // 2167: bipush 48
   // 2169: if_icmpge 217e
   // 216c: aload 7
   // 216e: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$8$mid (Lcom/auralys/desktop/island/IslandSim;)I
   // 2171: bipush 24
   // 2173: iushr
   // 2174: sipush 255
   // 2177: if_icmpne 217e
   // 217a: bipush 1
   // 217b: goto 217f
   // 217e: bipush 0
   // 217f: aconst_null
   // 2180: bipush 4
   // 2181: aconst_null
   // 2182: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2185: aload 7
   // 2187: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 218a: bipush 0
   // 218b: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 218e: aload 7
   // 2190: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 2193: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 2196: aload 7
   // 2198: ldc2_w 1000
   // 219b: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 219e: pop
   // 219f: aload 7
   // 21a1: ldc2_w 60000
   // 21a4: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 21a7: istore 11
   // 21a9: aload 0
   // 21aa: iload 11
   // 21ac: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: after the changes the paused, closed island draws 0 frames in a minute (drew \u0001)" ]
   // 21b1: iload 11
   // 21b3: ifne 21ba
   // 21b6: bipush 1
   // 21b7: goto 21bb
   // 21ba: bipush 0
   // 21bb: aconst_null
   // 21bc: bipush 4
   // 21bd: aconst_null
   // 21be: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 21c1: new com/auralys/desktop/island/IslandSim
   // 21c4: dup
   // 21c5: bipush 96
   // 21c7: bipush 0
   // 21c8: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 21cb: bipush 0
   // 21cc: aconst_null
   // 21cd: bipush 0
   // 21ce: bipush 0
   // 21cf: bipush 0
   // 21d0: bipush 0
   // 21d1: bipush 0
   // 21d2: bipush 0
   // 21d3: getstatic com/auralys/desktop/island/IslandThemeMode.SISTEM Lcom/auralys/desktop/island/IslandThemeMode;
   // 21d6: bipush 0
   // 21d7: bipush 0
   // 21d8: aconst_null
   // 21d9: bipush 0
   // 21da: bipush 0
   // 21db: bipush 0
   // 21dc: bipush 0
   // 21dd: bipush 0
   // 21de: lconst_0
   // 21df: lconst_0
   // 21e0: bipush 0
   // 21e1: bipush 0
   // 21e2: bipush 0
   // 21e3: bipush 0
   // 21e4: bipush 0
   // 21e5: bipush 0
   // 21e6: bipush 0
   // 21e7: bipush 0
   // 21e8: aconst_null
   // 21e9: aconst_null
   // 21ea: aconst_null
   // 21eb: bipush 0
   // 21ec: bipush 0
   // 21ed: bipush 0
   // 21ee: bipush 0
   // 21ef: bipush 0
   // 21f0: bipush 0
   // 21f1: bipush 0
   // 21f2: bipush 0
   // 21f3: bipush 0
   // 21f4: bipush 0
   // 21f5: sipush -769
   // 21f8: sipush 255
   // 21fb: aconst_null
   // 21fc: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 21ff: bipush 0
   // 2200: bipush 0
   // 2201: bipush 24
   // 2203: aconst_null
   // 2204: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2207: astore 12
   // 2209: aload 0
   // 220a: ldc_w "theme: 'Aplikasi' with a light app is the light palette; with a dark app the dark one"
   // 220d: getstatic com/auralys/desktop/island/IslandTheme.INSTANCE Lcom/auralys/desktop/island/IslandTheme;
   // 2210: invokevirtual com/auralys/desktop/island/IslandTheme.getP ()Lcom/auralys/desktop/island/IslandPalette;
   // 2213: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 2216: invokevirtual com/auralys/desktop/island/IslandPalettes.getLIGHT ()Lcom/auralys/desktop/island/IslandPalette;
   // 2219: if_acmpne 22a0
   // 221c: new com/auralys/desktop/island/IslandSim
   // 221f: dup
   // 2220: bipush 96
   // 2222: bipush 0
   // 2223: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2226: bipush 0
   // 2227: aconst_null
   // 2228: bipush 0
   // 2229: bipush 0
   // 222a: bipush 0
   // 222b: bipush 0
   // 222c: bipush 0
   // 222d: bipush 0
   // 222e: getstatic com/auralys/desktop/island/IslandThemeMode.SISTEM Lcom/auralys/desktop/island/IslandThemeMode;
   // 2231: bipush 1
   // 2232: bipush 0
   // 2233: aconst_null
   // 2234: bipush 0
   // 2235: bipush 0
   // 2236: bipush 0
   // 2237: bipush 0
   // 2238: bipush 0
   // 2239: lconst_0
   // 223a: lconst_0
   // 223b: bipush 0
   // 223c: bipush 0
   // 223d: bipush 0
   // 223e: bipush 0
   // 223f: bipush 0
   // 2240: bipush 0
   // 2241: bipush 0
   // 2242: bipush 0
   // 2243: aconst_null
   // 2244: aconst_null
   // 2245: aconst_null
   // 2246: bipush 0
   // 2247: bipush 0
   // 2248: bipush 0
   // 2249: bipush 0
   // 224a: bipush 0
   // 224b: bipush 0
   // 224c: bipush 0
   // 224d: bipush 0
   // 224e: bipush 0
   // 224f: bipush 0
   // 2250: sipush -769
   // 2253: sipush 255
   // 2256: aconst_null
   // 2257: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 225a: bipush 0
   // 225b: bipush 0
   // 225c: bipush 24
   // 225e: aconst_null
   // 225f: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2262: astore 13
   // 2264: astore 14
   // 2266: astore 15
   // 2268: bipush 0
   // 2269: istore 16
   // 226b: getstatic com/auralys/desktop/island/IslandTheme.INSTANCE Lcom/auralys/desktop/island/IslandTheme;
   // 226e: invokevirtual com/auralys/desktop/island/IslandTheme.getP ()Lcom/auralys/desktop/island/IslandPalette;
   // 2271: getstatic com/auralys/desktop/island/IslandPalettes.INSTANCE Lcom/auralys/desktop/island/IslandPalettes;
   // 2274: invokevirtual com/auralys/desktop/island/IslandPalettes.getDARK ()Lcom/auralys/desktop/island/IslandPalette;
   // 2277: if_acmpne 227e
   // 227a: bipush 1
   // 227b: goto 227f
   // 227e: bipush 0
   // 227f: istore 17
   // 2281: aload 15
   // 2283: aload 14
   // 2285: iload 17
   // 2287: nop
   // 2288: ifeq 22a0
   // 228b: aload 12
   // 228d: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 2290: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 2293: invokevirtual com/auralys/desktop/island/IslandUiState.getCfg ()Lcom/auralys/desktop/island/IslandConfig;
   // 2296: invokevirtual com/auralys/desktop/island/IslandConfig.getAppDark ()Z
   // 2299: ifne 22a0
   // 229c: bipush 1
   // 229d: goto 22a1
   // 22a0: bipush 0
   // 22a1: aconst_null
   // 22a2: bipush 4
   // 22a3: aconst_null
   // 22a4: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 22a7: new com/auralys/desktop/island/IslandSim
   // 22aa: dup
   // 22ab: bipush 96
   // 22ad: bipush 0
   // 22ae: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 22b1: bipush 0
   // 22b2: aconst_null
   // 22b3: bipush 0
   // 22b4: bipush 0
   // 22b5: bipush 0
   // 22b6: bipush 0
   // 22b7: bipush 0
   // 22b8: bipush 0
   // 22b9: getstatic com/auralys/desktop/island/IslandThemeMode.SAMPUL Lcom/auralys/desktop/island/IslandThemeMode;
   // 22bc: bipush 0
   // 22bd: bipush 0
   // 22be: aconst_null
   // 22bf: bipush 0
   // 22c0: bipush 0
   // 22c1: bipush 0
   // 22c2: bipush 0
   // 22c3: bipush 0
   // 22c4: lconst_0
   // 22c5: lconst_0
   // 22c6: bipush 0
   // 22c7: bipush 0
   // 22c8: bipush 0
   // 22c9: bipush 0
   // 22ca: bipush 0
   // 22cb: bipush 0
   // 22cc: bipush 0
   // 22cd: bipush 0
   // 22ce: aconst_null
   // 22cf: aconst_null
   // 22d0: aconst_null
   // 22d1: bipush 0
   // 22d2: bipush 0
   // 22d3: bipush 0
   // 22d4: bipush 0
   // 22d5: bipush 0
   // 22d6: bipush 0
   // 22d7: bipush 0
   // 22d8: bipush 0
   // 22d9: bipush 0
   // 22da: bipush 0
   // 22db: sipush -257
   // 22de: sipush 255
   // 22e1: aconst_null
   // 22e2: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 22e5: bipush 0
   // 22e6: bipush 0
   // 22e7: bipush 24
   // 22e9: aconst_null
   // 22ea: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 22ed: astore 18
   // 22ef: aload 18
   // 22f1: aload 3
   // 22f2: invokevirtual com/auralys/desktop/island/IslandSim.setCover (Landroidx/compose/ui/graphics/ImageBitmap;)V
   // 22f5: aload 18
   // 22f7: ldc2_w 4294166603
   // 22fa: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 22fd: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 2300: invokevirtual com/auralys/desktop/island/IslandSim.setTint-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)V
   // 2303: aload 18
   // 2305: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 2308: ldc_w "demo://cover"
   // 230b: invokevirtual com/auralys/desktop/island/FakeSource.setUrl (Ljava/lang/String;)V
   // 230e: aload 18
   // 2310: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 2313: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 2316: aload 18
   // 2318: ldc2_w 600
   // 231b: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 231e: pop
   // 231f: getstatic com/auralys/desktop/island/IslandTheme.INSTANCE Lcom/auralys/desktop/island/IslandTheme;
   // 2322: invokevirtual com/auralys/desktop/island/IslandTheme.getP ()Lcom/auralys/desktop/island/IslandPalette;
   // 2325: invokevirtual com/auralys/desktop/island/IslandPalette.getLight ()Z
   // 2328: ifeq 233d
   // 232b: aload 18
   // 232d: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 2330: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 2333: invokevirtual com/auralys/desktop/island/IslandUiState.getCoverTint-QN2ZGVo ()Landroidx/compose/ui/graphics/Color;
   // 2336: ifnull 233d
   // 2339: bipush 1
   // 233a: goto 233e
   // 233d: bipush 0
   // 233e: istore 13
   // 2340: new com/auralys/desktop/island/IslandSim
   // 2343: dup
   // 2344: bipush 96
   // 2346: bipush 0
   // 2347: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 234a: bipush 0
   // 234b: aconst_null
   // 234c: bipush 0
   // 234d: bipush 0
   // 234e: bipush 0
   // 234f: bipush 0
   // 2350: bipush 0
   // 2351: bipush 0
   // 2352: getstatic com/auralys/desktop/island/IslandThemeMode.SAMPUL Lcom/auralys/desktop/island/IslandThemeMode;
   // 2355: bipush 0
   // 2356: bipush 0
   // 2357: aconst_null
   // 2358: bipush 0
   // 2359: bipush 0
   // 235a: bipush 0
   // 235b: bipush 0
   // 235c: bipush 0
   // 235d: lconst_0
   // 235e: lconst_0
   // 235f: bipush 0
   // 2360: bipush 0
   // 2361: bipush 0
   // 2362: bipush 0
   // 2363: bipush 0
   // 2364: bipush 0
   // 2365: bipush 0
   // 2366: bipush 0
   // 2367: aconst_null
   // 2368: aconst_null
   // 2369: aconst_null
   // 236a: bipush 0
   // 236b: bipush 0
   // 236c: bipush 0
   // 236d: bipush 0
   // 236e: bipush 0
   // 236f: bipush 0
   // 2370: bipush 0
   // 2371: bipush 0
   // 2372: bipush 0
   // 2373: bipush 0
   // 2374: sipush -257
   // 2377: sipush 255
   // 237a: aconst_null
   // 237b: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 237e: bipush 0
   // 237f: bipush 0
   // 2380: bipush 24
   // 2382: aconst_null
   // 2383: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 2386: astore 16
   // 2388: aload 16
   // 238a: aload 3
   // 238b: invokevirtual com/auralys/desktop/island/IslandSim.setCover (Landroidx/compose/ui/graphics/ImageBitmap;)V
   // 238e: aload 16
   // 2390: ldc2_w 4280303712
   // 2393: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 2396: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 2399: invokevirtual com/auralys/desktop/island/IslandSim.setTint-Y2TPw74 (Landroidx/compose/ui/graphics/Color;)V
   // 239c: aload 16
   // 239e: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 23a1: ldc_w "demo://cover"
   // 23a4: invokevirtual com/auralys/desktop/island/FakeSource.setUrl (Ljava/lang/String;)V
   // 23a7: aload 16
   // 23a9: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 23ac: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 23af: aload 16
   // 23b1: ldc2_w 600
   // 23b4: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 23b7: pop
   // 23b8: getstatic com/auralys/desktop/island/IslandTheme.INSTANCE Lcom/auralys/desktop/island/IslandTheme;
   // 23bb: invokevirtual com/auralys/desktop/island/IslandTheme.getP ()Lcom/auralys/desktop/island/IslandPalette;
   // 23be: invokevirtual com/auralys/desktop/island/IslandPalette.getLight ()Z
   // 23c1: ifne 23d6
   // 23c4: aload 16
   // 23c6: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 23c9: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 23cc: invokevirtual com/auralys/desktop/island/IslandUiState.getCoverTint-QN2ZGVo ()Landroidx/compose/ui/graphics/Color;
   // 23cf: ifnull 23d6
   // 23d2: bipush 1
   // 23d3: goto 23d7
   // 23d6: bipush 0
   // 23d7: istore 19
   // 23d9: aload 0
   // 23da: iload 13
   // 23dc: iload 19
   // 23de: invokedynamic makeConcatWithConstants (ZZ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "theme: the cover theme turns light for a bright cover colour (\u0001) and dark for a dark one (\u0001), live from the real cover load" ]
   // 23e3: iload 13
   // 23e5: ifeq 23f1
   // 23e8: iload 19
   // 23ea: ifeq 23f1
   // 23ed: bipush 1
   // 23ee: goto 23f2
   // 23f1: bipush 0
   // 23f2: aconst_null
   // 23f3: bipush 4
   // 23f4: aconst_null
   // 23f5: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 23f8: nop
   // 23f9: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 23fc: pop
   // 23fd: bipush 0
   // 23fe: istore 6
   // 2400: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2403: bipush 0
   // 2404: bipush 2
   // 2405: aconst_null
   // 2406: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2409: astore 7
   // 240b: bipush 26
   // 240d: anewarray 315
   // 2410: astore 8
   // 2412: aload 8
   // 2414: bipush 0
   // 2415: ldc_w "light theme"
   // 2418: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 241b: bipush 0
   // 241c: aconst_null
   // 241d: bipush 0
   // 241e: bipush 0
   // 241f: bipush 0
   // 2420: bipush 0
   // 2421: bipush 0
   // 2422: bipush 0
   // 2423: getstatic com/auralys/desktop/island/IslandThemeMode.TERANG Lcom/auralys/desktop/island/IslandThemeMode;
   // 2426: bipush 0
   // 2427: bipush 0
   // 2428: aconst_null
   // 2429: bipush 0
   // 242a: bipush 0
   // 242b: bipush 0
   // 242c: bipush 0
   // 242d: bipush 0
   // 242e: lconst_0
   // 242f: lconst_0
   // 2430: bipush 0
   // 2431: bipush 0
   // 2432: bipush 0
   // 2433: bipush 0
   // 2434: bipush 0
   // 2435: bipush 0
   // 2436: bipush 0
   // 2437: bipush 0
   // 2438: aconst_null
   // 2439: aconst_null
   // 243a: aconst_null
   // 243b: bipush 0
   // 243c: bipush 0
   // 243d: bipush 0
   // 243e: bipush 0
   // 243f: bipush 0
   // 2440: bipush 0
   // 2441: bipush 0
   // 2442: bipush 0
   // 2443: bipush 0
   // 2444: bipush 0
   // 2445: sipush -257
   // 2448: sipush 255
   // 244b: aconst_null
   // 244c: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 244f: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2452: aastore
   // 2453: aload 8
   // 2455: bipush 1
   // 2456: ldc_w "cover theme"
   // 2459: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 245c: bipush 0
   // 245d: aconst_null
   // 245e: bipush 0
   // 245f: bipush 0
   // 2460: bipush 0
   // 2461: bipush 0
   // 2462: bipush 0
   // 2463: bipush 0
   // 2464: getstatic com/auralys/desktop/island/IslandThemeMode.SAMPUL Lcom/auralys/desktop/island/IslandThemeMode;
   // 2467: bipush 0
   // 2468: bipush 0
   // 2469: aconst_null
   // 246a: bipush 0
   // 246b: bipush 0
   // 246c: bipush 0
   // 246d: bipush 0
   // 246e: bipush 0
   // 246f: lconst_0
   // 2470: lconst_0
   // 2471: bipush 0
   // 2472: bipush 0
   // 2473: bipush 0
   // 2474: bipush 0
   // 2475: bipush 0
   // 2476: bipush 0
   // 2477: bipush 0
   // 2478: bipush 0
   // 2479: aconst_null
   // 247a: aconst_null
   // 247b: aconst_null
   // 247c: bipush 0
   // 247d: bipush 0
   // 247e: bipush 0
   // 247f: bipush 0
   // 2480: bipush 0
   // 2481: bipush 0
   // 2482: bipush 0
   // 2483: bipush 0
   // 2484: bipush 0
   // 2485: bipush 0
   // 2486: sipush -257
   // 2489: sipush 255
   // 248c: aconst_null
   // 248d: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2490: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2493: aastore
   // 2494: aload 8
   // 2496: bipush 2
   // 2497: ldc_w "record"
   // 249a: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 249d: bipush 0
   // 249e: aconst_null
   // 249f: bipush 0
   // 24a0: bipush 0
   // 24a1: bipush 0
   // 24a2: bipush 0
   // 24a3: bipush 0
   // 24a4: bipush 0
   // 24a5: aconst_null
   // 24a6: bipush 0
   // 24a7: bipush 0
   // 24a8: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 24ab: bipush 0
   // 24ac: bipush 0
   // 24ad: bipush 0
   // 24ae: bipush 0
   // 24af: bipush 0
   // 24b0: lconst_0
   // 24b1: lconst_0
   // 24b2: bipush 0
   // 24b3: bipush 0
   // 24b4: bipush 0
   // 24b5: bipush 0
   // 24b6: bipush 0
   // 24b7: bipush 0
   // 24b8: bipush 0
   // 24b9: bipush 0
   // 24ba: aconst_null
   // 24bb: aconst_null
   // 24bc: aconst_null
   // 24bd: bipush 0
   // 24be: bipush 0
   // 24bf: bipush 0
   // 24c0: bipush 0
   // 24c1: bipush 0
   // 24c2: bipush 0
   // 24c3: bipush 0
   // 24c4: bipush 0
   // 24c5: bipush 0
   // 24c6: bipush 0
   // 24c7: sipush -2049
   // 24ca: sipush 255
   // 24cd: aconst_null
   // 24ce: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 24d1: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 24d4: aastore
   // 24d5: aload 8
   // 24d7: bipush 3
   // 24d8: ldc_w "circle"
   // 24db: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 24de: bipush 0
   // 24df: aconst_null
   // 24e0: bipush 0
   // 24e1: bipush 0
   // 24e2: bipush 0
   // 24e3: bipush 0
   // 24e4: bipush 0
   // 24e5: bipush 0
   // 24e6: aconst_null
   // 24e7: bipush 0
   // 24e8: bipush 0
   // 24e9: getstatic com/auralys/desktop/island/IslandCoverShape.LINGKARAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 24ec: bipush 0
   // 24ed: bipush 0
   // 24ee: bipush 0
   // 24ef: bipush 0
   // 24f0: bipush 0
   // 24f1: lconst_0
   // 24f2: lconst_0
   // 24f3: bipush 0
   // 24f4: bipush 0
   // 24f5: bipush 0
   // 24f6: bipush 0
   // 24f7: bipush 0
   // 24f8: bipush 0
   // 24f9: bipush 0
   // 24fa: bipush 0
   // 24fb: aconst_null
   // 24fc: aconst_null
   // 24fd: aconst_null
   // 24fe: bipush 0
   // 24ff: bipush 0
   // 2500: bipush 0
   // 2501: bipush 0
   // 2502: bipush 0
   // 2503: bipush 0
   // 2504: bipush 0
   // 2505: bipush 0
   // 2506: bipush 0
   // 2507: bipush 0
   // 2508: sipush -2049
   // 250b: sipush 255
   // 250e: aconst_null
   // 250f: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2512: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2515: aastore
   // 2516: aload 8
   // 2518: bipush 4
   // 2519: ldc_w "pink accent"
   // 251c: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 251f: bipush 0
   // 2520: aconst_null
   // 2521: bipush 0
   // 2522: bipush 0
   // 2523: bipush 0
   // 2524: bipush 0
   // 2525: bipush 0
   // 2526: bipush 0
   // 2527: aconst_null
   // 2528: bipush 0
   // 2529: bipush 0
   // 252a: aconst_null
   // 252b: bipush 0
   // 252c: bipush 0
   // 252d: bipush 0
   // 252e: bipush 0
   // 252f: bipush 0
   // 2530: lconst_0
   // 2531: lconst_0
   // 2532: bipush 0
   // 2533: bipush 0
   // 2534: bipush 0
   // 2535: bipush 0
   // 2536: bipush 0
   // 2537: bipush 0
   // 2538: bipush 0
   // 2539: bipush 0
   // 253a: aconst_null
   // 253b: aconst_null
   // 253c: getstatic com/auralys/desktop/island/IslandAccent.MERAH_MUDA Lcom/auralys/desktop/island/IslandAccent;
   // 253f: bipush 0
   // 2540: bipush 0
   // 2541: bipush 0
   // 2542: bipush 0
   // 2543: bipush 0
   // 2544: bipush 0
   // 2545: bipush 0
   // 2546: bipush 0
   // 2547: bipush 0
   // 2548: bipush 0
   // 2549: ldc_w -536870913
   // 254c: sipush 255
   // 254f: aconst_null
   // 2550: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2553: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2556: aastore
   // 2557: aload 8
   // 2559: bipush 5
   // 255a: ldc_w "wave bars"
   // 255d: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2560: bipush 0
   // 2561: aconst_null
   // 2562: bipush 0
   // 2563: bipush 0
   // 2564: bipush 0
   // 2565: bipush 0
   // 2566: bipush 0
   // 2567: bipush 0
   // 2568: aconst_null
   // 2569: bipush 0
   // 256a: bipush 0
   // 256b: aconst_null
   // 256c: bipush 0
   // 256d: bipush 0
   // 256e: bipush 0
   // 256f: bipush 0
   // 2570: bipush 0
   // 2571: lconst_0
   // 2572: lconst_0
   // 2573: bipush 0
   // 2574: bipush 0
   // 2575: bipush 0
   // 2576: bipush 0
   // 2577: bipush 0
   // 2578: bipush 0
   // 2579: bipush 0
   // 257a: bipush 0
   // 257b: getstatic com/auralys/desktop/island/IslandBarsStyle.GELOMBANG Lcom/auralys/desktop/island/IslandBarsStyle;
   // 257e: aconst_null
   // 257f: aconst_null
   // 2580: bipush 0
   // 2581: bipush 0
   // 2582: bipush 0
   // 2583: bipush 0
   // 2584: bipush 0
   // 2585: bipush 0
   // 2586: bipush 0
   // 2587: bipush 0
   // 2588: bipush 0
   // 2589: bipush 0
   // 258a: ldc_w -134217729
   // 258d: sipush 255
   // 2590: aconst_null
   // 2591: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2594: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2597: aastore
   // 2598: aload 8
   // 259a: bipush 6
   // 259c: ldc_w "still bars"
   // 259f: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 25a2: bipush 0
   // 25a3: aconst_null
   // 25a4: bipush 0
   // 25a5: bipush 0
   // 25a6: bipush 0
   // 25a7: bipush 0
   // 25a8: bipush 0
   // 25a9: bipush 0
   // 25aa: aconst_null
   // 25ab: bipush 0
   // 25ac: bipush 0
   // 25ad: aconst_null
   // 25ae: bipush 0
   // 25af: bipush 0
   // 25b0: bipush 0
   // 25b1: bipush 0
   // 25b2: bipush 0
   // 25b3: lconst_0
   // 25b4: lconst_0
   // 25b5: bipush 0
   // 25b6: bipush 0
   // 25b7: bipush 0
   // 25b8: bipush 0
   // 25b9: bipush 0
   // 25ba: bipush 0
   // 25bb: bipush 0
   // 25bc: bipush 0
   // 25bd: getstatic com/auralys/desktop/island/IslandBarsStyle.MATI Lcom/auralys/desktop/island/IslandBarsStyle;
   // 25c0: aconst_null
   // 25c1: aconst_null
   // 25c2: bipush 0
   // 25c3: bipush 0
   // 25c4: bipush 0
   // 25c5: bipush 0
   // 25c6: bipush 0
   // 25c7: bipush 0
   // 25c8: bipush 0
   // 25c9: bipush 0
   // 25ca: bipush 0
   // 25cb: bipush 0
   // 25cc: ldc_w -134217729
   // 25cf: sipush 255
   // 25d2: aconst_null
   // 25d3: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 25d6: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 25d9: aastore
   // 25da: aload 8
   // 25dc: bipush 7
   // 25de: ldc_w "thick progress"
   // 25e1: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 25e4: bipush 0
   // 25e5: aconst_null
   // 25e6: bipush 0
   // 25e7: bipush 0
   // 25e8: bipush 0
   // 25e9: bipush 0
   // 25ea: bipush 0
   // 25eb: bipush 0
   // 25ec: aconst_null
   // 25ed: bipush 0
   // 25ee: bipush 0
   // 25ef: aconst_null
   // 25f0: bipush 0
   // 25f1: bipush 0
   // 25f2: bipush 0
   // 25f3: bipush 0
   // 25f4: bipush 0
   // 25f5: lconst_0
   // 25f6: lconst_0
   // 25f7: bipush 0
   // 25f8: bipush 0
   // 25f9: bipush 0
   // 25fa: bipush 0
   // 25fb: bipush 0
   // 25fc: bipush 0
   // 25fd: bipush 0
   // 25fe: bipush 0
   // 25ff: aconst_null
   // 2600: getstatic com/auralys/desktop/island/IslandProgressStyle.TEBAL Lcom/auralys/desktop/island/IslandProgressStyle;
   // 2603: aconst_null
   // 2604: bipush 0
   // 2605: bipush 0
   // 2606: bipush 0
   // 2607: bipush 0
   // 2608: bipush 0
   // 2609: bipush 0
   // 260a: bipush 0
   // 260b: bipush 0
   // 260c: bipush 0
   // 260d: bipush 0
   // 260e: ldc_w -268435457
   // 2611: sipush 255
   // 2614: aconst_null
   // 2615: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2618: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 261b: aastore
   // 261c: aload 8
   // 261e: bipush 8
   // 2620: ldc_w "dot progress"
   // 2623: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2626: bipush 0
   // 2627: aconst_null
   // 2628: bipush 0
   // 2629: bipush 0
   // 262a: bipush 0
   // 262b: bipush 0
   // 262c: bipush 0
   // 262d: bipush 0
   // 262e: aconst_null
   // 262f: bipush 0
   // 2630: bipush 0
   // 2631: aconst_null
   // 2632: bipush 0
   // 2633: bipush 0
   // 2634: bipush 0
   // 2635: bipush 0
   // 2636: bipush 0
   // 2637: lconst_0
   // 2638: lconst_0
   // 2639: bipush 0
   // 263a: bipush 0
   // 263b: bipush 0
   // 263c: bipush 0
   // 263d: bipush 0
   // 263e: bipush 0
   // 263f: bipush 0
   // 2640: bipush 0
   // 2641: aconst_null
   // 2642: getstatic com/auralys/desktop/island/IslandProgressStyle.TITIK Lcom/auralys/desktop/island/IslandProgressStyle;
   // 2645: aconst_null
   // 2646: bipush 0
   // 2647: bipush 0
   // 2648: bipush 0
   // 2649: bipush 0
   // 264a: bipush 0
   // 264b: bipush 0
   // 264c: bipush 0
   // 264d: bipush 0
   // 264e: bipush 0
   // 264f: bipush 0
   // 2650: ldc_w -268435457
   // 2653: sipush 255
   // 2656: aconst_null
   // 2657: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 265a: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 265d: aastore
   // 265e: aload 8
   // 2660: bipush 9
   // 2662: ldc_w "opacity 80"
   // 2665: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2668: bipush 0
   // 2669: aconst_null
   // 266a: bipush 0
   // 266b: bipush 0
   // 266c: bipush 0
   // 266d: bipush 0
   // 266e: bipush 0
   // 266f: bipush 0
   // 2670: aconst_null
   // 2671: bipush 0
   // 2672: bipush 0
   // 2673: aconst_null
   // 2674: bipush 0
   // 2675: bipush 0
   // 2676: bipush 0
   // 2677: bipush 0
   // 2678: bipush 80
   // 267a: lconst_0
   // 267b: lconst_0
   // 267c: bipush 0
   // 267d: bipush 0
   // 267e: bipush 0
   // 267f: bipush 0
   // 2680: bipush 0
   // 2681: bipush 0
   // 2682: bipush 0
   // 2683: bipush 0
   // 2684: aconst_null
   // 2685: aconst_null
   // 2686: aconst_null
   // 2687: bipush 0
   // 2688: bipush 0
   // 2689: bipush 0
   // 268a: bipush 0
   // 268b: bipush 0
   // 268c: bipush 0
   // 268d: bipush 0
   // 268e: bipush 0
   // 268f: bipush 0
   // 2690: bipush 0
   // 2691: ldc_w -65537
   // 2694: sipush 255
   // 2697: aconst_null
   // 2698: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 269b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 269e: aastore
   // 269f: aload 8
   // 26a1: bipush 10
   // 26a3: ldc_w "soft flare"
   // 26a6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 26a9: bipush 0
   // 26aa: aconst_null
   // 26ab: bipush 0
   // 26ac: bipush 0
   // 26ad: bipush 0
   // 26ae: bipush 0
   // 26af: bipush 0
   // 26b0: bipush 0
   // 26b1: aconst_null
   // 26b2: bipush 0
   // 26b3: bipush 0
   // 26b4: aconst_null
   // 26b5: bipush 0
   // 26b6: bipush 0
   // 26b7: bipush 0
   // 26b8: bipush 0
   // 26b9: bipush 0
   // 26ba: lconst_0
   // 26bb: lconst_0
   // 26bc: bipush 0
   // 26bd: bipush 0
   // 26be: bipush 0
   // 26bf: bipush 0
   // 26c0: bipush 0
   // 26c1: bipush 0
   // 26c2: bipush 0
   // 26c3: bipush 0
   // 26c4: aconst_null
   // 26c5: aconst_null
   // 26c6: aconst_null
   // 26c7: bipush 0
   // 26c8: bipush 0
   // 26c9: bipush 0
   // 26ca: bipush 0
   // 26cb: bipush 0
   // 26cc: bipush 0
   // 26cd: bipush 0
   // 26ce: bipush 0
   // 26cf: bipush 0
   // 26d0: bipush 0
   // 26d1: ldc_w -32769
   // 26d4: sipush 255
   // 26d7: aconst_null
   // 26d8: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 26db: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 26de: aastore
   // 26df: aload 8
   // 26e1: bipush 11
   // 26e3: ldc_w "middle flare"
   // 26e6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 26e9: bipush 0
   // 26ea: aconst_null
   // 26eb: bipush 0
   // 26ec: bipush 0
   // 26ed: bipush 0
   // 26ee: bipush 0
   // 26ef: bipush 0
   // 26f0: bipush 0
   // 26f1: aconst_null
   // 26f2: bipush 0
   // 26f3: bipush 0
   // 26f4: aconst_null
   // 26f5: bipush 0
   // 26f6: bipush 0
   // 26f7: bipush 0
   // 26f8: bipush 1
   // 26f9: bipush 0
   // 26fa: lconst_0
   // 26fb: lconst_0
   // 26fc: bipush 0
   // 26fd: bipush 0
   // 26fe: bipush 0
   // 26ff: bipush 0
   // 2700: bipush 0
   // 2701: bipush 0
   // 2702: bipush 0
   // 2703: bipush 0
   // 2704: aconst_null
   // 2705: aconst_null
   // 2706: aconst_null
   // 2707: bipush 0
   // 2708: bipush 0
   // 2709: bipush 0
   // 270a: bipush 0
   // 270b: bipush 0
   // 270c: bipush 0
   // 270d: bipush 0
   // 270e: bipush 0
   // 270f: bipush 0
   // 2710: bipush 0
   // 2711: ldc_w -32769
   // 2714: sipush 255
   // 2717: aconst_null
   // 2718: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 271b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 271e: aastore
   // 271f: aload 8
   // 2721: bipush 12
   // 2723: ldc_w "no cover"
   // 2726: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2729: bipush 0
   // 272a: aconst_null
   // 272b: bipush 0
   // 272c: bipush 0
   // 272d: bipush 0
   // 272e: bipush 0
   // 272f: bipush 0
   // 2730: bipush 0
   // 2731: aconst_null
   // 2732: bipush 0
   // 2733: bipush 0
   // 2734: aconst_null
   // 2735: bipush 0
   // 2736: bipush 0
   // 2737: bipush 0
   // 2738: bipush 0
   // 2739: bipush 0
   // 273a: lconst_0
   // 273b: lconst_0
   // 273c: bipush 0
   // 273d: bipush 0
   // 273e: bipush 0
   // 273f: bipush 0
   // 2740: bipush 0
   // 2741: bipush 0
   // 2742: bipush 0
   // 2743: bipush 0
   // 2744: aconst_null
   // 2745: aconst_null
   // 2746: aconst_null
   // 2747: bipush 0
   // 2748: bipush 0
   // 2749: bipush 0
   // 274a: bipush 0
   // 274b: bipush 0
   // 274c: bipush 0
   // 274d: bipush 0
   // 274e: bipush 0
   // 274f: bipush 0
   // 2750: bipush 0
   // 2751: ldc_w -1048577
   // 2754: sipush 255
   // 2757: aconst_null
   // 2758: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 275b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 275e: aastore
   // 275f: aload 8
   // 2761: bipush 13
   // 2763: ldc_w "no artist"
   // 2766: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2769: bipush 0
   // 276a: aconst_null
   // 276b: bipush 0
   // 276c: bipush 0
   // 276d: bipush 0
   // 276e: bipush 0
   // 276f: bipush 0
   // 2770: bipush 0
   // 2771: aconst_null
   // 2772: bipush 0
   // 2773: bipush 0
   // 2774: aconst_null
   // 2775: bipush 0
   // 2776: bipush 0
   // 2777: bipush 0
   // 2778: bipush 0
   // 2779: bipush 0
   // 277a: lconst_0
   // 277b: lconst_0
   // 277c: bipush 0
   // 277d: bipush 0
   // 277e: bipush 0
   // 277f: bipush 0
   // 2780: bipush 0
   // 2781: bipush 0
   // 2782: bipush 0
   // 2783: bipush 0
   // 2784: aconst_null
   // 2785: aconst_null
   // 2786: aconst_null
   // 2787: bipush 0
   // 2788: bipush 0
   // 2789: bipush 0
   // 278a: bipush 0
   // 278b: bipush 0
   // 278c: bipush 0
   // 278d: bipush 0
   // 278e: bipush 0
   // 278f: bipush 0
   // 2790: bipush 0
   // 2791: ldc_w -2097153
   // 2794: sipush 255
   // 2797: aconst_null
   // 2798: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 279b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 279e: aastore
   // 279f: aload 8
   // 27a1: bipush 14
   // 27a3: ldc_w "no progress"
   // 27a6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 27a9: bipush 0
   // 27aa: aconst_null
   // 27ab: bipush 0
   // 27ac: bipush 0
   // 27ad: bipush 0
   // 27ae: bipush 0
   // 27af: bipush 0
   // 27b0: bipush 0
   // 27b1: aconst_null
   // 27b2: bipush 0
   // 27b3: bipush 0
   // 27b4: aconst_null
   // 27b5: bipush 0
   // 27b6: bipush 0
   // 27b7: bipush 0
   // 27b8: bipush 0
   // 27b9: bipush 0
   // 27ba: lconst_0
   // 27bb: lconst_0
   // 27bc: bipush 0
   // 27bd: bipush 0
   // 27be: bipush 0
   // 27bf: bipush 0
   // 27c0: bipush 0
   // 27c1: bipush 0
   // 27c2: bipush 0
   // 27c3: bipush 0
   // 27c4: aconst_null
   // 27c5: aconst_null
   // 27c6: aconst_null
   // 27c7: bipush 0
   // 27c8: bipush 0
   // 27c9: bipush 0
   // 27ca: bipush 0
   // 27cb: bipush 0
   // 27cc: bipush 0
   // 27cd: bipush 0
   // 27ce: bipush 0
   // 27cf: bipush 0
   // 27d0: bipush 0
   // 27d1: ldc_w -4194305
   // 27d4: sipush 255
   // 27d7: aconst_null
   // 27d8: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 27db: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 27de: aastore
   // 27df: aload 8
   // 27e1: bipush 15
   // 27e3: ldc_w "no lyric line"
   // 27e6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 27e9: bipush 0
   // 27ea: aconst_null
   // 27eb: bipush 0
   // 27ec: bipush 0
   // 27ed: bipush 0
   // 27ee: bipush 0
   // 27ef: bipush 0
   // 27f0: bipush 0
   // 27f1: aconst_null
   // 27f2: bipush 0
   // 27f3: bipush 0
   // 27f4: aconst_null
   // 27f5: bipush 0
   // 27f6: bipush 0
   // 27f7: bipush 0
   // 27f8: bipush 0
   // 27f9: bipush 0
   // 27fa: lconst_0
   // 27fb: lconst_0
   // 27fc: bipush 0
   // 27fd: bipush 0
   // 27fe: bipush 0
   // 27ff: bipush 0
   // 2800: bipush 0
   // 2801: bipush 0
   // 2802: bipush 0
   // 2803: bipush 0
   // 2804: aconst_null
   // 2805: aconst_null
   // 2806: aconst_null
   // 2807: bipush 0
   // 2808: bipush 0
   // 2809: bipush 0
   // 280a: bipush 0
   // 280b: bipush 0
   // 280c: bipush 0
   // 280d: bipush 0
   // 280e: bipush 0
   // 280f: bipush 0
   // 2810: bipush 0
   // 2811: ldc_w -8388609
   // 2814: sipush 255
   // 2817: aconst_null
   // 2818: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 281b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 281e: aastore
   // 281f: aload 8
   // 2821: bipush 16
   // 2823: ldc_w "no heart"
   // 2826: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2829: bipush 0
   // 282a: aconst_null
   // 282b: bipush 0
   // 282c: bipush 0
   // 282d: bipush 0
   // 282e: bipush 0
   // 282f: bipush 0
   // 2830: bipush 0
   // 2831: aconst_null
   // 2832: bipush 0
   // 2833: bipush 0
   // 2834: aconst_null
   // 2835: bipush 0
   // 2836: bipush 0
   // 2837: bipush 0
   // 2838: bipush 0
   // 2839: bipush 0
   // 283a: lconst_0
   // 283b: lconst_0
   // 283c: bipush 0
   // 283d: bipush 0
   // 283e: bipush 0
   // 283f: bipush 0
   // 2840: bipush 0
   // 2841: bipush 0
   // 2842: bipush 0
   // 2843: bipush 0
   // 2844: aconst_null
   // 2845: aconst_null
   // 2846: aconst_null
   // 2847: bipush 0
   // 2848: bipush 0
   // 2849: bipush 0
   // 284a: bipush 0
   // 284b: bipush 0
   // 284c: bipush 0
   // 284d: bipush 0
   // 284e: bipush 0
   // 284f: bipush 0
   // 2850: bipush 0
   // 2851: ldc_w -16777217
   // 2854: sipush 255
   // 2857: aconst_null
   // 2858: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 285b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 285e: aastore
   // 285f: aload 8
   // 2861: bipush 17
   // 2863: ldc_w "no bars"
   // 2866: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2869: bipush 0
   // 286a: aconst_null
   // 286b: bipush 0
   // 286c: bipush 0
   // 286d: bipush 0
   // 286e: bipush 0
   // 286f: bipush 0
   // 2870: bipush 0
   // 2871: aconst_null
   // 2872: bipush 0
   // 2873: bipush 0
   // 2874: aconst_null
   // 2875: bipush 0
   // 2876: bipush 0
   // 2877: bipush 0
   // 2878: bipush 0
   // 2879: bipush 0
   // 287a: lconst_0
   // 287b: lconst_0
   // 287c: bipush 0
   // 287d: bipush 0
   // 287e: bipush 0
   // 287f: bipush 0
   // 2880: bipush 0
   // 2881: bipush 0
   // 2882: bipush 0
   // 2883: bipush 0
   // 2884: aconst_null
   // 2885: aconst_null
   // 2886: aconst_null
   // 2887: bipush 0
   // 2888: bipush 0
   // 2889: bipush 0
   // 288a: bipush 0
   // 288b: bipush 0
   // 288c: bipush 0
   // 288d: bipush 0
   // 288e: bipush 0
   // 288f: bipush 0
   // 2890: bipush 0
   // 2891: ldc_w -33554433
   // 2894: sipush 255
   // 2897: aconst_null
   // 2898: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 289b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 289e: aastore
   // 289f: aload 8
   // 28a1: bipush 18
   // 28a3: ldc_w "no dots"
   // 28a6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 28a9: bipush 0
   // 28aa: aconst_null
   // 28ab: bipush 0
   // 28ac: bipush 0
   // 28ad: bipush 0
   // 28ae: bipush 0
   // 28af: bipush 0
   // 28b0: bipush 0
   // 28b1: aconst_null
   // 28b2: bipush 0
   // 28b3: bipush 0
   // 28b4: aconst_null
   // 28b5: bipush 0
   // 28b6: bipush 0
   // 28b7: bipush 0
   // 28b8: bipush 0
   // 28b9: bipush 0
   // 28ba: lconst_0
   // 28bb: lconst_0
   // 28bc: bipush 0
   // 28bd: bipush 0
   // 28be: bipush 0
   // 28bf: bipush 0
   // 28c0: bipush 0
   // 28c1: bipush 0
   // 28c2: bipush 0
   // 28c3: bipush 0
   // 28c4: aconst_null
   // 28c5: aconst_null
   // 28c6: aconst_null
   // 28c7: bipush 0
   // 28c8: bipush 0
   // 28c9: bipush 0
   // 28ca: bipush 0
   // 28cb: bipush 0
   // 28cc: bipush 0
   // 28cd: bipush 0
   // 28ce: bipush 0
   // 28cf: bipush 0
   // 28d0: bipush 0
   // 28d1: ldc_w -67108865
   // 28d4: sipush 255
   // 28d7: aconst_null
   // 28d8: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 28db: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 28de: aastore
   // 28df: aload 8
   // 28e1: bipush 19
   // 28e3: ldc_w "motion off"
   // 28e6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 28e9: bipush 0
   // 28ea: aconst_null
   // 28eb: bipush 0
   // 28ec: bipush 0
   // 28ed: bipush 0
   // 28ee: bipush 0
   // 28ef: bipush 0
   // 28f0: bipush 0
   // 28f1: aconst_null
   // 28f2: bipush 0
   // 28f3: bipush 0
   // 28f4: aconst_null
   // 28f5: bipush 0
   // 28f6: bipush 0
   // 28f7: bipush 0
   // 28f8: bipush 0
   // 28f9: bipush 0
   // 28fa: lconst_0
   // 28fb: lconst_0
   // 28fc: bipush 0
   // 28fd: bipush 0
   // 28fe: bipush 0
   // 28ff: bipush 0
   // 2900: bipush 0
   // 2901: bipush 0
   // 2902: bipush 0
   // 2903: bipush 0
   // 2904: aconst_null
   // 2905: aconst_null
   // 2906: aconst_null
   // 2907: bipush 0
   // 2908: bipush 0
   // 2909: bipush 0
   // 290a: bipush 0
   // 290b: bipush 0
   // 290c: bipush 0
   // 290d: bipush 0
   // 290e: bipush 0
   // 290f: bipush 0
   // 2910: bipush 0
   // 2911: ldc_w -1073741825
   // 2914: sipush 255
   // 2917: aconst_null
   // 2918: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 291b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 291e: aastore
   // 291f: aload 8
   // 2921: bipush 20
   // 2923: ldc_w "soft motion"
   // 2926: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2929: bipush 0
   // 292a: aconst_null
   // 292b: bipush 0
   // 292c: bipush 0
   // 292d: bipush 0
   // 292e: bipush 0
   // 292f: bipush 0
   // 2930: bipush 0
   // 2931: aconst_null
   // 2932: bipush 0
   // 2933: bipush 0
   // 2934: aconst_null
   // 2935: bipush 0
   // 2936: bipush 0
   // 2937: bipush 0
   // 2938: bipush 0
   // 2939: bipush 0
   // 293a: lconst_0
   // 293b: lconst_0
   // 293c: bipush 0
   // 293d: bipush 0
   // 293e: bipush 0
   // 293f: bipush 0
   // 2940: bipush 0
   // 2941: bipush 0
   // 2942: bipush 0
   // 2943: bipush 0
   // 2944: aconst_null
   // 2945: aconst_null
   // 2946: aconst_null
   // 2947: bipush 1
   // 2948: bipush 0
   // 2949: bipush 0
   // 294a: bipush 0
   // 294b: bipush 0
   // 294c: bipush 0
   // 294d: bipush 0
   // 294e: bipush 0
   // 294f: bipush 0
   // 2950: bipush 0
   // 2951: ldc_w -1073741825
   // 2954: sipush 255
   // 2957: aconst_null
   // 2958: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 295b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 295e: aastore
   // 295f: aload 8
   // 2961: bipush 21
   // 2963: ldc_w "quick motion"
   // 2966: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2969: bipush 0
   // 296a: aconst_null
   // 296b: bipush 0
   // 296c: bipush 0
   // 296d: bipush 0
   // 296e: bipush 0
   // 296f: bipush 0
   // 2970: bipush 0
   // 2971: aconst_null
   // 2972: bipush 0
   // 2973: bipush 0
   // 2974: aconst_null
   // 2975: bipush 0
   // 2976: bipush 0
   // 2977: bipush 0
   // 2978: bipush 0
   // 2979: bipush 0
   // 297a: lconst_0
   // 297b: lconst_0
   // 297c: bipush 0
   // 297d: bipush 0
   // 297e: bipush 0
   // 297f: bipush 0
   // 2980: bipush 0
   // 2981: bipush 0
   // 2982: bipush 0
   // 2983: bipush 0
   // 2984: aconst_null
   // 2985: aconst_null
   // 2986: aconst_null
   // 2987: bipush 3
   // 2988: bipush 0
   // 2989: bipush 0
   // 298a: bipush 0
   // 298b: bipush 0
   // 298c: bipush 0
   // 298d: bipush 0
   // 298e: bipush 0
   // 298f: bipush 0
   // 2990: bipush 0
   // 2991: ldc_w -1073741825
   // 2994: sipush 255
   // 2997: aconst_null
   // 2998: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 299b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 299e: aastore
   // 299f: aload 8
   // 29a1: bipush 22
   // 29a3: ldc_w "slow record"
   // 29a6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 29a9: bipush 0
   // 29aa: aconst_null
   // 29ab: bipush 0
   // 29ac: bipush 0
   // 29ad: bipush 0
   // 29ae: bipush 0
   // 29af: bipush 0
   // 29b0: bipush 0
   // 29b1: aconst_null
   // 29b2: bipush 0
   // 29b3: bipush 0
   // 29b4: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 29b7: bipush 0
   // 29b8: bipush 0
   // 29b9: bipush 0
   // 29ba: bipush 0
   // 29bb: bipush 0
   // 29bc: lconst_0
   // 29bd: lconst_0
   // 29be: bipush 0
   // 29bf: bipush 0
   // 29c0: bipush 0
   // 29c1: bipush 0
   // 29c2: bipush 0
   // 29c3: bipush 0
   // 29c4: bipush 0
   // 29c5: bipush 0
   // 29c6: aconst_null
   // 29c7: aconst_null
   // 29c8: aconst_null
   // 29c9: bipush 0
   // 29ca: bipush 0
   // 29cb: bipush 0
   // 29cc: bipush 0
   // 29cd: bipush 0
   // 29ce: bipush 0
   // 29cf: bipush 0
   // 29d0: bipush 0
   // 29d1: bipush 0
   // 29d2: bipush 0
   // 29d3: sipush -6145
   // 29d6: sipush 255
   // 29d9: aconst_null
   // 29da: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 29dd: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 29e0: aastore
   // 29e1: aload 8
   // 29e3: bipush 23
   // 29e5: ldc_w "toasts off"
   // 29e8: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 29eb: bipush 0
   // 29ec: aconst_null
   // 29ed: bipush 0
   // 29ee: bipush 0
   // 29ef: bipush 0
   // 29f0: bipush 0
   // 29f1: bipush 0
   // 29f2: bipush 0
   // 29f3: aconst_null
   // 29f4: bipush 0
   // 29f5: bipush 0
   // 29f6: aconst_null
   // 29f7: bipush 0
   // 29f8: bipush 0
   // 29f9: bipush 0
   // 29fa: bipush 0
   // 29fb: bipush 0
   // 29fc: lconst_0
   // 29fd: lconst_0
   // 29fe: bipush 0
   // 29ff: bipush 0
   // 2a00: bipush 0
   // 2a01: bipush 0
   // 2a02: bipush 0
   // 2a03: bipush 0
   // 2a04: bipush 0
   // 2a05: bipush 0
   // 2a06: aconst_null
   // 2a07: aconst_null
   // 2a08: aconst_null
   // 2a09: bipush 0
   // 2a0a: bipush 0
   // 2a0b: bipush 0
   // 2a0c: bipush 0
   // 2a0d: bipush 0
   // 2a0e: bipush 0
   // 2a0f: bipush 0
   // 2a10: bipush 0
   // 2a11: bipush 0
   // 2a12: bipush 0
   // 2a13: ldc_w 2147483647
   // 2a16: sipush 240
   // 2a19: aconst_null
   // 2a1a: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2a1d: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2a20: aastore
   // 2a21: aload 8
   // 2a23: bipush 24
   // 2a25: ldc_w "slow hover"
   // 2a28: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2a2b: bipush 0
   // 2a2c: aconst_null
   // 2a2d: bipush 0
   // 2a2e: bipush 0
   // 2a2f: bipush 0
   // 2a30: bipush 0
   // 2a31: bipush 0
   // 2a32: bipush 0
   // 2a33: aconst_null
   // 2a34: bipush 0
   // 2a35: bipush 0
   // 2a36: aconst_null
   // 2a37: bipush 0
   // 2a38: bipush 0
   // 2a39: bipush 0
   // 2a3a: bipush 0
   // 2a3b: bipush 0
   // 2a3c: ldc2_w 300
   // 2a3f: ldc2_w 1200
   // 2a42: bipush 0
   // 2a43: bipush 0
   // 2a44: bipush 0
   // 2a45: bipush 0
   // 2a46: bipush 0
   // 2a47: bipush 0
   // 2a48: bipush 0
   // 2a49: bipush 0
   // 2a4a: aconst_null
   // 2a4b: aconst_null
   // 2a4c: aconst_null
   // 2a4d: bipush 0
   // 2a4e: bipush 0
   // 2a4f: bipush 0
   // 2a50: bipush 0
   // 2a51: bipush 0
   // 2a52: bipush 0
   // 2a53: bipush 0
   // 2a54: bipush 0
   // 2a55: bipush 0
   // 2a56: bipush 0
   // 2a57: ldc_w -393217
   // 2a5a: sipush 255
   // 2a5d: aconst_null
   // 2a5e: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2a61: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2a64: aastore
   // 2a65: aload 8
   // 2a67: bipush 25
   // 2a69: ldc_w "all at once"
   // 2a6c: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2a6f: astore 9
   // 2a71: getstatic com/auralys/desktop/island/IslandThemeMode.TERANG Lcom/auralys/desktop/island/IslandThemeMode;
   // 2a74: astore 10
   // 2a76: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 2a79: astore 11
   // 2a7b: getstatic com/auralys/desktop/island/IslandAccent.BIRU Lcom/auralys/desktop/island/IslandAccent;
   // 2a7e: astore 12
   // 2a80: aload 9
   // 2a82: bipush 0
   // 2a83: aconst_null
   // 2a84: bipush 0
   // 2a85: bipush 0
   // 2a86: bipush 0
   // 2a87: bipush 0
   // 2a88: bipush 0
   // 2a89: bipush 0
   // 2a8a: aload 10
   // 2a8c: bipush 0
   // 2a8d: bipush 0
   // 2a8e: aload 11
   // 2a90: bipush 0
   // 2a91: bipush 0
   // 2a92: bipush 0
   // 2a93: bipush 0
   // 2a94: bipush 85
   // 2a96: lconst_0
   // 2a97: lconst_0
   // 2a98: bipush 0
   // 2a99: bipush 0
   // 2a9a: bipush 0
   // 2a9b: bipush 0
   // 2a9c: bipush 0
   // 2a9d: bipush 0
   // 2a9e: bipush 0
   // 2a9f: bipush 0
   // 2aa0: aconst_null
   // 2aa1: aconst_null
   // 2aa2: aload 12
   // 2aa4: bipush 3
   // 2aa5: bipush 0
   // 2aa6: bipush 0
   // 2aa7: bipush 0
   // 2aa8: bipush 0
   // 2aa9: bipush 0
   // 2aaa: bipush 0
   // 2aab: bipush 0
   // 2aac: bipush 0
   // 2aad: bipush 0
   // 2aae: ldc_w -1645316353
   // 2ab1: sipush 255
   // 2ab4: aconst_null
   // 2ab5: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2ab8: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2abb: aastore
   // 2abc: aload 8
   // 2abe: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 2ac1: astore 13
   // 2ac3: aload 13
   // 2ac5: checkcast java/lang/Iterable
   // 2ac8: astore 9
   // 2aca: bipush 0
   // 2acb: istore 10
   // 2acd: aload 9
   // 2acf: astore 11
   // 2ad1: new java/util/ArrayList
   // 2ad4: dup
   // 2ad5: invokespecial java/util/ArrayList.<init> ()V
   // 2ad8: checkcast java/util/Collection
   // 2adb: astore 12
   // 2add: bipush 0
   // 2ade: istore 14
   // 2ae0: aload 11
   // 2ae2: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2ae7: astore 15
   // 2ae9: aload 15
   // 2aeb: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2af0: ifeq 2b72
   // 2af3: aload 15
   // 2af5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 2afa: astore 16
   // 2afc: aload 16
   // 2afe: checkcast kotlin/Pair
   // 2b01: astore 17
   // 2b03: bipush 0
   // 2b04: istore 18
   // 2b06: aload 17
   // 2b08: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 2b0b: checkcast com/auralys/desktop/island/IslandConfig
   // 2b0e: astore 19
   // 2b10: aload 19
   // 2b12: bipush 0
   // 2b13: bipush 2
   // 2b14: aconst_null
   // 2b15: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2b18: astore 20
   // 2b1a: bipush 0
   // 2b1b: istore 21
   // 2b1d: aload 20
   // 2b1f: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2b22: aload 7
   // 2b24: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2b27: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b2a: ifeq 2b5b
   // 2b2d: aload 20
   // 2b2f: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2b32: aload 7
   // 2b34: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2b37: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b3a: ifeq 2b5b
   // 2b3d: aload 20
   // 2b3f: invokevirtual com/auralys/desktop/island/Boxes.getLyrics ()Lcom/auralys/desktop/island/BoxPx;
   // 2b42: aload 7
   // 2b44: invokevirtual com/auralys/desktop/island/Boxes.getLyrics ()Lcom/auralys/desktop/island/BoxPx;
   // 2b47: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2b4a: ifeq 2b5b
   // 2b4d: aload 20
   // 2b4f: invokevirtual com/auralys/desktop/island/Boxes.getChanges ()J
   // 2b52: aload 7
   // 2b54: invokevirtual com/auralys/desktop/island/Boxes.getChanges ()J
   // 2b57: lcmp
   // 2b58: ifeq 2b5f
   // 2b5b: bipush 1
   // 2b5c: goto 2b60
   // 2b5f: bipush 0
   // 2b60: nop
   // 2b61: nop
   // 2b62: ifeq 2ae9
   // 2b65: aload 12
   // 2b67: aload 16
   // 2b69: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 2b6e: pop
   // 2b6f: goto 2ae9
   // 2b72: aload 12
   // 2b74: checkcast java/util/List
   // 2b77: nop
   // 2b78: checkcast java/lang/Iterable
   // 2b7b: astore 9
   // 2b7d: nop
   // 2b7e: bipush 0
   // 2b7f: istore 10
   // 2b81: aload 9
   // 2b83: astore 11
   // 2b85: new java/util/ArrayList
   // 2b88: dup
   // 2b89: aload 9
   // 2b8b: bipush 10
   // 2b8d: invokestatic kotlin/collections/CollectionsKt.collectionSizeOrDefault (Ljava/lang/Iterable;I)I
   // 2b90: invokespecial java/util/ArrayList.<init> (I)V
   // 2b93: checkcast java/util/Collection
   // 2b96: astore 12
   // 2b98: bipush 0
   // 2b99: istore 14
   // 2b9b: aload 11
   // 2b9d: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 2ba2: astore 15
   // 2ba4: aload 15
   // 2ba6: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 2bab: ifeq 2bd9
   // 2bae: aload 15
   // 2bb0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 2bb5: astore 16
   // 2bb7: aload 12
   // 2bb9: aload 16
   // 2bbb: checkcast kotlin/Pair
   // 2bbe: astore 17
   // 2bc0: astore 22
   // 2bc2: bipush 0
   // 2bc3: istore 18
   // 2bc5: aload 17
   // 2bc7: invokevirtual kotlin/Pair.getFirst ()Ljava/lang/Object;
   // 2bca: checkcast java/lang/String
   // 2bcd: aload 22
   // 2bcf: swap
   // 2bd0: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 2bd5: pop
   // 2bd6: goto 2ba4
   // 2bd9: aload 12
   // 2bdb: checkcast java/util/List
   // 2bde: nop
   // 2bdf: astore 8
   // 2be1: aload 0
   // 2be2: aload 13
   // 2be4: invokeinterface java/util/List.size ()I 1
   // 2be9: aload 7
   // 2beb: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2bee: aload 7
   // 2bf0: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2bf3: aload 7
   // 2bf5: invokevirtual com/auralys/desktop/island/Boxes.getLyrics ()Lcom/auralys/desktop/island/BoxPx;
   // 2bf8: aload 7
   // 2bfa: invokevirtual com/auralys/desktop/island/Boxes.getChanges ()J
   // 2bfd: aload 8
   // 2bff: invokedynamic makeConcatWithConstants (ILcom/auralys/desktop/island/BoxPx;Lcom/auralys/desktop/island/BoxPx;Lcom/auralys/desktop/island/BoxPx;JLjava/util/List;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "geometry: \u0001 looks (theme, record, styles, shown parts, flare, motion, delays) leave the window box and the number of window moves exactly as they were (\u0001, \u0001, \u0001, \u0001 moves); moved: \u0001" ]
   // 2c04: aload 8
   // 2c06: invokeinterface java/util/List.isEmpty ()Z 1
   // 2c0b: aconst_null
   // 2c0c: bipush 4
   // 2c0d: aconst_null
   // 2c0e: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2c11: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2c14: bipush 0
   // 2c15: aconst_null
   // 2c16: bipush 0
   // 2c17: bipush 0
   // 2c18: bipush 0
   // 2c19: bipush 0
   // 2c1a: bipush 0
   // 2c1b: bipush 0
   // 2c1c: aconst_null
   // 2c1d: bipush 0
   // 2c1e: bipush 0
   // 2c1f: aconst_null
   // 2c20: bipush 0
   // 2c21: sipush 140
   // 2c24: bipush 0
   // 2c25: bipush 0
   // 2c26: bipush 0
   // 2c27: lconst_0
   // 2c28: lconst_0
   // 2c29: bipush 0
   // 2c2a: bipush 0
   // 2c2b: bipush 0
   // 2c2c: bipush 0
   // 2c2d: bipush 0
   // 2c2e: bipush 0
   // 2c2f: bipush 0
   // 2c30: bipush 0
   // 2c31: aconst_null
   // 2c32: aconst_null
   // 2c33: aconst_null
   // 2c34: bipush 0
   // 2c35: bipush 0
   // 2c36: bipush 0
   // 2c37: bipush 0
   // 2c38: bipush 0
   // 2c39: bipush 0
   // 2c3a: bipush 0
   // 2c3b: bipush 0
   // 2c3c: bipush 0
   // 2c3d: bipush 0
   // 2c3e: sipush -8193
   // 2c41: sipush 255
   // 2c44: aconst_null
   // 2c45: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2c48: bipush 0
   // 2c49: bipush 2
   // 2c4a: aconst_null
   // 2c4b: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2c4e: astore 9
   // 2c50: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2c53: bipush 0
   // 2c54: aconst_null
   // 2c55: bipush 0
   // 2c56: bipush 0
   // 2c57: bipush 0
   // 2c58: bipush 0
   // 2c59: bipush 0
   // 2c5a: bipush 0
   // 2c5b: aconst_null
   // 2c5c: bipush 0
   // 2c5d: bipush 0
   // 2c5e: aconst_null
   // 2c5f: bipush 0
   // 2c60: bipush 70
   // 2c62: bipush 0
   // 2c63: bipush 0
   // 2c64: bipush 0
   // 2c65: lconst_0
   // 2c66: lconst_0
   // 2c67: bipush 0
   // 2c68: bipush 0
   // 2c69: bipush 0
   // 2c6a: bipush 0
   // 2c6b: bipush 0
   // 2c6c: bipush 0
   // 2c6d: bipush 0
   // 2c6e: bipush 0
   // 2c6f: aconst_null
   // 2c70: aconst_null
   // 2c71: aconst_null
   // 2c72: bipush 0
   // 2c73: bipush 0
   // 2c74: bipush 0
   // 2c75: bipush 0
   // 2c76: bipush 0
   // 2c77: bipush 0
   // 2c78: bipush 0
   // 2c79: bipush 0
   // 2c7a: bipush 0
   // 2c7b: bipush 0
   // 2c7c: sipush -8193
   // 2c7f: sipush 255
   // 2c82: aconst_null
   // 2c83: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2c86: bipush 0
   // 2c87: bipush 2
   // 2c88: aconst_null
   // 2c89: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2c8c: astore 10
   // 2c8e: aload 0
   // 2c8f: aload 10
   // 2c91: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2c94: dup
   // 2c95: ifnull 2ca1
   // 2c98: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2c9b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2c9e: goto 2ca3
   // 2ca1: pop
   // 2ca2: aconst_null
   // 2ca3: aload 10
   // 2ca5: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2ca8: dup
   // 2ca9: ifnull 2cb5
   // 2cac: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2caf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2cb2: goto 2cb7
   // 2cb5: pop
   // 2cb6: aconst_null
   // 2cb7: aload 7
   // 2cb9: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2cbc: dup
   // 2cbd: ifnull 2cc9
   // 2cc0: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2cc3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2cc6: goto 2ccb
   // 2cc9: pop
   // 2cca: aconst_null
   // 2ccb: aload 7
   // 2ccd: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2cd0: dup
   // 2cd1: ifnull 2cdd
   // 2cd4: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2cd7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2cda: goto 2cdf
   // 2cdd: pop
   // 2cde: aconst_null
   // 2cdf: aload 9
   // 2ce1: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2ce4: dup
   // 2ce5: ifnull 2cf1
   // 2ce8: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2ceb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2cee: goto 2cf3
   // 2cf1: pop
   // 2cf2: aconst_null
   // 2cf3: aload 9
   // 2cf5: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2cf8: dup
   // 2cf9: ifnull 2d05
   // 2cfc: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2cff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2d02: goto 2d07
   // 2d05: pop
   // 2d06: aconst_null
   // 2d07: invokedynamic makeConcatWithConstants (Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "geometry: the size slider scales the box (70 percent \u0001x\u0001, 100 \u0001x\u0001, 140 \u0001x\u0001)" ]
   // 2d0c: aload 10
   // 2d0e: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d11: ifnull 2d5d
   // 2d14: aload 9
   // 2d16: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d19: ifnull 2d5d
   // 2d1c: aload 10
   // 2d1e: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d21: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2d24: aload 7
   // 2d26: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d29: dup
   // 2d2a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 2d2d: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2d30: if_icmpge 2d5d
   // 2d33: aload 9
   // 2d35: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d38: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2d3b: aload 7
   // 2d3d: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d40: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2d43: if_icmple 2d5d
   // 2d46: aload 9
   // 2d48: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d4b: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2d4e: aload 7
   // 2d50: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2d53: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2d56: if_icmple 2d5d
   // 2d59: bipush 1
   // 2d5a: goto 2d5e
   // 2d5d: bipush 0
   // 2d5e: aconst_null
   // 2d5f: bipush 4
   // 2d60: aconst_null
   // 2d61: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2d64: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2d67: bipush 0
   // 2d68: aconst_null
   // 2d69: bipush 0
   // 2d6a: bipush 1
   // 2d6b: bipush 0
   // 2d6c: bipush 0
   // 2d6d: bipush 0
   // 2d6e: bipush 0
   // 2d6f: aconst_null
   // 2d70: bipush 0
   // 2d71: bipush 0
   // 2d72: aconst_null
   // 2d73: bipush 0
   // 2d74: bipush 0
   // 2d75: bipush 0
   // 2d76: bipush 0
   // 2d77: bipush 0
   // 2d78: lconst_0
   // 2d79: lconst_0
   // 2d7a: bipush 0
   // 2d7b: bipush 0
   // 2d7c: bipush 0
   // 2d7d: bipush 0
   // 2d7e: bipush 0
   // 2d7f: bipush 0
   // 2d80: bipush 0
   // 2d81: bipush 0
   // 2d82: aconst_null
   // 2d83: aconst_null
   // 2d84: aconst_null
   // 2d85: bipush 0
   // 2d86: bipush 0
   // 2d87: bipush 0
   // 2d88: bipush 0
   // 2d89: bipush 0
   // 2d8a: bipush 0
   // 2d8b: bipush 0
   // 2d8c: bipush 0
   // 2d8d: bipush 0
   // 2d8e: bipush 0
   // 2d8f: bipush -9
   // 2d91: sipush 255
   // 2d94: aconst_null
   // 2d95: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2d98: bipush 0
   // 2d99: bipush 2
   // 2d9a: aconst_null
   // 2d9b: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2d9e: astore 11
   // 2da0: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2da3: bipush 0
   // 2da4: aconst_null
   // 2da5: bipush 0
   // 2da6: bipush 1
   // 2da7: bipush 0
   // 2da8: bipush 0
   // 2da9: bipush 0
   // 2daa: bipush 0
   // 2dab: aconst_null
   // 2dac: bipush 0
   // 2dad: bipush 0
   // 2dae: aconst_null
   // 2daf: bipush 0
   // 2db0: bipush 0
   // 2db1: bipush 30
   // 2db3: bipush 0
   // 2db4: bipush 0
   // 2db5: lconst_0
   // 2db6: lconst_0
   // 2db7: bipush 0
   // 2db8: bipush 0
   // 2db9: bipush 0
   // 2dba: bipush 0
   // 2dbb: bipush 0
   // 2dbc: bipush 0
   // 2dbd: bipush 0
   // 2dbe: bipush 0
   // 2dbf: aconst_null
   // 2dc0: aconst_null
   // 2dc1: aconst_null
   // 2dc2: bipush 0
   // 2dc3: bipush 0
   // 2dc4: bipush 0
   // 2dc5: bipush 0
   // 2dc6: bipush 0
   // 2dc7: bipush 0
   // 2dc8: bipush 0
   // 2dc9: bipush 0
   // 2dca: bipush 0
   // 2dcb: bipush 0
   // 2dcc: sipush -16393
   // 2dcf: sipush 255
   // 2dd2: aconst_null
   // 2dd3: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2dd6: bipush 0
   // 2dd7: bipush 2
   // 2dd8: aconst_null
   // 2dd9: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2ddc: astore 12
   // 2dde: aload 0
   // 2ddf: aload 11
   // 2de1: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2de4: dup
   // 2de5: ifnull 2df1
   // 2de8: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2deb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2dee: goto 2df3
   // 2df1: pop
   // 2df2: aconst_null
   // 2df3: aload 12
   // 2df5: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2df8: dup
   // 2df9: ifnull 2e05
   // 2dfc: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2dff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2e02: goto 2e07
   // 2e05: pop
   // 2e06: aconst_null
   // 2e07: aload 11
   // 2e09: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e0c: dup
   // 2e0d: ifnull 2e19
   // 2e10: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2e13: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2e16: goto 2e1b
   // 2e19: pop
   // 2e1a: aconst_null
   // 2e1b: aload 12
   // 2e1d: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e20: dup
   // 2e21: ifnull 2e2d
   // 2e24: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2e27: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 2e2a: goto 2e2f
   // 2e2d: pop
   // 2e2e: aconst_null
   // 2e2f: invokedynamic makeConcatWithConstants (Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "geometry: the distance from the top (floating) makes the box exactly 30 dp taller and nothing else (\u0001 -> \u0001, width \u0001 / \u0001)" ]
   // 2e34: aload 11
   // 2e36: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e39: ifnull 2e8f
   // 2e3c: aload 12
   // 2e3e: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e41: ifnull 2e8f
   // 2e44: aload 12
   // 2e46: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e49: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2e4c: aload 11
   // 2e4e: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e51: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2e54: isub
   // 2e55: bipush 30
   // 2e57: if_icmpne 2e8f
   // 2e5a: aload 12
   // 2e5c: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e5f: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2e62: aload 11
   // 2e64: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2e67: invokevirtual com/auralys/desktop/island/BoxPx.getW ()I
   // 2e6a: if_icmpne 2e8f
   // 2e6d: aload 12
   // 2e6f: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2e72: dup
   // 2e73: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 2e76: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2e79: aload 11
   // 2e7b: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2e7e: dup
   // 2e7f: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 2e82: invokevirtual com/auralys/desktop/island/BoxPx.getH ()I
   // 2e85: isub
   // 2e86: bipush 30
   // 2e88: if_icmpne 2e8f
   // 2e8b: bipush 1
   // 2e8c: goto 2e90
   // 2e8f: bipush 0
   // 2e90: aconst_null
   // 2e91: bipush 4
   // 2e92: aconst_null
   // 2e93: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2e96: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2e99: bipush 0
   // 2e9a: aconst_null
   // 2e9b: bipush 0
   // 2e9c: bipush 0
   // 2e9d: bipush 0
   // 2e9e: bipush 0
   // 2e9f: bipush 0
   // 2ea0: bipush 0
   // 2ea1: aconst_null
   // 2ea2: bipush 0
   // 2ea3: bipush 0
   // 2ea4: aconst_null
   // 2ea5: bipush 0
   // 2ea6: bipush 0
   // 2ea7: bipush 30
   // 2ea9: bipush 0
   // 2eaa: bipush 0
   // 2eab: lconst_0
   // 2eac: lconst_0
   // 2ead: bipush 0
   // 2eae: bipush 0
   // 2eaf: bipush 0
   // 2eb0: bipush 0
   // 2eb1: bipush 0
   // 2eb2: bipush 0
   // 2eb3: bipush 0
   // 2eb4: bipush 0
   // 2eb5: aconst_null
   // 2eb6: aconst_null
   // 2eb7: aconst_null
   // 2eb8: bipush 0
   // 2eb9: bipush 0
   // 2eba: bipush 0
   // 2ebb: bipush 0
   // 2ebc: bipush 0
   // 2ebd: bipush 0
   // 2ebe: bipush 0
   // 2ebf: bipush 0
   // 2ec0: bipush 0
   // 2ec1: bipush 0
   // 2ec2: sipush -16385
   // 2ec5: sipush 255
   // 2ec8: aconst_null
   // 2ec9: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2ecc: bipush 0
   // 2ecd: bipush 2
   // 2ece: aconst_null
   // 2ecf: invokestatic com/auralys/desktop/island/IslandLookTestsKt.boxesFor$default (Lcom/auralys/desktop/island/IslandConfig;IILjava/lang/Object;)Lcom/auralys/desktop/island/Boxes;
   // 2ed2: astore 14
   // 2ed4: aload 0
   // 2ed5: ldc_w "geometry: the distance from the top does nothing to the attached (notch) style"
   // 2ed8: aload 14
   // 2eda: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2edd: aload 7
   // 2edf: invokevirtual com/auralys/desktop/island/Boxes.getMusic ()Lcom/auralys/desktop/island/BoxPx;
   // 2ee2: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2ee5: ifeq 2efc
   // 2ee8: aload 14
   // 2eea: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2eed: aload 7
   // 2eef: invokevirtual com/auralys/desktop/island/Boxes.getCompact ()Lcom/auralys/desktop/island/BoxPx;
   // 2ef2: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 2ef5: ifeq 2efc
   // 2ef8: bipush 1
   // 2ef9: goto 2efd
   // 2efc: bipush 0
   // 2efd: aconst_null
   // 2efe: bipush 4
   // 2eff: aconst_null
   // 2f00: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2f03: getstatic com/auralys/desktop/island/IslandMetrics.INSTANCE Lcom/auralys/desktop/island/IslandMetrics;
   // 2f06: fconst_0
   // 2f07: invokevirtual com/auralys/desktop/island/IslandMetrics.setTopOffsetDp (F)V
   // 2f0a: getstatic com/auralys/desktop/island/IslandMetrics.INSTANCE Lcom/auralys/desktop/island/IslandMetrics;
   // 2f0d: fconst_1
   // 2f0e: invokevirtual com/auralys/desktop/island/IslandMetrics.setFlareFactor (F)V
   // 2f11: nop
   // 2f12: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2f15: pop
   // 2f16: bipush 0
   // 2f17: istore 6
   // 2f19: bipush 0
   // 2f1a: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$10$topRow (I)I
   // 2f1d: istore 7
   // 2f1f: bipush 25
   // 2f21: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$10$topRow (I)I
   // 2f24: istore 8
   // 2f26: aload 0
   // 2f27: iload 7
   // 2f29: iload 8
   // 2f2b: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "floating: the island's top edge moves down by the chosen 25 dp (row \u0001 -> \u0001)" ]
   // 2f30: iload 8
   // 2f32: iload 7
   // 2f34: isub
   // 2f35: bipush 25
   // 2f37: if_icmpne 2f3e
   // 2f3a: bipush 1
   // 2f3b: goto 2f3f
   // 2f3e: bipush 0
   // 2f3f: aconst_null
   // 2f40: bipush 4
   // 2f41: aconst_null
   // 2f42: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 2f45: getstatic com/auralys/desktop/island/IslandMetrics.INSTANCE Lcom/auralys/desktop/island/IslandMetrics;
   // 2f48: fconst_0
   // 2f49: invokevirtual com/auralys/desktop/island/IslandMetrics.setTopOffsetDp (F)V
   // 2f4c: nop
   // 2f4d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 2f50: pop
   // 2f51: bipush 0
   // 2f52: istore 6
   // 2f54: bipush 5
   // 2f55: anewarray 315
   // 2f58: astore 7
   // 2f5a: aload 7
   // 2f5c: bipush 0
   // 2f5d: ldc_w "light"
   // 2f60: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2f63: bipush 0
   // 2f64: aconst_null
   // 2f65: bipush 0
   // 2f66: bipush 0
   // 2f67: bipush 0
   // 2f68: bipush 0
   // 2f69: bipush 0
   // 2f6a: bipush 0
   // 2f6b: getstatic com/auralys/desktop/island/IslandThemeMode.TERANG Lcom/auralys/desktop/island/IslandThemeMode;
   // 2f6e: bipush 0
   // 2f6f: bipush 0
   // 2f70: aconst_null
   // 2f71: bipush 0
   // 2f72: bipush 0
   // 2f73: bipush 0
   // 2f74: bipush 0
   // 2f75: bipush 0
   // 2f76: lconst_0
   // 2f77: lconst_0
   // 2f78: bipush 0
   // 2f79: bipush 0
   // 2f7a: bipush 0
   // 2f7b: bipush 0
   // 2f7c: bipush 0
   // 2f7d: bipush 0
   // 2f7e: bipush 0
   // 2f7f: bipush 0
   // 2f80: aconst_null
   // 2f81: aconst_null
   // 2f82: aconst_null
   // 2f83: bipush 0
   // 2f84: bipush 0
   // 2f85: bipush 0
   // 2f86: bipush 0
   // 2f87: bipush 0
   // 2f88: bipush 0
   // 2f89: bipush 0
   // 2f8a: bipush 0
   // 2f8b: bipush 0
   // 2f8c: bipush 0
   // 2f8d: sipush -257
   // 2f90: sipush 255
   // 2f93: aconst_null
   // 2f94: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2f97: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2f9a: aastore
   // 2f9b: aload 7
   // 2f9d: bipush 1
   // 2f9e: ldc_w "record"
   // 2fa1: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2fa4: bipush 0
   // 2fa5: aconst_null
   // 2fa6: bipush 0
   // 2fa7: bipush 0
   // 2fa8: bipush 0
   // 2fa9: bipush 0
   // 2faa: bipush 0
   // 2fab: bipush 0
   // 2fac: aconst_null
   // 2fad: bipush 0
   // 2fae: bipush 0
   // 2faf: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 2fb2: bipush 0
   // 2fb3: bipush 0
   // 2fb4: bipush 0
   // 2fb5: bipush 0
   // 2fb6: bipush 0
   // 2fb7: lconst_0
   // 2fb8: lconst_0
   // 2fb9: bipush 0
   // 2fba: bipush 0
   // 2fbb: bipush 0
   // 2fbc: bipush 0
   // 2fbd: bipush 0
   // 2fbe: bipush 0
   // 2fbf: bipush 0
   // 2fc0: bipush 0
   // 2fc1: aconst_null
   // 2fc2: aconst_null
   // 2fc3: aconst_null
   // 2fc4: bipush 0
   // 2fc5: bipush 0
   // 2fc6: bipush 0
   // 2fc7: bipush 0
   // 2fc8: bipush 0
   // 2fc9: bipush 0
   // 2fca: bipush 0
   // 2fcb: bipush 0
   // 2fcc: bipush 0
   // 2fcd: bipush 0
   // 2fce: sipush -2049
   // 2fd1: sipush 255
   // 2fd4: aconst_null
   // 2fd5: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 2fd8: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 2fdb: aastore
   // 2fdc: aload 7
   // 2fde: bipush 2
   // 2fdf: ldc_w "wave bars"
   // 2fe2: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 2fe5: bipush 0
   // 2fe6: aconst_null
   // 2fe7: bipush 0
   // 2fe8: bipush 0
   // 2fe9: bipush 0
   // 2fea: bipush 0
   // 2feb: bipush 0
   // 2fec: bipush 0
   // 2fed: aconst_null
   // 2fee: bipush 0
   // 2fef: bipush 0
   // 2ff0: aconst_null
   // 2ff1: bipush 0
   // 2ff2: bipush 0
   // 2ff3: bipush 0
   // 2ff4: bipush 0
   // 2ff5: bipush 0
   // 2ff6: lconst_0
   // 2ff7: lconst_0
   // 2ff8: bipush 0
   // 2ff9: bipush 0
   // 2ffa: bipush 0
   // 2ffb: bipush 0
   // 2ffc: bipush 0
   // 2ffd: bipush 0
   // 2ffe: bipush 0
   // 2fff: bipush 0
   // 3000: getstatic com/auralys/desktop/island/IslandBarsStyle.GELOMBANG Lcom/auralys/desktop/island/IslandBarsStyle;
   // 3003: aconst_null
   // 3004: aconst_null
   // 3005: bipush 0
   // 3006: bipush 0
   // 3007: bipush 0
   // 3008: bipush 0
   // 3009: bipush 0
   // 300a: bipush 0
   // 300b: bipush 0
   // 300c: bipush 0
   // 300d: bipush 0
   // 300e: bipush 0
   // 300f: ldc_w -134217729
   // 3012: sipush 255
   // 3015: aconst_null
   // 3016: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3019: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 301c: aastore
   // 301d: aload 7
   // 301f: bipush 3
   // 3020: ldc_w "motion off"
   // 3023: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3026: bipush 0
   // 3027: aconst_null
   // 3028: bipush 0
   // 3029: bipush 0
   // 302a: bipush 0
   // 302b: bipush 0
   // 302c: bipush 0
   // 302d: bipush 0
   // 302e: aconst_null
   // 302f: bipush 0
   // 3030: bipush 0
   // 3031: aconst_null
   // 3032: bipush 0
   // 3033: bipush 0
   // 3034: bipush 0
   // 3035: bipush 0
   // 3036: bipush 0
   // 3037: lconst_0
   // 3038: lconst_0
   // 3039: bipush 0
   // 303a: bipush 0
   // 303b: bipush 0
   // 303c: bipush 0
   // 303d: bipush 0
   // 303e: bipush 0
   // 303f: bipush 0
   // 3040: bipush 0
   // 3041: aconst_null
   // 3042: aconst_null
   // 3043: aconst_null
   // 3044: bipush 0
   // 3045: bipush 0
   // 3046: bipush 0
   // 3047: bipush 0
   // 3048: bipush 0
   // 3049: bipush 0
   // 304a: bipush 0
   // 304b: bipush 0
   // 304c: bipush 0
   // 304d: bipush 0
   // 304e: ldc_w -1073741825
   // 3051: sipush 255
   // 3054: aconst_null
   // 3055: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3058: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 305b: aastore
   // 305c: aload 7
   // 305e: bipush 4
   // 305f: ldc_w "no parts"
   // 3062: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3065: bipush 0
   // 3066: aconst_null
   // 3067: bipush 0
   // 3068: bipush 0
   // 3069: bipush 0
   // 306a: bipush 0
   // 306b: bipush 0
   // 306c: bipush 0
   // 306d: aconst_null
   // 306e: bipush 0
   // 306f: bipush 0
   // 3070: aconst_null
   // 3071: bipush 0
   // 3072: bipush 0
   // 3073: bipush 0
   // 3074: bipush 0
   // 3075: bipush 0
   // 3076: lconst_0
   // 3077: lconst_0
   // 3078: bipush 0
   // 3079: bipush 0
   // 307a: bipush 0
   // 307b: bipush 0
   // 307c: bipush 0
   // 307d: bipush 0
   // 307e: bipush 0
   // 307f: bipush 0
   // 3080: aconst_null
   // 3081: aconst_null
   // 3082: aconst_null
   // 3083: bipush 0
   // 3084: bipush 0
   // 3085: bipush 0
   // 3086: bipush 0
   // 3087: bipush 0
   // 3088: bipush 0
   // 3089: bipush 0
   // 308a: bipush 0
   // 308b: bipush 0
   // 308c: bipush 0
   // 308d: ldc_w -133169153
   // 3090: sipush 255
   // 3093: aconst_null
   // 3094: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3097: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 309a: aastore
   // 309b: aload 7
   // 309d: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 30a0: astore 8
   // 30a2: aload 8
   // 30a4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 30a9: astore 7
   // 30ab: aload 7
   // 30ad: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 30b2: ifeq 3129
   // 30b5: aload 7
   // 30b7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 30bc: checkcast kotlin/Pair
   // 30bf: astore 9
   // 30c1: aload 9
   // 30c3: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 30c6: checkcast java/lang/String
   // 30c9: astore 10
   // 30cb: aload 9
   // 30cd: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 30d0: checkcast com/auralys/desktop/island/IslandConfig
   // 30d3: astore 11
   // 30d5: new com/auralys/desktop/island/IslandSim
   // 30d8: dup
   // 30d9: bipush 96
   // 30db: bipush 0
   // 30dc: aload 11
   // 30de: bipush 0
   // 30df: bipush 0
   // 30e0: bipush 24
   // 30e2: aconst_null
   // 30e3: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 30e6: astore 12
   // 30e8: aload 12
   // 30ea: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 30ed: bipush 0
   // 30ee: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 30f1: aload 12
   // 30f3: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 30f6: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 30f9: aload 12
   // 30fb: ldc2_w 6000
   // 30fe: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3101: pop
   // 3102: aload 12
   // 3104: ldc2_w 60000
   // 3107: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 310a: istore 13
   // 310c: aload 0
   // 310d: aload 10
   // 310f: iload 13
   // 3111: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "idle: a paused, closed island (\u0001) draws 0 frames in 60 s (drew \u0001)" ]
   // 3116: iload 13
   // 3118: ifne 311f
   // 311b: bipush 1
   // 311c: goto 3120
   // 311f: bipush 0
   // 3120: aconst_null
   // 3121: bipush 4
   // 3122: aconst_null
   // 3123: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3126: goto 30ab
   // 3129: new com/auralys/desktop/island/IslandSim
   // 312c: dup
   // 312d: bipush 96
   // 312f: bipush 0
   // 3130: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3133: bipush 0
   // 3134: aconst_null
   // 3135: bipush 0
   // 3136: bipush 0
   // 3137: bipush 0
   // 3138: bipush 0
   // 3139: bipush 0
   // 313a: bipush 0
   // 313b: aconst_null
   // 313c: bipush 0
   // 313d: bipush 0
   // 313e: aconst_null
   // 313f: bipush 0
   // 3140: bipush 0
   // 3141: bipush 0
   // 3142: bipush 0
   // 3143: bipush 0
   // 3144: lconst_0
   // 3145: lconst_0
   // 3146: bipush 0
   // 3147: bipush 0
   // 3148: bipush 0
   // 3149: bipush 0
   // 314a: bipush 0
   // 314b: bipush 0
   // 314c: bipush 0
   // 314d: bipush 0
   // 314e: getstatic com/auralys/desktop/island/IslandBarsStyle.MATI Lcom/auralys/desktop/island/IslandBarsStyle;
   // 3151: aconst_null
   // 3152: aconst_null
   // 3153: bipush 0
   // 3154: bipush 0
   // 3155: bipush 0
   // 3156: bipush 0
   // 3157: bipush 0
   // 3158: bipush 0
   // 3159: bipush 0
   // 315a: bipush 0
   // 315b: bipush 0
   // 315c: bipush 0
   // 315d: ldc_w -134217729
   // 3160: sipush 255
   // 3163: aconst_null
   // 3164: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3167: bipush 0
   // 3168: bipush 0
   // 3169: bipush 24
   // 316b: aconst_null
   // 316c: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 316f: astore 7
   // 3171: aload 7
   // 3173: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3176: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3179: aload 7
   // 317b: ldc2_w 5600
   // 317e: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3181: pop
   // 3182: aload 7
   // 3184: ldc2_w 10000
   // 3187: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 318a: istore 9
   // 318c: aload 0
   // 318d: iload 9
   // 318f: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "idle: still equaliser bars draw 0 frames while the music plays (drew \u0001)" ]
   // 3194: iload 9
   // 3196: ifne 319d
   // 3199: bipush 1
   // 319a: goto 319e
   // 319d: bipush 0
   // 319e: aconst_null
   // 319f: bipush 4
   // 31a0: aconst_null
   // 31a1: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 31a4: new com/auralys/desktop/island/IslandSim
   // 31a7: dup
   // 31a8: bipush 96
   // 31aa: bipush 0
   // 31ab: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 31ae: bipush 0
   // 31af: aconst_null
   // 31b0: bipush 0
   // 31b1: bipush 0
   // 31b2: bipush 0
   // 31b3: bipush 0
   // 31b4: bipush 0
   // 31b5: bipush 0
   // 31b6: aconst_null
   // 31b7: bipush 0
   // 31b8: bipush 0
   // 31b9: aconst_null
   // 31ba: bipush 0
   // 31bb: bipush 0
   // 31bc: bipush 0
   // 31bd: bipush 0
   // 31be: bipush 0
   // 31bf: lconst_0
   // 31c0: lconst_0
   // 31c1: bipush 0
   // 31c2: bipush 0
   // 31c3: bipush 0
   // 31c4: bipush 0
   // 31c5: bipush 0
   // 31c6: bipush 0
   // 31c7: bipush 0
   // 31c8: bipush 0
   // 31c9: aconst_null
   // 31ca: aconst_null
   // 31cb: aconst_null
   // 31cc: bipush 0
   // 31cd: bipush 0
   // 31ce: bipush 0
   // 31cf: bipush 0
   // 31d0: bipush 0
   // 31d1: bipush 0
   // 31d2: bipush 0
   // 31d3: bipush 0
   // 31d4: bipush 0
   // 31d5: bipush 0
   // 31d6: ldc_w -33554433
   // 31d9: sipush 255
   // 31dc: aconst_null
   // 31dd: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 31e0: bipush 0
   // 31e1: bipush 0
   // 31e2: bipush 24
   // 31e4: aconst_null
   // 31e5: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 31e8: astore 10
   // 31ea: aload 10
   // 31ec: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 31ef: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 31f2: aload 10
   // 31f4: ldc2_w 5600
   // 31f7: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 31fa: pop
   // 31fb: aload 10
   // 31fd: ldc2_w 10000
   // 3200: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3203: istore 11
   // 3205: aload 0
   // 3206: iload 11
   // 3208: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "idle: with the equaliser switched off a playing, closed island draws 0 frames (drew \u0001)" ]
   // 320d: iload 11
   // 320f: ifne 3216
   // 3212: bipush 1
   // 3213: goto 3217
   // 3216: bipush 0
   // 3217: aconst_null
   // 3218: bipush 4
   // 3219: aconst_null
   // 321a: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 321d: new com/auralys/desktop/island/IslandSim
   // 3220: dup
   // 3221: bipush 96
   // 3223: bipush 0
   // 3224: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3227: bipush 0
   // 3228: bipush 0
   // 3229: bipush 24
   // 322b: aconst_null
   // 322c: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 322f: astore 12
   // 3231: aload 12
   // 3233: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3236: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3239: aload 12
   // 323b: ldc2_w 5600
   // 323e: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3241: pop
   // 3242: aload 12
   // 3244: ldc2_w 10000
   // 3247: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 324a: istore 13
   // 324c: aload 0
   // 324d: iload 13
   // 324f: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "idle: the moving equaliser still draws at most 15 frames a second (drew \u0001 in 10 s)" ]
   // 3254: bipush 50
   // 3256: iload 13
   // 3258: if_icmpgt 326b
   // 325b: iload 13
   // 325d: sipush 153
   // 3260: if_icmpge 3267
   // 3263: bipush 1
   // 3264: goto 326c
   // 3267: bipush 0
   // 3268: goto 326c
   // 326b: bipush 0
   // 326c: aconst_null
   // 326d: bipush 4
   // 326e: aconst_null
   // 326f: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3272: new com/auralys/desktop/island/IslandSim
   // 3275: dup
   // 3276: bipush 96
   // 3278: bipush 0
   // 3279: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 327c: astore 14
   // 327e: getstatic com/auralys/desktop/island/IslandCoverShape.PIRINGAN Lcom/auralys/desktop/island/IslandCoverShape;
   // 3281: astore 15
   // 3283: aload 14
   // 3285: bipush 0
   // 3286: aconst_null
   // 3287: bipush 0
   // 3288: bipush 0
   // 3289: bipush 0
   // 328a: bipush 0
   // 328b: bipush 0
   // 328c: bipush 0
   // 328d: aconst_null
   // 328e: bipush 0
   // 328f: bipush 0
   // 3290: aload 15
   // 3292: bipush 0
   // 3293: bipush 0
   // 3294: bipush 0
   // 3295: bipush 0
   // 3296: bipush 0
   // 3297: lconst_0
   // 3298: lconst_0
   // 3299: bipush 0
   // 329a: bipush 0
   // 329b: bipush 0
   // 329c: bipush 0
   // 329d: bipush 0
   // 329e: bipush 0
   // 329f: bipush 0
   // 32a0: bipush 0
   // 32a1: aconst_null
   // 32a2: aconst_null
   // 32a3: aconst_null
   // 32a4: bipush 0
   // 32a5: bipush 0
   // 32a6: bipush 0
   // 32a7: bipush 0
   // 32a8: bipush 0
   // 32a9: bipush 0
   // 32aa: bipush 0
   // 32ab: bipush 0
   // 32ac: bipush 0
   // 32ad: bipush 0
   // 32ae: ldc_w -1107298305
   // 32b1: sipush 255
   // 32b4: aconst_null
   // 32b5: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 32b8: bipush 0
   // 32b9: bipush 0
   // 32ba: bipush 24
   // 32bc: aconst_null
   // 32bd: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 32c0: astore 16
   // 32c2: aload 16
   // 32c4: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 32c7: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 32ca: aload 16
   // 32cc: ldc2_w 5600
   // 32cf: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 32d2: pop
   // 32d3: aload 16
   // 32d5: ldc 17.0
   // 32d7: invokevirtual com/auralys/desktop/island/IslandSim.hover (F)V
   // 32da: aload 16
   // 32dc: ldc2_w 2000
   // 32df: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 32e2: istore 14
   // 32e4: new com/auralys/desktop/island/IslandSim
   // 32e7: dup
   // 32e8: bipush 96
   // 32ea: bipush 0
   // 32eb: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 32ee: bipush 0
   // 32ef: aconst_null
   // 32f0: bipush 0
   // 32f1: bipush 0
   // 32f2: bipush 0
   // 32f3: bipush 0
   // 32f4: bipush 0
   // 32f5: bipush 0
   // 32f6: aconst_null
   // 32f7: bipush 0
   // 32f8: bipush 0
   // 32f9: aconst_null
   // 32fa: bipush 0
   // 32fb: bipush 0
   // 32fc: bipush 0
   // 32fd: bipush 0
   // 32fe: bipush 0
   // 32ff: lconst_0
   // 3300: lconst_0
   // 3301: bipush 0
   // 3302: bipush 0
   // 3303: bipush 0
   // 3304: bipush 0
   // 3305: bipush 0
   // 3306: bipush 0
   // 3307: bipush 0
   // 3308: bipush 0
   // 3309: aconst_null
   // 330a: aconst_null
   // 330b: aconst_null
   // 330c: bipush 0
   // 330d: bipush 0
   // 330e: bipush 0
   // 330f: bipush 0
   // 3310: bipush 0
   // 3311: bipush 0
   // 3312: bipush 0
   // 3313: bipush 0
   // 3314: bipush 0
   // 3315: bipush 0
   // 3316: ldc_w -33554433
   // 3319: sipush 255
   // 331c: aconst_null
   // 331d: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3320: bipush 0
   // 3321: bipush 0
   // 3322: bipush 24
   // 3324: aconst_null
   // 3325: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3328: astore 15
   // 332a: aload 15
   // 332c: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 332f: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3332: aload 15
   // 3334: ldc2_w 5600
   // 3337: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 333a: pop
   // 333b: aload 15
   // 333d: ldc 17.0
   // 333f: invokevirtual com/auralys/desktop/island/IslandSim.hover (F)V
   // 3342: aload 15
   // 3344: ldc2_w 2000
   // 3347: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 334a: istore 17
   // 334c: aload 0
   // 334d: iload 14
   // 334f: iload 17
   // 3351: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "motion: with the motion off the island opens in far fewer frames (\u0001 frames instead of \u0001) and in the same window box" ]
   // 3356: iload 14
   // 3358: bipush 2
   // 3359: imul
   // 335a: iload 17
   // 335c: if_icmpge 338a
   // 335f: aload 16
   // 3361: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3364: invokevirtual com/auralys/desktop/island/IslandCore.getBox ()Lcom/auralys/desktop/island/BoxPx;
   // 3367: aload 15
   // 3369: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 336c: invokevirtual com/auralys/desktop/island/IslandCore.getBox ()Lcom/auralys/desktop/island/BoxPx;
   // 336f: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 3372: ifeq 338a
   // 3375: aload 16
   // 3377: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 337a: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 337d: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3380: getstatic com/auralys/desktop/island/IslandSurface.MUSIC Lcom/auralys/desktop/island/IslandSurface;
   // 3383: if_acmpne 338a
   // 3386: bipush 1
   // 3387: goto 338b
   // 338a: bipush 0
   // 338b: aconst_null
   // 338c: bipush 4
   // 338d: aconst_null
   // 338e: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3391: nop
   // 3392: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 3395: pop
   // 3396: bipush 0
   // 3397: istore 6
   // 3399: ldc_w "Perahu Kertas di Ujung Dermaga yang Sepi Tempat Kita Menghitung Bintang"
   // 339c: astore 7
   // 339e: aload 7
   // 33a0: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 33a3: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$12$overflowOf (Ljava/lang/String;Lcom/auralys/desktop/island/IslandConfig;)F
   // 33a6: fstore 8
   // 33a8: aload 7
   // 33aa: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 33ad: bipush 0
   // 33ae: aconst_null
   // 33af: bipush 0
   // 33b0: bipush 0
   // 33b1: bipush 0
   // 33b2: bipush 0
   // 33b3: bipush 0
   // 33b4: bipush 0
   // 33b5: aconst_null
   // 33b6: bipush 0
   // 33b7: bipush 0
   // 33b8: aconst_null
   // 33b9: bipush 0
   // 33ba: bipush 0
   // 33bb: bipush 0
   // 33bc: bipush 0
   // 33bd: bipush 0
   // 33be: lconst_0
   // 33bf: lconst_0
   // 33c0: bipush 0
   // 33c1: bipush 0
   // 33c2: bipush 0
   // 33c3: bipush 0
   // 33c4: bipush 0
   // 33c5: bipush 0
   // 33c6: bipush 0
   // 33c7: bipush 0
   // 33c8: aconst_null
   // 33c9: aconst_null
   // 33ca: aconst_null
   // 33cb: bipush 0
   // 33cc: bipush 0
   // 33cd: bipush 0
   // 33ce: bipush 0
   // 33cf: bipush 0
   // 33d0: bipush 0
   // 33d1: bipush 0
   // 33d2: bipush 0
   // 33d3: bipush 0
   // 33d4: bipush 0
   // 33d5: ldc_w -1048577
   // 33d8: sipush 255
   // 33db: aconst_null
   // 33dc: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 33df: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$12$overflowOf (Ljava/lang/String;Lcom/auralys/desktop/island/IslandConfig;)F
   // 33e2: fstore 9
   // 33e4: aload 0
   // 33e5: ldc_w "%.0f"
   // 33e8: astore 10
   // 33ea: bipush 1
   // 33eb: anewarray 4
   // 33ee: astore 11
   // 33f0: aload 11
   // 33f2: bipush 0
   // 33f3: fload 8
   // 33f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 33f8: aastore
   // 33f9: aload 11
   // 33fb: astore 11
   // 33fd: aload 10
   // 33ff: aload 11
   // 3401: aload 11
   // 3403: arraylength
   // 3404: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 3407: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 340a: dup
   // 340b: ldc_w "format(...)"
   // 340e: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 3411: ldc_w "%.0f"
   // 3414: astore 10
   // 3416: bipush 1
   // 3417: anewarray 4
   // 341a: astore 11
   // 341c: aload 11
   // 341e: bipush 0
   // 341f: fload 9
   // 3421: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 3424: aastore
   // 3425: aload 11
   // 3427: astore 11
   // 3429: aload 10
   // 342b: aload 11
   // 342d: aload 11
   // 342f: arraylength
   // 3430: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 3433: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 3436: dup
   // 3437: ldc_w "format(...)"
   // 343a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 343d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "parts: without the cover a long title has the cover's room as well (overflow \u0001 px -> \u0001 px, 78 less)" ]
   // 3442: fload 8
   // 3444: fload 9
   // 3446: fsub
   // 3447: ldc_w 78.0
   // 344a: fsub
   // 344b: invokestatic java/lang/Math.abs (F)F
   // 344e: fconst_2
   // 344f: fcmpg
   // 3450: ifge 3457
   // 3453: bipush 1
   // 3454: goto 3458
   // 3457: bipush 0
   // 3458: aconst_null
   // 3459: bipush 4
   // 345a: aconst_null
   // 345b: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 345e: aload 0
   // 345f: ldc_w "%.0f"
   // 3462: astore 10
   // 3464: bipush 1
   // 3465: anewarray 4
   // 3468: astore 11
   // 346a: aload 11
   // 346c: bipush 0
   // 346d: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3470: bipush 0
   // 3471: aconst_null
   // 3472: bipush 0
   // 3473: bipush 0
   // 3474: bipush 0
   // 3475: bipush 0
   // 3476: bipush 0
   // 3477: bipush 0
   // 3478: aconst_null
   // 3479: bipush 0
   // 347a: bipush 0
   // 347b: aconst_null
   // 347c: bipush 0
   // 347d: bipush 0
   // 347e: bipush 0
   // 347f: bipush 0
   // 3480: bipush 0
   // 3481: lconst_0
   // 3482: lconst_0
   // 3483: bipush 0
   // 3484: bipush 0
   // 3485: bipush 0
   // 3486: bipush 0
   // 3487: bipush 0
   // 3488: bipush 0
   // 3489: bipush 0
   // 348a: bipush 0
   // 348b: aconst_null
   // 348c: aconst_null
   // 348d: aconst_null
   // 348e: bipush 0
   // 348f: bipush 0
   // 3490: bipush 0
   // 3491: bipush 0
   // 3492: bipush 0
   // 3493: bipush 0
   // 3494: bipush 0
   // 3495: bipush 0
   // 3496: bipush 0
   // 3497: bipush 0
   // 3498: ldc_w -2097153
   // 349b: sipush 255
   // 349e: aconst_null
   // 349f: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 34a2: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$12$capsule (Lcom/auralys/desktop/island/IslandConfig;)F
   // 34a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 34a8: aastore
   // 34a9: aload 11
   // 34ab: astore 11
   // 34ad: aload 10
   // 34af: aload 11
   // 34b1: aload 11
   // 34b3: arraylength
   // 34b4: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 34b7: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 34ba: dup
   // 34bb: ldc_w "format(...)"
   // 34be: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 34c1: ldc_w "%.0f"
   // 34c4: astore 10
   // 34c6: bipush 1
   // 34c7: anewarray 4
   // 34ca: astore 11
   // 34cc: aload 11
   // 34ce: bipush 0
   // 34cf: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 34d2: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$12$capsule (Lcom/auralys/desktop/island/IslandConfig;)F
   // 34d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 34d8: aastore
   // 34d9: aload 11
   // 34db: astore 11
   // 34dd: aload 10
   // 34df: aload 11
   // 34e1: aload 11
   // 34e3: arraylength
   // 34e4: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 34e7: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 34ea: dup
   // 34eb: ldc_w "format(...)"
   // 34ee: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 34f1: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "parts: without the artist the capsule is narrower (\u0001 dp instead of \u0001 dp)" ]
   // 34f6: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 34f9: bipush 0
   // 34fa: aconst_null
   // 34fb: bipush 0
   // 34fc: bipush 0
   // 34fd: bipush 0
   // 34fe: bipush 0
   // 34ff: bipush 0
   // 3500: bipush 0
   // 3501: aconst_null
   // 3502: bipush 0
   // 3503: bipush 0
   // 3504: aconst_null
   // 3505: bipush 0
   // 3506: bipush 0
   // 3507: bipush 0
   // 3508: bipush 0
   // 3509: bipush 0
   // 350a: lconst_0
   // 350b: lconst_0
   // 350c: bipush 0
   // 350d: bipush 0
   // 350e: bipush 0
   // 350f: bipush 0
   // 3510: bipush 0
   // 3511: bipush 0
   // 3512: bipush 0
   // 3513: bipush 0
   // 3514: aconst_null
   // 3515: aconst_null
   // 3516: aconst_null
   // 3517: bipush 0
   // 3518: bipush 0
   // 3519: bipush 0
   // 351a: bipush 0
   // 351b: bipush 0
   // 351c: bipush 0
   // 351d: bipush 0
   // 351e: bipush 0
   // 351f: bipush 0
   // 3520: bipush 0
   // 3521: ldc_w -2097153
   // 3524: sipush 255
   // 3527: aconst_null
   // 3528: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 352b: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$12$capsule (Lcom/auralys/desktop/island/IslandConfig;)F
   // 352e: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3531: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$12$capsule (Lcom/auralys/desktop/island/IslandConfig;)F
   // 3534: fcmpg
   // 3535: ifge 353c
   // 3538: bipush 1
   // 3539: goto 353d
   // 353c: bipush 0
   // 353d: aconst_null
   // 353e: bipush 4
   // 353f: aconst_null
   // 3540: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3543: aload 0
   // 3544: ldc_w "parts: the title line is only the title when the artist is off"
   // 3547: ldc_w "Langit Kertas"
   // 354a: ldc_w "Mawar Senja"
   // 354d: bipush 0
   // 354e: invokestatic com/auralys/desktop/island/IslandUiKt.islandTitleLine (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 3551: ldc_w "Langit Kertas"
   // 3554: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 3557: ifeq 3571
   // 355a: ldc_w "Langit Kertas"
   // 355d: ldc_w "Mawar Senja"
   // 3560: bipush 1
   // 3561: invokestatic com/auralys/desktop/island/IslandUiKt.islandTitleLine (Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
   // 3564: ldc_w "Langit Kertas - Mawar Senja"
   // 3567: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 356a: ifeq 3571
   // 356d: bipush 1
   // 356e: goto 3572
   // 3571: bipush 0
   // 3572: aconst_null
   // 3573: bipush 4
   // 3574: aconst_null
   // 3575: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3578: new com/auralys/desktop/island/IslandSim
   // 357b: dup
   // 357c: bipush 96
   // 357e: bipush 0
   // 357f: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3582: bipush 0
   // 3583: getstatic com/auralys/desktop/island/IslandStyle.SATU_BARIS Lcom/auralys/desktop/island/IslandStyle;
   // 3586: bipush 0
   // 3587: bipush 0
   // 3588: bipush 0
   // 3589: bipush 0
   // 358a: bipush 0
   // 358b: bipush 0
   // 358c: aconst_null
   // 358d: bipush 0
   // 358e: bipush 0
   // 358f: aconst_null
   // 3590: bipush 0
   // 3591: bipush 0
   // 3592: bipush 0
   // 3593: bipush 0
   // 3594: bipush 0
   // 3595: lconst_0
   // 3596: lconst_0
   // 3597: bipush 0
   // 3598: bipush 0
   // 3599: bipush 0
   // 359a: bipush 0
   // 359b: bipush 0
   // 359c: bipush 0
   // 359d: bipush 0
   // 359e: bipush 0
   // 359f: aconst_null
   // 35a0: aconst_null
   // 35a1: aconst_null
   // 35a2: bipush 0
   // 35a3: bipush 0
   // 35a4: bipush 0
   // 35a5: bipush 0
   // 35a6: bipush 0
   // 35a7: bipush 0
   // 35a8: bipush 0
   // 35a9: bipush 0
   // 35aa: bipush 0
   // 35ab: bipush 0
   // 35ac: ldc_w -8388611
   // 35af: sipush 255
   // 35b2: aconst_null
   // 35b3: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 35b6: bipush 0
   // 35b7: bipush 0
   // 35b8: bipush 24
   // 35ba: aconst_null
   // 35bb: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 35be: astore 10
   // 35c0: aload 10
   // 35c2: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 35c5: new com/auralys/desktop/LyricsState$Synced
   // 35c8: dup
   // 35c9: invokestatic com/auralys/desktop/island/IslandDevKt.getDemoLyricLines ()Ljava/util/List;
   // 35cc: aconst_null
   // 35cd: bipush 2
   // 35ce: aconst_null
   // 35cf: invokespecial com/auralys/desktop/LyricsState$Synced.<init> (Ljava/util/List;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 35d2: checkcast com/auralys/desktop/LyricsState
   // 35d5: invokevirtual com/auralys/desktop/island/FakeSource.setLyr (Lcom/auralys/desktop/LyricsState;)V
   // 35d8: aload 10
   // 35da: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 35dd: ldc2_w 9000
   // 35e0: invokevirtual com/auralys/desktop/island/FakeSource.seek (J)V
   // 35e3: aload 10
   // 35e5: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 35e8: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 35eb: aload 10
   // 35ed: ldc2_w 8000
   // 35f0: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 35f3: pop
   // 35f4: aload 10
   // 35f6: ldc2_w 10000
   // 35f9: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 35fc: istore 11
   // 35fe: aload 0
   // 35ff: iload 11
   // 3601: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "parts: with the lyric line off the capsule keeps the title and draws no frames for lyrics (drew \u0001 frames in 10 s)" ]
   // 3606: iload 11
   // 3608: ifne 3620
   // 360b: aload 10
   // 360d: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3610: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3613: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3616: getstatic com/auralys/desktop/island/IslandSurface.LINE Lcom/auralys/desktop/island/IslandSurface;
   // 3619: if_acmpne 3620
   // 361c: bipush 1
   // 361d: goto 3621
   // 3620: bipush 0
   // 3621: aconst_null
   // 3622: bipush 4
   // 3623: aconst_null
   // 3624: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3627: nop
   // 3628: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 362b: pop
   // 362c: bipush 0
   // 362d: istore 6
   // 362f: new kotlin/jvm/internal/Ref$IntRef
   // 3632: dup
   // 3633: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 3636: astore 7
   // 3638: new kotlin/jvm/internal/Ref$IntRef
   // 363b: dup
   // 363c: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 363f: astore 8
   // 3641: new kotlin/jvm/internal/Ref$IntRef
   // 3644: dup
   // 3645: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 3648: astore 9
   // 364a: new kotlin/jvm/internal/Ref$IntRef
   // 364d: dup
   // 364e: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
   // 3651: astore 10
   // 3653: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3656: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3659: astore 11
   // 365b: aload 7
   // 365d: aload 8
   // 365f: aload 9
   // 3661: aload 10
   // 3663: aload 11
   // 3665: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3668: aload 11
   // 366a: invokevirtual com/auralys/desktop/island/IslandSim.getAct ()Lcom/auralys/desktop/island/IslandActions;
   // 366d: invokevirtual com/auralys/desktop/island/IslandActions.getBodyTap ()Lkotlin/jvm/functions/Function0;
   // 3670: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 3675: pop
   // 3676: aload 0
   // 3677: aload 11
   // 3679: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 367c: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 367f: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3682: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "click: left click by default opens the island (\u0001) and does nothing else" ]
   // 3687: aload 11
   // 3689: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 368c: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 368f: invokevirtual com/auralys/desktop/island/IslandModel.getExpanded ()Z
   // 3692: ifeq 36a9
   // 3695: aload 7
   // 3697: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 369a: ifne 36a9
   // 369d: aload 10
   // 369f: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 36a2: ifne 36a9
   // 36a5: bipush 1
   // 36a6: goto 36aa
   // 36a9: bipush 0
   // 36aa: aconst_null
   // 36ab: bipush 4
   // 36ac: aconst_null
   // 36ad: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 36b0: aload 11
   // 36b2: invokevirtual com/auralys/desktop/island/IslandSim.getAct ()Lcom/auralys/desktop/island/IslandActions;
   // 36b5: invokevirtual com/auralys/desktop/island/IslandActions.getBodyTap ()Lkotlin/jvm/functions/Function0;
   // 36b8: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 36bd: pop
   // 36be: aload 0
   // 36bf: ldc_w "click: a second one pins it open"
   // 36c2: aload 11
   // 36c4: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 36c7: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 36ca: invokevirtual com/auralys/desktop/island/IslandModel.getPinned ()Z
   // 36cd: aconst_null
   // 36ce: bipush 4
   // 36cf: aconst_null
   // 36d0: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 36d3: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 36d6: bipush 0
   // 36d7: aconst_null
   // 36d8: bipush 0
   // 36d9: bipush 0
   // 36da: bipush 0
   // 36db: bipush 0
   // 36dc: bipush 0
   // 36dd: bipush 0
   // 36de: aconst_null
   // 36df: bipush 0
   // 36e0: bipush 0
   // 36e1: aconst_null
   // 36e2: bipush 0
   // 36e3: bipush 0
   // 36e4: bipush 0
   // 36e5: bipush 0
   // 36e6: bipush 0
   // 36e7: lconst_0
   // 36e8: lconst_0
   // 36e9: bipush 0
   // 36ea: bipush 0
   // 36eb: bipush 0
   // 36ec: bipush 0
   // 36ed: bipush 0
   // 36ee: bipush 0
   // 36ef: bipush 0
   // 36f0: bipush 0
   // 36f1: aconst_null
   // 36f2: aconst_null
   // 36f3: aconst_null
   // 36f4: bipush 0
   // 36f5: bipush 0
   // 36f6: bipush 0
   // 36f7: bipush 0
   // 36f8: bipush 0
   // 36f9: bipush 0
   // 36fa: bipush 1
   // 36fb: bipush 0
   // 36fc: bipush 0
   // 36fd: bipush 0
   // 36fe: bipush -1
   // 36ff: sipush 239
   // 3702: aconst_null
   // 3703: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3706: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3709: astore 12
   // 370b: aload 7
   // 370d: aload 8
   // 370f: aload 9
   // 3711: aload 10
   // 3713: aload 12
   // 3715: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3718: aload 12
   // 371a: invokevirtual com/auralys/desktop/island/IslandSim.getAct ()Lcom/auralys/desktop/island/IslandActions;
   // 371d: invokevirtual com/auralys/desktop/island/IslandActions.getBodyTap ()Lkotlin/jvm/functions/Function0;
   // 3720: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 3725: pop
   // 3726: aload 0
   // 3727: aload 7
   // 3729: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 372c: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "click: left click can play or pause (toggled \u0001 times, the island stays closed)" ]
   // 3731: aload 7
   // 3733: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3736: bipush 1
   // 3737: if_icmpne 374c
   // 373a: aload 12
   // 373c: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 373f: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3742: invokevirtual com/auralys/desktop/island/IslandModel.getExpanded ()Z
   // 3745: ifne 374c
   // 3748: bipush 1
   // 3749: goto 374d
   // 374c: bipush 0
   // 374d: aconst_null
   // 374e: bipush 4
   // 374f: aconst_null
   // 3750: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3753: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3756: bipush 0
   // 3757: aconst_null
   // 3758: bipush 0
   // 3759: bipush 0
   // 375a: bipush 0
   // 375b: bipush 0
   // 375c: bipush 0
   // 375d: bipush 0
   // 375e: aconst_null
   // 375f: bipush 0
   // 3760: bipush 0
   // 3761: aconst_null
   // 3762: bipush 0
   // 3763: bipush 0
   // 3764: bipush 0
   // 3765: bipush 0
   // 3766: bipush 0
   // 3767: lconst_0
   // 3768: lconst_0
   // 3769: bipush 0
   // 376a: bipush 0
   // 376b: bipush 0
   // 376c: bipush 0
   // 376d: bipush 0
   // 376e: bipush 0
   // 376f: bipush 0
   // 3770: bipush 0
   // 3771: aconst_null
   // 3772: aconst_null
   // 3773: aconst_null
   // 3774: bipush 0
   // 3775: bipush 0
   // 3776: bipush 0
   // 3777: bipush 0
   // 3778: bipush 0
   // 3779: bipush 0
   // 377a: bipush 2
   // 377b: bipush 0
   // 377c: bipush 0
   // 377d: bipush 0
   // 377e: bipush -1
   // 377f: sipush 239
   // 3782: aconst_null
   // 3783: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3786: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3789: astore 13
   // 378b: aload 7
   // 378d: aload 8
   // 378f: aload 9
   // 3791: aload 10
   // 3793: aload 13
   // 3795: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3798: aload 13
   // 379a: invokevirtual com/auralys/desktop/island/IslandSim.getAct ()Lcom/auralys/desktop/island/IslandActions;
   // 379d: invokevirtual com/auralys/desktop/island/IslandActions.getBodyTap ()Lkotlin/jvm/functions/Function0;
   // 37a0: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 37a5: pop
   // 37a6: aload 0
   // 37a7: aload 10
   // 37a9: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 37ac: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "click: left click can open the app (\u0001)" ]
   // 37b1: aload 10
   // 37b3: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 37b6: bipush 1
   // 37b7: if_icmpne 37c6
   // 37ba: aload 7
   // 37bc: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 37bf: ifne 37c6
   // 37c2: bipush 1
   // 37c3: goto 37c7
   // 37c6: bipush 0
   // 37c7: aconst_null
   // 37c8: bipush 4
   // 37c9: aconst_null
   // 37ca: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 37cd: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 37d0: bipush 0
   // 37d1: aconst_null
   // 37d2: bipush 0
   // 37d3: bipush 0
   // 37d4: bipush 0
   // 37d5: bipush 0
   // 37d6: bipush 0
   // 37d7: bipush 0
   // 37d8: aconst_null
   // 37d9: bipush 0
   // 37da: bipush 0
   // 37db: aconst_null
   // 37dc: bipush 0
   // 37dd: bipush 0
   // 37de: bipush 0
   // 37df: bipush 0
   // 37e0: bipush 0
   // 37e1: lconst_0
   // 37e2: lconst_0
   // 37e3: bipush 0
   // 37e4: bipush 0
   // 37e5: bipush 0
   // 37e6: bipush 0
   // 37e7: bipush 0
   // 37e8: bipush 0
   // 37e9: bipush 0
   // 37ea: bipush 0
   // 37eb: aconst_null
   // 37ec: aconst_null
   // 37ed: aconst_null
   // 37ee: bipush 0
   // 37ef: bipush 0
   // 37f0: bipush 0
   // 37f1: bipush 0
   // 37f2: bipush 0
   // 37f3: bipush 0
   // 37f4: bipush 1
   // 37f5: bipush 0
   // 37f6: bipush 0
   // 37f7: bipush 0
   // 37f8: bipush -5
   // 37fa: sipush 239
   // 37fd: aconst_null
   // 37fe: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3801: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3804: astore 14
   // 3806: aload 7
   // 3808: aload 8
   // 380a: aload 9
   // 380c: aload 10
   // 380e: aload 14
   // 3810: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3813: aload 14
   // 3815: invokevirtual com/auralys/desktop/island/IslandSim.getAct ()Lcom/auralys/desktop/island/IslandActions;
   // 3818: invokevirtual com/auralys/desktop/island/IslandActions.getBodyTap ()Lkotlin/jvm/functions/Function0;
   // 381b: invokeinterface kotlin/jvm/functions/Function0.invoke ()Ljava/lang/Object; 1
   // 3820: pop
   // 3821: aload 0
   // 3822: aload 7
   // 3824: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3827: aload 14
   // 3829: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 382c: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 382f: invokevirtual com/auralys/desktop/island/IslandModel.getExpanded ()Z
   // 3832: invokedynamic makeConcatWithConstants (IZ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "click: when opening takes a click, that click stays what opens it (\u0001 toggles, expanded \u0001)" ]
   // 3837: aload 7
   // 3839: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 383c: ifne 3851
   // 383f: aload 14
   // 3841: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3844: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3847: invokevirtual com/auralys/desktop/island/IslandModel.getExpanded ()Z
   // 384a: ifeq 3851
   // 384d: bipush 1
   // 384e: goto 3852
   // 3851: bipush 0
   // 3852: aconst_null
   // 3853: bipush 4
   // 3854: aconst_null
   // 3855: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3858: bipush 3
   // 3859: anewarray 315
   // 385c: astore 15
   // 385e: aload 15
   // 3860: bipush 0
   // 3861: bipush 0
   // 3862: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 3865: ldc_w "play or pause"
   // 3868: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 386b: aastore
   // 386c: aload 15
   // 386e: bipush 1
   // 386f: bipush 1
   // 3870: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 3873: ldc_w "the next song"
   // 3876: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 3879: aastore
   // 387a: aload 15
   // 387c: bipush 2
   // 387d: bipush 2
   // 387e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
   // 3881: ldc_w "nothing"
   // 3884: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 3887: aastore
   // 3888: aload 15
   // 388a: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 388d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 3892: astore 16
   // 3894: aload 16
   // 3896: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 389b: ifeq 398e
   // 389e: aload 16
   // 38a0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 38a5: checkcast kotlin/Pair
   // 38a8: astore 15
   // 38aa: aload 15
   // 38ac: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 38af: checkcast java/lang/Number
   // 38b2: invokevirtual java/lang/Number.intValue ()I
   // 38b5: istore 17
   // 38b7: aload 15
   // 38b9: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 38bc: checkcast java/lang/String
   // 38bf: astore 18
   // 38c1: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 38c4: bipush 0
   // 38c5: aconst_null
   // 38c6: bipush 0
   // 38c7: bipush 0
   // 38c8: bipush 0
   // 38c9: bipush 0
   // 38ca: bipush 0
   // 38cb: bipush 0
   // 38cc: aconst_null
   // 38cd: bipush 0
   // 38ce: bipush 0
   // 38cf: aconst_null
   // 38d0: bipush 0
   // 38d1: bipush 0
   // 38d2: bipush 0
   // 38d3: bipush 0
   // 38d4: bipush 0
   // 38d5: lconst_0
   // 38d6: lconst_0
   // 38d7: bipush 0
   // 38d8: bipush 0
   // 38d9: bipush 0
   // 38da: bipush 0
   // 38db: bipush 0
   // 38dc: bipush 0
   // 38dd: bipush 0
   // 38de: bipush 0
   // 38df: aconst_null
   // 38e0: aconst_null
   // 38e1: aconst_null
   // 38e2: bipush 0
   // 38e3: bipush 0
   // 38e4: bipush 0
   // 38e5: bipush 0
   // 38e6: bipush 0
   // 38e7: bipush 0
   // 38e8: bipush 0
   // 38e9: iload 17
   // 38eb: bipush 0
   // 38ec: bipush 0
   // 38ed: bipush -1
   // 38ee: sipush 223
   // 38f1: aconst_null
   // 38f2: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 38f5: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 38f8: astore 19
   // 38fa: aload 7
   // 38fc: aload 8
   // 38fe: aload 9
   // 3900: aload 10
   // 3902: aload 19
   // 3904: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3907: aload 19
   // 3909: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 390c: invokevirtual com/auralys/desktop/island/IslandCore.middleDown ()V
   // 390f: iload 17
   // 3911: tableswitch 73 0 1 23 48
   // 3928: aload 7
   // 392a: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 392d: bipush 1
   // 392e: if_icmpne 393d
   // 3931: aload 8
   // 3933: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3936: ifne 393d
   // 3939: bipush 1
   // 393a: goto 396f
   // 393d: bipush 0
   // 393e: goto 396f
   // 3941: aload 8
   // 3943: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3946: bipush 1
   // 3947: if_icmpne 3956
   // 394a: aload 7
   // 394c: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 394f: ifne 3956
   // 3952: bipush 1
   // 3953: goto 396f
   // 3956: bipush 0
   // 3957: goto 396f
   // 395a: aload 7
   // 395c: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 395f: ifne 396e
   // 3962: aload 8
   // 3964: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3967: ifne 396e
   // 396a: bipush 1
   // 396b: goto 396f
   // 396e: bipush 0
   // 396f: istore 20
   // 3971: aload 0
   // 3972: aload 18
   // 3974: aload 7
   // 3976: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3979: aload 8
   // 397b: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 397e: invokedynamic makeConcatWithConstants (Ljava/lang/String;II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "click: the middle button can be \u0001 (toggles \u0001, next \u0001)" ]
   // 3983: iload 20
   // 3985: aconst_null
   // 3986: bipush 4
   // 3987: aconst_null
   // 3988: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 398b: goto 3894
   // 398e: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3991: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3994: astore 16
   // 3996: aload 7
   // 3998: aload 8
   // 399a: aload 9
   // 399c: aload 10
   // 399e: aload 16
   // 39a0: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 39a3: aload 16
   // 39a5: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 39a8: bipush 1
   // 39a9: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 39ac: aload 0
   // 39ad: ldc_w "%.2f"
   // 39b0: astore 15
   // 39b2: bipush 1
   // 39b3: anewarray 4
   // 39b6: astore 17
   // 39b8: aload 17
   // 39ba: bipush 0
   // 39bb: aload 16
   // 39bd: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 39c0: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 39c3: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 39c6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 39c9: aastore
   // 39ca: aload 17
   // 39cc: astore 17
   // 39ce: aload 15
   // 39d0: aload 17
   // 39d2: aload 17
   // 39d4: arraylength
   // 39d5: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 39d8: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 39db: dup
   // 39dc: ldc_w "format(...)"
   // 39df: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 39e2: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "wheel: the default raises the volume (\u0001) and changes no song" ]
   // 39e7: aload 16
   // 39e9: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 39ec: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 39ef: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 39f2: ldc_w 0.75
   // 39f5: fsub
   // 39f6: invokestatic java/lang/Math.abs (F)F
   // 39f9: ldc_w 0.001
   // 39fc: fcmpg
   // 39fd: ifge 3a14
   // 3a00: aload 8
   // 3a02: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3a05: ifne 3a14
   // 3a08: aload 9
   // 3a0a: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3a0d: ifne 3a14
   // 3a10: bipush 1
   // 3a11: goto 3a15
   // 3a14: bipush 0
   // 3a15: aconst_null
   // 3a16: bipush 4
   // 3a17: aconst_null
   // 3a18: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3a1b: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3a1e: bipush 0
   // 3a1f: aconst_null
   // 3a20: bipush 0
   // 3a21: bipush 0
   // 3a22: bipush 0
   // 3a23: bipush 0
   // 3a24: bipush 0
   // 3a25: bipush 0
   // 3a26: aconst_null
   // 3a27: bipush 0
   // 3a28: bipush 0
   // 3a29: aconst_null
   // 3a2a: bipush 0
   // 3a2b: bipush 0
   // 3a2c: bipush 0
   // 3a2d: bipush 0
   // 3a2e: bipush 0
   // 3a2f: lconst_0
   // 3a30: lconst_0
   // 3a31: bipush 0
   // 3a32: bipush 0
   // 3a33: bipush 0
   // 3a34: bipush 0
   // 3a35: bipush 0
   // 3a36: bipush 0
   // 3a37: bipush 0
   // 3a38: bipush 0
   // 3a39: aconst_null
   // 3a3a: aconst_null
   // 3a3b: aconst_null
   // 3a3c: bipush 0
   // 3a3d: bipush 0
   // 3a3e: bipush 0
   // 3a3f: bipush 0
   // 3a40: bipush 0
   // 3a41: bipush 0
   // 3a42: bipush 0
   // 3a43: bipush 0
   // 3a44: bipush 1
   // 3a45: bipush 0
   // 3a46: bipush -1
   // 3a47: sipush 191
   // 3a4a: aconst_null
   // 3a4b: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3a4e: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3a51: astore 15
   // 3a53: aload 7
   // 3a55: aload 8
   // 3a57: aload 9
   // 3a59: aload 10
   // 3a5b: aload 15
   // 3a5d: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3a60: aload 15
   // 3a62: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3a65: bipush -1
   // 3a66: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 3a69: aload 15
   // 3a6b: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3a6e: bipush -1
   // 3a6f: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 3a72: aload 8
   // 3a74: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3a77: istore 17
   // 3a79: aload 15
   // 3a7b: ldc2_w 600
   // 3a7e: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3a81: pop
   // 3a82: aload 15
   // 3a84: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3a87: bipush 1
   // 3a88: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 3a8b: aload 0
   // 3a8c: iload 17
   // 3a8e: aload 9
   // 3a90: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3a93: invokedynamic makeConcatWithConstants (II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "wheel: it can change songs: down = next, up = previous, and two turns in a flick count once (next \u0001 after the flick, then previous \u0001)" ]
   // 3a98: iload 17
   // 3a9a: bipush 1
   // 3a9b: if_icmpne 3ac4
   // 3a9e: aload 9
   // 3aa0: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3aa3: bipush 1
   // 3aa4: if_icmpne 3ac4
   // 3aa7: aload 15
   // 3aa9: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3aac: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 3aaf: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 3ab2: ldc_w 0.7
   // 3ab5: fsub
   // 3ab6: invokestatic java/lang/Math.abs (F)F
   // 3ab9: ldc_w 0.001
   // 3abc: fcmpg
   // 3abd: ifge 3ac4
   // 3ac0: bipush 1
   // 3ac1: goto 3ac5
   // 3ac4: bipush 0
   // 3ac5: aconst_null
   // 3ac6: bipush 4
   // 3ac7: aconst_null
   // 3ac8: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3acb: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3ace: bipush 0
   // 3acf: aconst_null
   // 3ad0: bipush 0
   // 3ad1: bipush 0
   // 3ad2: bipush 0
   // 3ad3: bipush 0
   // 3ad4: bipush 0
   // 3ad5: bipush 0
   // 3ad6: aconst_null
   // 3ad7: bipush 0
   // 3ad8: bipush 0
   // 3ad9: aconst_null
   // 3ada: bipush 0
   // 3adb: bipush 0
   // 3adc: bipush 0
   // 3add: bipush 0
   // 3ade: bipush 0
   // 3adf: lconst_0
   // 3ae0: lconst_0
   // 3ae1: bipush 0
   // 3ae2: bipush 0
   // 3ae3: bipush 0
   // 3ae4: bipush 0
   // 3ae5: bipush 0
   // 3ae6: bipush 0
   // 3ae7: bipush 0
   // 3ae8: bipush 0
   // 3ae9: aconst_null
   // 3aea: aconst_null
   // 3aeb: aconst_null
   // 3aec: bipush 0
   // 3aed: bipush 0
   // 3aee: bipush 0
   // 3aef: bipush 0
   // 3af0: bipush 0
   // 3af1: bipush 0
   // 3af2: bipush 0
   // 3af3: bipush 0
   // 3af4: bipush 2
   // 3af5: bipush 0
   // 3af6: bipush -1
   // 3af7: sipush 191
   // 3afa: aconst_null
   // 3afb: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3afe: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$sim (Lcom/auralys/desktop/island/IslandConfig;)Lcom/auralys/desktop/island/IslandSim;
   // 3b01: astore 18
   // 3b03: aload 7
   // 3b05: aload 8
   // 3b07: aload 9
   // 3b09: aload 10
   // 3b0b: aload 18
   // 3b0d: invokestatic com/auralys/desktop/island/IslandLookTestsKt.lookChecks$lambda$13$wire (Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lcom/auralys/desktop/island/IslandSim;)V
   // 3b10: aload 18
   // 3b12: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3b15: bipush 1
   // 3b16: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 3b19: aload 18
   // 3b1b: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3b1e: bipush -1
   // 3b1f: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 3b22: aload 0
   // 3b23: ldc_w "%.2f"
   // 3b26: astore 19
   // 3b28: bipush 1
   // 3b29: anewarray 4
   // 3b2c: astore 20
   // 3b2e: aload 20
   // 3b30: bipush 0
   // 3b31: aload 18
   // 3b33: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3b36: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 3b39: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 3b3c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 3b3f: aastore
   // 3b40: aload 20
   // 3b42: astore 20
   // 3b44: aload 19
   // 3b46: aload 20
   // 3b48: aload 20
   // 3b4a: arraylength
   // 3b4b: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 3b4e: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 3b51: dup
   // 3b52: ldc_w "format(...)"
   // 3b55: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 3b58: aload 8
   // 3b5a: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3b5d: aload 9
   // 3b5f: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3b62: invokedynamic makeConcatWithConstants (Ljava/lang/String;II)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "wheel: it can do nothing (volume \u0001, next \u0001, previous \u0001)" ]
   // 3b67: aload 18
   // 3b69: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3b6c: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 3b6f: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 3b72: ldc_w 0.7
   // 3b75: fsub
   // 3b76: invokestatic java/lang/Math.abs (F)F
   // 3b79: ldc_w 0.001
   // 3b7c: fcmpg
   // 3b7d: ifge 3ba5
   // 3b80: aload 8
   // 3b82: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3b85: ifne 3ba5
   // 3b88: aload 9
   // 3b8a: getfield kotlin/jvm/internal/Ref$IntRef.element I
   // 3b8d: ifne 3ba5
   // 3b90: aload 18
   // 3b92: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3b95: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3b98: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3b9b: getstatic com/auralys/desktop/island/IslandSurface.VOLUME Lcom/auralys/desktop/island/IslandSurface;
   // 3b9e: if_acmpeq 3ba5
   // 3ba1: bipush 1
   // 3ba2: goto 3ba6
   // 3ba5: bipush 0
   // 3ba6: aconst_null
   // 3ba7: bipush 4
   // 3ba8: aconst_null
   // 3ba9: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3bac: nop
   // 3bad: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 3bb0: pop
   // 3bb1: bipush 0
   // 3bb2: istore 6
   // 3bb4: new com/auralys/desktop/island/IslandSim
   // 3bb7: dup
   // 3bb8: bipush 96
   // 3bba: bipush 0
   // 3bbb: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3bbe: bipush 0
   // 3bbf: bipush 0
   // 3bc0: bipush 24
   // 3bc2: aconst_null
   // 3bc3: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3bc6: astore 7
   // 3bc8: aload 7
   // 3bca: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3bcd: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3bd0: new com/auralys/desktop/island/IslandSim
   // 3bd3: dup
   // 3bd4: bipush 96
   // 3bd6: bipush 0
   // 3bd7: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3bda: bipush 0
   // 3bdb: aconst_null
   // 3bdc: bipush 0
   // 3bdd: bipush 0
   // 3bde: bipush 0
   // 3bdf: bipush 0
   // 3be0: bipush 0
   // 3be1: bipush 0
   // 3be2: aconst_null
   // 3be3: bipush 0
   // 3be4: bipush 0
   // 3be5: aconst_null
   // 3be6: bipush 0
   // 3be7: bipush 0
   // 3be8: bipush 0
   // 3be9: bipush 0
   // 3bea: bipush 0
   // 3beb: lconst_0
   // 3bec: lconst_0
   // 3bed: bipush 0
   // 3bee: bipush 0
   // 3bef: bipush 0
   // 3bf0: bipush 0
   // 3bf1: bipush 0
   // 3bf2: bipush 0
   // 3bf3: bipush 0
   // 3bf4: bipush 0
   // 3bf5: aconst_null
   // 3bf6: aconst_null
   // 3bf7: aconst_null
   // 3bf8: bipush 0
   // 3bf9: bipush 0
   // 3bfa: bipush 0
   // 3bfb: bipush 0
   // 3bfc: bipush 0
   // 3bfd: bipush 0
   // 3bfe: bipush 0
   // 3bff: bipush 0
   // 3c00: bipush 0
   // 3c01: bipush 0
   // 3c02: ldc_w 2147483647
   // 3c05: sipush 255
   // 3c08: aconst_null
   // 3c09: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3c0c: bipush 0
   // 3c0d: bipush 0
   // 3c0e: bipush 24
   // 3c10: aconst_null
   // 3c11: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3c14: astore 8
   // 3c16: aload 8
   // 3c18: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3c1b: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3c1e: aload 0
   // 3c1f: aload 7
   // 3c21: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3c24: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3c27: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3c2a: aload 8
   // 3c2c: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3c2f: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3c32: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3c35: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandSurface;Lcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "toasts: the song toast can be switched off (\u0001 against \u0001)" ]
   // 3c3a: aload 7
   // 3c3c: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3c3f: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3c42: invokevirtual com/auralys/desktop/island/IslandModel.getToastActive ()Z
   // 3c45: ifeq 3c6b
   // 3c48: aload 8
   // 3c4a: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3c4d: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3c50: invokevirtual com/auralys/desktop/island/IslandModel.getToastActive ()Z
   // 3c53: ifne 3c6b
   // 3c56: aload 8
   // 3c58: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3c5b: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3c5e: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3c61: getstatic com/auralys/desktop/island/IslandSurface.COMPACT Lcom/auralys/desktop/island/IslandSurface;
   // 3c64: if_acmpne 3c6b
   // 3c67: bipush 1
   // 3c68: goto 3c6c
   // 3c6b: bipush 0
   // 3c6c: aconst_null
   // 3c6d: bipush 4
   // 3c6e: aconst_null
   // 3c6f: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3c72: bipush 3
   // 3c73: anewarray 315
   // 3c76: astore 9
   // 3c78: aload 9
   // 3c7a: bipush 0
   // 3c7b: getstatic com/auralys/desktop/island/IslandToastKind.DOWNLOAD Lcom/auralys/desktop/island/IslandToastKind;
   // 3c7e: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3c81: bipush 0
   // 3c82: aconst_null
   // 3c83: bipush 0
   // 3c84: bipush 0
   // 3c85: bipush 0
   // 3c86: bipush 0
   // 3c87: bipush 0
   // 3c88: bipush 0
   // 3c89: aconst_null
   // 3c8a: bipush 0
   // 3c8b: bipush 0
   // 3c8c: aconst_null
   // 3c8d: bipush 0
   // 3c8e: bipush 0
   // 3c8f: bipush 0
   // 3c90: bipush 0
   // 3c91: bipush 0
   // 3c92: lconst_0
   // 3c93: lconst_0
   // 3c94: bipush 0
   // 3c95: bipush 0
   // 3c96: bipush 0
   // 3c97: bipush 0
   // 3c98: bipush 0
   // 3c99: bipush 0
   // 3c9a: bipush 0
   // 3c9b: bipush 0
   // 3c9c: aconst_null
   // 3c9d: aconst_null
   // 3c9e: aconst_null
   // 3c9f: bipush 0
   // 3ca0: bipush 0
   // 3ca1: bipush 0
   // 3ca2: bipush 0
   // 3ca3: bipush 0
   // 3ca4: bipush 0
   // 3ca5: bipush 0
   // 3ca6: bipush 0
   // 3ca7: bipush 0
   // 3ca8: bipush 0
   // 3ca9: bipush -1
   // 3caa: sipush 251
   // 3cad: aconst_null
   // 3cae: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3cb1: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 3cb4: aastore
   // 3cb5: aload 9
   // 3cb7: bipush 1
   // 3cb8: getstatic com/auralys/desktop/island/IslandToastKind.SYNC Lcom/auralys/desktop/island/IslandToastKind;
   // 3cbb: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3cbe: bipush 0
   // 3cbf: aconst_null
   // 3cc0: bipush 0
   // 3cc1: bipush 0
   // 3cc2: bipush 0
   // 3cc3: bipush 0
   // 3cc4: bipush 0
   // 3cc5: bipush 0
   // 3cc6: aconst_null
   // 3cc7: bipush 0
   // 3cc8: bipush 0
   // 3cc9: aconst_null
   // 3cca: bipush 0
   // 3ccb: bipush 0
   // 3ccc: bipush 0
   // 3ccd: bipush 0
   // 3cce: bipush 0
   // 3ccf: lconst_0
   // 3cd0: lconst_0
   // 3cd1: bipush 0
   // 3cd2: bipush 0
   // 3cd3: bipush 0
   // 3cd4: bipush 0
   // 3cd5: bipush 0
   // 3cd6: bipush 0
   // 3cd7: bipush 0
   // 3cd8: bipush 0
   // 3cd9: aconst_null
   // 3cda: aconst_null
   // 3cdb: aconst_null
   // 3cdc: bipush 0
   // 3cdd: bipush 0
   // 3cde: bipush 0
   // 3cdf: bipush 0
   // 3ce0: bipush 0
   // 3ce1: bipush 0
   // 3ce2: bipush 0
   // 3ce3: bipush 0
   // 3ce4: bipush 0
   // 3ce5: bipush 0
   // 3ce6: bipush -1
   // 3ce7: sipush 253
   // 3cea: aconst_null
   // 3ceb: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3cee: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 3cf1: aastore
   // 3cf2: aload 9
   // 3cf4: bipush 2
   // 3cf5: getstatic com/auralys/desktop/island/IslandToastKind.SLEEP Lcom/auralys/desktop/island/IslandToastKind;
   // 3cf8: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3cfb: bipush 0
   // 3cfc: aconst_null
   // 3cfd: bipush 0
   // 3cfe: bipush 0
   // 3cff: bipush 0
   // 3d00: bipush 0
   // 3d01: bipush 0
   // 3d02: bipush 0
   // 3d03: aconst_null
   // 3d04: bipush 0
   // 3d05: bipush 0
   // 3d06: aconst_null
   // 3d07: bipush 0
   // 3d08: bipush 0
   // 3d09: bipush 0
   // 3d0a: bipush 0
   // 3d0b: bipush 0
   // 3d0c: lconst_0
   // 3d0d: lconst_0
   // 3d0e: bipush 0
   // 3d0f: bipush 0
   // 3d10: bipush 0
   // 3d11: bipush 0
   // 3d12: bipush 0
   // 3d13: bipush 0
   // 3d14: bipush 0
   // 3d15: bipush 0
   // 3d16: aconst_null
   // 3d17: aconst_null
   // 3d18: aconst_null
   // 3d19: bipush 0
   // 3d1a: bipush 0
   // 3d1b: bipush 0
   // 3d1c: bipush 0
   // 3d1d: bipush 0
   // 3d1e: bipush 0
   // 3d1f: bipush 0
   // 3d20: bipush 0
   // 3d21: bipush 0
   // 3d22: bipush 0
   // 3d23: bipush -1
   // 3d24: sipush 247
   // 3d27: aconst_null
   // 3d28: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3d2b: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 3d2e: aastore
   // 3d2f: aload 9
   // 3d31: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
   // 3d34: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 3d39: astore 10
   // 3d3b: aload 10
   // 3d3d: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 3d42: ifeq 3e10
   // 3d45: aload 10
   // 3d47: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 3d4c: checkcast kotlin/Pair
   // 3d4f: astore 9
   // 3d51: aload 9
   // 3d53: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
   // 3d56: checkcast com/auralys/desktop/island/IslandToastKind
   // 3d59: astore 11
   // 3d5b: aload 9
   // 3d5d: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
   // 3d60: checkcast com/auralys/desktop/island/IslandConfig
   // 3d63: astore 12
   // 3d65: new com/auralys/desktop/island/IslandSim
   // 3d68: dup
   // 3d69: bipush 96
   // 3d6b: bipush 0
   // 3d6c: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3d6f: bipush 0
   // 3d70: bipush 0
   // 3d71: bipush 24
   // 3d73: aconst_null
   // 3d74: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3d77: astore 13
   // 3d79: aload 13
   // 3d7b: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3d7e: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3d81: aload 13
   // 3d83: ldc2_w 5600
   // 3d86: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3d89: pop
   // 3d8a: aload 13
   // 3d8c: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3d8f: aload 11
   // 3d91: ldc_w "x"
   // 3d94: invokevirtual com/auralys/desktop/island/IslandCore.showToast (Lcom/auralys/desktop/island/IslandToastKind;Ljava/lang/String;)V
   // 3d97: new com/auralys/desktop/island/IslandSim
   // 3d9a: dup
   // 3d9b: bipush 96
   // 3d9d: bipush 0
   // 3d9e: aload 12
   // 3da0: bipush 0
   // 3da1: bipush 0
   // 3da2: bipush 24
   // 3da4: aconst_null
   // 3da5: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3da8: astore 14
   // 3daa: aload 14
   // 3dac: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3daf: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3db2: aload 14
   // 3db4: ldc2_w 5600
   // 3db7: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3dba: pop
   // 3dbb: aload 14
   // 3dbd: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3dc0: aload 11
   // 3dc2: ldc_w "x"
   // 3dc5: invokevirtual com/auralys/desktop/island/IslandCore.showToast (Lcom/auralys/desktop/island/IslandToastKind;Ljava/lang/String;)V
   // 3dc8: aload 0
   // 3dc9: aload 11
   // 3dcb: aload 13
   // 3dcd: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3dd0: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3dd3: invokevirtual com/auralys/desktop/island/IslandModel.getToastActive ()Z
   // 3dd6: aload 14
   // 3dd8: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3ddb: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3dde: invokevirtual com/auralys/desktop/island/IslandModel.getToastActive ()Z
   // 3de1: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandToastKind;ZZ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "toasts: the \u0001 toast follows its switch (on: \u0001, off: \u0001)" ]
   // 3de6: aload 13
   // 3de8: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3deb: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3dee: invokevirtual com/auralys/desktop/island/IslandModel.getToastActive ()Z
   // 3df1: ifeq 3e06
   // 3df4: aload 14
   // 3df6: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3df9: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3dfc: invokevirtual com/auralys/desktop/island/IslandModel.getToastActive ()Z
   // 3dff: ifne 3e06
   // 3e02: bipush 1
   // 3e03: goto 3e07
   // 3e06: bipush 0
   // 3e07: aconst_null
   // 3e08: bipush 4
   // 3e09: aconst_null
   // 3e0a: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3e0d: goto 3d3b
   // 3e10: new com/auralys/desktop/island/IslandSim
   // 3e13: dup
   // 3e14: bipush 96
   // 3e16: bipush 0
   // 3e17: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3e1a: bipush 0
   // 3e1b: aconst_null
   // 3e1c: bipush 0
   // 3e1d: bipush 0
   // 3e1e: bipush 0
   // 3e1f: bipush 0
   // 3e20: bipush 0
   // 3e21: bipush 0
   // 3e22: aconst_null
   // 3e23: bipush 0
   // 3e24: bipush 0
   // 3e25: aconst_null
   // 3e26: bipush 0
   // 3e27: bipush 0
   // 3e28: bipush 0
   // 3e29: bipush 0
   // 3e2a: bipush 0
   // 3e2b: lconst_0
   // 3e2c: lconst_0
   // 3e2d: bipush 0
   // 3e2e: bipush 0
   // 3e2f: bipush 0
   // 3e30: bipush 0
   // 3e31: bipush 0
   // 3e32: bipush 0
   // 3e33: bipush 0
   // 3e34: bipush 0
   // 3e35: aconst_null
   // 3e36: aconst_null
   // 3e37: aconst_null
   // 3e38: bipush 0
   // 3e39: bipush 0
   // 3e3a: bipush 0
   // 3e3b: bipush 0
   // 3e3c: bipush 0
   // 3e3d: bipush 0
   // 3e3e: bipush 0
   // 3e3f: bipush 0
   // 3e40: bipush 0
   // 3e41: bipush 0
   // 3e42: bipush -1
   // 3e43: sipush 254
   // 3e46: aconst_null
   // 3e47: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3e4a: bipush 0
   // 3e4b: bipush 0
   // 3e4c: bipush 24
   // 3e4e: aconst_null
   // 3e4f: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3e52: astore 10
   // 3e54: aload 10
   // 3e56: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3e59: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3e5c: aload 10
   // 3e5e: ldc2_w 5600
   // 3e61: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3e64: pop
   // 3e65: aload 10
   // 3e67: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3e6a: bipush 1
   // 3e6b: invokevirtual com/auralys/desktop/island/IslandCore.wheel (I)V
   // 3e6e: aload 0
   // 3e6f: ldc_w "%.2f"
   // 3e72: astore 9
   // 3e74: bipush 1
   // 3e75: anewarray 4
   // 3e78: astore 11
   // 3e7a: aload 11
   // 3e7c: bipush 0
   // 3e7d: aload 10
   // 3e7f: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3e82: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 3e85: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 3e88: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
   // 3e8b: aastore
   // 3e8c: aload 11
   // 3e8e: astore 11
   // 3e90: aload 9
   // 3e92: aload 11
   // 3e94: aload 11
   // 3e96: arraylength
   // 3e97: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
   // 3e9a: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
   // 3e9d: dup
   // 3e9e: ldc_w "format(...)"
   // 3ea1: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
   // 3ea4: aload 10
   // 3ea6: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3ea9: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3eac: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3eaf: invokedynamic makeConcatWithConstants (Ljava/lang/String;Lcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "toasts: the volume toast can be switched off but the wheel still changes the volume (\u0001, \u0001)" ]
   // 3eb4: aload 10
   // 3eb6: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3eb9: invokevirtual com/auralys/desktop/island/IslandCore.getUi ()Lcom/auralys/desktop/island/IslandUiState;
   // 3ebc: invokevirtual com/auralys/desktop/island/IslandUiState.getVolume ()F
   // 3ebf: ldc_w 0.75
   // 3ec2: fsub
   // 3ec3: invokestatic java/lang/Math.abs (F)F
   // 3ec6: ldc_w 0.001
   // 3ec9: fcmpg
   // 3eca: ifge 3ee2
   // 3ecd: aload 10
   // 3ecf: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3ed2: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3ed5: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3ed8: getstatic com/auralys/desktop/island/IslandSurface.VOLUME Lcom/auralys/desktop/island/IslandSurface;
   // 3edb: if_acmpeq 3ee2
   // 3ede: bipush 1
   // 3edf: goto 3ee3
   // 3ee2: bipush 0
   // 3ee3: aconst_null
   // 3ee4: bipush 4
   // 3ee5: aconst_null
   // 3ee6: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3ee9: new com/auralys/desktop/island/IslandSim
   // 3eec: dup
   // 3eed: bipush 96
   // 3eef: bipush 0
   // 3ef0: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3ef3: bipush 0
   // 3ef4: aconst_null
   // 3ef5: bipush 0
   // 3ef6: bipush 0
   // 3ef7: bipush 0
   // 3ef8: bipush 0
   // 3ef9: bipush 0
   // 3efa: bipush 0
   // 3efb: aconst_null
   // 3efc: bipush 0
   // 3efd: bipush 0
   // 3efe: aconst_null
   // 3eff: bipush 0
   // 3f00: bipush 0
   // 3f01: bipush 0
   // 3f02: bipush 0
   // 3f03: bipush 0
   // 3f04: lconst_0
   // 3f05: lconst_0
   // 3f06: bipush 10
   // 3f08: bipush 0
   // 3f09: bipush 0
   // 3f0a: bipush 0
   // 3f0b: bipush 0
   // 3f0c: bipush 0
   // 3f0d: bipush 0
   // 3f0e: bipush 0
   // 3f0f: aconst_null
   // 3f10: aconst_null
   // 3f11: aconst_null
   // 3f12: bipush 0
   // 3f13: bipush 0
   // 3f14: bipush 0
   // 3f15: bipush 0
   // 3f16: bipush 0
   // 3f17: bipush 0
   // 3f18: bipush 0
   // 3f19: bipush 0
   // 3f1a: bipush 0
   // 3f1b: bipush 0
   // 3f1c: ldc_w -524289
   // 3f1f: sipush 255
   // 3f22: aconst_null
   // 3f23: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 3f26: bipush 0
   // 3f27: bipush 0
   // 3f28: bipush 24
   // 3f2a: aconst_null
   // 3f2b: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 3f2e: astore 9
   // 3f30: aload 9
   // 3f32: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3f35: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3f38: aload 9
   // 3f3a: ldc2_w 5600
   // 3f3d: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3f40: pop
   // 3f41: aload 9
   // 3f43: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 3f46: bipush 0
   // 3f47: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 3f4a: aload 9
   // 3f4c: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3f4f: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3f52: aload 9
   // 3f54: ldc2_w 9000
   // 3f57: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3f5a: pop
   // 3f5b: aload 9
   // 3f5d: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3f60: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3f63: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3f66: astore 11
   // 3f68: aload 9
   // 3f6a: ldc2_w 2500
   // 3f6d: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3f70: pop
   // 3f71: aload 9
   // 3f73: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3f76: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3f79: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3f7c: astore 12
   // 3f7e: aload 9
   // 3f80: invokevirtual com/auralys/desktop/island/IslandSim.getSink ()Lcom/auralys/desktop/island/FakeSink;
   // 3f83: invokevirtual com/auralys/desktop/island/FakeSink.getHidden ()I
   // 3f86: istore 13
   // 3f88: aload 9
   // 3f8a: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 3f8d: bipush 1
   // 3f8e: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 3f91: aload 9
   // 3f93: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3f96: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 3f99: aload 9
   // 3f9b: ldc2_w 800
   // 3f9e: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 3fa1: pop
   // 3fa2: aload 0
   // 3fa3: aload 11
   // 3fa5: aload 12
   // 3fa7: iload 13
   // 3fa9: aload 9
   // 3fab: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3fae: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3fb1: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3fb4: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandSurface;Lcom/auralys/desktop/island/IslandSurface;ILcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "hiding: after 10 s of pause the island hides itself (\u0001 at 9 s, \u0001 at 11.5 s, window hidden \u0001 time(s)) and comes back when the song plays (\u0001)" ]
   // 3fb9: aload 11
   // 3fbb: getstatic com/auralys/desktop/island/IslandSurface.COMPACT Lcom/auralys/desktop/island/IslandSurface;
   // 3fbe: if_acmpne 3fe4
   // 3fc1: aload 12
   // 3fc3: getstatic com/auralys/desktop/island/IslandSurface.NONE Lcom/auralys/desktop/island/IslandSurface;
   // 3fc6: if_acmpne 3fe4
   // 3fc9: iload 13
   // 3fcb: bipush 1
   // 3fcc: if_icmplt 3fe4
   // 3fcf: aload 9
   // 3fd1: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 3fd4: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 3fd7: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 3fda: getstatic com/auralys/desktop/island/IslandSurface.COMPACT Lcom/auralys/desktop/island/IslandSurface;
   // 3fdd: if_acmpne 3fe4
   // 3fe0: bipush 1
   // 3fe1: goto 3fe5
   // 3fe4: bipush 0
   // 3fe5: aconst_null
   // 3fe6: bipush 4
   // 3fe7: aconst_null
   // 3fe8: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 3feb: new com/auralys/desktop/island/IslandSim
   // 3fee: dup
   // 3fef: bipush 96
   // 3ff1: bipush 0
   // 3ff2: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 3ff5: bipush 0
   // 3ff6: aconst_null
   // 3ff7: bipush 0
   // 3ff8: bipush 0
   // 3ff9: bipush 0
   // 3ffa: bipush 0
   // 3ffb: bipush 0
   // 3ffc: bipush 0
   // 3ffd: aconst_null
   // 3ffe: bipush 0
   // 3fff: bipush 0
   // 4000: aconst_null
   // 4001: bipush 0
   // 4002: bipush 0
   // 4003: bipush 0
   // 4004: bipush 0
   // 4005: bipush 0
   // 4006: lconst_0
   // 4007: lconst_0
   // 4008: bipush 10
   // 400a: bipush 0
   // 400b: bipush 0
   // 400c: bipush 0
   // 400d: bipush 0
   // 400e: bipush 0
   // 400f: bipush 0
   // 4010: bipush 0
   // 4011: aconst_null
   // 4012: aconst_null
   // 4013: aconst_null
   // 4014: bipush 0
   // 4015: bipush 0
   // 4016: bipush 0
   // 4017: bipush 0
   // 4018: bipush 0
   // 4019: bipush 0
   // 401a: bipush 0
   // 401b: bipush 0
   // 401c: bipush 0
   // 401d: bipush 0
   // 401e: ldc_w -524289
   // 4021: sipush 255
   // 4024: aconst_null
   // 4025: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 4028: bipush 0
   // 4029: bipush 0
   // 402a: bipush 24
   // 402c: aconst_null
   // 402d: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 4030: astore 14
   // 4032: aload 14
   // 4034: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4037: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 403a: aload 14
   // 403c: ldc2_w 5600
   // 403f: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 4042: pop
   // 4043: aload 14
   // 4045: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 4048: bipush 0
   // 4049: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 404c: aload 14
   // 404e: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4051: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 4054: aload 14
   // 4056: ldc2_w 12000
   // 4059: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 405c: pop
   // 405d: aload 14
   // 405f: ldc2_w 60000
   // 4062: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 4065: istore 15
   // 4067: aload 0
   // 4068: iload 15
   // 406a: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "hiding: once hidden for a pause the island draws 0 frames in a minute (drew \u0001) and has no timer but the poll" ]
   // 406f: iload 15
   // 4071: ifne 4078
   // 4074: bipush 1
   // 4075: goto 4079
   // 4078: bipush 0
   // 4079: aconst_null
   // 407a: bipush 4
   // 407b: aconst_null
   // 407c: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 407f: new com/auralys/desktop/island/IslandSim
   // 4082: dup
   // 4083: bipush 96
   // 4085: bipush 0
   // 4086: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 4089: bipush 0
   // 408a: aconst_null
   // 408b: bipush 0
   // 408c: bipush 0
   // 408d: bipush 0
   // 408e: bipush 0
   // 408f: bipush 0
   // 4090: bipush 0
   // 4091: aconst_null
   // 4092: bipush 0
   // 4093: bipush 0
   // 4094: aconst_null
   // 4095: bipush 0
   // 4096: bipush 0
   // 4097: bipush 0
   // 4098: bipush 0
   // 4099: bipush 0
   // 409a: lconst_0
   // 409b: lconst_0
   // 409c: bipush 0
   // 409d: bipush 0
   // 409e: bipush 0
   // 409f: bipush 0
   // 40a0: bipush 0
   // 40a1: bipush 0
   // 40a2: bipush 0
   // 40a3: bipush 0
   // 40a4: aconst_null
   // 40a5: aconst_null
   // 40a6: aconst_null
   // 40a7: bipush 0
   // 40a8: bipush 0
   // 40a9: bipush 0
   // 40aa: bipush 0
   // 40ab: bipush 0
   // 40ac: bipush 0
   // 40ad: bipush 0
   // 40ae: bipush 0
   // 40af: bipush 0
   // 40b0: bipush 1
   // 40b1: bipush -1
   // 40b2: bipush 127
   // 40b4: aconst_null
   // 40b5: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 40b8: bipush 0
   // 40b9: bipush 0
   // 40ba: bipush 24
   // 40bc: aconst_null
   // 40bd: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 40c0: astore 16
   // 40c2: aload 16
   // 40c4: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 40c7: bipush 0
   // 40c8: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 40cb: aload 16
   // 40cd: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 40d0: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 40d3: aload 16
   // 40d5: ldc2_w 3000
   // 40d8: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 40db: pop
   // 40dc: aload 16
   // 40de: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 40e1: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 40e4: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 40e7: astore 17
   // 40e9: aload 16
   // 40eb: invokevirtual com/auralys/desktop/island/IslandSim.getSource ()Lcom/auralys/desktop/island/FakeSource;
   // 40ee: bipush 1
   // 40ef: invokevirtual com/auralys/desktop/island/FakeSource.playNow (Z)V
   // 40f2: aload 16
   // 40f4: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 40f7: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 40fa: aload 16
   // 40fc: ldc2_w 500
   // 40ff: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 4102: pop
   // 4103: aload 0
   // 4104: aload 17
   // 4106: aload 16
   // 4108: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 410b: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 410e: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 4111: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandSurface;Lcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "hiding: 'only while playing' keeps a paused island away (\u0001) and shows it when the music plays (\u0001)" ]
   // 4116: aload 17
   // 4118: getstatic com/auralys/desktop/island/IslandSurface.NONE Lcom/auralys/desktop/island/IslandSurface;
   // 411b: if_acmpne 4133
   // 411e: aload 16
   // 4120: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4123: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 4126: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 4129: getstatic com/auralys/desktop/island/IslandSurface.NONE Lcom/auralys/desktop/island/IslandSurface;
   // 412c: if_acmpeq 4133
   // 412f: bipush 1
   // 4130: goto 4134
   // 4133: bipush 0
   // 4134: aconst_null
   // 4135: bipush 4
   // 4136: aconst_null
   // 4137: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 413a: new com/auralys/desktop/island/IslandSim
   // 413d: dup
   // 413e: bipush 96
   // 4140: bipush 0
   // 4141: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 4144: bipush 0
   // 4145: aconst_null
   // 4146: bipush 0
   // 4147: bipush 0
   // 4148: bipush 0
   // 4149: bipush 0
   // 414a: bipush 0
   // 414b: bipush 0
   // 414c: aconst_null
   // 414d: bipush 0
   // 414e: bipush 0
   // 414f: aconst_null
   // 4150: bipush 0
   // 4151: bipush 0
   // 4152: bipush 0
   // 4153: bipush 0
   // 4154: bipush 0
   // 4155: ldc2_w 300
   // 4158: ldc2_w 1200
   // 415b: bipush 0
   // 415c: bipush 0
   // 415d: bipush 0
   // 415e: bipush 0
   // 415f: bipush 0
   // 4160: bipush 0
   // 4161: bipush 0
   // 4162: bipush 0
   // 4163: aconst_null
   // 4164: aconst_null
   // 4165: aconst_null
   // 4166: bipush 0
   // 4167: bipush 0
   // 4168: bipush 0
   // 4169: bipush 0
   // 416a: bipush 0
   // 416b: bipush 0
   // 416c: bipush 0
   // 416d: bipush 0
   // 416e: bipush 0
   // 416f: bipush 0
   // 4170: ldc_w -393217
   // 4173: sipush 255
   // 4176: aconst_null
   // 4177: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 417a: bipush 0
   // 417b: bipush 0
   // 417c: bipush 24
   // 417e: aconst_null
   // 417f: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 4182: astore 18
   // 4184: aload 18
   // 4186: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4189: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 418c: aload 18
   // 418e: ldc2_w 5600
   // 4191: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 4194: pop
   // 4195: aload 18
   // 4197: ldc 17.0
   // 4199: invokevirtual com/auralys/desktop/island/IslandSim.hover (F)V
   // 419c: aload 18
   // 419e: ldc2_w 200
   // 41a1: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 41a4: pop
   // 41a5: aload 18
   // 41a7: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 41aa: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 41ad: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 41b0: astore 19
   // 41b2: aload 18
   // 41b4: ldc2_w 250
   // 41b7: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 41ba: pop
   // 41bb: aload 18
   // 41bd: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 41c0: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 41c3: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 41c6: astore 20
   // 41c8: aload 18
   // 41ca: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 41cd: invokevirtual com/auralys/desktop/island/IslandCore.pointerLeave ()V
   // 41d0: aload 18
   // 41d2: ldc2_w 1000
   // 41d5: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 41d8: pop
   // 41d9: aload 18
   // 41db: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 41de: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 41e1: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 41e4: astore 21
   // 41e6: aload 18
   // 41e8: ldc2_w 400
   // 41eb: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 41ee: pop
   // 41ef: aload 0
   // 41f0: aload 19
   // 41f2: aload 20
   // 41f4: aload 21
   // 41f6: aload 18
   // 41f8: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 41fb: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 41fe: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 4201: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandSurface;Lcom/auralys/desktop/island/IslandSurface;Lcom/auralys/desktop/island/IslandSurface;Lcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "delays: with 300 / 1200 ms the island is closed at 200 ms (\u0001), open at 450 ms (\u0001), still open 1 s after the pointer left (\u0001) and closed at 1.4 s (\u0001)" ]
   // 4206: aload 19
   // 4208: getstatic com/auralys/desktop/island/IslandSurface.COMPACT Lcom/auralys/desktop/island/IslandSurface;
   // 420b: if_acmpne 4233
   // 420e: aload 20
   // 4210: getstatic com/auralys/desktop/island/IslandSurface.MUSIC Lcom/auralys/desktop/island/IslandSurface;
   // 4213: if_acmpne 4233
   // 4216: aload 21
   // 4218: getstatic com/auralys/desktop/island/IslandSurface.MUSIC Lcom/auralys/desktop/island/IslandSurface;
   // 421b: if_acmpne 4233
   // 421e: aload 18
   // 4220: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4223: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 4226: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 4229: getstatic com/auralys/desktop/island/IslandSurface.COMPACT Lcom/auralys/desktop/island/IslandSurface;
   // 422c: if_acmpne 4233
   // 422f: bipush 1
   // 4230: goto 4234
   // 4233: bipush 0
   // 4234: aconst_null
   // 4235: bipush 4
   // 4236: aconst_null
   // 4237: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 423a: new com/auralys/desktop/island/IslandSim
   // 423d: dup
   // 423e: bipush 96
   // 4240: bipush 0
   // 4241: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 4244: bipush 0
   // 4245: aconst_null
   // 4246: bipush 0
   // 4247: bipush 0
   // 4248: bipush 0
   // 4249: bipush 0
   // 424a: bipush 0
   // 424b: bipush 0
   // 424c: aconst_null
   // 424d: bipush 0
   // 424e: bipush 0
   // 424f: aconst_null
   // 4250: bipush 0
   // 4251: bipush 0
   // 4252: bipush 0
   // 4253: bipush 0
   // 4254: bipush 0
   // 4255: ldc2_w 60
   // 4258: lconst_0
   // 4259: bipush 0
   // 425a: bipush 0
   // 425b: bipush 0
   // 425c: bipush 0
   // 425d: bipush 0
   // 425e: bipush 0
   // 425f: bipush 0
   // 4260: bipush 0
   // 4261: aconst_null
   // 4262: aconst_null
   // 4263: aconst_null
   // 4264: bipush 0
   // 4265: bipush 0
   // 4266: bipush 0
   // 4267: bipush 0
   // 4268: bipush 0
   // 4269: bipush 0
   // 426a: bipush 0
   // 426b: bipush 0
   // 426c: bipush 0
   // 426d: bipush 0
   // 426e: ldc_w -131073
   // 4271: sipush 255
   // 4274: aconst_null
   // 4275: invokestatic com/auralys/desktop/island/IslandConfig.copy$default (Lcom/auralys/desktop/island/IslandConfig;ZLcom/auralys/desktop/island/IslandStyle;ZZIZZZLcom/auralys/desktop/island/IslandThemeMode;ZZLcom/auralys/desktop/island/IslandCoverShape;IIIIIJJIZZZZZZZLcom/auralys/desktop/island/IslandBarsStyle;Lcom/auralys/desktop/island/IslandProgressStyle;Lcom/auralys/desktop/island/IslandAccent;IZZZZZIIIZIILjava/lang/Object;)Lcom/auralys/desktop/island/IslandConfig;
   // 4278: bipush 0
   // 4279: bipush 0
   // 427a: bipush 24
   // 427c: aconst_null
   // 427d: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 4280: astore 22
   // 4282: aload 22
   // 4284: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 4287: invokevirtual com/auralys/desktop/island/IslandCore.sourceChanged ()V
   // 428a: aload 22
   // 428c: ldc2_w 5600
   // 428f: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 4292: pop
   // 4293: aload 22
   // 4295: ldc 17.0
   // 4297: invokevirtual com/auralys/desktop/island/IslandSim.hover (F)V
   // 429a: aload 22
   // 429c: ldc2_w 100
   // 429f: invokevirtual com/auralys/desktop/island/IslandSim.runFor (J)I
   // 42a2: pop
   // 42a3: aload 0
   // 42a4: aload 22
   // 42a6: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 42a9: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 42ac: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 42af: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandSurface;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "delays: with 60 ms it is open at 100 ms (\u0001)" ]
   // 42b4: aload 22
   // 42b6: invokevirtual com/auralys/desktop/island/IslandSim.getCore ()Lcom/auralys/desktop/island/IslandCore;
   // 42b9: invokevirtual com/auralys/desktop/island/IslandCore.getModel ()Lcom/auralys/desktop/island/IslandModel;
   // 42bc: invokevirtual com/auralys/desktop/island/IslandModel.getSurface ()Lcom/auralys/desktop/island/IslandSurface;
   // 42bf: getstatic com/auralys/desktop/island/IslandSurface.MUSIC Lcom/auralys/desktop/island/IslandSurface;
   // 42c2: if_acmpne 42c9
   // 42c5: bipush 1
   // 42c6: goto 42ca
   // 42c9: bipush 0
   // 42ca: aconst_null
   // 42cb: bipush 4
   // 42cc: aconst_null
   // 42cd: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 42d0: nop
   // 42d1: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 42d4: pop
   // 42d5: bipush 0
   // 42d6: istore 6
   // 42d8: getstatic com/auralys/desktop/island/IslandIcons.INSTANCE Lcom/auralys/desktop/island/IslandIcons;
   // 42db: invokevirtual com/auralys/desktop/island/IslandIcons.getAll ()Ljava/util/Map;
   // 42de: astore 7
   // 42e0: aload 0
   // 42e1: invokestatic com/auralys/desktop/island/IslandIcon.getEntries ()Lkotlin/enums/EnumEntries;
   // 42e4: invokeinterface kotlin/enums/EnumEntries.size ()I 1
   // 42e9: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "icons: every icon of the set has its drawing (\u0001 icons)" ]
   // 42ee: invokestatic com/auralys/desktop/island/IslandIcon.getEntries ()Lkotlin/enums/EnumEntries;
   // 42f1: checkcast java/lang/Iterable
   // 42f4: astore 8
   // 42f6: astore 9
   // 42f8: astore 10
   // 42fa: bipush 0
   // 42fb: istore 11
   // 42fd: aload 8
   // 42ff: instanceof java/util/Collection
   // 4302: ifeq 4316
   // 4305: aload 8
   // 4307: checkcast java/util/Collection
   // 430a: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 430f: ifeq 4316
   // 4312: bipush 1
   // 4313: goto 4372
   // 4316: aload 8
   // 4318: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 431d: astore 12
   // 431f: aload 12
   // 4321: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 4326: ifeq 4371
   // 4329: aload 12
   // 432b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 4330: astore 13
   // 4332: aload 13
   // 4334: checkcast com/auralys/desktop/island/IslandIcon
   // 4337: astore 14
   // 4339: bipush 0
   // 433a: istore 15
   // 433c: aload 7
   // 433e: aload 14
   // 4340: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
   // 4345: checkcast java/util/List
   // 4348: dup
   // 4349: ifnull 4368
   // 434c: checkcast java/util/Collection
   // 434f: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 4354: ifne 435b
   // 4357: bipush 1
   // 4358: goto 435c
   // 435b: bipush 0
   // 435c: bipush 1
   // 435d: if_icmpne 4364
   // 4360: bipush 1
   // 4361: goto 436a
   // 4364: bipush 0
   // 4365: goto 436a
   // 4368: pop
   // 4369: bipush 0
   // 436a: ifne 431f
   // 436d: bipush 0
   // 436e: goto 4372
   // 4371: bipush 1
   // 4372: istore 16
   // 4374: aload 10
   // 4376: aload 9
   // 4378: iload 16
   // 437a: aconst_null
   // 437b: bipush 4
   // 437c: aconst_null
   // 437d: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 4380: new java/util/ArrayList
   // 4383: dup
   // 4384: invokespecial java/util/ArrayList.<init> ()V
   // 4387: checkcast java/util/List
   // 438a: astore 8
   // 438c: aload 7
   // 438e: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
   // 4393: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
   // 4398: astore 11
   // 439a: aload 11
   // 439c: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 43a1: ifeq 444f
   // 43a4: aload 11
   // 43a6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 43ab: checkcast java/util/Map$Entry
   // 43ae: astore 12
   // 43b0: aload 12
   // 43b2: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
   // 43b7: checkcast com/auralys/desktop/island/IslandIcon
   // 43ba: astore 13
   // 43bc: aload 12
   // 43be: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
   // 43c3: checkcast java/util/List
   // 43c6: astore 14
   // 43c8: aload 14
   // 43ca: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
   // 43cf: astore 15
   // 43d1: aload 15
   // 43d3: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 43d8: ifeq 439a
   // 43db: aload 15
   // 43dd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 43e2: checkcast com/auralys/desktop/island/IslandIcons$Part
   // 43e5: astore 17
   // 43e7: aload 17
   // 43e9: invokevirtual com/auralys/desktop/island/IslandIcons$Part.getPath ()Landroidx/compose/ui/graphics/Path;
   // 43ec: invokeinterface androidx/compose/ui/graphics/Path.getBounds ()Landroidx/compose/ui/geometry/Rect; 1
   // 43f1: astore 18
   // 43f3: aload 18
   // 43f5: invokevirtual androidx/compose/ui/geometry/Rect.getLeft ()F
   // 43f8: fconst_0
   // 43f9: fcmpg
   // 43fa: iflt 4438
   // 43fd: aload 18
   // 43ff: invokevirtual androidx/compose/ui/geometry/Rect.getTop ()F
   // 4402: fconst_0
   // 4403: fcmpg
   // 4404: iflt 4438
   // 4407: aload 18
   // 4409: invokevirtual androidx/compose/ui/geometry/Rect.getRight ()F
   // 440c: ldc_w 24.0
   // 440f: fcmpl
   // 4410: ifgt 4438
   // 4413: aload 18
   // 4415: invokevirtual androidx/compose/ui/geometry/Rect.getBottom ()F
   // 4418: ldc_w 24.0
   // 441b: fcmpl
   // 441c: ifgt 4438
   // 441f: aload 18
   // 4421: astore 19
   // 4423: bipush 0
   // 4424: istore 20
   // 4426: aload 19
   // 4428: invokevirtual androidx/compose/ui/geometry/Rect.getRight ()F
   // 442b: aload 19
   // 442d: invokevirtual androidx/compose/ui/geometry/Rect.getLeft ()F
   // 4430: fsub
   // 4431: ldc_w 0.5
   // 4434: fcmpg
   // 4435: ifge 43d1
   // 4438: aload 8
   // 443a: checkcast java/util/Collection
   // 443d: aload 13
   // 443f: aload 18
   // 4441: invokedynamic makeConcatWithConstants (Lcom/auralys/desktop/island/IslandIcon;Landroidx/compose/ui/geometry/Rect;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
   // 4446: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
   // 444b: pop
   // 444c: goto 43d1
   // 444f: aload 0
   // 4450: aload 8
   // 4452: invokedynamic makeConcatWithConstants (Ljava/util/List;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "icons: every drawing sits inside its 24 unit box (outside: \u0001)" ]
   // 4457: aload 8
   // 4459: invokeinterface java/util/List.isEmpty ()Z 1
   // 445e: aconst_null
   // 445f: bipush 4
   // 4460: aconst_null
   // 4461: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 4464: aload 0
   // 4465: ldc_w "icons: the volume icon has three levels"
   // 4468: getstatic com/auralys/desktop/island/IslandIcons.INSTANCE Lcom/auralys/desktop/island/IslandIcons;
   // 446b: fconst_0
   // 446c: invokevirtual com/auralys/desktop/island/IslandIcons.volume (F)Lcom/auralys/desktop/island/IslandIcon;
   // 446f: getstatic com/auralys/desktop/island/IslandIcon.VOL_MUTE Lcom/auralys/desktop/island/IslandIcon;
   // 4472: if_acmpne 4497
   // 4475: getstatic com/auralys/desktop/island/IslandIcons.INSTANCE Lcom/auralys/desktop/island/IslandIcons;
   // 4478: ldc_w 0.3
   // 447b: invokevirtual com/auralys/desktop/island/IslandIcons.volume (F)Lcom/auralys/desktop/island/IslandIcon;
   // 447e: getstatic com/auralys/desktop/island/IslandIcon.VOL_LOW Lcom/auralys/desktop/island/IslandIcon;
   // 4481: if_acmpne 4497
   // 4484: getstatic com/auralys/desktop/island/IslandIcons.INSTANCE Lcom/auralys/desktop/island/IslandIcons;
   // 4487: ldc_w 0.8
   // 448a: invokevirtual com/auralys/desktop/island/IslandIcons.volume (F)Lcom/auralys/desktop/island/IslandIcon;
   // 448d: getstatic com/auralys/desktop/island/IslandIcon.VOL_HIGH Lcom/auralys/desktop/island/IslandIcon;
   // 4490: if_acmpne 4497
   // 4493: bipush 1
   // 4494: goto 4498
   // 4497: bipush 0
   // 4498: aconst_null
   // 4499: bipush 4
   // 449a: aconst_null
   // 449b: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 449e: aload 0
   // 449f: ldc_w "icons: play, pause and next are filled shapes; the heart, the speech bubble and the cross are lines"
   // 44a2: aload 7
   // 44a4: getstatic com/auralys/desktop/island/IslandIcon.PLAY Lcom/auralys/desktop/island/IslandIcon;
   // 44a7: invokestatic kotlin/collections/MapsKt.getValue (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
   // 44aa: checkcast java/lang/Iterable
   // 44ad: astore 11
   // 44af: astore 9
   // 44b1: astore 10
   // 44b3: bipush 0
   // 44b4: istore 12
   // 44b6: aload 11
   // 44b8: instanceof java/util/Collection
   // 44bb: ifeq 44cf
   // 44be: aload 11
   // 44c0: checkcast java/util/Collection
   // 44c3: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 44c8: ifeq 44cf
   // 44cb: bipush 1
   // 44cc: goto 4502
   // 44cf: aload 11
   // 44d1: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 44d6: astore 13
   // 44d8: aload 13
   // 44da: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 44df: ifeq 4501
   // 44e2: aload 13
   // 44e4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 44e9: astore 14
   // 44eb: aload 14
   // 44ed: checkcast com/auralys/desktop/island/IslandIcons$Part
   // 44f0: astore 15
   // 44f2: bipush 0
   // 44f3: istore 17
   // 44f5: aload 15
   // 44f7: invokevirtual com/auralys/desktop/island/IslandIcons$Part.getFill ()Z
   // 44fa: ifne 44d8
   // 44fd: bipush 0
   // 44fe: goto 4502
   // 4501: bipush 1
   // 4502: istore 16
   // 4504: aload 10
   // 4506: aload 9
   // 4508: iload 16
   // 450a: ifeq 46bd
   // 450d: aload 7
   // 450f: getstatic com/auralys/desktop/island/IslandIcon.PAUSE Lcom/auralys/desktop/island/IslandIcon;
   // 4512: invokestatic kotlin/collections/MapsKt.getValue (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
   // 4515: checkcast java/lang/Iterable
   // 4518: astore 11
   // 451a: astore 9
   // 451c: astore 10
   // 451e: bipush 0
   // 451f: istore 12
   // 4521: aload 11
   // 4523: instanceof java/util/Collection
   // 4526: ifeq 453a
   // 4529: aload 11
   // 452b: checkcast java/util/Collection
   // 452e: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 4533: ifeq 453a
   // 4536: bipush 1
   // 4537: goto 456d
   // 453a: aload 11
   // 453c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 4541: astore 13
   // 4543: aload 13
   // 4545: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 454a: ifeq 456c
   // 454d: aload 13
   // 454f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 4554: astore 14
   // 4556: aload 14
   // 4558: checkcast com/auralys/desktop/island/IslandIcons$Part
   // 455b: astore 15
   // 455d: bipush 0
   // 455e: istore 17
   // 4560: aload 15
   // 4562: invokevirtual com/auralys/desktop/island/IslandIcons$Part.getFill ()Z
   // 4565: ifne 4543
   // 4568: bipush 0
   // 4569: goto 456d
   // 456c: bipush 1
   // 456d: istore 16
   // 456f: aload 10
   // 4571: aload 9
   // 4573: iload 16
   // 4575: ifeq 46bd
   // 4578: aload 7
   // 457a: getstatic com/auralys/desktop/island/IslandIcon.NEXT Lcom/auralys/desktop/island/IslandIcon;
   // 457d: invokestatic kotlin/collections/MapsKt.getValue (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
   // 4580: checkcast java/lang/Iterable
   // 4583: astore 11
   // 4585: astore 9
   // 4587: astore 10
   // 4589: bipush 0
   // 458a: istore 12
   // 458c: aload 11
   // 458e: instanceof java/util/Collection
   // 4591: ifeq 45a5
   // 4594: aload 11
   // 4596: checkcast java/util/Collection
   // 4599: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 459e: ifeq 45a5
   // 45a1: bipush 1
   // 45a2: goto 45d8
   // 45a5: aload 11
   // 45a7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 45ac: astore 13
   // 45ae: aload 13
   // 45b0: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 45b5: ifeq 45d7
   // 45b8: aload 13
   // 45ba: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 45bf: astore 14
   // 45c1: aload 14
   // 45c3: checkcast com/auralys/desktop/island/IslandIcons$Part
   // 45c6: astore 15
   // 45c8: bipush 0
   // 45c9: istore 17
   // 45cb: aload 15
   // 45cd: invokevirtual com/auralys/desktop/island/IslandIcons$Part.getFill ()Z
   // 45d0: ifne 45ae
   // 45d3: bipush 0
   // 45d4: goto 45d8
   // 45d7: bipush 1
   // 45d8: istore 16
   // 45da: aload 10
   // 45dc: aload 9
   // 45de: iload 16
   // 45e0: ifeq 46bd
   // 45e3: aload 7
   // 45e5: getstatic com/auralys/desktop/island/IslandIcon.HEART Lcom/auralys/desktop/island/IslandIcon;
   // 45e8: invokestatic kotlin/collections/MapsKt.getValue (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
   // 45eb: checkcast java/lang/Iterable
   // 45ee: astore 11
   // 45f0: astore 9
   // 45f2: astore 10
   // 45f4: bipush 0
   // 45f5: istore 12
   // 45f7: aload 11
   // 45f9: instanceof java/util/Collection
   // 45fc: ifeq 4610
   // 45ff: aload 11
   // 4601: checkcast java/util/Collection
   // 4604: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 4609: ifeq 4610
   // 460c: bipush 1
   // 460d: goto 4643
   // 4610: aload 11
   // 4612: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 4617: astore 13
   // 4619: aload 13
   // 461b: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 4620: ifeq 4642
   // 4623: aload 13
   // 4625: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 462a: astore 14
   // 462c: aload 14
   // 462e: checkcast com/auralys/desktop/island/IslandIcons$Part
   // 4631: astore 15
   // 4633: bipush 0
   // 4634: istore 17
   // 4636: aload 15
   // 4638: invokevirtual com/auralys/desktop/island/IslandIcons$Part.getFill ()Z
   // 463b: ifeq 4619
   // 463e: bipush 0
   // 463f: goto 4643
   // 4642: bipush 1
   // 4643: istore 16
   // 4645: aload 10
   // 4647: aload 9
   // 4649: iload 16
   // 464b: ifeq 46bd
   // 464e: aload 7
   // 4650: getstatic com/auralys/desktop/island/IslandIcon.CLOSE Lcom/auralys/desktop/island/IslandIcon;
   // 4653: invokestatic kotlin/collections/MapsKt.getValue (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
   // 4656: checkcast java/lang/Iterable
   // 4659: astore 11
   // 465b: astore 9
   // 465d: astore 10
   // 465f: bipush 0
   // 4660: istore 12
   // 4662: aload 11
   // 4664: instanceof java/util/Collection
   // 4667: ifeq 467b
   // 466a: aload 11
   // 466c: checkcast java/util/Collection
   // 466f: invokeinterface java/util/Collection.isEmpty ()Z 1
   // 4674: ifeq 467b
   // 4677: bipush 1
   // 4678: goto 46ae
   // 467b: aload 11
   // 467d: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
   // 4682: astore 13
   // 4684: aload 13
   // 4686: invokeinterface java/util/Iterator.hasNext ()Z 1
   // 468b: ifeq 46ad
   // 468e: aload 13
   // 4690: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
   // 4695: astore 14
   // 4697: aload 14
   // 4699: checkcast com/auralys/desktop/island/IslandIcons$Part
   // 469c: astore 15
   // 469e: bipush 0
   // 469f: istore 17
   // 46a1: aload 15
   // 46a3: invokevirtual com/auralys/desktop/island/IslandIcons$Part.getFill ()Z
   // 46a6: ifeq 4684
   // 46a9: bipush 0
   // 46aa: goto 46ae
   // 46ad: bipush 1
   // 46ae: istore 16
   // 46b0: aload 10
   // 46b2: aload 9
   // 46b4: iload 16
   // 46b6: ifeq 46bd
   // 46b9: bipush 1
   // 46ba: goto 46be
   // 46bd: bipush 0
   // 46be: aconst_null
   // 46bf: bipush 4
   // 46c0: aconst_null
   // 46c1: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 46c4: nop
   // 46c5: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
   // 46c8: pop
   // 46c9: getstatic com/auralys/desktop/island/IslandMetrics.INSTANCE Lcom/auralys/desktop/island/IslandMetrics;
   // 46cc: fconst_0
   // 46cd: invokevirtual com/auralys/desktop/island/IslandMetrics.setTopOffsetDp (F)V
   // 46d0: getstatic com/auralys/desktop/island/IslandMetrics.INSTANCE Lcom/auralys/desktop/island/IslandMetrics;
   // 46d3: fconst_1
   // 46d4: invokevirtual com/auralys/desktop/island/IslandMetrics.setFlareFactor (F)V
   // 46d7: new com/auralys/desktop/island/IslandSim
   // 46da: dup
   // 46db: bipush 96
   // 46dd: bipush 0
   // 46de: getstatic com/auralys/desktop/island/IslandLookTestsKt.base Lcom/auralys/desktop/island/IslandConfig;
   // 46e1: bipush 0
   // 46e2: bipush 0
   // 46e3: bipush 24
   // 46e5: aconst_null
   // 46e6: invokespecial com/auralys/desktop/island/IslandSim.<init> (IILcom/auralys/desktop/island/IslandConfig;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 46e9: pop
   // 46ea: return
}

fun `lookChecks$lambda$8$mid`(sim: IslandSim): Int {
   return sim.getSink().pixel(sim.getSink().getW() / 2, 17);
}

fun `lookChecks$lambda$10$topRow`(top: Int): Int {
   val sim: IslandSim = new IslandSim(
      96,
      0,
      IslandConfig.copy$default(
         base,
         false,
         null,
         false,
         true,
         0,
         false,
         false,
         false,
         null,
         false,
         false,
         null,
         0,
         0,
         top,
         0,
         0,
         0L,
         0L,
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
         -16393,
         255,
         null
      ),
      1400,
      500
   );
   sim.getCore().sourceChanged();
   sim.runFor(5600L);
   val mx: Int = sim.getSink().getW() / 2;
   var y: Int = 0;

   for (int var4 = sim.getSink().getH(); y < var4; y++) {
      if (sim.getSink().pixel(mx, y) ushr 24 == 255) {
         return y;
      }
   }

   return -1;
}

fun `lookChecks$lambda$12$overflowOf`(var0: java.lang.String, cfg: IslandConfig): Float {
   val sim: IslandSim = new IslandSim(96, 0, cfg, 0, 0, 24, null);
   sim.getSource().setTtl(var0);
   sim.getCore().sourceChanged();
   sim.runFor(600L);
   return sim.getCore().getUi().getTitleOverflowMusicPx();
}

fun `lookChecks$lambda$12$capsule`(cfg: IslandConfig): Float {
   val sim: IslandSim = new IslandSim(
      96,
      0,
      IslandConfig.copy$default(
         cfg,
         false,
         IslandStyle.SATU_BARIS,
         false,
         false,
         0,
         false,
         false,
         false,
         null,
         false,
         false,
         null,
         0,
         0,
         0,
         0,
         0,
         0L,
         0L,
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
         -3,
         255,
         null
      ),
      0,
      0,
      24,
      null
   );
   sim.getSource().setLyr(LyricsState.None.INSTANCE);
   sim.getCore().sourceChanged();
   sim.runFor(600L);
   return sim.getCore().getUi().getLineWidthDp();
}

fun `lookChecks$lambda$13$sim`(cfg: IslandConfig): IslandSim {
   val s: IslandSim = new IslandSim(96, 0, cfg, 0, 0, 24, null);
   s.getCore().sourceChanged();
   s.runFor(5600L);
   return s;
}

fun `lookChecks$lambda$13$wire`(toggles: IntRef, nexts: IntRef, prevs: IntRef, apps: IntRef, s: IslandSim) {
   toggles.element = 0;
   nexts.element = 0;
   prevs.element = 0;
   apps.element = 0;
   s.getAct().setToggle(IslandLookTestsKt::lookChecks$lambda$13$wire$0);
   s.getAct().setNext(IslandLookTestsKt::lookChecks$lambda$13$wire$1);
   s.getAct().setPrevious(IslandLookTestsKt::lookChecks$lambda$13$wire$2);
   s.getAct().setOpenApp(IslandLookTestsKt::lookChecks$lambda$13$wire$3);
}

fun JsonBuilder.`lookChecks$lambda$0`(): Unit {
   `$this$Json`.setEncodeDefaults(true);
   `$this$Json`.setIgnoreUnknownKeys(true);
   return Unit.INSTANCE;
}

fun `lookChecks$lambda$13$wire$0`(`$toggles`: IntRef): Unit {
   val var1: Int = `$toggles`.element++;
   return Unit.INSTANCE;
}

fun `lookChecks$lambda$13$wire$1`(`$nexts`: IntRef): Unit {
   val var1: Int = `$nexts`.element++;
   return Unit.INSTANCE;
}

fun `lookChecks$lambda$13$wire$2`(`$prevs`: IntRef): Unit {
   val var1: Int = `$prevs`.element++;
   return Unit.INSTANCE;
}

fun `lookChecks$lambda$13$wire$3`(`$apps`: IntRef): Unit {
   val var1: Int = `$apps`.element++;
   return Unit.INSTANCE;
}
