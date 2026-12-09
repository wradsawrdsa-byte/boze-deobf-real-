package dev.boze.client;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public class vW implements DynamicUniform {
   private final int a;
   private final int b;
   private final int c;
   private final float d;
   private final float e;
   private final float f;

   public vW(int var1, int var2, int var3, float var4, float var5, float var6) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
   }

   @Override
   public void write(ByteBuffer var1) {
      Std140Builder.intoBuffer(var1).putInt(this.a).putInt(this.b).putInt(this.c).putFloat(this.d).putFloat(this.e).putFloat(this.f);
   }
}
