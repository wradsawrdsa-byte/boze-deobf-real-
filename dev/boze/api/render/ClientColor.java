package dev.boze.api.render;

public abstract class ClientColor {
   public abstract String getIdentifier();

   public abstract ClientColor copy();

   public abstract void choose(ClientColorBinding var1);

   public abstract void unchoose(ClientColorBinding var1);

   public abstract void delete();

   public abstract int getRed();

   public abstract int getGreen();

   public abstract int getBlue();

   public abstract int getPacked();

   static {
      long var0 = 38843348725402L ^ 86273972685788L;
      long var10000 = 7115939882628375764L;
      if (!c()) {
         long var10001 = 6970728918523821686L;
         b(true);
      }
   }
}
