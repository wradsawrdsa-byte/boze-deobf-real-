package dev.boze.client.mixin.sodium;

import dev.boze.client.nK;
import dev.boze.client.n_;
import java.util.HashMap;
import java.util.Map;
import net.caffeinemc.mods.sodium.client.model.light.data.LightDataAccess;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = LightDataAccess.class, remap = false)
public class LightDataAccessMixin {
   @Unique
   private static final int FULL_BRIGHT;
   @Shadow
   public BlockAndTintGetter level;
   @Shadow
   @Final
   private MutableBlockPos pos;
   private static final long a = 121393707707927L;
   private static final Map d = new HashMap(13);

   @ModifyVariable(method = "compute", at = @At("TAIL"), name = "bl")
   private int compute_modifyAO(int var1) {
      long var2 = a ^ 5789136808037L;
      long var4 = var2 ^ 23318661879642L;
      n_ var10000 = n_.x;
      Object[] var10001 = new Object[0];
      long var10002 = 66865762438883696L;
      if (var10000.m(var10001)) {
         BlockState var6 = this.level.getBlockState(this.pos);

         try {
            var10000 = n_.x;
            Object[] var10004 = new Object[]{var4, var6.getBlock()};
            var10002 = 163987547121987086L;
            if (var10000.b(var10004)) {
               return 15728880;
            }
         } catch (MatchException var7) {
            long var9 = 219445735906321231L;
            throw a(var7);
         }
      }

      return var1;
   }

   @ModifyVariable(method = "compute", at = @At("STORE"), name = "sl")
   private int compute_assignSL(int var1) {
      return Math.max(nK.C, var1);
   }

   @ModifyVariable(method = "compute", at = @At("STORE"), name = "bl")
   private int compute_assignBL(int var1) {
      return Math.max(nK.C, var1);
   }
}
