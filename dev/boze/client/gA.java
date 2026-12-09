package dev.boze.client;

import java.util.UUID;

public class gA {
   private static final gA a = new gA();
   private String b;
   private UUID c;

   public static gA a(Object[] var0) {
      String var2 = (String)var0[0];
      UUID var1 = (UUID)var0[1];
      a.b = var2;
      a.c = var1;
      return a;
   }

   public String a(Object[] var1) {
      return this.b;
   }

   public UUID a(Object[] var1) {
      return this.c;
   }
}
