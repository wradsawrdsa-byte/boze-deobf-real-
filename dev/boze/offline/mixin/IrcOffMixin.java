package dev.boze.offline.mixin;

import dev.boze.client.tG;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(tG.class)
public class IrcOffMixin {
   @Inject(method = "d()V", at = @At("HEAD"), cancellable = true)
   private void boze$noIrc(CallbackInfo var1) {
      var1.cancel();
   }
}
