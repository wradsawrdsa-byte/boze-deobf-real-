package dev.boze.client.mixin;

import dev.boze.client.mixininterfaces.ISimpleOption;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.OptionInstance.ValueUpdateListener;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(OptionInstance.class)
public class SimpleOptionMixin implements ISimpleOption {
   @Shadow
   public Object value;
   @Shadow
   @Final
   private ValueUpdateListener onValueUpdate;

   @Override
   public void boze$setOptionValue(Object var1) {
      if (!Minecraft.getInstance().isRunning()) {
         this.value = var1;
      } else if (!Objects.equals(this.value, var1)) {
         this.value = var1;
         this.onValueUpdate.valueChanged(this.value);
      }
   }
}
