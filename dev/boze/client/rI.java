package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

public class rI extends Option {
   private final tl_ n;
   private final tl_ o;
   private static final long p = 9185400122833L;
   private static final Map s = new HashMap(13);

   public rI(String var1, tl_ var2, String var3) {
      super(var1, var3);
      this.n = var2;
      this.o = var2;
   }

   public rI(String var1, tl_ var2, String var3, BooleanSupplier var4) {
      super(var1, var3, var4);
      this.n = var2;
      this.o = var2;
   }

   public rI(long var1, String var3, tl_ var4, String var5, Option var6) {
      var1 = p ^ var1;
      long var7 = var1 ^ 35090080149380L;
      super(var3, var5, var6, var7);
      this.n = var4;
      this.o = var4;
   }

   public rI(String var1, tl_ var2, long var3, String var5, BooleanSupplier var6, Option var7) {
      var3 = p ^ var3;
      long var8 = var3 ^ 130174193715712L;
      super(var1, var5, var8, var6, var7);
      this.n = var2;
      this.o = var2;
   }

   public tl_ a(Object[] var1) {
      return this.n;
   }

   public tl_ b(Object[] var1) {
      return this.n.c(new Object[]{this.o});
   }

   public tl_ c(Object[] var1) {
      tl_ var2 = (tl_)var1[0];
      return this.n.c(new Object[]{var2});
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      long var3 = (Long)var1[1];
      long var5 = var3 ^ 133994661711151L;
      var2.put("Keybind", this.n.e(new Object[]{var5}));
      return var2;
   }

   public tl_ d(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      var4.getCompound("Keybind").ifPresent(this.n::a);
      return this.n;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      long var3 = (Long)var1[1];
      long var5 = var3 ^ 129810335958217L;
      return this.d(new Object[]{var2, var5});
   }

   @Override
   public Object b(Object[] var1) {
      // pseudo: var1[0];
      return this.b(new Object[0]);
   }

   @Override
   public Object a(Object[] var1) {
      // pseudo: var1[0];
      return this.a(new Object[0]);
   }

   private static String b(byte[] var0) {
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
