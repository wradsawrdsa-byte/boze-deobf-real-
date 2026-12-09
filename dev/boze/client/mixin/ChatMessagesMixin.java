package dev.boze.client.mixin;

import dev.boze.client.la_;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ComponentRenderUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ComponentRenderUtils.class)
public class ChatMessagesMixin {
   private static final long a = 118855046243190L;

   @Inject(method = "stripColor", at = @At("HEAD"), cancellable = true)
   private static void onGetRenderedChatMessage(String var0, CallbackInfoReturnable var1) {
      long var2 = a ^ 75292664580056L;
      long var4 = var2 ^ 74786673244865L;

      String var7;
      CallbackInfoReturnable var10000;
      label17: {
         try {
            var10000 = var1;
            if (Minecraft.getInstance().options.chatColors().get()) {
               Object[] var9 = new Object[]{var0, var4};
               long var8 = 7149186916757919319L;
               var7 = la_.a(var9);
               break label17;
            }
         } catch (MatchException var6) {
            long var10001 = 6922560383131202243L;
            throw a(var6);
         }

         Object[] var10004 = new Object[]{var0, var4};
         long var10002 = 7149186916757919319L;
         var7 = ChatFormatting.stripFormatting(la_.a(var10004));
      }

      var10000.setReturnValue(var7);
   }
}
