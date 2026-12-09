package dev.boze.client;

import dev.boze.client.mixin.LivingEntityAccessor;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class mH extends Module {
   public static final mH x = new mH();
   private static final long y = 55273020335362L;
   private static final Map B = new HashMap(13);

   private mH() {
      long var1 = y ^ 54581485908175L;
      long var3 = var1 ^ 127707296945153L;
      super("NoJumpDelay", "Removes the delay when jumping\nSome servers may have checks for this\nUse at your own risk\n", ModuleCategory.Misc, var3);
      this.p = true;
   }

   @EventHandler
   private void a(gt_ var1) {
      long var2 = y ^ 106863717079656L;
      long var4 = var2 ^ 16739196056434L;
      String var6 = b8.b();

      try {
         try {
            if (!r1.a(new Object[]{var4})) {
               return;
            }
         } catch (MatchException var7) {
            throw a(var7);
         }
      } catch (MatchException var8) {
         throw a(var8);
      }

      ((LivingEntityAccessor)l.player).setJumpCooldown(0);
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
