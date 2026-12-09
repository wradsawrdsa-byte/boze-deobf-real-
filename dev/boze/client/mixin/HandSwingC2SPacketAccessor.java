package dev.boze.client.mixin;

import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerboundSwingPacket.class)
public interface HandSwingC2SPacketAccessor {
   @Accessor("hand")
   @Mutable
   void setHand(InteractionHand var1);
}
