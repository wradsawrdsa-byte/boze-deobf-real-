package dev.boze.client.mixin;

import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractArrow.class)
public interface PersistentProjectileEntityAccessor {
   @Accessor("inGroundTime")
   int getInGroundTime();
}
