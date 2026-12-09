package dev.boze.client;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class gZ {
   private static final gZ a = new gZ();
   private BlockPos b;
   private BlockState c;

   public static gZ a(Object[] var0) {
      BlockPos var1 = (BlockPos)var0[0];
      BlockState var2 = (BlockState)var0[1];
      a.b = var1;
      a.c = var2;
      return a;
   }

   public BlockPos a(Object[] var1) {
      return this.b;
   }

   public BlockState a(Object[] var1) {
      return this.c;
   }
}
