package dev.boze.client;

import net.minecraft.client.gui.screens.Screen;

public class r2 implements MinecraftAccess {
   public static int a;
   public static float b;
   public static float c;
   public static boolean d;
   public static boolean e;
   public static boolean f = false;
   public static float g;
   public static float h;
   public static float i;
   public static float j;
   public static float k;
   public static float m;
   public static float n;
   public static float o;
   public static boolean p = false;
   public static boolean q = false;
   public static Screen r = null;
   public static boolean s = false;
   private static final long t = 41239819987717L;

   public static boolean a(Object[] var0) {
      Object var3 = var0[0];
      long var1 = (Long)var0[1];
      var1 = t ^ var1;
      String[] var4 = StringDecryptor.a("r", -6107590252447518528L, var1);

      Screen var10000;
      label27: {
         try {
            var10000 = r;
            if (var4 != null) {
               break label27;
            }

            if (r == null) {
               return false;
            }
         } catch (MatchException var6) {
            throw var6;
         }

         var10000 = r;
      }

      try {
         if (var10000 == var3) {
            return true;
         }
      } catch (MatchException var5) {
         throw var5;
      }

      return false;
   }
}
