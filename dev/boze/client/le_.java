package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class le_ extends Module {
   public static final le_ x = new le_();
   public final rR y;
   public final rR z;
   public final rR A;
   public final rR B;
   public final rK C;
   private static final long D = 9665951135871L;
   private static final Map G = new HashMap(13);

   public le_() {
      long var1 = D ^ 116431614130639L;
      long var3 = var1 ^ 25190187565180L;
      super("Configs", "Config system", ModuleCategory.Client, var3);
      this.y = new rR(
         sY.b, "v2.main.", "Main", "v2.main.default", "Main config\nEverything apart from:\n - Render options and binds\n - Render/Client categories\n"
      );
      this.z = new rR(
         sY.c,
         "v2.visuals.",
         "Visuals",
         "v2.visuals.default",
         "Visuals config\n - All modules in Render category\n - All render options in all modules\n - Gui and HUD\n"
      );
      this.A = new rR(sY.d, "v2.binds.", "Binds", "v2.binds.default", "Binds config\nAll binds\n");
      this.B = new rR(sY.e, "v2.client.", "Client", "v2.client.default", "Client config\nAll modules in Client category\nApart from Gui/HUD/Options\n");
      this.C = new rK("Legacy", "Legacy (1.0) configs\nSelecting one will migrate it, splitting it into 4 categories\n", sY::a);
      Object[] var10001 = new Object[0];
      long var10002 = 5008781162709330980L;
      this.h(var10001);
   }

   @Override
   public boolean n(Object[] var1) {
      // pseudo: var1[0];
      // pseudo: var1[1];
      return false;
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
