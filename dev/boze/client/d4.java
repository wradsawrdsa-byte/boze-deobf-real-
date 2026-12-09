package dev.boze.client;

public class d4 {
   public static final d4 UNCHECKED = new d4();
   public static final d4 CHECKING = new d4();
   public static final d4 DEAD = new d4();
   public static final d4 ALIVE = new d4();
   private static final d4[] a = a(new Object[0]);
   private static final long b = 15548712486539L;

   public qv_ a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         switch (this.ordinal()) {
            case 0:
            case 1:
               return qx_.c;
            case 2:
               return qx_.f;
            case 3:
               return qx_.g;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw var4;
      }
   }

   private static d4[] a(Object[] var0) {
      return new d4[]{UNCHECKED, CHECKING, DEAD, ALIVE};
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
