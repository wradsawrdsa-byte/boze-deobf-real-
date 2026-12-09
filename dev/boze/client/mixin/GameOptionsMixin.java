package dev.boze.client.mixin;

import dev.boze.client.nJ;
import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Options.class)
public class GameOptionsMixin {
   private static final long a = 132547529832071L;

   @Inject(method = "setCameraType", at = @At("HEAD"), cancellable = true)
   private void setPerspective(CameraType var1, CallbackInfo var2) {
      long var3 = a ^ 133239140794592L;

      try {
         nJ var10000 = nJ.x;
         Object[] var6 = new Object[0];
         long var10002 = 3528821573457418597L;
         if (var10000.m(var6)) {
            var2.cancel();
         }
      } catch (MatchException var5) {
         long var10001 = 3720712895497035451L;
         throw a(var5);
      }
   }
}
