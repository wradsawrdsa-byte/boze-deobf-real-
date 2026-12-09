package dev.boze.client;

public class dl_ {
   public static final dl_ Off = new dl_();
   public static final dl_ Overlay = new dl_();
   public static final dl_ Text = new dl_();
   public static final dl_ Both = new dl_();
   public static final dl_ Hybrid = new dl_();
   private static final dl_[] a;

   private static dl_[] a(Object[] var0) {
      return new dl_[]{Off, Overlay, Text, Both, Hybrid};
   }

   static {
      long var9 = 65574760243070L ^ 15403182761569L;
      Object[] var10000 = new Object[0];
      long var10001 = -137517614320984594L;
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
