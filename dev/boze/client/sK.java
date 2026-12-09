package dev.boze.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.loader.impl.util.log.Log;
import net.fabricmc.loader.impl.util.log.LogCategory;

public class sK {
   private static List a = new ArrayList();
   private static final Map e = new HashMap(13);

   public static void a(Object[] var0) {
      Exception var1 = (Exception)var0[0];
      // pseudo: var0[1];
      Log.error(LogCategory.LOG, "Non-Fatal Error in mod Boze: ", var1);
      a.add(var1);
   }

   public static String a(Object[] var0) {
      String var1 = (String)var0[0];
      // pseudo: var0[1];
      Exception var4 = (Exception)var0[2];
      return "Fatal Error in mod Boze: " + var1 + "\nPlease open a ticket and report this to the developers.\n";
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
