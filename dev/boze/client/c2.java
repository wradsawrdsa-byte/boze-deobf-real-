package dev.boze.client;

public class c2 {
   public static final c2 On;
   public static final c2 Off;
   public static final c2 Strict;
   private static final c2[] a;
   private static String b;

   private static c2[] a(Object[] var0) {
      return new c2[]{On, Off, Strict};
   }

   static {
      long var9 = 4361316586467L ^ 32148690523313L;
      long var10000 = -9136450489411566802L;
      if (b() != null) {
         long var10001 = -9006491871255924495L;
         b("El2NU");
      }

      On = new c2();
      Off = new c2();
      Strict = new c2();
      Object[] var11 = new Object[0];
      long var12 = -9002701195100783432L;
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
