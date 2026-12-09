package dev.boze.api.event;

import dev.boze.api.render.ClientColor;
import java.util.HashSet;

public class EventShader {
   private static final EventShader INSTANCE = new EventShader();
   private final HashSet colors = new HashSet();

   private EventShader() {
   }

   public static EventShader get() {
      INSTANCE.colors.clear();
      return INSTANCE;
   }

   public void prepare(ClientColor var1) {
      this.colors.add(var1);
   }

   public HashSet getColors() {
      return this.colors;
   }
}
