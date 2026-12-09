package dev.boze.client;

import dev.boze.api.option.ColorOption;
import dev.boze.api.option.ColorOption$Value;
import java.util.Objects;

public class hs_ extends hq_ {
   public final ColorOption g;

   public hs_(iL var1, String var2, double var3, double var5, double var7, double var9, ColorOption var11) {
      this.g = var11;
      Objects.requireNonNull(var1);
      super(var2, var3, var5, var7, var9);
   }

   @Override
   public void b(Object[] var1) {
      // pseudo: var1[0];
      float var4 = (Float)var1[1];
      this.g.getValue().outlineOpacity = var4;
   }

   @Override
   public float a(Object[] var1) {
      return this.g.getValue().outlineOpacity;
   }

   @Override
   public float b(Object[] var1) {
      return 0.0F;
   }

   @Override
   public float c(Object[] var1) {
      return 1.0F;
   }

   @Override
   public float d(Object[] var1) {
      return 0.01F;
   }

   @Override
   public void c(Object[] var1) {
      // pseudo: var1[0];
      ColorOption$Value var4 = this.g.getDefaultValue();
      this.g.getValue().outlineOpacity = var4.outlineOpacity;
   }
}
