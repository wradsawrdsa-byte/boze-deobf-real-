package dev.boze.client.mixin;

import dev.boze.client.ob_;
import net.minecraft.client.renderer.WorldBorderRenderer;
import net.minecraft.client.renderer.state.level.WorldBorderRenderState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldBorderRenderer.class)
public class WorldBorderRenderingMixin {
   private static final long a = 3607307896543L;

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void render$HEAD(WorldBorderRenderState var1, Vec3 var2, double var3, double var5, CallbackInfo var7) {
      long var8 = a ^ 38073970972361L;
      long var10 = var8 ^ 55543251406651L;

      try {
         Object[] var10002 = new Object[]{var10};
         long var13 = -7637241310667401618L;
         if (ob_.C(var10002)) {
            var7.cancel();
         }
      } catch (MatchException var12) {
         long var10001 = -7553852406747172260L;
         throw a(var12);
      }
   }
}
