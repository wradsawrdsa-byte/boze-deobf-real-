package dev.boze.client;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class gp_ extends go_ {
   private static final gp_ h = new gp_();
   private static final long i = 90124113504606L;

   public static gp_ a(Object[] var0) {
      BlockPos var6 = (BlockPos)var0[0];
      Direction var4 = (Direction)var0[1];
      int var1 = (Integer)var0[2];
      long var2 = (Long)var0[3];
      float var5 = (Float)var0[4];
      var2 = i ^ var2;
      h.c = var6;
      h.d = var4;
      h.e = var1;
      int var10000 = StringDecryptor.a("r", -1129555721700718302L, var2);
      h.f = var5;
      int var7 = var10000;

      try {
         h.b(new Object[]{false});
         gp_ var11 = h;
         if (!StringDecryptor.a("r", -682664440089934798L, var2)) {
            StringDecryptor.a("r", ++var7, -690370938601884600L, var2);
         }

         return var11;
      } catch (MatchException var8) {
         throw var8;
      }
   }
}
