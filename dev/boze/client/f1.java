package dev.boze.client;

import net.minecraft.client.input.MouseButtonInfo;

public class f1 extends Event {
   private static final f1 c = new f1();
   public int d;
   public MouseButtonInfo e;
   public dJ f;

   public static f1 a(Object[] var0) {
      int var1 = (Integer)var0[0];
      MouseButtonInfo var3 = (MouseButtonInfo)var0[1];
      dJ var2 = (dJ)var0[2];
      c.b(new Object[]{false});
      c.d = var1;
      c.e = var3;
      c.f = var2;
      return c;
   }
}
