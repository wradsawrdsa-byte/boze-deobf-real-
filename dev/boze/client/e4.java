package dev.boze.client;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public class e4 extends ek_ {
   private static final long f = 102839509881535L;
   private static final Map i = new HashMap(13);

   public e4() {
      super("paperclip", "PaperClip", "Teleports to specified location using paper clip exploit", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      var4.then(
         a(new Object[]{"X", DoubleArgumentType.doubleArg()})
            .then(a(new Object[]{"Y", DoubleArgumentType.doubleArg()}).then(a(new Object[]{"Z", DoubleArgumentType.doubleArg()}).executes(var0 -> {
               long var1x = f ^ 65140473834911L;
               long var3 = var1x ^ 55792128701873L;
               te_.c(
                  new Object[]{new Vec3(var0.getArgument("X", Double.class), var0.getArgument("Y", Double.class), var0.getArgument("Z", Double.class)), var3}
               );
               return 1;
            })))
      );
      var4.then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/e4.c>", fM.a(new Object[0])}).executes(var0 -> {
         long var1x = f ^ 68197762657407L;
         long var3 = var1x ^ 61049397343313L;
         long var5 = var1x ^ 133885000022268L;
         long var10000 = 8845195112697777321L;
         int var10 = eU.a();
         AbstractClientPlayer var8 = fM.a(new Object[]{var5, var0});
         int var7 = var10;

         label20: {
            try {
               var11 = var8;
               if (var7 == 0) {
                  break label20;
               }

               if (var8 == null) {
                  return 1;
               }
            } catch (MatchException var9) {
               long var10001 = 8792849673801455073L;
               throw a(var9);
            }

            var11 = var8;
         }

         te_.c(new Object[]{var11.position(), var3});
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
