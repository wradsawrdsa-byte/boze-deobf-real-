package dev.boze.client;

import net.minecraft.network.protocol.Packet;

public class fX extends fU {
   private static final long e = 124862324396851L;

   public fX(Packet var1, int var2, short var3, short var4) {
      long var5 = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ e;
      StringDecryptor.a("r", -588943312788796969L, var5);
      super();
      this.c = var1;

      try {
         this.b(new Object[]{false});
         if (!StringDecryptor.a("r", -622121031087815191L, var5)) {
            StringDecryptor.a("r", "YC2wNb", -725320338095442755L, var5);
         }
      } catch (MatchException var8) {
         throw var8;
      }
   }
}
