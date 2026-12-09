package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
public class Autostart(registry: RegistryApi,
   exeProvider: () -> File?,
   keyPath: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Run",
   fileExists: (String) -> Boolean = Autostart::_init_$lambda$0,
   log: (String) -> Unit = Autostart::_init_$lambda$1
) {
   private final val registry: RegistryApi
   private final val exeProvider: () -> File?
   private final val keyPath: String
   private final val fileExists: (String) -> Boolean
   private final val log: (String) -> Unit

   init {
      this.registry = registry;
      this.exeProvider = exeProvider;
      this.keyPath = keyPath;
      this.fileExists = fileExists;
      this.log = log;
   }

   private fun sameFile(a: String, b: String): Boolean {
      return StringsKt.equals(
         StringsKt.trimEnd(StringsKt.replace$default(a, '/', '\\', false, 4, null), new char[]{'\\'}),
         StringsKt.trimEnd(StringsKt.replace$default(b, '/', '\\', false, 4, null), new char[]{'\\'}),
         true
      );
   }

   public fun state(): AutostartState {
      val var10000: File = this.exeProvider.invoke() as File;
      if (var10000 == null) {
         return AutostartState.UNAVAILABLE;
      } else {
         val var4: java.lang.String = this.registry.getString(this.keyPath, "Auralys");
         if (var4 == null) {
            return AutostartState.OFF;
         } else {
            val var5: AutostartValue.Parsed = AutostartValue.INSTANCE.parse(var4);
            if (var5 == null) {
               return AutostartState.STALE;
            } else {
               val var10001: java.lang.String = var5.getExe();
               val var10002: java.lang.String = var10000.getPath();
               return if (this.sameFile(var10001, var10002) && this.fileExists.invoke(var5.getExe())) AutostartState.ON else AutostartState.STALE;
            }
         }
      }
   }

   public fun enable(minimized: Boolean): Boolean {
      val var10000: File = this.exeProvider.invoke() as File;
      if (var10000 == null) {
         return false;
      } else {
         val var3: Function1 = this.fileExists;
         var var10001: java.lang.String = var10000.getPath();
         if (!var3.invoke(var10001) as java.lang.Boolean) {
            return false;
         } else {
            val var4: RegistryApi = this.registry;
            var10001 = this.keyPath;
            val var10003: AutostartValue = AutostartValue.INSTANCE;
            val var10004: java.lang.String = var10000.getPath();
            return var4.setString(var10001, "Auralys", var10003.build(var10004, minimized));
         }
      }
   }

   public fun disable(): Boolean {
      return this.registry.deleteValue(this.keyPath, "Auralys");
   }

   public fun repair(minimized: Boolean): Boolean {
      val var10000: File = this.exeProvider.invoke() as File;
      if (var10000 == null) {
         return false;
      } else {
         val var7: java.lang.String = this.registry.getString(this.keyPath, "Auralys");
         if (var7 == null) {
            return false;
         } else {
            label29: {
               val parsed: AutostartValue.Parsed = AutostartValue.INSTANCE.parse(var7);
               if (parsed != null) {
                  val var10001: java.lang.String = parsed.getExe();
                  val var10002: java.lang.String = var10000.getPath();
                  if (this.sameFile(var10001, var10002) && this.fileExists.invoke(parsed.getExe()) as java.lang.Boolean && parsed.getMinimized() == minimized) {
                     var8 = true;
                     break label29;
                  }
               }

               var8 = false;
            }

            if (var8) {
               return false;
            } else {
               val ok: Boolean = this.enable(minimized);
               if (ok) {
                  this.log.invoke("autostart entry repaired (was: $var7)");
               }

               return ok;
            }
         }
      }
   }

   @JvmStatic
   fun `_init_$lambda$0`(it: java.lang.String): Boolean {
      return new File(it).isFile();
   }

   @JvmStatic
   fun `_init_$lambda$1`(it: java.lang.String): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `real_delegate$lambda$0$0`(it: java.lang.String): Unit {
      Diag.INSTANCE.log(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `real_delegate$lambda$0`(): Autostart {
      return new Autostart(new JnaRegistry(), (new Function0<File>(Companion) {
         {
            super(0, receiver0, Autostart.Companion::class.java, "installedExe", "installedExe()Ljava/io/File;", 0);
         }

         public final File invoke() {
            return (this.receiver as Autostart.Companion).installedExe();
         }
      }) as Function0, null, null, Autostart::real_delegate$lambda$0$0, 12, null);
   }

   @SourceDebugExtension(["SMAP\nSystemAutostart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/Autostart$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"])
   public companion object {
      public final val real: Autostart
         public final get() {
            return Autostart.access$getReal$delegate$cp().getValue() as Autostart;
         }


      public fun installedExe(): File? {
         val var3: Autostart.Companion = this;

         var it: Autostart.Companion;
         try {
            it = var3;
            it = (Autostart.Companion)Result.constructor-impl(ProcessHandle.current().info().command().orElse(null));
         } catch (var6: java.lang.Throwable) {
            it = (Autostart.Companion)Result.constructor-impl(ResultKt.createFailure(var6));
         }

         val var10000: java.lang.String = (if (Result.isFailure-impl(it)) null else it) as java.lang.String;
         if (var10000 == null) {
            return null;
         } else {
            val f: File = new File(var10000);
            return if (StringsKt.equals(f.getName(), "Auralys.exe", true) && f.isFile()) f else null;
         }
      }
   }
}
