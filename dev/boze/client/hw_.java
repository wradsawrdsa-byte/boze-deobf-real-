package dev.boze.client;

import java.util.Objects;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;

public class hw_ extends hq_ {
   public final qs_ g;

   public hw_(iU var1, String var2, double var3, double var5, double var7, double var9, qs_ var11) {
      this.g = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      // pseudo: var1[0];
      float var4 = (Float)var1[1];
      this.g.i = var4;
   }

   @Override
   public float a(Object[] var1) {
      return this.g.i;
   }

   @Override
   public float b(Object[] var1) {
      return 0.0F;
   }

   @Override
   public float c(Object[] var1) {
      return 1.0F;
   }

   @Override
   public float d(Object[] var1) {
      return 0.01F;
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      this.g.i = 0.0F;
   }

   @Override
   public void a(Object[] var1) {
      long var6 = (Long)var1[0];
      GuiGraphicsExtractor var3 = (GuiGraphicsExtractor)var1[1];
      // pseudo: var1[2];
      // pseudo: var1[3];
      float var5 = (Float)var1[4];
      long var8 = var6 ^ 80906923215754L;
      long var10 = var6 ^ 94579366518602L;
      long var12 = var6 ^ 34317963077042L;
      long var14 = var6 ^ 28478020027405L;
      long var16 = var6 ^ 95555771855260L;
      q6 var10000 = q6.a(new Object[]{var14});
      String var10001 = this.b;
      double var10002 = this.c + 6.0 * a;
      double var10003 = this.d + this.f * 0.33 - q6.a(new Object[]{var14}).h(new Object[]{var8}) / 2.0;
      Object[] var10007 = new Object[]{null, null, null, StringDecryptor.a("r", new Object[0], -4158063606405549438L, var6), var16};
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var10001;
      var10000.j(var10007);
      String var18 = String.format("%.0f", this.a(new Object[0]) * 360.0F);
      var10000 = q6.a(new Object[]{var14});
      var10002 = this.c + this.e - 6.0 * a - q6.a(new Object[]{var14}).f(new Object[]{var12, var18});
      var10003 = this.d + this.f * 0.25 - q6.a(new Object[]{var14}).h(new Object[]{var8}) / 2.0;
      var10007 = new Object[]{null, null, null, StringDecryptor.a("r", new Object[0], -4158063606405549438L, var6), var16};
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var18;
      var10000.j(var10007);
      var10000 = q6.a(new Object[]{var14});
      var10002 = this.c + 6.0 * a;
      var10003 = this.d + this.f * 0.7 - q6.a(new Object[]{var14}).h(new Object[]{var8}) / 2.0;
      var10007 = new Object[]{null, null, null, StringDecryptor.a("r", new Object[0], -4158063606405549438L, var6), var16};
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = "-";
      var10000.j(var10007);
      var10000 = q6.a(new Object[]{var14});
      var10002 = this.c + this.e - 6.0 * a - q6.a(new Object[]{var14}).f(new Object[]{var12, "+"});
      var10003 = this.d + this.f * 0.7 - q6.a(new Object[]{var14}).h(new Object[]{var8}) / 2.0;
      var10007 = new Object[]{null, null, null, StringDecryptor.a("r", new Object[0], -4158063606405549438L, var6), var16};
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = "+";
      var10000.j(var10007);
      double var22 = this.c + 12.0 * a;
      double var24 = this.d + this.f * 0.75 - a;
      var10002 = this.e - 24.0 * a;
      var10003 = a * 2.0;
      double var10005 = a;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var10, StringDecryptor.a("r", new Object[0], -4128159747773466618L, var6)};
      var10009[5] = var10005;
      var10009[4] = 15;
      var10009[3] = var10003;
      var10009[2] = var10002;
      var10009[1] = var24;
      var10009[0] = var22;
      qj_.n(var10009);
      double var23 = this.c + 12.0 * a;
      double var25 = this.d + this.f * 0.75 - a;
      var10002 = (this.e - 26.0 * a) * Mth.clamp((this.a(new Object[0]) - this.b(new Object[0])) / (this.c(new Object[0]) - this.b(new Object[0])), 0.0F, 1.0F)
         + a * 2.0;
      var10003 = a * 2.0;
      var10005 = a;
      var10009 = new Object[]{null, null, null, null, null, null, var10, StringDecryptor.a("r", new Object[0], -4514700818758332461L, var6)};
      var10009[5] = var10005;
      var10009[4] = 15;
      var10009[3] = var10003;
      var10009[2] = var10002;
      var10009[1] = var25;
      var10009[0] = var23;
      qj_.n(var10009);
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
