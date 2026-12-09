package dev.boze.offline.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.mw_;
import dev.boze.client.wu;
import dev.boze.client.wv;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(mw_.class)
public class FakePlayerGuardMixin {
   @Shadow
   public wu E;

   @Inject(method = "k", at = @At("TAIL"))
   private void boze$spawnOnEnable(Object[] var1, CallbackInfo var2) {
      this.boze$ensureEntity();
   }

   @Inject(method = "l", at = @At("HEAD"), cancellable = true)
   private void boze$guardRemove(CallbackInfo var1) {
      if (this.E == null) {
         this.boze$ensureEntity();
      }

      if (this.E == null) {
         var1.cancel();
      }
   }

   private void boze$ensureEntity() {
      if (this.E == null) {
         Minecraft var1 = Minecraft.getInstance();
         ClientLevel var2 = var1.level;
         if (var2 != null && var1.player != null) {
            try {
               GameProfile var3 = new GameProfile(new UUID(1L, 1L), "FakePlayer");
               wv var4 = new wv(var2, var3);

               int var5;
               do {
                  var5 = ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE);
               } while (var2.getEntity(var5) != null);

               var4.setId(var5);
               var2.addEntity(var4);
               this.E = var4;
            } catch (Throwable var6) {
            }
         }
      }
   }
}
