package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class IslandActions {
   public final var previous: () -> Unit = IslandActions::previous$lambda$0
      internal set

   public final var toggle: () -> Unit = IslandActions::toggle$lambda$0
      internal set

   public final var next: () -> Unit = IslandActions::next$lambda$0
      internal set

   public final var toggleLike: () -> Unit = IslandActions::toggleLike$lambda$0
      internal set

   public final var toggleLyrics: () -> Unit = IslandActions::toggleLyrics$lambda$0
      internal set

   public final var openApp: () -> Unit = IslandActions::openApp$lambda$0
      internal set

   public final var openSettings: () -> Unit = IslandActions::openSettings$lambda$0
      internal set

   public final var hideUntilNext: () -> Unit = IslandActions::hideUntilNext$lambda$0
      internal set

   public final var seekFraction: (Float) -> Unit = IslandActions::seekFraction$lambda$0
      internal set

   public final var seekTo: (Long) -> Unit = IslandActions::seekTo$lambda$0
      internal set

   public final var setVolume: (Float) -> Unit = IslandActions::setVolume$lambda$0
      internal set

   public final var menuSettings: () -> Unit = IslandActions::menuSettings$lambda$0
      internal set

   public final var bodyTap: () -> Unit = IslandActions::bodyTap$lambda$0
      internal set

   public final var overButton: Int
      internal set

   @JvmStatic
   fun `previous$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `toggle$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `next$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `toggleLike$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `toggleLyrics$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `openApp$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `openSettings$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `hideUntilNext$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `seekFraction$lambda$0`(it: Float): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `seekTo$lambda$0`(it: Long): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `setVolume$lambda$0`(it: Float): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `menuSettings$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `bodyTap$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }
}
