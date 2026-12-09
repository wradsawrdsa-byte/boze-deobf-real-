package dev.boze.client.mixin;

import com.mojang.authlib.GameProfile;
import dev.boze.client.mixininterfaces.IChatHudLineVisible;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Line.class)
public abstract class ChatHudLineVisibleMixin implements IChatHudLineVisible {
   @Shadow
   @Final
   private FormattedCharSequence content;
   @Unique
   private GameProfile sender;
   @Unique
   private boolean first;
   @Unique
   private int iD;

   @Override
   public int boze$getID() {
      return this.iD;
   }

   @Override
   public void boze$setID(int var1) {
      this.iD = var1;
   }

   @Override
   public String boze$getText() {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var2 = var1;
      this.content.accept((var1x, var2x, var3) -> {
         var2.appendCodePoint(var3);
         return true;
      });
      return var1.toString();
   }

   @Override
   public GameProfile boze$getSenderProfile() {
      return this.sender;
   }

   @Override
   public void boze$setSenderProfile(GameProfile var1) {
      this.sender = var1;
   }

   @Override
   public boolean isFirst() {
      return this.first;
   }

   @Override
   public void setFirst(boolean var1) {
      this.first = var1;
   }
}
