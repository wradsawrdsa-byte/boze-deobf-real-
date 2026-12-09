package dev.boze.api.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;

public class EventWorldRender {
   private static final EventWorldRender INSTANCE = new EventWorldRender();
   public PoseStack matrices;
   public Camera camera;
   public float tickDelta;

   public static EventWorldRender get(PoseStack var0, Camera var1, float var2) {
      INSTANCE.matrices = var0;
      INSTANCE.camera = var1;
      INSTANCE.tickDelta = var2;
      return INSTANCE;
   }
}
