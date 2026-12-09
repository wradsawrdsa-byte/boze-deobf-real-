package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class qv_ {
   public final String a;
   public final qq_ b;
   public float c;
   public float d;
   private static final long f = 60776616061801L;
   private static final Map i = new HashMap(13);

   public qv_(qq_ var1, float var2, long var3, float var5) {
      this("_default", var1, var2, var5);
   }

   public qv_(String var1, qq_ var2, float var3, float var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public qv_ a(Object[] var1) {
      return new qv_(this.a, this.b, this.c, this.d);
   }

   public qv_ b(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      var4 = f ^ var4;
      long var6 = var4 ^ 18884358867553L;
      String var10002 = this.a + "_brighter_" + var2;
      qq_ var10003 = this.b;
      Object[] var10007 = new Object[]{null, var2};
      var10007[0] = var6;
      return new qv_(var10002, var10003.a(var10007), this.c, this.d);
   }

   public qv_ c(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      var4 = f ^ var4;
      long var6 = var4 ^ 47868033277957L;
      String var10002 = this.a + "_darker_" + var2;
      qq_ var10003 = this.b;
      Object[] var10007 = new Object[]{null, var2};
      var10007[0] = var6;
      return new qv_(var10002, var10003.b(var10007), this.c, this.d);
   }

   @Override
   public Object clone() {
      return this.a(new Object[0]);
   }

   static {
      long var9 = f ^ 131050646205988L;
      String[] var10000 = new String[5];
      long var10001 = -7430952132380226814L;
      b(var10000);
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
