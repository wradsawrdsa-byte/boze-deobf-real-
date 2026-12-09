package dev.boze.client;

import net.minecraft.world.Difficulty;

// $VF: synthetic class
public class sM {
   public static final int[] a = new int[Difficulty.values().length];

   static {
      try {
         a[Difficulty.EASY.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[Difficulty.HARD.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
