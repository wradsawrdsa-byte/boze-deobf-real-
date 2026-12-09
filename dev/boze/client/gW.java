package dev.boze.client;

import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;

public class gW {
   private static final gW a = new gW();
   public LerpingBossEvent b;
   public Component c;

   public static gW a(Object[] var0) {
      LerpingBossEvent var1 = (LerpingBossEvent)var0[0];
      Component var2 = (Component)var0[1];
      a.b = var1;
      a.c = var2;
      return a;
   }
}
