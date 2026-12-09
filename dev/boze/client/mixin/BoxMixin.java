package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IBox;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AABB.class)
public class BoxMixin implements IBox {
   @Shadow
   @Final
   @Mutable
   public double minX;
   @Shadow
   @Final
   @Mutable
   public double minY;
   @Shadow
   @Final
   @Mutable
   public double minZ;
   @Shadow
   @Final
   @Mutable
   public double maxX;
   @Shadow
   @Final
   @Mutable
   public double maxY;
   @Shadow
   @Final
   @Mutable
   public double maxZ;

   @Override
   public void boze$expand(double var1) {
      this.minX -= var1;
      this.minY -= var1;
      this.minZ -= var1;
      this.maxX += var1;
      this.maxY += var1;
      this.maxZ += var1;
   }
}
