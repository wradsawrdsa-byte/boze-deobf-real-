package dev.boze.client;

import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;

// $VF: synthetic class
public class pc_ {
   public static final int[] a = new int[Operation.values().length];

   static {
      try {
         a[Operation.ADD_VALUE.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[Operation.ADD_MULTIPLIED_BASE.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[Operation.ADD_MULTIPLIED_TOTAL.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
