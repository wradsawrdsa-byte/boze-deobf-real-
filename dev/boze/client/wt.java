package dev.boze.client;

import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.block.state.BlockState;

public class wt extends LocalPlayer {
   public wt(
      Minecraft var1, ClientLevel var2, ClientPacketListener var3, StatsCounter var4, ClientRecipeBook var5, Input var6, boolean var7, ChatAbilities var8
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public float getHealth() {
      return this.getMaxHealth();
   }

   @Override
   public void aiStep() {
      this.fallDistance = 0.0;
      super.aiStep();
   }

   @Override
   public void checkFallDamage(double var1, boolean var3, BlockState var4, BlockPos var5) {
   }

   @Override
   public boolean isControlledCamera() {
      return true;
   }

   @Override
   public void playSound(SoundEvent var1, float var2, float var3) {
   }
}
