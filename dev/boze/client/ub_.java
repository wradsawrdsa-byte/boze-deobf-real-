package dev.boze.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ub_ {
   public static ExecutorService a;

   public static void a(Object[] var0) {
      AtomicInteger var1 = new AtomicInteger(1);
      AtomicInteger var2 = var1;
      a = Executors.newCachedThreadPool(var1x -> {
         Thread var4 = new Thread(var1x);
         var4.setDaemon(true);
         var4.setName("Boze-" + var2.getAndIncrement());
         return var4;
      });
   }

   public static void b(Object[] var0) {
      Runnable var1 = (Runnable)var0[0];
      a.execute(var1);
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
