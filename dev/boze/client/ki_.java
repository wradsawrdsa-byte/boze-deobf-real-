package dev.boze.client;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ki_ extends kh_ {
   public static final ki_ N = new ki_();
   private static final long O = 35537632180261L;
   private static final Map V = new HashMap(13);

   public ki_() {
      long var1 = O ^ 47988716803190L;
      long var3 = var1 ^ 129134276203590L;
      super(var3, "Clock", "Shows the time");
   }

   @Override
   public String d(Object[] var1) {
      // pseudo: var1[0];
      return new SimpleDateFormat("<UNRESOLVED_ZKM_STRING:dev/boze/client/ki_.d>").format(new Date());
   }

   private static String d(byte[] var0) {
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
