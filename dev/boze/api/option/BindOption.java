package dev.boze.api.option;

import com.google.gson.JsonObject;
import dev.boze.api.client.module.BaseModule;
import dev.boze.api.utility.input.Bind;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class BindOption extends Option {
   private Bind bindInstance;
   private final Bind defaultBindInstance;
   private static final Map i = new HashMap(13);

   public BindOption(BaseModule var1, String var2, String var3) {
      this(var1, var2, var3, -1, false);
   }

   public BindOption(BaseModule var1, String var2, String var3, int var4, boolean var5) {
      super(var1, var2, var3);
      this.bindInstance = new Bind(var5, var4);
      this.defaultBindInstance = new Bind(var5, var4);
   }

   public BindOption(BaseModule var1, String var2, String var3, int var4, boolean var5, Option var6) {
      super(var1, var2, var3, var6);
      this.bindInstance = new Bind(var5, var4);
      this.defaultBindInstance = new Bind(var5, var4);
   }

   public BindOption(BaseModule var1, String var2, String var3, int var4, boolean var5, BooleanSupplier var6) {
      this(var1, var2, var3, var4, var5, var6, null);
   }

   public BindOption(BaseModule var1, String var2, String var3, int var4, boolean var5, BooleanSupplier var6, Option var7) {
      super(var1, var2, var3, var6, var7);
      this.bindInstance = new Bind(var5, var4);
      this.defaultBindInstance = new Bind(var5, var4);
   }

   public Bind getValue() {
      return this.bindInstance;
   }

   public Bind setValue(Bind var1) {
      this.bindInstance = new Bind(var1.isButton(), var1.getBind());
      return this.bindInstance;
   }

   public Bind reset() {
      this.bindInstance = new Bind(this.defaultBindInstance.isButton(), this.defaultBindInstance.getBind());
      return this.bindInstance;
   }

   public int getBind() {
      return this.bindInstance.getBind();
   }

   public boolean isButton() {
      return this.bindInstance.isButton();
   }

   public void setBind(Bind var1) {
      this.bindInstance = new Bind(var1.isButton(), var1.getBind());
   }

   public void setBind(int var1, boolean var2) {
      this.bindInstance = new Bind(var2, var1);
   }

   @Override
   public JsonObject toJson() {
      JsonObject var3 = new JsonObject();
      var3.addProperty("bind", this.bindInstance.getBind());
      var3.addProperty("isButton", this.bindInstance.isButton());
      return var3;
   }

   public Bind fromJson(JsonObject var1) {
      int var4 = var1.get("bind").getAsInt();
      boolean var5 = var1.get("isButton").getAsBoolean();
      this.bindInstance = new Bind(var5, var4);
      return this.bindInstance;
   }

   @Override
   public Object reset() {
      return this.reset();
   }

   @Override
   public Object setValue(Object param1) {
      return this.setValue((Bind)var1);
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
