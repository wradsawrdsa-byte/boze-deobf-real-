package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.tF;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CapeLayer.class)
public class CapeFeatureRendererMixin {
   private static final long a = 95224343307282L;

   @ModifyExpressionValue(
      method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/PlayerSkin;cape()Lnet/minecraft/core/ClientAsset$Texture;")
   )
   private Texture boze$onRender$modifyCapeTexture(
      Texture var1, PoseStack var2, SubmitNodeCollector var3, int var4, AvatarRenderState var5, float var6, float var7
   ) {
      long var8 = a ^ 89593462437075L;
      long var10 = var8 ^ 23852338998003L;
      if (tF.a() && ((IEntityRenderState)var5).boze$getEntity() instanceof Player var12) {
         GameProfile var17 = var12.getGameProfile();

         try {
            if (var17 == null) {
               return var1;
            }
         } catch (MatchException var16) {
            long var10001 = -7731531324084775384L;
            throw a(var16);
         }

         Identifier var14 = tF.a(new Object[]{var10, var17.id().toString()});

         try {
            if (var14 != null) {
               return new ResourceTexture(var14, var14);
            }
         } catch (MatchException var15) {
            long var18 = -7731531324084775384L;
            throw a(var15);
         }
      }

      return var1;
   }
}
