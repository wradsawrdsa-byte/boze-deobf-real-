package dev.boze.client.mixin;

import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.client.multiplayer.ClientChunkCache.Storage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Storage.class)
public interface ClientChunkMapAccessor {
   @Accessor("chunks")
   AtomicReferenceArray getChunks();
}
