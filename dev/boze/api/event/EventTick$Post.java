package dev.boze.api.event;

public class EventTick$Post extends EventTick {
   private static final EventTick$Post INSTANCE = new EventTick$Post();

   public static EventTick$Post get() {
      return INSTANCE;
   }
}
