package dev.boze.client.mixin;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientLevel.class)
public interface WorldRendererAccessor {
   @Accessor("destroyingBlocks")
   Int2ObjectMap getBlockBreakingInfos();
}
