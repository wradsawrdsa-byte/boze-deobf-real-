package dev.boze.client;

public class ct_ {
   public static final ct_ Key;
   public static final ct_ Input;
   public static final ct_ Baritone;
   private static final ct_[] a;
   private static String b;

   private static ct_[] a(Object[] var0) {
      return new ct_[]{Key, Input, Baritone};
   }

   static {
      long var9 = 118076351388519L ^ 74310281324550L;
      long var10000 = -788226113581180161L;
      if (b() == null) {
         long var10001 = -587904669152014366L;
         b("tQ5yoc");
      }

      Key = new ct_();
      Input = new ct_();
      Baritone = new ct_();
      Object[] var11 = new Object[0];
      long var12 = -864388660917552109L;
      a = a(var11);
   }

   public static void b(String var0) {
      b = var0;
   }

   public static String b() {
      return b;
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
