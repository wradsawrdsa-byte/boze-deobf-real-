package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.ob_;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractSignRenderer.class)
public class AbstractSignBlockEntityRendererMixin {
   private static final long a = 10477304712187L;

   @Inject(method = "submitSignText", at = @At("HEAD"), cancellable = true)
   public void onRenderText(SignRenderState var1, PoseStack var2, SubmitNodeCollector var3, SignText var4, CallbackInfo var5) {
      long var6 = a ^ 126826848704685L;
      long var8 = var6 ^ 399509483759L;

      try {
         Object[] var10002 = new Object[]{var8};
         long var11 = 6199984118721998343L;
         if (ob_.D(var10002)) {
            var5.cancel();
         }
      } catch (MatchException var10) {
         long var10001 = 6291633819545646726L;
         throw a(var10);
      }
   }
}
