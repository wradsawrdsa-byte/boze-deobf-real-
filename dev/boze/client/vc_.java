package dev.boze.client;

import dev.boze.client.mixin.ClientPlayNetworkHandlerAccessor;

public class vc_ implements MinecraftAccess {
   public static Iterable a(Object[] var0) {
      return u3::new;
   }

   public static int a(Object[] var0) {
      return Math.max(l.options.renderDistance().get(), ((ClientPlayNetworkHandlerAccessor)l.getConnection()).getChunkLoadDistance());
   }
}
