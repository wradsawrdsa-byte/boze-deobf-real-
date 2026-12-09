package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class kA extends kt_ {
   public static final kA Q = new kA();
   private final BooleanOption R;
   private final BooleanOption S;
   private static final long T = 22677611056333L;
   private static final Map ab = new HashMap(13);

   public kA() {
      long var1 = T ^ 138330120513226L;
      long var3 = (var1 ^ 114596307616462L) >>> 16;
      int var5 = (int)((var1 ^ 114596307616462L) << 48 >>> 48);
      super(var3, "Hunger", "Shows your current hunger level\n", (char)var5);
      this.R = new BooleanOption("ShowPrefix", false, "Show prefix (Hunger)");
      this.S = new BooleanOption("SatWhenFull", false, "Show saturation when hunger is full");
   }

   @Override
   public String d(Object[] var1) {
      long var2 = (Long)var1[0];

      try {
         int var10000 = this.R.a();
         if (var2 > 0L) {
            if (!var10000) {
               return "";
            }

            var10000 = 4043;
         }

         return "<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.d>";
      } catch (MatchException var4) {
         throw var4;
      }
   }

   @Override
   public String e(Object[] var1) {
      long var2 = (Long)var1[0];
      String var10000 = StringDecryptor.a("r", 7837117928830858950L, var2);
      float var5 = l.player.getFoodData().getFoodLevel();
      String var4 = var10000;

      label42: {
         label41: {
            try {
               var10 = l.player.getFoodData().needsFood();
               if (var4 == null) {
                  break label42;
               }

               if (!var10) {
                  break label41;
               }
            } catch (MatchException var9) {
               throw var9;
            }

            var10 = false;
            break label42;
         }

         var10 = true;
      }

      boolean var6 = var10;

      label31: {
         try {
            var11 = this.S.a();
            if (var4 == null) {
               break label31;
            }

            if (!var11) {
               return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.e>", var5);
            }
         } catch (MatchException var8) {
            throw var8;
         }

         var11 = var6;
      }

      if (var11) {
         float var7 = var5 + l.player.getFoodData().getSaturationLevel();
         return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.e>", var7);
      } else {
         return String.format("<UNRESOLVED_ZKM_STRING:dev/boze/client/kA.e>", var5);
      }
   }

   private static String d(byte[] var0) {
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
