package dev.boze.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.server.permissions.PermissionSet;

public final class wr extends ClientSuggestionProvider {
   public wr(Minecraft var1) {
      super(null, var1, PermissionSet.ALL_PERMISSIONS);
   }
}
