package com.auralys.desktop.poster

import java.io.File

public fun cutoutWorkerMain(args: List<String>) {
   CutoutRunner.INSTANCE.lowerThisProcess$AuralysDesktop_app();

   try {
      if (args.size() < 2) {
         throw new IllegalArgumentException("argumen kurang");
      } else {
         val photo: Photo = PhotoLoader.load$default(PhotoLoader.INSTANCE, new File(args.get(0) as java.lang.String), 0, 2, null);
         val t: Matte = Cutout.run$default(Cutout.INSTANCE, photo, 0, 2, null);
         CutoutRunner.INSTANCE.writeMatte$AuralysDesktop_app(new File(args.get(1) as java.lang.String), t);
         System.out.println("OK ${t.getModel()} ${t.getMillis()} ms ${photo.getW()}x${photo.getH()}");
         System.out.flush();
         System.exit(0);
         throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
      }
   } catch (var4: java.lang.Throwable) {
      var var5: java.lang.String;
      label35: {
         val var10000: IllegalArgumentException = var4 as? IllegalArgumentException;
         if ((var4 as? IllegalArgumentException) != null) {
            var5 = var10000.getMessage();
            if (var5 != null) {
               break label35;
            }
         }

         var5 = var4.getMessage();
         if (var5 == null) {
            var5 = var4.getClass().getSimpleName();
         }

         var5 = "Potong latar gagal: $var5";
      }

      System.out.println("ERR $var5");
      System.out.flush();
      System.exit(1);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}
