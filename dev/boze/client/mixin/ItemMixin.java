package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.gX;
import java.util.Optional;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {
   @Inject(method = "getTooltipImage", at = @At("HEAD"), cancellable = true)
   private void onTooltipData(ItemStack var1, CallbackInfoReturnable var2) {
      gX var3 = Boze.d.post(gX.a(new Object[]{var1}));
      if (var3.b != null) {
         var2.setReturnValue(Optional.of(var3.b));
      }
   }
}
