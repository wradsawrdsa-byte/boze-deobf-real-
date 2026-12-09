package dev.boze.client;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public class v0 implements DynamicUniform {
   private final float a;
   private final float b;
   private final float c;

   public v0(float var1, float var2, float var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   @Override
   public void write(ByteBuffer var1) {
      Std140Builder.intoBuffer(var1).putFloat(this.a).putFloat(this.b).putFloat(this.c);
   }
}
