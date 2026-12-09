package dev.boze.offline;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.Proxy.Type;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class NetworkGuard implements PreLaunchEntrypoint {
   private static final String[] BLOCKED_SUFFIXES = new String[]{"boze.dev", "boze.gg"};

   @Override
   public void onPreLaunch() {
      try {
         ProxySelector.setDefault(new NetworkGuard.BlockingSelector());
         System.out.println("[boze-offline] network guard installed (blocking " + String.join(", ", BLOCKED_SUFFIXES) + ")");
      } catch (Throwable var2) {
         System.out.println("[boze-offline] network guard failed: " + var2);
      }
   }

   public static boolean isBlocked(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.toLowerCase(Locale.ROOT);

      for (String var5 : BLOCKED_SUFFIXES) {
         if (var1.equals(var5) || var1.endsWith("." + var5)) {
            return true;
         }
      }

      return false;
   }

   public static final class BlockingSelector extends ProxySelector {
      private static final List<Proxy> DEAD = List.of(new Proxy(Type.HTTP, new InetSocketAddress("127.0.0.1", 1)));

      @Override
      public List<Proxy> select(URI var1) {
         if (var1 != null && NetworkGuard.isBlocked(var1.getHost())) {
            System.out.println("[boze-offline] blocked " + var1);
            return DEAD;
         } else {
            return List.of(Proxy.NO_PROXY);
         }
      }

      @Override
      public void connectFailed(URI var1, SocketAddress var2, IOException var3) {
      }
   }
}
