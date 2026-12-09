package dev.boze.client;

public class aD {
   public static final aD Off = new aD();
   public static final aD Auto = new aD();
   public static final aD Force = new aD();
   private static final aD[] a;

   private static aD[] a(Object[] var0) {
      return new aD[]{Off, Auto, Force};
   }

   static {
      long var9 = 130788309417868L ^ 132807055521274L;
      Object[] var10000 = new Object[0];
      long var10001 = 1128342444742935177L;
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
