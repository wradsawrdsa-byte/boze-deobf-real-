package dev.boze.client;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class gI {
   private static final gI a = new gI();
   public BlockState b;
   public BlockPos c;
   public VoxelShape d;
   public b__ e;

   public static gI a(Object[] var0) {
      BlockState var3 = (BlockState)var0[0];
      BlockPos var1 = (BlockPos)var0[1];
      b__ var2 = (b__)var0[2];
      a.b = var3;
      a.c = var1;
      a.d = null;
      a.e = var2;
      return a;
   }
}
