package dev.boze.client.mixin;

import dev.boze.client.nF;
import dev.boze.client.qy_;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AvatarRenderer.class)
public class PlayerEntityRendererMixin {
   @Inject(method = "shouldRenderLayers", at = @At("HEAD"), cancellable = true)
   private void shouldRenderFeatures$HEAD(AvatarRenderState var1, CallbackInfoReturnable var2) {
      if (qy_.b || nF.y) {
         var2.setReturnValue(false);
      }
   }
}
