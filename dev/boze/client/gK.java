package dev.boze.client;

import net.minecraft.world.item.ItemStack;

public class gK {
   private static final gK a = new gK();
   public ItemStack b;

   public static gK a(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      a.b = var1;
      return a;
   }
}
