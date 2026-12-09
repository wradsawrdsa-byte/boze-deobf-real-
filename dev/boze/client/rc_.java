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
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.Block;

public class rc_ implements ArgumentType {
   private static final long a = 45631455413899L;

   public static rc_ a(Object[] var0) {
      return new rc_();
   }

   public Block a(Object[] var1) {
      StringReader var4 = (StringReader)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 33570838254243L;
      String var7 = var4.getRemaining();
      var4.setCursor(var4.getTotalLength());
      return rq_.a(new Object[]{var5, var7});
   }

   public static Block b(Object[] var0) {
      CommandContext var2 = (CommandContext)var0[0];
      String var1 = (String)var0[1];
      return var2.getArgument(var1, Block.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(BuiltInRegistries.BLOCK.stream().map(var0 -> {
         long var1x = a ^ 91225531098085L;
         MutableComponent var10000 = var0.getName();
         long var10001 = -1835990956132340426L;
         return var10000.getString();
      }).collect(Collectors.toList()), var2);
   }

   @Override
   public Collection getExamples() {
      long var1 = a ^ 43475016525281L;
      String[] var10000 = new String[3];
      MutableComponent var10003 = BuiltInRegistries.BLOCK.byId(0).getName();
      long var10004 = 6953921220658883378L;
      var10000[0] = var10003.getString();
      var10003 = BuiltInRegistries.BLOCK.byId(1).getName();
      var10004 = 6953921220658883378L;
      var10000[1] = var10003.getString();
      var10003 = BuiltInRegistries.BLOCK.byId(2).getName();
      var10004 = 6953921220658883378L;
      var10000[2] = var10003.getString();
      return Arrays.asList(var10000);
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = a ^ 88659144390748L;
      long var4 = var2 ^ 66630299130877L;
      return this.a(new Object[]{var1, var4});
   }
}
