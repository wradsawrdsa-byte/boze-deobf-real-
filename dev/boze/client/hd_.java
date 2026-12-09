package dev.boze.client;

import net.minecraft.world.phys.Vec3;

public class hd_ {
   public static hc_ a(Object[] var0) {
      Vec3 var1 = (Vec3)var0[0];
      Vec3 var2 = (Vec3)var0[1];
      Vec3 var3 = var2.subtract(var1);
      return b(new Object[]{var3});
   }

   public static hc_ b(Object[] var0) {
      Vec3 var1 = (Vec3)var0[0];
      Object[] var10003 = new Object[]{null, var1.z()};
      var10003[0] = var1.x();
      float var2 = a(var10003);
      var10003 = new Object[]{null, var1.horizontalDistance()};
      var10003[0] = var1.y();
      float var3 = b(var10003);
      return new hc_(var2, var3);
   }

   public static float a(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      return (float)Math.toDegrees(Math.atan2(var3, var1)) - 90.0F;
   }

   private static float b(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      return (float)(-Math.toDegrees(Math.atan2(var1, var3)));
   }
}
