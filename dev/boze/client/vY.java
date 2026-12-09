package dev.boze.client;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public class vY implements DynamicUniform {
   private final float a;

   public vY(float spread) {
      this.a = spread;
   }

   @Override
   public void write(ByteBuffer var1) {
      Std140Builder.intoBuffer(var1).putFloat(this.a);
   }
}
