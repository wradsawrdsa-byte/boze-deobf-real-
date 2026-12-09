package dev.boze.client;

public class t__ {
   public static final t__ Ghost;
   public static final t__ Anarchy;
   public static final t__ Both;
   private static final t__[] a;

   private static t__[] a(Object[] var0) {
      return new t__[]{Ghost, Anarchy, Both};
   }

   static {
      long var9 = 10599079443432L ^ 128067716515470L;
      long var10000 = 8761104806389024207L;
      if (!c()) {
         long var10001 = 8923672709709997404L;
         b(true);
      }

      Ghost = new t__();
      Anarchy = new t__();
      Both = new t__();
      Object[] var11 = new Object[0];
      long var12 = 8668696842772153953L;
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
