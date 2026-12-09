package dev.boze.client;

import net.minecraft.world.entity.Entity;

public class gD {
   public final Entity a;
   public final int b;
   private static final long c = 78495436411670L;

   public gD(long var1, Entity var3, int var4) {
      var1 = c ^ var1;
      StringDecryptor.a("r", -6499972834172375591L, var1);
      super();
      this.a = var3;
      this.b = var4;

      try {
         if (StringDecryptor.a("r", -6376234749469361141L, var1)) {
            StringDecryptor.a("r", new String[4], -6435155078365776889L, var1);
         }
      } catch (MatchException var6) {
         throw var6;
      }
   }
}
