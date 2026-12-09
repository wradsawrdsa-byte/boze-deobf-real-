package dev.boze.client;

import net.minecraft.core.Direction.Axis;

// $VF: synthetic class
public class jV {
   public static final int[] a = new int[Axis.values().length];

   static {
      try {
         a[Axis.X.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[Axis.Y.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[Axis.Z.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
