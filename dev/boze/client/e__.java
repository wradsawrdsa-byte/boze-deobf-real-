package dev.boze.client;

public class e__ {
   public static final e__ Normal;
   public static final e__ Vanilla;
   public static final e__ Dynamic;

   private static e__[] a(Object[] var0) {
      return new e__[]{Normal, Vanilla, Dynamic};
   }

   static {
      long var9 = 55200820971699L ^ 52673868063253L;
      long var10000 = -6047467061197083663L;
      if (b() != null) {
         String[] var11 = new String[5];
         long var10001 = -5787182679651379019L;
         b(var11);
      }

      Normal = new e__();
      Vanilla = new e__();
      Dynamic = new e__();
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
