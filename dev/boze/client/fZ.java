package dev.boze.client;

import net.minecraft.client.resources.sounds.SoundInstance;

public class fZ extends Event {
   private static fZ c = new fZ();
   public SoundInstance d;

   public static fZ a(Object[] var0) {
      SoundInstance var1 = (SoundInstance)var0[0];
      c.d = var1;
      c.b(new Object[]{false});
      return c;
   }
}
