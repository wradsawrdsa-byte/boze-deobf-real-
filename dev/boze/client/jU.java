package dev.boze.client;

import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.Vec3;

public class jU {
   public static final Vec3[] a = new Vec3[]{new Vec3(0.0, -0.45, -0.45), new Vec3(0.0, -0.45, 0.45), new Vec3(0.0, 0.45, -0.45), new Vec3(0.0, 0.45, 0.45)};
   public static final Vec3[] b = new Vec3[]{new Vec3(-0.45, 0.0, -0.45), new Vec3(-0.45, 0.0, 0.45), new Vec3(0.45, 0.0, -0.45), new Vec3(0.45, 0.0, 0.45)};
   public static final Vec3[] c = new Vec3[]{new Vec3(-0.45, -0.45, 0.0), new Vec3(-0.45, 0.45, 0.0), new Vec3(0.45, -0.45, 0.0), new Vec3(0.45, 0.45, 0.0)};
   private static final long d = 113339097397326L;

   public static Vec3[] a(Object[] var0) {
      long var1 = (Long)var0[0];
      Axis var3 = (Axis)var0[1];
      var1 = d ^ var1;

      try {
         switch (jV.a[var3.ordinal()]) {
            case 1:
               return a;
            case 2:
               return b;
            case 3:
               return c;
         }
      } catch (MatchException var4) {
         throw var4;
      }

      return null;
   }
}
