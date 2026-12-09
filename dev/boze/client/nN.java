package dev.boze.client;

import java.util.HashMap;
import java.util.Map;

public class nN extends Module {
   public static final nN x = new nN();
   public final BooleanOption y;
   public final IntOption z;
   public final BooleanOption A;
   public final IntOption B;
   public final FloatOption C;
   public final BooleanOption D;
   public final BooleanOption E;
   public final BooleanOption F;
   public final BooleanOption G;
   public final BooleanOption H;
   public final BooleanOption I;
   public final BooleanOption J;
   public final BooleanOption K;
   public final BooleanOption L;
   public final ModeOption M;
   private static final long N = 135408191374615L;
   private static final Map Q = new HashMap(13);

   public nN() {
      long var1 = N ^ 38779433216782L;
      long var10001 = var1 ^ 87043937020046L;
      int var3 = (int)((var1 ^ 87043937020046L) >>> 32);
      int var4 = (int)((var1 ^ 87043937020046L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      long var6 = var1 ^ 120810316166341L;
      long var8 = var1 ^ 52387692228565L;
      var10001 = var1 ^ 5049492647640L;
      int var10 = (int)((var1 ^ 5049492647640L) >>> 32);
      int var11 = (int)((var1 ^ 5049492647640L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      super("HandTweaks", "Modifies hand rendering", ModuleCategory.Render, var8);
      this.y = new BooleanOption("ForceOpposite", false, "Force opposite hand\n(e.g. left hand for right-hand only servers like hypixel)\n");
      this.z = new IntOption("SwingDuration", 6, 1, 20, 1, "Swing duration");
      this.A = new BooleanOption("Eating", false, "Modify eating (and drinking) animation");
      this.B = new IntOption(var10, (short)var11, "Duration", 2, (char)var12, 1, 10, 1, "Duration of animation", this.A);
      this.C = new FloatOption("Scale", 0.1F, 0.0F, 1.0F, var3, 0.01F, "Scale of animation", (short)var4, this.A, var5);
      this.D = new BooleanOption("Flip", false, var6, "Flip the animation", this.A);
      this.E = new BooleanOption("NoItemAnims", false, "Disable all item use animations (eating, drinking, bow, etc.)");
      this.F = new BooleanOption("NoTridentSpin", false, "Disable trident riptide flying transformation");
      this.G = new BooleanOption("NoSwitchAnim", false, "Disable switching animation");
      this.H = new BooleanOption("NoXSway", false, "Disable X-axis sway");
      this.I = new BooleanOption("NoYSway", false, "Disable Y-axis sway");
      this.J = new BooleanOption("NoXSwing", false, "Disable X-axis swinging animation");
      this.K = new BooleanOption("NoYSwing", false, "Disable Y-axis swinging animation");
      this.L = new BooleanOption("NoZSwing", false, "Disable Z-axis swinging animation");
      this.M = new ModeOption(
         "VerticalBob",
         dj_.Off,
         "Hand bobbing mode\nOff: No modification (vanilla)\nOn: Cancel left/right bobbing, keep vertical bounce\nStay: Bob down when moving, stay down until you stop\n"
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
