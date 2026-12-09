package dev.boze.client.mixin;

import com.mojang.blaze3d.platform.InputConstants.Key;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyMapping.class)
public interface KeyBindingAccessor {
   @Accessor("key")
   Key getKey();

   @Accessor
   void setClickCount(int var1);

   @Accessor
   int getClickCount();
}
