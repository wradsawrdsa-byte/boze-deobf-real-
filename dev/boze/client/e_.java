package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class e_ extends ek_ {
   private static final long f = 22497456762361L;
   private static final Map i = new HashMap(13);

   public e_() {
      super("preview", "Preview", "Try a shared config/preset without saving it", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e_.c>", StringArgumentType.greedyString()}).executes(var0 -> {
         long var1x = f ^ 74352353672200L;
         long var3 = var1x ^ 73233828752595L;
         String var5 = var0.getArgument("codes", String.class);
         sT.a.a(new Object[]{var3, Arrays.asList(var5.trim().split("\\s+"))});
         return 1;
      }));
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
