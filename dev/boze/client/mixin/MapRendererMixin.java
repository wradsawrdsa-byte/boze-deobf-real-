package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.ob_;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.MapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MapRenderer.class)
public class MapRendererMixin {
   private static final long a = 58958926810577L;

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   public void draw(MapRenderState var1, PoseStack var2, SubmitNodeCollector var3, boolean var4, int var5, CallbackInfo var6) {
      long var7 = a ^ 28580545470154L;
      long var9 = var7 ^ 129357216156392L;

      try {
         Object[] var10002 = new Object[]{var9};
         long var12 = 1580788946224851723L;
         if (ob_.O(var10002)) {
            var6.cancel();
         }
      } catch (MatchException var11) {
         long var10001 = 1460381872479924022L;
         throw a(var11);
      }
   }
}
