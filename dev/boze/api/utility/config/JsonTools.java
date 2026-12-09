package dev.boze.api.utility.config;

import dev.boze.api.addon.Addon;
import dev.boze.api.internal.Instances;

public final class JsonTools {
   public static boolean saveObject(Addon var0, String var1, Serializable var2) {
      return Instances.getJson().saveObject(var0, var1, var2);
   }

   public static Serializable loadObject(Addon var0, String var1, Serializable var2) {
      return Instances.getJson().loadObject(var0, var1, var2);
   }

   static {
      // pseudo: the original static block called a helper that the decompiler did not keep
      long var0 = 139162112588325L ^ 119555103157126L;
   }
}
