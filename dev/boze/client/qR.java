package dev.boze.client;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import net.minecraft.client.renderer.DynamicUniformStorage;

public class qR {
   private static final int a = new Std140SizeCalculator().putVec4().get();
   private static final DynamicUniformStorage b;

   public static void a(Object[] var0) {
      b.endFrame();
   }

   public static GpuBufferSlice a(Object[] var0) {
      float var4 = (Float)var0[0];
      float var2 = (Float)var0[1];
      float var1 = (Float)var0[2];
      float var3 = (Float)var0[3];
      return b.writeUniform(new v2(var4, var2, var1, var3));
   }

   static {
      String var0 = "Boze Sky UBO";
      b = new DynamicUniformStorage(var0, a, 4);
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
