package dev.boze.client;

public class d1 {
   public static final d1 NCP = new d1(sC.a, RotationMode.NCP, a__.Sequential);
   public static final d1 Grim = new d1(sv_.a, RotationMode.Grim, a__.Sequential);
   public static final d1 Ghost = new d1(st_.a, RotationMode.Grim, a__.Vanilla);
   public final sB ac;
   public final RotationMode interactMode;
   public final a__ type;
   private static final d1[] a = a(new Object[0]);

   d1(sB var3, RotationMode var4, a__ var5) {
      this.ac = var3;
      this.interactMode = var4;
      this.type = var5;
   }

   private static d1[] a(Object[] var0) {
      return new d1[]{NCP, Grim, Ghost};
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
