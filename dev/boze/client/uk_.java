package dev.boze.client;

public final class uk_ {
   private final Object a;
   private final Object b;
   private static final long c = 17897550039191L;

   public uk_(Object var1, Object var2) {
      this.a = var1;
      this.b = var2;
   }

   public boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 38937817280340L;
      return uj_.a(new Object[]{this.a, var4});
   }

   public boolean b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 80555454549032L;
      return uj_.a(new Object[]{this.b, var4});
   }
}
