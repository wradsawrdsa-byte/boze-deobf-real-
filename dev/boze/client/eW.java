package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;

public class eW extends ek_ {
   private static final long f = 45684251215157L;
   private static final Map i = new HashMap(13);

   public eW() {
      super("lock", "Mode Lock", "Lock the current client mode", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.executes(var1x -> {
         long var2x = f ^ 134007182935276L;
         long var4 = var2x ^ 57322989175549L;
         long var6 = var2x ^ 91678497980370L;
         long var8 = var2x ^ 117051848563180L;
         lc_ var10000 = lc_.x;
         Object[] var10004 = new Object[]{null, var8};
         var10004[0] = true;
         long var10002 = -8702083976320077338L;
         var10000.c(var10004);
         var10004 = new Object[]{null, lc_.x, var6};
         var10004[0] = true;
         sY.d(var10004);
         lc_ var10001 = lc_.x;
         Object[] var10 = new Object[0];
         long var10003 = -8681743712455424078L;
         this.d(new Object[]{"Locked mode to (highlight)" + var10001.a(var10).name(), new Object[0], var4});
         return 1;
      });
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
