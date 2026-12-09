package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.Boze;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gv_;
import dev.boze.client.gx_;
import dev.boze.client.lK;
import dev.boze.client.r2;
import meteordevelopment.orbit.IEventBus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class ClientWorldMixin extends WorldMixin {
   @Unique
   private static boolean boze_replacingEntity = false;
   private static final long a = 57213980943845L;

   @WrapOperation(method = "tickNonPassenger", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;tick()V"))
   private void tickEntity$physicsTimer(Entity var1, Operation var2) {
      if (!r2.s || var1 instanceof LocalPlayer) {
         var2.call(var1);
      }
   }

   @Inject(method = "addEntity", at = @At("HEAD"))
   private void onAddEntity(Entity var1, CallbackInfo var2) {
      long var3 = a ^ 62510542537175L;
      long var5 = var3 ^ 134953745382010L;
      boze_replacingEntity = true;
      StringDecryptor.a("ý", lK.x, new Object[]{var1, var5}, 7165205916757221846L, var3);
   }

   @Inject(method = "addEntity", at = @At("TAIL"))
   private void onAddedEntity(Entity var1, CallbackInfo var2) {
      boze_replacingEntity = false;
      if (var1 != null) {
         Boze.d.post(gv_.a(new Object[]{var1}));
      }
   }

   @Inject(method = "removeEntity", at = @At("HEAD"))
   private void onRemoveEntity(int var1, RemovalReason var2, CallbackInfo var3) {
      long var4 = a ^ 38936156946415L;
      long var6 = var4 ^ 16438330991339L;
      Entity var8 = this.getEntity(var1);

      try {
         if (var8 != null) {
            IEventBus var10000 = Boze.d;
            boolean var10003 = boze_replacingEntity;
            Object[] var10006 = new Object[]{null, null, null, var6};
            var10006[2] = var10003;
            var10006[1] = var2;
            var10006[0] = var8;
            var10000.post(gx_.a(var10006));
         }
      } catch (MatchException var9) {
         long var10001 = 2115626573251331594L;
         throw a(var9);
      }
   }
}
