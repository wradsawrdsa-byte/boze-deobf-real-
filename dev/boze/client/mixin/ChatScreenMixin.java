package dev.boze.client.mixin;

import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.fC;
import dev.boze.client.fD;
import dev.boze.client.k4;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
   private static final long a = 31892568136371L;

   @Inject(method = "handleChatInput", at = @At("HEAD"), cancellable = true)
   private void onSendChatMessage(String var1, boolean var2, CallbackInfo var3) {
      long var4 = a ^ 139051771563138L;
      long var6 = var4 ^ 24415485411830L;
      long var8 = var4 ^ 135675474031564L;

      try {
         try {
            if (var1.startsWith("--debug-mode")) {
               fD.a(new Object[]{var1, var8});
               var3.cancel();
               return;
            }
         } catch (Exception var12) {
            long var10001 = -3457124051489008914L;
            throw a(var12);
         }

         Object[] var15 = new Object[0];
         long var10002 = -3396120536276886295L;
         if (var1.startsWith(k4.c(var15))) {
            var3.cancel();

            try {
               Object[] var10000 = new Object[0];
               long var16 = -3389514791887000976L;
               fC var14 = Boze.a(var10000);
               Object[] var17 = new Object[0];
               long var10003 = -3396120536276886295L;
               var14.b(new Object[]{var1.substring(k4.c(var17).length())});
            } catch (Exception var11) {
               ChatUtility.h(new Object[]{var11.getMessage(), var6, new Object[0]});
            }

            Minecraft.getInstance().gui.hud.getChat().addRecentChat(var1);
         }
      } catch (Exception var13) {
         Boze.a.error("Error while processing chat message: " + var1, var13);
      }
   }
}
