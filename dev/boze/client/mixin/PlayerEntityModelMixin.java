package dev.boze.client.mixin;

import dev.boze.client.ob_;
import dev.boze.client.qy_;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerModel.class)
public abstract class PlayerEntityModelMixin extends BipedEntityModelMixin {
   @Shadow
   @Final
   public ModelPart jacket;
   @Shadow
   @Final
   public ModelPart leftPants;
   @Shadow
   @Final
   public ModelPart rightPants;
   @Shadow
   @Final
   public ModelPart leftSleeve;
   @Shadow
   @Final
   public ModelPart rightSleeve;
   private static final long a = 136747928908990L;

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("HEAD"))
   private void setAngles$HEAD(AvatarRenderState var1, CallbackInfo var2) {
      long var3 = a ^ 87568510604183L;
      long var5 = var3 ^ 85121860966570L;

      try {
         Object[] var10002 = new Object[]{var5};
         long var8 = 2407451568473496998L;
         if (ob_.K(var10002)) {
            var1.isCrouching = true;
         }
      } catch (MatchException var7) {
         long var10001 = 2393074050012668073L;
         throw a(var7);
      }
   }

   @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("TAIL"))
   private void setAngles$TAIL(AvatarRenderState var1, CallbackInfo var2) {
      if (qy_.c) {
         this.hat.visible = false;
         this.jacket.visible = false;
         this.leftPants.visible = false;
         this.rightPants.visible = false;
         this.leftSleeve.visible = false;
         this.rightSleeve.visible = false;
      }
   }
}
