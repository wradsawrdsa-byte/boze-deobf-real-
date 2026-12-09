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
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class rb_ implements ArgumentType {
   private static final long a = 235118162065L;

   private rb_() {
   }

   public static rb_ a(Object[] var0) {
      return new rb_();
   }

   public BlockEntityType a(Object[] var1) {
      StringReader var4 = (StringReader)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 4066776741468L;
      String var7 = var4.getRemaining();
      var4.setCursor(var4.getTotalLength());
      return rp_.a(new Object[]{var7, var5});
   }

   public static BlockEntityType b(Object[] var0) {
      CommandContext var1 = (CommandContext)var0[0];
      String var2 = (String)var0[1];
      return var1.getArgument(var2, BlockEntityType.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(
         BuiltInRegistries.BLOCK_ENTITY_TYPE
            .stream()
            .map(var0 -> BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((BlockEntityType<?>)var0).getPath())
            .collect(Collectors.toList()),
         var2
      );
   }

   @Override
   public Collection getExamples() {
      return Arrays.asList(
         BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(BuiltInRegistries.BLOCK_ENTITY_TYPE.byId(0)).getPath(),
         BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(BuiltInRegistries.BLOCK_ENTITY_TYPE.byId(1)).getPath(),
         BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(BuiltInRegistries.BLOCK_ENTITY_TYPE.byId(2)).getPath()
      );
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = a ^ 86763760310222L;
      long var4 = var2 ^ 78489843026400L;
      return this.a(new Object[]{var1, var4});
   }
}
