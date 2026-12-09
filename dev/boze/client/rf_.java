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
import net.minecraft.world.entity.EntityType;

public class rf_ implements ArgumentType {
   private final rx_ a;
   private static final long b = 14597573406657L;
   private static final long c;

   public rf_(rx_ var1) {
      this.a = var1;
   }

   public static rf_ a(Object[] var0) {
      rx_ var1 = (rx_)var0[0];
      return new rf_(var1);
   }

   public EntityType a(Object[] var1) {
      long var3 = (Long)var1[0];
      StringReader var2 = (StringReader)var1[1];
      var3 = b ^ var3;
      long var5 = var3 ^ 1823649969989L;
      String var7 = var2.getRemaining();
      var2.setCursor(var2.getTotalLength());
      return rx_.a(new Object[]{var5, var7});
   }

   public static EntityType b(Object[] var0) {
      CommandContext var2 = (CommandContext)var0[0];
      String var1 = (String)var0[1];
      return var2.getArgument(var1, EntityType.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(this.a.a(new Object[0]), var2);
   }

   @Override
   public Collection getExamples() {
      return this.a.a(new Object[0]).stream().limit(c).collect(Collectors.toList());
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = b ^ 132718807115864L;
      long var4 = var2 ^ 21129206964210L;
      return this.a(new Object[]{var4, var1});
   }

   static {
      long var0 = b ^ 19945015562246L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -4184184158912021717L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }
}
