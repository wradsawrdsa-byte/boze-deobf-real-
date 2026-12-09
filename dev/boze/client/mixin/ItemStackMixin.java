package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.gK;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {
   @Inject(method = "finishUsingItem", at = @At("HEAD"))
   private void onFinishUsing(Level var1, LivingEntity var2, CallbackInfoReturnable var3) {
      if (var2 == MinecraftAccess.l.player) {
         Boze.d.post(gK.a(new Object[]{(ItemStack)this}));
      }
   }
}
