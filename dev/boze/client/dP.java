package dev.boze.client;

public class dP {
   public static final dP Off = new dP(null, false);
   public static final dP Normal = new dP(dN.Normal, false);
   public static final dP Silent = new dP(dN.Silent, true);
   public static final dP Alt = new dP(dN.Alt, true);
   public final dN swapMode;
   public final boolean swapBack;
   private static final dP[] a = a(new Object[0]);

   dP(dN var3, boolean var4) {
      this.swapMode = var3;
      this.swapBack = var4;
   }

   private static dP[] a(Object[] var0) {
      return new dP[]{Off, Normal, Silent, Alt};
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
