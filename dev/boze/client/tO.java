package dev.boze.client;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

public class tO {
   private static final long a = 87892267759680L;

   public static boolean a(Object[] var0) {
      long var2 = (Long)var0[0];
      ItemStack var1 = (ItemStack)var0[1];
      var2 = a ^ var2;

      try {
         if (var1.get(DataComponents.FOOD) != null) {
            return true;
         }
      } catch (MatchException var4) {
         throw var4;
      }

      return false;
   }

   public static float a(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      Module[] var10000 = StringDecryptor.a("r", -57765454094396047L, var2);
      FoodProperties var5 = var1.get(DataComponents.FOOD);
      Module[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5.nutrition();
         }

         if (var5 == null) {
            return 0.0F;
         }
      } catch (MatchException var6) {
         throw var6;
      }

      return var5.nutrition();
   }
}
