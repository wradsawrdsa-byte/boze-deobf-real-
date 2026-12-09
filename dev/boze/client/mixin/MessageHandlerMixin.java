package dev.boze.client.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.j7;
import java.time.Instant;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.network.chat.ChatType.Bound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatListener.class)
public abstract class MessageHandlerMixin implements j7 {
   @Unique
   private GameProfile sender;

   @Inject(
      method = "showMessageToPlayer",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;addPlayerMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V",
         shift = Shift.BEFORE
      )
   )
   private void onBeforeAddMessage(
      Bound var1, PlayerChatMessage var2, Component var3, GameProfile var4, boolean var5, Instant var6, CallbackInfoReturnable var7
   ) {
      this.sender = var4;
   }

   @Inject(
      method = "showMessageToPlayer",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/ChatComponent;addPlayerMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/multiplayer/chat/GuiMessageTag;)V",
         shift = Shift.AFTER
      )
   )
   private void onAfterAddMessage(Bound var1, PlayerChatMessage var2, Component var3, GameProfile var4, boolean var5, Instant var6, CallbackInfoReturnable var7) {
      this.sender = null;
   }

   @Override
   public GameProfile getSenderProfile() {
      return this.sender;
   }
}
