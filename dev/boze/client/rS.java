package dev.boze.client;

import net.minecraft.nbt.CompoundTag;

public class rS extends Option implements MinecraftAccess {
   private static final long n = 103505698020449L;

   public rS(String var1, String var2) {
      super(var1, var2);
   }

   public uF a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      return StringDecryptor.a("r", new Object[0], 7924998200430998804L, var2);
   }

   public uF b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      return StringDecryptor.a("r", new Object[0], -1553676499841633633L, var2);
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      return var4;
   }

   public uF c(Object[] var1) {
      long var3 = (Long)var1[0];
      CompoundTag var2 = (CompoundTag)var1[1];
      var3 = n ^ var3;
      return StringDecryptor.a("r", new Object[0], -3981447600808783792L, var3);
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      long var3 = (Long)var1[1];
      long var5 = var3 ^ 23094599151982L;
      return this.c(new Object[]{var5, var2});
   }

   @Override
   public Object b(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 42987715965636L;
      return this.b(new Object[]{var4});
   }

   @Override
   public Object a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 75442256663741L;
      return this.a(new Object[]{var4});
   }
}
