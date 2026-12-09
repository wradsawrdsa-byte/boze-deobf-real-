package dev.boze.client;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.ParentOption;

public class ed_ extends ParentOption implements jS {
   private final rP a;
   private static final long c = 104182827890004L;

   public ed_(ClientModule var1, rP var2) {
      super(var1, var2.a, var2.b);
      this.a = var2;
   }

   @Override
   public Boolean getValue() {
      return false;
   }

   @Override
   public Boolean setValue(Boolean var1) {
      return false;
   }

   @Override
   public Boolean reset() {
      return false;
   }

   @Override
   public boolean isParent() {
      long var1 = c ^ 132359970211310L;
      long var3 = var1 ^ 39660175863606L;
      return this.a.a(new Object[]{var3});
   }

   public rP a(Object[] var1) {
      return this.a;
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
   public Option a(Object[] var1) {
      return this.a(new Object[0]);
   }
}
