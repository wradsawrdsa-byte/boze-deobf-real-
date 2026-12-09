package dev.boze.api.event;

import dev.boze.client.Module;

public abstract class CancellableEvent {
   private boolean cancelled = false;

   public void cancel() {
      this.cancelled = true;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   static {
      long var0 = 123981429797368L ^ 45804256439341L;
      long var10000 = -2869813881754561581L;
      if (b() == null) {
         Module[] var2 = new Module[4];
         long var10001 = -2639566175167319109L;
         b(var2);
      }
   }
}
