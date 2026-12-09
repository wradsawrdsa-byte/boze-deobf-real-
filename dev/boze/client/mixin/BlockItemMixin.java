package dev.boze.client.mixin;

import dev.boze.client.jY;
import dev.boze.client.mG;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public class BlockItemMixin {
   private static final long a = 80268789379567L;

   @Redirect(
      method = "canPlace",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;isUnobstructed(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Z"
      )
   )
   private boolean redirectCanPlace(Level var1, BlockState var2, BlockPos var3, CollisionContext var4) {
      VoxelShape var5 = var2.getCollisionShape(var1, var3, var4);
      Entity var6 = null;
      if (jY.b) {
         List var7 = var1.getEntities((Entity)null, new AABB(var3), var0 -> var0 instanceof EndCrystal);
         if (!var7.isEmpty()) {
            var6 = (Entity)var7.get(0);
         }
      }

      return var5.isEmpty() || var1.isUnobstructed(var6, var5.move(var3.getX(), var3.getY(), var3.getZ()));
   }

   @Inject(
      method = "place(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/InteractionResult;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/context/BlockPlaceContext;getClickedPos()Lnet/minecraft/core/BlockPos;"),
      cancellable = true
   )
   private void onPlace(BlockPlaceContext var1, CallbackInfoReturnable var2) {
      long var3 = a ^ 53845591524868L;

      try {
         mG var10000 = mG.x;
         Object[] var6 = new Object[0];
         long var10002 = 8175331695002278121L;
         if (var10000.m(var6)) {
            var2.setReturnValue(InteractionResult.SUCCESS);
         }
      } catch (MatchException var5) {
         long var10001 = 8130530610545904699L;
         throw a(var5);
      }
   }
}
