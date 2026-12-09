package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.fZ;
import dev.boze.client.mixininterfaces.ISoundSystem;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundEngine.class)
public class SoundSystemMixin implements ISoundSystem {
   @Unique
   private boolean paused;

   @Inject(
      method = "play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;",
      at = @At("HEAD"),
      cancellable = true
   )
   public void play(SoundInstance var1, CallbackInfoReturnable var2) {
      if (this.paused) {
         var2.setReturnValue(PlayResult.NOT_STARTED);
      } else {
         fZ var3 = Boze.d.post(fZ.a(new Object[]{var1}));
         if (var3.a(new Object[0])) {
            var2.setReturnValue(PlayResult.NOT_STARTED);
         }
      }
   }

   @Inject(method = "playDelayed(Lnet/minecraft/client/resources/sounds/SoundInstance;I)V", at = @At("HEAD"), cancellable = true)
   public void play(SoundInstance var1, int var2, CallbackInfo var3) {
      if (this.paused) {
         var3.cancel();
      } else {
         fZ var4 = Boze.d.post(fZ.a(new Object[]{var1}));
         if (var4.a(new Object[0])) {
            var3.cancel();
         }
      }
   }

   @Inject(method = "queueTickingSound", at = @At("HEAD"), cancellable = true)
   public void playNextTick(TickableSoundInstance var1, CallbackInfo var2) {
      if (this.paused) {
         var2.cancel();
      } else {
         fZ var3 = Boze.d.post(fZ.a(new Object[]{var1}));
         if (var3.a(new Object[0])) {
            var2.cancel();
         }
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
