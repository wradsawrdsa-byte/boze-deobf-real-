package dev.boze.api.internal.interfaces;

import dev.boze.api.render.BloomMode;
import dev.boze.api.render.ClientColor;
import dev.boze.api.render.TextType;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface ITextRender {
   void start(TextType var1, double var2);

   void start(TextType var1, double var2, boolean var4);

   void draw(GuiGraphicsExtractor var1);

   double render(String var1, double var2, double var4, ClientColor var6, float var7, boolean var8);

   double getWidth(String var1, boolean var2);

   double getHeight(boolean var1);

   void bloomStart(int var1, float var2, BloomMode var3);

   void bloomStop();
}
