package dev.boze.api.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public class EventHudRender {
   private static final EventHudRender INSTANCE = new EventHudRender();
   public GuiGraphicsExtractor context;
   public float tickDelta;

   public static EventHudRender get(GuiGraphicsExtractor var0, float var1) {
      INSTANCE.context = var0;
      INSTANCE.tickDelta = var1;
      return INSTANCE;
   }
}
