package dev.boze.client;

public class TravelEvent extends Event {
   private static final TravelEvent c = new TravelEvent();
   public float d;
   public float e;

   public static TravelEvent a(Object[] var0) {
      float var2 = (Float)var0[0];
      float var1 = (Float)var0[1];
      c.d = var2;
      c.e = var1;
      c.b(new Object[]{false});
      return c;
   }
}
