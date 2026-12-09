package dev.boze.client;

public class g8 extends g7 {
   private long a = System.currentTimeMillis();

   @Override
   public int a(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      StringDecryptor.a("r", 4146794320339428223L, var4);
      int var7 = (int)Math.round((System.currentTimeMillis() - this.a) / (1000.0 / var2));
      this.a += (long)(var7 * (1000.0 / var2));

      try {
         int var10001 = StringDecryptor.a("r", 4066945710932282052L, var4);
         if (var4 >= 0L) {
            if (var10001 != 0) {
               return var7;
            }

            var10001 = 4;
         }

         StringDecryptor.a("r", new int[var10001], 4157202133188129648L, var4);
         return var7;
      } catch (MatchException var8) {
         throw var8;
      }
   }

   @Override
   public void a(Object[] var1) {
      double var2 = (Double)var1[0];
      this.a = System.currentTimeMillis() - (long)(1000.0 / var2);
   }
}
