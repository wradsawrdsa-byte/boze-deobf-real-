package dev.boze.client;

import dev.boze.api.utility.interaction.SwapType;

// $VF: synthetic class
public class jG {
   public static final int[] a = new int[SwapType.values().length];

   static {
      try {
         a[SwapType.Normal.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[SwapType.Silent.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[SwapType.Alt.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
