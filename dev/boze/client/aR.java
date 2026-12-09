package dev.boze.client;

public class aR {
   public static final aR Off = new aR();
   public static final aR On = new aR();
   public static final aR Breaker = new aR();
   public static final aR Sequence = new aR();
   private static final aR[] a;

   private static aR[] a(Object[] var0) {
      return new aR[]{Off, On, Breaker, Sequence};
   }

   static {
      long var9 = 27352191429584L ^ 49399318613345L;
      Object[] var10000 = new Object[0];
      long var10001 = -2196955877275438296L;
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
