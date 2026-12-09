package dev.boze.client;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class hA extends hz_ {
   public final qt_ i;
   private static final long m = 88632665683532L;
   private static final Map s = new HashMap(13);

   public hA(i4 var1, String var2, double var3, double var5, double var7, long var9, double var11, qt_ var13) {
      var9 = m ^ var9;
      long var14 = var9 ^ 76486530449941L;
      this.i = var13;
      Objects.requireNonNull(var1);
      super(var14, var2, var3, var5, var7, var11);
   }

   @Override
   public void b(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      long var6 = var2 ^ 133108638405517L;
      float[] var8 = Color.RGBtoHSB(this.i.d, this.i.e, this.i.f, null);
      double var10001 = var4 * 360.0;
      double var10002 = var8[1];
      Object[] var10005 = new Object[]{null, null, null, (double)var8[2]};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var6;
      int[] var9 = qw_.a(var10005);
      this.i.d = var9[0];
      this.i.e = var9[1];
      this.i.f = var9[2];
   }

   @Override
   public double a(Object[] var1) {
      float[] var2 = Color.RGBtoHSB(this.i.d, this.i.e, this.i.f, null);
      return var2[0];
   }

   @Override
   public double b(Object[] var1) {
      return 0.001;
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      this.i.d = 148;
      this.i.e = 123;
      this.i.f = 211;
   }
}
