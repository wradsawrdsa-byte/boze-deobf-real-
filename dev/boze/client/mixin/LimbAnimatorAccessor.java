package dev.boze.client.mixin;

import net.minecraft.world.entity.WalkAnimationState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(WalkAnimationState.class)
public interface LimbAnimatorAccessor {
   @Accessor
   void setSpeedOld(float var1);

   @Accessor
   void setSpeed(float var1);

   @Accessor
   void setPosition(float var1);
}
