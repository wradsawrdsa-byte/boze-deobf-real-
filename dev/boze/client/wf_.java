package dev.boze.client;

import java.util.List;
import net.minecraft.core.BlockPos;

public class wf_ {
   private final List b3;
   private final List b4;
   private final List b5;
   private final boolean b6;
   private final boolean b7;

   public wf_(List bedParts, List defenders, List candidates, boolean exposed, boolean exceededDefenderLimit) {
      bedParts = bedParts.stream().map(BlockPos::immutable).toList();
      defenders = defenders.stream().map(BlockPos::immutable).toList();
      candidates = List.copyOf(candidates);
      this.b3 = bedParts;
      this.b4 = defenders;
      this.b5 = candidates;
      this.b6 = exposed;
      this.b7 = exceededDefenderLimit;
   }
}
