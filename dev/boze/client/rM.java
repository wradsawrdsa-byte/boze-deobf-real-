package dev.boze.client;

import net.minecraft.nbt.CompoundTag;

public class rM extends Option implements MinecraftAccess {
   private static final long n = 84160066647763L;

   public rM(String var1, String var2) {
      super(var1, var2);
   }

   public tT a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      return StringDecryptor.a("r", new Object[0], -3537504562290573792L, var2);
   }

   public tT b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      return StringDecryptor.a("r", new Object[0], 7815002514215673020L, var2);
   }

   @Override
   public CompoundTag a(Object[] var1) {
      CompoundTag var2 = (CompoundTag)var1[0];
      // pseudo: var1[1];
      return var2;
   }

   public tT c(Object[] var1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      long var2 = (Long)var1[1];
      var2 = n ^ var2;
      return StringDecryptor.a("r", new Object[0], -5886456478511735161L, var2);
   }

   @Override
   public Object c(Object[] param1) {
      CompoundTag var4 = (CompoundTag)var1[0];
      long var2 = (Long)var1[1];
      long var5 = var2 ^ 96132788731145L;
      return this.c(new Object[]{var4, var5});
   }

   @Override
   public Object b(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 66964758863447L;
      return this.b(new Object[]{var4});
   }

   @Override
   public Object a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 122044839746873L;
      return this.a(new Object[]{var4});
   }
}
