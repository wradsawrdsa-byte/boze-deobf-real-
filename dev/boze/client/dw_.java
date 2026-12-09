package dev.boze.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;

public class dw_ {
   public static final dw_ RGBA = new dw_(qg_.e, qg_.f, qg_.l);
   public static final dw_ HSBA = new dw_(qg_.g, qg_.h, qg_.m);
   public static final dw_ GRADIENT = new dw_(qg_.i, qg_.k, qg_.n);
   public static final dw_ TEXTURE = new dw_(qg_.j, qg_.f, qg_.l);
   public final RenderPipeline a;
   public final RenderPipeline b;
   public final RenderPipeline c;
   private static final dw_[] d = a(new Object[0]);

   dw_(RenderPipeline var3, RenderPipeline var4, RenderPipeline var5) {
      this.a = var3;
      this.b = var4;
      this.c = var5;
   }

   private static dw_[] a(Object[] var0) {
      return new dw_[]{RGBA, HSBA, GRADIENT, TEXTURE};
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
