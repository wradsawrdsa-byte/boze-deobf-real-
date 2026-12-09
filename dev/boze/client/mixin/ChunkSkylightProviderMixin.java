package dev.boze.client.mixin;

import dev.boze.client.ob_;
import net.minecraft.world.level.lighting.SkyLightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyLightEngine.class)
public class ChunkSkylightProviderMixin {
   private static final long a = 14643609007017L;

   @Inject(at = @At("HEAD"), method = "propagateIncrease", cancellable = true)
   private void recalculateLevel(long var1, long var3, int var5, CallbackInfo var6) {
      long var7 = a ^ 32340182181123L;
      long var9 = var7 ^ 104331594471888L;

      try {
         Object[] var10002 = new Object[]{var9};
         long var12 = -3336128682470998804L;
         if (ob_.a(var10002)) {
            var6.cancel();
         }
      } catch (MatchException var11) {
         long var10001 = -3329964494101383341L;
         throw a(var11);
      }
   }
}
