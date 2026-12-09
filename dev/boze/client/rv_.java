package dev.boze.client;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

public class rv_ extends Option {
   private final double[] n;
   private final double[] o;
   private double p;
   public final double q;
   public final double r;
   public final double s;
   public final boolean t;
   private static final long u = 111470198441722L;
   private static final Map B = new HashMap(13);

   public rv_(String var1, double[] var2, double var3, double var5, double var7, String var9) {
      super(var1, var9);
      this.n = var2;
      this.o = (double[])var2.clone();
      this.q = var3;
      this.r = var5;
      this.s = var7;
      this.t = false;
      this.e(new Object[0]);
   }

   public rv_(String var1, double[] var2, double var3, double var5, double var7, String var9, BooleanSupplier var10) {
      super(var1, var9, var10);
      this.n = var2;
      this.o = (double[])var2.clone();
      this.q = var3;
      this.r = var5;
      this.s = var7;
      this.t = false;
      this.e(new Object[0]);
   }

   public rv_(String var1, double[] var2, double var3, long var5, double var7, double var9, String var11, Option var12) {
      var5 = u ^ var5;
      long var13 = var5 ^ 106397242805608L;
      super(var1, var11, var12, var13);
      this.n = var2;
      this.o = (double[])var2.clone();
      this.q = var3;
      this.r = var7;
      this.s = var9;
      this.t = false;
      this.e(new Object[0]);
   }

   public rv_(
      String var1, double[] var2, double var3, char var5, double var6, double var8, String var10, char var11, BooleanSupplier var12, Option var13, int var14
   ) {
      long var15 = ((long)var5 << 48 | (long)var11 << 48 >>> 16 | (long)var14 << 32 >>> 32) ^ u;
      long var17 = var15 ^ 99062162901580L;
      super(var1, var10, var17, var12, var13);
      this.n = var2;
      this.o = (double[])var2.clone();
      this.q = var3;
      this.r = var6;
      this.s = var8;
      this.t = false;
      this.e(new Object[0]);
   }

   public double[] a() {
      return this.n;
   }

   public double[] b(Object[] var1) {
      this.n[0] = this.o[0];
      this.n[1] = this.o[1];
      return this.n;
   }

   public double a(Object[] var1) {
      int var2 = (Integer)var1[0];
      double var3 = (Double)var1[1];
      return this.n[var2] = var3;
   }

   public int a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = u ^ var2;
      boolean var4 = StringDecryptor.a("r", -5023801090242084966L, var2);

      try {
         double var7;
         int var10000 = (var7 = this.n[0] - this.n[1]) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         if (var4) {
            return var10000;
         }

         if (var10000 < 0) {
            return 0;
         }
      } catch (MatchException var5) {
         throw var5;
      }

      return 1;
   }

   public int b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = u ^ var2;
      boolean var4 = StringDecryptor.a("r", -79113763897590981L, var2);

      try {
         double var7;
         int var10000 = (var7 = this.n[0] - this.n[1]) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         if (var4) {
            return var10000;
         }

         if (var10000 > 0) {
            return 0;
         }
      } catch (MatchException var5) {
         throw var5;
      }

      return 1;
   }

   public double b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = u ^ var2;
      long var4 = var2 ^ 67357236479551L;
      return this.n[this.a(new Object[]{var4})];
   }

   public double c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = u ^ var2;
      long var4 = var2 ^ 55856250517937L;
      return this.n[this.b(new Object[]{var4})];
   }

   public double d(Object[] var1) {
      return this.p;
   }

   public double e(Object[] var1) {
      double var2 = this.p;
      double var4 = Math.min(this.n[0], this.n[1]);
      double var6 = Math.max(this.n[0], this.n[1]);
      this.p = Math.random() * (var6 - var4) + var4;
      return var2;
   }

   @Override
   public boolean g(Object[] var1) {
      long var3 = (Long)var1[0];
      LiteralArgumentBuilder var2 = (LiteralArgumentBuilder)var1[1];
      long var5 = var3 ^ 121728381288387L;
      var2.then(
         a(new Object[]{this.a(new Object[]{var5}).toLowerCase(Locale.ROOT)})
            .then(
               a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rv_.g>", DoubleArgumentType.doubleArg()})
                  .then(a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rv_.g>", DoubleArgumentType.doubleArg()}).executes(var1x -> {
                     Object[] var10004 = new Object[]{null, DoubleArgumentType.getDouble(var1x, "firstvalue")};
                     var10004[0] = 0;
                     this.a(var10004);
                     var10004 = new Object[]{null, DoubleArgumentType.getDouble(var1x, "secondvalue")};
                     var10004[0] = 1;
                     this.a(var10004);
                     return 1;
                  }))
            )
      );
      return true;
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      var4.putDouble("Value0", this.n[0]);
      var4.putDouble("Value1", this.n[1]);
      return var4;
   }

   public double[] a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      this.n[0] = var4.getDoubleOr("Value0", this.n[0]);
      this.n[1] = var4.getDoubleOr("Value1", this.n[1]);
      return this.n;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      long var3 = (Long)var1[1];
      long var5 = var3 ^ 87608311481489L;
      return this.a(new Object[]{var2, var5});
   }

   @Override
   public Object b(Object[] var1) {
      // pseudo: var1[0];
      return this.b(new Object[0]);
   }

   @Override
   public Object a(Object[] var1) {
      // pseudo: var1[0];
      return this.a();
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
