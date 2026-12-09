package dev.boze.client;

import dev.boze.api.client.module.ClientModule;
import dev.boze.api.option.ToggleOption;

public class ef_ extends ToggleOption implements jS {
   private final BooleanOption a;
   private static String c;
   private static final long g = 86778319338749L;

   public ef_(ClientModule var1, BooleanOption var2) {
      super(var1, var2.a, var2.b, false);
      this.a = var2;
   }

   @Override
   public Boolean getValue() {
      return this.a.a();
   }

   @Override
   public Boolean setValue(Boolean var1) {
      long var2 = g ^ 36577121434364L;
      long var4 = var2 ^ 118534002587206L;
      return this.a.a(new Object[]{var4, var1});
   }

   @Override
   public Boolean reset() {
      long var1 = g ^ 104396448915419L;
      long var3 = var1 ^ 105440392789973L;
      return this.a.b(new Object[]{var3});
   }

   @Override
   public boolean isParent() {
      long var1 = g ^ 114680585948231L;
      long var3 = var1 ^ 39660175863606L;
      return this.a.a(new Object[]{var3});
   }

   public BooleanOption a(Object[] var1) {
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

   public static void b(String var0) {
      c = var0;
   }

   public static String a() {
      return c;
   }

   static {
      long var0 = g ^ 128125320298770L;
      long var10000 = -138786624429716044L;
      if (a() != null) {
         long var10001 = -571748575759181325L;
         b("j11v6b");
      }
   }
}
