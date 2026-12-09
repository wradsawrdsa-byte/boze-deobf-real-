package dev.boze.client;

public class bg_ {
   public static final bg_ None = new bg_();
   public static final bg_ Charged = new bg_();
   public static final bg_ Sneaking = new bg_();
   public static final bg_ Unsneaking = new bg_();
   public static final bg_ Protected = new bg_();
   private static final bg_[] a;

   private static bg_[] a(Object[] var0) {
      return new bg_[]{None, Charged, Sneaking, Unsneaking, Protected};
   }

   static {
      long var9 = 97735321872633L ^ 25120404401057L;
      Object[] var10000 = new Object[0];
      long var10001 = -8841257400382424724L;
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
