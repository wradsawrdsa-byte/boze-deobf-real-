package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IBlockHitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BlockHitResult.class)
public class BlockHitResultMixin implements IBlockHitResult {
   @Unique
   private Vec3 crystal = null;

   @Override
   public void boze$setAttack(Vec3 var1) {
      this.crystal = var1;
   }

   @Override
   public Vec3 boze$getAttack() {
      return this.crystal;
   }
}
