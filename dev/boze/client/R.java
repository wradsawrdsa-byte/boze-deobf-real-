package dev.boze.client;

import java.util.function.Function;

public class R {
   public static final R Obsidian = new R("Obsidian", uy_.c);
   public static final R Webs = new R("Webs", uy_.b);
   public static final R BlastProof = new R("BlastProof", uy_.d);
   private final String a;
   private final Function b;
   private static final R[] c;

   R(String var3, Function var4) {
      this.a = var3;
      this.b = var4;
   }

   public Function a(Object[] var1) {
      return this.b;
   }

   @Override
   public String toString() {
      return this.a;
   }

   private static R[] a(Object[] var0) {
      return new R[]{Obsidian, Webs, BlastProof};
   }

   static {
      long var9 = 101319184296503L ^ 58522042735423L;
      Object[] var10000 = new Object[0];
      long var10001 = -5458509261628953648L;
      c = a(var10000);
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
