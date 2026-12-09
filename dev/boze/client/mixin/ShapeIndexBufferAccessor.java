package dev.boze.client.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AutoStorageIndexBuffer.class)
public interface ShapeIndexBufferAccessor {
   @Accessor("buffer")
   GpuBuffer getBuffer();
}
