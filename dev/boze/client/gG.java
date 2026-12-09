package dev.boze.client;

import net.minecraft.client.KeyMapping;

public class gG {
   private static final gG a = new gG();
   private KeyMapping b;
   private boolean c;
   private boolean d;

   public static gG a(Object[] var0) {
      KeyMapping var1 = (KeyMapping)var0[0];
      boolean var2 = (Boolean)var0[1];
      a.b = var1;
      a.c = var2;
      a.d = false;
      return a;
   }

   public KeyMapping a(Object[] var1) {
      return this.b;
   }

   public boolean a(Object[] var1) {
      return this.c;
   }

   public boolean b(Object[] var1) {
      return this.d;
   }

   public void a(Object[] var1) {
      boolean var2 = (Boolean)var1[0];
      this.c = var2;
      this.d = true;
   }
}
