package dev.boze.client;

import net.minecraft.client.player.LocalPlayer;

public class PrePlayerTickEvent extends PlayerEvent {
   private static final PrePlayerTickEvent c = new PrePlayerTickEvent();

   public static PrePlayerTickEvent a(Object[] var0) {
      LocalPlayer var1 = (LocalPlayer)var0[0];
      c.a = var1;
      return c;
   }
}
