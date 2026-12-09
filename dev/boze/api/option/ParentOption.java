package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import java.util.function.BooleanSupplier;

public class ParentOption extends Option {
   public ParentOption(BaseModule var1, String var2, String var3) {
      super(var1, var2, var3, () -> true, null);
   }

   public ParentOption(BaseModule var1, String var2, String var3, BooleanSupplier var4) {
      super(var1, var2, var3, var4, null);
   }

   public Boolean getValue() {
      return false;
   }

   public Boolean setValue(Boolean var1) {
      return false;
   }

   public Boolean reset() {
      return false;
   }

   @Override
   public JsonObject toJson() {
      return new JsonObject();
   }

   public Boolean fromJson(JsonObject var1) {
      return false;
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
}
