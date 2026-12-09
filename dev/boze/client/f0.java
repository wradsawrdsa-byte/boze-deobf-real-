package dev.boze.client;

import net.minecraft.client.input.KeyEvent;

public class f0 extends Event {
   private static final f0 c = new f0();
   public int d;
   public int e;
   public KeyEvent f;
   public dJ g;

   public static f0 a(Object[] var0) {
      int var2 = (Integer)var0[0];
      int var3 = (Integer)var0[1];
      KeyEvent var4 = (KeyEvent)var0[2];
      dJ var1 = (dJ)var0[3];
      c.b(new Object[]{false});
      c.d = var2;
      c.e = var3;
      c.f = var4;
      c.g = var1;
      return c;
   }

   static {
      long var0 = 59957074663592L ^ 108848225242645L;
      String var10000 = "Hqegyb";
   }
}
