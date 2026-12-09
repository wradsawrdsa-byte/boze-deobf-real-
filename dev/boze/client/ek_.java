package dev.boze.client;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ek_ implements MinecraftAccess {
   private final String a;
   private final String b;
   private final String c;
   private final List d = new ArrayList();
   private static final long j = 122774205759291L;

   public ek_(String var1, String var2, String var3, String[] var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      Collections.addAll(this.d, var4);
   }

   public static RequiredArgumentBuilder a(Object[] var0) {
      String var1 = (String)var0[0];
      ArgumentType var2 = (ArgumentType)var0[1];
      return RequiredArgumentBuilder.argument(var1, var2);
   }

   public static LiteralArgumentBuilder a(Object[] var0) {
      String var1 = (String)var0[0];
      return LiteralArgumentBuilder.literal(var1);
   }

   public final void a(Object[] var1) {
      CommandDispatcher var2 = (CommandDispatcher)var1[0];
      long var3 = (Long)var1[1];
      var3 = j ^ var3;
      long var5 = var3 ^ 58557644244201L;
      int var10000 = StringDecryptor.a("r", -3926443446470608422L, var3);
      this.b(new Object[]{var2, this.a, var5});
      int var7 = var10000;

      for (String var9 : this.d) {
         this.b(new Object[]{var2, var9, var5});
         if (var7 != 0) {
            break;
         }
      }
   }

   public void b(Object[] var1) {
      CommandDispatcher var4 = (CommandDispatcher)var1[0];
      String var5 = (String)var1[1];
      long var2 = (Long)var1[2];
      var2 = j ^ var2;
      long var6 = var2 ^ 22450051124654L;
      LiteralArgumentBuilder var8 = LiteralArgumentBuilder.literal(var5);
      this.c(new Object[]{var6, var8});
      var4.register(var8);
   }

   public abstract void c(Object[] var1);

   public String a() {
      return this.a;
   }

   @Override
   public String toString() {
      long var1 = j ^ 57654262985034L;
      Object[] var10000 = new Object[0];
      long var10001 = -8602237106057984855L;
      return k4.c(var10000) + this.a;
   }

   public void d(Object[] var1) {
      String var5 = (String)var1[0];
      Object[] var2 = (Object[])var1[1];
      long var3 = (Long)var1[2];
      var3 = j ^ var3;
      long var6 = var3 ^ 53077280020701L;
      String var10001 = this.b;
      ChatUtility.d(new Object[]{var6, var10001, var5, var2});
   }

   public void e(Object[] var1) {
      String var5 = (String)var1[0];
      Object[] var4 = (Object[])var1[1];
      long var2 = (Long)var1[2];
      var2 = j ^ var2;
      long var6 = var2 ^ 14121450927733L;
      String var10001 = this.b;
      ChatUtility.g(new Object[]{var6, var10001, var5, var4});
   }

   public void f(Object[] var1) {
      String var4 = (String)var1[0];
      Object[] var5 = (Object[])var1[1];
      long var2 = (Long)var1[2];
      var2 = j ^ var2;
      long var6 = var2 ^ 94338124765430L;
      String var10001 = this.b;
      ChatUtility.i(new Object[]{var6, var10001, var4, var5});
   }

   static {
      long var0 = j ^ 89214441285574L;
      long var10000 = 2126816685539988929L;
      if (b() == 0) {
         long var10001 = 2031922943547280392L;
         b(70);
      }
   }
}
