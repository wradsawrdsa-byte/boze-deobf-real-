package dev.boze.api.addon;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;

public abstract class AddonCommand {
   private final String name;
   private final String description;

   public AddonCommand(String var1, String var2) {
      this.name = var1;
      this.description = var2;
   }

   public static RequiredArgumentBuilder argument(String var0, ArgumentType var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   public static LiteralArgumentBuilder literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   public void register(CommandDispatcher var1) {
      LiteralArgumentBuilder var2 = LiteralArgumentBuilder.literal(this.name);
      this.build(var2);
      var1.register(var2);
   }

   public abstract void build(LiteralArgumentBuilder var1);

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }
}
