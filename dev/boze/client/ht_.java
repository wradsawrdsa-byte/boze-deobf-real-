package dev.boze.client;

import java.util.Objects;

public class ht_ extends hq_ {
   public final qr_ g;

   public ht_(iN var1, String var2, double var3, double var5, double var7, double var9, qr_ var11) {
      this.g = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      // pseudo: var1[0];
      float var2 = (Float)var1[1];
      this.g.g = var2;
   }

   @Override
   public float a(Object[] var1) {
      return this.g.g;
   }

   @Override
   public float b(Object[] var1) {
      return 0.01F;
   }

   @Override
   public float c(Object[] var1) {
      return 1.0F;
   }

   @Override
   public float d(Object[] var1) {
      return 0.01F;
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      this.g.g = 0.1F;
   }
}
