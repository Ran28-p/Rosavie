package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.ArrayList
import java.util.HashMap
import java.util.HashSet
import java.util.concurrent.ConcurrentHashMap
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nSystemKeys.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemKeys.kt\ncom/auralys/desktop/HotkeyService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1#2:385\n777#3:386\n873#3,2:387\n1745#3:389\n1820#3,3:390\n*S KotlinDebug\n*F\n+ 1 SystemKeys.kt\ncom/auralys/desktop/HotkeyService\n*L\n212#1:386\n212#1:387,2\n212#1:389\n212#1:390,3\n*E\n"])
public class HotkeyService(api: HotkeyApi,
      actions: PlayerActions,
      clock: () -> Long,
      post: (() -> Unit) -> Unit,
      log: (String) -> Unit,
      debounceMs: Long = 150L,
      repeatGapMs: Long = 40L
   ) :
   HotkeyApi.Listener {
   private final val api: HotkeyApi
   private final val actions: PlayerActions
   private final val clock: () -> Long
   private final val post: (() -> Unit) -> Unit
   private final val log: (String) -> Unit
   private final val debounceMs: Long
   private final val repeatGapMs: Long
   private final var started: Boolean
   private final var want: List<HotkeySpec>
   private final val lastByAction: HashMap<HotAction, Long>
   private final val reported: HashSet<Int>
   private final val failed: ConcurrentHashMap<Int, Int>

   public final var conflicts: List<String>
      private set

   public final var onConflictsChanged: (() -> Unit)?
      internal set

   init {
      this.api = api;
      this.actions = actions;
      this.clock = clock;
      this.post = post;
      this.log = log;
      this.debounceMs = debounceMs;
      this.repeatGapMs = repeatGapMs;
      this.want = CollectionsKt.emptyList();
      this.lastByAction = new HashMap<>();
      this.reported = new HashSet<>();
      this.failed = new ConcurrentHashMap<>();
      this.conflicts = CollectionsKt.emptyList();
   }

   public fun sync(media: Boolean, global: Boolean, hasSong: Boolean) {
      val next: java.util.List = HotkeyTable.INSTANCE.wanted(media && hasSong, global);
      if (!next.isEmpty() || this.started) {
         if (!this.started) {
            val var5: HotkeyService = this;

            var `$this$sync_u24lambda_u240`: Any;
            try {
               `$this$sync_u24lambda_u240` = Result.constructor-impl(var5.api.start(var5));
            } catch (var9: java.lang.Throwable) {
               `$this$sync_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var9));
            }

            this.started = (if (Result.isFailure-impl(`$this$sync_u24lambda_u240`)) false else `$this$sync_u24lambda_u240`) as java.lang.Boolean;
            if (!this.started) {
               this.log.invoke("global keys: the message loop could not start; they stay off");
               return;
            }
         }

         this.want = next;
         this.api.setWanted(next);
      }
   }

   public fun retryFailed() {
      if (this.started && !this.failed.isEmpty()) {
         this.api.setWanted(this.want);
      }
   }

   public fun stop() {
      if (this.started) {
         val var1: HotkeyService = this;

         try {
            var1.api.stop();
            val var6: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var4: java.lang.Throwable) {
            val `$this$stop_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }
      }

      this.started = false;
      this.want = CollectionsKt.emptyList();
   }

   public override fun onHotkey(id: Int) {
      val var10000: HotkeySpec = HotkeyTable.INSTANCE.byId(id);
      if (var10000 != null) {
         val now: Long = (this.clock.invoke() as java.lang.Number).longValue();
         val last: java.lang.Long = this.lastByAction.get(var10000.getAction());
         if (last == null || now - last >= (if (var10000.getRepeats()) this.repeatGapMs else this.debounceMs)) {
            this.lastByAction.put(var10000.getAction(), now);
            this.post.invoke(HotkeyService::onHotkey$lambda$0);
         }
      }
   }

   private fun perform(action: HotAction) {
      switch (HotkeyService.WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
         case 1:
            this.actions.playPause();
            break;
         case 2:
            this.actions.next();
            break;
         case 3:
            this.actions.previous();
            break;
         case 4:
            this.actions.stop();
            break;
         case 5:
            this.actions.volumeUp();
            break;
         case 6:
            this.actions.volumeDown();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   public override fun onRegistered(spec: HotkeySpec, error: Int) {
      if (error == 0) {
         this.failed.remove(spec.getId());
         this.reported.remove(spec.getId());
      } else {
         this.failed.put(spec.getId(), error);
         if (this.reported.add(spec.getId())) {
            this.log.invoke("global key ${spec.getLabel()} was not registered: ${Companion.explain(error)}");
         }
      }

      var `$this$map$iv`: java.lang.Iterable = this.want;
      var `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if (this.failed.containsKey((`item$iv$iv` as HotkeySpec).getId())) {
            `destination$iv$iv`.add(`item$iv$iv`);
         }
      }

      `$this$map$iv` = `destination$iv$iv` as java.util.List;
      `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(`destination$iv$iv` as java.util.List, 10));

      for (Object item$iv$iv : $this$filter$iv) {
         `destination$iv$iv`.add((var19 as HotkeySpec).getLabel());
      }

      val now: java.util.List = `destination$iv$iv` as java.util.List;
      if (!(`destination$iv$iv` as java.util.List == this.conflicts)) {
         this.conflicts = now;
         this.post.invoke(HotkeyService::onRegistered$lambda$2);
      }
   }

   @JvmStatic
   fun `onHotkey$lambda$0`(`this$0`: HotkeyService, `$spec`: HotkeySpec): Unit {
      try {
         `this$0`.perform(`$spec`.getAction());
      } catch (var3: java.lang.Throwable) {
         `this$0`.log.invoke("global key ${`$spec`.getLabel()}: ${var3.getMessage()}");
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `onRegistered$lambda$2`(`this$0`: HotkeyService): Unit {
      if (`this$0`.onConflictsChanged != null) {
         `this$0`.onConflictsChanged.invoke();
      }

      return Unit.INSTANCE;
   }

   public companion object {
      public fun explain(error: Int): String {
         var var10000: java.lang.String;
         switch (error) {
            case 1409:
               var10000 = "another program already owns this key (Windows error 1409)";
               break;
            case 1419:
               var10000 = "the key was not registered (Windows error 1419)";
               break;
            default:
               var10000 = "Windows error $error";
         }

         return var10000;
      }
   }
}
