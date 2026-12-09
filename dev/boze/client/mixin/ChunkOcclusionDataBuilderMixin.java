package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.gn_;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VisGraph.class)
public class ChunkOcclusionDataBuilderMixin {
   @Inject(method = "setOpaque", at = @At("HEAD"), cancellable = true)
   private void onMarkClosed(BlockPos var1, CallbackInfo var2) {
      gn_ var3 = Boze.d.post(gn_.a(new Object[0]));
      if (var3.a(new Object[0])) {
         var2.cancel();
      }
   }
}
