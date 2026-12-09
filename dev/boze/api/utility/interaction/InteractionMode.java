package dev.boze.api.utility.interaction;

public class InteractionMode {
   public static final InteractionMode NCP;
   public static final InteractionMode Grim;

   private static InteractionMode[] $values() {
      return new InteractionMode[]{NCP, Grim};
   }

   static {
      long var9 = 37944966153314L ^ 2805111967534L;
      long var10000 = 5482412326730415264L;
      if (c() == 0) {
         long var10001 = 5482266120397051726L;
         b(74);
      }

      NCP = new InteractionMode();
      Grim = new InteractionMode();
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
