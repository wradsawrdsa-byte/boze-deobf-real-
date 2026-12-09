package dev.boze.client;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

public class t_ {
   public static Vector3d a(Object[] var0) {
      Vector3d var2 = (Vector3d)var0[0];
      Vec3 var1 = (Vec3)var0[1];
      var2.x = var1.x;
      var2.y = var1.y;
      var2.z = var1.z;
      return var2;
   }

   public static Vector3d b(Object[] var0) {
      Vector3d var1 = (Vector3d)var0[0];
      Entity var2 = (Entity)var0[1];
      double var3 = (Double)var0[2];
      var1.x = Mth.lerp(var3, var2.xOld, var2.getX());
      var1.y = Mth.lerp(var3, var2.yOld, var2.getY());
      var1.z = Mth.lerp(var3, var2.zOld, var2.getZ());
      return var1;
   }

   public static Vec3 a(Object[] var0) {
      Vec3 var2 = (Vec3)var0[0];
      AABB var1 = (AABB)var0[1];
      return new Vec3(Mth.clamp(var2.x(), var1.minX, var1.maxX), Mth.clamp(var2.y(), var1.minY, var1.maxY), Mth.clamp(var2.z(), var1.minZ, var1.maxZ));
   }
}
