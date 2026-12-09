package dev.boze.client.mixin;

import java.util.Set;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientboundPlayerPositionPacket.class)
public interface PlayerPositionLookS2CPacketAccessor {
   @Mutable
   @Accessor("change")
   void boze$setChange(PositionMoveRotation var1);

   @Mutable
   @Accessor("relatives")
   void boze$setRelatives(Set var1);
}
