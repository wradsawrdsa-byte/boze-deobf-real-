package dev.boze.client.mixin;

import dev.boze.client.to_;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateBase.class)
public class AbstractBlockStateMixin {
   private static final long a = 100331653556890L;

   @Inject(method = "useWithoutItem", at = @At("HEAD"))
   public void onUse(Level var1, Player var2, BlockHitResult var3, CallbackInfoReturnable var4) {
      long var5 = a ^ 61084048728103L;
      long var7 = var5 ^ 19702010672631L;
      if (this instanceof BlockState var9) {
         to_.a(new Object[]{var9, var7});
      }
   }
}
