package dev.boze.client;

import dev.boze.api.internal.interfaces.IInput;

public final class jC implements IInput {
   private static final long a = 103137504270184L;

   @Override
   public String getKeyName(int var1) {
      long var2 = a ^ 115762434863466L;
      long var4 = var2 ^ 15381256846442L;
      Object[] var10003 = new Object[]{null, var1};
      var10003[0] = var4;
      return tj_.a(var10003);
   }

   @Override
   public String getButtonName(int var1) {
      return tj_.b(new Object[]{var1});
   }
}
