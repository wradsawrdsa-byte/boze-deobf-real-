package dev.boze.api.internal.interfaces;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.phys.Vec3;

public interface IBillboard {
   boolean start(Vec3 var1, GuiGraphicsExtractor var2, double var3, double var5, double var7);

   boolean start(Vec3 var1, GuiGraphicsExtractor var2, double var3);

   void stop(GuiGraphicsExtractor var1);
}
