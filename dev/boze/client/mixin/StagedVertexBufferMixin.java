package dev.boze.client.mixin;

import dev.boze.client.qy_;
import dev.boze.client.qz_;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StagedVertexBuffer.class)
public class StagedVertexBufferMixin {
   @Inject(method = "getVertexBuilder", at = @At("RETURN"), cancellable = true)
   private void getVertexBuilder$captureCuboid(Draw var1, CallbackInfoReturnable var2) {
      if (qy_.b) {
         var2.setReturnValue(qz_.a);
      }
   }
}
