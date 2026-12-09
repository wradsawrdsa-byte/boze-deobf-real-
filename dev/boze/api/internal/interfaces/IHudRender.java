package dev.boze.api.internal.interfaces;

import dev.boze.api.render.ClientColor;

public interface IHudRender {
   void start();

   void draw();

   void line(ClientColor var1, float var2, double var3, double var5, double var7, double var9);

   void quad(ClientColor var1, float var2, double var3, double var5, double var7, double var9);

   double getScale();
}
