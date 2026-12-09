package dev.boze.client;

public class al_ {
   public static final al_ Open = new al_(dS.Tall);
   public static final al_ Cover = new al_(dS.Top);
   public static final al_ Only = new al_(dS.Head);
   public final dS a;
   private static final al_[] b;

   al_(dS var3) {
      this.a = var3;
   }

   private static al_[] a(Object[] var0) {
      return new al_[]{Open, Cover, Only};
   }

   static {
      long var9 = 7784580743201L ^ 78596511738137L;
      Object[] var10000 = new Object[0];
      long var10001 = 3410257219255290198L;
      b = a(var10000);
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
