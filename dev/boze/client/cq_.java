package dev.boze.client;

public class cq_ {
   public static final cq_ Packet = new cq_();
   public static final cq_ PacketFloat = new cq_();
   public static final cq_ Hover = new cq_();
   public static final cq_ Motion = new cq_();
   public static final cq_ Flight = new cq_();
   private static final cq_[] a;

   private static cq_[] a(Object[] var0) {
      return new cq_[]{Packet, PacketFloat, Hover, Motion, Flight};
   }

   static {
      long var9 = 85423052478630L ^ 42471438878478L;
      Object[] var10000 = new Object[0];
      long var10001 = -2696801302409604826L;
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
