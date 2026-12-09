package dev.boze.client;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class t9 {
   public static Vec3 a(Object[] var0) {
      float var1 = (Float)var0[0];
      float var2 = (Float)var0[1];
      float var3 = var1 * (float) (Math.PI / 180.0);
      float var4 = -var2 * (float) (Math.PI / 180.0);
      float var5 = Mth.cos(var4);
      float var6 = Mth.sin(var4);
      float var7 = Mth.cos(var3);
      float var8 = Mth.sin(var3);
      return new Vec3(var6 * var7, -var8, var5 * var7);
   }
}
