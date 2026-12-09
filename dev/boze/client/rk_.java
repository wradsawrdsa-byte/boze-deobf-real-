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
import net.minecraft.world.item.Item;

public class rk_ implements ArgumentType {
   private static final long a = 16199949299442L;

   public static rk_ a(Object[] var0) {
      return new rk_();
   }

   public Item a(Object[] var1) {
      long var3 = (Long)var1[0];
      StringReader var2 = (StringReader)var1[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 27181803063315L;
      String var7 = var2.getRemaining();
      var2.setCursor(var2.getTotalLength());
      return rH.a(new Object[]{var7, var5});
   }

   public static Item b(Object[] var0) {
      CommandContext var2 = (CommandContext)var0[0];
      String var1 = (String)var0[1];
      return var2.getArgument(var1, Item.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(BuiltInRegistries.ITEM.stream().map(rH::a).collect(Collectors.toList()), var2);
   }

   @Override
   public Collection getExamples() {
      return Arrays.asList(rH.a(BuiltInRegistries.ITEM.byId(0)), rH.a(BuiltInRegistries.ITEM.byId(1)), rH.a(BuiltInRegistries.ITEM.byId(2)));
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = a ^ 74918280634184L;
      long var4 = var2 ^ 88686475391545L;
      return this.a(new Object[]{var4, var1});
   }
}
