package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.gk_;
import dev.boze.client.ob_;
import dev.boze.client.mixininterfaces.IParticleManager;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
public class ParticleManagerMixin implements IParticleManager {
   @Unique
   private boolean paused;
   private static final long a = 3650629625572L;

   @Inject(
      at = @At("HEAD"),
      method = "createParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)Lnet/minecraft/client/particle/Particle;",
      cancellable = true
   )
   public void onAddParticleWithParams(
      ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable var14
   ) {
      long var15 = a ^ 71368136250672L;
      long var17 = var15 ^ 311370261639L;

      try {
         Object[] var10003 = new Object[]{var1, var17};
         long var20 = -5327724868567401714L;
         if (ob_.u(var10003)) {
            var14.setReturnValue(null);
         }
      } catch (MatchException var19) {
         long var10001 = -5423342641702064731L;
         throw a(var19);
      }
   }

   @Inject(at = @At("HEAD"), method = "add(Lnet/minecraft/client/particle/Particle;)V", cancellable = true)
   public void onAddParticle(Particle var1, CallbackInfo var2) {
      long var3 = a ^ 114807414295294L;
      long var5 = var3 ^ 129571734798435L;

      try {
         if (this.paused) {
            var2.cancel();
            return;
         }
      } catch (MatchException var8) {
         long var10001 = -1481048639872437653L;
         throw a(var8);
      }

      try {
         Object[] var10003 = new Object[]{var1, var5};
         long var10 = -1614427194120046886L;
         if (ob_.S(var10003)) {
            var2.cancel();
         }
      } catch (MatchException var7) {
         long var9 = -1481048639872437653L;
         throw a(var7);
      }
   }

   @Inject(
      at = @At("HEAD"),
      method = "createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;)V",
      cancellable = true
   )
   public void onAddEmmiter(Entity var1, ParticleOptions var2, CallbackInfo var3) {
      gk_ var4 = Boze.d.post(gk_.a(new Object[]{var2}));
      if (var4.a(new Object[0])) {
         var3.cancel();
      }
   }

   @Inject(
      at = @At("HEAD"),
      method = "createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;I)V",
      cancellable = true
   )
   public void onAddEmmiterAged(Entity var1, ParticleOptions var2, int var3, CallbackInfo var4) {
      gk_ var5 = Boze.d.post(gk_.a(new Object[]{var2}));
      if (var5.a(new Object[0])) {
         var4.cancel();
      }
   }

   @Override
   public boolean isPaused() {
      return this.paused;
   }

   @Override
   public void setPaused(boolean var1) {
      this.paused = var1;
   }
}
