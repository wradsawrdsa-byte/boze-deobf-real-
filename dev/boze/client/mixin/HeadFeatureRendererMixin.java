package dev.boze.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.ob_;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CustomHeadLayer.class)
public abstract class HeadFeatureRendererMixin {
   private static final long a = 5046423487566L;

   @Inject(method = "submit", at = @At("HEAD"), cancellable = true)
   private void onRender(PoseStack var1, SubmitNodeCollector var2, int var3, LivingEntityRenderState var4, float var5, float var6, CallbackInfo var7) {
      long var8 = a ^ 65389086759346L;
      long var10 = var8 ^ 42566319606944L;

      try {
         EquipmentSlot var13 = EquipmentSlot.HEAD;
         Object[] var10003 = new Object[]{var10, var13};
         long var14 = 6577525275981012384L;
         if (ob_.t(var10003)) {
            var7.cancel();
         }
      } catch (MatchException var12) {
         long var10001 = 6348378372466605808L;
         throw a(var12);
      }
   }
}
