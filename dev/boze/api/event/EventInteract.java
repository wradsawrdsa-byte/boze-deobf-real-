package dev.boze.api.event;

import dev.boze.api.utility.interaction.Interaction;
import dev.boze.api.utility.interaction.InteractionMode;
import java.util.ArrayList;
import java.util.List;

public class EventInteract {
   private static final EventInteract INSTANCE = new EventInteract();
   private InteractionMode mode;
   private final List interactions = new ArrayList();

   public static EventInteract get(InteractionMode var0) {
      INSTANCE.mode = var0;
      INSTANCE.interactions.clear();
      return INSTANCE;
   }

   public InteractionMode getMode() {
      return this.mode;
   }

   public void addInteraction(Interaction var1) {
      this.interactions.add(var1);
   }

   public List getInteractions() {
      return this.interactions;
   }

   public boolean hasRotatingInteractions() {
      return this.interactions.stream().anyMatch(Interaction::shouldRotate);
   }
}
