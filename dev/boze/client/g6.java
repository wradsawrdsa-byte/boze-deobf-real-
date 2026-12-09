package dev.boze.client;

// $VF: synthetic class
public class g6 {
   public static final int[] a;
   public static final int[] b = new int[f__.values().length];

   static {
      try {
         b[f__.FOCUSED.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         b[f__.DISTRACTED.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         b[f__.FATIGUED.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         b[f__.RECOVERING.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         b[f__.ERRATIC.ordinal()] = 5;
      } catch (NoSuchFieldError var3) {
      }

      a = new int[e__.values().length];

      try {
         a[e__.Normal.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[e__.Dynamic.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
