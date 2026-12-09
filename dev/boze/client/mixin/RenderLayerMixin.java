package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import dev.boze.client.q3;
import dev.boze.client.q7;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PreparedRenderType.class)
public class RenderLayerMixin {
   @WrapOperation(
      method = "drawFromBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;III)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/OutputTarget;getRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;")
   )
   private RenderTarget draw$get(OutputTarget var1, Operation var2) {
      if (q7.d) {
         return q7.c;
      } else if (q7.f) {
         return q3.a(new Object[0]) ? q3.a(new Object[0]) : q7.e;
      } else {
         return (RenderTarget)var2.call(var1);
      }
   }
}
