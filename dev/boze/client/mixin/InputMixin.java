package dev.boze.client.mixin;

import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ClientInput.class)
public class InputMixin {
   @Shadow
   public Input keyPresses;
   @Shadow
   public Vec2 moveVector;
}
