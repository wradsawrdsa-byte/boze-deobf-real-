package dev.boze.client;

import dev.boze.api.render.BloomMode;

// $VF: synthetic class
public class qZ {
   public static final int[] a = new int[BloomMode.values().length];

   static {
      try {
         a[BloomMode.Off.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[BloomMode.Keep.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[BloomMode.Add.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
