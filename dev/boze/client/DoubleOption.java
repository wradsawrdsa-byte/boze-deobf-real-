package dev.boze.client;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

public class DoubleOption extends Option {
   private double n;
   private final double o;
   public final double p;
   public final double q;
   public final double r;
   public final boolean s;
   private static final long u = 12538490195556L;
   private static final Map B = new HashMap(13);

   public DoubleOption(String var1, double var2, double var4, double var6, double var8, String var10) {
      super(var1, var10);
      this.n = var2;
      this.o = var2;
      this.p = var4;
      this.q = var6;
      this.r = var8;
      this.s = false;
   }

   public DoubleOption(String var1, double var2, double var4, double var6, double var8, String var10, BooleanSupplier var11) {
      super(var1, var10, var11);
      this.n = var2;
      this.o = var2;
      this.p = var4;
      this.q = var6;
      this.r = var8;
      this.s = false;
   }

   public DoubleOption(String var1, double var2, double var4, double var6, double var8, String var10, long var11, Option var13) {
      var11 = u ^ var11;
      long var14 = var11 ^ 98392807058806L;
      super(var1, var10, var13, var14);
      this.n = var2;
      this.o = var2;
      this.p = var4;
      this.q = var6;
      this.r = var8;
      this.s = false;
   }

   public DoubleOption(String var1, double var2, double var4, double var6, double var8, String var10, BooleanSupplier var11, Option var12, long var13) {
      var13 = u ^ var13;
      long var15 = var13 ^ 62346092717279L;
      super(var1, var10, var15, var11, var12);
      this.n = var2;
      this.o = var2;
      this.p = var4;
      this.q = var6;
      this.r = var8;
      this.s = false;
   }

   public Double a(Object[] var1) {
      return this.n;
   }

   public Double b(Object[] var1) {
      return this.n = this.o;
   }

   public Double c(Object[] var1) {
      Double var2 = (Double)var1[0];
      long var3 = (Long)var1[1];
      var3 = u ^ var3;

      try {
         this.n = var2;
         if (this.h != null) {
            this.h.accept(this.n);
         }
      } catch (MatchException var5) {
         throw var5;
      }

      return this.n;
   }

   @Override
   public boolean g(Object[] var1) {
      long var2 = (Long)var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      long var5 = var2 ^ 121728381288387L;
      var4.then(
         a(new Object[]{this.a(new Object[]{var5}).toLowerCase(Locale.ROOT)})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/DoubleOption.g>", DoubleArgumentType.doubleArg()}).executes(var1x -> {
               long var2x = u ^ 46694764088002L;
               long var4x = var2x ^ 13263360520120L;
               this.c(new Object[]{var1x.getArgument("value", Double.class), var4x});
               return 1;
            }))
      );
      return true;
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      var2.putDouble("Value", this.n);
      return var2;
   }

   public Double d(Object[] var1) {
      // pseudo: var1[0];
      CompoundTag var2 = (CompoundTag)var1[1];
      this.n = var2.getDoubleOr("Value", this.n);
      return this.n;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      long var2 = (Long)var1[1];
      long var5 = var2 ^ 108998483860978L;
      return this.d(new Object[]{var5, var4});
   }

   @Override
   public Object b(Object[] var1) {
      // pseudo: var1[0];
      return this.b(new Object[0]);
   }

   @Override
   public Object a(Object[] var1) {
      // pseudo: var1[0];
      return this.a(new Object[0]);
   }

   static {
      long var9 = u ^ 69253467188784L;
      long var10001 = -6582945607271039237L;
      a(false);
   }

   private static String b(byte[] var0) {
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
