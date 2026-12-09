package dev.boze.client;

public class jT {
   public final boolean a;
   public final boolean b;
   public final float c;
   public final float d;
   public final Runnable e;

   public jT(float var1, float var2) {
      this.a = true;
      this.b = false;
      this.c = var1;
      this.d = var2;
      this.e = null;
   }

   public jT(float var1, float var2, boolean var3) {
      this.a = true;
      this.b = var3;
      this.c = var1;
      this.d = var2;
      this.e = null;
   }

   public jT(Runnable var1, float var2, float var3, boolean var4) {
      this.a = var4;
      this.b = false;
      this.c = var2;
      this.d = var3;
      this.e = var1;
   }

   public jT(j0 var1) {
      this(var1.a(new Object[0]), var1.a(new Object[0]), var1.b(new Object[0]), var1.a(new Object[0]));
   }
}
