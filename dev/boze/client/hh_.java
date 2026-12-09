package dev.boze.client;

import java.util.Objects;

public class hh_ extends hf_ {
   public final Module h;

   public hh_(i5 var1, String var2, double var3, double var5, double var7, double var9, Module var11) {
      this.h = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void c(Object[] var1) {
      tl_ var2 = (tl_)var1[0];
      // pseudo: var1[1];
      this.h.i.c(new Object[]{var2});
   }

   @Override
   public tl_ a(Object[] var1) {
      // pseudo: var1[0];
      return this.h.i;
   }
}
