package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.b__;
import dev.boze.client.gI;
import dev.boze.client.gY;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public abstract class AbstractBlockMixin {
   @Shadow
   @Final
   public float friction;

   @Inject(method = "getShadeBrightness", at = @At("HEAD"), cancellable = true)
   private void onGetAmbientOcclusionLightLevel(BlockState var1, BlockGetter var2, BlockPos var3, CallbackInfoReturnable var4) {
      gY var5 = Boze.d.post(gY.a(new Object[0]));
      if (var5.b != -1.0F) {
         var4.setReturnValue(var5.b);
      }
   }

   @Inject(method = "getCollisionShape", at = @At("HEAD"), cancellable = true)
   private void onGetCollisionShape(BlockState var1, BlockGetter var2, BlockPos var3, CollisionContext var4, CallbackInfoReturnable var5) {
      if (!var1.getFluidState().isEmpty()) {
         gI var6 = Boze.d.post(gI.a(new Object[]{var1.getFluidState().createLegacyBlock(), var3, b__.FLUID}));
         if (var6.d != null) {
            var5.setReturnValue(var6.d);
         }
      } else {
         gI var7 = Boze.d.post(gI.a(new Object[]{var1, var3, b__.BLOCK}));
         if (var7.d != null) {
            var5.setReturnValue(var7.d);
         }
      }
   }
}
