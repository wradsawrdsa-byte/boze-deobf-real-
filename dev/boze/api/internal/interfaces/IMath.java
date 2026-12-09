package dev.boze.api.internal.interfaces;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface IMath {
   float[] calculateRotation(Vec3 var1, Vec3 var2);

   Vec3 getRotationVector(float var1, float var2);

   float normalizeAngle(float var1);

   Vec3 yawToVector(float var1, double var2);

   Vec3 getDirectionalSpeed(double var1);

   double lerp(double var1, double var3, double var5);

   float lerp(float var1, float var2, float var3);

   Vec3 lerp(double var1, Vec3 var3, Vec3 var4);

   double bringCloser(double var1, double var3, double var5);

   double clamp(double var1, double var3, double var5);

   int clamp(int var1, int var2, int var3);

   Vec3 clampToBox(Vec3 var1, AABB var2);

   Vec3 closestPointToBox(Vec3 var1, AABB var2);

   Vec3 normalize(Vec3 var1);

   double dotProduct(Vec3 var1, Vec3 var2);

   Vec3 crossProduct(Vec3 var1, Vec3 var2);

   double distance(Vec3 var1, Vec3 var2);

   double degreesToRadians(double var1);

   double radiansToDegrees(double var1);

   double angleDifference(double var1, double var3);

   Vec3 findClosestPointOnBox(AABB var1, Vec3 var2);

   Vec3 getBestAimPoint(AABB var1);

   boolean isPointInBox(Vec3 var1, AABB var2);

   double fastSin(double var1);

   double fastCos(double var1);
}
