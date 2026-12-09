
package com.auralys.desktop.poster

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.auralys.desktop.ComponentsKt
import com.metrolist.innertube.models.SongItem
import kotlin.jvm.internal.SourceDebugExtension

public const val POSTER_W: Int = 1080
public const val POSTER_H: Int = 1920
public const val POSTER_MAX_SONGS: Int = 5

public fun SongItem.toPosterSong(): PosterSong {
   val var10000: PosterSong = new PosterSong;
   val var10002: java.lang.String = `$this$toPosterSong`.getId();
   val var10003: java.lang.String = `$this$toPosterSong`.getTitle();
   val var10004: java.lang.String = ComponentsKt.artistsOf(`$this$toPosterSong`);
   var var10005: java.lang.String = ComponentsKt.sized(`$this$toPosterSong`.getThumbnail(), 544);
   if (var10005 == null) {
      var10005 = `$this$toPosterSong`.getThumbnail();
   }

   val var10006: Int = `$this$toPosterSong`.getDuration();
   var10000./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, (int)(var10006 ?: 0));
   return var10000;
}

public fun posesFor(layout: PosterLayout, count: Int): List<CardPose> {
   return PosterLayouts.INSTANCE.poses(layout, count);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1159693575, startOffset = 21188, endOffset = 21334)
public fun PosterCanvas(state: PosterState, modifier: Modifier = ..., showHandles: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(1159693575);
   ComposerKt.sourceInformation(`$composer`, "C(PosterCanvas)N(state,modifier,showHandles)501@21288L46:PosterModel.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(state)) 4 else 2);
   }

   if ((var5 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(showHandles)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var5 and 4) != 0) {
         showHandles = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1159693575, `$dirty`, -1, "com.auralys.desktop.poster.PosterCanvas (PosterModel.kt:501)");
      }

      PosterCanvasKt.PosterCanvasImpl(state, modifier, showHandles, false, 0, `$composer`, 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty`, 24);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(PosterModelKt::PosterCanvas$lambda$0);
   }
}

public suspend fun loadPosterCover(url: String?): Pair<ImageBitmap, Color?>? {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: aload 1
   // 001: instanceof com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1
   // 004: ifeq 027
   // 007: aload 1
   // 008: checkcast com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1
   // 00b: astore 12
   // 00d: aload 12
   // 00f: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.label I
   // 012: ldc -2147483648
   // 014: iand
   // 015: ifeq 027
   // 018: aload 12
   // 01a: dup
   // 01b: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.label I
   // 01e: ldc -2147483648
   // 020: isub
   // 021: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.label I
   // 024: goto 031
   // 027: new com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1
   // 02a: dup
   // 02b: aload 1
   // 02c: invokespecial com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.<init> (Lkotlin/coroutines/Continuation;)V
   // 02f: astore 12
   // 031: aload 12
   // 033: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.result Ljava/lang/Object;
   // 036: astore 11
   // 038: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
   // 03b: astore 13
   // 03d: aload 12
   // 03f: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.label I
   // 042: tableswitch 522 0 2 26 161 355
   // 05c: aload 11
   // 05e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
   // 061: aload 0
   // 062: checkcast java/lang/CharSequence
   // 065: astore 2
   // 066: aload 2
   // 067: ifnull 071
   // 06a: aload 2
   // 06b: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
   // 06e: ifeq 075
   // 071: bipush 1
   // 072: goto 076
   // 075: bipush 0
   // 076: ifeq 07b
   // 079: aconst_null
   // 07a: areturn
   // 07b: nop
   // 07c: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 07f: pop
   // 080: bipush 0
   // 081: istore 2
   // 082: getstatic coil3/PlatformContext.INSTANCE Lcoil3/PlatformContext;
   // 085: astore 3
   // 086: aload 3
   // 087: invokestatic coil3/SingletonImageLoader.get (Lcoil3/PlatformContext;)Lcoil3/ImageLoader;
   // 08a: astore 4
   // 08c: new coil3/request/ImageRequest$Builder
   // 08f: dup
   // 090: aload 3
   // 091: invokespecial coil3/request/ImageRequest$Builder.<init> (Lcoil3/PlatformContext;)V
   // 094: aload 0
   // 095: invokevirtual coil3/request/ImageRequest$Builder.data (Ljava/lang/Object;)Lcoil3/request/ImageRequest$Builder;
   // 098: sipush 544
   // 09b: sipush 544
   // 09e: invokevirtual coil3/request/ImageRequest$Builder.size (II)Lcoil3/request/ImageRequest$Builder;
   // 0a1: invokevirtual coil3/request/ImageRequest$Builder.build ()Lcoil3/request/ImageRequest;
   // 0a4: astore 5
   // 0a6: aload 4
   // 0a8: aload 5
   // 0aa: aload 12
   // 0ac: aload 12
   // 0ae: aload 0
   // 0af: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$0 Ljava/lang/Object;
   // 0b2: aload 12
   // 0b4: aload 3
   // 0b5: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 0b8: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$1 Ljava/lang/Object;
   // 0bb: aload 12
   // 0bd: aload 4
   // 0bf: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 0c2: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$2 Ljava/lang/Object;
   // 0c5: aload 12
   // 0c7: aload 5
   // 0c9: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 0cc: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$3 Ljava/lang/Object;
   // 0cf: aload 12
   // 0d1: bipush 1
   // 0d2: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.label I
   // 0d5: invokeinterface coil3/ImageLoader.execute (Lcoil3/request/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
   // 0da: dup
   // 0db: aload 13
   // 0dd: if_acmpne 113
   // 0e0: aload 13
   // 0e2: areturn
   // 0e3: bipush 0
   // 0e4: istore 2
   // 0e5: aload 12
   // 0e7: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$3 Ljava/lang/Object;
   // 0ea: checkcast coil3/request/ImageRequest
   // 0ed: astore 5
   // 0ef: aload 12
   // 0f1: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$2 Ljava/lang/Object;
   // 0f4: checkcast coil3/ImageLoader
   // 0f7: astore 4
   // 0f9: aload 12
   // 0fb: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$1 Ljava/lang/Object;
   // 0fe: checkcast coil3/PlatformContext
   // 101: astore 3
   // 102: aload 12
   // 104: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$0 Ljava/lang/Object;
   // 107: checkcast java/lang/String
   // 10a: astore 0
   // 10b: nop
   // 10c: aload 11
   // 10e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
   // 111: aload 11
   // 113: astore 6
   // 115: aload 6
   // 117: instanceof coil3/request/SuccessResult
   // 11a: ifeq 125
   // 11d: aload 6
   // 11f: checkcast coil3/request/SuccessResult
   // 122: goto 126
   // 125: aconst_null
   // 126: dup
   // 127: ifnonnull 12d
   // 12a: pop
   // 12b: aconst_null
   // 12c: areturn
   // 12d: astore 8
   // 12f: aload 8
   // 131: invokevirtual coil3/request/SuccessResult.getImage ()Lcoil3/Image;
   // 134: bipush 0
   // 135: bipush 0
   // 136: bipush 3
   // 137: aconst_null
   // 138: invokestatic coil3/Image_nonAndroidKt.toBitmap$default (Lcoil3/Image;IIILjava/lang/Object;)Lorg/jetbrains/skia/Bitmap;
   // 13b: invokestatic androidx/compose/ui/graphics/SkiaImageAsset_skikoKt.asComposeImageBitmap (Lorg/jetbrains/skia/Bitmap;)Landroidx/compose/ui/graphics/ImageBitmap;
   // 13e: astore 7
   // 140: aload 7
   // 142: astore 9
   // 144: nop
   // 145: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 148: pop
   // 149: bipush 0
   // 14a: istore 6
   // 14c: getstatic com/auralys/desktop/CoverTints.INSTANCE Lcom/auralys/desktop/CoverTints;
   // 14f: aload 0
   // 150: aload 12
   // 152: aload 12
   // 154: aload 0
   // 155: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 158: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$0 Ljava/lang/Object;
   // 15b: aload 12
   // 15d: aload 3
   // 15e: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 161: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$1 Ljava/lang/Object;
   // 164: aload 12
   // 166: aload 4
   // 168: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 16b: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$2 Ljava/lang/Object;
   // 16e: aload 12
   // 170: aload 5
   // 172: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 175: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$3 Ljava/lang/Object;
   // 178: aload 12
   // 17a: aload 7
   // 17c: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 17f: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$4 Ljava/lang/Object;
   // 182: aload 12
   // 184: aload 8
   // 186: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
   // 189: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$5 Ljava/lang/Object;
   // 18c: aload 12
   // 18e: aload 9
   // 190: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$6 Ljava/lang/Object;
   // 193: aload 12
   // 195: bipush 2
   // 196: putfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.label I
   // 199: invokevirtual com/auralys/desktop/CoverTints.of-6MYuD4A (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
   // 19c: dup
   // 19d: aload 13
   // 19f: if_acmpne 1f6
   // 1a2: aload 13
   // 1a4: areturn
   // 1a5: bipush 0
   // 1a6: istore 2
   // 1a7: bipush 0
   // 1a8: istore 6
   // 1aa: aload 12
   // 1ac: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$6 Ljava/lang/Object;
   // 1af: checkcast androidx/compose/ui/graphics/ImageBitmap
   // 1b2: astore 9
   // 1b4: aload 12
   // 1b6: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$5 Ljava/lang/Object;
   // 1b9: checkcast coil3/request/SuccessResult
   // 1bc: astore 8
   // 1be: aload 12
   // 1c0: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$4 Ljava/lang/Object;
   // 1c3: checkcast androidx/compose/ui/graphics/ImageBitmap
   // 1c6: astore 7
   // 1c8: aload 12
   // 1ca: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$3 Ljava/lang/Object;
   // 1cd: checkcast coil3/request/ImageRequest
   // 1d0: astore 5
   // 1d2: aload 12
   // 1d4: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$2 Ljava/lang/Object;
   // 1d7: checkcast coil3/ImageLoader
   // 1da: astore 4
   // 1dc: aload 12
   // 1de: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$1 Ljava/lang/Object;
   // 1e1: checkcast coil3/PlatformContext
   // 1e4: astore 3
   // 1e5: aload 12
   // 1e7: getfield com/auralys/desktop/poster/PosterModelKt$loadPosterCover$1.L$0 Ljava/lang/Object;
   // 1ea: checkcast java/lang/String
   // 1ed: astore 0
   // 1ee: nop
   // 1ef: aload 11
   // 1f1: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
   // 1f4: aload 11
   // 1f6: checkcast androidx/compose/ui/graphics/Color
   // 1f9: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 1fc: astore 6
   // 1fe: goto 211
   // 201: astore 10
   // 203: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 206: pop
   // 207: aload 10
   // 209: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 20c: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 20f: astore 6
   // 211: aload 6
   // 213: aload 9
   // 215: swap
   // 216: astore 6
   // 218: aload 6
   // 21a: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
   // 21d: ifeq 224
   // 220: aconst_null
   // 221: goto 226
   // 224: aload 6
   // 226: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
   // 229: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 22c: astore 2
   // 22d: goto 23d
   // 230: astore 3
   // 231: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
   // 234: pop
   // 235: aload 3
   // 236: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
   // 239: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
   // 23c: astore 2
   // 23d: aload 2
   // 23e: astore 2
   // 23f: aload 2
   // 240: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
   // 243: ifeq 24a
   // 246: aconst_null
   // 247: goto 24b
   // 24a: aload 2
   // 24b: areturn
   // 24c: new java/lang/IllegalStateException
   // 24f: dup
   // 250: ldc_w "call to 'resume' before 'invoke' with coroutine"
   // 253: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
   // 256: athrow
}

fun `PosterCanvas$lambda$0`(
   `$state`: PosterState, `$modifier`: Modifier, `$showHandles`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   PosterCanvas(`$state`, `$modifier`, `$showHandles`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
