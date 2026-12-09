package dev.boze.client;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

public class FloatOption extends Option {
   private float n;
   private final float o;
   public final float p;
   public final float q;
   public final float r;
   public final boolean s;
   private static final long u = 83959397637147L;
   private static final Map B = new HashMap(13);

   public FloatOption(String var1, float var2, float var3, float var4, float var5, String var6) {
      super(var1, var6);
      this.n = var2;
      this.o = var2;
      this.p = var3;
      this.q = var4;
      this.r = var5;
      this.s = false;
   }

   public FloatOption(String var1, float var2, float var3, float var4, float var5, String var6, BooleanSupplier var7) {
      super(var1, var6, var7);
      this.n = var2;
      this.o = var2;
      this.p = var3;
      this.q = var4;
      this.r = var5;
      this.s = false;
   }

   public FloatOption(String var1, float var2, float var3, float var4, int var5, float var6, String var7, short var8, Option var9, int var10) {
      long var11 = ((long)var5 << 32 | (long)var8 << 48 >>> 32 | (long)var10 << 48 >>> 48) ^ u;
      long var13 = var11 ^ 66003646109693L;
      super(var1, var7, var9, var13);
      this.n = var2;
      this.o = var2;
      this.p = var3;
      this.q = var4;
      this.r = var6;
      this.s = false;
   }

   public FloatOption(String var1, float var2, float var3, float var4, float var5, String var6, BooleanSupplier var7, long var8, Option var10) {
      var8 = u ^ var8;
      long var11 = var8 ^ 111526093060787L;
      super(var1, var6, var11, var7, var10);
      this.n = var2;
      this.o = var2;
      this.p = var3;
      this.q = var4;
      this.r = var5;
      this.s = false;
   }

   public Float a(Object[] var1) {
      return this.n;
   }

   public Float b(Object[] var1) {
      return this.n = this.o;
   }

   public Float c(Object[] var1) {
      Float var2 = (Float)var1[0];
      return this.n = var2;
   }

   @Override
   public boolean g(Object[] var1) {
      long var2 = (Long)var1[0];
      LiteralArgumentBuilder var4 = (LiteralArgumentBuilder)var1[1];
      long var5 = var2 ^ 121728381288387L;
      var4.then(
         a(new Object[]{this.a(new Object[]{var5}).toLowerCase(Locale.ROOT)})
            .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/FloatOption.g>", FloatArgumentType.floatArg()}).executes(var1x -> {
               this.c(new Object[]{var1x.getArgument("value", Float.class)});
               return 1;
            }))
      );
      return true;
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      var4.putFloat("Value", this.n);
      return var4;
   }

   public Float d(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      this.n = var4.getFloatOr("Value", this.n);
      return this.n;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      long var3 = (Long)var1[1];
      long var5 = var3 ^ 46685921555357L;
      return this.d(new Object[]{var2, var5});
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
      long var9 = u ^ 5218105118914L;
      long var10001 = 596114688206593616L;
      b((Module[])null);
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
