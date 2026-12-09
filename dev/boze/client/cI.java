package dev.boze.client;

public class cI {
   public static final cI Off = new cI();
   public static final cI Vanilla = new cI();
   public static final cI Grim = new cI();
   public static final cI GrimOld = new cI();
   public static final cI WebTP = new cI();
   private static final cI[] a;

   private static cI[] a(Object[] var0) {
      return new cI[]{Off, Vanilla, Grim, GrimOld, WebTP};
   }

   static {
      long var9 = 139097843329443L ^ 49736440497226L;
      Object[] var10000 = new Object[0];
      long var10001 = 2888077450754000555L;
      a = a(var10000);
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
