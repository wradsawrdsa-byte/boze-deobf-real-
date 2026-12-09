package dev.boze.client.mixin;

import dev.boze.client.la_;
import net.minecraft.network.chat.contents.PlainTextContents.LiteralContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(LiteralContents.class)
public abstract class PlainTextContentLiteralMixin {
   private static final long a = 12479730155194L;

   @ModifyArg(
      method = "visit(Lnet/minecraft/network/chat/FormattedText$StyledContentConsumer;Lnet/minecraft/network/chat/Style;)Ljava/util/Optional;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/chat/FormattedText$StyledContentConsumer;accept(Lnet/minecraft/network/chat/Style;Ljava/lang/String;)Ljava/util/Optional;"
      ),
      index = 1
   )
   private String modifyStyledVisitString(String var1) {
      long var2 = a ^ 86388056330480L;
      long var4 = var2 ^ 45834445402149L;
      Object[] var10003 = new Object[]{var1, var4};
      long var10001 = -1597812271441486669L;
      return la_.a(var10003);
   }

   @ModifyArg(
      method = "visit(Lnet/minecraft/network/chat/FormattedText$ContentConsumer;)Ljava/util/Optional;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/FormattedText$ContentConsumer;accept(Ljava/lang/String;)Ljava/util/Optional;"),
      index = 0
   )
   private String modifyVisitString(String var1) {
      long var2 = a ^ 75799891473880L;
      long var4 = var2 ^ 39371581805837L;
      Object[] var10003 = new Object[]{var1, var4};
      long var10001 = 935451664482810267L;
      return la_.a(var10003);
   }
}
