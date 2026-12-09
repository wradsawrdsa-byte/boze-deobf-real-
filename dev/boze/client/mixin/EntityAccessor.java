package dev.boze.client.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Entity.class)
public interface EntityAccessor {
   @Accessor
   EntityDimensions getDimensions();

   @Invoker
   boolean callGetSharedFlag(int var1);

   @Invoker
   Vec3 callCollide(Vec3 var1);
}
