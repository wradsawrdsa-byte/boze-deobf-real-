package dev.boze.client;

public final class Timer {
   private long a = System.currentTimeMillis();
   private static String b;
   private static final long c = 118731298383737L;

   public boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = c ^ var2;
      String var6 = StringDecryptor.a("r", 8518903995691216171L, var2);

      try {
         double var9;
         int var10000 = (var9 = System.currentTimeMillis() - this.a - var4) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
         if (var6 == null) {
            return (var10000 != 0);
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (MatchException var7) {
         throw var7;
      }

      return false;
   }

   public void a(Object[] var1) {
      this.a = System.currentTimeMillis();
   }

   public long a(Object[] var1) {
      return this.a;
   }

   public long b(Object[] var1) {
      return System.currentTimeMillis() - this.a;
   }

   public void b(Object[] var1) {
      long var2 = (Long)var1[0];
      this.a = var2;
   }

   public static void b(String var0) {
      b = var0;
   }

   public static String b() {
      return b;
   }

   static {
      long var0 = c ^ 65502888643685L;
      long var10000 = -1425074482214389973L;
      if (b() == null) {
         long var10001 = -1296417732260833863L;
         b("jrIVi");
      }
   }
}
