package dev.boze.client;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public class gX {
   private static final gX a = new gX();
   public TooltipComponent b;
   public ItemStack c;

   public static gX a(Object[] var0) {
      ItemStack var1 = (ItemStack)var0[0];
      a.b = null;
      a.c = var1;
      return a;
   }
}
