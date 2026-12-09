package dev.boze.api.internal.interfaces;

import dev.boze.api.addon.Addon;
import dev.boze.api.utility.config.Serializable;

public interface IJson {
   boolean saveObject(Addon var1, String var2, Serializable var3);

   Serializable loadObject(Addon var1, String var2, Serializable var3);
}
