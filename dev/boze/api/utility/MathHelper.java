package dev.boze.api.utility;

import dev.boze.api.internal.Instances;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class MathHelper {
   public static final float[] EMPTY_ROTATION = new float[]{0.0F, 0.0F};
   private static final long a = 52607082358102L;

   public static float[] calculateRotation(Vec3 var0) {
      return Instances.getMath().calculateRotation(Minecraft.getInstance().player.getEyePosition(), var0);
   }

   public static float[] calculateRotation(Vec3 var0, Vec3 var1) {
      return Instances.getMath().calculateRotation(var0, var1);
   }

   public static float[] calculateRotation(Vec3 var0, boolean var1) {
      long var2 = a ^ 14092872570875L;

      try {
         if (var1) {
            return Instances.getMath().calculateRotation(Minecraft.getInstance().player.getEyePosition(), var0);
         }
      } catch (MatchException var4) {
         long var10001 = 3917499457788206393L;
         throw a(var4);
      }

      return EMPTY_ROTATION;
   }

   public static float[] calculateRotation(Vec3 var0, Vec3 var1, boolean var2) {
      long var3 = a ^ 66611949014066L;

      try {
         if (var2) {
            return Instances.getMath().calculateRotation(var0, var1);
         }
      } catch (MatchException var5) {
         long var10001 = -1327170714592704784L;
         throw a(var5);
      }

      return EMPTY_ROTATION;
   }

   public static Vec3 getRotationVector(float var0, float var1) {
      return Instances.getMath().getRotationVector(var0, var1);
   }

   public static float normalizeAngle(float var0) {
      return Instances.getMath().normalizeAngle(var0);
   }

   public static Vec3 yawToVector(float var0, double var1) {
      return Instances.getMath().yawToVector(var0, var1);
   }

   public static Vec3 getDirectionalSpeed(double var0) {
      return Instances.getMath().getDirectionalSpeed(var0);
   }

   public static double lerp(double var0, double var2, double var4) {
      return Instances.getMath().lerp(var0, var2, var4);
   }

   public static float lerp(float var0, float var1, float var2) {
      return Instances.getMath().lerp(var0, var1, var2);
   }

   public static Vec3 lerp(double var0, Vec3 var2, Vec3 var3) {
      return Instances.getMath().lerp(var0, var2, var3);
   }

   public static double bringCloser(double var0, double var2, double var4) {
      return Instances.getMath().bringCloser(var0, var2, var4);
   }

   public static double clamp(double var0, double var2, double var4) {
      return Instances.getMath().clamp(var0, var2, var4);
   }

   public static int clamp(int var0, int var1, int var2) {
      return Instances.getMath().clamp(var0, var1, var2);
   }

   public static Vec3 clampToBox(Vec3 var0, AABB var1) {
      return Instances.getMath().clampToBox(var0, var1);
   }

   public static Vec3 closestPointToBox(Vec3 var0, AABB var1) {
      return Instances.getMath().closestPointToBox(var0, var1);
   }

   public static Vec3 normalize(Vec3 var0) {
      return Instances.getMath().normalize(var0);
   }

   public static double dotProduct(Vec3 var0, Vec3 var1) {
      return Instances.getMath().dotProduct(var0, var1);
   }

   public static Vec3 crossProduct(Vec3 var0, Vec3 var1) {
      return Instances.getMath().crossProduct(var0, var1);
   }

   public static double distance(Vec3 var0, Vec3 var1) {
      return Instances.getMath().distance(var0, var1);
   }

   public static double degreesToRadians(double var0) {
      return Instances.getMath().degreesToRadians(var0);
   }

   public static double radiansToDegrees(double var0) {
      return Instances.getMath().radiansToDegrees(var0);
   }

   public static double angleDifference(double var0, double var2) {
      return Instances.getMath().angleDifference(var0, var2);
   }

   public static Vec3 findClosestPointOnBox(AABB var0, Vec3 var1) {
      return Instances.getMath().findClosestPointOnBox(var0, var1);
   }

   public static Vec3 getBestAimPoint(AABB var0) {
      return Instances.getMath().getBestAimPoint(var0);
   }

   public static boolean isPointInBox(Vec3 var0, AABB var1) {
      return Instances.getMath().isPointInBox(var0, var1);
   }

   public static double fastSin(double var0) {
      return Instances.getMath().fastSin(var0);
   }

   public static double fastCos(double var0) {
      return Instances.getMath().fastCos(var0);
   }
}
