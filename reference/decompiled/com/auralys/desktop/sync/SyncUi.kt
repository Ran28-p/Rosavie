package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred

public sealed interface SyncUi {
   @StabilityInferred(parameters = 1)
   public data object Applying : SyncUi {
      public override fun toString(): String {
         return "Applying";
      }

      public override fun hashCode(): Int {
         return 1887666570;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is SyncUi.Applying;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Connected(device: String) : SyncUi {
      public final val device: String

      init {
         this.device = device;
      }

      public operator fun component1(): String {
         return this.device;
      }

      public fun copy(device: String = this.device): com.auralys.desktop.sync.SyncUi.Connected {
         return new SyncUi.Connected(device);
      }

      public override fun toString(): String {
         return "Connected(device=${this.device})";
      }

      public override fun hashCode(): Int {
         return this.device.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is SyncUi.Connected) {
            return false;
         } else {
            return this.device == (other as SyncUi.Connected).device;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Declined : SyncUi {
      public override fun toString(): String {
         return "Declined";
      }

      public override fun hashCode(): Int {
         return 1275873284;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is SyncUi.Declined;
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public data class Done(counts: SyncCounts, backup: String, phoneSummary: String?, warning: String? = null) : SyncUi {
      public final val counts: SyncCounts
      public final val backup: String
      public final val phoneSummary: String?
      public final val warning: String?

      init {
         this.counts = counts;
         this.backup = backup;
         this.phoneSummary = phoneSummary;
         this.warning = warning;
      }

      public operator fun component1(): SyncCounts {
         return this.counts;
      }

      public operator fun component2(): String {
         return this.backup;
      }

      public operator fun component3(): String? {
         return this.phoneSummary;
      }

      public operator fun component4(): String? {
         return this.warning;
      }

      public fun copy(
         counts: SyncCounts = this.counts,
         backup: String = this.backup,
         phoneSummary: String? = this.phoneSummary,
         warning: String? = this.warning
      ): com.auralys.desktop.sync.SyncUi.Done {
         return new SyncUi.Done(counts, backup, phoneSummary, warning);
      }

      public override fun toString(): String {
         return "Done(counts=${this.counts}, backup=${this.backup}, phoneSummary=${this.phoneSummary}, warning=${this.warning})";
      }

      public override fun hashCode(): Int {
         return ((this.counts.hashCode() * 31 + this.backup.hashCode()) * 31 + (if (this.phoneSummary == null) 0 else this.phoneSummary.hashCode())) * 31
            + (if (this.warning == null) 0 else this.warning.hashCode());
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is SyncUi.Done) {
            return false;
         } else {
            val var2: SyncUi.Done = other as SyncUi.Done;
            if (!(this.counts == (other as SyncUi.Done).counts)) {
               return false;
            } else if (!(this.backup == var2.backup)) {
               return false;
            } else if (!(this.phoneSummary == var2.phoneSummary)) {
               return false;
            } else {
               return this.warning == var2.warning;
            }
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data class Failed(message: String) : SyncUi {
      public final val message: String

      init {
         this.message = message;
      }

      public operator fun component1(): String {
         return this.message;
      }

      public fun copy(message: String = this.message): com.auralys.desktop.sync.SyncUi.Failed {
         return new SyncUi.Failed(message);
      }

      public override fun toString(): String {
         return "Failed(message=${this.message})";
      }

      public override fun hashCode(): Int {
         return this.message.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is SyncUi.Failed) {
            return false;
         } else {
            return this.message == (other as SyncUi.Failed).message;
         }
      }
   }

   @StabilityInferred(parameters = 1)
   public data object Idle : SyncUi {
      public override fun toString(): String {
         return "Idle";
      }

      public override fun hashCode(): Int {
         return -136649046;
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else {
            return other is SyncUi.Idle;
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public data class Preview(device: String, counts: SyncCounts) : SyncUi {
      public final val device: String
      public final val counts: SyncCounts

      init {
         this.device = device;
         this.counts = counts;
      }

      public operator fun component1(): String {
         return this.device;
      }

      public operator fun component2(): SyncCounts {
         return this.counts;
      }

      public fun copy(device: String = this.device, counts: SyncCounts = this.counts): com.auralys.desktop.sync.SyncUi.Preview {
         return new SyncUi.Preview(device, counts);
      }

      public override fun toString(): String {
         return "Preview(device=${this.device}, counts=${this.counts})";
      }

      public override fun hashCode(): Int {
         return this.device.hashCode() * 31 + this.counts.hashCode();
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is SyncUi.Preview) {
            return false;
         } else {
            val var2: SyncUi.Preview = other as SyncUi.Preview;
            if (!(this.device == (other as SyncUi.Preview).device)) {
               return false;
            } else {
               return this.counts == var2.counts;
            }
         }
      }
   }

   @StabilityInferred(parameters = 0)
   public data class Waiting(qrUrl: String, hosts: List<String>, port: Int, pcName: String, deadline: Long, note: String? = null) : SyncUi {
      public final val qrUrl: String
      public final val hosts: List<String>
      public final val port: Int
      public final val pcName: String
      public final val deadline: Long
      public final val note: String?

      init {
         this.qrUrl = qrUrl;
         this.hosts = hosts;
         this.port = port;
         this.pcName = pcName;
         this.deadline = deadline;
         this.note = note;
      }

      public operator fun component1(): String {
         return this.qrUrl;
      }

      public operator fun component2(): List<String> {
         return this.hosts;
      }

      public operator fun component3(): Int {
         return this.port;
      }

      public operator fun component4(): String {
         return this.pcName;
      }

      public operator fun component5(): Long {
         return this.deadline;
      }

      public operator fun component6(): String? {
         return this.note;
      }

      public fun copy(
         qrUrl: String = this.qrUrl,
         hosts: List<String> = this.hosts,
         port: Int = this.port,
         pcName: String = this.pcName,
         deadline: Long = this.deadline,
         note: String? = this.note
      ): com.auralys.desktop.sync.SyncUi.Waiting {
         return new SyncUi.Waiting(qrUrl, hosts, port, pcName, deadline, note);
      }

      public override fun toString(): String {
         return "Waiting(qrUrl=${this.qrUrl}, hosts=${this.hosts}, port=${this.port}, pcName=${this.pcName}, deadline=${this.deadline}, note=${this.note})";
      }

      public override fun hashCode(): Int {
         return (
                  (((this.qrUrl.hashCode() * 31 + this.hosts.hashCode()) * 31 + Integer.hashCode(this.port)) * 31 + this.pcName.hashCode()) * 31
                     + java.lang.Long.hashCode(this.deadline)
               )
               * 31
            + (if (this.note == null) 0 else this.note.hashCode());
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === other) {
            return true;
         } else if (other !is SyncUi.Waiting) {
            return false;
         } else {
            val var2: SyncUi.Waiting = other as SyncUi.Waiting;
            if (!(this.qrUrl == (other as SyncUi.Waiting).qrUrl)) {
               return false;
            } else if (!(this.hosts == var2.hosts)) {
               return false;
            } else if (this.port != var2.port) {
               return false;
            } else if (!(this.pcName == var2.pcName)) {
               return false;
            } else if (this.deadline != var2.deadline) {
               return false;
            } else {
               return this.note == var2.note;
            }
         }
      }
   }
}
