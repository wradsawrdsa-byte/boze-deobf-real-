package dev.boze.client;

import java.awt.Color;
import java.util.Objects;

public class hG extends hF {
   public final qt_ g;

   public hG(i4 var1, String var2, double var3, double var5, double var7, double var9, qt_ var11) {
      this.g = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public float[] a(Object[] var1) {
      return Color.RGBtoHSB(this.g.d, this.g.e, this.g.f, null);
   }

   @Override
   public void b(Object[] var1) {
      float var5 = (Float)var1[0];
      long var2 = (Long)var1[1];
      float var6 = (Float)var1[2];
      float var4 = (Float)var1[3];
      long var7 = var2 ^ 81380549068216L;
      double var10001 = var5 * 360.0;
      double var10002 = var6;
      Object[] var10005 = new Object[]{null, null, null, (double)var4};
      var10005[2] = var10002;
      var10005[1] = var10001;
      var10005[0] = var7;
      int[] var9 = qw_.a(var10005);
      this.g.d = var9[0];
      this.g.e = var9[1];
      this.g.f = var9[2];
   }
}
