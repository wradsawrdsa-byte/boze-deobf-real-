package dev.boze.client;

public class di_ {
   public static final di_ Off;
   public static final di_ Keep;
   public static final di_ Add;
   private static final di_[] a;

   private static di_[] a(Object[] var0) {
      return new di_[]{Off, Keep, Add};
   }

   static {
      long var9 = 45011312824929L ^ 2819537967963L;
      long var10000 = -3664904628417031809L;
      if (b() != 0) {
         long var10001 = -3586423152196788169L;
         b(25);
      }

      Off = new di_();
      Keep = new di_();
      Add = new di_();
      Object[] var11 = new Object[0];
      long var12 = -3589148528834659369L;
      a = a(var11);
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
