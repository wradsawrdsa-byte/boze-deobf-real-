package dev.boze.client;

import java.util.Objects;

public class hR extends hH {
   public final Module h;

   public hR(i5 var1, String var2, double var3, double var5, double var7, double var9, Module var11) {
      this.h = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      long var3 = (Long)var1[0];
      boolean var2 = (Boolean)var1[1];
      StringDecryptor.a("ý", this.h, new Object[]{var2}, -3021861785065987987L, var3);
   }

   @Override
   public boolean e(Object[] var1) {
      long var2 = (Long)var1[0];
      return StringDecryptor.a("ý", this.h, new Object[0], 4135910557301765901L, var2);
   }
}
