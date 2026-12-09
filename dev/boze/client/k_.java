package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class k_ extends Module {
   public static final k_ x = new k_();
   public final rM y;
   private static final long z = 36556581789529L;
   private static final Map C = new HashMap(13);

   public k_() {
      long var1 = z ^ 11786512156970L;
      long var3 = var1 ^ 101431800977343L;
      super("Macros", "Manage macros", ModuleCategory.Client, var3);
      this.y = new rM("Manage", "Manage macros");
      Object[] var10003 = new Object[]{(Supplier<iw_>)() -> {
         long var1x = z ^ 23051825799595L;
         long var3x = var1x ^ 103246876575810L;
         return new iX(var3x, this.y);
      }};
      long var10002 = -7994144938976016135L;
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
