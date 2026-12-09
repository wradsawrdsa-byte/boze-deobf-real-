package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.IMutableText;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(MutableComponent.class)
public class MutableTextMixin implements IMutableText {
   @Unique
   private int id;

   @Override
   public void boze$setId(int var1) {
      this.id = var1;
   }

   @Override
   public int boze$getId() {
      return this.id;
   }
}
