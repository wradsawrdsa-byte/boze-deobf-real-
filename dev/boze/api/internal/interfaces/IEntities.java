package dev.boze.api.internal.interfaces;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public interface IEntities {
   boolean isWithinRange(Entity var1, double var2);

   double getDistance(Entity var1, Entity var2);

   Vec3 getEyePos(Entity var1);

   boolean canSee(Entity var1, Entity var2);

   Vec3 getInterpolatedPos(Entity var1, float var2);

   float getHealth(Entity var1);

   float getMaxHealth(Entity var1);

   int getArmorDurability(Entity var1);

   boolean hasTotem(Entity var1);

   int getPing(Player var1);

   boolean isHostile(Entity var1);

   boolean isPassive(Entity var1);

   boolean isFriend(Entity var1);

   boolean isTarget(Entity var1);

   boolean isInHole(Entity var1, boolean var2);

   boolean isBurrowed(Entity var1);

   boolean isAlive(Entity var1);

   boolean isInvisible(Entity var1);

   boolean isMoving(Entity var1);

   GameType getGameMode(Player var1);
}
