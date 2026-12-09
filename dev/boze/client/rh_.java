package dev.boze.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.commands.SharedSuggestionProvider;

public class rh_ implements ArgumentType {
   public final ModeOption a;
   private static final long b = 80828836530693L;
   private static final long c;

   public rh_(ModeOption var1) {
      Objects.requireNonNull(var1);
      this.a = var1;
      super();
   }

   public Enum a(Object[] var1) {
      long var2 = (Long)var1[0];
      StringReader var4 = (StringReader)var1[1];
      var2 = b ^ var2;
      long var5 = var2 ^ 84435626139250L;
      String var7 = var4.readUnquotedString();
      return this.a.c(new Object[]{var5, var7});
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      long var3 = b ^ 107814996790502L;
      ArrayList var6 = new ArrayList();
      long var10000 = 146179546212088063L;
      boolean var12 = Option.h();
      Enum[] var7 = (Enum[])this.a.n.getClass().getEnumConstants();
      boolean var5 = var12;
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         if (var9 >= var8) {
            var13 = var6;
            break;
         }

         Enum var10 = var7[var9];

         try {
            var13 = var6;
            if (!var5) {
               break;
            }

            var6.add(var10.name().toLowerCase(Locale.ROOT));
            var9++;
         } catch (MatchException var11) {
            long var10001 = 151395699458059145L;
            throw a(var11);
         }
      }

      return SharedSuggestionProvider.suggest(var13, var2);
   }

   @Override
   public Collection getExamples() {
      long var1 = b ^ 71413753221481L;
      ArrayList var4 = new ArrayList();
      long var10000 = 6883883388665030000L;
      boolean var10 = Option.h();
      Enum[] var5 = (Enum[])this.a.n.getClass().getEnumConstants();
      boolean var3 = var10;
      int var6 = var5.length;
      int var7 = 0;

      while (true) {
         if (var7 >= var6) {
            var11 = var4.stream().limit(c).collect(Collectors.toList());
            break;
         }

         Enum var8 = var5[var7];

         try {
            var11 = var4;
            if (!var3) {
               break;
            }

            var4.add(var8.name().toLowerCase(Locale.ROOT));
            var7++;
         } catch (MatchException var9) {
            long var10001 = 6887973518546925062L;
            throw a(var9);
         }
      }

      return var11;
   }

   @Override
   public Object parse(StringReader param1) {
      long var2 = b ^ 116498399901243L;
      long var4 = var2 ^ 17873000210238L;
      return this.a(new Object[]{var4, var1});
   }

   static {
      long var0 = b ^ 8028814933356L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2132173829663527732L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }
}
