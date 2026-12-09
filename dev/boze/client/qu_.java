package dev.boze.client;

public class qu_ extends qt_ {
   private final qs_ h;

   public qu_(qs_ var1) {
      super(-1, -1, -1);
      this.h = var1;
   }

   @Override
   public float a(Object[] var1) {
      return 1.0F - qU.a(new Object[]{this.h.f});
   }

   @Override
   public float b(Object[] var1) {
      return this.h.i;
   }

   @Override
   public float c(Object[] var1) {
      return 1.0F;
   }
}
