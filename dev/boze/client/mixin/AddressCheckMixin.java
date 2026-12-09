package dev.boze.client.mixin;

import dev.boze.client.ua_;
import net.minecraft.client.multiplayer.resolver.AddressCheck;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AddressCheck.class)
public interface AddressCheckMixin {
   @Inject(method = "createFromService", at = @At("HEAD"), cancellable = true)
   private static void onCreateFromService(CallbackInfoReturnable var0) {
      var0.setReturnValue(ua_.a);
   }
}
