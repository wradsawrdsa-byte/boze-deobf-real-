package dev.boze.api.client.module;

import dev.boze.api.utility.input.Bind;
import java.util.List;

public interface BaseModule {
   String getName();

   String getDescription();

   void setDescription(String var1);

   String getTitle();

   void setTitle(String var1);

   boolean getState();

   boolean setState(boolean var1);

   void onEnable();

   void onDisable();

   Bind getBind();

   void setBind(Bind var1);

   String getArrayListInfo();

   boolean isVisible();

   void setVisible(boolean var1);

   boolean shouldNotify();

   void setNotify(boolean var1);

   boolean isOnlyWhileHolding();

   void setOnlyWhileHolding(boolean var1);

   List getOptions();
}
