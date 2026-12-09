package dev.boze.client;

import net.minecraft.client.renderer.RenderBuffers;

public final class p5 {
   private static RenderBuffers a;
   private static final long b = 95543496888725L;

   public static RenderBuffers a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;

      try {
         if (a == null) {
            a = new RenderBuffers(1);
         }
      } catch (MatchException var3) {
         throw var3;
      }

      return a;
   }

   public static void a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      String var3 = StringDecryptor.a("r", -3363533452870603165L, var1);

      RenderBuffers var10000;
      label20: {
         try {
            var10000 = a;
            if (var3 != null) {
               break label20;
            }

            if (a == null) {
               return;
            }
         } catch (MatchException var4) {
            throw var4;
         }

         var10000 = a;
      }

      var10000.endFrame();
   }
}
