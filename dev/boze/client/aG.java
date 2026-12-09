package dev.boze.client;

public class aG {
   public static final aG IDLE = new aG();
   public static final aG SNEAKING = new aG();
   public static final aG UNSNEAK = new aG();
   private static final aG[] a;

   private static aG[] a(Object[] var0) {
      return new aG[]{IDLE, SNEAKING, UNSNEAK};
   }

   static {
      long var9 = 89552924391236L ^ 90799155651847L;
      Object[] var10000 = new Object[0];
      long var10001 = 1480805391454833377L;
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
