package dev.boze.client;

import net.minecraft.world.item.ItemStack;

public class tC {
   public final Module a;
   public final int b;
   public final int c;
   public final int d;
   public final ItemStack e;
   public final ItemStack f;
   public boolean g;
   private static final long h = 23320517882784L;

   public tC(Module var1, int var2, int var3, int var4, long var5, ItemStack var7, ItemStack var8) {
      var5 = h ^ var5;
      super();
      StringDecryptor.a("r", -8066424473745523889L, var5);
      this.a = var1;
      this.b = var2;

      try {
         this.c = var3;
         this.d = var4;
         this.e = var7;
         this.f = var8;
         this.g = false;
         if (!StringDecryptor.a("r", -8034750222806326582L, var5)) {
            StringDecryptor.a("r", new String[4], -7819866359557550419L, var5);
         }
      } catch (MatchException var10) {
         throw var10;
      }
   }
}
