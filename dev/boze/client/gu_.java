package dev.boze.client;

import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.Vec3;

public class gu_ {
   private static final gu_ a = new gu_();
   public Boat b;
   public Vec3 c;

   public static gu_ a(Object[] var0) {
      Boat var1 = (Boat)var0[0];
      Vec3 var2 = (Vec3)var0[1];
      a.b = var1;
      a.c = var2;
      return a;
   }
}
