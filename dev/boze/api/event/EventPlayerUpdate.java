package dev.boze.api.event;

public class EventPlayerUpdate {
   private static final EventPlayerUpdate INSTANCE = new EventPlayerUpdate();

   public static EventPlayerUpdate get() {
      return INSTANCE;
   }
}
