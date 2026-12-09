
package com.auralys.desktop

import java.awt.image.BufferedImage
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.util.concurrent.CountDownLatch
import javafx.application.Platform
import javafx.embed.swing.SwingFXUtils
import javafx.scene.Group
import javafx.scene.Node
import javafx.scene.Parent
import javafx.scene.Scene
import javafx.scene.image.Image
import javafx.scene.media.Media
import javafx.scene.media.MediaPlayer
import javafx.scene.media.MediaView
import javax.imageio.ImageIO
import kotlin.jvm.internal.SourceDebugExtension

public fun videoTest(out: String) {
   label27: {
      val latch: File = File.createTempFile("banner", ".mp4");
      latch.deleteOnExit();
      val tmp: File = latch;
      val var10000: InputStream = Engine.class.getResourceAsStream("/dev_banner.mp4");
      val var13: Closeable = var10000;
      var `$this$videoTest_u24lambda_u240`: java.lang.Throwable = null;

      try {
         try {
            val var18: InputStream = var13 as InputStream;
            val var19: Long = ByteStreamsKt.copyTo$default(var18, new FileOutputStream(tmp), 0, 2, null);
         } catch (var8: java.lang.Throwable) {
            `$this$videoTest_u24lambda_u240` = var8;
            throw var8;
         }
      } catch (var9: java.lang.Throwable) {
         CloseableKt.closeFinally(var13, `$this$videoTest_u24lambda_u240`);
      }

      CloseableKt.closeFinally(var13, null);

      try {
         Platform.startup(VideoTestKt::videoTest$lambda$2$0);
         val var16: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var7: java.lang.Throwable) {
         val var14: Any = Result.constructor-impl(ResultKt.createFailure(var7));
      }

      val var17: CountDownLatch = new CountDownLatch(1);
      Platform.runLater(VideoTestKt::videoTest$lambda$3);
      var17.await();
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}

fun `videoTest$lambda$2$0`() {
}

fun `videoTest$lambda$3$0$0$0`(`$scene`: Scene, `$out`: java.lang.String, `$latch`: CountDownLatch) {
   val bi: BufferedImage = SwingFXUtils.fromFXImage(`$scene`.snapshot(null) as Image, null);
   ImageIO.write(bi, "png", new File(`$out`));
   System.out.println("snapshot saved ${bi.getWidth()}x${bi.getHeight()}");
   `$latch`.countDown();
}

fun `videoTest$lambda$3$0$0`(`$scene`: Scene, `$out`: java.lang.String, `$latch`: CountDownLatch) {
   Thread.sleep(3500L);
   Platform.runLater(VideoTestKt::videoTest$lambda$3$0$0$0);
}

fun `videoTest$lambda$3$0`(`$player`: MediaPlayer, `$view`: MediaView, `$out`: java.lang.String, `$latch`: CountDownLatch) {
   System.out.println("video ${`$player`.getMedia().getWidth()}x${`$player`.getMedia().getHeight()} dur=${`$player`.getMedia().getDuration()}");
   `$view`.setFitWidth(400.0);
   `$view`.setPreserveRatio(true);
   val scene: Scene = new Scene((new Group(new Node[]{`$view`})) as Parent, 400.0, 400.0);
   `$player`.play();
   new Thread(VideoTestKt::videoTest$lambda$3$0$0).start();
}

fun `videoTest$lambda$3$1`(`$player`: MediaPlayer, `$latch`: CountDownLatch) {
   System.out.println("video error ${`$player`.getError()}");
   `$latch`.countDown();
}

fun `videoTest$lambda$3`(`$tmp`: File, `$out`: java.lang.String, `$latch`: CountDownLatch) {
   val player: MediaPlayer = new MediaPlayer(new Media(`$tmp`.toURI().toString()));
   player.setMute(true);
   player.setCycleCount(-1);
   player.setOnReady(VideoTestKt::videoTest$lambda$3$0);
   player.setOnError(VideoTestKt::videoTest$lambda$3$1);
}
