package dev.boze.api.internal.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public interface IWorld {
   boolean isHole(BlockPos var1, boolean var2);

   boolean isSafeHole(BlockPos var1, boolean var2);

   boolean isUnsafeHole(BlockPos var1, boolean var2);

   BlockPos findDoubleHole(BlockPos var1);

   BlockPos findSafeDoubleHole(BlockPos var1);

   BlockPos findUnsafeDoubleHole(BlockPos var1);

   boolean isAir(BlockPos var1);

   boolean isClear(BlockPos var1, int var2);

   boolean isReplaceable(BlockPos var1);

   boolean blocksMovement(BlockPos var1);

   boolean isSolidBlock(BlockPos var1);

   BlockState getBlockState(BlockPos var1);

   Block getBlock(BlockPos var1);

   double getBlastResistance(BlockPos var1);

   boolean isUnbreakable(BlockPos var1);

   boolean canBreak(BlockPos var1);

   boolean canPlaceAt(BlockPos var1);

   boolean isValidPlacement(BlockPos var1, Block var2);

   boolean isInWorldBounds(BlockPos var1);

   boolean isRegionLoaded(BlockPos var1);

   int getRenderDistance();

   boolean isInRenderDistance(BlockPos var1);

   boolean canMine(BlockPos var1);

   float getHardness(BlockPos var1);

   boolean isBeingMined(BlockPos var1, boolean var2);

   boolean hasBlockEntity(BlockPos var1);

   BlockEntity getBlockEntity(BlockPos var1);

   Iterable getBlockEntities();

   Vec3 findVisiblePointOnBlock(BlockPos var1, Vec3 var2);
}
