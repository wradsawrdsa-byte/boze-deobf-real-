package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.boze.client.mixininterfaces.IRaycastContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClipContext.class)
public class RaycastContextMixin implements IRaycastContext {
   @Shadow
   @Final
   @Mutable
   private Vec3 from;
   @Shadow
   @Final
   @Mutable
   private Vec3 to;
   @Shadow
   @Final
   @Mutable
   private Block block;
   @Shadow
   @Final
   @Mutable
   private Fluid fluid;
   @Mutable
   @Shadow
   @Final
   private CollisionContext collisionContext;

   @Override
   public void boze$set(Vec3 var1, Vec3 var2, Block var3, Fluid var4, Entity var5) {
      this.from = var1;
      this.to = var2;
      this.block = var3;
      this.fluid = var4;
      this.collisionContext = CollisionContext.of(var5);
   }

   @ModifyReturnValue(method = "getBlockShape", at = @At("RETURN"))
   private VoxelShape boze$nonNullBlockShape(VoxelShape var1) {
      return var1 == null ? Shapes.empty() : var1;
   }
}
