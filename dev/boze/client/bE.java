package dev.boze.client;

public class bE {
   public static final bE Off = new bE();
   public static final bE Jitter = new bE();
   public static final bE FOVJitter = new bE();
   public static final bE Random = new bE();
   public static final bE Lock = new bE();
   public static final bE Offset = new bE();
   public static final bE Stare = new bE();
   public static final bE Spin = new bE();
   private static final bE[] a;
   private static final long b = 60778125544981L;

   private static bE[] a(Object[] var0) {
      // pseudo: var0[0];
      bE[] var10000 = new bE[0];
      var10000[0] = Off;
      var10000[1] = Jitter;
      var10000[2] = FOVJitter;
      var10000[3] = Random;
      var10000[4] = Lock;
      var10000[5] = Offset;
      var10000[0] = Stare;
      var10000[0] = Spin;
      return var10000;
   }

   static {
      long var20 = b ^ 91273620119574L;
      long var22 = var20 ^ 133478524439874L;
      Object[] var10002 = new Object[]{var22};
      long var10001 = 2921765919105793771L;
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
