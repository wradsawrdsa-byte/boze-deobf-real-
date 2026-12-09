package dev.boze.client.mixin;

import dev.boze.client.la_;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StringDecomposer.class)
public abstract class TextVisitFactoryMixin {
   @Unique
   private static boolean boze$inVisitFormatted = false;
   @Unique
   private static boolean boze$inVisitForwards = false;
   @Unique
   private static boolean boze$inVisitBackwards = false;
   private static final long a = 107323094637543L;

   @Inject(
      method = "iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void onVisitFormatted(String var0, int var1, Style var2, Style var3, FormattedCharSink var4, CallbackInfoReturnable var5) {
      long var6 = a ^ 109143927575419L;
      long var8 = var6 ^ 121770354415347L;
      if (!boze$inVisitFormatted) {
         Object[] var10003 = new Object[]{var0, var8};
         long var10001 = -3529369498084279707L;
         String var10 = la_.a(var10003);
         if (var10 != var0) {
            boze$inVisitFormatted = true;

            try {
               var5.setReturnValue(StringDecomposer.iterateFormatted(var10, var1, var2, var3, var4));
            } finally {
               boze$inVisitFormatted = false;
            }
         }
      }
   }

   @Inject(method = "iterate", at = @At("HEAD"), cancellable = true)
   private static void onVisitForwards(String var0, Style var1, FormattedCharSink var2, CallbackInfoReturnable var3) {
      long var4 = a ^ 38982573353791L;
      long var6 = var4 ^ 51193961230007L;
      if (!boze$inVisitForwards) {
         Object[] var10003 = new Object[]{var0, var6};
         long var10001 = 8593265099877237281L;
         String var8 = la_.a(var10003);
         if (var8 != var0) {
            boze$inVisitForwards = true;

            try {
               var3.setReturnValue(StringDecomposer.iterate(var8, var1, boze$clampIndex(var2, var0.length())));
            } finally {
               boze$inVisitForwards = false;
            }
         }
      }
   }

   @Inject(method = "iterateBackwards", at = @At("HEAD"), cancellable = true)
   private static void onVisitBackwards(String var0, Style var1, FormattedCharSink var2, CallbackInfoReturnable var3) {
      long var4 = a ^ 70563039579043L;
      long var6 = var4 ^ 85585533914667L;
      if (!boze$inVisitBackwards) {
         Object[] var10003 = new Object[]{var0, var6};
         long var10001 = 1719541959098802877L;
         String var8 = la_.a(var10003);
         if (var8 != var0) {
            boze$inVisitBackwards = true;

            try {
               var3.setReturnValue(StringDecomposer.iterateBackwards(var8, var1, boze$clampIndex(var2, var0.length())));
            } finally {
               boze$inVisitBackwards = false;
            }
         }
      }
   }

   @Unique
   private static FormattedCharSink boze$clampIndex(FormattedCharSink var0, int var1) {
      FormattedCharSink var3 = var0;
      int var2 = var1;
      return (var2x, var3x, var4) -> {
         int var5 = Math.max(0, var2 - Character.charCount(var4));
         return var3.accept(Math.min(var2x, var5), var3x, var4);
      };
   }
}
