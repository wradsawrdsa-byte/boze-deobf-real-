package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

public class rX extends Option {
   private String n;
   private final String o;
   private static final Map s = new HashMap(13);

   public rX(String var1, String var2, String var3) {
      super(var1, var3);
      this.n = var2;
      this.o = var2;
   }

   public rX(String var1, String var2, String var3, BooleanSupplier var4) {
      super(var1, var3, var4);
      this.n = var2;
      this.o = var2;
   }

   public String b(Object[] var1) {
      return this.n;
   }

   public String c(Object[] var1) {
      return this.n = this.o;
   }

   public String d(Object[] var1) {
      String var2 = (String)var1[0];
      return this.n = var2;
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      var4.putString("Value", this.n);
      return var4;
   }

   public String e(Object[] var1) {
      // pseudo: var1[0];
      CompoundTag var2 = (CompoundTag)var1[1];
      this.n = var2.getStringOr("Value", this.n);
      return this.n;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      long var2 = (Long)var1[1];
      long var5 = var2 ^ 121086038294640L;
      return this.e(new Object[]{var5, var4});
   }

   @Override
   public Object b(Object[] var1) {
      // pseudo: var1[0];
      return this.c(new Object[0]);
   }

   @Override
   public Object a(Object[] var1) {
      // pseudo: var1[0];
      return this.b(new Object[0]);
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
