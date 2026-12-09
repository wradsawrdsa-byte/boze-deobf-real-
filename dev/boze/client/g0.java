package dev.boze.client;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class g0 {
   private static final g0 a = new g0();
   private BlockPos b;
   private BlockState c;

   public static g0 a(Object[] var0) {
      BlockPos var2 = (BlockPos)var0[0];
      BlockState var1 = (BlockState)var0[1];
      a.b = var2;
      a.c = var1;
      return a;
   }

   public BlockPos a(Object[] var1) {
      return this.b;
   }

   public BlockState a(Object[] var1) {
      return this.c;
   }
}
