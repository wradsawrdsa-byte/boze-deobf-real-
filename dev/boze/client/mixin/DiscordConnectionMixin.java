package dev.boze.client.mixin;

import meteordevelopment.discordipc.connection.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = Connection.class, remap = false)
public class DiscordConnectionMixin {
   @ModifyArg(
      method = "open",
      at = @At(
         value = "INVOKE",
         target = "Lmeteordevelopment/discordipc/connection/WinConnection;<init>(Ljava/lang/String;Ljava/util/function/Consumer;)V",
         remap = false
      ),
      index = 0,
      remap = false
   )
   private static String boze$useDotPipeNamespace(String var0) {
      return var0.replace("\\\\?\\", "\\\\.\\");
   }
}
