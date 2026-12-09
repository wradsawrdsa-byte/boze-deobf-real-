package dev.boze.client.mixin;

import dev.boze.client.ob_;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {
   private static final long a = 69566885646789L;

   @Inject(method = "calculateDarknessScale", at = @At("HEAD"), cancellable = true)
   private void getDarkness$HEAD(LivingEntity var1, float var2, float var3, CallbackInfoReturnable var4) {
      long var5 = a ^ 26578300792691L;
      long var7 = var5 ^ 91827819729991L;

      try {
         Object[] var10002 = new Object[]{var7};
         long var10 = -5186538946466597895L;
         if (ob_.G(var10002)) {
            var4.setReturnValue(0.0F);
         }
      } catch (MatchException var9) {
         long var10001 = -5173599894533051344L;
         throw a(var9);
      }
   }
}
