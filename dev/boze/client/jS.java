package dev.boze.client;

public interface jS {
   long f = 17065948211388L;

   Option a(Object[] var1);

   static boolean a(Object[] var0) {
      long var1 = (Long)var0[0];
      dev.boze.api.option.Option var3 = (dev.boze.api.option.Option)var0[1];
      var1 = f ^ var1;
      long var4 = var1 ^ 49811760244805L;
      String var6 = StringDecryptor.a("r", 5705404213368994955L, var1);

      label27: {
         try {
            boolean var10000 = var3 instanceof jS;
            if (var6 != null) {
               return var10000;
            }

            if (var10000) {
               break label27;
            }
         } catch (MatchException var8) {
            throw var8;
         }

         return var3.isParent();
      }

      jS var7 = (jS)var3;
      return var7.a(new Object[0]).b(new Object[]{var4});
   }
}
