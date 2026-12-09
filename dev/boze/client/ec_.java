package dev.boze.client;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.PageOption;

public class ec_ extends PageOption implements jS {
   private final rY a;
   private static final long e = 84856709007860L;

   public ec_(ClientModule var1, rY var2) {
      super(var1, var2.a, var2.b);
      this.a = var2;
   }

   @Override
   public boolean isSelected() {
      return this.a.a(new Object[0]);
   }

   @Override
   public void setSelected(boolean var1) {
      this.a.c(new Object[]{var1});
   }

   @Override
   public boolean isParent() {
      long var1 = e ^ 118252202899790L;
      long var3 = var1 ^ 39660175863606L;
      return this.a.a(new Object[]{var3});
   }

   public rY a(Object[] var1) {
      return this.a;
   }

   @Override
   public Option a(Object[] var1) {
      return this.a(new Object[0]);
   }
}
