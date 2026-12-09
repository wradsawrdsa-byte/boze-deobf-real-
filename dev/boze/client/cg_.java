package dev.boze.client;

public class cg_ {
   public static final cg_ Off = new cg_();
   public static final cg_ Whitelist = new cg_();
   public static final cg_ Blacklist = new cg_();
   private static final cg_[] a;

   private static cg_[] a(Object[] var0) {
      return new cg_[]{Off, Whitelist, Blacklist};
   }

   static {
      long var9 = 103451500614498L ^ 733617214386L;
      Object[] var10000 = new Object[0];
      long var10001 = 5158460376548845280L;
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
