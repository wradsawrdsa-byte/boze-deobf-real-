package dev.boze.client;

public class v__ {
   public static final v__ Strict;
   public static final v__ Count;
   public static final v__ Check;
   public static final v__ Off;
   private static final v__[] a;
   private static int[] b;

   private static v__[] a(Object[] var0) {
      return new v__[]{Strict, Count, Check, Off};
   }

   static {
      long var9 = 52020976289362L ^ 62038765748152L;
      long var10000 = 4361338648594486998L;
      if (b() != null) {
         int[] var11 = new int[3];
         long var10001 = 4338112278330964824L;
         b(var11);
      }

      Strict = new v__();
      Count = new v__();
      Check = new v__();
      Off = new v__();
      Object[] var12 = new Object[0];
      long var13 = 4379926314336522651L;
      a = a(var12);
   }

   public static void b(int[] var0) {
      b = var0;
   }

   public static int[] b() {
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
