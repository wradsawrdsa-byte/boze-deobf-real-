package dev.boze.client;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import org.joml.Matrix4f;

public final class qo_ implements DynamicUniform {
   public Matrix4f a;
   public Matrix4f b;

   @Override
   public void write(ByteBuffer var1) {
      Std140Builder.intoBuffer(var1).putMat4f(this.a).putMat4f(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      return false;
   }
}
