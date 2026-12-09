package dev.boze.client;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.AbstractClientPlayer;

public class ft_ extends ek_ {
   private static final long f = 20618964179516L;
   private static final Map i = new HashMap(13);

   public ft_() {
      super("tp", "TP", "Teleports to specified location", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      var4.then(
         a(new Object[]{"X", DoubleArgumentType.doubleArg()})
            .then(a(new Object[]{"Y", DoubleArgumentType.doubleArg()}).then(a(new Object[]{"Z", DoubleArgumentType.doubleArg()}).executes(var0 -> {
               l.player.setPos(var0.getArgument("X", Double.class), var0.getArgument("Y", Double.class), var0.getArgument("Z", Double.class));
               return 1;
            })))
      );
      var4.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ft_.c>", fM.a(new Object[0])}).executes(var1x -> {
         long var2 = f ^ 128736178762927L;
         long var4x = var2 ^ 653449722477L;
         long var6 = var2 ^ 138122675284143L;

         try {
            AbstractClientPlayer var8 = fM.a(new Object[]{var6, var1x});

            try {
               if (var8 != null) {
                  l.player.setPos(var8.position());
               }
            } catch (Exception var9) {
               long var10001 = 7754059069543858094L;
               throw a(var9);
            }
         } catch (Exception var10) {
            this.f(new Object[]{"Couldn't find player", new Object[0], var4x});
         }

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
