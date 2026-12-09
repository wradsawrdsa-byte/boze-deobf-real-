package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class kr_ extends kk_ {
   public static final kr_ U = new kr_();
   private final BooleanOption V;
   private static final long W = 61544305987253L;
   private static final Map ab = new HashMap(13);

   public kr_() {
      long var1 = W ^ 25940304021363L;
      long var3 = var1 ^ 136209054452690L;
      super("Motion", var3, "Graphs your speed");
      this.V = new BooleanOption("Vertical", true, "Graph y velocity");
   }

   @EventHandler
   public void a(RotationEvent var1) {
      long var2 = W ^ 55396661313137L;
      long var4 = var2 ^ 51590824047533L;
      String var6 = a6.b();

      try {
         if (var1.a(new Object[0]) == RotationMode.Grim) {
            return;
         }
      } catch (MatchException var16) {
         throw var16;
      }

      double var7 = l.player.getX() - l.player.xo;
      double var9 = l.player.getY() - l.player.yo;
      double var11;
      double var10000 = var11 = l.player.getZ() - l.player.zo;

      try {
         var17 = this;
      } catch (MatchException var15) {
         try {
            throw var10000;
         } catch (MatchException var14) {
            try {
               throw var10000;
            } catch (MatchException var13) {
               throw var13;
            }
         }
      }

      double var10001 = Math.sqrt(var7 * var7 + var11 * var11);
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var10001;
      var17.a(var10004);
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
