package dev.boze.client;

import dev.boze.api.client.module.ClientModule;

public class eb_ extends dev.boze.api.option.ModeOption implements jS {
   private final ModeOption a;
   private static final long e = 44792143303105L;

   public eb_(ClientModule var1, ModeOption var2) {
      super(var1, var2.a, var2.b, var2.a());
      this.a = var2;
   }

   @Override
   public Enum getValue() {
      return this.a.a();
   }

   @Override
   public Enum setValue(Enum var1) {
      long var2 = e ^ 13549365102717L;
      long var4 = var2 ^ 82480054954558L;
      return this.a.a(new Object[]{var1, var4});
   }

   @Override
   public Enum reset() {
      long var1 = e ^ 113604521626744L;
      long var3 = var1 ^ 21804404706290L;
      return this.a.b(new Object[]{var3});
   }

   @Override
   public void setValueByName(String var1) {
      this.a.a(var1);
   }

   @Override
   public String getValueName() {
      return this.a.a().name();
   }

   @Override
   public boolean isParent() {
      long var1 = e ^ 15519775793531L;
      long var3 = var1 ^ 39660175863606L;
      return this.a.a(new Object[]{var3});
   }

   public ModeOption a(Object[] var1) {
      return this.a;
   }

   @Override
   public Object reset() {
      return this.reset();
   }

   @Override
   public Object setValue(Object param1) {
      return this.setValue((Enum)var1);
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
