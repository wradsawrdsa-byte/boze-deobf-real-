package dev.boze.client;

import com.mojang.blaze3d.GpuFormat;

// $VF: synthetic class
public class q_ {
   public static final int[] a = new int[GpuFormat.values().length];

   static {
      try {
         a[GpuFormat.RGBA8_UNORM.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[GpuFormat.R8_UNORM.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
