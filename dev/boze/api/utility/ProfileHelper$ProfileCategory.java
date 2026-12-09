package dev.boze.api.utility;

public class ProfileHelper$ProfileCategory {
   public static final ProfileHelper$ProfileCategory MAIN;
   public static final ProfileHelper$ProfileCategory VISUALS;
   public static final ProfileHelper$ProfileCategory BINDS;
   public static final ProfileHelper$ProfileCategory CLIENT;
   private static final ProfileHelper$ProfileCategory[] $VALUES;

   private static ProfileHelper$ProfileCategory[] $values() {
      return new ProfileHelper$ProfileCategory[]{MAIN, VISUALS, BINDS, CLIENT};
   }

   static {
      long var9 = 130796206390616L ^ 27755113472700L;
      long var10000 = -7333690151134558371L;
      if (!c()) {
         long var10001 = -7260337310159154089L;
         b(true);
      }

      MAIN = new ProfileHelper$ProfileCategory();
      VISUALS = new ProfileHelper$ProfileCategory();
      BINDS = new ProfileHelper$ProfileCategory();
      CLIENT = new ProfileHelper$ProfileCategory();
      $VALUES = $values();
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
