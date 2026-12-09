package dev.boze.client.mixin;

import dev.boze.client.r1;
import dev.boze.client.uZ;
import net.minecraft.client.DeltaTracker.Timer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Timer.class)
public class RenderTickCounterMixin {
   @Shadow
   private float deltaTicks;
   private static final long a = 19540027405264L;

   @Inject(method = "advanceGameTime(J)I", at = @At(value = "FIELD", target = "Lnet/minecraft/client/DeltaTracker$Timer;lastMs:J", opcode = 181))
   private void beginRenderTick$lastTimeMillis(long var1, CallbackInfoReturnable var3) {
      long var4 = a ^ 54455678118640L;
      long var6 = var4 ^ 136401579611448L;
      long var8 = var4 ^ 1761061926102L;

      try {
         if (r1.a(new Object[]{var6})) {
            this.deltaTicks = this.deltaTicks * (float)uZ.a(new Object[]{var8});
            return;
         }
      } catch (MatchException var10) {
         long var10001 = -2476627868728652371L;
         throw a(var10);
      }

      uZ.c(new Object[0]);
   }
}
