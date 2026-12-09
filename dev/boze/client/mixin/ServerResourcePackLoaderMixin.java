package dev.boze.client.mixin;

import dev.boze.client.mt_;
import net.minecraft.client.resources.server.DownloadedPackSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DownloadedPackSource.class)
public abstract class ServerResourcePackLoaderMixin {
   @Inject(method = "onReloadSuccess", at = @At("TAIL"))
   private void removeInactivePacksTail(CallbackInfo var1) {
      mt_.x.B = false;
   }
}
