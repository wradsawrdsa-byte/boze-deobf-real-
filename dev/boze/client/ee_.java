package dev.boze.client;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.SliderOption;

public class ee_ extends SliderOption implements jS {
   private final Option a;
   private static final long e = 46442942404761L;

   public ee_(ClientModule var1, DoubleOption var2) {
      super(var1, var2.a, var2.b, var2.a(new Object[0]), var2.p, var2.q, var2.r);
      this.a = var2;
   }

   public ee_(ClientModule var1, FloatOption var2) {
      super(var1, var2.a, var2.b, var2.a(new Object[0]).doubleValue(), var2.p, var2.q, var2.r);
      this.a = var2;
   }

   public ee_(ClientModule var1, IntOption var2) {
      super(var1, var2.a, var2.b, var2.a(new Object[0]).doubleValue(), var2.p, var2.q, var2.r);
      this.a = var2;
   }

   @Override
   public Double getValue() {
      long var1 = e ^ 70881638699937L;
      long var3 = var1 ^ 90693959396193L;
      return ((Number)this.a.a(new Object[]{var3})).doubleValue();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public Double setValue(Double var1) {
      long var2 = e ^ 65023114700769L;
      long var4 = var2 ^ 56435863266179L;
      long var6 = var2 ^ 66102596211814L;
      long var10000 = -250577352270442717L;
      ef_.a();
      Option var12 = this.a;

      label54: {
         try {
            if (var12 instanceof DoubleOption) {
               break label54;
            }
         } catch (MatchException var16) {
            long var10001 = -444520663460093191L;
            throw b(var16);
         }

         var12 = this.a;
         boolean var19 = var12 instanceof FloatOption;

         label48: {
            try {
               if (!var19) {
                  break label48;
               }
            } catch (MatchException var15) {
               long var21 = -444520663460093191L;
               throw b(var15);
            }

            FloatOption var10 = (FloatOption)var12;

            try {
               var10.c(new Object[]{var1.floatValue()});
               return this.getValue();
            } catch (MatchException var14) {
               long var22 = -444520663460093191L;
               throw b(var14);
            }
         }

         try {
            var20 = this;
         } catch (MatchException var13) {
            long var23 = -444520663460093191L;
            throw b(var13);
         }

         if (var20.a instanceof IntOption var11) {
            var11.c(new Object[]{(int)Math.round(var1), var4});
         }

         return this.getValue();
      }

      DoubleOption var9 = (DoubleOption)var12;
      var9.c(new Object[]{var1, var6});
      return this.getValue();
   }

   @Override
   public Double reset() {
      long var1 = e ^ 21689231156983L;
      long var3 = var1 ^ 112821258600389L;
      this.a.b(new Object[]{var3});
      return this.getValue();
   }

   @Override
   public boolean isParent() {
      long var1 = e ^ 13867751499811L;
      long var3 = var1 ^ 39660175863606L;
      return this.a.a(new Object[]{var3});
   }

   @Override
   public Option a(Object[] var1) {
      return this.a;
   }

   @Override
   public Object reset() {
      return this.reset();
   }

   @Override
   public Object setValue(Object param1) {
      return this.setValue((Double)var1);
   }

   @Override
   public Object getValue() {
      return this.getValue();
   }
}
