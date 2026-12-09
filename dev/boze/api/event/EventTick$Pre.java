package dev.boze.api.event;

public class EventTick$Pre extends EventTick {
   private static final EventTick$Pre INSTANCE = new EventTick$Pre();

   public static EventTick$Pre get() {
      return INSTANCE;
   }
}
