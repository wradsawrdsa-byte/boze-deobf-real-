package dev.boze.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class gS {
   private static final gS a = new gS();
   public GuiGraphicsExtractor b;
   public int c;
   public int d;
   public float e;
   private static final long f = 2768570438841L;

   public static gS a(Object[] var0) {
      GuiGraphicsExtractor var1 = (GuiGraphicsExtractor)var0[0];
      int var2 = (Integer)var0[1];
      int var5 = (Integer)var0[2];
      long var3 = (Long)var0[3];
      float var6 = (Float)var0[4];
      var3 = f ^ var3;
      a.b = var1;
      StringDecryptor.a("r", -8765163133233514050L, var3);
      a.c = var2;
      a.d = var5;

      try {
         a.e = var6;
         gS var10000 = a;
         if (!StringDecryptor.a("r", -8857786563125479514L, var3)) {
            StringDecryptor.a("r", new Module[4], -8859035835042633720L, var3);
         }

         return var10000;
      } catch (MatchException var8) {
         throw var8;
      }
   }
}
