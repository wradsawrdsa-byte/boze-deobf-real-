package dev.boze.client.mixin;

import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
   @Invoker("jumpInLiquid")
   void swimUpwards(TagKey var1);

   @Accessor("noJumpDelay")
   int getJumpCooldown();

   @Accessor("noJumpDelay")
   void setJumpCooldown(int var1);

   @Accessor("attackStrengthTicker")
   int getTicksSinceLastAttack();
}
