package dev.boze.client;

public interface q6 {
   long t = 77559524965828L;

   static q6 a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = t ^ var1;
      long var3 = var1 ^ 94807487548865L;

      try {
         if (p_.a(new Object[0])) {
            return p_.a(new Object[0]);
         }
      } catch (MatchException var5) {
         throw var5;
      }

      return p_.a(new Object[]{var3});
   }

   static q6 b(Object[] var0) {
      du_ var3 = (du_)var0[0];
      long var1 = (Long)var0[1];
      var1 = t ^ var1;
      long var4 = var1 ^ 74006700093749L;
      du_ var6 = p_.a(new Object[0]);

      q6 var10000;
      label17: {
         try {
            p_.a(new Object[]{var3});
            if (p_.a(new Object[0])) {
               var10000 = p_.a(new Object[0]);
               break label17;
            }
         } catch (MatchException var8) {
            throw var8;
         }

         var10000 = p_.a(new Object[]{var4});
      }

      q6 var7 = var10000;
      p_.a(new Object[]{var6});
      return var7;
   }

   void h(Object[] var1);

   void i(Object[] var1);

   default void j(Object[] var1) {
      double var3 = (Double)var1[0];
      boolean var2 = (Boolean)var1[1];
      long var5 = (Long)var1[2];
      var5 = t ^ var5;
      long var7 = var5 ^ 112899254458154L;
      Object[] var10006 = new Object[]{null, null, null, false};
      var10006[2] = var2;
      var10006[1] = var3;
      var10006[0] = var7;
      this.i(var10006);
   }

   default void k(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      var4 = t ^ var4;
      long var6 = var4 ^ 127893468246889L;
      Object[] var10006 = new Object[]{null, null, null, false};
      var10006[2] = false;
      var10006[1] = var2;
      var10006[0] = var6;
      this.i(var10006);
   }

   default void l(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = t ^ var2;
      long var4 = var2 ^ 47615199527429L;
      Object[] var10006 = new Object[]{null, null, null, false};
      var10006[2] = false;
      var10006[1] = 1.0;
      var10006[0] = var4;
      this.i(var10006);
   }

   double c(Object[] var1);

   void m(Object[] var1);

   double d(Object[] var1);

   default double e(Object[] var1) {
      long var3 = (Long)var1[0];
      String var5 = (String)var1[1];
      boolean var2 = (Boolean)var1[2];
      var3 = t ^ var3;
      long var6 = var3 ^ 126408730560569L;
      int var10003 = var5.length();
      Object[] var10006 = new Object[]{null, null, null, var2};
      var10006[2] = var10003;
      var10006[1] = var6;
      var10006[0] = var5;
      return this.d(var10006);
   }

   default double f(Object[] var1) {
      long var3 = (Long)var1[0];
      String var2 = (String)var1[1];
      var3 = t ^ var3;
      long var5 = var3 ^ 59959459893955L;
      int var10003 = var2.length();
      Object[] var10006 = new Object[]{null, null, null, false};
      var10006[2] = var10003;
      var10006[1] = var5;
      var10006[0] = var2;
      return this.d(var10006);
   }

   double g(Object[] var1);

   default double h(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = t ^ var2;
      long var4 = var2 ^ 52598436019767L;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = false;
      return this.g(var10004);
   }

   double i(Object[] var1);

   default double j(Object[] var1) {
      String var4 = (String)var1[0];
      double var6 = (Double)var1[1];
      double var8 = (Double)var1[2];
      qv_ var5 = (qv_)var1[3];
      long var2 = (Long)var1[4];
      var2 = t ^ var2;
      long var10 = var2 ^ 83813906186966L;
      Object[] var10008 = new Object[]{null, null, null, null, var5, q1.a};
      var10008[3] = var8;
      var10008[2] = var6;
      var10008[1] = var4;
      var10008[0] = var10;
      return this.i(var10008);
   }

   default void n(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = t ^ var2;
      long var4 = var2 ^ 56384366474808L;
      this.o(new Object[]{null, var4});
   }

   void o(Object[] var1);
}
