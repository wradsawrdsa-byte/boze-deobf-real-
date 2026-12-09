package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.client.tF;
import dev.boze.client.mixininterfaces.IEntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WingsLayer.class)
public abstract class ElytraFeatureRendererMixin {
   private static final long a = 94797261462513L;

   @ModifyExpressionValue(
      method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/layers/WingsLayer;getPlayerElytraTexture(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)Lnet/minecraft/resources/Identifier;"
      )
   )
   private Identifier boze$onRender$modifyGetTexture(
      Identifier var1, PoseStack var2, SubmitNodeCollector var3, int var4, HumanoidRenderState var5, float var6, float var7
   ) {
      long var8 = a ^ 67080428000783L;
      long var10 = var8 ^ 133467812968396L;
      if (tF.a() && ((IEntityRenderState)var5).boze$getEntity() instanceof Player var12) {
         GameProfile var17 = var12.getGameProfile();

         try {
            if (var17 == null) {
               return var1;
            }
         } catch (MatchException var16) {
            long var10001 = 5364666726900758849L;
            throw a(var16);
         }

         Identifier var14 = tF.a(new Object[]{var10, var17.id().toString()});

         try {
            if (var14 != null) {
               return var14;
            }
         } catch (MatchException var15) {
            long var18 = 5364666726900758849L;
            throw a(var15);
         }
      }

      return var1;
   }
}
