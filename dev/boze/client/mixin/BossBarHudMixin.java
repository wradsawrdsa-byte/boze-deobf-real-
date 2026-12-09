package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.gU;
import dev.boze.client.gV;
import dev.boze.client.gW;
import dev.boze.client.ob_;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BossHealthOverlay.class)
public class BossBarHudMixin {
   private static final long a = 25647927781950L;

   @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
   private void render(CallbackInfo var1) {
      long var2 = a ^ 1482594022589L;
      long var4 = var2 ^ 26777717638908L;

      try {
         Object[] var10002 = new Object[]{var4};
         long var7 = -7305050773320095965L;
         if (ob_.e(var10002)) {
            var1.cancel();
         }
      } catch (MatchException var6) {
         long var10001 = -7379212838443880602L;
         throw a(var6);
      }
   }

   @Redirect(method = "extractRenderState", at = @At(value = "INVOKE", target = "Ljava/util/Collection;iterator()Ljava/util/Iterator;"))
   public Iterator onIterate(Collection var1) {
      gU var2 = Boze.d.post(gU.a(new Object[]{var1.iterator()}));
      return var2.b;
   }

   @Redirect(
      method = "extractRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/LerpingBossEvent;getName()Lnet/minecraft/network/chat/Component;")
   )
   public Component onGetName(LerpingBossEvent var1) {
      gW var2 = Boze.d.post(gW.a(new Object[]{var1, var1.getName()}));
      return var2.c;
   }

   @ModifyConstant(method = "extractRenderState", constant = @Constant(intValue = 9, ordinal = 1))
   public int changeSpacing(int var1) {
      gV var2 = Boze.d.post(gV.a(new Object[]{var1}));
      return var2.b;
   }
}
