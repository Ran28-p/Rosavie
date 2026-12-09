
package com.auralys.desktop.poster

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapKt
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.KeyEvent_desktopKt
import androidx.compose.ui.input.pointer.PointerButton
import androidx.compose.ui.input.pointer.PointerButtons
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.DensityKt
import com.auralys.desktop.KnownFolders
import com.auralys.desktop.LeaveGuard
import com.auralys.desktop.Route
import com.auralys.desktop.SkinKt
import com.auralys.desktop.Toasts
import com.auralys.desktop.island.Checks
import com.auralys.desktop.island.IslandDevKt
import com.metrolist.innertube.models.SongItem
import java.awt.Graphics2D
import java.awt.datatransfer.DataFlavor
import java.awt.datatransfer.Transferable
import java.awt.image.BufferedImage
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.util.ArrayList
import java.util.Arrays
import java.util.Locale
import java.util.concurrent.CountDownLatch
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlin.jvm.internal.Ref.LongRef
import kotlin.jvm.internal.Ref.ObjectRef
import kotlin.math.MathKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CompletableDeferredKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorKt
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

public fun posterUiTest() {
   System.out.println("=== POSTER UI TEST: editor logic (no window, no data folder) ===");
   IslandDevKt.devData();
   val c: Checks = new Checks();

   try {
      pickerChecks(c);
      dropChecks(c);
      flowChecks(c);
      geometryChecks(c);
      photoOpsChecks(c);
      fxChecks(c);
      stickerChecks(c);
      stickerImportChecks(c);
      stickerLibraryScreenChecks(c);
      stickerAspectChecks(c);
      cardStyleChecks(c);
      pointerChecks(c);
      songChecks(c);
      exportChecks(c);
      leaveChecks(c);
      entryChecks(c);
      sceneChecks(c);
   } catch (var2: java.lang.Throwable) {
      var2.printStackTrace(System.out);
      c.check("the self-test ran to its end", false, "${var2.getClass().getSimpleName()}: ${var2.getMessage()}");
   }

   c.done("POSTER UI TEST");
   throw new KotlinNothingValueException();
}

private fun png(dir: File, name: String, w: Int, h: Int): File {
   val img: BufferedImage = new BufferedImage(w, h, 1);

   for (int y = 0; y < h; y++) {
      for (int x = 0; x < w; x++) {
         img.setRGB(it, y, it * 255 / w shl 16 or y * 255 / h shl 8 or 128);
      }
   }

   val var8: File = new File(dir, name);
   ImageIO.write(img, "png", var8);
   return var8;
}

private fun pngBytes(w: Int, h: Int): ByteArray {
   val img: BufferedImage = new BufferedImage(w, h, 1);
   val out: ByteArrayOutputStream = new ByteArrayOutputStream();
   ImageIO.write(img, "png", out);
   val var10000: ByteArray = out.toByteArray();
   return var10000;
}

private fun transfer(files: List<File>?): Transferable {
   return new Transferable(files) {
      {
         this.$files = `$files`;
      }

      @Override
      public DataFlavor[] getTransferDataFlavors() {
         return if (this.$files != null) new DataFlavor[]{DataFlavor.javaFileListFlavor} else new DataFlavor[]{DataFlavor.stringFlavor};
      }

      @Override
      public boolean isDataFlavorSupported(DataFlavor flavor) {
         return flavor == (if (this.$files != null) DataFlavor.javaFileListFlavor else DataFlavor.stringFlavor);
      }

      @Override
      public Object getTransferData(DataFlavor flavor) {
         var var10000: Any = this.$files;
         if (this.$files == null) {
            var10000 = "text";
         }

         return var10000;
      }
   };
}

private fun near(a: Float, b: Float, eps: Float = 0.01F): Boolean {
   return Math.abs(a - b) <= eps;
}

@JvmSynthetic
fun `near$default`(var0: Float, var1: Float, var2: Float, var3: Int, var4: Any): Boolean {
   if ((var3 and 4) != 0) {
      var2 = 0.01F;
   }

   return near(var0, var1, var2);
}

private fun alphaAt(p: PosterPhoto, x: Int, y: Int): Int {
   return p.getAlpha()[y * p.getW() + x] and 255;
}

private fun solidPhoto(r: Rig, w: Int, h: Int): PosterPhoto {
   var var4: Int = 0;
   var var5: Int = w * h;

   val var6: IntArray;
   for (var6 = new int[w * h]; var4 < var5; var4++) {
      var6[var4] = -16777216;
   }

   val var10000: Photo = new Photo(w, h, var6);
   var4 = 0;
   var5 = w * h;
   val var18: ByteArray = new byte[w * h];

   for (; var4 < var5; var4++) {
      var18[var4] = -1;
   }

   val photo: PosterPhoto = new PosterPhoto(var10000, var18);
   r.getC().getState().setPhoto(photo);
   r.getC().getState().setCutout(CutoutPhase.DONE);
   return photo;
}

private fun pickerChecks(c: Checks) {
   val items: java.util.List = PosterDevData.INSTANCE.songItems(8);
   var var21: java.util.List = CollectionsKt.emptyList();

   val sixth: java.lang.Iterable;
   for (Object element$iv : sixth) {
      var21 = PosterPick.toggle$default(PosterPick.INSTANCE, var21, (dup as SongItem).getId(), 0, 4, null);
   }

   c.check("picker: five songs can be chosen", var21.size() == 5, java.lang.String.valueOf(var21));
   val var22: java.util.List = PosterPick.toggle$default(PosterPick.INSTANCE, var21, (items.get(5) as SongItem).getId(), 0, 4, null);
   c.check("picker: a sixth is refused (the limit is 5)", var22 == var21, java.lang.String.valueOf(var22));
   Checks.check$default(
      c,
      "picker: once 5 are chosen the others are disabled, the chosen are not",
      PosterPick.isDisabled$default(PosterPick.INSTANCE, var21, (items.get(5) as SongItem).getId(), 0, 4, null)
         && !PosterPick.isDisabled$default(PosterPick.INSTANCE, var21, (items.get(0) as SongItem).getId(), 0, 4, null),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "picker: nothing is disabled below the limit",
      !PosterPick.isDisabled$default(PosterPick.INSTANCE, CollectionsKt.take(var21, 4), (items.get(5) as SongItem).getId(), 0, 4, null),
      null,
      4,
      null
   );
   val var23: java.util.List = PosterPick.toggle$default(PosterPick.INSTANCE, var21, (items.get(2) as SongItem).getId(), 0, 4, null);
   Checks.check$default(
      c,
      "picker: tapping a chosen song unchooses it, then another fits",
      var23.size() == 4
         && !var23.contains((items.get(2) as SongItem).getId())
         && PosterPick.toggle$default(PosterPick.INSTANCE, var23, (items.get(6) as SongItem).getId(), 0, 4, null).size() == 5,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "picker: the counter reads '3 dari 5'",
      PosterPick.counter$default(PosterPick.INSTANCE, CollectionsKt.take(var21, 3), 0, 2, null) == "3 dari 5"
         && PosterPick.counter$default(PosterPick.INSTANCE, CollectionsKt.emptyList(), 0, 2, null) == "0 dari 5",
      null,
      4,
      null
   );
   val var10002: java.util.List = PosterPick.firstIds$default(PosterPick.INSTANCE, items, 0, 2, null);
   val var24: java.lang.Iterable = CollectionsKt.take(items, 5);
   val var33: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var24, 10));

   for (Object item$iv$iv : var24) {
      var33.add((`$i$f$mapTo` as SongItem).getId());
   }

   Checks.check$default(c, "picker: 'Pilih 5 pertama' takes the first five in order", var10002 == var33 as java.util.List, null, 4, null);
   Checks.check$default(
      c,
      "picker: 'Pilih 5 pertama' with 3 songs takes 3",
      PosterPick.firstIds$default(PosterPick.INSTANCE, CollectionsKt.take(items, 3), 0, 2, null).size() == 3,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "picker: 'Lanjut' needs at least one song",
      !PosterPick.INSTANCE.canContinue(CollectionsKt.emptyList()) && PosterPick.INSTANCE.canContinue(CollectionsKt.listOf("a")),
      null,
      4,
      null
   );
   val var28: java.lang.Iterable = PosterPick.INSTANCE
      .chosen(
         items,
         CollectionsKt.listOf(
            new java.lang.String[]{(items.get(4) as SongItem).getId(), (items.get(1) as SongItem).getId(), (items.get(3) as SongItem).getId()}
         )
      );
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var28, 10));

   for (Object item$iv$iv : var28) {
      `destination$iv$ivx`.add((var40 as SongItem).getId());
   }

   Checks.check$default(
      c,
      "picker: the chosen songs come back in the order of the playlist",
      `destination$iv$ivx` as java.util.List
         == CollectionsKt.listOf(
            new java.lang.String[]{(items.get(1) as SongItem).getId(), (items.get(3) as SongItem).getId(), (items.get(4) as SongItem).getId()}
         ),
      null,
      4,
      null
   );
   val var30: java.util.List = CollectionsKt.plus(items, CollectionsKt.take(items, 2));
   val var32: java.lang.Iterable = var30;
   val var48: PosterPick = PosterPick.INSTANCE;
   val `destination$iv$ivxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var32, 10));

   for (Object item$iv$iv : var32) {
      `destination$iv$ivxx`.add((var43 as SongItem).getId());
   }

   Checks.check$default(
      c,
      "picker: a song listed twice counts once",
      var48.chosen(var30, CollectionsKt.distinct(`destination$iv$ivxx` as java.util.List)).size() == 8 && PosterPick.INSTANCE.firstIds(var30, 8).size() == 8,
      null,
      4,
      null
   );
   Checks.check$default(c, "picker: the limit is the poster's limit", true, null, 4, null);
}

private fun dropChecks(c: Checks) {
   var var50: java.lang.String;
   label188: {
      val first: PosterDrop.Verdict = dropChecks$v$default(new java.lang.String[]{"C:\\a\\foto.jpg"}, 0L, false, 6, null);
      val ok: PosterDrop.Verdict.Accept = first as? PosterDrop.Verdict.Accept;
      if ((first as? PosterDrop.Verdict.Accept) != null) {
         val var10002: File = ok.getFile();
         if (var10002 != null) {
            var50 = var10002.getName();
            break label188;
         }
      }

      var50 = null;
   }

   Checks.check$default(c, "drop: a jpg is taken", var50 == "foto.jpg", null, 4, null);
   val var16: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{"a.jpeg", "b.PNG", "c.WebP", "d.BMP", "e.JPG"});
   var var10000: Boolean;
   if (var16 is java.util.Collection && (var16 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val big: java.util.Iterator = var16.iterator();

      while (true) {
         if (!big.hasNext()) {
            var10000 = true;
            break;
         }

         if (dropChecks$v$default(new java.lang.String[]{big.next() as java.lang.String}, 0L, false, 6, null) !is PosterDrop.Verdict.Accept) {
            var10000 = false;
            break;
         }
      }
   }

   label171: {
      Checks.check$default(c, "drop: jpeg, png, webp, bmp and capitals are taken", var10000, null, 4, null);
      val var19: PosterDrop.Verdict = dropChecks$v$default(new java.lang.String[]{"notes.txt", "one.png", "two.jpg"}, 0L, false, 6, null);
      var17 = var19 as? PosterDrop.Verdict.Accept;
      if ((var19 as? PosterDrop.Verdict.Accept) != null) {
         val var51: File = var17.getFile();
         if (var51 != null) {
            var50 = var51.getName();
            break label171;
         }
      }

      var50 = null;
   }

   c.check(
      "drop: the first photo of several files is taken (a text file before it is skipped)",
      var50 == "one.png",
      java.lang.String.valueOf(if (var17 != null) var17.getFile() else null)
   );
   val var22: PosterDrop.Verdict = dropChecks$v$default(new java.lang.String[]{"notes.txt"}, 0L, false, 6, null);
   val var20: PosterDrop.Verdict.Reject = var22 as? PosterDrop.Verdict.Reject;
   c.check(
      "drop: a text file says 'Berkas itu bukan foto.'",
      (if ((var22 as? PosterDrop.Verdict.Reject) != null) (var22 as? PosterDrop.Verdict.Reject).getMessage() else null) == "Berkas itu bukan foto.",
      java.lang.String.valueOf(if ((var22 as? PosterDrop.Verdict.Reject) != null) (var22 as? PosterDrop.Verdict.Reject).getMessage() else null)
   );
   val var24: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{"a.pdf", "b.gif", "photo"});
   if (var24 is java.util.Collection && (var24 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label208: {
         for (Object element$iv : var24) {
            val var11: PosterDrop.Verdict = dropChecks$v$default(new java.lang.String[]{var38 as java.lang.String}, 0L, false, 6, null);
            if (!((if ((var11 as? PosterDrop.Verdict.Reject) != null) (var11 as? PosterDrop.Verdict.Reject).getMessage() else null) == "Berkas itu bukan foto.")
               )
             {
               var10000 = false;
               break label208;
            }
         }

         var10000 = true;
      }
   }

   label150: {
      Checks.check$default(c, "drop: a pdf, a gif and a name without extension are refused", var10000, null, 4, null);
      var var29: PosterDrop.Verdict = PosterDrop.verdict$default(PosterDrop.INSTANCE, CollectionsKt.emptyList(), null, null, 6, null);
      Checks.check$default(
         c,
         "drop: an empty drop is refused as not a photo",
         (if ((var29 as? PosterDrop.Verdict.Reject) != null) (var29 as? PosterDrop.Verdict.Reject).getMessage() else null) == "Berkas itu bukan foto.",
         null,
         4,
         null
      );
      var29 = dropChecks$v$default(new java.lang.String[]{"folder.jpg"}, 0L, false, 2, null);
      Checks.check$default(
         c,
         "drop: a folder named like a photo is refused",
         (if ((var29 as? PosterDrop.Verdict.Reject) != null) (var29 as? PosterDrop.Verdict.Reject).getMessage() else null) == "Berkas itu bukan foto.",
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "drop: exactly 80 MB is taken",
         dropChecks$v$default(new java.lang.String[]{"a.jpg"}, 83886080L, false, 4, null) is PosterDrop.Verdict.Accept,
         null,
         4,
         null
      );
      var29 = dropChecks$v$default(new java.lang.String[]{"a.jpg"}, 83886081L, false, 4, null);
      val var26: PosterDrop.Verdict.Reject = var29 as? PosterDrop.Verdict.Reject;
      c.check(
         "drop: above 80 MB says 'Foto terlalu besar.'",
         (if ((var29 as? PosterDrop.Verdict.Reject) != null) (var29 as? PosterDrop.Verdict.Reject).getMessage() else null) == "Foto terlalu besar.",
         java.lang.String.valueOf(if ((var29 as? PosterDrop.Verdict.Reject) != null) (var29 as? PosterDrop.Verdict.Reject).getMessage() else null)
      );
      var29 = PosterDrop.INSTANCE
         .verdict(
            CollectionsKt.listOf(new File[]{new File("big.jpg"), new File("small.jpg")}),
            PosterUiTestKt::dropChecks$lambda$5,
            PosterUiTestKt::dropChecks$lambda$6
         );
      Checks.check$default(
         c,
         "drop: the first photo decides (a big one first is refused even if a small one follows)",
         (if ((var29 as? PosterDrop.Verdict.Reject) != null) (var29 as? PosterDrop.Verdict.Reject).getMessage() else null) == "Foto terlalu besar.",
         null,
         4,
         null
      );
      val var37: PosterDrop.Verdict = PosterDrop.INSTANCE
         .verdict(
            CollectionsKt.listOf(new File[]{new File("small.jpg"), new File("big.jpg")}),
            PosterUiTestKt::dropChecks$lambda$7,
            PosterUiTestKt::dropChecks$lambda$8
         );
      val var53: PosterDrop.Verdict.Accept = var37 as? PosterDrop.Verdict.Accept;
      if ((var37 as? PosterDrop.Verdict.Accept) != null) {
         val var54: File = var53.getFile();
         if (var54 != null) {
            var50 = var54.getName();
            break label150;
         }
      }

      var50 = null;
   }

   Checks.check$default(c, "drop: a small photo first is taken even if a big one follows", var50 == "small.jpg", null, 4, null);
   Checks.check$default(
      c,
      "drop: the file dialog and the drop use the same extensions",
      PosterDrop.INSTANCE.isPhotoName("x.jpg")
         && !PosterDrop.INSTANCE.isPhotoName("x.exe")
         && PosterDrop.INSTANCE.getEXTENSIONS() == SetsKt.setOf(new java.lang.String[]{"jpg", "jpeg", "png", "webp", "bmp"}),
      null,
      4,
      null
   );
   val var41: java.util.List = CollectionsKt.listOf(new File[]{new File("C:\\a\\one.png"), new File("C:\\a\\two.jpg")});
   Checks.check$default(
      c,
      "drop: the files are read out of an AWT transfer",
      PosterDrop.INSTANCE.filesOf(transfer(var41)) == var41 && PosterDrop.INSTANCE.carriesFiles(transfer(var41)),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "drop: a transfer of text carries no files",
      PosterDrop.INSTANCE.filesOf(transfer(null)).isEmpty() && !PosterDrop.INSTANCE.carriesFiles(transfer(null)),
      null,
      4,
      null
   );
   Checks.check$default(c, "drop: a transfer that fails while read gives no files and does not throw", PosterDrop.INSTANCE.filesOf(new Transferable() {
      @Override
      public DataFlavor[] getTransferDataFlavors() {
         return new DataFlavor[]{DataFlavor.javaFileListFlavor};
      }

      @Override
      public boolean isDataFlavorSupported(DataFlavor flavor) {
         return true;
      }

      @Override
      public Object getTransferData(DataFlavor flavor) {
         throw new IOException("gone");
      }
   }).isEmpty(), null, 4, null);
}

private fun flowChecks(c: Checks) {
   var fileA: File;
   var fileB: File;
   var gates: ArrayList;
   var r: Rig;
   var t0: Job;
   var var149: Boolean;
   label445: {
      fileA = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-flow-${System.nanoTime()}");
      fileA.mkdirs();
      fileA = png(fileA, "a.png", 40, 50);
      fileB = png(fileA, "b.png", 60, 40);
      gates = new ArrayList();
      r = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(gates, null) {
         int label;

         {
            super(3, `$completion`);
            this.$gates = `$gates`;
         }

         public final Object invokeSuspend(Object $result) {
            val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var10000: Any;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var2: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                  this.$gates.add(var2);
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  var10000 = var2.await(var10001);
                  if (var10000 === var6) {
                     return var6;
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

         public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
            return (new <anonymous constructor>(this.$gates, p3)).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function3, null, null, null, null, null, null, false, 2039, null);
      Checks.check$default(
         c,
         "flow: before a photo the state is NONE",
         r.getC().getState().getCutout() === CutoutPhase.NONE && r.getC().getState().getPhoto() == null && !r.getC().getLoading(),
         null,
         4,
         null
      );
      t0 = r.getC().loadPhoto(fileA);
      if (r.getC().getState().getCutout() === CutoutPhase.RUNNING) {
         val var10002: PosterPhoto = r.getC().getState().getPhoto();
         if (var10002 != null && var10002.getW() == 40) {
            val var148: PosterPhoto = r.getC().getState().getPhoto();
            if (var148 != null && var148.getH() == 50 && r.getC().getLoading()) {
               var149 = true;
               break label445;
            }
         }
      }

      var149 = false;
   }

   Checks.check$default(c, "flow: the photo shows at once and the cut-out is RUNNING", var149, null, 4, null);
   val var150: PosterPhoto = r.getC().getState().getPhoto();
   var it: ByteArray = var150.getAlpha();
   var itx: Int = 0;
   val var13: Int = it.length;

   var var10000: Boolean;
   while (true) {
      if (itx >= var13) {
         var10000 = true;
         break;
      }

      if (it[itx] != 0) {
         var10000 = false;
         break;
      }

      itx++;
   }

   Checks.check$default(c, "flow: while running the mask is still empty (the photo is only the background)", var10000, null, 4, null);
   var var120: Int = 0;

   for (var125 = new byte[2000]; var120 < 2000; var120++) {
      var125[var120] = (byte)(var120 % 256);
   }

   label421: {
      (CollectionsKt.single(gates) as CompletableDeferred).complete(new Matte(40, 50, var125, "fake", 3L));
      if (r.getC().getState().getCutout() === CutoutPhase.DONE) {
         val var151: PosterPhoto = r.getC().getState().getPhoto();
         if (Arrays.equals(var151.getAlpha(), var125) && !r.getC().getLoading() && t0.isCompleted()) {
            var149 = true;
            break label421;
         }
      }

      var149 = false;
   }

   Checks.check$default(c, "flow: the finished cut-out puts the mask in and the state is DONE", var149, null, 4, null);
   c.check(
      "flow: a clean cut-out says nothing",
      r.getSaid().isEmpty(),
      CollectionsKt.joinToString$default(r.getSaid(), null, null, null, 0, null, PosterUiTestKt::flowChecks$lambda$1$1, 31, null)
   );
   val rx: Rig = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(null) {
      int label;

      {
         super(3, `$completion`);
      }

      public final Object invokeSuspend(Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               throw new CutoutException("Potong latar gagal: contoh");
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
         return (new <anonymous constructor>(p3)).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function3, null, null, null, null, null, null, false, 2039, null);
   rx.getC().loadPhoto(fileA);
   Checks.check$default(
      c,
      "flow: a failed cut-out is FAILED and the photo stays",
      rx.getC().getState().getCutout() === CutoutPhase.FAILED && rx.getC().getState().getPhoto() != null && !rx.getC().getLoading(),
      null,
      4,
      null
   );
   var149 = rx.lastError() == "Potong latar gagal: contoh";
   val var77: java.lang.Iterable = rx.getSaid();
   val var126: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var77, 10));

   for (Object item$iv$iv : var77) {
      var126.add((`item$iv$iv` as Said).getText());
   }

   var var10001: java.lang.String;
   label395: {
      c.check("flow: the failure shows its message as an error", var149, java.lang.String.valueOf(var126 as java.util.List));
      val rxx: Rig = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(null) {
         int label;

         {
            super(3, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  throw new IllegalStateException("boom");
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
            return (new <anonymous constructor>(p3)).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function3, null, null, null, null, null, null, false, 2039, null);
      rxx.getC().loadPhoto(fileA);
      c.check(
         "flow: any other exception from the cut-out is FAILED with a plain message",
         rxx.getC().getState().getCutout() === CutoutPhase.FAILED && rxx.lastError() == "Foto tidak bisa diproses." && rxx.getC().getState().getPhoto() != null,
         java.lang.String.valueOf(rxx.lastError())
      );
      val rxxx: Rig = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(null) {
         int label;

         {
            super(3, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  return new Matte(3, 3, new byte[9], "fake", 1L);
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
            return (new <anonymous constructor>(p3)).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function3, null, null, null, null, null, null, false, 2039, null);
      rxxx.getC().loadPhoto(fileA);
      Checks.check$default(c, "flow: a matte that does not fit the photo is FAILED", rxxx.getC().getState().getCutout() === CutoutPhase.FAILED, null, 4, null);
      var67 = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(null) {
         int label;

         {
            super(3, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val p: Photo = this.L$0 as Photo;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  return new Matte(p.getW(), p.getH(), new byte[p.getW() * p.getH()], "fake", 1L);
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
            val var4: Function3 = new <anonymous constructor>(p3);
            var4.L$0 = p2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }
      }) as Function3, null, null, null, null, null, null, false, 2039, null);
      var67.getC().loadPhoto(fileA);
      var140 = c;
      var10001 = "flow: an empty matte is DONE and tells the user to paint";
      if (var67.getC().getState().getCutout() === CutoutPhase.DONE) {
         val var78: java.lang.Iterable = var67.getSaid();
         if (var78 is java.util.Collection && (var78 as java.util.Collection).isEmpty()) {
            var10000 = false;
         } else {
            val var113: java.util.Iterator = var78.iterator();

            while (true) {
               if (!var113.hasNext()) {
                  var10000 = false;
                  break;
               }

               val var127: Said = var113.next() as Said;
               if (StringsKt.startsWith$default(var127.getText(), "Subjek tidak ditemukan", false, 2, null) && !var127.getError()) {
                  var10000 = true;
                  break;
               }
            }
         }

         var140 = c;
         var10001 = "flow: an empty matte is DONE and tells the user to paint";
         if (var10000) {
            var149 = true;
            break label395;
         }
      }

      var149 = false;
   }

   var140.check(
      var10001, var149, CollectionsKt.joinToString$default(var67.getSaid(), null, null, null, 0, null, PosterUiTestKt::flowChecks$lambda$5$1, 31, null)
   );
   gates = new ArrayList();
   r = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(gates, null) {
      int label;

      {
         super(3, `$completion`);
         this.$gates = `$gates`;
      }

      public final Object invokeSuspend(Object $result) {
         val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var2: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
               this.$gates.add(var2);
               val var10001: Continuation = this as Continuation;
               this.label = 1;
               var10000 = var2.await(var10001);
               if (var10000 === var6) {
                  return var6;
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

      public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
         return (new <anonymous constructor>(this.$gates, p3)).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function3, null, null, null, null, null, null, false, 2039, null);
   Checks.check$default(
      c, "flow: a new photo cancels the old job", r.getC().loadPhoto(fileA).isCancelled() && !r.getC().loadPhoto(fileB).isCancelled(), null, 4, null
   );
   val var155: PosterPhoto = r.getC().getState().getPhoto();
   Checks.check$default(
      c,
      "flow: the new photo is the one shown (60 x 40) and RUNNING",
      var155 != null && var155.getW() == 60 && r.getC().getState().getCutout() === CutoutPhase.RUNNING && r.getC().getLoading(),
      null,
      4,
      null
   );
   val var142: CompletableDeferred = CollectionsKt.last(gates) as CompletableDeferred;
   var var106: Int = 0;
   val var114: ByteArray = new byte[2400];

   for (; var106 < 2400; var106++) {
      var114[var106] = -1;
   }

   label356: {
      var142.complete(new Matte(60, 40, var114, "fake", 1L));
      if (r.getC().getState().getCutout() === CutoutPhase.DONE) {
         val var156: PosterPhoto = r.getC().getState().getPhoto();
         if (var156 != null && var156.getW() == 60 && !r.getC().getLoading()) {
            var149 = true;
            break label356;
         }
      }

      var149 = false;
   }

   Checks.check$default(c, "flow: the new photo gets DONE", var149, null, 4, null);
   gates = new ArrayList();
   r = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(gates, null) {
      int label;

      {
         super(3, `$completion`);
         this.$gates = `$gates`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var10000 = NonCancellable.INSTANCE as CoroutineContext;
               val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Matte>, Object>(this.$gates, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.$gates = `$gates`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var2: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                           this.$gates.add(var2);
                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           var10000 = var2.await(var10001);
                           if (var10000 === var6) {
                              return var6;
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
                     return (new <anonymous constructor>(this.$gates, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Matte> p2x) {
                     return (this.create(p1, p2x) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function2;
               val var10002: Continuation = this as Continuation;
               this.label = 1;
               var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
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

      public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
         return (new <anonymous constructor>(this.$gates, p3)).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function3, null, null, null, null, null, null, false, 2039, null);
   r.getC().loadPhoto(fileA);
   r.getC().loadPhoto(fileB);
   val var92: PosterPhoto = r.getC().getState().getPhoto();
   val var143: CompletableDeferred = gates.get(0) as CompletableDeferred;
   var var101: Int = 0;
   val var107: ByteArray = new byte[2000];

   for (; var101 < 2000; var101++) {
      var107[var101] = -1;
   }

   label343: {
      var143.complete(new Matte(40, 50, var107, "fake", 1L));
      if (r.getC().getState().getPhoto() === var92) {
         val var158: PosterPhoto = r.getC().getState().getPhoto();
         if (var158 != null && var158.getW() == 60 && r.getC().getState().getCutout() === CutoutPhase.RUNNING && r.getC().getLoading()) {
            var149 = true;
            break label343;
         }
      }

      var149 = false;
   }

   Checks.check$default(c, "flow: the late result of the OLD photo is dropped (still 60 x 40, still RUNNING)", var149, null, 4, null);
   val var144: CompletableDeferred = gates.get(1) as CompletableDeferred;
   var var102: Int = 0;
   val var108: ByteArray = new byte[2400];

   for (; var102 < 2400; var102++) {
      var108[var102] = -1;
   }

   label329: {
      var144.complete(new Matte(60, 40, var108, "fake", 1L));
      if (r.getC().getState().getCutout() === CutoutPhase.DONE) {
         val var160: PosterPhoto = r.getC().getState().getPhoto();
         if (var160 != null && var160.getW() == 60 && !r.getC().getLoading()) {
            var149 = true;
            break label329;
         }
      }

      var149 = false;
   }

   Checks.check$default(c, "flow: then the new photo finishes normally", var149, null, 4, null);
   gates = new ArrayList();
   r = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(gates, null) {
      int label;

      {
         super(3, `$completion`);
         this.$gates = `$gates`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var10000 = NonCancellable.INSTANCE as CoroutineContext;
               val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Matte>, Object>(this.$gates, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.$gates = `$gates`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var2: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                           this.$gates.add(var2);
                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           var10000 = var2.await(var10001);
                           if (var10000 === var6) {
                              return var6;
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
                     return (new <anonymous constructor>(this.$gates, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Matte> p2x) {
                     return (this.create(p1, p2x) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function2;
               val var10002: Continuation = this as Continuation;
               this.label = 1;
               var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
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

      public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
         return (new <anonymous constructor>(this.$gates, p3)).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function3, null, null, null, null, null, null, false, 2039, null);
   r.getC().loadPhoto(fileA);
   r.getC().removePhoto();
   Checks.check$default(
      c,
      "flow: 'Hapus foto' while cutting gives NONE and no photo",
      r.getC().getState().getPhoto() == null && r.getC().getState().getCutout() === CutoutPhase.NONE && !r.getC().getLoading(),
      null,
      4,
      null
   );
   val var145: CompletableDeferred = gates.get(0) as CompletableDeferred;
   var var93: Int = 0;
   it = new byte[2000];

   for (; var93 < 2000; var93++) {
      it[var93] = -1;
   }

   label305: {
      var145.complete(new Matte(40, 50, it, "fake", 1L));
      Checks.check$default(
         c,
         "flow: the result that arrives after 'Hapus foto' is dropped",
         r.getC().getState().getPhoto() == null && r.getC().getState().getCutout() === CutoutPhase.NONE,
         null,
         4,
         null
      );
      var71 = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
      var71.getC().loadPhoto(fileA);
      val shownx: PosterPhoto = var71.getC().getState().getPhoto();
      val var94: File = new File(fileA, "bad.jpg");
      FilesKt.writeText$default(var94, "this is not a picture", null, 2, null);
      var71.getC().loadPhoto(var94);
      if (var71.getC().getState().getPhoto() === shownx) {
         val var162: java.lang.String = var71.lastError();
         if (var162 != null && StringsKt.startsWith$default(var162, "Foto tidak bisa dibaca", false, 2, null) && !var71.getC().getLoading()) {
            var149 = true;
            break label305;
         }
      }

      var149 = false;
   }

   label293: {
      c.check("flow: an unreadable file keeps the old photo and shows the loader's message", var149, java.lang.String.valueOf(var71.lastError()));
      c.check(
         "flow: a missing file is told, not thrown",
         var71.lastError() == "Berkas foto tidak ditemukan." && var71.getC().loadPhoto(new File(fileA, "missing.png")).isCompleted(),
         java.lang.String.valueOf(var71.lastError())
      );
      var72 = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
      if (var72.getC().openFiles(CollectionsKt.listOf(new File[]{new File(fileA, "notes.txt"), fileB})) != null) {
         val var164: PosterPhoto = var72.getC().getState().getPhoto();
         if (var164 != null && var164.getW() == 60) {
            var149 = true;
            break label293;
         }
      }

      var149 = false;
   }

   label276: {
      Checks.check$default(c, "flow: a drop of [text, photo] loads the photo", var149, null, 4, null);
      Checks.check$default(
         c,
         "flow: a drop of a text file loads nothing and says 'Berkas itu bukan foto.'",
         var72.getC().openFiles(CollectionsKt.listOf(new File(fileA, "notes.txt"))) == null && var72.lastError() == "Berkas itu bukan foto.",
         null,
         4,
         null
      );
      var72.getC().openFiles(CollectionsKt.listOf(new File("huge.jpg")));
      Checks.check$default(c, "flow: a missing 'photo' in a drop is not a photo", var72.lastError() == "Berkas itu bukan foto.", null, 4, null);
      r = new Rig(
         0,
         Dispatchers.getIO(),
         CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
         null,
         PosterUiTestKt::flowChecks$lambda$11$0,
         null,
         null,
         null,
         null,
         null,
         false,
         2025,
         null
      );
      val var97: Long = System.nanoTime();
      val jobx: Job = r.getC().loadPhoto(fileA);
      val var118: Long = (System.nanoTime() - var97) / 1000000;
      c.check(
         "flow: loadPhoto returns at once while the decode runs elsewhere ($var118 ms)",
         var118 < 150L && r.getC().getState().getPhoto() == null && r.getC().getLoading(),
         "$var118 ms"
      );
      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(jobx, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$job = `$job`;
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: Job = this.$job;
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (var10000.join(var10001) === var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$job, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 1, null);
      if (r.getC().getState().getCutout() === CutoutPhase.DONE) {
         val var166: PosterPhoto = r.getC().getState().getPhoto();
         if (var166 != null && var166.getW() == 40 && !r.getC().getLoading()) {
            var149 = true;
            break label276;
         }
      }

      var149 = false;
   }

   Checks.check$default(c, "flow: the decode finishes in the background and the cut-out follows", var149, null, 4, null);
   val rxx: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, true, 1023, null);
   c.check(
      "covers: every song's cover and tint were asked for",
      rxx.getCoverCalls().size() == 5 && rxx.getC().getState().getCovers().size() == 5 && rxx.getC().getState().getTints().size() == 5,
      "${rxx.getCoverCalls().size()}/${rxx.getC().getState().getCovers().size()}/${rxx.getC().getState().getTints().size()}"
   );
   r = new Rig(0, null, null, null, null, null, null, null, null, null, false, 1023, null);
   Checks.check$default(
      c,
      "covers: songs with no cover url get no cover and nothing breaks",
      r.getC().getState().getCovers().isEmpty() && r.getC().getState().getSongs().size() == 5,
      null,
      4,
      null
   );
   rxx.getC().loadCovers();
   Checks.check$default(c, "covers: asking again does not load them twice", rxx.getCoverCalls().size() == 5, null, 4, null);
   val rxxx: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, true, 1023, null);
   rxxx.getC().loadPhoto(fileA);
   rxxx.getC().getState().setSelected(2);
   rxxx.getC().release();
   val var87: PosterState = rxxx.getC().getState();
   Checks.check$default(
      c,
      "leave: the photo, the mask, the covers, the songs and the selection are freed",
      var87.getPhoto() == null
         && var87.getCovers().isEmpty()
         && var87.getTints().isEmpty()
         && var87.getSongs().isEmpty()
         && var87.getPoses().isEmpty()
         && var87.getSelected() == -1
         && rxxx.getC().isReleased(),
      null,
      4,
      null
   );
   Checks.check$default(c, "leave: no job is left running", !rxxx.getC().getLoading(), null, 4, null);
   gates = new ArrayList();
   r = new Rig(0, null, null, (new Function3<File, Photo, Continuation<? super Matte>, Object>(gates, null) {
      int label;

      {
         super(3, `$completion`);
         this.$gates = `$gates`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10000: Any;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var10000 = NonCancellable.INSTANCE as CoroutineContext;
               val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Matte>, Object>(this.$gates, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.$gates = `$gates`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var2: CompletableDeferred = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                           this.$gates.add(var2);
                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           var10000 = var2.await(var10001);
                           if (var10000 === var6) {
                              return var6;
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
                     return (new <anonymous constructor>(this.$gates, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Matte> p2x) {
                     return (this.create(p1, p2x) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function2;
               val var10002: Continuation = this as Continuation;
               this.label = 1;
               var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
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

      public final Object invoke(File p1, Photo p2, Continuation<? super Matte> p3) {
         return (new <anonymous constructor>(this.$gates, p3)).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function3, null, null, null, null, null, null, false, 2039, null);
   r.getC().loadPhoto(fileA);
   r.getC().release();
   val var147: CompletableDeferred = gates.get(0) as CompletableDeferred;
   var var98: Int = 0;
   it = new byte[2000];

   for (; var98 < 2000; var98++) {
      it[var98] = -1;
   }

   var147.complete(new Matte(40, 50, it, "fake", 1L));
   Checks.check$default(
      c,
      "leave: a cut-out that finishes after leaving puts nothing back",
      r.getC().getState().getPhoto() == null && r.getC().getState().getCutout() === CutoutPhase.NONE,
      null,
      4,
      null
   );
   FilesKt.deleteRecursively(fileA);
}

private fun geometryChecks(c: Checks) {
   val g: PosterPhotoGeometry = PosterPhotoGeometry.INSTANCE;
   Checks.check$default(
      c,
      "geometry: scale at zoom 1 is 1.08 for 1000 x 2000",
      near$default(PosterPhotoGeometry.INSTANCE.scale(1000, 2000, 1.0F), 1.08F, 0.0F, 4, null) && near$default(g.scale(1000, 2000, 2.0F), 2.16F, 0.0F, 4, null),
      null,
      4,
      null
   );
   val centre: Pair = g.toPhoto(540.0F, 960.0F, 1000, 2000, 1.0F, 0.0F, 0.0F);
   c.check(
      "geometry: the poster's centre is the photo's centre",
      near$default((centre.getFirst() as java.lang.Number).floatValue(), 500.0F, 0.0F, 4, null)
         && near$default((centre.getSecond() as java.lang.Number).floatValue(), 1000.0F, 0.0F, 4, null),
      java.lang.String.valueOf(centre)
   );
   val corner: Pair = g.toPhoto(0.0F, 0.0F, 1000, 2000, 1.0F, 0.0F, 0.0F);
   c.check(
      "geometry: the poster's top-left corner is photo x 0, y 111.1 at zoom 1",
      near((corner.getFirst() as java.lang.Number).floatValue(), 0.0F, 0.05F) && near((corner.getSecond() as java.lang.Number).floatValue(), 111.11F, 0.05F),
      java.lang.String.valueOf(corner)
   );
   val z2: Pair = g.toPhoto(0.0F, 960.0F, 1000, 2000, 2.0F, 0.0F, 0.0F);
   c.check(
      "geometry: at zoom 2 the left edge of the poster is photo x 250",
      near((z2.getFirst() as java.lang.Number).floatValue(), 250.0F, 0.05F)
         && near$default((z2.getSecond() as java.lang.Number).floatValue(), 1000.0F, 0.0F, 4, null),
      java.lang.String.valueOf(z2)
   );
   val panned: Pair = g.toPhoto(640.0F, 910.0F, 1000, 2000, 1.0F, 100.0F, -50.0F);
   c.check(
      "geometry: a pan (100, -50) moves the photo's centre to the poster point (640, 910)",
      near$default((panned.getFirst() as java.lang.Number).floatValue(), 500.0F, 0.0F, 4, null)
         && near$default((panned.getSecond() as java.lang.Number).floatValue(), 1000.0F, 0.0F, 4, null),
      java.lang.String.valueOf(panned)
   );
   val z2p: Pair = g.toPhoto(856.0F, 802.0F, 1000, 2000, 2.0F, 100.0F, -50.0F);
   c.check(
      "geometry: zoom 2 and a pan: 216 and -108 poster pixels from the centre are 100 and -50 photo pixels",
      near((z2p.getFirst() as java.lang.Number).floatValue(), 600.0F, 0.05F) && near((z2p.getSecond() as java.lang.Number).floatValue(), 950.0F, 0.05F),
      java.lang.String.valueOf(z2p)
   );
   val wide: Pair = g.toPhoto(540.0F, 960.0F, 3000, 1000, 1.0F, 0.0F, 0.0F);
   Checks.check$default(
      c,
      "geometry: a wide photo is fitted by its height (scale 1.92)",
      near$default(g.scale(3000, 1000, 1.0F), 1.92F, 0.0F, 4, null)
         && near$default((wide.getFirst() as java.lang.Number).floatValue(), 1500.0F, 0.0F, 4, null)
         && near$default((wide.getSecond() as java.lang.Number).floatValue(), 500.0F, 0.0F, 4, null),
      null,
      4,
      null
   );
   var roundTrip: Boolean = true;

   for (Triple var23 : CollectionsKt.listOf(new Triple[]{new Triple(1.0F, 0.0F, 0.0F), new Triple(1.7F, 30.0F, -20.0F), new Triple(3.3F, -80.0F, 55.0F)})) {
      val keeps: Float = (var23.component1() as java.lang.Number).floatValue();
      val top: Float = (var23.component2() as java.lang.Number).floatValue();
      val bottom: Float = (var23.component3() as java.lang.Number).floatValue();
      val cx: Pair = g.toPhoto(333.0F, 777.0F, 1200, 1700, keeps, top, bottom);
      val cy: Pair = g.toPoster(
         (cx.getFirst() as java.lang.Number).floatValue(), (cx.getSecond() as java.lang.Number).floatValue(), 1200, 1700, keeps, top, bottom
      );
      if (!near((cy.getFirst() as java.lang.Number).floatValue(), 333.0F, 0.01F) || !near((cy.getSecond() as java.lang.Number).floatValue(), 777.0F, 0.01F)) {
         roundTrip = false;
      }
   }

   Checks.check$default(c, "geometry: photo -> poster -> photo returns to the same point at several zooms and pans", roundTrip, null, 4, null);
   val var22: Pair = g.maxPan(1000, 2000, 1.0F);
   Checks.check$default(
      c,
      "geometry: the pan limit is 0 across and 120 down for 1000 x 2000 at zoom 1, and grows with zoom",
      near$default((var22.getFirst() as java.lang.Number).floatValue(), 0.0F, 0.0F, 4, null)
         && near$default((var22.getSecond() as java.lang.Number).floatValue(), 120.0F, 0.0F, 4, null)
         && (g.maxPan(1000, 2000, 2.0F).getFirst() as java.lang.Number).floatValue() > 500.0F,
      null,
      4,
      null
   );
   val var24: Pair = PosterEdit.INSTANCE.clampPan(1000, 2000, 1.0F, 400.0F, -400.0F);
   c.check(
      "geometry: a pan beyond the photo is held at its edge",
      near$default((var24.getFirst() as java.lang.Number).floatValue(), 0.0F, 0.0F, 4, null)
         && near$default((var24.getSecond() as java.lang.Number).floatValue(), -120.0F, 0.0F, 4, null),
      java.lang.String.valueOf(var24)
   );
   var var25: Boolean = true;

   for (Pair var29 : CollectionsKt.listOf(new Pair[]{TuplesKt.to(540.0F, 960.0F), TuplesKt.to(700.0F, 400.0F), TuplesKt.to(200.0F, 1500.0F)})) {
      val var31: Float = (var29.component1() as java.lang.Number).floatValue();
      val var32: Float = (var29.component2() as java.lang.Number).floatValue();
      val var16: Triple = PosterEdit.INSTANCE.zoomedPhoto(2400, 3000, 1.3F, 20.0F, -30.0F, var31, var32, 1.0F);
      val z: Float = (var16.component1() as java.lang.Number).floatValue();
      val px: Float = (var16.component2() as java.lang.Number).floatValue();
      val py: Float = (var16.component3() as java.lang.Number).floatValue();
      val before: Pair = g.toPhoto(var31, var32, 2400, 3000, 1.3F, 20.0F, -30.0F);
      val after: Pair = g.toPhoto(var31, var32, 2400, 3000, z, px, py);
      if (z <= 1.3F
         || !near((before.getFirst() as java.lang.Number).floatValue(), (after.getFirst() as java.lang.Number).floatValue(), 0.5F)
         || !near((before.getSecond() as java.lang.Number).floatValue(), (after.getSecond() as java.lang.Number).floatValue(), 0.5F)) {
         var25 = false;
      }
   }

   Checks.check$default(c, "geometry: the wheel zooms toward the pointer (the point under it stays put)", var25, null, 4, null);
   Checks.check$default(
      c,
      "geometry: the photo zoom stays between 0.5 and 3",
      near$default(
            (PosterEdit.INSTANCE.zoomedPhoto(2400, 3000, 2.9F, 0.0F, 0.0F, 540.0F, 960.0F, 5.0F).getFirst() as java.lang.Number).floatValue(),
            3.0F,
            0.0F,
            4,
            null
         )
         && near$default(
            (PosterEdit.INSTANCE.zoomedPhoto(2400, 3000, 0.6F, 0.0F, 0.0F, 540.0F, 960.0F, -5.0F).getFirst() as java.lang.Number).floatValue(),
            0.5F,
            0.0F,
            4,
            null
         ),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "geometry: a card is sized in steps of 8 percent and kept between 0.3 and 1.8",
      near$default(PosterEdit.INSTANCE.sized(new CardPose(0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null), 1.0F).getScale(), 1.08F, 0.0F, 4, null)
         && PosterEdit.INSTANCE.sized(new CardPose(0.0F, 0.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null), 4.0F).getScale() == 1.8F
         && PosterEdit.INSTANCE.sized(new CardPose(0.0F, 0.0F, 0.35F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null), -4.0F).getScale() == 0.3F,
      null,
      4,
      null
   );
}

private fun pointerChecks(c: Checks) {
   var r: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   var s: PosterState = r.getC().getState();
   val top: CardPose = s.getPoses().get(4) as CardPose;
   r.getC().pointerDown(top.getX(), top.getY());
   c.check("cards: a press on a card selects it (the front-most one)", s.getSelected() == 4, java.lang.String.valueOf(s.getSelected()));
   r.getC().pointerMove(top.getX() + 50.0F, top.getY() - 30.0F);
   r.getC().pointerMove(top.getX() + 100.0F, top.getY() - 60.0F);
   r.getC().pointerUp();
   c.check(
      "cards: dragging moves the card by the pointer's distance",
      near$default((s.getPoses().get(4) as CardPose).getX(), top.getX() + 100.0F, 0.0F, 4, null)
         && near$default((s.getPoses().get(4) as CardPose).getY(), top.getY() - 60.0F, 0.0F, 4, null),
      java.lang.String.valueOf(s.getPoses().get(4))
   );
   r.getC().pointerMove(10.0F, 10.0F);
   Checks.check$default(
      c,
      "cards: moving without the button does not drag",
      near$default((s.getPoses().get(4) as CardPose).getX(), top.getX() + 100.0F, 0.0F, 4, null),
      null,
      4,
      null
   );
   r.getC().pointerDown(5.0F, 5.0F);
   Checks.check$default(c, "cards: a press on the background clears the selection", s.getSelected() == -1, null, 4, null);
   r.getC().pointerUp();
   r.getC().pointerDown((s.getPoses().get(0) as CardPose).getX(), (s.getPoses().get(0) as CardPose).getY());
   r.getC().pointerMove(-5000.0F, 99999.0F);
   r.getC().pointerUp();
   c.check(
      "cards: a card cannot be dragged far off the poster",
      (s.getPoses().get(0) as CardPose).getX() >= -120.0F && (s.getPoses().get(0) as CardPose).getY() <= 2040.0F,
      java.lang.String.valueOf(s.getPoses().get(0))
   );
   r.getC().selectCard(4);
   val base4: Float = (s.getPoses().get(4) as CardPose).getScale();
   r.getC().wheel(0.0F, 0.0F, 2.0F);
   c.check(
      "cards: the wheel sizes the selected card",
      near((s.getPoses().get(4) as CardPose).getScale(), base4 * 1.08F * 1.08F, 0.001F),
      java.lang.String.valueOf((s.getPoses().get(4) as CardPose).getScale())
   );
   r.getC().wheel(0.0F, 0.0F, -100.0F);
   Checks.check$default(c, "cards: the size stops at 0.3", (s.getPoses().get(4) as CardPose).getScale() == 0.3F, null, 4, null);
   val before: CardPose = s.getPoses().get(1) as CardPose;
   r.getC().resetCard(4);
   Checks.check$default(
      c,
      "cards: 'Atur ulang kartu' puts the card back where the arrangement had it",
      s.getPoses().get(4) == PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 5).get(4) && s.getPoses().get(1) == before,
      null,
      4,
      null
   );
   s.applyLayout(PosterLayout.DERET);
   Checks.check$default(
      c,
      "cards: a new arrangement puts every card in its ready-made place and clears the selection",
      s.getPoses().toList() == PosterLayouts.INSTANCE.poses(PosterLayout.DERET, 5) && s.getSelected() == -1,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "cards: the front-most card wins where two overlap",
      PosterEdit.INSTANCE
            .hitCard(
               CollectionsKt.listOf(
                  new CardPose[]{
                     new CardPose(500.0F, 900.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null),
                     new CardPose(520.0F, 900.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null)
                  }
               ),
               510.0F,
               900.0F
            )
         == 1,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "cards: a point outside every card hits none",
      PosterEdit.INSTANCE.hitCard(PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 5), 5.0F, 5.0F) == -1,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "cards: a turned card is hit where it is, not where its unturned box was",
      PosterEdit.INSTANCE.inside(new CardPose(500.0F, 900.0F, 1.0F, 90.0F, 0.0F, 0.0F, 0.0F, 112, null), 800.0F, 900.0F)
         && !PosterEdit.INSTANCE.inside(new CardPose(500.0F, 900.0F, 1.0F, 90.0F, 0.0F, 0.0F, 0.0F, 112, null), 500.0F, 1200.0F),
      null,
      4,
      null
   );
   r = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   solidPhoto(r, 1000, 2000);
   s = r.getC().getState();
   r.getC().pointerDown(5.0F, 5.0F);
   r.getC().pointerMove(65.0F, -55.0F);
   r.getC().pointerUp();
   c.check(
      "photo: dragging the background pans the photo, held inside its edges (x 0, y -60)",
      near$default(s.getPhotoPanX(), 0.0F, 0.0F, 4, null) && near$default(s.getPhotoPanY(), -60.0F, 0.0F, 4, null),
      "${s.getPhotoPanX()} ${s.getPhotoPanY()}"
   );
   r.getC().pointerDown(5.0F, 5.0F);
   r.getC().pointerMove(5.0F, -2000.0F);
   r.getC().pointerUp();
   c.check(
      "photo: the pan stops at the photo's edge (-120)", near$default(s.getPhotoPanY(), -120.0F, 0.0F, 4, null), java.lang.String.valueOf(s.getPhotoPanY())
   );
   r.getC().wheel(540.0F, 960.0F, 3.0F);
   c.check(
      "photo: with no card selected the wheel zooms the photo", s.getPhotoZoom() > 1.2F && s.getSelected() == -1, java.lang.String.valueOf(s.getPhotoZoom())
   );
   r.getC().resetPhotoView();
   Checks.check$default(
      c, "photo: 'Atur ulang foto' puts zoom and pan back", s.getPhotoZoom() == 1.0F && s.getPhotoPanX() == 0.0F && s.getPhotoPanY() == 0.0F, null, 4, null
   );
   r = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   r.getC().pointerDown(5.0F, 5.0F);
   r.getC().pointerMove(100.0F, 100.0F);
   r.getC().pointerUp();
   r.getC().wheel(540.0F, 960.0F, 3.0F);
   Checks.check$default(
      c,
      "photo: with no photo, the background does nothing and the wheel does nothing",
      r.getC().getState().getPhotoPanX() == 0.0F && r.getC().getState().getPhotoZoom() == 1.0F,
      null,
      4,
      null
   );
}

private fun songChecks(c: Checks) {
   val r: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   val s: PosterState = r.getC().getState();
   var posesBefore: java.lang.Iterable = s.getSongs() as java.lang.Iterable;
   var st: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(posesBefore, 10));

   for (Object item$iv$iv : $this$map$iv) {
      st.add((`item$iv$iv` as PosterSong).getId());
   }

   val ids: java.util.List = st as java.util.List;
   r.getC().moveSong(1, -1);
   posesBefore = s.getSongs() as java.lang.Iterable;
   st = new ArrayList(CollectionsKt.collectionSizeOrDefault(posesBefore, 10));

   for (Object item$iv$iv : $this$map$iv) {
      st.add((var39 as PosterSong).getId());
   }

   Checks.check$default(
      c,
      "songs: 'Naik' swaps a song with the one above",
      st as java.util.List
         == CollectionsKt.listOf(
            new java.lang.String[]{
               (java.lang.String)ids.get(1),
               (java.lang.String)ids.get(0),
               (java.lang.String)ids.get(2),
               (java.lang.String)ids.get(3),
               (java.lang.String)ids.get(4)
            }
         ),
      null,
      4,
      null
   );
   r.getC().moveSong(0, -1);
   r.getC().moveSong(4, 1);
   posesBefore = s.getSongs() as java.lang.Iterable;
   st = new ArrayList(CollectionsKt.collectionSizeOrDefault(posesBefore, 10));

   for (Object item$iv$iv : $this$map$iv) {
      st.add((var40 as PosterSong).getId());
   }

   Checks.check$default(
      c,
      "songs: the first cannot go up and the last cannot go down",
      st as java.util.List
         == CollectionsKt.listOf(
            new java.lang.String[]{
               (java.lang.String)ids.get(1),
               (java.lang.String)ids.get(0),
               (java.lang.String)ids.get(2),
               (java.lang.String)ids.get(3),
               (java.lang.String)ids.get(4)
            }
         ),
      null,
      4,
      null
   );
   s.setSelected(1);
   r.getC().moveSong(1, 1);
   Checks.check$default(
      c, "songs: the selection follows its song", s.getSelected() == 2 && (s.getSongs().get(2) as PosterSong).getId() == ids.get(0), null, 4, null
   );
   Checks.check$default(c, "songs: moving songs leaves the cards in their places", s.getPoses().toList() == s.getPoses().toList(), null, 4, null);
   r.getC().removeSong(0);
   Checks.check$default(c, "songs: 'Hapus' removes the song and its card (4 and 4)", s.getSongs().size() == 4 && s.getPoses().size() == 4, null, 4, null);
   Checks.check$default(
      c,
      "songs: with no card moved by hand, the rest take the ready-made places for 4 cards",
      s.getPoses().toList() == PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 4) && s.getSelected() == -1,
      null,
      4,
      null
   );
   val var23: Byte = 10;

   for (int rr = 0; rr < var23; rr++) {
      r.getC().removeSong(0);
   }

   Checks.check$default(c, "songs: at least one song stays", s.getSongs().size() == 1 && s.getPoses().size() == 1, null, 4, null);
   var var25: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, true, 1023, null);
   val var34: java.lang.String = (var25.getC().getState().getSongs().get(0) as PosterSong).getId();
   var25.getC().removeSong(0);
   Checks.check$default(
      c,
      "songs: removing a song drops its cover",
      !(var25.getC().getState().getCovers() as java.util.Map).containsKey(var34) && !(var25.getC().getState().getTints() as java.util.Map).containsKey(var34),
      null,
      4,
      null
   );
   var25 = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   val var30: PosterState = var25.getC().getState();
   val var35: CardPose = var30.getPoses().get(3) as CardPose;
   var25.getC().pointerDown(var35.getX(), var35.getY());
   var25.getC().pointerMove(var35.getX() + 30.0F, var35.getY() + 30.0F);
   var25.getC().pointerUp();
   val var38: java.util.List = var30.getPoses().toList();
   var25.getC().selectCard(4);
   var25.getC().removeSong(0);
   c.check(
      "songs: after a card was moved by hand, removing a song leaves the other cards where they are",
      var30.getPoses().toList() == CollectionsKt.drop(var38, 1) && var30.getSelected() == 3,
      java.lang.String.valueOf(var30.getSelected())
   );
}

private fun exportChecks(c: Checks) {
   val name: java.lang.String = PosterExport.INSTANCE.defaultFileName();
   Checks.check$default(
      c,
      "save: the file name has the form Auralys-Poster-20261108-193045.png ($name)",
      PosterFiles.INSTANCE.isPosterFileName(name)
         && !PosterFiles.INSTANCE.isPosterFileName("poster.png")
         && !PosterFiles.INSTANCE.isPosterFileName("Auralys-Poster-1.png"),
      null,
      4,
      null
   );
   var pictures: Rig = new Rig(
      0,
      Dispatchers.getIO(),
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
      null,
      null,
      null,
      null,
      null,
      null,
      null,
      false,
      2041,
      null
   );
   val ok: Job = pictures.getC().save();
   BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ok, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$job = `$job`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: Job = this.$job;
               if (this.$job == null) {
                  return null;
               }

               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (var10000.join(var10001) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$job, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 1, null);
   var r: Array<Any> = pictures.getSaveDir().listFiles();
   var var10000: Function0 = r;
   if (r == null) {
      var10000 = new File[0];
   }

   var var39: Boolean;
   label203: {
      if (((Object[])var10000).length == 1) {
         val var10002: PosterFiles = PosterFiles.INSTANCE;
         val var10003: java.lang.String = ((Object[])var10000)[0].getName();
         if (var10002.isPosterFileName(var10003) && ((Object[])var10000)[0].length() == 64L) {
            var39 = true;
            break label203;
         }
      }

      var39 = false;
   }

   c.check(
      "save: one file is written into the folder under a poster name",
      var39,
      ArraysKt.joinToString$default(var10000, null, null, null, 0, null, PosterUiTestKt::exportChecks$lambda$0$0, 31, null)
   );
   r = CollectionsKt.lastOrNull(pictures.getSaid()) as Said;
   Checks.check$default(
      c,
      "save: the toast says 'Poster tersimpan' with a 'Buka folder' button",
      (if (r != null) r.getText() else null) == "Poster tersimpan" && !r.getError() && r.getLabel() == "Buka folder" && r.getAction() != null,
      null,
      4,
      null
   );
   if (r != null) {
      var10000 = r.getAction();
      if (var10000 != null) {
         var10000.invoke();
      }
   }

   val var40: File = CollectionsKt.singleOrNull(pictures.getOpened()) as File;
   val var41: java.lang.String = if (var40 != null) var40.getName() else null;
   val var46: File = ArraysKt.firstOrNull(var10000) as File;
   Checks.check$default(c, "save: the button opens the folder with that file selected", var41 == (if (var46 != null) var46.getName() else null), null, 4, null);
   Checks.check$default(c, "save: the button is free again afterwards", pictures.getC().getExporting() === ExportJob.NONE, null, 4, null);
   FilesKt.deleteRecursively(pictures.getSaveDir());
   val var17: CountDownLatch = new CountDownLatch(1);
   val rx: Rig = new Rig(
      0,
      Dispatchers.getIO(),
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
      null,
      null,
      PosterUiTestKt::exportChecks$lambda$1$0,
      null,
      null,
      null,
      null,
      false,
      2009,
      null
   );
   val var28: Job = rx.getC().save();
   Checks.check$default(c, "save: while it runs, 'Simpan' shows as busy", rx.getC().getExporting() === ExportJob.SAVE, null, 4, null);
   Checks.check$default(c, "save: a second Simpan and a Salin are ignored while it runs", rx.getC().save() == null && rx.getC().copy() == null, null, 4, null);
   var17.countDown();
   BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var28, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$first = `$first`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: Job = this.$first;
               if (this.$first == null) {
                  return null;
               }

               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (var10000.join(var10001) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$first, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 1, null);
   var `$this$orEmpty$ivx`: Array<Any> = rx.getSaveDir().listFiles();
   var var42: Any = `$this$orEmpty$ivx`;
   if (`$this$orEmpty$ivx` == null) {
      var42 = new File[0];
   }

   label167: {
      Checks.check$default(c, "save: only one file was written", ((Object[])var42).length == 1 && rx.getC().getExporting() === ExportJob.NONE, null, 4, null);
      FilesKt.deleteRecursively(rx.getSaveDir());
      pictures = new Rig(
         0,
         Dispatchers.getIO(),
         CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
         null,
         null,
         PosterUiTestKt::exportChecks$lambda$2$0,
         null,
         null,
         null,
         null,
         false,
         2009,
         null
      );
      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(pictures, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$r = `$r`;
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: Job = this.$r.getC().save();
                  if (var10000 == null) {
                     return null;
                  }

                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (var10000.join(var10001) === var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$r, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 1, null);
      c.check(
         "save: a failing export is an error toast and the buttons come back",
         pictures.lastError() == "Poster tidak bisa disimpan." && pictures.getC().getExporting() === ExportJob.NONE,
         java.lang.String.valueOf(pictures.lastError())
      );
      pictures = new Rig(
         0,
         Dispatchers.getIO(),
         CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
         null,
         null,
         PosterUiTestKt::exportChecks$lambda$3$0,
         null,
         null,
         null,
         null,
         false,
         2009,
         null
      );
      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(pictures, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$r = `$r`;
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: Job = this.$r.getC().save();
                  if (var10000 == null) {
                     return null;
                  }

                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (var10000.join(var10001) === var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$r, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 1, null);
      if (pictures.lastError() == "Poster tidak bisa disimpan.") {
         ok = pictures.getSaveDir().listFiles();
         var var43: Any = ok;
         if (ok == null) {
            var43 = new File[0];
         }

         if (((Object[])var43).length == 0) {
            var39 = true;
            break label167;
         }
      }

      var39 = false;
   }

   Checks.check$default(c, "save: an exporter that writes nothing is an error, not a silent empty file", var39, null, 4, null);
   val var20: ObjectRef = new ObjectRef();
   val var25: ByteArray = pngBytes(30, 20);
   val rxx: Rig = new Rig(
      0,
      Dispatchers.getIO(),
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
      null,
      null,
      null,
      PosterUiTestKt::exportChecks$lambda$4$0,
      PosterUiTestKt::exportChecks$lambda$4$1,
      null,
      null,
      false,
      1849,
      null
   );
   BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(rxx, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$r = `$r`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: Job = this.$r.getC().copy();
               if (var10000 == null) {
                  return null;
               }

               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (var10000.join(var10001) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$r, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 1, null);
   Checks.check$default(
      c,
      "copy: the PNG goes to the clipboard and the toast says 'Gambar disalin'",
      var20.element === var25
         && (CollectionsKt.last(rxx.getSaid()) as Said).getText() == "Gambar disalin"
         && !(CollectionsKt.last(rxx.getSaid()) as Said).getError()
         && rxx.getC().getExporting() === ExportJob.NONE,
      null,
      4,
      null
   );
   `$this$orEmpty$ivx` = new Rig(
      0,
      Dispatchers.getIO(),
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
      null,
      null,
      null,
      PosterUiTestKt::exportChecks$lambda$4$2,
      PosterUiTestKt::exportChecks$lambda$4$3,
      null,
      null,
      false,
      1849,
      null
   );
   BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$this$orEmpty$ivx`, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$busy = `$busy`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: Job = this.$busy.getC().copy();
               if (var10000 == null) {
                  return null;
               }

               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (var10000.join(var10001) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$busy, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 1, null);
   val var45: java.lang.String = `$this$orEmpty$ivx`.lastError();
   Checks.check$default(
      c,
      "copy: a busy clipboard is told as an error",
      var45 != null && StringsKt.startsWith$default(var45, "Gambar tidak bisa disalin", false, 2, null),
      null,
      4,
      null
   );
   val var36: Rig = new Rig(
      0,
      Dispatchers.getIO(),
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)),
      null,
      null,
      null,
      null,
      PosterUiTestKt::exportChecks$lambda$4$4,
      null,
      null,
      false,
      1913,
      null
   );
   BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var36, null) {
      int label;

      {
         super(2, `$completionx`);
         this.$broken = `$broken`;
      }

      public final Object invokeSuspend(Object $result) {
         val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               val var10000: Job = this.$broken.getC().copy();
               if (var10000 == null) {
                  return null;
               }

               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (var10000.join(var10001) === var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure(`$result`);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
         return (new <anonymous constructor>(this.$broken, `$completion`)) as Continuation<Unit>;
      }

      public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
         return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
      }
   }) as Function2, 1, null);
   Checks.check$default(
      c,
      "copy: a failing render is an error toast and the buttons come back",
      var36.lastError() == "Gambar tidak bisa disalin." && var36.getC().getExporting() === ExportJob.NONE,
      null,
      4,
      null
   );
   val var21: ObjectRef = new ObjectRef();
   Checks.check$default(
      c,
      "copy: the PNG is decoded to an opaque RGB picture for the clipboard",
      PosterFiles.INSTANCE.copyPng(pngBytes(30, 20), PosterUiTestKt::exportChecks$lambda$5$0)
         && var21.element as BufferedImage != null
         && (var21.element as BufferedImage).getWidth() == 30
         && var21.element as BufferedImage != null
         && (var21.element as BufferedImage).getHeight() == 20
         && var21.element as BufferedImage != null
         && (var21.element as BufferedImage).getType() == 1,
      null,
      4,
      null
   );
   var var31: Int = 0;
   val var34: ByteArray = new byte[10];

   for (; var31 < 10; var31++) {
      var34[var31] = 3;
   }

   Checks.check$default(
      c,
      "copy: bytes that are not a PNG give false, not an exception",
      !PosterFiles.INSTANCE.copyPng(var34, PosterUiTestKt::exportChecks$lambda$5$1)
         && !PosterFiles.INSTANCE.copyPng(new byte[0], PosterUiTestKt::exportChecks$lambda$5$2),
      null,
      4,
      null
   );
   val var22: File = KnownFolders.INSTANCE.pictures();
   Checks.check$default(c, "save: Pictures is found (${var22.getPath()}); the poster goes to its Auralys folder", var22.isDirectory(), null, 4, null);
}

private fun photoOpsChecks(c: Checks) {
   val w: Int = 4;
   val h: Int = 3;
   var mask: Int = 0;
   var orig: Int = 4 * 3;

   val src: IntArray;
   for (src = new int[4 * 3]; mask < orig; mask++) {
      src[mask] = -16777216 or mask * 10;
   }

   val px: IntArray = src;
   orig = 0;
   val var31: Int = 4 * 3;

   val r: ByteArray;
   for (r = new byte[4 * 3]; orig < var31; orig++) {
      r[orig] = (byte)(orig * 20);
   }

   val var28: ByteArray = r;
   var var32: Int = 0;
   val var34: Int = 4 * 3;

   val moved: ByteArray;
   for (moved = new byte[4 * 3]; var32 < var34; var32++) {
      moved[var32] = (byte)(var32 * 20 + 1);
   }

   val var30: ByteArray = moved;
   val var33: PosterPhoto = photoOpsChecks$make(4, 3, src, moved, r);
   val var35: PosterPhoto = PosterPhotoOps.INSTANCE.rotateRight(var33);
   Checks.check$default(c, "rotate: the width and the height swap (4 x 3 becomes 3 x 4)", var35.getW() == 3 && var35.getH() == 4, null, 4, null);
   var var36: Boolean = true;

   for (int y = 0; y < h; y++) {
      for (int x = 0; x < w; x++) {
         if (var35.getPhoto().getArgb()[flipped * h + (h - 1 - m)] != px[m * w + flipped]
            || var35.getAlpha()[flipped * h + (h - 1 - m)] != var28[m * w + flipped]
            || var35.originalMask()[flipped * h + (h - 1 - m)] != var30[m * w + flipped]) {
            var36 = false;
         }
      }
   }

   Checks.check$default(c, "rotate: every pixel, its mask and the cut-out's own mask move together, a quarter turn clockwise", var36, null, 4, null);
   Checks.check$default(c, "rotate: the top-left pixel ends in the top-right corner", var35.getPhoto().getArgb()[h - 1] == px[0], null, 4, null);
   Checks.check$default(
      c, "rotate: the photo it came from is left as it was", photoOpsChecks$same(var33, photoOpsChecks$make(w, h, px, var30, var28)), null, 4, null
   );
   Checks.check$default(
      c,
      "rotate: four quarter turns give the original back",
      photoOpsChecks$same(PosterPhotoOps.INSTANCE.rotateRight(PosterPhotoOps.INSTANCE.rotateRight(PosterPhotoOps.INSTANCE.rotateRight(var35))), var33),
      null,
      4,
      null
   );
   val var37: PosterPhoto = PosterPhotoOps.INSTANCE.mirror(var33);
   var var38: Boolean = var37.getW() == w && var37.getH() == h;

   for (int y = 0; y < h; y++) {
      for (int xx = 0; xx < w; xx++) {
         if (var37.getPhoto().getArgb()[var39 * w + (w - 1 - xx)] != px[var39 * w + xx]
            || var37.getAlpha()[var39 * w + (w - 1 - xx)] != var28[var39 * w + xx]
            || var37.originalMask()[var39 * w + (w - 1 - xx)] != var30[var39 * w + xx]) {
            var38 = false;
         }
      }
   }

   Checks.check$default(c, "mirror: left and right swap for the pixels, the mask and the cut-out's own mask", var38, null, 4, null);
   Checks.check$default(c, "mirror: twice gives the original back", photoOpsChecks$same(PosterPhotoOps.INSTANCE.mirror(var37), var33), null, 4, null);
   var var43: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   val var46: Int = 400;
   val f: ByteArray = new byte[400 * 300];

   for (int y = 40; y < 60; y++) {
      for (int xxx = 30; xxx < 50; xxx++) {
         f[p * var46 + xxx] = -1;
      }
   }

   var var52: Int = 0;
   val ly: Int = var46 * 300;

   val before: IntArray;
   for (before = new int[bw * 300]; var52 < ly; var52++) {
      before[var52] = -16777216;
   }

   var var60: Boolean;
   label206: {
      val var10000: Photo = new Photo(var46, 300, before);
      val var10001: ByteArray = Arrays.copyOf(f, f.length);
      val var50: PosterPhoto = new PosterPhoto(var10000, var10001);
      var43.getC().getState().setPhoto(var50);
      var43.getC().getState().setCutout(CutoutPhase.DONE);
      var43.getC().rotatePhoto();
      val var58: PosterPhoto = var43.getC().getState().getPhoto();
      Checks.check$default(
         c,
         "rotate: the controller swaps the photo for the turned one (300 x 400)",
         var58 != var50 && var58.getW() == 300 && var58.getH() == var46,
         null,
         4,
         null
      );
      Checks.check$default(
         c, "rotate: the marker's pixels are where the turn puts them", alphaAt(var58, 250, 40) == 255 && alphaAt(var58, 40, 50) == 0, null, 4, null
      );
      var43.getC().mirrorPhoto();
      val var59: PosterPhoto = var43.getC().getState().getPhoto();
      Checks.check$default(
         c,
         "mirror: the controller mirrors the marker (x 250 becomes 49)",
         var59.getW() == var58.getW() && alphaAt(var59, var59.getW() - 1 - 250, 40) == 255 && alphaAt(var59, 250, 40) == 0,
         null,
         4,
         null
      );
      var43.getC().getState().setCutout(CutoutPhase.RUNNING);
      val var57: PosterPhoto = var43.getC().getState().getPhoto();
      var43.getC().rotatePhoto();
      var43.getC().mirrorPhoto();
      Checks.check$default(
         c,
         "rotate: while the cut-out is still being made, nothing turns (its mask would not fit)",
         var43.getC().getState().getPhoto() === var57 && !var43.getC().getCanEditPhoto(),
         null,
         4,
         null
      );
      var43 = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
      solidPhoto(var43, 1000, 2000);
      var43.getC().getState().setPhotoPanY(100.0F);
      var43.getC().rotatePhoto();
      if (near$default(var43.getC().getState().getPhotoPanY(), 0.0F, 0.0F, 4, null)) {
         val var10002: PosterPhoto = var43.getC().getState().getPhoto();
         if (var10002.getW() == 2000) {
            var60 = true;
            break label206;
         }
      }

      var60 = false;
   }

   c.check(
      "rotate: the pan is held inside what the turned photo allows (y was 100, the turned photo has no room up or down)",
      var60,
      java.lang.String.valueOf(var43.getC().getState().getPhotoPanY())
   );
   var43 = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   solidPhoto(var43, 1000, 2000);
   val var47: PosterState = var43.getC().getState();
   Checks.check$default(c, "size: the limits are 50 and 300 percent", true, null, 4, null);
   var43.getC().setZoom(10.0F);
   Checks.check$default(c, "size: the slider cannot go above 300 percent", var47.getPhotoZoom() == 3.0F, null, 4, null);
   var43.getC().setZoom(0.1F);
   Checks.check$default(c, "size: or below 50 percent", var47.getPhotoZoom() == 0.5F, null, 4, null);
   var43.getC().wheel(540.0F, 960.0F, -50.0F);
   Checks.check$default(c, "size: the wheel stops at 50 percent too", var47.getPhotoZoom() == 0.5F, null, 4, null);
   var43.getC().wheel(540.0F, 960.0F, 50.0F);
   Checks.check$default(c, "size: and at 300 percent", var47.getPhotoZoom() == 3.0F, null, 4, null);
   var43.getC().setZoom(2.0F);
   var43.getC().setPan(50.0F, -30.0F);
   var43.getC().setZoom(3.0F);
   c.check(
      "size: the shift grows with the size so the same part stays in view",
      near(var47.getPhotoPanX(), 75.0F, 0.01F) && near(var47.getPhotoPanY(), -45.0F, 0.01F),
      "${var47.getPhotoPanX()} ${var47.getPhotoPanY()}"
   );
   val var48: Float = PosterEdit.INSTANCE.fitZoom(1000, 2000);
   c.check("fit: 'Muat penuh' for 1000 x 2000 is 0.889 (the whole height, 1920, fits)", near(var48, 0.8889F, 0.001F), java.lang.String.valueOf(var48));
   var43.getC().fitWhole();
   val var49: Float = PosterPhotoGeometry.INSTANCE.scale(1000, 2000, var47.getPhotoZoom());
   c.check(
      "fit: at that size the whole photo is inside the poster and touches it on one side",
      (float)1000 * var49 <= 1080.5F && (float)2000 * var49 <= 1920.5F && near((float)2000 * var49, 1920.0F, 0.5F),
      "${(float)1000 * var49} x ${(float)2000 * var49}"
   );
   Checks.check$default(c, "fit: and it is put in the middle", var47.getPhotoPanX() == 0.0F && var47.getPhotoPanY() == 0.0F, null, 4, null);
   Checks.check$default(
      c,
      "fit: a photo as wide as the poster fits at 1 (1080 x 1920 gives 1)",
      near$default(PosterEdit.INSTANCE.fitZoom(1080, 1920), 1.0F, 0.0F, 4, null) && near$default(PosterEdit.INSTANCE.fitZoom(540, 960), 1.0F, 0.0F, 4, null),
      null,
      4,
      null
   );
   Checks.check$default(c, "fit: a very wide photo is held to the 50 percent limit", PosterEdit.INSTANCE.fitZoom(3000, 1000) == 0.5F, null, 4, null);
   var43.getC().setZoom(0.5F);
   var43.getC().setPan(1000.0F, -1000.0F);
   c.check(
      "move: a half-size photo moves freely inside the poster (270 across, 420 up)",
      near$default(var47.getPhotoPanX(), 270.0F, 0.0F, 4, null) && near$default(var47.getPhotoPanY(), -420.0F, 0.0F, 4, null),
      "${var47.getPhotoPanX()} ${var47.getPhotoPanY()}"
   );
   var43.getC().setZoom(1.0F);
   var43.getC().setPan(500.0F, 500.0F);
   c.check(
      "move: a photo that covers the poster cannot show an empty edge (x 0, y 120)",
      near$default(var47.getPhotoPanX(), 0.0F, 0.0F, 4, null) && near$default(var47.getPhotoPanY(), 120.0F, 0.0F, 4, null),
      "${var47.getPhotoPanX()} ${var47.getPhotoPanY()}"
   );
   var43.getC().setZoom(2.0F);
   var43.getC().setPan(40.0F, 40.0F);
   var43.getC().fillScreen();
   Checks.check$default(
      c,
      "fill: 'Isi layar' is zoom 1 and the middle",
      var47.getPhotoZoom() == 1.0F && var47.getPhotoPanX() == 0.0F && var47.getPhotoPanY() == 0.0F,
      null,
      4,
      null
   );
   val var51: Pair = PosterEdit.INSTANCE.panLimit(1000, 2000, 1.0F);
   Checks.check$default(
      c,
      "move: the slider range at zoom 1 is 0 across and 120 up and down",
      near$default((var51.component1() as java.lang.Number).floatValue(), 0.0F, 0.0F, 4, null)
         && near$default((var51.component2() as java.lang.Number).floatValue(), 120.0F, 0.0F, 4, null),
      null,
      4,
      null
   );
}

private fun fxChecks(c: Checks) {
   val s0: PosterState = new PosterState();
   Checks.check$default(
      c,
      "efek: a new poster starts as the Sinema look",
      s0.getPreset() === PosterFxPreset.SINEMA && s0.getGrade() === PosterGrade.HANGAT && s0.getFxLeak() == 0.7F && s0.getFxRim() == 0.8F,
      null,
      4,
      null
   );
   val s: PosterState = new PosterState();
   val presets: java.util.List = CollectionsKt.listOf(new PosterFxPreset[]{PosterFxPreset.SINEMA, PosterFxPreset.FILM, PosterFxPreset.BERSIH});

   for (PosterFxPreset p : presets) {
      PosterFxEdit.INSTANCE.setPreset(s, var5);
      Checks.check$default(c, "efek: the preset ${var5.getLabel()} lights its own chip", s.getPreset() === var5, null, 4, null);
   }

   PosterFxEdit.INSTANCE.setPreset(s, PosterFxPreset.BERSIH);
   Checks.check$default(c, "efek: Bersih is the natural grade and has no streak", s.getGrade() === PosterGrade.ASLI && s.getFxStreak() == 0.0F, null, 4, null);
   PosterFxEdit.INSTANCE.setPreset(s, PosterFxPreset.SINEMA);
   PosterFxEdit.INSTANCE.setSlider(s, FxSlider.LEAK, 0.3F);
   Checks.check$default(
      c,
      "efek: moving a slider by hand sets the value and clears the preset",
      near$default(s.getFxLeak(), 0.3F, 0.0F, 4, null) && s.getPreset() == null,
      null,
      4,
      null
   );
   PosterFxEdit.INSTANCE.setPreset(s, PosterFxPreset.FILM);
   PosterFxEdit.INSTANCE.setGrade(s, PosterGrade.DINGIN);
   Checks.check$default(
      c,
      "efek: choosing a grade by hand clears the preset and keeps the sliders",
      s.getGrade() === PosterGrade.DINGIN && s.getPreset() == null && near$default(s.getFxGrain(), 0.5F, 0.0F, 4, null),
      null,
      4,
      null
   );
   PosterFxEdit.INSTANCE.setPreset(s, PosterFxPreset.SINEMA);
   Checks.check$default(
      c,
      "efek: a preset after hand changes brings its whole look back and lights its chip",
      s.getPreset() === PosterFxPreset.SINEMA
         && s.getGrade() === PosterGrade.HANGAT
         && near$default(s.getFxStreak(), 0.6F, 0.0F, 4, null)
         && near$default(s.getFxLeak(), 0.7F, 0.0F, 4, null),
      null,
      4,
      null
   );
   PosterFxEdit.INSTANCE.setSlider(s, FxSlider.GRAIN, 5.0F);
   PosterFxEdit.INSTANCE.setSlider(s, FxSlider.BLOOM, -2.0F);
   Checks.check$default(c, "efek: a slider is held to 0..1", s.getFxGrain() == 1.0F && s.getFxBloom() == 0.0F, null, 4, null);
   var var18: Boolean = true;

   for (FxSlider sl : FxSlider.getEntries()) {
      PosterFxEdit.INSTANCE.setSlider(s, rig, 0.42F);
      if (!near$default(PosterFxEdit.INSTANCE.value(s, rig), 0.42F, 0.0F, 4, null)) {
         var18 = false;
      }
   }

   Checks.check$default(
      c,
      "efek: each of the six sliders reads and writes its own field",
      var18
         && near$default(s.getFxLeak(), 0.42F, 0.0F, 4, null)
         && near$default(s.getFxStreak(), 0.42F, 0.0F, 4, null)
         && near$default(s.getFxSparkle(), 0.42F, 0.0F, 4, null)
         && near$default(s.getFxBloom(), 0.42F, 0.0F, 4, null)
         && near$default(s.getFxGrain(), 0.42F, 0.0F, 4, null)
         && near$default(s.getFxRim(), 0.42F, 0.0F, 4, null),
      null,
      4,
      null
   );
   var var20: java.lang.Iterable = FxSlider.getEntries() as java.lang.Iterable;
   var before: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10));

   for (Object item$iv$iv : var20) {
      before.add((`item$iv$iv` as FxSlider).getLabel());
   }

   var var10000: Checks;
   var var10001: java.lang.String;
   var var10002: Boolean;
   label174: {
      var var16: java.util.List = before as java.util.List;
      var10000 = c;
      var10001 = "efek: the words on the controls";
      if (var16 == CollectionsKt.listOf(new java.lang.String[]{"Cahaya bocor", "Kilau lensa", "Bintang", "Pendar", "Butiran film", "Tepi kartu"})) {
         var20 = presets;
         before = new ArrayList(CollectionsKt.collectionSizeOrDefault(presets, 10));

         for (Object item$iv$iv : var20) {
            before.add((var53 as PosterFxPreset).getLabel());
         }

         var16 = before as java.util.List;
         var10000 = c;
         var10001 = "efek: the words on the controls";
         if (var16 == CollectionsKt.listOf(new java.lang.String[]{"Sinema", "Film lawas", "Bersih"})) {
            var20 = PosterGrade.getEntries() as java.lang.Iterable;
            before = new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10));

            for (Object item$iv$iv : var20) {
               before.add((var54 as PosterGrade).getLabel());
            }

            var16 = before as java.util.List;
            var10000 = c;
            var10001 = "efek: the words on the controls";
            if (var16 == CollectionsKt.listOf(new java.lang.String[]{"Asli", "Hangat", "Dingin", "Neon", "Film"})) {
               var10002 = true;
               break label174;
            }
         }
      }

      var10002 = false;
   }

   Checks.check$default(var10000, var10001, var10002, null, 4, null);
   val var30: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   val st: PosterState = var30.getC().getState();
   val var33: Boolean = st.getShowMark();
   solidPhoto(var30, 1000, 2000);

   for (PosterFxPreset p : PosterFxPreset.getEntries()) {
      PosterFxEdit.INSTANCE.setPreset(st, var45);
   }

   for (FxSlider slx : FxSlider.getEntries()) {
      PosterFxEdit.INSTANCE.setSlider(st, slx, 0.0F);
   }

   for (PosterGrade g : PosterGrade.getEntries()) {
      PosterFxEdit.INSTANCE.setGrade(st, var47);
   }

   for (PosterLayout l : PosterLayout.getEntries()) {
      st.applyLayout(var48);
   }

   var30.getC().setZoom(2.0F);
   var30.getC().setPan(10.0F, 10.0F);
   var30.getC().fitWhole();
   var30.getC().fillScreen();
   var30.getC().rotatePhoto();
   var30.getC().mirrorPhoto();
   var30.getC().removePhoto();
   var30.getC().moveSong(0, 1);
   var30.getC().removeSong(0);
   var30.getC().resetCard(0);
   st.setDim(0.4F);
   st.setBlur(0.5F);
   st.setGlow(0.1F);
   st.setGlowTint-Y2TPw74(Color.box-impl(Color.Companion.getRed-0d7_KjU()));

   for (StickerKind k : CollectionsKt.listOf(new StickerKind[]{StickerKind.BURUNG, StickerKind.KILAU})) {
      PosterController.addSticker$default(var30.getC(), var50, null, 2, null);
   }

   var30.getC().flipSticker();
   var30.getC().setStickerScale(2.0F);
   var30.getC().setStickerRotation(30.0F);
   var30.getC().duplicateSticker();
   var30.getC().deleteSticker();

   for (CardSlider slx : CardSlider.getEntries()) {
      PosterStyleEdit.INSTANCE.setSlider(st, slx, 0.7F);
   }

   for (ShadowSlider slx : ShadowSlider.getEntries()) {
      PosterStyleEdit.INSTANCE.setSlider(st, slx, 0.7F);
   }

   PosterStyleEdit.INSTANCE.setShadowAngle(st, 200.0F);
   PosterStyleEdit.INSTANCE.reset(st);
   Checks.check$default(c, "mark: no control touches showMark (the picture always draws the Auralys mark)", st.getShowMark() == var33, null, 4, null);
}

private fun leaveChecks(c: Checks) {
   var table: Boolean = true;

   for (boolean photo : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
      for (boolean songs : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
         for (boolean changed : CollectionsKt.listOf(new java.lang.Boolean[]{false, true})) {
            if (PosterExit.INSTANCE.needsConfirm(var10, var14, var18) != (var18 && (var10 || var14))) {
               table = false;
            }
         }
      }
   }

   Checks.check$default(
      c, "leave: the question is asked only when something changed since the last save AND there is a photo or other songs", table, null, 4, null
   );
   val var11: File = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-leave-${System.nanoTime()}");
   var11.mkdirs();
   val var12: File = png(var11, "a.png", 40, 50);
   val var13: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   Checks.check$default(c, "leave: a poster just opened loses nothing", !var13.getC().needsConfirm(), null, 4, null);
   var13.getC().getState().setDim(0.3F);
   Checks.check$default(
      c, "leave: a changed slider with no photo and the same songs is quick to redo (no question)", !var13.getC().needsConfirm(), null, 4, null
   );
   var13.getC().loadPhoto(var12);
   Checks.check$default(c, "leave: with a photo, the question is asked", var13.getC().needsConfirm(), null, 4, null);
   var13.getC().save();
   Checks.check$default(c, "leave: just saved, nothing is lost (no question)", !var13.getC().needsConfirm(), null, 4, null);
   var13.getC().setZoom(1.5F);
   Checks.check$default(c, "leave: a change after the save asks again", var13.getC().needsConfirm(), null, 4, null);
   var13.getC().copy();
   Checks.check$default(c, "leave: a copy to the clipboard counts as taking the poster with you", !var13.getC().needsConfirm(), null, 4, null);
   PosterFxEdit.INSTANCE.setSlider(var13.getC().getState(), FxSlider.BLOOM, 0.9F);
   Checks.check$default(c, "leave: an effect changed after that asks again", var13.getC().needsConfirm(), null, 4, null);
   var13.getC().removePhoto();
   Checks.check$default(c, "leave: with the photo taken away and the same songs, no question", !var13.getC().needsConfirm(), null, 4, null);
   var13.getC().removeSong(0);
   Checks.check$default(c, "leave: other songs than it was opened with ask again", var13.getC().needsConfirm(), null, 4, null);
   FilesKt.deleteRecursively(var11);
   FilesKt.deleteRecursively(var13.getSaveDir());
   val var16: IntRef = new IntRef();
   val var17: LeaveGuard = new LeaveGuard();
   var17.run(PosterUiTestKt::leaveChecks$lambda$1);
   Checks.check$default(c, "leave: with no question set, the move happens at once", var16.element == 1, null, 4, null);
   val var19: ObjectRef = new ObjectRef();
   var17.setAsk(PosterUiTestKt::leaveChecks$lambda$2);
   var17.run(PosterUiTestKt::leaveChecks$lambda$3);
   Checks.check$default(c, "leave: when the page takes the move over, it waits", var16.element == 1 && var19.element != null, null, 4, null);
   val var10000: Function0 = var19.element as Function0;
   if (var19.element as Function0 != null) {
      var10000.invoke();
   }

   Checks.check$default(c, "leave: and happens when the user agrees", var16.element == 2, null, 4, null);
   var17.setAsk(PosterUiTestKt::leaveChecks$lambda$4);
   var17.run(PosterUiTestKt::leaveChecks$lambda$5);
   Checks.check$default(c, "leave: a page that says 'nothing to ask' lets it happen", var16.element == 3, null, 4, null);
}

private fun stickerChecks(c: Checks) {
   Checks.check$default(
      c,
      "stiker: the kinds are the bird, the sparkle and the user's own picture; at most 30 stickers",
      CollectionsKt.toList(StickerKind.getEntries() as java.lang.Iterable)
         == CollectionsKt.listOf(new StickerKind[]{StickerKind.BURUNG, StickerKind.KILAU, StickerKind.CUSTOM}),
      null,
      4,
      null
   );
   var r: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   var s: PosterState = r.getC().getState();
   val i: java.util.List = CollectionsKt.listOf(new StickerKind[]{StickerKind.BURUNG, StickerKind.KILAU});
   var var34: Int = -1;

   for (int n = 0; n < 30; n++) {
      var34 = PosterController.addSticker$default(r.getC(), i.get(cur % i.size()) as StickerKind, null, 2, null);
   }

   Checks.check$default(c, "stiker: thirty stickers can be added", s.getStickers().size() == 30 && var34 == 29, null, 4, null);
   var var47: java.lang.Iterable = s.getStickers() as java.lang.Iterable;
   var var86: Boolean;
   if (var47 is java.util.Collection && (var47 as java.util.Collection).isEmpty()) {
      var86 = true;
   } else {
      label516: {
         for (Object element$iv : var47) {
            label461: {
               val copy: PosterSticker = n as PosterSticker;
               var var14: Float = (n as PosterSticker).getX();
               if (0.0F <= var14 && var14 <= 1080.0F) {
                  var14 = copy.getY();
                  if (0.0F <= var14 && var14 <= 1920.0F) {
                     var86 = true;
                     break label461;
                  }
               }

               var86 = false;
            }

            if (!var86) {
               var86 = false;
               break label516;
            }
         }

         var86 = true;
      }
   }

   var var91: Boolean;
   var var10001: java.lang.String;
   label450: {
      var87 = c;
      var10001 = "stiker: the 30 are all inside the poster and have different ids";
      if (var86) {
         var47 = s.getStickers() as java.lang.Iterable;
         val var66: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var47, 10));

         for (Object item$iv$iv : var47) {
            var66.add((var82 as PosterSticker).getId());
         }

         val var84: java.util.List = var66 as java.util.List;
         var87 = c;
         var10001 = "stiker: the 30 are all inside the poster and have different ids";
         if (CollectionsKt.toSet(var84).size() == 30) {
            var91 = true;
            break label450;
         }
      }

      var91 = false;
   }

   label343: {
      Checks.check$default(var87, var10001, var91, null, 4, null);
      c.check(
         "stiker: the 31st is refused, with a message, and nothing changes",
         PosterController.addSticker$default(r.getC(), StickerKind.BURUNG, null, 2, null) == -1
            && s.getStickers().size() == 30
            && r.lastError() == "Paling banyak 30 stiker.",
         java.lang.String.valueOf(r.lastError())
      );
      r.getC().selectSticker(5);
      Checks.check$default(
         c, "stiker: duplicating at the limit is refused too", r.getC().duplicateSticker() == -1 && s.getStickers().size() == 30, null, 4, null
      );
      r.getC().deleteSticker();
      Checks.check$default(
         c,
         "stiker: after a delete there is room again",
         s.getStickers().size() == 29 && PosterController.addSticker$default(r.getC(), StickerKind.KILAU, null, 2, null) >= 0 && s.getStickers().size() == 30,
         null,
         4,
         null
      );
      val rx: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
      val sx: PosterState = rx.getC().getState();
      rx.getC().selectCard(2);
      val var35: Int = PosterController.addSticker$default(rx.getC(), StickerKind.BURUNG, null, 2, null);
      Checks.check$default(
         c, "stiker: adding a sticker selects it and clears the selected card", sx.getSelectedSticker() == var35 && sx.getSelected() == -1, null, 4, null
      );
      rx.getC().selectCard(3);
      Checks.check$default(c, "stiker: selecting a card clears the selected sticker", sx.getSelected() == 3 && sx.getSelectedSticker() == -1, null, 4, null);
      rx.getC().selectSticker(var35);
      Checks.check$default(c, "stiker: selecting a sticker clears the selected card", sx.getSelectedSticker() == var35 && sx.getSelected() == -1, null, 4, null);
      rx.getC().selectSticker(99);
      Checks.check$default(c, "stiker: a number that is no sticker selects none", sx.getSelectedSticker() == -1, null, 4, null);
      rx.getC().getState().setSelectedSticker(var35);
      rx.getC().pointerDown(5.0F, 5.0F);
      Checks.check$default(
         c, "stiker: a press on empty space clears the sticker selection", sx.getSelectedSticker() == -1 && sx.getSelected() == -1, null, 4, null
      );
      rx.getC().pointerUp();
      val var25: PosterSticker = new PosterSticker(1, StickerKind.KILAU, 500.0F, 500.0F, 0.0F, 0.0F, false, null, 240, null);
      val var30: PosterSticker = new PosterSticker(2, StickerKind.BURUNG, 520.0F, 500.0F, 0.0F, 0.0F, false, null, 240, null);
      Checks.check$default(
         c,
         "stiker: the topmost (last) sticker wins where two overlap",
         PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(new PosterSticker[]{var25, var30}), 510.0F, 500.0F, null, 8, null) == 1,
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "stiker: only the one underneath is hit where the top one does not reach",
         PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(new PosterSticker[]{var25, var30}), 390.0F, 500.0F, null, 8, null) == 0,
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "stiker: a point outside every sticker hits none",
         PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(new PosterSticker[]{var25, var30}), 5.0F, 5.0F, null, 8, null) == -1,
         null,
         4,
         null
      );
      val var39: PosterSticker = new PosterSticker(3, StickerKind.KILAU, 500.0F, 500.0F, 0.0F, 45.0F, false, null, 208, null);
      Checks.check$default(
         c,
         "stiker: a turned sticker is hit where it is: its old corner misses, its new tip hits",
         PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(var39), 610.0F, 610.0F, null, 8, null) == -1
            && PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(var39), 660.0F, 500.0F, null, 8, null) == 0,
         null,
         4,
         null
      );
      val var43: PosterSticker = new PosterSticker(4, StickerKind.BURUNG, 500.0F, 500.0F, 2.0F, 0.0F, false, null, 224, null);
      Checks.check$default(
         c,
         "stiker: the box grows with the size (half the side is 240 at 200 percent)",
         PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(var43), 730.0F, 500.0F, null, 8, null) == 0
            && PosterEdit.hitSticker$default(PosterEdit.INSTANCE, CollectionsKt.listOf(var43), 750.0F, 500.0F, null, 8, null) == -1,
         null,
         4,
         null
      );
      val sxx: PosterSticker = new PosterSticker(1, StickerKind.KILAU, 500.0F, 500.0F, 0.0F, 0.0F, false, null, 240, null);
      val var31: Pair = PosterEdit.stickerHandle$default(PosterEdit.INSTANCE, sxx, 0.0F, 2, null);
      val var40: Float = (var31.component1() as java.lang.Number).floatValue();
      val var44: Float = (var31.component2() as java.lang.Number).floatValue();
      c.check(
         "stiker: the corner handle of an unturned sticker is its bottom-right corner (620, 620)",
         near(var40, 620.0F, 0.01F) && near(var44, 620.0F, 0.01F),
         "$var40 $var44"
      );
      val var50: Pair = PosterEdit.stickerHandle$default(
         PosterEdit.INSTANCE, PosterSticker.copy$default(sxx, 0, null, 0.0F, 0.0F, 0.0F, 90.0F, false, null, 223, null), 0.0F, 2, null
      );
      val rxx: Float = (var50.component1() as java.lang.Number).floatValue();
      val hx: Float = (var50.component2() as java.lang.Number).floatValue();
      c.check("stiker: turned a quarter clockwise the handle is at the bottom-left (380, 620)", near(rxx, 380.0F, 0.01F) && near(hx, 620.0F, 0.01F), "$rxx $hx");
      Checks.check$default(
         c,
         "stiker: the handle is hit within 46 poster pixels and not beyond",
         PosterEdit.onStickerHandle$default(PosterEdit.INSTANCE, sxx, 650.0F, 640.0F, 0.0F, 8, null)
            && !PosterEdit.onStickerHandle$default(PosterEdit.INSTANCE, sxx, 700.0F, 700.0F, 0.0F, 8, null),
         null,
         4,
         null
      );
      val var60: PosterSticker = PosterEdit.draggedHandle$default(PosterEdit.INSTANCE, sxx, 740.0F, 740.0F, 0.0F, 8, null);
      c.check(
         "stiker: pulling the handle to twice the distance doubles the size and keeps the turn",
         near(var60.getScale(), 2.0F, 0.001F) && near(var60.getRotation(), 0.0F, 0.01F) && var60.getX() == 500.0F && var60.getY() == 500.0F,
         java.lang.String.valueOf(var60)
      );
      val var62: Float = (float)Math.hypot((double)120.0F, (double)120.0F);
      val var67: PosterSticker = PosterEdit.draggedHandle$default(
         PosterEdit.INSTANCE,
         sxx,
         500.0F + var62 * (float)Math.cos(Math.toRadians(75.0)),
         500.0F + var62 * (float)Math.sin(Math.toRadians(75.0)),
         0.0F,
         8,
         null
      );
      c.check(
         "stiker: pulling it to another direction turns the sticker (75 degrees from the right is a 30 degree turn)",
         near(var67.getRotation(), 30.0F, 0.05F) && near(var67.getScale(), 1.0F, 0.001F),
         java.lang.String.valueOf(var67)
      );
      Checks.check$default(
         c,
         "stiker: the handle cannot make it smaller than 25 or bigger than 400 percent",
         near$default(PosterEdit.draggedHandle$default(PosterEdit.INSTANCE, sxx, 501.0F, 501.0F, 0.0F, 8, null).getScale(), 0.25F, 0.0F, 4, null)
            && near$default(PosterEdit.draggedHandle$default(PosterEdit.INSTANCE, sxx, 5000.0F, 5000.0F, 0.0F, 8, null).getScale(), 4.0F, 0.0F, 4, null),
         null,
         4,
         null
      );
      r = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
      s = r.getC().getState();
      var34 = PosterController.addSticker$default(r.getC(), StickerKind.BURUNG, null, 2, null);
      val var45: PosterSticker = s.getStickers().get(var34) as PosterSticker;
      r.getC().pointerUp();
      r.getC().selectSticker(-1);
      r.getC().pointerDown(var45.getX(), var45.getY());
      Checks.check$default(c, "stiker: a press on a sticker selects it", s.getSelectedSticker() == var34, null, 4, null);
      r.getC().pointerMove(var45.getX() + 50.0F, var45.getY() - 30.0F);
      r.getC().pointerMove(var45.getX() + 100.0F, var45.getY() - 60.0F);
      r.getC().pointerUp();
      c.check(
         "stiker: dragging moves it by the pointer's distance",
         near$default((s.getStickers().get(var34) as PosterSticker).getX(), var45.getX() + 100.0F, 0.0F, 4, null)
            && near$default((s.getStickers().get(var34) as PosterSticker).getY(), var45.getY() - 60.0F, 0.0F, 4, null),
         java.lang.String.valueOf(s.getStickers().get(var34))
      );
      r.getC().pointerDown((s.getStickers().get(var34) as PosterSticker).getX(), (s.getStickers().get(var34) as PosterSticker).getY());
      r.getC().pointerMove(-9000.0F, 99999.0F);
      r.getC().pointerUp();
      c.check(
         "stiker: the centre stays inside the poster (x 0, y 1920)",
         (s.getStickers().get(var34) as PosterSticker).getX() == 0.0F && (s.getStickers().get(var34) as PosterSticker).getY() == 1920.0F,
         java.lang.String.valueOf(s.getStickers().get(var34))
      );
      r.getC().setStickerScale(1.0F);
      val var51: Float = s.getPhotoZoom();
      r.getC().wheel(10.0F, 10.0F, 2.0F);
      var88 = c;
      var10001 = "stiker: the wheel sizes the selected sticker by 8 percent a notch (not a card, not the photo)";
      if (near((s.getStickers().get(var34) as PosterSticker).getScale(), 1.1664F, 0.001F) && s.getPhotoZoom() == var51) {
         val var54: java.lang.Iterable = s.getPoses() as java.lang.Iterable;
         if (var54 is java.util.Collection && (var54 as java.util.Collection).isEmpty()) {
            var86 = true;
         } else {
            label522: {
               for (Object element$iv : var54) {
                  if (!((var74 as CardPose).getScale() <= 1.0F)) {
                     var86 = false;
                     break label522;
                  }
               }

               var86 = true;
            }
         }

         var88 = c;
         var10001 = "stiker: the wheel sizes the selected sticker by 8 percent a notch (not a card, not the photo)";
         if (var86) {
            var91 = true;
            break label343;
         }
      }

      var91 = false;
   }

   Checks.check$default(var88, var10001, var91, null, 4, null);
   r.getC().wheel(10.0F, 10.0F, 100.0F);
   Checks.check$default(c, "stiker: the wheel stops at 400 percent", (s.getStickers().get(var34) as PosterSticker).getScale() == 4.0F, null, 4, null);
   r.getC().wheel(10.0F, 10.0F, -100.0F);
   Checks.check$default(c, "stiker: and at 25 percent", (s.getStickers().get(var34) as PosterSticker).getScale() == 0.25F, null, 4, null);
   r.getC().setStickerScale(10.0F);
   Checks.check$default(
      c, "stiker: the Ukuran slider is held to 25..400 percent", (s.getStickers().get(var34) as PosterSticker).getScale() == 4.0F, null, 4, null
   );
   r.getC().setStickerScale(0.01F);
   Checks.check$default(c, "stiker: and the other end", (s.getStickers().get(var34) as PosterSticker).getScale() == 0.25F, null, 4, null);
   var var55: Boolean = true;
   val var64: java.util.Iterator = CollectionsKt.listOf(new java.lang.Float[]{0.25F, 0.5F, 1.0F, 2.0F, 4.0F}).iterator();

   while (var64.hasNext()) {
      val var70: Float = (var64.next() as java.lang.Number).floatValue();
      if (!near((float)Math.pow((double)2.0F, (double)MathKt.log2(var70)), var70, 1.0E-4F)) {
         var55 = false;
      }
   }

   label544: {
      Checks.check$default(c, "stiker: the size slider (doublings, -2 to 2) maps back to 25..400 percent exactly", var55, null, 4, null);
      r.getC().setStickerRotation(190.0F);
      Checks.check$default(
         c,
         "stiker: a turn of 190 degrees is -170",
         near$default((s.getStickers().get(var34) as PosterSticker).getRotation(), -170.0F, 0.0F, 4, null),
         null,
         4,
         null
      );
      r.getC().setStickerRotation(-190.0F);
      Checks.check$default(
         c, "stiker: and -190 is 170", near$default((s.getStickers().get(var34) as PosterSticker).getRotation(), 170.0F, 0.0F, 4, null), null, 4, null
      );
      r.getC().setStickerRotation(45.0F);
      Checks.check$default(
         c,
         "stiker: a turn is kept as given inside -180..180",
         near$default((s.getStickers().get(var34) as PosterSticker).getRotation(), 45.0F, 0.0F, 4, null),
         null,
         4,
         null
      );
      r.getC().setStickerRotation(360.0F);
      Checks.check$default(
         c, "stiker: 360 is no turn", near$default((s.getStickers().get(var34) as PosterSticker).getRotation(), 0.0F, 0.0F, 4, null), null, 4, null
      );
      r.getC().flipSticker();
      Checks.check$default(c, "stiker: Cermin mirrors the sticker", (s.getStickers().get(var34) as PosterSticker).getFlip(), null, 4, null);
      r.getC().flipSticker();
      Checks.check$default(c, "stiker: and mirrors it back", !(s.getStickers().get(var34) as PosterSticker).getFlip(), null, 4, null);
      r.getC().setStickerScale(1.5F);
      r.getC().setStickerRotation(20.0F);
      r.getC().flipSticker();
      var65 = s.getStickers().get(var34) as PosterSticker;
      val var71: Int = r.getC().duplicateSticker();
      val var75: PosterSticker = s.getStickers().get(var71) as PosterSticker;
      Checks.check$default(
         c,
         "stiker: Gandakan makes a copy of the same kind, size, turn and mirror, with a new id, selected",
         s.getStickers().size() == 2
            && var75.getKind() === var65.getKind()
            && var75.getScale() == var65.getScale()
            && var75.getRotation() == var65.getRotation()
            && var75.getFlip() == var65.getFlip()
            && var75.getId() != var65.getId()
            && s.getSelectedSticker() == var71,
         null,
         4,
         null
      );
      if (var75.getX() != var65.getX() || var75.getY() != var65.getY()) {
         var var79: Float = var75.getX();
         if (0.0F <= var79 && var79 <= 1080.0F) {
            var79 = var75.getY();
            if (0.0F <= var79 && var79 <= 1920.0F) {
               var91 = true;
               break label544;
            }
         }
      }

      var91 = false;
   }

   Checks.check$default(c, "stiker: the copy sits a little off the first, inside the poster", var91, null, 4, null);
   r.getC().deleteSticker();
   Checks.check$default(
      c,
      "stiker: Hapus removes the selected sticker and clears the selection; the other stays",
      s.getStickers().size() == 1 && s.getStickers().get(0) == var65 && s.getSelectedSticker() == -1,
      null,
      4,
      null
   );
   r.getC().deleteSticker();
   r.getC().flipSticker();
   r.getC().setStickerScale(2.0F);
   Checks.check$default(c, "stiker: with none selected the buttons do nothing", s.getStickers().size() == 1 && s.getStickers().get(0) == var65, null, 4, null);
   r = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   s = r.getC().getState();
   val var42: CardPose = s.getPoses().get(4) as CardPose;
   val var46: Int = PosterController.addSticker$default(r.getC(), StickerKind.KILAU, null, 2, null);
   s.getStickers()
      .set(
         var46,
         PosterSticker.copy$default(s.getStickers().get(var46) as PosterSticker, 0, null, var42.getX(), var42.getY(), 0.0F, 0.0F, false, null, 243, null)
      );
   r.getC().selectSticker(-1);
   r.getC().pointerDown(var42.getX(), var42.getY());
   r.getC().pointerUp();
   Checks.check$default(
      c,
      "stiker: a press where a sticker lies over a card takes the sticker, not the card",
      s.getSelectedSticker() == var46 && s.getSelected() == -1,
      null,
      4,
      null
   );
   val var52: PosterSticker = s.getStickers().get(var46) as PosterSticker;
   val var56: Pair = PosterEdit.stickerHandle$default(PosterEdit.INSTANCE, var52, 0.0F, 2, null);
   val var58: Float = (var56.component1() as java.lang.Number).floatValue();
   val var61: Float = (var56.component2() as java.lang.Number).floatValue();
   r.getC().pointerDown(var58, var61);
   r.getC().pointerMove(var52.getX() + (var58 - var52.getX()) * 2.0F, var52.getY() + (var61 - var52.getY()) * 2.0F);
   r.getC().pointerUp();
   c.check(
      "stiker: a press on the corner handle and a drag outward doubles the size",
      near((s.getStickers().get(var46) as PosterSticker).getScale(), var52.getScale() * 2.0F, 0.01F) && s.getSelectedSticker() == var46,
      java.lang.String.valueOf(s.getStickers().get(var46))
   );
}

private fun stickerFile(dir: File, name: String, w: Int, h: Int): File {
   val var10000: java.lang.String = StringsKt.substringAfterLast$default(name, '.', null, 2, null).toLowerCase(Locale.ROOT);
   val img: BufferedImage = new BufferedImage(w, h, if (var10000 == "png") 2 else 1);
   val g: Graphics2D = img.createGraphics();
   if (!(var10000 == "png")) {
      g.setColor(java.awt.Color.WHITE);
      g.fillRect(0, 0, w, h);
   }

   g.setColor(new java.awt.Color(200, 40, 40));
   g.fillOval(w / 4, h / 4, w / 2, h / 2);
   g.dispose();
   dir.mkdirs();
   val var8: File = new File(dir, name);
   ImageIO.write(img, if (!(var10000 == "jpg") && !(var10000 == "jpeg")) var10000 else "jpg", var8);
   return var8;
}

private fun stickerImportChecks(c: Checks) {
   val root: File = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-stk-${System.nanoTime()}");
   val src: File = new File(root, "src");
   val lib: File = new File(root, "library");
   val lb: PosterStickerLibrary = PosterStickerLibrary.INSTANCE;
   var var35: java.lang.Iterable = CollectionsKt.listOf(new java.lang.String[]{"a.png", "b.webp", "c.jpg", "d.jpeg", "e.bmp", "F.PNG", "g.WebP"});
   var var10000: Boolean;
   if (var35 is java.util.Collection && (var35 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label379: {
         for (Object element$iv : var35) {
            if (stickerImportChecks$v$default(lb, new java.lang.String[]{written as java.lang.String}, 0L, false, 12, null).getAccepted().size() != 1) {
               var10000 = false;
               break label379;
            }
         }

         var10000 = true;
      }
   }

   Checks.check$default(c, "import: png, webp, jpg, jpeg, bmp and capitals are accepted", var10000, null, 4, null);
   var35 = CollectionsKt.listOf(new java.lang.String[]{"a.txt", "b.pdf", "c.gif", "d"});
   if (var35 is java.util.Collection && (var35 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var49: java.util.Iterator = var35.iterator();

      while (true) {
         if (!var49.hasNext()) {
            var10000 = true;
            break;
         }

         val bmp: PosterStickerLibrary.Verdict = stickerImportChecks$v$default(
            lb, new java.lang.String[]{var49.next() as java.lang.String}, 0L, false, 12, null
         );
         if (!bmp.getAccepted().isEmpty() || !(bmp.getRejected() == CollectionsKt.listOf("Berkas itu bukan gambar."))) {
            var10000 = false;
            break;
         }
      }
   }

   Checks.check$default(c, "import: a text file, a pdf, a gif and a name without extension say 'Berkas itu bukan gambar.'", var10000, null, 4, null);
   var var43: PosterStickerLibrary.Verdict = stickerImportChecks$v$default(lb, new java.lang.String[]{"x.png"}, 0L, false, 4, null);
   Checks.check$default(
      c,
      "import: a folder named like a picture is refused",
      var43.getAccepted().isEmpty() && var43.getRejected() == CollectionsKt.listOf("Berkas itu bukan gambar."),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "import: exactly 20 MB is accepted",
      stickerImportChecks$v$default(lb, new java.lang.String[]{"a.png"}, 20971520L, false, 8, null).getAccepted().size() == 1,
      null,
      4,
      null
   );
   var43 = stickerImportChecks$v$default(lb, new java.lang.String[]{"a.png"}, 20971521L, false, 8, null);
   Checks.check$default(
      c,
      "import: above 20 MB says 'Stiker terlalu besar.'",
      var43.getAccepted().isEmpty() && var43.getRejected() == CollectionsKt.listOf("Stiker terlalu besar."),
      null,
      4,
      null
   );
   val var41: PosterStickerLibrary.Verdict = lb.verdict(
      CollectionsKt.listOf(new File[]{new File("one.png"), new File("notes.txt"), new File("two.jpg"), new File("three.pdf")}),
      PosterUiTestKt::stickerImportChecks$lambda$7,
      PosterUiTestKt::stickerImportChecks$lambda$8
   );
   val var46: java.lang.Iterable = var41.getAccepted();
   val var58: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var46, 10));

   for (Object item$iv$iv : var46) {
      var58.add((var67 as File).getName());
   }

   var var53: PosterStickerLibrary.Imported;
   var var10002: Boolean;
   label301: {
      Checks.check$default(
         c,
         "import: of several files every picture is taken, in order, and each kind of refusal is told once",
         var58 as java.util.List == CollectionsKt.listOf(new java.lang.String[]{"one.png", "two.jpg"})
            && var41.getRejected() == CollectionsKt.listOf("Berkas itu bukan gambar."),
         null,
         4,
         null
      );
      Checks.check$default(c, "import: the limits are 1024 pixels, 60 pictures and 20 MB", true, null, 4, null);
      var48 = stickerFile(src, "small.png", 300, 200);
      var53 = lb.import(var48, lib);
      c.check(
         "import: the file is written into the library under a key that is a png name",
         StringsKt.endsWith$default(var53.getKey(), ".png", false, 2, null)
            && new File(lib, var53.getKey()).isFile()
            && lb.list(lib) == CollectionsKt.listOf(var53.getKey()),
         var53.getKey()
      );
      Checks.check$default(
         c,
         "import: a picture that is small enough keeps its size (300 x 200)",
         var53.getBitmap().getWidth() == 300 && var53.getBitmap().getHeight() == 200,
         null,
         4,
         null
      );
      if (var53.getThumb().getWidth() == 160) {
         val var55: Int = var53.getThumb().getHeight();
         if (106 <= var55 && var55 < 108) {
            var10002 = true;
            break label301;
         }
      }

      var10002 = false;
   }

   var var10001: java.lang.String;
   label290: {
      c.check(
         "import: the small copy for the grid is at most 160 pixels on its long side (160 x 107)",
         var10002,
         "${var53.getThumb().getWidth()}x${var53.getThumb().getHeight()}"
      );
      val var56: BufferedImage = ImageIO.read(new File(lib, var53.getKey()));
      Checks.check$default(
         c,
         "import: the see-through background is kept (the corner is clear, the middle is solid)",
         var56.getRGB(2, 2) ushr 24 == 0 && var56.getRGB(150, 100) ushr 24 == 255,
         null,
         4,
         null
      );
      var59 = lb.import(stickerFile(src, "big.png", 3000, 1500), lib);
      var109 = c;
      var10001 = "import: a large picture is scaled down to 1024 on its long side and keeps its shape (1024 x 512)";
      if (var59.getBitmap().getWidth() == 1024 && var59.getBitmap().getHeight() == 512) {
         val var65: BufferedImage = ImageIO.read(new File(lib, var59.getKey()));
         val var107: Boolean = var65.getWidth() == 1024 && var65.getHeight() == 512;
         var109 = c;
         var10001 = "import: a large picture is scaled down to 1024 on its long side and keeps its shape (1024 x 512)";
         if (var107) {
            var10002 = true;
            break label290;
         }
      }

      var10002 = false;
   }

   var109.check(var10001, var10002, "${var59.getBitmap().getWidth()}x${var59.getBitmap().getHeight()}");
   val var62: PosterStickerLibrary.Imported = lb.import(stickerFile(src, "tall.png", 500, 2000), lib);
   c.check(
      "import: the long side counts, not the width (500 x 2000 becomes 256 x 1024)",
      var62.getBitmap().getHeight() == 1024 && var62.getBitmap().getWidth() == 256,
      "${var62.getBitmap().getWidth()}x${var62.getBitmap().getHeight()}"
   );
   val var66: PosterStickerLibrary.Imported = lb.import(stickerFile(src, "photo.jpg", 120, 90), lib);
   val var69: PosterStickerLibrary.Imported = lb.import(stickerFile(src, "photo.bmp", 120, 90), lib);
   Checks.check$default(
      c,
      "import: a jpg and a bmp are taken too and become png files",
      var66.getBitmap().getWidth() == 120
         && var69.getBitmap().getWidth() == 120
         && StringsKt.endsWith$default(var66.getKey(), ".png", false, 2, null)
         && StringsKt.endsWith$default(var69.getKey(), ".png", false, 2, null),
      null,
      4,
      null
   );

   var var71: Any;
   try {
      val var110: Data = Image.encodeToData$default(
         Image.Companion.makeFromEncoded(FilesKt.readBytes(new File(src, "small.png"))), EncodedImageFormat.WEBP, 90, 0, 4, null
      );
      var71 = Result.constructor-impl(if (var110 != null) var110.getBytes() else null);
   } catch (var34: java.lang.Throwable) {
      var71 = Result.constructor-impl(ResultKt.createFailure(var34));
   }

   val var70: ByteArray = (if (Result.isFailure-impl(var71)) null else var71) as ByteArray;
   if (var70 != null) {
      val broken: File = new File(src, "pic.webp");
      FilesKt.writeBytes(broken, var70);
      val var74: PosterStickerLibrary.Imported = lb.import(broken, lib);
      Checks.check$default(
         c,
         "import: a webp is read (through Skia) and written as a png of the same size",
         var74.getBitmap().getWidth() == 300 && var74.getBitmap().getHeight() == 200 && new File(lib, var74.getKey()).isFile(),
         null,
         4,
         null
      );
   } else {
      System.out.println("NOTE  import: this machine's Skia could not make a webp, so no webp file was read");
   }

   val var73: Int = lb.list(lib).size();
   val failure: File = new File(src, "broken.png");
   FilesKt.writeText$default(failure, "this is not a picture", null, 2, null);
   val var75: File = failure;

   var var77: File;
   try {
      var77 = (File)Result.constructor-impl(lb.import(var75, lib));
   } catch (var33: java.lang.Throwable) {
      var77 = (File)Result.constructor-impl(ResultKt.createFailure(var33));
   }

   val var76: java.lang.Throwable = Result.exceptionOrNull-impl(var77);
   c.check(
      "import: a broken file is refused with 'Gambar tidak bisa dibaca.' and nothing is written",
      var76 is IllegalArgumentException && (var76 as IllegalArgumentException).getMessage() == "Gambar tidak bisa dibaca." && lb.list(lib).size() == var73,
      java.lang.String.valueOf(if (var76 != null) var76.getMessage() else null)
   );
   var var80: File = new File(src, "empty.png");
   FilesKt.writeBytes(var80, new byte[0]);
   var77 = var80;

   try {
      var80 = (File)Result.constructor-impl(lb.import(var77, lib));
   } catch (var32: java.lang.Throwable) {
      var80 = (File)Result.constructor-impl(ResultKt.createFailure(var32));
   }

   Checks.check$default(c, "import: an empty file is refused too", Result.exceptionOrNull-impl(var80) is IllegalArgumentException, null, 4, null);
   val var83: ArrayList = new ArrayList();
   val outside: Byte = 6;

   for (int var85 = 0; var85 < outside; var85++) {
      var83.add(lb.import(var48, lib).getKey());
   }

   label245: {
      var111 = c;
      var10001 = "library: the same file imported six times gets six different keys and six files";
      if (CollectionsKt.toSet(var83).size() == 6) {
         val var84: java.lang.Iterable = var83;
         if (var83 is java.util.Collection && (var83 as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            val first: java.util.Iterator = var84.iterator();

            while (true) {
               if (!first.hasNext()) {
                  var10000 = true;
                  break;
               }

               if (!new File(lib, first.next() as java.lang.String).isFile()) {
                  var10000 = false;
                  break;
               }
            }
         }

         var111 = c;
         var10001 = "library: the same file imported six times gets six different keys and six files";
         if (var10000) {
            var10002 = true;
            break label245;
         }
      }

      var10002 = false;
   }

   label230: {
      Checks.check$default(var111, var10001, var10002, null, 4, null);
      c.check(
         "library: the list is newest first (the last import is first)",
         CollectionsKt.take(lb.list(lib), 6) == CollectionsKt.reversed(var83),
         CollectionsKt.take(lb.list(lib), 6).toString()
      );
      Checks.check$default(c, "library: a folder that is not there is an empty library", lb.list(new File(root, "nowhere")).isEmpty(), null, 4, null);
      var var10004: Any = var83.get(0);
      if (lb.load(lib, var10004 as java.lang.String) != null) {
         var10004 = var83.get(0);
         if (lb.thumbnail(lib, var10004 as java.lang.String) != null && lb.load(lib, "s0000000000000000.png") == null && lb.thumbnail(lib, "x.png") == null) {
            var10002 = true;
            break label230;
         }
      }

      var10002 = false;
   }

   Checks.check$default(c, "library: load and the small copy give a picture for a key, and null for a key with no file", var10002, null, 4, null);
   FilesKt.writeText$default(new File(lib, "s9999999999999999.png"), "garbage", null, 2, null);
   Checks.check$default(
      c,
      "library: a file that is not a picture gives null (the screen skips it)",
      lb.load(lib, "s9999999999999999.png") == null && lb.thumbnail(lib, "s9999999999999999.png") == null,
      null,
      4,
      null
   );
   new File(lib, "s9999999999999999.png").delete();
   val var118: Any = var83.get(0);
   Checks.check$default(
      c,
      "library: delete removes the file and nothing else",
      lb.delete(lib, var118 as java.lang.String)
         && !new File(lib, var83.get(0) as java.lang.String).exists()
         && new File(lib, var83.get(1) as java.lang.String).isFile(),
      null,
      4,
      null
   );
   var var87: File = new File(root, "outside.png");
   FilesKt.writeText$default(var87, "x", null, 2, null);
   Checks.check$default(
      c,
      "library: a key with a path in it deletes nothing",
      !lb.delete(lib, "..\\outside.png") && !lb.delete(lib, "../outside.png") && var87.isFile(),
      null,
      4,
      null
   );
   var87 = new File(root, "limit");
   val var89: java.lang.String = lb.import(var48, var87).getKey();
   val var92: java.util.List = CollectionsKt.emptyList();
   val var94: Byte = 59;

   for (int var96 = 0; var96 < var94; var96++) {
      lb.import(var48, var87);
   }

   Checks.check$default(c, "library: sixty pictures are kept", lb.list(var87).size() == 60 && new File(var87, var89).isFile(), null, 4, null);
   val var95: PosterStickerLibrary.Imported = lb.import(var48, var87);
   Checks.check$default(
      c,
      "library: the 61st goes in and the OLDEST is deleted (still 60, the first key is gone, the newest is first)",
      lb.list(var87).size() == 60
         && !new File(var87, var89).exists()
         && var95.getDropped() == CollectionsKt.listOf(var89)
         && CollectionsKt.first(lb.list(var87)) == var95.getKey(),
      null,
      4,
      null
   );
   FilesKt.deleteRecursively(root);
}

private fun stickerLibraryScreenChecks(c: Checks) {
   val root: File = new File(System.getProperty("java.io.tmpdir"), "auralys-poster-stkscreen-${System.nanoTime()}");
   val src: File = new File(root, "src");
   val folder: File = new File(root, "library");
   val png1: File = stickerFile(src, "a.png", 300, 200);
   val png2: File = stickerFile(src, "b.png", 200, 300);
   var first: Rig = new Rig(0, null, null, null, null, null, null, null, null, folder, false, 1535, null);
   var keysNow: PosterState = first.getC().getState();
   Checks.check$default(c, "stiker saya: a poster opens with an empty library when the folder is not there", first.getC().getLibrary().isEmpty(), null, 4, null);
   val reopened: Job = first.getC().importStickers(CollectionsKt.listOf(png1));
   val var10000: StickerLibItem = CollectionsKt.firstOrNull(first.getC().getLibrary() as java.util.List) as StickerLibItem;
   val key: java.lang.String = if (var10000 != null) var10000.getKey() else null;
   Checks.check$default(
      c,
      "stiker saya: an import takes the picture into the library, and puts it on the poster selected",
      reopened != null
         && key != null
         && new File(folder, key).isFile()
         && keysNow.getStickers().size() == 1
         && (keysNow.getStickers().get(0) as PosterSticker).getKind() === StickerKind.CUSTOM
         && (keysNow.getStickers().get(0) as PosterSticker).getImageKey() == key
         && keysNow.getSelectedSticker() == 0,
      null,
      4,
      null
   );
   var var111: Checks = c;
   var var10001: java.lang.String = "stiker saya: the poster holds the decoded picture under that key";
   val var10002: ImageBitmap = (keysNow.getStickerImages() as java.util.Map).get(key) as ImageBitmap;
   val var131: Boolean;
   if (var10002 != null) {
      val lim: Boolean = var10002.getWidth() == 300 && var10002.getHeight() == 200;
      var111 = c;
      var10001 = "stiker saya: the poster holds the decoded picture under that key";
      var131 = lim;
   } else {
      var131 = false;
   }

   label377: {
      Checks.check$default(var111, var10001, var131, null, 4, null);
      first.getC().importStickers(CollectionsKt.listOf(png2));
      Checks.check$default(
         c,
         "stiker saya: a second picture goes first in the library (newest first)",
         first.getC().getLibrary().size() == 2
            && (first.getC().getLibrary().get(0) as StickerLibItem).getKey().compareTo((first.getC().getLibrary().get(1) as StickerLibItem).getKey()) > 0
            && keysNow.getStickers().size() == 2,
         null,
         4,
         null
      );
      val missing: File = new File(src, "bad.png");
      FilesKt.writeText$default(missing, "no picture", null, 2, null);
      val var63: Int = keysNow.getStickers().size();
      first.getC().importStickers(CollectionsKt.listOf(missing));
      c.check(
         "stiker saya: a broken file is told as an error and adds nothing",
         first.lastError() == "Gambar tidak bisa dibaca." && keysNow.getStickers().size() == var63 && first.getC().getLibrary().size() == 2,
         java.lang.String.valueOf(first.lastError())
      );
      Checks.check$default(
         c,
         "stiker saya: a text file loads nothing and says 'Berkas itu bukan gambar.'",
         first.getC().importStickers(CollectionsKt.listOf(new File(src, "notes.txt"))) == null && first.lastError() == "Berkas itu bukan gambar.",
         null,
         4,
         null
      );
      first.getC().importStickers(CollectionsKt.listOf(new File(src, "huge.png")));
      Checks.check$default(c, "stiker saya: a file that is not there is not a picture", first.lastError() == "Berkas itu bukan gambar.", null, 4, null);
      first.getC().importStickers(CollectionsKt.listOf(new File[]{png1, new File(src, "x.pdf"), png2}));
      Checks.check$default(
         c,
         "stiker saya: a drop of several files adds every picture and tells about the one that is none",
         first.getC().getLibrary().size() == 4 && keysNow.getStickers().size() == 4 && first.lastError() == "Berkas itu bukan gambar.",
         null,
         4,
         null
      );
      first = new Rig(0, null, null, null, null, null, null, null, null, new File(root, "routing"), false, 1535, null);
      keysNow = first.getC().getState();
      first.getC().importStickers(CollectionsKt.listOf(png1));
      Checks.check$default(
         c,
         "drop: on the sticker zone a picture becomes a sticker and the photo is left alone",
         keysNow.getStickers().size() == 1 && keysNow.getPhoto() == null && keysNow.getCutout() === CutoutPhase.NONE,
         null,
         4,
         null
      );
      first.getC().openFiles(CollectionsKt.listOf(png2));
      if (keysNow.getPhoto() != null) {
         val var132: PosterPhoto = keysNow.getPhoto();
         if (var132.getW() == 200 && keysNow.getStickers().size() == 1 && first.getC().getLibrary().size() == 1) {
            var133 = true;
            break label377;
         }
      }

      var133 = false;
   }

   label365: {
      Checks.check$default(c, "drop: anywhere else the same file becomes the photo and no sticker is added", var133, null, 4, null);
      Checks.check$default(
         c,
         "drop: the sticker zone and the screen have their own highlight flags",
         !first.getC().getStickerDropHover() && !first.getC().getDropHover(),
         null,
         4,
         null
      );
      first = new Rig(0, null, null, null, null, null, null, null, null, folder, false, 1535, null);
      var28 = PosterStickerLibrary.INSTANCE.list(folder);
      var113 = c;
      var10001 = "stiker saya: a poster opened on a library with 4 pictures shows 4 in the grid";
      if (first.getC().getLibrary().size() == 4) {
         val var29: java.lang.Iterable = first.getC().getLibrary() as java.lang.Iterable;
         val var49: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var29, 10));

         for (Object item$iv$iv : var29) {
            var49.add((var75 as StickerLibItem).getKey());
         }

         val var19: java.util.List = var49 as java.util.List;
         var113 = c;
         var10001 = "stiker saya: a poster opened on a library with 4 pictures shows 4 in the grid";
         if (var19 == var28) {
            var134 = true;
            break label365;
         }
      }

      var134 = false;
   }

   Checks.check$default(var113, var10001, var134, null, 4, null);
   FilesKt.writeText$default(new File(folder, "s0000000000001000001.png"), "garbage", null, 2, null);
   val var30: Rig = new Rig(0, null, null, null, null, null, null, null, null, folder, false, 1535, null);
   var var40: java.lang.Iterable = var30.getC().getLibrary() as java.lang.Iterable;
   var var54: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var40, 10));

   for (Object item$iv$iv : var40) {
      var54.add((var84 as StickerLibItem).getKey());
   }

   label348: {
      val var91: java.util.List = var54 as java.util.List;
      var114 = c;
      var10001 = "stiker saya: reopening lists the folder, newest first, and skips a file that cannot be read";
      if (var91 == var28 && var28.size() == 4) {
         var40 = var30.getC().getLibrary() as java.lang.Iterable;
         var var115: Boolean;
         if (var40 is java.util.Collection && (var40 as java.util.Collection).isEmpty()) {
            var115 = true;
         } else {
            val var50: java.util.Iterator = var40.iterator();

            while (true) {
               if (!var50.hasNext()) {
                  var115 = true;
                  break;
               }

               val var66: StickerLibItem = var50.next() as StickerLibItem;
               if (var66.getThumb().getWidth() > 160 || var66.getThumb().getHeight() > 160) {
                  var115 = false;
                  break;
               }
            }
         }

         var114 = c;
         var10001 = "stiker saya: reopening lists the folder, newest first, and skips a file that cannot be read";
         if (var115) {
            var135 = true;
            break label348;
         }
      }

      var135 = false;
   }

   var40 = var30.getC().getLibrary() as java.lang.Iterable;
   var54 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var40, 10));

   for (Object item$iv$iv : var40) {
      var54.add((var85 as StickerLibItem).getKey());
   }

   var sx: PosterState;
   label308: {
      var114.check(var10001, var135, (var54 as java.util.List).toString());
      new File(folder, "s0000000000001000001.png").delete();
      var43 = (var30.getC().getLibrary().get(1) as StickerLibItem).getKey();
      sx = var30.getC().getState();
      Checks.check$default(
         c, "stiker saya: a new poster has no picture on it yet", sx.getStickers().isEmpty() && sx.getStickerImages().isEmpty(), null, 4, null
      );
      var30.getC().placeLibrarySticker(var43);
      Checks.check$default(
         c,
         "stiker saya: a tap on a picture of the library reads its file and puts it on the poster, selected",
         sx.getStickers().size() == 1
            && (sx.getStickers().get(0) as PosterSticker).getImageKey() == var43
            && sx.getStickerImages().containsKey(var43)
            && sx.getSelectedSticker() == 0,
         null,
         4,
         null
      );
      var30.getC().placeLibrarySticker(var43);
      var116 = c;
      var10001 = "stiker saya: a second tap puts a second copy on the poster (the picture is read once)";
      if (sx.getStickers().size() == 2) {
         val var51: java.lang.Iterable = sx.getStickers() as java.lang.Iterable;
         var var117: Boolean;
         if (var51 is java.util.Collection && (var51 as java.util.Collection).isEmpty()) {
            var117 = true;
         } else {
            val var68: java.util.Iterator = var51.iterator();

            while (true) {
               if (!var68.hasNext()) {
                  var117 = true;
                  break;
               }

               if (!((var68.next() as PosterSticker).getImageKey() == var43)) {
                  var117 = false;
                  break;
               }
            }
         }

         var116 = c;
         var10001 = "stiker saya: a second tap puts a second copy on the poster (the picture is read once)";
         if (var117 && (sx.getStickers().get(0) as PosterSticker).getId() != (sx.getStickers().get(1) as PosterSticker).getId()) {
            var136 = true;
            break label308;
         }
      }

      var136 = false;
   }

   var var52: java.lang.String;
   label291: {
      Checks.check$default(var116, var10001, var136, null, 4, null);
      var52 = (var30.getC().getLibrary().get(0) as StickerLibItem).getKey();
      var30.getC().placeLibrarySticker(var52);
      PosterController.addSticker$default(var30.getC(), StickerKind.BURUNG, null, 2, null);
      Checks.check$default(c, "stiker saya: three stickers on the poster before the picture is removed", sx.getStickers().size() == 4, null, 4, null);
      var30.getC().removeFromLibrary(var43);
      var118 = c;
      var10001 = "stiker saya: removing a picture deletes its file, takes it out of the grid and off the poster";
      if (!new File(folder, var43).exists()) {
         val var58: java.lang.Iterable = var30.getC().getLibrary() as java.lang.Iterable;
         var var119: Boolean;
         if (var58 is java.util.Collection && (var58 as java.util.Collection).isEmpty()) {
            var119 = true;
         } else {
            val var80: java.util.Iterator = var58.iterator();

            while (true) {
               if (!var80.hasNext()) {
                  var119 = true;
                  break;
               }

               if ((var80.next() as StickerLibItem).getKey() == var43) {
                  var119 = false;
                  break;
               }
            }
         }

         var118 = c;
         var10001 = "stiker saya: removing a picture deletes its file, takes it out of the grid and off the poster";
         if (var119) {
            val var59: java.lang.Iterable = sx.getStickers() as java.lang.Iterable;
            var var120: Boolean;
            if (var59 is java.util.Collection && (var59 as java.util.Collection).isEmpty()) {
               var120 = true;
            } else {
               val var81: java.util.Iterator = var59.iterator();

               while (true) {
                  if (!var81.hasNext()) {
                     var120 = true;
                     break;
                  }

                  if ((var81.next() as PosterSticker).getImageKey() == var43) {
                     var120 = false;
                     break;
                  }
               }
            }

            var118 = c;
            var10001 = "stiker saya: removing a picture deletes its file, takes it out of the grid and off the poster";
            if (var120 && !sx.getStickerImages().containsKey(var43)) {
               var137 = true;
               break label291;
            }
         }
      }

      var137 = false;
   }

   label264: {
      Checks.check$default(var118, var10001, var137, null, 4, null);
      var121 = c;
      var10001 = "stiker saya: the other stickers stay (a picture of another key and the bird) and nothing is selected";
      if (sx.getStickers().size() == 2) {
         val var60: java.lang.Iterable = sx.getStickers() as java.lang.Iterable;
         var var122: Boolean;
         if (var60 is java.util.Collection && (var60 as java.util.Collection).isEmpty()) {
            var122 = false;
         } else {
            val var82: java.util.Iterator = var60.iterator();

            while (true) {
               if (!var82.hasNext()) {
                  var122 = false;
                  break;
               }

               if ((var82.next() as PosterSticker).getImageKey() == var52) {
                  var122 = true;
                  break;
               }
            }
         }

         var121 = c;
         var10001 = "stiker saya: the other stickers stay (a picture of another key and the bird) and nothing is selected";
         if (var122) {
            val var61: java.lang.Iterable = sx.getStickers() as java.lang.Iterable;
            var var123: Boolean;
            if (var61 is java.util.Collection && (var61 as java.util.Collection).isEmpty()) {
               var123 = false;
            } else {
               label450: {
                  for (Object element$iv : var61) {
                     if ((var90 as PosterSticker).getKind() === StickerKind.BURUNG) {
                        var123 = true;
                        break label450;
                     }
                  }

                  var123 = false;
               }
            }

            var121 = c;
            var10001 = "stiker saya: the other stickers stay (a picture of another key and the bird) and nothing is selected";
            if (var123 && sx.getSelectedSticker() == -1) {
               var138 = true;
               break label264;
            }
         }
      }

      var138 = false;
   }

   Checks.check$default(var121, var10001, var138, null, 4, null);
   Checks.check$default(c, "stiker saya: the other file is still in the folder", new File(folder, var52).isFile(), null, 4, null);
   val var62: Rig = new Rig(0, null, null, null, null, null, null, null, null, new File(root, "limit"), false, 1535, null);

   for (int n = 0; n < 30; n++) {
      PosterController.addSticker$default(var62.getC(), if (var73 % 2 == 0) StickerKind.BURUNG else StickerKind.KILAU, null, 2, null);
   }

   var var74: Rig;
   var var139: ImageBitmap;
   label221: {
      var62.getC().importStickers(CollectionsKt.listOf(png1));
      c.check(
         "stiker saya: at 30 stickers an import still reaches the library but says the poster is full",
         var62.getC().getLibrary().size() == 1 && var62.getC().getState().getStickers().size() == 30 && var62.lastError() == "Paling banyak 30 stiker.",
         java.lang.String.valueOf(var62.lastError())
      );
      var62.getC().placeLibrarySticker((var62.getC().getLibrary().get(0) as StickerLibItem).getKey());
      Checks.check$default(
         c, "stiker saya: and a tap on a picture is refused with the same message", var62.getC().getState().getStickers().size() == 30, null, 4, null
      );
      var74 = new Rig(0, null, null, null, null, null, null, null, null, new File(root, "missing"), false, 1535, null);
      var124 = var74.getC().getLibrary();
      var130 = new StickerLibItem;
      val var10004: StickerLibItem = CollectionsKt.firstOrNull(var74.getC().getLibrary() as java.util.List) as StickerLibItem;
      if (var10004 != null) {
         var139 = var10004.getThumb();
         if (var139 != null) {
            break label221;
         }
      }

      var139 = ImageBitmapKt.ImageBitmap-x__-hDU$default(2, 2, 0, false, null, 28, null);
   }

   var130./* $VF: Unable to resugar constructor */<init>("s000.png", var139);
   var124.add(var130);
   var74.getC().placeLibrarySticker("s000.png");
   c.check(
      "stiker saya: a picture whose file is gone is told, taken out of the grid and nothing is added",
      var74.lastError() == "Stiker tidak bisa dibuka." && var74.getC().getLibrary().isEmpty() && var74.getC().getState().getStickers().isEmpty(),
      java.lang.String.valueOf(var74.lastError())
   );
   Checks.check$default(
      c,
      "stiker saya: a custom sticker without a loaded picture is refused",
      new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null).getC().getState().addSticker(StickerKind.CUSTOM, "nokey.png") == -1
         && PosterState.addSticker$default(
               new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null).getC().getState(), StickerKind.CUSTOM, null, 2, null
            )
            == -1,
      null,
      4,
      null
   );
   var30.getC().release();
   Checks.check$default(
      c,
      "stiker saya: leaving the screen frees the stickers, their pictures and the grid",
      var30.getC().getState().getStickers().isEmpty() && var30.getC().getState().getStickerImages().isEmpty() && var30.getC().getLibrary().isEmpty(),
      null,
      4,
      null
   );
   FilesKt.deleteRecursively(root);
}

private fun stickerAspectChecks(c: Checks) {
   var var2: Pair = stickerAspectChecks$poster$default(500, 200, 0.0F, false, 12, null);
   var r: Rig = var2.component1() as Rig;
   var s: PosterSticker = var2.component2() as PosterSticker;
   var asp: Float = PosterGeometry.INSTANCE.stickerAspect(s, r.getC().getState().getStickerImages() as MutableMap<java.lang.String, ImageBitmap>);
   Checks.check$default(
      c,
      "stiker lebar: the aspect of a 500 x 200 picture is 2.5, and that of a bird is 1",
      near$default(asp, 2.5F, 0.0F, 4, null)
         && PosterGeometry.INSTANCE
               .stickerAspect(
                  new PosterSticker(9, StickerKind.BURUNG, 0.0F, 0.0F, 0.0F, 0.0F, false, null, 240, null),
                  r.getC().getState().getStickerImages() as MutableMap<java.lang.String, ImageBitmap>
               )
            == 1.0F,
      null,
      4,
      null
   );
   r.getC().pointerDown(615.0F, 545.0F);
   Checks.check$default(
      c, "stiker lebar: a press at its real corner (115 right, 45 down) selects it", r.getC().getState().getSelectedSticker() == 0, null, 4, null
   );
   r.getC().pointerUp();
   r.getC().selectSticker(-1);
   r.getC().pointerDown(500.0F, 430.0F);
   var off: Int = r.getC().getState().getSelectedSticker();
   r.getC().pointerUp();
   r.getC().pointerDown(500.0F, 570.0F);
   val below: Int = r.getC().getState().getSelectedSticker();
   r.getC().pointerUp();
   Checks.check$default(
      c,
      "stiker lebar: a press 70 above or below the centre (outside its thin box, inside a square one) does not select it",
      off == -1 && below == -1,
      null,
      4,
      null
   );
   val hx: Pair = PosterEdit.INSTANCE.stickerHandle(s, asp);
   var hy: Float = (hx.component1() as java.lang.Number).floatValue();
   val twice: Float = (hx.component2() as java.lang.Number).floatValue();
   c.check(
      "stiker lebar: the corner handle is at the real bottom-right corner (620, 548), not at the square's (620, 620)",
      near(hy, 620.0F, 0.01F) && near(twice, 548.0F, 0.01F),
      "$hy $twice"
   );
   Checks.check$default(
      c,
      "stiker lebar: the screen's own test and the picture's agree on the handle",
      PosterGeometry.INSTANCE.stickerHandle(s, asp) == TuplesKt.to(hy, twice),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "stiker lebar: the handle is hit at the real corner and not at the square's corner",
      PosterEdit.INSTANCE.onStickerHandle(s, 620.0F, 548.0F, asp) && !PosterEdit.INSTANCE.onStickerHandle(s, 620.0F, 620.0F, asp),
      null,
      4,
      null
   );
   val d: PosterSticker = PosterEdit.INSTANCE.draggedHandle(s, 740.0F, 596.0F, asp);
   c.check(
      "stiker lebar: pulling the handle to twice the distance doubles the size and keeps the turn",
      near(d.getScale(), 2.0F, 0.001F) && near(d.getRotation(), 0.0F, 0.01F),
      java.lang.String.valueOf(d)
   );
   val corner: Float = (float)Math.hypot((double)120.0F, (double)48.0F);
   val cornerx: Double = Math.toDegrees(Math.atan2(48.0, 120.0));
   val turned: PosterSticker = PosterEdit.INSTANCE
      .draggedHandle(
         s,
         500.0F + corner * (float)Math.cos(Math.toRadians(cornerx + (double)30)),
         500.0F + corner * (float)Math.sin(Math.toRadians(cornerx + (double)30)),
         asp
      );
   c.check(
      "stiker lebar: pulling it 30 degrees round turns the sticker 30 degrees and keeps the size",
      near(turned.getRotation(), 30.0F, 0.05F) && near(turned.getScale(), 1.0F, 0.001F),
      java.lang.String.valueOf(turned)
   );
   r.getC().pointerDown(500.0F, 500.0F);
   r.getC().pointerUp();
   r.getC().pointerDown(620.0F, 548.0F);
   r.getC().pointerMove(740.0F, 596.0F);
   r.getC().pointerUp();
   c.check(
      "stiker lebar: a press on the real handle and a drag outward doubles the size through the controller",
      near((r.getC().getState().getStickers().get(0) as PosterSticker).getScale(), 2.0F, 0.01F)
         && near((r.getC().getState().getStickers().get(0) as PosterSticker).getRotation(), 0.0F, 0.1F)
         && r.getC().getState().getSelectedSticker() == 0,
      java.lang.String.valueOf(r.getC().getState().getStickers().get(0))
   );
   val k: FloatArray = PosterGeometry.INSTANCE.stickerBounds(s, asp);
   Checks.check$default(
      c,
      "stiker lebar: the 4 corners of its bounds are 240 x 96 (the picture's proportions, not a square)",
      near((float)Math.hypot((double)(k[2] - k[0]), (double)(k[3] - k[1])), 240.0F, 0.01F)
         && near((float)Math.hypot((double)(k[4] - k[2]), (double)(k[5] - k[3])), 96.0F, 0.01F),
      null,
      4,
      null
   );
   var2 = stickerAspectChecks$poster$default(200, 500, 0.0F, false, 12, null);
   r = var2.component1() as Rig;
   s = var2.component2() as PosterSticker;
   asp = PosterGeometry.INSTANCE.stickerAspect(s, r.getC().getState().getStickerImages() as MutableMap<java.lang.String, ImageBitmap>);
   Checks.check$default(c, "stiker tinggi: the aspect of a 200 x 500 picture is 0.4", near$default(asp, 0.4F, 0.0F, 4, null), null, 4, null);
   r.getC().pointerDown(545.0F, 615.0F);
   Checks.check$default(
      c, "stiker tinggi: a press at its real corner (45 right, 115 down) selects it", r.getC().getState().getSelectedSticker() == 0, null, 4, null
   );
   r.getC().pointerUp();
   r.getC().selectSticker(-1);
   r.getC().pointerDown(570.0F, 500.0F);
   off = r.getC().getState().getSelectedSticker();
   r.getC().pointerUp();
   Checks.check$default(c, "stiker tinggi: a press 70 to the side (outside its thin box) does not select it", off == -1, null, 4, null);
   val var33: Pair = PosterEdit.INSTANCE.stickerHandle(s, asp);
   val hxx: Float = (var33.component1() as java.lang.Number).floatValue();
   hy = (var33.component2() as java.lang.Number).floatValue();
   c.check("stiker tinggi: the handle is at the real bottom-right corner (548, 620)", near(hxx, 548.0F, 0.01F) && near(hy, 620.0F, 0.01F), "$hxx $hy");
   val twicex: PosterSticker = PosterEdit.INSTANCE.draggedHandle(s, 596.0F, 740.0F, asp);
   c.check(
      "stiker tinggi: pulling the handle to twice the distance doubles the size and keeps the turn",
      near(twicex.getScale(), 2.0F, 0.001F) && near(twicex.getRotation(), 0.0F, 0.01F),
      java.lang.String.valueOf(twicex)
   );
   val dx: Float = (float)Math.hypot((double)48.0F, (double)120.0F);
   val cornerx: Double = Math.toDegrees(Math.atan2(120.0, 48.0));
   val turnedx: PosterSticker = PosterEdit.INSTANCE
      .draggedHandle(
         s, 500.0F + dx * (float)Math.cos(Math.toRadians(cornerx - (double)40)), 500.0F + dx * (float)Math.sin(Math.toRadians(cornerx - (double)40)), asp
      );
   c.check(
      "stiker tinggi: pulling it 40 degrees the other way turns the sticker -40 degrees",
      near(turnedx.getRotation(), -40.0F, 0.05F) && near(turnedx.getScale(), 1.0F, 0.001F),
      java.lang.String.valueOf(turnedx)
   );
   r.getC().pointerDown(500.0F, 500.0F);
   r.getC().pointerUp();
   r.getC().pointerDown(548.0F, 620.0F);
   r.getC().pointerMove(596.0F, 740.0F);
   r.getC().pointerUp();
   c.check(
      "stiker tinggi: a drag of the real handle outward doubles the size through the controller",
      near((r.getC().getState().getStickers().get(0) as PosterSticker).getScale(), 2.0F, 0.01F)
         && near((r.getC().getState().getStickers().get(0) as PosterSticker).getRotation(), 0.0F, 0.1F),
      java.lang.String.valueOf(r.getC().getState().getStickers().get(0))
   );
   var2 = stickerAspectChecks$poster(500, 200, 90.0F, true);
   r = var2.component1() as Rig;
   s = var2.component2() as PosterSticker;
   asp = PosterGeometry.INSTANCE.stickerAspect(s, r.getC().getState().getStickerImages() as MutableMap<java.lang.String, ImageBitmap>);
   r.getC().pointerDown(500.0F, 610.0F);
   Checks.check$default(
      c,
      "stiker diputar dan dicerminkan: a press 110 below the centre (inside the turned box) selects it",
      r.getC().getState().getSelectedSticker() == 0,
      null,
      4,
      null
   );
   r.getC().pointerUp();
   r.getC().selectSticker(-1);
   r.getC().pointerDown(610.0F, 500.0F);
   off = r.getC().getState().getSelectedSticker();
   r.getC().pointerUp();
   Checks.check$default(c, "stiker diputar dan dicerminkan: a press 110 to the side (where the unturned box was) does not", off == -1, null, 4, null);
   val var34: Pair = PosterEdit.INSTANCE.stickerHandle(s, asp);
   val hxxx: Float = (var34.component1() as java.lang.Number).floatValue();
   hy = (var34.component2() as java.lang.Number).floatValue();
   c.check(
      "stiker diputar dan dicerminkan: the handle is at (452, 620): the bottom-right corner (120, 48) turned a quarter clockwise; mirroring does not move it",
      near(hxxx, 452.0F, 0.01F) && near(hy, 620.0F, 0.01F),
      "$hxxx $hy"
   );
   val twicexx: PosterSticker = PosterEdit.INSTANCE.draggedHandle(s, 404.0F, 740.0F, asp);
   c.check(
      "stiker diputar dan dicerminkan: pulling the handle to twice the distance doubles the size and keeps the turn at 90",
      near(twicexx.getScale(), 2.0F, 0.001F) && near(twicexx.getRotation(), 90.0F, 0.01F),
      java.lang.String.valueOf(twicexx)
   );
   r.getC().pointerDown(500.0F, 500.0F);
   r.getC().pointerUp();
   r.getC().pointerDown(452.0F, 620.0F);
   r.getC().pointerMove(404.0F, 740.0F);
   r.getC().pointerUp();
   c.check(
      "stiker diputar dan dicerminkan: and the same drag through the controller",
      near((r.getC().getState().getStickers().get(0) as PosterSticker).getScale(), 2.0F, 0.01F)
         && near((r.getC().getState().getStickers().get(0) as PosterSticker).getRotation(), 90.0F, 0.1F)
         && (r.getC().getState().getStickers().get(0) as PosterSticker).getFlip(),
      java.lang.String.valueOf(r.getC().getState().getStickers().get(0))
   );
   Checks.check$default(
      c,
      "stiker: with no picture the aspect is 1 and the hit test is a square",
      PosterGeometry.INSTANCE.stickerAspect(new PosterSticker(1, StickerKind.CUSTOM, 0.0F, 0.0F, 0.0F, 0.0F, false, "gone.png", 112, null), MapsKt.emptyMap())
            == 1.0F
         && PosterEdit.INSTANCE
               .hitSticker(
                  CollectionsKt.listOf(new PosterSticker(1, StickerKind.CUSTOM, 500.0F, 500.0F, 0.0F, 0.0F, false, "gone.png", 112, null)),
                  500.0F,
                  600.0F,
                  MapsKt.emptyMap()
               )
            == 0,
      null,
      4,
      null
   );
}

private fun cardStyleChecks(c: Checks) {
   var r: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   var a: PosterState = r.getC().getState();
   val b: java.util.List = a.getPoses().toList();
   r.getC().selectCard(1);
   r.getC().updateCard(PosterUiTestKt::cardStyleChecks$lambda$0$0);
   val d: CardPose = a.getPoses().get(1) as CardPose;
   Checks.check$default(
      c,
      "kartu: Miring tegak, Miring datar, Angkat, Ukuran and Putar all change the selected card",
      d.getTiltX() == 20.0F && d.getTiltY() == -33.0F && d.getLift() == 0.9F && d.getScale() == 1.1F && d.getRotation() == 12.0F,
      null,
      4,
      null
   );
   val e: java.lang.Iterable = CollectionsKt.getIndices(a.getPoses() as java.util.Collection) as java.lang.Iterable;
   var var10000: Boolean;
   if (e is java.util.Collection && (e as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val `destination$iv$iv`: java.util.Iterator = e.iterator();

      while (true) {
         if (!`destination$iv$iv`.hasNext()) {
            var10000 = true;
            break;
         }

         val `$i$f$mapTo`: Int = (`destination$iv$iv` as IntIterator).nextInt();
         if (`$i$f$mapTo` != 1 && !(a.getPoses().get(`$i$f$mapTo`) == b.get(`$i$f$mapTo`))) {
            var10000 = false;
            break;
         }
      }
   }

   Checks.check$default(c, "kartu: the other cards are left alone", var10000, null, 4, null);
   r.getC().selectCard(-1);
   r.getC().updateCard(PosterUiTestKt::cardStyleChecks$lambda$0$2);
   Checks.check$default(c, "kartu: with no card selected the sliders change nothing", (a.getPoses().get(1) as CardPose).getLift() == 0.9F, null, 4, null);
   Checks.check$default(
      c,
      "kartu: a new card floats at the middle (lift 0.5)",
      new CardPose(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null).getLift() == 0.5F,
      null,
      4,
      null
   );
   r.getC().selectCard(1);
   r.getC().resetCard(1);
   Checks.check$default(
      c,
      "kartu: 'Atur ulang kartu' puts it back, lift and tilt included",
      a.getPoses().get(1) == PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 5).get(1),
      null,
      4,
      null
   );
   val sx: PosterState = new PosterState();
   var var43: Boolean = true;

   for (CardSlider sl : CardSlider.getEntries()) {
      PosterStyleEdit.INSTANCE.setSlider(sx, var60, 0.37F);
      if (!near$default(PosterStyleEdit.INSTANCE.value(sx, var60), 0.37F, 0.0F, 4, null)) {
         var43 = false;
      }

      PosterStyleEdit.INSTANCE.setSlider(sx, var60, 4.0F);
      if (PosterStyleEdit.INSTANCE.value(sx, var60) != 1.0F) {
         var43 = false;
      }

      PosterStyleEdit.INSTANCE.setSlider(sx, var60, -4.0F);
      if (PosterStyleEdit.INSTANCE.value(sx, var60) != 0.0F) {
         var43 = false;
      }
   }

   var var10001: java.lang.String;
   var var10002: Boolean;
   label335: {
      Checks.check$default(c, "gaya kartu: each of the seven glass sliders reads and writes its own field and is held to 0..1", var43, null, 4, null);
      var50 = new PosterState();
      PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.PERSPEKTIF, 0.2F);
      PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.KETEBALAN, 0.9F);
      PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.SUDUT, 0.1F);
      PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.KEDALAMAN, 0.8F);
      Checks.check$default(
         c,
         "gaya kartu: perspective, thickness, corner and depth of field belong to no material (the chip stays lit)",
         PosterStyleEdit.INSTANCE.isLit(var50, CardMaterial.ASAP),
         null,
         4,
         null
      );
      PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.KACA_BURAM, 0.3F);
      var104 = c;
      var10001 = "gaya kartu: moving the frost by hand lights no glass chip";
      if (var50.getMaterialCustom()) {
         val var61: java.lang.Iterable = CardMaterial.getEntries() as java.lang.Iterable;
         if (var61 is java.util.Collection && (var61 as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            val var87: java.util.Iterator = var61.iterator();

            while (true) {
               if (!var87.hasNext()) {
                  var10000 = true;
                  break;
               }

               if (PosterStyleEdit.INSTANCE.isLit(var50, var87.next() as CardMaterial)) {
                  var10000 = false;
                  break;
               }
            }
         }

         var104 = c;
         var10001 = "gaya kartu: moving the frost by hand lights no glass chip";
         if (var10000) {
            var10002 = true;
            break label335;
         }
      }

      var10002 = false;
   }

   Checks.check$default(var104, var10001, var10002, null, 4, null);
   PosterStyleEdit.INSTANCE.setMaterial(var50, CardMaterial.BENING);
   c.check(
      "gaya kartu: a glass chip sets frost, opacity and gloss together and lights itself",
      PosterStyleEdit.INSTANCE.isLit(var50, CardMaterial.BENING)
         && near$default(var50.getCardFrost(), 0.35F, 0.0F, 4, null)
         && near$default(var50.getCardOpacity(), 0.45F, 0.0F, 4, null)
         && near$default(var50.getCardGloss(), 0.7F, 0.0F, 4, null),
      "${var50.getCardFrost()} ${var50.getCardOpacity()} ${var50.getCardGloss()}"
   );
   PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.KEKERUHAN, 0.5F);
   Checks.check$default(c, "gaya kartu: the opacity and the gloss also leave the chip unlit", var50.getMaterialCustom(), null, 4, null);
   PosterStyleEdit.INSTANCE.setMaterial(var50, CardMaterial.SUSU);
   PosterStyleEdit.INSTANCE.setSlider(var50, CardSlider.PANTULAN, 0.9F);
   Checks.check$default(c, "gaya kartu: and the gloss too", var50.getMaterialCustom(), null, 4, null);
   val var62: java.lang.Iterable = CardMaterial.getEntries() as java.lang.Iterable;
   val var93: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var62, 10));

   for (Object item$iv$iv : var62) {
      val m: CardMaterial = var99 as CardMaterial;
      val var17: PosterState = new PosterState();
      var17.applyMaterial(m);
      var93.add(new Triple(var17.getCardFrost(), var17.getCardOpacity(), var17.getCardGloss()));
   }

   Checks.check$default(
      c, "gaya kartu: the four glasses are different from each other", CollectionsKt.toSet(var93 as java.util.List).size() == 4, null, 4, null
   );
   val sxx: PosterState = new PosterState();
   var eachx: Boolean = true;

   for (ShadowSlider sl : ShadowSlider.getEntries()) {
      PosterStyleEdit.INSTANCE.setSlider(sxx, var63, 0.61F);
      if (!near$default(PosterStyleEdit.INSTANCE.value(sxx, var63), 0.61F, 0.0F, 4, null)) {
         eachx = false;
      }

      PosterStyleEdit.INSTANCE.setSlider(sxx, var63, 9.0F);
      if (PosterStyleEdit.INSTANCE.value(sxx, var63) != 1.0F) {
         eachx = false;
      }

      PosterStyleEdit.INSTANCE.setSlider(sxx, var63, -9.0F);
      if (PosterStyleEdit.INSTANCE.value(sxx, var63) != 0.0F) {
         eachx = false;
      }
   }

   Checks.check$default(c, "bayangan: Kekuatan, Kabur and Jarak read and write their own field and are held to 0..1", eachx, null, 4, null);
   PosterStyleEdit.INSTANCE.setShadowAngle(sxx, 200.0F);
   Checks.check$default(c, "bayangan: Arah takes 0 to 360 degrees as given", near$default(sxx.getShadowAngle(), 200.0F, 0.0F, 4, null), null, 4, null);
   PosterStyleEdit.INSTANCE.setShadowAngle(sxx, -30.0F);
   Checks.check$default(c, "bayangan: -30 degrees is 330", near$default(sxx.getShadowAngle(), 330.0F, 0.0F, 4, null), null, 4, null);
   PosterStyleEdit.INSTANCE.setShadowAngle(sxx, 400.0F);
   Checks.check$default(c, "bayangan: 400 degrees is 40", near$default(sxx.getShadowAngle(), 40.0F, 0.0F, 4, null), null, 4, null);
   PosterStyleEdit.INSTANCE.setShadowAngle(sxx, 360.0F);
   Checks.check$default(c, "bayangan: 360 is 0", near$default(sxx.getShadowAngle(), 0.0F, 0.0F, 4, null), null, 4, null);
   var var52: Boolean = true;

   for (ShadowTone t : ShadowTone.getEntries()) {
      PosterStyleEdit.INSTANCE.setShadowTone(sxx, var72);
      if (sxx.getShadowTone() != var72) {
         var52 = false;
      }
   }

   Checks.check$default(c, "bayangan: Netral, Hangat and Warna sampul can each be chosen", var52, null, 4, null);
   val sxxx: PosterState = new PosterState();

   for (CardSlider sl : CardSlider.getEntries()) {
      PosterStyleEdit.INSTANCE.setSlider(sxxx, var53, 0.05F);
   }

   for (ShadowSlider sl : ShadowSlider.getEntries()) {
      PosterStyleEdit.INSTANCE.setSlider(sxxx, var54, 0.95F);
   }

   PosterStyleEdit.INSTANCE.setShadowAngle(sxxx, 10.0F);
   PosterStyleEdit.INSTANCE.setShadowTone(sxxx, ShadowTone.SAMPUL);
   PosterStyleEdit.INSTANCE.setMaterial(sxxx, CardMaterial.GELAP);
   PosterStyleEdit.INSTANCE.setSlider(sxxx, CardSlider.PANTULAN, 0.99F);
   PosterStyleEdit.INSTANCE.reset(sxxx);
   a = new PosterState();
   Checks.check$default(
      c,
      "gaya kartu: 'Atur ulang gaya kartu' gives back every glass and shadow value of a new poster, and lights the glass chip again",
      sxxx.getMaterial() === a.getMaterial()
         && !sxxx.getMaterialCustom()
         && sxxx.getCardPerspective() == a.getCardPerspective()
         && sxxx.getCardThickness() == a.getCardThickness()
         && sxxx.getCardFrost() == a.getCardFrost()
         && sxxx.getCardOpacity() == a.getCardOpacity()
         && sxxx.getCardCorner() == a.getCardCorner()
         && sxxx.getCardGloss() == a.getCardGloss()
         && sxxx.getCardDof() == a.getCardDof()
         && sxxx.getShadowStrength() == a.getShadowStrength()
         && sxxx.getShadowBlur() == a.getShadowBlur()
         && sxxx.getShadowDistance() == a.getShadowDistance()
         && sxxx.getShadowAngle() == a.getShadowAngle()
         && sxxx.getShadowTone() === a.getShadowTone(),
      null,
      4,
      null
   );
   var var26: java.lang.Iterable = CardSlider.getEntries() as java.lang.Iterable;
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10));

   for (Object item$iv$iv : var26) {
      `destination$iv$ivx`.add((var78 as CardSlider).getLabel());
   }

   label249: {
      var var22: java.util.List = `destination$iv$ivx` as java.util.List;
      var106 = c;
      var10001 = "gaya kartu: the words on the controls";
      if (var22 == CollectionsKt.listOf(new java.lang.String[]{"Perspektif", "Ketebalan", "Kaca buram", "Kekeruhan", "Sudut", "Pantulan", "Kedalaman bidang"})) {
         var26 = ShadowSlider.getEntries() as java.lang.Iterable;
         val `destination$iv$ivxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10));

         for (Object item$iv$iv : var26) {
            `destination$iv$ivxx`.add((var79 as ShadowSlider).getLabel());
         }

         var22 = `destination$iv$ivxx` as java.util.List;
         var106 = c;
         var10001 = "gaya kartu: the words on the controls";
         if (var22 == CollectionsKt.listOf(new java.lang.String[]{"Kekuatan", "Kabur", "Jarak"})) {
            var26 = ShadowTone.getEntries() as java.lang.Iterable;
            val `destination$iv$ivxxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10));

            for (Object item$iv$iv : var26) {
               `destination$iv$ivxxx`.add((var80 as ShadowTone).getLabel());
            }

            var22 = `destination$iv$ivxxx` as java.util.List;
            var106 = c;
            var10001 = "gaya kartu: the words on the controls";
            if (var22 == CollectionsKt.listOf(new java.lang.String[]{"Netral", "Hangat", "Warna sampul"})) {
               var26 = CardMaterial.getEntries() as java.lang.Iterable;
               val `destination$iv$ivxxxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var26, 10));

               for (Object item$iv$iv : var26) {
                  `destination$iv$ivxxxx`.add((var81 as CardMaterial).getLabel());
               }

               var22 = `destination$iv$ivxxxx` as java.util.List;
               var106 = c;
               var10001 = "gaya kartu: the words on the controls";
               if (var22 == CollectionsKt.listOf(new java.lang.String[]{"Kaca asap", "Kaca bening", "Kaca susu", "Gelap"})) {
                  var10002 = true;
                  break label249;
               }
            }
         }
      }

      var10002 = false;
   }

   Checks.check$default(var106, var10001, var10002, null, 4, null);
   r = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   val var48: Int = r.getC().signature();
   PosterStyleEdit.INSTANCE.setSlider(r.getC().getState(), ShadowSlider.KEKUATAN, 0.1F);
   val var59: Int = r.getC().signature();
   PosterController.addSticker$default(r.getC(), StickerKind.BURUNG, null, 2, null);
   val var69: Int = r.getC().signature();
   PosterStyleEdit.INSTANCE.setShadowTone(r.getC().getState(), ShadowTone.HANGAT);
   Checks.check$default(
      c,
      "gaya kartu: a changed shadow, a sticker and a shadow tone each change what the leave question compares",
      var48 != var59 && var59 != var69 && var69 != r.getC().signature(),
      null,
      4,
      null
   );
}

private fun entryChecks(c: Checks) {
   val liked: java.util.List = PosterDevData.INSTANCE.songItems(3);
   val queue: java.util.List = CollectionsKt.drop(PosterDevData.INSTANCE.songItems(8), 3);
   var poster: java.lang.Iterable = PosterEntry.INSTANCE.paletteSongs(liked, queue);
   var var6: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(poster, 10));

   for (Object item$iv$iv : poster) {
      var6.add((`item$iv$iv` as SongItem).getId());
   }

   var var15: java.util.List = var6 as java.util.List;
   poster = liked;
   var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(liked, 10));

   for (Object item$iv$iv : poster) {
      var6.add((var44 as SongItem).getId());
   }

   Checks.check$default(c, "entry: Ctrl+K offers the liked songs first", var15 == var6 as java.util.List, null, 4, null);
   poster = PosterEntry.INSTANCE.paletteSongs(CollectionsKt.emptyList(), queue);
   var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(poster, 10));

   for (Object item$iv$iv : poster) {
      var6.add((var45 as SongItem).getId());
   }

   var15 = var6 as java.util.List;
   poster = queue;
   var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(queue, 10));

   for (Object item$iv$iv : poster) {
      var6.add((var46 as SongItem).getId());
   }

   Checks.check$default(c, "entry: with nothing liked it offers the queue", var15 == var6 as java.util.List, null, 4, null);
   Checks.check$default(
      c,
      "entry: with neither it offers nothing",
      PosterEntry.INSTANCE.paletteSongs(CollectionsKt.emptyList(), CollectionsKt.emptyList()).isEmpty(),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "entry: a song in the list twice is offered once",
      PosterEntry.INSTANCE.paletteSongs(CollectionsKt.plus(liked, liked), CollectionsKt.emptyList()).size() == 3,
      null,
      4,
      null
   );
   val var20: Route.Poster = new Route.Poster(PosterDevData.songs$default(PosterDevData.INSTANCE, 3, false, 2, null));
   var var24: java.lang.Iterable = var20.getSongs();
   var `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var24, 10));

   for (Object item$iv$iv : var24) {
      `destination$iv$ivx`.add((var52 as PosterSong).getId());
   }

   var15 = `destination$iv$ivx` as java.util.List;
   var24 = liked;
   `destination$iv$ivx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(liked, 10));

   for (Object item$iv$iv : var24) {
      `destination$iv$ivx`.add((var53 as SongItem).getId());
   }

   Checks.check$default(
      c,
      "entry: Route.Poster carries the chosen songs (as poster songs, ids kept)",
      var15 == `destination$iv$ivx` as java.util.List && var20 == Route.Poster.copy$default(var20, null, 1, null),
      null,
      4,
      null
   );
   val var28: PosterSong = PosterModelKt.toPosterSong(liked.get(0) as SongItem);
   Checks.check$default(
      c,
      "entry: a SongItem becomes a poster song with its title and artist",
      var28.getId() == (liked.get(0) as SongItem).getId() && var28.getTitle() == (liked.get(0) as SongItem).getTitle() && var28.getArtist() == "Kelana",
      null,
      4,
      null
   );
   Toasts.INSTANCE.windowReady();
   val var26: IntRef = new IntRef();
   Toasts.INSTANCE.show("Poster tersimpan", false, "Buka folder", PosterUiTestKt::entryChecks$lambda$7);
   val var29: Toasts.Toast = CollectionsKt.lastOrNull(Toasts.INSTANCE.getItems() as java.util.List) as Toasts.Toast;
   Checks.check$default(
      c,
      "toast: a message can carry a button label and an action",
      (if (var29 != null) var29.getText() else null) == "Poster tersimpan" && var29.getActionLabel() == "Buka folder" && var29.getAction() != null,
      null,
      4,
      null
   );
   if (var29 != null) {
      val var10000: Function0 = var29.getAction();
      if (var10000 != null) {
         var10000.invoke();
      }
   }

   var var69: Boolean;
   label71: {
      Checks.check$default(c, "toast: the action runs", var26.element == 1, null, 4, null);
      Toasts.show$default(Toasts.INSTANCE, "Biasa", false, null, null, 14, null);
      val var10002: Toasts.Toast = CollectionsKt.lastOrNull(Toasts.INSTANCE.getItems() as java.util.List) as Toasts.Toast;
      if ((if (var10002 != null) var10002.getActionLabel() else null) == null) {
         val var68: Toasts.Toast = CollectionsKt.lastOrNull(Toasts.INSTANCE.getItems() as java.util.List) as Toasts.Toast;
         if ((if (var68 != null) var68.getAction() else null) == null) {
            var69 = true;
            break label71;
         }
      }

      var69 = false;
   }

   Checks.check$default(c, "toast: a plain message has no button", var69, null, 4, null);
   Toasts.INSTANCE.getItems().clear();
}

private fun sceneChecks(c: Checks) {
   for (Pair var39 : CollectionsKt.listOf(new Pair[]{TuplesKt.to(1048, 774), TuplesKt.to(748, 584)})) {
      val w: Int = (var39.component1() as java.lang.Number).intValue();
      val h: Int = (var39.component2() as java.lang.Number).intValue();
      val r: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
      val var6: Pair = PosterDevData.portrait$default(PosterDevData.INSTANCE, 0, 0, 3, null);
      val file: File = var6.component1() as File;
      val mask: ByteArray = var6.component2() as ByteArray;
      val photo: Photo = PhotoLoader.load$default(PhotoLoader.INSTANCE, file, 0, 2, null);
      val var10000: PosterState = r.getC().getState();
      val var10004: ByteArray = Arrays.copyOf(mask, mask.length);
      var10000.setPhoto(new PosterPhoto(photo, var10004));
      r.getC().getState().setCutout(CutoutPhase.DONE);
      val done: IntRef = new IntRef();
      val scene: ImageComposeScene = new ImageComposeScene(
         w,
         h,
         DensityKt.Density$default(1.0F, 0.0F, 2, null),
         null,
         ComposableLambdaKt.composableLambdaInstance(-1464365770, true, PosterUiTestKt::sceneChecks$lambda$0) as Function2,
         8,
         null
      );
      val t: LongRef = new LongRef();
      val b: Byte = 6;

      for (int s = 0; s < b; s++) {
         sceneChecks$frame(t, scene);
      }

      val var40: Rect = r.getC().getPreviewBounds();
      c.check(
         "screen $w x $h: the picture is laid out, 9:16, and inside the page above the player bar",
         var40.getRight() - var40.getLeft() > 100.0F
            && Math.abs((var40.getRight() - var40.getLeft()) / (var40.getBottom() - var40.getTop()) - 0.5625F) < 0.01F
            && var40.getBottom() <= (float)h - 90.0F
            && var40.getRight() <= (float)w,
         java.lang.String.valueOf(var40)
      );
      val var41: Float = (var40.getRight() - var40.getLeft()) / 1080;
      val var44: CardPose = r.getC().getState().getPoses().get(4) as CardPose;
      sceneChecks$press(scene, sceneChecks$at(var40, var41, var44.getX(), var44.getY()));
      sceneChecks$frame(t, scene);
      sceneChecks$drag(scene, sceneChecks$at(var40, var41, var44.getX() + 40.0F, var44.getY() + 40.0F));
      sceneChecks$frame(t, scene);
      sceneChecks$drag(scene, sceneChecks$at(var40, var41, var44.getX() + 120.0F, var44.getY() + 90.0F));
      sceneChecks$frame(t, scene);
      sceneChecks$release(scene, sceneChecks$at(var40, var41, var44.getX() + 120.0F, var44.getY() + 90.0F));
      sceneChecks$frame(t, scene);
      val var46: CardPose = r.getC().getState().getPoses().get(4) as CardPose;
      c.check(
         "screen $w x $h: a real press and drag on the picture selects and moves the card",
         r.getC().getState().getSelected() == 4
            && Math.abs(var46.getX() - (var44.getX() + 120.0F)) < 1.5F
            && Math.abs(var46.getY() - (var44.getY() + 90.0F)) < 1.5F,
         "$var46 vs $var44, selected ${r.getC().getState().getSelected()}"
      );
      val scaleBefore: Float = (r.getC().getState().getPoses().get(4) as CardPose).getScale();
      ImageComposeScene.sendPointerEvent-BGSDPeU$default(
         scene,
         PointerEventType.Companion.getScroll-7fucELk(),
         sceneChecks$at(var40, var41, 300.0F, 300.0F),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-1.0F) and 4294967295L),
         0L,
         0,
         null,
         null,
         null,
         null,
         504,
         null
      );
      sceneChecks$frame(t, scene);
      c.check(
         "screen $w x $h: the wheel up over the picture makes the selected card 8 percent bigger",
         Math.abs((r.getC().getState().getPoses().get(4) as CardPose).getScale() - scaleBefore * 1.08F) < 0.002F,
         "${(r.getC().getState().getPoses().get(4) as CardPose).getScale()} from $scaleBefore"
      );
      ImageComposeScene.sendPointerEvent-BGSDPeU$default(
         scene,
         PointerEventType.Companion.getScroll-7fucELk(),
         sceneChecks$at(var40, var41, 300.0F, 300.0F),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1.0F) and 4294967295L),
         0L,
         0,
         null,
         null,
         null,
         null,
         504,
         null
      );
      sceneChecks$frame(t, scene);
      Checks.check$default(
         c,
         "screen $w x $h: the wheel down makes it smaller again",
         Math.abs((r.getC().getState().getPoses().get(4) as CardPose).getScale() - scaleBefore) < 0.002F,
         null,
         4,
         null
      );
      val var48: Long = sceneChecks$at(var40, var41, 70.0F, 90.0F);
      sceneChecks$press(scene, var48);
      sceneChecks$frame(t, scene);
      Checks.check$default(c, "screen $w x $h: a press on the background clears the selection", r.getC().getState().getSelected() == -1, null, 4, null);
      sceneChecks$drag(
         scene,
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(var48 shr 32)) - 20.0F * var41) shl 32 or (long)java.lang.Float.floatToRawIntBits(
               java.lang.Float.intBitsToFloat((int)(var48 and 4294967295L))
            ) and 4294967295L
         )
      );
      sceneChecks$frame(t, scene);
      sceneChecks$release(
         scene,
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(var48 shr 32)) - 20.0F * var41) shl 32 or (long)java.lang.Float.floatToRawIntBits(
               java.lang.Float.intBitsToFloat((int)(var48 and 4294967295L))
            ) and 4294967295L
         )
      );
      sceneChecks$frame(t, scene);
      c.check(
         "screen $w x $h: dragging the background pans the photo (x about -20)",
         r.getC().getState().getPhotoPanX() < -10.0F && r.getC().getState().getPhotoPanX() > -30.0F,
         java.lang.String.valueOf(r.getC().getState().getPhotoPanX())
      );
      r.getC().resetPhotoView();
      val var53: Int = PosterController.addSticker$default(r.getC(), StickerKind.KILAU, null, 2, null);
      sceneChecks$frame(t, scene);
      val var55: PosterSticker = r.getC().getState().getStickers().get(var53) as PosterSticker;
      Checks.check$default(
         c,
         "screen $w x $h: adding a sticker puts it on the poster, selected, with no card selected",
         r.getC().getState().getStickers().size() == 1 && r.getC().getState().getSelectedSticker() == var53 && r.getC().getState().getSelected() == -1,
         null,
         4,
         null
      );
      sceneChecks$press(scene, sceneChecks$at(var40, var41, 70.0F, 90.0F));
      sceneChecks$frame(t, scene);
      sceneChecks$release(scene, sceneChecks$at(var40, var41, 70.0F, 90.0F));
      sceneChecks$frame(t, scene);
      Checks.check$default(
         c, "screen $w x $h: a press on empty space clears the sticker selection", r.getC().getState().getSelectedSticker() == -1, null, 4, null
      );
      sceneChecks$press(scene, sceneChecks$at(var40, var41, var55.getX(), var55.getY()));
      sceneChecks$frame(t, scene);
      sceneChecks$drag(scene, sceneChecks$at(var40, var41, var55.getX() + 30.0F, var55.getY() + 20.0F));
      sceneChecks$frame(t, scene);
      sceneChecks$drag(scene, sceneChecks$at(var40, var41, var55.getX() + 60.0F, var55.getY() + 40.0F));
      sceneChecks$frame(t, scene);
      sceneChecks$release(scene, sceneChecks$at(var40, var41, var55.getX() + 60.0F, var55.getY() + 40.0F));
      sceneChecks$frame(t, scene);
      val var59: PosterSticker = r.getC().getState().getStickers().get(var53) as PosterSticker;
      c.check(
         "screen $w x $h: a press and drag on the sticker selects and moves it",
         r.getC().getState().getSelectedSticker() == var53
            && Math.abs(var59.getX() - (var55.getX() + 60.0F)) < 1.5F
            && Math.abs(var59.getY() - (var55.getY() + 40.0F)) < 1.5F,
         "$var59 from $var55"
      );
      ImageComposeScene.sendPointerEvent-BGSDPeU$default(
         scene,
         PointerEventType.Companion.getScroll-7fucELk(),
         sceneChecks$at(var40, var41, var59.getX(), var59.getY()),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(-1.0F) and 4294967295L),
         0L,
         0,
         null,
         null,
         null,
         null,
         504,
         null
      );
      sceneChecks$frame(t, scene);
      c.check(
         "screen $w x $h: the wheel up over the poster makes the selected sticker 8 percent bigger (not the photo, not a card)",
         Math.abs((r.getC().getState().getStickers().get(var53) as PosterSticker).getScale() - 1.08F) < 0.002F && r.getC().getState().getPhotoZoom() == 1.0F,
         java.lang.String.valueOf((r.getC().getState().getStickers().get(var53) as PosterSticker).getScale())
      );
      val var64: PosterSticker = r.getC().getState().getStickers().get(var53) as PosterSticker;
      val var67: Pair = PosterEdit.stickerHandle$default(PosterEdit.INSTANCE, var64, 0.0F, 2, null);
      val var72: Float = (var67.component1() as java.lang.Number).floatValue();
      val var80: Float = (var67.component2() as java.lang.Number).floatValue();
      val var84: Float = var72 - var64.getX();
      val var89: Float = var80 - var64.getY();
      sceneChecks$press(scene, sceneChecks$at(var40, var41, var72, var80));
      sceneChecks$frame(t, scene);
      sceneChecks$drag(scene, sceneChecks$at(var40, var41, var64.getX() + var84 * 1.5F, var64.getY() + var89 * 1.5F));
      sceneChecks$frame(t, scene);
      sceneChecks$drag(scene, sceneChecks$at(var40, var41, var64.getX() + var84 * 2.0F, var64.getY() + var89 * 2.0F));
      sceneChecks$frame(t, scene);
      sceneChecks$release(scene, sceneChecks$at(var40, var41, var64.getX() + var84 * 2.0F, var64.getY() + var89 * 2.0F));
      sceneChecks$frame(t, scene);
      val var90: PosterSticker = r.getC().getState().getStickers().get(var53) as PosterSticker;
      c.check(
         "screen $w x $h: dragging the corner handle outward doubles the size and keeps the turn",
         Math.abs(var90.getScale() - var64.getScale() * 2.0F) < 0.02F
            && Math.abs(var90.getRotation() - var64.getRotation()) < 0.5F
            && Math.abs(var90.getX() - var64.getX()) < 0.01F,
         "$var90 from $var64"
      );
      scene.sendKeyEvent-ZmokQxo(
         KeyEvent_desktopKt.KeyEvent-4Zc56iI$default(
            Key.Companion.getDelete-EK5gGoQ(), KeyEventType.Companion.getKeyDown-CS__XNY(), 0, false, false, false, false, null, 252, null
         )
      );
      sceneChecks$frame(t, scene);
      Checks.check$default(
         c,
         "screen $w x $h: the Delete key removes the selected sticker",
         r.getC().getState().getStickers().isEmpty() && r.getC().getState().getSelectedSticker() == -1,
         null,
         4,
         null
      );
      scene.sendKeyEvent-ZmokQxo(
         KeyEvent_desktopKt.KeyEvent-4Zc56iI$default(
            Key.Companion.getS-EK5gGoQ(), KeyEventType.Companion.getKeyDown-CS__XNY(), 0, true, false, false, false, null, 244, null
         )
      );
      sceneChecks$frame(t, scene);
      var var102: Checks = c;
      var var109: java.lang.String = "screen $w x $h: Ctrl+S saves the poster (with a fake exporter: one file, 'Poster tersimpan')";
      var `$this$any$iv`: Array<Any> = r.getSaveDir().listFiles();
      var var115: Any = `$this$any$iv`;
      if (`$this$any$iv` == null) {
         var115 = new File[0];
      }

      label183: {
         if (((Object[])var115).length == 1) {
            `$this$any$iv` = r.getSaid();
            var var103: Boolean;
            if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
               var103 = false;
            } else {
               val var32: java.util.Iterator = `$this$any$iv`.iterator();

               while (true) {
                  if (!var32.hasNext()) {
                     var103 = false;
                     break;
                  }

                  val it: Said = var32.next() as Said;
                  if (it.getText() == "Poster tersimpan" && it.getLabel() == "Buka folder") {
                     var103 = true;
                     break;
                  }
               }
            }

            var102 = c;
            if (var103) {
               var116 = true;
               break label183;
            }
         }

         var116 = false;
      }

      label198: {
         var102.check(
            var109, var116, CollectionsKt.joinToString$default(r.getSaid(), null, null, null, 0, null, PosterUiTestKt::sceneChecks$lambda$3, 31, null)
         );
         scene.sendKeyEvent-ZmokQxo(
            KeyEvent_desktopKt.KeyEvent-4Zc56iI$default(
               Key.Companion.getC-EK5gGoQ(), KeyEventType.Companion.getKeyDown-CS__XNY(), 0, true, false, false, false, null, 244, null
            )
         );
         sceneChecks$frame(t, scene);
         var104 = c;
         var109 = "screen $w x $h: Ctrl+C copies the picture (with a fake clipboard: once, 'Gambar disalin')";
         if (r.getCopied().size() == 1) {
            `$this$any$iv` = r.getSaid();
            var var105: Boolean;
            if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
               var105 = false;
            } else {
               val var96: java.util.Iterator = `$this$any$iv`.iterator();

               while (true) {
                  if (!var96.hasNext()) {
                     var105 = false;
                     break;
                  }

                  if ((var96.next() as Said).getText() == "Gambar disalin") {
                     var105 = true;
                     break;
                  }
               }
            }

            var104 = c;
            if (var105) {
               var117 = true;
               break label198;
            }
         }

         var117 = false;
      }

      var104.check(var109, var117, CollectionsKt.joinToString$default(r.getSaid(), null, null, null, 0, null, PosterUiTestKt::sceneChecks$lambda$5, 31, null));
      scene.sendKeyEvent-ZmokQxo(
         KeyEvent_desktopKt.KeyEvent-4Zc56iI$default(
            Key.Companion.getEscape-EK5gGoQ(), KeyEventType.Companion.getKeyDown-CS__XNY(), 0, false, false, false, false, null, 252, null
         )
      );
      sceneChecks$frame(t, scene);
      c.check("screen $w x $h: Esc leaves the screen", done.element == 1, "done=${done.element}");
      scene.close();
      r.getC().release();
      FilesKt.deleteRecursively(r.getSaveDir());
   }
}

fun `dropChecks$v`(names: Array<java.lang.String>, size: Long, isFile: Boolean): PosterDrop.Verdict {
   val var14: PosterDrop = PosterDrop.INSTANCE;
   val `destination$iv$iv`: java.util.Collection = new ArrayList(names.length);

   for (Object item$iv$iv : names) {
      `destination$iv$iv`.add(new File((java.lang.String)`item$iv$iv`));
   }

   return var14.verdict(`destination$iv$iv` as MutableList<File>, PosterUiTestKt::dropChecks$v$lambda$1, PosterUiTestKt::dropChecks$v$lambda$2);
}

@JvmSynthetic
fun `dropChecks$v$default`(var0: Array<java.lang.String>, var1: Long, var3: Boolean, var4: Int, var5: Any): PosterDrop.Verdict {
   if ((var4 and 2) != 0) {
      var1 = 1000L;
   }

   if ((var4 and 4) != 0) {
      var3 = true;
   }

   return dropChecks$v(var0, var1, var3);
}

fun `photoOpsChecks$make`(w: Int, h: Int, px: IntArray, orig: ByteArray, mask: ByteArray): PosterPhoto {
   val var10006: IntArray = Arrays.copyOf(px, px.length);
   val var10002: Photo = new Photo(w, h, var10006);
   val var10003: ByteArray = Arrays.copyOf(orig, orig.length);
   val p: PosterPhoto = new PosterPhoto(var10002, var10003);
   System.arraycopy(mask, 0, p.getAlpha(), 0, mask.length);
   return p;
}

fun `photoOpsChecks$same`(a: PosterPhoto, b: PosterPhoto): Boolean {
   return a.getW() == b.getW()
      && a.getH() == b.getH()
      && Arrays.equals(a.getPhoto().getArgb(), b.getPhoto().getArgb())
      && Arrays.equals(a.getAlpha(), b.getAlpha())
      && Arrays.equals(a.originalMask(), b.originalMask());
}

fun `stickerImportChecks$v`(lb: PosterStickerLibrary, names: Array<java.lang.String>, size: Long, isFile: Boolean): PosterStickerLibrary.Verdict {
   val `destination$iv$iv`: java.util.Collection = new ArrayList(names.length);

   for (Object item$iv$iv : names) {
      `destination$iv$iv`.add(new File((java.lang.String)`item$iv$iv`));
   }

   return lb.verdict(`destination$iv$iv` as MutableList<File>, PosterUiTestKt::stickerImportChecks$v$lambda$1, PosterUiTestKt::stickerImportChecks$v$lambda$2);
}

@JvmSynthetic
fun `stickerImportChecks$v$default`(var0: PosterStickerLibrary, var1: Array<java.lang.String>, var2: Long, var4: Boolean, var5: Int, var6: Any): PosterStickerLibrary.Verdict {
   if ((var5 and 4) != 0) {
      var2 = 1000L;
   }

   if ((var5 and 8) != 0) {
      var4 = true;
   }

   return stickerImportChecks$v(var0, var1, var2, var4);
}

fun `stickerAspectChecks$poster`(w: Int, h: Int, rotation: Float, flip: Boolean): Pair<Rig, PosterSticker> {
   val r: Rig = new Rig(0, null, null, null, null, null, null, null, null, null, false, 2047, null);
   (r.getC().getState().getStickerImages() as java.util.Map).put("pic.png", ImageBitmapKt.ImageBitmap-x__-hDU$default(w, h, 0, false, null, 28, null));
   val i: Int = r.getC().addSticker(StickerKind.CUSTOM, "pic.png");
   r.getC()
      .getState()
      .getStickers()
      .set(
         i,
         PosterSticker.copy$default(r.getC().getState().getStickers().get(i) as PosterSticker, 0, null, 500.0F, 500.0F, 0.0F, rotation, flip, null, 147, null)
      );
   r.getC().selectSticker(-1);
   return TuplesKt.to(r, r.getC().getState().getStickers().get(i));
}

@JvmSynthetic
fun `stickerAspectChecks$poster$default`(var0: Int, var1: Int, var2: Float, var3: Boolean, var4: Int, var5: Any): Pair {
   if ((var4 and 4) != 0) {
      var2 = 0.0F;
   }

   if ((var4 and 8) != 0) {
      var3 = false;
   }

   return stickerAspectChecks$poster(var0, var1, var2, var3);
}

fun `sceneChecks$frame`(t: LongRef, scene: ImageComposeScene) {
   t.element += 16000000L;
   scene.render(t.element);
}

fun `sceneChecks$at`(b: Rect, s: Float, px: Float, py: Float): Long {
   return Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(b.getLeft() + px * s) shl 32 or (long)java.lang.Float.floatToRawIntBits(b.getTop() + py * s) and 4294967295L
   );
}

fun `sceneChecks$press`(scene: ImageComposeScene, p: Long) {
   ImageComposeScene.sendPointerEvent-BGSDPeU$default(
      scene,
      PointerEventType.Companion.getPress-7fucELk(),
      p,
      0L,
      0L,
      0,
      PointerButtons.box-impl(PointerEvent_skikoKt.PointerButtons$default(true, false, false, false, false, 30, null)),
      null,
      null,
      PointerButton.box-impl(PointerButton.Companion.getPrimary-UOkNmuc()),
      220,
      null
   );
}

fun `sceneChecks$drag`(scene: ImageComposeScene, p: Long) {
   ImageComposeScene.sendPointerEvent-BGSDPeU$default(
      scene,
      PointerEventType.Companion.getMove-7fucELk(),
      p,
      0L,
      0L,
      0,
      PointerButtons.box-impl(PointerEvent_skikoKt.PointerButtons$default(true, false, false, false, false, 30, null)),
      null,
      null,
      null,
      476,
      null
   );
}

fun `sceneChecks$release`(scene: ImageComposeScene, p: Long) {
   ImageComposeScene.sendPointerEvent-BGSDPeU$default(
      scene,
      PointerEventType.Companion.getRelease-7fucELk(),
      p,
      0L,
      0L,
      0,
      PointerButtons.box-impl(PointerButtons.constructor-impl$default(0, 1, null)),
      null,
      null,
      PointerButton.box-impl(PointerButton.Companion.getPrimary-UOkNmuc()),
      220,
      null
   );
}

fun `dropChecks$lambda$5`(it: File): Boolean {
   return true;
}

fun `dropChecks$lambda$6`(it: File): Long {
   return if (it.getName() == "big.jpg") 83886085L else 10L;
}

fun `dropChecks$lambda$7`(it: File): Boolean {
   return true;
}

fun `dropChecks$lambda$8`(it: File): Long {
   return if (it.getName() == "big.jpg") 83886085L else 10L;
}

fun `flowChecks$lambda$1$1`(it: Said): java.lang.CharSequence {
   return it.getText();
}

fun `flowChecks$lambda$5$1`(it: Said): java.lang.CharSequence {
   return it.getText();
}

fun `flowChecks$lambda$11$0`(f: File): Photo {
   Thread.sleep(400L);
   return PhotoLoader.load$default(PhotoLoader.INSTANCE, f, 0, 2, null);
}

fun `exportChecks$lambda$0$0`(it: File): java.lang.CharSequence {
   val var10000: java.lang.String = it.getName();
   return var10000;
}

fun `exportChecks$lambda$1$0`(`$gate`: CountDownLatch, var1: PosterState, f: File): Unit {
   `$gate`.await();
   var var3: Int = 0;

   val var4: ByteArray;
   for (var4 = new byte[64]; var3 < 64; var3++) {
      var4[var3] = 1;
   }

   FilesKt.writeBytes(f, var4);
   return Unit.INSTANCE;
}

fun `exportChecks$lambda$2$0`(var0: PosterState, var1: File): Unit {
   throw new IOException("disk full");
}

fun `exportChecks$lambda$3$0`(var0: PosterState, var1: File): Unit {
   return Unit.INSTANCE;
}

fun `exportChecks$lambda$4$0`(`$got`: ObjectRef, it: ByteArray): Boolean {
   `$got`.element = it;
   return true;
}

fun `exportChecks$lambda$4$1`(`$bytes`: ByteArray, it: PosterState): ByteArray {
   return `$bytes`;
}

fun `exportChecks$lambda$4$2`(it: ByteArray): Boolean {
   return false;
}

fun `exportChecks$lambda$4$3`(`$bytes`: ByteArray, it: PosterState): ByteArray {
   return `$bytes`;
}

fun `exportChecks$lambda$4$4`(it: PosterState): ByteArray {
   throw new IllegalStateException("x");
}

fun `exportChecks$lambda$5$0`(`$image`: ObjectRef, it: BufferedImage): Boolean {
   `$image`.element = it;
   return true;
}

fun `exportChecks$lambda$5$1`(it: BufferedImage): Boolean {
   return true;
}

fun `exportChecks$lambda$5$2`(it: BufferedImage): Boolean {
   return true;
}

fun `leaveChecks$lambda$1`(`$went`: IntRef): Unit {
   val var1: Int = `$went`.element++;
   return Unit.INSTANCE;
}

fun `leaveChecks$lambda$2`(`$held`: ObjectRef, go: Function0): Boolean {
   `$held`.element = go;
   return true;
}

fun `leaveChecks$lambda$3`(`$went`: IntRef): Unit {
   val var1: Int = `$went`.element++;
   return Unit.INSTANCE;
}

fun `leaveChecks$lambda$4`(var0: Function0): Boolean {
   return false;
}

fun `leaveChecks$lambda$5`(`$went`: IntRef): Unit {
   val var1: Int = `$went`.element++;
   return Unit.INSTANCE;
}

fun `stickerImportChecks$lambda$7`(it: File): Boolean {
   return true;
}

fun `stickerImportChecks$lambda$8`(it: File): Long {
   return 10L;
}

fun `cardStyleChecks$lambda$0$0`(it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, 1.1F, 12.0F, 20.0F, -33.0F, 0.9F, 3, null);
}

fun `cardStyleChecks$lambda$0$2`(it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 63, null);
}

fun `entryChecks$lambda$7`(`$pressed`: IntRef): Unit {
   val var1: Int = `$pressed`.element++;
   return Unit.INSTANCE;
}

fun `sceneChecks$lambda$0$0$0$0`(`$done`: IntRef): Unit {
   val var1: Int = `$done`.element++;
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
fun `sceneChecks$lambda$0$0`(`$r`: Rig, `$done`: IntRef, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C1414@93023L89:PosterUiTest.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2110946963, `$changed`, -1, "com.auralys.desktop.poster.sceneChecks.<anonymous>.<anonymous> (PosterUiTest.kt:1414)");
      }

      val `modifier$iv`: Modifier = BackgroundKt.background-bw27NRU$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), SkinKt.getLightSkin().getBg-0d7_KjU(), null, 2, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$sceneChecks_u24lambda_u240_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1671180371, "C1414@93078L32:PosterUiTest.kt#jtpkeh");
      PosterScreenKt.PosterEditorView(`$r`.getC(), PosterUiTestKt::sceneChecks$lambda$0$0$0$0, `$composer`, PosterController.$stable);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
fun `sceneChecks$lambda$0`(`$r`: Rig, `$done`: IntRef, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C1414@93021L93,1414@92997L117:PosterUiTest.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-889719118, `$changed`, -1, "com.auralys.desktop.poster.sceneChecks.<anonymous> (PosterUiTest.kt:1414)");
      }

      SkinKt.AuralysTheme(
         SkinKt.getLightSkin(),
         ComposableLambdaKt.rememberComposableLambda(-925044329, true, PosterUiTestKt::sceneChecks$lambda$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `sceneChecks$lambda$3`(it: Said): java.lang.CharSequence {
   return it.getText();
}

fun `sceneChecks$lambda$5`(it: Said): java.lang.CharSequence {
   return it.getText();
}

fun `dropChecks$v$lambda$1`(`$isFile`: Boolean, it: File): Boolean {
   return `$isFile`;
}

fun `dropChecks$v$lambda$2`(`$size`: Long, it: File): Long {
   return `$size`;
}

fun `stickerImportChecks$v$lambda$1`(`$isFile`: Boolean, it: File): Boolean {
   return `$isFile`;
}

fun `stickerImportChecks$v$lambda$2`(`$size`: Long, it: File): Long {
   return `$size`;
}
