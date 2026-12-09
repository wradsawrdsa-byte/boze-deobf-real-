package dev.boze.client;

import net.minecraft.client.multiplayer.resolver.AddressCheck;
import net.minecraft.client.multiplayer.resolver.ResolvedServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

public class ua_ implements AddressCheck {
   public static final ua_ a = new ua_();

   @Override
   public boolean isAllowed(ResolvedServerAddress var1) {
      return true;
   }

   @Override
   public boolean isAllowed(ServerAddress var1) {
      return true;
   }
}
