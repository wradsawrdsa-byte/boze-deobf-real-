package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class lS extends Module {
   public static final lS x = new lS();
   private static final long y = 79093632174973L;
   private static final Map B = new HashMap(13);

   private lS() {
      long var1 = y ^ 6480847290197L;
      long var3 = var1 ^ 59153678333412L;
      super(
         "AntiTrack",
         "Prevents servers from tracking you across accounts/IPs\nBy using a new cache directory for each account\nThis makes it harder for servers to track you across different accounts/IPs\n",
         ModuleCategory.Legit,
         var3
      );
   }

   private static String b(byte[] var0) {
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
