package dev.boze.api.addon;

import java.util.List;

public abstract class AddonHudModule extends AddonModule {
   public AddonHudModule(String var1, String var2) {
      super(var1, var2);
   }

   public abstract List getLines();

   public boolean sortByLength() {
      return false;
   }
}
