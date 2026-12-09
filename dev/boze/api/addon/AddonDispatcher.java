package dev.boze.api.addon;

import com.mojang.brigadier.CommandDispatcher;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.permissions.PermissionSet;

public class AddonDispatcher {
   public static final CommandDispatcher dispatcher = new CommandDispatcher();
   private final List commands = new ArrayList();
   private static final long a = 113984721485406L;

   public CommandDispatcher getDispatcher() {
      return dispatcher;
   }

   public void dispatch(String var1) {
      this.dispatch(var1, new ClientSuggestionProvider(null, Minecraft.getInstance(), PermissionSet.ALL_PERMISSIONS));
   }

   public void dispatch(String var1, SharedSuggestionProvider var2) {
      this.getDispatcher().execute(var1, var2);
   }

   public void registerCommand(AddonCommand var1) {
      this.commands.add(var1);
      var1.register(dispatcher);
   }

   public void registerCommands(AddonCommand[] var1) {
      long var2 = a ^ 46753981234898L;
      AddonCommand[] var5 = var1;
      int var6 = var5.length;
      AddonModule.b();

      for (int var7 = 0; var7 < var6; var7++) {
         AddonCommand var8 = var5[var7];
         this.registerCommand(var8);
      }
   }

   public List getCommands() {
      return this.commands;
   }
}
