package dev.boze.client.mixin;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerboundMovePlayerPacket.class)
public interface PlayerMoveC2SPacketAccessor {
   @Mutable
   @Accessor
   void setYRot(float var1);

   @Mutable
   @Accessor
   void setXRot(float var1);

   @Mutable
   @Accessor
   void setOnGround(boolean var1);
}
