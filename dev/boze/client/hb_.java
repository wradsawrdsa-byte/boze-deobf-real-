package dev.boze.client;

public class hb_ {
   public static final hb_ a = new hb_();
   private hc_ b;
   private boolean c = false;
   public boolean d = false;

   public static hb_ a(Object[] var0) {
      hc_ var1 = (hc_)var0[0];
      a.b = var1;
      a.c = false;
      a.d = false;
      return a;
   }

   public void a(Object[] var1) {
      hc_ var2 = (hc_)var1[0];
      this.b = var2;
      this.c = true;
   }

   public hc_ a(Object[] var1) {
      return this.b;
   }

   public boolean a(Object[] var1) {
      return this.c;
   }
}
