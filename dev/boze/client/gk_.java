package dev.boze.client;

import net.minecraft.core.particles.ParticleOptions;

public class gk_ extends gj_ {
   private static final gk_ c = new gk_();
   public ParticleOptions d;

   public static gk_ a(Object[] var0) {
      ParticleOptions var1 = (ParticleOptions)var0[0];
      c.d = var1;
      c.b(new Object[]{false});
      return c;
   }
}
