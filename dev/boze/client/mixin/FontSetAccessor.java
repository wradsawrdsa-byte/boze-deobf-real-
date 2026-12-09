package dev.boze.client.mixin;

import java.util.List;
import net.minecraft.client.gui.font.FontSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(FontSet.class)
public interface FontSetAccessor {
   @Accessor("allProviders")
   List boze$getAllProviders();
}
