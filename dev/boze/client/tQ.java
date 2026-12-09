package dev.boze.client;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class tQ {
   private static final long a = 21879889156123L;

   public static String a(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      Module[] var10000 = StringDecryptor.a("r", 7314560670775218113L, var2);
      Component var5 = var1.getCustomName();
      Module[] var4 = var10000;

      try {
         if (var4 == null) {
            return StringDecryptor.a("ý", var5, 7484300839296787178L, var2);
         }

         if (var5 != null) {
            return StringDecryptor.a("ý", var5, 7484300839296787178L, var2);
         }
      } catch (MatchException var6) {
         throw var6;
      }

      var5 = var1.getItemName();
      return StringDecryptor.a("ý", var5, 7484300839296787178L, var2);
   }
}
