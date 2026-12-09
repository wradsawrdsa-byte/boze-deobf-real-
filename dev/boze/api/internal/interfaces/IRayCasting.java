package dev.boze.api.internal.interfaces;

import dev.boze.api.utility.interaction.InteractionMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public interface IRayCasting {
   BlockHitResult cast(BlockPos var1, InteractionMode var2, double var3, double var5, boolean var7, boolean var8);

   BlockHitResult raycast(Vec3 var1, Vec3 var2);
}
