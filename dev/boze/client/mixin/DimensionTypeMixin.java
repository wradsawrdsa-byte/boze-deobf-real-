package dev.boze.client.mixin;

import dev.boze.client.nK;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DimensionType.class)
public class DimensionTypeMixin {
   @Shadow
   @Final
   private float ambientLight;
   private static final long a = 125745201064196L;

   @Inject(method = "ambientLight", at = @At("HEAD"), cancellable = true)
   private void ambientLight(CallbackInfoReturnable var1) {
      long var2 = a ^ 78566626323089L;

      try {
         nK var10000 = nK.x;
         Object[] var5 = new Object[0];
         long var10002 = -4248354545564062569L;
         if (var10000.m(var5)) {
            var1.setReturnValue(Math.max(this.ambientLight, nK.x.A.a(new Object[0])));
         }
      } catch (MatchException var4) {
         long var10001 = -4266595172776596709L;
         throw a(var4);
      }
   }
}
