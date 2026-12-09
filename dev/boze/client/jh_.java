package dev.boze.client;

public class jh_ {
   private static final long a = 29860045801986L;

   public static void a(Object[] var0) {
      dv_ var1 = (dv_)var0[0];
      double var2 = (Double)var0[1];
      double var4 = (Double)var0[2];
      long var6 = (Long)var0[3];
      var6 = a ^ var6;
      long var8 = var6 ^ 97831508698646L;
      long var10 = var6 ^ 133936710948802L;
      double var12 = jj_.b(new Object[]{var8});
      double var10002 = var4 - var12 * 0.5;
      Object[] var10006 = new Object[]{null, null, var10, StringDecryptor.a("r", new Object[0], -2962037761608211923L, var6)};
      var10006[1] = var10002;
      var10006[0] = var2;
      var1.a(var10006);
   }

   public static void b(Object[] var0) {
      double var1 = (Double)var0[0];
      double var3 = (Double)var0[1];
      double var5 = (Double)var0[2];
      dv_[] var7 = (dv_[])var0[3];
      long var8 = (Long)var0[4];
      var8 = a ^ var8;
      long var10 = var8 ^ 68218048080528L;
      long var12 = var8 ^ 38873704199756L;
      boolean var10000 = StringDecryptor.a("r", -1477843219544467802L, var8);
      int var15 = 0;
      boolean var14 = var10000;

      while (var15 < var7.length) {
         dv_ var17 = var7[var15];
         Object[] var10006 = new Object[]{null, null, null, var15};
         var10006[2] = var3;
         var10006[1] = var1;
         var10006[0] = var10;
         double var10001 = jj_.c(var10006);
         Object[] var10005 = new Object[]{null, null, null, var12};
         var10005[2] = var5;
         var10005[1] = var10001;
         var10005[0] = var17;
         a(var10005);
         var15++;
         if (!var14) {
            break;
         }
      }
   }
}
