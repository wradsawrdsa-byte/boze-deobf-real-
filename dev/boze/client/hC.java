package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class hC extends hB {
   public final qt_ g;
   private static final Map o = new HashMap(13);

   public hC(i4 var1, String var2, double var3, double var5, double var7, double var9, qt_ var11) {
      this.g = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.g.d = var2;
   }

   @Override
   public int a(Object[] var1) {
      return this.g.d;
   }

   @Override
   public int b(Object[] var1) {
      return 0;
   }

   @Override
   public int c(Object[] var1) {
      int var10000 = 21183;
      // pseudo: var1[0];
      return 255;
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      this.g.d = 255;
   }

   static {
      long var10000 = 113054752531590L;
   }
}
