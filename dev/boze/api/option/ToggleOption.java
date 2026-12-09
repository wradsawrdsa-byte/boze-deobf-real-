package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class ToggleOption extends Option {
   private boolean value;
   private final boolean defaultValue;
   private static final Map j = new HashMap(13);

   public ToggleOption(BaseModule var1, String var2, String var3) {
      this(var1, var2, var3, false);
   }

   public ToggleOption(BaseModule var1, String var2, String var3, boolean var4) {
      super(var1, var2, var3);
      this.value = var4;
      this.defaultValue = var4;
   }

   public ToggleOption(BaseModule var1, String var2, String var3, boolean var4, Option var5) {
      super(var1, var2, var3, var5);
      this.value = var4;
      this.defaultValue = var4;
   }

   public ToggleOption(BaseModule var1, String var2, String var3, boolean var4, BooleanSupplier var5) {
      this(var1, var2, var3, var4, var5, null);
   }

   public ToggleOption(BaseModule var1, String var2, String var3, boolean var4, BooleanSupplier var5, Option var6) {
      super(var1, var2, var3, var5, var6);
      this.value = var4;
      this.defaultValue = var4;
   }

   public Boolean getValue() {
      return this.value;
   }

   public Boolean setValue(Boolean var1) {
      this.value = var1;
      return this.value;
   }

   public Boolean reset() {
      this.value = this.defaultValue;
      return this.value;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var3 = new JsonObject();
      var3.addProperty("value", this.getValue());
      return var3;
   }

   public Boolean fromJson(JsonObject var1) {
      return this.setValue(var1.get("value").getAsBoolean());
   }

   @Override
   public Object reset() {
      return this.reset();
   }

   @Override
   public Object setValue(Object param1) {
      return this.setValue((Boolean)var1);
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
