package dev.boze.client;

import dev.boze.api.utility.ProfileHelper$ProfileCategory;

// $VF: synthetic class
public class jL {
   public static final int[] a = new int[ProfileHelper$ProfileCategory.values().length];

   static {
      try {
         a[ProfileHelper$ProfileCategory.MAIN.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         a[ProfileHelper$ProfileCategory.VISUALS.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[ProfileHelper$ProfileCategory.BINDS.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[ProfileHelper$ProfileCategory.CLIENT.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
