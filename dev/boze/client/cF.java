package dev.boze.client;

public class cF {
   public static final cF Vanilla = new cF();
   public static final cF Grim = new cF();
   public static final cF Motion = new cF();
   public static final cF Packet = new cF();
   public static final cF PacketSpam = new cF();
   public static final cF AirPlace = new cF();
   public static final cF Ghost = new cF();
   private static final cF[] a;
   private static final long b = 89597858554373L;

   private static cF[] a(Object[] var0) {
      // pseudo: var0[0];
      cF[] var10000 = new cF[0];
      var10000[0] = Vanilla;
      var10000[1] = Grim;
      var10000[2] = Motion;
      var10000[3] = Packet;
      var10000[4] = PacketSpam;
      var10000[5] = AirPlace;
      var10000[0] = Ghost;
      return var10000;
   }

   static {
      long var20 = b ^ 82812161613577L;
      long var22 = var20 ^ 104042133790203L;
      Object[] var10002 = new Object[]{var22};
      long var10001 = -322502684218554139L;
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
