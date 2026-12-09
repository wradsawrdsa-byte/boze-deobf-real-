package dev.boze.client.mixin;

import net.minecraft.network.protocol.common.custom.BrandPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BrandPayload.class)
public interface BrandCustomPayloadAccessor {
   @Mutable
   @Accessor
   void setBrand(String var1);
}
