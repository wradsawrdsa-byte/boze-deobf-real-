package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

public class kl_ extends kk_ {
   public static final kl_ U = new kl_();
   private static final long V = 30470247783388L;
   private static final Map Y = new HashMap(13);

   public kl_() {
      long var1 = V ^ 24782887160667L;
      long var3 = var1 ^ 10286023811264L;
      long var5 = var1 ^ 95327601169043L;
      super("Durability", var5, "Graphs your total armor durability");
      this.K.a(new Object[]{var3, true});
   }

   @EventHandler
   public void a(RotationEvent var1) {
      long var2 = V ^ 113609831342902L;
      long var4 = var2 ^ 58927234916500L;
      long var6 = var2 ^ 96298291919747L;
      String var8 = a6.b();

      try {
         if (var1.a(new Object[0]) == RotationMode.Grim) {
            return;
         }
      } catch (MatchException var15) {
         throw var15;
      }

      int var9 = 0;
      ItemStack[] var10 = tp_.a(new Object[]{l.player, var4});
      int var11 = var10.length;
      int var12 = 0;
      if (var12 < var11) {
         ItemStack var13 = var10[var12];
         var9 += var13.getMaxDamage() - var13.getDamageValue();

         try {
            var12++;
         } catch (MatchException var14) {
            throw var14;
         }
      } else {
         double var10001 = var9;
         Object[] var10004 = new Object[]{null, var6};
         var10004[0] = var10001;
         this.a(var10004);
      }
   }

   private static String d(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
