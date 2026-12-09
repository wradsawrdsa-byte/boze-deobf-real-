package dev.boze.client;

public class dS {
   public static final dS Flat = new dS();
   public static final dS Tall = new dS();
   public static final dS Top = new dS();
   public static final dS Above = new dS();
   public static final dS Feet = new dS();
   public static final dS Head = new dS();
   public static final dS FlatCover = new dS();
   public static final dS DoubleTop = new dS();
   public static final dS DoubleHead = new dS();
   private static final dS[] a;
   private static final long b = 51836143926256L;

   private static dS[] a(Object[] var0) {
      // pseudo: var0[0];
      return new dS[]{Flat, Tall, Top, Above, Feet, Head, FlatCover, DoubleTop, DoubleHead};
   }

   static {
      long var20 = b ^ 86917710616064L;
      long var22 = var20 ^ 131044488107075L;
      a = a(new Object[]{var22});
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
