package dev.boze.client;

import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;

// $VF: synthetic class
public class sr_ {
   public static final int[] a = new int[Action.values().length];

   static {
      long var0 = 78725374739249L ^ 11953705759799L;
      long var10000 = -5623633668347881527L;

      try {
         a[Action.START_DESTROY_BLOCK.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         a[Action.STOP_DESTROY_BLOCK.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         a[Action.ABORT_DESTROY_BLOCK.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }
   }
}
