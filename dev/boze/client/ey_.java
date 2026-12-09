package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;

public class ey_ extends ek_ {
   private static final long f = 22969825417714L;
   private static final Map i = new HashMap(13);

   public ey_() {
      super("commands", "Commands", "Shows all commands", new String[]{"help"});
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.executes(var0 -> {
         long var1x = f ^ 12496331972582L;
         long var3 = var1x ^ 31406023091264L;
         long var5 = var1x ^ 1621495114405L;
         ChatUtility.c(new Object[]{"Commands:", new Object[0], var3});
         Object[] var10000 = new Object[0];
         long var10001 = 4671211992403622485L;
         ChatUtility.l(new Object[]{Boze.a(var10000).a(new Object[0]).stream().map(ek_::a).toList(), var5});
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
