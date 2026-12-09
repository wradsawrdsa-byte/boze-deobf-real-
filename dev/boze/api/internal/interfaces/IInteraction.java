package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.interaction.InteractionMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public interface IInteraction {
   boolean place(InteractionMode var1, BlockHitResult var2, InteractionHand var3);

   boolean isEmpty(BlockPos var1);

   boolean canBreak(BlockPos var1);

   BlockHitResult breakCast(BlockPos var1, double var2, boolean var4);

   boolean breakBlock(BlockPos var1, double var2, boolean var4);
}
