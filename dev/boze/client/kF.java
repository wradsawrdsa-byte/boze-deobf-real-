package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class kF extends kt_ {
   public static final kF Q = new kF();
   private final BooleanOption R;
   private static final long S = 35933047909393L;
   private static final Map W = new HashMap(13);

   public kF() {
      long var1 = S ^ 101810196036630L;
      long var3 = (var1 ^ 137851931523278L) >>> 16;
      int var5 = (int)((var1 ^ 137851931523278L) << 48 >>> 48);
      super(var3, "Saturation", "Shows your current saturation level\n", (char)var5);
      this.R = new BooleanOption("ShowPrefix", false, "Show prefix (Saturation)");
   }

   @Override
   public String d(Object[] var1) {
      long var2 = (Long)var1[0];

      try {
         int var10000 = this.R.a();
         if (var2 > 0L) {
            if (!var10000) {
               return "";
            }

            var10000 = 8287;
         }

         return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kF.d>";
      } catch (MatchException var4) {
         throw var4;
      }
   }

   @Override
   public String e(Object[] var1) {
      int var10000 = 23113;
      // pseudo: var1[0];
      return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kF.e>", l.player.getFoodData().getSaturationLevel());
   }

   private static String d(byte[] var0) {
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
