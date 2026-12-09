package dev.boze.client;

import net.minecraft.core.BlockPos;

public class uB {
   public final int[] a = new int[3];
   private long b;

   public void a(Object[] var1) {
      BlockPos var2 = (BlockPos)var1[0];
      long var3 = (Long)var1[1];
      this.a[0] = var2.getX();
      this.a[1] = var2.getY();
      this.a[2] = var2.getZ();
      this.b = var3;
   }

   public long a(Object[] var1) {
      return this.b;
   }
}
