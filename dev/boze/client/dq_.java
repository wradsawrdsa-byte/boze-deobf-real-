package dev.boze.client;

public class dq_ {
   public static final dq_ Off;
   public static final dq_ Players;
   public static final dq_ Living;
   public static final dq_ All;
   private static final dq_[] a;

   private static dq_[] a(Object[] var0) {
      return new dq_[]{Off, Players, Living, All};
   }

   static {
      long var9 = 71677895061970L ^ 134015722671205L;
      long var10000 = 8933369306754033463L;
      if (b() == 0) {
         long var10001 = 8698830886384230140L;
         b(31);
      }

      Off = new dq_();
      Players = new dq_();
      Living = new dq_();
      All = new dq_();
      Object[] var11 = new Object[0];
      long var12 = 9102107027871259515L;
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
