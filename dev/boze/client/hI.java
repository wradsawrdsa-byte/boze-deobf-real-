package dev.boze.client;

import dev.boze.api.addon.AddonModule;
import java.util.Objects;

public class hI extends hH {
   public final AddonModule h;

   public hI(iD var1, String var2, double var3, double var5, double var7, double var9, AddonModule var11) {
      this.h = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      // pseudo: var1[0];
      boolean var2 = (Boolean)var1[1];
      this.h.setOnlyWhileHolding(var2);
   }

   @Override
   public boolean e(Object[] var1) {
      // pseudo: var1[0];
      return this.h.isOnlyWhileHolding();
   }
}
