package dev.boze.client;

public class b8 {
   public static final b8 Off;
   public static final b8 Avg;
   public static final b8 Last;
   public static final b8 Min;
   private static final b8[] a;
   private static String b;

   private static b8[] a(Object[] var0) {
      return new b8[]{Off, Avg, Last, Min};
   }

   static {
      long var9 = 81335401845895L ^ 114784315192911L;
      long var10000 = 2736461259168507862L;
      if (b() == null) {
         long var10001 = 2625754387030555769L;
         b("fVnmK");
      }

      Off = new b8();
      Avg = new b8();
      Last = new b8();
      Min = new b8();
      Object[] var11 = new Object[0];
      long var12 = 2666050652237751747L;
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
