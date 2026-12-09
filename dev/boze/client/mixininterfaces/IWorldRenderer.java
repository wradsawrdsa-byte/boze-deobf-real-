package dev.boze.client.mixininterfaces;

import com.mojang.blaze3d.pipeline.RenderTarget;

public interface IWorldRenderer {
   void boze$setEntityFramebuffer(RenderTarget var1);

   void boze$restoreEntityFramebuffer();
}
