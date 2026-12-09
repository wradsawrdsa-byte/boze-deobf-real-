package dev.boze.client;

import dev.boze.api.render.TextType;

// $VF: synthetic class
public class jP {
   public static final int[] a = new int[TextType.values().length];

   static {
      try {
         a[TextType.GUI.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         a[TextType.HUD.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         a[TextType.WORLD.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
