package dev.boze.client;

import net.minecraft.world.item.ItemStack;

public class v_ {
   public final int a;
   public final ItemStack b;
   public final long c;
   public final String d;

   public v_(int slot, ItemStack expectedStack, long sentAt, String context) {
      this.a = slot;
      this.b = expectedStack;
      this.c = sentAt;
      this.d = context;
   }
}
