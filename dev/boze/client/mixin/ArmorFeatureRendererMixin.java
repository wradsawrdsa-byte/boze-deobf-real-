package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.ob_;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HumanoidArmorLayer.class)
public abstract class ArmorFeatureRendererMixin {
   private static final long a = 39475894844916L;

   @Inject(method = "renderArmorPiece", at = @At("HEAD"), cancellable = true)
   private void onRenderArmor(
      PoseStack var1, SubmitNodeCollector var2, ItemStack var3, EquipmentSlot var4, int var5, HumanoidRenderState var6, CallbackInfo var7
   ) {
      long var8 = a ^ 73151951011883L;
      long var10 = var8 ^ 132181576658051L;

      try {
         Object[] var10003 = new Object[]{var10, var4};
         long var13 = 8893288625998953859L;
         if (ob_.t(var10003)) {
            var7.cancel();
         }
      } catch (MatchException var12) {
         long var10001 = 9090802988241428317L;
         throw a(var12);
      }
   }
}
