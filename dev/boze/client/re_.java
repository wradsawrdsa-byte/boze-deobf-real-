package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;

public class re_ implements ArgumentType {
   private final rx_ a;
   private static final long b = 29498630901447L;
   private static final Map e = new HashMap(13);

   public re_(rx_ var1) {
      this.a = var1;
   }

   public static re_ a(Object[] var0) {
      rx_ var1 = (rx_)var0[0];
      return new re_(var1);
   }

   public EntityType a(Object[] var1) {
      long var3 = (Long)var1[0];
      StringReader var2 = (StringReader)var1[1];
      var3 = b ^ var3;
      long var5 = var3 ^ 18738914451915L;
      String var7 = var2.getRemaining();
      var2.setCursor(var2.getTotalLength());
      return rx_.a(new Object[]{var5, var7});
   }

   public static EntityType b(Object[] var0) {
      CommandContext var1 = (CommandContext)var0[0];
      String var2 = (String)var0[1];
      return var1.getArgument(var2, EntityType.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(
         BuiltInRegistries.ENTITY_TYPE
            .stream()
            .filter(this.a::a)
            .map(var0 -> BuiltInRegistries.ENTITY_TYPE.getKey((EntityType<?>)var0).getPath())
            .collect(Collectors.toList()),
         var2
      );
   }

   @Override
   public Collection getExamples() {
      return Arrays.asList("cow", "zombie", "item");
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = b ^ 20694963754001L;
      long var4 = var2 ^ 116490386289973L;
      return this.a(new Object[]{var4, var1});
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
