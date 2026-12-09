package dev.boze.client;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public class v1 implements DynamicUniform {
   private final int a;
   private final float b;
   private final int c;
   private final float d;
   private final float e;
   private final float f;
   private final float g;
   private final float h;

   public v1(int var1, float var2, int var3, float var4, float var5, float var6, float var7, float var8) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
      this.g = var7;
      this.h = var8;
   }

   @Override
   public void write(ByteBuffer var1) {
      Std140Builder.intoBuffer(var1).putInt(this.a).putFloat(this.b).putInt(this.c).putFloat(this.d).putVec4(this.e, this.f, this.g, this.h);
   }
}
