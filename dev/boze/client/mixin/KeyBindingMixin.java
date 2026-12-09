package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.gG;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(KeyMapping.class)
public abstract class KeyBindingMixin {
   @Shadow
   public int clickCount;
   @Unique
   private boolean prevState = true;

   @Inject(method = "isDown", at = @At("RETURN"), cancellable = true)
   public void hookEventKeyBindingIsPressed(CallbackInfoReturnable var1) {
      boolean var2 = (Boolean)var1.getReturnValue();
      gG var3 = gG.a(new Object[]{(KeyMapping)this, (Boolean)var1.getReturnValue()});
      Boze.d.post(var3);
      if (var3.b(new Object[0]) && !this.prevState && !(Boolean)var1.getReturnValue() && var3.a(new Object[0])) {
         this.clickCount++;
      }

      this.prevState = var3.a(new Object[0]);
      if (this.prevState != var2) {
         var1.setReturnValue(this.prevState);
      }
   }
}
