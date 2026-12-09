package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class lf_ extends Module {
   public static final lf_ x = new lf_();
   public final rS y;
   private static final long z = 100597842347278L;
   private static final Map C = new HashMap(13);

   public lf_() {
      long var1 = z ^ 71561852117601L;
      long var3 = var1 ^ 120589173204643L;
      super("Proxies", "Route your connection through SOCKS5 proxies", ModuleCategory.Client, var3);
      this.y = new rS("Manage", "Manage SOCKS5 proxies");
      Object[] var10003 = new Object[]{(Supplier<iw_>)() -> {
         long var1x = z ^ 68701857989695L;
         long var3x = var1x ^ 55453636769328L;
         return new iZ(this.y, var3x);
      }};
      long var10002 = -2300452770194687515L;
      this.i(var10003);
   }

   @Override
   public boolean n(Object[] var1) {
      // pseudo: var1[0];
      // pseudo: var1[1];
      return false;
   }

   private static String b(byte[] var0) {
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
