package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class kp_ extends kk_ {
   public static final kp_ U = new kp_();
   private static final long V = 58773770362385L;
   private static final Map Y = new HashMap(13);

   public kp_() {
      long var1 = V ^ 130155179820515L;
      long var3 = var1 ^ 78559001029557L;
      long var5 = var1 ^ 27054944557542L;
      super("Health", var5, "Graphs your health");
      this.K.a(new Object[]{var3, true});
   }

   @EventHandler
   public void a(RotationEvent var1) {
      long var2 = V ^ 66501915979978L;
      String var6 = a6.b();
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
