package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import dev.boze.client.ob_;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemFeatureRenderer.class)
public abstract class ItemRendererMixin {
   private static final long a = 63522903089640L;

   @WrapOperation(
      method = "getFoilBuffer",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/ItemFeatureRenderer;getVertexBuilder(Lnet/minecraft/client/renderer/rendertype/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )
   )
   private VertexConsumer getItemGlintConsumer$noGlint(ItemFeatureRenderer var1, RenderType var2, Operation var3, RenderType var4, Pose var5) {
      long var6 = a ^ 135089362192760L;
      long var8 = var6 ^ 42686779338307L;

      Object[] var11;
      Operation var10000;
      Object[] var10002;
      int var10003;
      RenderType var10004;
      label17: {
         try {
            var10000 = var3;
            var11 = new Object[]{var1, null};
            var10002 = var11;
            var10003 = 1;
            Object[] var10006 = new Object[]{var8};
            long var10005 = -5987748519803947364L;
            if (ob_.E(var10006)) {
               var10004 = var4;
               break label17;
            }
         } catch (MatchException var10) {
            long var10001 = -5898016147865427968L;
            throw a(var10);
         }

         var10004 = var2;
      }

      var10002[var10003] = var10004;
      return (VertexConsumer)var10000.call(var11);
   }
}
