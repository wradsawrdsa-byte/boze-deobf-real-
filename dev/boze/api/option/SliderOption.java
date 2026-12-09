package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Mth;

public class SliderOption extends Option {
   private double value;
   private final double defaultValue;
   public final double min;
   public final double max;
   public final double step;
   private static final Map i = new HashMap(13);

   public SliderOption(BaseModule var1, String var2, String var3, double var4, double var6, double var8, double var10) {
      super(var1, var2, var3);
      this.value = var4;
      this.min = var6;
      this.max = var8;
      this.step = var10;
      this.defaultValue = var4;
   }

   public SliderOption(BaseModule var1, String var2, String var3, double var4, double var6, double var8, double var10, Option var12) {
      super(var1, var2, var3, var12);
      this.value = var4;
      this.min = var6;
      this.max = var8;
      this.step = var10;
      this.defaultValue = var4;
   }

   public SliderOption(BaseModule var1, String var2, String var3, double var4, double var6, double var8, double var10, BooleanSupplier var12) {
      this(var1, var2, var3, var4, var6, var8, var10, var12, null);
   }

   public SliderOption(BaseModule var1, String var2, String var3, double var4, double var6, double var8, double var10, BooleanSupplier var12, Option var13) {
      super(var1, var2, var3, var12, var13);
      this.value = var4;
      this.min = var6;
      this.max = var8;
      this.step = var10;
      this.defaultValue = var4;
   }

   public Double getValue() {
      return this.value;
   }

   public Double setValue(Double var1) {
      this.value = Mth.clamp(var1, this.min, this.max);
      return this.value;
   }

   public Double reset() {
      this.value = this.defaultValue;
      return this.value;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var3 = new JsonObject();
      var3.addProperty("value", this.value);
      return var3;
   }

   public Double fromJson(JsonObject var1) {
      this.value = var1.get("value").getAsDouble();
      return this.value;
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

   @Override
   public Object fromJson(JsonObject param1) {
      return this.fromJson(var1);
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
