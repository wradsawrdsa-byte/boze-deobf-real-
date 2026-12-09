package dev.boze.client;

import baritone.api.event.events.PathEvent;
import baritone.api.event.listener.AbstractGameEventListener;

public class sG implements AbstractGameEventListener {
   private static final long a = 14785241027953L;

   public void onPathEvent(PathEvent var1) {
      long var2 = a ^ 129373770240083L;
      long var10000 = 4842107352445992761L;
      String[] var7 = sH.b();
      sI var5 = sF.b;
      String[] var4 = var7;

      label20: {
         try {
            var8 = var5;
            if (var4 == null) {
               break label20;
            }

            if (var5 == null) {
               return;
            }
         } catch (MatchException var6) {
            throw var6;
         }

         var8 = var5;
      }

      var8.a(sF.a(new Object[]{var1}));
   }
}
