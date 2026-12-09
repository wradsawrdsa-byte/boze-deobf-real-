package dev.boze.client.mixin;

import dev.boze.client.qp_;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.gui.font.FontSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FontManager.class)
public class FontManagerMixin {
   @Shadow
   private Map fontSets;
   private static final long a = 28469515406220L;

   @Inject(method = "apply", at = @At("TAIL"))
   private void boze$onApply(CallbackInfo var1) {
      long var2 = a ^ 118691815342969L;
      long var4 = var2 ^ 14239241338519L;
      FontSet var6 = (FontSet)this.fontSets.get(Minecraft.DEFAULT_FONT);

      try {
         if (var6 != null) {
            qp_.b(new Object[]{var6, ((FontSetAccessor)var6).boze$getAllProviders(), var4});
         }
      } catch (MatchException var7) {
         long var10001 = -8199407310405269706L;
         throw a(var7);
      }
   }
}
