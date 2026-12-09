package dev.boze.client;

public class cH {
   public static final cH Off = new cH();
   public static final cH On = new cH();
   public static final cH GrimV3 = new cH();
   public static final cH GrimV3Old = new cH();
   public static final cH NCP = new cH();
   public static final cH NCPStrict = new cH();
   public static final cH GrimV2 = new cH();
   public static final cH GrimV2Old = new cH();
   public static final cH Blink = new cH();
   private static final cH[] a;
   private static final long b = 64112749134400L;

   private static cH[] a(Object[] var0) {
      // pseudo: var0[0];
      cH[] var10000 = new cH[0];
      var10000[0] = Off;
      var10000[1] = On;
      var10000[2] = GrimV3;
      var10000[3] = GrimV3Old;
      var10000[4] = NCP;
      var10000[5] = NCPStrict;
      var10000[0] = GrimV2;
      var10000[0] = GrimV2Old;
      var10000[0] = Blink;
      return var10000;
   }

   static {
      long var20 = b ^ 33231903724449L;
      long var22 = var20 ^ 119686461824118L;
      Object[] var10002 = new Object[]{var22};
      long var10001 = 6297583588596524963L;
      a = a(var10002);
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
