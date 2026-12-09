package dev.boze.client;

import net.minecraft.world.level.material.FluidState;

public class f9 extends Event {
   private static final f9 c = new f9();
   public FluidState d;

   public static f9 a(Object[] var0) {
      FluidState var1 = (FluidState)var0[0];
      c.d = var1;
      c.b(new Object[]{false});
      return c;
   }
}
