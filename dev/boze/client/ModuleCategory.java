package dev.boze.client;

public class ModuleCategory {
   public static final ModuleCategory Hud;
   public static final ModuleCategory Graph;
   public static final ModuleCategory Combat;
   public static final ModuleCategory Movement;
   public static final ModuleCategory Misc;
   public static final ModuleCategory Render;
   public static final ModuleCategory Legit;
   public static final ModuleCategory Client;
   public final p__ configCategory;
   public final dv_ icon;
   public double hue;
   public double saturation;
   public boolean extended = true;
   public double x;
   public double y = -1.0;
   public boolean locked = true;
   public double scrollOffset = 0.0;
   private static final ModuleCategory[] a;
   private static final long c = 8578298281942L;

   ModuleCategory(p__ var3, dv_ var4, double var5, double var7) {
      this.configCategory = var3;
      this.icon = var4;
      this.hue = var5;
      this.saturation = var7;
   }

   private static ModuleCategory[] a(Object[] var0) {
      // pseudo: var0[0];
      ModuleCategory[] var10000 = new ModuleCategory[0];
      var10000[0] = Hud;
      var10000[1] = Graph;
      var10000[2] = Combat;
      var10000[3] = Movement;
      var10000[4] = Misc;
      var10000[5] = Render;
      var10000[0] = Legit;
      var10000[0] = Client;
      return var10000;
   }

   static {
      long var20 = c ^ 64106426658445L;
      long var22 = var20 ^ 71943019839186L;
      long var10000 = 1601250620198881208L;
      if (c() == 0) {
         long var10001 = 1476660093647777478L;
         b(119);
      }

      Hud = new ModuleCategory(p__.Visuals, null, 300.0, 0.2);
      Graph = new ModuleCategory(p__.Visuals, null, 300.0, 0.2);
      Combat = new ModuleCategory(p__.Main, dv_.CATEGORY_COMBAT, 0.0, 0.5);
      Movement = new ModuleCategory(p__.Main, dv_.CATEGORY_MOVEMENT, 60.0, 0.45);
      Misc = new ModuleCategory(p__.Main, dv_.CATEGORY_MISC, 120.0, 0.4);
      Render = new ModuleCategory(p__.Visuals, dv_.CATEGORY_RENDER, 180.0, 0.35);
      Legit = new ModuleCategory(p__.Main, dv_.CATEGORY_LEGIT, 240.0, 0.45);
      Client = new ModuleCategory(p__.Client, dv_.CATEGORY_CLIENT, 300.0, 0.3);
      Object[] var10002 = new Object[]{var22};
      long var24 = 1682426627064173317L;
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
