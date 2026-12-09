package dev.boze.client;

public class be_ {
   public static final be_ Any = new be_();
   public static final be_ Anchor = new be_();
   public static final be_ Totem = new be_();
   public static final be_ Gapple = new be_();
   public static final be_ Crystal = new be_();
   public static final be_ Sword = new be_();
   public static final be_ Slot = new be_();
   private static final be_[] a;
   private static final long b = 10921306802073L;

   private static be_[] a(Object[] var0) {
      // pseudo: var0[0];
      be_[] var10000 = new be_[0];
      var10000[0] = Any;
      var10000[1] = Anchor;
      var10000[2] = Totem;
      var10000[3] = Gapple;
      var10000[4] = Crystal;
      var10000[5] = Sword;
      var10000[0] = Slot;
      return var10000;
   }

   static {
      long var20 = b ^ 103261781783398L;
      long var22 = var20 ^ 21218321720443L;
      Object[] var10002 = new Object[]{var22};
      long var10001 = -5485445131069230088L;
      a = a(var10002);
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
