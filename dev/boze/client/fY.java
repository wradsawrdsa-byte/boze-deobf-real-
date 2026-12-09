package dev.boze.client;

import net.minecraft.client.gui.screens.Screen;

public class fY extends Event {
   private static fY c = new fY();
   public Screen d;

   public static fY a(Object[] var0) {
      Screen var1 = (Screen)var0[0];
      c.d = var1;
      c.b(new Object[]{false});
      return c;
   }
}
