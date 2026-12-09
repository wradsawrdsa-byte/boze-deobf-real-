package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class rm_ implements ArgumentType {
   private static final long a = 76037358677910L;

   private rm_() {
   }

   public static rm_ a(Object[] var0) {
      return new rm_();
   }

   public ParticleType a(Object[] var1) {
      long var3 = (Long)var1[0];
      StringReader var2 = (StringReader)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 40104186523293L;
      String var7 = var2.getRemaining();
      var2.setCursor(var2.getTotalLength());
      return rQ.a(new Object[]{var7, var5});
   }

   public static ParticleType b(Object[] var0) {
      CommandContext var1 = (CommandContext)var0[0];
      String var2 = (String)var0[1];
      return var1.getArgument(var2, ParticleType.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(
         BuiltInRegistries.PARTICLE_TYPE
            .stream()
            .map(var0 -> BuiltInRegistries.PARTICLE_TYPE.getKey((ParticleType<?>)var0).getPath())
            .collect(Collectors.toList()),
         var2
      );
   }

   @Override
   public Collection getExamples() {
      return Arrays.asList(
         BuiltInRegistries.PARTICLE_TYPE.getKey(BuiltInRegistries.PARTICLE_TYPE.byId(0)).getPath(),
         BuiltInRegistries.PARTICLE_TYPE.getKey(BuiltInRegistries.PARTICLE_TYPE.byId(1)).getPath(),
         BuiltInRegistries.PARTICLE_TYPE.getKey(BuiltInRegistries.PARTICLE_TYPE.byId(2)).getPath()
      );
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = a ^ 98161118665405L;
      long var4 = var2 ^ 30097257775285L;
      return this.a(new Object[]{var4, var1});
   }
}
