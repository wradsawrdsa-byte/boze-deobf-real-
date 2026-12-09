package dev.boze.client;

import net.minecraft.world.level.GameType;

// $VF: synthetic class
public class pe_ {
   public static final int[] a = new int[GameType.values().length];

   static {
      try {
         a[GameType.SURVIVAL.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         a[GameType.CREATIVE.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[GameType.ADVENTURE.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[GameType.SPECTATOR.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
