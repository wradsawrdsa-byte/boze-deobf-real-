package dev.boze.client;

import java.util.Objects;

public class hQ extends hH {
   public final Module h;

   public hQ(i5 var1, String var2, double var3, double var5, double var7, double var9, Module var11) {
      this.h = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      long var2 = (Long)var1[0];
      boolean var4 = (Boolean)var1[1];
      StringDecryptor.a("ý", this.h, new Object[]{var4}, -2885493755818613370L, var2);
   }

   @Override
   public boolean e(Object[] var1) {
      long var2 = (Long)var1[0];
      return StringDecryptor.a("ý", this.h, 4265948874227806666L, var2);
   }
}
