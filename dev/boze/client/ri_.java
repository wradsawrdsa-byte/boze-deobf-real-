package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class ri_ implements ArgumentType {
   private final rG a;
   private static final long b = 134146500590916L;
   private static final long c;

   public ri_(rG var1) {
      this.a = var1;
   }

   public static ri_ a(Object[] var0) {
      rG var1 = (rG)var0[0];
      return new ri_(var1);
   }

   public Item a(Object[] var1) {
      StringReader var4 = (StringReader)var1[0];
      long var2 = (Long)var1[1];
      var2 = b ^ var2;
      long var5 = var2 ^ 36674079174081L;
      String var7 = var4.getRemaining();
      var4.setCursor(var4.getTotalLength());
      return rH.a(new Object[]{var7, var5});
   }

   public static Item b(Object[] var0) {
      CommandContext var1 = (CommandContext)var0[0];
      String var2 = (String)var0[1];
      return var1.getArgument(var2, Item.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(BuiltInRegistries.ITEM.stream().filter(this.a::a).map(rH::a).collect(Collectors.toList()), var2);
   }

   @Override
   public Collection getExamples() {
      return BuiltInRegistries.ITEM.stream().filter(this.a::a).limit(c).map(rH::a).collect(Collectors.toList());
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = b ^ 94352359662484L;
      long var4 = var2 ^ 132738891737911L;
      return this.a(new Object[]{var1, var4});
   }

   static {
      long var0 = b ^ 96909570437972L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 1487523945382897999L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }
}
