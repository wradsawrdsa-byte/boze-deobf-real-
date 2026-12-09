package dev.boze.client;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class s8 implements MinecraftAccess {
   public static Vec3 a(Object[] var0) {
      return b(new Object[]{l.player});
   }

   public static Vec3 b(Object[] var0) {
      Entity var1 = (Entity)var0[0];
      return new Vec3(var1.getX(), var1.getEyeY(), var1.getZ());
   }
}
