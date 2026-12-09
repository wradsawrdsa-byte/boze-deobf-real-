package dev.boze.client.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemStack.class)
public interface ItemStackAccessor {
   @Mutable
   @Accessor("item")
   void setItem(Holder var1);
}
