package dev.boze.client.mixin;

import dev.boze.client.mA;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(EffectsInInventory.class)
public abstract class EffectsInInventoryMixin {
   @Shadow
   @Final
   private AbstractContainerScreen screen;
   private static final long a = 131183522269490L;

   @ModifyConstant(method = {"canSeeEffects", "extractRenderState"}, constant = @Constant(intValue = 2))
   private int offsetEffectsPastShulkerSidebar(int var1) {
      long var2 = a ^ 40785935808264L;
      long var4 = var2 ^ 46726965159320L;
      mA var10000 = mA.x;
      AbstractContainerScreen var10001 = this.screen;
      Object[] var10005 = new Object[]{null, null, var4};
      var10005[1] = var1;
      var10005[0] = var10001;
      long var10002 = -535721088883248127L;
      return var10000.c(var10005);
   }
}
