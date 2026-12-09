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
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.Block;

public class rd_ implements ArgumentType {
   private final rq_ a;
   private static final long b = 72436637050786L;
   private static final long c;

   public rd_(rq_ var1) {
      this.a = var1;
   }

   public static rd_ a(Object[] var0) {
      rq_ var1 = (rq_)var0[0];
      return new rd_(var1);
   }

   public Block a(Object[] var1) {
      long var3 = (Long)var1[0];
      StringReader var2 = (StringReader)var1[1];
      var3 = b ^ var3;
      long var5 = var3 ^ 140594418998076L;
      String var7 = var2.getRemaining();
      var2.setCursor(var2.getTotalLength());
      return rq_.a(new Object[]{var5, var7});
   }

   public static Block b(Object[] var0) {
      CommandContext var1 = (CommandContext)var0[0];
      String var2 = (String)var0[1];
      return var1.getArgument(var2, Block.class);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(this.a.a(new Object[0]).stream().map(var0 -> {
         long var1x = b ^ 91383110727514L;
         MutableComponent var10000 = var0.getName();
         long var10001 = 5986223395567130784L;
         return var10000.getString();
      }).collect(Collectors.toList()), var2);
   }

   @Override
   public Collection getExamples() {
      return this.a.a(new Object[0]).stream().limit(c).map(var0 -> {
         long var1 = b ^ 138781455769776L;
         MutableComponent var10000 = var0.getName();
         long var10001 = 4970139257582407498L;
         return var10000.getString();
      }).collect(Collectors.toList());
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = b ^ 135568664514480L;
      long var4 = var2 ^ 129885852083598L;
      return this.a(new Object[]{var4, var1});
   }

   static {
      long var0 = b ^ 137763758048041L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8235289155435366992L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }
}
