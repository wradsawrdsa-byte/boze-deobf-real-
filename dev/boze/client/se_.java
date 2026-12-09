package dev.boze.client;

public class se_ {
   public String a;
   public String b;
   public String c;
   public String d;
   public String e;
   public boolean f;
   private static final long g = 138781308433185L;

   public se_() {
   }

   public se_(String var1, String var2, String var3, String var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;

      try {
         if (this.a != null) {
            return true;
         }
      } catch (MatchException var4) {
         throw var4;
      }

      return false;
   }

   public static se_ a(Object[] var0) {
      String var1 = (String)var0[0];
      boolean var2 = (Boolean)var0[1];
      se_ var3 = new se_();
      var3.e = var1;
      var3.f = var2;
      return var3;
   }
}
