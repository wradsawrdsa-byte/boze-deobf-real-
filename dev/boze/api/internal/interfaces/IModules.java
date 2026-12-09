package dev.boze.api.internal.interfaces;

import dev.boze.api.client.module.ClientModule;
import java.util.List;

public interface IModules {
   boolean getState(String var1);

   boolean setState(String var1, boolean var2);

   ClientModule getClientModule(String var1);

   List getClientModules();
}
