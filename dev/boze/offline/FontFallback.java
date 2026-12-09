package dev.boze.offline;

import java.io.InputStream;

public final class FontFallback {
   public static final byte[] TTF = load();

   private FontFallback() {
   }

   private static byte[] load() {
      try {
         InputStream var0 = FontFallback.class.getResourceAsStream("/assets/boze/fonts/icons.ttf");

         byte[] var1;
         try {
            if (var0 == null) {
               return new byte[0];
            }

            var1 = var0.readAllBytes();
         } catch (Throwable var4) {
            if (var0 != null) {
               try {
                  var0.close();
               } catch (Throwable var3) {
                  var4.addSuppressed(var3);
               }
            }

            throw var4;
         }

         var0.close();
         return var1;
      } catch (Throwable var5) {
         return new byte[0];
      }
   }
}
