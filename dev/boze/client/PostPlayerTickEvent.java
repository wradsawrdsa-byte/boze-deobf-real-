package dev.boze.client;

import net.minecraft.client.player.LocalPlayer;

public class PostPlayerTickEvent extends PlayerEvent {
   private static final PostPlayerTickEvent c = new PostPlayerTickEvent();

   public static PostPlayerTickEvent a(Object[] var0) {
      LocalPlayer var1 = (LocalPlayer)var0[0];
      c.a = var1;
      return c;
   }
}
