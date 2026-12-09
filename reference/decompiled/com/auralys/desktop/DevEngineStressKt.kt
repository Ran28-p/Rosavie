
package com.auralys.desktop

import java.io.File
import java.lang.management.ManagementFactory
import java.lang.management.ThreadMXBean
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Random
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef

public fun engineStress(rounds: Int, mode: String? = null) {
   var var66: java.util.List;
   label169: {
      System.setProperty("auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-stress-${System.nanoTime()}").getPath());
      val var10000: Array<File> = StreamCache.INSTANCE.getDir().listFiles(DevEngineStressKt::engineStress$lambda$0);
      if (var10000 != null) {
         var66 = ArraysKt.sortedWith(var10000, new DevEngineStressKt$engineStress$$inlined$sortedBy$1());
         if (var66 != null) {
            var66 = CollectionsKt.take(var66, 6);
            break label169;
         }
      }

      var66 = null;
   }

   if (var66 == null) {
      var66 = CollectionsKt.emptyList();
   }

   val songs: java.util.List = var66;
   if (var66.isEmpty()) {
      System.out.println("no cached m4a files to play (play a few songs once)");
      System.exit(1);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      val transitions: Boolean = mode == "gapless" || mode == "fade";
      if (transitions) {
         Store.INSTANCE.update(DevEngineStressKt::engineStress$lambda$2);
      }

      val errors: IntRef = new IntRef();
      val var35: AtomicInteger = new AtomicInteger();
      val var36: AtomicInteger = new AtomicInteger();
      val duration: AtomicLong = new AtomicLong();
      val callbacks: Engine.Callbacks = new Engine.Callbacks(
         DevEngineStressKt::engineStress$lambda$3,
         DevEngineStressKt::engineStress$lambda$4,
         DevEngineStressKt::engineStress$lambda$5,
         DevEngineStressKt::engineStress$lambda$6,
         DevEngineStressKt::engineStress$lambda$7,
         DevEngineStressKt::engineStress$lambda$8
      );
      val random: Random = new Random(7L);
      val styles: java.util.List = CollectionsKt.listOf(
         new Fx[]{
            new Fx(0.0F, 0.0F, false, false, 15, null),
            new Fx(1.25F, 0.0F, false, false, 14, null),
            new Fx(0.85F, 1.0F, false, false, 12, null),
            new Fx(0.94F, 0.45F, true, false, 8, null),
            new Fx(0.0F, 0.35F, false, true, 5, null)
         }
      );
      var var37: Int = 0;

      for (int mx = 0; mx < rounds; mx++) {
         val audio: Int = mx;
         val before: Fx = if (transitions) styles.get(random.nextInt(styles.size())) as Fx else new Fx(0.0F, 0.0F, false, false, 15, null);
         duration.set(0L);
         val var67: Engine = Engine.INSTANCE;
         var var10001: Any = songs.get(mx % songs.size());
         var10001 = var10001 as File;
         val spinning: Byte = 10;
         val it: ArrayList = new ArrayList(10);

         for (int var25 = 0; var25 < spinning; var25++) {
            it.add(if (transitions && audio % 3 == 0) 3.0F else 0.0F);
         }

         Engine.load$default(
            var67, (File)var10001, 0.0, 1.0, before, it, callbacks, null, if (transitions) -10.0 - (double)random.nextInt(8) else null, 64, null
         );
         if (!transitions) {
            Thread.sleep(if (random.nextInt(6) == 0) 0L else 1L + (long)random.nextInt(70));
         } else {
            val var68: Engine = Engine.INSTANCE;
            var10001 = songs.get((audio + 1) % songs.size());
            if (var68.queueNext(var10001 as File, callbacks, -12.0, DevEngineStressKt::engineStress$lambda$9$1)) {
               var37++;
            }

            if (random.nextInt(10) < 6) {
               val var60: Int = 0;

               while (duration.get() == 0L && waited++ < 300) {
                  Thread.sleep(2L);
               }

               val dur: Long = duration.get();
               if (dur > 6000L) {
                  Engine.INSTANCE.seek(dur - (long)700 - (long)random.nextInt(1500));
               }
            }

            switch (random.nextInt(10)) {
               case 0:
               case 1:
               case 2:
               case 3:
                  Thread.sleep(1L + (long)random.nextInt(70));
                  break;
               case 4:
               case 5:
               case 6:
                  Thread.sleep(200L + (long)random.nextInt(500));
                  break;
               default:
                  Thread.sleep(1200L + (long)random.nextInt(1500));
            }

            switch (random.nextInt(8)) {
               case 0:
                  Engine.INSTANCE.pause();
                  Thread.sleep(30L);
                  Engine.INSTANCE.play();
                  break;
               case 1:
                  Engine.INSTANCE.seek((long)random.nextInt(60000));
                  break;
               case 2:
                  Engine.INSTANCE.cancelNext();
                  break;
               case 3:
                  Engine.INSTANCE.setFx(styles.get(random.nextInt(styles.size())) as Fx);
               default:
            }
         }
      }

      Engine.INSTANCE.stop();
      Thread.sleep(1500L);
      val var38: ThreadMXBean = ManagementFactory.getThreadMXBean();
      val var39: java.util.List = engineStress$alive("auralys-audio");
      val var40: java.util.List = engineStress$alive("auralys-decode");
      val var43: java.lang.Iterable = var39;
      val var50: java.util.Map = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var39, 10)), 16));

      for (Object element$iv$iv : $this$associateWith$iv) {
         var50.put(var58, var38.getThreadCpuTime((var58 as Thread).getId()));
      }

      val var41: java.util.Map = var50;
      Thread.sleep(2000L);
      val var45: java.lang.Iterable = var39;
      val `destination$iv$ivx`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         val var70: Long = var38.getThreadCpuTime((var59 as Thread).getId());
         val var73: java.lang.Long = var41.get(var59 as Thread) as java.lang.Long;
         if (var70 - (var73 ?: 0L) > 400000000L) {
            `destination$iv$ivx`.add(var59);
         }
      }

      System.out
         .println(
            "rounds=$rounds songs=${songs.size()} errors=${errors.element} audioThreadsAlive=${var39.size()} spinning=${(`destination$iv$ivx` as java.util.List)
               .size()} decodeThreadsAlive=${var40.size()}"
         );
      if (transitions) {
         System.out.println("mode=$mode offered=$var37 joinsHeard=${var35.get()} endsHeard=${var36.get()}");
      }

      for (Object element$iv : $this$filter$iv) {
         System.out
            .println(
               "  alive ${(var52 as Thread).getName()} state=${(var52 as Thread).getState()} cpuMs=${var38.getThreadCpuTime((var52 as Thread).getId())
                  / (long)1000000}"
            );
      }

      System.exit(if (var39.isEmpty() && var40.isEmpty()) 0 else 2);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}

@JvmSynthetic
fun `engineStress$default`(var0: Int, var1: java.lang.String, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = null;
   }

   engineStress(var0, var1);
}

fun `engineStress$alive`(prefix: java.lang.String): MutableList<Thread> {
   val `$this$filter$iv`: java.lang.Iterable = Thread.getAllStackTraces().keySet();
   val `destination$iv$iv`: java.util.Collection = new ArrayList();

   for (Object element$iv$iv : $this$filter$iv) {
      if ((`element$iv$iv` as Thread).getName() == prefix && (`element$iv$iv` as Thread).isAlive()) {
         `destination$iv$iv`.add(`element$iv$iv`);
      }
   }

   return `destination$iv$iv` as MutableList<Thread>;
}

fun `engineStress$lambda$0`(f: File): Boolean {
   val var10000: java.lang.String = f.getName();
   return StringsKt.endsWith$default(var10000, ".m4a", false, 2, null) && f.length() > 500000L;
}

fun `engineStress$lambda$2`(`$mode`: java.lang.String, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      false,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      true,
      if (`$mode` == "fade") 2 else 0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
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
      -1,
      -1537,
      -1,
      1023,
      null
   );
}

fun `engineStress$lambda$3`(`$duration`: AtomicLong, it: Long): Unit {
   `$duration`.set(it);
   return Unit.INSTANCE;
}

fun `engineStress$lambda$4`(it: Long): Unit {
   return Unit.INSTANCE;
}

fun `engineStress$lambda$5`(it: Boolean): Unit {
   return Unit.INSTANCE;
}

fun `engineStress$lambda$6`(`$ends`: AtomicInteger): Unit {
   `$ends`.incrementAndGet();
   return Unit.INSTANCE;
}

fun `engineStress$lambda$7`(`$errors`: IntRef, it: java.lang.String): Unit {
   val var2: Int = `$errors`.element++;
   if (`$errors`.element <= 3) {
      System.out.println("engine error: $it");
   }

   return Unit.INSTANCE;
}

fun `engineStress$lambda$8`(`$joins`: AtomicInteger, it: Long): Unit {
   `$joins`.incrementAndGet();
   return Unit.INSTANCE;
}

fun `engineStress$lambda$9$1`(): Boolean {
   return true;
}
