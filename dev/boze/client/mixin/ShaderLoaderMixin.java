package dev.boze.client.mixin;

import dev.boze.client.p6;
import net.minecraft.client.renderer.ShaderManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ShaderManager.class)
public abstract class ShaderLoaderMixin {
   private static final long a = 81808606423977L;

   @Inject(
      method = "apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
      at = @At("TAIL")
   )
   private void apply$TAIL(CallbackInfo var1) {
      long var2 = a ^ 97119921161204L;
      long var4 = var2 ^ 97904240403412L;
      p6.a(new Object[]{var4});
   }
}
