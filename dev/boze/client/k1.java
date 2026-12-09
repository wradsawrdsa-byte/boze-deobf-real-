package dev.boze.client;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class k1 extends Module {
   public static final k1 x = new k1();
   public final ro_ y;
   private static final long z = 41706819267944L;
   private static final Map C = new HashMap(13);

   public k1() {
      long var1 = z ^ 112629455807930L;
      long var3 = (var1 ^ 136034267379690L) >>> 32;
      int var5 = (int)((var1 ^ 136034267379690L) << 32 >>> 32);
      long var6 = var1 ^ 57476932831518L;
      super("Accounts", "Manage alts", ModuleCategory.Client, var6);
      this.y = new ro_("Alts", "Manage alts", var3, var5);
      Object[] var10003 = new Object[]{(Supplier<iw_>)() -> {
         long var1x = z ^ 82692162936953L;
         long var3x = var1x ^ 49659630206770L;
         return new iM(var3x, this.y);
      }};
      long var10002 = -3481705212186175912L;
      this.i(var10003);
   }

   @Override
   public boolean n(Object[] var1) {
      // pseudo: var1[0];
      // pseudo: var1[1];
      return false;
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
