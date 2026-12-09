package dev.boze.client.mixin;

import dev.boze.client.uI;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ReloadableResourceManager.class)
public class ReloadableResourceManagerImplMixin {
   @Inject(method = "getResource", at = @At("HEAD"), cancellable = true)
   private void onGetResource(Identifier var1, CallbackInfoReturnable var2) {
      if (var1.getNamespace().equals("boze")) {
         uI var10003 = new uI();
         Identifier var3 = var1;
         var2.setReturnValue(Optional.of(new Resource(var10003, () -> Minecraft.class.getClassLoader().getResourceAsStream("assets/boze/" + var3.getPath()))));
      }
   }
}
