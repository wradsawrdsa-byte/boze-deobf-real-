package dev.boze.api.utility;

import dev.boze.api.internal.Instances;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class WorldHelper {
   public static boolean isHole(BlockPos var0) {
      return Instances.getWorld().isHole(var0, false);
   }

   public static boolean isHole(BlockPos var0, boolean var1) {
      return Instances.getWorld().isHole(var0, var1);
   }

   public static boolean isSafeHole(BlockPos var0) {
      return Instances.getWorld().isSafeHole(var0, false);
   }

   public static boolean isSafeHole(BlockPos var0, boolean var1) {
      return Instances.getWorld().isSafeHole(var0, var1);
   }

   public static boolean isUnsafeHole(BlockPos var0) {
      return Instances.getWorld().isUnsafeHole(var0, false);
   }

   public static boolean isUnsafeHole(BlockPos var0, boolean var1) {
      return Instances.getWorld().isUnsafeHole(var0, var1);
   }

   public static BlockPos findDoubleHole(BlockPos var0) {
      return Instances.getWorld().findDoubleHole(var0);
   }

   public static BlockPos findSafeDoubleHole(BlockPos var0) {
      return Instances.getWorld().findSafeDoubleHole(var0);
   }

   public static BlockPos findUnsafeDoubleHole(BlockPos var0) {
      return Instances.getWorld().findUnsafeDoubleHole(var0);
   }

   public static boolean isAir(BlockPos var0) {
      return Instances.getWorld().isAir(var0);
   }

   public static boolean isClear(BlockPos var0, int var1) {
      return Instances.getWorld().isClear(var0, var1);
   }

   public static boolean isReplaceable(BlockPos var0) {
      return Instances.getWorld().isReplaceable(var0);
   }

   public static boolean blocksMovement(BlockPos var0) {
      return Instances.getWorld().blocksMovement(var0);
   }

   public static boolean isSolidBlock(BlockPos var0) {
      return Instances.getWorld().isSolidBlock(var0);
   }

   public static BlockState getBlockState(BlockPos var0) {
      return Instances.getWorld().getBlockState(var0);
   }

   public static Block getBlock(BlockPos var0) {
      return Instances.getWorld().getBlock(var0);
   }

   public static double getBlastResistance(BlockPos var0) {
      return Instances.getWorld().getBlastResistance(var0);
   }

   public static boolean isUnbreakable(BlockPos var0) {
      return Instances.getWorld().isUnbreakable(var0);
   }

   public static boolean canBreak(BlockPos var0) {
      return Instances.getWorld().canBreak(var0);
   }

   public static boolean canPlaceAt(BlockPos var0) {
      return Instances.getWorld().canPlaceAt(var0);
   }

   public static boolean isValidPlacement(BlockPos var0, Block var1) {
      return Instances.getWorld().isValidPlacement(var0, var1);
   }

   public static boolean isInWorldBounds(BlockPos var0) {
      return Instances.getWorld().isInWorldBounds(var0);
   }

   public static boolean isRegionLoaded(BlockPos var0) {
      return Instances.getWorld().isRegionLoaded(var0);
   }

   public static int getRenderDistance() {
      return Instances.getWorld().getRenderDistance();
   }

   public static boolean isInRenderDistance(BlockPos var0) {
      return Instances.getWorld().isInRenderDistance(var0);
   }

   public static boolean canMine(BlockPos var0) {
      return Instances.getWorld().canMine(var0);
   }

   public static float getHardness(BlockPos var0) {
      return Instances.getWorld().getHardness(var0);
   }

   public static boolean isBeingMined(BlockPos var0) {
      return Instances.getWorld().isBeingMined(var0, false);
   }

   public static boolean isBeingMined(BlockPos var0, boolean var1) {
      return Instances.getWorld().isBeingMined(var0, var1);
   }

   public static boolean hasBlockEntity(BlockPos var0) {
      return Instances.getWorld().hasBlockEntity(var0);
   }

   public static BlockEntity getBlockEntity(BlockPos var0) {
      return Instances.getWorld().getBlockEntity(var0);
   }

   public static Iterable getBlockEntities() {
      return Instances.getWorld().getBlockEntities();
   }

   public static BlockHitResult raycast(Vec3 var0, Vec3 var1) {
      return Instances.getRayCasting().raycast(var0, var1);
   }

   public static Vec3 findVisiblePointOnBlock(BlockPos var0, Vec3 var1) {
      return Instances.getWorld().findVisiblePointOnBlock(var0, var1);
   }
}
