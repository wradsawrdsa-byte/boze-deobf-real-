package dev.boze.client.mixin;

import dev.boze.client.nK;
import net.minecraft.util.LightCoordsUtil.BrightnessGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BrightnessGetter.class)
public interface BrightnessGetterMixin {
   @ModifyVariable(method = "lambda$static$0", at = @At("STORE"), ordinal = 0)
   private static int getLightmapCoordinatesModifySkyLight(int var0) {
      return Math.max(nK.C, var0);
   }

   @ModifyVariable(method = "lambda$static$0", at = @At("STORE"), ordinal = 1)
   private static int getLightmapCoordinatesModifyBlockLight(int var0) {
      return Math.max(nK.C, var0);
   }
}
