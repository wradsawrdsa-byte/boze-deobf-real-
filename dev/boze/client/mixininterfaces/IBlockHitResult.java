package dev.boze.client.mixininterfaces;

import net.minecraft.world.phys.Vec3;

public interface IBlockHitResult {
   void boze$setAttack(Vec3 var1);

   Vec3 boze$getAttack();
}
