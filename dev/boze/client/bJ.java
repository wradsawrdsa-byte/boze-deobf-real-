package dev.boze.client;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantments;

public class bJ {
   public static final bJ Prot = new bJ(Enchantments.PROTECTION);
   public static final bJ Blast = new bJ(Enchantments.BLAST_PROTECTION);
   public static final bJ Fire = new bJ(Enchantments.FIRE_PROTECTION);
   public static final bJ Proj = new bJ(Enchantments.PROJECTILE_PROTECTION);
   public final ResourceKey a;
   private static final bJ[] b;

   bJ(ResourceKey var3) {
      this.a = var3;
   }

   private static bJ[] a(Object[] var0) {
      return new bJ[]{Prot, Blast, Fire, Proj};
   }

   static {
      long var9 = 136786703027582L ^ 45297300214804L;
      Object[] var10000 = new Object[0];
      long var10001 = 2138673961627063503L;
      b = a(var10000);
   }

   private static String a(byte[] var0) {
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
