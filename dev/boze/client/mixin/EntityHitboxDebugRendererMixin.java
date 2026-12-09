package dev.boze.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.boze.client.lx_;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityHitboxDebugRenderer.class)
public class EntityHitboxDebugRendererMixin {
   private static final long a = 5610624043554L;

   @WrapOperation(
      method = "showHitboxes",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;getBoundingBox()Lnet/minecraft/world/phys/AABB;")
   )
   private AABB onGetBoundingBox(Entity var1, Operation var2) {
      long var3 = a ^ 91952860787842L;
      long var5 = var3 ^ 26063398742822L;
      AABB var7 = (AABB)var2.call(var1);
      lx_ var10000 = lx_.x;
      Object[] var10004 = new Object[]{var5, var1};
      long var10002 = -5048012102031408038L;
      double var8 = var10000.a(var10004);
      if (var8 != 0.0) {
         var7 = var7.inflate(var8);
      }

      return var7;
   }
}
