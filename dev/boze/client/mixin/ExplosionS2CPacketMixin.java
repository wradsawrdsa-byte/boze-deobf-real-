package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IExplosionS2CPacket;
import java.util.Optional;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ClientboundExplodePacket.class)
public abstract class ExplosionS2CPacketMixin implements IExplosionS2CPacket {
   @Shadow
   @Final
   @Mutable
   private Optional playerKnockback;

   @Override
   public void boze$setVelocity(Vec3 var1) {
      if (this.playerKnockback.isPresent()) {
         this.playerKnockback = Optional.of(var1);
      }
   }
}
