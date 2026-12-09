package dev.boze.client;

import net.minecraft.world.phys.HitResult.Type;

// $VF: synthetic class
public class ta_ {
   public static final int[] a = new int[Type.values().length];

   static {
      try {
         a[Type.MISS.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[Type.BLOCK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[Type.ENTITY.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
