package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class mD extends Module {
   public static final mD x = new mD();
   public final BooleanOption y;
   public final BooleanOption z;
   public final FloatOption A;
   public final ModeOption B;
   private static final long C = 125544029585633L;
   private static final Map F = new HashMap(13);

   public mD() {
      long var1 = C ^ 65456381479492L;
      long var3 = var1 ^ 68588172970857L;
      super("MiningTweaks", "Various tweaks for mining", ModuleCategory.Misc, var3);
      this.y = new BooleanOption("NoMineDelay", false, "Remove the delay between mining blocks");
      this.z = new BooleanOption("NoDesync", true, "Don't set block to air client-side when done mining\nAwait server's air packet\n");
      this.A = new FloatOption("Speed", 1.0F, 0.1F, 10.0F, 0.1F, "Mining speed modifier (SpeedMine)");
      this.B = new ModeOption("TPSSync", b8.Off, "Sync speed to tick rate");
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
