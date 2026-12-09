package dev.boze.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class o2 {
   private static final long a = 117983865125836L;

   public static Vec3 a(Object[] var0) {
      long var1 = (Long)var0[0];
      vx_ var3 = (vx_)var0[1];
      var1 = a ^ var1;
      double var4 = Math.toRadians(StringDecryptor.a("ý", var3, -7661863592988046591L, var1));
      double var6 = Math.toRadians(StringDecryptor.a("ý", var3, -7625077000478523522L, var1));
      double var8 = Math.cos(var6);
      return new Vec3(-Math.sin(var4) * var8, -Math.sin(var6), Math.cos(var4) * var8);
   }

   public static vx_ a(Object[] var0) {
      Vec3 var1 = (Vec3)var0[0];
      Vec3 var2 = var1.normalize();
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      return new vx_(Math.toDegrees(Math.atan2(-var2.x, var2.z)), Math.toDegrees(Math.atan2(-var2.y, var3)));
   }

   public static Vec3 b(Object[] var0) {
      vx_ var4 = (vx_)var0[0];
      long var2 = (Long)var0[1];
      Vec3 var1 = (Vec3)var0[2];
      var2 = a ^ var2;
      long var5 = var2 ^ 133564277416777L;
      return StringDecryptor.a("r", new Object[]{var5, var4}, 5621153312889565274L, var2).scale(1.5).add(var1);
   }

   public static Vec3 c(Object[] var0) {
      long var4 = (Long)var0[0];
      vx_ var2 = (vx_)var0[1];
      Vec3 var1 = (Vec3)var0[2];
      Vec3 var3 = (Vec3)var0[3];
      var4 = a ^ var4;
      long var6 = var4 ^ 59729384055537L;
      return StringDecryptor.a("r", new Object[]{var6, var2}, 1133242500878545378L, var4).add(var3).scale(1.5).add(var1);
   }

   public static Vec3 d(Object[] var0) {
      Vec3 var1 = (Vec3)var0[0];
      return var1.add(0.0, -0.03, 0.0).scale(0.9900000095367432);
   }

   public static Vec3 e(Object[] var0) {
      Vec3 var1 = (Vec3)var0[0];
      return var1.scale(1.0101010003706326).add(0.0, 0.03, 0.0);
   }

   public static Vec3 f(Object[] var0) {
      Vec3 var5 = (Vec3)var0[0];
      Vec3 var1 = (Vec3)var0[1];
      long var2 = (Long)var0[2];
      int var4 = (Integer)var0[3];
      var2 = a ^ var2;

      try {
         if (var4 <= 0) {
            return var5;
         }
      } catch (MatchException var14) {
         throw var14;
      }

      double var6 = 0.9900000095367432;
      double var8 = Math.pow(var6, var4);
      double var10 = var6 * (1.0 - var8) / (1.0 - var6);
      double var12 = var6 / (1.0 - var6) * (var4 - var10);
      return var5.add(var1.scale(var10)).add(0.0, -0.03 * var12, 0.0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static Vec3 g(Object[] var0) {
      Vec3 var4 = (Vec3)var0[0];
      long var1 = (Long)var0[1];
      int var3 = (Integer)var0[2];
      var1 = a ^ var1;
      boolean var10000 = StringDecryptor.a("r", 5081477394981283249L, var1);
      Vec3 var6 = var4;
      int var7 = 0;
      boolean var5 = var10000;

      label24:
      while (true) {
         if (var7 < var3) {
            var9 = StringDecryptor.a("r", new Object[]{var6}, 5170284045763564756L, var1);
            if (!var5) {
               break;
            }

            var6 = var9;
            var7++;
            if (var5) {
               continue;
            }
         }

         while (var1 < 0L) {
            if (var5) {
               continue label24;
            }
         }

         var9 = var6;
         break;
      }

      return var9;
   }

   public static double a(Object[] var0) {
      int var1 = (Integer)var0[0];
      return Math.max(0.0F, Math.min(0.3F, (var1 - 2) / 20.0F));
   }

   public static vr_ a(Object[] var0) {
      Vec3 var5 = (Vec3)var0[0];
      long var1 = (Long)var0[1];
      double var3 = (Double)var0[2];
      var1 = a ^ var1;
      double var6 = 0.15625;
      return StringDecryptor.a("ý", 
         new vr_(var5.x - var6, var5.y + -0.15, var5.z - var6, var5.x + var6, var5.y + -0.15 + 0.3125, var5.z + var6), var3, -6737042807108640813L, var1
      );
   }

   public static List a(Object[] var0) {
      Vec3 var5 = (Vec3)var0[0];
      Vec3 var4 = (Vec3)var0[1];
      long var1 = (Long)var0[2];
      int var3 = (Integer)var0[3];
      var1 = a ^ var1;
      ArrayList var7 = new ArrayList(var3 + 1);
      Vec3 var8 = var5;
      boolean var10000 = StringDecryptor.a("r", -6631634788140389479L, var1);
      Vec3 var9 = var4;
      var7.add(var8);
      boolean var6 = var10000;
      int var10 = 0;

      label34:
      while (var10 < var3) {
         var9 = StringDecryptor.a("r", new Object[]{var9}, -6830326787458681002L, var1);
         var8 = var8.add(var9);

         do {
            try {
               if (var1 >= 0L) {
                  if (var6) {
                     return var7;
                  }

                  var7.add(var8);
                  var10++;
               }

               if (!var6) {
                  continue label34;
               }
            } catch (MatchException var11) {
               throw var11;
            }
         } while (var1 < 0L);
         break;
      }

      return var7;
   }

   public static List b(Object[] var0) {
      Vec3 var3 = (Vec3)var0[0];
      Vec3 var4 = (Vec3)var0[1];
      int var5 = (Integer)var0[2];
      long var1 = (Long)var0[3];
      var1 = a ^ var1;
      ArrayList var7 = new ArrayList(var5 + 1);
      Vec3 var8 = var3;
      boolean var10000 = StringDecryptor.a("r", -2376504600580417686L, var1);
      var7.add(var8);
      int var9 = 0;
      boolean var6 = var10000;

      label34:
      while (var9 < var5) {
         var8 = var8.add(var4);

         do {
            try {
               if (var1 > 0L) {
                  if (var6) {
                     return var7;
                  }

                  var7.add(var8);
                  var9++;
               }

               if (!var6) {
                  continue label34;
               }
            } catch (MatchException var10) {
               throw var10;
            }
         } while (var1 <= 0L);
         break;
      }

      return var7;
   }
}
