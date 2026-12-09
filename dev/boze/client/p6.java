package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class p6 {
   private static final long a = 79244566764551L;
   private static final Map d = new HashMap(13);

   public static void a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var3 = var1 ^ 91658759168274L;
      long var5 = var1 ^ 31863948596602L;
      long var7 = var1 ^ 23732200758700L;
      Boze.a.info("Initializing Boze renders");
      qg_.b(new Object[]{var7});
      qD.a(new Object[]{var5});
      qM.a(new Object[]{var3});
      Boze.a.info("Initialized Boze renders");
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
