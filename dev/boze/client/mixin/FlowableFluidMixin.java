package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.ge_;
import java.util.Iterator;
import net.minecraft.world.level.material.FlowingFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FlowingFluid.class)
public class FlowableFluidMixin {
   @Redirect(method = "getFlow", at = @At(value = "INVOKE", target = "Ljava/util/Iterator;hasNext()Z", ordinal = 0))
   public boolean onGetVelocity(Iterator var1) {
      ge_ var2 = Boze.d.post(ge_.a(new Object[]{true}));
      return var2.a(new Object[0]) ? false : var1.hasNext();
   }
}
