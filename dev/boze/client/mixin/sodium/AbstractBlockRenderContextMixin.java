package dev.boze.client.mixin.sodium;

import dev.boze.client.n_;
import net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AbstractBlockRenderContext.class, remap = false)
public class AbstractBlockRenderContextMixin {
   @Shadow
   public BlockAndTintGetter level;
   @Shadow
   public BlockState state;
   @Shadow
   public BlockPos pos;
   private static final long a = 59706133179222L;

   @Inject(method = "shouldDrawSide", at = @At("RETURN"), cancellable = true)
   private void boze$xrayShouldDrawSide(Direction var1, CallbackInfoReturnable var2) {
      long var3 = a ^ 40286604688497L;
      long var5 = var3 ^ 29008859281499L;
      n_ var10000 = n_.x;
      Object[] var10001 = new Object[0];
      long var10002 = 1277042949107300389L;
      if (var10000.m(var10001)) {
         BlockState var7 = this.level.getBlockState(this.pos.relative(var1));
         n_ var8 = n_.x;
         BlockState var9 = this.state;
         Object[] var10008 = new Object[]{null, null, null, null, var2.getReturnValueZ()};
         var10008[3] = var5;
         var10008[2] = var1;
         var10008[1] = var7;
         var10008[0] = var9;
         long var10003 = 1280175387526777924L;
         var2.setReturnValue(var8.a(var10008));
      }
   }
}
