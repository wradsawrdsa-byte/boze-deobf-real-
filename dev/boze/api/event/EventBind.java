package dev.boze.api.event;

import dev.boze.client.Module;

public class EventBind extends CancellableEvent {
   private static final EventBind INSTANCE = new EventBind();
   public int bind;
   public int action;
   public boolean isButton;
   public int modifiers;
   private static final long a = 6669813739157L;

   public static EventBind get(int var0, int var1, boolean var2, int var3) {
      long var4 = a ^ 39918812077651L;
      INSTANCE.setCancelled(false);
      long var10000 = -774860693247689024L;
      CancellableEvent.b();
      INSTANCE.bind = var0;

      try {
         INSTANCE.action = var1;
         INSTANCE.isButton = var2;
         INSTANCE.modifiers = var3;
         EventBind var8 = INSTANCE;
         long var9 = -809118148605431987L;
         if (Module.t()) {
            Module[] var10 = new Module[3];
            long var10002 = -698871886695244120L;
            CancellableEvent.b(var10);
         }

         return var8;
      } catch (MatchException var7) {
         long var10001 = -857866178873464908L;
         throw a(var7);
      }
   }
}
