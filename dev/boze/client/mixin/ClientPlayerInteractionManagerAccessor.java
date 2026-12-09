package dev.boze.client.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiPlayerGameMode.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Accessor
   float getDestroyProgress();

   @Accessor
   void setDestroyProgress(float var1);

   @Accessor
   boolean isIsDestroying();

   @Accessor
   void setIsDestroying(boolean var1);

   @Accessor
   int getCarriedIndex();

   @Accessor
   void setCarriedIndex(int var1);

   @Invoker
   void callEnsureHasSentCarriedItem();

   @Accessor
   BlockPos getDestroyBlockPos();
}
