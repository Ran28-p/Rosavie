package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Diag
import com.auralys.desktop.sync.SyncUi.Waiting
import java.io.IOException
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketTimeoutException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import javax.crypto.spec.SecretKeySpec
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.StateFlowKt
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonElementBuildersKt
import kotlinx.serialization.json.JsonElementKt
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonObjectBuilder
import kotlinx.serialization.json.JsonPrimitive

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nSyncSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSession.kt\ncom/auralys/desktop/sync/SyncSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,396:1\n1#2:397\n29#3,3:398\n29#3,3:401\n29#3,3:404\n29#3,3:407\n*S KotlinDebug\n*F\n+ 1 SyncSession.kt\ncom/auralys/desktop/sync/SyncSession\n*L\n242#1:398,3\n259#1:401,3\n323#1:404,3\n348#1:407,3\n*E\n"])
public class SyncSession(pcName: String = SyncNet.INSTANCE.pcName(),
   hostsOverride: List<String>? = null,
   waitMs: Long = 180000L,
   previewWaitMs: Long = 270000L,
   maxFailures: Int = 5
) {
   private final val pcName: String
   private final val hostsOverride: List<String>?
   private final val waitMs: Long
   private final val previewWaitMs: Long
   private final val maxFailures: Int
   private final val ui: MutableStateFlow<SyncUi>
   public final val state: StateFlow<SyncUi>
   private final var stopped: Boolean
   private final var finished: Boolean
   private final var server: ServerSocket?
   private final var keyBytes: ByteArray?
   private final var keySpec: SecretKeySpec?
   private final var hosts: List<String>
   private final var qrUrl: String
   private final var deadline: Long
   private final val active: AtomicBoolean
   private final val handlers: AtomicInteger
   private final val failures: AtomicInteger
   private final var activeSocket: Socket?
   private final var decision: CompletableFuture<Boolean>?

   public final var port: Int
      private set

   init {
      this.pcName = pcName;
      this.hostsOverride = hostsOverride;
      this.waitMs = waitMs;
      this.previewWaitMs = previewWaitMs;
      this.maxFailures = maxFailures;
      this.ui = StateFlowKt.MutableStateFlow(SyncUi.Idle.INSTANCE);
      this.state = this.ui as StateFlow<SyncUi>;
      this.hosts = CollectionsKt.emptyList();
      this.qrUrl = "";
      this.active = new AtomicBoolean(false);
      this.handlers = new AtomicInteger(0);
      this.failures = new AtomicInteger(0);
   }

   internal fun keyForTest(): ByteArray {
      val var10000: ByteArray = this.keyBytes;
      return var10000.clone() as ByteArray;
   }

   internal fun qrForTest(): String {
      return this.qrUrl;
   }

   public fun start() {
      if (this.server != null) {
         throw new IllegalStateException("already started".toString());
      } else {
         var var10001: java.util.List = this.hostsOverride;
         if (this.hostsOverride == null) {
            var10001 = SyncNet.INSTANCE.hosts();
         }

         this.hosts = var10001;
         if (this.hosts.isEmpty()) {
            this.ui
               .setValue(new SyncUi.Failed("PC tidak terhubung ke Wi-Fi atau jaringan lokal. Hubungkan PC ke jaringan yang sama dengan HP, lalu coba lagi."));
            this.finished = true;
         } else {
            val ss: ServerSocket = new ServerSocket();

            try {
               ss.bind(new InetSocketAddress(InetAddress.getByName("0.0.0.0"), 0));
            } catch (var6: IOException) {
               ss.close();
               this.ui.setValue(new SyncUi.Failed("Gagal membuka port untuk sinkron (${var6.getMessage()}). Coba lagi."));
               this.finished = true;
               return;
            }

            ss.setSoTimeout(500);
            this.server = ss;
            this.port = ss.getLocalPort();
            val key: ByteArray = SyncWire.INSTANCE.newKey();
            this.keyBytes = key;
            this.keySpec = new SecretKeySpec(key, "AES");
            this.qrUrl = SyncNet.INSTANCE.qrUrl(this.hosts, this.port, key, this.pcName);
            this.deadline = System.currentTimeMillis() + this.waitMs;
            this.ui.setValue(this.waiting(null));
            val var3: Thread = new Thread(SyncSession::start$lambda$1, "auralys-sync-accept");
            var3.setDaemon(true);
            var3.start();
            Diag.INSTANCE.log("sync: listening on port ${this.port}, ${this.hosts.size()} address(es)");
         }
      }
   }

   private fun waiting(note: String?): Waiting {
      return new SyncUi.Waiting(this.qrUrl, this.hosts, this.port, this.pcName, this.deadline, note);
   }

   public fun decide(accept: Boolean) {
      if (this.decision != null) {
         this.decision.complete(accept);
      }
   }

   public fun stop() {
      this.stopped = true;
      if (this.decision != null) {
         this.decision.complete(false);
      }

      this.closeNetwork();
      if (this.ui.getValue() !is SyncUi.Done && this.ui.getValue() !is SyncUi.Declined && this.ui.getValue() !is SyncUi.Failed) {
         this.ui.setValue(SyncUi.Idle.INSTANCE);
      }
   }

   private fun closeNetwork() {
      var var1: SyncSession = this;

      try {
         var var7: SyncSession = var1;
         val var10000: Unit;
         if (var1.server != null) {
            var7.server.close();
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         var7 = (SyncSession)Result.constructor-impl(var10000);
      } catch (var5: java.lang.Throwable) {
         val `$this$closeNetwork_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      var1 = this;

      try {
         var var10: SyncSession = var1;
         val var13: Unit;
         if (var1.activeSocket != null) {
            var10.activeSocket.close();
            var13 = Unit.INSTANCE;
         } else {
            var13 = null;
         }

         var10 = (SyncSession)Result.constructor-impl(var13);
      } catch (var4: java.lang.Throwable) {
         val var9: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      this.keySpec = null;
      if (this.keyBytes != null) {
         ArraysKt.fill$default(this.keyBytes, (byte)0, 0, 0, 6, null);
      }

      this.keyBytes = null;
      this.qrUrl = "";
   }

   private fun end(final: SyncUi) {
      if (!this.finished) {
         this.finished = true;
         this.stopped = true;
         this.ui.setValue(var1);
         this.closeNetwork();
      }
   }

   private fun acceptLoop(ss: ServerSocket) {
      while (!this.stopped) {
         if (!this.active.get() && System.currentTimeMillis() > this.deadline) {
            this.end(new SyncUi.Failed("Waktu habis (3 menit) dan belum ada HP yang terhubung. Buka Sinkron dengan HP lagi untuk membuat QR baru."));
            return;
         }

         var var3: Socket;
         try {
            var3 = ss.accept();
         } catch (var7: SocketTimeoutException) {
            continue;
         } catch (var8: IOException) {
            return;
         }

         val s: Socket = var3;
         if (this.handlers.get() >= 8) {
            val var10: SyncSession = this;

            try {
               var var11: SyncSession = var10;
               s.close();
               var11 = (SyncSession)Result.constructor-impl(Unit.INSTANCE);
            } catch (var6: java.lang.Throwable) {
               val `$this$acceptLoop_u24lambda_u242`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
            }
         } else {
            this.handlers.incrementAndGet();
            val var9: Thread = new Thread(SyncSession::acceptLoop$lambda$1, "auralys-sync-conn");
            var9.setDaemon(true);
            var9.start();
         }
      }
   }

   private fun authFailed() {
      val n: Int = this.failures.incrementAndGet();
      Diag.INSTANCE.log("sync: failed authentication $n/${this.maxFailures}");
      if (n >= this.maxFailures) {
         this.end(
            new SyncUi.Failed(
               "${this.maxFailures} percobaan sambungan gagal, sehingga sinkron dihentikan demi keamanan. Buka Sinkron dengan HP lagi untuk membuat QR baru."
            )
         );
      }
   }

   private fun send(chan: FramedChannel, obj: JsonObject) {
      chan.send(SyncJson.INSTANCE.getJson().encodeToString(JsonObject.Companion.serializer() as SerializationStrategy, obj));
   }

   private fun parseObject(text: String): JsonObject? {
      val var2: SyncSession = this;

      var `$this$parseObject_u24lambda_u240`: SyncSession;
      try {
         `$this$parseObject_u24lambda_u240` = var2;
         `$this$parseObject_u24lambda_u240` = (SyncSession)Result.constructor-impl(
            JsonElementKt.getJsonObject(SyncJson.INSTANCE.getJson().parseToJsonElement(text))
         );
      } catch (var5: java.lang.Throwable) {
         `$this$parseObject_u24lambda_u240` = (SyncSession)Result.constructor-impl(ResultKt.createFailure(var5));
      }

      return (if (Result.isFailure-impl(`$this$parseObject_u24lambda_u240`)) null else `$this$parseObject_u24lambda_u240`) as JsonObject;
   }

   private fun JsonObject.type(): String? {
      val var10000: JsonElement = `$this$type`.get("t") as JsonElement;
      if (var10000 != null) {
         val var2: JsonPrimitive = JsonElementKt.getJsonPrimitive(var10000);
         if (var2 != null) {
            return var2.getContent();
         }
      }

      return null;
   }

   private fun handle(sock: Socket) {
      if (this.keySpec != null) {
         val spec: SecretKeySpec = this.keySpec;
         sock.setTcpNoDelay(true);
         val chan: FramedChannel = new FramedChannel(sock, spec, 2);

         var hello: java.lang.String;
         try {
            hello = chan.receive(10000);
         } catch (var15: SyncClosedException) {
            return;
         } catch (var16: SocketTimeoutException) {
            return;
         } catch (var17: SyncAuthException) {
            this.authFailed();
            return;
         } catch (var18: IOException) {
            return;
         }

         val var26: JsonObject = this.parseObject(hello);
         if (var26 != null && this.type(var26) == "hello") {
            var var31: Boolean;
            label83: {
               val var10000: JsonElement = var26.get("v") as JsonElement;
               if (var10000 != null) {
                  val var30: JsonPrimitive = JsonElementKt.getJsonPrimitive(var10000);
                  if (var30 != null) {
                     val var32: Int = JsonElementKt.getIntOrNull(var30);
                     if (var32 != null) {
                        if (var32 == 1) {
                           var31 = true;
                           break label83;
                        }
                     }

                     var31 = false;
                     break label83;
                  }
               }

               var31 = false;
            }

            if (!var31) {
               val var6: SyncSession = this;

               try {
                  var6.send(chan, var6.errorMessage("version", "Versi sinkron beda. Perbarui Auralys di HP dan di PC."));
                  val var28: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var14: java.lang.Throwable) {
                  val `$this$handle_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var14));
               }
            } else if (this.active.compareAndSet(false, true)) {
               label139: {
                  this.activeSocket = sock;

                  try {
                     var var38: java.lang.String;
                     var var10001: FramedChannel;
                     label68: {
                        var33 = this;
                        var10001 = chan;
                        val var10002: JsonElement = var26.get("device") as JsonElement;
                        if (var10002 != null) {
                           val var34: JsonPrimitive = JsonElementKt.getJsonPrimitive(var10002);
                           if (var34 != null) {
                              var38 = var34.getContent();
                              if (var38 != null) {
                                 var38 = StringsKt.take(var38, 60);
                                 if (var38 != null) {
                                    val var9: java.lang.CharSequence = var38;
                                    val var37: java.lang.CharSequence;
                                    if (StringsKt.isBlank(var38)) {
                                       var33 = this;
                                       var10001 = chan;
                                       var37 = null;
                                    } else {
                                       var37 = var9;
                                    }

                                    var38 = var37 as java.lang.String;
                                    if (var37 as java.lang.String != null) {
                                       break label68;
                                    }
                                 }
                              }
                           }
                        }

                        var38 = "HP";
                     }

                     var33.converse(var10001, var38);
                  } catch (var19: java.lang.Throwable) {
                     this.activeSocket = null;
                     this.active.set(false);
                  }

                  this.activeSocket = null;
                  this.active.set(false);
               }
            }
         } else {
            this.authFailed();
         }
      }
   }

   private fun errorMessage(code: String, text: String): JsonObject {
      val `builder$iv`: JsonObjectBuilder = new JsonObjectBuilder();
      JsonElementBuildersKt.put(`builder$iv`, "t", "error");
      JsonElementBuildersKt.put(`builder$iv`, "code", code);
      JsonElementBuildersKt.put(`builder$iv`, "message", text);
      return `builder$iv`.build();
   }

   private fun backToWaiting(note: String) {
      if (!this.stopped) {
         this.deadline = System.currentTimeMillis() + this.waitMs;
         this.ui.setValue(this.waiting(note));
      }
   }

   private fun converse(chan: FramedChannel, device: String) {
      var applied: MergeResult = null;
      var backupPath: java.lang.String = "";

      try {
         val var38: JsonObjectBuilder = new JsonObjectBuilder();
         JsonElementBuildersKt.put(var38, "t", "hello_ok");
         JsonElementBuildersKt.put(var38, "v", 1);
         JsonElementBuildersKt.put(var38, "device", this.pcName);
         JsonElementBuildersKt.put(var38, "app", "1.9.7");
         JsonElementBuildersKt.put(var38, "platform", "windows");
         this.send(chan, var38.build());
         this.ui.setValue(new SyncUi.Connected(device));
         val var10000: JsonObject = this.parseObject(chan.receive(60000));
         if (var10000 == null) {
            throw new SyncAuthException("not json");
         }

         val var39: java.lang.String = this.type(var10000);
         if (!(var39 == "snapshot")) {
            if (!(var39 == "error")) {
               throw new SyncAuthException("unexpected message");
            }

            var var73: java.lang.String;
            var var10001: SyncUi.Failed;
            label161: {
               var10001 = new SyncUi.Failed;
               val var10003: JsonElement = var10000.get("message") as JsonElement;
               if (var10003 != null) {
                  val var72: JsonPrimitive = JsonElementKt.getJsonPrimitive(var10003);
                  if (var72 != null) {
                     var73 = var72.getContent();
                     if (var73 != null) {
                        break label161;
                     }
                  }
               }

               var73 = "ada masalah";
            }

            var10001./* $VF: Unable to resugar constructor */<init>("HP melaporkan: $var73");
            this.end(var10001);
            return;
         }

         val var70: JsonElement = var10000.get("data") as JsonElement;
         if (var70 == null) {
            throw new SyncAuthException("no data");
         }

         val var40: JsonElement = var70;

         var var44: Snapshot;
         try {
            var44 = SyncJson.INSTANCE.getJson().decodeFromJsonElement(Snapshot.Companion.serializer() as DeserializationStrategy, var40) as Snapshot;
         } catch (var33: Exception) {
            this.send(chan, this.errorMessage("snapshot", "Data dari HP tidak bisa dibaca."));
            this.end(new SyncUi.Failed("Data dari HP tidak bisa dibaca. Pastikan Auralys di HP dan di PC sama-sama versi terbaru."));
            return;
         }

         val var42: Snapshot = var44;
         if (var44.getV() != 1) {
            this.send(chan, this.errorMessage("version", "Versi sinkron beda."));
            this.end(new SyncUi.Failed("Versi sinkron di HP beda dengan di PC. Perbarui Auralys di keduanya."));
            return;
         }

         Diag.INSTANCE
            .log("sync: snapshot received: ${var44.getLiked().size()} liked, ${var44.getPlaylists().size()} playlists, ${var44.getEvents().size()} plays");
         val var45: MergeResult = SyncStore.INSTANCE.plan(var44);
         val answer: CompletableFuture = new CompletableFuture();
         this.decision = answer;
         this.ui.setValue(new SyncUi.Preview(device, var45.getCounts()));
         val limit: Long = System.currentTimeMillis() + this.previewWaitMs;

         while (!answer.isDone()) {
            if (this.stopped) {
               return;
            }

            if (System.currentTimeMillis() > limit) {
               val result: SyncSession = this;

               try {
                  result.send(chan, result.errorMessage("timeout", "PC terlalu lama menunggu jawaban."));
                  val var51: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var29: java.lang.Throwable) {
                  val phoneSummary: Any = Result.constructor-impl(ResultKt.createFailure(var29));
               }

               this.backToWaiting("Terlalu lama menunggu konfirmasi, sehingga sambungan ditutup. Pindai lagi untuk melanjutkan.");
               return;
            }

            switch (SyncSession.WhenMappings.$EnumSwitchMapping$0[chan.peek(300).ordinal()]) {
               case 1:
                  break;
               case 2:
                  this.backToWaiting("HP terputus sebelum selesai. Pindai QR lagi untuk melanjutkan.");
                  return;
               case 3:
                  this.authFailed();
                  this.backToWaiting("HP mengirim data yang tidak diharapkan, sambungan ditutup. Pindai lagi.");
                  return;
               default:
                  throw new NoWhenBranchMatchedException();
            }
         }

         this.decision = null;
         if (!answer.get() as java.lang.Boolean) {
            if (!this.stopped) {
               val var49: SyncSession = this;

               try {
                  val var56: SyncSession = var49;
                  val `builder$ivx`: JsonObjectBuilder = new JsonObjectBuilder();
                  JsonElementBuildersKt.put(`builder$ivx`, "t", "declined");
                  var56.send(chan, `builder$ivx`.build());
                  val var57: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var28: java.lang.Throwable) {
                  val var55: Any = Result.constructor-impl(ResultKt.createFailure(var28));
               }

               this.end(SyncUi.Declined.INSTANCE);
            }

            return;
         }

         this.ui.setValue(SyncUi.Applying.INSTANCE);

         var var47: java.lang.String;
         try {
            var47 = SyncBackup.INSTANCE.make().getPath();
            var47 = var47;
         } catch (var32: Exception) {
            val var58: SyncSession = this;

            try {
               var58.send(chan, var58.errorMessage("backup", "PC gagal membuat cadangan, sehingga tidak ada data yang digabung."));
               val var62: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var27: java.lang.Throwable) {
               val `$this$converse_u24lambda_u245`: Any = Result.constructor-impl(ResultKt.createFailure(var27));
            }

            this.end(new SyncUi.Failed("Cadangan pengaman gagal dibuat (${var32.getMessage()}), jadi tidak ada data yang diubah."));
            return;
         }

         backupPath = var47;

         var var52: MergeResult;
         try {
            var52 = SyncStore.INSTANCE.apply(var42);
         } catch (var31: Exception) {
            val var63: SyncSession = this;

            try {
               var63.send(chan, var63.errorMessage("apply", "PC gagal menggabungkan."));
               val var66: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var26: java.lang.Throwable) {
               val var65: Any = Result.constructor-impl(ResultKt.createFailure(var26));
            }

            this.end(new SyncUi.Failed("Gagal menggabungkan data (${var31.getMessage()}). Data lama aman, cadangannya ada di $var47."));
            return;
         }

         applied = var52;
         val `builder$ivx`: JsonObjectBuilder = new JsonObjectBuilder();
         JsonElementBuildersKt.put(`builder$ivx`, "t", "snapshot");
         `builder$ivx`.put(
            "data",
            SyncJson.INSTANCE.getJson().encodeToJsonElement(Snapshot.Companion.serializer() as SerializationStrategy, SyncStore.INSTANCE.buildSnapshot())
         );
         this.send(chan, `builder$ivx`.build());
         var var54: java.lang.String = null;

         try {
            val var60: JsonObject = this.parseObject(chan.receive(60000));
            if ((if (var60 != null) this.type(var60) else null) == "done") {
               val var71: JsonElement = var60.get("summary") as JsonElement;
               var54 = if (var71 != null) var71.toString() else null;
            }
         } catch (var30: IOException) {
         }

         this.end(new SyncUi.Done(var52.getCounts(), var47, var54, null, 8, null));
      } catch (var34: SyncAuthException) {
         if (applied != null) {
            this.end(
               new SyncUi.Done(
                  applied.getCounts(),
                  backupPath,
                  null,
                  "Data di PC sudah digabung, tetapi HP tidak sempat menerimanya. Sinkron lagi dari HP agar HP mendapat data PC."
               )
            );
         } else {
            this.authFailed();
            this.backToWaiting("Ada data yang tidak valid dari HP, sambungan ditutup. Coba pindai lagi.");
         }
      } catch (var35: IOException) {
         if (this.stopped) {
            return;
         }

         if (applied != null) {
            this.end(
               new SyncUi.Done(
                  applied.getCounts(),
                  backupPath,
                  null,
                  "Data di PC sudah digabung, tetapi sambungan ke HP terputus sebelum HP menerimanya. Sinkron lagi dari HP agar HP mendapat data PC."
               )
            );
         } else {
            this.backToWaiting("Sambungan ke HP terputus di tengah jalan. Pastikan HP tetap di Wi-Fi yang sama, lalu pindai lagi.");
         }
      } catch (var36: Exception) {
         Diag.INSTANCE.log("sync: unexpected ${var36.getClass().getSimpleName()}: ${var36.getMessage()}");
         val data: SyncSession = this;

         try {
            data.send(chan, data.errorMessage("internal", "Ada masalah di PC."));
            val var41: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var25: java.lang.Throwable) {
            val `$this$converse_u24lambda_u246`: Any = Result.constructor-impl(ResultKt.createFailure(var25));
         }

         if (applied != null) {
            this.end(new SyncUi.Done(applied.getCounts(), backupPath, null, "Data di PC sudah digabung, tetapi terjadi masalah saat menyelesaikan."));
         } else {
            this.end(new SyncUi.Failed("Ada masalah di PC saat sinkron (${var36.getClass().getSimpleName()}). Data tidak diubah."));
         }
      }
   }

   fun SyncSession() {
      this(null, null, 0L, 0L, 0, 31, null);
   }

   @JvmStatic
   fun `start$lambda$1`(`this$0`: SyncSession, `$ss`: ServerSocket) {
      `this$0`.acceptLoop(`$ss`);
   }

   @JvmStatic
   fun `acceptLoop$lambda$1`(`this$0`: SyncSession, `$s`: Socket) {
      label62: {
         label63: {
            try {
               try {
                  `this$0`.handle(`$s`);
                  break label63;
               } catch (var9: java.lang.Throwable) {
                  Diag.INSTANCE.log("sync: connection handler failed: ${var9.getClass().getSimpleName()}");
               }
            } catch (var10: java.lang.Throwable) {
               try {
                  `$s`.close();
                  val var17: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var6: java.lang.Throwable) {
                  val `$this$acceptLoop_u24lambda_u241_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
               }

               `this$0`.handlers.decrementAndGet();
            }

            try {
               `$s`.close();
               val var14: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var7: java.lang.Throwable) {
               val `$this$acceptLoop_u24lambda_u241_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
            }

            `this$0`.handlers.decrementAndGet();
            return;
         }

         try {
            `$s`.close();
            val var16: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var8: java.lang.Throwable) {
            val var15: Any = Result.constructor-impl(ResultKt.createFailure(var8));
         }

         `this$0`.handlers.decrementAndGet();
      }
   }
}
