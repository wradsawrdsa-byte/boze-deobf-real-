package dev.boze.api.event;

import dev.boze.api.client.module.BaseModule;

public class EventModuleToggle {
   private static final EventModuleToggle INSTANCE = new EventModuleToggle();
   private BaseModule module;

   public static EventModuleToggle get(BaseModule var0) {
      INSTANCE.module = var0;
      return INSTANCE;
   }

   public BaseModule getModule() {
      return this.module;
   }
}
