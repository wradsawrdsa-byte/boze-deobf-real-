package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;

public class fz_ extends ek_ {
   private static final long f = 33257598470163L;
   private static final Map i = new HashMap(13);

   public fz_() {
      super("welcomer", "Welcomer", "Sets your welcomer text", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      var4.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fz_.c>"})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fz_.c>", StringArgumentType.greedyString()}).executes(var1x -> {
               long var2 = f ^ 41239750950290L;
               long var4x = var2 ^ 105485547255461L;
               String var6 = var1x.getArgument("text", String.class);
               k0.K.M.d(new Object[]{var6});
               this.d(new Object[]{"Welcomer text set to: " + var6, new Object[0], var4x});
               return 1;
            }))
      );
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
