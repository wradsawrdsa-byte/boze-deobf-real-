package dev.boze.client;

import net.minecraft.nbt.CompoundTag;

public class rY extends Option {
   private boolean n = false;
   private final Option[] o;

   public rY(String var1, String var2, Option[] var3, long var4) {
      super(var1, var2);

      for (Option var9 : var3) {
         var9.e = this;
      }

      this.o = new Option[var3.length + 1];
      this.o[0] = this;
      System.arraycopy(var3, 0, this.o, 1, var3.length);
   }

   public Option[] a(Object[] var1) {
      return this.o;
   }

   public Boolean a(Object[] var1) {
      return this.n;
   }

   public Boolean b(Object[] var1) {
      return this.n = false;
   }

   public Boolean c(Object[] var1) {
      Boolean var2 = (Boolean)var1[0];
      return this.n = var2;
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      return var4;
   }

   public Boolean d(Object[] var1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      return false;
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      return this.d(new Object[]{var4});
   }

   @Override
   public Object b(Object[] var1) {
      // pseudo: var1[0];
      return this.b(new Object[0]);
   }

   @Override
   public Object a(Object[] var1) {
      // pseudo: var1[0];
      return this.a(new Object[0]);
   }
}
