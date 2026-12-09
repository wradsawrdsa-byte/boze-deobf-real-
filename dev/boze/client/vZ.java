package dev.boze.client;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public class vZ implements DynamicUniform {
   private final float a;
   private final float b;

   public vZ(float sizeX, float sizeY) {
      this.a = sizeX;
      this.b = sizeY;
   }

   @Override
   public void write(ByteBuffer var1) {
      Std140Builder.intoBuffer(var1).putVec2(this.a, this.b);
   }
}
