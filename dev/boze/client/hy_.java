package dev.boze.client;

import java.util.Objects;

public class hy_ extends hq_ {
   public final qs_ g;

   public hy_(iU var1, String var2, double var3, double var5, double var7, double var9, qs_ var11) {
      this.g = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      // pseudo: var1[0];
      float var4 = (Float)var1[1];
      this.g.l = var4;
   }

   @Override
   public float a(Object[] var1) {
      return this.g.l;
   }

   @Override
   public float b(Object[] var1) {
      return -10.0F;
   }

   @Override
   public float c(Object[] var1) {
      return 10.0F;
   }

   @Override
   public float d(Object[] var1) {
      return 0.1F;
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      this.g.l = 0.0F;
   }
}
