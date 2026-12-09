package dev.boze.client.mixin;

import dev.boze.client.mW;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BowItem.class)
public abstract class BowItemMixin {
   private static final long a = 128344404868908L;

   @Inject(method = "releaseUsing", at = @At("HEAD"))
   private void onStoppedUsingBow(ItemStack var1, Level var2, LivingEntity var3, int var4, CallbackInfoReturnable var5) {
      long var6 = a ^ 90310483251124L;
      long var8 = var6 ^ 107118242034129L;

      try {
         mW var10000 = mW.x;
         Object[] var12 = new Object[0];
         long var10002 = 3893295618336169882L;
         if (var10000.m(var12)) {
            var10000 = mW.x;
            Object[] var10005 = new Object[]{null, null, var4};
            var10005[1] = var8;
            var10005[0] = var1;
            var10002 = 3807200133941168231L;
            var10000.b(var10005);
         }
      } catch (MatchException var10) {
         long var10001 = 3759879942839724667L;
         throw a(var10);
      }
   }
}
