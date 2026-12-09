package dev.boze.api.internal.interfaces;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.boze.api.render.ClientColor;

public interface IWorldRender {
   void start();

   void draw(PoseStack var1, RenderTarget var2);

   void boxLines(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15);

   void boxSides(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15);

   void side(ClientColor var1, float var2, byte var3, double var4, double var6, double var8, double var10, double var12, double var14);

   void line(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13);

   void triangle(
      ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19
   );

   void shaderBoxSides(ClientColor var1, float var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15);

   void shaderSide(ClientColor var1, float var2, byte var3, double var4, double var6, double var8, double var10, double var12, double var14, float var16);
}
