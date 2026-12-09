package dev.boze.client;

public class dz_ {
   public static final dz_ Off;
   public static final dz_ Full;
   public static final dz_ Line;
   private static final dz_[] a;

   private static dz_[] a(Object[] var0) {
      return new dz_[]{Off, Full, Line};
   }

   static {
      long var9 = 114842370954966L ^ 63966801037755L;
      if (b() == null) {
      }

      Off = new dz_();
      Full = new dz_();
      Line = new dz_();
      a = a(new Object[0]);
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
