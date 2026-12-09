package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IVec3d;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Vec3.class)
public class Vec3dMixin implements IVec3d {
   @Shadow
   @Final
   @Mutable
   public double x;
   @Shadow
   @Final
   @Mutable
   public double y;
   @Shadow
   @Final
   @Mutable
   public double z;

   @Override
   public void set(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }

   @Override
   public void set(Vec3i var1) {
      this.set(var1.getX(), var1.getY(), var1.getZ());
   }

   @Override
   public void set(Vector3d var1) {
      this.set(var1.x, var1.y, var1.z);
   }

   @Override
   public void setY(double var1) {
      this.y = var1;
   }
}
