package dev.boze.client;

import net.minecraft.core.BlockPos;

public class wj {
   private final boolean ce;
   private final BlockPos cf;
   private final double cg;
   private final BlockPos ch;
   private final double ci;

   public wj(boolean safe, BlockPos support, double topY, BlockPos feet, double distance) {
      this.ce = safe;
      this.cf = support;
      this.cg = topY;
      this.ch = feet;
      this.ci = distance;
   }
}
