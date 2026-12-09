package dev.boze.client;

public class sD {
   private static float a = 0.0F;
   private static final long b = 16591070284683L;

   public static void a(Object[] var0) {
      a = Math.min(6.0F, a + 0.1F);
   }

   public static boolean a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      boolean var3 = StringDecryptor.a("r", 1574498470721571646L, var1);

      try {
         float var6;
         int var10000 = (var6 = a - 1.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (var3) {
            return (var10000 != 0);
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (MatchException var4) {
         throw var4;
      }

      return false;
   }

   public static void b(Object[] var0) {
      a = Math.max(0.0F, a - 1.0F);
   }

   public static int a(Object[] var0) {
      return (int)a;
   }
}
