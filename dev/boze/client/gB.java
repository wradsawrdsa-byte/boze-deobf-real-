package dev.boze.client;

import java.util.UUID;

public class gB {
   private static final gB a = new gB();
   private String b;
   private UUID c;

   public static gB a(Object[] var0) {
      String var1 = (String)var0[0];
      UUID var2 = (UUID)var0[1];
      a.b = var1;
      a.c = var2;
      return a;
   }

   public String a(Object[] var1) {
      return this.b;
   }

   public UUID a(Object[] var1) {
      return this.c;
   }
}
