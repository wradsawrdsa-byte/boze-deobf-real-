package dev.boze.client.mixin;

import dev.boze.client.rG;
import dev.boze.client.rq_;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LanguageManager.class)
public class LanguageManagerMixin {
   @Inject(method = "onResourceManagerReload", at = @At("TAIL"))
   private void onResourceManagerReload(ResourceManager var1, CallbackInfo var2) {
      rq_.h(new Object[0]);
      rG.h(new Object[0]);
   }
}
