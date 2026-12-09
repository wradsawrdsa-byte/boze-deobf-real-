package dev.boze.client;

import java.util.List;
import net.minecraft.core.BlockPos;

public class wg {
   private final BlockPos b8;
   private final List b9;
   private final double b_;

   public wg(BlockPos start, List blocks, double duration) {
      start = start.immutable();
      blocks = blocks.stream().map(BlockPos::immutable).toList();
      this.b8 = start;
      this.b9 = blocks;
      this.b_ = duration;
   }
}
