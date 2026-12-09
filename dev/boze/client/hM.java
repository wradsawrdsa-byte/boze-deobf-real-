package dev.boze.client;

import java.util.Objects;

public class hM extends hH {
   public final qr_ h;

   public hM(iN var1, String var2, double var3, double var5, double var7, double var9, qr_ var11) {
      this.h = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      // pseudo: var1[0];
      boolean var4 = (Boolean)var1[1];
      this.h.f = var4;
   }

   @Override
   public boolean e(Object[] var1) {
      // pseudo: var1[0];
      return this.h.f;
   }
}
