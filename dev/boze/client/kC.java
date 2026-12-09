package dev.boze.client;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class kC extends kt_ {
   public static final kC Q = new kC();
   private final DecimalFormat R;
   private static final long S = 53197948162544L;
   private static final Map W = new HashMap(13);

   public kC() {
      long var1 = S ^ 50778824392968L;
      long var3 = (var1 ^ 34197577201713L) >>> 16;
      int var5 = (int)((var1 ^ 34197577201713L) << 48 >>> 48);
      super(var3, "Pitch", "Shows your current pitch", (char)var5);
      this.R = new DecimalFormat("#.#");
   }

   @Override
   public String d(Object[] var1) {
      int var10000 = 7462;
      // pseudo: var1[0];
      return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kC.d>";
   }

   @Override
   public String e(Object[] var1) {
      // pseudo: var1[0];
      return this.R.format(l.player.getXRot());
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
