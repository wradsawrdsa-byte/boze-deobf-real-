package dev.boze.client.mixininterfaces;

import net.minecraft.world.damagesource.DamageSource;

public interface IOtherClientPlayerEntity {
   default boolean doDamage(DamageSource var1, float var2) {
      return true;
   }

   default boolean returnDamage(DamageSource var1, float var2) {
      return this.doDamage(var1, var2);
   }

   default boolean shouldDamage() {
      return false;
   }

   boolean hasMoved();
}
