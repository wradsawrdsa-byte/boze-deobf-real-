package dev.boze.client;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class gz_ {
   private static final gz_ a = new gz_();
   public LivingEntity b;
   public Vec3 c;

   public static gz_ a(Object[] var0) {
      LivingEntity var2 = (LivingEntity)var0[0];
      Vec3 var1 = (Vec3)var0[1];
      a.b = var2;
      a.c = var1;
      return a;
   }
}
