package dev.boze.client;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

public class eQ extends ek_ {
   private static final Map i = new HashMap(13);

   public eQ() {
      super("hclip", "HClip", "Clips you forwards", new String[0]);
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      var2.then(
         a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eQ.c>", DoubleArgumentType.doubleArg()})
            .executes(
               var0 -> {
                  Vec3 var3 = Vec3.directionFromRotation(0.0F, l.player.getViewYRot(l.getDeltaTracker().getGameTimeDeltaPartialTick(true)))
                     .normalize()
                     .scale(var0.getArgument("distance", Double.class));
                  l.player.absSnapTo(l.player.getX() + var3.x, l.player.getY(), l.player.getZ() + var3.z);
                  return 1;
               }
            )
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
