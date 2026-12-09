package com.auralys.desktop

import androidx.compose.runtime.FloatState
import androidx.compose.runtime.IntState
import androidx.compose.runtime.LongState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotLongStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateMap
import com.auralys.desktop.Engine.Callbacks
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.WatchEndpoint
import com.metrolist.innertube.pages.NextResult
import com.metrolist.innertubex.extraction.AudioQuality
import com.metrolist.innertubex.extraction.ExtractedStream
import java.io.File
import java.util.ArrayList
import java.util.HashSet
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.random.Random
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nPlayerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerController.kt\ncom/auralys/desktop/PlayerController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n+ 6 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,726:1\n296#2,2:727\n363#2,7:787\n85#3:729\n117#3,2:730\n85#3:735\n117#3,2:736\n85#3:738\n117#3,2:739\n85#3:747\n117#3,2:748\n85#3:759\n117#3,2:760\n85#3:762\n117#3,2:763\n85#3:765\n117#3,2:766\n85#3:768\n117#3,2:769\n85#3:771\n117#3,2:772\n85#3:774\n117#3,2:775\n85#3:780\n117#3,2:781\n78#4:732\n111#4,2:733\n79#5:741\n112#5,2:742\n79#5:744\n112#5,2:745\n79#5:777\n112#5,2:778\n79#5:783\n112#5,2:784\n80#6:750\n113#6,2:751\n80#6:753\n113#6,2:754\n80#6:756\n113#6,2:757\n1#7:786\n*S KotlinDebug\n*F\n+ 1 PlayerController.kt\ncom/auralys/desktop/PlayerController\n*L\n56#1:727,2\n205#1:787,7\n30#1:729\n30#1:730,2\n34#1:735\n34#1:736,2\n36#1:738\n36#1:739,2\n42#1:747\n42#1:748,2\n50#1:759\n50#1:760,2\n52#1:762\n52#1:763,2\n56#1:765\n56#1:766,2\n58#1:768\n58#1:769,2\n59#1:771\n59#1:772,2\n60#1:774\n60#1:775,2\n64#1:780\n64#1:781,2\n32#1:732\n32#1:733,2\n38#1:741\n38#1:742,2\n40#1:744\n40#1:745,2\n62#1:777\n62#1:778,2\n67#1:783\n67#1:784,2\n44#1:750\n44#1:751,2\n46#1:753\n46#1:754,2\n48#1:756\n48#1:757,2\n*E\n"])
public class PlayerController(scope: CoroutineScope) {
   private final val scope: CoroutineScope

   public final var queue: List<SongItem>
      public final get() {
         return (this.queue$delegate as State).getValue() as MutableList<SongItem>;
      }

      public final set(<set-?>) {
         this.queue$delegate.setValue(var1);
      }


   public final var index: Int
      public final get() {
         return (this.index$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         this.index$delegate.setIntValue(var1);
      }


   public final var playing: Boolean
      public final get() {
         return (this.playing$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.playing$delegate.setValue(var1);
      }


   public final var loading: Boolean
      public final get() {
         return (this.loading$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.loading$delegate.setValue(var1);
      }


   public final var positionMs: Long
      public final get() {
         return (this.positionMs$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         this.positionMs$delegate.setLongValue(var1);
      }


   public final var durationMs: Long
      public final get() {
         return (this.durationMs$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         this.durationMs$delegate.setLongValue(var1);
      }


   public final var error: String?
      public final get() {
         return (this.error$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.error$delegate.setValue(var1);
      }


   public final var volume: Float
      public final get() {
         return (this.volume$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.volume$delegate.setFloatValue(var1);
      }


   public final var speed: Float
      public final get() {
         return (this.speed$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.speed$delegate.setFloatValue(var1);
      }


   public final var reverb: Float
      public final get() {
         return (this.reverb$delegate as FloatState).getFloatValue();
      }

      public final set(<set-?>) {
         this.reverb$delegate.setFloatValue(var1);
      }


   public final var lofi: Boolean
      public final get() {
         return (this.lofi$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.lofi$delegate.setValue(var1);
      }


   public final var spatial: Boolean
      public final get() {
         return (this.spatial$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.spatial$delegate.setValue(var1);
      }


   public final var style: SoundStyle?
      public final get() {
         return (this.style$delegate as State).getValue() as SoundStyle;
      }

      public final set(<set-?>) {
         this.style$delegate.setValue(var1);
      }


   public final var shuffle: Boolean
      public final get() {
         return (this.shuffle$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.shuffle$delegate.setValue(var1);
      }


   public final var repeat: Repeat
      public final get() {
         return (this.repeat$delegate as State).getValue() as Repeat;
      }

      public final set(<set-?>) {
         this.repeat$delegate.setValue(var1);
      }


   public final var lyrics: LyricsState
      public final get() {
         return (this.lyrics$delegate as State).getValue() as LyricsState;
      }

      public final set(<set-?>) {
         this.lyrics$delegate.setValue(var1);
      }


   public final var sleepRemainingMs: Long
      public final get() {
         return (this.sleepRemainingMs$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         this.sleepRemainingMs$delegate.setLongValue(var1);
      }


   public final var sleepEndOfSong: Boolean
      public final get() {
         return (this.sleepEndOfSong$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.sleepEndOfSong$delegate.setValue(var1);
      }


   public final val downloading: SnapshotStateMap<String, Float>

   public final var lyricOffsetMs: Long
      public final get() {
         return (this.lyricOffsetMs$delegate as LongState).getLongValue();
      }

      public final set(<set-?>) {
         this.lyricOffsetMs$delegate.setLongValue(var1);
      }


   public final val current: SongItem?
      public final get() {
         return CollectionsKt.getOrNull(this.getQueue(), this.getIndex()) as SongItem;
      }


   private final var generation: Int
   private final var loadJob: Job?
   private final var lyricsJob: Job?
   private final var moreJob: Job?
   private final var sleepJob: Job?
   private final var prefetchJob: Job?
   private final var plannedShuffle: Int
   private final var failedInRow: Int
   private final var pendingSeekMs: Long
   private final var resumeAtMs: Long
   private final var rawPos: Long
   private final var rawStamp: Long
   private final var listenedMs: Long
   private final var listenSince: Long
   private final var previousSong: SongItem?
   private final var volumeBeforeMute: Float

   init {
      this.scope = scope;
      this.queue$delegate = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
      this.index$delegate = SnapshotIntStateKt.mutableIntStateOf(-1);
      this.playing$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.loading$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.positionMs$delegate = SnapshotLongStateKt.mutableLongStateOf(0L);
      this.durationMs$delegate = SnapshotLongStateKt.mutableLongStateOf(0L);
      this.error$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
      val var10001: java.lang.Float = ExtraRules.INSTANCE.startVolume(Store.INSTANCE.getSettings().getStartVolume());
      this.volume$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(var10001 ?: Store.INSTANCE.getSettings().getVolume());
      this.speed$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Store.INSTANCE.getSettings().getSpeed());
      this.reverb$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Store.INSTANCE.getSettings().getReverb());
      this.lofi$delegate = SnapshotStateKt.mutableStateOf$default(Store.INSTANCE.getSettings().getLofi(), null, 2, null);
      this.spatial$delegate = SnapshotStateKt.mutableStateOf$default(Store.INSTANCE.getSettings().getSpatial(), null, 2, null);
      val var4: java.util.Iterator = (SoundStyle.getEntries() as java.lang.Iterable).iterator();

      var var10000: Any;
      while (true) {
         if (var4.hasNext()) {
            val `element$iv`: Any = var4.next();
            if (!((`element$iv` as SoundStyle).name() == Store.INSTANCE.getSettings().getSoundStyle())) {
               continue;
            }

            var10000 = `element$iv`;
            break;
         }

         var10000 = null;
         break;
      }

      this.style$delegate = SnapshotStateKt.mutableStateOf$default(var10000, null, 2, null);
      this.shuffle$delegate = SnapshotStateKt.mutableStateOf$default(Store.INSTANCE.getSettings().getShuffleOnStart(), null, 2, null);
      this.repeat$delegate = SnapshotStateKt.mutableStateOf$default(Repeat.OFF, null, 2, null);
      this.lyrics$delegate = SnapshotStateKt.mutableStateOf$default(LyricsState.None.INSTANCE, null, 2, null);
      this.sleepRemainingMs$delegate = SnapshotLongStateKt.mutableLongStateOf(0L);
      this.sleepEndOfSong$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.downloading = SnapshotStateKt.mutableStateMapOf();
      this.lyricOffsetMs$delegate = SnapshotLongStateKt.mutableLongStateOf(0L);
      this.plannedShuffle = -1;
      this.rawStamp = System.nanoTime();
      Engine.INSTANCE.setFx(this.currentFx());
      Engine.INSTANCE.setEq(Store.INSTANCE.getSettings().getEqGains());
      Store.INSTANCE.setOnLiked(PlayerController::_init_$lambda$0);
      if (Store.INSTANCE.getSettings().getResumeQueue()) {
         QueueMemory.INSTANCE.restore(this);
      }

      BuildersKt.launch$default(this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;

         {
            super(2, `$completionx`);
            this.this$0 = `$receiver`;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  if (Store.INSTANCE.getSettings().getResumeQueue()) {
                     QueueMemory.INSTANCE.save(this.this$0);
                  }
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (true) {
               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (DelayKt.delay(20000L, var10001) === var2) {
                  return var2;
               }

               if (Store.INSTANCE.getSettings().getResumeQueue()) {
                  QueueMemory.INSTANCE.save(this.this$0);
               }
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.this$0, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
      BuildersKt.launch$default(this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;

         {
            super(2, `$completionx`);
            this.this$0 = `$receiver`;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  val p: Long = PlayerController.access$getRawPos$p(this.this$0);
                  if (this.this$0.getPositionMs() != p) {
                     PlayerController.access$setPositionMs(this.this$0, p);
                  }
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (true) {
               val var10000: Long = if (WindowActivity.INSTANCE.getMinimized()) 500L else 60L;
               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (DelayKt.delay(var10000, var10001) === var4) {
                  return var4;
               }

               val var5: Long = PlayerController.access$getRawPos$p(this.this$0);
               if (this.this$0.getPositionMs() != var5) {
                  PlayerController.access$setPositionMs(this.this$0, var5);
               }
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.this$0, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
   }

   private fun currentFx(): Fx {
      return new Fx(this.getSpeed(), this.getReverb(), this.getLofi(), this.getSpatial());
   }

   public fun livePosition(): Long {
      return if (!this.getPlaying())
         this.rawPos
         else
         RangesKt.coerceIn(
            (long)((double)this.rawPos + (double)(System.nanoTime() - this.rawStamp) / 1000000.0 * (double)this.getSpeed()),
            0L,
            RangesKt.coerceAtLeast(this.getDurationMs(), 1L)
         );
   }

   private fun setPosition(ms: Long) {
      this.rawPos = ms;
      this.rawStamp = System.nanoTime();
   }

   public fun play(list: List<SongItem>, start: Int = 0) {
      if (!list.isEmpty()) {
         this.setQueue(list);
         playIndex$default(this, RangesKt.coerceIn(start, CollectionsKt.getIndices(list) as ClosedRange), false, 2, null);
      }
   }

   public fun playRadio(song: SongItem) {
      play$default(this, CollectionsKt.listOf(song), 0, 2, null);
      BuildersKt.launch$default(this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;

         {
            super(2, `$completionx`);
            this.this$0 = `$receiver`;
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: PlayerController = this.this$0;
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (PlayerController.access$fetchMore(var10000, var10001) === var2) {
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
            return (new <anonymous constructor>(this.this$0, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
   }

   public fun restoreQueue(songs: List<SongItem>, at: Int, atMs: Long) {
      if (this.getQueue().isEmpty() && 0 <= at && at < songs.size()) {
         this.setQueue(songs);
         this.setIndex(at);
         val var10001: Int = (songs.get(at) as SongItem).getDuration();
         this.setDurationMs((long)(var10001 ?: 0) * 1000L);
         val p: Long = if (this.getDurationMs() > 0L) RangesKt.coerceIn(atMs, 0L, this.getDurationMs()) else RangesKt.coerceAtLeast(atMs, 0L);
         this.setPosition(p);
         this.setPositionMs(p);
         this.resumeAtMs = p;
      }
   }

   public fun playShuffled(list: List<SongItem>) {
      if (!list.isEmpty()) {
         this.setShuffle(true);
         play$default(this, CollectionsKt.shuffled(list), 0, 2, null);
      }
   }

   public fun jump(i: Int) {
      playIndex$default(this, i, false, 2, null);
   }

   public fun enqueueNext(song: SongItem) {
      val at: Int = RangesKt.coerceAtMost(this.getIndex() + 1, this.getQueue().size());
      val var3: java.util.List = CollectionsKt.toMutableList(this.getQueue());
      var3.add(at, song);
      this.setQueue(var3);
      this.plannedShuffle = -1;
      if (this.getIndex() < 0) {
         playIndex$default(this, 0, false, 2, null);
      } else {
         this.replan();
      }
   }

   public fun enqueueLast(song: SongItem) {
      this.setQueue(CollectionsKt.plus(this.getQueue(), song));
      this.plannedShuffle = -1;
      if (this.getIndex() < 0) {
         playIndex$default(this, 0, false, 2, null);
      } else {
         this.replan();
      }
   }

   public fun removeFromQueue(i: Int) {
      if (0 <= i && i < this.getQueue().size() && i != this.getIndex()) {
         val var2: java.util.List = CollectionsKt.toMutableList(this.getQueue());
         var2.remove(i);
         this.setQueue(var2);
         this.plannedShuffle = -1;
         if (i < this.getIndex()) {
            this.setIndex(this.getIndex() - 1);
         }

         this.replan();
      }
   }

   public fun moveInQueue(from: Int, to: Int) {
      if (0 <= from && from < this.getQueue().size() && 0 <= to && to < this.getQueue().size() && from != to) {
         val cur: SongItem = this.getCurrent();
         var `$this$indexOfFirst$iv`: java.util.List = CollectionsKt.toMutableList(this.getQueue());
         `$this$indexOfFirst$iv`.add(to, `$this$indexOfFirst$iv`.remove(from));
         this.setQueue(`$this$indexOfFirst$iv`);
         this.plannedShuffle = -1;
         `$this$indexOfFirst$iv` = this.getQueue();
         var var14: Int = 0;
         val var7: java.util.Iterator = `$this$indexOfFirst$iv`.iterator();

         var var10000: Int;
         while (true) {
            if (!var7.hasNext()) {
               var10000 = -1;
               break;
            }

            if (var7.next() as SongItem === cur) {
               var10000 = var14;
               break;
            }

            var14++;
         }

         this.setIndex(RangesKt.coerceAtLeast(var10000, 0));
         this.replan();
      }
   }

   public fun clearUpcoming() {
      if (this.getIndex() >= 0) {
         this.setQueue(CollectionsKt.take(this.getQueue(), this.getIndex() + 1));
         this.plannedShuffle = -1;
         Engine.INSTANCE.cancelNext();
      }
   }

   private fun restartCurrent(atMs: Long) {
      this.pendingSeekMs = atMs;
      playIndex$default(this, this.getIndex(), false, 2, null);
   }

   public fun toggle() {
      if (this.getCurrent() != null && !this.getLoading()) {
         if (this.getError() == null && Engine.INSTANCE.isAlive()) {
            if (this.getPlaying()) {
               Engine.INSTANCE.pause();
            } else {
               Engine.INSTANCE.play();
            }
         } else {
            val var1: Long = this.resumeAtMs;
            this.resumeAtMs = 0L;
            this.restartCurrent(var1);
         }
      }
   }

   public fun seek(ms: Long) {
      if (this.getCurrent() != null) {
         val target: Long = if (this.getDurationMs() > 0L) RangesKt.coerceIn(ms, 0L, this.getDurationMs()) else RangesKt.coerceAtLeast(ms, 0L);
         this.setPosition(target);
         if (this.getLoading()) {
            this.pendingSeekMs = target;
         } else if (this.getError() == null && Engine.INSTANCE.isAlive()) {
            Engine.INSTANCE.seek(target);
         } else {
            this.restartCurrent(target);
         }
      }
   }

   public fun changeVolume(v: Float) {
      this.setVolume(v);
      Engine.INSTANCE.setVolume((double)v);
      Store.INSTANCE.update(PlayerController::changeVolume$lambda$0);
   }

   public fun toggleMute() {
      if (this.getVolume() > 0.0F) {
         this.volumeBeforeMute = this.getVolume();
         this.setVolume(0.0F);
         Engine.INSTANCE.setVolume(0.0);
      } else {
         val var1: java.lang.Float = this.volumeBeforeMute;
         var var6: Boolean = var1.floatValue() > 0.0F;
         var var10000: PlayerController = this;
         val var10001: java.lang.Float = if (var6) var1 else null;
         val var10: Float;
         if ((if (var6) var1 else null) != null) {
            var10 = var10001;
         } else {
            val var7: java.lang.Float = Store.INSTANCE.getSettings().getVolume();
            var6 = var7.floatValue() > 0.0F;
            var10000 = this;
            var10 = if ((if (var6) var7 else null) != null) if (var6) var7 else null else 0.8F;
         }

         var10000.changeVolume(var10);
      }
   }

   private fun saveSound() {
      Engine.INSTANCE.setFx(this.currentFx());
      Store.INSTANCE.update(PlayerController::saveSound$lambda$0);
   }

   public fun changeSpeed(r: Float) {
      this.setSpeed(r);
      this.setStyle(null);
      this.saveSound();
   }

   public fun changeReverb(v: Float) {
      this.setReverb(v);
      this.setStyle(null);
      this.saveSound();
   }

   public fun applyStyle(s: SoundStyle) {
      this.setStyle(s);
      this.setSpeed(s.getSpeed());
      this.setReverb(s.getReverb());
      this.setLofi(s.getLofi());
      this.setSpatial(s.getSpatial());
      this.saveSound();
   }

   public fun changeEq(preset: String, gains: List<Float>) {
      Engine.INSTANCE.setEq(gains);
      Store.INSTANCE.update(PlayerController::changeEq$lambda$0);
   }

   private fun peekNextIndex(): Int {
      val var10000: Int;
      if (this.getQueue().isEmpty()) {
         var10000 = -1;
      } else if (this.getShuffle() && this.getQueue().size() > 1) {
         if (0 > this.plannedShuffle || this.plannedShuffle >= this.getQueue().size() || this.plannedShuffle == this.getIndex()) {
            this.plannedShuffle = (CollectionsKt.random(
                  CollectionsKt.minus(CollectionsKt.getIndices(this.getQueue()) as java.lang.Iterable, this.getIndex()), Random.Default as Random
               ) as java.lang.Number)
               .intValue();
         }

         var10000 = this.plannedShuffle;
      } else {
         var10000 = if (this.getIndex() + 1 < this.getQueue().size()) this.getIndex() + 1 else (if (this.getRepeat() === Repeat.ALL) 0 else -1);
      }

      return var10000;
   }

   public fun next(auto: Boolean = false) {
      if (!this.getQueue().isEmpty()) {
         if (auto && this.getRepeat() === Repeat.ONE) {
            this.playIndex(this.getIndex(), true);
         } else {
            val target: Int = this.peekNextIndex();
            if (target >= 0) {
               this.playIndex(target, auto);
            } else {
               BuildersKt.launch$default(this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, auto, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.this$0 = `$receiver`;
                     this.$auto = `$auto`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           if (Store.INSTANCE.getSettings().getAutoplay()) {
                              val var10000: PlayerController = this.this$0;
                              val var10001: Continuation = this as Continuation;
                              this.label = 1;
                              if (PlayerController.access$fetchMore(var10000, var10001) === var2) {
                                 return var2;
                              }
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     if (this.this$0.getIndex() + 1 < this.this$0.getQueue().size()) {
                        PlayerController.access$playIndex(this.this$0, this.this$0.getIndex() + 1, this.$auto);
                     } else if (this.$auto) {
                        PlayerController.access$setPlaying(this.this$0, false);
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.this$0, this.$auto, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function2, 3, null);
            }
         }
      }
   }

   public fun previous() {
      if (ExtraRules.INSTANCE.restartsSong(this.livePosition(), Store.INSTANCE.getSettings().getPrevRestartSec(), this.getIndex())) {
         this.seek(0L);
      } else {
         playIndex$default(this, this.getIndex() - 1, false, 2, null);
      }
   }

   public fun debugShow(song: SongItem, lyrics: LyricsState, positionMs: Long, durationMs: Long) {
      this.setQueue(CollectionsKt.listOf(song));
      this.setIndex(0);
      this.setLyrics(lyrics);
      this.setDurationMs(durationMs);
      this.setLoading(false);
      this.setPlaying(false);
      this.setPosition(positionMs);
   }

   public fun nudgeLyrics(deltaMs: Long) {
      this.setLyricOffsetMs(RangesKt.coerceIn(this.getLyricOffsetMs() + deltaMs, -10000L, 10000L));
   }

   public fun setSleepTimer(minutes: Int?) {
      if (this.sleepJob != null) {
         Job.cancel$default(this.sleepJob, null, 1, null);
      }

      this.setSleepEndOfSong(false);
      Engine.INSTANCE.setFade(1.0);
      if (minutes == null) {
         this.setSleepRemainingMs(0L);
      } else {
         val endAt: Long = System.currentTimeMillis() + minutes.intValue() * 60000L;
         this.setSleepRemainingMs((long)minutes.intValue() * 60000L);
         this.sleepJob = BuildersKt.launch$default(
            this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(endAt, this, null) {
               long J$0;
               int label;

               {
                  super(2, `$completionx`);
                  this.$endAt = `$endAt`;
                  this.this$0 = `$receiver`;
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  label43: {
                     val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        case 1:
                           val left: Long = this.J$0;
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        case 2:
                           ResultKt.throwOnFailure(`$result`);
                           break label43;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     val var10000: Long;
                     var var10001: Continuation;
                     do {
                        val var5: Long = this.$endAt - System.currentTimeMillis();
                        PlayerController.access$setSleepRemainingMs(this.this$0, RangesKt.coerceAtLeast(var5, 0L));
                        if (var5 <= 0L) {
                           Engine.INSTANCE.pause();
                           var10001 = this as Continuation;
                           this.label = 2;
                           if (DelayKt.delay(400L, var10001) === var4) {
                              return var4;
                           }
                           break label43;
                        }

                        if (var5 < 12000L) {
                           Engine.INSTANCE.setFade(RangesKt.coerceIn((double)var5 / 12000.0, 0.0, 1.0));
                        }

                        var10000 = if (var5 < 12000L) 200L else 1000L;
                        var10001 = this as Continuation;
                        this.J$0 = var5;
                        this.label = 1;
                     } while (DelayKt.delay(var10000, var10001) != var4);

                     return var4;
                  }

                  Engine.INSTANCE.setFade(1.0);
                  PlayerController.access$setSleepRemainingMs(this.this$0, 0L);
                  Toasts.show$default(Toasts.INSTANCE, "Timer tidur selesai: musik dijeda", false, null, null, 14, null);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$endAt, this.this$0, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2, 3, null
         );
      }
   }

   public fun setSleepEndOfSong() {
      if (this.sleepJob != null) {
         Job.cancel$default(this.sleepJob, null, 1, null);
      }

      Engine.INSTANCE.setFade(1.0);
      this.setSleepRemainingMs(0L);
      this.setSleepEndOfSong(true);
   }

   private fun commitListen() {
      if (this.previousSong != null) {
         if (this.listenSince != 0L) {
            this.listenedMs = this.listenedMs + (System.nanoTime() - this.listenSince) / 1000000;
            this.listenSince = 0L;
         }

         label27: {
            if (this.listenedMs < 20000L) {
               val var2: Long = this.getDurationMs();
               if (1L > var2 || var2 >= 40001L || this.listenedMs < this.getDurationMs() / 2) {
                  break label27;
               }
            }

            Store.INSTANCE.addEvent(this.previousSong, this.listenedMs);
         }

         this.listenedMs = 0L;
         this.previousSong = null;
      }
   }

   private fun playIndex(i: Int, auto: Boolean = false) {
      val var10000: SongItem = CollectionsKt.getOrNull(this.getQueue(), i) as SongItem;
      if (var10000 != null) {
         this.commitListen();
         this.setIndex(i);
         this.plannedShuffle = -1;
         this.resumeAtMs = 0L;
         this.previousSong = var10000;
         this.generation++;
         val mine: Int = this.generation;
         Engine.INSTANCE.stop();
         if (this.prefetchJob != null) {
            Job.cancel$default(this.prefetchJob, null, 1, null);
         }

         this.setPosition(0L);
         val var10001: Int = var10000.getDuration();
         this.setDurationMs((long)(var10001 ?: 0) * 1000L);
         this.setLoading(true);
         this.setPlaying(false);
         this.setError(null);
         this.setLyricOffsetMs(0L);
         val var5: Int = var10000.getDuration();
         if ((var5 ?: 0) > 0) {
            this.loadLyrics(var10000);
         } else {
            if (this.lyricsJob != null) {
               Job.cancel$default(this.lyricsJob, null, 1, null);
            }

            this.setLyrics(LyricsState.Loading.INSTANCE);
         }

         if (this.loadJob != null) {
            Job.cancel$default(this.loadJob, null, 1, null);
         }

         this.loadJob = BuildersKt.launch$default(
            this.scope,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var10000, mine, auto, null) {
                  Object L$0;
                  Object L$1;
                  int label;

                  {
                     super(2, `$completionx`);
                     this.this$0 = `$receiver`;
                     this.$song = `$song`;
                     this.$mine = `$mine`;
                     this.$auto = `$auto`;
                  }

                  // $VF: Handled exception range with multiple entry points by splitting it
                  // $VF: Duplicated exception handlers to handle obfuscated exceptions
                  public final Object invokeSuspend(Object $result) {
                     var var19: Exception;
                     label99: {
                        label103: {
                           var var4: Any;
                           var var21: Engine.Callbacks;
                           label104: {
                              var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              var var10000: Any;
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure(`$result`);

                                    try {
                                       var10000 = this.this$0;
                                       val var10001: SongItem = this.$song;
                                       val var10002: Continuation = this as Continuation;
                                       this.label = 1;
                                       var10000 = PlayerController.access$prepare((PlayerController)var10000, var10001, var10002);
                                    } catch (var9: CancellationException) {
                                       throw var9;
                                    } catch (var10: Exception) {
                                       var19 = var10;
                                       if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                          return Unit.INSTANCE;
                                       }
                                       break label99;
                                    }

                                    if (var10000 === var4) {
                                       return var4;
                                    }
                                    break;
                                 case 1:
                                    try {
                                       ResultKt.throwOnFailure(`$result`);
                                       var10000 = `$result`;
                                       break;
                                    } catch (var11: CancellationException) {
                                       throw var11;
                                    } catch (var12: Exception) {
                                       var19 = var12;
                                       if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                          return Unit.INSTANCE;
                                       }
                                       break label99;
                                    }
                                 case 2:
                                    var21 = this.L$1 as Engine.Callbacks;
                                    var20 = this.L$0 as Prepared;

                                    try {
                                       ResultKt.throwOnFailure(`$result`);
                                       break label104;
                                    } catch (var13: CancellationException) {
                                       throw var13;
                                    } catch (var14: Exception) {
                                       var19 = var14;
                                       if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                          return Unit.INSTANCE;
                                       }
                                       break label99;
                                    }
                                 case 3:
                                    var21 = this.L$1 as Engine.Callbacks;
                                    val e: Prepared = this.L$0 as Prepared;

                                    try {
                                       ResultKt.throwOnFailure(`$result`);
                                       break label103;
                                    } catch (var15: CancellationException) {
                                       throw var15;
                                    } catch (var16: Exception) {
                                       var19 = var16;
                                       if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                          return Unit.INSTANCE;
                                       }
                                       break label99;
                                    }
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              try {
                                 var20 = var10000 as Prepared;
                                 if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                    return Unit.INSTANCE;
                                 }

                                 var21 = PlayerController.engineCallbacks$default(this.this$0, this.$song, this.$mine, null, 4, null);
                                 var10000 = Dispatchers.getIO() as CoroutineContext;
                                 val var27: Function2 = (
                                    new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var20, this.this$0, var21, this.$mine, null) {
                                       int label;

                                       {
                                          super(2, `$completionx`);
                                          this.$prepared = `$prepared`;
                                          this.this$0 = `$receiver`;
                                          this.$callbacks = `$callbacks`;
                                          this.$mine = `$mine`;
                                       }

                                       public final Object invokeSuspend(Object $result) {
                                          IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure(`$result`);
                                                Engine.INSTANCE
                                                   .load(
                                                      this.$prepared.getFile(),
                                                      (double)this.this$0.getVolume(),
                                                      1.0,
                                                      PlayerController.access$currentFx(this.this$0),
                                                      Store.INSTANCE.getSettings().getEqGains(),
                                                      this.$callbacks,
                                                      <unrepresentable>::invokeSuspend$lambda$0,
                                                      this.$prepared.getLoudness().getMeasuredLufs()
                                                   );
                                                return Unit.INSTANCE;
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }

                                       public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                          return (new <anonymous constructor>(this.$prepared, this.this$0, this.$callbacks, this.$mine, `$completion`)) as Continuation<Unit>;
                                       }

                                       public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                          return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                       }

                                       private static final boolean invokeSuspend$lambda$0(int $mine, PlayerController this$0) {
                                          return `$mine` == PlayerController.access$getGeneration$p(`this$0`);
                                       }
                                    }
                                 ) as Function2;
                                 val var29: Continuation = this as Continuation;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable(var20);
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(var21);
                                 this.label = 2;
                                 var10000 = BuildersKt.withContext((CoroutineContext)var10000, var27, var29);
                              } catch (var17: CancellationException) {
                                 throw var17;
                              } catch (var18: Exception) {
                                 var19 = var18;
                                 if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                    return Unit.INSTANCE;
                                 }
                                 break label99;
                              }

                              if (var10000 === var4) {
                                 return var4;
                              }
                           }

                           var var26: Any;
                           try {
                              if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                 return Unit.INSTANCE;
                              }

                              PlayerController.access$prefetchNext(this.this$0);
                              if (!Store.INSTANCE.getSettings().getAutoplay() || this.this$0.getIndex() < this.this$0.getQueue().size() - 2) {
                                 return Unit.INSTANCE;
                              }

                              var26 = this.this$0;
                              val var28: Continuation = this as Continuation;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(var20);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(var21);
                              this.label = 3;
                              var26 = PlayerController.access$fetchMore((PlayerController)var26, var28);
                           } catch (var7: CancellationException) {
                              throw var7;
                           } catch (var8: Exception) {
                              var19 = var8;
                              if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                                 return Unit.INSTANCE;
                              }
                              break label99;
                           }

                           if (var26 === var4) {
                              return var4;
                           }
                        }

                        try {
                           if (this.$mine == PlayerController.access$getGeneration$p(this.this$0)) {
                              PlayerController.access$prefetchNext(this.this$0);
                           }

                           return Unit.INSTANCE;
                        } catch (var5: CancellationException) {
                           throw var5;
                        } catch (var6: Exception) {
                           var19 = var6;
                           if (this.$mine != PlayerController.access$getGeneration$p(this.this$0)) {
                              return Unit.INSTANCE;
                           }
                        }
                     }

                     PlayerController.access$loadFailed(this.this$0, this.$song, var19, this.$auto);
                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.this$0, this.$song, this.$mine, this.$auto, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }
            ) as Function2,
            3,
            null
         );
      }
   }

   private fun engineCallbacks(song: SongItem, mine: Int, onStart: (Long) -> Unit = PlayerController::engineCallbacks$lambda$0): Callbacks {
      return new Engine.Callbacks(
         PlayerController::engineCallbacks$lambda$1,
         PlayerController::engineCallbacks$lambda$2,
         PlayerController::engineCallbacks$lambda$3,
         PlayerController::engineCallbacks$lambda$4,
         PlayerController::engineCallbacks$lambda$5,
         onStart
      );
   }

   private fun loadFailed(song: SongItem, e: Exception, auto: Boolean) {
      this.setLoading(false);
      this.setPlaying(false);
      val reason: java.lang.String = Errors.friendly$default(Errors.INSTANCE, e, null, 2, null);
      if (auto && this.failedInRow < 3 && this.getRepeat() != Repeat.ONE && this.getQueue().size() > 1 && !Errors.INSTANCE.isNetwork(e)) {
         val var6: Int = this.failedInRow++;
         Toasts.show$default(Toasts.INSTANCE, "Dilewati: ${song.getTitle()}. $reason", true, null, null, 12, null);
         this.next(true);
      } else {
         this.failedInRow = 0;
         this.setError(reason);
      }
   }

   private suspend fun prepare(song: SongItem): Prepared {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/auralys/desktop/PlayerController$prepare$1
      // 004: ifeq 029
      // 007: aload 2
      // 008: checkcast com/auralys/desktop/PlayerController$prepare$1
      // 00b: astore 11
      // 00d: aload 11
      // 00f: getfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 012: ldc_w -2147483648
      // 015: iand
      // 016: ifeq 029
      // 019: aload 11
      // 01b: dup
      // 01c: getfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 01f: ldc_w -2147483648
      // 022: isub
      // 023: putfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 026: goto 034
      // 029: new com/auralys/desktop/PlayerController$prepare$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 2
      // 02f: invokespecial com/auralys/desktop/PlayerController$prepare$1.<init> (Lcom/auralys/desktop/PlayerController;Lkotlin/coroutines/Continuation;)V
      // 032: astore 11
      // 034: aload 11
      // 036: getfield com/auralys/desktop/PlayerController$prepare$1.result Ljava/lang/Object;
      // 039: astore 10
      // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03e: astore 14
      // 040: aload 11
      // 042: getfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 045: tableswitch 770 0 5 39 88 153 296 443 661
      // 06c: aload 10
      // 06e: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 071: invokestatic kotlinx/coroutines/Dispatchers.getIO ()Lkotlinx/coroutines/CoroutineDispatcher;
      // 074: checkcast kotlin/coroutines/CoroutineContext
      // 077: new com/auralys/desktop/PlayerController$prepare$local$1
      // 07a: dup
      // 07b: aload 1
      // 07c: aconst_null
      // 07d: invokespecial com/auralys/desktop/PlayerController$prepare$local$1.<init> (Lcom/metrolist/innertube/models/SongItem;Lkotlin/coroutines/Continuation;)V
      // 080: checkcast kotlin/jvm/functions/Function2
      // 083: aload 11
      // 085: aload 11
      // 087: aload 1
      // 088: putfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 08b: aload 11
      // 08d: bipush 1
      // 08e: putfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 091: invokestatic kotlinx/coroutines/BuildersKt.withContext (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 094: dup
      // 095: aload 14
      // 097: if_acmpne 0ad
      // 09a: aload 14
      // 09c: areturn
      // 09d: aload 11
      // 09f: getfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 0a2: checkcast com/metrolist/innertube/models/SongItem
      // 0a5: astore 1
      // 0a6: aload 10
      // 0a8: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0ab: aload 10
      // 0ad: checkcast com/auralys/desktop/Prepared
      // 0b0: astore 3
      // 0b1: aload 3
      // 0b2: dup
      // 0b3: ifnull 0b7
      // 0b6: areturn
      // 0b7: pop
      // 0b8: getstatic com/auralys/desktop/Backend.INSTANCE Lcom/auralys/desktop/Backend;
      // 0bb: aload 11
      // 0bd: aload 11
      // 0bf: aload 1
      // 0c0: putfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 0c3: aload 11
      // 0c5: aload 3
      // 0c6: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c9: putfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 0cc: aload 11
      // 0ce: bipush 2
      // 0cf: putfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 0d2: invokevirtual com/auralys/desktop/Backend.await (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0d5: dup
      // 0d6: aload 14
      // 0d8: if_acmpne 0f7
      // 0db: aload 14
      // 0dd: areturn
      // 0de: aload 11
      // 0e0: getfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 0e3: checkcast com/auralys/desktop/Prepared
      // 0e6: astore 3
      // 0e7: aload 11
      // 0e9: getfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 0ec: checkcast com/metrolist/innertube/models/SongItem
      // 0ef: astore 1
      // 0f0: aload 10
      // 0f2: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0f5: aload 10
      // 0f7: pop
      // 0f8: new kotlin/jvm/internal/Ref$ObjectRef
      // 0fb: dup
      // 0fc: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 0ff: astore 4
      // 101: bipush 2
      // 102: istore 5
      // 104: bipush 0
      // 105: istore 6
      // 107: iload 6
      // 109: iload 5
      // 10b: if_icmpge 326
      // 10e: iload 6
      // 110: istore 7
      // 112: bipush 0
      // 113: istore 8
      // 115: nop
      // 116: ldc2_w 30000
      // 119: ldc_w "Server tidak menjawab"
      // 11c: new com/auralys/desktop/PlayerController$prepare$2$stream$1
      // 11f: dup
      // 120: aload 1
      // 121: aconst_null
      // 122: invokespecial com/auralys/desktop/PlayerController$prepare$2$stream$1.<init> (Lcom/metrolist/innertube/models/SongItem;Lkotlin/coroutines/Continuation;)V
      // 125: checkcast kotlin/jvm/functions/Function2
      // 128: aload 11
      // 12a: aload 11
      // 12c: aload 1
      // 12d: putfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 130: aload 11
      // 132: aload 3
      // 133: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 136: putfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 139: aload 11
      // 13b: aload 4
      // 13d: putfield com/auralys/desktop/PlayerController$prepare$1.L$2 Ljava/lang/Object;
      // 140: aload 11
      // 142: aconst_null
      // 143: putfield com/auralys/desktop/PlayerController$prepare$1.L$3 Ljava/lang/Object;
      // 146: aload 11
      // 148: iload 5
      // 14a: putfield com/auralys/desktop/PlayerController$prepare$1.I$0 I
      // 14d: aload 11
      // 14f: iload 6
      // 151: putfield com/auralys/desktop/PlayerController$prepare$1.I$1 I
      // 154: aload 11
      // 156: iload 7
      // 158: putfield com/auralys/desktop/PlayerController$prepare$1.I$2 I
      // 15b: aload 11
      // 15d: bipush 3
      // 15e: putfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 161: invokestatic com/auralys/desktop/ErrorsKt.withLimit (JLjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 164: dup
      // 165: aload 14
      // 167: if_acmpne 1a9
      // 16a: aload 14
      // 16c: areturn
      // 16d: bipush 0
      // 16e: istore 8
      // 170: aload 11
      // 172: getfield com/auralys/desktop/PlayerController$prepare$1.I$2 I
      // 175: istore 7
      // 177: aload 11
      // 179: getfield com/auralys/desktop/PlayerController$prepare$1.I$1 I
      // 17c: istore 6
      // 17e: aload 11
      // 180: getfield com/auralys/desktop/PlayerController$prepare$1.I$0 I
      // 183: istore 5
      // 185: aload 11
      // 187: getfield com/auralys/desktop/PlayerController$prepare$1.L$2 Ljava/lang/Object;
      // 18a: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 18d: astore 4
      // 18f: aload 11
      // 191: getfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 194: checkcast com/auralys/desktop/Prepared
      // 197: astore 3
      // 198: aload 11
      // 19a: getfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 19d: checkcast com/metrolist/innertube/models/SongItem
      // 1a0: astore 1
      // 1a1: nop
      // 1a2: aload 10
      // 1a4: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 1a7: aload 10
      // 1a9: checkcast com/metrolist/innertubex/extraction/ExtractedStream
      // 1ac: astore 9
      // 1ae: getstatic com/auralys/desktop/StreamCache.INSTANCE Lcom/auralys/desktop/StreamCache;
      // 1b1: aload 9
      // 1b3: aload 1
      // 1b4: invokevirtual com/metrolist/innertube/models/SongItem.getId ()Ljava/lang/String;
      // 1b7: aconst_null
      // 1b8: aload 11
      // 1ba: bipush 4
      // 1bb: aconst_null
      // 1bc: aload 11
      // 1be: aload 1
      // 1bf: putfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 1c2: aload 11
      // 1c4: aload 3
      // 1c5: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 1c8: putfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 1cb: aload 11
      // 1cd: aload 4
      // 1cf: putfield com/auralys/desktop/PlayerController$prepare$1.L$2 Ljava/lang/Object;
      // 1d2: aload 11
      // 1d4: aload 9
      // 1d6: putfield com/auralys/desktop/PlayerController$prepare$1.L$3 Ljava/lang/Object;
      // 1d9: aload 11
      // 1db: iload 5
      // 1dd: putfield com/auralys/desktop/PlayerController$prepare$1.I$0 I
      // 1e0: aload 11
      // 1e2: iload 6
      // 1e4: putfield com/auralys/desktop/PlayerController$prepare$1.I$1 I
      // 1e7: aload 11
      // 1e9: iload 7
      // 1eb: putfield com/auralys/desktop/PlayerController$prepare$1.I$2 I
      // 1ee: aload 11
      // 1f0: bipush 4
      // 1f1: putfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 1f4: invokestatic com/auralys/desktop/StreamCache.fetch$default (Lcom/auralys/desktop/StreamCache;Lcom/metrolist/innertubex/extraction/ExtractedStream;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
      // 1f7: dup
      // 1f8: aload 14
      // 1fa: if_acmpne 246
      // 1fd: aload 14
      // 1ff: areturn
      // 200: bipush 0
      // 201: istore 8
      // 203: aload 11
      // 205: getfield com/auralys/desktop/PlayerController$prepare$1.I$2 I
      // 208: istore 7
      // 20a: aload 11
      // 20c: getfield com/auralys/desktop/PlayerController$prepare$1.I$1 I
      // 20f: istore 6
      // 211: aload 11
      // 213: getfield com/auralys/desktop/PlayerController$prepare$1.I$0 I
      // 216: istore 5
      // 218: aload 11
      // 21a: getfield com/auralys/desktop/PlayerController$prepare$1.L$3 Ljava/lang/Object;
      // 21d: checkcast com/metrolist/innertubex/extraction/ExtractedStream
      // 220: astore 9
      // 222: aload 11
      // 224: getfield com/auralys/desktop/PlayerController$prepare$1.L$2 Ljava/lang/Object;
      // 227: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 22a: astore 4
      // 22c: aload 11
      // 22e: getfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 231: checkcast com/auralys/desktop/Prepared
      // 234: astore 3
      // 235: aload 11
      // 237: getfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 23a: checkcast com/metrolist/innertube/models/SongItem
      // 23d: astore 1
      // 23e: nop
      // 23f: aload 10
      // 241: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 244: aload 10
      // 246: checkcast java/io/File
      // 249: new com/auralys/desktop/TrackLoudness
      // 24c: dup
      // 24d: aload 9
      // 24f: invokevirtual com/metrolist/innertubex/extraction/ExtractedStream.getLoudnessDb ()Ljava/lang/Double;
      // 252: aload 9
      // 254: invokevirtual com/metrolist/innertubex/extraction/ExtractedStream.getPerceptualLoudnessDb ()Ljava/lang/Double;
      // 257: invokespecial com/auralys/desktop/TrackLoudness.<init> (Ljava/lang/Double;Ljava/lang/Double;)V
      // 25a: astore 12
      // 25c: astore 13
      // 25e: new com/auralys/desktop/Prepared
      // 261: dup
      // 262: aload 13
      // 264: aload 12
      // 266: invokespecial com/auralys/desktop/Prepared.<init> (Ljava/io/File;Lcom/auralys/desktop/TrackLoudness;)V
      // 269: areturn
      // 26a: astore 9
      // 26c: aload 9
      // 26e: athrow
      // 26f: astore 9
      // 271: aload 4
      // 273: aload 9
      // 275: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 278: iload 7
      // 27a: ifne 320
      // 27d: getstatic com/auralys/desktop/Errors.INSTANCE Lcom/auralys/desktop/Errors;
      // 280: aload 9
      // 282: checkcast java/lang/Throwable
      // 285: invokevirtual com/auralys/desktop/Errors.isRetryable (Ljava/lang/Throwable;)Z
      // 288: ifne 28e
      // 28b: aload 9
      // 28d: athrow
      // 28e: ldc2_w 600
      // 291: aload 11
      // 293: aload 11
      // 295: aload 1
      // 296: putfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 299: aload 11
      // 29b: aload 3
      // 29c: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 29f: putfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 2a2: aload 11
      // 2a4: aload 4
      // 2a6: putfield com/auralys/desktop/PlayerController$prepare$1.L$2 Ljava/lang/Object;
      // 2a9: aload 11
      // 2ab: aload 9
      // 2ad: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 2b0: putfield com/auralys/desktop/PlayerController$prepare$1.L$3 Ljava/lang/Object;
      // 2b3: aload 11
      // 2b5: iload 5
      // 2b7: putfield com/auralys/desktop/PlayerController$prepare$1.I$0 I
      // 2ba: aload 11
      // 2bc: iload 6
      // 2be: putfield com/auralys/desktop/PlayerController$prepare$1.I$1 I
      // 2c1: aload 11
      // 2c3: iload 7
      // 2c5: putfield com/auralys/desktop/PlayerController$prepare$1.I$2 I
      // 2c8: aload 11
      // 2ca: bipush 5
      // 2cb: putfield com/auralys/desktop/PlayerController$prepare$1.label I
      // 2ce: invokestatic kotlinx/coroutines/DelayKt.delay (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 2d1: dup
      // 2d2: aload 14
      // 2d4: if_acmpne 31f
      // 2d7: aload 14
      // 2d9: areturn
      // 2da: bipush 0
      // 2db: istore 8
      // 2dd: aload 11
      // 2df: getfield com/auralys/desktop/PlayerController$prepare$1.I$2 I
      // 2e2: istore 7
      // 2e4: aload 11
      // 2e6: getfield com/auralys/desktop/PlayerController$prepare$1.I$1 I
      // 2e9: istore 6
      // 2eb: aload 11
      // 2ed: getfield com/auralys/desktop/PlayerController$prepare$1.I$0 I
      // 2f0: istore 5
      // 2f2: aload 11
      // 2f4: getfield com/auralys/desktop/PlayerController$prepare$1.L$3 Ljava/lang/Object;
      // 2f7: checkcast java/lang/Exception
      // 2fa: astore 9
      // 2fc: aload 11
      // 2fe: getfield com/auralys/desktop/PlayerController$prepare$1.L$2 Ljava/lang/Object;
      // 301: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 304: astore 4
      // 306: aload 11
      // 308: getfield com/auralys/desktop/PlayerController$prepare$1.L$1 Ljava/lang/Object;
      // 30b: checkcast com/auralys/desktop/Prepared
      // 30e: astore 3
      // 30f: aload 11
      // 311: getfield com/auralys/desktop/PlayerController$prepare$1.L$0 Ljava/lang/Object;
      // 314: checkcast com/metrolist/innertube/models/SongItem
      // 317: astore 1
      // 318: aload 10
      // 31a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 31d: aload 10
      // 31f: pop
      // 320: iinc 6 1
      // 323: goto 107
      // 326: aload 4
      // 328: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 32b: checkcast java/lang/Exception
      // 32e: dup
      // 32f: ifnull 338
      // 332: checkcast java/lang/Throwable
      // 335: goto 346
      // 338: pop
      // 339: new java/lang/IllegalStateException
      // 33c: dup
      // 33d: ldc_w "Tidak bisa memutar lagu ini"
      // 340: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 343: checkcast java/lang/Throwable
      // 346: athrow
      // 347: new java/lang/IllegalStateException
      // 34a: dup
      // 34b: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 34e: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 351: athrow
   }

   private fun loadLyrics(song: SongItem) {
      this.setLyrics(LyricsState.Loading.INSTANCE);
      if (this.lyricsJob != null) {
         Job.cancel$default(this.lyricsJob, null, 1, null);
      }

      this.lyricsJob = BuildersKt.launch$default(this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, song, null) {
         Object L$1;
         int label;

         {
            super(2, `$completionx`);
            this.this$0 = `$receiver`;
            this.$song = `$song`;
         }

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         public final Object invokeSuspend(Object $result) {
            var var13: CoroutineScope;
            label46: {
               val `$this$launch`: CoroutineScope = this.L$0 as CoroutineScope;
               val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var4: CoroutineScope = `$this$launch`;
                     val var5: SongItem = this.$song;

                     try {
                        var10000 = Lyrics.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$launch`);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(var4);
                        this.label = 1;
                        var10000 = (Lyrics)var10000.load(var5, this);
                     } catch (var10: java.lang.Throwable) {
                        var13 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var10));
                        break label46;
                     }

                     if (var10000 === var8) {
                        return var8;
                     }
                     break;
                  case 1:
                     var13 = this.L$1 as CoroutineScope;

                     try {
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = (Lyrics)`$result`;
                        break;
                     } catch (var11: java.lang.Throwable) {
                        var13 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var11));
                        break label46;
                     }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               try {
                  var13 = (CoroutineScope)Result.constructor-impl(var10000 as LyricsState);
               } catch (var9: java.lang.Throwable) {
                  var13 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var9));
               }
            }

            val var12: LyricsState.None = LyricsState.None.INSTANCE;
            val result: LyricsState = (if (Result.isFailure-impl(var13)) var12 else var13) as LyricsState;
            val var16: SongItem = this.this$0.getCurrent();
            if ((if (var16 != null) var16.getId() else null) == this.$song.getId()) {
               PlayerController.access$setLyrics(this.this$0, result);
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            val var3: Function2 = new <anonymous constructor>(this.this$0, this.$song, `$completion`);
            var3.L$0 = value;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
   }

   private fun prefetchNext() {
      if (this.prefetchJob != null) {
         Job.cancel$default(this.prefetchJob, null, 1, null);
      }

      val nextIndex: Int = this.peekNextIndex();
      var var10000: SongItem = CollectionsKt.getOrNull(this.getQueue(), nextIndex) as SongItem;
      if (var10000 != null) {
         var10000 = if (nextIndex != this.getIndex()) var10000 else null;
         if (var10000 != null) {
            val next: SongItem = var10000;
            this.prefetchJob = BuildersKt.launch$default(
               this.scope,
               null,
               null,
               (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(next, this, nextIndex, null) {
                     boolean Z$0;
                     Object L$0;
                     int label;

                     {
                        super(2, `$completionx`);
                        this.$next = `$next`;
                        this.this$0 = `$receiver`;
                        this.$nextIndex = `$nextIndex`;
                     }

                     // $VF: Handled exception range with multiple entry points by splitting it
                     // $VF: Duplicated exception handlers to handle obfuscated exceptions
                     public final Object invokeSuspend(Object $result) {
                        label163: {
                           var var4: Any;
                           var var33: Boolean;
                           label141: {
                              label164: {
                                 var var10000: Backend;
                                 label165: {
                                    label154: {
                                       label155: {
                                          var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure(`$result`);

                                                try {
                                                   val var10001: Continuation = this as Continuation;
                                                   this.label = 1;
                                                   var10000 = DelayKt.delay(1500L, var10001);
                                                } catch (var23: CancellationException) {
                                                   throw var23;
                                                } catch (var24: Exception) {
                                                   return Unit.INSTANCE;
                                                }

                                                if (var10000 === var4) {
                                                   return var4;
                                                }
                                                break;
                                             case 1:
                                                try {
                                                   ResultKt.throwOnFailure(`$result`);
                                                   break;
                                                } catch (var25: CancellationException) {
                                                   throw var25;
                                                } catch (var26: Exception) {
                                                   return Unit.INSTANCE;
                                                }
                                             case 2:
                                                try {
                                                   ResultKt.throwOnFailure(`$result`);
                                                   var10000 = `$result`;
                                                   break label155;
                                                } catch (var27: CancellationException) {
                                                   throw var27;
                                                } catch (var28: Exception) {
                                                   return Unit.INSTANCE;
                                                }
                                             case 3:
                                                var33 = this.Z$0;

                                                try {
                                                   ResultKt.throwOnFailure(`$result`);
                                                   break label154;
                                                } catch (var15: CancellationException) {
                                                   throw var15;
                                                } catch (var16: Exception) {
                                                   return Unit.INSTANCE;
                                                }
                                             case 4:
                                                var33 = this.Z$0;

                                                try {
                                                   ResultKt.throwOnFailure(`$result`);
                                                   var10000 = (Backend)`$result`;
                                                   break label165;
                                                } catch (var17: CancellationException) {
                                                   throw var17;
                                                } catch (var18: Exception) {
                                                   return Unit.INSTANCE;
                                                }
                                             case 5:
                                                var33 = this.Z$0;
                                                val stream: ExtractedStream = this.L$0 as ExtractedStream;

                                                try {
                                                   ResultKt.throwOnFailure(`$result`);
                                                   break label164;
                                                } catch (var19: CancellationException) {
                                                   throw var19;
                                                } catch (var20: Exception) {
                                                   return Unit.INSTANCE;
                                                }
                                             case 6:
                                                var33 = this.Z$0;

                                                try {
                                                   ResultKt.throwOnFailure(`$result`);
                                                   break label163;
                                                } catch (var29: CancellationException) {
                                                   throw var29;
                                                } catch (var30: Exception) {
                                                   return Unit.INSTANCE;
                                                }
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }

                                          try {
                                             var10000 = Dispatchers.getIO() as CoroutineContext;
                                             val var44: Function2 = (
                                                new Function2<CoroutineScope, Continuation<? super java.lang.Boolean>, Object>(this.$next, null) {
                                                   int label;

                                                   {
                                                      super(2, `$completionx`);
                                                      this.$next = `$next`;
                                                   }

                                                   public final Object invokeSuspend(Object $result) {
                                                      IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                      switch (this.label) {
                                                         case 0:
                                                            ResultKt.throwOnFailure(`$result`);
                                                            val var10000: DownloadEntry = Store.INSTANCE.downloadFor(this.$next.getId());
                                                            return Boxing.boxBoolean(
                                                               var10000 != null && new File(var10000.getFile()).isFile()
                                                                  || StreamCache.INSTANCE.cached(this.$next.getId()) != null
                                                            );
                                                         default:
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                      }
                                                   }

                                                   public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                      return (new <anonymous constructor>(this.$next, `$completion`)) as Continuation<Unit>;
                                                   }

                                                   public final Object invoke(CoroutineScope p1, Continuation<? super java.lang.Boolean> p2) {
                                                      return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                                   }
                                                }
                                             ) as Function2;
                                             val var10002: Continuation = this as Continuation;
                                             this.label = 2;
                                             var10000 = BuildersKt.withContext((CoroutineContext)var10000, var44, var10002);
                                          } catch (var21: CancellationException) {
                                             throw var21;
                                          } catch (var22: Exception) {
                                             return Unit.INSTANCE;
                                          }

                                          if (var10000 === var4) {
                                             return var4;
                                          }
                                       }

                                       try {
                                          var33 = var10000 as java.lang.Boolean;
                                          if (var33) {
                                             break label141;
                                          }

                                          var10000 = Backend.INSTANCE;
                                          val var45: Continuation = this as Continuation;
                                          this.Z$0 = var33;
                                          this.label = 3;
                                          var10000 = var10000.await(var45);
                                       } catch (var31: CancellationException) {
                                          throw var31;
                                       } catch (var32: Exception) {
                                          return Unit.INSTANCE;
                                       }

                                       if (var10000 === var4) {
                                          return var4;
                                       }
                                    }

                                    try {
                                       val var47: Function2 = (new Function2<CoroutineScope, Continuation<? super ExtractedStream>, Object>(this.$next, null) {
                                          int label;

                                          {
                                             super(2, `$completionx`);
                                             this.$next = `$next`;
                                          }

                                          public final Object invokeSuspend(Object $result) {
                                             val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             var var10000: Any;
                                             switch (this.label) {
                                                case 0:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   var10000 = StreamResolver.INSTANCE;
                                                   val var10001: java.lang.String = this.$next.getId();
                                                   val var10002: AudioQuality = AudioQuality.MP4;
                                                   val var10003: Continuation = this as Continuation;
                                                   this.label = 1;
                                                   var10000 = (StreamResolver)var10000.resolve(var10001, var10002, var10003);
                                                   if (var10000 === var2) {
                                                      return var2;
                                                   }
                                                   break;
                                                case 1:
                                                   ResultKt.throwOnFailure(`$result`);
                                                   var10000 = (StreamResolver)`$result`;
                                                   break;
                                                default:
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }

                                             return var10000;
                                          }

                                          public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                             return (new <anonymous constructor>(this.$next, `$completion`)) as Continuation<Unit>;
                                          }

                                          public final Object invoke(CoroutineScope p1, Continuation<? super ExtractedStream> p2) {
                                             return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                          }
                                       }) as Function2;
                                       val var10003: Continuation = this as Continuation;
                                       this.Z$0 = var33;
                                       this.label = 4;
                                       var10000 = (Backend)ErrorsKt.withLimit(30000L, "Server tidak menjawab", var47, var10003);
                                    } catch (var13: CancellationException) {
                                       throw var13;
                                    } catch (var14: Exception) {
                                       return Unit.INSTANCE;
                                    }

                                    if (var10000 === var4) {
                                       return var4;
                                    }
                                 }

                                 try {
                                    val var34: ExtractedStream = var10000 as ExtractedStream;
                                    val var40: StreamCache = StreamCache.INSTANCE;
                                    val var48: java.lang.String = this.$next.getId();
                                    val var10004: Continuation = this as Continuation;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(var34);
                                    this.Z$0 = var33;
                                    this.label = 5;
                                    var10000 = (Backend)StreamCache.fetch$default(var40, var34, var48, null, var10004, 4, null);
                                 } catch (var11: CancellationException) {
                                    throw var11;
                                 } catch (var12: Exception) {
                                    return Unit.INSTANCE;
                                 }

                                 if (var10000 === var4) {
                                    return var4;
                                 }
                              }

                              try {
                                 ;
                              } catch (var9: CancellationException) {
                                 throw var9;
                              } catch (var10: Exception) {
                                 return Unit.INSTANCE;
                              }
                           }

                           var var43: Any;
                           try {
                              var43 = this.this$0;
                              val var46: SongItem = this.$next;
                              val var49: Int = this.$nextIndex;
                              val var50: Continuation = this as Continuation;
                              this.L$0 = null;
                              this.Z$0 = var33;
                              this.label = 6;
                              var43 = PlayerController.access$queueGapless((PlayerController)var43, var46, var49, var50);
                           } catch (var7: CancellationException) {
                              throw var7;
                           } catch (var8: Exception) {
                              return Unit.INSTANCE;
                           }

                           if (var43 === var4) {
                              return var4;
                           }
                        }

                        try {
                           ;
                        } catch (var5: CancellationException) {
                           throw var5;
                        } catch (var6: Exception) {
                        }

                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.$next, this.this$0, this.$nextIndex, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }
               ) as Function2,
               3,
               null
            );
            return;
         }
      }
   }

   private fun plannedNextId(): String? {
      val var10000: Int;
      if (this.getQueue().isEmpty()) {
         var10000 = -1;
      } else if (this.getShuffle() && this.getQueue().size() > 1) {
         val var2: Int = this.plannedShuffle;
         val it: Int = var2.intValue();
         val var5: Int = if (0 <= it && it < this.getQueue().size() && it != this.getIndex()) var2 else null;
         var10000 = (int)(var5 ?: -1);
      } else {
         var10000 = if (this.getIndex() + 1 < this.getQueue().size()) this.getIndex() + 1 else (if (this.getRepeat() === Repeat.ALL) 0 else -1);
      }

      val var6: SongItem = CollectionsKt.getOrNull(this.getQueue(), var10000) as SongItem;
      return if (var6 != null) var6.getId() else null;
   }

   private suspend fun queueGapless(next: SongItem, nextIndex: Int) {
      var `$continuation`: Continuation;
      label31: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label31;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            Object L$1;
            Object L$2;
            int I$0;
            int I$1;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return PlayerController.access$queueGapless(this.this$0, null, 0, this as Continuation);
            }
         };
      }

      val `$result`: Any = `$continuation`.result;
      val var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var10000: Any;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure(`$result`);
            var10000 = Dispatchers.getIO() as CoroutineContext;
            val var10001: Function2 = (new Function2<CoroutineScope, Continuation<? super Prepared>, Object>(next, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$next = `$next`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val var10000: DownloadEntry = Store.INSTANCE.downloadFor(this.$next.getId());
                        val var9: File;
                        if (var10000 != null) {
                           val it: File = new File(var10000.getFile());
                           var9 = if (it.isFile() && it.length() > 0L) it else null;
                        } else {
                           var9 = null;
                        }

                        val var10: Prepared;
                        if (var9 != null) {
                           var10 = new Prepared(var9, StreamCache.INSTANCE.loudnessInfo(this.$next.getId()));
                        } else {
                           val var11: Cached = StreamCache.INSTANCE.cached(this.$next.getId());
                           var10 = if (var11 != null) new Prepared(var11.getFile(), var11.getLoudness()) else null;
                        }

                        return var10;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$next, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Prepared> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2;
            `$continuation`.L$0 = next;
            `$continuation`.I$0 = nextIndex;
            `$continuation`.label = 1;
            var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, `$continuation`);
            if (var10000 === var9) {
               return var9;
            }
            break;
         case 1:
            nextIndex = `$continuation`.I$0;
            next = `$continuation`.L$0 as SongItem;
            ResultKt.throwOnFailure(`$result`);
            var10000 = `$result`;
            break;
         case 2:
            val expected: Int = `$continuation`.I$1;
            nextIndex = `$continuation`.I$0;
            val callbacks: Engine.Callbacks = `$continuation`.L$2 as Engine.Callbacks;
            val ready: Prepared = `$continuation`.L$1 as Prepared;
            next = `$continuation`.L$0 as SongItem;
            ResultKt.throwOnFailure(`$result`);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var10000 = var10000 as Prepared;
      if (var10000 as Prepared == null) {
         return Unit.INSTANCE;
      } else {
         val var12: Prepared = (Prepared)var10000;
         val var13: Int = this.generation + 1;
         val var14: Engine.Callbacks = this.engineCallbacks(next, var13, PlayerController::queueGapless$lambda$0);
         var10000 = Dispatchers.getIO() as CoroutineContext;
         val var18: Function2 = (
            new Function2<CoroutineScope, Continuation<? super java.lang.Boolean>, Object>(var12, var14, this, var13, next, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$ready = `$ready`;
                  this.$callbacks = `$callbacks`;
                  this.this$0 = `$receiver`;
                  this.$expected = `$expected`;
                  this.$next = `$next`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        return Boxing.boxBoolean(
                           Engine.INSTANCE
                              .queueNext(
                                 this.$ready.getFile(), this.$callbacks, this.$ready.getLoudness().getMeasuredLufs(), <unrepresentable>::invokeSuspend$lambda$0
                              )
                        );
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$ready, this.$callbacks, this.this$0, this.$expected, this.$next, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super java.lang.Boolean> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               private static final boolean invokeSuspend$lambda$0(PlayerController this$0, int $expected, SongItem $next) {
                  return PlayerController.access$getGeneration$p(`this$0`) + 1 == `$expected`
                     && `this$0`.getRepeat() != Repeat.ONE
                     && !`this$0`.getSleepEndOfSong()
                     && PlayerController.access$plannedNextId(`this$0`) == `$next`.getId();
               }
            }
         ) as Function2;
         `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(next);
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(var12);
         `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(var14);
         `$continuation`.I$0 = nextIndex;
         `$continuation`.I$1 = var13;
         `$continuation`.label = 2;
         return if (BuildersKt.withContext((CoroutineContext)var10000, var18, `$continuation`) === var9) var9 else Unit.INSTANCE;
      }
   }

   private fun advanceGapless(i: Int, song: SongItem, expected: Int, ms: Long) {
      if (this.generation + 1 == expected) {
         val var10000: SongItem = CollectionsKt.getOrNull(this.getQueue(), i) as SongItem;
         if ((if (var10000 != null) var10000.getId() else null) == song.getId()) {
            this.generation = expected;
            this.commitListen();
            this.setIndex(i);
            this.plannedShuffle = -1;
            this.previousSong = song;
            this.listenSince = System.nanoTime();
            this.setPosition(0L);
            val var10001: Long;
            if (ms > 0L) {
               var10001 = ms;
            } else {
               val var12: Int = song.getDuration();
               var10001 = (var12 ?: 0) * 1000L;
            }

            this.setDurationMs(var10001);
            this.setLoading(false);
            this.setPlaying(true);
            this.setError(null);
            this.setLyricOffsetMs(0L);
            this.failedInRow = 0;
            val var11: Int = song.getDuration();
            val var10: Boolean = (var11 ?: 0) > 0;
            var var13: SongItem = if (var10) song else null;
            if ((if (var10) song else null) == null) {
               var13 = SongItem.copy$default(
                  song,
                  null,
                  null,
                  null,
                  null,
                  (int)(this.getDurationMs() / (long)1000),
                  null,
                  null,
                  null,
                  null,
                  false,
                  null,
                  null,
                  null,
                  null,
                  null,
                  false,
                  null,
                  131055,
                  null
               );
            }

            this.loadLyrics(var13);
            this.prefetchNext();
            if (Store.INSTANCE.getSettings().getAutoplay() && this.getIndex() >= this.getQueue().size() - 2) {
               BuildersKt.launch$default(this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, expected, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.this$0 = `$receiver`;
                     this.$expected = `$expected`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var10000: PlayerController = this.this$0;
                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           if (PlayerController.access$fetchMore(var10000, var10001) === var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     if (PlayerController.access$getGeneration$p(this.this$0) == this.$expected) {
                        PlayerController.access$prefetchNext(this.this$0);
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.this$0, this.$expected, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }) as Function2, 3, null);
            }

            return;
         }
      }
   }

   private fun replan() {
      if (this.getIndex() >= 0 && !this.getLoading()) {
         this.prefetchNext();
      }
   }

   private suspend fun fetchMore() {
      if (this.moreJob != null && this.moreJob.isActive()) {
         if (this.moreJob != null) {
            val var5: Any = this.moreJob.join(`$completion`);
            if (var5 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               return var5;
            }
         }

         return Unit.INSTANCE;
      } else {
         var var10000: SongItem = CollectionsKt.lastOrNull(this.getQueue()) as SongItem;
         if (var10000 == null) {
            return Unit.INSTANCE;
         } else {
            val last: SongItem = var10000;
            val job: Job = BuildersKt.launch$default(
               this.scope,
               null,
               null,
               (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, last, null) {
                     int label;

                     {
                        super(2, `$completionx`);
                        this.this$0 = `$receiver`;
                        this.$last = `$last`;
                     }

                     // $VF: Handled exception range with multiple entry points by splitting it
                     // $VF: Duplicated exception handlers to handle obfuscated exceptions
                     public final Object invokeSuspend(Object $result) {
                        val var17: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000: Any;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);

                              try {
                                 val var10002: Function2 = (
                                    new Function2<CoroutineScope, Continuation<? super java.util.List<? extends SongItem>>, Object>(this.$last, null) {
                                       int label;

                                       {
                                          super(2, `$completionx`);
                                          this.$last = `$last`;
                                       }

                                       public final Object invokeSuspend(Object $result) {
                                          val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          var var10000: Any;
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure(`$result`);
                                                var10000 = YouTube.INSTANCE;
                                                val var10001: WatchEndpoint = new WatchEndpoint(
                                                   this.$last.getId(), "RDAMVM${this.$last.getId()}", null, null, null, null, 60, null
                                                );
                                                val var10003: Continuation = this as Continuation;
                                                this.label = 1;
                                                var10000 = (NextResult)YouTube.next-0E7RQCE$default((YouTube)var10000, var10001, null, var10003, 2, null);
                                                if (var10000 === var3) {
                                                   return var3;
                                                }
                                                break;
                                             case 1:
                                                ResultKt.throwOnFailure(`$result`);
                                                var10000 = (NextResult)(`$result` as Result).unbox-impl();
                                                break;
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }

                                          var10000 = if (Result.isFailure-impl(var10000)) null else var10000;
                                          var var6: java.util.List = if (var10000 != null) var10000.getItems() else null;
                                          if (var6 == null) {
                                             var6 = CollectionsKt.emptyList();
                                          }

                                          return var6;
                                       }

                                       public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                          return (new <anonymous constructor>(this.$last, `$completion`)) as Continuation<Unit>;
                                       }

                                       public final Object invoke(CoroutineScope p1, Continuation<? super java.util.List<SongItem>> p2) {
                                          return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                       }
                                    }
                                 ) as Function2;
                                 val var10003: Continuation = this as Continuation;
                                 this.label = 1;
                                 var10000 = ErrorsKt.withLimit(20000L, "Server tidak menjawab", var10002, var10003);
                              } catch (var20: CancellationException) {
                                 throw var20;
                              } catch (var21: Exception) {
                                 return Unit.INSTANCE;
                              }

                              if (var10000 === var17) {
                                 return var17;
                              }
                              break;
                           case 1:
                              try {
                                 ResultKt.throwOnFailure(`$result`);
                                 var10000 = `$result`;
                                 break;
                              } catch (var22: CancellationException) {
                                 throw var22;
                              } catch (var23: Exception) {
                                 return Unit.INSTANCE;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           val c: java.util.List = var10000 as java.util.List;
                           var10000 = CollectionsKt.lastOrNull(this.this$0.getQueue()) as SongItem;
                           if (!((if (var10000 != null) var10000.getId() else null) == this.$last.getId())) {
                              return Unit.INSTANCE;
                           }

                           val fresh: java.lang.Iterable = this.this$0.getQueue();
                           val `$this$filter$iv`: java.util.Collection = new HashSet();

                           for (Object item$iv : fresh) {
                              `$this$filter$iv`.add((`destination$iv$iv` as SongItem).getId());
                           }

                           val known: HashSet = `$this$filter$iv` as HashSet;
                           val var25: java.lang.Iterable = c;
                           val var15: ExtraRules = ExtraRules.INSTANCE;
                           val var14: ExtraRules = ExtraRules.INSTANCE;
                           val var27: java.util.Collection = new ArrayList();

                           for (Object element$iv$iv : var25) {
                              if (known.add((`element$iv$iv` as SongItem).getId())) {
                                 var27.add(`element$iv$iv`);
                              }
                           }

                           val var24: java.util.List = var14.radioSlice(
                              var15.withoutExplicit(var27 as java.util.List, Store.INSTANCE.getSettings().getHideExplicit()),
                              Store.INSTANCE.getSettings().getRadioSize()
                           );
                           if (!var24.isEmpty()) {
                              PlayerController.access$setQueue(this.this$0, CollectionsKt.plus(this.this$0.getQueue(), var24));
                           }
                        } catch (var18: CancellationException) {
                           throw var18;
                        } catch (var19: Exception) {
                        }

                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.this$0, this.$last, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }
               ) as Function2,
               3,
               null
            );
            this.moreJob = job;
            var10000 = (SongItem)job.join(`$completion`);
            return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
         }
      }
   }

   public fun download(song: SongItem) {
      if (Store.INSTANCE.downloadFor(song.getId()) == null && !this.downloading.containsKey(song.getId())) {
         (this.downloading as java.util.Map).put(song.getId(), 0.0F);
         BuildersKt.launch$default(
            this.scope,
            null,
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(song, this, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
            ) as Function2,
            3,
            null
         );
      }
   }

   public fun shutdown() {
      QueueMemory.INSTANCE.save(this);
      this.commitListen();
   }

   @JvmStatic
   fun `_init_$lambda$0`(`this$0`: PlayerController, song: SongItem): Unit {
      if (Store.INSTANCE.getSettings().getAutoDownloadOnLike()) {
         `this$0`.download(song);
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `changeVolume$lambda$0`(`$v`: Float, it: Settings): Settings {
      return Settings.copy$default(
         it,
         null,
         null,
         `$v`,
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
         false,
         0,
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
         -5,
         -1,
         -1,
         1023,
         null
      );
   }

   @JvmStatic
   fun `saveSound$lambda$0`(`this$0`: PlayerController, it: Settings): Settings {
      var var2: Float;
      var var3: Float;
      var var4: Boolean;
      var var5: Boolean;
      var var7: java.lang.String;
      label11: {
         var2 = `this$0`.getSpeed();
         var3 = `this$0`.getReverb();
         var4 = `this$0`.getLofi();
         var5 = `this$0`.getSpatial();
         val var10000: SoundStyle = `this$0`.getStyle();
         if (var10000 != null) {
            var7 = var10000.name();
            if (var7 != null) {
               break label11;
            }
         }

         var7 = "CUSTOM";
      }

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
         var2,
         var7,
         var3,
         var4,
         var5,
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
         false,
         0,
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
         -7937,
         -1,
         -1,
         1023,
         null
      );
   }

   @JvmStatic
   fun `changeEq$lambda$0`(`$preset`: java.lang.String, `$gains`: java.util.List, it: Settings): Settings {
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
         `$preset`,
         `$gains`,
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
         false,
         0,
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
         -24577,
         -1,
         -1,
         1023,
         null
      );
   }

   @JvmStatic
   fun `engineCallbacks$lambda$1`(`this$0`: PlayerController, `$mine`: Int, `$song`: SongItem, ms: Long): Unit {
      BuildersKt.launch$default(
         `this$0`.scope,
         null,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$mine`, `this$0`, ms, `$song`, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$mine = `$mine`;
                  this.this$0 = `$receiver`;
                  this.$ms = `$ms`;
                  this.$song = `$song`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        if (this.$mine == PlayerController.access$getGeneration$p(this.this$0)) {
                           if (this.$ms > 0L) {
                              PlayerController.access$setDurationMs(this.this$0, this.$ms);
                           }

                           PlayerController.access$setLoading(this.this$0, false);
                           PlayerController.access$setFailedInRow$p(this.this$0, 0);
                           if (PlayerController.access$getPendingSeekMs$p(this.this$0) > 0L) {
                              Engine.INSTANCE.seek(PlayerController.access$getPendingSeekMs$p(this.this$0));
                              PlayerController.access$setPendingSeekMs$p(this.this$0, 0L);
                           }

                           val var10000: Int = this.$song.getDuration();
                           if ((var10000 ?: 0) <= 0 && this.$ms > 0L) {
                              PlayerController.access$loadLyrics(
                                 this.this$0,
                                 SongItem.copy$default(
                                    this.$song,
                                    null,
                                    null,
                                    null,
                                    null,
                                    Boxing.boxInt((int)(this.$ms / (long)1000)),
                                    null,
                                    null,
                                    null,
                                    null,
                                    false,
                                    null,
                                    null,
                                    null,
                                    null,
                                    null,
                                    false,
                                    null,
                                    131055,
                                    null
                                 )
                              );
                           }
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$mine, this.this$0, this.$ms, this.$song, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2,
         3,
         null
      );
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `engineCallbacks$lambda$2`(`$mine`: Int, `this$0`: PlayerController, it: Long): Unit {
      if (`$mine` == `this$0`.generation) {
         `this$0`.setPosition(it);
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `engineCallbacks$lambda$3`(`this$0`: PlayerController, `$mine`: Int, it: Boolean): Unit {
      BuildersKt.launch$default(
         `this$0`.scope,
         null,
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$mine`, `this$0`, it, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$mine = `$mine`;
                  this.this$0 = `$receiver`;
                  this.$it = `$it`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        if (this.$mine == PlayerController.access$getGeneration$p(this.this$0)) {
                           PlayerController.access$setPlaying(this.this$0, this.$it);
                           if (this.$it) {
                              PlayerController.access$setListenSince$p(this.this$0, System.nanoTime());
                           } else if (PlayerController.access$getListenSince$p(this.this$0) != 0L) {
                              PlayerController.access$setListenedMs$p(
                                 this.this$0,
                                 PlayerController.access$getListenedMs$p(this.this$0)
                                    + (System.nanoTime() - PlayerController.access$getListenSince$p(this.this$0)) / (long)1000000
                              );
                              PlayerController.access$setListenSince$p(this.this$0, 0L);
                           }
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$mine, this.this$0, this.$it, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2,
         3,
         null
      );
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `engineCallbacks$lambda$4`(`$mine`: Int, `this$0`: PlayerController): Unit {
      if (`$mine` == `this$0`.generation) {
         if (`this$0`.getSleepEndOfSong()) {
            `this$0`.setSleepEndOfSong(false);
            `this$0`.commitListen();
            Toasts.show$default(Toasts.INSTANCE, "Timer tidur selesai: lagu berakhir", false, null, null, 14, null);
         } else {
            BuildersKt.launch$default(`this$0`.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`this$0`, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.this$0 = `$receiver`;
               }

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        this.this$0.next(true);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.this$0, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2, 3, null);
         }
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `engineCallbacks$lambda$5`(`this$0`: PlayerController, `$mine`: Int, it: java.lang.String): Unit {
      BuildersKt.launch$default(`this$0`.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$mine`, `this$0`, it, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$mine = `$mine`;
            this.this$0 = `$receiver`;
            this.$it = `$it`;
         }

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  if (this.$mine == PlayerController.access$getGeneration$p(this.this$0)) {
                     PlayerController.access$setLoading(this.this$0, false);
                     PlayerController.access$setPlaying(this.this$0, false);
                     PlayerController.access$setError(this.this$0, this.$it);
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$mine, this.this$0, this.$it, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `engineCallbacks$lambda$0`(it: Long): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `queueGapless$lambda$0`(`this$0`: PlayerController, `$nextIndex`: Int, `$next`: SongItem, `$expected`: Int, ms: Long): Unit {
      BuildersKt.launch$default(
         `this$0`.scope,
         null,
         null,
         (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`this$0`, `$nextIndex`, `$next`, `$expected`, ms, null) {
            int label;

            {
               super(2, `$completionx`);
               this.this$0 = `$receiver`;
               this.$nextIndex = `$nextIndex`;
               this.$next = `$next`;
               this.$expected = `$expected`;
               this.$ms = `$ms`;
            }

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     PlayerController.access$advanceGapless(this.this$0, this.$nextIndex, this.$next, this.$expected, this.$ms);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.this$0, this.$nextIndex, this.$next, this.$expected, this.$ms, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2,
         3,
         null
      );
      return Unit.INSTANCE;
   }
}
