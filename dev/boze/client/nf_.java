package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.Vec3;

public class nf_ extends Module {
   public static final nf_ x = new nf_();
   private static final long y = 87009072326594L;
   private static final Map B = new HashMap(13);

   private nf_() {
      long var1 = y ^ 109121355449801L;
      long var3 = var1 ^ 101000346330055L;
      super("HitBoxClip", "Prevents face-placing on 2 blocks if used in hole corner", ModuleCategory.Movement, var3);
   }

   @EventHandler
   public void a(RotationEvent var1) {
      long var2 = y ^ 105969375594981L;
      long var4 = var2 ^ 38841824996365L;
      String var6 = ct_.b();

      try {
         if (var1.a(new Object[0]) != RotationMode.NCP) {
            return;
         }
      } catch (MatchException var18) {
         throw a(var18);
      }

      Vec3 var7 = Vec3.atCenterOf(l.player.blockPosition());

      boolean var10000;
      label68: {
         label67: {
            try {
               if (var7.x - l.player.getX() > 0.0) {
                  break label67;
               }
            } catch (MatchException var17) {
               throw a(var17);
            }

            var10000 = false;
            break label68;
         }

         var10000 = true;
      }

      boolean var8 = var10000;

      label60: {
         label59: {
            try {
               if (var7.z - l.player.getZ() > 0.0) {
                  break label59;
               }
            } catch (MatchException var16) {
               throw a(var16);
            }

            var10000 = false;
            break label60;
         }

         var10000 = true;
      }

      boolean var9 = var10000;

      double var10001;
      int var10002;
      label52: {
         label51: {
            try {
               var20 = var7.x;
               var10001 = 0.20000000009497754;
               if (var8) {
                  break label51;
               }
            } catch (MatchException var15) {
               throw a(var15);
            }

            var10002 = 1;
            break label52;
         }

         var10002 = -1;
      }

      double var10 = var20 + var10001 * var10002;

      label44: {
         label43: {
            try {
               var21 = var7.z;
               var10001 = 0.2000000000949811;
               if (var9) {
                  break label43;
               }
            } catch (MatchException var14) {
               throw a(var14);
            }

            var10002 = 1;
            break label44;
         }

         var10002 = -1;
      }

      double var12 = var21 + var10001 * var10002;
      l.player.setPos(var10, l.player.getY(), var12);
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = false;
      this.n(var10004);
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
