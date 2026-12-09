package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.vertex.VertexFormat;

public final class p7 {
   private static final GpuFormat a = GpuFormat.RG32_FLOAT;
   private static final GpuFormat b = GpuFormat.RG32_FLOAT;
   private static final GpuFormat c = GpuFormat.RG32_FLOAT;
   private static final GpuFormat d = GpuFormat.RGBA32_FLOAT;
   private static final GpuFormat e = GpuFormat.RGBA8_UNORM;
   public static final VertexFormat f = VertexFormat.builder(0).addAttribute("Position", a).build();
   public static final VertexFormat g = VertexFormat.builder(0).addAttribute("Position", a).addAttribute("Color", e).build();
   public static final VertexFormat h = VertexFormat.builder(0).addAttribute("Position", a).addAttribute("TexCoord", b).addAttribute("Color", e).build();
   public static final VertexFormat i = VertexFormat.builder(0)
      .addAttribute("Position", a)
      .addAttribute("Color", e)
      .addAttribute("Center", c)
      .addAttribute("CircleParams", d)
      .build();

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
