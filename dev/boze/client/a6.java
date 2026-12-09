package dev.boze.client;

public class a6 {
   public static final a6 Tick;
   public static final a6 Second;
   private static final a6[] a;
   private static String b;

   private static a6[] a(Object[] var0) {
      return new a6[]{Tick, Second};
   }

   static {
      long var9 = 35710869773974L ^ 46649660058703L;
      long var10000 = -5252750691293980114L;
      if (b() != null) {
         long var10001 = -5357984511615123522L;
         b("KwAh7");
      }

      Tick = new a6();
      Second = new a6();
      Object[] var11 = new Object[0];
      long var12 = -5462311942117621970L;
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
