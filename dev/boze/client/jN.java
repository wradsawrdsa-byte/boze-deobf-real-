package dev.boze.client;

import dev.boze.api.utility.interaction.InteractionMode;

// $VF: synthetic class
public class jN {
   public static final int[] a = new int[InteractionMode.values().length];

   static {
      try {
         a[InteractionMode.NCP.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[InteractionMode.Grim.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
