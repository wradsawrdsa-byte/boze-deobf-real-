package dev.boze.api.client.module;

import java.util.List;

public abstract class ClientModule implements BaseModule {
   private static String b;

   public abstract List getExtensionOptions(ClientModuleExtension var1);

   public static void b(String var0) {
      b = var0;
   }

   public static String b() {
      return b;
   }

   static {
      long var0 = 91699217502135L ^ 63768179023073L;
      long var10000 = -7590249953971508140L;
      if (b() == null) {
         long var10001 = -7622188660387212736L;
         b("TFSrCc");
      }
   }
}
